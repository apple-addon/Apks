package J7;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
@p044bk.h
public final class c {
    public static final J7.c.b Companion = null;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final java.lang.String f9288a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final java.lang.Integer f9289b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final java.lang.String f9290c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final java.lang.String f9291d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final java.lang.String f9292e;

    /* JADX INFO: compiled from: MusicApp */
    @p020ai.InterfaceC2824d
    public /* synthetic */ class a implements fk.C<J7.c> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public static final J7.c.a f9293a = null;
        private static final p088dk.e descriptor = null;

        static {
                J7.c$a r0 = new J7.c$a
                r0.<init>()
                J7.c.a.f9293a = r0
                fk.b0 r1 = new fk.b0
                java.lang.String r2 = "com.apple.android.music.commerce.network.CommerceError"
                r3 = 5
                r1.<init>(r2, r0, r3)
                java.lang.String r0 = "id"
                r2 = 1
                r1.j(r0, r2)
                java.lang.String r0 = "status"
                r1.j(r0, r2)
                java.lang.String r0 = "code"
                r1.j(r0, r2)
                java.lang.String r0 = "title"
                r1.j(r0, r2)
                java.lang.String r0 = "detail"
                r1.j(r0, r2)
                J7.c.a.descriptor = r1
                return
        }

        @Override // fk.C
        public final p044bk.c<?>[] childSerializers() {
                r6 = this;
                fk.o0 r6 = fk.o0.f58340a
                bk.c r0 = p066ck.a.b(r6)
                fk.J r1 = fk.J.f58272a
                bk.c r1 = p066ck.a.b(r1)
                bk.c r2 = p066ck.a.b(r6)
                bk.c r3 = p066ck.a.b(r6)
                bk.c r6 = p066ck.a.b(r6)
                r4 = 5
                bk.c[] r4 = new p044bk.c[r4]
                r5 = 0
                r4[r5] = r0
                r0 = 1
                r4[r0] = r1
                r0 = 2
                r4[r0] = r2
                r0 = 3
                r4[r0] = r3
                r0 = 4
                r4[r0] = r6
                return r4
        }

        @Override // p044bk.b
        public final java.lang.Object deserialize(ek.c r12) {
                r11 = this;
                java.lang.String r11 = "decoder"
                kotlin.jvm.internal.l.g(r12, r11)
                dk.e r11 = J7.c.a.descriptor
                ek.a r12 = r12.e(r11)
                r0 = 1
                r1 = 0
                r2 = 0
                r4 = r1
                r5 = r2
                r6 = r5
                r7 = r6
                r8 = r7
                r9 = r8
                r2 = r0
            L15:
                if (r2 == 0) goto L6f
                int r3 = r12.v0(r11)
                r10 = -1
                if (r3 == r10) goto L6d
                if (r3 == 0) goto L61
                if (r3 == r0) goto L55
                r10 = 2
                if (r3 == r10) goto L49
                r10 = 3
                if (r3 == r10) goto L3d
                r10 = 4
                if (r3 != r10) goto L37
                fk.o0 r3 = fk.o0.f58340a
                java.lang.Object r3 = r12.z0(r11, r10, r3, r9)
                r9 = r3
                java.lang.String r9 = (java.lang.String) r9
                r4 = r4 | 16
                goto L15
            L37:
                bk.k r11 = new bk.k
                r11.<init>(r3)
                throw r11
            L3d:
                fk.o0 r3 = fk.o0.f58340a
                java.lang.Object r3 = r12.z0(r11, r10, r3, r8)
                r8 = r3
                java.lang.String r8 = (java.lang.String) r8
                r4 = r4 | 8
                goto L15
            L49:
                fk.o0 r3 = fk.o0.f58340a
                java.lang.Object r3 = r12.z0(r11, r10, r3, r7)
                r7 = r3
                java.lang.String r7 = (java.lang.String) r7
                r4 = r4 | 4
                goto L15
            L55:
                fk.J r3 = fk.J.f58272a
                java.lang.Object r3 = r12.z0(r11, r0, r3, r6)
                r6 = r3
                java.lang.Integer r6 = (java.lang.Integer) r6
                r4 = r4 | 2
                goto L15
            L61:
                fk.o0 r3 = fk.o0.f58340a
                java.lang.Object r3 = r12.z0(r11, r1, r3, r5)
                r5 = r3
                java.lang.String r5 = (java.lang.String) r5
                r4 = r4 | 1
                goto L15
            L6d:
                r2 = r1
                goto L15
            L6f:
                r12.c(r11)
                J7.c r3 = new J7.c
                r3.<init>(r4, r5, r6, r7, r8, r9)
                return r3
        }

        @Override // p044bk.j, p044bk.b
        public final p088dk.e getDescriptor() {
                r0 = this;
                dk.e r0 = J7.c.a.descriptor
                return r0
        }

        @Override // p044bk.j
        public final void serialize(ek.d r4, java.lang.Object r5) {
                r3 = this;
                J7.c r5 = (J7.c) r5
                java.lang.String r3 = "encoder"
                kotlin.jvm.internal.l.g(r4, r3)
                java.lang.String r3 = "value"
                kotlin.jvm.internal.l.g(r5, r3)
                dk.e r3 = J7.c.a.descriptor
                ek.b r4 = r4.mo562e(r3)
                J7.c$b r0 = J7.c.Companion
                boolean r0 = r4.u0(r3)
                java.lang.String r1 = r5.f9288a
                if (r0 == 0) goto L1d
                goto L1f
            L1d:
                if (r1 == 0) goto L25
            L1f:
                fk.o0 r0 = fk.o0.f58340a
                r2 = 0
                r4.Z(r3, r2, r0, r1)
            L25:
                boolean r0 = r4.u0(r3)
                java.lang.Integer r1 = r5.f9289b
                if (r0 == 0) goto L2e
                goto L30
            L2e:
                if (r1 == 0) goto L36
            L30:
                fk.J r0 = fk.J.f58272a
                r2 = 1
                r4.Z(r3, r2, r0, r1)
            L36:
                boolean r0 = r4.u0(r3)
                java.lang.String r1 = r5.f9290c
                if (r0 == 0) goto L3f
                goto L41
            L3f:
                if (r1 == 0) goto L47
            L41:
                fk.o0 r0 = fk.o0.f58340a
                r2 = 2
                r4.Z(r3, r2, r0, r1)
            L47:
                boolean r0 = r4.u0(r3)
                java.lang.String r1 = r5.f9291d
                if (r0 == 0) goto L50
                goto L52
            L50:
                if (r1 == 0) goto L58
            L52:
                fk.o0 r0 = fk.o0.f58340a
                r2 = 3
                r4.Z(r3, r2, r0, r1)
            L58:
                boolean r0 = r4.u0(r3)
                java.lang.String r5 = r5.f9292e
                if (r0 == 0) goto L61
                goto L63
            L61:
                if (r5 == 0) goto L69
            L63:
                fk.o0 r0 = fk.o0.f58340a
                r1 = 4
                r4.Z(r3, r1, r0, r5)
            L69:
                r4.c(r3)
                return
        }
    }

    /* JADX INFO: compiled from: MusicApp */
    public static final class b {
        public b() {
                r0 = this;
                r0.<init>()
                return
        }

        public final p044bk.c<J7.c> serializer() {
                r0 = this;
                J7.c$a r0 = J7.c.a.f9293a
                return r0
        }
    }

    static {
            J7.c$b r0 = new J7.c$b
            r0.<init>()
            J7.c.Companion = r0
            return
    }

    public c() {
            r2 = this;
            r0 = 31
            r1 = 0
            r2.<init>(r1, r1, r1, r0)
            return
    }

    public /* synthetic */ c(int r3, java.lang.String r4, java.lang.Integer r5, java.lang.String r6, java.lang.String r7, java.lang.String r8) {
            r2 = this;
            r2.<init>()
            r0 = r3 & 1
            r1 = 0
            if (r0 != 0) goto Lb
            r2.f9288a = r1
            goto Ld
        Lb:
            r2.f9288a = r4
        Ld:
            r4 = r3 & 2
            if (r4 != 0) goto L14
            r2.f9289b = r1
            goto L16
        L14:
            r2.f9289b = r5
        L16:
            r4 = r3 & 4
            if (r4 != 0) goto L1d
            r2.f9290c = r1
            goto L1f
        L1d:
            r2.f9290c = r6
        L1f:
            r4 = r3 & 8
            if (r4 != 0) goto L26
            r2.f9291d = r1
            goto L28
        L26:
            r2.f9291d = r7
        L28:
            r3 = r3 & 16
            if (r3 != 0) goto L2f
            r2.f9292e = r1
            return
        L2f:
            r2.f9292e = r8
            return
    }

    public c(java.lang.Integer r3, java.lang.String r4, java.lang.String r5, int r6) {
            r2 = this;
            r0 = r6 & 2
            r1 = 0
            if (r0 == 0) goto L6
            r3 = r1
        L6:
            r0 = r6 & 8
            if (r0 == 0) goto Lb
            r4 = r1
        Lb:
            r6 = r6 & 16
            if (r6 == 0) goto L10
            r5 = r1
        L10:
            r2.<init>()
            r2.f9288a = r1
            r2.f9289b = r3
            r2.f9290c = r1
            r2.f9291d = r4
            r2.f9292e = r5
            return
    }

    public final boolean equals(java.lang.Object r5) {
            r4 = this;
            r0 = 1
            if (r4 != r5) goto L4
            return r0
        L4:
            boolean r1 = r5 instanceof J7.c
            r2 = 0
            if (r1 != 0) goto La
            return r2
        La:
            J7.c r5 = (J7.c) r5
            java.lang.String r1 = r5.f9288a
            java.lang.String r3 = r4.f9288a
            boolean r1 = kotlin.jvm.internal.l.c(r3, r1)
            if (r1 != 0) goto L17
            return r2
        L17:
            java.lang.Integer r1 = r4.f9289b
            java.lang.Integer r3 = r5.f9289b
            boolean r1 = kotlin.jvm.internal.l.c(r1, r3)
            if (r1 != 0) goto L22
            return r2
        L22:
            java.lang.String r1 = r4.f9290c
            java.lang.String r3 = r5.f9290c
            boolean r1 = kotlin.jvm.internal.l.c(r1, r3)
            if (r1 != 0) goto L2d
            return r2
        L2d:
            java.lang.String r1 = r4.f9291d
            java.lang.String r3 = r5.f9291d
            boolean r1 = kotlin.jvm.internal.l.c(r1, r3)
            if (r1 != 0) goto L38
            return r2
        L38:
            java.lang.String r4 = r4.f9292e
            java.lang.String r5 = r5.f9292e
            boolean r4 = kotlin.jvm.internal.l.c(r4, r5)
            if (r4 != 0) goto L43
            return r2
        L43:
            return r0
    }

    public final int hashCode() {
            r3 = this;
            r0 = 0
            java.lang.String r1 = r3.f9288a
            if (r1 != 0) goto L7
            r1 = r0
            goto Lb
        L7:
            int r1 = r1.hashCode()
        Lb:
            int r1 = r1 * 31
            java.lang.Integer r2 = r3.f9289b
            if (r2 != 0) goto L13
            r2 = r0
            goto L17
        L13:
            int r2 = r2.hashCode()
        L17:
            int r1 = r1 + r2
            int r1 = r1 * 31
            java.lang.String r2 = r3.f9290c
            if (r2 != 0) goto L20
            r2 = r0
            goto L24
        L20:
            int r2 = r2.hashCode()
        L24:
            int r1 = r1 + r2
            int r1 = r1 * 31
            java.lang.String r2 = r3.f9291d
            if (r2 != 0) goto L2d
            r2 = r0
            goto L31
        L2d:
            int r2 = r2.hashCode()
        L31:
            int r1 = r1 + r2
            int r1 = r1 * 31
            java.lang.String r3 = r3.f9292e
            if (r3 != 0) goto L39
            goto L3d
        L39:
            int r0 = r3.hashCode()
        L3d:
            int r1 = r1 + r0
            return r1
    }

    public final java.lang.String toString() {
            r2 = this;
            java.lang.StringBuilder r0 = new java.lang.StringBuilder
            java.lang.String r1 = "CommerceError(id="
            r0.<init>(r1)
            java.lang.String r1 = r2.f9288a
            r0.append(r1)
            java.lang.String r1 = ", status="
            r0.append(r1)
            java.lang.Integer r1 = r2.f9289b
            r0.append(r1)
            java.lang.String r1 = ", code="
            r0.append(r1)
            java.lang.String r1 = r2.f9290c
            r0.append(r1)
            java.lang.String r1 = ", title="
            r0.append(r1)
            java.lang.String r1 = r2.f9291d
            r0.append(r1)
            java.lang.String r1 = ", detail="
            r0.append(r1)
            java.lang.String r2 = r2.f9292e
            java.lang.String r1 = ")"
            java.lang.String r2 = J3.B.a(r0, r2, r1)
            return r2
    }
}
