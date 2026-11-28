package Re;

/* JADX INFO: renamed from: Re.r1, reason: case insensitive filesystem */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public final class RunnableC1972r1 implements java.lang.Runnable {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ Re.G f18085a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ java.lang.String f18086b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ Re.V0 f18087c;

    public RunnableC1972r1(Re.V0 r1, Re.G r2, java.lang.String r3) {
            r0 = this;
            r0.<init>()
            r0.f18085a = r2
            r0.f18086b = r3
            r0.f18087c = r1
            return
    }

    @Override // java.lang.Runnable
    public final void run() {
            r2 = this;
            Re.V0 r0 = r2.f18087c
            Re.c4 r1 = r0.f17654f
            r1.i0()
            Re.c4 r0 = r0.f17654f
            Re.G r1 = r2.f18085a
            java.lang.String r2 = r2.f18086b
            r0.r(r1, r2)
            return
    }
}
