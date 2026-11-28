package p057cb;

import Ba.C;
import kotlin.Unit;
import p013ab.c;
import p308oi.a;
import p308oi.l;
import p308oi.p;
import p506z0.InterfaceC6988n;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes3.dex */
public final class I0 implements p<InterfaceC6988n, Integer, Unit> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ c f36722a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ l<c, Unit> f36723b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ a<Unit> f36724c;

    /* JADX WARN: Multi-variable type inference failed */
    public I0(c cVar, l<? super c, Unit> lVar, a<Unit> aVar) {
        this.f36722a = cVar;
        this.f36723b = lVar;
        this.f36724c = aVar;
    }

    @Override // p308oi.p
    public final Unit invoke(InterfaceC6988n interfaceC6988n, Integer num) {
        InterfaceC6988n interfaceC6988n2 = interfaceC6988n;
        if ((num.intValue() & 3) == 2 && interfaceC6988n2.j()) {
            interfaceC6988n2.I();
        } else {
            C c10 = C.f988a;
            interfaceC6988n2.P(-211065049);
            c cVar = this.f36722a;
            boolean zO = interfaceC6988n2.O(cVar);
            l<c, Unit> lVar = this.f36723b;
            boolean zO2 = zO | interfaceC6988n2.O(lVar);
            Object objA = interfaceC6988n2.A();
            if (zO2 || objA == InterfaceC6988n.a.f86081a) {
                objA = new H0(cVar, 0, lVar);
                interfaceC6988n2.t(objA);
            }
            interfaceC6988n2.J();
            c10.a(null, (a) objA, null, this.f36724c, interfaceC6988n2, 24576, 5);
        }
        return Unit.f62964a;
    }
}
