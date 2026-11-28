package p501yg;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public final class B extends p501yg.G {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final p501yg.C f85266a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final p501yg.E f85267b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final p501yg.D f85268c;

    public B(p501yg.C r1, p501yg.E r2, p501yg.D r3) {
            r0 = this;
            r0.<init>()
            r0.f85266a = r1
            r0.f85267b = r2
            r0.f85268c = r3
            return
    }

    @Override // p501yg.G
    public final yg.G.a a() {
            r0 = this;
            yg.C r0 = r0.f85266a
            return r0
    }

    @Override // p501yg.G
    public final yg.G.b b() {
            r0 = this;
            yg.D r0 = r0.f85268c
            return r0
    }

    @Override // p501yg.G
    public final yg.G.c c() {
            r0 = this;
            yg.E r0 = r0.f85267b
            return r0
    }

    public final boolean equals(java.lang.Object r3) {
            r2 = this;
            if (r3 != r2) goto L3
            goto L2d
        L3:
            boolean r0 = r3 instanceof p501yg.G
            if (r0 == 0) goto L2f
            yg.G r3 = (p501yg.G) r3
            yg.G$a r0 = r3.a()
            yg.C r1 = r2.f85266a
            boolean r0 = r1.equals(r0)
            if (r0 == 0) goto L2f
            yg.E r0 = r2.f85267b
            yg.G$c r1 = r3.c()
            boolean r0 = r0.equals(r1)
            if (r0 == 0) goto L2f
            yg.D r2 = r2.f85268c
            yg.G$b r3 = r3.b()
            boolean r2 = r2.equals(r3)
            if (r2 == 0) goto L2f
        L2d:
            r2 = 1
            return r2
        L2f:
            r2 = 0
            return r2
    }

    public final int hashCode() {
            r3 = this;
            yg.C r0 = r3.f85266a
            int r0 = r0.hashCode()
            r1 = 1000003(0xf4243, float:1.401303E-39)
            r0 = r0 ^ r1
            int r0 = r0 * r1
            yg.E r2 = r3.f85267b
            int r2 = r2.hashCode()
            r0 = r0 ^ r2
            int r0 = r0 * r1
            yg.D r3 = r3.f85268c
            int r3 = r3.hashCode()
            r3 = r3 ^ r0
            return r3
    }

    public final java.lang.String toString() {
            r2 = this;
            java.lang.StringBuilder r0 = new java.lang.StringBuilder
            java.lang.String r1 = "StaticSessionData{appData="
            r0.<init>(r1)
            yg.C r1 = r2.f85266a
            r0.append(r1)
            java.lang.String r1 = ", osData="
            r0.append(r1)
            yg.E r1 = r2.f85267b
            r0.append(r1)
            java.lang.String r1 = ", deviceData="
            r0.append(r1)
            yg.D r2 = r2.f85268c
            r0.append(r2)
            java.lang.String r2 = "}"
            r0.append(r2)
            java.lang.String r2 = r0.toString()
            return r2
    }
}
