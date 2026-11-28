package O4;

/* JADX INFO: renamed from: O4.p, reason: case insensitive filesystem */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final class C1806p extends O4.N<java.lang.Long> {
    @Override // O4.N
    public final java.lang.Object a(java.lang.String r7, android.os.Bundle r8) {
            r6 = this;
            java.lang.String r6 = "bundle"
            kotlin.jvm.internal.l.g(r8, r6)
            java.lang.String r6 = "key"
            kotlin.jvm.internal.l.g(r7, r6)
            r0 = -9223372036854775808
            long r2 = r8.getLong(r7, r0)
            int r6 = (r2 > r0 ? 1 : (r2 == r0 ? 0 : -1))
            if (r6 != 0) goto L27
            r0 = 9223372036854775807(0x7fffffffffffffff, double:NaN)
            long r4 = r8.getLong(r7, r0)
            int r6 = (r4 > r0 ? 1 : (r4 == r0 ? 0 : -1))
            if (r6 == 0) goto L22
            goto L27
        L22:
            B3.h.n(r7)
            r6 = 0
            throw r6
        L27:
            java.lang.Long r6 = java.lang.Long.valueOf(r2)
            return r6
    }

    @Override // O4.N
    public final java.lang.String b() {
            r0 = this;
            java.lang.String r0 = "long"
            return r0
    }

    @Override // O4.N
    public final java.lang.Long d(java.lang.String r4) {
            r3 = this;
            java.lang.String r3 = "value"
            kotlin.jvm.internal.l.g(r4, r3)
            java.lang.String r3 = "L"
            r0 = 0
            boolean r3 = Gj.w.x(r4, r3, r0)
            java.lang.String r1 = "substring(...)"
            if (r3 == 0) goto L1e
            int r3 = r4.length()
            int r3 = r3 + (-1)
            java.lang.String r3 = r4.substring(r0, r3)
            kotlin.jvm.internal.l.f(r3, r1)
            goto L1f
        L1e:
            r3 = r4
        L1f:
            java.lang.String r2 = "0x"
            boolean r4 = Gj.w.E(r4, r2, r0)
            if (r4 == 0) goto L39
            r4 = 2
            java.lang.String r3 = r3.substring(r4)
            kotlin.jvm.internal.l.f(r3, r1)
            r4 = 16
            Gj.C1149a.h(r4)
            long r3 = java.lang.Long.parseLong(r3, r4)
            goto L3d
        L39:
            long r3 = java.lang.Long.parseLong(r3)
        L3d:
            java.lang.Long r3 = java.lang.Long.valueOf(r3)
            return r3
    }

    @Override // O4.N
    public final void e(android.os.Bundle r3, java.lang.String r4, java.lang.Long r5) {
            r2 = this;
            java.lang.Number r5 = (java.lang.Number) r5
            long r0 = r5.longValue()
            java.lang.String r2 = "key"
            kotlin.jvm.internal.l.g(r4, r2)
            r3.putLong(r4, r0)
            return
    }
}
