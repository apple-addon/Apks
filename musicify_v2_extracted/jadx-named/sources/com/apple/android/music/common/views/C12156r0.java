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
import com.apple.android.music.C10587P0;

/* JADX INFO: renamed from: com.apple.android.music.common.views.r0 */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
public final class C12156r0 extends LinearLayout {

    /* JADX INFO: renamed from: a */
    public final int f43854a;

    /* JADX INFO: renamed from: b */
    public final Paint f43855b;

    /* JADX INFO: renamed from: c */
    public final int f43856c;

    /* JADX INFO: renamed from: d */
    public final Paint f43857d;

    /* JADX INFO: renamed from: e */
    public final Paint f43858e;

    /* JADX INFO: renamed from: f */
    public final float f43859f;

    /* JADX INFO: renamed from: g */
    public int f43860g;

    /* JADX INFO: renamed from: h */
    public float f43861h;

    /* JADX INFO: renamed from: j */
    public C12154q0.c f43862j;

    /* JADX INFO: renamed from: k */
    public final a f43863k;

    /* JADX INFO: renamed from: com.apple.android.music.common.views.r0$a */
    /* JADX INFO: compiled from: MusicApp */
    public static class a implements C12154q0.c {

        /* JADX INFO: renamed from: a */
        public int[] f43864a;

        /* JADX INFO: renamed from: b */
        public int[] f43865b;

        @Override // com.apple.android.music.common.views.C12154q0.c
        /* JADX INFO: renamed from: a */
        public final int mo16202a(int i10) {
            int[] iArr = this.f43864a;
            return iArr[i10 % iArr.length];
        }

        @Override // com.apple.android.music.common.views.C12154q0.c
        /* JADX INFO: renamed from: b */
        public final int mo16203b(int i10) {
            int[] iArr = this.f43865b;
            return iArr[i10 % iArr.length];
        }
    }

    public C12156r0(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
        setWillNotDraw(false);
        float f10 = getResources().getDisplayMetrics().density;
        TypedValue typedValue = new TypedValue();
        context.getTheme().resolveAttribute(R.attr.colorForeground, typedValue, true);
        int i10 = typedValue.data;
        int iArgb = Color.argb(38, Color.red(i10), Color.green(i10), Color.blue(i10));
        a aVar = new a();
        this.f43863k = aVar;
        aVar.f43864a = new int[]{-13388315};
        aVar.f43865b = new int[]{Color.argb(32, Color.red(i10), Color.green(i10), Color.blue(i10))};
        int i11 = (int) (1.0f * f10);
        this.f43854a = i11;
        Paint paint = new Paint();
        this.f43855b = paint;
        paint.setColor(iArgb);
        this.f43856c = (int) (f10 * 2.0f);
        if (attributeSet != null) {
            TypedArray typedArrayObtainStyledAttributes = context.obtainStyledAttributes(attributeSet, C10587P0.f38781t);
            this.f43856c = (int) typedArrayObtainStyledAttributes.getDimension(0, 2.0f);
            typedArrayObtainStyledAttributes.recycle();
        }
        Paint paint2 = new Paint();
        this.f43857d = paint2;
        paint2.setStrokeWidth(this.f43856c);
        this.f43859f = 0.5f;
        Paint paint3 = new Paint();
        this.f43858e = paint3;
        paint3.setStrokeWidth(i11);
    }

    @Override // android.widget.LinearLayout, android.view.View
    public final void onDraw(Canvas canvas) {
        int height = getHeight();
        int childCount = getChildCount();
        float f10 = height;
        int iMin = (int) (Math.min(Math.max(0.0f, this.f43859f), 1.0f) * f10);
        C12154q0.c cVar = this.f43862j;
        if (cVar == null) {
            cVar = this.f43863k;
        }
        C12154q0.c cVar2 = cVar;
        if (childCount > 0) {
            View childAt = getChildAt(this.f43860g);
            int left = childAt.getLeft();
            int right = childAt.getRight();
            int iMo16202a = cVar2.mo16202a(this.f43860g);
            if (this.f43861h > 0.0f && this.f43860g < getChildCount() - 1) {
                int iMo16202a2 = cVar2.mo16202a(this.f43860g + 1);
                if (iMo16202a != iMo16202a2) {
                    float f11 = this.f43861h;
                    float f12 = 1.0f - f11;
                    iMo16202a = Color.rgb((int) ((Color.red(iMo16202a) * f12) + (Color.red(iMo16202a2) * f11)), (int) ((Color.green(iMo16202a) * f12) + (Color.green(iMo16202a2) * f11)), (int) ((Color.blue(iMo16202a) * f12) + (Color.blue(iMo16202a2) * f11)));
                }
                View childAt2 = getChildAt(this.f43860g + 1);
                float left2 = this.f43861h * childAt2.getLeft();
                float f13 = this.f43861h;
                left = (int) (((1.0f - f13) * left) + left2);
                right = (int) (((1.0f - this.f43861h) * right) + (f13 * childAt2.getRight()));
            }
            Paint paint = this.f43857d;
            paint.setColor(iMo16202a);
            canvas.drawRect(left, height - this.f43856c, right, f10, paint);
        }
        canvas.drawRect(0.0f, height - this.f43854a, getWidth(), f10, this.f43855b);
        int i10 = (height - iMin) / 2;
        for (int i11 = 0; i11 < childCount - 1; i11++) {
            View childAt3 = getChildAt(i11);
            Paint paint2 = this.f43858e;
            paint2.setColor(cVar2.mo16203b(i11));
            canvas.drawLine(childAt3.getRight(), i10, childAt3.getRight(), i10 + iMin, paint2);
        }
    }
}
