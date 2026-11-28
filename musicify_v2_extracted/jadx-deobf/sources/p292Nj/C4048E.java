package p292Nj;

import p234L0.C3408a;
import p436Uj.C6896w;
import p625ei.InterfaceC18310e;

/* JADX INFO: renamed from: Nj.E */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public final class C4048E {
    /* JADX INFO: renamed from: a */
    public static final void m6138a(InterfaceC18310e interfaceC18310e, Throwable th2) {
        if (th2 instanceof C4079U) {
            th2 = ((C4079U) th2).f13762a;
        }
        try {
            InterfaceC4046D interfaceC4046D = (InterfaceC4046D) interfaceC18310e.get(InterfaceC4046D.a.f13735a);
            if (interfaceC4046D != null) {
                interfaceC4046D.handleException(interfaceC18310e, th2);
            } else {
                C6896w.m9275b(interfaceC18310e, th2);
            }
        } catch (Throwable th3) {
            if (th2 != th3) {
                RuntimeException runtimeException = new RuntimeException("Exception while trying to handle coroutine exception", th3);
                C3408a.m5302g(runtimeException, th2);
                th2 = runtimeException;
            }
            C6896w.m9275b(interfaceC18310e, th2);
        }
    }
}
