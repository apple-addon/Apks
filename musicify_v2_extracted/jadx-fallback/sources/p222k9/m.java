package p222k9;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
@p044bk.h
public final class m implements java.io.Serializable {
    public static final k9.m.b Companion = null;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public static final p044bk.c<java.lang.Object>[] f62635j = null;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public java.lang.String[] f62636a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public p222k9.k f62637b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public java.lang.String f62638c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public java.lang.String f62639d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public java.lang.String f62640e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public java.lang.String f62641f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public java.lang.String f62642g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public java.lang.String f62643h;

    /* JADX INFO: compiled from: MusicApp */
    @p020ai.InterfaceC2824d
    public /* synthetic */ class a implements fk.C<p222k9.m> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public static final k9.m.a f62644a = null;
        private static final p088dk.e descriptor = null;

        static {
                k9.m$a r0 = new k9.m$a
                r0.<init>()
                k9.m.a.f62644a = r0
                fk.b0 r1 = new fk.b0
                java.lang.String r2 = "com.apple.android.music.mapapi.MapApiLocationResult"
                r3 = 8
                r1.<init>(r2, r0, r3)
                java.lang.String r0 = "displayLines"
                r2 = 1
                r1.j(r0, r2)
                java.lang.String r0 = "location"
                r1.j(r0, r2)
                java.lang.String r0 = "type"
                r1.j(r0, r2)
                java.lang.String r0 = "placeType"
                r1.j(r0, r2)
                java.lang.String r0 = "administrativeArea"
                r1.j(r0, r2)
                java.lang.String r0 = "administrativeAreaCode"
                r1.j(r0, r2)
                java.lang.String r0 = "locality"
                r1.j(r0, r2)
                java.lang.String r0 = "country"
                r1.j(r0, r2)
                k9.m.a.descriptor = r1
                return
        }

        @Override // fk.C
        public final p044bk.c<?>[] childSerializers() {
                r9 = this;
                r9 = 0
                bk.c<java.lang.Object>[] r0 = p222k9.m.f62635j
                r0 = r0[r9]
                bk.c r0 = p066ck.a.b(r0)
                k9.k$a r1 = k9.k.a.f62630a
                bk.c r1 = p066ck.a.b(r1)
                fk.o0 r2 = fk.o0.f58340a
                bk.c r3 = p066ck.a.b(r2)
                bk.c r4 = p066ck.a.b(r2)
                bk.c r5 = p066ck.a.b(r2)
                bk.c r6 = p066ck.a.b(r2)
                bk.c r7 = p066ck.a.b(r2)
                bk.c r2 = p066ck.a.b(r2)
                r8 = 8
                bk.c[] r8 = new p044bk.c[r8]
                r8[r9] = r0
                r9 = 1
                r8[r9] = r1
                r9 = 2
                r8[r9] = r3
                r9 = 3
                r8[r9] = r4
                r9 = 4
                r8[r9] = r5
                r9 = 5
                r8[r9] = r6
                r9 = 6
                r8[r9] = r7
                r9 = 7
                r8[r9] = r2
                return r8
        }

        @Override // p044bk.b
        public final java.lang.Object deserialize(ek.c r17) {
                r16 = this;
                r0 = r17
                java.lang.String r1 = "decoder"
                kotlin.jvm.internal.l.g(r0, r1)
                dk.e r1 = k9.m.a.descriptor
                ek.a r0 = r0.e(r1)
                bk.c<java.lang.Object>[] r2 = p222k9.m.f62635j
                r3 = 1
                r6 = r3
                r7 = 0
                r8 = 0
                r9 = 0
                r10 = 0
                r11 = 0
                r12 = 0
                r13 = 0
                r14 = 0
                r15 = 0
            L1a:
                if (r6 == 0) goto La6
                int r5 = r0.v0(r1)
                switch(r5) {
                    case -1: goto La2;
                    case 0: goto L91;
                    case 1: goto L83;
                    case 2: goto L74;
                    case 3: goto L65;
                    case 4: goto L56;
                    case 5: goto L47;
                    case 6: goto L38;
                    case 7: goto L29;
                    default: goto L23;
                }
            L23:
                bk.k r0 = new bk.k
                r0.<init>(r5)
                throw r0
            L29:
                fk.o0 r5 = fk.o0.f58340a
                r17 = 0
                r4 = 7
                java.lang.Object r4 = r0.z0(r1, r4, r5, r15)
                r15 = r4
                java.lang.String r15 = (java.lang.String) r15
                r7 = r7 | 128(0x80, float:1.8E-43)
                goto L1a
            L38:
                r17 = 0
                fk.o0 r4 = fk.o0.f58340a
                r5 = 6
                java.lang.Object r4 = r0.z0(r1, r5, r4, r14)
                r14 = r4
                java.lang.String r14 = (java.lang.String) r14
                r7 = r7 | 64
                goto L1a
            L47:
                r17 = 0
                fk.o0 r4 = fk.o0.f58340a
                r5 = 5
                java.lang.Object r4 = r0.z0(r1, r5, r4, r13)
                r13 = r4
                java.lang.String r13 = (java.lang.String) r13
                r7 = r7 | 32
                goto L1a
            L56:
                r17 = 0
                fk.o0 r4 = fk.o0.f58340a
                r5 = 4
                java.lang.Object r4 = r0.z0(r1, r5, r4, r12)
                r12 = r4
                java.lang.String r12 = (java.lang.String) r12
                r7 = r7 | 16
                goto L1a
            L65:
                r17 = 0
                fk.o0 r4 = fk.o0.f58340a
                r5 = 3
                java.lang.Object r4 = r0.z0(r1, r5, r4, r11)
                r11 = r4
                java.lang.String r11 = (java.lang.String) r11
                r7 = r7 | 8
                goto L1a
            L74:
                r17 = 0
                fk.o0 r4 = fk.o0.f58340a
                r5 = 2
                java.lang.Object r4 = r0.z0(r1, r5, r4, r10)
                r10 = r4
                java.lang.String r10 = (java.lang.String) r10
                r7 = r7 | 4
                goto L1a
            L83:
                r17 = 0
                k9.k$a r4 = k9.k.a.f62630a
                java.lang.Object r4 = r0.z0(r1, r3, r4, r9)
                r9 = r4
                k9.k r9 = (p222k9.k) r9
                r7 = r7 | 2
                goto L1a
            L91:
                r17 = 0
                r4 = r2[r17]
                r5 = r17
                java.lang.Object r4 = r0.z0(r1, r5, r4, r8)
                r8 = r4
                java.lang.String[] r8 = (java.lang.String[]) r8
                r7 = r7 | 1
                goto L1a
            La2:
                r5 = 0
                r6 = r5
                goto L1a
            La6:
                r0.c(r1)
                k9.m r0 = new k9.m
                r0.<init>()
                r1 = r7 & 1
                if (r1 != 0) goto Lb6
                r1 = 0
                r0.f62636a = r1
                goto Lb9
            Lb6:
                r1 = 0
                r0.f62636a = r8
            Lb9:
                r2 = r7 & 2
                if (r2 != 0) goto Lc0
                r0.f62637b = r1
                goto Lc2
            Lc0:
                r0.f62637b = r9
            Lc2:
                r2 = r7 & 4
                if (r2 != 0) goto Lc9
                r0.f62638c = r1
                goto Lcb
            Lc9:
                r0.f62638c = r10
            Lcb:
                r2 = r7 & 8
                if (r2 != 0) goto Ld2
                r0.f62639d = r1
                goto Ld4
            Ld2:
                r0.f62639d = r11
            Ld4:
                r2 = r7 & 16
                if (r2 != 0) goto Ldb
                r0.f62640e = r1
                goto Ldd
            Ldb:
                r0.f62640e = r12
            Ldd:
                r2 = r7 & 32
                if (r2 != 0) goto Le4
                r0.f62641f = r1
                goto Le6
            Le4:
                r0.f62641f = r13
            Le6:
                r2 = r7 & 64
                if (r2 != 0) goto Led
                r0.f62642g = r1
                goto Lef
            Led:
                r0.f62642g = r14
            Lef:
                r2 = r7 & 128(0x80, float:1.8E-43)
                if (r2 != 0) goto Lf6
                r0.f62643h = r1
                return r0
            Lf6:
                r0.f62643h = r15
                return r0
        }

        @Override // p044bk.j, p044bk.b
        public final p088dk.e getDescriptor() {
                r0 = this;
                dk.e r0 = k9.m.a.descriptor
                return r0
        }

        @Override // p044bk.j
        public final void serialize(ek.d r4, java.lang.Object r5) {
                r3 = this;
                k9.m r5 = (p222k9.m) r5
                java.lang.String r3 = "encoder"
                kotlin.jvm.internal.l.g(r4, r3)
                java.lang.String r3 = "value"
                kotlin.jvm.internal.l.g(r5, r3)
                dk.e r3 = k9.m.a.descriptor
                ek.b r4 = r4.mo562e(r3)
                k9.m$b r0 = p222k9.m.Companion
                boolean r0 = r4.u0(r3)
                java.lang.String[] r1 = r5.f62636a
                if (r0 == 0) goto L1d
                goto L1f
            L1d:
                if (r1 == 0) goto L27
            L1f:
                bk.c<java.lang.Object>[] r0 = p222k9.m.f62635j
                r2 = 0
                r0 = r0[r2]
                r4.Z(r3, r2, r0, r1)
            L27:
                boolean r0 = r4.u0(r3)
                k9.k r1 = r5.f62637b
                if (r0 == 0) goto L30
                goto L32
            L30:
                if (r1 == 0) goto L38
            L32:
                k9.k$a r0 = k9.k.a.f62630a
                r2 = 1
                r4.Z(r3, r2, r0, r1)
            L38:
                boolean r0 = r4.u0(r3)
                java.lang.String r1 = r5.f62638c
                if (r0 == 0) goto L41
                goto L43
            L41:
                if (r1 == 0) goto L49
            L43:
                fk.o0 r0 = fk.o0.f58340a
                r2 = 2
                r4.Z(r3, r2, r0, r1)
            L49:
                boolean r0 = r4.u0(r3)
                java.lang.String r1 = r5.f62639d
                if (r0 == 0) goto L52
                goto L54
            L52:
                if (r1 == 0) goto L5a
            L54:
                fk.o0 r0 = fk.o0.f58340a
                r2 = 3
                r4.Z(r3, r2, r0, r1)
            L5a:
                boolean r0 = r4.u0(r3)
                java.lang.String r1 = r5.f62640e
                if (r0 == 0) goto L63
                goto L65
            L63:
                if (r1 == 0) goto L6b
            L65:
                fk.o0 r0 = fk.o0.f58340a
                r2 = 4
                r4.Z(r3, r2, r0, r1)
            L6b:
                boolean r0 = r4.u0(r3)
                java.lang.String r1 = r5.f62641f
                if (r0 == 0) goto L74
                goto L76
            L74:
                if (r1 == 0) goto L7c
            L76:
                fk.o0 r0 = fk.o0.f58340a
                r2 = 5
                r4.Z(r3, r2, r0, r1)
            L7c:
                boolean r0 = r4.u0(r3)
                java.lang.String r1 = r5.f62642g
                if (r0 == 0) goto L85
                goto L87
            L85:
                if (r1 == 0) goto L8d
            L87:
                fk.o0 r0 = fk.o0.f58340a
                r2 = 6
                r4.Z(r3, r2, r0, r1)
            L8d:
                boolean r0 = r4.u0(r3)
                java.lang.String r5 = r5.f62643h
                if (r0 == 0) goto L96
                goto L98
            L96:
                if (r5 == 0) goto L9e
            L98:
                fk.o0 r0 = fk.o0.f58340a
                r1 = 7
                r4.Z(r3, r1, r0, r5)
            L9e:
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

        public final p044bk.c<p222k9.m> serializer() {
                r0 = this;
                k9.m$a r0 = k9.m.a.f62644a
                return r0
        }
    }

    static {
            r0 = 0
            k9.m$b r1 = new k9.m$b
            r1.<init>()
            p222k9.m.Companion = r1
            fk.i0 r1 = new fk.i0
            kotlin.jvm.internal.H r2 = kotlin.jvm.internal.G.f62970a
            java.lang.Class<java.lang.String> r3 = java.lang.String.class
            vi.d r2 = r2.b(r3)
            fk.o0 r3 = fk.o0.f58340a
            r1.<init>(r2, r3)
            r2 = 8
            bk.c[] r2 = new p044bk.c[r2]
            r3 = 0
            r2[r3] = r1
            r1 = 1
            r2[r1] = r0
            r1 = 2
            r2[r1] = r0
            r1 = 3
            r2[r1] = r0
            r1 = 4
            r2[r1] = r0
            r1 = 5
            r2[r1] = r0
            r1 = 6
            r2[r1] = r0
            r1 = 7
            r2[r1] = r0
            p222k9.m.f62635j = r2
            return
    }

    public m() {
            r1 = this;
            r1.<init>()
            r0 = 0
            r1.f62636a = r0
            r1.f62637b = r0
            r1.f62638c = r0
            r1.f62639d = r0
            r1.f62640e = r0
            r1.f62641f = r0
            r1.f62642g = r0
            r1.f62643h = r0
            return
    }
}
