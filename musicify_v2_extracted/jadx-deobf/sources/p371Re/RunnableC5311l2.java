package p371Re;

import android.os.IBinder;
import android.os.RemoteException;
import com.google.android.gms.internal.measurement.InterfaceC17223p0;
import ie.C19166u;
import ie.RunnableC19161p;
import ie.ServiceConnectionC19165t;

/* JADX INFO: renamed from: Re.l2 */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public final class RunnableC5311l2 implements Runnable {

    /* JADX INFO: renamed from: a */
    public final /* synthetic */ int f18206a = 0;

    /* JADX INFO: renamed from: b */
    public final /* synthetic */ Object f18207b;

    /* JADX INFO: renamed from: c */
    public final /* synthetic */ Object f18208c;

    public /* synthetic */ RunnableC5311l2(ServiceConnectionC19165t serviceConnectionC19165t, IBinder iBinder) {
        this.f18207b = serviceConnectionC19165t;
        this.f18208c = iBinder;
    }

    /* JADX WARN: Code duplicated, block: B:35:0x00a0  */
    /* JADX WARN: Code duplicated, block: B:41:0x00ad A[EXC_TOP_SPLITTER, SYNTHETIC] */
    @Override // java.lang.Runnable
    public final void run() {
        Long lValueOf;
        C5198R0 c5198r0;
        InterfaceC17223p0 interfaceC17223p0;
        switch (this.f18206a) {
            case 0:
                C5155I1 c5155i1 = (C5155I1) this.f18208c;
                C5122B3 c5122b3M7520l = c5155i1.m7520l();
                if (c5122b3M7520l.m7964d().m7991s().m8009i(C5387y1.a.ANALYTICS_STORAGE)) {
                    C5381x0 c5381x0M7964d = c5122b3M7520l.m7964d();
                    c5122b3M7520l.f18376a.f17800H.getClass();
                    if (!c5381x0M7964d.m7985m(System.currentTimeMillis()) && c5122b3M7520l.m7964d().f18423T.m7999a() != 0) {
                        lValueOf = Long.valueOf(c5122b3M7520l.m7964d().f18423T.m7999a());
                    }
                    c5198r0 = c5155i1.f18376a;
                    interfaceC17223p0 = (InterfaceC17223p0) this.f18207b;
                    if (lValueOf == null) {
                        C5331o4 c5331o4 = c5198r0.f17831x;
                        C5198R0.m7583g(c5331o4);
                        c5331o4.m7896G(interfaceC17223p0, lValueOf.longValue());
                        return;
                    } else {
                        try {
                            interfaceC17223p0.mo21572o(null);
                            return;
                        } catch (RemoteException e10) {
                            C5315m0 c5315m0 = c5198r0.f17828j;
                            C5198R0.m7584h(c5315m0);
                            c5315m0.f18224f.m7867a(e10, "getSessionId failed with exception");
                            return;
                        }
                    }
                }
                c5122b3M7520l.mo7589j().f18229l.m7868b("Analytics storage consent denied; will not get session id");
                lValueOf = null;
                c5198r0 = c5155i1.f18376a;
                interfaceC17223p0 = (InterfaceC17223p0) this.f18207b;
                if (lValueOf == null) {
                    interfaceC17223p0.mo21572o(null);
                    return;
                }
                C5331o4 c5331o5 = c5198r0.f17831x;
                C5198R0.m7583g(c5331o5);
                c5331o5.m7896G(interfaceC17223p0, lValueOf.longValue());
                return;
            default:
                ServiceConnectionC19165t serviceConnectionC19165t = (ServiceConnectionC19165t) this.f18207b;
                IBinder iBinder = (IBinder) this.f18208c;
                synchronized (serviceConnectionC19165t) {
                    if (iBinder == null) {
                        serviceConnectionC19165t.m25385a("Null service connection");
                    } else {
                        try {
                            serviceConnectionC19165t.f61393c = new C19166u(iBinder);
                            serviceConnectionC19165t.f61391a = 2;
                            serviceConnectionC19165t.f61396f.f61405b.execute(new RunnableC19161p(serviceConnectionC19165t, 0));
                        } catch (RemoteException e11) {
                            serviceConnectionC19165t.m25385a(e11.getMessage());
                        }
                    }
                }
                return;
        }
    }

    public RunnableC5311l2(C5155I1 c5155i1, InterfaceC17223p0 interfaceC17223p0) {
        this.f18207b = interfaceC17223p0;
        this.f18208c = c5155i1;
    }
}
