package S9;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
@p044bk.h
public final class c {
    public static final S9.c.b Companion = null;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public static final p044bk.c<java.lang.Object>[] f19190e = null;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final java.lang.String f19191a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final java.lang.String f19192b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final S9.b f19193c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final com.apple.android.music.mediaapi.models.Error[] f19194d;

    /* JADX INFO: compiled from: MusicApp */
    @p020ai.InterfaceC2824d
    public /* synthetic */ class a implements fk.C<S9.c> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public static final S9.c.a f19195a = null;
        private static final p088dk.e descriptor = null;

        static {
                S9.c$a r0 = new S9.c$a
                r0.<init>()
                S9.c.a.f19195a = r0
                fk.b0 r1 = new fk.b0
                java.lang.String r2 = "com.apple.android.music.play.model.Data"
                r3 = 4
                r1.<init>(r2, r0, r3)
                java.lang.String r0 = "id"
                r2 = 1
                r1.j(r0, r2)
                java.lang.String r0 = "type"
                r1.j(r0, r2)
                java.lang.String r0 = "attributes"
                r1.j(r0, r2)
                java.lang.String r0 = "errors"
                r1.j(r0, r2)
                S9.c.a.descriptor = r1
                return
        }

        @Override // fk.C
        public final p044bk.c<?>[] childSerializers() {
                r6 = this;
                r6 = 3
                bk.c<java.lang.Object>[] r0 = S9.c.f19190e
                fk.o0 r1 = fk.o0.f58340a
                bk.c r2 = p066ck.a.b(r1)
                bk.c r1 = p066ck.a.b(r1)
                S9.b$a r3 = S9.b.a.f19189a
                bk.c r3 = p066ck.a.b(r3)
                r0 = r0[r6]
                bk.c r0 = p066ck.a.b(r0)
                r4 = 4
                bk.c[] r4 = new p044bk.c[r4]
                r5 = 0
                r4[r5] = r2
                r2 = 1
                r4[r2] = r1
                r1 = 2
                r4[r1] = r3
                r4[r6] = r0
                return r4
        }

        @Override // p044bk.b
        public final java.lang.Object deserialize(ek.c r12) {
                r11 = this;
                java.lang.String r11 = "decoder"
                kotlin.jvm.internal.l.g(r12, r11)
                dk.e r11 = S9.c.a.descriptor
                ek.a r12 = r12.e(r11)
                bk.c<java.lang.Object>[] r0 = S9.c.f19190e
                r1 = 1
                r2 = 0
                r3 = 0
                r5 = r2
                r6 = r3
                r7 = r6
                r8 = r7
                r9 = r8
                r3 = r1
            L16:
                if (r3 == 0) goto L61
                int r4 = r12.v0(r11)
                r10 = -1
                if (r4 == r10) goto L5f
                if (r4 == 0) goto L53
                if (r4 == r1) goto L47
                r10 = 2
                if (r4 == r10) goto L3b
                r10 = 3
                if (r4 != r10) goto L35
                r4 = r0[r10]
                java.lang.Object r4 = r12.z0(r11, r10, r4, r9)
                r9 = r4
                com.apple.android.music.mediaapi.models.Error[] r9 = (com.apple.android.music.mediaapi.models.Error[]) r9
                r5 = r5 | 8
                goto L16
            L35:
                bk.k r11 = new bk.k
                r11.<init>(r4)
                throw r11
            L3b:
                S9.b$a r4 = S9.b.a.f19189a
                java.lang.Object r4 = r12.z0(r11, r10, r4, r8)
                r8 = r4
                S9.b r8 = (S9.b) r8
                r5 = r5 | 4
                goto L16
            L47:
                fk.o0 r4 = fk.o0.f58340a
                java.lang.Object r4 = r12.z0(r11, r1, r4, r7)
                r7 = r4
                java.lang.String r7 = (java.lang.String) r7
                r5 = r5 | 2
                goto L16
            L53:
                fk.o0 r4 = fk.o0.f58340a
                java.lang.Object r4 = r12.z0(r11, r2, r4, r6)
                r6 = r4
                java.lang.String r6 = (java.lang.String) r6
                r5 = r5 | 1
                goto L16
            L5f:
                r3 = r2
                goto L16
            L61:
                r12.c(r11)
                S9.c r4 = new S9.c
                r4.<init>(r5, r6, r7, r8, r9)
                return r4
        }

        @Override // p044bk.j, p044bk.b
        public final p088dk.e getDescriptor() {
                r0 = this;
                dk.e r0 = S9.c.a.descriptor
                return r0
        }

        @Override // p044bk.j
        public final void serialize(ek.d r4, java.lang.Object r5) {
                r3 = this;
                S9.c r5 = (S9.c) r5
                java.lang.String r3 = "encoder"
                kotlin.jvm.internal.l.g(r4, r3)
                java.lang.String r3 = "value"
                kotlin.jvm.internal.l.g(r5, r3)
                dk.e r3 = S9.c.a.descriptor
                ek.b r4 = r4.mo562e(r3)
                S9.c$b r0 = S9.c.Companion
                boolean r0 = r4.u0(r3)
                java.lang.String r1 = r5.f19191a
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
                java.lang.String r1 = r5.f19192b
                if (r0 == 0) goto L2e
                goto L30
            L2e:
                if (r1 == 0) goto L36
            L30:
                fk.o0 r0 = fk.o0.f58340a
                r2 = 1
                r4.Z(r3, r2, r0, r1)
            L36:
                boolean r0 = r4.u0(r3)
                S9.b r1 = r5.f19193c
                if (r0 == 0) goto L3f
                goto L41
            L3f:
                if (r1 == 0) goto L47
            L41:
                S9.b$a r0 = S9.b.a.f19189a
                r2 = 2
                r4.Z(r3, r2, r0, r1)
            L47:
                boolean r0 = r4.u0(r3)
                if (r0 == 0) goto L4e
                goto L52
            L4e:
                com.apple.android.music.mediaapi.models.Error[] r0 = r5.f19194d
                if (r0 == 0) goto L5c
            L52:
                bk.c<java.lang.Object>[] r0 = S9.c.f19190e
                r1 = 3
                r0 = r0[r1]
                com.apple.android.music.mediaapi.models.Error[] r5 = r5.f19194d
                r4.Z(r3, r1, r0, r5)
            L5c:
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

        public final p044bk.c<S9.c> serializer() {
                r0 = this;
                S9.c$a r0 = S9.c.a.f19195a
                return r0
        }
    }

    static {
            r0 = 0
            S9.c$b r1 = new S9.c$b
            r1.<init>()
            S9.c.Companion = r1
            fk.i0 r1 = new fk.i0
            kotlin.jvm.internal.H r2 = kotlin.jvm.internal.G.f62970a
            java.lang.Class<com.apple.android.music.mediaapi.models.Error> r3 = com.apple.android.music.mediaapi.models.Error.class
            vi.d r2 = r2.b(r3)
            com.apple.android.music.mediaapi.models.Error$$serializer r3 = com.apple.android.music.mediaapi.models.Error$$serializer.INSTANCE
            r1.<init>(r2, r3)
            r2 = 4
            bk.c[] r2 = new p044bk.c[r2]
            r3 = 0
            r2[r3] = r0
            r3 = 1
            r2[r3] = r0
            r3 = 2
            r2[r3] = r0
            r0 = 3
            r2[r0] = r1
            S9.c.f19190e = r2
            return
    }

    public c() {
            r1 = this;
            r1.<init>()
            r0 = 0
            r1.f19191a = r0
            r1.f19192b = r0
            r1.f19193c = r0
            r1.f19194d = r0
            return
    }

    public /* synthetic */ c(int r3, java.lang.String r4, java.lang.String r5, S9.b r6, com.apple.android.music.mediaapi.models.Error[] r7) {
            r2 = this;
            r2.<init>()
            r0 = r3 & 1
            r1 = 0
            if (r0 != 0) goto Lb
            r2.f19191a = r1
            goto Ld
        Lb:
            r2.f19191a = r4
        Ld:
            r4 = r3 & 2
            if (r4 != 0) goto L14
            r2.f19192b = r1
            goto L16
        L14:
            r2.f19192b = r5
        L16:
            r4 = r3 & 4
            if (r4 != 0) goto L1d
            r2.f19193c = r1
            goto L1f
        L1d:
            r2.f19193c = r6
        L1f:
            r3 = r3 & 8
            if (r3 != 0) goto L26
            r2.f19194d = r1
            return
        L26:
            r2.f19194d = r7
            return
    }

    public final boolean equals(java.lang.Object r5) {
            r4 = this;
            r0 = 1
            if (r4 != r5) goto L4
            return r0
        L4:
            if (r5 == 0) goto Lb
            java.lang.Class r1 = r5.getClass()
            goto Lc
        Lb:
            r1 = 0
        Lc:
            java.lang.Class<S9.c> r2 = S9.c.class
            boolean r1 = r2.equals(r1)
            r2 = 0
            if (r1 != 0) goto L16
            return r2
        L16:
            java.lang.String r1 = "null cannot be cast to non-null type com.apple.android.music.play.model.Data"
            kotlin.jvm.internal.l.e(r5, r1)
            S9.c r5 = (S9.c) r5
            S9.b r1 = r4.f19193c
            S9.b r3 = r5.f19193c
            boolean r1 = kotlin.jvm.internal.l.c(r1, r3)
            if (r1 != 0) goto L28
            return r2
        L28:
            com.apple.android.music.mediaapi.models.Error[] r4 = r4.f19194d
            com.apple.android.music.mediaapi.models.Error[] r5 = r5.f19194d
            boolean r4 = java.util.Arrays.equals(r4, r5)
            if (r4 != 0) goto L33
            return r2
        L33:
            return r0
    }

    public final int hashCode() {
            r2 = this;
            r0 = 0
            S9.b r1 = r2.f19193c
            if (r1 == 0) goto Lc
            java.util.List<S9.e> r1 = r1.f19188a
            int r1 = r1.hashCode()
            goto Ld
        Lc:
            r1 = r0
        Ld:
            int r1 = r1 * 31
            com.apple.android.music.mediaapi.models.Error[] r2 = r2.f19194d
            if (r2 == 0) goto L17
            int r0 = java.util.Arrays.hashCode(r2)
        L17:
            int r1 = r1 + r0
            return r1
    }

    public final java.lang.String toString() {
            r3 = this;
            com.apple.android.music.mediaapi.models.Error[] r0 = r3.f19194d
            java.lang.String r0 = java.util.Arrays.toString(r0)
            java.lang.StringBuilder r1 = new java.lang.StringBuilder
            java.lang.String r2 = "Data(id="
            r1.<init>(r2)
            java.lang.String r2 = r3.f19191a
            r1.append(r2)
            java.lang.String r2 = ", type="
            r1.append(r2)
            java.lang.String r2 = r3.f19192b
            r1.append(r2)
            java.lang.String r2 = ", attributes="
            r1.append(r2)
            S9.b r3 = r3.f19193c
            r1.append(r3)
            java.lang.String r3 = ", errors="
            r1.append(r3)
            r1.append(r0)
            java.lang.String r3 = ")"
            r1.append(r3)
            java.lang.String r3 = r1.toString()
            return r3
    }
}
