package Re;

import android.content.Context;
import android.os.Binder;
import android.os.Bundle;
import android.os.RemoteException;
import android.text.TextUtils;
import java.util.ArrayList;
import java.util.Collections;
import java.util.List;
import java.util.concurrent.ExecutionException;
import java.util.concurrent.TimeUnit;
import java.util.concurrent.TimeoutException;
import java.util.concurrent.atomic.AtomicBoolean;
import p283ne.C5538m;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public final class V0 extends T {

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final c4 f17654f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public Boolean f17655g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public String f17656h;

    public V0(c4 c4Var) {
        super("com.google.android.gms.measurement.internal.IMeasurementService");
        C5538m.h(c4Var);
        this.f17654f = c4Var;
        this.f17656h = null;
    }

    public final void A(Runnable runnable) {
        c4 c4Var = this.f17654f;
        if (c4Var.k().t()) {
            runnable.run();
        } else {
            c4Var.k().s(runnable);
        }
    }

    @Override // Re.U
    public final void B0(long j10, String str, String str2, String str3) {
        N3(new RunnableC1908e1(this, str2, str3, str, j10));
    }

    @Override // Re.U
    public final List<O3> C(k4 k4Var, Bundle bundle) {
        M3(k4Var);
        String str = k4Var.f17942a;
        C5538m.h(str);
        c4 c4Var = this.f17654f;
        if (!c4Var.Y().r(null, I.f17371h1)) {
            try {
                return (List) c4Var.k().m(new CallableC1992v1(this, k4Var, bundle)).get();
            } catch (InterruptedException | ExecutionException e10) {
                C1947m0 c1947m0J = c4Var.j();
                c1947m0J.f17991f.c("Failed to get trigger URIs. appId", C1947m0.m(str), e10);
                return Collections.EMPTY_LIST;
            }
        }
        try {
            return (List) c4Var.k().q(new CallableC1977s1(this, k4Var, bundle)).get(10000L, TimeUnit.MILLISECONDS);
        } catch (InterruptedException | ExecutionException | TimeoutException e11) {
            C1947m0 c1947m0J2 = c4Var.j();
            c1947m0J2.f17991f.c("Failed to get trigger URIs. appId", C1947m0.m(str), e11);
            return Collections.EMPTY_LIST;
        }
    }

    @Override // Re.U
    public final void C2(G g10, k4 k4Var) {
        C5538m.h(g10);
        M3(k4Var);
        N3(new RunnableC1958o1(this, g10, k4Var));
    }

    @Override // Re.U
    public final List<C1926i> E0(String str, String str2, String str3) {
        j1(str, true);
        c4 c4Var = this.f17654f;
        try {
            return (List) c4Var.k().m(new CallableC1938k1(this, str, str2, str3)).get();
        } catch (InterruptedException | ExecutionException e10) {
            c4Var.j().f17991f.a(e10, "Failed to get conditional user properties as");
            return Collections.EMPTY_LIST;
        }
    }

    @Override // Re.U
    public final List<i4> E3(String str, String str2, boolean z10, k4 k4Var) {
        M3(k4Var);
        String str3 = k4Var.f17942a;
        C5538m.h(str3);
        c4 c4Var = this.f17654f;
        try {
            List<l4> list = (List) c4Var.k().m(new CallableC1933j1(this, str3, str, str2)).get();
            ArrayList arrayList = new ArrayList(list.size());
            for (l4 l4Var : list) {
                if (z10 || !o4.m0(l4Var.f17983c)) {
                    arrayList.add(new i4(l4Var));
                }
            }
            return arrayList;
        } catch (InterruptedException | ExecutionException e10) {
            C1947m0 c1947m0J = c4Var.j();
            c1947m0J.f17991f.c("Failed to query user properties. appId", C1947m0.m(str3), e10);
            return Collections.EMPTY_LIST;
        }
    }

    @Override // Re.U
    public final void G3(k4 k4Var, U3 u9, InterfaceC1887a0 interfaceC1887a0) {
        c4 c4Var = this.f17654f;
        if (!c4Var.Y().r(null, I.f17325O0)) {
            try {
                interfaceC1887a0.r1(new W3(Collections.EMPTY_LIST));
                c4Var.j().f17987H.b("[sgtm] Client upload is not enabled on the service side.");
                return;
            } catch (RemoteException e10) {
                c4Var.j().f17994j.a(e10, "[sgtm] UploadBatchesCallback failed.");
                return;
            }
        }
        M3(k4Var);
        String str = k4Var.f17942a;
        C5538m.h(str);
        O0 o0K = c4Var.k();
        Y0 y10 = new Y0();
        y10.f17678c = this;
        y10.f17677b = str;
        y10.f17679d = u9;
        y10.f17680e = interfaceC1887a0;
        o0K.r(y10);
    }

    @Override // Re.U
    public final void J(k4 k4Var, C1916g c1916g) {
        if (this.f17654f.Y().r(null, I.f17325O0)) {
            M3(k4Var);
            U0 u9 = new U0();
            u9.f17646a = this;
            u9.f17647b = k4Var;
            u9.f17648c = c1916g;
            N3(u9);
        }
    }

    @Override // Re.U
    public final List<C1926i> J3(String str, String str2, k4 k4Var) {
        M3(k4Var);
        String str3 = k4Var.f17942a;
        C5538m.h(str3);
        c4 c4Var = this.f17654f;
        try {
            return (List) c4Var.k().m(new CallableC1943l1(this, str3, str, str2)).get();
        } catch (InterruptedException | ExecutionException e10) {
            c4Var.j().f17991f.a(e10, "Failed to get conditional user properties");
            return Collections.EMPTY_LIST;
        }
    }

    @Override // Re.U
    public final void K2(k4 k4Var) {
        C5538m.e(k4Var.f17942a);
        C5538m.h(k4Var.f17938W);
        O5.a aVar = new O5.a();
        aVar.f14750b = this;
        aVar.f14751c = k4Var;
        A(aVar);
    }

    @Override // Re.U
    public final void K3(k4 k4Var) {
        C5538m.e(k4Var.f17942a);
        j1(k4Var.f17942a, false);
        N3(new RunnableC1948m1(this, k4Var));
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // Re.U
    public final C1946m L0(k4 k4Var) {
        M3(k4Var);
        String str = k4Var.f17942a;
        C5538m.e(str);
        c4 c4Var = this.f17654f;
        try {
            return (C1946m) c4Var.k().q(new CallableC1963p1(this, k4Var)).get(10000L, TimeUnit.MILLISECONDS);
        } catch (InterruptedException | ExecutionException | TimeoutException e10) {
            C1947m0 c1947m0J = c4Var.j();
            c1947m0J.f17991f.c("Failed to get consent. appId", C1947m0.m(str), e10);
            return new C1946m(null);
        }
    }

    @Override // Re.U
    public final void M0(i4 i4Var, k4 k4Var) {
        C5538m.h(i4Var);
        M3(k4Var);
        N3(new RunnableC1982t1(this, i4Var, k4Var));
    }

    public final void M3(k4 k4Var) {
        C5538m.h(k4Var);
        String str = k4Var.f17942a;
        C5538m.e(str);
        j1(str, false);
        this.f17654f.h0().U(k4Var.f17944b, k4Var.f17933M);
    }

    public final void N3(Runnable runnable) {
        c4 c4Var = this.f17654f;
        if (c4Var.k().t()) {
            runnable.run();
        } else {
            c4Var.k().r(runnable);
        }
    }

    public final void O3(G g10, k4 k4Var) {
        c4 c4Var = this.f17654f;
        c4Var.i0();
        c4Var.q(g10, k4Var);
    }

    @Override // Re.U
    public final void Q(k4 k4Var) {
        M3(k4Var);
        N3(new RunnableC1893b1(this, k4Var));
    }

    @Override // Re.U
    public final void V2(k4 k4Var) {
        M3(k4Var);
        N3(new Z0(this, k4Var));
    }

    @Override // Re.U
    public final List<i4> b0(String str, String str2, String str3, boolean z10) {
        j1(str, true);
        c4 c4Var = this.f17654f;
        try {
            List<l4> list = (List) c4Var.k().m(new CallableC1928i1(this, str, str2, str3)).get();
            ArrayList arrayList = new ArrayList(list.size());
            for (l4 l4Var : list) {
                if (z10 || !o4.m0(l4Var.f17983c)) {
                    arrayList.add(new i4(l4Var));
                }
            }
            return arrayList;
        } catch (InterruptedException | ExecutionException e10) {
            C1947m0 c1947m0J = c4Var.j();
            c1947m0J.f17991f.c("Failed to get user properties as. appId", C1947m0.m(str), e10);
            return Collections.EMPTY_LIST;
        }
    }

    public final void j1(String str, boolean z10) {
        boolean zIsEmpty = TextUtils.isEmpty(str);
        c4 c4Var = this.f17654f;
        if (zIsEmpty) {
            c4Var.j().f17991f.b("Measurement Service called without app package");
            throw new SecurityException("Measurement Service called without app package");
        }
        if (z10) {
            try {
                if (this.f17655g == null) {
                    this.f17655g = Boolean.valueOf("com.google.android.gms".equals(this.f17656h) || p384se.h.a(c4Var.f17778x.f17583a, Binder.getCallingUid()) || p206je.j.a(c4Var.f17778x.f17583a).b(Binder.getCallingUid()));
                }
                if (this.f17655g.booleanValue()) {
                    return;
                }
            } catch (SecurityException e10) {
                c4Var.j().f17991f.a(C1947m0.m(str), "Measurement Service called with invalid calling package. appId");
                throw e10;
            }
        }
        if (this.f17656h == null) {
            Context context = c4Var.f17778x.f17583a;
            int callingUid = Binder.getCallingUid();
            AtomicBoolean atomicBoolean = p206je.i.f61157a;
            if (p384se.h.b(callingUid, context, str)) {
                this.f17656h = str;
            }
        }
        if (str.equals(this.f17656h)) {
            return;
        }
        throw new SecurityException("Unknown calling package name '" + str + "'.");
    }

    @Override // Re.U
    public final void k3(k4 k4Var) {
        C5538m.e(k4Var.f17942a);
        C5538m.h(k4Var.f17938W);
        X0 x10 = new X0();
        x10.f17670a = this;
        x10.f17671b = k4Var;
        A(x10);
    }

    @Override // Re.U
    public final void l0(k4 k4Var) {
        M3(k4Var);
        N3(new RunnableC1913f1(this, k4Var));
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // Re.U
    public final byte[] m3(G g10, String str) {
        C5538m.e(str);
        C5538m.h(g10);
        j1(str, true);
        c4 c4Var = this.f17654f;
        C1947m0 c1947m0J = c4Var.j();
        R0 r10 = c4Var.f17778x;
        C1912f0 c1912f0 = r10.f17603y;
        String str2 = g10.f17259a;
        c1947m0J.f17997y.a(c1912f0.c(str2), "Log and bundle. event");
        c4Var.b().getClass();
        long jNanoTime = System.nanoTime() / 1000000;
        try {
            byte[] bArr = (byte[]) c4Var.k().q(new CallableC1968q1(this, g10, str)).get();
            if (bArr == null) {
                c4Var.j().f17991f.a(C1947m0.m(str), "Log and bundle returned null. appId");
                bArr = new byte[0];
            }
            c4Var.b().getClass();
            c4Var.j().f17997y.d("Log and bundle processed. event, size, time_ms", r10.f17603y.c(str2), Integer.valueOf(bArr.length), Long.valueOf((System.nanoTime() / 1000000) - jNanoTime));
            return bArr;
        } catch (InterruptedException | ExecutionException e10) {
            C1947m0 c1947m0J2 = c4Var.j();
            c1947m0J2.f17991f.d("Failed to log and bundle. appId, event, error", C1947m0.m(str), r10.f17603y.c(str2), e10);
            return null;
        }
    }

    @Override // Re.U
    public final void o2(C1926i c1926i, k4 k4Var) {
        C5538m.h(c1926i);
        C5538m.h(c1926i.f17868c);
        M3(k4Var);
        C1926i c1926i2 = new C1926i(c1926i);
        c1926i2.f17866a = k4Var.f17942a;
        N3(new RunnableC1923h1(this, c1926i2, k4Var));
    }

    @Override // Re.U
    public final void r3(k4 k4Var) {
        C5538m.e(k4Var.f17942a);
        C5538m.h(k4Var.f17938W);
        A(new RunnableC1953n1(this, k4Var));
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // Re.U
    public final String x0(k4 k4Var) {
        M3(k4Var);
        c4 c4Var = this.f17654f;
        try {
            return (String) c4Var.k().m(new f4(c4Var, k4Var)).get(30000L, TimeUnit.MILLISECONDS);
        } catch (InterruptedException | ExecutionException | TimeoutException e10) {
            C1947m0 c1947m0J = c4Var.j();
            c1947m0J.f17991f.c("Failed to get app instance id. appId", C1947m0.m(k4Var.f17942a), e10);
            return null;
        }
    }

    @Override // Re.U
    public final void y1(k4 k4Var, Bundle bundle, V v9) {
        M3(k4Var);
        String str = k4Var.f17942a;
        C5538m.h(str);
        O0 o0K = this.f17654f.k();
        W0 w10 = new W0();
        w10.f17659a = this;
        w10.f17660b = k4Var;
        w10.f17661c = bundle;
        w10.f17662d = v9;
        w10.f17663e = str;
        o0K.r(w10);
    }

    @Override // Re.U
    /* JADX INFO: renamed from: C */
    public final void mo6C(k4 k4Var, Bundle bundle) {
        M3(k4Var);
        String str = k4Var.f17942a;
        C5538m.h(str);
        RunnableC1888a1 runnableC1888a1 = new RunnableC1888a1();
        runnableC1888a1.f17695a = this;
        runnableC1888a1.f17696b = bundle;
        runnableC1888a1.f17697c = str;
        runnableC1888a1.f17698d = k4Var;
        N3(runnableC1888a1);
    }
}
