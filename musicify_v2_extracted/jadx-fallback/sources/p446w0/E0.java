package p446w0;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final class E0 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final p425ui.f f78086a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final p446w0.Z3 f78087b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final p466x0.T f78088c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final p446w0.H0 f78089d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final java.lang.String f78090e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final java.lang.String f78091f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final java.lang.String f78092g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final java.lang.String f78093h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public java.lang.Long f78094i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public java.lang.Long f78095j;

    public E0(p425ui.f r1, p446w0.Z3 r2, p466x0.T r3, p446w0.H0 r4, java.lang.String r5, java.lang.String r6, java.lang.String r7, java.lang.String r8) {
            r0 = this;
            r0.<init>()
            r0.f78086a = r1
            r0.f78087b = r2
            r0.f78088c = r3
            r0.f78089d = r4
            r0.f78090e = r5
            r0.f78091f = r6
            r0.f78092g = r7
            r0.f78093h = r8
            return
    }

    public final java.lang.String a(p466x0.L r7, int r8, java.util.Locale r9) {
            r6 = this;
            r0 = 1
            if (r7 != 0) goto L26
            x0.T r7 = r6.f78088c
            java.lang.String r7 = r7.f82560a
            java.util.Locale r8 = java.util.Locale.ROOT
            java.lang.String r7 = r7.toUpperCase(r8)
            java.lang.String r8 = "toUpperCase(...)"
            kotlin.jvm.internal.l.f(r7, r8)
            java.lang.Object[] r7 = new java.lang.Object[]{r7}
            java.lang.Object[] r7 = java.util.Arrays.copyOf(r7, r0)
            int r8 = r7.length
            java.lang.Object[] r7 = java.util.Arrays.copyOf(r7, r8)
            java.lang.String r6 = r6.f78090e
            java.lang.String r6 = java.lang.String.format(r6, r7)
            return r6
        L26:
            int r1 = r7.f82542a
            ui.f r2 = r6.f78086a
            boolean r1 = r2.g(r1)
            r3 = 2
            if (r1 != 0) goto L51
            int r7 = r2.f76976a
            java.lang.String r7 = p446w0.M.a(r7, r9)
            int r8 = r2.f76977b
            java.lang.String r8 = p446w0.M.a(r8, r9)
            java.lang.Object[] r7 = new java.lang.Object[]{r7, r8}
            java.lang.Object[] r7 = java.util.Arrays.copyOf(r7, r3)
            int r8 = r7.length
            java.lang.Object[] r7 = java.util.Arrays.copyOf(r7, r8)
            java.lang.String r6 = r6.f78091f
            java.lang.String r6 = java.lang.String.format(r6, r7)
            return r6
        L51:
            w0.Z3 r1 = r6.f78087b
            r1.getClass()
            long r4 = r7.f82545d
            boolean r7 = r1.a(r4)
            if (r7 != 0) goto L7d
            java.lang.Long r7 = java.lang.Long.valueOf(r4)
            r8 = 0
            w0.H0 r1 = r6.f78089d
            java.lang.String r7 = r1.b(r7, r9, r8)
            java.lang.Object[] r7 = new java.lang.Object[]{r7}
            java.lang.Object[] r7 = java.util.Arrays.copyOf(r7, r0)
            int r8 = r7.length
            java.lang.Object[] r7 = java.util.Arrays.copyOf(r7, r8)
            java.lang.String r6 = r6.f78092g
            java.lang.String r6 = java.lang.String.format(r6, r7)
            return r6
        L7d:
            if (r8 != r0) goto L91
            java.lang.Long r7 = r6.f78095j
            if (r7 == 0) goto L88
            long r0 = r7.longValue()
            goto L8d
        L88:
            r0 = 9223372036854775807(0x7fffffffffffffff, double:NaN)
        L8d:
            int r7 = (r4 > r0 ? 1 : (r4 == r0 ? 0 : -1))
            if (r7 > 0) goto La2
        L91:
            if (r8 != r3) goto La5
            java.lang.Long r7 = r6.f78094i
            if (r7 == 0) goto L9c
            long r7 = r7.longValue()
            goto L9e
        L9c:
            r7 = -9223372036854775808
        L9e:
            int r7 = (r4 > r7 ? 1 : (r4 == r7 ? 0 : -1))
            if (r7 >= 0) goto La5
        La2:
            java.lang.String r6 = r6.f78093h
            return r6
        La5:
            java.lang.String r6 = ""
            return r6
    }
}
