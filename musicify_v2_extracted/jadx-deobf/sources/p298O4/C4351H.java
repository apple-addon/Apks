package p298O4;

import android.content.Context;
import android.content.res.Resources;
import android.content.res.TypedArray;
import android.util.AttributeSet;
import java.util.Iterator;
import kotlin.Unit;
import kotlin.jvm.internal.C19981l;
import p106Ei.C1122S;
import p108F.C1204c0;
import p108F.C1210f0;
import p128Fj.C1452a;
import p128Fj.C1467p;
import p128Fj.C1471t;
import p155H4.C1894b;
import p170I.C2094a1;
import p319P4.C4579a;
import p361R4.C5019p;
import p361R4.C5020q;
import p819pi.InterfaceC21665a;

/* JADX INFO: renamed from: O4.H */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final class C4351H extends C4350G implements Iterable<C4350G>, InterfaceC21665a {

    /* JADX INFO: renamed from: h */
    public static final /* synthetic */ int f14830h = 0;

    /* JADX INFO: renamed from: g */
    public final C5020q f14831g;

    /* JADX INFO: renamed from: O4.H$a */
    /* JADX INFO: compiled from: MusicApp */
    public static final class a {
        /* JADX INFO: renamed from: a */
        public static C4350G m6674a(C4351H c4351h) {
            C19981l.m26525g(c4351h, "<this>");
            return (C4350G) C1471t.m2515G(C1467p.m2508x(new C2094a1(1), c4351h));
        }
    }

    public C4351H(C4352I c4352i) {
        super(c4352i);
        this.f14831g = new C5020q(this);
    }

    /* JADX INFO: renamed from: A */
    public final C4350G.b m6671A(C1122S c1122s, C4350G lastVisited) {
        C19981l.m26525g(lastVisited, "lastVisited");
        return this.f14831g.m7323c(super.mo6666q(c1122s), c1122s, true, lastVisited);
    }

    @Override // p298O4.C4350G
    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj == null || !(obj instanceof C4351H) || !super.equals(obj)) {
            return false;
        }
        C5020q c5020q = this.f14831g;
        int iM2107h = c5020q.f17141b.m2107h();
        C5020q c5020q2 = ((C4351H) obj).f14831g;
        if (iM2107h != c5020q2.f17141b.m2107h() || c5020q.f17142c != c5020q2.f17142c) {
            return false;
        }
        C1204c0<C4350G> c1204c0 = c5020q.f17141b;
        C19981l.m26525g(c1204c0, "<this>");
        for (C4350G c4350g : (C1452a) C1467p.m2504t(new C1210f0(c1204c0))) {
            if (!c4350g.equals(c5020q2.f17141b.m2104e(c4350g.f14820b.f17135e))) {
                return false;
            }
        }
        return true;
    }

    @Override // p298O4.C4350G
    public final int hashCode() {
        C5020q c5020q = this.f14831g;
        int iM3196a = c5020q.f17142c;
        C1204c0<C4350G> c1204c0 = c5020q.f17141b;
        int iM2107h = c1204c0.m2107h();
        for (int i10 = 0; i10 < iM2107h; i10++) {
            iM3196a = C1894b.m3196a(iM3196a, 31, c1204c0.m2105f(i10), 31) + c1204c0.m2108i(i10).hashCode();
        }
        return iM3196a;
    }

    @Override // java.lang.Iterable
    public final Iterator<C4350G> iterator() {
        C5020q c5020q = this.f14831g;
        c5020q.getClass();
        return new C5019p(c5020q);
    }

    @Override // p298O4.C4350G
    /* JADX INFO: renamed from: q */
    public final C4350G.b mo6666q(C1122S c1122s) {
        C4350G.b bVarMo6666q = super.mo6666q(c1122s);
        C5020q c5020q = this.f14831g;
        c5020q.getClass();
        return c5020q.m7323c(bVarMo6666q, c1122s, false, c5020q.f17140a);
    }

    @Override // p298O4.C4350G
    /* JADX INFO: renamed from: s */
    public final void mo6667s(Context context, AttributeSet attributeSet) {
        String strValueOf;
        super.mo6667s(context, attributeSet);
        TypedArray typedArrayObtainAttributes = context.getResources().obtainAttributes(attributeSet, C4579a.f15487d);
        C19981l.m26524f(typedArrayObtainAttributes, "obtainAttributes(...)");
        int resourceId = typedArrayObtainAttributes.getResourceId(0, 0);
        C5020q c5020q = this.f14831g;
        c5020q.m7324d(resourceId);
        int i10 = c5020q.f17142c;
        if (i10 <= 16777215) {
            strValueOf = String.valueOf(i10);
        } else {
            try {
                strValueOf = context.getResources().getResourceName(i10);
                C19981l.m26522d(strValueOf);
            } catch (Resources.NotFoundException unused) {
                strValueOf = String.valueOf(i10);
            }
        }
        c5020q.f17143d = strValueOf;
        Unit unit = Unit.f64582a;
        typedArrayObtainAttributes.recycle();
    }

    @Override // p298O4.C4350G
    public final String toString() {
        StringBuilder sb2 = new StringBuilder();
        sb2.append(super.toString());
        C5020q c5020q = this.f14831g;
        c5020q.getClass();
        c5020q.getClass();
        C4350G c4350gM6673y = m6673y(c5020q.f17142c);
        sb2.append(" startDestination=");
        if (c4350gM6673y == null) {
            String str = c5020q.f17143d;
            if (str != null) {
                sb2.append(str);
            } else {
                sb2.append("0x" + Integer.toHexString(c5020q.f17142c));
            }
        } else {
            sb2.append("{");
            sb2.append(c4350gM6673y.toString());
            sb2.append("}");
        }
        String string = sb2.toString();
        C19981l.m26524f(string, "toString(...)");
        return string;
    }

    /* JADX INFO: renamed from: u */
    public final void m6672u(C4351H c4351h) {
        C5020q c5020q = this.f14831g;
        c5020q.getClass();
        Iterator<C4350G> it = c4351h.iterator();
        while (true) {
            C5019p c5019p = (C5019p) it;
            if (!c5019p.hasNext()) {
                return;
            }
            C4350G c4350g = (C4350G) c5019p.next();
            c5019p.remove();
            c5020q.m7321a(c4350g);
        }
    }

    /* JADX INFO: renamed from: y */
    public final C4350G m6673y(int i10) {
        C5020q c5020q = this.f14831g;
        return c5020q.m7322b(i10, c5020q.f17140a, null, false);
    }
}
