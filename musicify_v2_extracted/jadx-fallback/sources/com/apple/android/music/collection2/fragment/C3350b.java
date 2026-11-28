package com.apple.android.music.collection2.fragment;

/* JADX INFO: renamed from: com.apple.android.music.collection2.fragment.b, reason: case insensitive filesystem */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
public final /* synthetic */ class C3350b implements p308oi.a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f39745a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ java.lang.Object f39746b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ java.lang.Object f39747c;

    public /* synthetic */ C3350b(java.lang.Object r1, int r2, java.lang.Object r3) {
            r0 = this;
            r0.f39745a = r2
            r0.f39746b = r1
            r0.f39747c = r3
            r0.<init>()
            return
    }

    @Override // p308oi.a
    public final java.lang.Object invoke() {
            r14 = this;
            r0 = 1
            java.lang.Object r1 = r14.f39747c
            java.lang.Object r2 = r14.f39746b
            int r14 = r14.f39745a
            switch(r14) {
                case 0: goto L4c;
                case 1: goto L2b;
                case 2: goto L1d;
                default: goto La;
            }
        La:
            kotlin.jvm.internal.B r2 = (kotlin.jvm.internal.B) r2
            boolean r14 = r2.f62965a
            r14 = r14 ^ r0
            r2.f62965a = r14
            java.lang.Boolean r14 = java.lang.Boolean.valueOf(r14)
            oi.l r1 = (p308oi.l) r1
            r1.invoke(r14)
            kotlin.Unit r14 = kotlin.Unit.f62964a
            return r14
        L1d:
            ib.b$c r1 = (ib.b.c) r1
            java.lang.String r14 = r1.f59756c
            com.apple.android.music.connect.activity.b r2 = (com.apple.android.music.connect.activity.b) r2
            java.lang.String r0 = r1.f59754a
            r2.invoke(r14, r0)
            kotlin.Unit r14 = kotlin.Unit.f62964a
            return r14
        L2b:
            fk.y r2 = (fk.C4981y) r2
            fk.x r14 = r2.f58376b
            if (r14 != 0) goto L4b
            fk.x r14 = new fk.x
            T extends java.lang.Enum<T>[] r2 = r2.f58375a
            int r3 = r2.length
            java.lang.String r1 = (java.lang.String) r1
            r14.<init>(r1, r3)
            int r1 = r2.length
            r3 = 0
            r4 = r3
        L3e:
            if (r4 >= r1) goto L4b
            r5 = r2[r4]
            java.lang.String r5 = r5.name()
            r14.j(r5, r3)
            int r4 = r4 + r0
            goto L3e
        L4b:
            return r14
        L4c:
            int r14 = com.apple.android.music.collection2.fragment.AlbumPageFragment.f39671k
            z0.t0 r1 = (p506z0.InterfaceC7000t0) r1
            java.lang.Object r14 = r1.getValue()
            r3 = r14
            N8.q r3 = (N8.q) r3
            com.apple.android.music.collection2.fragment.AlbumPageFragment r2 = (com.apple.android.music.collection2.fragment.AlbumPageFragment) r2
            com.apple.android.music.collection2.viewmodel.AlbumViewModel r14 = r2.y1()
            com.apple.android.music.mediaapi.models.MediaEntity r14 = r14.getData()
            com.apple.android.music.mediaapi.models.Album r14 = (com.apple.android.music.mediaapi.models.Album) r14
            if (r14 != 0) goto L67
            goto Led
        L67:
            com.apple.android.music.collection2.viewmodel.AlbumViewModel r1 = r2.y1()
            Qj.x0 r1 = r1.isAddMusicMode()
            java.lang.Object r1 = r1.getValue()
            java.lang.Boolean r1 = (java.lang.Boolean) r1
            boolean r1 = r1.booleanValue()
            if (r1 == 0) goto L83
            com.apple.android.music.collection2.viewmodel.AlbumViewModel r14 = r2.y1()
            r14.playInAddMusicMode()
            goto Led
        L83:
            android.content.Context r1 = r2.getContext()
            if (r1 != 0) goto L8a
            goto Led
        L8a:
            com.apple.android.music.collection2.viewmodel.AlbumViewModel r4 = r2.y1()
            F9.a r4 = r4.buildPlayFilter()
            com.apple.android.music.collection2.viewmodel.AlbumViewModel r5 = r2.y1()
            java.lang.String r5 = r5.getRecommendationId()
            E7.i r6 = r2.f39674c
            r6.getClass()
            java.lang.String r6 = "filter"
            kotlin.jvm.internal.l.g(r4, r6)
            r14.getTitle()
            r6 = 0
            if (r5 == 0) goto Lb8
            int r7 = r5.length()
            if (r7 != 0) goto Lb1
            goto Lb8
        Lb1:
            java.lang.String r7 = "KEY_RECOMMENDATION_ID"
            android.os.Bundle r5 = F9.g.d(r7, r5)
            goto Lb9
        Lb8:
            r5 = r6
        Lb9:
            com.apple.android.music.model.CollectionItemView r14 = r14.toCollectionItemView(r5)
            com.apple.android.music.player.L0.N(r14, r4, r1, r0, r6)
            com.apple.android.music.figarometrics.events.ClickEvent$ClickTargetType r4 = com.apple.android.music.figarometrics.events.ClickEvent.ClickTargetType.albumDetail
            com.apple.android.music.figarometrics.events.ClickEvent$ClickActionType r5 = com.apple.android.music.figarometrics.events.ClickEvent.ClickActionType.PLAY
            java.lang.String r6 = r2.getMetricPageId()
            kotlin.Pair r14 = new kotlin.Pair
            java.lang.String r0 = "kind"
            java.lang.String r1 = "album"
            r14.<init>(r0, r1)
            kotlin.Pair r0 = new kotlin.Pair
            java.lang.String r1 = "playType"
            java.lang.String r2 = "all"
            r0.<init>(r1, r2)
            kotlin.Pair[] r14 = new kotlin.Pair[]{r14, r0}
            java.util.Map r9 = p042bi.H.s(r14)
            r10 = 0
            r13 = 688(0x2b0, float:9.64E-43)
            r7 = 0
            r8 = 0
            java.lang.String r11 = "button"
            r12 = 0
            com.apple.android.music.metrics.c.h(r3, r4, r5, r6, r7, r8, r9, r10, r11, r12, r13)
        Led:
            kotlin.Unit r14 = kotlin.Unit.f62964a
            return r14
    }
}
