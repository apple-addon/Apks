package p292Nj;

import fi.EnumC18475a;
import java.util.concurrent.CancellationException;
import kotlin.coroutines.Continuation;
import p149Gj.C1725p;
import p152H1.C1865a;
import p234L0.C3408a;
import p436Uj.C6877d;
import p436Uj.C6890q;
import p436Uj.C6894u;
import p496Xj.C7858c;
import p625ei.InterfaceC18310e;
import p803oi.InterfaceC21237p;

/* JADX INFO: renamed from: Nj.H */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public final class C4054H {
    /* JADX INFO: renamed from: a */
    public static final C6877d m6142a(InterfaceC18310e interfaceC18310e) {
        if (interfaceC18310e.get(InterfaceC4124r0.a.f13827a) == null) {
            interfaceC18310e = interfaceC18310e.plus(C4130u0.m6259c());
        }
        return new C6877d(interfaceC18310e);
    }

    /* JADX INFO: renamed from: b */
    public static final C6877d m6143b() {
        C4063L0 c4063l0M2943c = C1725p.m2943c();
        C7858c c7858c = C4087Y.f13770a;
        return new C6877d(InterfaceC18310e.a.C26213a.m24332c(c4063l0M2943c, C6890q.f23247a));
    }

    /* JADX INFO: renamed from: c */
    public static final void m6144c(InterfaceC4052G interfaceC4052G, String str, Throwable th2) {
        m6145d(interfaceC4052G, C3408a.m5298c(str, th2));
    }

    /* JADX INFO: renamed from: d */
    public static final void m6145d(InterfaceC4052G interfaceC4052G, CancellationException cancellationException) {
        InterfaceC4124r0 interfaceC4124r0 = (InterfaceC4124r0) interfaceC4052G.getCoroutineContext().get(InterfaceC4124r0.a.f13827a);
        if (interfaceC4124r0 != null) {
            interfaceC4124r0.mo6132a(cancellationException);
        } else {
            throw new IllegalStateException(("Scope cannot be cancelled because it does not have a job: " + interfaceC4052G).toString());
        }
    }

    /* JADX INFO: renamed from: e */
    public static final <R> Object m6146e(InterfaceC21237p<? super InterfaceC4052G, ? super Continuation<? super R>, ? extends Object> interfaceC21237p, Continuation<? super R> continuation) {
        C6894u c6894u = new C6894u(continuation, continuation.getContext());
        Object objM3096l = C1865a.m3096l(c6894u, true, c6894u, interfaceC21237p);
        EnumC18475a enumC18475a = EnumC18475a.COROUTINE_SUSPENDED;
        return objM3096l;
    }

    /* JADX INFO: renamed from: f */
    public static final void m6147f(InterfaceC4052G interfaceC4052G) {
        C4130u0.m6265i(interfaceC4052G.getCoroutineContext());
    }

    /* JADX INFO: renamed from: g */
    public static final boolean m6148g(InterfaceC4052G interfaceC4052G) {
        InterfaceC4124r0 interfaceC4124r0 = (InterfaceC4124r0) interfaceC4052G.getCoroutineContext().get(InterfaceC4124r0.a.f13827a);
        if (interfaceC4124r0 != null) {
            return interfaceC4124r0.isActive();
        }
        return true;
    }
}
