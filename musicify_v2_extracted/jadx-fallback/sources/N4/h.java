package N4;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final class h {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final android.os.Bundle f12792a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public N4.l f12793b;

    public h(N4.l r2, boolean r3) {
            r1 = this;
            r1.<init>()
            if (r2 == 0) goto L1b
            android.os.Bundle r0 = new android.os.Bundle
            r0.<init>()
            r1.f12792a = r0
            r1.f12793b = r2
            java.lang.String r1 = "selector"
            android.os.Bundle r2 = r2.f12823a
            r0.putBundle(r1, r2)
            java.lang.String r1 = "activeScan"
            r0.putBoolean(r1, r3)
            return
        L1b:
            java.lang.IllegalArgumentException r1 = new java.lang.IllegalArgumentException
            java.lang.String r2 = "selector must not be null"
            r1.<init>(r2)
            throw r1
    }

    public final void a() {
            r2 = this;
            N4.l r0 = r2.f12793b
            if (r0 != 0) goto L18
            android.os.Bundle r0 = r2.f12792a
            java.lang.String r1 = "selector"
            android.os.Bundle r0 = r0.getBundle(r1)
            N4.l r0 = N4.l.b(r0)
            r2.f12793b = r0
            if (r0 != 0) goto L18
            N4.l r0 = N4.l.f12822c
            r2.f12793b = r0
        L18:
            return
    }

    public final boolean b() {
            r1 = this;
            android.os.Bundle r1 = r1.f12792a
            java.lang.String r0 = "activeScan"
            boolean r1 = r1.getBoolean(r0)
            return r1
    }

    public final boolean equals(java.lang.Object r4) {
            r3 = this;
            boolean r0 = r4 instanceof N4.h
            r1 = 0
            if (r0 == 0) goto L23
            N4.h r4 = (N4.h) r4
            r3.a()
            N4.l r0 = r3.f12793b
            r4.a()
            N4.l r2 = r4.f12793b
            boolean r0 = r0.equals(r2)
            if (r0 == 0) goto L23
            boolean r3 = r3.b()
            boolean r4 = r4.b()
            if (r3 != r4) goto L23
            r3 = 1
            return r3
        L23:
            return r1
    }

    public final int hashCode() {
            r1 = this;
            r1.a()
            N4.l r0 = r1.f12793b
            int r0 = r0.hashCode()
            boolean r1 = r1.b()
            r1 = r1 ^ r0
            return r1
    }

    public final java.lang.String toString() {
            r2 = this;
            java.lang.StringBuilder r0 = new java.lang.StringBuilder
            java.lang.String r1 = "DiscoveryRequest{ selector="
            r0.<init>(r1)
            r2.a()
            N4.l r1 = r2.f12793b
            r0.append(r1)
            java.lang.String r1 = ", activeScan="
            r0.append(r1)
            boolean r1 = r2.b()
            r0.append(r1)
            java.lang.String r1 = ", isValid="
            r0.append(r1)
            r2.a()
            N4.l r2 = r2.f12793b
            r2.a()
            java.util.List<java.lang.String> r2 = r2.f12824b
            r1 = 0
            boolean r2 = r2.contains(r1)
            r2 = r2 ^ 1
            java.lang.String r1 = " }"
            java.lang.String r2 = J3.C1340h.b(r0, r2, r1)
            return r2
    }
}
