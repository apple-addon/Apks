package com.google.android.material.chip;

import android.R;
import android.annotation.TargetApi;
import android.content.Context;
import android.content.res.ColorStateList;
import android.graphics.Canvas;
import android.graphics.ColorFilter;
import android.graphics.Outline;
import android.graphics.Paint;
import android.graphics.Path;
import android.graphics.PointF;
import android.graphics.PorterDuff;
import android.graphics.PorterDuffColorFilter;
import android.graphics.Rect;
import android.graphics.RectF;
import android.graphics.drawable.Drawable;
import android.graphics.drawable.RippleDrawable;
import android.graphics.drawable.ShapeDrawable;
import android.graphics.drawable.shapes.OvalShape;
import android.text.SpannableStringBuilder;
import android.text.TextPaint;
import android.text.TextUtils;
import android.util.AttributeSet;
import java.lang.ref.WeakReference;
import java.util.Arrays;
import p037Bf.C0385g;
import p037Bf.C0388j;
import p491Xe.C7835h;
import p771n2.C20727a;
import p787o2.C21040a;
import p855rf.C22957A;
import p855rf.C22981u;
import p956xf.C25117d;
import p977yf.C25397a;

/* JADX INFO: renamed from: com.google.android.material.chip.a */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public final class C17581a extends C0385g implements Drawable.Callback, C22981u.b {

    /* JADX INFO: renamed from: i1 */
    public static final int[] f56021i1 = {R.attr.state_enabled};

    /* JADX INFO: renamed from: j1 */
    public static final ShapeDrawable f56022j1 = new ShapeDrawable(new OvalShape());

    /* JADX INFO: renamed from: A0 */
    public float f56023A0;

    /* JADX INFO: renamed from: B0 */
    public float f56024B0;

    /* JADX INFO: renamed from: C0 */
    public float f56025C0;

    /* JADX INFO: renamed from: D0 */
    public float f56026D0;

    /* JADX INFO: renamed from: E0 */
    public float f56027E0;

    /* JADX INFO: renamed from: F0 */
    public float f56028F0;

    /* JADX INFO: renamed from: G0 */
    public float f56029G0;

    /* JADX INFO: renamed from: H0 */
    public final Context f56030H0;

    /* JADX INFO: renamed from: I0 */
    public final Paint f56031I0;

    /* JADX INFO: renamed from: J0 */
    public final Paint.FontMetrics f56032J0;

    /* JADX INFO: renamed from: K0 */
    public final RectF f56033K0;

    /* JADX INFO: renamed from: L0 */
    public final PointF f56034L0;

    /* JADX INFO: renamed from: M0 */
    public final Path f56035M0;

    /* JADX INFO: renamed from: N0 */
    public final C22981u f56036N0;

    /* JADX INFO: renamed from: O0 */
    public int f56037O0;

    /* JADX INFO: renamed from: P0 */
    public int f56038P0;

    /* JADX INFO: renamed from: Q0 */
    public int f56039Q0;

    /* JADX INFO: renamed from: R0 */
    public int f56040R0;

    /* JADX INFO: renamed from: S0 */
    public int f56041S0;

    /* JADX INFO: renamed from: T0 */
    public int f56042T0;

    /* JADX INFO: renamed from: U0 */
    public boolean f56043U0;

    /* JADX INFO: renamed from: V0 */
    public int f56044V0;

    /* JADX INFO: renamed from: W0 */
    public int f56045W0;

    /* JADX INFO: renamed from: X0 */
    public ColorFilter f56046X0;

    /* JADX INFO: renamed from: Y0 */
    public PorterDuffColorFilter f56047Y0;

    /* JADX INFO: renamed from: Z0 */
    public ColorStateList f56048Z0;

    /* JADX INFO: renamed from: a0 */
    public ColorStateList f56049a0;

    /* JADX INFO: renamed from: a1 */
    public PorterDuff.Mode f56050a1;

    /* JADX INFO: renamed from: b0 */
    public ColorStateList f56051b0;

    /* JADX INFO: renamed from: b1 */
    public int[] f56052b1;

    /* JADX INFO: renamed from: c0 */
    public float f56053c0;

    /* JADX INFO: renamed from: c1 */
    public ColorStateList f56054c1;

    /* JADX INFO: renamed from: d0 */
    public float f56055d0;

    /* JADX INFO: renamed from: d1 */
    public WeakReference<a> f56056d1;

    /* JADX INFO: renamed from: e0 */
    public ColorStateList f56057e0;

    /* JADX INFO: renamed from: e1 */
    public TextUtils.TruncateAt f56058e1;

    /* JADX INFO: renamed from: f0 */
    public float f56059f0;

    /* JADX INFO: renamed from: f1 */
    public boolean f56060f1;

    /* JADX INFO: renamed from: g0 */
    public ColorStateList f56061g0;

    /* JADX INFO: renamed from: g1 */
    public int f56062g1;

    /* JADX INFO: renamed from: h0 */
    public CharSequence f56063h0;

    /* JADX INFO: renamed from: h1 */
    public boolean f56064h1;

    /* JADX INFO: renamed from: i0 */
    public boolean f56065i0;

    /* JADX INFO: renamed from: j0 */
    public Drawable f56066j0;

    /* JADX INFO: renamed from: k0 */
    public ColorStateList f56067k0;

    /* JADX INFO: renamed from: l0 */
    public float f56068l0;

    /* JADX INFO: renamed from: m0 */
    public boolean f56069m0;

    /* JADX INFO: renamed from: n0 */
    public boolean f56070n0;

    /* JADX INFO: renamed from: o0 */
    public Drawable f56071o0;

    /* JADX INFO: renamed from: p0 */
    public RippleDrawable f56072p0;

    /* JADX INFO: renamed from: q0 */
    public ColorStateList f56073q0;

    /* JADX INFO: renamed from: r0 */
    public float f56074r0;

    /* JADX INFO: renamed from: s0 */
    public SpannableStringBuilder f56075s0;

    /* JADX INFO: renamed from: t0 */
    public boolean f56076t0;

    /* JADX INFO: renamed from: u0 */
    public boolean f56077u0;

    /* JADX INFO: renamed from: v0 */
    public Drawable f56078v0;

    /* JADX INFO: renamed from: w0 */
    public ColorStateList f56079w0;

    /* JADX INFO: renamed from: x0 */
    public C7835h f56080x0;

    /* JADX INFO: renamed from: y0 */
    public C7835h f56081y0;

    /* JADX INFO: renamed from: z0 */
    public float f56082z0;

    /* JADX INFO: renamed from: com.google.android.material.chip.a$a */
    /* JADX INFO: compiled from: MusicApp */
    public interface a {
        /* JADX INFO: renamed from: a */
        void mo22315a();
    }

    public C17581a(Context context, AttributeSet attributeSet, int i10) {
        super(context, attributeSet, i10, com.apple.android.music.R.style.Widget_MaterialComponents_Chip_Action);
        this.f56055d0 = -1.0f;
        this.f56031I0 = new Paint(1);
        this.f56032J0 = new Paint.FontMetrics();
        this.f56033K0 = new RectF();
        this.f56034L0 = new PointF();
        this.f56035M0 = new Path();
        this.f56045W0 = 255;
        this.f56050a1 = PorterDuff.Mode.SRC_IN;
        this.f56056d1 = new WeakReference<>(null);
        m665k(context);
        this.f56030H0 = context;
        C22981u c22981u = new C22981u(this);
        this.f56036N0 = c22981u;
        this.f56063h0 = "";
        c22981u.f76845a.density = context.getResources().getDisplayMetrics().density;
        int[] iArr = f56021i1;
        setState(iArr);
        if (!Arrays.equals(this.f56052b1, iArr)) {
            this.f56052b1 = iArr;
            if (m22351a0()) {
                m22328D(getState(), iArr);
            }
        }
        this.f56060f1 = true;
        f56022j1.setTint(-1);
    }

    /* JADX INFO: renamed from: A */
    public static boolean m22324A(ColorStateList colorStateList) {
        return colorStateList != null && colorStateList.isStateful();
    }

    /* JADX INFO: renamed from: B */
    public static boolean m22325B(Drawable drawable) {
        return drawable != null && drawable.isStateful();
    }

    /* JADX INFO: renamed from: b0 */
    public static void m22326b0(Drawable drawable) {
        if (drawable != null) {
            drawable.setCallback(null);
        }
    }

    /* JADX INFO: renamed from: C */
    public final void m22327C() {
        a aVar = this.f56056d1.get();
        if (aVar != null) {
            aVar.mo22315a();
        }
    }

    /* JADX WARN: Code duplicated, block: B:57:0x00a3  */
    /* JADX INFO: renamed from: D */
    public final boolean m22328D(int[] iArr, int[] iArr2) {
        int colorForState;
        boolean z10;
        boolean z11;
        ColorStateList colorStateList;
        boolean zOnStateChange = super.onStateChange(iArr);
        ColorStateList colorStateList2 = this.f56049a0;
        int iM657c = m657c(colorStateList2 != null ? colorStateList2.getColorForState(iArr, this.f56037O0) : 0);
        boolean state = true;
        if (this.f56037O0 != iM657c) {
            this.f56037O0 = iM657c;
            zOnStateChange = true;
        }
        ColorStateList colorStateList3 = this.f56051b0;
        int iM657c2 = m657c(colorStateList3 != null ? colorStateList3.getColorForState(iArr, this.f56038P0) : 0);
        if (this.f56038P0 != iM657c2) {
            this.f56038P0 = iM657c2;
            zOnStateChange = true;
        }
        int iM27291g = C20727a.m27291g(iM657c2, iM657c);
        if ((this.f56039Q0 != iM27291g) | (this.f1299a.f1315c == null)) {
            this.f56039Q0 = iM27291g;
            m667m(ColorStateList.valueOf(iM27291g));
            zOnStateChange = true;
        }
        ColorStateList colorStateList4 = this.f56057e0;
        int colorForState2 = colorStateList4 != null ? colorStateList4.getColorForState(iArr, this.f56040R0) : 0;
        if (this.f56040R0 != colorForState2) {
            this.f56040R0 = colorForState2;
            zOnStateChange = true;
        }
        if (this.f56054c1 != null) {
            boolean z12 = false;
            boolean z13 = false;
            boolean z14 = false;
            for (int i10 : iArr) {
                if (i10 == 16842910) {
                    z13 = true;
                } else if (i10 == 16842908 || i10 == 16842919 || i10 == 16843623) {
                    z14 = true;
                }
            }
            if (z13 && z14) {
                z12 = true;
            }
            if (z12) {
                colorForState = this.f56054c1.getColorForState(iArr, this.f56041S0);
            } else {
                colorForState = 0;
            }
        } else {
            colorForState = 0;
        }
        if (this.f56041S0 != colorForState) {
            this.f56041S0 = colorForState;
        }
        C25117d c25117d = this.f56036N0.f76851g;
        int colorForState3 = (c25117d == null || (colorStateList = c25117d.f85693j) == null) ? 0 : colorStateList.getColorForState(iArr, this.f56042T0);
        if (this.f56042T0 != colorForState3) {
            this.f56042T0 = colorForState3;
            zOnStateChange = true;
        }
        int[] state2 = getState();
        if (state2 == null) {
            z10 = false;
            break;
        }
        int length = state2.length;
        int i11 = 0;
        while (true) {
            if (i11 < length) {
                if (state2[i11] == 16842912) {
                    if (this.f56076t0) {
                        z10 = true;
                        break;
                    }
                } else {
                    i11++;
                }
            }
            z10 = false;
            break;
        }
        if (this.f56043U0 == z10 || this.f56078v0 == null) {
            z11 = false;
        } else {
            float fM22354x = m22354x();
            this.f56043U0 = z10;
            if (fM22354x != m22354x()) {
                zOnStateChange = true;
                z11 = true;
            } else {
                z11 = false;
                zOnStateChange = true;
            }
        }
        ColorStateList colorStateList5 = this.f56048Z0;
        int colorForState4 = colorStateList5 != null ? colorStateList5.getColorForState(iArr, this.f56044V0) : 0;
        if (this.f56044V0 != colorForState4) {
            this.f56044V0 = colorForState4;
            ColorStateList colorStateList6 = this.f56048Z0;
            PorterDuff.Mode mode = this.f56050a1;
            this.f56047Y0 = (colorStateList6 == null || mode == null) ? null : new PorterDuffColorFilter(colorStateList6.getColorForState(getState(), 0), mode);
        } else {
            state = zOnStateChange;
        }
        if (m22325B(this.f56066j0)) {
            state |= this.f56066j0.setState(iArr);
        }
        if (m22325B(this.f56078v0)) {
            state |= this.f56078v0.setState(iArr);
        }
        if (m22325B(this.f56071o0)) {
            int[] iArr3 = new int[iArr.length + iArr2.length];
            System.arraycopy(iArr, 0, iArr3, 0, iArr.length);
            System.arraycopy(iArr2, 0, iArr3, iArr.length, iArr2.length);
            state |= this.f56071o0.setState(iArr3);
        }
        if (m22325B(this.f56072p0)) {
            state |= this.f56072p0.setState(iArr2);
        }
        if (state) {
            invalidateSelf();
        }
        if (z11) {
            m22327C();
        }
        return state;
    }

    /* JADX INFO: renamed from: E */
    public final void m22329E(boolean z10) {
        if (this.f56076t0 != z10) {
            this.f56076t0 = z10;
            float fM22354x = m22354x();
            if (!z10 && this.f56043U0) {
                this.f56043U0 = false;
            }
            float fM22354x2 = m22354x();
            invalidateSelf();
            if (fM22354x != fM22354x2) {
                m22327C();
            }
        }
    }

    /* JADX INFO: renamed from: F */
    public final void m22330F(Drawable drawable) {
        if (this.f56078v0 != drawable) {
            float fM22354x = m22354x();
            this.f56078v0 = drawable;
            float fM22354x2 = m22354x();
            m22326b0(this.f56078v0);
            m22352v(this.f56078v0);
            invalidateSelf();
            if (fM22354x != fM22354x2) {
                m22327C();
            }
        }
    }

    /* JADX INFO: renamed from: G */
    public final void m22331G(ColorStateList colorStateList) {
        Drawable drawable;
        if (this.f56079w0 != colorStateList) {
            this.f56079w0 = colorStateList;
            if (this.f56077u0 && (drawable = this.f56078v0) != null && this.f56076t0) {
                drawable.setTintList(colorStateList);
            }
            onStateChange(getState());
        }
    }

    /* JADX INFO: renamed from: H */
    public final void m22332H(boolean z10) {
        if (this.f56077u0 != z10) {
            boolean zM22349Y = m22349Y();
            this.f56077u0 = z10;
            boolean zM22349Y2 = m22349Y();
            if (zM22349Y != zM22349Y2) {
                if (zM22349Y2) {
                    m22352v(this.f56078v0);
                } else {
                    m22326b0(this.f56078v0);
                }
                invalidateSelf();
                m22327C();
            }
        }
    }

    @Deprecated
    /* JADX INFO: renamed from: I */
    public final void m22333I(float f10) {
        if (this.f56055d0 != f10) {
            this.f56055d0 = f10;
            C0388j.a aVarM682g = this.f1299a.f1313a.m682g();
            aVarM682g.m685c(f10);
            setShapeAppearanceModel(aVarM682g.m684a());
        }
    }

    /* JADX INFO: renamed from: J */
    public final void m22334J(Drawable drawable) {
        Drawable drawable2 = this.f56066j0;
        Drawable drawableM27804b = drawable2 != null ? C21040a.m27804b(drawable2) : null;
        if (drawableM27804b != drawable) {
            float fM22354x = m22354x();
            this.f56066j0 = drawable != null ? drawable.mutate() : null;
            float fM22354x2 = m22354x();
            m22326b0(drawableM27804b);
            if (m22350Z()) {
                m22352v(this.f56066j0);
            }
            invalidateSelf();
            if (fM22354x != fM22354x2) {
                m22327C();
            }
        }
    }

    /* JADX INFO: renamed from: K */
    public final void m22335K(float f10) {
        if (this.f56068l0 != f10) {
            float fM22354x = m22354x();
            this.f56068l0 = f10;
            float fM22354x2 = m22354x();
            invalidateSelf();
            if (fM22354x != fM22354x2) {
                m22327C();
            }
        }
    }

    /* JADX INFO: renamed from: L */
    public final void m22336L(ColorStateList colorStateList) {
        this.f56069m0 = true;
        if (this.f56067k0 != colorStateList) {
            this.f56067k0 = colorStateList;
            if (m22350Z()) {
                this.f56066j0.setTintList(colorStateList);
            }
            onStateChange(getState());
        }
    }

    /* JADX INFO: renamed from: M */
    public final void m22337M(boolean z10) {
        if (this.f56065i0 != z10) {
            boolean zM22350Z = m22350Z();
            this.f56065i0 = z10;
            boolean zM22350Z2 = m22350Z();
            if (zM22350Z != zM22350Z2) {
                if (zM22350Z2) {
                    m22352v(this.f56066j0);
                } else {
                    m22326b0(this.f56066j0);
                }
                invalidateSelf();
                m22327C();
            }
        }
    }

    /* JADX INFO: renamed from: N */
    public final void m22338N(ColorStateList colorStateList) {
        if (this.f56057e0 != colorStateList) {
            this.f56057e0 = colorStateList;
            if (this.f56064h1) {
                m672r(colorStateList);
            }
            onStateChange(getState());
        }
    }

    /* JADX INFO: renamed from: O */
    public final void m22339O(float f10) {
        if (this.f56059f0 != f10) {
            this.f56059f0 = f10;
            this.f56031I0.setStrokeWidth(f10);
            if (this.f56064h1) {
                this.f1299a.f1322j = f10;
                invalidateSelf();
            }
            invalidateSelf();
        }
    }

    /* JADX INFO: renamed from: P */
    public final void m22340P(Drawable drawable) {
        Drawable drawable2 = this.f56071o0;
        Drawable drawableM27804b = drawable2 != null ? C21040a.m27804b(drawable2) : null;
        if (drawableM27804b != drawable) {
            float fM22355y = m22355y();
            this.f56071o0 = drawable != null ? drawable.mutate() : null;
            this.f56072p0 = new RippleDrawable(C25397a.m31413c(this.f56061g0), this.f56071o0, f56022j1);
            float fM22355y2 = m22355y();
            m22326b0(drawableM27804b);
            if (m22351a0()) {
                m22352v(this.f56071o0);
            }
            invalidateSelf();
            if (fM22355y != fM22355y2) {
                m22327C();
            }
        }
    }

    /* JADX INFO: renamed from: Q */
    public final void m22341Q(float f10) {
        if (this.f56028F0 != f10) {
            this.f56028F0 = f10;
            invalidateSelf();
            if (m22351a0()) {
                m22327C();
            }
        }
    }

    /* JADX INFO: renamed from: R */
    public final void m22342R(float f10) {
        if (this.f56074r0 != f10) {
            this.f56074r0 = f10;
            invalidateSelf();
            if (m22351a0()) {
                m22327C();
            }
        }
    }

    /* JADX INFO: renamed from: S */
    public final void m22343S(float f10) {
        if (this.f56027E0 != f10) {
            this.f56027E0 = f10;
            invalidateSelf();
            if (m22351a0()) {
                m22327C();
            }
        }
    }

    /* JADX INFO: renamed from: T */
    public final void m22344T(ColorStateList colorStateList) {
        if (this.f56073q0 != colorStateList) {
            this.f56073q0 = colorStateList;
            if (m22351a0()) {
                this.f56071o0.setTintList(colorStateList);
            }
            onStateChange(getState());
        }
    }

    /* JADX INFO: renamed from: U */
    public final void m22345U(boolean z10) {
        if (this.f56070n0 != z10) {
            boolean zM22351a0 = m22351a0();
            this.f56070n0 = z10;
            boolean zM22351a1 = m22351a0();
            if (zM22351a0 != zM22351a1) {
                if (zM22351a1) {
                    m22352v(this.f56071o0);
                } else {
                    m22326b0(this.f56071o0);
                }
                invalidateSelf();
                m22327C();
            }
        }
    }

    /* JADX INFO: renamed from: V */
    public final void m22346V(float f10) {
        if (this.f56024B0 != f10) {
            float fM22354x = m22354x();
            this.f56024B0 = f10;
            float fM22354x2 = m22354x();
            invalidateSelf();
            if (fM22354x != fM22354x2) {
                m22327C();
            }
        }
    }

    /* JADX INFO: renamed from: W */
    public final void m22347W(float f10) {
        if (this.f56023A0 != f10) {
            float fM22354x = m22354x();
            this.f56023A0 = f10;
            float fM22354x2 = m22354x();
            invalidateSelf();
            if (fM22354x != fM22354x2) {
                m22327C();
            }
        }
    }

    /* JADX INFO: renamed from: X */
    public final void m22348X(ColorStateList colorStateList) {
        if (this.f56061g0 != colorStateList) {
            this.f56061g0 = colorStateList;
            this.f56054c1 = null;
            onStateChange(getState());
        }
    }

    /* JADX INFO: renamed from: Y */
    public final boolean m22349Y() {
        return this.f56077u0 && this.f56078v0 != null && this.f56043U0;
    }

    /* JADX INFO: renamed from: Z */
    public final boolean m22350Z() {
        return this.f56065i0 && this.f56066j0 != null;
    }

    @Override // p855rf.C22981u.b
    /* JADX INFO: renamed from: a */
    public final void mo10812a() {
        m22327C();
        invalidateSelf();
    }

    /* JADX INFO: renamed from: a0 */
    public final boolean m22351a0() {
        return this.f56070n0 && this.f56071o0 != null;
    }

    @Override // p037Bf.C0385g, android.graphics.drawable.Drawable
    public final void draw(Canvas canvas) {
        int i10;
        Canvas canvas2;
        int iSaveLayerAlpha;
        float f10;
        int i11;
        Rect bounds = getBounds();
        if (bounds.isEmpty() || (i10 = this.f56045W0) == 0) {
            return;
        }
        if (i10 < 255) {
            canvas2 = canvas;
            iSaveLayerAlpha = canvas2.saveLayerAlpha(bounds.left, bounds.top, bounds.right, bounds.bottom, i10);
        } else {
            canvas2 = canvas;
            iSaveLayerAlpha = 0;
        }
        boolean z10 = this.f56064h1;
        Paint paint = this.f56031I0;
        RectF rectF = this.f56033K0;
        if (!z10) {
            paint.setColor(this.f56037O0);
            paint.setStyle(Paint.Style.FILL);
            rectF.set(bounds);
            canvas2.drawRoundRect(rectF, m22356z(), m22356z(), paint);
        }
        if (!this.f56064h1) {
            paint.setColor(this.f56038P0);
            paint.setStyle(Paint.Style.FILL);
            ColorFilter colorFilter = this.f56046X0;
            if (colorFilter == null) {
                colorFilter = this.f56047Y0;
            }
            paint.setColorFilter(colorFilter);
            rectF.set(bounds);
            canvas2.drawRoundRect(rectF, m22356z(), m22356z(), paint);
        }
        if (this.f56064h1) {
            super.draw(canvas);
        }
        if (this.f56059f0 > 0.0f && !this.f56064h1) {
            paint.setColor(this.f56040R0);
            paint.setStyle(Paint.Style.STROKE);
            if (!this.f56064h1) {
                ColorFilter colorFilter2 = this.f56046X0;
                if (colorFilter2 == null) {
                    colorFilter2 = this.f56047Y0;
                }
                paint.setColorFilter(colorFilter2);
            }
            float f11 = bounds.left;
            float f12 = this.f56059f0 / 2.0f;
            rectF.set(f11 + f12, bounds.top + f12, bounds.right - f12, bounds.bottom - f12);
            float f13 = this.f56055d0 - (this.f56059f0 / 2.0f);
            canvas2.drawRoundRect(rectF, f13, f13, paint);
        }
        paint.setColor(this.f56041S0);
        paint.setStyle(Paint.Style.FILL);
        rectF.set(bounds);
        if (this.f56064h1) {
            RectF rectF2 = new RectF(bounds);
            Path path = this.f56035M0;
            C0385g.b bVar = this.f1299a;
            this.f1293T.m690a(bVar.f1313a, bVar.f1321i, rectF2, this.f1292Q, path);
            m659e(canvas2, paint, path, this.f1299a.f1313a, m661g());
        } else {
            canvas2.drawRoundRect(rectF, m22356z(), m22356z(), paint);
        }
        if (m22350Z()) {
            m22353w(bounds, rectF);
            float f14 = rectF.left;
            float f15 = rectF.top;
            canvas2.translate(f14, f15);
            this.f56066j0.setBounds(0, 0, (int) rectF.width(), (int) rectF.height());
            this.f56066j0.draw(canvas2);
            canvas2.translate(-f14, -f15);
        }
        if (m22349Y()) {
            m22353w(bounds, rectF);
            float f16 = rectF.left;
            float f17 = rectF.top;
            canvas2.translate(f16, f17);
            this.f56078v0.setBounds(0, 0, (int) rectF.width(), (int) rectF.height());
            this.f56078v0.draw(canvas2);
            canvas2.translate(-f16, -f17);
        }
        if (this.f56060f1 && this.f56063h0 != null) {
            PointF pointF = this.f56034L0;
            pointF.set(0.0f, 0.0f);
            Paint.Align align = Paint.Align.LEFT;
            CharSequence charSequence = this.f56063h0;
            C22981u c22981u = this.f56036N0;
            if (charSequence != null) {
                float fM22354x = m22354x() + this.f56082z0 + this.f56025C0;
                if (getLayoutDirection() == 0) {
                    pointF.x = bounds.left + fM22354x;
                } else {
                    pointF.x = bounds.right - fM22354x;
                    align = Paint.Align.RIGHT;
                }
                float fCenterY = bounds.centerY();
                TextPaint textPaint = c22981u.f76845a;
                Paint.FontMetrics fontMetrics = this.f56032J0;
                textPaint.getFontMetrics(fontMetrics);
                pointF.y = fCenterY - ((fontMetrics.descent + fontMetrics.ascent) / 2.0f);
            }
            rectF.setEmpty();
            if (this.f56063h0 != null) {
                float fM22354x2 = m22354x() + this.f56082z0 + this.f56025C0;
                float fM22355y = m22355y() + this.f56029G0 + this.f56026D0;
                if (getLayoutDirection() == 0) {
                    rectF.left = bounds.left + fM22354x2;
                    rectF.right = bounds.right - fM22355y;
                } else {
                    rectF.left = bounds.left + fM22355y;
                    rectF.right = bounds.right - fM22354x2;
                }
                rectF.top = bounds.top;
                rectF.bottom = bounds.bottom;
            }
            C25117d c25117d = c22981u.f76851g;
            TextPaint textPaint2 = c22981u.f76845a;
            if (c25117d != null) {
                textPaint2.drawableState = getState();
                c22981u.f76851g.m31241e(this.f56030H0, textPaint2, c22981u.f76846b);
            }
            textPaint2.setTextAlign(align);
            String string = this.f56063h0.toString();
            if (c22981u.f76849e) {
                c22981u.m29313a(string);
                f10 = c22981u.f76847c;
            } else {
                f10 = c22981u.f76847c;
            }
            boolean z11 = Math.round(f10) > Math.round(rectF.width());
            if (z11) {
                int iSave = canvas2.save();
                canvas2.clipRect(rectF);
                i11 = iSave;
            } else {
                i11 = 0;
            }
            CharSequence charSequenceEllipsize = this.f56063h0;
            if (z11 && this.f56058e1 != null) {
                charSequenceEllipsize = TextUtils.ellipsize(charSequenceEllipsize, textPaint2, rectF.width(), this.f56058e1);
            }
            canvas.drawText(charSequenceEllipsize, 0, charSequenceEllipsize.length(), pointF.x, pointF.y, textPaint2);
            canvas2 = canvas;
            if (z11) {
                canvas2.restoreToCount(i11);
            }
        }
        if (m22351a0()) {
            rectF.setEmpty();
            if (m22351a0()) {
                float f18 = this.f56029G0 + this.f56028F0;
                if (getLayoutDirection() == 0) {
                    float f19 = bounds.right - f18;
                    rectF.right = f19;
                    rectF.left = f19 - this.f56074r0;
                } else {
                    float f20 = bounds.left + f18;
                    rectF.left = f20;
                    rectF.right = f20 + this.f56074r0;
                }
                float fExactCenterY = bounds.exactCenterY();
                float f21 = this.f56074r0;
                float f22 = fExactCenterY - (f21 / 2.0f);
                rectF.top = f22;
                rectF.bottom = f22 + f21;
            }
            float f23 = rectF.left;
            float f24 = rectF.top;
            canvas2.translate(f23, f24);
            this.f56071o0.setBounds(0, 0, (int) rectF.width(), (int) rectF.height());
            this.f56072p0.setBounds(this.f56071o0.getBounds());
            this.f56072p0.jumpToCurrentState();
            this.f56072p0.draw(canvas2);
            canvas2.translate(-f23, -f24);
        }
        if (this.f56045W0 < 255) {
            canvas2.restoreToCount(iSaveLayerAlpha);
        }
    }

    @Override // p037Bf.C0385g, android.graphics.drawable.Drawable
    public final int getAlpha() {
        return this.f56045W0;
    }

    @Override // android.graphics.drawable.Drawable
    public final ColorFilter getColorFilter() {
        return this.f56046X0;
    }

    @Override // android.graphics.drawable.Drawable
    public final int getIntrinsicHeight() {
        return (int) this.f56053c0;
    }

    @Override // android.graphics.drawable.Drawable
    public final int getIntrinsicWidth() {
        float f10;
        float fM22354x = m22354x() + this.f56082z0 + this.f56025C0;
        String string = this.f56063h0.toString();
        C22981u c22981u = this.f56036N0;
        if (c22981u.f76849e) {
            c22981u.m29313a(string);
            f10 = c22981u.f76847c;
        } else {
            f10 = c22981u.f76847c;
        }
        return Math.min(Math.round(m22355y() + f10 + fM22354x + this.f56026D0 + this.f56029G0), this.f56062g1);
    }

    @Override // p037Bf.C0385g, android.graphics.drawable.Drawable
    public final int getOpacity() {
        return -3;
    }

    @Override // p037Bf.C0385g, android.graphics.drawable.Drawable
    @TargetApi(21)
    public final void getOutline(Outline outline) {
        Outline outline2;
        if (this.f56064h1) {
            super.getOutline(outline);
            return;
        }
        Rect bounds = getBounds();
        if (bounds.isEmpty()) {
            outline2 = outline;
            outline2.setRoundRect(0, 0, getIntrinsicWidth(), (int) this.f56053c0, this.f56055d0);
        } else {
            outline.setRoundRect(bounds, this.f56055d0);
            outline2 = outline;
        }
        outline2.setAlpha(this.f56045W0 / 255.0f);
    }

    @Override // android.graphics.drawable.Drawable.Callback
    public final void invalidateDrawable(Drawable drawable) {
        Drawable.Callback callback = getCallback();
        if (callback != null) {
            callback.invalidateDrawable(this);
        }
    }

    @Override // p037Bf.C0385g, android.graphics.drawable.Drawable
    public final boolean isStateful() {
        ColorStateList colorStateList;
        if (m22324A(this.f56049a0) || m22324A(this.f56051b0) || m22324A(this.f56057e0)) {
            return true;
        }
        C25117d c25117d = this.f56036N0.f76851g;
        if (c25117d == null || (colorStateList = c25117d.f85693j) == null || !colorStateList.isStateful()) {
            return (this.f56077u0 && this.f56078v0 != null && this.f56076t0) || m22325B(this.f56066j0) || m22325B(this.f56078v0) || m22324A(this.f56048Z0);
        }
        return true;
    }

    @Override // android.graphics.drawable.Drawable
    public final boolean onLayoutDirectionChanged(int i10) {
        boolean zOnLayoutDirectionChanged = super.onLayoutDirectionChanged(i10);
        if (m22350Z()) {
            zOnLayoutDirectionChanged |= this.f56066j0.setLayoutDirection(i10);
        }
        if (m22349Y()) {
            zOnLayoutDirectionChanged |= this.f56078v0.setLayoutDirection(i10);
        }
        if (m22351a0()) {
            zOnLayoutDirectionChanged |= this.f56071o0.setLayoutDirection(i10);
        }
        if (!zOnLayoutDirectionChanged) {
            return true;
        }
        invalidateSelf();
        return true;
    }

    @Override // android.graphics.drawable.Drawable
    public final boolean onLevelChange(int i10) {
        boolean zOnLevelChange = super.onLevelChange(i10);
        if (m22350Z()) {
            zOnLevelChange |= this.f56066j0.setLevel(i10);
        }
        if (m22349Y()) {
            zOnLevelChange |= this.f56078v0.setLevel(i10);
        }
        if (m22351a0()) {
            zOnLevelChange |= this.f56071o0.setLevel(i10);
        }
        if (zOnLevelChange) {
            invalidateSelf();
        }
        return zOnLevelChange;
    }

    @Override // p037Bf.C0385g, android.graphics.drawable.Drawable
    public final boolean onStateChange(int[] iArr) {
        if (this.f56064h1) {
            super.onStateChange(iArr);
        }
        return m22328D(iArr, this.f56052b1);
    }

    @Override // android.graphics.drawable.Drawable.Callback
    public final void scheduleDrawable(Drawable drawable, Runnable runnable, long j10) {
        Drawable.Callback callback = getCallback();
        if (callback != null) {
            callback.scheduleDrawable(this, runnable, j10);
        }
    }

    @Override // p037Bf.C0385g, android.graphics.drawable.Drawable
    public final void setAlpha(int i10) {
        if (this.f56045W0 != i10) {
            this.f56045W0 = i10;
            invalidateSelf();
        }
    }

    @Override // p037Bf.C0385g, android.graphics.drawable.Drawable
    public final void setColorFilter(ColorFilter colorFilter) {
        if (this.f56046X0 != colorFilter) {
            this.f56046X0 = colorFilter;
            invalidateSelf();
        }
    }

    @Override // p037Bf.C0385g, android.graphics.drawable.Drawable
    public final void setTintList(ColorStateList colorStateList) {
        if (this.f56048Z0 != colorStateList) {
            this.f56048Z0 = colorStateList;
            onStateChange(getState());
        }
    }

    @Override // p037Bf.C0385g, android.graphics.drawable.Drawable
    public final void setTintMode(PorterDuff.Mode mode) {
        if (this.f56050a1 != mode) {
            this.f56050a1 = mode;
            ColorStateList colorStateList = this.f56048Z0;
            this.f56047Y0 = (colorStateList == null || mode == null) ? null : new PorterDuffColorFilter(colorStateList.getColorForState(getState(), 0), mode);
            invalidateSelf();
        }
    }

    @Override // android.graphics.drawable.Drawable
    public final boolean setVisible(boolean z10, boolean z11) {
        boolean visible = super.setVisible(z10, z11);
        if (m22350Z()) {
            visible |= this.f56066j0.setVisible(z10, z11);
        }
        if (m22349Y()) {
            visible |= this.f56078v0.setVisible(z10, z11);
        }
        if (m22351a0()) {
            visible |= this.f56071o0.setVisible(z10, z11);
        }
        if (visible) {
            invalidateSelf();
        }
        return visible;
    }

    @Override // android.graphics.drawable.Drawable.Callback
    public final void unscheduleDrawable(Drawable drawable, Runnable runnable) {
        Drawable.Callback callback = getCallback();
        if (callback != null) {
            callback.unscheduleDrawable(this, runnable);
        }
    }

    /* JADX INFO: renamed from: v */
    public final void m22352v(Drawable drawable) {
        if (drawable == null) {
            return;
        }
        drawable.setCallback(this);
        drawable.setLayoutDirection(getLayoutDirection());
        drawable.setLevel(getLevel());
        drawable.setVisible(isVisible(), false);
        if (drawable == this.f56071o0) {
            if (drawable.isStateful()) {
                drawable.setState(this.f56052b1);
            }
            drawable.setTintList(this.f56073q0);
            return;
        }
        Drawable drawable2 = this.f56066j0;
        if (drawable == drawable2 && this.f56069m0) {
            drawable2.setTintList(this.f56067k0);
        }
        if (drawable.isStateful()) {
            drawable.setState(getState());
        }
    }

    /* JADX INFO: renamed from: w */
    public final void m22353w(Rect rect, RectF rectF) {
        rectF.setEmpty();
        if (m22350Z() || m22349Y()) {
            float f10 = this.f56082z0 + this.f56023A0;
            Drawable drawable = this.f56043U0 ? this.f56078v0 : this.f56066j0;
            float intrinsicWidth = this.f56068l0;
            if (intrinsicWidth <= 0.0f && drawable != null) {
                intrinsicWidth = drawable.getIntrinsicWidth();
            }
            if (getLayoutDirection() == 0) {
                float f11 = rect.left + f10;
                rectF.left = f11;
                rectF.right = f11 + intrinsicWidth;
            } else {
                float f12 = rect.right - f10;
                rectF.right = f12;
                rectF.left = f12 - intrinsicWidth;
            }
            Drawable drawable2 = this.f56043U0 ? this.f56078v0 : this.f56066j0;
            float fCeil = this.f56068l0;
            if (fCeil <= 0.0f && drawable2 != null) {
                fCeil = (float) Math.ceil(C22957A.m29277c(this.f56030H0, 24));
                if (drawable2.getIntrinsicHeight() <= fCeil) {
                    fCeil = drawable2.getIntrinsicHeight();
                }
            }
            float fExactCenterY = rect.exactCenterY() - (fCeil / 2.0f);
            rectF.top = fExactCenterY;
            rectF.bottom = fExactCenterY + fCeil;
        }
    }

    /* JADX INFO: renamed from: x */
    public final float m22354x() {
        if (!m22350Z() && !m22349Y()) {
            return 0.0f;
        }
        float f10 = this.f56023A0;
        Drawable drawable = this.f56043U0 ? this.f56078v0 : this.f56066j0;
        float intrinsicWidth = this.f56068l0;
        if (intrinsicWidth <= 0.0f && drawable != null) {
            intrinsicWidth = drawable.getIntrinsicWidth();
        }
        return intrinsicWidth + f10 + this.f56024B0;
    }

    /* JADX INFO: renamed from: y */
    public final float m22355y() {
        if (m22351a0()) {
            return this.f56027E0 + this.f56074r0 + this.f56028F0;
        }
        return 0.0f;
    }

    /* JADX INFO: renamed from: z */
    public final float m22356z() {
        return this.f56064h1 ? m663i() : this.f56055d0;
    }
}
