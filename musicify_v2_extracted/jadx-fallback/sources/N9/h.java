package N9;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
public final class h {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final N9.h f13346a = null;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public static final com.apple.android.music.navigation.deeplink.j f13347b = null;

    /* JADX INFO: compiled from: MusicApp */
    public /* synthetic */ class a extends kotlin.jvm.internal.C5267k implements p308oi.p<android.net.Uri, androidx.fragment.app.ActivityC2871t, kotlin.Unit> {
        @Override // p308oi.p
        public final kotlin.Unit invoke(android.net.Uri r7, androidx.fragment.app.ActivityC2871t r8) {
                r6 = this;
                r3 = r7
                android.net.Uri r3 = (android.net.Uri) r3
                r2 = r8
                androidx.fragment.app.t r2 = (androidx.fragment.app.ActivityC2871t) r2
                java.lang.String r7 = "p0"
                kotlin.jvm.internal.l.g(r3, r7)
                java.lang.String r7 = "p1"
                kotlin.jvm.internal.l.g(r2, r7)
                java.lang.Object r6 = r6.receiver
                N9.h r6 = (N9.h) r6
                r6.getClass()
                java.lang.String r1 = r3.getLastPathSegment()
                if (r1 != 0) goto L29
                r3.toString()
                com.apple.android.music.navigation.deeplink.e r6 = com.apple.android.music.navigation.deeplink.C3836e.f45607a
                r6.getClass()
                com.apple.android.music.navigation.deeplink.C3836e.d(r3, r2)
                goto L56
            L29:
                java.lang.String r6 = "ts"
                java.lang.String r6 = r3.getQueryParameter(r6)
                if (r6 == 0) goto L45
                java.lang.Float r6 = Gj.v.p(r6)
                if (r6 == 0) goto L45
                float r6 = r6.floatValue()
                r7 = 1000(0x3e8, float:1.401E-42)
                float r7 = (float) r7
                float r6 = r6 * r7
                int r6 = p347qi.a.b(r6)
            L43:
                r4 = r6
                goto L47
            L45:
                r6 = -1
                goto L43
            L47:
                androidx.lifecycle.x r6 = E.a.g(r2)
                N9.d r0 = new N9.d
                r5 = 0
                r0.<init>(r1, r2, r3, r4, r5)
                r7 = 3
                r8 = 0
                Nj.C1699g.c(r6, r8, r8, r0, r7)
            L56:
                kotlin.Unit r6 = kotlin.Unit.f62964a
                return r6
        }
    }

    static {
            N9.h r2 = new N9.h
            r2.<init>()
            N9.h.f13346a = r2
            kotlin.jvm.internal.H r0 = kotlin.jvm.internal.G.f62970a
            java.lang.Class<N9.h> r1 = N9.h.class
            vi.d r0 = r0.b(r1)
            r0.i()
            com.apple.android.music.navigation.deeplink.j r7 = new com.apple.android.music.navigation.deeplink.j
            java.lang.String r0 = "/lyrics/{id}"
            java.lang.String[] r8 = new java.lang.String[]{r0}
            r9 = r7
            com.apple.android.music.common.z r7 = com.apple.android.music.common.EnumC3570z.NEW
            N9.a r10 = new N9.a
            N9.h$a r0 = new N9.h$a
            java.lang.String r5 = "handleLyricsShareUri(Landroid/net/Uri;Landroidx/fragment/app/FragmentActivity;)V"
            r6 = 0
            r1 = 2
            java.lang.Class<N9.h> r3 = N9.h.class
            java.lang.String r4 = "handleLyricsShareUri"
            r0.<init>(r1, r2, r3, r4, r5, r6)
            I.X0 r1 = new I.X0
            r2 = 1
            r1.<init>(r2)
            r10.<init>(r1, r0)
            r14 = 0
            r15 = 0
            r5 = 0
            r6 = 2131361880(0x7f0a0058, float:1.8343525E38)
            r4 = r8
            r8 = 0
            r3 = r9
            r9 = 0
            r11 = 0
            r12 = 0
            r13 = 0
            r16 = 4018(0xfb2, float:5.63E-42)
            r3.<init>(r4, r5, r6, r7, r8, r9, r10, r11, r12, r13, r14, r15, r16)
            N9.h.f13347b = r3
            return
    }

    public h() {
            r0 = this;
            r0.<init>()
            return
    }

    public static final java.lang.Object a(N9.h r13, com.apple.android.music.model.CollectionItemView r14, int r15, androidx.fragment.app.ActivityC2871t r16, p150gi.c r17) {
            r0 = r17
            r13.getClass()
            boolean r1 = r0 instanceof N9.e
            if (r1 == 0) goto L18
            r1 = r0
            N9.e r1 = (N9.e) r1
            int r2 = r1.f13337f
            r3 = -2147483648(0xffffffff80000000, float:-0.0)
            r4 = r2 & r3
            if (r4 == 0) goto L18
            int r2 = r2 - r3
            r1.f13337f = r2
            goto L1d
        L18:
            N9.e r1 = new N9.e
            r1.<init>(r13, r0)
        L1d:
            java.lang.Object r0 = r1.f13335d
            fi.a r2 = p129fi.a.COROUTINE_SUSPENDED
            int r3 = r1.f13337f
            r4 = 2
            r5 = 1
            r6 = 0
            if (r3 == 0) goto L45
            if (r3 == r5) goto L38
            if (r3 != r4) goto L30
            p020ai.r.b(r0)     // Catch: Nj.Q0 -> L7b
            goto L78
        L30:
            java.lang.IllegalStateException r13 = new java.lang.IllegalStateException
            java.lang.String r14 = "call to 'resume' before 'invoke' with coroutine"
            r13.<init>(r14)
            throw r13
        L38:
            int r13 = r1.f13334c
            androidx.fragment.app.t r14 = r1.f13333b
            com.apple.android.music.model.CollectionItemView r3 = r1.f13332a
            p020ai.r.b(r0)
            r10 = r13
            r11 = r14
            r9 = r3
            goto L5d
        L45:
            p020ai.r.b(r0)
            r1.f13332a = r14
            r0 = r16
            r1.f13333b = r0
            r1.f13334c = r15
            r1.f13337f = r5
            java.lang.Object r13 = r13.b(r1)
            if (r13 != r2) goto L59
            goto L77
        L59:
            r9 = r14
            r10 = r15
            r11 = r0
            r0 = r13
        L5d:
            r8 = r0
            J4.x r8 = (J4.C1483x) r8
            if (r8 != 0) goto L63
            goto L7b
        L63:
            N9.g r7 = new N9.g     // Catch: Nj.Q0 -> L7b
            r12 = 0
            r7.<init>(r8, r9, r10, r11, r12)     // Catch: Nj.Q0 -> L7b
            r1.f13332a = r6     // Catch: Nj.Q0 -> L7b
            r1.f13333b = r6     // Catch: Nj.Q0 -> L7b
            r1.f13337f = r4     // Catch: Nj.Q0 -> L7b
            r13 = 30000(0x7530, double:1.4822E-319)
            java.lang.Object r0 = Nj.S0.b(r13, r7, r1)     // Catch: Nj.Q0 -> L7b
            if (r0 != r2) goto L78
        L77:
            return r2
        L78:
            java.lang.String r0 = (java.lang.String) r0     // Catch: Nj.Q0 -> L7b
            return r0
        L7b:
            return r6
    }

    public final java.lang.Object b(p150gi.c r6) {
            r5 = this;
            boolean r0 = r6 instanceof N9.b
            if (r0 == 0) goto L13
            r0 = r6
            N9.b r0 = (N9.b) r0
            int r1 = r0.f13318c
            r2 = -2147483648(0xffffffff80000000, float:-0.0)
            r3 = r1 & r2
            if (r3 == 0) goto L13
            int r1 = r1 - r2
            r0.f13318c = r1
            goto L18
        L13:
            N9.b r0 = new N9.b
            r0.<init>(r5, r6)
        L18:
            java.lang.Object r5 = r0.f13316a
            fi.a r6 = p129fi.a.COROUTINE_SUSPENDED
            int r1 = r0.f13318c
            r2 = 0
            r3 = 1
            if (r1 == 0) goto L30
            if (r1 != r3) goto L28
            p020ai.r.b(r5)     // Catch: Nj.Q0 -> L4c
            goto L49
        L28:
            java.lang.IllegalStateException r5 = new java.lang.IllegalStateException
            java.lang.String r6 = "call to 'resume' before 'invoke' with coroutine"
            r5.<init>(r6)
            throw r5
        L30:
            p020ai.r.b(r5)
            J4.x r5 = p182ia.a.f59746f
            if (r5 == 0) goto L38
            return r5
        L38:
            N9.c r5 = new N9.c     // Catch: Nj.Q0 -> L4c
            r1 = 2
            r5.<init>(r1, r2)     // Catch: Nj.Q0 -> L4c
            r0.f13318c = r3     // Catch: Nj.Q0 -> L4c
            r3 = 3000(0xbb8, double:1.482E-320)
            java.lang.Object r5 = Nj.S0.b(r3, r5, r0)     // Catch: Nj.Q0 -> L4c
            if (r5 != r6) goto L49
            return r6
        L49:
            J4.x r5 = (J4.C1483x) r5     // Catch: Nj.Q0 -> L4c
            return r5
        L4c:
            return r2
    }
}
