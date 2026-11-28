package com.google.android.material.timepicker;

import android.animation.ValueAnimator;
import android.annotation.SuppressLint;
import android.content.Context;
import android.content.res.Resources;
import android.content.res.TypedArray;
import android.graphics.Canvas;
import android.graphics.Paint;
import android.graphics.RectF;
import android.util.AttributeSet;
import android.view.MotionEvent;
import android.view.View;
import android.view.ViewConfiguration;
import com.apple.android.music.R;
import com.apple.android.music.playback.C13449BR;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.WeakHashMap;
import la.C20236f0;
import p472We.C7477a;
import p491Xe.C7829b;
import p855rf.C22957A;
import p943x2.C24861E;
import p943x2.C24873Q;
import tf.C23338k;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
class ClockHandView extends View {

    /* JADX INFO: renamed from: a */
    public final ValueAnimator f56797a;

    /* JADX INFO: renamed from: b */
    public boolean f56798b;

    /* JADX INFO: renamed from: c */
    public final ArrayList f56799c;

    /* JADX INFO: renamed from: d */
    public final int f56800d;

    /* JADX INFO: renamed from: e */
    public final float f56801e;

    /* JADX INFO: renamed from: f */
    public final Paint f56802f;

    /* JADX INFO: renamed from: g */
    public final RectF f56803g;

    /* JADX INFO: renamed from: h */
    public final int f56804h;

    /* JADX INFO: renamed from: j */
    public float f56805j;

    /* JADX INFO: renamed from: k */
    public boolean f56806k;

    /* JADX INFO: renamed from: l */
    public double f56807l;

    /* JADX INFO: renamed from: x */
    public int f56808x;

    /* JADX INFO: renamed from: y */
    public int f56809y;

    /* JADX INFO: renamed from: com.google.android.material.timepicker.ClockHandView$a */
    /* JADX INFO: compiled from: MusicApp */
    public interface InterfaceC17694a {
        /* JADX INFO: renamed from: a */
        void mo22583a(float f10);
    }

    public ClockHandView(Context context, AttributeSet attributeSet) {
        super(context, attributeSet, R.attr.materialClockStyle);
        this.f56797a = new ValueAnimator();
        this.f56799c = new ArrayList();
        Paint paint = new Paint();
        this.f56802f = paint;
        this.f56803g = new RectF();
        this.f56809y = 1;
        TypedArray typedArrayObtainStyledAttributes = context.obtainStyledAttributes(attributeSet, C7477a.f25379m, R.attr.materialClockStyle, R.style.Widget_MaterialComponents_TimePicker_Clock);
        C23338k.m29646c(context, R.attr.motionDurationLong2, 200);
        C23338k.m29647d(context, R.attr.motionEasingEmphasizedInterpolator, C7829b.f26709b);
        this.f56808x = typedArrayObtainStyledAttributes.getDimensionPixelSize(1, 0);
        this.f56800d = typedArrayObtainStyledAttributes.getDimensionPixelSize(2, 0);
        Resources resources = getResources();
        this.f56804h = resources.getDimensionPixelSize(R.dimen.material_clock_hand_stroke_width);
        this.f56801e = resources.getDimensionPixelSize(R.dimen.material_clock_hand_center_dot_radius);
        int color = typedArrayObtainStyledAttributes.getColor(0, 0);
        paint.setAntiAlias(true);
        paint.setColor(color);
        m22587b(0.0f);
        ViewConfiguration.get(context).getScaledTouchSlop();
        WeakHashMap<View, C24873Q> weakHashMap = C24861E.f84630a;
        setImportantForAccessibility(2);
        typedArrayObtainStyledAttributes.recycle();
    }

    /* JADX INFO: renamed from: a */
    public final int m22586a(int i10) {
        int i11 = this.f56808x;
        return i10 == 2 ? Math.round(i11 * 0.66f) : i11;
    }

    /* JADX INFO: renamed from: b */
    public final void m22587b(float f10) {
        ValueAnimator valueAnimator = this.f56797a;
        if (valueAnimator != null) {
            valueAnimator.cancel();
        }
        float f11 = f10 % 360.0f;
        this.f56805j = f11;
        this.f56807l = Math.toRadians(f11 - 90.0f);
        int height = getHeight() / 2;
        int width = getWidth() / 2;
        float fM22586a = m22586a(this.f56809y);
        float fCos = (((float) Math.cos(this.f56807l)) * fM22586a) + width;
        float fSin = (fM22586a * ((float) Math.sin(this.f56807l))) + height;
        float f12 = this.f56800d;
        this.f56803g.set(fCos - f12, fSin - f12, fCos + f12, fSin + f12);
        Iterator it = this.f56799c.iterator();
        while (it.hasNext()) {
            ((InterfaceC17694a) it.next()).mo22583a(f11);
        }
        invalidate();
    }

    @Override // android.view.View
    public final void onDraw(Canvas canvas) {
        super.onDraw(canvas);
        int height = getHeight() / 2;
        int width = getWidth() / 2;
        int iM22586a = m22586a(this.f56809y);
        float f10 = width;
        float f11 = iM22586a;
        float fCos = (((float) Math.cos(this.f56807l)) * f11) + f10;
        float f12 = height;
        float fSin = (f11 * ((float) Math.sin(this.f56807l))) + f12;
        Paint paint = this.f56802f;
        paint.setStrokeWidth(0.0f);
        int i10 = this.f56800d;
        canvas.drawCircle(fCos, fSin, i10, paint);
        double dSin = Math.sin(this.f56807l);
        double d10 = iM22586a - i10;
        paint.setStrokeWidth(this.f56804h);
        canvas.drawLine(f10, f12, width + ((int) (Math.cos(this.f56807l) * d10)), height + ((int) (d10 * dSin)), paint);
        canvas.drawCircle(f10, f12, this.f56801e, paint);
    }

    @Override // android.view.View
    public final void onLayout(boolean z10, int i10, int i11, int i12, int i13) {
        super.onLayout(z10, i10, i11, i12, i13);
        if (this.f56797a.isRunning()) {
            return;
        }
        m22587b(this.f56805j);
    }

    @Override // android.view.View
    @SuppressLint({"ClickableViewAccessibility"})
    public final boolean onTouchEvent(MotionEvent motionEvent) {
        boolean z10;
        boolean z11;
        int actionMasked = motionEvent.getActionMasked();
        float x10 = motionEvent.getX();
        float y10 = motionEvent.getY();
        boolean z12 = false;
        if (actionMasked == 0) {
            this.f56806k = false;
            z10 = true;
            z11 = false;
        } else if (actionMasked == 1 || actionMasked == 2) {
            z11 = this.f56806k;
            if (this.f56798b) {
                this.f56809y = C20236f0.m26734p((float) (getWidth() / 2), (float) (getHeight() / 2), x10, y10) <= ((float) m22586a(2)) + C22957A.m29277c(getContext(), 12) ? 2 : 1;
            }
            z10 = false;
        } else {
            z11 = false;
            z10 = false;
        }
        boolean z13 = this.f56806k;
        int degrees = (int) Math.toDegrees(Math.atan2(y10 - (getHeight() / 2), x10 - (getWidth() / 2)));
        int i10 = degrees + 90;
        if (i10 < 0) {
            i10 = degrees + C13449BR.trackProfileOwner;
        }
        float f10 = i10;
        boolean z14 = this.f56805j != f10;
        if (z10 && z14) {
            z12 = true;
        } else if (z14 || z11) {
            m22587b(f10);
            z12 = true;
        }
        this.f56806k = z13 | z12;
        return true;
    }
}
