package p222k9;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
@kotlin.Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0006\b\u0007\u0018\u0000 \u00042\u00020\u0001:\u0002\u0005\u0006B\u0007¢\u0006\u0004\b\u0002\u0010\u0003¨\u0006\u0007"}, d2 = {"Lk9/a;", "", "<init>", "()V", "Companion", "a", "b", "SV_MediaApi_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
@p044bk.h
public final class a {
    public static final k9.a.b Companion = null;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public static final p044bk.c<java.lang.Object>[] f62582e = null;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public java.lang.String f62583a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public java.lang.Long f62584b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public java.lang.String f62585c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public com.apple.android.music.mediaapi.models.Error[] f62586d;

    /* JADX INFO: renamed from: k9.a$a, reason: collision with other inner class name */
    /* JADX INFO: compiled from: MusicApp */
    @p020ai.InterfaceC2824d
    public /* synthetic */ class C0737a implements fk.C<p222k9.a> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public static final p222k9.a.C0737a f62587a = null;
        private static final p088dk.e descriptor = null;

        static {
                k9.a$a r0 = new k9.a$a
                r0.<init>()
                p222k9.a.C0737a.f62587a = r0
                fk.b0 r1 = new fk.b0
                java.lang.String r2 = "com.apple.android.music.mapapi.MapApiAccessTokenResponse"
                r3 = 4
                r1.<init>(r2, r0, r3)
                java.lang.String r0 = "access_token"
                r2 = 1
                r1.j(r0, r2)
                java.lang.String r0 = "expires_in"
                r1.j(r0, r2)
                java.lang.String r0 = "team_id"
                r1.j(r0, r2)
                java.lang.String r0 = "errors"
                r1.j(r0, r2)
                p222k9.a.C0737a.descriptor = r1
                return
        }

        @Override // fk.C
        public final p044bk.c<?>[] childSerializers() {
                r6 = this;
                r6 = 3
                bk.c<java.lang.Object>[] r0 = p222k9.a.f62582e
                fk.o0 r1 = fk.o0.f58340a
                bk.c r2 = p066ck.a.b(r1)
                fk.S r3 = fk.S.f58280a
                bk.c r3 = p066ck.a.b(r3)
                bk.c r1 = p066ck.a.b(r1)
                r0 = r0[r6]
                bk.c r0 = p066ck.a.b(r0)
                r4 = 4
                bk.c[] r4 = new p044bk.c[r4]
                r5 = 0
                r4[r5] = r2
                r2 = 1
                r4[r2] = r3
                r2 = 2
                r4[r2] = r1
                r4[r6] = r0
                return r4
        }

        @Override // p044bk.b
        public final java.lang.Object deserialize(ek.c r13) {
                r12 = this;
                java.lang.String r12 = "decoder"
                kotlin.jvm.internal.l.g(r13, r12)
                dk.e r12 = p222k9.a.C0737a.descriptor
                ek.a r13 = r13.e(r12)
                bk.c<java.lang.Object>[] r0 = p222k9.a.f62582e
                r1 = 1
                r2 = 0
                r3 = 0
                r4 = r1
                r5 = r2
                r6 = r3
                r7 = r6
                r8 = r7
                r9 = r8
            L16:
                if (r4 == 0) goto L5d
                int r10 = r13.v0(r12)
                r11 = -1
                if (r10 == r11) goto L5b
                if (r10 == 0) goto L50
                if (r10 == r1) goto L45
                r11 = 2
                if (r10 == r11) goto L3a
                r11 = 3
                if (r10 != r11) goto L34
                r10 = r0[r11]
                java.lang.Object r9 = r13.z0(r12, r11, r10, r9)
                com.apple.android.music.mediaapi.models.Error[] r9 = (com.apple.android.music.mediaapi.models.Error[]) r9
                r5 = r5 | 8
                goto L16
            L34:
                bk.k r12 = new bk.k
                r12.<init>(r10)
                throw r12
            L3a:
                fk.o0 r10 = fk.o0.f58340a
                java.lang.Object r8 = r13.z0(r12, r11, r10, r8)
                java.lang.String r8 = (java.lang.String) r8
                r5 = r5 | 4
                goto L16
            L45:
                fk.S r10 = fk.S.f58280a
                java.lang.Object r7 = r13.z0(r12, r1, r10, r7)
                java.lang.Long r7 = (java.lang.Long) r7
                r5 = r5 | 2
                goto L16
            L50:
                fk.o0 r10 = fk.o0.f58340a
                java.lang.Object r6 = r13.z0(r12, r2, r10, r6)
                java.lang.String r6 = (java.lang.String) r6
                r5 = r5 | 1
                goto L16
            L5b:
                r4 = r2
                goto L16
            L5d:
                r13.c(r12)
                k9.a r12 = new k9.a
                r12.<init>()
                r13 = r5 & 1
                if (r13 != 0) goto L6c
                r12.f62583a = r3
                goto L6e
            L6c:
                r12.f62583a = r6
            L6e:
                r13 = r5 & 2
                if (r13 != 0) goto L75
                r12.f62584b = r3
                goto L77
            L75:
                r12.f62584b = r7
            L77:
                r13 = r5 & 4
                if (r13 != 0) goto L7e
                r12.f62585c = r3
                goto L80
            L7e:
                r12.f62585c = r8
            L80:
                r13 = r5 & 8
                if (r13 != 0) goto L87
                r12.f62586d = r3
                return r12
            L87:
                r12.f62586d = r9
                return r12
        }

        @Override // p044bk.j, p044bk.b
        public final p088dk.e getDescriptor() {
                r0 = this;
                dk.e r0 = p222k9.a.C0737a.descriptor
                return r0
        }

        @Override // p044bk.j
        public final void serialize(ek.d r4, java.lang.Object r5) {
                r3 = this;
                k9.a r5 = (p222k9.a) r5
                java.lang.String r3 = "encoder"
                kotlin.jvm.internal.l.g(r4, r3)
                java.lang.String r3 = "value"
                kotlin.jvm.internal.l.g(r5, r3)
                dk.e r3 = p222k9.a.C0737a.descriptor
                ek.b r4 = r4.mo562e(r3)
                k9.a$b r0 = p222k9.a.Companion
                boolean r0 = r4.u0(r3)
                java.lang.String r1 = r5.f62583a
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
                java.lang.Long r1 = r5.f62584b
                if (r0 == 0) goto L2e
                goto L30
            L2e:
                if (r1 == 0) goto L36
            L30:
                fk.S r0 = fk.S.f58280a
                r2 = 1
                r4.Z(r3, r2, r0, r1)
            L36:
                boolean r0 = r4.u0(r3)
                java.lang.String r1 = r5.f62585c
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
                if (r0 == 0) goto L4e
                goto L52
            L4e:
                com.apple.android.music.mediaapi.models.Error[] r0 = r5.f62586d
                if (r0 == 0) goto L5c
            L52:
                bk.c<java.lang.Object>[] r0 = p222k9.a.f62582e
                r1 = 3
                r0 = r0[r1]
                com.apple.android.music.mediaapi.models.Error[] r5 = r5.f62586d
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

        public final p044bk.c<p222k9.a> serializer() {
                r0 = this;
                k9.a$a r0 = p222k9.a.C0737a.f62587a
                return r0
        }
    }

    static {
            r0 = 0
            k9.a$b r1 = new k9.a$b
            r1.<init>()
            p222k9.a.Companion = r1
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
            p222k9.a.f62582e = r2
            return
    }

    public a() {
            r0 = this;
            r0.<init>()
            return
    }
}
