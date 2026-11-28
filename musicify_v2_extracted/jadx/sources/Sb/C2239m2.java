package Sb;

import U.InterfaceC2404d;
import kotlin.Unit;
import p506z0.InterfaceC6988n;

/* JADX INFO: renamed from: Sb.m2, reason: case insensitive filesystem */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes3.dex */
public final class C2239m2 implements p308oi.q {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f20314a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ Object f20315b;

    public /* synthetic */ C2239m2(Object obj, int i10) {
        this.f20314a = i10;
        this.f20315b = obj;
    }

    @Override // p308oi.q
    public final Object invoke(Object obj, Object obj2, Object obj3) {
        switch (this.f20314a) {
            case 0:
                InterfaceC2404d item = (InterfaceC2404d) obj;
                InterfaceC6988n interfaceC6988n = (InterfaceC6988n) obj2;
                int iIntValue = ((Number) obj3).intValue();
                kotlin.jvm.internal.l.g(item, "$this$item");
                if ((iIntValue & 17) == 16 && interfaceC6988n.j()) {
                    interfaceC6988n.I();
                } else {
                    ((H0.h) this.f20315b).invoke(interfaceC6988n, 0);
                }
                break;
            default:
                InterfaceC2404d item2 = (InterfaceC2404d) obj;
                InterfaceC6988n interfaceC6988n2 = (InterfaceC6988n) obj2;
                int iIntValue2 = ((Number) obj3).intValue();
                kotlin.jvm.internal.l.g(item2, "$this$item");
                if ((iIntValue2 & 17) == 16 && interfaceC6988n2.j()) {
                    interfaceC6988n2.I();
                } else {
                    p221k8.A1.a((p200j8.C) this.f20315b, interfaceC6988n2, 0);
                }
                break;
        }
        return Unit.f62964a;
    }
}
