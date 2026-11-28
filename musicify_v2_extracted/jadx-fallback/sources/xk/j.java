package xk;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public final class j extends kotlin.jvm.internal.n implements p308oi.p<java.lang.Integer, java.lang.Long, kotlin.Unit> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ kotlin.jvm.internal.B f84164a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ long f84165b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ kotlin.jvm.internal.E f84166c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final /* synthetic */ wk.C f84167d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final /* synthetic */ kotlin.jvm.internal.E f84168e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final /* synthetic */ kotlin.jvm.internal.E f84169f;

    public j(kotlin.jvm.internal.B r1, long r2, kotlin.jvm.internal.E r4, wk.C r5, kotlin.jvm.internal.E r6, kotlin.jvm.internal.E r7) {
            r0 = this;
            r0.f84164a = r1
            r0.f84165b = r2
            r0.f84166c = r4
            r0.f84167d = r5
            r0.f84168e = r6
            r0.f84169f = r7
            r1 = 2
            r0.<init>(r1)
            return
    }

    @Override // p308oi.p
    public final kotlin.Unit invoke(java.lang.Integer r8, java.lang.Long r9) {
            r7 = this;
            java.lang.Number r8 = (java.lang.Number) r8
            int r8 = r8.intValue()
            java.lang.Number r9 = (java.lang.Number) r9
            long r0 = r9.longValue()
            r9 = 1
            if (r8 != r9) goto L63
            kotlin.jvm.internal.B r8 = r7.f84164a
            boolean r2 = r8.f62965a
            if (r2 != 0) goto L5b
            r8.f62965a = r9
            long r8 = r7.f84165b
            int r8 = (r0 > r8 ? 1 : (r0 == r8 ? 0 : -1))
            if (r8 < 0) goto L53
            kotlin.jvm.internal.E r8 = r7.f84166c
            long r0 = r8.f62968a
            r2 = 4294967295(0xffffffff, double:2.1219957905E-314)
            int r9 = (r0 > r2 ? 1 : (r0 == r2 ? 0 : -1))
            wk.C r4 = r7.f84167d
            if (r9 != 0) goto L30
            long r0 = r4.k()
        L30:
            r8.f62968a = r0
            kotlin.jvm.internal.E r8 = r7.f84168e
            long r0 = r8.f62968a
            int r9 = (r0 > r2 ? 1 : (r0 == r2 ? 0 : -1))
            r0 = 0
            if (r9 != 0) goto L41
            long r5 = r4.k()
            goto L42
        L41:
            r5 = r0
        L42:
            r8.f62968a = r5
            kotlin.jvm.internal.E r7 = r7.f84169f
            long r8 = r7.f62968a
            int r8 = (r8 > r2 ? 1 : (r8 == r2 ? 0 : -1))
            if (r8 != 0) goto L50
            long r0 = r4.k()
        L50:
            r7.f62968a = r0
            goto L63
        L53:
            java.io.IOException r7 = new java.io.IOException
            java.lang.String r8 = "bad zip: zip64 extra too short"
            r7.<init>(r8)
            throw r7
        L5b:
            java.io.IOException r7 = new java.io.IOException
            java.lang.String r8 = "bad zip: zip64 extra repeated"
            r7.<init>(r8)
            throw r7
        L63:
            kotlin.Unit r7 = kotlin.Unit.f62964a
            return r7
    }
}
