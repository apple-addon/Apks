package p221k8;

import U.InterfaceC2404d;
import kotlin.Unit;
import kotlin.jvm.internal.l;
import p200j8.x;
import p308oi.q;
import p446w0.C6472p1;
import p506z0.InterfaceC6988n;
import p506z0.InterfaceC7000t0;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
public final class Z implements q<InterfaceC2404d, InterfaceC6988n, Integer, Unit> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ InterfaceC7000t0<x> f62291a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ C6472p1 f62292b;

    public Z(InterfaceC7000t0 interfaceC7000t0, C6472p1 c6472p1) {
        this.f62291a = interfaceC7000t0;
        this.f62292b = c6472p1;
    }

    @Override // p308oi.q
    public final Unit invoke(InterfaceC2404d interfaceC2404d, InterfaceC6988n interfaceC6988n, Integer num) {
        InterfaceC2404d item = interfaceC2404d;
        InterfaceC6988n interfaceC6988n2 = interfaceC6988n;
        int iIntValue = num.intValue();
        l.g(item, "$this$item");
        if ((iIntValue & 17) == 16 && interfaceC6988n2.j()) {
            interfaceC6988n2.I();
        } else {
            C5180d0.b(this.f62291a, this.f62292b, interfaceC6988n2, 0);
        }
        return Unit.f62964a;
    }
}
