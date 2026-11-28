package S9;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
@kotlin.Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0004\b\u0087\b\u0018\u0000 \u00022\u00020\u0001:\u0002\u0003\u0004¨\u0006\u0005"}, d2 = {"LS9/d;", "", "Companion", "a", "b", "SV_MediaApi_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
@p044bk.h
public final class d {
    public static final S9.d.b Companion = null;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final java.lang.Integer f19196a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final S9.c f19197b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final java.util.List<S9.e> f19198c;

    /* JADX INFO: compiled from: MusicApp */
    @p020ai.InterfaceC2824d
    public /* synthetic */ class a implements fk.C<S9.d> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public static final S9.d.a f19199a = null;
        private static final p088dk.e descriptor = null;

        static {
                S9.d$a r0 = new S9.d$a
                r0.<init>()
                S9.d.a.f19199a = r0
                fk.b0 r1 = new fk.b0
                java.lang.String r2 = "com.apple.android.music.play.model.SDKAppAuthorizations"
                r3 = 3
                r1.<init>(r2, r0, r3)
                java.lang.String r0 = "status"
                r2 = 1
                r1.j(r0, r2)
                java.lang.String r0 = "data"
                r1.j(r0, r2)
                java.lang.String r0 = "appList"
                r1.j(r0, r2)
                S9.d.a.descriptor = r1
                return
        }

        @Override // fk.C
        public final p044bk.c<?>[] childSerializers() {
                r4 = this;
                fk.J r4 = fk.J.f58272a
                bk.c r4 = p066ck.a.b(r4)
                S9.c$a r0 = S9.c.a.f19195a
                bk.c r0 = p066ck.a.b(r0)
                S9.a r1 = S9.a.f19186a
                bk.c r1 = p066ck.a.b(r1)
                r2 = 3
                bk.c[] r2 = new p044bk.c[r2]
                r3 = 0
                r2[r3] = r4
                r4 = 1
                r2[r4] = r0
                r4 = 2
                r2[r4] = r1
                return r2
        }

        @Override // p044bk.b
        public final java.lang.Object deserialize(ek.c r10) {
                r9 = this;
                java.lang.String r9 = "decoder"
                kotlin.jvm.internal.l.g(r10, r9)
                dk.e r9 = S9.d.a.descriptor
                ek.a r10 = r10.e(r9)
                r0 = 1
                r1 = 0
                r2 = 0
                r5 = r0
                r6 = r1
                r3 = r2
                r4 = r3
            L12:
                if (r5 == 0) goto L4b
                int r7 = r10.v0(r9)
                r8 = -1
                if (r7 == r8) goto L49
                if (r7 == 0) goto L3e
                if (r7 == r0) goto L33
                r8 = 2
                if (r7 != r8) goto L2d
                S9.a r7 = S9.a.f19186a
                java.lang.Object r4 = r10.z0(r9, r8, r7, r4)
                java.util.List r4 = (java.util.List) r4
                r6 = r6 | 4
                goto L12
            L2d:
                bk.k r9 = new bk.k
                r9.<init>(r7)
                throw r9
            L33:
                S9.c$a r7 = S9.c.a.f19195a
                java.lang.Object r3 = r10.z0(r9, r0, r7, r3)
                S9.c r3 = (S9.c) r3
                r6 = r6 | 2
                goto L12
            L3e:
                fk.J r7 = fk.J.f58272a
                java.lang.Object r2 = r10.z0(r9, r1, r7, r2)
                java.lang.Integer r2 = (java.lang.Integer) r2
                r6 = r6 | 1
                goto L12
            L49:
                r5 = r1
                goto L12
            L4b:
                r10.c(r9)
                S9.d r9 = new S9.d
                r9.<init>(r6, r2, r3, r4)
                return r9
        }

        @Override // p044bk.j, p044bk.b
        public final p088dk.e getDescriptor() {
                r0 = this;
                dk.e r0 = S9.d.a.descriptor
                return r0
        }

        @Override // p044bk.j
        public final void serialize(ek.d r4, java.lang.Object r5) {
                r3 = this;
                S9.d r5 = (S9.d) r5
                java.lang.String r3 = "encoder"
                kotlin.jvm.internal.l.g(r4, r3)
                java.lang.String r3 = "value"
                kotlin.jvm.internal.l.g(r5, r3)
                dk.e r3 = S9.d.a.descriptor
                ek.b r4 = r4.mo562e(r3)
                S9.d$b r0 = S9.d.Companion
                boolean r0 = r4.u0(r3)
                java.lang.Integer r1 = r5.f19196a
                if (r0 == 0) goto L1d
                goto L1f
            L1d:
                if (r1 == 0) goto L25
            L1f:
                fk.J r0 = fk.J.f58272a
                r2 = 0
                r4.Z(r3, r2, r0, r1)
            L25:
                boolean r0 = r4.u0(r3)
                S9.c r1 = r5.f19197b
                if (r0 == 0) goto L2e
                goto L30
            L2e:
                if (r1 == 0) goto L36
            L30:
                S9.c$a r0 = S9.c.a.f19195a
                r2 = 1
                r4.Z(r3, r2, r0, r1)
            L36:
                boolean r0 = r4.u0(r3)
                java.util.List<S9.e> r5 = r5.f19198c
                if (r0 == 0) goto L3f
                goto L4f
            L3f:
                if (r1 == 0) goto L48
                S9.b r0 = r1.f19193c
                if (r0 == 0) goto L48
                java.util.List<S9.e> r0 = r0.f19188a
                goto L49
            L48:
                r0 = 0
            L49:
                boolean r0 = kotlin.jvm.internal.l.c(r5, r0)
                if (r0 != 0) goto L55
            L4f:
                S9.a r0 = S9.a.f19186a
                r1 = 2
                r4.Z(r3, r1, r0, r5)
            L55:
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

        public final p044bk.c<S9.d> serializer() {
                r0 = this;
                S9.d$a r0 = S9.d.a.f19199a
                return r0
        }
    }

    static {
            S9.d$b r0 = new S9.d$b
            r0.<init>()
            S9.d.Companion = r0
            return
    }

    public d() {
            r1 = this;
            r0 = 0
            r1.<init>(r0)
            return
    }

    public d(int r3, java.lang.Integer r4, S9.c r5, java.util.List r6) {
            r2 = this;
            r2.<init>()
            r0 = r3 & 1
            r1 = 0
            if (r0 != 0) goto Lb
            r2.f19196a = r1
            goto Ld
        Lb:
            r2.f19196a = r4
        Ld:
            r4 = r3 & 2
            if (r4 != 0) goto L14
            r2.f19197b = r1
            goto L16
        L14:
            r2.f19197b = r5
        L16:
            r3 = r3 & 4
            if (r3 != 0) goto L27
            S9.c r3 = r2.f19197b
            if (r3 == 0) goto L24
            S9.b r3 = r3.f19193c
            if (r3 == 0) goto L24
            java.util.List<S9.e> r1 = r3.f19188a
        L24:
            r2.f19198c = r1
            return
        L27:
            r2.f19198c = r6
            return
    }

    public d(java.lang.Object r1) {
            r0 = this;
            r0.<init>()
            r1 = 0
            r0.f19196a = r1
            r0.f19197b = r1
            r0.f19198c = r1
            return
    }

    public final boolean equals(java.lang.Object r5) {
            r4 = this;
            r0 = 1
            if (r4 != r5) goto L4
            return r0
        L4:
            boolean r1 = r5 instanceof S9.d
            r2 = 0
            if (r1 != 0) goto La
            return r2
        La:
            S9.d r5 = (S9.d) r5
            java.lang.Integer r1 = r5.f19196a
            java.lang.Integer r3 = r4.f19196a
            boolean r1 = kotlin.jvm.internal.l.c(r3, r1)
            if (r1 != 0) goto L17
            return r2
        L17:
            S9.c r1 = r4.f19197b
            S9.c r3 = r5.f19197b
            boolean r1 = kotlin.jvm.internal.l.c(r1, r3)
            if (r1 != 0) goto L22
            return r2
        L22:
            java.util.List<S9.e> r4 = r4.f19198c
            java.util.List<S9.e> r5 = r5.f19198c
            boolean r4 = kotlin.jvm.internal.l.c(r4, r5)
            if (r4 != 0) goto L2d
            return r2
        L2d:
            return r0
    }

    public final int hashCode() {
            r3 = this;
            r0 = 0
            java.lang.Integer r1 = r3.f19196a
            if (r1 != 0) goto L7
            r1 = r0
            goto Lb
        L7:
            int r1 = r1.hashCode()
        Lb:
            int r1 = r1 * 31
            S9.c r2 = r3.f19197b
            if (r2 != 0) goto L13
            r2 = r0
            goto L17
        L13:
            int r2 = r2.hashCode()
        L17:
            int r1 = r1 + r2
            int r1 = r1 * 31
            java.util.List<S9.e> r3 = r3.f19198c
            if (r3 != 0) goto L1f
            goto L23
        L1f:
            int r0 = r3.hashCode()
        L23:
            int r1 = r1 + r0
            return r1
    }

    public final java.lang.String toString() {
            r2 = this;
            java.lang.StringBuilder r0 = new java.lang.StringBuilder
            java.lang.String r1 = "SDKAppAuthorizations(status="
            r0.<init>(r1)
            java.lang.Integer r1 = r2.f19196a
            r0.append(r1)
            java.lang.String r1 = ", data="
            r0.append(r1)
            S9.c r1 = r2.f19197b
            r0.append(r1)
            java.lang.String r1 = ", appList="
            r0.append(r1)
            java.util.List<S9.e> r2 = r2.f19198c
            r0.append(r2)
            java.lang.String r2 = ")"
            r0.append(r2)
            java.lang.String r2 = r0.toString()
            return r2
    }
}
