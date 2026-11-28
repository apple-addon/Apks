package com.apple.android.music.common.views;

import android.R;
import android.content.Context;
import android.content.res.TypedArray;
import android.graphics.Canvas;
import android.graphics.Color;
import android.graphics.Paint;
import android.util.AttributeSet;
import android.util.TypedValue;
import android.view.View;
import android.widget.LinearLayout;
import com.apple.android.music.P0;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
public final class r0 extends LinearLayout {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final int f42648a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final Paint f42649b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final int f42650c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final Paint f42651d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final Paint f42652e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final float f42653f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public int f42654g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public float f42655h;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public q0.c f42656j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public final a f42657k;

    /* JADX INFO: compiled from: MusicApp */
    public static class a implements q0.c {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public int[] f42658a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public int[] f42659b;

        @Override // com.apple.android.music.common.views.q0.c
        public final int a(int i10) {
            int[] iArr = this.f42658a;
            return iArr[i10 % iArr.length];
        }

        @Override // com.apple.android.music.common.views.q0.c
        public final int b(int i10) {
            int[] iArr = this.f42659b;
            return iArr[i10 % iArr.length];
        }
    }

    public r0(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
        setWillNotDraw(false);
        float f10 = getResources().getDisplayMetrics().density;
        TypedValue typedValue = new TypedValue();
        context.getTheme().resolveAttribute(R.attr.colorForeground, typedValue, true);
        int i10 = typedValue.data;
        int iArgb = Color.argb(38, Color.red(i10), Color.green(i10), Color.blue(i10));
        a aVar = new a();
        this.f42657k = aVar;
        aVar.f42658a = new int[]{-13388315};
        aVar.f42659b = new int[]{Color.argb(32, Color.red(i10), Color.green(i10), Color.blue(i10))};
        int i11 = (int) (1.0f * f10);
        this.f42648a = i11;
        Paint paint = new Paint();
        this.f42649b = paint;
        paint.setColor(iArgb);
        this.f42650c = (int) (f10 * 2.0f);
        if (attributeSet != null) {
            TypedArray typedArrayObtainStyledAttributes = context.obtainStyledAttributes(attributeSet, P0.f38155t);
            this.f42650c = (int) typedArrayObtainStyledAttributes.getDimension(0, 2.0f);
            typedArrayObtainStyledAttributes.recycle();
        }
        Paint paint2 = new Paint();
        this.f42651d = paint2;
        paint2.setStrokeWidth(this.f42650c);
        this.f42653f = 0.5f;
        Paint paint3 = new Paint();
        this.f42652e = paint3;
        paint3.setStrokeWidth(i11);
    }

    @Override // android.widget.LinearLayout, android.view.View
    public final void onDraw(Canvas canvas) {
        int height = getHeight();
        int childCount = getChildCount();
        float f10 = height;
        int iMin = (int) (Math.min(Math.max(0.0f, this.f42653f), 1.0f) * f10);
        q0.c cVar = this.f42656j;
        if (cVar == null) {
            cVar = this.f42657k;
        }
        q0.c cVar2 = cVar;
        if (childCount > 0) {
            View childAt = getChildAt(this.f42654g);
            int left = childAt.getLeft();
            int right = childAt.getRight();
            int iA = cVar2.a(this.f42654g);
            if (this.f42655h > 0.0f && this.f42654g < getChildCount() - 1) {
                int iA2 = cVar2.a(this.f42654g + 1);
                if (iA != iA2) {
                    float f11 = this.f42655h;
                    float f12 = 1.0f - f11;
                    iA = Color.rgb((int) ((Color.red(iA) * f12) + (Color.red(iA2) * f11)), (int) ((Color.green(iA) * f12) + (Color.green(iA2) * f11)), (int) ((Color.blue(iA) * f12) + (Color.blue(iA2) * f11)));
                }
                View childAt2 = getChildAt(this.f42654g + 1);
                float left2 = this.f42655h * childAt2.getLeft();
                float f13 = this.f42655h;
                left = (int) (((1.0f - f13) * left) + left2);
                right = (int) (((1.0f - this.f42655h) * right) + (f13 * childAt2.getRight()));
            }
            Paint paint = this.f42651d;
            paint.setColor(iA);
            canvas.drawRect(left, height - this.f42650c, right, f10, paint);
        }
        canvas.drawRect(0.0f, height - this.f42648a, getWidth(), f10, this.f42649b);
        int i10 = (height - iMin) / 2;
        for (int i11 = 0; i11 < childCount - 1; i11++) {
            View childAt3 = getChildAt(i11);
            Paint paint2 = this.f42652e;
            paint2.setColor(cVar2.b(i11));
            canvas.drawLine(childAt3.getRight(), i10, childAt3.getRight(), i10 + iMin, paint2);
        }
    }
}
