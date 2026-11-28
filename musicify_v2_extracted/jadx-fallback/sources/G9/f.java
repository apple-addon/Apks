package G9;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
@p044bk.h
public final class f {
    public static final G9.f.b Companion = null;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final java.lang.String f5154a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final java.lang.String f5155b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final java.lang.String f5156c;

    /* JADX INFO: compiled from: MusicApp */
    @p020ai.InterfaceC2824d
    public /* synthetic */ class a implements fk.C<G9.f> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public static final G9.f.a f5157a = null;
        private static final p088dk.e descriptor = null;

        static {
                G9.f$a r0 = new G9.f$a
                r0.<init>()
                G9.f.a.f5157a = r0
                fk.b0 r1 = new fk.b0
                java.lang.String r2 = "com.apple.android.music.medialibrary.playlistedit.anthem.AnthemSafetyMessage"
                r3 = 3
                r1.<init>(r2, r0, r3)
                java.lang.String r0 = "text"
                r2 = 1
                r1.j(r0, r2)
                java.lang.String r0 = "label"
                r1.j(r0, r2)
                java.lang.String r0 = "url"
                r1.j(r0, r2)
                G9.f.a.descriptor = r1
                return
        }

        @Override // fk.C
        public final p044bk.c<?>[] childSerializers() {
                r2 = this;
                r2 = 3
                bk.c[] r2 = new p044bk.c[r2]
                fk.o0 r0 = fk.o0.f58340a
                r1 = 0
                r2[r1] = r0
                r1 = 1
                r2[r1] = r0
                r1 = 2
                r2[r1] = r0
                return r2
        }

        @Override // p044bk.b
        public final java.lang.Object deserialize(ek.c r10) {
                r9 = this;
                java.lang.String r9 = "decoder"
                kotlin.jvm.internal.l.g(r10, r9)
                dk.e r9 = G9.f.a.descriptor
                ek.a r10 = r10.e(r9)
                r0 = 1
                r1 = 0
                r2 = 0
                r5 = r0
                r6 = r1
                r3 = r2
                r4 = r3
            L12:
                if (r5 == 0) goto L3f
                int r7 = r10.v0(r9)
                r8 = -1
                if (r7 == r8) goto L3d
                if (r7 == 0) goto L36
                if (r7 == r0) goto L2f
                r4 = 2
                if (r7 != r4) goto L29
                java.lang.String r4 = r10.M(r9, r4)
                r6 = r6 | 4
                goto L12
            L29:
                bk.k r9 = new bk.k
                r9.<init>(r7)
                throw r9
            L2f:
                java.lang.String r3 = r10.M(r9, r0)
                r6 = r6 | 2
                goto L12
            L36:
                java.lang.String r2 = r10.M(r9, r1)
                r6 = r6 | 1
                goto L12
            L3d:
                r5 = r1
                goto L12
            L3f:
                r10.c(r9)
                G9.f r9 = new G9.f
                r9.<init>(r2, r6, r3, r4)
                return r9
        }

        @Override // p044bk.j, p044bk.b
        public final p088dk.e getDescriptor() {
                r0 = this;
                dk.e r0 = G9.f.a.descriptor
                return r0
        }

        @Override // p044bk.j
        public final void serialize(ek.d r4, java.lang.Object r5) {
                r3 = this;
                G9.f r5 = (G9.f) r5
                java.lang.String r3 = "encoder"
                kotlin.jvm.internal.l.g(r4, r3)
                java.lang.String r3 = "value"
                kotlin.jvm.internal.l.g(r5, r3)
                dk.e r3 = G9.f.a.descriptor
                ek.b r4 = r4.mo562e(r3)
                G9.f$b r0 = G9.f.Companion
                boolean r0 = r4.u0(r3)
                java.lang.String r1 = r5.f5154a
                java.lang.String r2 = ""
                if (r0 == 0) goto L1f
                goto L25
            L1f:
                boolean r0 = kotlin.jvm.internal.l.c(r1, r2)
                if (r0 != 0) goto L29
            L25:
                r0 = 0
                r4.w0(r3, r0, r1)
            L29:
                boolean r0 = r4.u0(r3)
                java.lang.String r1 = r5.f5155b
                if (r0 == 0) goto L32
                goto L38
            L32:
                boolean r0 = kotlin.jvm.internal.l.c(r1, r2)
                if (r0 != 0) goto L3c
            L38:
                r0 = 1
                r4.w0(r3, r0, r1)
            L3c:
                boolean r0 = r4.u0(r3)
                java.lang.String r5 = r5.f5156c
                if (r0 == 0) goto L45
                goto L4b
            L45:
                boolean r0 = kotlin.jvm.internal.l.c(r5, r2)
                if (r0 != 0) goto L4f
            L4b:
                r0 = 2
                r4.w0(r3, r0, r5)
            L4f:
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

        public final p044bk.c<G9.f> serializer() {
                r0 = this;
                G9.f$a r0 = G9.f.a.f5157a
                return r0
        }
    }

    static {
            G9.f$b r0 = new G9.f$b
            r0.<init>()
            G9.f.Companion = r0
            return
    }

    public f() {
            r1 = this;
            java.lang.String r0 = ""
            r1.<init>(r0, r0, r0)
            return
    }

    public /* synthetic */ f(java.lang.String r3, int r4, java.lang.String r5, java.lang.String r6) {
            r2 = this;
            r2.<init>()
            r0 = r4 & 1
            java.lang.String r1 = ""
            if (r0 != 0) goto Lc
            r2.f5154a = r1
            goto Le
        Lc:
            r2.f5154a = r3
        Le:
            r3 = r4 & 2
            if (r3 != 0) goto L15
            r2.f5155b = r1
            goto L17
        L15:
            r2.f5155b = r5
        L17:
            r3 = r4 & 4
            if (r3 != 0) goto L1e
            r2.f5156c = r1
            return
        L1e:
            r2.f5156c = r6
            return
    }

    public f(java.lang.String r1, java.lang.String r2, java.lang.String r3) {
            r0 = this;
            r0.<init>()
            r0.f5154a = r1
            r0.f5155b = r2
            r0.f5156c = r3
            return
    }

    public final boolean equals(java.lang.Object r5) {
            r4 = this;
            r0 = 1
            if (r4 != r5) goto L4
            return r0
        L4:
            boolean r1 = r5 instanceof G9.f
            r2 = 0
            if (r1 != 0) goto La
            return r2
        La:
            G9.f r5 = (G9.f) r5
            java.lang.String r1 = r5.f5154a
            java.lang.String r3 = r4.f5154a
            boolean r1 = kotlin.jvm.internal.l.c(r3, r1)
            if (r1 != 0) goto L17
            return r2
        L17:
            java.lang.String r1 = r4.f5155b
            java.lang.String r3 = r5.f5155b
            boolean r1 = kotlin.jvm.internal.l.c(r1, r3)
            if (r1 != 0) goto L22
            return r2
        L22:
            java.lang.String r4 = r4.f5156c
            java.lang.String r5 = r5.f5156c
            boolean r4 = kotlin.jvm.internal.l.c(r4, r5)
            if (r4 != 0) goto L2d
            return r2
        L2d:
            return r0
    }

    public final int hashCode() {
            r3 = this;
            java.lang.String r0 = r3.f5154a
            int r0 = r0.hashCode()
            r1 = 31
            int r0 = r0 * r1
            java.lang.String r2 = r3.f5155b
            int r0 = J3.C.a(r0, r1, r2)
            java.lang.String r3 = r3.f5156c
            int r3 = r3.hashCode()
            int r3 = r3 + r0
            return r3
    }

    public final java.lang.String toString() {
            r2 = this;
            java.lang.StringBuilder r0 = new java.lang.StringBuilder
            java.lang.String r1 = "AnthemSafetyMessage(text="
            r0.<init>(r1)
            java.lang.String r1 = r2.f5154a
            r0.append(r1)
            java.lang.String r1 = ", label="
            r0.append(r1)
            java.lang.String r1 = r2.f5155b
            r0.append(r1)
            java.lang.String r1 = ", url="
            r0.append(r1)
            java.lang.String r2 = r2.f5156c
            java.lang.String r1 = ")"
            java.lang.String r2 = J3.B.a(r0, r2, r1)
            return r2
    }
}
