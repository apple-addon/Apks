package p163hc;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes3.dex */
public final class b extends Z6.c {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final com.apple.android.music.model.CollectionItemView f59190a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final com.apple.android.music.model.PageModule f59191b;

    public b(com.apple.android.music.model.CollectionItemView r1, com.apple.android.music.model.PageModule r2) {
            r0 = this;
            r0.<init>()
            r0.f59190a = r1
            r0.f59191b = r2
            return
    }

    @Override // Z6.c, Z6.f
    public final com.apple.android.music.model.CollectionItemView getItemAtIndex(int r1) {
            r0 = this;
            if (r1 != 0) goto L5
            com.apple.android.music.model.CollectionItemView r0 = r0.f59190a
            return r0
        L5:
            int r1 = r1 + (-1)
            com.apple.android.music.model.PageModule r0 = r0.f59191b
            com.apple.android.music.model.CollectionItemView r0 = r0.getItemAtIndex(r1)
            return r0
    }

    @Override // Z6.c, Z6.f
    public final int getItemCount() {
            r0 = this;
            com.apple.android.music.model.PageModule r0 = r0.f59191b
            int r0 = r0.getItemCount()
            int r0 = r0 + 1
            return r0
    }
}
