package p377S;

import kotlin.Metadata;
import kotlin.jvm.internal.C19981l;
import p294O0.InterfaceC4280i;
import p786o1.AbstractC20986Y;
import p808p1.C21390G0;

/* JADX INFO: renamed from: S.j0 */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
@Metadata(m26486d1 = {"\u0000\u000e\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\b\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001¨\u0006\u0003"}, m26487d2 = {"LS/j0;", "Lo1/Y;", "LS/l0;", "foundation-layout"}, m26488k = 1, m26489mv = {2, 0, 0}, m26491xi = 48)
final class C5600j0 extends AbstractC20986Y<C5606l0> {

    /* JADX INFO: renamed from: a */
    public final InterfaceC5631t1 f19030a;

    public C5600j0(InterfaceC5631t1 interfaceC5631t1, C21390G0.a aVar) {
        this.f19030a = interfaceC5631t1;
    }

    @Override // p786o1.AbstractC20986Y
    /* JADX INFO: renamed from: a */
    public final InterfaceC4280i.c mo3013a() {
        return new C5606l0(this.f19030a);
    }

    @Override // p786o1.AbstractC20986Y
    /* JADX INFO: renamed from: c */
    public final void mo3014c(InterfaceC4280i.c cVar) {
        C5606l0 c5606l0 = (C5606l0) cVar;
        InterfaceC5631t1 interfaceC5631t1 = c5606l0.f19044Q;
        InterfaceC5631t1 interfaceC5631t2 = this.f19030a;
        if (C19981l.m26521c(interfaceC5631t2, interfaceC5631t1)) {
            return;
        }
        c5606l0.f19044Q = interfaceC5631t2;
        c5606l0.mo8219s2();
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof C5600j0) {
            return C19981l.m26521c(((C5600j0) obj).f19030a, this.f19030a);
        }
        return false;
    }

    public final int hashCode() {
        return this.f19030a.hashCode();
    }
}
