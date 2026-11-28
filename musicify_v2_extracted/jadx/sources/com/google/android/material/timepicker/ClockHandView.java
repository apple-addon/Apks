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
import com.apple.android.music.playback.BR;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.WeakHashMap;
import p242la.C5335f0;
import p365rf.A;
import p404tf.k;
import p468x2.E;
import p468x2.Q;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
class ClockHandView extends View {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final ValueAnimator f55325a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public boolean f55326b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final ArrayList f55327c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final int f55328d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final float f55329e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final Paint f55330f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final RectF f55331g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final int f55332h;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public float f55333j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public boolean f55334k;
    public double l;

    /* JADX INFO: renamed from: x, reason: collision with root package name */
    public int f55335x;

    /* JADX INFO: renamed from: y, reason: collision with root package name */
    public int f55336y;

    /* JADX INFO: compiled from: MusicApp */
    public interface a {
        void a(float f10);
    }

    public ClockHandView(Context context, AttributeSet attributeSet) {
        super(context, attributeSet, R.attr.materialClockStyle);
        this.f55325a = new ValueAnimator();
        this.f55327c = new ArrayList();
        Paint paint = new Paint();
        this.f55330f = paint;
        this.f55331g = new RectF();
        this.f55336y = 1;
        TypedArray typedArrayObtainStyledAttributes = context.obtainStyledAttributes(attributeSet, We.a.f25043m, R.attr.materialClockStyle, R.style.Widget_MaterialComponents_TimePicker_Clock);
        k.c(context, R.attr.motionDurationLong2, 200);
        k.d(context, R.attr.motionEasingEmphasizedInterpolator, Xe.b.f26356b);
        this.f55335x = typedArrayObtainStyledAttributes.getDimensionPixelSize(1, 0);
        this.f55328d = typedArrayObtainStyledAttributes.getDimensionPixelSize(2, 0);
        Resources resources = getResources();
        this.f55332h = resources.getDimensionPixelSize(R.dimen.material_clock_hand_stroke_width);
        this.f55329e = resources.getDimensionPixelSize(R.dimen.material_clock_hand_center_dot_radius);
        int color = typedArrayObtainStyledAttributes.getColor(0, 0);
        paint.setAntiAlias(true);
        paint.setColor(color);
        b(0.0f);
        ViewConfiguration.get(context).getScaledTouchSlop();
        WeakHashMap<View, Q> weakHashMap = E.f82782a;
        setImportantForAccessibility(2);
        typedArrayObtainStyledAttributes.recycle();
    }

    public final int a(int i10) {
        int i11 = this.f55335x;
        return i10 == 2 ? Math.round(i11 * 0.66f) : i11;
    }

    public final void b(float f10) {
        ValueAnimator valueAnimator = this.f55325a;
        if (valueAnimator != null) {
            valueAnimator.cancel();
        }
        float f11 = f10 % 360.0f;
        this.f55333j = f11;
        this.l = Math.toRadians(f11 - 90.0f);
        int height = getHeight() / 2;
        int width = getWidth() / 2;
        float fA = a(this.f55336y);
        float fCos = (((float) Math.cos(this.l)) * fA) + width;
        float fSin = (fA * ((float) Math.sin(this.l))) + height;
        float f12 = this.f55328d;
        this.f55331g.set(fCos - f12, fSin - f12, fCos + f12, fSin + f12);
        Iterator it = this.f55327c.iterator();
        while (it.hasNext()) {
            ((a) it.next()).a(f11);
        }
        invalidate();
    }

    @Override // android.view.View
    public final void onDraw(Canvas canvas) {
        super.onDraw(canvas);
        int height = getHeight() / 2;
        int width = getWidth() / 2;
        int iA = a(this.f55336y);
        float f10 = width;
        float f11 = iA;
        float fCos = (((float) Math.cos(this.l)) * f11) + f10;
        float f12 = height;
        float fSin = (f11 * ((float) Math.sin(this.l))) + f12;
        Paint paint = this.f55330f;
        paint.setStrokeWidth(0.0f);
        int i10 = this.f55328d;
        canvas.drawCircle(fCos, fSin, i10, paint);
        double dSin = Math.sin(this.l);
        double d10 = iA - i10;
        paint.setStrokeWidth(this.f55332h);
        canvas.drawLine(f10, f12, width + ((int) (Math.cos(this.l) * d10)), height + ((int) (d10 * dSin)), paint);
        canvas.drawCircle(f10, f12, this.f55329e, paint);
    }

    @Override // android.view.View
    public final void onLayout(boolean z10, int i10, int i11, int i12, int i13) {
        super.onLayout(z10, i10, i11, i12, i13);
        if (this.f55325a.isRunning()) {
            return;
        }
        b(this.f55333j);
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
            this.f55334k = false;
            z10 = true;
            z11 = false;
        } else if (actionMasked == 1 || actionMasked == 2) {
            z11 = this.f55334k;
            if (this.f55326b) {
                this.f55336y = C5335f0.p((float) (getWidth() / 2), (float) (getHeight() / 2), x10, y10) <= ((float) a(2)) + A.c(getContext(), 12) ? 2 : 1;
            }
            z10 = false;
        } else {
            z11 = false;
            z10 = false;
        }
        boolean z13 = this.f55334k;
        int degrees = (int) Math.toDegrees(Math.atan2(y10 - (getHeight() / 2), x10 - (getWidth() / 2)));
        int i10 = degrees + 90;
        if (i10 < 0) {
            i10 = degrees + BR.trackProfileOwner;
        }
        float f10 = i10;
        boolean z14 = this.f55333j != f10;
        if (z10 && z14) {
            z12 = true;
        } else if (z14 || z11) {
            b(f10);
            z12 = true;
        }
        this.f55334k = z13 | z12;
        return true;
    }
}
