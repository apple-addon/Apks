package com.apple.android.music.mediaapi.repository;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
@kotlin.Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"LNj/G;", "Lcom/apple/android/music/mediaapi/repository/MediaApiResponse;", "<anonymous>", "(LNj/G;)Lcom/apple/android/music/mediaapi/repository/MediaApiResponse;"}, k = 3, mv = {2, 1, 0})
@p150gi.e(c = "com.apple.android.music.mediaapi.repository.MediaLibraryFacadeHolder$queryByRelevance$2$1$2", f = "MediaLibraryFacadeHolder.kt", l = {184}, m = "invokeSuspend")
public final class MediaLibraryFacadeHolder$queryByRelevance$2$1$2 extends p150gi.i implements p308oi.p<Nj.G, kotlin.coroutines.Continuation<? super com.apple.android.music.mediaapi.repository.MediaApiResponse>, java.lang.Object> {
    int label;
    final /* synthetic */ com.apple.android.music.mediaapi.repository.MediaLibraryFacadeHolder this$0;

    /* JADX INFO: renamed from: com.apple.android.music.mediaapi.repository.MediaLibraryFacadeHolder$queryByRelevance$2$1$2$1, reason: invalid class name */
    /* JADX INFO: compiled from: MusicApp */
    @kotlin.Metadata(d1 = {"\u0000\u0006\n\u0000\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001H\n"}, d2 = {"<anonymous>", "Lcom/apple/android/music/mediaapi/repository/MediaApiResponse;"}, k = 3, mv = {2, 1, 0}, xi = 48)
    @p150gi.e(c = "com.apple.android.music.mediaapi.repository.MediaLibraryFacadeHolder$queryByRelevance$2$1$2$1", f = "MediaLibraryFacadeHolder.kt", l = {184}, m = "invokeSuspend")
    public static final class AnonymousClass1 extends p150gi.i implements p308oi.l<kotlin.coroutines.Continuation<? super com.apple.android.music.mediaapi.repository.MediaApiResponse>, java.lang.Object> {
        int label;
        final /* synthetic */ com.apple.android.music.mediaapi.repository.MediaLibraryFacadeHolder this$0;

        public AnonymousClass1(com.apple.android.music.mediaapi.repository.MediaLibraryFacadeHolder r1, kotlin.coroutines.Continuation<? super com.apple.android.music.mediaapi.repository.MediaLibraryFacadeHolder$queryByRelevance$2$1$2.AnonymousClass1> r2) {
                r0 = this;
                r0.this$0 = r1
                r1 = 1
                r0.<init>(r1, r2)
                return
        }

        @Override // p150gi.a
        public final kotlin.coroutines.Continuation<kotlin.Unit> create(kotlin.coroutines.Continuation<?> r2) {
                r1 = this;
                com.apple.android.music.mediaapi.repository.MediaLibraryFacadeHolder$queryByRelevance$2$1$2$1 r0 = new com.apple.android.music.mediaapi.repository.MediaLibraryFacadeHolder$queryByRelevance$2$1$2$1
                com.apple.android.music.mediaapi.repository.MediaLibraryFacadeHolder r1 = r1.this$0
                r0.<init>(r1, r2)
                return r0
        }

        @Override // p308oi.l
        public /* bridge */ /* synthetic */ java.lang.Object invoke(kotlin.coroutines.Continuation<? super com.apple.android.music.mediaapi.repository.MediaApiResponse> r1) {
                r0 = this;
                kotlin.coroutines.Continuation r1 = (kotlin.coroutines.Continuation) r1
                java.lang.Object r0 = r0.invoke2(r1)
                return r0
        }

        /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
        public final java.lang.Object invoke2(kotlin.coroutines.Continuation<? super com.apple.android.music.mediaapi.repository.MediaApiResponse> r1) {
                r0 = this;
                kotlin.coroutines.Continuation r0 = r0.create(r1)
                com.apple.android.music.mediaapi.repository.MediaLibraryFacadeHolder$queryByRelevance$2$1$2$1 r0 = (com.apple.android.music.mediaapi.repository.MediaLibraryFacadeHolder$queryByRelevance$2$1$2.AnonymousClass1) r0
                kotlin.Unit r1 = kotlin.Unit.f62964a
                java.lang.Object r0 = r0.invokeSuspend(r1)
                return r0
        }

        @Override // p150gi.a
        public final java.lang.Object invokeSuspend(java.lang.Object r4) {
                r3 = this;
                fi.a r0 = p129fi.a.COROUTINE_SUSPENDED
                int r1 = r3.label
                r2 = 1
                if (r1 == 0) goto L15
                if (r1 != r2) goto Ld
                p020ai.r.b(r4)
                return r4
            Ld:
                java.lang.IllegalStateException r3 = new java.lang.IllegalStateException
                java.lang.String r4 = "call to 'resume' before 'invoke' with coroutine"
                r3.<init>(r4)
                throw r3
            L15:
                p020ai.r.b(r4)
                com.apple.android.music.mediaapi.repository.MediaLibraryFacadeHolder r4 = r3.this$0
                r3.label = r2
                java.lang.Object r3 = com.apple.android.music.mediaapi.repository.MediaLibraryFacadeHolder.access$queryContainersByRelevance(r4, r3)
                if (r3 != r0) goto L23
                return r0
            L23:
                return r3
        }
    }

    public MediaLibraryFacadeHolder$queryByRelevance$2$1$2(com.apple.android.music.mediaapi.repository.MediaLibraryFacadeHolder r1, kotlin.coroutines.Continuation<? super com.apple.android.music.mediaapi.repository.MediaLibraryFacadeHolder$queryByRelevance$2$1$2> r2) {
            r0 = this;
            r0.this$0 = r1
            r1 = 2
            r0.<init>(r1, r2)
            return
    }

    @Override // p150gi.a
    public final kotlin.coroutines.Continuation<kotlin.Unit> create(java.lang.Object r1, kotlin.coroutines.Continuation<?> r2) {
            r0 = this;
            com.apple.android.music.mediaapi.repository.MediaLibraryFacadeHolder$queryByRelevance$2$1$2 r1 = new com.apple.android.music.mediaapi.repository.MediaLibraryFacadeHolder$queryByRelevance$2$1$2
            com.apple.android.music.mediaapi.repository.MediaLibraryFacadeHolder r0 = r0.this$0
            r1.<init>(r0, r2)
            return r1
    }

    /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
    public final java.lang.Object invoke2(Nj.G r1, kotlin.coroutines.Continuation<? super com.apple.android.music.mediaapi.repository.MediaApiResponse> r2) {
            r0 = this;
            kotlin.coroutines.Continuation r0 = r0.create(r1, r2)
            com.apple.android.music.mediaapi.repository.MediaLibraryFacadeHolder$queryByRelevance$2$1$2 r0 = (com.apple.android.music.mediaapi.repository.MediaLibraryFacadeHolder$queryByRelevance$2$1$2) r0
            kotlin.Unit r1 = kotlin.Unit.f62964a
            java.lang.Object r0 = r0.invokeSuspend(r1)
            return r0
    }

    @Override // p308oi.p
    public /* bridge */ /* synthetic */ java.lang.Object invoke(Nj.G r1, kotlin.coroutines.Continuation<? super com.apple.android.music.mediaapi.repository.MediaApiResponse> r2) {
            r0 = this;
            Nj.G r1 = (Nj.G) r1
            kotlin.coroutines.Continuation r2 = (kotlin.coroutines.Continuation) r2
            java.lang.Object r0 = r0.invoke2(r1, r2)
            return r0
    }

    @Override // p150gi.a
    public final java.lang.Object invokeSuspend(java.lang.Object r5) {
            r4 = this;
            fi.a r0 = p129fi.a.COROUTINE_SUSPENDED
            int r1 = r4.label
            r2 = 1
            if (r1 == 0) goto L15
            if (r1 != r2) goto Ld
            p020ai.r.b(r5)
            return r5
        Ld:
            java.lang.IllegalStateException r4 = new java.lang.IllegalStateException
            java.lang.String r5 = "call to 'resume' before 'invoke' with coroutine"
            r4.<init>(r5)
            throw r4
        L15:
            p020ai.r.b(r5)
            com.apple.android.music.mediaapi.repository.MediaLibraryFacadeHolder r5 = r4.this$0
            com.apple.android.music.mediaapi.repository.MediaLibraryFacadeHolder$queryByRelevance$2$1$2$1 r1 = new com.apple.android.music.mediaapi.repository.MediaLibraryFacadeHolder$queryByRelevance$2$1$2$1
            r3 = 0
            r1.<init>(r5, r3)
            r4.label = r2
            java.lang.String r2 = "queryContainersByRelevance"
            java.lang.Object r4 = com.apple.android.music.mediaapi.repository.MediaLibraryFacadeHolder.access$queryByRelevanceOrEmpty(r5, r2, r1, r4)
            if (r4 != r0) goto L2b
            return r0
        L2b:
            return r4
    }
}
