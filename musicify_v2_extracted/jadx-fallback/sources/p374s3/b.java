package p374s3;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final class b implements androidx.lifecycle.e0.c {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final p374s3.e<?>[] f75178a;

    public b(p374s3.e<?>... r2) {
            r1 = this;
            java.lang.String r0 = "initializers"
            kotlin.jvm.internal.l.g(r2, r0)
            r1.<init>()
            r1.f75178a = r2
            return
    }

    @Override // androidx.lifecycle.e0.c
    public final androidx.lifecycle.b0 b(java.lang.Class r6, p374s3.d r7) {
            r5 = this;
            vi.d r6 = p287ni.a.k(r6)
            s3.e<?>[] r5 = r5.f75178a
            int r0 = r5.length
            java.lang.Object[] r5 = java.util.Arrays.copyOf(r5, r0)
            s3.e[] r5 = (p374s3.e[]) r5
            java.lang.String r0 = "initializers"
            kotlin.jvm.internal.l.g(r5, r0)
            int r0 = r5.length
            r1 = 0
        L14:
            r2 = 0
            if (r1 >= r0) goto L25
            r3 = r5[r1]
            vi.d<T extends androidx.lifecycle.b0> r4 = r3.f75180a
            boolean r4 = kotlin.jvm.internal.l.c(r4, r6)
            if (r4 == 0) goto L22
            goto L26
        L22:
            int r1 = r1 + 1
            goto L14
        L25:
            r3 = r2
        L26:
            if (r3 == 0) goto L31
            oi.l<s3.a, T extends androidx.lifecycle.b0> r5 = r3.f75181b
            java.lang.Object r5 = r5.invoke(r7)
            r2 = r5
            androidx.lifecycle.b0 r2 = (androidx.lifecycle.b0) r2
        L31:
            if (r2 == 0) goto L34
            return r2
        L34:
            java.lang.StringBuilder r5 = new java.lang.StringBuilder
            java.lang.String r7 = "No initializer set for given class "
            r5.<init>(r7)
            java.lang.String r6 = r6.h()
            r5.append(r6)
            java.lang.String r5 = r5.toString()
            java.lang.IllegalArgumentException r6 = new java.lang.IllegalArgumentException
            java.lang.String r5 = r5.toString()
            r6.<init>(r5)
            throw r6
    }
}
