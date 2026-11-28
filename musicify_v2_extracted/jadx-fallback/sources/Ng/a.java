package Ng;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public final class a extends Ng.j {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final java.lang.String f13436a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final java.util.ArrayList f13437b;

    public a(java.lang.String r1, java.util.ArrayList r2) {
            r0 = this;
            r0.<init>()
            if (r1 == 0) goto La
            r0.f13436a = r1
            r0.f13437b = r2
            return
        La:
            java.lang.NullPointerException r0 = new java.lang.NullPointerException
            java.lang.String r1 = "Null userAgent"
            r0.<init>(r1)
            throw r0
    }

    @Override // Ng.j
    public final java.util.List<java.lang.String> a() {
            r0 = this;
            java.util.ArrayList r0 = r0.f13437b
            return r0
    }

    @Override // Ng.j
    public final java.lang.String b() {
            r0 = this;
            java.lang.String r0 = r0.f13436a
            return r0
    }

    public final boolean equals(java.lang.Object r3) {
            r2 = this;
            if (r3 != r2) goto L3
            goto L21
        L3:
            boolean r0 = r3 instanceof Ng.j
            if (r0 == 0) goto L23
            Ng.j r3 = (Ng.j) r3
            java.lang.String r0 = r3.b()
            java.lang.String r1 = r2.f13436a
            boolean r0 = r1.equals(r0)
            if (r0 == 0) goto L23
            java.util.ArrayList r2 = r2.f13437b
            java.util.List r3 = r3.a()
            boolean r2 = r2.equals(r3)
            if (r2 == 0) goto L23
        L21:
            r2 = 1
            return r2
        L23:
            r2 = 0
            return r2
    }

    public final int hashCode() {
            r2 = this;
            java.lang.String r0 = r2.f13436a
            int r0 = r0.hashCode()
            r1 = 1000003(0xf4243, float:1.401303E-39)
            r0 = r0 ^ r1
            int r0 = r0 * r1
            java.util.ArrayList r2 = r2.f13437b
            int r2 = r2.hashCode()
            r2 = r2 ^ r0
            return r2
    }

    public final java.lang.String toString() {
            r2 = this;
            java.lang.StringBuilder r0 = new java.lang.StringBuilder
            java.lang.String r1 = "HeartBeatResult{userAgent="
            r0.<init>(r1)
            java.lang.String r1 = r2.f13436a
            r0.append(r1)
            java.lang.String r1 = ", usedDates="
            r0.append(r1)
            java.util.ArrayList r2 = r2.f13437b
            r0.append(r2)
            java.lang.String r2 = "}"
            r0.append(r2)
            java.lang.String r2 = r0.toString()
            return r2
    }
}
