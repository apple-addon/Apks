package p855rf;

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
import p035Bd.C0354c;
import p111F2.C1236a;
import p177I6.C2282P;
import p195J3.C2454F;
import p491Xe.C7829b;
import p788o3.C21044b;
import p907v2.C23637c;
import p943x2.C24861E;
import p943x2.C24873Q;
import p956xf.C25114a;
import p956xf.C25117d;
import p956xf.C25119f;

/* JADX INFO: renamed from: rf.c */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public final class C22963c {

    /* JADX INFO: renamed from: A */
    public Typeface f76685A;

    /* JADX INFO: renamed from: B */
    public Typeface f76686B;

    /* JADX INFO: renamed from: C */
    public Typeface f76687C;

    /* JADX INFO: renamed from: D */
    public C25114a f76688D;

    /* JADX INFO: renamed from: E */
    public C25114a f76689E;

    /* JADX INFO: renamed from: G */
    public CharSequence f76691G;

    /* JADX INFO: renamed from: H */
    public CharSequence f76692H;

    /* JADX INFO: renamed from: I */
    public boolean f76693I;

    /* JADX INFO: renamed from: K */
    public Bitmap f76695K;

    /* JADX INFO: renamed from: L */
    public float f76696L;

    /* JADX INFO: renamed from: M */
    public float f76697M;

    /* JADX INFO: renamed from: N */
    public float f76698N;

    /* JADX INFO: renamed from: O */
    public float f76699O;

    /* JADX INFO: renamed from: P */
    public float f76700P;

    /* JADX INFO: renamed from: Q */
    public int f76701Q;

    /* JADX INFO: renamed from: R */
    public int[] f76702R;

    /* JADX INFO: renamed from: S */
    public boolean f76703S;

    /* JADX INFO: renamed from: T */
    public final TextPaint f76704T;

    /* JADX INFO: renamed from: U */
    public final TextPaint f76705U;

    /* JADX INFO: renamed from: V */
    public TimeInterpolator f76706V;

    /* JADX INFO: renamed from: W */
    public BaseInterpolator f76707W;

    /* JADX INFO: renamed from: X */
    public float f76708X;

    /* JADX INFO: renamed from: Y */
    public float f76709Y;

    /* JADX INFO: renamed from: Z */
    public float f76710Z;

    /* JADX INFO: renamed from: a */
    public final ViewGroup f76711a;

    /* JADX INFO: renamed from: a0 */
    public ColorStateList f76712a0;

    /* JADX INFO: renamed from: b */
    public float f76713b;

    /* JADX INFO: renamed from: b0 */
    public float f76714b0;

    /* JADX INFO: renamed from: c */
    public boolean f76715c;

    /* JADX INFO: renamed from: c0 */
    public float f76716c0;

    /* JADX INFO: renamed from: d */
    public float f76717d;

    /* JADX INFO: renamed from: d0 */
    public float f76718d0;

    /* JADX INFO: renamed from: e */
    public float f76719e;

    /* JADX INFO: renamed from: e0 */
    public ColorStateList f76720e0;

    /* JADX INFO: renamed from: f */
    public int f76721f;

    /* JADX INFO: renamed from: f0 */
    public float f76722f0;

    /* JADX INFO: renamed from: g */
    public final Rect f76723g;

    /* JADX INFO: renamed from: g0 */
    public float f76724g0;

    /* JADX INFO: renamed from: h */
    public final Rect f76725h;

    /* JADX INFO: renamed from: h0 */
    public float f76726h0;

    /* JADX INFO: renamed from: i */
    public final RectF f76727i;

    /* JADX INFO: renamed from: i0 */
    public StaticLayout f76728i0;

    /* JADX INFO: renamed from: j0 */
    public float f76730j0;

    /* JADX INFO: renamed from: k0 */
    public float f76732k0;

    /* JADX INFO: renamed from: l0 */
    public float f76734l0;

    /* JADX INFO: renamed from: m0 */
    public CharSequence f76736m0;

    /* JADX INFO: renamed from: n */
    public ColorStateList f76737n;

    /* JADX INFO: renamed from: o */
    public ColorStateList f76739o;

    /* JADX INFO: renamed from: p */
    public int f76741p;

    /* JADX INFO: renamed from: q */
    public float f76743q;

    /* JADX INFO: renamed from: r */
    public float f76745r;

    /* JADX INFO: renamed from: s */
    public float f76746s;

    /* JADX INFO: renamed from: t */
    public float f76747t;

    /* JADX INFO: renamed from: u */
    public float f76748u;

    /* JADX INFO: renamed from: v */
    public float f76749v;

    /* JADX INFO: renamed from: w */
    public Typeface f76750w;

    /* JADX INFO: renamed from: x */
    public Typeface f76751x;

    /* JADX INFO: renamed from: y */
    public Typeface f76752y;

    /* JADX INFO: renamed from: z */
    public Typeface f76753z;

    /* JADX INFO: renamed from: j */
    public int f76729j = 16;

    /* JADX INFO: renamed from: k */
    public int f76731k = 16;

    /* JADX INFO: renamed from: l */
    public float f76733l = 15.0f;

    /* JADX INFO: renamed from: m */
    public float f76735m = 15.0f;

    /* JADX INFO: renamed from: F */
    public TextUtils.TruncateAt f76690F = TextUtils.TruncateAt.END;

    /* JADX INFO: renamed from: J */
    public boolean f76694J = true;

    /* JADX INFO: renamed from: n0 */
    public int f76738n0 = 1;

    /* JADX INFO: renamed from: o0 */
    public float f76740o0 = 0.0f;

    /* JADX INFO: renamed from: p0 */
    public float f76742p0 = 1.0f;

    /* JADX INFO: renamed from: q0 */
    public int f76744q0 = 1;

    /* JADX INFO: renamed from: rf.c$a */
    /* JADX INFO: compiled from: MusicApp */
    public class a implements C25114a.a {
        public a() {
        }

        @Override // p956xf.C25114a.a
        /* JADX INFO: renamed from: a */
        public final void mo29303a(Typeface typeface) {
            C22963c c22963c = C22963c.this;
            if (c22963c.m29298m(typeface)) {
                c22963c.m29294i(false);
            }
        }
    }

    /* JADX INFO: renamed from: rf.c$b */
    /* JADX INFO: compiled from: MusicApp */
    public class b implements C25114a.a {
        public b() {
        }

        @Override // p956xf.C25114a.a
        /* JADX INFO: renamed from: a */
        public final void mo29303a(Typeface typeface) {
            C22963c c22963c = C22963c.this;
            if (c22963c.m29300o(typeface)) {
                c22963c.m29294i(false);
            }
        }
    }

    public C22963c(ViewGroup viewGroup) {
        this.f76711a = viewGroup;
        TextPaint textPaint = new TextPaint(129);
        this.f76704T = textPaint;
        this.f76705U = new TextPaint(textPaint);
        this.f76725h = new Rect();
        this.f76723g = new Rect();
        this.f76727i = new RectF();
        float f10 = this.f76717d;
        this.f76719e = C2282P.m3637a(1.0f, f10, 0.5f, f10);
        m29293h(viewGroup.getContext().getResources().getConfiguration());
    }

    /* JADX INFO: renamed from: a */
    public static int m29286a(float f10, int i10, int i11) {
        float f11 = 1.0f - f10;
        return Color.argb(Math.round((Color.alpha(i11) * f10) + (Color.alpha(i10) * f11)), Math.round((Color.red(i11) * f10) + (Color.red(i10) * f11)), Math.round((Color.green(i11) * f10) + (Color.green(i10) * f11)), Math.round((Color.blue(i11) * f10) + (Color.blue(i10) * f11)));
    }

    /* JADX INFO: renamed from: g */
    public static float m29287g(float f10, float f11, float f12, TimeInterpolator timeInterpolator) {
        if (timeInterpolator != null) {
            f12 = timeInterpolator.getInterpolation(f12);
        }
        return C7829b.m10265a(f10, f11, f12);
    }

    /* JADX INFO: renamed from: b */
    public final boolean m29288b(CharSequence charSequence) {
        WeakHashMap<View, C24873Q> weakHashMap = C24861E.f84630a;
        boolean z10 = this.f76711a.getLayoutDirection() == 1;
        if (this.f76694J) {
            return (z10 ? C23637c.f78965d : C23637c.f78964c).m29981b(charSequence.length(), charSequence);
        }
        return z10;
    }

    /* JADX INFO: renamed from: c */
    public final void m29289c(float f10, boolean z10) throws C22980t.a {
        float f11;
        float f12;
        Typeface typeface;
        boolean z11;
        Layout.Alignment alignment;
        if (this.f76691G == null) {
            return;
        }
        float fWidth = this.f76725h.width();
        float fWidth2 = this.f76723g.width();
        if (Math.abs(f10 - 1.0f) < 1.0E-5f) {
            f11 = this.f76735m;
            f12 = this.f76722f0;
            this.f76696L = 1.0f;
            typeface = this.f76750w;
        } else {
            float f13 = this.f76733l;
            float f14 = this.f76724g0;
            Typeface typeface2 = this.f76753z;
            if (Math.abs(f10 - 0.0f) < 1.0E-5f) {
                this.f76696L = 1.0f;
            } else {
                this.f76696L = m29287g(this.f76733l, this.f76735m, f10, this.f76707W) / this.f76733l;
            }
            float f15 = this.f76735m / this.f76733l;
            fWidth = (z10 || this.f76715c || fWidth2 * f15 <= fWidth) ? fWidth2 : Math.min(fWidth / f15, fWidth2);
            f11 = f13;
            f12 = f14;
            typeface = typeface2;
        }
        TextPaint textPaint = this.f76704T;
        if (fWidth > 0.0f) {
            boolean z12 = this.f76697M != f11;
            boolean z13 = this.f76726h0 != f12;
            boolean z14 = this.f76687C != typeface;
            StaticLayout staticLayout = this.f76728i0;
            boolean z15 = z12 || z13 || (staticLayout != null && (fWidth > ((float) staticLayout.getWidth()) ? 1 : (fWidth == ((float) staticLayout.getWidth()) ? 0 : -1)) != 0) || z14 || this.f76703S;
            this.f76697M = f11;
            this.f76726h0 = f12;
            this.f76687C = typeface;
            this.f76703S = false;
            textPaint.setLinearText(this.f76696L != 1.0f);
            z11 = z15;
        } else {
            z11 = false;
        }
        if (this.f76692H == null || z11) {
            textPaint.setTextSize(this.f76697M);
            textPaint.setTypeface(this.f76687C);
            textPaint.setLetterSpacing(this.f76726h0);
            boolean zM29288b = m29288b(this.f76691G);
            this.f76693I = zM29288b;
            int i10 = this.f76738n0;
            if (i10 <= 1 || (zM29288b && !this.f76715c)) {
                i10 = 1;
            }
            if (i10 == 1) {
                alignment = Layout.Alignment.ALIGN_NORMAL;
            } else {
                int absoluteGravity = Gravity.getAbsoluteGravity(this.f76729j, zM29288b ? 1 : 0) & 7;
                if (absoluteGravity == 1) {
                    alignment = Layout.Alignment.ALIGN_CENTER;
                } else if (absoluteGravity != 5) {
                    alignment = this.f76693I ? Layout.Alignment.ALIGN_OPPOSITE : Layout.Alignment.ALIGN_NORMAL;
                } else {
                    alignment = this.f76693I ? Layout.Alignment.ALIGN_NORMAL : Layout.Alignment.ALIGN_OPPOSITE;
                }
            }
            C22980t c22980t = new C22980t(this.f76691G, textPaint, (int) fWidth);
            c22980t.f76844l = this.f76690F;
            c22980t.f76843k = zM29288b;
            c22980t.f76837e = alignment;
            c22980t.f76842j = false;
            c22980t.f76838f = i10;
            float f16 = this.f76740o0;
            float f17 = this.f76742p0;
            c22980t.f76839g = f16;
            c22980t.f76840h = f17;
            c22980t.f76841i = this.f76744q0;
            StaticLayout staticLayoutM29312a = c22980t.m29312a();
            staticLayoutM29312a.getClass();
            this.f76728i0 = staticLayoutM29312a;
            this.f76692H = staticLayoutM29312a.getText();
        }
    }

    /* JADX INFO: renamed from: d */
    public final void m29290d(Canvas canvas) {
        int iSave = canvas.save();
        if (this.f76692H != null) {
            RectF rectF = this.f76727i;
            if (rectF.width() <= 0.0f || rectF.height() <= 0.0f) {
                return;
            }
            TextPaint textPaint = this.f76704T;
            textPaint.setTextSize(this.f76697M);
            float f10 = this.f76748u;
            float f11 = this.f76749v;
            float f12 = this.f76696L;
            if (f12 != 1.0f && !this.f76715c) {
                canvas.scale(f12, f12, f10, f11);
            }
            if (this.f76738n0 <= 1 || ((this.f76693I && !this.f76715c) || (this.f76715c && this.f76713b <= this.f76719e))) {
                canvas.translate(f10, f11);
                this.f76728i0.draw(canvas);
            } else {
                float lineStart = this.f76748u - this.f76728i0.getLineStart(0);
                int alpha = textPaint.getAlpha();
                canvas.translate(lineStart, f11);
                if (!this.f76715c) {
                    textPaint.setAlpha((int) (this.f76734l0 * alpha));
                    if (Build.VERSION.SDK_INT >= 31) {
                        textPaint.setShadowLayer(this.f76698N, this.f76699O, this.f76700P, C1236a.m2152d(this.f76701Q, textPaint.getAlpha()));
                    }
                    this.f76728i0.draw(canvas);
                }
                if (!this.f76715c) {
                    textPaint.setAlpha((int) (this.f76732k0 * alpha));
                }
                int i10 = Build.VERSION.SDK_INT;
                if (i10 >= 31) {
                    textPaint.setShadowLayer(this.f76698N, this.f76699O, this.f76700P, C1236a.m2152d(this.f76701Q, textPaint.getAlpha()));
                }
                int lineBaseline = this.f76728i0.getLineBaseline(0);
                CharSequence charSequence = this.f76736m0;
                float f13 = lineBaseline;
                canvas.drawText(charSequence, 0, charSequence.length(), 0.0f, f13, textPaint);
                if (i10 >= 31) {
                    textPaint.setShadowLayer(this.f76698N, this.f76699O, this.f76700P, this.f76701Q);
                }
                if (!this.f76715c) {
                    String strTrim = this.f76736m0.toString().trim();
                    if (strTrim.endsWith("…")) {
                        strTrim = C2454F.m3865c(1, 0, strTrim);
                    }
                    String str = strTrim;
                    textPaint.setAlpha(alpha);
                    canvas.drawText(str, 0, Math.min(this.f76728i0.getLineEnd(0), str.length()), 0.0f, f13, (Paint) textPaint);
                }
                canvas = canvas;
            }
            canvas.restoreToCount(iSave);
        }
    }

    /* JADX INFO: renamed from: e */
    public final float m29291e() {
        TextPaint textPaint = this.f76705U;
        textPaint.setTextSize(this.f76735m);
        textPaint.setTypeface(this.f76750w);
        textPaint.setLetterSpacing(this.f76722f0);
        return -textPaint.ascent();
    }

    /* JADX INFO: renamed from: f */
    public final int m29292f(ColorStateList colorStateList) {
        if (colorStateList == null) {
            return 0;
        }
        int[] iArr = this.f76702R;
        return iArr != null ? colorStateList.getColorForState(iArr, 0) : colorStateList.getDefaultColor();
    }

    /* JADX INFO: renamed from: h */
    public final void m29293h(Configuration configuration) {
        if (Build.VERSION.SDK_INT >= 31) {
            Typeface typeface = this.f76752y;
            if (typeface != null) {
                this.f76751x = C25119f.m31244a(configuration, typeface);
            }
            Typeface typeface2 = this.f76686B;
            if (typeface2 != null) {
                this.f76685A = C25119f.m31244a(configuration, typeface2);
            }
            Typeface typeface3 = this.f76751x;
            if (typeface3 == null) {
                typeface3 = this.f76752y;
            }
            this.f76750w = typeface3;
            Typeface typeface4 = this.f76685A;
            if (typeface4 == null) {
                typeface4 = this.f76686B;
            }
            this.f76753z = typeface4;
            m29294i(true);
        }
    }

    /* JADX INFO: renamed from: i */
    public final void m29294i(boolean z10) {
        float fMeasureText;
        float f10;
        StaticLayout staticLayout;
        ViewGroup viewGroup = this.f76711a;
        if ((viewGroup.getHeight() <= 0 || viewGroup.getWidth() <= 0) && !z10) {
            return;
        }
        m29289c(1.0f, z10);
        CharSequence charSequence = this.f76692H;
        TextPaint textPaint = this.f76704T;
        if (charSequence != null && (staticLayout = this.f76728i0) != null) {
            this.f76736m0 = TextUtils.ellipsize(charSequence, textPaint, staticLayout.getWidth(), this.f76690F);
        }
        CharSequence charSequence2 = this.f76736m0;
        if (charSequence2 != null) {
            this.f76730j0 = textPaint.measureText(charSequence2, 0, charSequence2.length());
        } else {
            this.f76730j0 = 0.0f;
        }
        int absoluteGravity = Gravity.getAbsoluteGravity(this.f76731k, this.f76693I ? 1 : 0);
        int i10 = absoluteGravity & 112;
        Rect rect = this.f76725h;
        if (i10 == 48) {
            this.f76745r = rect.top;
        } else if (i10 != 80) {
            this.f76745r = rect.centerY() - ((textPaint.descent() - textPaint.ascent()) / 2.0f);
        } else {
            this.f76745r = textPaint.ascent() + rect.bottom;
        }
        int i11 = absoluteGravity & 8388615;
        if (i11 == 1) {
            this.f76747t = rect.centerX() - (this.f76730j0 / 2.0f);
        } else if (i11 != 5) {
            this.f76747t = rect.left;
        } else {
            this.f76747t = rect.right - this.f76730j0;
        }
        m29289c(0.0f, z10);
        StaticLayout staticLayout2 = this.f76728i0;
        float height = staticLayout2 != null ? staticLayout2.getHeight() : 0.0f;
        StaticLayout staticLayout3 = this.f76728i0;
        if (staticLayout3 == null || this.f76738n0 <= 1) {
            CharSequence charSequence3 = this.f76692H;
            fMeasureText = charSequence3 != null ? textPaint.measureText(charSequence3, 0, charSequence3.length()) : 0.0f;
        } else {
            fMeasureText = staticLayout3.getWidth();
        }
        StaticLayout staticLayout4 = this.f76728i0;
        this.f76741p = staticLayout4 != null ? staticLayout4.getLineCount() : 0;
        int absoluteGravity2 = Gravity.getAbsoluteGravity(this.f76729j, this.f76693I ? 1 : 0);
        int i12 = absoluteGravity2 & 112;
        Rect rect2 = this.f76723g;
        if (i12 == 48) {
            this.f76743q = rect2.top;
        } else if (i12 != 80) {
            this.f76743q = rect2.centerY() - (height / 2.0f);
        } else {
            this.f76743q = textPaint.descent() + (rect2.bottom - height);
        }
        int i13 = absoluteGravity2 & 8388615;
        if (i13 == 1) {
            this.f76746s = rect2.centerX() - (fMeasureText / 2.0f);
        } else if (i13 != 5) {
            this.f76746s = rect2.left;
        } else {
            this.f76746s = rect2.right - fMeasureText;
        }
        Bitmap bitmap = this.f76695K;
        if (bitmap != null) {
            bitmap.recycle();
            this.f76695K = null;
        }
        m29302q(this.f76713b);
        float f11 = this.f76713b;
        boolean z11 = this.f76715c;
        RectF rectF = this.f76727i;
        if (z11) {
            if (f11 < this.f76719e) {
                rect = rect2;
            }
            rectF.set(rect);
        } else {
            rectF.left = m29287g(rect2.left, rect.left, f11, this.f76706V);
            rectF.top = m29287g(this.f76743q, this.f76745r, f11, this.f76706V);
            rectF.right = m29287g(rect2.right, rect.right, f11, this.f76706V);
            rectF.bottom = m29287g(rect2.bottom, rect.bottom, f11, this.f76706V);
        }
        if (!this.f76715c) {
            this.f76748u = m29287g(this.f76746s, this.f76747t, f11, this.f76706V);
            this.f76749v = m29287g(this.f76743q, this.f76745r, f11, this.f76706V);
            m29302q(f11);
            f10 = f11;
        } else if (f11 < this.f76719e) {
            this.f76748u = this.f76746s;
            this.f76749v = this.f76743q;
            m29302q(0.0f);
            f10 = 0.0f;
        } else {
            this.f76748u = this.f76747t;
            this.f76749v = this.f76745r - Math.max(0, this.f76721f);
            m29302q(1.0f);
            f10 = 1.0f;
        }
        C21044b c21044b = C7829b.f26709b;
        this.f76732k0 = 1.0f - m29287g(0.0f, 1.0f, 1.0f - f11, c21044b);
        WeakHashMap<View, C24873Q> weakHashMap = C24861E.f84630a;
        viewGroup.postInvalidateOnAnimation();
        this.f76734l0 = m29287g(1.0f, 0.0f, f11, c21044b);
        viewGroup.postInvalidateOnAnimation();
        ColorStateList colorStateList = this.f76739o;
        ColorStateList colorStateList2 = this.f76737n;
        if (colorStateList != colorStateList2) {
            textPaint.setColor(m29286a(f10, m29292f(colorStateList2), m29292f(this.f76739o)));
        } else {
            textPaint.setColor(m29292f(colorStateList));
        }
        int i14 = Build.VERSION.SDK_INT;
        float f12 = this.f76722f0;
        float f13 = this.f76724g0;
        if (f12 != f13) {
            textPaint.setLetterSpacing(m29287g(f13, f12, f11, c21044b));
        } else {
            textPaint.setLetterSpacing(f12);
        }
        this.f76698N = C7829b.m10265a(this.f76714b0, this.f76708X, f11);
        this.f76699O = C7829b.m10265a(this.f76716c0, this.f76709Y, f11);
        this.f76700P = C7829b.m10265a(this.f76718d0, this.f76710Z, f11);
        int iM29286a = m29286a(f11, m29292f(this.f76720e0), m29292f(this.f76712a0));
        this.f76701Q = iM29286a;
        textPaint.setShadowLayer(this.f76698N, this.f76699O, this.f76700P, iM29286a);
        if (this.f76715c) {
            int alpha = textPaint.getAlpha();
            float f14 = this.f76719e;
            textPaint.setAlpha((int) ((f11 <= f14 ? C7829b.m10266b(1.0f, 0.0f, this.f76717d, f14, f11) : C7829b.m10266b(0.0f, 1.0f, f14, 1.0f, f11)) * alpha));
            if (i14 >= 31) {
                textPaint.setShadowLayer(this.f76698N, this.f76699O, this.f76700P, C1236a.m2152d(this.f76701Q, textPaint.getAlpha()));
            }
        }
        viewGroup.postInvalidateOnAnimation();
    }

    /* JADX INFO: renamed from: j */
    public final void m29295j(ColorStateList colorStateList) {
        if (this.f76739o == colorStateList && this.f76737n == colorStateList) {
            return;
        }
        this.f76739o = colorStateList;
        this.f76737n = colorStateList;
        m29294i(false);
    }

    /* JADX INFO: renamed from: k */
    public final void m29296k(int i10) {
        ViewGroup viewGroup = this.f76711a;
        C25117d c25117d = new C25117d(viewGroup.getContext(), i10);
        ColorStateList colorStateList = c25117d.f85693j;
        if (colorStateList != null) {
            this.f76739o = colorStateList;
        }
        float f10 = c25117d.f85694k;
        if (f10 != 0.0f) {
            this.f76735m = f10;
        }
        ColorStateList colorStateList2 = c25117d.f85684a;
        if (colorStateList2 != null) {
            this.f76712a0 = colorStateList2;
        }
        this.f76709Y = c25117d.f85688e;
        this.f76710Z = c25117d.f85689f;
        this.f76708X = c25117d.f85690g;
        this.f76722f0 = c25117d.f85692i;
        C25114a c25114a = this.f76689E;
        if (c25114a != null) {
            c25114a.f85683c = true;
        }
        a aVar = new a();
        c25117d.m31237a();
        this.f76689E = new C25114a(aVar, c25117d.f85697n);
        c25117d.m31239c(viewGroup.getContext(), this.f76689E);
        m29294i(false);
    }

    /* JADX INFO: renamed from: l */
    public final void m29297l(int i10) {
        if (this.f76731k != i10) {
            this.f76731k = i10;
            m29294i(false);
        }
    }

    /* JADX INFO: renamed from: m */
    public final boolean m29298m(Typeface typeface) {
        C25114a c25114a = this.f76689E;
        if (c25114a != null) {
            c25114a.f85683c = true;
        }
        if (this.f76752y == typeface) {
            return false;
        }
        this.f76752y = typeface;
        Typeface typefaceM31244a = C25119f.m31244a(this.f76711a.getContext().getResources().getConfiguration(), typeface);
        this.f76751x = typefaceM31244a;
        if (typefaceM31244a == null) {
            typefaceM31244a = this.f76752y;
        }
        this.f76750w = typefaceM31244a;
        return true;
    }

    /* JADX INFO: renamed from: n */
    public final void m29299n(int i10) {
        ViewGroup viewGroup = this.f76711a;
        C25117d c25117d = new C25117d(viewGroup.getContext(), i10);
        ColorStateList colorStateList = c25117d.f85693j;
        if (colorStateList != null) {
            this.f76737n = colorStateList;
        }
        float f10 = c25117d.f85694k;
        if (f10 != 0.0f) {
            this.f76733l = f10;
        }
        ColorStateList colorStateList2 = c25117d.f85684a;
        if (colorStateList2 != null) {
            this.f76720e0 = colorStateList2;
        }
        this.f76716c0 = c25117d.f85688e;
        this.f76718d0 = c25117d.f85689f;
        this.f76714b0 = c25117d.f85690g;
        this.f76724g0 = c25117d.f85692i;
        C25114a c25114a = this.f76688D;
        if (c25114a != null) {
            c25114a.f85683c = true;
        }
        b bVar = new b();
        c25117d.m31237a();
        this.f76688D = new C25114a(bVar, c25117d.f85697n);
        c25117d.m31239c(viewGroup.getContext(), this.f76688D);
        m29294i(false);
    }

    /* JADX INFO: renamed from: o */
    public final boolean m29300o(Typeface typeface) {
        C25114a c25114a = this.f76688D;
        if (c25114a != null) {
            c25114a.f85683c = true;
        }
        if (this.f76686B == typeface) {
            return false;
        }
        this.f76686B = typeface;
        Typeface typefaceM31244a = C25119f.m31244a(this.f76711a.getContext().getResources().getConfiguration(), typeface);
        this.f76685A = typefaceM31244a;
        if (typefaceM31244a == null) {
            typefaceM31244a = this.f76686B;
        }
        this.f76753z = typefaceM31244a;
        return true;
    }

    /* JADX INFO: renamed from: p */
    public final void m29301p(float f10) {
        float f11;
        float fM561e = C0354c.m561e(f10, 0.0f, 1.0f);
        if (fM561e != this.f76713b) {
            this.f76713b = fM561e;
            boolean z10 = this.f76715c;
            RectF rectF = this.f76727i;
            Rect rect = this.f76725h;
            Rect rect2 = this.f76723g;
            if (z10) {
                if (fM561e < this.f76719e) {
                    rect = rect2;
                }
                rectF.set(rect);
            } else {
                rectF.left = m29287g(rect2.left, rect.left, fM561e, this.f76706V);
                rectF.top = m29287g(this.f76743q, this.f76745r, fM561e, this.f76706V);
                rectF.right = m29287g(rect2.right, rect.right, fM561e, this.f76706V);
                rectF.bottom = m29287g(rect2.bottom, rect.bottom, fM561e, this.f76706V);
            }
            if (!this.f76715c) {
                this.f76748u = m29287g(this.f76746s, this.f76747t, fM561e, this.f76706V);
                this.f76749v = m29287g(this.f76743q, this.f76745r, fM561e, this.f76706V);
                m29302q(fM561e);
                f11 = fM561e;
            } else if (fM561e < this.f76719e) {
                this.f76748u = this.f76746s;
                this.f76749v = this.f76743q;
                m29302q(0.0f);
                f11 = 0.0f;
            } else {
                this.f76748u = this.f76747t;
                this.f76749v = this.f76745r - Math.max(0, this.f76721f);
                m29302q(1.0f);
                f11 = 1.0f;
            }
            C21044b c21044b = C7829b.f26709b;
            this.f76732k0 = 1.0f - m29287g(0.0f, 1.0f, 1.0f - fM561e, c21044b);
            WeakHashMap<View, C24873Q> weakHashMap = C24861E.f84630a;
            ViewGroup viewGroup = this.f76711a;
            viewGroup.postInvalidateOnAnimation();
            this.f76734l0 = m29287g(1.0f, 0.0f, fM561e, c21044b);
            viewGroup.postInvalidateOnAnimation();
            ColorStateList colorStateList = this.f76739o;
            ColorStateList colorStateList2 = this.f76737n;
            TextPaint textPaint = this.f76704T;
            if (colorStateList != colorStateList2) {
                textPaint.setColor(m29286a(f11, m29292f(colorStateList2), m29292f(this.f76739o)));
            } else {
                textPaint.setColor(m29292f(colorStateList));
            }
            int i10 = Build.VERSION.SDK_INT;
            float f12 = this.f76722f0;
            float f13 = this.f76724g0;
            if (f12 != f13) {
                textPaint.setLetterSpacing(m29287g(f13, f12, fM561e, c21044b));
            } else {
                textPaint.setLetterSpacing(f12);
            }
            this.f76698N = C7829b.m10265a(this.f76714b0, this.f76708X, fM561e);
            this.f76699O = C7829b.m10265a(this.f76716c0, this.f76709Y, fM561e);
            this.f76700P = C7829b.m10265a(this.f76718d0, this.f76710Z, fM561e);
            int iM29286a = m29286a(fM561e, m29292f(this.f76720e0), m29292f(this.f76712a0));
            this.f76701Q = iM29286a;
            textPaint.setShadowLayer(this.f76698N, this.f76699O, this.f76700P, iM29286a);
            if (this.f76715c) {
                int alpha = textPaint.getAlpha();
                float f14 = this.f76719e;
                textPaint.setAlpha((int) ((fM561e <= f14 ? C7829b.m10266b(1.0f, 0.0f, this.f76717d, f14, fM561e) : C7829b.m10266b(0.0f, 1.0f, f14, 1.0f, fM561e)) * alpha));
                if (i10 >= 31) {
                    textPaint.setShadowLayer(this.f76698N, this.f76699O, this.f76700P, C1236a.m2152d(this.f76701Q, textPaint.getAlpha()));
                }
            }
            viewGroup.postInvalidateOnAnimation();
        }
    }

    /* JADX INFO: renamed from: q */
    public final void m29302q(float f10) throws C22980t.a {
        m29289c(f10, false);
        WeakHashMap<View, C24873Q> weakHashMap = C24861E.f84630a;
        this.f76711a.postInvalidateOnAnimation();
    }
}
