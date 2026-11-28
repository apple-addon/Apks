package p150H;

import p170I.InterfaceC2049E;
import p295O1.C4298l;
import p803oi.InterfaceC21237p;

/* JADX INFO: renamed from: H.b1 */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final class C1792b1 implements InterfaceC1789a1 {

    /* JADX INFO: renamed from: a */
    public final boolean f5788a;

    /* JADX INFO: renamed from: b */
    public final InterfaceC21237p<C4298l, C4298l, InterfaceC2049E<C4298l>> f5789b;

    /* JADX WARN: Multi-variable type inference failed */
    public C1792b1(boolean z10, InterfaceC21237p<? super C4298l, ? super C4298l, ? extends InterfaceC2049E<C4298l>> interfaceC21237p) {
        this.f5788a = z10;
        this.f5789b = interfaceC21237p;
    }

    @Override // p150H.InterfaceC1789a1
    /* JADX INFO: renamed from: a */
    public final boolean mo3024a() {
        return this.f5788a;
    }

    @Override // p150H.InterfaceC1789a1
    /* JADX INFO: renamed from: b */
    public final InterfaceC2049E<C4298l> mo3025b(long j10, long j11) {
        return this.f5789b.invoke(new C4298l(j10), new C4298l(j11));
    }
}
