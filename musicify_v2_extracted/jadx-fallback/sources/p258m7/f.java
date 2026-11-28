package p258m7;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
public final class f extends p258m7.c {

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public static final /* synthetic */ int f65148k = 0;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public final int f65149i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public final int f65150j;

    /* JADX INFO: compiled from: MusicApp */
    public static final class a {
        public static void a(boolean r1, int r2, int r3, android.widget.ImageView... r4) {
                int r1 = com.apple.android.music.utils.F.a(r2, r3, r1)
                android.content.res.ColorStateList r1 = android.content.res.ColorStateList.valueOf(r1)
                java.lang.String r2 = "valueOf(...)"
                kotlin.jvm.internal.l.f(r1, r2)
                int r2 = r4.length
                r3 = 0
            Lf:
                if (r3 >= r2) goto L19
                r0 = r4[r3]
                r0.setImageTintList(r1)
                int r3 = r3 + 1
                goto Lf
            L19:
                return
        }

        public static void b(android.content.res.ColorStateList r3, android.widget.ImageView... r4) {
                java.lang.String r0 = "tintList"
                kotlin.jvm.internal.l.g(r3, r0)
                java.lang.String r0 = "views"
                kotlin.jvm.internal.l.g(r4, r0)
                int r0 = r4.length
                r1 = 0
            Lc:
                if (r1 >= r0) goto L16
                r2 = r4[r1]
                r2.setImageTintList(r3)
                int r1 = r1 + 1
                goto Lc
            L16:
                return
        }

        public static p258m7.f c(android.content.Context r7, java.lang.String r8, com.apple.android.music.mediaapi.models.internals.Artwork r9) {
                if (r8 == 0) goto L8
                int r7 = com.apple.android.music.utils.F.o(r8)
            L6:
                r2 = r7
                goto L10
            L8:
                r8 = 2131099697(0x7f060031, float:1.7811755E38)
                int r7 = r7.getColor(r8)
                goto L6
            L10:
                m7.c$a r7 = p258m7.c.f65114g
                r7.getClass()
                boolean r1 = m7.c.a.b(r2, r9)
                com.apple.android.music.utils.F$e r7 = new com.apple.android.music.utils.F$e
                int r8 = android.graphics.Color.red(r2)
                int r9 = android.graphics.Color.green(r2)
                int r0 = android.graphics.Color.blue(r2)
                r7.<init>(r8, r9, r0)
                com.apple.android.music.utils.F r8 = com.apple.android.music.utils.F.f51085a
                r8.getClass()
                com.apple.android.music.utils.F$d r7 = com.apple.android.music.utils.F.m(r7)
                com.apple.android.music.utils.F$d r8 = com.apple.android.music.utils.F.d.a(r7)
                float r7 = r7.f51095b
                r9 = 1040522936(0x3e051eb8, float:0.13)
                int r7 = (r7 > r9 ? 1 : (r7 == r9 ? 0 : -1))
                r9 = 1
                if (r7 <= 0) goto L56
                float r7 = r8.f51094a
                float r0 = (float) r9
                r3 = 1038174126(0x3de147ae, float:0.11)
                float r3 = r3 * r7
                float r3 = r3 + r0
                float r7 = r7 / r3
                r8.f51094a = r7
                float r7 = r8.f51095b
                r3 = 1063675494(0x3f666666, float:0.9)
                float r3 = r3 * r7
                float r3 = r3 + r0
                float r7 = r7 / r3
                r8.f51095b = r7
            L56:
                float r7 = r8.f51094a
                r0 = 1043878380(0x3e3851ec, float:0.18)
                int r7 = (r7 > r0 ? 1 : (r7 == r0 ? 0 : -1))
                if (r7 >= 0) goto L61
                r8.f51094a = r0
            L61:
                com.apple.android.music.utils.F$e r7 = com.apple.android.music.utils.F.k(r8)
                int r8 = r7.f51099c
                int r3 = r7.f51097a
                int r7 = r7.f51098b
                int r7 = android.graphics.Color.rgb(r3, r7, r8)
                float r8 = com.apple.android.music.utils.F.b(r7)
                r3 = 1041865114(0x3e19999a, float:0.15)
                int r3 = (r8 > r3 ? 1 : (r8 == r3 ? 0 : -1))
                r4 = -16777216(0xffffffffff000000, float:-1.7014118E38)
                if (r3 <= 0) goto L85
                if (r1 == 0) goto L85
                r3 = 1048576000(0x3e800000, float:0.25)
                float r8 = r8 * r3
                int r7 = com.apple.android.music.utils.F.l(r8, r7, r4)
            L85:
                r3 = r7
                com.apple.android.music.utils.F$e r7 = new com.apple.android.music.utils.F$e
                int r8 = android.graphics.Color.red(r2)
                int r5 = android.graphics.Color.green(r2)
                int r6 = android.graphics.Color.blue(r2)
                r7.<init>(r8, r5, r6)
                com.apple.android.music.utils.F$d r7 = com.apple.android.music.utils.F.m(r7)
                com.apple.android.music.utils.F$d r7 = com.apple.android.music.utils.F.d.a(r7)
                float r8 = r7.f51094a
                int r8 = (r8 > r0 ? 1 : (r8 == r0 ? 0 : -1))
                if (r8 >= 0) goto La7
                r7.f51094a = r0
            La7:
                float r8 = r7.f51094a
                r0 = 1050253722(0x3e99999a, float:0.3)
                float r8 = java.lang.Math.min(r8, r0)
                r7.f51094a = r8
                float r8 = r7.f51095b
                r0 = 1040187392(0x3e000000, float:0.125)
                float r8 = java.lang.Math.min(r8, r0)
                r7.f51095b = r8
                com.apple.android.music.utils.F$e r7 = com.apple.android.music.utils.F.k(r7)
                int r8 = r7.f51099c
                int r0 = r7.f51097a
                int r7 = r7.f51098b
                int r7 = android.graphics.Color.rgb(r0, r7, r8)
                if (r1 == 0) goto Lcd
                r4 = -1
            Lcd:
                com.apple.android.music.utils.F$e r8 = new com.apple.android.music.utils.F$e
                int r0 = android.graphics.Color.red(r2)
                int r5 = android.graphics.Color.green(r2)
                int r6 = android.graphics.Color.blue(r2)
                r8.<init>(r0, r5, r6)
                com.apple.android.music.utils.F$d r8 = com.apple.android.music.utils.F.m(r8)
                float r8 = r8.f51094a
                ui.a r0 = new ui.a
                r5 = 1017370378(0x3ca3d70a, float:0.02)
                r6 = 1035489772(0x3db851ec, float:0.09)
                r0.<init>(r5, r6)
                m7.i$c r5 = m7.i.c.f65158a
                float r8 = com.apple.android.music.library3.librarypin.p.l(r8, r0, r5, r9)
                if (r1 != 0) goto L100
                r9 = 1032805417(0x3d8f5c29, float:0.07)
                float r8 = r8 - r9
                r9 = 0
                float r8 = java.lang.Math.max(r9, r8)
            L100:
                int r5 = com.apple.android.music.utils.F.e(r8, r4)
                com.apple.android.music.utils.F.b(r2)
                m7.f r0 = new m7.f
                r4 = r7
                r0.<init>(r1, r2, r3, r4, r5)
                return r0
        }

        public static p258m7.f d() {
                android.content.Context r0 = com.apple.android.music.U.a()
                r1 = 2131099697(0x7f060031, float:1.7811755E38)
                int r4 = r0.getColor(r1)
                m7.c$a r0 = p258m7.c.f65114g
                r0.getClass()
                r0 = 0
                boolean r3 = m7.c.a.b(r4, r0)
                m7.f r2 = new m7.f
                r7 = 0
                r5 = r4
                r6 = r4
                r2.<init>(r3, r4, r5, r6, r7)
                return r2
        }
    }

    /* JADX INFO: compiled from: MusicApp */
    public static final class b {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final int f65151a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public final int f65152b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public final android.graphics.PorterDuff.Mode f65153c;

        /* JADX INFO: compiled from: MusicApp */
        public static final class a {
            public static m7.f.b a(boolean r5) {
                    if (r5 == 0) goto L5
                    bc.a r0 = p036bc.i.f35805a
                    goto L7
                L5:
                    bc.a r0 = p036bc.t.f35860a
                L7:
                    r1 = 1017370378(0x3ca3d70a, float:0.02)
                    if (r5 != 0) goto L2b
                    m7.f$b r5 = new m7.f$b
                    long r2 = r0.f35640a
                    r4 = 1031127695(0x3d75c28f, float:0.06)
                    long r2 = V0.C2558y.b(r2, r4)
                    int r2 = F3.m.L(r2)
                    long r3 = r0.f35640a
                    long r0 = V0.C2558y.b(r3, r1)
                    int r0 = F3.m.L(r0)
                    android.graphics.PorterDuff$Mode r1 = android.graphics.PorterDuff.Mode.DARKEN
                    r5.<init>(r2, r0, r1)
                    return r5
                L2b:
                    m7.f$b r5 = new m7.f$b
                    long r2 = r0.l
                    r4 = 1025758986(0x3d23d70a, float:0.04)
                    long r2 = V0.C2558y.b(r2, r4)
                    int r2 = F3.m.L(r2)
                    long r3 = r0.l
                    long r0 = V0.C2558y.b(r3, r1)
                    int r0 = F3.m.L(r0)
                    android.graphics.PorterDuff$Mode r1 = android.graphics.PorterDuff.Mode.LIGHTEN
                    r5.<init>(r2, r0, r1)
                    return r5
            }
        }

        public b(int r2, int r3, android.graphics.PorterDuff.Mode r4) {
                r1 = this;
                java.lang.String r0 = "blendMode"
                kotlin.jvm.internal.l.g(r4, r0)
                r1.<init>()
                r1.f65151a = r2
                r1.f65152b = r3
                r1.f65153c = r4
                return
        }

        public final boolean equals(java.lang.Object r5) {
                r4 = this;
                r0 = 1
                if (r4 != r5) goto L4
                return r0
            L4:
                boolean r1 = r5 instanceof m7.f.b
                r2 = 0
                if (r1 != 0) goto La
                return r2
            La:
                m7.f$b r5 = (m7.f.b) r5
                int r1 = r5.f65151a
                int r3 = r4.f65151a
                if (r3 == r1) goto L13
                return r2
            L13:
                int r1 = r4.f65152b
                int r3 = r5.f65152b
                if (r1 == r3) goto L1a
                return r2
            L1a:
                android.graphics.PorterDuff$Mode r4 = r4.f65153c
                android.graphics.PorterDuff$Mode r5 = r5.f65153c
                if (r4 == r5) goto L21
                return r2
            L21:
                return r0
        }

        public final int hashCode() {
                r3 = this;
                int r0 = r3.f65151a
                int r0 = java.lang.Integer.hashCode(r0)
                r1 = 31
                int r0 = r0 * r1
                int r2 = r3.f65152b
                int r0 = I.W.a(r2, r0, r1)
                android.graphics.PorterDuff$Mode r3 = r3.f65153c
                int r3 = r3.hashCode()
                int r3 = r3 + r0
                return r3
        }

        public final java.lang.String toString() {
                r2 = this;
                java.lang.StringBuilder r0 = new java.lang.StringBuilder
                java.lang.String r1 = "SearchBarColors(fillColor="
                r0.<init>(r1)
                int r1 = r2.f65151a
                r0.append(r1)
                java.lang.String r1 = ", strokeColor="
                r0.append(r1)
                int r1 = r2.f65152b
                r0.append(r1)
                java.lang.String r1 = ", blendMode="
                r0.append(r1)
                android.graphics.PorterDuff$Mode r2 = r2.f65153c
                r0.append(r2)
                java.lang.String r2 = ")"
                r0.append(r2)
                java.lang.String r2 = r0.toString()
                return r2
        }
    }

    public f(boolean r2, int r3, int r4, int r5, int r6) {
            r1 = this;
            r0 = 0
            r1.<init>(r3, r4, r2, r0)
            r1.f65149i = r5
            r1.f65150j = r6
            return
    }

    @Override // p258m7.c
    public final int b() {
            r1 = this;
            boolean r0 = com.apple.android.music.utils.ExtensionsKt.o()
            if (r0 == 0) goto L9
            int r1 = r1.f65149i
            return r1
        L9:
            int r1 = r1.f65117b
            return r1
    }
}
