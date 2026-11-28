package com.apple.android.music.utils;

import android.os.Bundle;
import androidx.lifecycle.AbstractC9138H;
import androidx.lifecycle.InterfaceC9141K;
import com.apple.android.music.mediaapi.models.MediaEntity;
import com.apple.android.music.mediaapi.models.Type;
import com.apple.android.music.mediaapi.models.internals.Relationship;
import com.apple.android.music.mediaapi.repository.MediaApiResponse;
import java.util.Map;
import java.util.concurrent.CancellationException;
import kotlin.Metadata;
import kotlin.Unit;
import p118F9.C1364j;
import p292Nj.InterfaceC4107j;

/* JADX INFO: renamed from: com.apple.android.music.utils.LyricsCoroutinesKt$supplementBundleForLyricsShare$1$1$1$1$observer$1 */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes3.dex */
@Metadata(m26486d1 = {"\u0000\u0014\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0003\b\n\u0018\u00002\n\u0012\u0006\u0012\u0004\u0018\u00010\u00020\u0001J\u0019\u0010\u0005\u001a\u00020\u00042\b\u0010\u0003\u001a\u0004\u0018\u00010\u0002H\u0016¢\u0006\u0004\b\u0005\u0010\u0006¨\u0006\u0007"}, m26487d2 = {"com/apple/android/music/utils/LyricsCoroutinesKt$supplementBundleForLyricsShare$1$1$1$1$observer$1", "Landroidx/lifecycle/K;", "Lcom/apple/android/music/mediaapi/repository/MediaApiResponse;", "resp", "", "onChanged", "(Lcom/apple/android/music/mediaapi/repository/MediaApiResponse;)V", "app_fuseRelease"}, m26488k = 1, m26489mv = {2, 1, 0}, m26491xi = 48)
public final class C15507xce2e4f6a implements InterfaceC9141K<MediaApiResponse> {
    final /* synthetic */ Bundle $bundle;
    final /* synthetic */ InterfaceC4107j<Unit> $continuation;
    final /* synthetic */ String $id;
    final /* synthetic */ AbstractC9138H<MediaApiResponse> $result;

    /* JADX WARN: Multi-variable type inference failed */
    public C15507xce2e4f6a(AbstractC9138H<MediaApiResponse> abstractC9138H, InterfaceC4107j<? super Unit> interfaceC4107j, String str, Bundle bundle) {
        this.$result = abstractC9138H;
        this.$continuation = interfaceC4107j;
        this.$id = str;
        this.$bundle = bundle;
    }

    @Override // androidx.lifecycle.InterfaceC9141K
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
                        bundle.putSerializable(C15495G.f52487f, mediaEntity.toCollectionItemView(null, false));
                        z10 = true;
                    }
                }
            }
        }
        if (z10 || (resp != null && resp.isCommandCompleted())) {
            this.$result.removeObserver(this);
            if (z10) {
                this.$continuation.resumeWith(Unit.f64582a);
            } else {
                this.$continuation.mo6231q(new CancellationException(C1364j.m2297c("supplementBundleForLyricsShare(): The parent album containing song with adamId ", this.$id, " could not be found!")));
            }
        }
    }
}
