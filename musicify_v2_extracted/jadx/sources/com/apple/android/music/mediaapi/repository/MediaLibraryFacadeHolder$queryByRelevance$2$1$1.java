package com.apple.android.music.mediaapi.repository;

import Nj.G;
import com.apple.android.music.playback.BR;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import p020ai.r;
import p150gi.e;
import p150gi.i;
import p308oi.l;
import p308oi.p;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
@Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"LNj/G;", "Lcom/apple/android/music/mediaapi/repository/MediaApiResponse;", "<anonymous>", "(LNj/G;)Lcom/apple/android/music/mediaapi/repository/MediaApiResponse;"}, k = 3, mv = {2, 1, 0})
@e(c = "com.apple.android.music.mediaapi.repository.MediaLibraryFacadeHolder$queryByRelevance$2$1$1", f = "MediaLibraryFacadeHolder.kt", l = {BR.horizontalPaddingOverride}, m = "invokeSuspend")
public final class MediaLibraryFacadeHolder$queryByRelevance$2$1$1 extends i implements p<G, Continuation<? super MediaApiResponse>, Object> {
    int label;
    final /* synthetic */ MediaLibraryFacadeHolder this$0;

    /* JADX INFO: renamed from: com.apple.android.music.mediaapi.repository.MediaLibraryFacadeHolder$queryByRelevance$2$1$1$1, reason: invalid class name */
    /* JADX INFO: compiled from: MusicApp */
    @Metadata(d1 = {"\u0000\u0006\n\u0000\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001H\n"}, d2 = {"<anonymous>", "Lcom/apple/android/music/mediaapi/repository/MediaApiResponse;"}, k = 3, mv = {2, 1, 0}, xi = 48)
    @e(c = "com.apple.android.music.mediaapi.repository.MediaLibraryFacadeHolder$queryByRelevance$2$1$1$1", f = "MediaLibraryFacadeHolder.kt", l = {BR.horizontalPaddingOverride}, m = "invokeSuspend")
    public static final class AnonymousClass1 extends i implements l<Continuation<? super MediaApiResponse>, Object> {
        int label;
        final /* synthetic */ MediaLibraryFacadeHolder this$0;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public AnonymousClass1(MediaLibraryFacadeHolder mediaLibraryFacadeHolder, Continuation<? super AnonymousClass1> continuation) {
            super(1, continuation);
            this.this$0 = mediaLibraryFacadeHolder;
        }

        @Override // p150gi.a
        public final Continuation<Unit> create(Continuation<?> continuation) {
            return new AnonymousClass1(this.this$0, continuation);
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
            MediaLibraryFacadeHolder mediaLibraryFacadeHolder = this.this$0;
            this.label = 1;
            Object objQueryAlbumsByRelevance = mediaLibraryFacadeHolder.queryAlbumsByRelevance(this);
            return objQueryAlbumsByRelevance == aVar ? aVar : objQueryAlbumsByRelevance;
        }

        @Override // p308oi.l
        public final Object invoke(Continuation<? super MediaApiResponse> continuation) {
            return ((AnonymousClass1) create(continuation)).invokeSuspend(Unit.f62964a);
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public MediaLibraryFacadeHolder$queryByRelevance$2$1$1(MediaLibraryFacadeHolder mediaLibraryFacadeHolder, Continuation<? super MediaLibraryFacadeHolder$queryByRelevance$2$1$1> continuation) {
        super(2, continuation);
        this.this$0 = mediaLibraryFacadeHolder;
    }

    @Override // p150gi.a
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        return new MediaLibraryFacadeHolder$queryByRelevance$2$1$1(this.this$0, continuation);
    }

    @Override // p308oi.p
    public final Object invoke(G g10, Continuation<? super MediaApiResponse> continuation) {
        return ((MediaLibraryFacadeHolder$queryByRelevance$2$1$1) create(g10, continuation)).invokeSuspend(Unit.f62964a);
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
        MediaLibraryFacadeHolder mediaLibraryFacadeHolder = this.this$0;
        AnonymousClass1 anonymousClass1 = new AnonymousClass1(mediaLibraryFacadeHolder, null);
        this.label = 1;
        Object objQueryByRelevanceOrEmpty = mediaLibraryFacadeHolder.queryByRelevanceOrEmpty("queryAlbumsByRelevance", anonymousClass1, this);
        return objQueryByRelevanceOrEmpty == aVar ? aVar : objQueryByRelevanceOrEmpty;
    }
}
