package Re;

/* JADX INFO: renamed from: Re.e1, reason: case insensitive filesystem */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public final class RunnableC1908e1 implements java.lang.Runnable {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ java.lang.String f17811a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ java.lang.String f17812b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ java.lang.String f17813c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final /* synthetic */ long f17814d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final /* synthetic */ Re.V0 f17815e;

    public RunnableC1908e1(Re.V0 r1, java.lang.String r2, java.lang.String r3, java.lang.String r4, long r5) {
            r0 = this;
            r0.<init>()
            r0.f17811a = r2
            r0.f17812b = r3
            r0.f17813c = r4
            r0.f17814d = r5
            r0.f17815e = r1
            return
    }

    @Override // java.lang.Runnable
    public final void run() {
            r7 = this;
            java.lang.String r0 = r7.f17812b
            Re.V0 r1 = r7.f17815e
            java.lang.String r2 = r7.f17811a
            if (r2 != 0) goto L22
            Re.c4 r7 = r1.f17654f
            Re.O0 r1 = r7.k()
            r1.g()
            java.lang.String r1 = r7.f17772i0
            if (r1 == 0) goto L1c
            boolean r1 = r1.equals(r0)
            if (r1 != 0) goto L1c
            return
        L1c:
            r7.f17772i0 = r0
            r0 = 0
            r7.f17771h0 = r0
            return
        L22:
            Re.D2 r3 = new Re.D2
            java.lang.String r4 = r7.f17813c
            long r5 = r7.f17814d
            r3.<init>(r4, r2, r5)
            Re.c4 r7 = r1.f17654f
            Re.O0 r1 = r7.k()
            r1.g()
            java.lang.String r1 = r7.f17772i0
            if (r1 == 0) goto L3b
            r1.equals(r0)
        L3b:
            r7.f17772i0 = r0
            r7.f17771h0 = r3
            return
    }
}
