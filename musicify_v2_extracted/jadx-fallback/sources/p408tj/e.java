package p408tj;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public final class e extends tj.c.i<java.lang.Object> {

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final /* synthetic */ Vi.C2627y f76315e;

    public e(p408tj.c r1, Bi.q r2, Vi.C2627y r3) {
            r0 = this;
            r0.f76315e = r3
            r3 = 0
            if (r1 == 0) goto Lb
            r0.<init>(r1, r2)
            r0.f76309d = r3
            return
        Lb:
            r0 = 0
            tj.c.i.a(r0)
            throw r3
    }

    public static /* synthetic */ void a(int r6) {
            r0 = 2
            if (r6 == r0) goto L6
            java.lang.String r1 = "@NotNull method %s.%s must not return null"
            goto L8
        L6:
            java.lang.String r1 = "Argument for @NotNull parameter '%s' of %s.%s must not be null"
        L8:
            if (r6 == r0) goto Lc
            r2 = r0
            goto Ld
        Lc:
            r2 = 3
        Ld:
            java.lang.Object[] r2 = new java.lang.Object[r2]
            java.lang.String r3 = "kotlin/reflect/jvm/internal/impl/storage/LockBasedStorageManager$5"
            r4 = 0
            if (r6 == r0) goto L17
            r2[r4] = r3
            goto L1b
        L17:
            java.lang.String r5 = "value"
            r2[r4] = r5
        L1b:
            r4 = 1
            if (r6 == r0) goto L23
            java.lang.String r3 = "recursionDetected"
            r2[r4] = r3
            goto L25
        L23:
            r2[r4] = r3
        L25:
            if (r6 == r0) goto L28
            goto L2c
        L28:
            java.lang.String r3 = "doPostCompute"
            r2[r0] = r3
        L2c:
            java.lang.String r1 = java.lang.String.format(r1, r2)
            if (r6 == r0) goto L38
            java.lang.IllegalStateException r6 = new java.lang.IllegalStateException
            r6.<init>(r1)
            goto L3d
        L38:
            java.lang.IllegalArgumentException r6 = new java.lang.IllegalArgumentException
            r6.<init>(r1)
        L3d:
            throw r6
    }

    @Override // tj.c.f
    public final tj.c.m<java.lang.Object> c(boolean r2) {
            r1 = this;
            uj.f$a r1 = new uj.f$a
            wj.i r2 = wj.l.f82364d
            java.util.List r2 = Bd.c.l(r2)
            java.util.Collection r2 = (java.util.Collection) r2
            r1.<init>(r2)
            tj.c$m r2 = new tj.c$m
            r0 = 0
            r2.<init>(r1, r0)
            return r2
    }
}
