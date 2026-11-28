package p757m1;

import kotlin.Metadata;
import kotlin.Unit;
import p294O0.InterfaceC4280i;
import p295O1.C4298l;
import p786o1.AbstractC20986Y;
import p803oi.InterfaceC21233l;

/* JADX INFO: renamed from: m1.s0 */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
@Metadata(m26486d1 = {"\u0000\u000e\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\b\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001¨\u0006\u0003"}, m26487d2 = {"Lm1/s0;", "Lo1/Y;", "Lm1/t0;", "ui"}, m26488k = 1, m26489mv = {2, 0, 0}, m26491xi = 48)
final class C20544s0 extends AbstractC20986Y<C20546t0> {

    /* JADX INFO: renamed from: a */
    public final InterfaceC21233l<C4298l, Unit> f66652a;

    /* JADX WARN: Multi-variable type inference failed */
    public C20544s0(InterfaceC21233l<? super C4298l, Unit> interfaceC21233l) {
        this.f66652a = interfaceC21233l;
    }

    @Override // p786o1.AbstractC20986Y
    /* JADX INFO: renamed from: a */
    public final InterfaceC4280i.c mo3013a() {
        return new C20546t0(this.f66652a);
    }

    @Override // p786o1.AbstractC20986Y
    /* JADX INFO: renamed from: c */
    public final void mo3014c(InterfaceC4280i.c cVar) {
        C20546t0 c20546t0 = (C20546t0) cVar;
        c20546t0.f66660L = this.f66652a;
        long j10 = Integer.MIN_VALUE;
        c20546t0.f66662Q = (j10 & 4294967295L) | (j10 << 32);
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof C20544s0) {
            return this.f66652a == ((C20544s0) obj).f66652a;
        }
        return false;
    }

    public final int hashCode() {
        return this.f66652a.hashCode();
    }
}
