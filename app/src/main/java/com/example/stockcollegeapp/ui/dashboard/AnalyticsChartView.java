package com.example.stockcollegeapp.ui.dashboard;

import android.content.Context;
import android.graphics.Canvas;
import android.graphics.Color;
import android.graphics.Paint;
import android.graphics.RectF;
import android.util.AttributeSet;
import android.view.View;

import com.example.stockcollegeapp.data.FakeDatabase;
import com.example.stockcollegeapp.data.Product;

import java.util.List;

public class AnalyticsChartView extends View {
    private static final int TYPE_COLUMN = 0;
    private static final int TYPE_PICTOGRAPH = 1;

    private final Paint paint = new Paint(Paint.ANTI_ALIAS_FLAG);
    private int chartType = TYPE_COLUMN;

    public AnalyticsChartView(Context context) {
        super(context);
    }

    public AnalyticsChartView(Context context, AttributeSet attrs) {
        super(context, attrs);
        String type = attrs.getAttributeValue("http://schemas.android.com/apk/res/android", "tag");
        if ("pictograph".equals(type)) chartType = TYPE_PICTOGRAPH;
    }

    @Override
    protected void onDraw(Canvas canvas) {
        super.onDraw(canvas);
        if (chartType == TYPE_PICTOGRAPH) {
            drawPictograph(canvas);
        } else {
            drawColumnGraph(canvas);
        }
    }

    private void drawColumnGraph(Canvas canvas) {
        List<Product> products = FakeDatabase.products;
        if (products.isEmpty()) return;

        float width = getWidth();
        float height = getHeight();
        float left = dp(18);
        float bottom = height - dp(34);
        float top = dp(20);
        float chartHeight = bottom - top;
        float gap = dp(12);
        int count = Math.min(products.size(), 5);
        float barWidth = (width - left - dp(12) - gap * (count - 1)) / count;
        double max = 1;
        for (int i = 0; i < count; i++) {
            max = Math.max(max, products.get(i).getInvestmentAmount());
        }

        paint.setStyle(Paint.Style.STROKE);
        paint.setStrokeWidth(dp(1));
        paint.setColor(Color.parseColor("#D6DDEA"));
        canvas.drawLine(left, bottom, width - dp(10), bottom, paint);

        for (int i = 0; i < count; i++) {
            Product product = products.get(i);
            float x = left + i * (barWidth + gap);
            float barHeight = (float) ((product.getInvestmentAmount() / max) * chartHeight);
            RectF bar = new RectF(x, bottom - barHeight, x + barWidth, bottom);

            paint.setStyle(Paint.Style.FILL);
            paint.setColor(getColor(i));
            canvas.drawRoundRect(bar, dp(8), dp(8), paint);

            paint.setColor(Color.parseColor("#1C2333"));
            paint.setTextSize(dp(10));
            paint.setTextAlign(Paint.Align.CENTER);
            canvas.drawText(shortName(product.getName()), x + barWidth / 2, height - dp(12), paint);
        }
    }

    private void drawPictograph(Canvas canvas) {
        List<Product> products = FakeDatabase.products;
        if (products.isEmpty()) return;

        float y = dp(28);
        paint.setTextSize(dp(13));
        paint.setTextAlign(Paint.Align.LEFT);
        for (int i = 0; i < Math.min(products.size(), 4); i++) {
            Product product = products.get(i);
            paint.setColor(Color.parseColor("#1C2333"));
            canvas.drawText(shortName(product.getName()), dp(12), y + dp(6), paint);

            int icons = Math.max(1, Math.min(8, product.getSoldToday()));
            for (int j = 0; j < icons; j++) {
                drawBoxIcon(canvas, dp(104) + j * dp(22), y - dp(8), getColor(i));
            }

            paint.setColor(Color.parseColor("#697386"));
            paint.setTextSize(dp(10));
            canvas.drawText(product.getSoldToday() + " sold", dp(104) + icons * dp(22) + dp(4), y + dp(5), paint);
            paint.setTextSize(dp(13));
            y += dp(38);
        }
    }

    private void drawBoxIcon(Canvas canvas, float x, float y, int color) {
        paint.setStyle(Paint.Style.FILL);
        paint.setColor(color);
        RectF box = new RectF(x, y, x + dp(16), y + dp(16));
        canvas.drawRoundRect(box, dp(4), dp(4), paint);
        paint.setStyle(Paint.Style.STROKE);
        paint.setStrokeWidth(dp(1));
        paint.setColor(Color.WHITE);
        canvas.drawLine(x + dp(4), y + dp(5), x + dp(12), y + dp(5), paint);
        paint.setStyle(Paint.Style.FILL);
    }

    private String shortName(String name) {
        return name.length() > 7 ? name.substring(0, 7) : name;
    }

    private int getColor(int index) {
        int[] colors = {
                Color.parseColor("#5B6CFF"),
                Color.parseColor("#1FAA59"),
                Color.parseColor("#F39C12"),
                Color.parseColor("#E74C3C"),
                Color.parseColor("#03A9F4")
        };
        return colors[index % colors.length];
    }

    private float dp(float value) {
        return value * getResources().getDisplayMetrics().density;
    }
}
