package Re;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public final class I2 implements java.lang.Runnable {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ Re.D2 f17435a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ long f17436b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ Re.F2 f17437c;

    public I2(Re.F2 r1, Re.D2 r2, long r3) {
            r0 = this;
            r0.<init>()
            r0.f17435a = r2
            r0.f17436b = r3
            r0.f17437c = r1
            return
    }

    @Override // java.lang.Runnable
    public final void run() {
            r4 = this;
            Re.F2 r0 = r4.f17437c
            Re.D2 r1 = r4.f17435a
            long r2 = r4.f17436b
            r4 = 0
            r0.r(r1, r4, r2)
            r4 = 0
            r0.f17249e = r4
            Re.R0 r0 = r0.f18141a
            Re.K2 r0 = J3.C1344j.d(r0)
            Re.e3 r1 = new Re.e3
            r1.<init>(r0, r4)
            r0.t(r1)
            return
    }
}
