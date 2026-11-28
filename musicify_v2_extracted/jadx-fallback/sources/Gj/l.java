package Gj;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public final /* synthetic */ class l implements p308oi.l {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f5561a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ java.lang.Object f5562b;

    public /* synthetic */ l(java.lang.Object r1, int r2) {
            r0 = this;
            r0.f5561a = r2
            r0.f5562b = r1
            r0.<init>()
            return
    }

    @Override // p308oi.l
    public final java.lang.Object invoke(java.lang.Object r11) {
            r10 = this;
            r0 = 0
            java.lang.Object r1 = r10.f5562b
            int r10 = r10.f5561a
            switch(r10) {
                case 0: goto L137;
                case 1: goto L11e;
                case 2: goto Lf8;
                case 3: goto Ld9;
                case 4: goto Lb6;
                case 5: goto Lad;
                case 6: goto L9f;
                case 7: goto L96;
                case 8: goto L89;
                default: goto L8;
            }
        L8:
            com.apple.android.music.mediaapi.models.MediaEntity r11 = (com.apple.android.music.mediaapi.models.MediaEntity) r11
            int r10 = com.apple.android.music.profiles2.ArtistFragment.f47871f
            java.lang.String r10 = "it"
            kotlin.jvm.internal.l.g(r11, r10)
            com.apple.android.music.profiles2.ArtistFragment r1 = (com.apple.android.music.profiles2.ArtistFragment) r1
            boolean r10 = r1.isFragmentFinishing()
            if (r10 == 0) goto L1a
            goto L86
        L1a:
            android.content.Context r2 = r1.getContext()
            if (r2 != 0) goto L21
            goto L86
        L21:
            com.apple.android.music.profiles2.ArtistViewModel r10 = r1.y1()
            Qj.x0 r10 = r10.getDefaultPlayableContentFlow()
            java.lang.Object r10 = r10.getValue()
            com.apple.android.music.mediaapi.models.MediaEntity r10 = (com.apple.android.music.mediaapi.models.MediaEntity) r10
            if (r10 != 0) goto L32
            goto L86
        L32:
            Qb.a r11 = Qb.a.f15781a
            r11.getClass()
            boolean r11 = Qb.a.h()
            if (r11 != 0) goto L41
            r1.showContextualUpsell(r10)
            goto L86
        L41:
            java.lang.String r5 = r1.getMetricPageId()
            com.apple.android.music.metrics.b r11 = com.apple.android.music.metrics.b.INSTANCE
            java.util.HashMap r8 = new java.util.HashMap
            r8.<init>()
            int r11 = r10.getContentType()
            N8.c$c r3 = N8.c.Companion
            r3.getClass()
            java.lang.String r11 = N8.c.C0128c.a(r11)
            java.lang.String r3 = "kind"
            r8.put(r3, r11)
            com.apple.android.music.figarometrics.events.ClickEvent$ClickTargetType r3 = com.apple.android.music.figarometrics.events.ClickEvent.ClickTargetType.button
            com.apple.android.music.figarometrics.events.ClickEvent$ClickActionType r4 = com.apple.android.music.figarometrics.events.ClickEvent.ClickActionType.PLAY
            r6 = 0
            r7 = 0
            com.apple.android.music.metrics.b.t(r2, r3, r4, r5, r6, r7, r8)
            N8.f$a r11 = new N8.f$a
            r11.<init>()
            r11.f13262a = r0
            r11.f13263b = r0
            com.apple.android.music.profiles2.ArtistViewModel r0 = r1.y1()
            java.lang.String r0 = r0.getRecommendationId()
            r11.f13264c = r0
            com.apple.android.music.player.L0 r0 = com.apple.android.music.player.L0.f45981a
            N8.f r11 = r11.a()
            r0.getClass()
            com.apple.android.music.player.L0.B(r10, r2, r11)
        L86:
            kotlin.Unit r10 = kotlin.Unit.f62964a
            return r10
        L89:
            java.lang.Integer r11 = (java.lang.Integer) r11
            int r10 = r11.intValue()
            java.util.ArrayList r1 = (java.util.ArrayList) r1
            java.lang.Object r10 = r1.get(r10)
            return r10
        L96:
            com.apple.android.music.playback.queue.LocalPlaybackQueueManager r1 = (com.apple.android.music.playback.queue.LocalPlaybackQueueManager) r1
            java.lang.Boolean r11 = (java.lang.Boolean) r11
            kotlin.Unit r10 = com.apple.android.music.playback.queue.LocalPlaybackQueueManager.a(r1, r11)
            return r10
        L9f:
            java.lang.Integer r11 = (java.lang.Integer) r11
            int r10 = r11.intValue()
            com.apple.android.music.library.fragments.LibraryDetailsPageFragment r1 = (com.apple.android.music.library.fragments.LibraryDetailsPageFragment) r1
            r1.z1(r10)
            kotlin.Unit r10 = kotlin.Unit.f62964a
            return r10
        Lad:
            java.lang.String r1 = (java.lang.String) r1
            o5.a r11 = (p295o5.a) r11
            java.lang.String r10 = com.apple.android.music.data.emoji.db.dao.EmojiRecentlyUsedDao_Impl.d(r1, r11)
            return r10
        Lb6:
            com.apple.android.music.mediaapi.models.MediaEntity r11 = (com.apple.android.music.mediaapi.models.MediaEntity) r11
            com.apple.android.music.common.ReactionsFragment r1 = (com.apple.android.music.common.ReactionsFragment) r1
            q8.i5 r10 = r1.f40628a
            r0 = 0
            if (r10 == 0) goto Ld3
            if (r11 == 0) goto Lcb
            com.apple.android.music.mediaapi.models.internals.Attributes r11 = r11.getAttributes()
            if (r11 == 0) goto Lcb
            java.lang.String r0 = r11.getReaction()
        Lcb:
            com.apple.android.music.player.viewmodel.EmojiBar r10 = r10.f72584X
            r10.setSelectedEmoji(r0)
            kotlin.Unit r10 = kotlin.Unit.f62964a
            return r10
        Ld3:
            java.lang.String r10 = "binding"
            kotlin.jvm.internal.l.m(r10)
            throw r0
        Ld9:
            y7.H r11 = (p493y7.H) r11
            int r10 = com.apple.android.music.collection2.fragment.AlbumPageFragment.f39671k
            java.lang.String r10 = "event"
            kotlin.jvm.internal.l.g(r11, r10)
            com.apple.android.music.collection2.fragment.AlbumPageFragment r1 = (com.apple.android.music.collection2.fragment.AlbumPageFragment) r1
            android.view.View r10 = r1.getView()
            com.apple.android.music.collection2.viewmodel.AlbumViewModel r0 = r1.y1()
            com.apple.android.music.mediaapi.models.MediaEntity r0 = r0.getData()
            com.apple.android.music.mediaapi.models.Album r0 = (com.apple.android.music.mediaapi.models.Album) r0
            r1.A1(r11, r10, r0)
            kotlin.Unit r10 = kotlin.Unit.f62964a
            return r10
        Lf8:
            java.lang.Boolean r11 = (java.lang.Boolean) r11
            boolean r10 = r11.booleanValue()
            java.util.HashMap<java.lang.String, java.lang.String> r11 = com.apple.android.music.collection.mediaapi.fragment.PlaylistEditFragment.f38861e
            r2 = r1
            com.apple.android.music.collection.mediaapi.fragment.PlaylistEditFragment r2 = (com.apple.android.music.collection.mediaapi.fragment.PlaylistEditFragment) r2
            com.apple.android.music.collection.mediaapi.viewmodel.PlaylistEditViewModel r11 = r2.A1()
            r11.onEditTextFocusChanged(r10)
            if (r10 == 0) goto L11b
            com.apple.android.music.figarometrics.events.ClickEvent$ClickActionType r4 = com.apple.android.music.figarometrics.events.ClickEvent.ClickActionType.SELECT
            com.apple.android.music.figarometrics.events.ClickEvent$ClickTargetType r3 = com.apple.android.music.figarometrics.events.ClickEvent.ClickTargetType.textBox
            r7 = 0
            r8 = 0
            java.lang.String r5 = "searchSheet"
            java.lang.String r6 = "textEntry"
            r9 = 488(0x1e8, float:6.84E-43)
            com.apple.android.music.collection.mediaapi.fragment.PlaylistEditFragment.C1(r2, r3, r4, r5, r6, r7, r8, r9)
        L11b:
            kotlin.Unit r10 = kotlin.Unit.f62964a
            return r10
        L11e:
            i1.x r11 = (p173i1.x) r11
            long r2 = Oc.c.m(r11, r0)
            r10 = 32
            long r2 = r2 >> r10
            int r10 = (int) r2
            float r10 = java.lang.Float.intBitsToFloat(r10)
            O.p r1 = (O.C1768p) r1
            r1.b(r10)
            r11.a()
            kotlin.Unit r10 = kotlin.Unit.f62964a
            return r10
        L137:
            java.lang.Integer r11 = (java.lang.Integer) r11
            int r10 = r11.intValue()
            Gj.k$b r1 = (Gj.k.b) r1
            Gj.h r10 = r1.e(r10)
            return r10
    }
}
