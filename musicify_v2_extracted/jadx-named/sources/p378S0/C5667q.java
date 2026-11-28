package p378S0;

import kotlin.Metadata;
import kotlin.jvm.internal.C19981l;
import p118F9.C1361g;
import p118F9.C1364j;
import p294O0.InterfaceC4274c;
import p294O0.InterfaceC4280i;
import p419U0.C6546f;
import p438V0.C7018z;
import p518Z0.AbstractC8041c;
import p757m1.InterfaceC20527k;
import p786o1.AbstractC20986Y;
import p786o1.C21008k;
import p786o1.C21024s;

/* JADX INFO: renamed from: S0.q */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
@Metadata(m26486d1 = {"\u0000\u000e\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\b\u0082\b\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001¨\u0006\u0003"}, m26487d2 = {"LS0/q;", "Lo1/Y;", "LS0/s;", "ui"}, m26488k = 1, m26489mv = {2, 0, 0}, m26491xi = 48)
final /* data */ class C5667q extends AbstractC20986Y<C5669s> {

    /* JADX INFO: renamed from: a */
    public final AbstractC8041c f19182a;

    /* JADX INFO: renamed from: b */
    public final boolean f19183b = true;

    /* JADX INFO: renamed from: c */
    public final InterfaceC4274c f19184c;

    /* JADX INFO: renamed from: d */
    public final InterfaceC20527k f19185d;

    /* JADX INFO: renamed from: e */
    public final float f19186e;

    /* JADX INFO: renamed from: f */
    public final C7018z f19187f;

    public C5667q(AbstractC8041c abstractC8041c, InterfaceC4274c interfaceC4274c, InterfaceC20527k interfaceC20527k, float f10, C7018z c7018z) {
        this.f19182a = abstractC8041c;
        this.f19184c = interfaceC4274c;
        this.f19185d = interfaceC20527k;
        this.f19186e = f10;
        this.f19187f = c7018z;
    }

    @Override // p786o1.AbstractC20986Y
    /* JADX INFO: renamed from: a */
    public final InterfaceC4280i.c mo3013a() {
        C5669s c5669s = new C5669s();
        c5669s.f19188L = this.f19182a;
        c5669s.f19189M = this.f19183b;
        c5669s.f19190Q = this.f19184c;
        c5669s.f19191T = this.f19185d;
        c5669s.f19192U = this.f19186e;
        c5669s.f19193V = this.f19187f;
        return c5669s;
    }

    @Override // p786o1.AbstractC20986Y
    /* JADX INFO: renamed from: c */
    public final void mo3014c(InterfaceC4280i.c cVar) {
        C5669s c5669s = (C5669s) cVar;
        boolean z10 = c5669s.f19189M;
        AbstractC8041c abstractC8041c = this.f19182a;
        boolean z11 = this.f19183b;
        boolean z12 = z10 != z11 || (z11 && !C6546f.m8832a(c5669s.f19188L.mo1185h(), abstractC8041c.mo1185h()));
        c5669s.f19188L = abstractC8041c;
        c5669s.f19189M = z11;
        c5669s.f19190Q = this.f19184c;
        c5669s.f19191T = this.f19185d;
        c5669s.f19192U = this.f19186e;
        c5669s.f19193V = this.f19187f;
        if (z12) {
            C21008k.m27770g(c5669s).m27571P();
        }
        C21024s.m27795a(c5669s);
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C5667q)) {
            return false;
        }
        C5667q c5667q = (C5667q) obj;
        return C19981l.m26521c(this.f19182a, c5667q.f19182a) && this.f19183b == c5667q.f19183b && C19981l.m26521c(this.f19184c, c5667q.f19184c) && C19981l.m26521c(this.f19185d, c5667q.f19185d) && Float.compare(this.f19186e, c5667q.f19186e) == 0 && C19981l.m26521c(this.f19187f, c5667q.f19187f);
    }

    public final int hashCode() {
        int iM2290b = C1361g.m2290b(this.f19186e, (this.f19185d.hashCode() + ((this.f19184c.hashCode() + C1364j.m2296b(this.f19182a.hashCode() * 31, 31, this.f19183b)) * 31)) * 31, 31);
        C7018z c7018z = this.f19187f;
        return iM2290b + (c7018z == null ? 0 : c7018z.hashCode());
    }

    public final String toString() {
        return "PainterElement(painter=" + this.f19182a + ", sizeToIntrinsics=" + this.f19183b + ", alignment=" + this.f19184c + ", contentScale=" + this.f19185d + ", alpha=" + this.f19186e + ", colorFilter=" + this.f19187f + ')';
    }
}
