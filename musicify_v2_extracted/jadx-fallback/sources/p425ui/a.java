package p425ui;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public final class a implements p425ui.b<java.lang.Float> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final float f76974a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final float f76975b;

    public a(float r1, float r2) {
            r0 = this;
            r0.<init>()
            r0.f76974a = r1
            r0.f76975b = r2
            return
    }

    @Override // p425ui.b
    public final boolean d(java.lang.Comparable r1, java.lang.Comparable r2) {
            r0 = this;
            java.lang.Number r1 = (java.lang.Number) r1
            float r0 = r1.floatValue()
            java.lang.Number r2 = (java.lang.Number) r2
            float r1 = r2.floatValue()
            int r0 = (r0 > r1 ? 1 : (r0 == r1 ? 0 : -1))
            if (r0 > 0) goto L12
            r0 = 1
            return r0
        L12:
            r0 = 0
            return r0
    }

    @Override // p425ui.c
    public final java.lang.Comparable e() {
            r0 = this;
            float r0 = r0.f76974a
            java.lang.Float r0 = java.lang.Float.valueOf(r0)
            return r0
    }

    public final boolean equals(java.lang.Object r3) {
            r2 = this;
            boolean r0 = r3 instanceof p425ui.a
            if (r0 == 0) goto L27
            boolean r0 = r2.isEmpty()
            if (r0 == 0) goto L13
            r0 = r3
            ui.a r0 = (p425ui.a) r0
            boolean r0 = r0.isEmpty()
            if (r0 != 0) goto L25
        L13:
            ui.a r3 = (p425ui.a) r3
            float r0 = r3.f76974a
            float r1 = r2.f76974a
            int r0 = (r1 > r0 ? 1 : (r1 == r0 ? 0 : -1))
            if (r0 != 0) goto L27
            float r2 = r2.f76975b
            float r3 = r3.f76975b
            int r2 = (r2 > r3 ? 1 : (r2 == r3 ? 0 : -1))
            if (r2 != 0) goto L27
        L25:
            r2 = 1
            return r2
        L27:
            r2 = 0
            return r2
    }

    @Override // p425ui.c
    public final java.lang.Comparable f() {
            r0 = this;
            float r0 = r0.f76975b
            java.lang.Float r0 = java.lang.Float.valueOf(r0)
            return r0
    }

    public final int hashCode() {
            r1 = this;
            boolean r0 = r1.isEmpty()
            if (r0 == 0) goto L8
            r1 = -1
            return r1
        L8:
            float r0 = r1.f76974a
            int r0 = java.lang.Float.hashCode(r0)
            int r0 = r0 * 31
            float r1 = r1.f76975b
            int r1 = java.lang.Float.hashCode(r1)
            int r1 = r1 + r0
            return r1
    }

    @Override // p425ui.c
    public final boolean isEmpty() {
            r1 = this;
            float r0 = r1.f76974a
            float r1 = r1.f76975b
            int r1 = (r0 > r1 ? 1 : (r0 == r1 ? 0 : -1))
            if (r1 <= 0) goto La
            r1 = 1
            return r1
        La:
            r1 = 0
            return r1
    }

    public final java.lang.String toString() {
            r2 = this;
            java.lang.StringBuilder r0 = new java.lang.StringBuilder
            r0.<init>()
            float r1 = r2.f76974a
            r0.append(r1)
            java.lang.String r1 = ".."
            r0.append(r1)
            float r2 = r2.f76975b
            r0.append(r2)
            java.lang.String r2 = r0.toString()
            return r2
    }
}
