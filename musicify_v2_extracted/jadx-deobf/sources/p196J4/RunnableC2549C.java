package p196J4;

import p533Zf.AbstractC8282b;

/* JADX INFO: renamed from: J4.C */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class RunnableC2549C implements Runnable {

    /* JADX INFO: renamed from: a */
    public final /* synthetic */ C2554D f8104a;

    /* JADX INFO: renamed from: b */
    public final /* synthetic */ C2544B f8105b;

    public /* synthetic */ RunnableC2549C(C2554D c2554d, C2544B c2544b) {
        this.f8104a = c2554d;
        this.f8105b = c2544b;
    }

    @Override // java.lang.Runnable
    public final void run() {
        C2554D c2554d = this.f8104a;
        C2544B c2544b = this.f8105b;
        if (c2554d.f28798a instanceof AbstractC8282b.b) {
            c2544b.release();
        }
    }
}
