package Re;

/* JADX INFO: renamed from: Re.a, reason: case insensitive filesystem */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public final class RunnableC1886a implements java.lang.Runnable {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ java.lang.String f17692a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ long f17693b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ Re.C1995w f17694c;

    public RunnableC1886a(Re.C1995w r1, java.lang.String r2, long r3) {
            r0 = this;
            r0.<init>()
            r0.f17692a = r2
            r0.f17693b = r3
            r0.f17694c = r1
            return
    }

    @Override // java.lang.Runnable
    public final void run() {
            r7 = this;
            Re.w r0 = r7.f17694c
            r0.g()
            java.lang.String r1 = r7.f17692a
            p283ne.C5538m.e(r1)
            F.a r2 = r0.f18171c
            boolean r3 = r2.isEmpty()
            long r4 = r7.f17693b
            if (r3 == 0) goto L16
            r0.f18172d = r4
        L16:
            java.lang.Object r7 = r2.get(r1)
            java.lang.Integer r7 = (java.lang.Integer) r7
            r3 = 1
            if (r7 == 0) goto L2c
            int r7 = r7.intValue()
            int r7 = r7 + r3
            java.lang.Integer r7 = java.lang.Integer.valueOf(r7)
            r2.put(r1, r7)
            return
        L2c:
            int r7 = r2.f3590c
            r6 = 100
            if (r7 < r6) goto L3e
            Re.m0 r7 = r0.j()
            java.lang.String r0 = "Too many ads visible"
            Re.o0 r7 = r7.f17994j
            r7.b(r0)
            return
        L3e:
            java.lang.Integer r7 = java.lang.Integer.valueOf(r3)
            r2.put(r1, r7)
            F.a r7 = r0.f18170b
            java.lang.Long r0 = java.lang.Long.valueOf(r4)
            r7.put(r1, r0)
            return
    }
}
