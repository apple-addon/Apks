package O4;

import F.c0;
import F.f0;
import I.a1;
import android.content.Context;
import android.content.res.Resources;
import android.content.res.TypedArray;
import android.util.AttributeSet;
import java.util.Iterator;
import kotlin.Unit;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final class H extends G implements Iterable<G>, p328pi.a {

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public static final /* synthetic */ int f14643h = 0;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final R4.q f14644g;

    /* JADX INFO: compiled from: MusicApp */
    public static final class a {
        public static G a(H h3) {
            kotlin.jvm.internal.l.g(h3, "<this>");
            return (G) Fj.t.G(Fj.p.x(new a1(1), h3));
        }
    }

    public H(I i10) {
        super(i10);
        this.f14644g = new R4.q(this);
    }

    public final G.b A(Ei.S s10, G lastVisited) {
        kotlin.jvm.internal.l.g(lastVisited, "lastVisited");
        return this.f14644g.c(super.q(s10), s10, true, lastVisited);
    }

    @Override // O4.G
    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj == null || !(obj instanceof H) || !super.equals(obj)) {
            return false;
        }
        R4.q qVar = this.f14644g;
        int iH = qVar.f16925b.h();
        R4.q qVar2 = ((H) obj).f14644g;
        if (iH != qVar2.f16925b.h() || qVar.f16926c != qVar2.f16926c) {
            return false;
        }
        c0<G> c0Var = qVar.f16925b;
        kotlin.jvm.internal.l.g(c0Var, "<this>");
        for (G g10 : (Fj.a) Fj.p.t(new f0(c0Var))) {
            if (!g10.equals(qVar2.f16925b.e(g10.f14633b.f16919e))) {
                return false;
            }
        }
        return true;
    }

    @Override // O4.G
    public final int hashCode() {
        R4.q qVar = this.f14644g;
        int iA = qVar.f16926c;
        c0<G> c0Var = qVar.f16925b;
        int iH = c0Var.h();
        for (int i10 = 0; i10 < iH; i10++) {
            iA = H4.b.a(iA, 31, c0Var.f(i10), 31) + c0Var.i(i10).hashCode();
        }
        return iA;
    }

    @Override // java.lang.Iterable
    public final Iterator<G> iterator() {
        R4.q qVar = this.f14644g;
        qVar.getClass();
        return new R4.p(qVar);
    }

    @Override // O4.G
    public final G.b q(Ei.S s10) {
        G.b bVarQ = super.q(s10);
        R4.q qVar = this.f14644g;
        qVar.getClass();
        return qVar.c(bVarQ, s10, false, qVar.f16924a);
    }

    @Override // O4.G
    public final void s(Context context, AttributeSet attributeSet) {
        String strValueOf;
        super.s(context, attributeSet);
        TypedArray typedArrayObtainAttributes = context.getResources().obtainAttributes(attributeSet, P4.a.f15298d);
        kotlin.jvm.internal.l.f(typedArrayObtainAttributes, "obtainAttributes(...)");
        int resourceId = typedArrayObtainAttributes.getResourceId(0, 0);
        R4.q qVar = this.f14644g;
        qVar.d(resourceId);
        int i10 = qVar.f16926c;
        if (i10 <= 16777215) {
            strValueOf = String.valueOf(i10);
        } else {
            try {
                strValueOf = context.getResources().getResourceName(i10);
                kotlin.jvm.internal.l.d(strValueOf);
            } catch (Resources.NotFoundException unused) {
                strValueOf = String.valueOf(i10);
            }
        }
        qVar.f16927d = strValueOf;
        Unit unit = Unit.f62964a;
        typedArrayObtainAttributes.recycle();
    }

    @Override // O4.G
    public final String toString() {
        StringBuilder sb2 = new StringBuilder();
        sb2.append(super.toString());
        R4.q qVar = this.f14644g;
        qVar.getClass();
        qVar.getClass();
        G gY = y(qVar.f16926c);
        sb2.append(" startDestination=");
        if (gY == null) {
            String str = qVar.f16927d;
            if (str != null) {
                sb2.append(str);
            } else {
                sb2.append("0x" + Integer.toHexString(qVar.f16926c));
            }
        } else {
            sb2.append("{");
            sb2.append(gY.toString());
            sb2.append("}");
        }
        String string = sb2.toString();
        kotlin.jvm.internal.l.f(string, "toString(...)");
        return string;
    }

    public final void u(H h3) {
        R4.q qVar = this.f14644g;
        qVar.getClass();
        Iterator<G> it = h3.iterator();
        while (true) {
            R4.p pVar = (R4.p) it;
            if (!pVar.hasNext()) {
                return;
            }
            G g10 = (G) pVar.next();
            pVar.remove();
            qVar.a(g10);
        }
    }

    public final G y(int i10) {
        R4.q qVar = this.f14644g;
        return qVar.b(i10, qVar.f16924a, null, false);
    }
}
