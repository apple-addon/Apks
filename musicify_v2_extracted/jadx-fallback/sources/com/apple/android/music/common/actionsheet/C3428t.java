package com.apple.android.music.common.actionsheet;

/* JADX INFO: renamed from: com.apple.android.music.common.actionsheet.t, reason: case insensitive filesystem */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
public class C3428t extends Z6.c {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final android.content.Context f41114a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final com.apple.android.music.model.CollectionItemView f41115b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final java.util.List<com.apple.android.music.common.actionsheet.C> f41116c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final java.util.List<com.apple.android.music.common.actionsheet.C> f41117d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public com.apple.android.music.common.actionsheet.A[] f41118e;

    public C3428t(android.content.Context r1, com.apple.android.music.model.CollectionItemView r2, java.util.List<com.apple.android.music.common.actionsheet.C> r3, java.util.List<com.apple.android.music.common.actionsheet.C> r4) {
            r0 = this;
            r0.<init>()
            r0.f41114a = r1
            r0.f41115b = r2
            r0.f41116c = r3
            r0.f41117d = r4
            return
    }

    public final com.apple.android.music.model.CommonHeaderCollectionItem a(android.content.Context r9, com.apple.android.music.common.actionsheet.C r10, com.apple.android.music.model.CollectionItemView r11) {
            r8 = this;
            boolean r0 = r10 instanceof com.apple.android.music.common.actionsheet.A
            r1 = 0
            r2 = 1
            if (r0 == 0) goto Lf4
            com.apple.android.music.common.actionsheet.A r10 = (com.apple.android.music.common.actionsheet.A) r10
            int r0 = r10.titleResourceId
            android.content.Context r3 = r8.f41114a
            java.lang.String r0 = r3.getString(r0)
            com.apple.android.music.common.actionsheet.A r4 = com.apple.android.music.common.actionsheet.A.SLEEP_TIMER
            if (r10 != r4) goto L60
            com.apple.android.music.AppleMusicApplication r4 = com.apple.android.music.AppleMusicApplication.f37873Q
            com.apple.android.music.playback.SleepTimer r4 = com.apple.android.music.playback.SleepTimer.getInstance(r4)
            boolean r4 = r4.isSleepTimerSet()
            if (r4 == 0) goto L60
            com.apple.android.music.playback.SleepTimer$Companion r4 = com.apple.android.music.playback.SleepTimer.Companion
            androidx.lifecycle.MutableLiveData r5 = r4.getOnTickLiveData()
            java.lang.Object r5 = r5.getValue()
            java.lang.Long r5 = (java.lang.Long) r5
            if (r5 == 0) goto L3b
            long r4 = r5.longValue()
            r6 = 1000(0x3e8, double:4.94E-321)
            long r4 = r4 / r6
            int r0 = (int) r4
            java.lang.String r0 = Bj.a.e(r3, r0)
            goto L60
        L3b:
            androidx.lifecycle.MutableLiveData r4 = r4.getOnPlayerQueueLiveData()
            java.lang.Object r4 = r4.getValue()
            kotlin.Pair r4 = (kotlin.Pair) r4
            if (r4 == 0) goto L60
            java.lang.Object r0 = r4.getSecond()
            java.lang.Integer r0 = (java.lang.Integer) r0
            int r4 = r0.intValue()
            android.content.res.Resources r3 = r3.getResources()
            java.lang.Object[] r0 = new java.lang.Object[]{r0}
            r5 = 2131886125(0x7f12002d, float:1.940682E38)
            java.lang.String r0 = r3.getQuantityString(r5, r4, r0)
        L60:
            com.apple.android.music.model.CommonHeaderCollectionItem r3 = new com.apple.android.music.model.CommonHeaderCollectionItem
            int r4 = r10.iconResourceId
            android.graphics.drawable.Drawable r9 = r9.getDrawable(r4)
            r3.<init>(r0, r9)
            boolean r9 = r11 instanceof com.apple.android.music.model.PlaybackItem
            if (r9 == 0) goto L86
            r9 = r11
            com.apple.android.music.model.PlaybackItem r9 = (com.apple.android.music.model.PlaybackItem) r9
            int r9 = r9.getRadioLikeState()
            if (r9 != r2) goto L7e
            com.apple.android.music.common.actionsheet.A r0 = com.apple.android.music.common.actionsheet.A.PLAY_MORE_LIKE_THIS
            if (r10 != r0) goto L7e
        L7c:
            r9 = r2
            goto L87
        L7e:
            r0 = 2
            if (r9 != r0) goto L86
            com.apple.android.music.common.actionsheet.A r9 = com.apple.android.music.common.actionsheet.A.PLAY_LESS_LIKE_THIS
            if (r10 != r9) goto L86
            goto L7c
        L86:
            r9 = r1
        L87:
            r3.setShowCheckmark(r9)
            com.apple.android.music.common.actionsheet.A r9 = com.apple.android.music.common.actionsheet.A.GET_TICKETS_CONCERT_TITLE
            if (r10 != r9) goto L94
            r3.setSubmenuExpanded(r2)
            r3.setShowChevronIcon(r2)
        L94:
            com.apple.android.music.common.actionsheet.A r9 = com.apple.android.music.common.actionsheet.A.GET_TICKETS_CONCERT
            if (r10 == r9) goto L99
            goto Lbd
        L99:
            boolean r9 = r11 instanceof com.apple.android.music.model.Concert
            if (r9 == 0) goto Lbd
            r9 = r11
            com.apple.android.music.model.Concert r9 = (com.apple.android.music.model.Concert) r9
            com.apple.android.music.model.Ticket[] r9 = r9.getTickets()
            if (r9 == 0) goto Lbd
            int r0 = r9.length
            if (r0 != 0) goto Laa
            goto Lbd
        Laa:
            int r0 = r9.length
            if (r0 != r2) goto Lba
            r3.setShowArrowUpForward(r2)
            r9 = r9[r1]
            java.lang.String r9 = r9.getVendor()
            r3.setSubmenuItemSubTitle(r9)
            goto Lbd
        Lba:
            r3.setShowChevronIcon(r2)
        Lbd:
            com.apple.android.music.common.actionsheet.A r9 = com.apple.android.music.common.actionsheet.A.GO_TO_ARTIST_CONCERT
            if (r10 == r9) goto Lc2
            goto Ld0
        Lc2:
            boolean r9 = r11 instanceof com.apple.android.music.model.Concert
            if (r9 == 0) goto Ld0
            r9 = r11
            com.apple.android.music.model.Concert r9 = (com.apple.android.music.model.Concert) r9
            java.lang.String r9 = r9.getArtistName()
            r3.setSubmenuItemSubTitle(r9)
        Ld0:
            com.apple.android.music.common.actionsheet.A[] r9 = r8.f41118e
            if (r9 != 0) goto Ld5
            goto Lf3
        Ld5:
            java.lang.String r9 = r11.getUrl()
            if (r9 != 0) goto Lf3
            java.lang.String r9 = r11.getShortUrl()
            if (r9 == 0) goto Le2
            goto Lf3
        Le2:
            com.apple.android.music.common.actionsheet.A[] r8 = r8.f41118e
            int r9 = r8.length
            r11 = r1
        Le6:
            if (r11 >= r9) goto Lf3
            r0 = r8[r11]
            if (r0 != r10) goto Lf0
            r3.setEnabled(r1)
            return r3
        Lf0:
            int r11 = r11 + 1
            goto Le6
        Lf3:
            return r3
        Lf4:
            boolean r8 = r10 instanceof com.apple.android.music.common.actionsheet.D
            r9 = 0
            if (r8 == 0) goto L127
            com.apple.android.music.common.actionsheet.D r10 = (com.apple.android.music.common.actionsheet.D) r10
            com.apple.android.music.model.CommonHeaderCollectionItem r8 = new com.apple.android.music.model.CommonHeaderCollectionItem
            com.apple.android.music.model.CollectionItemView r11 = r10.f40772a
            boolean r0 = r11 instanceof com.apple.android.music.model.Concert
            if (r0 == 0) goto L114
            com.apple.android.music.model.Concert r11 = (com.apple.android.music.model.Concert) r11
            com.apple.android.music.model.Ticket[] r11 = r11.getTickets()
            if (r11 == 0) goto L114
            int r10 = r10.f40773b
            java.lang.Object r10 = p042bi.n.W(r10, r11)
            com.apple.android.music.model.Ticket r10 = (com.apple.android.music.model.Ticket) r10
            goto L115
        L114:
            r10 = r9
        L115:
            if (r10 == 0) goto L11c
            java.lang.String r10 = r10.getVendor()
            goto L11d
        L11c:
            r10 = r9
        L11d:
            r8.<init>(r10, r9)
            r8.setShowCheckmark(r1)
            r8.setShowArrowUpForward(r2)
            return r8
        L127:
            return r9
    }

    @Override // Z6.c, Z6.f
    public com.apple.android.music.model.CollectionItemView getItemAtIndex(int r6) {
            r5 = this;
            com.apple.android.music.model.CollectionItemView r0 = r5.f41115b
            int r1 = r0.getContentType()
            r2 = 55
            r3 = 1
            if (r1 == r2) goto L19
            r2 = 56
            if (r1 == r2) goto L19
            r2 = 57
            if (r1 == r2) goto L19
            r2 = 58
            if (r1 == r2) goto L19
            r1 = r3
            goto L1a
        L19:
            r1 = 0
        L1a:
            java.util.List<com.apple.android.music.common.actionsheet.C> r2 = r5.f41116c
            android.content.Context r4 = r5.f41114a
            if (r1 == 0) goto L2f
            if (r6 != 0) goto L23
            return r0
        L23:
            int r6 = r6 - r3
            java.lang.Object r6 = r2.get(r6)
            com.apple.android.music.common.actionsheet.C r6 = (com.apple.android.music.common.actionsheet.C) r6
            com.apple.android.music.model.CommonHeaderCollectionItem r5 = r5.a(r4, r6, r0)
            return r5
        L2f:
            java.lang.Object r6 = r2.get(r6)
            com.apple.android.music.common.actionsheet.C r6 = (com.apple.android.music.common.actionsheet.C) r6
            com.apple.android.music.model.CommonHeaderCollectionItem r5 = r5.a(r4, r6, r0)
            return r5
    }

    @Override // Z6.c, Z6.f
    public int getItemCount() {
            r3 = this;
            com.apple.android.music.model.CollectionItemView r0 = r3.f41115b
            int r0 = r0.getContentType()
            r1 = 55
            r2 = 1
            if (r0 == r1) goto L19
            r1 = 56
            if (r0 == r1) goto L19
            r1 = 57
            if (r0 == r1) goto L19
            r1 = 58
            if (r0 == r1) goto L19
            r0 = r2
            goto L1a
        L19:
            r0 = 0
        L1a:
            java.util.List<com.apple.android.music.common.actionsheet.C> r3 = r3.f41116c
            if (r0 != 0) goto L23
            int r3 = r3.size()
            return r3
        L23:
            int r3 = r3.size()
            int r3 = r3 + r2
            return r3
    }
}
