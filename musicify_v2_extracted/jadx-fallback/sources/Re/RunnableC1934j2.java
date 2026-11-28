package Re;

/* JADX INFO: renamed from: Re.j2, reason: case insensitive filesystem */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public final class RunnableC1934j2 implements java.lang.Runnable {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ java.util.concurrent.atomic.AtomicReference f17905a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ java.lang.String f17906b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ java.lang.String f17907c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final /* synthetic */ Re.I1 f17908d;

    public RunnableC1934j2(Re.I1 r1, java.util.concurrent.atomic.AtomicReference r2, java.lang.String r3, java.lang.String r4) {
            r0 = this;
            r0.<init>()
            r0.f17905a = r2
            r0.f17906b = r3
            r0.f17907c = r4
            r0.f17908d = r1
            return
    }

    @Override // java.lang.Runnable
    public final void run() {
            r7 = this;
            Re.I1 r0 = r7.f17908d
            Re.R0 r0 = r0.f18141a
            Re.K2 r2 = J3.C1344j.d(r0)
            r0 = 0
            Re.k4 r6 = r2.B(r0)
            Re.i3 r1 = new Re.i3
            java.util.concurrent.atomic.AtomicReference r3 = r7.f17905a
            java.lang.String r4 = r7.f17906b
            java.lang.String r5 = r7.f17907c
            r1.<init>(r2, r3, r4, r5, r6)
            r2.t(r1)
            return
    }
}
