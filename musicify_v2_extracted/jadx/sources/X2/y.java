package X2;

import Nj.K;
import S.C2047a1;
import S.C2057e;
import S.O0;
import S.Y0;
import com.apple.android.music.library.model.LibrarySections;
import kotlin.Unit;
import p291o1.InterfaceC5563g;
import p331q0.C5752c0;
import p506z0.H1;
import p506z0.InterfaceC6988n;
import p506z0.J0;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class y implements p308oi.p {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f25548a;

    public /* synthetic */ y(int i10) {
        this.f25548a = i10;
    }

    @Override // p308oi.p
    public final Object invoke(Object obj, Object obj2) {
        p108ei.c cVar;
        switch (this.f25548a) {
            case 0:
                ((n) obj).f25523a = (s) obj2;
                return Unit.f62964a;
            case 1:
                ((Integer) obj).intValue();
                LibrarySections librarySection = (LibrarySections) obj2;
                kotlin.jvm.internal.l.g(librarySection, "librarySection");
                return F9.c.a(librarySection.getTitleResourceId(), "library-section-item-");
            case 2:
                p108ei.e acc = (p108ei.e) obj;
                ei.e.a element = (ei.e.a) obj2;
                kotlin.jvm.internal.l.g(acc, "acc");
                kotlin.jvm.internal.l.g(element, "element");
                p108ei.e eVarMinusKey = acc.minusKey(element.getKey());
                p108ei.f fVar = p108ei.f.f57341a;
                if (eVarMinusKey == fVar) {
                    return element;
                }
                ei.d.a aVar = ei.d.a.f57340a;
                p108ei.d dVar = (p108ei.d) eVarMinusKey.get(aVar);
                if (dVar == null) {
                    cVar = new p108ei.c(element, eVarMinusKey);
                } else {
                    p108ei.e eVarMinusKey2 = eVarMinusKey.minusKey(aVar);
                    if (eVarMinusKey2 == fVar) {
                        return new p108ei.c(dVar, element);
                    }
                    cVar = new p108ei.c(dVar, new p108ei.c(element, eVarMinusKey2));
                }
                return cVar;
            default:
                InterfaceC6988n interfaceC6988n = (InterfaceC6988n) obj;
                int iIntValue = ((Integer) obj2).intValue();
                if (interfaceC6988n.s(iIntValue & 1, (iIntValue & 3) != 2)) {
                    float f10 = C5752c0.f69106a;
                    float f11 = C5752c0.f69108c;
                    O0.i iVarJ = O0.j(O0.i.a.f14365a, f11, 0.0f, f11, 0.0f, 10);
                    C2047a1 c2047a1A = Y0.a(C2057e.f18731a, O0.c.a.f14349k, interfaceC6988n, 48);
                    int iK = interfaceC6988n.K();
                    J0 j0Q = interfaceC6988n.q();
                    O0.i iVarC = O0.h.c(iVarJ, interfaceC6988n);
                    InterfaceC5563g.f66765I.getClass();
                    o1.E.a aVar2 = InterfaceC5563g.a.f66767b;
                    if (interfaceC6988n.k() == null) {
                        K.g();
                        throw null;
                    }
                    interfaceC6988n.G();
                    if (interfaceC6988n.g()) {
                        interfaceC6988n.H(aVar2);
                    } else {
                        interfaceC6988n.r();
                    }
                    H1.c(c2047a1A, InterfaceC5563g.a.f66771f, interfaceC6988n);
                    H1.c(j0Q, InterfaceC5563g.a.f66770e, interfaceC6988n);
                    InterfaceC5563g.a.b bVar = InterfaceC5563g.a.f66772g;
                    if (interfaceC6988n.g() || !kotlin.jvm.internal.l.c(interfaceC6988n.A(), Integer.valueOf(iK))) {
                        F9.f.d(iK, interfaceC6988n, iK, bVar);
                    }
                    H1.c(iVarC, InterfaceC5563g.a.f66769d, interfaceC6988n);
                    interfaceC6988n.P(177573899);
                    interfaceC6988n.J();
                    L1.c.f11360a.invoke(interfaceC6988n, 0);
                    interfaceC6988n.u();
                } else {
                    interfaceC6988n.I();
                }
                return Unit.f62964a;
        }
    }
}
