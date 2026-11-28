package p047C3;

import p196J4.C2799v4;
import p196J4.RunnableC2542A2;
import p533Zf.AbstractC8282b;
import p533Zf.C8302v;

/* JADX INFO: renamed from: C3.b0 */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class RunnableC0515b0 implements Runnable {

    /* JADX INFO: renamed from: a */
    public final /* synthetic */ C8302v f1704a;

    /* JADX INFO: renamed from: b */
    public final /* synthetic */ RunnableC2542A2 f1705b;

    /* JADX INFO: renamed from: c */
    public final /* synthetic */ C2799v4 f1706c;

    public /* synthetic */ RunnableC0515b0(C8302v c8302v, RunnableC2542A2 runnableC2542A2, C2799v4 c2799v4) {
        this.f1704a = c8302v;
        this.f1705b = runnableC2542A2;
        this.f1706c = c2799v4;
    }

    @Override // java.lang.Runnable
    public final void run() {
        C8302v c8302v = this.f1704a;
        RunnableC2542A2 runnableC2542A2 = this.f1705b;
        C2799v4 c2799v4 = this.f1706c;
        try {
            if (c8302v.f28798a instanceof AbstractC8282b.b) {
                return;
            }
            runnableC2542A2.run();
            c8302v.m10833l(c2799v4);
        } catch (Throwable th2) {
            c8302v.m10834m(th2);
        }
    }
}
