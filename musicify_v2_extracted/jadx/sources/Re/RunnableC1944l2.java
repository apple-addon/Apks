package Re;

import android.os.IBinder;
import android.os.RemoteException;
import com.google.android.gms.internal.measurement.InterfaceC4665p0;

/* JADX INFO: renamed from: Re.l2, reason: case insensitive filesystem */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public final class RunnableC1944l2 implements Runnable {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f17973a = 0;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ Object f17974b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ Object f17975c;

    public /* synthetic */ RunnableC1944l2(p186ie.t tVar, IBinder iBinder) {
        this.f17974b = tVar;
        this.f17975c = iBinder;
    }

    /* JADX WARN: Code duplicated, block: B:35:0x00a0  */
    /* JADX WARN: Code duplicated, block: B:41:0x00ad A[EXC_TOP_SPLITTER, SYNTHETIC] */
    @Override // java.lang.Runnable
    public final void run() {
        Long lValueOf;
        R0 r10;
        InterfaceC4665p0 interfaceC4665p0;
        switch (this.f17973a) {
            case 0:
                I1 i10 = (I1) this.f17975c;
                B3 b3L = i10.l();
                if (b3L.d().s().i(C2007y1.a.ANALYTICS_STORAGE)) {
                    C2001x0 c2001x0D = b3L.d();
                    b3L.f18141a.f17572H.getClass();
                    if (!c2001x0D.m(System.currentTimeMillis()) && b3L.d().f18188T.a() != 0) {
                        lValueOf = Long.valueOf(b3L.d().f18188T.a());
                    }
                    r10 = i10.f18141a;
                    interfaceC4665p0 = (InterfaceC4665p0) this.f17974b;
                    if (lValueOf == null) {
                        o4 o4Var = r10.f17602x;
                        R0.g(o4Var);
                        o4Var.G(interfaceC4665p0, lValueOf.longValue());
                        return;
                    } else {
                        try {
                            interfaceC4665p0.o(null);
                            return;
                        } catch (RemoteException e10) {
                            C1947m0 c1947m0 = r10.f17600j;
                            R0.h(c1947m0);
                            c1947m0.f17991f.a(e10, "getSessionId failed with exception");
                            return;
                        }
                    }
                }
                b3L.j().l.b("Analytics storage consent denied; will not get session id");
                lValueOf = null;
                r10 = i10.f18141a;
                interfaceC4665p0 = (InterfaceC4665p0) this.f17974b;
                if (lValueOf == null) {
                    interfaceC4665p0.o(null);
                    return;
                }
                o4 o4Var2 = r10.f17602x;
                R0.g(o4Var2);
                o4Var2.G(interfaceC4665p0, lValueOf.longValue());
                return;
            default:
                p186ie.t tVar = (p186ie.t) this.f17974b;
                IBinder iBinder = (IBinder) this.f17975c;
                synchronized (tVar) {
                    if (iBinder == null) {
                        tVar.a("Null service connection");
                    } else {
                        try {
                            tVar.f59825c = new p186ie.u(iBinder);
                            tVar.f59823a = 2;
                            tVar.f59828f.f59837b.execute(new p186ie.p(tVar, 0));
                        } catch (RemoteException e11) {
                            tVar.a(e11.getMessage());
                        }
                    }
                }
                return;
        }
    }

    public RunnableC1944l2(I1 i10, InterfaceC4665p0 interfaceC4665p0) {
        this.f17974b = interfaceC4665p0;
        this.f17975c = i10;
    }
}
