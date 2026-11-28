package Re;

/* JADX INFO: renamed from: Re.r0, reason: case insensitive filesystem */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public final class RunnableC1971r0 implements java.lang.Runnable {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final Re.InterfaceC1976s0 f18079a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final int f18080b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final java.io.IOException f18081c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final byte[] f18082d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final java.lang.String f18083e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final java.util.Map<java.lang.String, java.util.List<java.lang.String>> f18084f;

    public RunnableC1971r0(java.lang.String r1, Re.InterfaceC1976s0 r2, int r3, java.io.IOException r4, byte[] r5, java.util.Map r6) {
            r0 = this;
            r0.<init>()
            p283ne.C5538m.h(r2)
            r0.f18079a = r2
            r0.f18080b = r3
            r0.f18081c = r4
            r0.f18082d = r5
            r0.f18083e = r1
            r0.f18084f = r6
            return
    }

    @Override // java.lang.Runnable
    public final void run() {
            r6 = this;
            int r2 = r6.f18080b
            java.io.IOException r3 = r6.f18081c
            Re.s0 r0 = r6.f18079a
            java.lang.String r1 = r6.f18083e
            byte[] r4 = r6.f18082d
            java.util.Map<java.lang.String, java.util.List<java.lang.String>> r5 = r6.f18084f
            r0.a(r1, r2, r3, r4, r5)
            return
    }
}
