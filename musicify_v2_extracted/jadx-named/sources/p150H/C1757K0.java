package p150H;

import kotlin.jvm.internal.AbstractC19983n;
import p295O1.C4296j;
import p295O1.C4298l;
import p803oi.InterfaceC21233l;

/* JADX INFO: renamed from: H.K0 */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final class C1757K0 extends AbstractC19983n implements InterfaceC21233l<C4298l, C4296j> {

    /* JADX INFO: renamed from: a */
    public final /* synthetic */ InterfaceC21233l<Integer, Integer> f5683a;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    public C1757K0(InterfaceC21233l<? super Integer, Integer> interfaceC21233l) {
        super(1);
        this.f5683a = interfaceC21233l;
    }

    @Override // p803oi.InterfaceC21233l
    public final C4296j invoke(C4298l c4298l) {
        return new C4296j((((long) this.f5683a.invoke(Integer.valueOf((int) (c4298l.f14589a & 4294967295L))).intValue()) & 4294967295L) | (((long) 0) << 32));
    }
}
