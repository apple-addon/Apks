package Re;

/* JADX INFO: renamed from: Re.m2, reason: case insensitive filesystem */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public final class RunnableC1949m2 implements java.lang.Runnable {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ java.util.concurrent.atomic.AtomicReference f18000a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ java.lang.String f18001b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ java.lang.String f18002c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final /* synthetic */ boolean f18003d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final /* synthetic */ Re.I1 f18004e;

    public RunnableC1949m2(Re.I1 r1, java.util.concurrent.atomic.AtomicReference r2, java.lang.String r3, java.lang.String r4, boolean r5) {
            r0 = this;
            r0.<init>()
            r0.f18000a = r2
            r0.f18001b = r3
            r0.f18002c = r4
            r0.f18003d = r5
            r0.f18004e = r1
            return
    }

    @Override // java.lang.Runnable
    public final void run() {
            r8 = this;
            Re.I1 r0 = r8.f18004e
            Re.R0 r0 = r0.f18141a
            Re.K2 r2 = J3.C1344j.d(r0)
            r0 = 0
            Re.k4 r6 = r2.B(r0)
            Re.k3 r1 = new Re.k3
            java.util.concurrent.atomic.AtomicReference r3 = r8.f18000a
            java.lang.String r5 = r8.f18002c
            boolean r7 = r8.f18003d
            java.lang.String r4 = r8.f18001b
            r1.<init>(r2, r3, r4, r5, r6, r7)
            r2.t(r1)
            return
    }
}
