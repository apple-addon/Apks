package Fi;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public final class c implements Fi.b {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final p426uj.H f4438a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final java.util.Map<p087dj.f, p190ij.g<?>> f4439b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final Ei.b0 f4440c;

    public c(p426uj.H r2, java.util.Map r3, Ei.b0 r4) {
            r1 = this;
            r0 = 0
            if (r2 == 0) goto L14
            if (r3 == 0) goto Lf
            r1.<init>()
            r1.f4438a = r2
            r1.f4439b = r3
            r1.f4440c = r4
            return
        Lf:
            r1 = 1
            d(r1)
            throw r0
        L14:
            r1 = 0
            d(r1)
            throw r0
    }

    public static /* synthetic */ void d(int r10) {
            r0 = 5
            r1 = 4
            r2 = 3
            if (r10 == r2) goto Lc
            if (r10 == r1) goto Lc
            if (r10 == r0) goto Lc
            java.lang.String r3 = "Argument for @NotNull parameter '%s' of %s.%s must not be null"
            goto Le
        Lc:
            java.lang.String r3 = "@NotNull method %s.%s must not return null"
        Le:
            r4 = 2
            if (r10 == r2) goto L17
            if (r10 == r1) goto L17
            if (r10 == r0) goto L17
            r5 = r2
            goto L18
        L17:
            r5 = r4
        L18:
            java.lang.Object[] r5 = new java.lang.Object[r5]
            java.lang.String r6 = "kotlin/reflect/jvm/internal/impl/descriptors/annotations/AnnotationDescriptorImpl"
            r7 = 0
            r8 = 1
            if (r10 == r8) goto L35
            if (r10 == r4) goto L30
            if (r10 == r2) goto L2d
            if (r10 == r1) goto L2d
            if (r10 == r0) goto L2d
            java.lang.String r9 = "annotationType"
            r5[r7] = r9
            goto L39
        L2d:
            r5[r7] = r6
            goto L39
        L30:
            java.lang.String r9 = "source"
            r5[r7] = r9
            goto L39
        L35:
            java.lang.String r9 = "valueArguments"
            r5[r7] = r9
        L39:
            if (r10 == r2) goto L4c
            if (r10 == r1) goto L47
            if (r10 == r0) goto L42
            r5[r8] = r6
            goto L50
        L42:
            java.lang.String r6 = "getSource"
            r5[r8] = r6
            goto L50
        L47:
            java.lang.String r6 = "getAllValueArguments"
            r5[r8] = r6
            goto L50
        L4c:
            java.lang.String r6 = "getType"
            r5[r8] = r6
        L50:
            if (r10 == r2) goto L5a
            if (r10 == r1) goto L5a
            if (r10 == r0) goto L5a
            java.lang.String r6 = "<init>"
            r5[r4] = r6
        L5a:
            java.lang.String r3 = java.lang.String.format(r3, r5)
            if (r10 == r2) goto L6a
            if (r10 == r1) goto L6a
            if (r10 == r0) goto L6a
            java.lang.IllegalArgumentException r10 = new java.lang.IllegalArgumentException
            r10.<init>(r3)
            goto L6f
        L6a:
            java.lang.IllegalStateException r10 = new java.lang.IllegalStateException
            r10.<init>(r3)
        L6f:
            throw r10
    }

    @Override // Fi.b
    public final java.util.Map<p087dj.f, p190ij.g<?>> a() {
            r0 = this;
            java.util.Map<dj.f, ij.g<?>> r0 = r0.f4439b
            if (r0 == 0) goto L5
            return r0
        L5:
            r0 = 4
            d(r0)
            r0 = 0
            throw r0
    }

    @Override // Fi.b
    public final p087dj.c c() {
            r2 = this;
            Ei.e r2 = p232kj.d.d(r2)
            r0 = 0
            if (r2 == 0) goto L16
            boolean r1 = wj.l.f(r2)
            if (r1 != 0) goto Le
            goto Lf
        Le:
            r2 = r0
        Lf:
            if (r2 == 0) goto L16
            dj.c r2 = p232kj.d.c(r2)
            return r2
        L16:
            return r0
    }

    @Override // Fi.b
    public final p426uj.AbstractC6333z getType() {
            r0 = this;
            uj.H r0 = r0.f4438a
            if (r0 == 0) goto L5
            return r0
        L5:
            r0 = 3
            d(r0)
            r0 = 0
            throw r0
    }

    @Override // Fi.b
    public final Ei.b0 h() {
            r0 = this;
            Ei.b0 r0 = r0.f4440c
            if (r0 == 0) goto L5
            return r0
        L5:
            r0 = 5
            d(r0)
            r0 = 0
            throw r0
    }

    public final java.lang.String toString() {
            r2 = this;
            fj.q r0 = p130fj.n.f58189a
            r1 = 0
            java.lang.String r2 = r0.x(r2, r1)
            return r2
    }
}
