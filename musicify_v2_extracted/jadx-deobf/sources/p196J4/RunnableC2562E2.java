package p196J4;

import com.apple.android.music.mli.MLIFragment;
import p835qg.ScheduledFutureC22821j;

/* JADX INFO: renamed from: J4.E2 */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class RunnableC2562E2 implements Runnable {

    /* JADX INFO: renamed from: a */
    public final /* synthetic */ int f8134a;

    /* JADX INFO: renamed from: b */
    public final /* synthetic */ Object f8135b;

    /* JADX INFO: renamed from: c */
    public final /* synthetic */ Object f8136c;

    public /* synthetic */ RunnableC2562E2(Object obj, int i10, Object obj2) {
        this.f8134a = i10;
        this.f8135b = obj;
        this.f8136c = obj2;
    }

    @Override // java.lang.Runnable
    public final void run() throws Exception {
        switch (this.f8134a) {
            case 0:
                ((C2572G2) this.f8135b).f8174g.m4412P3((C2767q2.e) this.f8136c, Integer.MIN_VALUE, 1, BinderC2721i4.m4385R3(new C2802w1()));
                return;
            case 1:
                ((MLIFragment) this.f8135b).m16948d1().parseData((String) this.f8136c);
                return;
            default:
                try {
                    ((Runnable) this.f8135b).run();
                    return;
                } catch (Exception e10) {
                    ScheduledFutureC22821j.this.mo8598v(e10);
                    throw e10;
                }
        }
    }
}
