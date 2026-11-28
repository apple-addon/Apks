package p365rf;

import I6.P;
import J3.F;
import android.animation.TimeInterpolator;
import android.content.res.ColorStateList;
import android.content.res.Configuration;
import android.graphics.Bitmap;
import android.graphics.Canvas;
import android.graphics.Color;
import android.graphics.Paint;
import android.graphics.Rect;
import android.graphics.RectF;
import android.graphics.Typeface;
import android.os.Build;
import android.text.Layout;
import android.text.StaticLayout;
import android.text.TextPaint;
import android.text.TextUtils;
import android.view.Gravity;
import android.view.View;
import android.view.ViewGroup;
import android.view.animation.BaseInterpolator;
import java.util.WeakHashMap;
import p430v2.c;
import p468x2.E;
import p468x2.Q;
import p480xf.d;
import p480xf.f;

/* JADX INFO: renamed from: rf.c, reason: case insensitive filesystem */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public final class C6255c {

    /* JADX INFO: renamed from: A, reason: collision with root package name */
    public Typeface f74963A;

    /* JADX INFO: renamed from: B, reason: collision with root package name */
    public Typeface f74964B;

    /* JADX INFO: renamed from: C, reason: collision with root package name */
    public Typeface f74965C;

    /* JADX INFO: renamed from: D, reason: collision with root package name */
    public p480xf.a f74966D;

    /* JADX INFO: renamed from: E, reason: collision with root package name */
    public p480xf.a f74967E;

    /* JADX INFO: renamed from: G, reason: collision with root package name */
    public CharSequence f74969G;

    /* JADX INFO: renamed from: H, reason: collision with root package name */
    public CharSequence f74970H;

    /* JADX INFO: renamed from: I, reason: collision with root package name */
    public boolean f74971I;

    /* JADX INFO: renamed from: K, reason: collision with root package name */
    public Bitmap f74973K;

    /* JADX INFO: renamed from: L, reason: collision with root package name */
    public float f74974L;

    /* JADX INFO: renamed from: M, reason: collision with root package name */
    public float f74975M;

    /* JADX INFO: renamed from: N, reason: collision with root package name */
    public float f74976N;

    /* JADX INFO: renamed from: O, reason: collision with root package name */
    public float f74977O;

    /* JADX INFO: renamed from: P, reason: collision with root package name */
    public float f74978P;

    /* JADX INFO: renamed from: Q, reason: collision with root package name */
    public int f74979Q;

    /* JADX INFO: renamed from: R, reason: collision with root package name */
    public int[] f74980R;

    /* JADX INFO: renamed from: S, reason: collision with root package name */
    public boolean f74981S;

    /* JADX INFO: renamed from: T, reason: collision with root package name */
    public final TextPaint f74982T;

    /* JADX INFO: renamed from: U, reason: collision with root package name */
    public final TextPaint f74983U;

    /* JADX INFO: renamed from: V, reason: collision with root package name */
    public TimeInterpolator f74984V;

    /* JADX INFO: renamed from: W, reason: collision with root package name */
    public BaseInterpolator f74985W;

    /* JADX INFO: renamed from: X, reason: collision with root package name */
    public float f74986X;

    /* JADX INFO: renamed from: Y, reason: collision with root package name */
    public float f74987Y;

    /* JADX INFO: renamed from: Z, reason: collision with root package name */
    public float f74988Z;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final ViewGroup f74989a;

    /* JADX INFO: renamed from: a0, reason: collision with root package name */
    public ColorStateList f74990a0;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public float f74991b;

    /* JADX INFO: renamed from: b0, reason: collision with root package name */
    public float f74992b0;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public boolean f74993c;

    /* JADX INFO: renamed from: c0, reason: collision with root package name */
    public float f74994c0;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public float f74995d;

    /* JADX INFO: renamed from: d0, reason: collision with root package name */
    public float f74996d0;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public float f74997e;

    /* JADX INFO: renamed from: e0, reason: collision with root package name */
    public ColorStateList f74998e0;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public int f74999f;

    /* JADX INFO: renamed from: f0, reason: collision with root package name */
    public float f75000f0;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final Rect f75001g;

    /* JADX INFO: renamed from: g0, reason: collision with root package name */
    public float f75002g0;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final Rect f75003h;

    /* JADX INFO: renamed from: h0, reason: collision with root package name */
    public float f75004h0;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public final RectF f75005i;

    /* JADX INFO: renamed from: i0, reason: collision with root package name */
    public StaticLayout f75006i0;

    /* JADX INFO: renamed from: j0, reason: collision with root package name */
    public float f75008j0;

    /* JADX INFO: renamed from: k0, reason: collision with root package name */
    public float f75010k0;

    /* JADX INFO: renamed from: l0, reason: collision with root package name */
    public float f75011l0;

    /* JADX INFO: renamed from: m0, reason: collision with root package name */
    public CharSequence f75013m0;

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    public ColorStateList f75014n;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    public ColorStateList f75016o;

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    public int f75018p;

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    public float f75020q;

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    public float f75022r;

    /* JADX INFO: renamed from: s, reason: collision with root package name */
    public float f75023s;

    /* JADX INFO: renamed from: t, reason: collision with root package name */
    public float f75024t;

    /* JADX INFO: renamed from: u, reason: collision with root package name */
    public float f75025u;

    /* JADX INFO: renamed from: v, reason: collision with root package name */
    public float f75026v;
    public Typeface w;

    /* JADX INFO: renamed from: x, reason: collision with root package name */
    public Typeface f75027x;

    /* JADX INFO: renamed from: y, reason: collision with root package name */
    public Typeface f75028y;

    /* JADX INFO: renamed from: z, reason: collision with root package name */
    public Typeface f75029z;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public int f75007j = 16;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public int f75009k = 16;
    public float l = 15.0f;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    public float f75012m = 15.0f;

    /* JADX INFO: renamed from: F, reason: collision with root package name */
    public TextUtils.TruncateAt f74968F = TextUtils.TruncateAt.END;

    /* JADX INFO: renamed from: J, reason: collision with root package name */
    public boolean f74972J = true;

    /* JADX INFO: renamed from: n0, reason: collision with root package name */
    public int f75015n0 = 1;

    /* JADX INFO: renamed from: o0, reason: collision with root package name */
    public float f75017o0 = 0.0f;

    /* JADX INFO: renamed from: p0, reason: collision with root package name */
    public float f75019p0 = 1.0f;

    /* JADX INFO: renamed from: q0, reason: collision with root package name */
    public int f75021q0 = 1;

    /* JADX INFO: renamed from: rf.c$a */
    /* JADX INFO: compiled from: MusicApp */
    public class a implements p480xf.a.InterfaceC0889a {
        public a() {
        }

        @Override // p480xf.a.InterfaceC0889a
        public final void a(Typeface typeface) {
            C6255c c6255c = C6255c.this;
            if (c6255c.m(typeface)) {
                c6255c.i(false);
            }
        }
    }

    /* JADX INFO: renamed from: rf.c$b */
    /* JADX INFO: compiled from: MusicApp */
    public class b implements p480xf.a.InterfaceC0889a {
        public b() {
        }

        @Override // p480xf.a.InterfaceC0889a
        public final void a(Typeface typeface) {
            C6255c c6255c = C6255c.this;
            if (c6255c.o(typeface)) {
                c6255c.i(false);
            }
        }
    }

    public C6255c(ViewGroup viewGroup) {
        this.f74989a = viewGroup;
        TextPaint textPaint = new TextPaint(129);
        this.f74982T = textPaint;
        this.f74983U = new TextPaint(textPaint);
        this.f75003h = new Rect();
        this.f75001g = new Rect();
        this.f75005i = new RectF();
        float f10 = this.f74995d;
        this.f74997e = P.a(1.0f, f10, 0.5f, f10);
        h(viewGroup.getContext().getResources().getConfiguration());
    }

    public static int a(float f10, int i10, int i11) {
        float f11 = 1.0f - f10;
        return Color.argb(Math.round((Color.alpha(i11) * f10) + (Color.alpha(i10) * f11)), Math.round((Color.red(i11) * f10) + (Color.red(i10) * f11)), Math.round((Color.green(i11) * f10) + (Color.green(i10) * f11)), Math.round((Color.blue(i11) * f10) + (Color.blue(i10) * f11)));
    }

    public static float g(float f10, float f11, float f12, TimeInterpolator timeInterpolator) {
        if (timeInterpolator != null) {
            f12 = timeInterpolator.getInterpolation(f12);
        }
        return Xe.b.a(f10, f11, f12);
    }

    public final boolean b(CharSequence charSequence) {
        WeakHashMap<View, Q> weakHashMap = E.f82782a;
        boolean z10 = this.f74989a.getLayoutDirection() == 1;
        if (this.f74972J) {
            return (z10 ? c.f77209d : c.f77208c).b(charSequence.length(), charSequence);
        }
        return z10;
    }

    public final void c(float f10, boolean z10) throws t.a {
        float f11;
        float f12;
        Typeface typeface;
        boolean z11;
        Layout.Alignment alignment;
        if (this.f74969G == null) {
            return;
        }
        float fWidth = this.f75003h.width();
        float fWidth2 = this.f75001g.width();
        if (Math.abs(f10 - 1.0f) < 1.0E-5f) {
            f11 = this.f75012m;
            f12 = this.f75000f0;
            this.f74974L = 1.0f;
            typeface = this.w;
        } else {
            float f13 = this.l;
            float f14 = this.f75002g0;
            Typeface typeface2 = this.f75029z;
            if (Math.abs(f10 - 0.0f) < 1.0E-5f) {
                this.f74974L = 1.0f;
            } else {
                this.f74974L = g(this.l, this.f75012m, f10, this.f74985W) / this.l;
            }
            float f15 = this.f75012m / this.l;
            fWidth = (z10 || this.f74993c || fWidth2 * f15 <= fWidth) ? fWidth2 : Math.min(fWidth / f15, fWidth2);
            f11 = f13;
            f12 = f14;
            typeface = typeface2;
        }
        TextPaint textPaint = this.f74982T;
        if (fWidth > 0.0f) {
            boolean z12 = this.f74975M != f11;
            boolean z13 = this.f75004h0 != f12;
            boolean z14 = this.f74965C != typeface;
            StaticLayout staticLayout = this.f75006i0;
            boolean z15 = z12 || z13 || (staticLayout != null && (fWidth > ((float) staticLayout.getWidth()) ? 1 : (fWidth == ((float) staticLayout.getWidth()) ? 0 : -1)) != 0) || z14 || this.f74981S;
            this.f74975M = f11;
            this.f75004h0 = f12;
            this.f74965C = typeface;
            this.f74981S = false;
            textPaint.setLinearText(this.f74974L != 1.0f);
            z11 = z15;
        } else {
            z11 = false;
        }
        if (this.f74970H == null || z11) {
            textPaint.setTextSize(this.f74975M);
            textPaint.setTypeface(this.f74965C);
            textPaint.setLetterSpacing(this.f75004h0);
            boolean zB = b(this.f74969G);
            this.f74971I = zB;
            int i10 = this.f75015n0;
            if (i10 <= 1 || (zB && !this.f74993c)) {
                i10 = 1;
            }
            if (i10 == 1) {
                alignment = Layout.Alignment.ALIGN_NORMAL;
            } else {
                int absoluteGravity = Gravity.getAbsoluteGravity(this.f75007j, zB ? 1 : 0) & 7;
                if (absoluteGravity == 1) {
                    alignment = Layout.Alignment.ALIGN_CENTER;
                } else if (absoluteGravity != 5) {
                    alignment = this.f74971I ? Layout.Alignment.ALIGN_OPPOSITE : Layout.Alignment.ALIGN_NORMAL;
                } else {
                    alignment = this.f74971I ? Layout.Alignment.ALIGN_NORMAL : Layout.Alignment.ALIGN_OPPOSITE;
                }
            }
            t tVar = new t(this.f74969G, textPaint, (int) fWidth);
            tVar.l = this.f74968F;
            tVar.f75118k = zB;
            tVar.f75112e = alignment;
            tVar.f75117j = false;
            tVar.f75113f = i10;
            float f16 = this.f75017o0;
            float f17 = this.f75019p0;
            tVar.f75114g = f16;
            tVar.f75115h = f17;
            tVar.f75116i = this.f75021q0;
            StaticLayout staticLayoutA = tVar.a();
            staticLayoutA.getClass();
            this.f75006i0 = staticLayoutA;
            this.f74970H = staticLayoutA.getText();
        }
    }

    public final void d(Canvas canvas) {
        int iSave = canvas.save();
        if (this.f74970H != null) {
            RectF rectF = this.f75005i;
            if (rectF.width() <= 0.0f || rectF.height() <= 0.0f) {
                return;
            }
            TextPaint textPaint = this.f74982T;
            textPaint.setTextSize(this.f74975M);
            float f10 = this.f75025u;
            float f11 = this.f75026v;
            float f12 = this.f74974L;
            if (f12 != 1.0f && !this.f74993c) {
                canvas.scale(f12, f12, f10, f11);
            }
            if (this.f75015n0 <= 1 || ((this.f74971I && !this.f74993c) || (this.f74993c && this.f74991b <= this.f74997e))) {
                canvas.translate(f10, f11);
                this.f75006i0.draw(canvas);
            } else {
                float lineStart = this.f75025u - this.f75006i0.getLineStart(0);
                int alpha = textPaint.getAlpha();
                canvas.translate(lineStart, f11);
                if (!this.f74993c) {
                    textPaint.setAlpha((int) (this.f75011l0 * alpha));
                    if (Build.VERSION.SDK_INT >= 31) {
                        textPaint.setShadowLayer(this.f74976N, this.f74977O, this.f74978P, F2.a.d(this.f74979Q, textPaint.getAlpha()));
                    }
                    this.f75006i0.draw(canvas);
                }
                if (!this.f74993c) {
                    textPaint.setAlpha((int) (this.f75010k0 * alpha));
                }
                int i10 = Build.VERSION.SDK_INT;
                if (i10 >= 31) {
                    textPaint.setShadowLayer(this.f74976N, this.f74977O, this.f74978P, F2.a.d(this.f74979Q, textPaint.getAlpha()));
                }
                int lineBaseline = this.f75006i0.getLineBaseline(0);
                CharSequence charSequence = this.f75013m0;
                float f13 = lineBaseline;
                canvas.drawText(charSequence, 0, charSequence.length(), 0.0f, f13, textPaint);
                if (i10 >= 31) {
                    textPaint.setShadowLayer(this.f74976N, this.f74977O, this.f74978P, this.f74979Q);
                }
                if (!this.f74993c) {
                    String strTrim = this.f75013m0.toString().trim();
                    if (strTrim.endsWith("…")) {
                        strTrim = F.c(1, 0, strTrim);
                    }
                    String str = strTrim;
                    textPaint.setAlpha(alpha);
                    canvas.drawText(str, 0, Math.min(this.f75006i0.getLineEnd(0), str.length()), 0.0f, f13, (Paint) textPaint);
                }
                canvas = canvas;
            }
            canvas.restoreToCount(iSave);
        }
    }

    public final float e() {
        TextPaint textPaint = this.f74983U;
        textPaint.setTextSize(this.f75012m);
        textPaint.setTypeface(this.w);
        textPaint.setLetterSpacing(this.f75000f0);
        return -textPaint.ascent();
    }

    public final int f(ColorStateList colorStateList) {
        if (colorStateList == null) {
            return 0;
        }
        int[] iArr = this.f74980R;
        return iArr != null ? colorStateList.getColorForState(iArr, 0) : colorStateList.getDefaultColor();
    }

    public final void h(Configuration configuration) {
        if (Build.VERSION.SDK_INT >= 31) {
            Typeface typeface = this.f75028y;
            if (typeface != null) {
                this.f75027x = f.a(configuration, typeface);
            }
            Typeface typeface2 = this.f74964B;
            if (typeface2 != null) {
                this.f74963A = f.a(configuration, typeface2);
            }
            Typeface typeface3 = this.f75027x;
            if (typeface3 == null) {
                typeface3 = this.f75028y;
            }
            this.w = typeface3;
            Typeface typeface4 = this.f74963A;
            if (typeface4 == null) {
                typeface4 = this.f74964B;
            }
            this.f75029z = typeface4;
            i(true);
        }
    }

    public final void i(boolean z10) {
        float fMeasureText;
        float f10;
        StaticLayout staticLayout;
        ViewGroup viewGroup = this.f74989a;
        if ((viewGroup.getHeight() <= 0 || viewGroup.getWidth() <= 0) && !z10) {
            return;
        }
        c(1.0f, z10);
        CharSequence charSequence = this.f74970H;
        TextPaint textPaint = this.f74982T;
        if (charSequence != null && (staticLayout = this.f75006i0) != null) {
            this.f75013m0 = TextUtils.ellipsize(charSequence, textPaint, staticLayout.getWidth(), this.f74968F);
        }
        CharSequence charSequence2 = this.f75013m0;
        if (charSequence2 != null) {
            this.f75008j0 = textPaint.measureText(charSequence2, 0, charSequence2.length());
        } else {
            this.f75008j0 = 0.0f;
        }
        int absoluteGravity = Gravity.getAbsoluteGravity(this.f75009k, this.f74971I ? 1 : 0);
        int i10 = absoluteGravity & 112;
        Rect rect = this.f75003h;
        if (i10 == 48) {
            this.f75022r = rect.top;
        } else if (i10 != 80) {
            this.f75022r = rect.centerY() - ((textPaint.descent() - textPaint.ascent()) / 2.0f);
        } else {
            this.f75022r = textPaint.ascent() + rect.bottom;
        }
        int i11 = absoluteGravity & 8388615;
        if (i11 == 1) {
            this.f75024t = rect.centerX() - (this.f75008j0 / 2.0f);
        } else if (i11 != 5) {
            this.f75024t = rect.left;
        } else {
            this.f75024t = rect.right - this.f75008j0;
        }
        c(0.0f, z10);
        StaticLayout staticLayout2 = this.f75006i0;
        float height = staticLayout2 != null ? staticLayout2.getHeight() : 0.0f;
        StaticLayout staticLayout3 = this.f75006i0;
        if (staticLayout3 == null || this.f75015n0 <= 1) {
            CharSequence charSequence3 = this.f74970H;
            fMeasureText = charSequence3 != null ? textPaint.measureText(charSequence3, 0, charSequence3.length()) : 0.0f;
        } else {
            fMeasureText = staticLayout3.getWidth();
        }
        StaticLayout staticLayout4 = this.f75006i0;
        this.f75018p = staticLayout4 != null ? staticLayout4.getLineCount() : 0;
        int absoluteGravity2 = Gravity.getAbsoluteGravity(this.f75007j, this.f74971I ? 1 : 0);
        int i12 = absoluteGravity2 & 112;
        Rect rect2 = this.f75001g;
        if (i12 == 48) {
            this.f75020q = rect2.top;
        } else if (i12 != 80) {
            this.f75020q = rect2.centerY() - (height / 2.0f);
        } else {
            this.f75020q = textPaint.descent() + (rect2.bottom - height);
        }
        int i13 = absoluteGravity2 & 8388615;
        if (i13 == 1) {
            this.f75023s = rect2.centerX() - (fMeasureText / 2.0f);
        } else if (i13 != 5) {
            this.f75023s = rect2.left;
        } else {
            this.f75023s = rect2.right - fMeasureText;
        }
        Bitmap bitmap = this.f74973K;
        if (bitmap != null) {
            bitmap.recycle();
            this.f74973K = null;
        }
        q(this.f74991b);
        float f11 = this.f74991b;
        boolean z11 = this.f74993c;
        RectF rectF = this.f75005i;
        if (z11) {
            if (f11 < this.f74997e) {
                rect = rect2;
            }
            rectF.set(rect);
        } else {
            rectF.left = g(rect2.left, rect.left, f11, this.f74984V);
            rectF.top = g(this.f75020q, this.f75022r, f11, this.f74984V);
            rectF.right = g(rect2.right, rect.right, f11, this.f74984V);
            rectF.bottom = g(rect2.bottom, rect.bottom, f11, this.f74984V);
        }
        if (!this.f74993c) {
            this.f75025u = g(this.f75023s, this.f75024t, f11, this.f74984V);
            this.f75026v = g(this.f75020q, this.f75022r, f11, this.f74984V);
            q(f11);
            f10 = f11;
        } else if (f11 < this.f74997e) {
            this.f75025u = this.f75023s;
            this.f75026v = this.f75020q;
            q(0.0f);
            f10 = 0.0f;
        } else {
            this.f75025u = this.f75024t;
            this.f75026v = this.f75022r - Math.max(0, this.f74999f);
            q(1.0f);
            f10 = 1.0f;
        }
        p293o3.b bVar = Xe.b.f26356b;
        this.f75010k0 = 1.0f - g(0.0f, 1.0f, 1.0f - f11, bVar);
        WeakHashMap<View, Q> weakHashMap = E.f82782a;
        viewGroup.postInvalidateOnAnimation();
        this.f75011l0 = g(1.0f, 0.0f, f11, bVar);
        viewGroup.postInvalidateOnAnimation();
        ColorStateList colorStateList = this.f75016o;
        ColorStateList colorStateList2 = this.f75014n;
        if (colorStateList != colorStateList2) {
            textPaint.setColor(a(f10, f(colorStateList2), f(this.f75016o)));
        } else {
            textPaint.setColor(f(colorStateList));
        }
        int i14 = Build.VERSION.SDK_INT;
        float f12 = this.f75000f0;
        float f13 = this.f75002g0;
        if (f12 != f13) {
            textPaint.setLetterSpacing(g(f13, f12, f11, bVar));
        } else {
            textPaint.setLetterSpacing(f12);
        }
        this.f74976N = Xe.b.a(this.f74992b0, this.f74986X, f11);
        this.f74977O = Xe.b.a(this.f74994c0, this.f74987Y, f11);
        this.f74978P = Xe.b.a(this.f74996d0, this.f74988Z, f11);
        int iA = a(f11, f(this.f74998e0), f(this.f74990a0));
        this.f74979Q = iA;
        textPaint.setShadowLayer(this.f74976N, this.f74977O, this.f74978P, iA);
        if (this.f74993c) {
            int alpha = textPaint.getAlpha();
            float f14 = this.f74997e;
            textPaint.setAlpha((int) ((f11 <= f14 ? Xe.b.b(1.0f, 0.0f, this.f74995d, f14, f11) : Xe.b.b(0.0f, 1.0f, f14, 1.0f, f11)) * alpha));
            if (i14 >= 31) {
                textPaint.setShadowLayer(this.f74976N, this.f74977O, this.f74978P, F2.a.d(this.f74979Q, textPaint.getAlpha()));
            }
        }
        viewGroup.postInvalidateOnAnimation();
    }

    public final void j(ColorStateList colorStateList) {
        if (this.f75016o == colorStateList && this.f75014n == colorStateList) {
            return;
        }
        this.f75016o = colorStateList;
        this.f75014n = colorStateList;
        i(false);
    }

    public final void k(int i10) {
        ViewGroup viewGroup = this.f74989a;
        d dVar = new d(viewGroup.getContext(), i10);
        ColorStateList colorStateList = dVar.f83837j;
        if (colorStateList != null) {
            this.f75016o = colorStateList;
        }
        float f10 = dVar.f83838k;
        if (f10 != 0.0f) {
            this.f75012m = f10;
        }
        ColorStateList colorStateList2 = dVar.f83828a;
        if (colorStateList2 != null) {
            this.f74990a0 = colorStateList2;
        }
        this.f74987Y = dVar.f83832e;
        this.f74988Z = dVar.f83833f;
        this.f74986X = dVar.f83834g;
        this.f75000f0 = dVar.f83836i;
        p480xf.a aVar = this.f74967E;
        if (aVar != null) {
            aVar.f83827c = true;
        }
        a aVar2 = new a();
        dVar.a();
        this.f74967E = new p480xf.a(aVar2, dVar.f83840n);
        dVar.c(viewGroup.getContext(), this.f74967E);
        i(false);
    }

    public final void l(int i10) {
        if (this.f75009k != i10) {
            this.f75009k = i10;
            i(false);
        }
    }

    public final boolean m(Typeface typeface) {
        p480xf.a aVar = this.f74967E;
        if (aVar != null) {
            aVar.f83827c = true;
        }
        if (this.f75028y == typeface) {
            return false;
        }
        this.f75028y = typeface;
        Typeface typefaceA = f.a(this.f74989a.getContext().getResources().getConfiguration(), typeface);
        this.f75027x = typefaceA;
        if (typefaceA == null) {
            typefaceA = this.f75028y;
        }
        this.w = typefaceA;
        return true;
    }

    public final void n(int i10) {
        ViewGroup viewGroup = this.f74989a;
        d dVar = new d(viewGroup.getContext(), i10);
        ColorStateList colorStateList = dVar.f83837j;
        if (colorStateList != null) {
            this.f75014n = colorStateList;
        }
        float f10 = dVar.f83838k;
        if (f10 != 0.0f) {
            this.l = f10;
        }
        ColorStateList colorStateList2 = dVar.f83828a;
        if (colorStateList2 != null) {
            this.f74998e0 = colorStateList2;
        }
        this.f74994c0 = dVar.f83832e;
        this.f74996d0 = dVar.f83833f;
        this.f74992b0 = dVar.f83834g;
        this.f75002g0 = dVar.f83836i;
        p480xf.a aVar = this.f74966D;
        if (aVar != null) {
            aVar.f83827c = true;
        }
        b bVar = new b();
        dVar.a();
        this.f74966D = new p480xf.a(bVar, dVar.f83840n);
        dVar.c(viewGroup.getContext(), this.f74966D);
        i(false);
    }

    public final boolean o(Typeface typeface) {
        p480xf.a aVar = this.f74966D;
        if (aVar != null) {
            aVar.f83827c = true;
        }
        if (this.f74964B == typeface) {
            return false;
        }
        this.f74964B = typeface;
        Typeface typefaceA = f.a(this.f74989a.getContext().getResources().getConfiguration(), typeface);
        this.f74963A = typefaceA;
        if (typefaceA == null) {
            typefaceA = this.f74964B;
        }
        this.f75029z = typefaceA;
        return true;
    }

    public final void p(float f10) {
        float f11;
        float fE = Bd.c.e(f10, 0.0f, 1.0f);
        if (fE != this.f74991b) {
            this.f74991b = fE;
            boolean z10 = this.f74993c;
            RectF rectF = this.f75005i;
            Rect rect = this.f75003h;
            Rect rect2 = this.f75001g;
            if (z10) {
                if (fE < this.f74997e) {
                    rect = rect2;
                }
                rectF.set(rect);
            } else {
                rectF.left = g(rect2.left, rect.left, fE, this.f74984V);
                rectF.top = g(this.f75020q, this.f75022r, fE, this.f74984V);
                rectF.right = g(rect2.right, rect.right, fE, this.f74984V);
                rectF.bottom = g(rect2.bottom, rect.bottom, fE, this.f74984V);
            }
            if (!this.f74993c) {
                this.f75025u = g(this.f75023s, this.f75024t, fE, this.f74984V);
                this.f75026v = g(this.f75020q, this.f75022r, fE, this.f74984V);
                q(fE);
                f11 = fE;
            } else if (fE < this.f74997e) {
                this.f75025u = this.f75023s;
                this.f75026v = this.f75020q;
                q(0.0f);
                f11 = 0.0f;
            } else {
                this.f75025u = this.f75024t;
                this.f75026v = this.f75022r - Math.max(0, this.f74999f);
                q(1.0f);
                f11 = 1.0f;
            }
            p293o3.b bVar = Xe.b.f26356b;
            this.f75010k0 = 1.0f - g(0.0f, 1.0f, 1.0f - fE, bVar);
            WeakHashMap<View, Q> weakHashMap = E.f82782a;
            ViewGroup viewGroup = this.f74989a;
            viewGroup.postInvalidateOnAnimation();
            this.f75011l0 = g(1.0f, 0.0f, fE, bVar);
            viewGroup.postInvalidateOnAnimation();
            ColorStateList colorStateList = this.f75016o;
            ColorStateList colorStateList2 = this.f75014n;
            TextPaint textPaint = this.f74982T;
            if (colorStateList != colorStateList2) {
                textPaint.setColor(a(f11, f(colorStateList2), f(this.f75016o)));
            } else {
                textPaint.setColor(f(colorStateList));
            }
            int i10 = Build.VERSION.SDK_INT;
            float f12 = this.f75000f0;
            float f13 = this.f75002g0;
            if (f12 != f13) {
                textPaint.setLetterSpacing(g(f13, f12, fE, bVar));
            } else {
                textPaint.setLetterSpacing(f12);
            }
            this.f74976N = Xe.b.a(this.f74992b0, this.f74986X, fE);
            this.f74977O = Xe.b.a(this.f74994c0, this.f74987Y, fE);
            this.f74978P = Xe.b.a(this.f74996d0, this.f74988Z, fE);
            int iA = a(fE, f(this.f74998e0), f(this.f74990a0));
            this.f74979Q = iA;
            textPaint.setShadowLayer(this.f74976N, this.f74977O, this.f74978P, iA);
            if (this.f74993c) {
                int alpha = textPaint.getAlpha();
                float f14 = this.f74997e;
                textPaint.setAlpha((int) ((fE <= f14 ? Xe.b.b(1.0f, 0.0f, this.f74995d, f14, fE) : Xe.b.b(0.0f, 1.0f, f14, 1.0f, fE)) * alpha));
                if (i10 >= 31) {
                    textPaint.setShadowLayer(this.f74976N, this.f74977O, this.f74978P, F2.a.d(this.f74979Q, textPaint.getAlpha()));
                }
            }
            viewGroup.postInvalidateOnAnimation();
        }
    }

    public final void q(float f10) throws t.a {
        c(f10, false);
        WeakHashMap<View, Q> weakHashMap = E.f82782a;
        this.f74989a.postInvalidateOnAnimation();
    }
}
