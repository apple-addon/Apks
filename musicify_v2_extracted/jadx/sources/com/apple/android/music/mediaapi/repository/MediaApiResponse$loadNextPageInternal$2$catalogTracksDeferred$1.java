package com.apple.android.music.mediaapi.repository;

import Nj.G;
import com.apple.android.music.mediaapi.models.MediaEntity;
import com.apple.android.music.mediaapi.models.internals.Relationship;
import com.apple.android.music.playback.BR;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import p020ai.r;
import p150gi.e;
import p150gi.i;
import p308oi.p;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
@Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u0004\u0018\u00010\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"LNj/G;", "Lcom/apple/android/music/mediaapi/models/internals/Relationship;", "<anonymous>", "(LNj/G;)Lcom/apple/android/music/mediaapi/models/internals/Relationship;"}, k = 3, mv = {2, 1, 0})
@e(c = "com.apple.android.music.mediaapi.repository.MediaApiResponse$loadNextPageInternal$2$catalogTracksDeferred$1", f = "MediaApiResponse.kt", l = {BR.maxLevelText}, m = "invokeSuspend")
public final class MediaApiResponse$loadNextPageInternal$2$catalogTracksDeferred$1 extends i implements p<G, Continuation<? super Relationship>, Object> {
    final /* synthetic */ MediaEntity $it;
    int label;
    final /* synthetic */ MediaApiResponse this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public MediaApiResponse$loadNextPageInternal$2$catalogTracksDeferred$1(MediaApiResponse mediaApiResponse, MediaEntity mediaEntity, Continuation<? super MediaApiResponse$loadNextPageInternal$2$catalogTracksDeferred$1> continuation) {
        super(2, continuation);
        this.this$0 = mediaApiResponse;
        this.$it = mediaEntity;
    }

    @Override // p150gi.a
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        return new MediaApiResponse$loadNextPageInternal$2$catalogTracksDeferred$1(this.this$0, this.$it, continuation);
    }

    @Override // p308oi.p
    public final Object invoke(G g10, Continuation<? super Relationship> continuation) {
        return ((MediaApiResponse$loadNextPageInternal$2$catalogTracksDeferred$1) create(g10, continuation)).invokeSuspend(Unit.f62964a);
    }

    @Override // p150gi.a
    public final Object invokeSuspend(Object obj) {
        p129fi.a aVar = p129fi.a.COROUTINE_SUSPENDED;
        int i10 = this.label;
        if (i10 != 0) {
            if (i10 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            r.b(obj);
            return obj;
        }
        r.b(obj);
        MediaApiResponse mediaApiResponse = this.this$0;
        MediaEntity mediaEntity = this.$it;
        this.label = 1;
        Object objCatalogTracksRelationshipPage = mediaApiResponse.catalogTracksRelationshipPage(mediaEntity, this);
        return objCatalogTracksRelationshipPage == aVar ? aVar : objCatalogTracksRelationshipPage;
    }
}
