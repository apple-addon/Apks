package p371Re;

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
import je.C19519i;
import je.C19520j;
import ne.C20856m;
import p299O5.RunnableC4394a;
import se.C23194h;

/* JADX INFO: renamed from: Re.V0 */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public final class BinderC5218V0 extends AbstractBinderC5207T {

    /* JADX INFO: renamed from: f */
    public final C5259c4 f17883f;

    /* JADX INFO: renamed from: g */
    public Boolean f17884g;

    /* JADX INFO: renamed from: h */
    public String f17885h;

    public BinderC5218V0(C5259c4 c5259c4) {
        super("com.google.android.gms.measurement.internal.IMeasurementService");
        C20856m.m27427h(c5259c4);
        this.f17883f = c5259c4;
        this.f17885h = null;
    }

    /* JADX INFO: renamed from: A */
    public final void m7632A(Runnable runnable) {
        C5259c4 c5259c4 = this.f17883f;
        if (c5259c4.mo7590k().m7528t()) {
            runnable.run();
        } else {
            c5259c4.mo7590k().m7527s(runnable);
        }
    }

    @Override // p371Re.InterfaceC5212U
    /* JADX INFO: renamed from: B0 */
    public final void mo7607B0(long j10, String str, String str2, String str3) {
        m7634N3(new RunnableC5268e1(this, str2, str3, str, j10));
    }

    @Override // p371Re.InterfaceC5212U
    /* JADX INFO: renamed from: C */
    public final List<C5187O3> mo7608C(C5307k4 c5307k4, Bundle bundle) {
        m7633M3(c5307k4);
        String str = c5307k4.f18174a;
        C20856m.m27427h(str);
        C5259c4 c5259c4 = this.f17883f;
        if (!c5259c4.m7683Y().m7745r(null, C5153I.f17592h1)) {
            try {
                return (List) c5259c4.mo7590k().m7521m(new CallableC5370v1(this, c5307k4, bundle)).get();
            } catch (InterruptedException | ExecutionException e10) {
                C5315m0 c5315m0Mo7589j = c5259c4.mo7589j();
                c5315m0Mo7589j.f18224f.m7869c("Failed to get trigger URIs. appId", C5315m0.m7789m(str), e10);
                return Collections.EMPTY_LIST;
            }
        }
        try {
            return (List) c5259c4.mo7590k().m7525q(new CallableC5352s1(this, c5307k4, bundle)).get(10000L, TimeUnit.MILLISECONDS);
        } catch (InterruptedException | ExecutionException | TimeoutException e11) {
            C5315m0 c5315m0Mo7589j2 = c5259c4.mo7589j();
            c5315m0Mo7589j2.f18224f.m7869c("Failed to get trigger URIs. appId", C5315m0.m7789m(str), e11);
            return Collections.EMPTY_LIST;
        }
    }

    @Override // p371Re.InterfaceC5212U
    /* JADX INFO: renamed from: C2 */
    public final void mo7610C2(C5143G c5143g, C5307k4 c5307k4) {
        C20856m.m27427h(c5143g);
        m7633M3(c5307k4);
        m7634N3(new RunnableC5328o1(this, c5143g, c5307k4));
    }

    @Override // p371Re.InterfaceC5212U
    /* JADX INFO: renamed from: E0 */
    public final List<C5290i> mo7611E0(String str, String str2, String str3) {
        m7636j1(str, true);
        C5259c4 c5259c4 = this.f17883f;
        try {
            return (List) c5259c4.mo7590k().m7521m(new CallableC5304k1(this, str, str2, str3)).get();
        } catch (InterruptedException | ExecutionException e10) {
            c5259c4.mo7589j().f18224f.m7867a(e10, "Failed to get conditional user properties as");
            return Collections.EMPTY_LIST;
        }
    }

    @Override // p371Re.InterfaceC5212U
    /* JADX INFO: renamed from: E3 */
    public final List<C5295i4> mo7612E3(String str, String str2, boolean z10, C5307k4 c5307k4) {
        m7633M3(c5307k4);
        String str3 = c5307k4.f18174a;
        C20856m.m27427h(str3);
        C5259c4 c5259c4 = this.f17883f;
        try {
            List<C5313l4> list = (List) c5259c4.mo7590k().m7521m(new CallableC5298j1(this, str3, str, str2)).get();
            ArrayList arrayList = new ArrayList(list.size());
            for (C5313l4 c5313l4 : list) {
                if (z10 || !C5331o4.m7883m0(c5313l4.f18216c)) {
                    arrayList.add(new C5295i4(c5313l4));
                }
            }
            return arrayList;
        } catch (InterruptedException | ExecutionException e10) {
            C5315m0 c5315m0Mo7589j = c5259c4.mo7589j();
            c5315m0Mo7589j.f18224f.m7869c("Failed to query user properties. appId", C5315m0.m7789m(str3), e10);
            return Collections.EMPTY_LIST;
        }
    }

    @Override // p371Re.InterfaceC5212U
    /* JADX INFO: renamed from: G3 */
    public final void mo7613G3(C5307k4 c5307k4, C5216U3 c5216u3, InterfaceC5243a0 interfaceC5243a0) {
        C5259c4 c5259c4 = this.f17883f;
        if (!c5259c4.m7683Y().m7745r(null, C5153I.f17546O0)) {
            try {
                interfaceC5243a0.mo7638r1(new C5226W3(Collections.EMPTY_LIST));
                c5259c4.mo7589j().f18220H.m7868b("[sgtm] Client upload is not enabled on the service side.");
                return;
            } catch (RemoteException e10) {
                c5259c4.mo7589j().f18227j.m7867a(e10, "[sgtm] UploadBatchesCallback failed.");
                return;
            }
        }
        m7633M3(c5307k4);
        String str = c5307k4.f18174a;
        C20856m.m27427h(str);
        C5184O0 c5184o0Mo7590k = c5259c4.mo7590k();
        RunnableC5233Y0 runnableC5233Y0 = new RunnableC5233Y0();
        runnableC5233Y0.f17907c = this;
        runnableC5233Y0.f17906b = str;
        runnableC5233Y0.f17908d = c5216u3;
        runnableC5233Y0.f17909e = interfaceC5243a0;
        c5184o0Mo7590k.m7526r(runnableC5233Y0);
    }

    @Override // p371Re.InterfaceC5212U
    /* JADX INFO: renamed from: J */
    public final void mo7614J(C5307k4 c5307k4, C5278g c5278g) {
        if (this.f17883f.m7683Y().m7745r(null, C5153I.f17546O0)) {
            m7633M3(c5307k4);
            RunnableC5213U0 runnableC5213U0 = new RunnableC5213U0();
            runnableC5213U0.f17875a = this;
            runnableC5213U0.f17876b = c5307k4;
            runnableC5213U0.f17877c = c5278g;
            m7634N3(runnableC5213U0);
        }
    }

    @Override // p371Re.InterfaceC5212U
    /* JADX INFO: renamed from: J3 */
    public final List<C5290i> mo7615J3(String str, String str2, C5307k4 c5307k4) {
        m7633M3(c5307k4);
        String str3 = c5307k4.f18174a;
        C20856m.m27427h(str3);
        C5259c4 c5259c4 = this.f17883f;
        try {
            return (List) c5259c4.mo7590k().m7521m(new CallableC5310l1(this, str3, str, str2)).get();
        } catch (InterruptedException | ExecutionException e10) {
            c5259c4.mo7589j().f18224f.m7867a(e10, "Failed to get conditional user properties");
            return Collections.EMPTY_LIST;
        }
    }

    @Override // p371Re.InterfaceC5212U
    /* JADX INFO: renamed from: K2 */
    public final void mo7616K2(C5307k4 c5307k4) {
        C20856m.m27424e(c5307k4.f18174a);
        C20856m.m27427h(c5307k4.f18170W);
        RunnableC4394a runnableC4394a = new RunnableC4394a();
        runnableC4394a.f14938b = this;
        runnableC4394a.f14939c = c5307k4;
        m7632A(runnableC4394a);
    }

    @Override // p371Re.InterfaceC5212U
    /* JADX INFO: renamed from: K3 */
    public final void mo7617K3(C5307k4 c5307k4) {
        C20856m.m27424e(c5307k4.f18174a);
        m7636j1(c5307k4.f18174a, false);
        m7634N3(new RunnableC5316m1(this, c5307k4));
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // p371Re.InterfaceC5212U
    /* JADX INFO: renamed from: L0 */
    public final C5314m mo7618L0(C5307k4 c5307k4) {
        m7633M3(c5307k4);
        String str = c5307k4.f18174a;
        C20856m.m27424e(str);
        C5259c4 c5259c4 = this.f17883f;
        try {
            return (C5314m) c5259c4.mo7590k().m7525q(new CallableC5334p1(this, c5307k4)).get(10000L, TimeUnit.MILLISECONDS);
        } catch (InterruptedException | ExecutionException | TimeoutException e10) {
            C5315m0 c5315m0Mo7589j = c5259c4.mo7589j();
            c5315m0Mo7589j.f18224f.m7869c("Failed to get consent. appId", C5315m0.m7789m(str), e10);
            return new C5314m(null);
        }
    }

    @Override // p371Re.InterfaceC5212U
    /* JADX INFO: renamed from: M0 */
    public final void mo7619M0(C5295i4 c5295i4, C5307k4 c5307k4) {
        C20856m.m27427h(c5295i4);
        m7633M3(c5307k4);
        m7634N3(new RunnableC5358t1(this, c5295i4, c5307k4));
    }

    /* JADX INFO: renamed from: M3 */
    public final void m7633M3(C5307k4 c5307k4) {
        C20856m.m27427h(c5307k4);
        String str = c5307k4.f18174a;
        C20856m.m27424e(str);
        m7636j1(str, false);
        this.f17883f.m7694h0().m7907U(c5307k4.f18176b, c5307k4.f18165M);
    }

    /* JADX INFO: renamed from: N3 */
    public final void m7634N3(Runnable runnable) {
        C5259c4 c5259c4 = this.f17883f;
        if (c5259c4.mo7590k().m7528t()) {
            runnable.run();
        } else {
            c5259c4.mo7590k().m7526r(runnable);
        }
    }

    /* JADX INFO: renamed from: O3 */
    public final void m7635O3(C5143G c5143g, C5307k4 c5307k4) {
        C5259c4 c5259c4 = this.f17883f;
        c5259c4.m7696i0();
        c5259c4.m7704q(c5143g, c5307k4);
    }

    @Override // p371Re.InterfaceC5212U
    /* JADX INFO: renamed from: Q */
    public final void mo7620Q(C5307k4 c5307k4) {
        m7633M3(c5307k4);
        m7634N3(new RunnableC5250b1(this, c5307k4));
    }

    @Override // p371Re.InterfaceC5212U
    /* JADX INFO: renamed from: V2 */
    public final void mo7621V2(C5307k4 c5307k4) {
        m7633M3(c5307k4);
        m7634N3(new RunnableC5238Z0(this, c5307k4));
    }

    @Override // p371Re.InterfaceC5212U
    /* JADX INFO: renamed from: b0 */
    public final List<C5295i4> mo7622b0(String str, String str2, String str3, boolean z10) {
        m7636j1(str, true);
        C5259c4 c5259c4 = this.f17883f;
        try {
            List<C5313l4> list = (List) c5259c4.mo7590k().m7521m(new CallableC5292i1(this, str, str2, str3)).get();
            ArrayList arrayList = new ArrayList(list.size());
            for (C5313l4 c5313l4 : list) {
                if (z10 || !C5331o4.m7883m0(c5313l4.f18216c)) {
                    arrayList.add(new C5295i4(c5313l4));
                }
            }
            return arrayList;
        } catch (InterruptedException | ExecutionException e10) {
            C5315m0 c5315m0Mo7589j = c5259c4.mo7589j();
            c5315m0Mo7589j.f18224f.m7869c("Failed to get user properties as. appId", C5315m0.m7789m(str), e10);
            return Collections.EMPTY_LIST;
        }
    }

    /* JADX INFO: renamed from: j1 */
    public final void m7636j1(String str, boolean z10) {
        boolean zIsEmpty = TextUtils.isEmpty(str);
        C5259c4 c5259c4 = this.f17883f;
        if (zIsEmpty) {
            c5259c4.mo7589j().f18224f.m7868b("Measurement Service called without app package");
            throw new SecurityException("Measurement Service called without app package");
        }
        if (z10) {
            try {
                if (this.f17884g == null) {
                    this.f17884g = Boolean.valueOf("com.google.android.gms".equals(this.f17885h) || C23194h.m29491a(c5259c4.f18009x.f17811a, Binder.getCallingUid()) || C19520j.m25893a(c5259c4.f18009x.f17811a).m25896b(Binder.getCallingUid()));
                }
                if (this.f17884g.booleanValue()) {
                    return;
                }
            } catch (SecurityException e10) {
                c5259c4.mo7589j().f18224f.m7867a(C5315m0.m7789m(str), "Measurement Service called with invalid calling package. appId");
                throw e10;
            }
        }
        if (this.f17885h == null) {
            Context context = c5259c4.f18009x.f17811a;
            int callingUid = Binder.getCallingUid();
            AtomicBoolean atomicBoolean = C19519i.f62746a;
            if (C23194h.m29492b(callingUid, context, str)) {
                this.f17885h = str;
            }
        }
        if (str.equals(this.f17885h)) {
            return;
        }
        throw new SecurityException("Unknown calling package name '" + str + "'.");
    }

    @Override // p371Re.InterfaceC5212U
    /* JADX INFO: renamed from: k3 */
    public final void mo7623k3(C5307k4 c5307k4) {
        C20856m.m27424e(c5307k4.f18174a);
        C20856m.m27427h(c5307k4.f18170W);
        RunnableC5228X0 runnableC5228X0 = new RunnableC5228X0();
        runnableC5228X0.f17899a = this;
        runnableC5228X0.f17900b = c5307k4;
        m7632A(runnableC5228X0);
    }

    @Override // p371Re.InterfaceC5212U
    /* JADX INFO: renamed from: l0 */
    public final void mo7624l0(C5307k4 c5307k4) {
        m7633M3(c5307k4);
        m7634N3(new RunnableC5274f1(this, c5307k4));
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // p371Re.InterfaceC5212U
    /* JADX INFO: renamed from: m3 */
    public final byte[] mo7625m3(C5143G c5143g, String str) {
        C20856m.m27424e(str);
        C20856m.m27427h(c5143g);
        m7636j1(str, true);
        C5259c4 c5259c4 = this.f17883f;
        C5315m0 c5315m0Mo7589j = c5259c4.mo7589j();
        C5198R0 c5198r0 = c5259c4.f18009x;
        C5273f0 c5273f0 = c5198r0.f17832y;
        String str2 = c5143g.f17479a;
        c5315m0Mo7589j.f18231y.m7867a(c5273f0.m7732c(str2), "Log and bundle. event");
        c5259c4.mo7586b().getClass();
        long jNanoTime = System.nanoTime() / 1000000;
        try {
            byte[] bArr = (byte[]) c5259c4.mo7590k().m7525q(new CallableC5340q1(this, c5143g, str)).get();
            if (bArr == null) {
                c5259c4.mo7589j().f18224f.m7867a(C5315m0.m7789m(str), "Log and bundle returned null. appId");
                bArr = new byte[0];
            }
            c5259c4.mo7586b().getClass();
            c5259c4.mo7589j().f18231y.m7870d("Log and bundle processed. event, size, time_ms", c5198r0.f17832y.m7732c(str2), Integer.valueOf(bArr.length), Long.valueOf((System.nanoTime() / 1000000) - jNanoTime));
            return bArr;
        } catch (InterruptedException | ExecutionException e10) {
            C5315m0 c5315m0Mo7589j2 = c5259c4.mo7589j();
            c5315m0Mo7589j2.f18224f.m7870d("Failed to log and bundle. appId, event, error", C5315m0.m7789m(str), c5198r0.f17832y.m7732c(str2), e10);
            return null;
        }
    }

    @Override // p371Re.InterfaceC5212U
    /* JADX INFO: renamed from: o2 */
    public final void mo7626o2(C5290i c5290i, C5307k4 c5307k4) {
        C20856m.m27427h(c5290i);
        C20856m.m27427h(c5290i.f18099c);
        m7633M3(c5307k4);
        C5290i c5290i2 = new C5290i(c5290i);
        c5290i2.f18097a = c5307k4.f18174a;
        m7634N3(new RunnableC5286h1(this, c5290i2, c5307k4));
    }

    @Override // p371Re.InterfaceC5212U
    /* JADX INFO: renamed from: r3 */
    public final void mo7627r3(C5307k4 c5307k4) {
        C20856m.m27424e(c5307k4.f18174a);
        C20856m.m27427h(c5307k4.f18170W);
        m7632A(new RunnableC5322n1(this, c5307k4));
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // p371Re.InterfaceC5212U
    /* JADX INFO: renamed from: x0 */
    public final String mo7628x0(C5307k4 c5307k4) {
        m7633M3(c5307k4);
        C5259c4 c5259c4 = this.f17883f;
        try {
            return (String) c5259c4.mo7590k().m7521m(new CallableC5277f4(c5259c4, c5307k4)).get(30000L, TimeUnit.MILLISECONDS);
        } catch (InterruptedException | ExecutionException | TimeoutException e10) {
            C5315m0 c5315m0Mo7589j = c5259c4.mo7589j();
            c5315m0Mo7589j.f18224f.m7869c("Failed to get app instance id. appId", C5315m0.m7789m(c5307k4.f18174a), e10);
            return null;
        }
    }

    @Override // p371Re.InterfaceC5212U
    /* JADX INFO: renamed from: y1 */
    public final void mo7629y1(C5307k4 c5307k4, Bundle bundle, InterfaceC5217V interfaceC5217V) {
        m7633M3(c5307k4);
        String str = c5307k4.f18174a;
        C20856m.m27427h(str);
        C5184O0 c5184o0Mo7590k = this.f17883f.mo7590k();
        RunnableC5223W0 runnableC5223W0 = new RunnableC5223W0();
        runnableC5223W0.f17888a = this;
        runnableC5223W0.f17889b = c5307k4;
        runnableC5223W0.f17890c = bundle;
        runnableC5223W0.f17891d = interfaceC5217V;
        runnableC5223W0.f17892e = str;
        c5184o0Mo7590k.m7526r(runnableC5223W0);
    }

    @Override // p371Re.InterfaceC5212U
    /* JADX INFO: renamed from: C */
    public final void mo7609C(C5307k4 c5307k4, Bundle bundle) {
        m7633M3(c5307k4);
        String str = c5307k4.f18174a;
        C20856m.m27427h(str);
        RunnableC5244a1 runnableC5244a1 = new RunnableC5244a1();
        runnableC5244a1.f17924a = this;
        runnableC5244a1.f17925b = bundle;
        runnableC5244a1.f17926c = str;
        runnableC5244a1.f17927d = c5307k4;
        m7634N3(runnableC5244a1);
    }
}
