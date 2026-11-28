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
import com.google.android.exoplayer2.C16311C;
import java.util.Arrays;
import p472We.C7477a;
import p742l2.C20117a;
import p943x2.C24861E;
import p943x2.C24879a;
import p956xf.C25116c;
import p965y2.C25281j;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
class ClockFaceView extends C17696a implements ClockHandView.InterfaceC17694a {

    /* JADX INFO: renamed from: a0 */
    public final ClockHandView f56780a0;

    /* JADX INFO: renamed from: b0 */
    public final Rect f56781b0;

    /* JADX INFO: renamed from: c0 */
    public final RectF f56782c0;

    /* JADX INFO: renamed from: d0 */
    public final Rect f56783d0;

    /* JADX INFO: renamed from: e0 */
    public final SparseArray<TextView> f56784e0;

    /* JADX INFO: renamed from: f0 */
    public final C17693b f56785f0;

    /* JADX INFO: renamed from: g0 */
    public final int[] f56786g0;

    /* JADX INFO: renamed from: h0 */
    public final float[] f56787h0;

    /* JADX INFO: renamed from: i0 */
    public final int f56788i0;

    /* JADX INFO: renamed from: j0 */
    public final int f56789j0;

    /* JADX INFO: renamed from: k0 */
    public final int f56790k0;

    /* JADX INFO: renamed from: l0 */
    public final int f56791l0;

    /* JADX INFO: renamed from: m0 */
    public final String[] f56792m0;

    /* JADX INFO: renamed from: n0 */
    public float f56793n0;

    /* JADX INFO: renamed from: o0 */
    public final ColorStateList f56794o0;

    /* JADX INFO: renamed from: com.google.android.material.timepicker.ClockFaceView$a */
    /* JADX INFO: compiled from: MusicApp */
    public final class ViewTreeObserverOnPreDrawListenerC17692a implements ViewTreeObserver.OnPreDrawListener {
        public ViewTreeObserverOnPreDrawListenerC17692a() {
        }

        @Override // android.view.ViewTreeObserver.OnPreDrawListener
        public final boolean onPreDraw() {
            ClockFaceView clockFaceView = ClockFaceView.this;
            if (!clockFaceView.isShown()) {
                return true;
            }
            clockFaceView.getViewTreeObserver().removeOnPreDrawListener(this);
            int height = ((clockFaceView.getHeight() / 2) - clockFaceView.f56780a0.f56800d) - clockFaceView.f56788i0;
            if (height != clockFaceView.f56814V) {
                clockFaceView.f56814V = height;
                clockFaceView.mo22584q();
                int i10 = clockFaceView.f56814V;
                ClockHandView clockHandView = clockFaceView.f56780a0;
                clockHandView.f56808x = i10;
                clockHandView.invalidate();
            }
            return true;
        }
    }

    /* JADX INFO: renamed from: com.google.android.material.timepicker.ClockFaceView$b */
    /* JADX INFO: compiled from: MusicApp */
    public final class C17693b extends C24879a {
        public C17693b() {
        }

        @Override // p943x2.C24879a
        /* JADX INFO: renamed from: d */
        public final void mo1513d(View view, C25281j c25281j) {
            View.AccessibilityDelegate accessibilityDelegate = this.f84688a;
            AccessibilityNodeInfo accessibilityNodeInfo = c25281j.f86683a;
            accessibilityDelegate.onInitializeAccessibilityNodeInfo(view, accessibilityNodeInfo);
            int iIntValue = ((Integer) view.getTag(R.id.material_value_index)).intValue();
            if (iIntValue > 0) {
                accessibilityNodeInfo.setTraversalAfter(ClockFaceView.this.f56784e0.get(iIntValue - 1));
            }
            c25281j.m31344j(C25281j.e.m31356a(0, 1, iIntValue, 1, false, view.isSelected()));
            accessibilityNodeInfo.setClickable(true);
            c25281j.m31337b(C25281j.a.f86688g);
        }

        @Override // p943x2.C24879a
        /* JADX INFO: renamed from: g */
        public final boolean mo1514g(View view, int i10, Bundle bundle) {
            if (i10 != 16) {
                return super.mo1514g(view, i10, bundle);
            }
            long jUptimeMillis = SystemClock.uptimeMillis();
            ClockFaceView clockFaceView = ClockFaceView.this;
            view.getHitRect(clockFaceView.f56781b0);
            float fCenterX = clockFaceView.f56781b0.centerX();
            float fCenterY = clockFaceView.f56781b0.centerY();
            clockFaceView.f56780a0.onTouchEvent(MotionEvent.obtain(jUptimeMillis, jUptimeMillis, 0, fCenterX, fCenterY, 0));
            clockFaceView.f56780a0.onTouchEvent(MotionEvent.obtain(jUptimeMillis, jUptimeMillis, 1, fCenterX, fCenterY, 0));
            return true;
        }
    }

    public ClockFaceView(Context context, AttributeSet attributeSet) {
        super(context, attributeSet, R.attr.materialClockStyle);
        this.f56781b0 = new Rect();
        this.f56782c0 = new RectF();
        this.f56783d0 = new Rect();
        SparseArray<TextView> sparseArray = new SparseArray<>();
        this.f56784e0 = sparseArray;
        this.f56787h0 = new float[]{0.0f, 0.9f, 1.0f};
        TypedArray typedArrayObtainStyledAttributes = context.obtainStyledAttributes(attributeSet, C7477a.f25378l, R.attr.materialClockStyle, R.style.Widget_MaterialComponents_TimePicker_Clock);
        Resources resources = getResources();
        ColorStateList colorStateListM31232a = C25116c.m31232a(context, typedArrayObtainStyledAttributes, 1);
        this.f56794o0 = colorStateListM31232a;
        LayoutInflater.from(context).inflate(R.layout.material_clockface_view, (ViewGroup) this, true);
        ClockHandView clockHandView = (ClockHandView) findViewById(R.id.material_clock_hand);
        this.f56780a0 = clockHandView;
        this.f56788i0 = resources.getDimensionPixelSize(R.dimen.material_clock_hand_padding);
        int colorForState = colorStateListM31232a.getColorForState(new int[]{android.R.attr.state_selected}, colorStateListM31232a.getDefaultColor());
        this.f56786g0 = new int[]{colorForState, colorForState, colorStateListM31232a.getDefaultColor()};
        clockHandView.f56799c.add(this);
        int defaultColor = C20117a.m26662b(context, R.color.material_timepicker_clockface).getDefaultColor();
        ColorStateList colorStateListM31232a2 = C25116c.m31232a(context, typedArrayObtainStyledAttributes, 0);
        setBackgroundColor(colorStateListM31232a2 != null ? colorStateListM31232a2.getDefaultColor() : defaultColor);
        getViewTreeObserver().addOnPreDrawListener(new ViewTreeObserverOnPreDrawListenerC17692a());
        setFocusable(true);
        typedArrayObtainStyledAttributes.recycle();
        this.f56785f0 = new C17693b();
        String[] strArr = new String[12];
        Arrays.fill(strArr, "");
        this.f56792m0 = strArr;
        LayoutInflater layoutInflaterFrom = LayoutInflater.from(getContext());
        int size = sparseArray.size();
        boolean z10 = false;
        for (int i10 = 0; i10 < Math.max(this.f56792m0.length, size); i10++) {
            TextView textView = sparseArray.get(i10);
            if (i10 >= this.f56792m0.length) {
                removeView(textView);
                sparseArray.remove(i10);
            } else {
                if (textView == null) {
                    textView = (TextView) layoutInflaterFrom.inflate(R.layout.material_clockface_textview, (ViewGroup) this, false);
                    sparseArray.put(i10, textView);
                    addView(textView);
                }
                textView.setText(this.f56792m0[i10]);
                textView.setTag(R.id.material_value_index, Integer.valueOf(i10));
                int i11 = (i10 / 12) + 1;
                textView.setTag(R.id.material_clock_level, Integer.valueOf(i11));
                z10 = i11 > 1 ? true : z10;
                C24861E.m30926k(textView, this.f56785f0);
                textView.setTextColor(this.f56794o0);
            }
        }
        ClockHandView clockHandView2 = this.f56780a0;
        if (clockHandView2.f56798b && !z10) {
            clockHandView2.f56809y = 1;
        }
        clockHandView2.f56798b = z10;
        clockHandView2.invalidate();
        this.f56789j0 = resources.getDimensionPixelSize(R.dimen.material_time_picker_minimum_screen_height);
        this.f56790k0 = resources.getDimensionPixelSize(R.dimen.material_time_picker_minimum_screen_width);
        this.f56791l0 = resources.getDimensionPixelSize(R.dimen.material_clock_size);
    }

    @Override // com.google.android.material.timepicker.ClockHandView.InterfaceC17694a
    /* JADX INFO: renamed from: a */
    public final void mo22583a(float f10) {
        if (Math.abs(this.f56793n0 - f10) > 0.001f) {
            this.f56793n0 = f10;
            m22585r();
        }
    }

    @Override // android.view.View
    public final void onInitializeAccessibilityNodeInfo(AccessibilityNodeInfo accessibilityNodeInfo) {
        super.onInitializeAccessibilityNodeInfo(accessibilityNodeInfo);
        accessibilityNodeInfo.setCollectionInfo(C25281j.d.m31355a(1, this.f56792m0.length, 1).f86704a);
    }

    @Override // androidx.constraintlayout.widget.ConstraintLayout, android.view.ViewGroup, android.view.View
    public final void onLayout(boolean z10, int i10, int i11, int i12, int i13) {
        super.onLayout(z10, i10, i11, i12, i13);
        m22585r();
    }

    @Override // androidx.constraintlayout.widget.ConstraintLayout, android.view.View
    public final void onMeasure(int i10, int i11) {
        DisplayMetrics displayMetrics = getResources().getDisplayMetrics();
        int iMax = (int) (this.f56791l0 / Math.max(Math.max(this.f56789j0 / displayMetrics.heightPixels, this.f56790k0 / displayMetrics.widthPixels), 1.0f));
        int iMakeMeasureSpec = View.MeasureSpec.makeMeasureSpec(iMax, C16311C.BUFFER_FLAG_ENCRYPTED);
        setMeasuredDimension(iMax, iMax);
        super.onMeasure(iMakeMeasureSpec, iMakeMeasureSpec);
    }

    @Override // com.google.android.material.timepicker.C17696a
    /* JADX INFO: renamed from: q */
    public final void mo22584q() {
        super.mo22584q();
        int i10 = 0;
        while (true) {
            SparseArray<TextView> sparseArray = this.f56784e0;
            if (i10 >= sparseArray.size()) {
                return;
            }
            sparseArray.get(i10).setVisibility(0);
            i10++;
        }
    }

    /* JADX INFO: renamed from: r */
    public final void m22585r() {
        SparseArray<TextView> sparseArray;
        RectF rectF;
        Rect rect;
        RectF rectF2 = this.f56780a0.f56803g;
        float f10 = Float.MAX_VALUE;
        TextView textView = null;
        int i10 = 0;
        while (true) {
            sparseArray = this.f56784e0;
            int size = sparseArray.size();
            rectF = this.f56782c0;
            rect = this.f56781b0;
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
                Rect rect2 = this.f56783d0;
                textView3.getLineBounds(0, rect2);
                rectF.inset(rect2.left, rect2.top);
                textView3.getPaint().setShader(RectF.intersects(rectF2, rectF) ? new RadialGradient(rectF2.centerX() - rectF.left, rectF2.centerY() - rectF.top, 0.5f * rectF2.width(), this.f56786g0, this.f56787h0, Shader.TileMode.CLAMP) : null);
                textView3.invalidate();
            }
        }
    }
}
