package C9;

/* JADX INFO: renamed from: C9.b, reason: case insensitive filesystem */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
@p044bk.h
public final class C1009b extends java.lang.Exception {
    public static final C9.C1009b.C0020b Companion = null;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final int f1989a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final java.lang.String f1990b;

    /* JADX INFO: renamed from: C9.b$a */
    /* JADX INFO: compiled from: MusicApp */
    @p020ai.InterfaceC2824d
    public /* synthetic */ class a implements fk.C<C9.C1009b> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public static final C9.C1009b.a f1991a = null;
        private static final p088dk.e descriptor = null;

        static {
                C9.b$a r0 = new C9.b$a
                r0.<init>()
                C9.C1009b.a.f1991a = r0
                fk.b0 r1 = new fk.b0
                java.lang.String r2 = "com.apple.android.music.mediaapi.utils.HttpException"
                r3 = 2
                r1.<init>(r2, r0, r3)
                java.lang.String r0 = "statusCode"
                r2 = 0
                r1.j(r0, r2)
                java.lang.String r0 = "errorBody"
                r1.j(r0, r2)
                C9.C1009b.a.descriptor = r1
                return
        }

        @Override // fk.C
        public final p044bk.c<?>[] childSerializers() {
                r2 = this;
                r2 = 2
                bk.c[] r2 = new p044bk.c[r2]
                fk.J r0 = fk.J.f58272a
                r1 = 0
                r2[r1] = r0
                fk.o0 r0 = fk.o0.f58340a
                r1 = 1
                r2[r1] = r0
                return r2
        }

        @Override // p044bk.b
        public final java.lang.Object deserialize(ek.c r9) {
                r8 = this;
                java.lang.String r8 = "decoder"
                kotlin.jvm.internal.l.g(r9, r8)
                dk.e r8 = C9.C1009b.a.descriptor
                ek.a r9 = r9.e(r8)
                r0 = 1
                r1 = 0
                r2 = 0
                r3 = r0
                r4 = r1
                r5 = r4
            L11:
                if (r3 == 0) goto L34
                int r6 = r9.v0(r8)
                r7 = -1
                if (r6 == r7) goto L32
                if (r6 == 0) goto L2b
                if (r6 != r0) goto L25
                java.lang.String r2 = r9.M(r8, r0)
                r4 = r4 | 2
                goto L11
            L25:
                bk.k r8 = new bk.k
                r8.<init>(r6)
                throw r8
            L2b:
                int r5 = r9.C(r8, r1)
                r4 = r4 | 1
                goto L11
            L32:
                r3 = r1
                goto L11
            L34:
                r9.c(r8)
                C9.b r8 = new C9.b
                r8.<init>(r4, r5, r2)
                return r8
        }

        @Override // p044bk.j, p044bk.b
        public final p088dk.e getDescriptor() {
                r0 = this;
                dk.e r0 = C9.C1009b.a.descriptor
                return r0
        }

        @Override // p044bk.j
        public final void serialize(ek.d r3, java.lang.Object r4) {
                r2 = this;
                C9.b r4 = (C9.C1009b) r4
                java.lang.String r2 = "encoder"
                kotlin.jvm.internal.l.g(r3, r2)
                java.lang.String r2 = "value"
                kotlin.jvm.internal.l.g(r4, r2)
                dk.e r2 = C9.C1009b.a.descriptor
                ek.b r3 = r3.mo562e(r2)
                int r0 = r4.f1989a
                r1 = 0
                r3.Y(r1, r0, r2)
                r0 = 1
                java.lang.String r4 = r4.f1990b
                r3.w0(r2, r0, r4)
                r3.c(r2)
                return
        }
    }

    /* JADX INFO: renamed from: C9.b$b, reason: collision with other inner class name */
    /* JADX INFO: compiled from: MusicApp */
    public static final class C0020b {
        public C0020b() {
                r0 = this;
                r0.<init>()
                return
        }

        public final p044bk.c<C9.C1009b> serializer() {
                r0 = this;
                C9.b$a r0 = C9.C1009b.a.f1991a
                return r0
        }
    }

    static {
            C9.b$b r0 = new C9.b$b
            r0.<init>()
            C9.C1009b.Companion = r0
            return
    }

    public /* synthetic */ C1009b(int r3, int r4, java.lang.String r5) {
            r2 = this;
            r0 = r3 & 3
            r1 = 3
            if (r1 != r0) goto Ld
            r2.<init>()
            r2.f1989a = r4
            r2.f1990b = r5
            return
        Ld:
            C9.b$a r2 = C9.C1009b.a.f1991a
            dk.e r2 = r2.getDescriptor()
            Ji.e.h(r3, r1, r2)
            r2 = 0
            throw r2
    }

    public C1009b(int r3, java.lang.String r4) {
            r2 = this;
            java.lang.String r0 = "errorBody"
            kotlin.jvm.internal.l.g(r4, r0)
            java.lang.StringBuilder r0 = new java.lang.StringBuilder
            java.lang.String r1 = "HTTP Error "
            r0.<init>(r1)
            r0.append(r3)
            java.lang.String r1 = ": "
            r0.append(r1)
            r0.append(r4)
            java.lang.String r0 = r0.toString()
            r2.<init>(r0)
            r2.f1989a = r3
            r2.f1990b = r4
            return
    }
}
