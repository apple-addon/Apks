package com.apple.android.music.utils;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes3.dex */
@kotlin.Metadata(d1 = {"\u0000\u0014\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0003\b\n\u0018\u00002\n\u0012\u0006\u0012\u0004\u0018\u00010\u00020\u0001J\u0019\u0010\u0005\u001a\u00020\u00042\b\u0010\u0003\u001a\u0004\u0018\u00010\u0002H\u0016¢\u0006\u0004\b\u0005\u0010\u0006¨\u0006\u0007"}, d2 = {"com/apple/android/music/utils/LyricsCoroutinesKt$supplementBundleForLyricsShare$1$1$1$1$observer$1", "Landroidx/lifecycle/K;", "Lcom/apple/android/music/mediaapi/repository/MediaApiResponse;", "resp", "", "onChanged", "(Lcom/apple/android/music/mediaapi/repository/MediaApiResponse;)V", "app_fuseRelease"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final class LyricsCoroutinesKt$supplementBundleForLyricsShare$1$1$1$1$observer$1 implements androidx.lifecycle.K<com.apple.android.music.mediaapi.repository.MediaApiResponse> {
    final /* synthetic */ android.os.Bundle $bundle;
    final /* synthetic */ Nj.InterfaceC1705j<kotlin.Unit> $continuation;
    final /* synthetic */ java.lang.String $id;
    final /* synthetic */ androidx.lifecycle.H<com.apple.android.music.mediaapi.repository.MediaApiResponse> $result;

    public LyricsCoroutinesKt$supplementBundleForLyricsShare$1$1$1$1$observer$1(androidx.lifecycle.H<com.apple.android.music.mediaapi.repository.MediaApiResponse> r1, Nj.InterfaceC1705j<? super kotlin.Unit> r2, java.lang.String r3, android.os.Bundle r4) {
            r0 = this;
            r0.$result = r1
            r0.$continuation = r2
            r0.$id = r3
            r0.$bundle = r4
            r0.<init>()
            return
    }

    /* JADX INFO: renamed from: onChanged, reason: avoid collision after fix types in other method */
    public void onChanged2(com.apple.android.music.mediaapi.repository.MediaApiResponse r8) {
            r7 = this;
            r0 = 1
            r1 = 0
            if (r8 == 0) goto L53
            com.apple.android.music.mediaapi.models.MediaEntity[] r2 = r8.getData()
            if (r2 == 0) goto L53
            android.os.Bundle r3 = r7.$bundle
            int r4 = r2.length
            if (r4 != 0) goto L11
            r4 = r0
            goto L12
        L11:
            r4 = r1
        L12:
            if (r4 != 0) goto L53
            r2 = r2[r1]
            java.util.Map r4 = r2.getRelationships()
            r5 = 0
            if (r4 == 0) goto L30
            com.apple.android.music.mediaapi.models.Type r6 = com.apple.android.music.mediaapi.models.Type.ALBUMS
            java.lang.String r6 = r6.getType()
            java.lang.Object r4 = r4.get(r6)
            com.apple.android.music.mediaapi.models.internals.Relationship r4 = (com.apple.android.music.mediaapi.models.internals.Relationship) r4
            if (r4 == 0) goto L30
            com.apple.android.music.mediaapi.models.MediaEntity[] r4 = r4.getEntities()
            goto L31
        L30:
            r4 = r5
        L31:
            if (r4 == 0) goto L53
            int r6 = r4.length
            if (r6 != 0) goto L38
            r6 = r0
            goto L39
        L38:
            r6 = r1
        L39:
            if (r6 != 0) goto L53
            r4 = r4[r1]
            r4.getHref()
            java.lang.String r6 = "content_uri"
            java.lang.String r4 = r4.getHref()
            r3.putString(r6, r4)
            java.lang.String r4 = com.apple.android.music.utils.G.f51109f
            com.apple.android.music.model.CollectionItemView r1 = r2.toCollectionItemView(r5, r1)
            r3.putSerializable(r4, r1)
            r1 = r0
        L53:
            if (r1 != 0) goto L5f
            if (r8 == 0) goto L5e
            boolean r8 = r8.isCommandCompleted()
            if (r8 != r0) goto L5e
            goto L5f
        L5e:
            return
        L5f:
            androidx.lifecycle.H<com.apple.android.music.mediaapi.repository.MediaApiResponse> r8 = r7.$result
            r8.removeObserver(r7)
            if (r1 != 0) goto L7b
            Nj.j<kotlin.Unit> r8 = r7.$continuation
            java.util.concurrent.CancellationException r0 = new java.util.concurrent.CancellationException
            java.lang.String r7 = r7.$id
            java.lang.String r1 = "supplementBundleForLyricsShare(): The parent album containing song with adamId "
            java.lang.String r2 = " could not be found!"
            java.lang.String r7 = F9.j.c(r1, r7, r2)
            r0.<init>(r7)
            r8.q(r0)
            return
        L7b:
            Nj.j<kotlin.Unit> r7 = r7.$continuation
            kotlin.Unit r8 = kotlin.Unit.f62964a
            r7.resumeWith(r8)
            return
    }

    @Override // androidx.lifecycle.K
    public /* bridge */ /* synthetic */ void onChanged(com.apple.android.music.mediaapi.repository.MediaApiResponse r1) {
            r0 = this;
            com.apple.android.music.mediaapi.repository.MediaApiResponse r1 = (com.apple.android.music.mediaapi.repository.MediaApiResponse) r1
            r0.onChanged2(r1)
            return
    }
}
