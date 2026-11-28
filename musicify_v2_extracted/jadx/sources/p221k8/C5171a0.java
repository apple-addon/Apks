package p221k8;

import U.InterfaceC2404d;
import kotlin.Unit;
import kotlin.jvm.internal.l;
import p308oi.q;
import p446w0.C6472p1;
import p506z0.InterfaceC6988n;

/* JADX INFO: renamed from: k8.a0, reason: case insensitive filesystem */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
public final class C5171a0 implements q<InterfaceC2404d, InterfaceC6988n, Integer, Unit> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ C6472p1 f62298a;

    public C5171a0(C6472p1 c6472p1) {
        this.f62298a = c6472p1;
    }

    @Override // p308oi.q
    public final Unit invoke(InterfaceC2404d interfaceC2404d, InterfaceC6988n interfaceC6988n, Integer num) {
        InterfaceC2404d item = interfaceC2404d;
        InterfaceC6988n interfaceC6988n2 = interfaceC6988n;
        int iIntValue = num.intValue();
        l.g(item, "$this$item");
        if ((iIntValue & 6) == 0) {
            iIntValue |= interfaceC6988n2.O(item) ? 4 : 2;
        }
        if ((iIntValue & 19) == 18 && interfaceC6988n2.j()) {
            interfaceC6988n2.I();
        } else {
            C5180d0.c(item.a(), this.f62298a, interfaceC6988n2, 0);
        }
        return Unit.f62964a;
    }
}
