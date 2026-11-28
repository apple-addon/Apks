package com.apple.android.music.utils;

import Nj.InterfaceC1705j;
import android.os.Bundle;
import com.apple.android.music.mediaapi.models.MediaEntity;
import com.apple.android.music.mediaapi.models.Type;
import com.apple.android.music.mediaapi.models.internals.Relationship;
import com.apple.android.music.mediaapi.repository.MediaApiResponse;
import java.util.Map;
import java.util.concurrent.CancellationException;
import kotlin.Metadata;
import kotlin.Unit;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u0000\u0014\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0003\b\n\u0018\u00002\n\u0012\u0006\u0012\u0004\u0018\u00010\u00020\u0001J\u0019\u0010\u0005\u001a\u00020\u00042\b\u0010\u0003\u001a\u0004\u0018\u00010\u0002H\u0016¢\u0006\u0004\b\u0005\u0010\u0006¨\u0006\u0007"}, d2 = {"com/apple/android/music/utils/LyricsCoroutinesKt$supplementBundleForLyricsShare$1$1$1$1$observer$1", "Landroidx/lifecycle/K;", "Lcom/apple/android/music/mediaapi/repository/MediaApiResponse;", "resp", "", "onChanged", "(Lcom/apple/android/music/mediaapi/repository/MediaApiResponse;)V", "app_fuseRelease"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final class LyricsCoroutinesKt$supplementBundleForLyricsShare$1$1$1$1$observer$1 implements androidx.lifecycle.K<MediaApiResponse> {
    final /* synthetic */ Bundle $bundle;
    final /* synthetic */ InterfaceC1705j<Unit> $continuation;
    final /* synthetic */ String $id;
    final /* synthetic */ androidx.lifecycle.H<MediaApiResponse> $result;

    /* JADX WARN: Multi-variable type inference failed */
    public LyricsCoroutinesKt$supplementBundleForLyricsShare$1$1$1$1$observer$1(androidx.lifecycle.H<MediaApiResponse> h3, InterfaceC1705j<? super Unit> interfaceC1705j, String str, Bundle bundle) {
        this.$result = h3;
        this.$continuation = interfaceC1705j;
        this.$id = str;
        this.$bundle = bundle;
    }

    @Override // androidx.lifecycle.K
    public void onChanged(MediaApiResponse resp) {
        MediaEntity[] data;
        Relationship relationship;
        boolean z10 = false;
        if (resp != null && (data = resp.getData()) != null) {
            Bundle bundle = this.$bundle;
            if (!(data.length == 0)) {
                MediaEntity mediaEntity = data[0];
                Map<String, Relationship> relationships = mediaEntity.getRelationships();
                MediaEntity[] entities = (relationships == null || (relationship = relationships.get(Type.ALBUMS.getType())) == null) ? null : relationship.getEntities();
                if (entities != null) {
                    if (!(entities.length == 0)) {
                        MediaEntity mediaEntity2 = entities[0];
                        mediaEntity2.getHref();
                        bundle.putString("content_uri", mediaEntity2.getHref());
                        bundle.putSerializable(G.f51109f, mediaEntity.toCollectionItemView(null, false));
                        z10 = true;
                    }
                }
            }
        }
        if (z10 || (resp != null && resp.isCommandCompleted())) {
            this.$result.removeObserver(this);
            if (z10) {
                this.$continuation.resumeWith(Unit.f62964a);
            } else {
                this.$continuation.q(new CancellationException(F9.j.c("supplementBundleForLyricsShare(): The parent album containing song with adamId ", this.$id, " could not be found!")));
            }
        }
    }
}
