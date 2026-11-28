package p163hc;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes3.dex */
public final class a implements Dh.e<com.apple.android.music.model.VideoPageResponse> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ java.util.ArrayList f59188a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ com.apple.android.music.video.VideoDetailFragment f59189b;

    public a(com.apple.android.music.video.VideoDetailFragment r1, java.util.ArrayList r2) {
            r0 = this;
            r0.<init>()
            r0.f59189b = r1
            r0.f59188a = r2
            return
    }

    @Override // Dh.e
    public final void accept(com.apple.android.music.model.VideoPageResponse r7) throws java.lang.Throwable {
            r6 = this;
            com.apple.android.music.model.VideoPageResponse r7 = (com.apple.android.music.model.VideoPageResponse) r7
            com.apple.android.music.video.VideoDetailFragment r0 = r6.f59189b
            java.lang.String r1 = r0.f51527a
            if (r1 != 0) goto L12
            com.apple.android.music.model.VideoPageData r1 = r7.getPageData()
            java.lang.String r1 = r1.getId()
            r0.f51527a = r1
        L12:
            java.util.Map r1 = r7.getContentItems()
            java.lang.String r2 = r0.f51527a
            java.lang.Object r1 = r1.get(r2)
            com.apple.android.music.model.CollectionItemView r1 = (com.apple.android.music.model.CollectionItemView) r1
            r0.f51533g = r1
            java.lang.String r2 = r0.f51529c
            if (r2 != 0) goto L2a
            java.lang.String r1 = r1.getTitle()
            r0.f51529c = r1
        L2a:
            com.apple.android.music.model.VideoPageData r1 = r7.getPageData()
            java.util.List r1 = r1.getMoreMusicVideosByArtist()
            java.util.ArrayList r6 = r6.f59188a
            r2 = 2131100656(0x7f0603f0, float:1.78137E38)
            if (r1 == 0) goto L6d
            com.apple.android.music.model.VideoPageData r1 = r7.getPageData()
            java.util.List r1 = r1.getMoreMusicVideosByArtist()
            java.util.Map r3 = r7.getContentItems()
            com.apple.android.music.model.CollectionItemView r4 = r0.f51533g
            java.lang.String r4 = r4.getSubTitle()
            java.lang.Object[] r4 = new java.lang.Object[]{r4}
            r5 = 2132018936(0x7f1406f8, float:1.9676193E38)
            java.lang.String r4 = r0.getString(r5, r4)
            com.apple.android.music.model.PageModule r1 = com.apple.android.music.video.VideoDetailFragment.r1(r0, r1, r3, r4)
            android.content.res.Resources r3 = r0.getResources()
            int r3 = r3.getColor(r2)
            r1.setBackgroundColor(r3)
            q8.D8 r3 = new q8.D8
            r3.<init>(r1)
            r6.add(r3)
        L6d:
            com.apple.android.music.model.VideoPageData r1 = r7.getPageData()
            java.util.List r1 = r1.getMoreMusicVideosInGenre()
            if (r1 == 0) goto La1
            com.apple.android.music.model.VideoPageData r1 = r7.getPageData()
            java.util.List r1 = r1.getMoreMusicVideosInGenre()
            java.util.Map r7 = r7.getContentItems()
            r3 = 2132018729(0x7f140629, float:1.9675773E38)
            java.lang.String r3 = r0.getString(r3)
            com.apple.android.music.model.PageModule r7 = com.apple.android.music.video.VideoDetailFragment.r1(r0, r1, r7, r3)
            android.content.res.Resources r1 = r0.getResources()
            int r1 = r1.getColor(r2)
            r7.setBackgroundColor(r1)
            q8.D8 r1 = new q8.D8
            r1.<init>(r7)
            r6.add(r1)
        La1:
            com.apple.android.music.model.PageModule r7 = r0.f51532f
            r7.setChildren(r6)
            Z6.d r6 = new Z6.d
            androidx.recyclerview.widget.RecyclerView r1 = r0.f51531e
            android.content.Context r1 = r1.getContext()
            hc.b r2 = new hc.b
            com.apple.android.music.model.CollectionItemView r3 = r0.f51533g
            r2.<init>(r3, r7)
            hc.d r7 = new hc.d
            r7.<init>()
            r3 = 0
            r6.<init>(r1, r2, r7, r3)
            hc.c r7 = new hc.c
            androidx.recyclerview.widget.RecyclerView r1 = r0.f51531e
            android.content.Context r1 = r1.getContext()
            r7.<init>(r1, r3)
            java.util.BitSet r1 = new java.util.BitSet
            r2 = 2
            r1.<init>(r2)
            r7.f59192T = r1
            r6.z(r7)
            androidx.recyclerview.widget.RecyclerView r7 = r0.f51531e
            r7.setAdapter(r6)
            com.apple.android.music.common.views.Loader r6 = r0.f51530d
            r6.b()
            java.lang.String r6 = r0.f51528b
            r0.onPageContentReady(r6)
            return
    }
}
