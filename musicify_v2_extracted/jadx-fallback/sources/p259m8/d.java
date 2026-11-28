package p259m8;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
public final class d implements Dh.g<com.apple.android.music.model.FollowsResponse, java.lang.Boolean> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ com.apple.android.music.model.CollectionItemView f65164a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ p259m8.e f65165b;

    public d(p259m8.e r1, com.apple.android.music.model.CollectionItemView r2) {
            r0 = this;
            r0.<init>()
            r0.f65165b = r1
            r0.f65164a = r2
            return
    }

    @Override // Dh.g
    /* JADX INFO: renamed from: apply */
    public final java.lang.Boolean mo3apply(com.apple.android.music.model.FollowsResponse r1) throws java.lang.Throwable {
            r0 = this;
            com.apple.android.music.model.FollowsResponse r1 = (com.apple.android.music.model.FollowsResponse) r1
            m8.e r1 = r0.f65165b
            java.util.HashSet r1 = r1.f65167a
            com.apple.android.music.model.CollectionItemView r0 = r0.f65164a
            java.lang.String r0 = r0.getId()
            boolean r0 = r1.contains(r0)
            java.lang.Boolean r0 = java.lang.Boolean.valueOf(r0)
            return r0
    }
}
