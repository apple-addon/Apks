package Sb;

import kotlin.Unit;
import p506z0.InterfaceC6988n;

/* JADX INFO: renamed from: Sb.t4, reason: case insensitive filesystem */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes3.dex */
public final class C2289t4 implements p308oi.p {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f20483a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ Object f20484b;

    public /* synthetic */ C2289t4(Object obj, int i10) {
        this.f20483a = i10;
        this.f20484b = obj;
    }

    @Override // p308oi.p
    public final Object invoke(Object obj, Object obj2) {
        switch (this.f20483a) {
            case 0:
                InterfaceC6988n interfaceC6988n = (InterfaceC6988n) obj;
                if ((((Number) obj2).intValue() & 3) == 2 && interfaceC6988n.j()) {
                    interfaceC6988n.I();
                } else {
                    H0.h hVar = ((C2241m4) this.f20484b).f20316a;
                    if (hVar != null) {
                        hVar.invoke(interfaceC6988n, 0);
                    }
                }
                break;
            default:
                InterfaceC6988n interfaceC6988n2 = (InterfaceC6988n) obj;
                if ((((Number) obj2).intValue() & 3) == 2 && interfaceC6988n2.j()) {
                    interfaceC6988n2.I();
                } else {
                    p014ac.g.a(null, (String) this.f20484b, null, 0L, interfaceC6988n2, 0);
                }
                break;
        }
        return Unit.f62964a;
    }
}
