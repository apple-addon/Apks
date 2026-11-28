package Tg;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public final class a extends Tg.d {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final java.lang.String f21516a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final java.lang.String f21517b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final java.lang.String f21518c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final Tg.b f21519d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final Tg.d.a f21520e;

    public a(java.lang.String r1, java.lang.String r2, java.lang.String r3, Tg.b r4, Tg.d.a r5) {
            r0 = this;
            r0.<init>()
            r0.f21516a = r1
            r0.f21517b = r2
            r0.f21518c = r3
            r0.f21519d = r4
            r0.f21520e = r5
            return
    }

    @Override // Tg.d
    public final Tg.f a() {
            r0 = this;
            Tg.b r0 = r0.f21519d
            return r0
    }

    @Override // Tg.d
    public final java.lang.String b() {
            r0 = this;
            java.lang.String r0 = r0.f21517b
            return r0
    }

    @Override // Tg.d
    public final java.lang.String c() {
            r0 = this;
            java.lang.String r0 = r0.f21518c
            return r0
    }

    @Override // Tg.d
    public final Tg.d.a d() {
            r0 = this;
            Tg.d$a r0 = r0.f21520e
            return r0
    }

    @Override // Tg.d
    public final java.lang.String e() {
            r0 = this;
            java.lang.String r0 = r0.f21516a
            return r0
    }

    public final boolean equals(java.lang.Object r3) {
            r2 = this;
            if (r3 != r2) goto L4
            goto L73
        L4:
            boolean r0 = r3 instanceof Tg.d
            if (r0 == 0) goto L75
            Tg.d r3 = (Tg.d) r3
            java.lang.String r0 = r2.f21516a
            if (r0 != 0) goto L15
            java.lang.String r0 = r3.e()
            if (r0 != 0) goto L75
            goto L1f
        L15:
            java.lang.String r1 = r3.e()
            boolean r0 = r0.equals(r1)
            if (r0 == 0) goto L75
        L1f:
            java.lang.String r0 = r2.f21517b
            if (r0 != 0) goto L2a
            java.lang.String r0 = r3.b()
            if (r0 != 0) goto L75
            goto L34
        L2a:
            java.lang.String r1 = r3.b()
            boolean r0 = r0.equals(r1)
            if (r0 == 0) goto L75
        L34:
            java.lang.String r0 = r2.f21518c
            if (r0 != 0) goto L3f
            java.lang.String r0 = r3.c()
            if (r0 != 0) goto L75
            goto L49
        L3f:
            java.lang.String r1 = r3.c()
            boolean r0 = r0.equals(r1)
            if (r0 == 0) goto L75
        L49:
            Tg.b r0 = r2.f21519d
            if (r0 != 0) goto L54
            Tg.f r0 = r3.a()
            if (r0 != 0) goto L75
            goto L5e
        L54:
            Tg.f r1 = r3.a()
            boolean r0 = r0.equals(r1)
            if (r0 == 0) goto L75
        L5e:
            Tg.d$a r2 = r2.f21520e
            if (r2 != 0) goto L69
            Tg.d$a r2 = r3.d()
            if (r2 != 0) goto L75
            goto L73
        L69:
            Tg.d$a r3 = r3.d()
            boolean r2 = r2.equals(r3)
            if (r2 == 0) goto L75
        L73:
            r2 = 1
            return r2
        L75:
            r2 = 0
            return r2
    }

    public final int hashCode() {
            r4 = this;
            r0 = 0
            java.lang.String r1 = r4.f21516a
            if (r1 != 0) goto L7
            r1 = r0
            goto Lb
        L7:
            int r1 = r1.hashCode()
        Lb:
            r2 = 1000003(0xf4243, float:1.401303E-39)
            r1 = r1 ^ r2
            int r1 = r1 * r2
            java.lang.String r3 = r4.f21517b
            if (r3 != 0) goto L16
            r3 = r0
            goto L1a
        L16:
            int r3 = r3.hashCode()
        L1a:
            r1 = r1 ^ r3
            int r1 = r1 * r2
            java.lang.String r3 = r4.f21518c
            if (r3 != 0) goto L22
            r3 = r0
            goto L26
        L22:
            int r3 = r3.hashCode()
        L26:
            r1 = r1 ^ r3
            int r1 = r1 * r2
            Tg.b r3 = r4.f21519d
            if (r3 != 0) goto L2e
            r3 = r0
            goto L32
        L2e:
            int r3 = r3.hashCode()
        L32:
            r1 = r1 ^ r3
            int r1 = r1 * r2
            Tg.d$a r4 = r4.f21520e
            if (r4 != 0) goto L39
            goto L3d
        L39:
            int r0 = r4.hashCode()
        L3d:
            r4 = r1 ^ r0
            return r4
    }

    public final java.lang.String toString() {
            r2 = this;
            java.lang.StringBuilder r0 = new java.lang.StringBuilder
            java.lang.String r1 = "InstallationResponse{uri="
            r0.<init>(r1)
            java.lang.String r1 = r2.f21516a
            r0.append(r1)
            java.lang.String r1 = ", fid="
            r0.append(r1)
            java.lang.String r1 = r2.f21517b
            r0.append(r1)
            java.lang.String r1 = ", refreshToken="
            r0.append(r1)
            java.lang.String r1 = r2.f21518c
            r0.append(r1)
            java.lang.String r1 = ", authToken="
            r0.append(r1)
            Tg.b r1 = r2.f21519d
            r0.append(r1)
            java.lang.String r1 = ", responseCode="
            r0.append(r1)
            Tg.d$a r2 = r2.f21520e
            r0.append(r2)
            java.lang.String r2 = "}"
            r0.append(r2)
            java.lang.String r2 = r0.toString()
            return r2
    }
}
