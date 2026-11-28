package Sb;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes3.dex */
public final class V {

    /* JADX INFO: compiled from: MusicApp */
    public static final class a {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final float f19863a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public final p140g8.a f19864b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public final p140g8.a f19865c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        public final float f19866d;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        public final float f19867e;

        /* JADX INFO: renamed from: f, reason: collision with root package name */
        public final float f19868f;

        public a(float r1, p140g8.a r2, p140g8.a r3, float r4, float r5, float r6) {
                r0 = this;
                r0.<init>()
                r0.f19863a = r1
                r0.f19864b = r2
                r0.f19865c = r3
                r0.f19866d = r4
                r0.f19867e = r5
                r0.f19868f = r6
                return
        }

        public final boolean equals(java.lang.Object r3) {
                r2 = this;
                if (r2 != r3) goto L3
                goto L4d
            L3:
                boolean r0 = r3 instanceof Sb.V.a
                if (r0 != 0) goto L8
                goto L4b
            L8:
                Sb.V$a r3 = (Sb.V.a) r3
                float r0 = r3.f19863a
                float r1 = r2.f19863a
                boolean r0 = O1.f.e(r1, r0)
                if (r0 != 0) goto L15
                goto L4b
            L15:
                g8.a r0 = r2.f19864b
                g8.a r1 = r3.f19864b
                boolean r0 = r0.equals(r1)
                if (r0 != 0) goto L20
                goto L4b
            L20:
                g8.a r0 = r2.f19865c
                g8.a r1 = r3.f19865c
                boolean r0 = r0.equals(r1)
                if (r0 != 0) goto L2b
                goto L4b
            L2b:
                float r0 = r2.f19866d
                float r1 = r3.f19866d
                boolean r0 = O1.f.e(r0, r1)
                if (r0 != 0) goto L36
                goto L4b
            L36:
                float r0 = r2.f19867e
                float r1 = r3.f19867e
                boolean r0 = O1.f.e(r0, r1)
                if (r0 != 0) goto L41
                goto L4b
            L41:
                float r2 = r2.f19868f
                float r3 = r3.f19868f
                boolean r2 = O1.f.e(r2, r3)
                if (r2 != 0) goto L4d
            L4b:
                r2 = 0
                return r2
            L4d:
                r2 = 1
                return r2
        }

        public final int hashCode() {
                r3 = this;
                float r0 = r3.f19863a
                int r0 = java.lang.Float.hashCode(r0)
                r1 = 31
                int r0 = r0 * r1
                g8.a r2 = r3.f19864b
                int r2 = r2.hashCode()
                int r2 = r2 + r0
                int r2 = r2 * r1
                g8.a r0 = r3.f19865c
                int r0 = r0.hashCode()
                int r0 = r0 + r2
                int r0 = r0 * r1
                float r2 = r3.f19866d
                int r0 = F9.g.b(r2, r0, r1)
                float r2 = r3.f19867e
                int r0 = F9.g.b(r2, r0, r1)
                float r3 = r3.f19868f
                int r3 = java.lang.Float.hashCode(r3)
                int r3 = r3 + r0
                return r3
        }

        public final java.lang.String toString() {
                r6 = this;
                float r0 = r6.f19863a
                java.lang.String r0 = O1.f.g(r0)
                float r1 = r6.f19866d
                java.lang.String r1 = O1.f.g(r1)
                float r2 = r6.f19867e
                java.lang.String r2 = O1.f.g(r2)
                float r3 = r6.f19868f
                java.lang.String r3 = O1.f.g(r3)
                java.lang.String r4 = "Size(badgeSize="
                java.lang.String r5 = ", monthFontInfo="
                java.lang.StringBuilder r0 = H.C1151a.h(r4, r0, r5)
                g8.a r4 = r6.f19864b
                r0.append(r4)
                java.lang.String r4 = ", dayFontInfo="
                r0.append(r4)
                g8.a r6 = r6.f19865c
                r0.append(r6)
                java.lang.String r6 = ", cornerRadius="
                r0.append(r6)
                r0.append(r1)
                java.lang.String r6 = ", topPadding="
                r0.append(r6)
                java.lang.String r6 = ", bottomPadding="
                java.lang.String r1 = ")"
                java.lang.String r6 = I3.C1283d.e(r0, r2, r6, r3, r1)
                return r6
        }
    }

    public static Sb.V.a a(p506z0.InterfaceC6988n r11) {
            r0 = 1835330748(0x6d64ecbc, float:4.4280485E27)
            r11.P(r0)
            Sb.V$a r1 = new Sb.V$a
            r0 = 64
            float r2 = (float) r0
            g8.a r3 = new g8.a
            z0.E1 r0 = Rb.n.f17010e
            java.lang.Object r4 = r11.y(r0)
            bc.g r4 = (p036bc.g) r4
            g8.a r4 = r4.f35719x
            java.lang.Object r5 = r11.y(r0)
            bc.g r5 = (p036bc.g) r5
            g8.a r5 = r5.f35719x
            z1.X r5 = r5.d(r11)
            z1.L r5 = r5.f86331a
            long r5 = r5.f86282b
            java.lang.Object r0 = r11.y(r0)
            bc.g r0 = (p036bc.g) r0
            g8.a r0 = r0.f35719x
            z1.X r0 = r0.d(r11)
            z1.y r0 = r0.f86332b
            long r8 = r0.f86422c
            r7 = 20
            int r0 = r4.f58663a
            r4 = r5
            r6 = r0
            r3.<init>(r4, r6, r7, r8)
            g8.a r4 = new g8.a
            r0 = 40
            long r5 = O1.q.k(r0)
            long r9 = O1.q.k(r0)
            r8 = 20
            r7 = 2131296287(0x7f09001f, float:1.8210486E38)
            r4.<init>(r5, r7, r8, r9)
            r0 = 12
            float r5 = (float) r0
            r0 = 4
            float r6 = (float) r0
            r0 = 2
            float r7 = (float) r0
            r1.<init>(r2, r3, r4, r5, r6, r7)
            r11.J()
            return r1
    }
}
