package com.google.android.material.timepicker;

import android.content.Context;
import android.content.res.ColorStateList;
import android.content.res.Resources;
import android.content.res.TypedArray;
import android.graphics.RadialGradient;
import android.graphics.Rect;
import android.graphics.RectF;
import android.graphics.Shader;
import android.os.Bundle;
import android.os.SystemClock;
import android.util.AttributeSet;
import android.util.DisplayMetrics;
import android.util.SparseArray;
import android.view.LayoutInflater;
import android.view.MotionEvent;
import android.view.View;
import android.view.ViewGroup;
import android.view.ViewTreeObserver;
import android.view.accessibility.AccessibilityNodeInfo;
import android.widget.TextView;
import com.apple.android.music.R;
import com.google.android.exoplayer2.C;
import java.util.Arrays;
import p468x2.C6757a;
import p468x2.E;
import p488y2.j;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
class ClockFaceView extends com.google.android.material.timepicker.a implements ClockHandView.a {

    /* JADX INFO: renamed from: a0, reason: collision with root package name */
    public final ClockHandView f55308a0;

    /* JADX INFO: renamed from: b0, reason: collision with root package name */
    public final Rect f55309b0;

    /* JADX INFO: renamed from: c0, reason: collision with root package name */
    public final RectF f55310c0;

    /* JADX INFO: renamed from: d0, reason: collision with root package name */
    public final Rect f55311d0;

    /* JADX INFO: renamed from: e0, reason: collision with root package name */
    public final SparseArray<TextView> f55312e0;

    /* JADX INFO: renamed from: f0, reason: collision with root package name */
    public final b f55313f0;

    /* JADX INFO: renamed from: g0, reason: collision with root package name */
    public final int[] f55314g0;

    /* JADX INFO: renamed from: h0, reason: collision with root package name */
    public final float[] f55315h0;

    /* JADX INFO: renamed from: i0, reason: collision with root package name */
    public final int f55316i0;

    /* JADX INFO: renamed from: j0, reason: collision with root package name */
    public final int f55317j0;

    /* JADX INFO: renamed from: k0, reason: collision with root package name */
    public final int f55318k0;

    /* JADX INFO: renamed from: l0, reason: collision with root package name */
    public final int f55319l0;

    /* JADX INFO: renamed from: m0, reason: collision with root package name */
    public final String[] f55320m0;

    /* JADX INFO: renamed from: n0, reason: collision with root package name */
    public float f55321n0;

    /* JADX INFO: renamed from: o0, reason: collision with root package name */
    public final ColorStateList f55322o0;

    /* JADX INFO: compiled from: MusicApp */
    public final class a implements ViewTreeObserver.OnPreDrawListener {
        public a() {
        }

        @Override // android.view.ViewTreeObserver.OnPreDrawListener
        public final boolean onPreDraw() {
            ClockFaceView clockFaceView = ClockFaceView.this;
            if (!clockFaceView.isShown()) {
                return true;
            }
            clockFaceView.getViewTreeObserver().removeOnPreDrawListener(this);
            int height = ((clockFaceView.getHeight() / 2) - clockFaceView.f55308a0.f55328d) - clockFaceView.f55316i0;
            if (height != clockFaceView.f55341V) {
                clockFaceView.f55341V = height;
                clockFaceView.q();
                int i10 = clockFaceView.f55341V;
                ClockHandView clockHandView = clockFaceView.f55308a0;
                clockHandView.f55335x = i10;
                clockHandView.invalidate();
            }
            return true;
        }
    }

    /* JADX INFO: compiled from: MusicApp */
    public final class b extends C6757a {
        public b() {
        }

        @Override // p468x2.C6757a
        public final void d(View view, j jVar) {
            View.AccessibilityDelegate accessibilityDelegate = this.f82839a;
            AccessibilityNodeInfo accessibilityNodeInfo = jVar.f84798a;
            accessibilityDelegate.onInitializeAccessibilityNodeInfo(view, accessibilityNodeInfo);
            int iIntValue = ((Integer) view.getTag(R.id.material_value_index)).intValue();
            if (iIntValue > 0) {
                accessibilityNodeInfo.setTraversalAfter(ClockFaceView.this.f55312e0.get(iIntValue - 1));
            }
            jVar.j(j.e.a(0, 1, iIntValue, 1, false, view.isSelected()));
            accessibilityNodeInfo.setClickable(true);
            jVar.b(j.a.f84803g);
        }

        @Override // p468x2.C6757a
        public final boolean g(View view, int i10, Bundle bundle) {
            if (i10 != 16) {
                return super.g(view, i10, bundle);
            }
            long jUptimeMillis = SystemClock.uptimeMillis();
            ClockFaceView clockFaceView = ClockFaceView.this;
            view.getHitRect(clockFaceView.f55309b0);
            float fCenterX = clockFaceView.f55309b0.centerX();
            float fCenterY = clockFaceView.f55309b0.centerY();
            clockFaceView.f55308a0.onTouchEvent(MotionEvent.obtain(jUptimeMillis, jUptimeMillis, 0, fCenterX, fCenterY, 0));
            clockFaceView.f55308a0.onTouchEvent(MotionEvent.obtain(jUptimeMillis, jUptimeMillis, 1, fCenterX, fCenterY, 0));
            return true;
        }
    }

    public ClockFaceView(Context context, AttributeSet attributeSet) {
        super(context, attributeSet, R.attr.materialClockStyle);
        this.f55309b0 = new Rect();
        this.f55310c0 = new RectF();
        this.f55311d0 = new Rect();
        SparseArray<TextView> sparseArray = new SparseArray<>();
        this.f55312e0 = sparseArray;
        this.f55315h0 = new float[]{0.0f, 0.9f, 1.0f};
        TypedArray typedArrayObtainStyledAttributes = context.obtainStyledAttributes(attributeSet, We.a.l, R.attr.materialClockStyle, R.style.Widget_MaterialComponents_TimePicker_Clock);
        Resources resources = getResources();
        ColorStateList colorStateListA = p480xf.c.a(context, typedArrayObtainStyledAttributes, 1);
        this.f55322o0 = colorStateListA;
        LayoutInflater.from(context).inflate(R.layout.material_clockface_view, (ViewGroup) this, true);
        ClockHandView clockHandView = (ClockHandView) findViewById(R.id.material_clock_hand);
        this.f55308a0 = clockHandView;
        this.f55316i0 = resources.getDimensionPixelSize(R.dimen.material_clock_hand_padding);
        int colorForState = colorStateListA.getColorForState(new int[]{android.R.attr.state_selected}, colorStateListA.getDefaultColor());
        this.f55314g0 = new int[]{colorForState, colorForState, colorStateListA.getDefaultColor()};
        clockHandView.f55327c.add(this);
        int defaultColor = p235l2.a.b(context, R.color.material_timepicker_clockface).getDefaultColor();
        ColorStateList colorStateListA2 = p480xf.c.a(context, typedArrayObtainStyledAttributes, 0);
        setBackgroundColor(colorStateListA2 != null ? colorStateListA2.getDefaultColor() : defaultColor);
        getViewTreeObserver().addOnPreDrawListener(new a());
        setFocusable(true);
        typedArrayObtainStyledAttributes.recycle();
        this.f55313f0 = new b();
        String[] strArr = new String[12];
        Arrays.fill(strArr, "");
        this.f55320m0 = strArr;
        LayoutInflater layoutInflaterFrom = LayoutInflater.from(getContext());
        int size = sparseArray.size();
        boolean z10 = false;
        for (int i10 = 0; i10 < Math.max(this.f55320m0.length, size); i10++) {
            TextView textView = sparseArray.get(i10);
            if (i10 >= this.f55320m0.length) {
                removeView(textView);
                sparseArray.remove(i10);
            } else {
                if (textView == null) {
                    textView = (TextView) layoutInflaterFrom.inflate(R.layout.material_clockface_textview, (ViewGroup) this, false);
                    sparseArray.put(i10, textView);
                    addView(textView);
                }
                textView.setText(this.f55320m0[i10]);
                textView.setTag(R.id.material_value_index, Integer.valueOf(i10));
                int i11 = (i10 / 12) + 1;
                textView.setTag(R.id.material_clock_level, Integer.valueOf(i11));
                z10 = i11 > 1 ? true : z10;
                E.k(textView, this.f55313f0);
                textView.setTextColor(this.f55322o0);
            }
        }
        ClockHandView clockHandView2 = this.f55308a0;
        if (clockHandView2.f55326b && !z10) {
            clockHandView2.f55336y = 1;
        }
        clockHandView2.f55326b = z10;
        clockHandView2.invalidate();
        this.f55317j0 = resources.getDimensionPixelSize(R.dimen.material_time_picker_minimum_screen_height);
        this.f55318k0 = resources.getDimensionPixelSize(R.dimen.material_time_picker_minimum_screen_width);
        this.f55319l0 = resources.getDimensionPixelSize(R.dimen.material_clock_size);
    }

    @Override // com.google.android.material.timepicker.ClockHandView.a
    public final void a(float f10) {
        if (Math.abs(this.f55321n0 - f10) > 0.001f) {
            this.f55321n0 = f10;
            r();
        }
    }

    @Override // android.view.View
    public final void onInitializeAccessibilityNodeInfo(AccessibilityNodeInfo accessibilityNodeInfo) {
        super.onInitializeAccessibilityNodeInfo(accessibilityNodeInfo);
        accessibilityNodeInfo.setCollectionInfo(j.d.a(1, this.f55320m0.length, 1).f84818a);
    }

    @Override // androidx.constraintlayout.widget.ConstraintLayout, android.view.ViewGroup, android.view.View
    public final void onLayout(boolean z10, int i10, int i11, int i12, int i13) {
        super.onLayout(z10, i10, i11, i12, i13);
        r();
    }

    @Override // androidx.constraintlayout.widget.ConstraintLayout, android.view.View
    public final void onMeasure(int i10, int i11) {
        DisplayMetrics displayMetrics = getResources().getDisplayMetrics();
        int iMax = (int) (this.f55319l0 / Math.max(Math.max(this.f55317j0 / displayMetrics.heightPixels, this.f55318k0 / displayMetrics.widthPixels), 1.0f));
        int iMakeMeasureSpec = View.MeasureSpec.makeMeasureSpec(iMax, C.BUFFER_FLAG_ENCRYPTED);
        setMeasuredDimension(iMax, iMax);
        super.onMeasure(iMakeMeasureSpec, iMakeMeasureSpec);
    }

    @Override // com.google.android.material.timepicker.a
    public final void q() {
        super.q();
        int i10 = 0;
        while (true) {
            SparseArray<TextView> sparseArray = this.f55312e0;
            if (i10 >= sparseArray.size()) {
                return;
            }
            sparseArray.get(i10).setVisibility(0);
            i10++;
        }
    }

    public final void r() {
        SparseArray<TextView> sparseArray;
        RectF rectF;
        Rect rect;
        RectF rectF2 = this.f55308a0.f55331g;
        float f10 = Float.MAX_VALUE;
        TextView textView = null;
        int i10 = 0;
        while (true) {
            sparseArray = this.f55312e0;
            int size = sparseArray.size();
            rectF = this.f55310c0;
            rect = this.f55309b0;
            if (i10 >= size) {
                break;
            }
            TextView textView2 = sparseArray.get(i10);
            if (textView2 != null) {
                textView2.getHitRect(rect);
                rectF.set(rect);
                rectF.union(rectF2);
                float fHeight = rectF.height() * rectF.width();
                if (fHeight < f10) {
                    textView = textView2;
                    f10 = fHeight;
                }
            }
            i10++;
        }
        for (int i11 = 0; i11 < sparseArray.size(); i11++) {
            TextView textView3 = sparseArray.get(i11);
            if (textView3 != null) {
                textView3.setSelected(textView3 == textView);
                textView3.getHitRect(rect);
                rectF.set(rect);
                Rect rect2 = this.f55311d0;
                textView3.getLineBounds(0, rect2);
                rectF.inset(rect2.left, rect2.top);
                textView3.getPaint().setShader(RectF.intersects(rectF2, rectF) ? new RadialGradient(rectF2.centerX() - rectF.left, rectF2.centerY() - rectF.top, 0.5f * rectF2.width(), this.f55314g0, this.f55315h0, Shader.TileMode.CLAMP) : null);
                textView3.invalidate();
            }
        }
    }
}
