package p141g9;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
public final class a extends com.apple.android.music.model.CommonHeaderCollectionItem {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final int f58674a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final int f58675b;

    public a(java.lang.String r1, int r2, int r3) {
            r0 = this;
            r0.<init>(r1)
            java.lang.String r1 = "play_shuffle_buttons_header_id"
            r0.f45523id = r1
            r0.f58674a = r2
            r0.f58675b = r3
            return
    }

    @Override // com.apple.android.music.model.BaseContentItem, com.apple.android.music.model.BaseCollectionItemView, com.apple.android.music.model.CollectionItemView, com.apple.android.music.model.ContentTypeAware
    public final int getContentType() {
            r0 = this;
            r0 = 0
            return r0
    }

    @Override // com.apple.android.music.model.CommonHeaderCollectionItem, com.apple.android.music.model.BaseCollectionItemView, com.apple.android.music.model.CollectionItemView
    public final java.lang.String getSubTitle() {
            r3 = this;
            r0 = 1
            int r1 = r3.f58674a
            if (r1 == r0) goto L1f
            r0 = 2
            if (r1 == r0) goto L1b
            r0 = 3
            if (r1 == r0) goto L17
            r0 = 5
            if (r1 == r0) goto L17
            r0 = 7
            if (r1 == r0) goto L17
            r0 = 8
            if (r1 == r0) goto L17
            r0 = 0
            goto L22
        L17:
            r0 = 2131886084(0x7f120004, float:1.9406737E38)
            goto L22
        L1b:
            r0 = 2131886109(0x7f12001d, float:1.9406788E38)
            goto L22
        L1f:
            r0 = 2131886128(0x7f120030, float:1.9406826E38)
        L22:
            if (r0 != 0) goto L26
            r3 = 0
            return r3
        L26:
            com.apple.android.music.AppleMusicApplication r1 = com.apple.android.music.AppleMusicApplication.f37873Q
            android.content.Context r1 = com.apple.android.music.AppleMusicApplication.a.a()
            android.content.res.Resources r1 = r1.getResources()
            int r3 = r3.f58675b
            java.lang.Integer r2 = java.lang.Integer.valueOf(r3)
            java.lang.Object[] r2 = new java.lang.Object[]{r2}
            java.lang.String r3 = r1.getQuantityString(r0, r3, r2)
            return r3
    }
}
