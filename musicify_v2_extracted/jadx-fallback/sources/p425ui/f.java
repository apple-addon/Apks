package p425ui;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public final class f extends p425ui.d implements p425ui.c<java.lang.Integer> {

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public static final p425ui.f f76983d = null;

    static {
            ui.f r0 = new ui.f
            r1 = 1
            r2 = 0
            r0.<init>(r1, r2, r1)
            p425ui.f.f76983d = r0
            return
    }

    @Override // p425ui.c
    public final java.lang.Comparable e() {
            r0 = this;
            int r0 = r0.f76976a
            java.lang.Integer r0 = java.lang.Integer.valueOf(r0)
            return r0
    }

    @Override // p425ui.d
    public final boolean equals(java.lang.Object r3) {
            r2 = this;
            boolean r0 = r3 instanceof p425ui.f
            if (r0 == 0) goto L23
            boolean r0 = r2.isEmpty()
            if (r0 == 0) goto L13
            r0 = r3
            ui.f r0 = (p425ui.f) r0
            boolean r0 = r0.isEmpty()
            if (r0 != 0) goto L21
        L13:
            ui.f r3 = (p425ui.f) r3
            int r0 = r3.f76976a
            int r1 = r2.f76976a
            if (r1 != r0) goto L23
            int r3 = r3.f76977b
            int r2 = r2.f76977b
            if (r2 != r3) goto L23
        L21:
            r2 = 1
            return r2
        L23:
            r2 = 0
            return r2
    }

    @Override // p425ui.c
    public final java.lang.Comparable f() {
            r0 = this;
            int r0 = r0.f76977b
            java.lang.Integer r0 = java.lang.Integer.valueOf(r0)
            return r0
    }

    public final boolean g(int r2) {
            r1 = this;
            int r0 = r1.f76976a
            if (r0 > r2) goto La
            int r1 = r1.f76977b
            if (r2 > r1) goto La
            r1 = 1
            return r1
        La:
            r1 = 0
            return r1
    }

    @Override // p425ui.d
    public final int hashCode() {
            r1 = this;
            boolean r0 = r1.isEmpty()
            if (r0 == 0) goto L8
            r1 = -1
            return r1
        L8:
            int r0 = r1.f76976a
            int r0 = r0 * 31
            int r1 = r1.f76977b
            int r0 = r0 + r1
            return r0
    }

    @Override // p425ui.d, p425ui.c
    public final boolean isEmpty() {
            r1 = this;
            int r0 = r1.f76976a
            int r1 = r1.f76977b
            if (r0 <= r1) goto L8
            r1 = 1
            return r1
        L8:
            r1 = 0
            return r1
    }

    @Override // p425ui.d
    public final java.lang.String toString() {
            r2 = this;
            java.lang.StringBuilder r0 = new java.lang.StringBuilder
            r0.<init>()
            int r1 = r2.f76976a
            r0.append(r1)
            java.lang.String r1 = ".."
            r0.append(r1)
            int r2 = r2.f76977b
            r0.append(r2)
            java.lang.String r2 = r0.toString()
            return r2
    }
}
