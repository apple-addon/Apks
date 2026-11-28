package p222k9;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
@kotlin.Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0006\b\u0007\u0018\u0000 \u00042\u00020\u0001:\u0002\u0005\u0006B\u0007¢\u0006\u0004\b\u0002\u0010\u0003¨\u0006\u0007"}, d2 = {"Lk9/b;", "", "<init>", "()V", "Companion", "a", "b", "SV_MediaApi_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
@p044bk.h
public final class b {
    public static final p222k9.b.C0738b Companion = null;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public static final p044bk.c<java.lang.Object>[] f62588c = null;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public p222k9.l[] f62589a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public com.apple.android.music.mediaapi.models.Error[] f62590b;

    /* JADX INFO: compiled from: MusicApp */
    @p020ai.InterfaceC2824d
    public /* synthetic */ class a implements fk.C<p222k9.b> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public static final k9.b.a f62591a = null;
        private static final p088dk.e descriptor = null;

        static {
                k9.b$a r0 = new k9.b$a
                r0.<init>()
                k9.b.a.f62591a = r0
                fk.b0 r1 = new fk.b0
                java.lang.String r2 = "com.apple.android.music.mapapi.MapApiBulkLocationResponse"
                r3 = 2
                r1.<init>(r2, r0, r3)
                java.lang.String r0 = "responses"
                r2 = 1
                r1.j(r0, r2)
                java.lang.String r0 = "errors"
                r1.j(r0, r2)
                k9.b.a.descriptor = r1
                return
        }

        @Override // fk.C
        public final p044bk.c<?>[] childSerializers() {
                r4 = this;
                r4 = 1
                r0 = 0
                bk.c<java.lang.Object>[] r1 = p222k9.b.f62588c
                r2 = r1[r0]
                bk.c r2 = p066ck.a.b(r2)
                r1 = r1[r4]
                bk.c r1 = p066ck.a.b(r1)
                r3 = 2
                bk.c[] r3 = new p044bk.c[r3]
                r3[r0] = r2
                r3[r4] = r1
                return r3
        }

        @Override // p044bk.b
        public final java.lang.Object deserialize(ek.c r11) {
                r10 = this;
                java.lang.String r10 = "decoder"
                kotlin.jvm.internal.l.g(r11, r10)
                dk.e r10 = k9.b.a.descriptor
                ek.a r11 = r11.e(r10)
                bk.c<java.lang.Object>[] r0 = p222k9.b.f62588c
                r1 = 1
                r2 = 0
                r3 = 0
                r4 = r1
                r5 = r2
                r6 = r3
                r7 = r6
            L14:
                if (r4 == 0) goto L3f
                int r8 = r11.v0(r10)
                r9 = -1
                if (r8 == r9) goto L3d
                if (r8 == 0) goto L32
                if (r8 != r1) goto L2c
                r8 = r0[r1]
                java.lang.Object r7 = r11.z0(r10, r1, r8, r7)
                com.apple.android.music.mediaapi.models.Error[] r7 = (com.apple.android.music.mediaapi.models.Error[]) r7
                r5 = r5 | 2
                goto L14
            L2c:
                bk.k r10 = new bk.k
                r10.<init>(r8)
                throw r10
            L32:
                r8 = r0[r2]
                java.lang.Object r6 = r11.z0(r10, r2, r8, r6)
                k9.l[] r6 = (p222k9.l[]) r6
                r5 = r5 | 1
                goto L14
            L3d:
                r4 = r2
                goto L14
            L3f:
                r11.c(r10)
                k9.b r10 = new k9.b
                r10.<init>()
                r11 = r5 & 1
                if (r11 != 0) goto L4e
                r10.f62589a = r3
                goto L50
            L4e:
                r10.f62589a = r6
            L50:
                r11 = r5 & 2
                if (r11 != 0) goto L57
                r10.f62590b = r3
                return r10
            L57:
                r10.f62590b = r7
                return r10
        }

        @Override // p044bk.j, p044bk.b
        public final p088dk.e getDescriptor() {
                r0 = this;
                dk.e r0 = k9.b.a.descriptor
                return r0
        }

        @Override // p044bk.j
        public final void serialize(ek.d r5, java.lang.Object r6) {
                r4 = this;
                k9.b r6 = (p222k9.b) r6
                java.lang.String r4 = "encoder"
                kotlin.jvm.internal.l.g(r5, r4)
                java.lang.String r4 = "value"
                kotlin.jvm.internal.l.g(r6, r4)
                dk.e r4 = k9.b.a.descriptor
                ek.b r5 = r5.mo562e(r4)
                k9.b$b r0 = p222k9.b.Companion
                boolean r0 = r5.u0(r4)
                bk.c<java.lang.Object>[] r1 = p222k9.b.f62588c
                k9.l[] r2 = r6.f62589a
                if (r0 == 0) goto L1f
                goto L21
            L1f:
                if (r2 == 0) goto L27
            L21:
                r0 = 0
                r3 = r1[r0]
                r5.Z(r4, r0, r3, r2)
            L27:
                boolean r0 = r5.u0(r4)
                if (r0 == 0) goto L2e
                goto L32
            L2e:
                com.apple.android.music.mediaapi.models.Error[] r0 = r6.f62590b
                if (r0 == 0) goto L3a
            L32:
                r0 = 1
                r1 = r1[r0]
                com.apple.android.music.mediaapi.models.Error[] r6 = r6.f62590b
                r5.Z(r4, r0, r1, r6)
            L3a:
                r5.c(r4)
                return
        }
    }

    /* JADX INFO: renamed from: k9.b$b, reason: collision with other inner class name */
    /* JADX INFO: compiled from: MusicApp */
    public static final class C0738b {
        public C0738b() {
                r0 = this;
                r0.<init>()
                return
        }

        public final p044bk.c<p222k9.b> serializer() {
                r0 = this;
                k9.b$a r0 = k9.b.a.f62591a
                return r0
        }
    }

    static {
            k9.b$b r0 = new k9.b$b
            r0.<init>()
            p222k9.b.Companion = r0
            fk.i0 r0 = new fk.i0
            kotlin.jvm.internal.H r1 = kotlin.jvm.internal.G.f62970a
            java.lang.Class<k9.l> r2 = p222k9.l.class
            vi.d r2 = r1.b(r2)
            k9.l$a r3 = k9.l.a.f62634a
            r0.<init>(r2, r3)
            fk.i0 r2 = new fk.i0
            java.lang.Class<com.apple.android.music.mediaapi.models.Error> r3 = com.apple.android.music.mediaapi.models.Error.class
            vi.d r1 = r1.b(r3)
            com.apple.android.music.mediaapi.models.Error$$serializer r3 = com.apple.android.music.mediaapi.models.Error$$serializer.INSTANCE
            r2.<init>(r1, r3)
            r1 = 2
            bk.c[] r1 = new p044bk.c[r1]
            r3 = 0
            r1[r3] = r0
            r0 = 1
            r1[r0] = r2
            p222k9.b.f62588c = r1
            return
    }

    public b() {
            r0 = this;
            r0.<init>()
            return
    }
}
