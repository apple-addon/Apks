package p985z1;

import android.graphics.Path;
import android.graphics.RectF;
import android.text.Layout;
import bi.C10076o;
import bi.C10083v;
import com.apple.android.music.library3.C12947Q0;
import java.util.ArrayList;
import kotlin.Unit;
import kotlin.jvm.internal.C19981l;
import p000A.C0004e;
import p002A1.C0017D;
import p023B1.C0219d;
import p110F1.C1235a;
import p118F9.C1361g;
import p118F9.C1362h;
import p195J3.C2495e;
import p214K1.EnumC3075g;
import p292Nj.C4130u0;
import p295O1.C4298l;
import p419U0.C6544d;
import p438V0.C7000k;
import p438V0.C7004m;
import p438V0.InterfaceC6977X;
import p803oi.InterfaceC21233l;

/* JADX INFO: renamed from: z1.Q */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final class C25659Q {

    /* JADX INFO: renamed from: a */
    public final C25658P f88231a;

    /* JADX INFO: renamed from: b */
    public final C25688s f88232b;

    /* JADX INFO: renamed from: c */
    public final long f88233c;

    /* JADX INFO: renamed from: d */
    public final float f88234d;

    /* JADX INFO: renamed from: e */
    public final float f88235e;

    /* JADX INFO: renamed from: f */
    public final ArrayList f88236f;

    public C25659Q(C25658P c25658p, C25688s c25688s, long j10) {
        this.f88231a = c25658p;
        this.f88232b = c25688s;
        this.f88233c = j10;
        ArrayList arrayList = c25688s.f88322h;
        float fM32005f = 0.0f;
        this.f88234d = arrayList.isEmpty() ? 0.0f : ((C25690u) arrayList.get(0)).f88328a.m32002c();
        if (!arrayList.isEmpty()) {
            C25690u c25690u = (C25690u) C10083v.m14456l0(arrayList);
            fM32005f = c25690u.f88328a.m32005f() + c25690u.f88333f;
        }
        this.f88235e = fM32005f;
        this.f88236f = c25688s.f88321g;
    }

    /* JADX INFO: renamed from: a */
    public final EnumC3075g m31970a(int i10) {
        C25688s c25688s = this.f88232b;
        c25688s.m32045l(i10);
        int length = c25688s.f88315a.f88323a.f88265b.length();
        ArrayList arrayList = c25688s.f88322h;
        C25690u c25690u = (C25690u) arrayList.get(i10 == length ? C10076o.m14389s(arrayList) : C12947Q0.m16688r(i10, arrayList));
        return c25690u.f88328a.m32001b(c25690u.m32050d(i10));
    }

    /* JADX INFO: renamed from: b */
    public final C6544d m31971b(int i10) {
        float fM66i;
        float fM66i2;
        float fM65h;
        float fM65h2;
        C25688s c25688s = this.f88232b;
        c25688s.m32044k(i10);
        ArrayList arrayList = c25688s.f88322h;
        C25690u c25690u = (C25690u) arrayList.get(C12947Q0.m16688r(i10, arrayList));
        C25670b c25670b = c25690u.f88328a;
        int iM32050d = c25690u.m32050d(i10);
        CharSequence charSequence = c25670b.f88259e;
        if (iM32050d < 0 || iM32050d >= charSequence.length()) {
            StringBuilder sbM3981c = C2495e.m3981c(iM32050d, "offset(", ") is out of bounds [0,");
            sbM3981c.append(charSequence.length());
            sbM3981c.append(')');
            C1235a.m2146a(sbM3981c.toString());
        }
        C0017D c0017d = c25670b.f88258d;
        Layout layout = c0017d.f84f;
        int lineForOffset = layout.getLineForOffset(iM32050d);
        float fM64g = c0017d.m64g(lineForOffset);
        float fM62e = c0017d.m62e(lineForOffset);
        boolean z10 = layout.getParagraphDirection(lineForOffset) == 1;
        boolean zIsRtlCharAt = layout.isRtlCharAt(iM32050d);
        if (!z10 || zIsRtlCharAt) {
            if (z10 && zIsRtlCharAt) {
                fM65h = c0017d.m66i(iM32050d, false);
                fM65h2 = c0017d.m66i(iM32050d + 1, true);
            } else if (zIsRtlCharAt) {
                fM65h = c0017d.m65h(iM32050d, false);
                fM65h2 = c0017d.m65h(iM32050d + 1, true);
            } else {
                fM66i = c0017d.m66i(iM32050d, false);
                fM66i2 = c0017d.m66i(iM32050d + 1, true);
            }
            float f10 = fM65h;
            fM66i = fM65h2;
            fM66i2 = f10;
        } else {
            fM66i = c0017d.m65h(iM32050d, false);
            fM66i2 = c0017d.m65h(iM32050d + 1, true);
        }
        RectF rectF = new RectF(fM66i, fM64g, fM66i2, fM62e);
        return c25690u.m32047a(new C6544d(rectF.left, rectF.top, rectF.right, rectF.bottom));
    }

    /* JADX INFO: renamed from: c */
    public final C6544d m31972c(int i10) {
        C25688s c25688s = this.f88232b;
        c25688s.m32045l(i10);
        int length = c25688s.f88315a.f88323a.f88265b.length();
        ArrayList arrayList = c25688s.f88322h;
        C25690u c25690u = (C25690u) arrayList.get(i10 == length ? C10076o.m14389s(arrayList) : C12947Q0.m16688r(i10, arrayList));
        C25670b c25670b = c25690u.f88328a;
        int iM32050d = c25690u.m32050d(i10);
        CharSequence charSequence = c25670b.f88259e;
        if (iM32050d < 0 || iM32050d > charSequence.length()) {
            StringBuilder sbM3981c = C2495e.m3981c(iM32050d, "offset(", ") is out of bounds [0,");
            sbM3981c.append(charSequence.length());
            sbM3981c.append(']');
            C1235a.m2146a(sbM3981c.toString());
        }
        C0017D c0017d = c25670b.f88258d;
        float fM65h = c0017d.m65h(iM32050d, false);
        int lineForOffset = c0017d.f84f.getLineForOffset(iM32050d);
        return c25690u.m32047a(new C6544d(fM65h, c0017d.m64g(lineForOffset), fM65h, c0017d.m62e(lineForOffset)));
    }

    /* JADX INFO: renamed from: d */
    public final boolean m31973d() {
        long j10 = this.f88233c;
        float f10 = (int) (j10 >> 32);
        C25688s c25688s = this.f88232b;
        return f10 < c25688s.f88318d || c25688s.f88317c || ((float) ((int) (j10 & 4294967295L))) < c25688s.f88319e;
    }

    /* JADX INFO: renamed from: e */
    public final float m31974e(int i10, boolean z10) {
        C25688s c25688s = this.f88232b;
        c25688s.m32045l(i10);
        int length = c25688s.f88315a.f88323a.f88265b.length();
        ArrayList arrayList = c25688s.f88322h;
        C25690u c25690u = (C25690u) arrayList.get(i10 == length ? C10076o.m14389s(arrayList) : C12947Q0.m16688r(i10, arrayList));
        return c25690u.f88328a.m32004e(c25690u.m32050d(i10), z10);
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C25659Q)) {
            return false;
        }
        C25659Q c25659q = (C25659Q) obj;
        return this.f88231a.equals(c25659q.f88231a) && this.f88232b.equals(c25659q.f88232b) && C4298l.m6491b(this.f88233c, c25659q.f88233c) && this.f88234d == c25659q.f88234d && this.f88235e == c25659q.f88235e && C19981l.m26521c(this.f88236f, c25659q.f88236f);
    }

    /* JADX INFO: renamed from: f */
    public final float m31975f(int i10) {
        C25688s c25688s = this.f88232b;
        c25688s.m32046m(i10);
        ArrayList arrayList = c25688s.f88322h;
        C25690u c25690u = (C25690u) arrayList.get(C12947Q0.m16689s(i10, arrayList));
        C25670b c25670b = c25690u.f88328a;
        int i11 = i10 - c25690u.f88331d;
        C0017D c0017d = c25670b.f88258d;
        return c0017d.f84f.getLineLeft(i11) + (i11 == c0017d.f85g + (-1) ? c0017d.f88j : 0.0f);
    }

    /* JADX INFO: renamed from: g */
    public final float m31976g(int i10) {
        C25688s c25688s = this.f88232b;
        c25688s.m32046m(i10);
        ArrayList arrayList = c25688s.f88322h;
        C25690u c25690u = (C25690u) arrayList.get(C12947Q0.m16689s(i10, arrayList));
        C25670b c25670b = c25690u.f88328a;
        int i11 = i10 - c25690u.f88331d;
        C0017D c0017d = c25670b.f88258d;
        return c0017d.f84f.getLineRight(i11) + (i11 == c0017d.f85g + (-1) ? c0017d.f89k : 0.0f);
    }

    /* JADX INFO: renamed from: h */
    public final int m31977h(int i10) {
        C25688s c25688s = this.f88232b;
        c25688s.m32046m(i10);
        ArrayList arrayList = c25688s.f88322h;
        C25690u c25690u = (C25690u) arrayList.get(C12947Q0.m16689s(i10, arrayList));
        C25670b c25670b = c25690u.f88328a;
        return c25670b.f88258d.f84f.getLineStart(i10 - c25690u.f88331d) + c25690u.f88329b;
    }

    public final int hashCode() {
        return this.f88236f.hashCode() + C1361g.m2290b(this.f88235e, C1361g.m2290b(this.f88234d, C1362h.m2292b((this.f88232b.hashCode() + (this.f88231a.hashCode() * 31)) * 31, 31, this.f88233c), 31), 31);
    }

    /* JADX INFO: renamed from: i */
    public final EnumC3075g m31978i(int i10) {
        C25688s c25688s = this.f88232b;
        c25688s.m32045l(i10);
        int length = c25688s.f88315a.f88323a.f88265b.length();
        ArrayList arrayList = c25688s.f88322h;
        C25690u c25690u = (C25690u) arrayList.get(i10 == length ? C10076o.m14389s(arrayList) : C12947Q0.m16688r(i10, arrayList));
        C25670b c25670b = c25690u.f88328a;
        int iM32050d = c25690u.m32050d(i10);
        C0017D c0017d = c25670b.f88258d;
        return c0017d.f84f.getParagraphDirection(c0017d.f84f.getLineForOffset(iM32050d)) == 1 ? EnumC3075g.Ltr : EnumC3075g.Rtl;
    }

    /* JADX INFO: renamed from: j */
    public final C7000k m31979j(final int i10, final int i11) {
        C25688s c25688s = this.f88232b;
        C25689t c25689t = c25688s.f88315a;
        if (i10 < 0 || i10 > i11 || i11 > c25689t.f88323a.f88265b.length()) {
            StringBuilder sbM31d = C0004e.m31d("Start(", i10, ") or End(", i11, ") is out of range [0..");
            sbM31d.append(c25689t.f88323a.f88265b.length());
            sbM31d.append("), or start > end!");
            C1235a.m2146a(sbM31d.toString());
        }
        if (i10 == i11) {
            return C7004m.m9449a();
        }
        final C7000k c7000kM9449a = C7004m.m9449a();
        C12947Q0.m16691u(c25688s.f88322h, C4130u0.m6260d(i10, i11), new InterfaceC21233l() { // from class: z1.r
            @Override // p803oi.InterfaceC21233l
            public final Object invoke(Object obj) {
                C25690u c25690u = (C25690u) obj;
                C25670b c25670b = c25690u.f88328a;
                int iM32050d = c25690u.m32050d(i10);
                int iM32050d2 = c25690u.m32050d(i11);
                CharSequence charSequence = c25670b.f88259e;
                if (iM32050d < 0 || iM32050d > iM32050d2 || iM32050d2 > charSequence.length()) {
                    StringBuilder sbM31d2 = C0004e.m31d("start(", iM32050d, ") or end(", iM32050d2, ") is out of range [0..");
                    sbM31d2.append(charSequence.length());
                    sbM31d2.append("], or start > end!");
                    C1235a.m2146a(sbM31d2.toString());
                }
                Path path = new Path();
                C0017D c0017d = c25670b.f88258d;
                c0017d.f84f.getSelectionPath(iM32050d, iM32050d2, path);
                int i12 = c0017d.f86h;
                if (i12 != 0 && !path.isEmpty()) {
                    path.offset(0.0f, i12);
                }
                C7000k c7000k = new C7000k(path);
                c7000k.mo9387C((((long) Float.floatToRawIntBits(0.0f)) << 32) | (((long) Float.floatToRawIntBits(c25690u.f88333f)) & 4294967295L));
                InterfaceC6977X.m9383B(c7000kM9449a, c7000k);
                return Unit.f64582a;
            }
        });
        return c7000kM9449a;
    }

    /* JADX INFO: renamed from: k */
    public final long m31980k(int i10) {
        int iM437i;
        int iM436h;
        int iM436h2;
        C25688s c25688s = this.f88232b;
        c25688s.m32045l(i10);
        int length = c25688s.f88315a.f88323a.f88265b.length();
        ArrayList arrayList = c25688s.f88322h;
        C25690u c25690u = (C25690u) arrayList.get(i10 == length ? C10076o.m14389s(arrayList) : C12947Q0.m16688r(i10, arrayList));
        C25670b c25670b = c25690u.f88328a;
        int iM32050d = c25690u.m32050d(i10);
        C0219d c0219dM67j = c25670b.f88258d.m67j();
        if (c0219dM67j.m435g(c0219dM67j.m437i(iM32050d))) {
            c0219dM67j.m429a(iM32050d);
            iM437i = iM32050d;
            while (iM437i != -1 && (!c0219dM67j.m435g(iM437i) || c0219dM67j.m431c(iM437i))) {
                iM437i = c0219dM67j.m437i(iM437i);
            }
        } else {
            c0219dM67j.m429a(iM32050d);
            if (c0219dM67j.m434f(iM32050d)) {
                iM437i = (!c0219dM67j.m432d(iM32050d) || c0219dM67j.m430b(iM32050d)) ? c0219dM67j.m437i(iM32050d) : iM32050d;
            } else {
                iM437i = c0219dM67j.m430b(iM32050d) ? c0219dM67j.m437i(iM32050d) : -1;
            }
        }
        if (iM437i == -1) {
            iM437i = iM32050d;
        }
        if (c0219dM67j.m431c(c0219dM67j.m436h(iM32050d))) {
            c0219dM67j.m429a(iM32050d);
            iM436h = iM32050d;
            while (iM436h != -1 && (c0219dM67j.m435g(iM436h) || !c0219dM67j.m431c(iM436h))) {
                iM436h = c0219dM67j.m436h(iM436h);
            }
        } else {
            c0219dM67j.m429a(iM32050d);
            if (c0219dM67j.m430b(iM32050d)) {
                if (!c0219dM67j.m432d(iM32050d) || c0219dM67j.m434f(iM32050d)) {
                    iM436h2 = c0219dM67j.m436h(iM32050d);
                    iM436h = iM436h2;
                } else {
                    iM436h = iM32050d;
                }
            } else if (c0219dM67j.m434f(iM32050d)) {
                iM436h2 = c0219dM67j.m436h(iM32050d);
                iM436h = iM436h2;
            } else {
                iM436h = -1;
            }
        }
        if (iM436h != -1) {
            iM32050d = iM436h;
        }
        return c25690u.m32048b(C4130u0.m6260d(iM437i, iM32050d), false);
    }

    public final String toString() {
        return "TextLayoutResult(layoutInput=" + this.f88231a + ", multiParagraph=" + this.f88232b + ", size=" + ((Object) C4298l.m6492c(this.f88233c)) + ", firstBaseline=" + this.f88234d + ", lastBaseline=" + this.f88235e + ", placeholderRects=" + this.f88236f + ')';
    }
}
