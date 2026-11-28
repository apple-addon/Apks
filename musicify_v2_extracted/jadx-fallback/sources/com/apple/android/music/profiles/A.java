package com.apple.android.music.profiles;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
public final /* synthetic */ class A implements p308oi.p {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f47504a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ java.lang.Object f47505b;

    public /* synthetic */ A(int r1, int r2, java.lang.Object r3) {
            r0 = this;
            r0.f47504a = r2
            r0.f47505b = r3
            r0.<init>()
            return
    }

    public /* synthetic */ A(com.apple.android.music.profiles.CuratorLabelFragment r2) {
            r1 = this;
            r0 = 0
            r1.f47504a = r0
            r1.<init>()
            r1.f47505b = r2
            return
    }

    @Override // p308oi.p
    public final java.lang.Object invoke(java.lang.Object r19, java.lang.Object r20) {
            r18 = this;
            r0 = r18
            r1 = 1
            java.lang.Object r2 = r0.f47505b
            int r0 = r0.f47504a
            switch(r0) {
                case 0: goto L39;
                case 1: goto L21;
                default: goto La;
            }
        La:
            r0 = r19
            z0.n r0 = (p506z0.InterfaceC6988n) r0
            r3 = r20
            java.lang.Integer r3 = (java.lang.Integer) r3
            r3.getClass()
            int r1 = com.apple.android.music.library3.librarypin.o.m(r1)
            java.lang.String r2 = (java.lang.String) r2
            p322pc.d0.a(r2, r0, r1)
            kotlin.Unit r0 = kotlin.Unit.f62964a
            return r0
        L21:
            r0 = r19
            z0.n r0 = (p506z0.InterfaceC6988n) r0
            r1 = r20
            java.lang.Integer r1 = (java.lang.Integer) r1
            r1.getClass()
            r1 = 7
            int r1 = com.apple.android.music.library3.librarypin.o.m(r1)
            oi.a r2 = (p308oi.a) r2
            p221k8.C5205l1.a(r2, r0, r1)
            kotlin.Unit r0 = kotlin.Unit.f62964a
            return r0
        L39:
            r0 = r19
            com.apple.android.music.mediaapi.models.MediaEntity r0 = (com.apple.android.music.mediaapi.models.MediaEntity) r0
            r3 = r20
            com.apple.android.music.profiles.o0 r3 = (com.apple.android.music.profiles.o0) r3
            java.lang.String r4 = "entity"
            kotlin.jvm.internal.l.g(r0, r4)
            java.lang.String r4 = "shelf"
            kotlin.jvm.internal.l.g(r3, r4)
            int r4 = com.apple.android.music.profiles.CuratorLabelFragment.f47557c
            com.apple.android.music.profiles.CuratorLabelFragment r2 = (com.apple.android.music.profiles.CuratorLabelFragment) r2
            java.lang.String r4 = r3.f47815f
            r5 = 0
            java.lang.String r6 = r3.f47810a
            if (r4 != 0) goto L94
            java.util.Map r4 = r0.getViews()
            if (r4 == 0) goto L64
            java.lang.Object r4 = r4.get(r6)
            com.apple.android.music.mediaapi.models.internals.Relationship r4 = (com.apple.android.music.mediaapi.models.internals.Relationship) r4
            if (r4 != 0) goto L73
        L64:
            java.util.Map r0 = r0.getRelationships()
            if (r0 == 0) goto L72
            java.lang.Object r0 = r0.get(r6)
            r4 = r0
            com.apple.android.music.mediaapi.models.internals.Relationship r4 = (com.apple.android.music.mediaapi.models.internals.Relationship) r4
            goto L73
        L72:
            r4 = r5
        L73:
            if (r4 == 0) goto L82
            com.apple.android.music.mediaapi.models.MediaEntity[] r0 = r4.getEntities()
            if (r0 == 0) goto L82
            java.lang.Object r0 = p042bi.n.S(r0)
            com.apple.android.music.mediaapi.models.MediaEntity r0 = (com.apple.android.music.mediaapi.models.MediaEntity) r0
            goto L83
        L82:
            r0 = r5
        L83:
            if (r4 == 0) goto L8b
            java.lang.String r4 = r4.getHref()
            if (r4 != 0) goto L94
        L8b:
            if (r0 == 0) goto L93
            java.lang.String r0 = r0.getUrl()
            r4 = r0
            goto L94
        L93:
            r4 = r5
        L94:
            r11 = r4
            java.lang.String r0 = r3.f47816g
            if (r0 == 0) goto L9a
            goto L9b
        L9a:
            r1 = 0
        L9b:
            java.lang.String r0 = "playlists"
            boolean r0 = kotlin.jvm.internal.l.c(r6, r0)
            if (r0 == 0) goto Lab
            r0 = 2132019212(0x7f14080c, float:1.9676753E38)
            java.lang.String r0 = r2.getString(r0)
            goto Lad
        Lab:
            java.lang.String r0 = r3.f47811b
        Lad:
            java.util.List<com.apple.android.music.mediaapi.models.MediaEntity> r4 = r3.f47812c
            java.lang.Object r7 = p042bi.v.d0(r4)
            com.apple.android.music.mediaapi.models.MediaEntity r7 = (com.apple.android.music.mediaapi.models.MediaEntity) r7
            if (r7 == 0) goto Lc0
            int r7 = r7.getContentType()
            java.lang.Integer r7 = java.lang.Integer.valueOf(r7)
            goto Lc1
        Lc0:
            r7 = r5
        Lc1:
            if (r11 == 0) goto L147
            java.lang.String r8 = "intent_key_path"
            android.os.Bundle r14 = F9.g.d(r8, r11)
            java.lang.String r8 = "top-songs"
            boolean r6 = kotlin.jvm.internal.l.c(r6, r8)
            java.lang.String r8 = "intent_key_is_from_top_songs"
            r14.putBoolean(r8, r6)
            java.lang.String r6 = "url"
            r14.putString(r6, r11)
            java.lang.String r6 = "titleOfPage"
            r14.putString(r6, r0)
            java.lang.String r0 = "KEY_INCLUDE_RELATIONSHIPS"
            boolean r6 = r3.f47819j
            r14.putBoolean(r0, r6)
            if (r7 == 0) goto Lf0
            java.lang.String r0 = "intent_key_content_type"
            int r6 = r7.intValue()
            r14.putInt(r0, r6)
        Lf0:
            java.lang.String r0 = r3.f47817h
            if (r0 == 0) goto Lf9
            java.lang.String r6 = "KEY_RECOMMENDATION_ID"
            r14.putString(r6, r0)
        Lf9:
            java.lang.Integer r0 = r3.f47818i
            if (r0 == 0) goto L106
            int r0 = r0.intValue()
            java.lang.String r3 = "KEY_PAGINATION_OFFSET"
            r14.putInt(r3, r0)
        L106:
            if (r1 == 0) goto L10d
            r0 = 2131361923(0x7f0a0083, float:1.8343612E38)
        L10b:
            r13 = r0
            goto L111
        L10d:
            r0 = 2131361892(0x7f0a0064, float:1.834355E38)
            goto L10b
        L111:
            O4.w r12 = E1.M.g(r2)
            r15 = 0
            r16 = 0
            r17 = 12
            M9.p.p(r12, r13, r14, r15, r16, r17)
            java.lang.Object r0 = p042bi.v.d0(r4)
            com.apple.android.music.mediaapi.models.MediaEntity r0 = (com.apple.android.music.mediaapi.models.MediaEntity) r0
            android.content.Context r7 = r2.requireContext()
            com.apple.android.music.figarometrics.events.ClickEvent$ClickTargetType r8 = com.apple.android.music.figarometrics.events.ClickEvent.ClickTargetType.button
            com.apple.android.music.figarometrics.events.ClickEvent$ClickActionType r9 = com.apple.android.music.figarometrics.events.ClickEvent.ClickActionType.NAVIGATE
            com.apple.android.music.common.t0 r12 = r2.getViewController()
            if (r0 == 0) goto L135
            java.lang.String r5 = r0.getId()
        L135:
            r13 = r5
            java.lang.String r16 = "seeAll"
            r17 = 0
            java.lang.String r15 = "button"
            r14 = 0
            java.util.List r12 = r12.y0(r13, r14, r15, r16, r17)
            r13 = 0
            java.lang.String r10 = "seeAll"
            com.apple.android.music.metrics.b.t(r7, r8, r9, r10, r11, r12, r13)
        L147:
            kotlin.Unit r0 = kotlin.Unit.f62964a
            return r0
    }
}
