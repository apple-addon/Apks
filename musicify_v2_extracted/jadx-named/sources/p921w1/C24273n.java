package p921w1;

import p803oi.InterfaceC21222a;

/* JADX INFO: renamed from: w1.n */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final class C24273n {

    /* JADX INFO: renamed from: a */
    public final InterfaceC21222a<Float> f81972a;

    /* JADX INFO: renamed from: b */
    public final InterfaceC21222a<Float> f81973b;

    public C24273n(InterfaceC21222a interfaceC21222a, InterfaceC21222a interfaceC21222a2) {
        this.f81972a = interfaceC21222a;
        this.f81973b = interfaceC21222a2;
    }

    public final String toString() {
        return "ScrollAxisRange(value=" + this.f81972a.invoke().floatValue() + ", maxValue=" + this.f81973b.invoke().floatValue() + ", reverseScrolling=false)";
    }
}
