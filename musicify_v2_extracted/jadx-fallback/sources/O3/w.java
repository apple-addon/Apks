package O3;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class w implements O3.y.d {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ android.content.Context f14582a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ p509z3.r f14583b;

    public /* synthetic */ w(android.content.Context r1, p509z3.r r2) {
            r0 = this;
            r0.<init>()
            r0.f14582a = r1
            r0.f14583b = r2
            return
    }

    @Override // O3.y.d
    public final int getScore(java.lang.Object r6) {
            r5 = this;
            O3.r r6 = (O3.r) r6
            r6.getClass()
            z3.r r0 = r5.f14583b
            java.lang.String r1 = r0.f86915o
            java.lang.String r2 = r6.f14488b
            boolean r1 = r2.equals(r1)
            r3 = 1
            r4 = 0
            if (r1 != 0) goto L20
            java.lang.String r1 = O3.y.c(r0)
            boolean r1 = r2.equals(r1)
            if (r1 == 0) goto L1e
            goto L20
        L1e:
            r1 = r4
            goto L21
        L20:
            r1 = r3
        L21:
            if (r1 == 0) goto L32
            android.content.Context r5 = r5.f14582a
            boolean r5 = r6.c(r5, r0, r4)
            if (r5 == 0) goto L32
            boolean r5 = r6.d(r0)
            if (r5 == 0) goto L32
            return r3
        L32:
            return r4
    }
}
