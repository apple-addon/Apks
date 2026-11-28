package T4;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final class b0 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final int f20932a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final int f20933b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final boolean f20934c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final int f20935d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final int f20936e;

    public b0(boolean r2, int r3, int r4, int r5, int r6) {
            r1 = this;
            r0 = r6 & 2
            if (r0 == 0) goto L5
            r4 = r3
        L5:
            r6 = r6 & 8
            if (r6 == 0) goto Lb
            int r5 = r3 * 3
        Lb:
            r1.<init>()
            r1.f20932a = r3
            r1.f20933b = r4
            r1.f20934c = r2
            r1.f20935d = r5
            r3 = 2147483647(0x7fffffff, float:NaN)
            r1.f20936e = r3
            if (r2 != 0) goto L28
            if (r4 == 0) goto L20
            goto L28
        L20:
            java.lang.IllegalArgumentException r1 = new java.lang.IllegalArgumentException
            java.lang.String r2 = "Placeholders and prefetch are the only ways to trigger loading of more data in PagingData, so either placeholders must be enabled, or prefetch distance must be > 0."
            r1.<init>(r2)
            throw r1
        L28:
            return
    }
}
