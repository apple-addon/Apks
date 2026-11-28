package Oa;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes3.dex */
public final class n implements java.lang.Runnable {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ androidx.fragment.app.ActivityC2871t f14911a;

    public n(androidx.fragment.app.ActivityC2871t r1) {
            r0 = this;
            r0.<init>()
            r0.f14911a = r1
            return
    }

    @Override // java.lang.Runnable
    public final void run() {
            r3 = this;
            androidx.fragment.app.t r3 = r3.f14911a
            Oa.o.d(r3)
            Oa.o.a(r3)
            Oa.o.b(r3)
            java.lang.Thread r0 = new java.lang.Thread
            Oa.j r1 = new Oa.j
            r2 = 0
            r1.<init>(r3, r2)
            r0.<init>(r1)
            r0.start()
            return
    }
}
