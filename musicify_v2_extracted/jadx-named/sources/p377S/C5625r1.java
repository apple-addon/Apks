package p377S;

import kotlin.Metadata;
import kotlin.jvm.internal.C19981l;
import p294O0.C4276e;
import p294O0.InterfaceC4274c;
import p294O0.InterfaceC4280i;
import p786o1.AbstractC20986Y;

/* JADX INFO: renamed from: S.r1 */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
@Metadata(m26486d1 = {"\u0000\u000e\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\b\u0001\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001¨\u0006\u0003"}, m26487d2 = {"LS/r1;", "Lo1/Y;", "LS/s1;", "foundation-layout"}, m26488k = 1, m26489mv = {2, 0, 0}, m26491xi = 48)
public final class C5625r1 extends AbstractC20986Y<C5628s1> {

    /* JADX INFO: renamed from: a */
    public final C4276e.b f19083a = InterfaceC4274c.a.f14530k;

    @Override // p786o1.AbstractC20986Y
    /* JADX INFO: renamed from: a */
    public final InterfaceC4280i.c mo3013a() {
        C5628s1 c5628s1 = new C5628s1();
        c5628s1.f19092L = this.f19083a;
        return c5628s1;
    }

    @Override // p786o1.AbstractC20986Y
    /* JADX INFO: renamed from: c */
    public final void mo3014c(InterfaceC4280i.c cVar) {
        ((C5628s1) cVar).f19092L = this.f19083a;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        C5625r1 c5625r1 = obj instanceof C5625r1 ? (C5625r1) obj : null;
        if (c5625r1 == null) {
            return false;
        }
        return C19981l.m26521c(this.f19083a, c5625r1.f19083a);
    }

    public final int hashCode() {
        return Float.hashCode(this.f19083a.f14540a);
    }
}
