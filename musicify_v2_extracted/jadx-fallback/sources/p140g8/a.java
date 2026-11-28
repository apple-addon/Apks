package p140g8;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
public final class a {

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public static final java.util.Set<D1.n> f58662g = null;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final int f58663a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final long f58664b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final boolean f58665c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public long f58666d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public java.lang.String f58667e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public int f58668f;

    static {
            D1.n r0 = new D1.n
            r1 = 0
            r0.<init>(r1)
            D1.n r1 = new D1.n
            r2 = 1
            r1.<init>(r2)
            D1.n[] r0 = new D1.n[]{r0, r1}
            java.util.Set r0 = p042bi.n.q0(r0)
            p140g8.a.f58662g = r0
            return
    }

    public a(int r1, long r2, boolean r4, long r5, java.lang.String r7) {
            r0 = this;
            r0.<init>()
            r0.f58663a = r1
            r0.f58664b = r2
            r0.f58665c = r4
            r0.f58666d = r5
            r0.f58667e = r7
            boolean r1 = O1.p.d(r2)
            if (r1 == 0) goto L32
            long r1 = r0.f58666d
            boolean r1 = O1.p.d(r1)
            if (r1 != 0) goto L2e
            long r1 = r0.f58666d
            long r3 = O1.p.f14409c
            boolean r1 = O1.p.a(r1, r3)
            if (r1 == 0) goto L26
            goto L2e
        L26:
            java.lang.IllegalArgumentException r0 = new java.lang.IllegalArgumentException
            java.lang.String r1 = "leading argument must be SP unit type"
            r0.<init>(r1)
            throw r0
        L2e:
            r1 = 0
            r0.f58668f = r1
            return
        L32:
            java.lang.IllegalArgumentException r0 = new java.lang.IllegalArgumentException
            java.lang.String r1 = "fontSize argument must be SP unit type"
            r0.<init>(r1)
            throw r0
    }

    public a(long r10, int r12, int r13, long r14) {
            r9 = this;
            r0 = r13 & 4
            if (r0 == 0) goto L7
            r0 = 0
        L5:
            r5 = r0
            goto L9
        L7:
            r0 = 1
            goto L5
        L9:
            r13 = r13 & 8
            if (r13 == 0) goto Lf
            long r14 = O1.p.f14409c
        Lf:
            r6 = r14
            r8 = 0
            r1 = r9
            r3 = r10
            r2 = r12
            r1.<init>(r2, r3, r5, r6, r8)
            return
    }

    public static p140g8.a a(p140g8.a r9, long r10, long r12, int r14) {
            r0 = r14 & 1
            if (r0 == 0) goto L8
            int r0 = r9.f58663a
        L6:
            r2 = r0
            goto Lc
        L8:
            r0 = 2131296271(0x7f09000f, float:1.8210454E38)
            goto L6
        Lc:
            r0 = r14 & 2
            if (r0 == 0) goto L12
            long r10 = r9.f58664b
        L12:
            r3 = r10
            boolean r5 = r9.f58665c
            r10 = r14 & 8
            if (r10 == 0) goto L1b
            long r12 = r9.f58666d
        L1b:
            r6 = r12
            java.lang.String r8 = r9.f58667e
            r9.getClass()
            g8.a r1 = new g8.a
            r1.<init>(r2, r3, r5, r6, r8)
            return r1
    }

    public final android.graphics.Typeface b(android.content.Context r4) {
            r3 = this;
            java.lang.String r0 = "context"
            kotlin.jvm.internal.l.g(r4, r0)
            com.apple.android.music.utils.i1 r0 = com.apple.android.music.utils.i1.f51301b
            I.Q r1 = new I.Q
            r2 = 8
            r1.<init>(r3, r2)
            r0.getClass()
            r0 = 0
            android.graphics.Typeface r0 = com.apple.android.music.utils.i1.B(r4, r0, r3, r1)
            if (r0 != 0) goto L28
            android.content.res.Resources r4 = r4.getResources()
            int r3 = r3.f58663a
            android.graphics.Typeface r3 = r4.getFont(r3)
            java.lang.String r4 = "getFont(...)"
            kotlin.jvm.internal.l.f(r3, r4)
            return r3
        L28:
            return r0
    }

    public final p140g8.a c(p506z0.InterfaceC6988n r8) {
            r7 = this;
            r0 = -91973157(0xfffffffffa8499db, float:-3.4425187E35)
            r8.P(r0)
            r2 = 0
            r4 = 0
            r6 = 31
            r1 = r7
            g8.a r7 = a(r1, r2, r4, r6)
            z0.J r0 = androidx.compose.ui.platform.AndroidCompositionLocals_androidKt.f29973c
            java.lang.Object r0 = r8.y(r0)
            android.content.res.Resources r0 = (android.content.res.Resources) r0
            r1 = 2131427356(0x7f0b001c, float:1.8476326E38)
            int r0 = r0.getInteger(r1)
            r7.f58668f = r0
            r8.J()
            return r7
    }

    public final p507z1.X d(p506z0.InterfaceC6988n r22) {
            r21 = this;
            r0 = r21
            r1 = r22
            r2 = 746987560(0x2c862028, float:3.812079E-12)
            r1.P(r2)
            int r2 = r0.f58668f
            D1.n r3 = new D1.n
            r3.<init>(r2)
            java.util.Set<D1.n> r2 = p140g8.a.f58662g
            boolean r2 = r2.contains(r3)
            r3 = 0
            if (r2 == 0) goto L23
            int r2 = r0.f58668f
            D1.n r4 = new D1.n
            r4.<init>(r2)
            r11 = r4
            goto L24
        L23:
            r11 = r3
        L24:
            r2 = 1028614067(0x3d4f67b3, float:0.050636005)
            r1.P(r2)
            z0.E1 r2 = androidx.compose.ui.platform.AndroidCompositionLocals_androidKt.f29972b
            java.lang.Object r4 = r1.y(r2)
            android.content.Context r4 = (android.content.Context) r4
            android.graphics.Typeface r4 = r0.b(r4)
            r1.J()
            D1.s r12 = D1.b.b(r4)
            java.lang.Object r2 = r1.y(r2)
            android.content.Context r2 = (android.content.Context) r2
            android.content.res.Resources r4 = r2.getResources()
            r5 = 2131034141(0x7f05001d, float:1.7678791E38)
            boolean r4 = r4.getBoolean(r5)
            float r2 = com.apple.android.music.utils.i1.A(r2, r3, r0, r3, r4)
            r3 = 8589934592(0x200000000, double:4.243991582E-314)
            long r14 = O1.q.p(r3, r2)
            long r2 = r0.f58666d
            java.lang.String r13 = r0.f58667e
            z1.X r5 = new z1.X
            r16 = 0
            r17 = 0
            r6 = 0
            long r8 = r0.f58664b
            r10 = 0
            r20 = 12451605(0xbdff15, float:1.7448415E-38)
            r18 = r2
            r5.<init>(r6, r8, r10, r11, r12, r13, r14, r16, r17, r18, r20)
            r1.J()
            return r5
    }

    public final boolean equals(java.lang.Object r8) {
            r7 = this;
            r0 = 1
            if (r7 != r8) goto L4
            return r0
        L4:
            boolean r1 = r8 instanceof p140g8.a
            r2 = 0
            if (r1 != 0) goto La
            return r2
        La:
            g8.a r8 = (p140g8.a) r8
            int r1 = r8.f58663a
            int r3 = r7.f58663a
            if (r3 == r1) goto L13
            return r2
        L13:
            long r3 = r7.f58664b
            long r5 = r8.f58664b
            boolean r1 = O1.p.a(r3, r5)
            if (r1 != 0) goto L1e
            return r2
        L1e:
            boolean r1 = r7.f58665c
            boolean r3 = r8.f58665c
            if (r1 == r3) goto L25
            return r2
        L25:
            long r3 = r7.f58666d
            long r5 = r8.f58666d
            boolean r1 = O1.p.a(r3, r5)
            if (r1 != 0) goto L30
            return r2
        L30:
            java.lang.String r7 = r7.f58667e
            java.lang.String r8 = r8.f58667e
            boolean r7 = kotlin.jvm.internal.l.c(r7, r8)
            if (r7 != 0) goto L3b
            return r2
        L3b:
            return r0
    }

    public final int hashCode() {
            r4 = this;
            int r0 = r4.f58663a
            int r0 = java.lang.Integer.hashCode(r0)
            r1 = 31
            int r0 = r0 * r1
            O1.r[] r2 = O1.p.f14408b
            long r2 = r4.f58664b
            int r0 = F9.h.b(r0, r1, r2)
            boolean r2 = r4.f58665c
            int r0 = F9.j.b(r0, r1, r2)
            long r2 = r4.f58666d
            int r0 = F9.h.b(r0, r1, r2)
            java.lang.String r4 = r4.f58667e
            if (r4 != 0) goto L23
            r4 = 0
            goto L27
        L23:
            int r4 = r4.hashCode()
        L27:
            int r0 = r0 + r4
            return r0
    }

    public final java.lang.String toString() {
            r5 = this;
            long r0 = r5.f58664b
            java.lang.String r0 = O1.p.e(r0)
            long r1 = r5.f58666d
            java.lang.String r1 = O1.p.e(r1)
            java.lang.String r2 = r5.f58667e
            java.lang.StringBuilder r3 = new java.lang.StringBuilder
            java.lang.String r4 = "FontInfo(font="
            r3.<init>(r4)
            int r4 = r5.f58663a
            r3.append(r4)
            java.lang.String r4 = ", fontSize="
            r3.append(r4)
            r3.append(r0)
            java.lang.String r0 = ", isRounded="
            r3.append(r0)
            boolean r5 = r5.f58665c
            r3.append(r5)
            java.lang.String r5 = ", leading="
            r3.append(r5)
            r3.append(r1)
            java.lang.String r5 = ", fontFeatureSettings="
            r3.append(r5)
            java.lang.String r5 = ")"
            java.lang.String r5 = J3.B.a(r3, r2, r5)
            return r5
    }
}
