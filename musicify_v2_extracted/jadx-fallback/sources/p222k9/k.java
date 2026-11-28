package p222k9;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
@p044bk.h
public final class k implements java.io.Serializable {
    public static final k9.k.b Companion = null;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public java.lang.Double f62628a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public java.lang.Double f62629b;

    /* JADX INFO: compiled from: MusicApp */
    @p020ai.InterfaceC2824d
    public /* synthetic */ class a implements fk.C<p222k9.k> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public static final k9.k.a f62630a = null;
        private static final p088dk.e descriptor = null;

        static {
                k9.k$a r0 = new k9.k$a
                r0.<init>()
                k9.k.a.f62630a = r0
                fk.b0 r1 = new fk.b0
                java.lang.String r2 = "com.apple.android.music.mapapi.MapApiLocation"
                r3 = 2
                r1.<init>(r2, r0, r3)
                java.lang.String r0 = "lat"
                r2 = 1
                r1.j(r0, r2)
                java.lang.String r0 = "lng"
                r1.j(r0, r2)
                k9.k.a.descriptor = r1
                return
        }

        @Override // fk.C
        public final p044bk.c<?>[] childSerializers() {
                r3 = this;
                fk.t r3 = fk.C4976t.f58353a
                bk.c r0 = p066ck.a.b(r3)
                bk.c r3 = p066ck.a.b(r3)
                r1 = 2
                bk.c[] r1 = new p044bk.c[r1]
                r2 = 0
                r1[r2] = r0
                r0 = 1
                r1[r0] = r3
                return r1
        }

        @Override // p044bk.b
        public final java.lang.Object deserialize(ek.c r10) {
                r9 = this;
                java.lang.String r9 = "decoder"
                kotlin.jvm.internal.l.g(r10, r9)
                dk.e r9 = k9.k.a.descriptor
                ek.a r10 = r10.e(r9)
                r0 = 1
                r1 = 0
                r2 = 0
                r3 = r0
                r4 = r1
                r5 = r2
                r6 = r5
            L12:
                if (r3 == 0) goto L3d
                int r7 = r10.v0(r9)
                r8 = -1
                if (r7 == r8) goto L3b
                if (r7 == 0) goto L30
                if (r7 != r0) goto L2a
                fk.t r7 = fk.C4976t.f58353a
                java.lang.Object r6 = r10.z0(r9, r0, r7, r6)
                java.lang.Double r6 = (java.lang.Double) r6
                r4 = r4 | 2
                goto L12
            L2a:
                bk.k r9 = new bk.k
                r9.<init>(r7)
                throw r9
            L30:
                fk.t r7 = fk.C4976t.f58353a
                java.lang.Object r5 = r10.z0(r9, r1, r7, r5)
                java.lang.Double r5 = (java.lang.Double) r5
                r4 = r4 | 1
                goto L12
            L3b:
                r3 = r1
                goto L12
            L3d:
                r10.c(r9)
                k9.k r9 = new k9.k
                r9.<init>()
                r10 = r4 & 1
                if (r10 != 0) goto L4c
                r9.f62628a = r2
                goto L4e
            L4c:
                r9.f62628a = r5
            L4e:
                r10 = r4 & 2
                if (r10 != 0) goto L55
                r9.f62629b = r2
                return r9
            L55:
                r9.f62629b = r6
                return r9
        }

        @Override // p044bk.j, p044bk.b
        public final p088dk.e getDescriptor() {
                r0 = this;
                dk.e r0 = k9.k.a.descriptor
                return r0
        }

        @Override // p044bk.j
        public final void serialize(ek.d r4, java.lang.Object r5) {
                r3 = this;
                k9.k r5 = (p222k9.k) r5
                java.lang.String r3 = "encoder"
                kotlin.jvm.internal.l.g(r4, r3)
                java.lang.String r3 = "value"
                kotlin.jvm.internal.l.g(r5, r3)
                dk.e r3 = k9.k.a.descriptor
                ek.b r4 = r4.mo562e(r3)
                k9.k$b r0 = p222k9.k.Companion
                boolean r0 = r4.u0(r3)
                java.lang.Double r1 = r5.f62628a
                if (r0 == 0) goto L1d
                goto L1f
            L1d:
                if (r1 == 0) goto L25
            L1f:
                fk.t r0 = fk.C4976t.f58353a
                r2 = 0
                r4.Z(r3, r2, r0, r1)
            L25:
                boolean r0 = r4.u0(r3)
                java.lang.Double r5 = r5.f62629b
                if (r0 == 0) goto L2e
                goto L30
            L2e:
                if (r5 == 0) goto L36
            L30:
                fk.t r0 = fk.C4976t.f58353a
                r1 = 1
                r4.Z(r3, r1, r0, r5)
            L36:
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

        public final p044bk.c<p222k9.k> serializer() {
                r0 = this;
                k9.k$a r0 = k9.k.a.f62630a
                return r0
        }
    }

    static {
            k9.k$b r0 = new k9.k$b
            r0.<init>()
            p222k9.k.Companion = r0
            return
    }

    public k() {
            r1 = this;
            r1.<init>()
            r0 = 0
            r1.f62628a = r0
            r1.f62629b = r0
            return
    }
}
