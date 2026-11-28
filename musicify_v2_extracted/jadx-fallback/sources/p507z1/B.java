package p507z1;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final class B {

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public static final p507z1.B f86235c = null;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final boolean f86236a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final int f86237b;

    static {
            z1.B r0 = new z1.B
            r0.<init>()
            p507z1.B.f86235c = r0
            return
    }

    public B() {
            r1 = this;
            r0 = 0
            r1.<init>(r0, r0)
            return
    }

    public B(int r1) {
            r0 = this;
            r0.<init>()
            r1 = 0
            r0.f86236a = r1
            r0.f86237b = r1
            return
    }

    public B(int r1, boolean r2) {
            r0 = this;
            r0.<init>()
            r0.f86236a = r2
            r0.f86237b = r1
            return
    }

    public final boolean equals(java.lang.Object r5) {
            r4 = this;
            r0 = 1
            if (r4 != r5) goto L4
            return r0
        L4:
            boolean r1 = r5 instanceof p507z1.B
            r2 = 0
            if (r1 != 0) goto La
            return r2
        La:
            z1.B r5 = (p507z1.B) r5
            boolean r1 = r5.f86236a
            boolean r3 = r4.f86236a
            if (r3 == r1) goto L13
            return r2
        L13:
            int r5 = r5.f86237b
            int r4 = r4.f86237b
            if (r4 != r5) goto L1a
            return r0
        L1a:
            return r2
    }

    public final int hashCode() {
            r1 = this;
            boolean r0 = r1.f86236a
            int r0 = java.lang.Boolean.hashCode(r0)
            int r0 = r0 * 31
            int r1 = r1.f86237b
            int r1 = java.lang.Integer.hashCode(r1)
            int r1 = r1 + r0
            return r1
    }

    public final java.lang.String toString() {
            r2 = this;
            java.lang.StringBuilder r0 = new java.lang.StringBuilder
            java.lang.String r1 = "PlatformParagraphStyle(includeFontPadding="
            r0.<init>(r1)
            boolean r1 = r2.f86236a
            r0.append(r1)
            java.lang.String r1 = ", emojiSupportMatch="
            r0.append(r1)
            int r2 = r2.f86237b
            java.lang.String r2 = p507z1.C7025m.a(r2)
            r0.append(r2)
            r2 = 41
            r0.append(r2)
            java.lang.String r2 = r0.toString()
            return r2
    }
}
