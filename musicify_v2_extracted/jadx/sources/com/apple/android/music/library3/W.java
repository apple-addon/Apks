package com.apple.android.music.library3;

import com.google.android.gms.internal.measurement.I4;
import com.google.android.gms.internal.measurement.L4;
import kotlin.coroutines.Continuation;
import p506z0.C6967e1;
import p506z0.InterfaceC6988n;
import p506z0.InterfaceC7000t0;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
public class W implements Re.Q {
    /* JADX WARN: Multi-variable type inference failed */
    public static Continuation b(Continuation continuation, Continuation continuation2, p308oi.p pVar) {
        kotlin.jvm.internal.l.g(pVar, "<this>");
        if (pVar instanceof p150gi.a) {
            return ((p150gi.a) pVar).create(continuation, continuation2);
        }
        p108ei.e context = continuation2.getContext();
        return context == p108ei.f.f57341a ? new p129fi.b(continuation2, continuation, pVar) : new p129fi.c(continuation2, context, pVar, continuation);
    }

    public static Continuation c(Continuation continuation) {
        Continuation<Object> continuationIntercepted;
        kotlin.jvm.internal.l.g(continuation, "<this>");
        p150gi.c cVar = continuation instanceof p150gi.c ? (p150gi.c) continuation : null;
        return (cVar == null || (continuationIntercepted = cVar.intercepted()) == null) ? continuation : continuationIntercepted;
    }

    public static final Ck.u0 d(O.e1 scrollableState, p308oi.a pixelAmountProvider, InterfaceC6988n interfaceC6988n) {
        kotlin.jvm.internal.l.g(scrollableState, "scrollableState");
        kotlin.jvm.internal.l.g(pixelAmountProvider, "pixelAmountProvider");
        interfaceC6988n.P(996643712);
        Object objA = interfaceC6988n.A();
        Object obj = InterfaceC6988n.a.f86081a;
        if (objA == obj) {
            p506z0.S s10 = p506z0.V.f85954a;
            Object c6967e1 = new C6967e1(interfaceC6988n.p());
            interfaceC6988n.t(c6967e1);
            objA = c6967e1;
        }
        Nj.G g10 = (Nj.G) objA;
        InterfaceC7000t0 interfaceC7000t0J = C4.f.j(pixelAmountProvider, interfaceC6988n);
        InterfaceC7000t0 interfaceC7000t0J2 = C4.f.j(100L, interfaceC6988n);
        interfaceC6988n.P(1852585201);
        boolean zF = interfaceC6988n.f(100L) | interfaceC6988n.O(scrollableState) | interfaceC6988n.O(g10);
        Object objA2 = interfaceC6988n.A();
        if (zF || objA2 == obj) {
            objA2 = new Ck.u0(scrollableState, g10, new Ck.z0(interfaceC7000t0J, 0, interfaceC7000t0J2));
            interfaceC6988n.t(objA2);
        }
        Ck.u0 u0Var = (Ck.u0) objA2;
        interfaceC6988n.J();
        interfaceC6988n.J();
        return u0Var;
    }

    public static Object e(p308oi.p pVar, Object obj, Continuation continuation) {
        kotlin.jvm.internal.l.g(pVar, "<this>");
        p108ei.e context = continuation.getContext();
        Continuation dVar = context == p108ei.f.f57341a ? new p129fi.d(continuation) : new p129fi.e(continuation, context);
        kotlin.jvm.internal.J.d(2, pVar);
        return pVar.invoke(obj, dVar);
    }

    @Override // Re.Q
    public Object a() {
        return Long.valueOf(((L4) I4.f53457b.get()).e());
    }
}
