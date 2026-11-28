package Re;

/* JADX INFO: renamed from: Re.q2, reason: case insensitive filesystem */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public final class RunnableC1969q2 implements java.lang.Runnable {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ Re.C2007y1 f18069a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ long f18070b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ boolean f18071c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final /* synthetic */ Re.I1 f18072d;

    public RunnableC1969q2(Re.I1 r1, Re.C2007y1 r2, long r3, boolean r5) {
            r0 = this;
            r0.<init>()
            r0.f18069a = r2
            r0.f18070b = r3
            r0.f18071c = r5
            r0.f18072d = r1
            return
    }

    @Override // java.lang.Runnable
    public final void run() {
            r8 = this;
            Re.I1 r0 = r8.f18072d
            Re.y1 r1 = r8.f18069a
            r0.s(r1)
            r6 = 1
            boolean r7 = r8.f18071c
            Re.I1 r2 = r8.f18072d
            Re.y1 r3 = r8.f18069a
            long r4 = r8.f18070b
            Re.I1.u(r2, r3, r4, r6, r7)
            return
    }
}
