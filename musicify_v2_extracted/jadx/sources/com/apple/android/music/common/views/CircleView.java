package com.apple.android.music.common.views;

import android.content.Context;
import android.content.res.Resources;
import android.content.res.TypedArray;
import android.graphics.Canvas;
import android.graphics.Paint;
import android.util.AttributeSet;
import android.view.View;
import com.apple.android.music.P0;
import com.apple.android.music.R;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
public class CircleView extends View {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public int f42219a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public int f42220b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final int f42221c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public int f42222d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public Paint f42223e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public Paint f42224f;

    public CircleView(Context context) {
        this(context, null, 0);
    }

    public final void a() {
        Paint paint = new Paint();
        this.f42223e = paint;
        paint.setColor(this.f42220b);
        this.f42223e.setAntiAlias(true);
        if (this.f42219a > 0) {
            this.f42223e.setStrokeCap(Paint.Cap.BUTT);
            this.f42223e.setStyle(Paint.Style.STROKE);
            this.f42223e.setStrokeWidth(this.f42219a);
            Paint paint2 = new Paint();
            this.f42224f = paint2;
            paint2.setColor(this.f42221c);
            this.f42224f.setAntiAlias(true);
        }
    }

    public int getRadius() {
        return this.f42222d;
    }

    @Override // android.view.View
    public final void onDraw(Canvas canvas) {
        super.onDraw(canvas);
        int i10 = this.f42222d;
        float f10 = i10;
        int i11 = this.f42219a;
        if (i11 > 0) {
            f10 -= i11 / 2;
        }
        Paint paint = this.f42224f;
        if (paint != null) {
            canvas.drawCircle(i10, i10, f10, paint);
        }
        int i12 = this.f42222d;
        canvas.drawCircle(i12, i12, f10, this.f42223e);
    }

    @Override // android.view.View
    public final void onMeasure(int i10, int i11) {
        super.onMeasure(i10, i11);
        int i12 = this.f42222d * 2;
        setMeasuredDimension(i12, i12);
    }

    public void setColor(int i10) {
        this.f42220b = i10;
        a();
    }

    public void setRadius(int i10) {
        this.f42222d = i10;
        invalidate();
    }

    public void setStroke(int i10) {
        this.f42219a = i10;
        a();
        invalidate();
    }

    public CircleView(Context context, AttributeSet attributeSet) {
        this(context, attributeSet, 0);
    }

    public CircleView(Context context, AttributeSet attributeSet, int i10) {
        super(context, attributeSet, i10);
        TypedArray typedArrayObtainStyledAttributes = context.obtainStyledAttributes(attributeSet, P0.f38139c, i10, 0);
        Resources resources = getResources();
        this.f42222d = typedArrayObtainStyledAttributes.getDimensionPixelSize(2, resources.getDimensionPixelSize(R.dimen.default_circle_radius));
        this.f42219a = typedArrayObtainStyledAttributes.getDimensionPixelSize(4, 0);
        this.f42220b = typedArrayObtainStyledAttributes.getColor(1, resources.getColor(R.color.default_circle_color));
        this.f42221c = typedArrayObtainStyledAttributes.getColor(0, resources.getColor(android.R.color.transparent));
        typedArrayObtainStyledAttributes.recycle();
        a();
    }
}
