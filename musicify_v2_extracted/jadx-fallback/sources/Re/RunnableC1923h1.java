package Re;

/* JADX INFO: renamed from: Re.h1, reason: case insensitive filesystem */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public final class RunnableC1923h1 implements java.lang.Runnable {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ Re.C1926i f17849a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ Re.k4 f17850b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ Re.V0 f17851c;

    public RunnableC1923h1(Re.V0 r1, Re.C1926i r2, Re.k4 r3) {
            r0 = this;
            r0.<init>()
            r0.f17849a = r2
            r0.f17850b = r3
            r0.f17851c = r1
            return
    }

    @Override // java.lang.Runnable
    public final void run() {
            r3 = this;
            Re.V0 r0 = r3.f17851c
            Re.c4 r1 = r0.f17654f
            r1.i0()
            Re.i r1 = r3.f17849a
            Re.i4 r2 = r1.f17868c
            java.lang.Object r2 = r2.a()
            Re.k4 r3 = r3.f17850b
            if (r2 != 0) goto L19
            Re.c4 r0 = r0.f17654f
            r0.p(r1, r3)
            return
        L19:
            Re.c4 r0 = r0.f17654f
            r0.N(r1, r3)
            return
    }
}
