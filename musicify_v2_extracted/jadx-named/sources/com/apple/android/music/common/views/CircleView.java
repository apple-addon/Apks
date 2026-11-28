package com.apple.android.music.common.views;

import android.content.Context;
import android.content.res.Resources;
import android.content.res.TypedArray;
import android.graphics.Canvas;
import android.graphics.Paint;
import android.util.AttributeSet;
import android.view.View;
import com.apple.android.music.C10587P0;
import com.apple.android.music.R;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
public class CircleView extends View {

    /* JADX INFO: renamed from: a */
    public int f43416a;

    /* JADX INFO: renamed from: b */
    public int f43417b;

    /* JADX INFO: renamed from: c */
    public final int f43418c;

    /* JADX INFO: renamed from: d */
    public int f43419d;

    /* JADX INFO: renamed from: e */
    public Paint f43420e;

    /* JADX INFO: renamed from: f */
    public Paint f43421f;

    public CircleView(Context context) {
        this(context, null, 0);
    }

    /* JADX INFO: renamed from: a */
    public final void m16113a() {
        Paint paint = new Paint();
        this.f43420e = paint;
        paint.setColor(this.f43417b);
        this.f43420e.setAntiAlias(true);
        if (this.f43416a > 0) {
            this.f43420e.setStrokeCap(Paint.Cap.BUTT);
            this.f43420e.setStyle(Paint.Style.STROKE);
            this.f43420e.setStrokeWidth(this.f43416a);
            Paint paint2 = new Paint();
            this.f43421f = paint2;
            paint2.setColor(this.f43418c);
            this.f43421f.setAntiAlias(true);
        }
    }

    public int getRadius() {
        return this.f43419d;
    }

    @Override // android.view.View
    public final void onDraw(Canvas canvas) {
        super.onDraw(canvas);
        int i10 = this.f43419d;
        float f10 = i10;
        int i11 = this.f43416a;
        if (i11 > 0) {
            f10 -= i11 / 2;
        }
        Paint paint = this.f43421f;
        if (paint != null) {
            canvas.drawCircle(i10, i10, f10, paint);
        }
        int i12 = this.f43419d;
        canvas.drawCircle(i12, i12, f10, this.f43420e);
    }

    @Override // android.view.View
    public final void onMeasure(int i10, int i11) {
        super.onMeasure(i10, i11);
        int i12 = this.f43419d * 2;
        setMeasuredDimension(i12, i12);
    }

    public void setColor(int i10) {
        this.f43417b = i10;
        m16113a();
    }

    public void setRadius(int i10) {
        this.f43419d = i10;
        invalidate();
    }

    public void setStroke(int i10) {
        this.f43416a = i10;
        m16113a();
        invalidate();
    }

    public CircleView(Context context, AttributeSet attributeSet) {
        this(context, attributeSet, 0);
    }

    public CircleView(Context context, AttributeSet attributeSet, int i10) {
        super(context, attributeSet, i10);
        TypedArray typedArrayObtainStyledAttributes = context.obtainStyledAttributes(attributeSet, C10587P0.f38764c, i10, 0);
        Resources resources = getResources();
        this.f43419d = typedArrayObtainStyledAttributes.getDimensionPixelSize(2, resources.getDimensionPixelSize(R.dimen.default_circle_radius));
        this.f43416a = typedArrayObtainStyledAttributes.getDimensionPixelSize(4, 0);
        this.f43417b = typedArrayObtainStyledAttributes.getColor(1, resources.getColor(R.color.default_circle_color));
        this.f43418c = typedArrayObtainStyledAttributes.getColor(0, resources.getColor(android.R.color.transparent));
        typedArrayObtainStyledAttributes.recycle();
        m16113a();
    }
}
