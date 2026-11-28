package p163hc;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes3.dex */
public final class c extends com.apple.android.music.common.r {

    /* JADX INFO: renamed from: T, reason: collision with root package name */
    public java.util.BitSet f59192T;

    @Override // com.apple.android.music.common.r, p239l7.b
    public final boolean m(int r1) {
            r0 = this;
            java.util.BitSet r0 = r0.f59192T
            boolean r0 = r0.get(r1)
            return r0
    }

    @Override // com.apple.android.music.common.r, com.apple.android.music.common.R0
    public final void z(int r5, android.view.View r6, com.apple.android.music.model.CollectionItemView r7) {
            r4 = this;
            int r5 = r6.getId()
            r0 = 2131363390(0x7f0a063e, float:1.8346587E38)
            r1 = 0
            if (r5 != r0) goto L38
            int r5 = r7.getContentType()
            r0 = 2
            if (r5 != r0) goto L38
            com.apple.android.music.model.MusicVideo r7 = (com.apple.android.music.model.MusicVideo) r7
            com.apple.android.music.model.ArtistCollectionItem r5 = new com.apple.android.music.model.ArtistCollectionItem
            r5.<init>()
            java.lang.String r0 = r7.getArtistId()
            r5.setId(r0)
            long r2 = r7.getArtistPersistentId()
            r5.setPersistentId(r2)
            java.lang.String r0 = r7.getArtistUrl()
            r5.setUrl(r0)
            java.lang.String r7 = r7.getArtistName()
            r5.setTitle(r7)
            r4.z(r1, r6, r5)
            return
        L38:
            r5 = 0
            r4.a0(r7, r6, r1, r5)
            return
    }
}
