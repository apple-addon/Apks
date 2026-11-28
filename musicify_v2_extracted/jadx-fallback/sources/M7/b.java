package M7;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
public final class b extends com.apple.android.music.common.actionsheet.C3428t {

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final android.content.Context f12318f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final com.apple.android.music.model.CollectionItemView f12319g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final java.util.List<com.apple.android.music.common.actionsheet.C> f12320h;

    public b(android.content.Context r2, com.apple.android.music.model.CollectionItemView r3, java.util.List<com.apple.android.music.common.actionsheet.C> r4) {
            r1 = this;
            java.util.List r0 = java.util.Collections.EMPTY_LIST
            r1.<init>(r2, r3, r4, r0)
            r1.f12318f = r2
            r1.f12319g = r3
            r1.f12320h = r4
            return
    }

    @Override // com.apple.android.music.common.actionsheet.C3428t, Z6.c, Z6.f
    public final com.apple.android.music.model.CollectionItemView getItemAtIndex(int r3) {
            r2 = this;
            java.util.List<com.apple.android.music.common.actionsheet.C> r0 = r2.f12320h
            java.lang.Object r3 = r0.get(r3)
            com.apple.android.music.common.actionsheet.C r3 = (com.apple.android.music.common.actionsheet.C) r3
            com.apple.android.music.model.CollectionItemView r0 = r2.f12319g
            android.content.Context r1 = r2.f12318f
            com.apple.android.music.model.CommonHeaderCollectionItem r2 = r2.a(r1, r3, r0)
            return r2
    }

    @Override // com.apple.android.music.common.actionsheet.C3428t, Z6.c, Z6.f
    public final int getItemCount() {
            r0 = this;
            java.util.List<com.apple.android.music.common.actionsheet.C> r0 = r0.f12320h
            int r0 = r0.size()
            return r0
    }
}
