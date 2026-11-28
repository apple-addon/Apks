package Q5;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class c implements p308oi.l {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f15660a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ java.lang.Object f15661b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ java.lang.Object f15662c;

    public /* synthetic */ c(com.apple.android.music.common.fragment.TopNavigationEpoxyFragment r2, Nj.J0 r3) {
            r1 = this;
            r0 = 1
            r1.f15660a = r0
            r1.<init>()
            r1.f15662c = r2
            r1.f15661b = r3
            return
    }

    public /* synthetic */ c(java.lang.Object r1, int r2, java.lang.Object r3) {
            r0 = this;
            r0.f15660a = r2
            r0.f15661b = r1
            r0.f15662c = r3
            r0.<init>()
            return
    }

    @Override // p308oi.l
    public final java.lang.Object invoke(java.lang.Object r8) {
            r7 = this;
            r0 = 0
            java.lang.Object r1 = r7.f15661b
            java.lang.Object r2 = r7.f15662c
            int r7 = r7.f15660a
            switch(r7) {
                case 0: goto Lc4;
                case 1: goto L9a;
                case 2: goto L8f;
                case 3: goto L56;
                default: goto La;
            }
        La:
            java.lang.String r8 = (java.lang.String) r8
            java.lang.String r7 = "newValue"
            kotlin.jvm.internal.l.g(r8, r7)
            java.lang.StringBuilder r7 = new java.lang.StringBuilder
            r7.<init>()
            int r3 = r8.length()
        L1a:
            if (r0 >= r3) goto L2c
            char r4 = r8.charAt(r0)
            boolean r5 = java.lang.Character.isDigit(r4)
            if (r5 == 0) goto L29
            r7.append(r4)
        L29:
            int r0 = r0 + 1
            goto L1a
        L2c:
            java.lang.String r7 = r7.toString()
            r8 = 4
            java.lang.String r7 = Gj.B.q0(r8, r7)
            float r0 = com.apple.android.music.ui.modal.X0.f50822a
            z0.t0 r2 = (p506z0.InterfaceC7000t0) r2
            java.lang.Object r0 = r2.getValue()
            java.lang.String r0 = (java.lang.String) r0
            boolean r0 = r7.equals(r0)
            if (r0 != 0) goto L53
            r2.setValue(r7)
            int r0 = r7.length()
            if (r0 != r8) goto L53
            oi.l r1 = (p308oi.l) r1
            r1.invoke(r7)
        L53:
            kotlin.Unit r7 = kotlin.Unit.f62964a
            return r7
        L56:
            O1.l r8 = (O1.l) r8
            z0.r0 r1 = (p506z0.InterfaceC6996r0) r1
            int r7 = r1.p()
            r3 = 4294967295(0xffffffff, double:2.1219957905E-314)
            if (r7 == 0) goto L6f
            long r5 = r8.f14406a
            long r5 = r5 & r3
            int r7 = (int) r5
            int r5 = r1.p()
            if (r7 >= r5) goto L76
        L6f:
            long r5 = r8.f14406a
            long r5 = r5 & r3
            int r7 = (int) r5
            r1.f(r7)
        L76:
            long r7 = r8.f14406a
            long r7 = r7 & r3
            int r7 = (int) r7
            int r8 = r1.p()
            int r7 = r7 - r8
            if (r7 >= 0) goto L82
            goto L83
        L82:
            r0 = r7
        L83:
            java.lang.Integer r7 = java.lang.Integer.valueOf(r0)
            oi.l r2 = (p308oi.l) r2
            r2.invoke(r7)
            kotlin.Unit r7 = kotlin.Unit.f62964a
            return r7
        L8f:
            o5.a r8 = (p295o5.a) r8
            com.apple.android.music.data.emoji.db.dao.EmojiGroupDao_Impl r1 = (com.apple.android.music.data.emoji.db.dao.EmojiGroupDao_Impl) r1
            com.apple.android.music.data.emoji.db.entities.EmojiGroup r2 = (com.apple.android.music.data.emoji.db.entities.EmojiGroup) r2
            kotlin.Unit r7 = com.apple.android.music.data.emoji.db.dao.EmojiGroupDao_Impl.d(r1, r2, r8)
            return r7
        L9a:
            java.lang.Throwable r8 = (java.lang.Throwable) r8
            int r7 = com.apple.android.music.common.fragment.TopNavigationEpoxyFragment.f41512e
            android.os.Handler r7 = new android.os.Handler
            android.os.Looper r0 = android.os.Looper.getMainLooper()
            r7.<init>(r0)
            com.apple.android.music.common.fragment.A r0 = new com.apple.android.music.common.fragment.A
            Nj.J0 r1 = (Nj.J0) r1
            com.apple.android.music.common.fragment.TopNavigationEpoxyFragment r2 = (com.apple.android.music.common.fragment.TopNavigationEpoxyFragment) r2
            r0.<init>(r2, r1)
            r7.post(r0)
            if (r8 != 0) goto Lbe
            com.apple.android.music.common.fragment.B r8 = new com.apple.android.music.common.fragment.B
            r8.<init>(r2)
            r7.post(r8)
            goto Lc1
        Lbe:
            r8.toString()
        Lc1:
            kotlin.Unit r7 = kotlin.Unit.f62964a
            return r7
        Lc4:
            Q5.b r8 = (Q5.b) r8
            Nj.J0 r1 = (Nj.J0) r1
            r7 = 0
            r1.a(r7)
            Pj.t r2 = (Pj.t) r2
            r2.e(r8)
            kotlin.Unit r7 = kotlin.Unit.f62964a
            return r7
    }
}
