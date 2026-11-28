package p196J4;

import android.os.BadParcelableException;
import android.os.Bundle;
import com.apple.android.music.figarometrics.events.SearchEvent;
import com.apple.android.music.metrics.EnumC13331b;
import com.apple.android.music.search.fragments.viewpager.C14719b;
import java.io.Serializable;
import java.util.ArrayList;
import p047C3.C0519d0;
import p174I3.C2248v;
import p217K4.C3216i;
import p533Zf.C8302v;
import p533Zf.EnumC8288h;
import p533Zf.InterfaceFutureC8297q;

/* JADX INFO: renamed from: J4.Q1 */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class RunnableC2621Q1 implements Runnable {

    /* JADX INFO: renamed from: a */
    public final /* synthetic */ int f8325a;

    /* JADX INFO: renamed from: b */
    public final /* synthetic */ Object f8326b;

    /* JADX INFO: renamed from: c */
    public final /* synthetic */ Serializable f8327c;

    public /* synthetic */ RunnableC2621Q1(Object obj, Serializable serializable, int i10) {
        this.f8325a = i10;
        this.f8326b = obj;
        this.f8327c = serializable;
    }

    @Override // java.lang.Runnable
    public final void run() {
        int i10;
        int i11;
        Serializable serializable = this.f8327c;
        Object obj = this.f8326b;
        switch (this.f8325a) {
            case 0:
                ServiceC2625R1.a aVar = (ServiceC2625R1.a) obj;
                aVar.getClass();
                int i12 = 0;
                while (true) {
                    ArrayList arrayList = (ArrayList) serializable;
                    if (i12 < arrayList.size()) {
                        ServiceC2625R1.b bVar = (ServiceC2625R1.b) arrayList.get(i12);
                        Bundle bundle = bVar.f8344d;
                        C3216i c3216i = bVar.f8345e;
                        ServiceC2625R1 serviceC2625R1 = ServiceC2625R1.this;
                        if (bundle != null) {
                            try {
                                bundle.setClassLoader(serviceC2625R1.f8336x.f8173f.getClassLoader());
                                i10 = bundle.getInt("android.media.browse.extra.PAGE", -1);
                                i11 = bundle.getInt("android.media.browse.extra.PAGE_SIZE", -1);
                            } catch (BadParcelableException unused) {
                                c3216i.m5076f(null);
                                return;
                            }
                        } else {
                            i10 = 0;
                            i11 = Integer.MAX_VALUE;
                        }
                        int i13 = (i10 < 0 || i11 < 1) ? Integer.MAX_VALUE : i11;
                        AbstractServiceC2541A1.a aVarM4625h = C2782t.m4625h(serviceC2625R1.f8336x.f8173f, bundle);
                        C2767q2.e eVar = bVar.f8341a;
                        C2677b2 c2677b2 = serviceC2625R1.f8336x;
                        InterfaceFutureC8297q interfaceFutureC8297qMo4063l = c2677b2.f8535H.mo4063l(c2677b2.f8534G, c2677b2.m4235z(eVar), bVar.f8343c, i13, aVarM4625h);
                        interfaceFutureC8297qMo4063l.mo8594o(new RunnableC2671a2(c2677b2, interfaceFutureC8297qMo4063l, eVar, i13), new ExecutorC2640U1(c2677b2));
                        C8302v c8302vM989d0 = C0519d0.m989d0(interfaceFutureC8297qMo4063l, new C2248v(serviceC2625R1, 2));
                        c8302vM989d0.mo8594o(new RunnableC2616P1(c8302vM989d0, 0, c3216i), EnumC8288h.INSTANCE);
                        i12++;
                        break;
                    }
                    break;
                }
                break;
            default:
                int i14 = C14719b.f50351n0;
                EnumC13331b.m16903J(((C14719b) obj).getContext(), "Search", (String) serializable, SearchEvent.ActionType.input, 0, null, "keyboard");
                break;
        }
    }
}
