package Gj;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public final class g implements java.util.Iterator<java.lang.String>, p328pi.a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final java.lang.String f5548a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public int f5549b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public int f5550c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public int f5551d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public int f5552e;

    public g(java.lang.String r2) {
            r1 = this;
            java.lang.String r0 = "string"
            kotlin.jvm.internal.l.g(r2, r0)
            r1.<init>()
            r1.f5548a = r2
            return
    }

    @Override // java.util.Iterator
    public final boolean hasNext() {
            r9 = this;
            int r0 = r9.f5549b
            r1 = 0
            r2 = 1
            if (r0 == 0) goto La
            if (r0 != r2) goto L9
            return r2
        L9:
            return r1
        La:
            int r0 = r9.f5552e
            r3 = 2
            if (r0 >= 0) goto L12
            r9.f5549b = r3
            return r1
        L12:
            java.lang.String r0 = r9.f5548a
            int r1 = r0.length()
            int r4 = r9.f5550c
            int r5 = r0.length()
        L1e:
            if (r4 >= r5) goto L43
            char r6 = r0.charAt(r4)
            r7 = 13
            r8 = 10
            if (r6 == r8) goto L2f
            if (r6 == r7) goto L2f
            int r4 = r4 + 1
            goto L1e
        L2f:
            if (r6 != r7) goto L40
            int r1 = r4 + 1
            int r5 = r0.length()
            if (r1 >= r5) goto L40
            char r0 = r0.charAt(r1)
            if (r0 != r8) goto L40
            goto L41
        L40:
            r3 = r2
        L41:
            r1 = r4
            goto L44
        L43:
            r3 = -1
        L44:
            r9.f5549b = r2
            r9.f5552e = r3
            r9.f5551d = r1
            return r2
    }

    @Override // java.util.Iterator
    public final java.lang.String next() {
            r3 = this;
            boolean r0 = r3.hasNext()
            if (r0 == 0) goto L1d
            r0 = 0
            r3.f5549b = r0
            int r0 = r3.f5551d
            int r1 = r3.f5550c
            int r2 = r3.f5552e
            int r2 = r2 + r0
            r3.f5550c = r2
            java.lang.String r3 = r3.f5548a
            java.lang.CharSequence r3 = r3.subSequence(r1, r0)
            java.lang.String r3 = r3.toString()
            return r3
        L1d:
            java.util.NoSuchElementException r3 = new java.util.NoSuchElementException
            r3.<init>()
            throw r3
    }

    @Override // java.util.Iterator
    public final void remove() {
            r1 = this;
            java.lang.UnsupportedOperationException r1 = new java.lang.UnsupportedOperationException
            java.lang.String r0 = "Operation is not supported for read-only collection"
            r1.<init>(r0)
            throw r1
    }
}
