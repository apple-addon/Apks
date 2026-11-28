package Re;

/* JADX INFO: renamed from: Re.z3, reason: case insensitive filesystem */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public final class RunnableC2014z3 implements java.lang.Runnable {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ Re.c4 f18245a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ java.lang.Runnable f18246b;

    public RunnableC2014z3(Re.c4 r1, java.lang.Runnable r2) {
            r0 = this;
            r0.<init>()
            r0.f18245a = r1
            r0.f18246b = r2
            return
    }

    @Override // java.lang.Runnable
    public final void run() {
            r2 = this;
            Re.c4 r0 = r2.f18245a
            r0.i0()
            Re.O0 r1 = r0.k()
            r1.g()
            java.util.ArrayList r1 = r0.f17747M
            if (r1 != 0) goto L17
            java.util.ArrayList r1 = new java.util.ArrayList
            r1.<init>()
            r0.f17747M = r1
        L17:
            java.util.ArrayList r1 = r0.f17747M
            java.lang.Runnable r2 = r2.f18246b
            r1.add(r2)
            r0.k0()
            return
    }
}
