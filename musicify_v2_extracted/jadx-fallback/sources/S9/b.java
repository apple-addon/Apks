package S9;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
@p044bk.h
public final class b {
    public static final S9.b.C0198b Companion = null;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final java.util.List<S9.e> f19188a;

    /* JADX INFO: compiled from: MusicApp */
    @p020ai.InterfaceC2824d
    public /* synthetic */ class a implements fk.C<S9.b> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public static final S9.b.a f19189a = null;
        private static final p088dk.e descriptor = null;

        static {
                S9.b$a r0 = new S9.b$a
                r0.<init>()
                S9.b.a.f19189a = r0
                fk.b0 r1 = new fk.b0
                java.lang.String r2 = "com.apple.android.music.play.model.Attributes"
                r3 = 1
                r1.<init>(r2, r0, r3)
                java.lang.String r0 = "appList"
                r1.j(r0, r3)
                S9.b.a.descriptor = r1
                return
        }

        @Override // fk.C
        public final p044bk.c<?>[] childSerializers() {
                r2 = this;
                r2 = 1
                bk.c[] r2 = new p044bk.c[r2]
                S9.a r0 = S9.a.f19186a
                r1 = 0
                r2[r1] = r0
                return r2
        }

        @Override // p044bk.b
        public final java.lang.Object deserialize(ek.c r8) {
                r7 = this;
                java.lang.String r7 = "decoder"
                kotlin.jvm.internal.l.g(r8, r7)
                dk.e r7 = S9.b.a.descriptor
                ek.a r8 = r8.e(r7)
                r0 = 1
                r1 = 0
                r2 = 0
                r3 = r0
                r4 = r1
            L10:
                if (r3 == 0) goto L2d
                int r5 = r8.v0(r7)
                r6 = -1
                if (r5 == r6) goto L2b
                if (r5 != 0) goto L25
                S9.a r4 = S9.a.f19186a
                java.lang.Object r2 = r8.i0(r7, r1, r4, r2)
                java.util.List r2 = (java.util.List) r2
                r4 = r0
                goto L10
            L25:
                bk.k r7 = new bk.k
                r7.<init>(r5)
                throw r7
            L2b:
                r3 = r1
                goto L10
            L2d:
                r8.c(r7)
                S9.b r7 = new S9.b
                r7.<init>(r4, r2)
                return r7
        }

        @Override // p044bk.j, p044bk.b
        public final p088dk.e getDescriptor() {
                r0 = this;
                dk.e r0 = S9.b.a.descriptor
                return r0
        }

        @Override // p044bk.j
        public final void serialize(ek.d r3, java.lang.Object r4) {
                r2 = this;
                S9.b r4 = (S9.b) r4
                java.lang.String r2 = "encoder"
                kotlin.jvm.internal.l.g(r3, r2)
                java.lang.String r2 = "value"
                kotlin.jvm.internal.l.g(r4, r2)
                dk.e r2 = S9.b.a.descriptor
                ek.b r3 = r3.mo562e(r2)
                S9.b$b r0 = S9.b.Companion
                boolean r0 = r3.u0(r2)
                java.util.List<S9.e> r4 = r4.f19188a
                if (r0 == 0) goto L1d
                goto L25
            L1d:
                bi.x r0 = p042bi.x.f36258a
                boolean r0 = kotlin.jvm.internal.l.c(r4, r0)
                if (r0 != 0) goto L2b
            L25:
                S9.a r0 = S9.a.f19186a
                r1 = 0
                r3.v(r2, r1, r0, r4)
            L2b:
                r3.c(r2)
                return
        }
    }

    /* JADX INFO: renamed from: S9.b$b, reason: collision with other inner class name */
    /* JADX INFO: compiled from: MusicApp */
    public static final class C0198b {
        public C0198b() {
                r0 = this;
                r0.<init>()
                return
        }

        public final p044bk.c<S9.b> serializer() {
                r0 = this;
                S9.b$a r0 = S9.b.a.f19189a
                return r0
        }
    }

    static {
            S9.b$b r0 = new S9.b$b
            r0.<init>()
            S9.b.Companion = r0
            return
    }

    public b() {
            r1 = this;
            bi.x r0 = p042bi.x.f36258a
            r1.<init>()
            r1.f19188a = r0
            return
    }

    public /* synthetic */ b(int r1, java.util.List r2) {
            r0 = this;
            r0.<init>()
            r1 = r1 & 1
            if (r1 != 0) goto Lc
            bi.x r1 = p042bi.x.f36258a
            r0.f19188a = r1
            return
        Lc:
            r0.f19188a = r2
            return
    }

    public final boolean equals(java.lang.Object r4) {
            r3 = this;
            r0 = 1
            if (r3 != r4) goto L4
            return r0
        L4:
            boolean r1 = r4 instanceof S9.b
            r2 = 0
            if (r1 != 0) goto La
            return r2
        La:
            S9.b r4 = (S9.b) r4
            java.util.List<S9.e> r3 = r3.f19188a
            java.util.List<S9.e> r4 = r4.f19188a
            boolean r3 = kotlin.jvm.internal.l.c(r3, r4)
            if (r3 != 0) goto L17
            return r2
        L17:
            return r0
    }

    public final int hashCode() {
            r0 = this;
            java.util.List<S9.e> r0 = r0.f19188a
            int r0 = r0.hashCode()
            return r0
    }

    public final java.lang.String toString() {
            r2 = this;
            java.lang.StringBuilder r0 = new java.lang.StringBuilder
            java.lang.String r1 = "Attributes(appList="
            r0.<init>(r1)
            java.util.List<S9.e> r2 = r2.f19188a
            java.lang.String r1 = ")"
            java.lang.String r2 = G4.I.b(r0, r2, r1)
            return r2
    }
}
