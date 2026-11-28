package com.apple.android.music.player2;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
public final class H {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final float f47262a = 0.0f;

    /* JADX INFO: compiled from: MusicApp */
    public static final class a {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final float f47263a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public final float f47264b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public final long f47265c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        public final long f47266d;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        public final V0.C2558y f47267e;

        /* JADX INFO: renamed from: f, reason: collision with root package name */
        public final V0.C2558y f47268f;

        public a(float r1, float r2, long r3, long r5, V0.C2558y r7, V0.C2558y r8) {
                r0 = this;
                r0.<init>()
                r0.f47263a = r1
                r0.f47264b = r2
                r0.f47265c = r3
                r0.f47266d = r5
                r0.f47267e = r7
                r0.f47268f = r8
                return
        }

        public final boolean equals(java.lang.Object r5) {
                r4 = this;
                if (r4 != r5) goto L3
                goto L4d
            L3:
                boolean r0 = r5 instanceof com.apple.android.music.player2.H.a
                if (r0 != 0) goto L8
                goto L4b
            L8:
                com.apple.android.music.player2.H$a r5 = (com.apple.android.music.player2.H.a) r5
                float r0 = r5.f47263a
                float r1 = r4.f47263a
                boolean r0 = O1.f.e(r1, r0)
                if (r0 != 0) goto L15
                goto L4b
            L15:
                float r0 = r4.f47264b
                float r1 = r5.f47264b
                boolean r0 = O1.f.e(r0, r1)
                if (r0 != 0) goto L20
                goto L4b
            L20:
                long r0 = r4.f47265c
                long r2 = r5.f47265c
                boolean r0 = V0.C2558y.c(r0, r2)
                if (r0 != 0) goto L2b
                goto L4b
            L2b:
                long r0 = r4.f47266d
                long r2 = r5.f47266d
                boolean r0 = V0.C2558y.c(r0, r2)
                if (r0 != 0) goto L36
                goto L4b
            L36:
                V0.y r0 = r4.f47267e
                V0.y r1 = r5.f47267e
                boolean r0 = r0.equals(r1)
                if (r0 != 0) goto L41
                goto L4b
            L41:
                V0.y r4 = r4.f47268f
                V0.y r5 = r5.f47268f
                boolean r4 = r4.equals(r5)
                if (r4 != 0) goto L4d
            L4b:
                r4 = 0
                return r4
            L4d:
                r4 = 1
                return r4
        }

        public final int hashCode() {
                r5 = this;
                float r0 = r5.f47263a
                int r0 = java.lang.Float.hashCode(r0)
                r1 = 31
                int r0 = r0 * r1
                float r2 = r5.f47264b
                int r0 = F9.g.b(r2, r0, r1)
                int r2 = V0.C2558y.f23312j
                long r2 = r5.f47265c
                int r0 = F9.h.b(r0, r1, r2)
                long r2 = r5.f47266d
                int r0 = F9.h.b(r0, r1, r2)
                r2 = 0
                V0.y r3 = r5.f47267e
                if (r3 != 0) goto L24
                r3 = r2
                goto L2a
            L24:
                long r3 = r3.f23313a
                int r3 = java.lang.Long.hashCode(r3)
            L2a:
                int r0 = r0 + r3
                int r0 = r0 * r1
                V0.y r5 = r5.f47268f
                if (r5 != 0) goto L31
                goto L37
            L31:
                long r1 = r5.f23313a
                int r2 = java.lang.Long.hashCode(r1)
            L37:
                int r0 = r0 + r2
                return r0
        }

        public final java.lang.String toString() {
                r7 = this;
                float r0 = r7.f47263a
                java.lang.String r0 = O1.f.g(r0)
                float r1 = r7.f47264b
                java.lang.String r1 = O1.f.g(r1)
                long r2 = r7.f47265c
                java.lang.String r2 = V0.C2558y.i(r2)
                long r3 = r7.f47266d
                java.lang.String r3 = V0.C2558y.i(r3)
                java.lang.String r4 = "Style(sizeContainer="
                java.lang.String r5 = ", sizeIcon="
                java.lang.String r6 = ", iconTintColor="
                java.lang.StringBuilder r0 = A6.m.b(r4, r0, r5, r1, r6)
                java.lang.String r1 = ", iconTintColorDisabled="
                java.lang.String r4 = ", backgroundColor="
                G4.A.c(r0, r2, r1, r3, r4)
                V0.y r1 = r7.f47267e
                r0.append(r1)
                java.lang.String r1 = ", backgroundColorDisabled="
                r0.append(r1)
                V0.y r7 = r7.f47268f
                r0.append(r7)
                java.lang.String r7 = ")"
                r0.append(r7)
                java.lang.String r7 = r0.toString()
                return r7
        }
    }

    static {
            r0 = 34
            float r0 = (float) r0
            com.apple.android.music.player2.H.f47262a = r0
            return
    }

    public static com.apple.android.music.player2.H.a a(float r10, float r11, long r12, long r14, p506z0.InterfaceC6988n r16, int r17) {
            r0 = r16
            r1 = -618901514(0xffffffffdb1c4ff6, float:-4.3998014E16)
            r0.P(r1)
            r1 = r17 & 2
            if (r1 == 0) goto Le
            float r11 = com.apple.android.music.player2.H.f47262a
        Le:
            r2 = r11
            r11 = r17 & 8
            if (r11 == 0) goto L28
            r11 = 1998862433(0x77243861, float:3.330782E33)
            r0.P(r11)
            z0.E1 r11 = Rb.n.f17009d
            java.lang.Object r11 = r0.y(r11)
            bc.a r11 = (p036bc.a) r11
            long r3 = r11.f35616C
            r0.J()
            r6 = r3
            goto L29
        L28:
            r6 = r14
        L29:
            r11 = -646153695(0xffffffffd97c7a21, float:-4.4416235E15)
            r0.P(r11)
            z0.E1 r11 = Rb.n.f17009d
            java.lang.Object r1 = r0.y(r11)
            bc.a r1 = (p036bc.a) r1
            long r3 = r1.f35646d
            r1 = 1056964608(0x3f000000, float:0.5)
            long r3 = V0.C2558y.b(r3, r1)
            r0.J()
            r1 = -1546859103(0xffffffffa3cccda1, float:-2.2204812E-17)
            r0.P(r1)
            java.lang.Object r11 = r0.y(r11)
            bc.a r11 = (p036bc.a) r11
            long r8 = r11.f35646d
            r11 = 1048576000(0x3e800000, float:0.25)
            long r8 = V0.C2558y.b(r8, r11)
            r0.J()
            com.apple.android.music.player2.H$a r1 = new com.apple.android.music.player2.H$a
            V0.y r11 = new V0.y
            r11.<init>(r3)
            V0.y r3 = new V0.y
            r3.<init>(r8)
            r8 = r11
            r4 = r12
            r9 = r3
            r3 = r10
            r1.<init>(r2, r3, r4, r6, r8, r9)
            r0.J()
            return r1
    }
}
