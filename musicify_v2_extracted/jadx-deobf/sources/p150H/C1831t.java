package p150H;

import kotlin.jvm.internal.AbstractC19983n;
import p803oi.InterfaceC21233l;

/* JADX INFO: renamed from: H.t */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final class C1831t extends AbstractC19983n implements InterfaceC21233l<Integer, Integer> {

    /* JADX INFO: renamed from: a */
    public final /* synthetic */ InterfaceC21233l<Integer, Integer> f5929a;

    /* JADX INFO: renamed from: b */
    public final /* synthetic */ C1827r<Object> f5930b;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C1831t(C1827r c1827r, InterfaceC21233l interfaceC21233l) {
        super(1);
        this.f5929a = interfaceC21233l;
        this.f5930b = c1827r;
    }

    @Override // p803oi.InterfaceC21233l
    public final Integer invoke(Integer num) {
        int iIntValue = num.intValue();
        long j10 = iIntValue;
        long j11 = (j10 & 4294967295L) | (j10 << 32);
        C1827r<Object> c1827r = this.f5930b;
        return this.f5929a.invoke(Integer.valueOf((-((int) (C1827r.m3053g(c1827r, j11, C1827r.m3054h(c1827r)) >> 32))) - iIntValue));
    }
}
