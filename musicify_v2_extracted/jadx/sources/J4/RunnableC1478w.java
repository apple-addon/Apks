package J4;

import Nj.C1709l;
import android.app.job.JobParameters;
import com.apple.android.music.listennow.ListenNowEpoxyController;
import com.google.android.datatransport.runtime.scheduling.jobscheduling.JobInfoSchedulerService;
import kotlin.Unit;
import p338q8.AbstractC6233zb;

/* JADX INFO: renamed from: J4.w, reason: case insensitive filesystem */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class RunnableC1478w implements Runnable {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f9082a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ Object f9083b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ Object f9084c;

    public /* synthetic */ RunnableC1478w(Object obj, int i10, Object obj2) {
        this.f9082a = i10;
        this.f9083b = obj;
        this.f9084c = obj2;
    }

    @Override // java.lang.Runnable
    public final void run() {
        Object obj = this.f9083b;
        Object obj2 = this.f9084c;
        switch (this.f9082a) {
            case 0:
                D d10 = (D) obj;
                C1483x c1483x = (C1483x) obj2;
                d10.f8026j = c1483x;
                if (d10.f8027k) {
                    d10.l(c1483x);
                }
                d10.o(new C(d10, c1483x), new E1.V(d10, 1));
                break;
            case 1:
                ((G2) obj).f8083g.P3((C1452q2.e) obj2, Integer.MIN_VALUE, 9, i4.R3(new Hd.b(2)));
                break;
            case 2:
                int i10 = AbstractServiceC1423k3.f8673k;
                C1452q2 c1452q2 = (C1452q2) obj2;
                C1442o2.a aVar = (C1442o2.a) ((AbstractServiceC1423k3) obj).c().f8887h.remove(c1452q2);
                if (aVar != null) {
                    B.o0(aVar.f8892a);
                }
                c1452q2.f8937a.w = null;
                break;
            case 3:
                int i11 = JobInfoSchedulerService.f52479a;
                ((JobInfoSchedulerService) obj).jobFinished((JobParameters) obj2, false);
                break;
            case 4:
                ((C1709l) obj).C((Oj.d) obj2, Unit.f62964a);
                break;
            default:
                AbstractC6233zb abstractC6233zb = (AbstractC6233zb) obj2;
                ListenNowEpoxyController.C3749y c3749y = (ListenNowEpoxyController.C3749y) obj;
                c3749y.f45057b = Integer.valueOf(abstractC6233zb.f74064f0.getLineCount());
                if (c3749y.f45056a != null) {
                    c3749y.a(abstractC6233zb);
                }
                break;
        }
    }
}
