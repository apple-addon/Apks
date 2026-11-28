package p150H;

import kotlin.jvm.internal.AbstractC19983n;
import p295O1.C4298l;
import p295O1.EnumC4300n;
import p803oi.InterfaceC21233l;
import p984z0.InterfaceC25516D1;

/* JADX INFO: renamed from: H.z */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final class C1843z extends AbstractC19983n implements InterfaceC21233l<Integer, Integer> {

    /* JADX INFO: renamed from: a */
    public final /* synthetic */ C1827r<Object> f5955a;

    /* JADX INFO: renamed from: b */
    public final /* synthetic */ InterfaceC21233l<Integer, Integer> f5956b;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    public C1843z(C1827r<Object> c1827r, InterfaceC21233l<? super Integer, Integer> interfaceC21233l) {
        super(1);
        this.f5955a = c1827r;
        this.f5956b = interfaceC21233l;
    }

    @Override // p803oi.InterfaceC21233l
    public final Integer invoke(Integer num) {
        int iIntValue = num.intValue();
        C1827r<Object> c1827r = this.f5955a;
        InterfaceC25516D1<C4298l> interfaceC25516D1M2072d = c1827r.f5904e.m2072d(c1827r.f5900a.f6625d.getValue());
        long j10 = interfaceC25516D1M2072d != null ? interfaceC25516D1M2072d.getValue().f14589a : 0L;
        long j11 = iIntValue;
        return this.f5956b.invoke(Integer.valueOf((-((int) (c1827r.f5901b.mo6428a((j11 << 32) | (j11 & 4294967295L), j10, EnumC4300n.Ltr) & 4294967295L))) + ((int) (j10 & 4294967295L))));
    }
}
