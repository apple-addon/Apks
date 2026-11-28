package p150H;

import kotlin.jvm.internal.AbstractC19983n;
import p295O1.C4298l;
import p803oi.InterfaceC21233l;

/* JADX INFO: renamed from: H.D0 */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final class C1743D0 extends AbstractC19983n implements InterfaceC21233l<C4298l, C4298l> {

    /* JADX INFO: renamed from: a */
    public final /* synthetic */ InterfaceC21233l<Integer, Integer> f5645a;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    public C1743D0(InterfaceC21233l<? super Integer, Integer> interfaceC21233l) {
        super(1);
        this.f5645a = interfaceC21233l;
    }

    @Override // p803oi.InterfaceC21233l
    public final C4298l invoke(C4298l c4298l) {
        long j10 = c4298l.f14589a;
        return new C4298l((((long) this.f5645a.invoke(Integer.valueOf((int) (j10 >> 32))).intValue()) << 32) | (((long) ((int) (j10 & 4294967295L))) & 4294967295L));
    }
}
