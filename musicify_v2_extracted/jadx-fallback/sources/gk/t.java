package gk;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public final class t extends gk.B {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final boolean f58935a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final p088dk.e f58936b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final java.lang.String f58937c;

    public t(java.io.Serializable r2, boolean r3, p088dk.e r4) {
            r1 = this;
            java.lang.String r0 = "body"
            kotlin.jvm.internal.l.g(r2, r0)
            r1.<init>()
            r1.f58935a = r3
            r1.f58936b = r4
            java.lang.String r2 = r2.toString()
            r1.f58937c = r2
            if (r4 == 0) goto L23
            boolean r1 = r4.isInline()
            if (r1 == 0) goto L1b
            goto L23
        L1b:
            java.lang.IllegalArgumentException r1 = new java.lang.IllegalArgumentException
            java.lang.String r2 = "Failed requirement."
            r1.<init>(r2)
            throw r1
        L23:
            return
    }

    @Override // gk.B
    public final java.lang.String d() {
            r0 = this;
            java.lang.String r0 = r0.f58937c
            return r0
    }

    public final boolean equals(java.lang.Object r3) {
            r2 = this;
            if (r2 != r3) goto L3
            goto L22
        L3:
            if (r3 == 0) goto L24
            java.lang.Class r0 = r3.getClass()
            java.lang.Class<gk.t> r1 = gk.t.class
            if (r1 == r0) goto Le
            goto L24
        Le:
            gk.t r3 = (gk.t) r3
            boolean r0 = r2.f58935a
            boolean r1 = r3.f58935a
            if (r0 == r1) goto L17
            goto L24
        L17:
            java.lang.String r2 = r2.f58937c
            java.lang.String r3 = r3.f58937c
            boolean r2 = kotlin.jvm.internal.l.c(r2, r3)
            if (r2 != 0) goto L22
            goto L24
        L22:
            r2 = 1
            return r2
        L24:
            r2 = 0
            return r2
    }

    @Override // gk.B
    public final boolean f() {
            r0 = this;
            boolean r0 = r0.f58935a
            return r0
    }

    public final int hashCode() {
            r1 = this;
            boolean r0 = r1.f58935a
            int r0 = java.lang.Boolean.hashCode(r0)
            int r0 = r0 * 31
            java.lang.String r1 = r1.f58937c
            int r1 = r1.hashCode()
            int r1 = r1 + r0
            return r1
    }

    @Override // gk.B
    public final java.lang.String toString() {
            r1 = this;
            boolean r0 = r1.f58935a
            java.lang.String r1 = r1.f58937c
            if (r0 == 0) goto L12
            java.lang.StringBuilder r0 = new java.lang.StringBuilder
            r0.<init>()
            hk.Y.a(r1, r0)
            java.lang.String r1 = r0.toString()
        L12:
            return r1
    }
}
