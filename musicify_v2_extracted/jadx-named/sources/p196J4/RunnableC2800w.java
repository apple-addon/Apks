package p196J4;

import android.app.job.JobParameters;
import com.apple.android.music.listennow.ListenNowEpoxyController;
import com.google.android.datatransport.runtime.scheduling.jobscheduling.JobInfoSchedulerService;
import kotlin.Unit;
import p089E1.ExecutorC0961V;
import p163Hd.C1939b;
import p292Nj.C4111l;
import p313Oj.C4537d;
import p829q8.AbstractC22758zb;

/* JADX INFO: renamed from: J4.w */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class RunnableC2800w implements Runnable {

    /* JADX INFO: renamed from: a */
    public final /* synthetic */ int f9192a;

    /* JADX INFO: renamed from: b */
    public final /* synthetic */ Object f9193b;

    /* JADX INFO: renamed from: c */
    public final /* synthetic */ Object f9194c;

    public /* synthetic */ RunnableC2800w(Object obj, int i10, Object obj2) {
        this.f9192a = i10;
        this.f9193b = obj;
        this.f9194c = obj2;
    }

    @Override // java.lang.Runnable
    public final void run() {
        Object obj = this.f9193b;
        Object obj2 = this.f9194c;
        switch (this.f9192a) {
            case 0:
                C2554D c2554d = (C2554D) obj;
                C2806x c2806x = (C2806x) obj2;
                c2554d.f8117j = c2806x;
                if (c2554d.f8118k) {
                    c2554d.m10833l(c2806x);
                }
                c2554d.mo8594o(new RunnableC2549C(c2554d, c2806x), new ExecutorC0961V(c2554d, 1));
                break;
            case 1:
                ((C2572G2) obj).f8174g.m4412P3((C2767q2.e) obj2, Integer.MIN_VALUE, 9, BinderC2721i4.m4385R3(new C1939b(2)));
                break;
            case 2:
                int i10 = AbstractServiceC2732k3.f8772k;
                C2767q2 c2767q2 = (C2767q2) obj2;
                C2755o2.a aVar = (C2755o2.a) ((AbstractServiceC2732k3) obj).m4477c().f8993h.remove(c2767q2);
                if (aVar != null) {
                    C2544B.m4069o0(aVar.f8999a);
                }
                c2767q2.f9044a.f8190w = null;
                break;
            case 3:
                int i11 = JobInfoSchedulerService.f53895a;
                ((JobInfoSchedulerService) obj).jobFinished((JobParameters) obj2, false);
                break;
            case 4:
                ((C4111l) obj).m6236C((C4537d) obj2, Unit.f64582a);
                break;
            default:
                AbstractC22758zb abstractC22758zb = (AbstractC22758zb) obj2;
                ListenNowEpoxyController.C13120y c13120y = (ListenNowEpoxyController.C13120y) obj;
                c13120y.f46289b = Integer.valueOf(abstractC22758zb.f75772f0.getLineCount());
                if (c13120y.f46288a != null) {
                    c13120y.m16821a(abstractC22758zb);
                }
                break;
        }
    }
}
