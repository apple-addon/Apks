package p437va;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes3.dex */
@p044bk.h
public final class c {
    public static final va.c.b Companion = null;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public java.lang.String f77583a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public java.lang.Boolean f77584b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public java.lang.Boolean f77585c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public java.lang.String f77586d;

    /* JADX INFO: compiled from: MusicApp */
    @p020ai.InterfaceC2824d
    public /* synthetic */ class a implements fk.C<p437va.c> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public static final va.c.a f77587a = null;
        private static final p088dk.e descriptor = null;

        static {
                va.c$a r0 = new va.c$a
                r0.<init>()
                va.c.a.f77587a = r0
                fk.b0 r1 = new fk.b0
                java.lang.String r2 = "com.apple.android.music.replay.ReplayMetricsDataPayload"
                r3 = 4
                r1.<init>(r2, r0, r3)
                java.lang.String r0 = "DSID"
                r2 = 1
                r1.j(r0, r2)
                java.lang.String r0 = "isSubscribed"
                r1.j(r0, r2)
                java.lang.String r0 = "isSignedIn"
                r1.j(r0, r2)
                java.lang.String r0 = "storefront"
                r1.j(r0, r2)
                va.c.a.descriptor = r1
                return
        }

        @Override // fk.C
        public final p044bk.c<?>[] childSerializers() {
                r5 = this;
                fk.o0 r5 = fk.o0.f58340a
                bk.c r0 = p066ck.a.b(r5)
                fk.h r1 = fk.C4965h.f58317a
                bk.c r2 = p066ck.a.b(r1)
                bk.c r1 = p066ck.a.b(r1)
                bk.c r5 = p066ck.a.b(r5)
                r3 = 4
                bk.c[] r3 = new p044bk.c[r3]
                r4 = 0
                r3[r4] = r0
                r0 = 1
                r3[r0] = r2
                r0 = 2
                r3[r0] = r1
                r0 = 3
                r3[r0] = r5
                return r3
        }

        @Override // p044bk.b
        public final java.lang.Object deserialize(ek.c r12) {
                r11 = this;
                java.lang.String r11 = "decoder"
                kotlin.jvm.internal.l.g(r12, r11)
                dk.e r11 = va.c.a.descriptor
                ek.a r12 = r12.e(r11)
                r0 = 1
                r1 = 0
                r2 = 0
                r3 = r0
                r4 = r1
                r5 = r2
                r6 = r5
                r7 = r6
                r8 = r7
            L14:
                if (r3 == 0) goto L5b
                int r9 = r12.v0(r11)
                r10 = -1
                if (r9 == r10) goto L59
                if (r9 == 0) goto L4e
                if (r9 == r0) goto L43
                r10 = 2
                if (r9 == r10) goto L38
                r10 = 3
                if (r9 != r10) goto L32
                fk.o0 r9 = fk.o0.f58340a
                java.lang.Object r8 = r12.z0(r11, r10, r9, r8)
                java.lang.String r8 = (java.lang.String) r8
                r4 = r4 | 8
                goto L14
            L32:
                bk.k r11 = new bk.k
                r11.<init>(r9)
                throw r11
            L38:
                fk.h r9 = fk.C4965h.f58317a
                java.lang.Object r7 = r12.z0(r11, r10, r9, r7)
                java.lang.Boolean r7 = (java.lang.Boolean) r7
                r4 = r4 | 4
                goto L14
            L43:
                fk.h r9 = fk.C4965h.f58317a
                java.lang.Object r6 = r12.z0(r11, r0, r9, r6)
                java.lang.Boolean r6 = (java.lang.Boolean) r6
                r4 = r4 | 2
                goto L14
            L4e:
                fk.o0 r9 = fk.o0.f58340a
                java.lang.Object r5 = r12.z0(r11, r1, r9, r5)
                java.lang.String r5 = (java.lang.String) r5
                r4 = r4 | 1
                goto L14
            L59:
                r3 = r1
                goto L14
            L5b:
                r12.c(r11)
                va.c r11 = new va.c
                r11.<init>()
                r12 = r4 & 1
                if (r12 != 0) goto L6a
                r11.f77583a = r2
                goto L6c
            L6a:
                r11.f77583a = r5
            L6c:
                r12 = r4 & 2
                if (r12 != 0) goto L73
                r11.f77584b = r2
                goto L75
            L73:
                r11.f77584b = r6
            L75:
                r12 = r4 & 4
                if (r12 != 0) goto L7c
                r11.f77585c = r2
                goto L7e
            L7c:
                r11.f77585c = r7
            L7e:
                r12 = r4 & 8
                if (r12 != 0) goto L85
                r11.f77586d = r2
                return r11
            L85:
                r11.f77586d = r8
                return r11
        }

        @Override // p044bk.j, p044bk.b
        public final p088dk.e getDescriptor() {
                r0 = this;
                dk.e r0 = va.c.a.descriptor
                return r0
        }

        @Override // p044bk.j
        public final void serialize(ek.d r4, java.lang.Object r5) {
                r3 = this;
                va.c r5 = (p437va.c) r5
                java.lang.String r3 = "encoder"
                kotlin.jvm.internal.l.g(r4, r3)
                java.lang.String r3 = "value"
                kotlin.jvm.internal.l.g(r5, r3)
                dk.e r3 = va.c.a.descriptor
                ek.b r4 = r4.mo562e(r3)
                va.c$b r0 = p437va.c.Companion
                boolean r0 = r4.u0(r3)
                if (r0 == 0) goto L1b
                goto L1f
            L1b:
                java.lang.String r0 = r5.f77583a
                if (r0 == 0) goto L27
            L1f:
                fk.o0 r0 = fk.o0.f58340a
                java.lang.String r1 = r5.f77583a
                r2 = 0
                r4.Z(r3, r2, r0, r1)
            L27:
                boolean r0 = r4.u0(r3)
                if (r0 == 0) goto L2e
                goto L32
            L2e:
                java.lang.Boolean r0 = r5.f77584b
                if (r0 == 0) goto L3a
            L32:
                fk.h r0 = fk.C4965h.f58317a
                java.lang.Boolean r1 = r5.f77584b
                r2 = 1
                r4.Z(r3, r2, r0, r1)
            L3a:
                boolean r0 = r4.u0(r3)
                if (r0 == 0) goto L41
                goto L45
            L41:
                java.lang.Boolean r0 = r5.f77585c
                if (r0 == 0) goto L4d
            L45:
                fk.h r0 = fk.C4965h.f58317a
                java.lang.Boolean r1 = r5.f77585c
                r2 = 2
                r4.Z(r3, r2, r0, r1)
            L4d:
                boolean r0 = r4.u0(r3)
                if (r0 == 0) goto L54
                goto L58
            L54:
                java.lang.String r0 = r5.f77586d
                if (r0 == 0) goto L60
            L58:
                fk.o0 r0 = fk.o0.f58340a
                java.lang.String r5 = r5.f77586d
                r1 = 3
                r4.Z(r3, r1, r0, r5)
            L60:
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

        public final p044bk.c<p437va.c> serializer() {
                r0 = this;
                va.c$a r0 = va.c.a.f77587a
                return r0
        }
    }

    static {
            va.c$b r0 = new va.c$b
            r0.<init>()
            p437va.c.Companion = r0
            return
    }

    public c() {
            r0 = this;
            r0.<init>()
            return
    }
}
