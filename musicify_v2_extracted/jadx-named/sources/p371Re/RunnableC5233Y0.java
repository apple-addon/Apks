package p371Re;

import android.os.Bundle;
import android.os.Parcelable;
import android.os.RemoteException;
import com.google.android.gms.internal.measurement.C16941B3;
import com.google.android.gms.internal.measurement.C17023N1;
import com.google.android.gms.internal.measurement.C17030O1;
import java.util.ArrayList;
import java.util.Collections;
import java.util.List;
import java.util.Map;
import ne.C20856m;
import p118F9.C1365k;
import p215K2.C3094K;

/* JADX INFO: renamed from: Re.Y0 */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public final /* synthetic */ class RunnableC5233Y0 implements Runnable {

    /* JADX INFO: renamed from: a */
    public final /* synthetic */ int f17905a = 0;

    /* JADX INFO: renamed from: b */
    public /* synthetic */ String f17906b;

    /* JADX INFO: renamed from: c */
    public /* synthetic */ Object f17907c;

    /* JADX INFO: renamed from: d */
    public /* synthetic */ Parcelable f17908d;

    /* JADX INFO: renamed from: e */
    public /* synthetic */ Object f17909e;

    public /* synthetic */ RunnableC5233Y0() {
    }

    @Override // java.lang.Runnable
    public final void run() throws Throwable {
        C5226W3 c5226w3;
        C5201R3 c5201r3;
        switch (this.f17905a) {
            case 0:
                InterfaceC5243a0 interfaceC5243a0 = (InterfaceC5243a0) this.f17909e;
                BinderC5218V0 binderC5218V0 = (BinderC5218V0) this.f17907c;
                binderC5218V0.f17883f.m7696i0();
                C5259c4 c5259c4 = binderC5218V0.f17883f;
                Integer num = null;
                boolean zM7745r = c5259c4.m7683Y().m7745r(null, C5153I.f17546O0);
                String str = this.f17906b;
                if (zM7745r) {
                    C1365k.m2302f(c5259c4);
                    C5326o c5326o = c5259c4.f17990c;
                    C5259c4.m7656t(c5326o);
                    List<C5289h4> listM7806A = c5326o.m7806A(str, (C5216U3) this.f17908d, C5153I.f17519B.m7600a(null).intValue());
                    ArrayList arrayList = new ArrayList();
                    for (C5289h4 c5289h4 : listM7806A) {
                        boolean zM7677S = c5259c4.m7677S(str, c5289h4.f18091c);
                        long j10 = c5289h4.f18089a;
                        if (zM7677S) {
                            int i10 = c5289h4.f18096h;
                            try {
                                if (i10 > 0) {
                                    int iIntValue = C5153I.f17634z.m7600a(num).intValue();
                                    long j11 = c5289h4.f18095g;
                                    if (i10 <= iIntValue) {
                                        long jMin = Math.min(C5153I.f17630x.m7600a(num).longValue() * (1 << (i10 - 1)), C5153I.f17632y.m7600a(num).longValue());
                                        c5259c4.mo7586b().getClass();
                                        if (System.currentTimeMillis() >= jMin + j11) {
                                        }
                                        num = null;
                                    }
                                    c5259c4.mo7589j().f18220H.m7870d("[sgtm] batch skipped waiting for next retry. appId, rowId, lastUploadMillis", str, Long.valueOf(j10), Long.valueOf(j11));
                                    num = null;
                                }
                                C17023N1.a aVar = (C17023N1.a) C5301j4.m7770y(C17023N1.m20995C(), c5201r3.f17839b);
                                for (int i11 = 0; i11 < ((C17023N1) aVar.f55330b).m21008t(); i11++) {
                                    C17030O1.a aVarM21720p = ((C17023N1) aVar.f55330b).m21009v(i11).m21720p();
                                    c5259c4.mo7586b().getClass();
                                    long jCurrentTimeMillis = System.currentTimeMillis();
                                    aVarM21720p.m21727k();
                                    C17030O1.m21043R1((C17030O1) aVarM21720p.f55330b, jCurrentTimeMillis);
                                    aVar.m21727k();
                                    C17023N1.m20998w((C17023N1) aVar.f55330b, i11, (C17030O1) aVarM21720p.m21725i());
                                }
                                c5201r3.f17839b = ((C17023N1) aVar.m21725i()).m21248j();
                                if (c5259c4.mo7589j().m7793q(2)) {
                                    C5301j4 c5301j4 = c5259c4.f17998g;
                                    C5259c4.m7656t(c5301j4);
                                    c5201r3.f17844g = c5301j4.m7784z((C17023N1) aVar.m21725i());
                                }
                                arrayList.add(c5201r3);
                            } catch (C16941B3 unused) {
                                c5259c4.mo7589j().f18227j.m7867a(str, "Failed to parse queued batch. appId");
                            }
                            Bundle bundle = new Bundle();
                            for (Map.Entry entry : c5289h4.f18092d.entrySet()) {
                                bundle.putString((String) entry.getKey(), (String) entry.getValue());
                            }
                            c5201r3 = new C5201R3(c5289h4.f18089a, c5289h4.f18090b.m21248j(), c5289h4.f18091c, bundle, c5289h4.f18093e.m7417a(), c5289h4.f18094f, "");
                            num = null;
                        } else {
                            c5259c4.mo7589j().f18220H.m7870d("[sgtm] batch skipped due to destination in backoff. appId, rowId, url", str, Long.valueOf(j10), c5289h4.f18091c);
                        }
                    }
                    c5226w3 = new C5226W3(arrayList);
                } else {
                    c5226w3 = new C5226W3(Collections.EMPTY_LIST);
                }
                try {
                    interfaceC5243a0.mo7638r1(c5226w3);
                    c5259c4.mo7589j().f18220H.m7869c("[sgtm] Sending queued upload batches to client. appId, count", str, Integer.valueOf(c5226w3.f17898a.size()));
                } catch (RemoteException e10) {
                    c5259c4.mo7589j().f18224f.m7869c("[sgtm] Failed to return upload batches for app", str, e10);
                    return;
                }
                break;
            default:
                C3094K c3094k = (C3094K) this.f17909e;
                C5331o4 c5331o4M7694h0 = ((C5259c4) c3094k.f10040a).m7694h0();
                C5259c4 c5259c5 = (C5259c4) c3094k.f10040a;
                c5259c5.mo7586b().getClass();
                C5143G c5143gM7923r = c5331o4M7694h0.m7923r((String) this.f17907c, (Bundle) this.f17908d, "auto", System.currentTimeMillis(), false);
                C20856m.m27427h(c5143gM7923r);
                c5259c5.m7705r(c5143gM7923r, this.f17906b);
                break;
        }
    }

    public RunnableC5233Y0(C3094K c3094k, String str, String str2, Bundle bundle) {
        this.f17906b = str;
        this.f17907c = str2;
        this.f17908d = bundle;
        this.f17909e = c3094k;
    }
}
