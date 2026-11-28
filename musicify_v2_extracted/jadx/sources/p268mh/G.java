package p268mh;

import F9.g;
import F9.h;
import F9.i;
import H.C1151a;
import O1.f;
import U0.c;
import V0.AbstractC2555v;
import V0.k0;
import java.util.List;
import kotlin.jvm.internal.l;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public final class G {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final float f65483a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final float f65484b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final float f65485c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final long f65486d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final long f65487e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final List<z> f65488f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final float f65489g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final AbstractC2555v f65490h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public final InterfaceC5520q f65491i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public final int f65492j;

    public G() {
        throw null;
    }

    public G(float f10, float f11, float f12, long j10, long j11, List list, float f13, AbstractC2555v abstractC2555v, InterfaceC5520q interfaceC5520q, int i10) {
        this.f65483a = f10;
        this.f65484b = f11;
        this.f65485c = f12;
        this.f65486d = j10;
        this.f65487e = j11;
        this.f65488f = list;
        this.f65489g = f13;
        this.f65490h = abstractC2555v;
        this.f65491i = interfaceC5520q;
        this.f65492j = i10;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof G)) {
            return false;
        }
        G g10 = (G) obj;
        return f.e(this.f65483a, g10.f65483a) && Float.compare(this.f65484b, g10.f65484b) == 0 && Float.compare(this.f65485c, g10.f65485c) == 0 && U0.f.a(this.f65486d, g10.f65486d) && c.b(this.f65487e, g10.f65487e) && l.c(this.f65488f, g10.f65488f) && Float.compare(this.f65489g, g10.f65489g) == 0 && l.c(this.f65490h, g10.f65490h) && l.c(this.f65491i, g10.f65491i) && this.f65492j == g10.f65492j;
    }

    public final int hashCode() {
        int iB = g.b(this.f65489g, i.d(h.b(h.b(g.b(this.f65485c, g.b(this.f65484b, Float.hashCode(this.f65483a) * 31, 31), 31), 31, this.f65486d), 31, this.f65487e), 31, this.f65488f), 31);
        AbstractC2555v abstractC2555v = this.f65490h;
        int iHashCode = (iB + (abstractC2555v == null ? 0 : abstractC2555v.hashCode())) * 31;
        InterfaceC5520q interfaceC5520q = this.f65491i;
        return Integer.hashCode(this.f65492j) + ((iHashCode + (interfaceC5520q != null ? interfaceC5520q.hashCode() : 0)) * 31);
    }

    public final String toString() {
        String strG = f.g(this.f65483a);
        String strG2 = U0.f.g(this.f65486d);
        String strH = c.h(this.f65487e);
        String strA = k0.a(this.f65492j);
        StringBuilder sbH = C1151a.h("RenderEffectParams(blurRadius=", strG, ", noiseFactor=");
        sbH.append(this.f65484b);
        sbH.append(", scale=");
        sbH.append(this.f65485c);
        sbH.append(", contentSize=");
        sbH.append(strG2);
        sbH.append(", contentOffset=");
        sbH.append(strH);
        sbH.append(", tints=");
        sbH.append(this.f65488f);
        sbH.append(", tintAlphaModulate=");
        sbH.append(this.f65489g);
        sbH.append(", mask=");
        sbH.append(this.f65490h);
        sbH.append(", progressive=");
        sbH.append(this.f65491i);
        sbH.append(", blurTileMode=");
        sbH.append(strA);
        sbH.append(")");
        return sbH.toString();
    }
}
