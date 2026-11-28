package F7;

/* JADX INFO: renamed from: F7.e, reason: case insensitive filesystem */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
public final /* synthetic */ class C1126e implements p308oi.l {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f3994a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ java.lang.Object f3995b;

    public /* synthetic */ C1126e(G9.g r1, java.util.Map r2) {
            r0 = this;
            r1 = 1
            r0.f3994a = r1
            r0.<init>()
            r0.f3995b = r2
            return
    }

    public /* synthetic */ C1126e(java.lang.Object r1, int r2) {
            r0 = this;
            r0.f3994a = r2
            r0.f3995b = r1
            r0.<init>()
            return
    }

    @Override // p308oi.l
    public final java.lang.Object invoke(java.lang.Object r9) {
            r8 = this;
            r0 = 0
            java.lang.Object r1 = r8.f3995b
            int r8 = r8.f3994a
            switch(r8) {
                case 0: goto L101;
                case 1: goto La9;
                case 2: goto L96;
                case 3: goto L82;
                case 4: goto L4f;
                case 5: goto L17;
                default: goto L8;
            }
        L8:
            w1.L r9 = (p447w1.L) r9
            java.lang.String r8 = "$this$semantics"
            kotlin.jvm.internal.l.g(r9, r8)
            java.lang.String r1 = (java.lang.String) r1
            p447w1.H.h(r1, r9)
            kotlin.Unit r8 = kotlin.Unit.f62964a
            return r8
        L17:
            java.lang.Boolean r9 = (java.lang.Boolean) r9
            boolean r8 = r9.booleanValue()
            int r0 = com.apple.android.music.settings2.fragment.InternalDebugSettingsFragment.f49374l0
            com.apple.android.music.settings2.fragment.InternalDebugSettingsFragment r1 = (com.apple.android.music.settings2.fragment.InternalDebugSettingsFragment) r1
            android.content.Context r0 = r1.getContext()
            if (r0 == 0) goto L3a
            java.lang.Object[] r9 = new java.lang.Object[]{r9}
            r2 = 2132018169(0x7f1403f9, float:1.9674637E38)
            java.lang.String r9 = r1.getString(r2, r9)
            r1 = 0
            android.widget.Toast r9 = android.widget.Toast.makeText(r0, r9, r1)
            r9.show()
        L3a:
            com.apple.android.music.utils.s$b r9 = com.apple.android.music.utils.C4172s.f51405c
            com.apple.android.music.utils.s r9 = r9.a()
            com.apple.android.music.utils.s$a r0 = com.apple.android.music.utils.C4172s.a.DEBUG_SETTINGS
            java.lang.String r1 = "auditSource"
            kotlin.jvm.internal.l.g(r0, r1)
            r1 = -1
            r9.f(r0, r1, r8)
            kotlin.Unit r8 = kotlin.Unit.f62964a
            return r8
        L4f:
            Sa.e0 r9 = (Sa.e0) r9
            int r8 = com.apple.android.music.settings2.fragment.AccountSettingsSubscriptionFragment.f49278h
            java.lang.String r8 = "subscription"
            kotlin.jvm.internal.l.g(r9, r8)
            java.lang.String r8 = r9.f19283a
            if (r8 != 0) goto L5d
            goto L7f
        L5d:
            com.apple.android.music.settings2.fragment.AccountSettingsSubscriptionFragment r1 = (com.apple.android.music.settings2.fragment.AccountSettingsSubscriptionFragment) r1
            r9 = 1
            r1.f49281c = r9
            O4.w r2 = E1.M.g(r1)
            kotlin.Pair r9 = new kotlin.Pair
            java.lang.String r0 = "show_subscription_detail"
            r9.<init>(r0, r8)
            kotlin.Pair[] r8 = new kotlin.Pair[]{r9}
            android.os.Bundle r4 = p352r2.c.a(r8)
            r5 = 0
            r6 = 0
            r3 = 2131364288(0x7f0a09c0, float:1.8348409E38)
            r7 = 12
            M9.p.p(r2, r3, r4, r5, r6, r7)
        L7f:
            kotlin.Unit r8 = kotlin.Unit.f62964a
            return r8
        L82:
            z0.S r9 = (p506z0.S) r9
            java.util.HashMap<java.lang.String, java.lang.String> r8 = com.apple.android.music.collection.mediaapi.fragment.PlaylistEditCoverFragment.f38841g
            java.lang.String r8 = "$this$DisposableEffect"
            kotlin.jvm.internal.l.g(r9, r8)
            com.apple.android.music.collection.mediaapi.fragment.PlaylistEditCoverFragment r1 = (com.apple.android.music.collection.mediaapi.fragment.PlaylistEditCoverFragment) r1
            com.apple.android.music.metrics.c.i(r1, r0)
            com.apple.android.music.collection.mediaapi.fragment.r0 r8 = new com.apple.android.music.collection.mediaapi.fragment.r0
            r8.<init>()
            return r8
        L96:
            dk.a r9 = (p088dk.a) r9
            java.lang.String r8 = "$this$buildSerialDescriptor"
            kotlin.jvm.internal.l.g(r9, r8)
            bk.a r1 = (p044bk.a) r1
            r1.getClass()
            bi.x r8 = p042bi.x.f36258a
            r9.f56941b = r8
            kotlin.Unit r8 = kotlin.Unit.f62964a
            return r8
        La9:
            com.apple.android.music.mediaapi.models.anthem.AddOperation r9 = (com.apple.android.music.mediaapi.models.anthem.AddOperation) r9
            java.lang.String r8 = "addOperation"
            kotlin.jvm.internal.l.g(r9, r8)
            java.lang.String r8 = r9.getCatalogId()
            if (r8 != 0) goto Lc0
            java.lang.String r8 = r9.getCloudID()
            if (r8 != 0) goto Lc0
            r9.toString()
            goto L100
        Lc0:
            r5 = r8
            java.util.Map r1 = (java.util.Map) r1
            java.lang.Object r8 = r1.get(r5)
            r7 = r8
            com.apple.android.music.mediaapi.models.MediaEntity r7 = (com.apple.android.music.mediaapi.models.MediaEntity) r7
            if (r7 != 0) goto Ld0
            r9.toString()
            goto L100
        Ld0:
            K9.g r2 = new K9.g
            java.lang.String r8 = r9.getItemUUID()
            java.lang.String r0 = "toString(...)"
            if (r8 != 0) goto Le5
            java.util.UUID r8 = java.util.UUID.randomUUID()
            java.lang.String r8 = r8.toString()
            kotlin.jvm.internal.l.f(r8, r0)
        Le5:
            r3 = r8
            java.lang.String r8 = r9.getPositionUUID()
            if (r8 != 0) goto Lf7
            java.util.UUID r8 = java.util.UUID.randomUUID()
            java.lang.String r8 = r8.toString()
            kotlin.jvm.internal.l.f(r8, r0)
        Lf7:
            r4 = r8
            java.lang.Long r6 = r7.getPersistentId()
            r2.<init>(r3, r4, r5, r6, r7)
            r0 = r2
        L100:
            return r0
        L101:
            com.apple.android.music.collection2.viewmodel.AlbumViewModel r1 = (com.apple.android.music.collection2.viewmodel.AlbumViewModel) r1
            com.apple.android.music.mediaapi.repository.MediaApiResponse r9 = (com.apple.android.music.mediaapi.repository.MediaApiResponse) r9
            com.apple.android.music.mediaapi.models.Album r8 = com.apple.android.music.collection2.viewmodel.AlbumViewModel.r(r1, r9)
            return r8
    }
}
