package androidx.room;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final class r {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final androidx.room.C2976j.a f33800a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final int[] f33801b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final java.lang.String[] f33802c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final java.util.Set<java.lang.String> f33803d;

    public r(androidx.room.C2976j.a r2, int[] r3, java.lang.String[] r4) {
            r1 = this;
            java.lang.String r0 = "observer"
            kotlin.jvm.internal.l.g(r2, r0)
            java.lang.String r0 = "tableIds"
            kotlin.jvm.internal.l.g(r3, r0)
            java.lang.String r0 = "tableNames"
            kotlin.jvm.internal.l.g(r4, r0)
            r1.<init>()
            r1.f33800a = r2
            r1.f33801b = r3
            r1.f33802c = r4
            int r2 = r3.length
            int r3 = r4.length
            if (r2 != r3) goto L31
            int r2 = r4.length
            r3 = 0
            if (r2 != 0) goto L22
            r2 = 1
            goto L23
        L22:
            r2 = r3
        L23:
            if (r2 != 0) goto L2c
            r2 = r4[r3]
            java.util.Set r2 = G.b.m(r2)
            goto L2e
        L2c:
            bi.z r2 = p042bi.z.f36260a
        L2e:
            r1.f33803d = r2
            return
        L31:
            java.lang.IllegalStateException r1 = new java.lang.IllegalStateException
            java.lang.String r2 = "Check failed."
            r1.<init>(r2)
            throw r1
    }
}
