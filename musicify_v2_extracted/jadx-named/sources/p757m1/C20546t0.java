package p757m1;

import kotlin.Unit;
import p294O0.InterfaceC4280i;
import p295O1.C4298l;
import p786o1.InterfaceC20948A;
import p803oi.InterfaceC21233l;

/* JADX INFO: renamed from: m1.t0 */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final class C20546t0 extends InterfaceC4280i.c implements InterfaceC20948A {

    /* JADX INFO: renamed from: L */
    public InterfaceC21233l<? super C4298l, Unit> f66660L;

    /* JADX INFO: renamed from: M */
    public final boolean f66661M = true;

    /* JADX INFO: renamed from: Q */
    public long f66662Q;

    public C20546t0(InterfaceC21233l<? super C4298l, Unit> interfaceC21233l) {
        this.f66660L = interfaceC21233l;
        long j10 = Integer.MIN_VALUE;
        this.f66662Q = (j10 & 4294967295L) | (j10 << 32);
    }

    @Override // p786o1.InterfaceC20948A
    /* JADX INFO: renamed from: f */
    public final void mo6423f(long j10) {
        if (C4298l.m6491b(this.f66662Q, j10)) {
            return;
        }
        this.f66660L.invoke(new C4298l(j10));
        this.f66662Q = j10;
    }

    @Override // p294O0.InterfaceC4280i.c
    /* JADX INFO: renamed from: g2 */
    public final boolean mo4788g2() {
        return this.f66661M;
    }
}
