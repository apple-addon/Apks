package p501yg;

/* JADX INFO: renamed from: yg.b, reason: case insensitive filesystem */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public final class C6922b extends p501yg.F {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final java.lang.String f85433b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final java.lang.String f85434c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final int f85435d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final java.lang.String f85436e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final java.lang.String f85437f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final java.lang.String f85438g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final java.lang.String f85439h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public final java.lang.String f85440i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public final java.lang.String f85441j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public final yg.F.e f85442k;
    public final yg.F.d l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    public final yg.F.a f85443m;

    /* JADX INFO: renamed from: yg.b$a */
    /* JADX INFO: compiled from: MusicApp */
    public static final class a extends yg.F.b {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public java.lang.String f85444a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public java.lang.String f85445b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public int f85446c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        public java.lang.String f85447d;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        public java.lang.String f85448e;

        /* JADX INFO: renamed from: f, reason: collision with root package name */
        public java.lang.String f85449f;

        /* JADX INFO: renamed from: g, reason: collision with root package name */
        public java.lang.String f85450g;

        /* JADX INFO: renamed from: h, reason: collision with root package name */
        public java.lang.String f85451h;

        /* JADX INFO: renamed from: i, reason: collision with root package name */
        public java.lang.String f85452i;

        /* JADX INFO: renamed from: j, reason: collision with root package name */
        public yg.F.e f85453j;

        /* JADX INFO: renamed from: k, reason: collision with root package name */
        public yg.F.d f85454k;
        public yg.F.a l;

        /* JADX INFO: renamed from: m, reason: collision with root package name */
        public byte f85455m;

        public final p501yg.C6922b a() {
                r15 = this;
                byte r0 = r15.f85455m
                r1 = 1
                if (r0 != r1) goto L38
                java.lang.String r0 = r15.f85444a
                if (r0 == 0) goto L38
                java.lang.String r0 = r15.f85445b
                if (r0 == 0) goto L38
                java.lang.String r0 = r15.f85447d
                if (r0 == 0) goto L38
                java.lang.String r0 = r15.f85451h
                if (r0 == 0) goto L38
                java.lang.String r0 = r15.f85452i
                if (r0 != 0) goto L1a
                goto L38
            L1a:
                yg.b r2 = new yg.b
                java.lang.String r3 = r15.f85444a
                java.lang.String r4 = r15.f85445b
                int r5 = r15.f85446c
                java.lang.String r6 = r15.f85447d
                java.lang.String r7 = r15.f85448e
                java.lang.String r8 = r15.f85449f
                java.lang.String r9 = r15.f85450g
                java.lang.String r10 = r15.f85451h
                java.lang.String r11 = r15.f85452i
                yg.F$e r12 = r15.f85453j
                yg.F$d r13 = r15.f85454k
                yg.F$a r14 = r15.l
                r2.<init>(r3, r4, r5, r6, r7, r8, r9, r10, r11, r12, r13, r14)
                return r2
            L38:
                java.lang.StringBuilder r0 = new java.lang.StringBuilder
                r0.<init>()
                java.lang.String r2 = r15.f85444a
                if (r2 != 0) goto L46
                java.lang.String r2 = " sdkVersion"
                r0.append(r2)
            L46:
                java.lang.String r2 = r15.f85445b
                if (r2 != 0) goto L4f
                java.lang.String r2 = " gmpAppId"
                r0.append(r2)
            L4f:
                byte r2 = r15.f85455m
                r1 = r1 & r2
                if (r1 != 0) goto L59
                java.lang.String r1 = " platform"
                r0.append(r1)
            L59:
                java.lang.String r1 = r15.f85447d
                if (r1 != 0) goto L62
                java.lang.String r1 = " installationUuid"
                r0.append(r1)
            L62:
                java.lang.String r1 = r15.f85451h
                if (r1 != 0) goto L6b
                java.lang.String r1 = " buildVersion"
                r0.append(r1)
            L6b:
                java.lang.String r15 = r15.f85452i
                if (r15 != 0) goto L74
                java.lang.String r15 = " displayVersion"
                r0.append(r15)
            L74:
                java.lang.IllegalStateException r15 = new java.lang.IllegalStateException
                java.lang.String r1 = "Missing required properties:"
                java.lang.String r0 = A3.f.d(r1, r0)
                r15.<init>(r0)
                throw r15
        }
    }

    public C6922b(java.lang.String r1, java.lang.String r2, int r3, java.lang.String r4, java.lang.String r5, java.lang.String r6, java.lang.String r7, java.lang.String r8, java.lang.String r9, yg.F.e r10, yg.F.d r11, yg.F.a r12) {
            r0 = this;
            r0.<init>()
            r0.f85433b = r1
            r0.f85434c = r2
            r0.f85435d = r3
            r0.f85436e = r4
            r0.f85437f = r5
            r0.f85438g = r6
            r0.f85439h = r7
            r0.f85440i = r8
            r0.f85441j = r9
            r0.f85442k = r10
            r0.l = r11
            r0.f85443m = r12
            return
    }

    @Override // p501yg.F
    public final yg.F.a a() {
            r0 = this;
            yg.F$a r0 = r0.f85443m
            return r0
    }

    @Override // p501yg.F
    public final java.lang.String b() {
            r0 = this;
            java.lang.String r0 = r0.f85439h
            return r0
    }

    @Override // p501yg.F
    public final java.lang.String c() {
            r0 = this;
            java.lang.String r0 = r0.f85440i
            return r0
    }

    @Override // p501yg.F
    public final java.lang.String d() {
            r0 = this;
            java.lang.String r0 = r0.f85441j
            return r0
    }

    @Override // p501yg.F
    public final java.lang.String e() {
            r0 = this;
            java.lang.String r0 = r0.f85438g
            return r0
    }

    public final boolean equals(java.lang.Object r3) {
            r2 = this;
            if (r3 != r2) goto L4
            goto Lcc
        L4:
            boolean r0 = r3 instanceof p501yg.F
            if (r0 == 0) goto Lce
            yg.F r3 = (p501yg.F) r3
            java.lang.String r0 = r3.k()
            java.lang.String r1 = r2.f85433b
            boolean r0 = r1.equals(r0)
            if (r0 == 0) goto Lce
            java.lang.String r0 = r2.f85434c
            java.lang.String r1 = r3.g()
            boolean r0 = r0.equals(r1)
            if (r0 == 0) goto Lce
            int r0 = r2.f85435d
            int r1 = r3.j()
            if (r0 != r1) goto Lce
            java.lang.String r0 = r2.f85436e
            java.lang.String r1 = r3.h()
            boolean r0 = r0.equals(r1)
            if (r0 == 0) goto Lce
            java.lang.String r0 = r2.f85437f
            if (r0 != 0) goto L41
            java.lang.String r0 = r3.f()
            if (r0 != 0) goto Lce
            goto L4b
        L41:
            java.lang.String r1 = r3.f()
            boolean r0 = r0.equals(r1)
            if (r0 == 0) goto Lce
        L4b:
            java.lang.String r0 = r2.f85438g
            if (r0 != 0) goto L56
            java.lang.String r0 = r3.e()
            if (r0 != 0) goto Lce
            goto L60
        L56:
            java.lang.String r1 = r3.e()
            boolean r0 = r0.equals(r1)
            if (r0 == 0) goto Lce
        L60:
            java.lang.String r0 = r2.f85439h
            if (r0 != 0) goto L6b
            java.lang.String r0 = r3.b()
            if (r0 != 0) goto Lce
            goto L75
        L6b:
            java.lang.String r1 = r3.b()
            boolean r0 = r0.equals(r1)
            if (r0 == 0) goto Lce
        L75:
            java.lang.String r0 = r2.f85440i
            java.lang.String r1 = r3.c()
            boolean r0 = r0.equals(r1)
            if (r0 == 0) goto Lce
            java.lang.String r0 = r2.f85441j
            java.lang.String r1 = r3.d()
            boolean r0 = r0.equals(r1)
            if (r0 == 0) goto Lce
            yg.F$e r0 = r2.f85442k
            if (r0 != 0) goto L98
            yg.F$e r0 = r3.l()
            if (r0 != 0) goto Lce
            goto La2
        L98:
            yg.F$e r1 = r3.l()
            boolean r0 = r0.equals(r1)
            if (r0 == 0) goto Lce
        La2:
            yg.F$d r0 = r2.l
            if (r0 != 0) goto Lad
            yg.F$d r0 = r3.i()
            if (r0 != 0) goto Lce
            goto Lb7
        Lad:
            yg.F$d r1 = r3.i()
            boolean r0 = r0.equals(r1)
            if (r0 == 0) goto Lce
        Lb7:
            yg.F$a r2 = r2.f85443m
            if (r2 != 0) goto Lc2
            yg.F$a r2 = r3.a()
            if (r2 != 0) goto Lce
            goto Lcc
        Lc2:
            yg.F$a r3 = r3.a()
            boolean r2 = r2.equals(r3)
            if (r2 == 0) goto Lce
        Lcc:
            r2 = 1
            return r2
        Lce:
            r2 = 0
            return r2
    }

    @Override // p501yg.F
    public final java.lang.String f() {
            r0 = this;
            java.lang.String r0 = r0.f85437f
            return r0
    }

    @Override // p501yg.F
    public final java.lang.String g() {
            r0 = this;
            java.lang.String r0 = r0.f85434c
            return r0
    }

    @Override // p501yg.F
    public final java.lang.String h() {
            r0 = this;
            java.lang.String r0 = r0.f85436e
            return r0
    }

    public final int hashCode() {
            r4 = this;
            java.lang.String r0 = r4.f85433b
            int r0 = r0.hashCode()
            r1 = 1000003(0xf4243, float:1.401303E-39)
            r0 = r0 ^ r1
            int r0 = r0 * r1
            java.lang.String r2 = r4.f85434c
            int r2 = r2.hashCode()
            r0 = r0 ^ r2
            int r0 = r0 * r1
            int r2 = r4.f85435d
            r0 = r0 ^ r2
            int r0 = r0 * r1
            java.lang.String r2 = r4.f85436e
            int r2 = r2.hashCode()
            r0 = r0 ^ r2
            int r0 = r0 * r1
            r2 = 0
            java.lang.String r3 = r4.f85437f
            if (r3 != 0) goto L26
            r3 = r2
            goto L2a
        L26:
            int r3 = r3.hashCode()
        L2a:
            r0 = r0 ^ r3
            int r0 = r0 * r1
            java.lang.String r3 = r4.f85438g
            if (r3 != 0) goto L32
            r3 = r2
            goto L36
        L32:
            int r3 = r3.hashCode()
        L36:
            r0 = r0 ^ r3
            int r0 = r0 * r1
            java.lang.String r3 = r4.f85439h
            if (r3 != 0) goto L3e
            r3 = r2
            goto L42
        L3e:
            int r3 = r3.hashCode()
        L42:
            r0 = r0 ^ r3
            int r0 = r0 * r1
            java.lang.String r3 = r4.f85440i
            int r3 = r3.hashCode()
            r0 = r0 ^ r3
            int r0 = r0 * r1
            java.lang.String r3 = r4.f85441j
            int r3 = r3.hashCode()
            r0 = r0 ^ r3
            int r0 = r0 * r1
            yg.F$e r3 = r4.f85442k
            if (r3 != 0) goto L5a
            r3 = r2
            goto L5e
        L5a:
            int r3 = r3.hashCode()
        L5e:
            r0 = r0 ^ r3
            int r0 = r0 * r1
            yg.F$d r3 = r4.l
            if (r3 != 0) goto L66
            r3 = r2
            goto L6a
        L66:
            int r3 = r3.hashCode()
        L6a:
            r0 = r0 ^ r3
            int r0 = r0 * r1
            yg.F$a r4 = r4.f85443m
            if (r4 != 0) goto L71
            goto L75
        L71:
            int r2 = r4.hashCode()
        L75:
            r4 = r0 ^ r2
            return r4
    }

    @Override // p501yg.F
    public final yg.F.d i() {
            r0 = this;
            yg.F$d r0 = r0.l
            return r0
    }

    @Override // p501yg.F
    public final int j() {
            r0 = this;
            int r0 = r0.f85435d
            return r0
    }

    @Override // p501yg.F
    public final java.lang.String k() {
            r0 = this;
            java.lang.String r0 = r0.f85433b
            return r0
    }

    @Override // p501yg.F
    public final yg.F.e l() {
            r0 = this;
            yg.F$e r0 = r0.f85442k
            return r0
    }

    @Override // p501yg.F
    public final p501yg.C6922b.a m() {
            r2 = this;
            yg.b$a r0 = new yg.b$a
            r0.<init>()
            java.lang.String r1 = r2.f85433b
            r0.f85444a = r1
            java.lang.String r1 = r2.f85434c
            r0.f85445b = r1
            int r1 = r2.f85435d
            r0.f85446c = r1
            java.lang.String r1 = r2.f85436e
            r0.f85447d = r1
            java.lang.String r1 = r2.f85437f
            r0.f85448e = r1
            java.lang.String r1 = r2.f85438g
            r0.f85449f = r1
            java.lang.String r1 = r2.f85439h
            r0.f85450g = r1
            java.lang.String r1 = r2.f85440i
            r0.f85451h = r1
            java.lang.String r1 = r2.f85441j
            r0.f85452i = r1
            yg.F$e r1 = r2.f85442k
            r0.f85453j = r1
            yg.F$d r1 = r2.l
            r0.f85454k = r1
            yg.F$a r2 = r2.f85443m
            r0.l = r2
            r2 = 1
            r0.f85455m = r2
            return r0
    }

    public final java.lang.String toString() {
            r2 = this;
            java.lang.StringBuilder r0 = new java.lang.StringBuilder
            java.lang.String r1 = "CrashlyticsReport{sdkVersion="
            r0.<init>(r1)
            java.lang.String r1 = r2.f85433b
            r0.append(r1)
            java.lang.String r1 = ", gmpAppId="
            r0.append(r1)
            java.lang.String r1 = r2.f85434c
            r0.append(r1)
            java.lang.String r1 = ", platform="
            r0.append(r1)
            int r1 = r2.f85435d
            r0.append(r1)
            java.lang.String r1 = ", installationUuid="
            r0.append(r1)
            java.lang.String r1 = r2.f85436e
            r0.append(r1)
            java.lang.String r1 = ", firebaseInstallationId="
            r0.append(r1)
            java.lang.String r1 = r2.f85437f
            r0.append(r1)
            java.lang.String r1 = ", firebaseAuthenticationToken="
            r0.append(r1)
            java.lang.String r1 = r2.f85438g
            r0.append(r1)
            java.lang.String r1 = ", appQualitySessionId="
            r0.append(r1)
            java.lang.String r1 = r2.f85439h
            r0.append(r1)
            java.lang.String r1 = ", buildVersion="
            r0.append(r1)
            java.lang.String r1 = r2.f85440i
            r0.append(r1)
            java.lang.String r1 = ", displayVersion="
            r0.append(r1)
            java.lang.String r1 = r2.f85441j
            r0.append(r1)
            java.lang.String r1 = ", session="
            r0.append(r1)
            yg.F$e r1 = r2.f85442k
            r0.append(r1)
            java.lang.String r1 = ", ndkPayload="
            r0.append(r1)
            yg.F$d r1 = r2.l
            r0.append(r1)
            java.lang.String r1 = ", appExitInfo="
            r0.append(r1)
            yg.F$a r2 = r2.f85443m
            r0.append(r2)
            java.lang.String r2 = "}"
            r0.append(r2)
            java.lang.String r2 = r0.toString()
            return r2
    }
}
