package J4;

/* JADX INFO: renamed from: J4.w, reason: case insensitive filesystem */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class RunnableC1478w implements java.lang.Runnable {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f9082a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ java.lang.Object f9083b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ java.lang.Object f9084c;

    public /* synthetic */ RunnableC1478w(java.lang.Object r1, int r2, java.lang.Object r3) {
            r0 = this;
            r0.f9082a = r2
            r0.f9083b = r1
            r0.f9084c = r3
            r0.<init>()
            return
    }

    @Override // java.lang.Runnable
    public final void run() {
            r4 = this;
            java.lang.Object r0 = r4.f9083b
            java.lang.Object r1 = r4.f9084c
            int r4 = r4.f9082a
            switch(r4) {
                case 0: goto L6d;
                case 1: goto L55;
                case 2: goto L36;
                case 3: goto L2b;
                case 4: goto L21;
                default: goto L9;
            }
        L9:
            q8.zb r1 = (p338q8.AbstractC6233zb) r1
            com.apple.android.music.common.views.CustomTextView r4 = r1.f74064f0
            int r4 = r4.getLineCount()
            java.lang.Integer r4 = java.lang.Integer.valueOf(r4)
            com.apple.android.music.listennow.ListenNowEpoxyController$y r0 = (com.apple.android.music.listennow.ListenNowEpoxyController.C3749y) r0
            r0.f45057b = r4
            java.lang.Integer r4 = r0.f45056a
            if (r4 == 0) goto L20
            r0.a(r1)
        L20:
            return
        L21:
            kotlin.Unit r4 = kotlin.Unit.f62964a
            Nj.l r0 = (Nj.C1709l) r0
            Oj.d r1 = (Oj.d) r1
            r0.C(r1, r4)
            return
        L2b:
            int r4 = com.google.android.datatransport.runtime.scheduling.jobscheduling.JobInfoSchedulerService.f52479a
            r4 = 0
            com.google.android.datatransport.runtime.scheduling.jobscheduling.JobInfoSchedulerService r0 = (com.google.android.datatransport.runtime.scheduling.jobscheduling.JobInfoSchedulerService) r0
            android.app.job.JobParameters r1 = (android.app.job.JobParameters) r1
            r0.jobFinished(r1, r4)
            return
        L36:
            int r4 = J4.AbstractServiceC1423k3.f8673k
            J4.k3 r0 = (J4.AbstractServiceC1423k3) r0
            J4.o2 r4 = r0.c()
            java.util.HashMap r4 = r4.f8887h
            J4.q2 r1 = (J4.C1452q2) r1
            java.lang.Object r4 = r4.remove(r1)
            J4.o2$a r4 = (J4.C1442o2.a) r4
            if (r4 == 0) goto L4f
            J4.D r4 = r4.f8892a
            J4.B.o0(r4)
        L4f:
            r4 = 0
            J4.G2 r0 = r1.f8937a
            r0.w = r4
            return
        L55:
            J4.G2 r0 = (J4.G2) r0
            J4.i4 r4 = r0.f8083g
            J4.q2$e r1 = (J4.C1452q2.e) r1
            Hd.b r0 = new Hd.b
            r2 = 2
            r0.<init>(r2)
            D9.o r0 = J4.i4.R3(r0)
            r2 = 9
            r3 = -2147483648(0xffffffff80000000, float:-0.0)
            r4.P3(r1, r3, r2, r0)
            return
        L6d:
            J4.D r0 = (J4.D) r0
            J4.x r1 = (J4.C1483x) r1
            r0.f8026j = r1
            boolean r4 = r0.f8027k
            if (r4 == 0) goto L7a
            r0.l(r1)
        L7a:
            J4.C r4 = new J4.C
            r4.<init>(r0, r1)
            E1.V r1 = new E1.V
            r2 = 1
            r1.<init>(r0, r2)
            r0.o(r4, r1)
            return
    }
}
