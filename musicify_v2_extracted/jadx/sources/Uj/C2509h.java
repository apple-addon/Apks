package Uj;

import Nj.AbstractC1696e0;
import Nj.C1726u;
import Nj.InterfaceC1721r0;
import Nj.N0;
import Nj.U;
import Nj.U0;
import kotlin.Unit;
import kotlin.coroutines.Continuation;

/* JADX INFO: renamed from: Uj.h, reason: case insensitive filesystem */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public final class C2509h {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final y f22931a = new y("UNDEFINED");

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public static final y f22932b = new y("REUSABLE_CLAIMED");

    public static final void a(Object obj, Continuation continuation) {
        if (!(continuation instanceof C2508g)) {
            continuation.resumeWith(obj);
            return;
        }
        C2508g c2508g = (C2508g) continuation;
        Throwable thA = p020ai.q.a(obj);
        Object c1726u = thA == null ? obj : new C1726u(thA, false);
        p150gi.c cVar = c2508g.f22928e;
        p108ei.e context = cVar.getContext();
        Nj.C c10 = c2508g.f22927d;
        if (c(c10, context)) {
            c2508g.f22929f = c1726u;
            c2508g.f13592c = 1;
            b(c10, cVar.getContext(), c2508g);
            return;
        }
        AbstractC1696e0 abstractC1696e0A = N0.a();
        if (abstractC1696e0A.f13617b >= 4294967296L) {
            c2508g.f22929f = c1726u;
            c2508g.f13592c = 1;
            abstractC1696e0A.A0(c2508g);
            return;
        }
        abstractC1696e0A.D0(true);
        try {
            InterfaceC1721r0 interfaceC1721r0 = (InterfaceC1721r0) cVar.getContext().get(InterfaceC1721r0.a.f13653a);
            if (interfaceC1721r0 == null || interfaceC1721r0.isActive()) {
                Object obj2 = c2508g.f22930g;
                p108ei.e context2 = cVar.getContext();
                Object objC = C.c(context2, obj2);
                U0<?> u0C = objC != C.f22905a ? Nj.A.c(cVar, context2, objC) : null;
                try {
                    cVar.resumeWith(obj);
                    Unit unit = Unit.f62964a;
                    if (u0C == null || u0C.D0()) {
                        C.a(context2, objC);
                    }
                } catch (Throwable th2) {
                    if (u0C == null || u0C.D0()) {
                        C.a(context2, objC);
                    }
                    throw th2;
                }
            } else {
                c2508g.resumeWith(p020ai.r.a(interfaceC1721r0.i()));
            }
            while (abstractC1696e0A.M0()) {
            }
        } catch (Throwable th3) {
            try {
                c2508g.i(th3);
            } finally {
                abstractC1696e0A.z0(true);
            }
        }
    }

    public static final void b(Nj.C c10, p108ei.e eVar, Runnable runnable) {
        try {
            c10.c0(eVar, runnable);
        } catch (Throwable th2) {
            throw new U(th2, c10, eVar);
        }
    }

    public static final boolean c(Nj.C c10, p108ei.e eVar) throws U {
        try {
            return c10.o0(eVar);
        } catch (Throwable th2) {
            throw new U(th2, c10, eVar);
        }
    }
}
