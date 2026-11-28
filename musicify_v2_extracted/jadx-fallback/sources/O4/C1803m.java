package O4;

/* JADX INFO: renamed from: O4.m, reason: case insensitive filesystem */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final class C1803m extends O4.N<java.lang.Integer> {
    @Override // O4.N
    public final java.lang.Object a(java.lang.String r1, android.os.Bundle r2) {
            r0 = this;
            java.lang.String r0 = "bundle"
            kotlin.jvm.internal.l.g(r2, r0)
            java.lang.String r0 = "key"
            kotlin.jvm.internal.l.g(r1, r0)
            int r0 = p218k5.b.a(r1, r2)
            java.lang.Integer r0 = java.lang.Integer.valueOf(r0)
            return r0
    }

    @Override // O4.N
    public final java.lang.String b() {
            r0 = this;
            java.lang.String r0 = "integer"
            return r0
    }

    @Override // O4.N
    public final java.lang.Integer d(java.lang.String r2) {
            r1 = this;
            java.lang.String r1 = "value"
            kotlin.jvm.internal.l.g(r2, r1)
            r1 = 0
            java.lang.String r0 = "0x"
            boolean r1 = Gj.w.E(r2, r0, r1)
            if (r1 == 0) goto L22
            r1 = 2
            java.lang.String r1 = r2.substring(r1)
            java.lang.String r2 = "substring(...)"
            kotlin.jvm.internal.l.f(r1, r2)
            r2 = 16
            Gj.C1149a.h(r2)
            int r1 = java.lang.Integer.parseInt(r1, r2)
            goto L26
        L22:
            int r1 = java.lang.Integer.parseInt(r2)
        L26:
            java.lang.Integer r1 = java.lang.Integer.valueOf(r1)
            return r1
    }

    @Override // O4.N
    public final void e(android.os.Bundle r1, java.lang.String r2, java.lang.Integer r3) {
            r0 = this;
            java.lang.Number r3 = (java.lang.Number) r3
            int r0 = r3.intValue()
            java.lang.String r3 = "key"
            kotlin.jvm.internal.l.g(r2, r3)
            r1.putInt(r2, r0)
            return
    }
}
