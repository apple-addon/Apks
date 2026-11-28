package com.apple.android.music.mediaapi.repository;

import ai.C8541r;
import com.apple.android.music.playback.C13449BR;
import fi.EnumC18475a;
import gi.AbstractC18781i;
import gi.InterfaceC18777e;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import p292Nj.InterfaceC4052G;
import p803oi.InterfaceC21233l;
import p803oi.InterfaceC21237p;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
@Metadata(m26486d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, m26487d2 = {"LNj/G;", "Lcom/apple/android/music/mediaapi/repository/MediaApiResponse;", "<anonymous>", "(LNj/G;)Lcom/apple/android/music/mediaapi/repository/MediaApiResponse;"}, m26488k = 3, m26489mv = {2, 1, 0})
@InterfaceC18777e(m24903c = "com.apple.android.music.mediaapi.repository.MediaLibraryFacadeHolder$queryByRelevance$2$1$1", m24904f = "MediaLibraryFacadeHolder.kt", m24905l = {C13449BR.horizontalPaddingOverride}, m24906m = "invokeSuspend")
public final class MediaLibraryFacadeHolder$queryByRelevance$2$1$1 extends AbstractC18781i implements InterfaceC21237p<InterfaceC4052G, Continuation<? super MediaApiResponse>, Object> {
    int label;
    final /* synthetic */ MediaLibraryFacadeHolder this$0;

    /* JADX INFO: renamed from: com.apple.android.music.mediaapi.repository.MediaLibraryFacadeHolder$queryByRelevance$2$1$1$1 */
    /* JADX INFO: compiled from: MusicApp */
    @Metadata(m26486d1 = {"\u0000\u0006\n\u0000\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001H\n"}, m26487d2 = {"<anonymous>", "Lcom/apple/android/music/mediaapi/repository/MediaApiResponse;"}, m26488k = 3, m26489mv = {2, 1, 0}, m26491xi = 48)
    @InterfaceC18777e(m24903c = "com.apple.android.music.mediaapi.repository.MediaLibraryFacadeHolder$queryByRelevance$2$1$1$1", m24904f = "MediaLibraryFacadeHolder.kt", m24905l = {C13449BR.horizontalPaddingOverride}, m24906m = "invokeSuspend")
    public static final class C132871 extends AbstractC18781i implements InterfaceC21233l<Continuation<? super MediaApiResponse>, Object> {
        int label;
        final /* synthetic */ MediaLibraryFacadeHolder this$0;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public C132871(MediaLibraryFacadeHolder mediaLibraryFacadeHolder, Continuation<? super C132871> continuation) {
            super(1, continuation);
            this.this$0 = mediaLibraryFacadeHolder;
        }

        @Override // gi.AbstractC18773a
        public final Continuation<Unit> create(Continuation<?> continuation) {
            return new C132871(this.this$0, continuation);
        }

        @Override // gi.AbstractC18773a
        public final Object invokeSuspend(Object obj) {
            EnumC18475a enumC18475a = EnumC18475a.COROUTINE_SUSPENDED;
            int i10 = this.label;
            if (i10 != 0) {
                if (i10 != 1) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                C8541r.m11034b(obj);
                return obj;
            }
            C8541r.m11034b(obj);
            MediaLibraryFacadeHolder mediaLibraryFacadeHolder = this.this$0;
            this.label = 1;
            Object objQueryAlbumsByRelevance = mediaLibraryFacadeHolder.queryAlbumsByRelevance(this);
            return objQueryAlbumsByRelevance == enumC18475a ? enumC18475a : objQueryAlbumsByRelevance;
        }

        @Override // p803oi.InterfaceC21233l
        public final Object invoke(Continuation<? super MediaApiResponse> continuation) {
            return ((C132871) create(continuation)).invokeSuspend(Unit.f64582a);
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public MediaLibraryFacadeHolder$queryByRelevance$2$1$1(MediaLibraryFacadeHolder mediaLibraryFacadeHolder, Continuation<? super MediaLibraryFacadeHolder$queryByRelevance$2$1$1> continuation) {
        super(2, continuation);
        this.this$0 = mediaLibraryFacadeHolder;
    }

    @Override // gi.AbstractC18773a
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        return new MediaLibraryFacadeHolder$queryByRelevance$2$1$1(this.this$0, continuation);
    }

    @Override // p803oi.InterfaceC21237p
    public final Object invoke(InterfaceC4052G interfaceC4052G, Continuation<? super MediaApiResponse> continuation) {
        return ((MediaLibraryFacadeHolder$queryByRelevance$2$1$1) create(interfaceC4052G, continuation)).invokeSuspend(Unit.f64582a);
    }

    @Override // gi.AbstractC18773a
    public final Object invokeSuspend(Object obj) {
        EnumC18475a enumC18475a = EnumC18475a.COROUTINE_SUSPENDED;
        int i10 = this.label;
        if (i10 != 0) {
            if (i10 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            C8541r.m11034b(obj);
            return obj;
        }
        C8541r.m11034b(obj);
        MediaLibraryFacadeHolder mediaLibraryFacadeHolder = this.this$0;
        C132871 c132871 = new C132871(mediaLibraryFacadeHolder, null);
        this.label = 1;
        Object objQueryByRelevanceOrEmpty = mediaLibraryFacadeHolder.queryByRelevanceOrEmpty("queryAlbumsByRelevance", c132871, this);
        return objQueryByRelevanceOrEmpty == enumC18475a ? enumC18475a : objQueryByRelevanceOrEmpty;
    }
}
