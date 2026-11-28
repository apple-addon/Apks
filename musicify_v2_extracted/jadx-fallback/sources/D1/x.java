package D1;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final class x {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final D1.f f2529a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final D1.p f2530b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final int f2531c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final int f2532d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final java.lang.Object f2533e;

    public x(D1.f r1, D1.p r2, int r3, int r4, java.lang.Object r5) {
            r0 = this;
            r0.<init>()
            r0.f2529a = r1
            r0.f2530b = r2
            r0.f2531c = r3
            r0.f2532d = r4
            r0.f2533e = r5
            return
    }

    public final boolean equals(java.lang.Object r5) {
            r4 = this;
            r0 = 1
            if (r4 != r5) goto L4
            return r0
        L4:
            boolean r1 = r5 instanceof D1.x
            r2 = 0
            if (r1 != 0) goto La
            return r2
        La:
            D1.x r5 = (D1.x) r5
            D1.f r1 = r5.f2529a
            D1.f r3 = r4.f2529a
            boolean r1 = kotlin.jvm.internal.l.c(r3, r1)
            if (r1 != 0) goto L17
            return r2
        L17:
            D1.p r1 = r4.f2530b
            D1.p r3 = r5.f2530b
            boolean r1 = kotlin.jvm.internal.l.c(r1, r3)
            if (r1 != 0) goto L22
            return r2
        L22:
            int r1 = r4.f2531c
            int r3 = r5.f2531c
            if (r1 != r3) goto L3a
            int r1 = r4.f2532d
            int r3 = r5.f2532d
            if (r1 != r3) goto L3a
            java.lang.Object r4 = r4.f2533e
            java.lang.Object r5 = r5.f2533e
            boolean r4 = kotlin.jvm.internal.l.c(r4, r5)
            if (r4 != 0) goto L39
            return r2
        L39:
            return r0
        L3a:
            return r2
    }

    public final int hashCode() {
            r4 = this;
            r0 = 0
            D1.f r1 = r4.f2529a
            if (r1 != 0) goto L7
            r1 = r0
            goto Lb
        L7:
            int r1 = r1.hashCode()
        Lb:
            r2 = 31
            int r1 = r1 * r2
            D1.p r3 = r4.f2530b
            int r3 = r3.f2521a
            int r1 = r1 + r3
            int r1 = r1 * r2
            int r3 = r4.f2531c
            int r1 = I.W.a(r3, r1, r2)
            int r3 = r4.f2532d
            int r1 = I.W.a(r3, r1, r2)
            java.lang.Object r4 = r4.f2533e
            if (r4 != 0) goto L25
            goto L29
        L25:
            int r0 = r4.hashCode()
        L29:
            int r1 = r1 + r0
            return r1
    }

    public final java.lang.String toString() {
            r4 = this;
            java.lang.StringBuilder r0 = new java.lang.StringBuilder
            java.lang.String r1 = "TypefaceRequest(fontFamily="
            r0.<init>(r1)
            D1.f r1 = r4.f2529a
            r0.append(r1)
            java.lang.String r1 = ", fontWeight="
            r0.append(r1)
            D1.p r1 = r4.f2530b
            r0.append(r1)
            java.lang.String r1 = ", fontStyle="
            r0.append(r1)
            java.lang.String r1 = "Invalid"
            r2 = 1
            int r3 = r4.f2531c
            if (r3 != 0) goto L25
            java.lang.String r3 = "Normal"
            goto L2b
        L25:
            if (r3 != r2) goto L2a
            java.lang.String r3 = "Italic"
            goto L2b
        L2a:
            r3 = r1
        L2b:
            r0.append(r3)
            java.lang.String r3 = ", fontSynthesis="
            r0.append(r3)
            int r3 = r4.f2532d
            if (r3 != 0) goto L3a
            java.lang.String r1 = "None"
            goto L4c
        L3a:
            if (r3 != r2) goto L3f
            java.lang.String r1 = "Weight"
            goto L4c
        L3f:
            r2 = 2
            if (r3 != r2) goto L45
            java.lang.String r1 = "Style"
            goto L4c
        L45:
            r2 = 65535(0xffff, float:9.1834E-41)
            if (r3 != r2) goto L4c
            java.lang.String r1 = "All"
        L4c:
            r0.append(r1)
            java.lang.String r1 = ", resourceLoaderCacheKey="
            r0.append(r1)
            java.lang.Object r4 = r4.f2533e
            r0.append(r4)
            r4 = 41
            r0.append(r4)
            java.lang.String r4 = r0.toString()
            return r4
    }
}
