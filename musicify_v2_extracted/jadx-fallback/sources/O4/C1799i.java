package O4;

/* JADX INFO: renamed from: O4.i, reason: case insensitive filesystem */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final class C1799i extends O4.N<java.lang.Float> {
    @Override // O4.N
    public final java.lang.Object a(java.lang.String r2, android.os.Bundle r3) {
            r1 = this;
            java.lang.String r1 = "bundle"
            kotlin.jvm.internal.l.g(r3, r1)
            java.lang.String r1 = "key"
            kotlin.jvm.internal.l.g(r2, r1)
            r1 = 1
            float r0 = r3.getFloat(r2, r1)
            int r1 = (r0 > r1 ? 1 : (r0 == r1 ? 0 : -1))
            if (r1 != 0) goto L24
            r1 = 2139095039(0x7f7fffff, float:3.4028235E38)
            float r3 = r3.getFloat(r2, r1)
            int r1 = (r3 > r1 ? 1 : (r3 == r1 ? 0 : -1))
            if (r1 == 0) goto L1f
            goto L24
        L1f:
            B3.h.n(r2)
            r1 = 0
            throw r1
        L24:
            java.lang.Float r1 = java.lang.Float.valueOf(r0)
            return r1
    }

    @Override // O4.N
    public final java.lang.String b() {
            r0 = this;
            java.lang.String r0 = "float"
            return r0
    }

    @Override // O4.N
    public final java.lang.Float d(java.lang.String r1) {
            r0 = this;
            java.lang.String r0 = "value"
            kotlin.jvm.internal.l.g(r1, r0)
            float r0 = java.lang.Float.parseFloat(r1)
            java.lang.Float r0 = java.lang.Float.valueOf(r0)
            return r0
    }

    @Override // O4.N
    public final void e(android.os.Bundle r1, java.lang.String r2, java.lang.Float r3) {
            r0 = this;
            java.lang.Number r3 = (java.lang.Number) r3
            float r0 = r3.floatValue()
            java.lang.String r3 = "key"
            kotlin.jvm.internal.l.g(r2, r3)
            r1.putFloat(r2, r0)
            return
    }
}
