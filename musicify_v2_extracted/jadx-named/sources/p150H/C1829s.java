package p150H;

import kotlin.jvm.internal.AbstractC19983n;
import p803oi.InterfaceC21233l;

/* JADX INFO: renamed from: H.s */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final class C1829s extends AbstractC19983n implements InterfaceC21233l<Integer, Integer> {

    /* JADX INFO: renamed from: a */
    public final /* synthetic */ InterfaceC21233l<Integer, Integer> f5924a;

    /* JADX INFO: renamed from: b */
    public final /* synthetic */ C1827r<Object> f5925b;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C1829s(C1827r c1827r, InterfaceC21233l interfaceC21233l) {
        super(1);
        this.f5924a = interfaceC21233l;
        this.f5925b = c1827r;
    }

    @Override // p803oi.InterfaceC21233l
    public final Integer invoke(Integer num) {
        int iIntValue = num.intValue();
        C1827r<Object> c1827r = this.f5925b;
        long j10 = iIntValue;
        return this.f5924a.invoke(Integer.valueOf(((int) (C1827r.m3054h(c1827r) >> 32)) - ((int) (C1827r.m3053g(c1827r, (j10 & 4294967295L) | (j10 << 32), C1827r.m3054h(c1827r)) >> 32))));
    }
}
