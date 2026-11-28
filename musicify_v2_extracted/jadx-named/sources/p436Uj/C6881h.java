package p436Uj;

import ai.C8540q;
import ai.C8541r;
import gi.AbstractC18775c;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import p292Nj.AbstractC4044C;
import p292Nj.AbstractC4098e0;
import p292Nj.C4040A;
import p292Nj.C4067N0;
import p292Nj.C4079U;
import p292Nj.C4080U0;
import p292Nj.C4129u;
import p292Nj.InterfaceC4124r0;
import p625ei.InterfaceC18310e;

/* JADX INFO: renamed from: Uj.h */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public final class C6881h {

    /* JADX INFO: renamed from: a */
    public static final C6898y f23223a = new C6898y("UNDEFINED");

    /* JADX INFO: renamed from: b */
    public static final C6898y f23224b = new C6898y("REUSABLE_CLAIMED");

    /* JADX INFO: renamed from: a */
    public static final void m9249a(Object obj, Continuation continuation) {
        if (!(continuation instanceof C6880g)) {
            continuation.resumeWith(obj);
            return;
        }
        C6880g c6880g = (C6880g) continuation;
        Throwable thM11032a = C8540q.m11032a(obj);
        Object c4129u = thM11032a == null ? obj : new C4129u(thM11032a, false);
        AbstractC18775c abstractC18775c = c6880g.f23220e;
        InterfaceC18310e context = abstractC18775c.getContext();
        AbstractC4044C abstractC4044C = c6880g.f23219d;
        if (m9251c(abstractC4044C, context)) {
            c6880g.f23221f = c4129u;
            c6880g.f13766c = 1;
            m9250b(abstractC4044C, abstractC18775c.getContext(), c6880g);
            return;
        }
        AbstractC4098e0 abstractC4098e0M6172a = C4067N0.m6172a();
        if (abstractC4098e0M6172a.f13791b >= 4294967296L) {
            c6880g.f23221f = c4129u;
            c6880g.f13766c = 1;
            abstractC4098e0M6172a.m6208A0(c6880g);
            return;
        }
        abstractC4098e0M6172a.m6209D0(true);
        try {
            InterfaceC4124r0 interfaceC4124r0 = (InterfaceC4124r0) abstractC18775c.getContext().get(InterfaceC4124r0.a.f13827a);
            if (interfaceC4124r0 == null || interfaceC4124r0.isActive()) {
                Object obj2 = c6880g.f23222g;
                InterfaceC18310e context2 = abstractC18775c.getContext();
                Object objM9239c = C6868C.m9239c(context2, obj2);
                C4080U0<?> c4080u0M6120c = objM9239c != C6868C.f23197a ? C4040A.m6120c(abstractC18775c, context2, objM9239c) : null;
                try {
                    abstractC18775c.resumeWith(obj);
                    Unit unit = Unit.f64582a;
                    if (c4080u0M6120c == null || c4080u0M6120c.m6188D0()) {
                        C6868C.m9237a(context2, objM9239c);
                    }
                } catch (Throwable th2) {
                    if (c4080u0M6120c == null || c4080u0M6120c.m6188D0()) {
                        C6868C.m9237a(context2, objM9239c);
                    }
                    throw th2;
                }
            } else {
                c6880g.resumeWith(C8541r.m11033a(interfaceC4124r0.mo6134i()));
            }
            while (abstractC4098e0M6172a.m6211M0()) {
            }
        } catch (Throwable th3) {
            try {
                c6880g.m6197i(th3);
            } finally {
                abstractC4098e0M6172a.m6212z0(true);
            }
        }
    }

    /* JADX INFO: renamed from: b */
    public static final void m9250b(AbstractC4044C abstractC4044C, InterfaceC18310e interfaceC18310e, Runnable runnable) {
        try {
            abstractC4044C.mo6124c0(interfaceC18310e, runnable);
        } catch (Throwable th2) {
            throw new C4079U(th2, abstractC4044C, interfaceC18310e);
        }
    }

    /* JADX INFO: renamed from: c */
    public static final boolean m9251c(AbstractC4044C abstractC4044C, InterfaceC18310e interfaceC18310e) throws C4079U {
        try {
            return abstractC4044C.mo6126o0(interfaceC18310e);
        } catch (Throwable th2) {
            throw new C4079U(th2, abstractC4044C, interfaceC18310e);
        }
    }
}
