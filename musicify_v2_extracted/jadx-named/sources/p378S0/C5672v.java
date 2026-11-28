package p378S0;

import kotlin.Metadata;
import kotlin.jvm.internal.C19981l;
import p118F9.C1362h;
import p118F9.C1364j;
import p134G4.C1521c;
import p195J3.C2519q;
import p294O0.InterfaceC4280i;
import p295O1.C4292f;
import p438V0.C7012t;
import p438V0.C7017y;
import p438V0.InterfaceC6991f0;
import p786o1.AbstractC20986Y;
import p786o1.AbstractC20995d0;
import p786o1.C21008k;

/* JADX INFO: renamed from: S0.v */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
@Metadata(m26486d1 = {"\u0000\u000e\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\b\u0081\b\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001¨\u0006\u0003"}, m26487d2 = {"LS0/v;", "Lo1/Y;", "LV0/t;", "ui"}, m26488k = 1, m26489mv = {2, 0, 0}, m26491xi = 48)
public final /* data */ class C5672v extends AbstractC20986Y<C7012t> {

    /* JADX INFO: renamed from: a */
    public final float f19199a;

    /* JADX INFO: renamed from: b */
    public final InterfaceC6991f0 f19200b;

    /* JADX INFO: renamed from: c */
    public final boolean f19201c;

    /* JADX INFO: renamed from: d */
    public final long f19202d;

    /* JADX INFO: renamed from: e */
    public final long f19203e;

    public C5672v(float f10, InterfaceC6991f0 interfaceC6991f0, boolean z10, long j10, long j11) {
        this.f19199a = f10;
        this.f19200b = interfaceC6991f0;
        this.f19201c = z10;
        this.f19202d = j10;
        this.f19203e = j11;
    }

    @Override // p786o1.AbstractC20986Y
    /* JADX INFO: renamed from: a */
    public final InterfaceC4280i.c mo3013a() {
        return new C7012t(new C5671u(this, 0));
    }

    @Override // p786o1.AbstractC20986Y
    /* JADX INFO: renamed from: c */
    public final void mo3014c(InterfaceC4280i.c cVar) {
        AbstractC20995d0 abstractC20995d0;
        C7012t c7012t = (C7012t) cVar;
        C5671u c5671u = new C5671u(this, 0);
        c7012t.f23598L = c5671u;
        if (c7012t.f14549a.f14548H && (abstractC20995d0 = C21008k.m27768e(c7012t, 2).f68385U) != null) {
            abstractC20995d0.m27738g2(c5671u, true);
        }
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C5672v)) {
            return false;
        }
        C5672v c5672v = (C5672v) obj;
        return C4292f.m6472e(this.f19199a, c5672v.f19199a) && C19981l.m26521c(this.f19200b, c5672v.f19200b) && this.f19201c == c5672v.f19201c && C7017y.m9470c(this.f19202d, c5672v.f19202d) && C7017y.m9470c(this.f19203e, c5672v.f19203e);
    }

    public final int hashCode() {
        int iM2296b = C1364j.m2296b((this.f19200b.hashCode() + (Float.hashCode(this.f19199a) * 31)) * 31, 31, this.f19201c);
        int i10 = C7017y.f23613j;
        return Long.hashCode(this.f19203e) + C1362h.m2292b(iM2296b, 31, this.f19202d);
    }

    public final String toString() {
        StringBuilder sb2 = new StringBuilder("ShadowGraphicsLayerElement(elevation=");
        C2519q.m4022e(this.f19199a, ", shape=", sb2);
        sb2.append(this.f19200b);
        sb2.append(", clip=");
        sb2.append(this.f19201c);
        sb2.append(", ambientColor=");
        C1521c.m2626f(this.f19202d, ", spotColor=", sb2);
        sb2.append((Object) C7017y.m9476i(this.f19203e));
        sb2.append(')');
        return sb2.toString();
    }
}
