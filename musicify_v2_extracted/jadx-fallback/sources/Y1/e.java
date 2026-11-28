package Y1;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final class e extends Y1.c {

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public float f26597e;

    public e(float r2) {
            r1 = this;
            r0 = 0
            r1.<init>(r0)
            r1.f26597e = r2
            return
    }

    @Override // Y1.c
    public final boolean equals(java.lang.Object r4) {
            r3 = this;
            r0 = 1
            if (r3 != r4) goto L4
            return r0
        L4:
            boolean r1 = r4 instanceof Y1.e
            r2 = 0
            if (r1 == 0) goto L25
            float r3 = r3.g()
            Y1.e r4 = (Y1.e) r4
            float r4 = r4.g()
            boolean r1 = java.lang.Float.isNaN(r3)
            if (r1 == 0) goto L20
            boolean r1 = java.lang.Float.isNaN(r4)
            if (r1 == 0) goto L20
            return r0
        L20:
            int r3 = (r3 > r4 ? 1 : (r3 == r4 ? 0 : -1))
            if (r3 != 0) goto L25
            return r0
        L25:
            return r2
    }

    @Override // Y1.c
    public final float g() {
            r2 = this;
            float r0 = r2.f26597e
            boolean r0 = java.lang.Float.isNaN(r0)
            if (r0 == 0) goto L1a
            char[] r0 = r2.f26593a
            if (r0 == 0) goto L1a
            int r0 = r0.length
            r1 = 1
            if (r0 < r1) goto L1a
            java.lang.String r0 = r2.f()
            float r0 = java.lang.Float.parseFloat(r0)
            r2.f26597e = r0
        L1a:
            float r2 = r2.f26597e
            return r2
    }

    @Override // Y1.c
    public final int hashCode() {
            r2 = this;
            int r0 = super.hashCode()
            int r0 = r0 * 31
            float r2 = r2.f26597e
            r1 = 0
            int r1 = (r2 > r1 ? 1 : (r2 == r1 ? 0 : -1))
            if (r1 == 0) goto L12
            int r2 = java.lang.Float.floatToIntBits(r2)
            goto L13
        L12:
            r2 = 0
        L13:
            int r0 = r0 + r2
            return r0
    }

    @Override // Y1.c
    public final int n() {
            r2 = this;
            float r0 = r2.f26597e
            boolean r0 = java.lang.Float.isNaN(r0)
            if (r0 == 0) goto L1b
            char[] r0 = r2.f26593a
            if (r0 == 0) goto L1b
            int r0 = r0.length
            r1 = 1
            if (r0 < r1) goto L1b
            java.lang.String r0 = r2.f()
            int r0 = java.lang.Integer.parseInt(r0)
            float r0 = (float) r0
            r2.f26597e = r0
        L1b:
            float r2 = r2.f26597e
            int r2 = (int) r2
            return r2
    }
}
