package Ka;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes3.dex */
public final class b extends com.apple.android.music.common.w0 {

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ com.apple.android.music.settings.fragment.f f10744c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final /* synthetic */ Ka.c f10745d;

    public b(Ka.c r1, com.apple.android.music.settings.fragment.f r2, com.apple.android.music.settings.fragment.f r3) {
            r0 = this;
            r0.f10745d = r1
            r0.f10744c = r3
            r1 = 1
            r0.<init>(r2, r1)
            return
    }

    @Override // com.apple.android.music.common.w0, Z6.f
    public final com.apple.android.music.model.CollectionItemView getItemAtIndex(int r2) {
            r1 = this;
            if (r2 != 0) goto L13
            com.apple.android.music.model.CommonHeaderCollectionItem r2 = new com.apple.android.music.model.CommonHeaderCollectionItem
            Ka.c r1 = r1.f10745d
            android.content.Context r1 = r1.f10746d
            r0 = 2132018063(0x7f14038f, float:1.9674422E38)
            java.lang.String r1 = r1.getString(r0)
            r2.<init>(r1)
            return r2
        L13:
            com.apple.android.music.settings.fragment.f r1 = r1.f10744c
            return r1
    }

    @Override // com.apple.android.music.common.w0, Z6.f
    public final int getItemCount() {
            r0 = this;
            com.apple.android.music.settings.fragment.f r0 = r0.f10744c
            if (r0 == 0) goto L6
            r0 = 2
            return r0
        L6:
            r0 = 0
            return r0
    }
}
