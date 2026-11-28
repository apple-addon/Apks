package com.google.android.material.chip;

import Bf.g;
import Bf.j;
import Xe.h;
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
import p365rf.A;
import p365rf.u;
import p480xf.d;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public final class a extends g implements Drawable.Callback, u.b {

    /* JADX INFO: renamed from: i1, reason: collision with root package name */
    public static final int[] f54566i1 = {R.attr.state_enabled};

    /* JADX INFO: renamed from: j1, reason: collision with root package name */
    public static final ShapeDrawable f54567j1 = new ShapeDrawable(new OvalShape());

    /* JADX INFO: renamed from: A0, reason: collision with root package name */
    public float f54568A0;

    /* JADX INFO: renamed from: B0, reason: collision with root package name */
    public float f54569B0;

    /* JADX INFO: renamed from: C0, reason: collision with root package name */
    public float f54570C0;

    /* JADX INFO: renamed from: D0, reason: collision with root package name */
    public float f54571D0;

    /* JADX INFO: renamed from: E0, reason: collision with root package name */
    public float f54572E0;

    /* JADX INFO: renamed from: F0, reason: collision with root package name */
    public float f54573F0;

    /* JADX INFO: renamed from: G0, reason: collision with root package name */
    public float f54574G0;

    /* JADX INFO: renamed from: H0, reason: collision with root package name */
    public final Context f54575H0;

    /* JADX INFO: renamed from: I0, reason: collision with root package name */
    public final Paint f54576I0;

    /* JADX INFO: renamed from: J0, reason: collision with root package name */
    public final Paint.FontMetrics f54577J0;

    /* JADX INFO: renamed from: K0, reason: collision with root package name */
    public final RectF f54578K0;

    /* JADX INFO: renamed from: L0, reason: collision with root package name */
    public final PointF f54579L0;

    /* JADX INFO: renamed from: M0, reason: collision with root package name */
    public final Path f54580M0;

    /* JADX INFO: renamed from: N0, reason: collision with root package name */
    public final u f54581N0;

    /* JADX INFO: renamed from: O0, reason: collision with root package name */
    public int f54582O0;

    /* JADX INFO: renamed from: P0, reason: collision with root package name */
    public int f54583P0;

    /* JADX INFO: renamed from: Q0, reason: collision with root package name */
    public int f54584Q0;

    /* JADX INFO: renamed from: R0, reason: collision with root package name */
    public int f54585R0;

    /* JADX INFO: renamed from: S0, reason: collision with root package name */
    public int f54586S0;

    /* JADX INFO: renamed from: T0, reason: collision with root package name */
    public int f54587T0;

    /* JADX INFO: renamed from: U0, reason: collision with root package name */
    public boolean f54588U0;

    /* JADX INFO: renamed from: V0, reason: collision with root package name */
    public int f54589V0;

    /* JADX INFO: renamed from: W0, reason: collision with root package name */
    public int f54590W0;

    /* JADX INFO: renamed from: X0, reason: collision with root package name */
    public ColorFilter f54591X0;

    /* JADX INFO: renamed from: Y0, reason: collision with root package name */
    public PorterDuffColorFilter f54592Y0;

    /* JADX INFO: renamed from: Z0, reason: collision with root package name */
    public ColorStateList f54593Z0;

    /* JADX INFO: renamed from: a0, reason: collision with root package name */
    public ColorStateList f54594a0;

    /* JADX INFO: renamed from: a1, reason: collision with root package name */
    public PorterDuff.Mode f54595a1;

    /* JADX INFO: renamed from: b0, reason: collision with root package name */
    public ColorStateList f54596b0;

    /* JADX INFO: renamed from: b1, reason: collision with root package name */
    public int[] f54597b1;

    /* JADX INFO: renamed from: c0, reason: collision with root package name */
    public float f54598c0;

    /* JADX INFO: renamed from: c1, reason: collision with root package name */
    public ColorStateList f54599c1;

    /* JADX INFO: renamed from: d0, reason: collision with root package name */
    public float f54600d0;

    /* JADX INFO: renamed from: d1, reason: collision with root package name */
    public WeakReference<InterfaceC0634a> f54601d1;

    /* JADX INFO: renamed from: e0, reason: collision with root package name */
    public ColorStateList f54602e0;

    /* JADX INFO: renamed from: e1, reason: collision with root package name */
    public TextUtils.TruncateAt f54603e1;

    /* JADX INFO: renamed from: f0, reason: collision with root package name */
    public float f54604f0;

    /* JADX INFO: renamed from: f1, reason: collision with root package name */
    public boolean f54605f1;

    /* JADX INFO: renamed from: g0, reason: collision with root package name */
    public ColorStateList f54606g0;

    /* JADX INFO: renamed from: g1, reason: collision with root package name */
    public int f54607g1;

    /* JADX INFO: renamed from: h0, reason: collision with root package name */
    public CharSequence f54608h0;

    /* JADX INFO: renamed from: h1, reason: collision with root package name */
    public boolean f54609h1;

    /* JADX INFO: renamed from: i0, reason: collision with root package name */
    public boolean f54610i0;

    /* JADX INFO: renamed from: j0, reason: collision with root package name */
    public Drawable f54611j0;

    /* JADX INFO: renamed from: k0, reason: collision with root package name */
    public ColorStateList f54612k0;

    /* JADX INFO: renamed from: l0, reason: collision with root package name */
    public float f54613l0;

    /* JADX INFO: renamed from: m0, reason: collision with root package name */
    public boolean f54614m0;

    /* JADX INFO: renamed from: n0, reason: collision with root package name */
    public boolean f54615n0;

    /* JADX INFO: renamed from: o0, reason: collision with root package name */
    public Drawable f54616o0;

    /* JADX INFO: renamed from: p0, reason: collision with root package name */
    public RippleDrawable f54617p0;

    /* JADX INFO: renamed from: q0, reason: collision with root package name */
    public ColorStateList f54618q0;

    /* JADX INFO: renamed from: r0, reason: collision with root package name */
    public float f54619r0;

    /* JADX INFO: renamed from: s0, reason: collision with root package name */
    public SpannableStringBuilder f54620s0;

    /* JADX INFO: renamed from: t0, reason: collision with root package name */
    public boolean f54621t0;

    /* JADX INFO: renamed from: u0, reason: collision with root package name */
    public boolean f54622u0;

    /* JADX INFO: renamed from: v0, reason: collision with root package name */
    public Drawable f54623v0;

    /* JADX INFO: renamed from: w0, reason: collision with root package name */
    public ColorStateList f54624w0;

    /* JADX INFO: renamed from: x0, reason: collision with root package name */
    public h f54625x0;

    /* JADX INFO: renamed from: y0, reason: collision with root package name */
    public h f54626y0;

    /* JADX INFO: renamed from: z0, reason: collision with root package name */
    public float f54627z0;

    /* JADX INFO: renamed from: com.google.android.material.chip.a$a, reason: collision with other inner class name */
    /* JADX INFO: compiled from: MusicApp */
    public interface InterfaceC0634a {
        void a();
    }

    public a(Context context, AttributeSet attributeSet, int i10) {
        super(context, attributeSet, i10, com.apple.android.music.R.style.Widget_MaterialComponents_Chip_Action);
        this.f54600d0 = -1.0f;
        this.f54576I0 = new Paint(1);
        this.f54577J0 = new Paint.FontMetrics();
        this.f54578K0 = new RectF();
        this.f54579L0 = new PointF();
        this.f54580M0 = new Path();
        this.f54590W0 = 255;
        this.f54595a1 = PorterDuff.Mode.SRC_IN;
        this.f54601d1 = new WeakReference<>(null);
        k(context);
        this.f54575H0 = context;
        u uVar = new u(this);
        this.f54581N0 = uVar;
        this.f54608h0 = "";
        uVar.f75119a.density = context.getResources().getDisplayMetrics().density;
        int[] iArr = f54566i1;
        setState(iArr);
        if (!Arrays.equals(this.f54597b1, iArr)) {
            this.f54597b1 = iArr;
            if (a0()) {
                D(getState(), iArr);
            }
        }
        this.f54605f1 = true;
        f54567j1.setTint(-1);
    }

    public static boolean A(ColorStateList colorStateList) {
        return colorStateList != null && colorStateList.isStateful();
    }

    public static boolean B(Drawable drawable) {
        return drawable != null && drawable.isStateful();
    }

    public static void b0(Drawable drawable) {
        if (drawable != null) {
            drawable.setCallback(null);
        }
    }

    public final void C() {
        InterfaceC0634a interfaceC0634a = this.f54601d1.get();
        if (interfaceC0634a != null) {
            interfaceC0634a.a();
        }
    }

    /* JADX WARN: Code duplicated, block: B:57:0x00a3  */
    public final boolean D(int[] iArr, int[] iArr2) {
        int colorForState;
        boolean z10;
        boolean z11;
        ColorStateList colorStateList;
        boolean zOnStateChange = super.onStateChange(iArr);
        ColorStateList colorStateList2 = this.f54594a0;
        int iC = c(colorStateList2 != null ? colorStateList2.getColorForState(iArr, this.f54582O0) : 0);
        boolean state = true;
        if (this.f54582O0 != iC) {
            this.f54582O0 = iC;
            zOnStateChange = true;
        }
        ColorStateList colorStateList3 = this.f54596b0;
        int iC2 = c(colorStateList3 != null ? colorStateList3.getColorForState(iArr, this.f54583P0) : 0);
        if (this.f54583P0 != iC2) {
            this.f54583P0 = iC2;
            zOnStateChange = true;
        }
        int iG = p272n2.a.g(iC2, iC);
        if ((this.f54584Q0 != iG) | (this.f1316a.f1331c == null)) {
            this.f54584Q0 = iG;
            m(ColorStateList.valueOf(iG));
            zOnStateChange = true;
        }
        ColorStateList colorStateList4 = this.f54602e0;
        int colorForState2 = colorStateList4 != null ? colorStateList4.getColorForState(iArr, this.f54585R0) : 0;
        if (this.f54585R0 != colorForState2) {
            this.f54585R0 = colorForState2;
            zOnStateChange = true;
        }
        if (this.f54599c1 != null) {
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
                colorForState = this.f54599c1.getColorForState(iArr, this.f54586S0);
            } else {
                colorForState = 0;
            }
        } else {
            colorForState = 0;
        }
        if (this.f54586S0 != colorForState) {
            this.f54586S0 = colorForState;
        }
        d dVar = this.f54581N0.f75125g;
        int colorForState3 = (dVar == null || (colorStateList = dVar.f83837j) == null) ? 0 : colorStateList.getColorForState(iArr, this.f54587T0);
        if (this.f54587T0 != colorForState3) {
            this.f54587T0 = colorForState3;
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
                    if (this.f54621t0) {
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
        if (this.f54588U0 == z10 || this.f54623v0 == null) {
            z11 = false;
        } else {
            float fX = x();
            this.f54588U0 = z10;
            if (fX != x()) {
                zOnStateChange = true;
                z11 = true;
            } else {
                z11 = false;
                zOnStateChange = true;
            }
        }
        ColorStateList colorStateList5 = this.f54593Z0;
        int colorForState4 = colorStateList5 != null ? colorStateList5.getColorForState(iArr, this.f54589V0) : 0;
        if (this.f54589V0 != colorForState4) {
            this.f54589V0 = colorForState4;
            ColorStateList colorStateList6 = this.f54593Z0;
            PorterDuff.Mode mode = this.f54595a1;
            this.f54592Y0 = (colorStateList6 == null || mode == null) ? null : new PorterDuffColorFilter(colorStateList6.getColorForState(getState(), 0), mode);
        } else {
            state = zOnStateChange;
        }
        if (B(this.f54611j0)) {
            state |= this.f54611j0.setState(iArr);
        }
        if (B(this.f54623v0)) {
            state |= this.f54623v0.setState(iArr);
        }
        if (B(this.f54616o0)) {
            int[] iArr3 = new int[iArr.length + iArr2.length];
            System.arraycopy(iArr, 0, iArr3, 0, iArr.length);
            System.arraycopy(iArr2, 0, iArr3, iArr.length, iArr2.length);
            state |= this.f54616o0.setState(iArr3);
        }
        if (B(this.f54617p0)) {
            state |= this.f54617p0.setState(iArr2);
        }
        if (state) {
            invalidateSelf();
        }
        if (z11) {
            C();
        }
        return state;
    }

    public final void E(boolean z10) {
        if (this.f54621t0 != z10) {
            this.f54621t0 = z10;
            float fX = x();
            if (!z10 && this.f54588U0) {
                this.f54588U0 = false;
            }
            float fX2 = x();
            invalidateSelf();
            if (fX != fX2) {
                C();
            }
        }
    }

    public final void F(Drawable drawable) {
        if (this.f54623v0 != drawable) {
            float fX = x();
            this.f54623v0 = drawable;
            float fX2 = x();
            b0(this.f54623v0);
            v(this.f54623v0);
            invalidateSelf();
            if (fX != fX2) {
                C();
            }
        }
    }

    public final void G(ColorStateList colorStateList) {
        Drawable drawable;
        if (this.f54624w0 != colorStateList) {
            this.f54624w0 = colorStateList;
            if (this.f54622u0 && (drawable = this.f54623v0) != null && this.f54621t0) {
                drawable.setTintList(colorStateList);
            }
            onStateChange(getState());
        }
    }

    public final void H(boolean z10) {
        if (this.f54622u0 != z10) {
            boolean zY = Y();
            this.f54622u0 = z10;
            boolean zY2 = Y();
            if (zY != zY2) {
                if (zY2) {
                    v(this.f54623v0);
                } else {
                    b0(this.f54623v0);
                }
                invalidateSelf();
                C();
            }
        }
    }

    @Deprecated
    public final void I(float f10) {
        if (this.f54600d0 != f10) {
            this.f54600d0 = f10;
            j.a aVarG = this.f1316a.f1329a.g();
            aVarG.c(f10);
            setShapeAppearanceModel(aVarG.a());
        }
    }

    public final void J(Drawable drawable) {
        Drawable drawable2 = this.f54611j0;
        Drawable drawableB = drawable2 != null ? p292o2.a.b(drawable2) : null;
        if (drawableB != drawable) {
            float fX = x();
            this.f54611j0 = drawable != null ? drawable.mutate() : null;
            float fX2 = x();
            b0(drawableB);
            if (Z()) {
                v(this.f54611j0);
            }
            invalidateSelf();
            if (fX != fX2) {
                C();
            }
        }
    }

    public final void K(float f10) {
        if (this.f54613l0 != f10) {
            float fX = x();
            this.f54613l0 = f10;
            float fX2 = x();
            invalidateSelf();
            if (fX != fX2) {
                C();
            }
        }
    }

    public final void L(ColorStateList colorStateList) {
        this.f54614m0 = true;
        if (this.f54612k0 != colorStateList) {
            this.f54612k0 = colorStateList;
            if (Z()) {
                this.f54611j0.setTintList(colorStateList);
            }
            onStateChange(getState());
        }
    }

    public final void M(boolean z10) {
        if (this.f54610i0 != z10) {
            boolean Z10 = Z();
            this.f54610i0 = z10;
            boolean Z11 = Z();
            if (Z10 != Z11) {
                if (Z11) {
                    v(this.f54611j0);
                } else {
                    b0(this.f54611j0);
                }
                invalidateSelf();
                C();
            }
        }
    }

    public final void N(ColorStateList colorStateList) {
        if (this.f54602e0 != colorStateList) {
            this.f54602e0 = colorStateList;
            if (this.f54609h1) {
                r(colorStateList);
            }
            onStateChange(getState());
        }
    }

    public final void O(float f10) {
        if (this.f54604f0 != f10) {
            this.f54604f0 = f10;
            this.f54576I0.setStrokeWidth(f10);
            if (this.f54609h1) {
                this.f1316a.f1338j = f10;
                invalidateSelf();
            }
            invalidateSelf();
        }
    }

    public final void P(Drawable drawable) {
        Drawable drawable2 = this.f54616o0;
        Drawable drawableB = drawable2 != null ? p292o2.a.b(drawable2) : null;
        if (drawableB != drawable) {
            float fY = y();
            this.f54616o0 = drawable != null ? drawable.mutate() : null;
            this.f54617p0 = new RippleDrawable(p500yf.a.c(this.f54606g0), this.f54616o0, f54567j1);
            float fY2 = y();
            b0(drawableB);
            if (a0()) {
                v(this.f54616o0);
            }
            invalidateSelf();
            if (fY != fY2) {
                C();
            }
        }
    }

    public final void Q(float f10) {
        if (this.f54573F0 != f10) {
            this.f54573F0 = f10;
            invalidateSelf();
            if (a0()) {
                C();
            }
        }
    }

    public final void R(float f10) {
        if (this.f54619r0 != f10) {
            this.f54619r0 = f10;
            invalidateSelf();
            if (a0()) {
                C();
            }
        }
    }

    public final void S(float f10) {
        if (this.f54572E0 != f10) {
            this.f54572E0 = f10;
            invalidateSelf();
            if (a0()) {
                C();
            }
        }
    }

    public final void T(ColorStateList colorStateList) {
        if (this.f54618q0 != colorStateList) {
            this.f54618q0 = colorStateList;
            if (a0()) {
                this.f54616o0.setTintList(colorStateList);
            }
            onStateChange(getState());
        }
    }

    public final void U(boolean z10) {
        if (this.f54615n0 != z10) {
            boolean zA0 = a0();
            this.f54615n0 = z10;
            boolean zA1 = a0();
            if (zA0 != zA1) {
                if (zA1) {
                    v(this.f54616o0);
                } else {
                    b0(this.f54616o0);
                }
                invalidateSelf();
                C();
            }
        }
    }

    public final void V(float f10) {
        if (this.f54569B0 != f10) {
            float fX = x();
            this.f54569B0 = f10;
            float fX2 = x();
            invalidateSelf();
            if (fX != fX2) {
                C();
            }
        }
    }

    public final void W(float f10) {
        if (this.f54568A0 != f10) {
            float fX = x();
            this.f54568A0 = f10;
            float fX2 = x();
            invalidateSelf();
            if (fX != fX2) {
                C();
            }
        }
    }

    public final void X(ColorStateList colorStateList) {
        if (this.f54606g0 != colorStateList) {
            this.f54606g0 = colorStateList;
            this.f54599c1 = null;
            onStateChange(getState());
        }
    }

    public final boolean Y() {
        return this.f54622u0 && this.f54623v0 != null && this.f54588U0;
    }

    public final boolean Z() {
        return this.f54610i0 && this.f54611j0 != null;
    }

    @Override // rf.u.b
    public final void a() {
        C();
        invalidateSelf();
    }

    public final boolean a0() {
        return this.f54615n0 && this.f54616o0 != null;
    }

    @Override // Bf.g, android.graphics.drawable.Drawable
    public final void draw(Canvas canvas) {
        int i10;
        Canvas canvas2;
        int iSaveLayerAlpha;
        float f10;
        int i11;
        Rect bounds = getBounds();
        if (bounds.isEmpty() || (i10 = this.f54590W0) == 0) {
            return;
        }
        if (i10 < 255) {
            canvas2 = canvas;
            iSaveLayerAlpha = canvas2.saveLayerAlpha(bounds.left, bounds.top, bounds.right, bounds.bottom, i10);
        } else {
            canvas2 = canvas;
            iSaveLayerAlpha = 0;
        }
        boolean z10 = this.f54609h1;
        Paint paint = this.f54576I0;
        RectF rectF = this.f54578K0;
        if (!z10) {
            paint.setColor(this.f54582O0);
            paint.setStyle(Paint.Style.FILL);
            rectF.set(bounds);
            canvas2.drawRoundRect(rectF, z(), z(), paint);
        }
        if (!this.f54609h1) {
            paint.setColor(this.f54583P0);
            paint.setStyle(Paint.Style.FILL);
            ColorFilter colorFilter = this.f54591X0;
            if (colorFilter == null) {
                colorFilter = this.f54592Y0;
            }
            paint.setColorFilter(colorFilter);
            rectF.set(bounds);
            canvas2.drawRoundRect(rectF, z(), z(), paint);
        }
        if (this.f54609h1) {
            super.draw(canvas);
        }
        if (this.f54604f0 > 0.0f && !this.f54609h1) {
            paint.setColor(this.f54585R0);
            paint.setStyle(Paint.Style.STROKE);
            if (!this.f54609h1) {
                ColorFilter colorFilter2 = this.f54591X0;
                if (colorFilter2 == null) {
                    colorFilter2 = this.f54592Y0;
                }
                paint.setColorFilter(colorFilter2);
            }
            float f11 = bounds.left;
            float f12 = this.f54604f0 / 2.0f;
            rectF.set(f11 + f12, bounds.top + f12, bounds.right - f12, bounds.bottom - f12);
            float f13 = this.f54600d0 - (this.f54604f0 / 2.0f);
            canvas2.drawRoundRect(rectF, f13, f13, paint);
        }
        paint.setColor(this.f54586S0);
        paint.setStyle(Paint.Style.FILL);
        rectF.set(bounds);
        if (this.f54609h1) {
            RectF rectF2 = new RectF(bounds);
            Path path = this.f54580M0;
            g.b bVar = this.f1316a;
            this.f1310T.a(bVar.f1329a, bVar.f1337i, rectF2, this.f1309Q, path);
            e(canvas2, paint, path, this.f1316a.f1329a, g());
        } else {
            canvas2.drawRoundRect(rectF, z(), z(), paint);
        }
        if (Z()) {
            w(bounds, rectF);
            float f14 = rectF.left;
            float f15 = rectF.top;
            canvas2.translate(f14, f15);
            this.f54611j0.setBounds(0, 0, (int) rectF.width(), (int) rectF.height());
            this.f54611j0.draw(canvas2);
            canvas2.translate(-f14, -f15);
        }
        if (Y()) {
            w(bounds, rectF);
            float f16 = rectF.left;
            float f17 = rectF.top;
            canvas2.translate(f16, f17);
            this.f54623v0.setBounds(0, 0, (int) rectF.width(), (int) rectF.height());
            this.f54623v0.draw(canvas2);
            canvas2.translate(-f16, -f17);
        }
        if (this.f54605f1 && this.f54608h0 != null) {
            PointF pointF = this.f54579L0;
            pointF.set(0.0f, 0.0f);
            Paint.Align align = Paint.Align.LEFT;
            CharSequence charSequence = this.f54608h0;
            u uVar = this.f54581N0;
            if (charSequence != null) {
                float fX = x() + this.f54627z0 + this.f54570C0;
                if (getLayoutDirection() == 0) {
                    pointF.x = bounds.left + fX;
                } else {
                    pointF.x = bounds.right - fX;
                    align = Paint.Align.RIGHT;
                }
                float fCenterY = bounds.centerY();
                TextPaint textPaint = uVar.f75119a;
                Paint.FontMetrics fontMetrics = this.f54577J0;
                textPaint.getFontMetrics(fontMetrics);
                pointF.y = fCenterY - ((fontMetrics.descent + fontMetrics.ascent) / 2.0f);
            }
            rectF.setEmpty();
            if (this.f54608h0 != null) {
                float fX2 = x() + this.f54627z0 + this.f54570C0;
                float fY = y() + this.f54574G0 + this.f54571D0;
                if (getLayoutDirection() == 0) {
                    rectF.left = bounds.left + fX2;
                    rectF.right = bounds.right - fY;
                } else {
                    rectF.left = bounds.left + fY;
                    rectF.right = bounds.right - fX2;
                }
                rectF.top = bounds.top;
                rectF.bottom = bounds.bottom;
            }
            d dVar = uVar.f75125g;
            TextPaint textPaint2 = uVar.f75119a;
            if (dVar != null) {
                textPaint2.drawableState = getState();
                uVar.f75125g.e(this.f54575H0, textPaint2, uVar.f75120b);
            }
            textPaint2.setTextAlign(align);
            String string = this.f54608h0.toString();
            if (uVar.f75123e) {
                uVar.a(string);
                f10 = uVar.f75121c;
            } else {
                f10 = uVar.f75121c;
            }
            boolean z11 = Math.round(f10) > Math.round(rectF.width());
            if (z11) {
                int iSave = canvas2.save();
                canvas2.clipRect(rectF);
                i11 = iSave;
            } else {
                i11 = 0;
            }
            CharSequence charSequenceEllipsize = this.f54608h0;
            if (z11 && this.f54603e1 != null) {
                charSequenceEllipsize = TextUtils.ellipsize(charSequenceEllipsize, textPaint2, rectF.width(), this.f54603e1);
            }
            canvas.drawText(charSequenceEllipsize, 0, charSequenceEllipsize.length(), pointF.x, pointF.y, textPaint2);
            canvas2 = canvas;
            if (z11) {
                canvas2.restoreToCount(i11);
            }
        }
        if (a0()) {
            rectF.setEmpty();
            if (a0()) {
                float f18 = this.f54574G0 + this.f54573F0;
                if (getLayoutDirection() == 0) {
                    float f19 = bounds.right - f18;
                    rectF.right = f19;
                    rectF.left = f19 - this.f54619r0;
                } else {
                    float f20 = bounds.left + f18;
                    rectF.left = f20;
                    rectF.right = f20 + this.f54619r0;
                }
                float fExactCenterY = bounds.exactCenterY();
                float f21 = this.f54619r0;
                float f22 = fExactCenterY - (f21 / 2.0f);
                rectF.top = f22;
                rectF.bottom = f22 + f21;
            }
            float f23 = rectF.left;
            float f24 = rectF.top;
            canvas2.translate(f23, f24);
            this.f54616o0.setBounds(0, 0, (int) rectF.width(), (int) rectF.height());
            this.f54617p0.setBounds(this.f54616o0.getBounds());
            this.f54617p0.jumpToCurrentState();
            this.f54617p0.draw(canvas2);
            canvas2.translate(-f23, -f24);
        }
        if (this.f54590W0 < 255) {
            canvas2.restoreToCount(iSaveLayerAlpha);
        }
    }

    @Override // Bf.g, android.graphics.drawable.Drawable
    public final int getAlpha() {
        return this.f54590W0;
    }

    @Override // android.graphics.drawable.Drawable
    public final ColorFilter getColorFilter() {
        return this.f54591X0;
    }

    @Override // android.graphics.drawable.Drawable
    public final int getIntrinsicHeight() {
        return (int) this.f54598c0;
    }

    @Override // android.graphics.drawable.Drawable
    public final int getIntrinsicWidth() {
        float f10;
        float fX = x() + this.f54627z0 + this.f54570C0;
        String string = this.f54608h0.toString();
        u uVar = this.f54581N0;
        if (uVar.f75123e) {
            uVar.a(string);
            f10 = uVar.f75121c;
        } else {
            f10 = uVar.f75121c;
        }
        return Math.min(Math.round(y() + f10 + fX + this.f54571D0 + this.f54574G0), this.f54607g1);
    }

    @Override // Bf.g, android.graphics.drawable.Drawable
    public final int getOpacity() {
        return -3;
    }

    @Override // Bf.g, android.graphics.drawable.Drawable
    @TargetApi(21)
    public final void getOutline(Outline outline) {
        Outline outline2;
        if (this.f54609h1) {
            super.getOutline(outline);
            return;
        }
        Rect bounds = getBounds();
        if (bounds.isEmpty()) {
            outline2 = outline;
            outline2.setRoundRect(0, 0, getIntrinsicWidth(), (int) this.f54598c0, this.f54600d0);
        } else {
            outline.setRoundRect(bounds, this.f54600d0);
            outline2 = outline;
        }
        outline2.setAlpha(this.f54590W0 / 255.0f);
    }

    @Override // android.graphics.drawable.Drawable.Callback
    public final void invalidateDrawable(Drawable drawable) {
        Drawable.Callback callback = getCallback();
        if (callback != null) {
            callback.invalidateDrawable(this);
        }
    }

    @Override // Bf.g, android.graphics.drawable.Drawable
    public final boolean isStateful() {
        ColorStateList colorStateList;
        if (A(this.f54594a0) || A(this.f54596b0) || A(this.f54602e0)) {
            return true;
        }
        d dVar = this.f54581N0.f75125g;
        if (dVar == null || (colorStateList = dVar.f83837j) == null || !colorStateList.isStateful()) {
            return (this.f54622u0 && this.f54623v0 != null && this.f54621t0) || B(this.f54611j0) || B(this.f54623v0) || A(this.f54593Z0);
        }
        return true;
    }

    @Override // android.graphics.drawable.Drawable
    public final boolean onLayoutDirectionChanged(int i10) {
        boolean zOnLayoutDirectionChanged = super.onLayoutDirectionChanged(i10);
        if (Z()) {
            zOnLayoutDirectionChanged |= this.f54611j0.setLayoutDirection(i10);
        }
        if (Y()) {
            zOnLayoutDirectionChanged |= this.f54623v0.setLayoutDirection(i10);
        }
        if (a0()) {
            zOnLayoutDirectionChanged |= this.f54616o0.setLayoutDirection(i10);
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
        if (Z()) {
            zOnLevelChange |= this.f54611j0.setLevel(i10);
        }
        if (Y()) {
            zOnLevelChange |= this.f54623v0.setLevel(i10);
        }
        if (a0()) {
            zOnLevelChange |= this.f54616o0.setLevel(i10);
        }
        if (zOnLevelChange) {
            invalidateSelf();
        }
        return zOnLevelChange;
    }

    @Override // Bf.g, android.graphics.drawable.Drawable
    public final boolean onStateChange(int[] iArr) {
        if (this.f54609h1) {
            super.onStateChange(iArr);
        }
        return D(iArr, this.f54597b1);
    }

    @Override // android.graphics.drawable.Drawable.Callback
    public final void scheduleDrawable(Drawable drawable, Runnable runnable, long j10) {
        Drawable.Callback callback = getCallback();
        if (callback != null) {
            callback.scheduleDrawable(this, runnable, j10);
        }
    }

    @Override // Bf.g, android.graphics.drawable.Drawable
    public final void setAlpha(int i10) {
        if (this.f54590W0 != i10) {
            this.f54590W0 = i10;
            invalidateSelf();
        }
    }

    @Override // Bf.g, android.graphics.drawable.Drawable
    public final void setColorFilter(ColorFilter colorFilter) {
        if (this.f54591X0 != colorFilter) {
            this.f54591X0 = colorFilter;
            invalidateSelf();
        }
    }

    @Override // Bf.g, android.graphics.drawable.Drawable
    public final void setTintList(ColorStateList colorStateList) {
        if (this.f54593Z0 != colorStateList) {
            this.f54593Z0 = colorStateList;
            onStateChange(getState());
        }
    }

    @Override // Bf.g, android.graphics.drawable.Drawable
    public final void setTintMode(PorterDuff.Mode mode) {
        if (this.f54595a1 != mode) {
            this.f54595a1 = mode;
            ColorStateList colorStateList = this.f54593Z0;
            this.f54592Y0 = (colorStateList == null || mode == null) ? null : new PorterDuffColorFilter(colorStateList.getColorForState(getState(), 0), mode);
            invalidateSelf();
        }
    }

    @Override // android.graphics.drawable.Drawable
    public final boolean setVisible(boolean z10, boolean z11) {
        boolean visible = super.setVisible(z10, z11);
        if (Z()) {
            visible |= this.f54611j0.setVisible(z10, z11);
        }
        if (Y()) {
            visible |= this.f54623v0.setVisible(z10, z11);
        }
        if (a0()) {
            visible |= this.f54616o0.setVisible(z10, z11);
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

    public final void v(Drawable drawable) {
        if (drawable == null) {
            return;
        }
        drawable.setCallback(this);
        drawable.setLayoutDirection(getLayoutDirection());
        drawable.setLevel(getLevel());
        drawable.setVisible(isVisible(), false);
        if (drawable == this.f54616o0) {
            if (drawable.isStateful()) {
                drawable.setState(this.f54597b1);
            }
            drawable.setTintList(this.f54618q0);
            return;
        }
        Drawable drawable2 = this.f54611j0;
        if (drawable == drawable2 && this.f54614m0) {
            drawable2.setTintList(this.f54612k0);
        }
        if (drawable.isStateful()) {
            drawable.setState(getState());
        }
    }

    public final void w(Rect rect, RectF rectF) {
        rectF.setEmpty();
        if (Z() || Y()) {
            float f10 = this.f54627z0 + this.f54568A0;
            Drawable drawable = this.f54588U0 ? this.f54623v0 : this.f54611j0;
            float intrinsicWidth = this.f54613l0;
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
            Drawable drawable2 = this.f54588U0 ? this.f54623v0 : this.f54611j0;
            float fCeil = this.f54613l0;
            if (fCeil <= 0.0f && drawable2 != null) {
                fCeil = (float) Math.ceil(A.c(this.f54575H0, 24));
                if (drawable2.getIntrinsicHeight() <= fCeil) {
                    fCeil = drawable2.getIntrinsicHeight();
                }
            }
            float fExactCenterY = rect.exactCenterY() - (fCeil / 2.0f);
            rectF.top = fExactCenterY;
            rectF.bottom = fExactCenterY + fCeil;
        }
    }

    public final float x() {
        if (!Z() && !Y()) {
            return 0.0f;
        }
        float f10 = this.f54568A0;
        Drawable drawable = this.f54588U0 ? this.f54623v0 : this.f54611j0;
        float intrinsicWidth = this.f54613l0;
        if (intrinsicWidth <= 0.0f && drawable != null) {
            intrinsicWidth = drawable.getIntrinsicWidth();
        }
        return intrinsicWidth + f10 + this.f54569B0;
    }

    public final float y() {
        if (a0()) {
            return this.f54572E0 + this.f54619r0 + this.f54573F0;
        }
        return 0.0f;
    }

    public final float z() {
        return this.f54609h1 ? i() : this.f54600d0;
    }
}
