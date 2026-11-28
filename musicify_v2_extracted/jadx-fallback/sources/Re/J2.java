package Re;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public final class J2 implements java.lang.Runnable {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ long f17441a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ Re.F2 f17442b;

    public J2(Re.F2 r1, long r2) {
            r0 = this;
            r0.<init>()
            r0.f17441a = r2
            r0.f17442b = r1
            return
    }

    @Override // java.lang.Runnable
    public final void run() {
            r4 = this;
            Re.F2 r0 = r4.f17442b
            Re.R0 r1 = r0.f18141a
            Re.w r1 = r1.f17575Q
            Re.R0.d(r1)
            long r2 = r4.f17441a
            r1.m(r2)
            r4 = 0
            r0.f17249e = r4
            return
    }
}
