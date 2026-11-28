package Re;

import android.os.Bundle;
import android.os.Parcelable;
import android.os.RemoteException;
import java.util.ArrayList;
import java.util.Collections;
import java.util.List;
import java.util.Map;
import p283ne.C5538m;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public final /* synthetic */ class Y0 implements Runnable {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f17676a = 0;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public /* synthetic */ String f17677b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public /* synthetic */ Object f17678c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public /* synthetic */ Parcelable f17679d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public /* synthetic */ Object f17680e;

    public /* synthetic */ Y0() {
    }

    @Override // java.lang.Runnable
    public final void run() throws Throwable {
        W3 w10;
        R3 r10;
        switch (this.f17676a) {
            case 0:
                InterfaceC1887a0 interfaceC1887a0 = (InterfaceC1887a0) this.f17680e;
                V0 v9 = (V0) this.f17678c;
                v9.f17654f.i0();
                c4 c4Var = v9.f17654f;
                Integer num = null;
                boolean zR = c4Var.Y().r(null, I.f17325O0);
                String str = this.f17677b;
                if (zR) {
                    F9.k.f(c4Var);
                    C1956o c1956o = c4Var.f17760c;
                    c4.t(c1956o);
                    List<h4> listA = c1956o.A(str, (U3) this.f17679d, I.f17298B.a(null).intValue());
                    ArrayList arrayList = new ArrayList();
                    for (h4 h4Var : listA) {
                        boolean zS = c4Var.S(str, h4Var.f17860c);
                        long j10 = h4Var.f17858a;
                        if (zS) {
                            int i10 = h4Var.f17865h;
                            try {
                                if (i10 > 0) {
                                    int iIntValue = I.f17411z.a(num).intValue();
                                    long j11 = h4Var.f17864g;
                                    if (i10 <= iIntValue) {
                                        long jMin = Math.min(I.f17407x.a(num).longValue() * (1 << (i10 - 1)), I.f17409y.a(num).longValue());
                                        c4Var.b().getClass();
                                        if (System.currentTimeMillis() >= jMin + j11) {
                                        }
                                        num = null;
                                    }
                                    c4Var.j().f17987H.d("[sgtm] batch skipped waiting for next retry. appId, rowId, lastUploadMillis", str, Long.valueOf(j10), Long.valueOf(j11));
                                    num = null;
                                }
                                com.google.android.gms.internal.measurement.N1.a aVar = (com.google.android.gms.internal.measurement.N1.a) j4.y(com.google.android.gms.internal.measurement.N1.C(), r10.f17610b);
                                for (int i11 = 0; i11 < ((com.google.android.gms.internal.measurement.N1) aVar.f53885b).t(); i11++) {
                                    com.google.android.gms.internal.measurement.O1.a aVarP = ((com.google.android.gms.internal.measurement.N1) aVar.f53885b).v(i11).p();
                                    c4Var.b().getClass();
                                    long jCurrentTimeMillis = System.currentTimeMillis();
                                    aVarP.k();
                                    com.google.android.gms.internal.measurement.O1.R1((com.google.android.gms.internal.measurement.O1) aVarP.f53885b, jCurrentTimeMillis);
                                    aVar.k();
                                    com.google.android.gms.internal.measurement.N1.w((com.google.android.gms.internal.measurement.N1) aVar.f53885b, i11, (com.google.android.gms.internal.measurement.O1) aVarP.i());
                                }
                                r10.f17610b = ((com.google.android.gms.internal.measurement.N1) aVar.i()).j();
                                if (c4Var.j().q(2)) {
                                    j4 j4Var = c4Var.f17768g;
                                    c4.t(j4Var);
                                    r10.f17615g = j4Var.z((com.google.android.gms.internal.measurement.N1) aVar.i());
                                }
                                arrayList.add(r10);
                            } catch (com.google.android.gms.internal.measurement.B3 unused) {
                                c4Var.j().f17994j.a(str, "Failed to parse queued batch. appId");
                            }
                            Bundle bundle = new Bundle();
                            for (Map.Entry entry : h4Var.f17861d.entrySet()) {
                                bundle.putString((String) entry.getKey(), (String) entry.getValue());
                            }
                            r10 = new R3(h4Var.f17858a, h4Var.f17859b.j(), h4Var.f17860c, bundle, h4Var.f17862e.a(), h4Var.f17863f, "");
                            num = null;
                        } else {
                            c4Var.j().f17987H.d("[sgtm] batch skipped due to destination in backoff. appId, rowId, url", str, Long.valueOf(j10), h4Var.f17860c);
                        }
                    }
                    w10 = new W3(arrayList);
                } else {
                    w10 = new W3(Collections.EMPTY_LIST);
                }
                try {
                    interfaceC1887a0.r1(w10);
                    c4Var.j().f17987H.c("[sgtm] Sending queued upload batches to client. appId, count", str, Integer.valueOf(w10.f17669a.size()));
                } catch (RemoteException e10) {
                    c4Var.j().f17991f.c("[sgtm] Failed to return upload batches for app", str, e10);
                    return;
                }
                break;
            default:
                K2.K k10 = (K2.K) this.f17680e;
                o4 o4VarH0 = ((c4) k10.f9928a).h0();
                c4 c4Var2 = (c4) k10.f9928a;
                c4Var2.b().getClass();
                G gR = o4VarH0.r((String) this.f17678c, (Bundle) this.f17679d, "auto", System.currentTimeMillis(), false);
                C5538m.h(gR);
                c4Var2.r(gR, this.f17677b);
                break;
        }
    }

    public Y0(K2.K k10, String str, String str2, Bundle bundle) {
        this.f17677b = str;
        this.f17678c = str2;
        this.f17679d = bundle;
        this.f17680e = k10;
    }
}
