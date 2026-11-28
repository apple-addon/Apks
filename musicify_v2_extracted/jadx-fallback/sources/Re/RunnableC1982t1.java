package Re;

/* JADX INFO: renamed from: Re.t1, reason: case insensitive filesystem */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public final class RunnableC1982t1 implements java.lang.Runnable {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ Re.i4 f18122a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ Re.k4 f18123b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ Re.V0 f18124c;

    public RunnableC1982t1(Re.V0 r1, Re.i4 r2, Re.k4 r3) {
            r0 = this;
            r0.<init>()
            r0.f18122a = r2
            r0.f18123b = r3
            r0.f18124c = r1
            return
    }

    @Override // java.lang.Runnable
    public final void run() {
            r3 = this;
            Re.V0 r0 = r3.f18124c
            Re.c4 r1 = r0.f17654f
            r1.i0()
            Re.i4 r1 = r3.f18122a
            java.lang.Object r2 = r1.a()
            Re.k4 r3 = r3.f18123b
            if (r2 != 0) goto L19
            Re.c4 r0 = r0.f17654f
            java.lang.String r1 = r1.f17890b
            r0.z(r1, r3)
            return
        L19:
            Re.c4 r0 = r0.f17654f
            r0.u(r1, r3)
            return
    }
}
