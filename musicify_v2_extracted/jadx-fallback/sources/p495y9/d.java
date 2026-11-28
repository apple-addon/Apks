package p495y9;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
public final class d implements jk.v {

    /* JADX INFO: compiled from: MusicApp */
    public static final class a {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final java.lang.String f85106a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public final java.lang.String f85107b;

        public a(java.lang.String r1, java.lang.String r2) {
                r0 = this;
                r0.<init>()
                r0.f85106a = r1
                r0.f85107b = r2
                return
        }

        public final boolean equals(java.lang.Object r5) {
                r4 = this;
                r0 = 1
                if (r4 != r5) goto L4
                return r0
            L4:
                boolean r1 = r5 instanceof y9.d.a
                r2 = 0
                if (r1 != 0) goto La
                return r2
            La:
                y9.d$a r5 = (y9.d.a) r5
                java.lang.String r1 = r5.f85106a
                java.lang.String r3 = r4.f85106a
                boolean r1 = kotlin.jvm.internal.l.c(r3, r1)
                if (r1 != 0) goto L17
                return r2
            L17:
                java.lang.String r4 = r4.f85107b
                java.lang.String r5 = r5.f85107b
                boolean r4 = kotlin.jvm.internal.l.c(r4, r5)
                if (r4 != 0) goto L22
                return r2
            L22:
                return r0
        }

        public final int hashCode() {
                r2 = this;
                r0 = 0
                java.lang.String r1 = r2.f85106a
                if (r1 != 0) goto L7
                r1 = r0
                goto Lb
            L7:
                int r1 = r1.hashCode()
            Lb:
                int r1 = r1 * 31
                java.lang.String r2 = r2.f85107b
                if (r2 != 0) goto L12
                goto L16
            L12:
                int r0 = r2.hashCode()
            L16:
                int r1 = r1 + r0
                return r1
        }

        public final java.lang.String toString() {
                r2 = this;
                java.lang.StringBuilder r0 = new java.lang.StringBuilder
                java.lang.String r1 = "AnisetteSignature(mid="
                r0.<init>(r1)
                java.lang.String r1 = r2.f85106a
                r0.append(r1)
                java.lang.String r1 = ", otp="
                r0.append(r1)
                java.lang.String r2 = r2.f85107b
                java.lang.String r1 = ")"
                java.lang.String r2 = J3.B.a(r0, r2, r1)
                return r2
        }
    }

    static {
            kotlin.jvm.internal.H r0 = kotlin.jvm.internal.G.f62970a
            java.lang.Class<y9.d> r1 = p495y9.d.class
            vi.d r0 = r0.b(r1)
            r0.i()
            return
    }

    public d() {
            r0 = this;
            r0.<init>()
            return
    }

    @Override // jk.v
    public final jk.D a(ok.f r8) {
            r7 = this;
            monitor-enter(r7)
            jk.A r0 = r8.f67438e     // Catch: java.lang.Throwable -> L68
            java.lang.System.currentTimeMillis()     // Catch: java.lang.Throwable -> L68
            jk.u r1 = r0.f61278a     // Catch: java.lang.Throwable -> L68
            nk.c r1 = r8.f67437d     // Catch: java.lang.Throwable -> L68
            r2 = 0
            if (r1 == 0) goto L10
            nk.g r1 = r1.f66162f     // Catch: java.lang.Throwable -> L68
            goto L11
        L10:
            r1 = r2
        L11:
            java.util.Objects.toString(r1)     // Catch: java.lang.Throwable -> L68
            jk.D r1 = r8.b(r0)     // Catch: java.lang.Throwable -> L68
            java.lang.String r3 = "X-Apple-AMD-Action"
            java.lang.String r3 = jk.D.b(r3, r1)     // Catch: java.lang.Throwable -> L68
            r4 = 1
            r5 = 0
            if (r3 == 0) goto L24
            r3 = r4
            goto L25
        L24:
            r3 = r5
        L25:
            java.lang.String r6 = "X-Apple-AMD-Data"
            java.lang.String r6 = jk.D.b(r6, r1)     // Catch: java.lang.Throwable -> L68
            if (r6 == 0) goto L2e
            goto L2f
        L2e:
            r4 = r5
        L2f:
            if (r3 == 0) goto L6a
            if (r4 == 0) goto L6a
            r1.close()     // Catch: java.lang.Throwable -> L68
            y9.f r1 = new y9.f     // Catch: java.lang.Throwable -> L68
            r1.<init>(r7, r2)     // Catch: java.lang.Throwable -> L68
            ei.f r2 = p108ei.f.f57341a     // Catch: java.lang.Throwable -> L68
            java.lang.Object r1 = Nj.C1699g.d(r2, r1)     // Catch: java.lang.Throwable -> L68
            y9.d$a r1 = (y9.d.a) r1     // Catch: java.lang.Throwable -> L68
            jk.A$a r0 = r0.b()     // Catch: java.lang.Throwable -> L68
            java.lang.String r2 = r1.f85106a     // Catch: java.lang.Throwable -> L68
            java.lang.String r3 = ""
            if (r2 != 0) goto L4e
            r2 = r3
        L4e:
            java.lang.String r4 = "X-Apple-AMD-M"
            r0.a(r4, r2)     // Catch: java.lang.Throwable -> L68
            java.lang.String r1 = r1.f85107b     // Catch: java.lang.Throwable -> L68
            if (r1 != 0) goto L58
            goto L59
        L58:
            r3 = r1
        L59:
            java.lang.String r1 = "X-Apple-AMD"
            r0.a(r1, r3)     // Catch: java.lang.Throwable -> L68
            jk.A r0 = r0.b()     // Catch: java.lang.Throwable -> L68
            jk.D r8 = r8.b(r0)     // Catch: java.lang.Throwable -> L68
            monitor-exit(r7)
            return r8
        L68:
            r8 = move-exception
            goto L78
        L6a:
            jk.t r8 = r1.f61298f     // Catch: java.lang.Throwable -> L68
            java.util.Objects.toString(r8)     // Catch: java.lang.Throwable -> L68
            jk.A r8 = r1.f61293a     // Catch: java.lang.Throwable -> L68
            jk.u r8 = r8.f61278a     // Catch: java.lang.Throwable -> L68
            java.lang.System.currentTimeMillis()     // Catch: java.lang.Throwable -> L68
            monitor-exit(r7)
            return r1
        L78:
            monitor-exit(r7)
            throw r8
    }

    public final java.lang.Object b(p150gi.c r5) {
            r4 = this;
            boolean r0 = r5 instanceof p495y9.e
            if (r0 == 0) goto L13
            r0 = r5
            y9.e r0 = (p495y9.e) r0
            int r1 = r0.f85111d
            r2 = -2147483648(0xffffffff80000000, float:-0.0)
            r3 = r1 & r2
            if (r3 == 0) goto L13
            int r1 = r1 - r2
            r0.f85111d = r1
            goto L18
        L13:
            y9.e r0 = new y9.e
            r0.<init>(r4, r5)
        L18:
            java.lang.Object r4 = r0.f85109b
            fi.a r5 = p129fi.a.COROUTINE_SUSPENDED
            int r1 = r0.f85111d
            r2 = 1
            if (r1 == 0) goto L31
            if (r1 != r2) goto L29
            com.apple.android.music.storeapi.modelprivate.Request r5 = r0.f85108a
            p020ai.r.b(r4)
            goto L4e
        L29:
            java.lang.IllegalStateException r4 = new java.lang.IllegalStateException
            java.lang.String r5 = "call to 'resume' before 'invoke' with coroutine"
            r4.<init>(r5)
            throw r4
        L31:
            p020ai.r.b(r4)
            com.apple.android.music.storeapi.modelprivate.Request$Builder r4 = new com.apple.android.music.storeapi.modelprivate.Request$Builder
            r4.<init>()
            com.apple.android.music.storeapi.modelprivate.Request r4 = r4.build()
            ub.a r1 = new ub.a
            r1.<init>()
            r0.f85108a = r4
            r0.f85111d = r2
            java.lang.Object r0 = r1.a(r4, r0)
            if (r0 != r5) goto L4d
            return r5
        L4d:
            r5 = r4
        L4e:
            y9.d$a r4 = new y9.d$a
            com.apple.android.music.storeapi.modelprivate.Headers r0 = r5.getHeaders()
            java.lang.String r1 = "X-Apple-AMD-M"
            java.lang.String r0 = r0.get(r1)
            com.apple.android.music.storeapi.modelprivate.Headers r5 = r5.getHeaders()
            java.lang.String r1 = "X-Apple-AMD"
            java.lang.String r5 = r5.get(r1)
            r4.<init>(r0, r5)
            return r4
    }
}
