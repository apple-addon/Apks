package S0;

import G4.C1135c;
import J3.C1358q;
import V0.C2553t;
import V0.C2558y;
import V0.f0;
import kotlin.Metadata;
import p291o1.AbstractC5558d0;
import p291o1.C5571k;
import p291o1.Y;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
@Metadata(d1 = {"\u0000\u000e\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\b\u0081\b\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001¨\u0006\u0003"}, d2 = {"LS0/v;", "Lo1/Y;", "LV0/t;", "ui"}, k = 1, mv = {2, 0, 0}, xi = 48)
public final /* data */ class v extends Y<C2553t> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final float f18956a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final f0 f18957b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final boolean f18958c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final long f18959d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final long f18960e;

    public v(float f10, f0 f0Var, boolean z10, long j10, long j11) {
        this.f18956a = f10;
        this.f18957b = f0Var;
        this.f18958c = z10;
        this.f18959d = j10;
        this.f18960e = j11;
    }

    @Override // p291o1.Y
    public final O0.i.c a() {
        return new C2553t(new u(this, 0));
    }

    @Override // p291o1.Y
    public final void c(O0.i.c cVar) {
        AbstractC5558d0 abstractC5558d0;
        C2553t c2553t = (C2553t) cVar;
        u uVar = new u(this, 0);
        c2553t.f23297L = uVar;
        if (c2553t.f14367a.f14366H && (abstractC5558d0 = C5571k.e(c2553t, 2).f66711U) != null) {
            abstractC5558d0.g2(uVar, true);
        }
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof v)) {
            return false;
        }
        v vVar = (v) obj;
        return O1.f.e(this.f18956a, vVar.f18956a) && kotlin.jvm.internal.l.c(this.f18957b, vVar.f18957b) && this.f18958c == vVar.f18958c && C2558y.c(this.f18959d, vVar.f18959d) && C2558y.c(this.f18960e, vVar.f18960e);
    }

    public final int hashCode() {
        int iB = F9.j.b((this.f18957b.hashCode() + (Float.hashCode(this.f18956a) * 31)) * 31, 31, this.f18958c);
        int i10 = C2558y.f23312j;
        return Long.hashCode(this.f18960e) + F9.h.b(iB, 31, this.f18959d);
    }

    public final String toString() {
        StringBuilder sb2 = new StringBuilder("ShadowGraphicsLayerElement(elevation=");
        C1358q.e(this.f18956a, ", shape=", sb2);
        sb2.append(this.f18957b);
        sb2.append(", clip=");
        sb2.append(this.f18958c);
        sb2.append(", ambientColor=");
        C1135c.f(this.f18959d, ", spotColor=", sb2);
        sb2.append((Object) C2558y.i(this.f18960e));
        sb2.append(')');
        return sb2.toString();
    }
}
