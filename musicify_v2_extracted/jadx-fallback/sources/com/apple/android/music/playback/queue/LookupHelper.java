package com.apple.android.music.playback.queue;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
@kotlin.Metadata(d1 = {"\u00000\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010$\n\u0002\u0010\u000e\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0011\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0003\bÆ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J/\u0010\u0004\u001a\u000e\u0012\u0004\u0012\u00020\u0006\u0012\u0004\u0012\u00020\u00070\u00052\f\u0010\b\u001a\b\u0012\u0004\u0012\u00020\u00060\t2\u0006\u0010\n\u001a\u00020\u0006H\u0007¢\u0006\u0002\u0010\u000bJ3\u0010\f\u001a\u00020\r2\f\u0010\b\u001a\b\u0012\u0004\u0012\u00020\u00060\t2\u0006\u0010\n\u001a\u00020\u00062\u0006\u0010\u000e\u001a\u00020\u000f2\u0006\u0010\u0010\u001a\u00020\u0006H\u0007¢\u0006\u0002\u0010\u0011¨\u0006\u0012"}, d2 = {"Lcom/apple/android/music/playback/queue/LookupHelper;", "", "<init>", "()V", "lookupItemsBlocking", "", "", "Lcom/apple/android/music/playback/model/StoreMediaItemContainer;", "itemIds", "", "lookupType", "([Ljava/lang/String;Ljava/lang/String;)Ljava/util/Map;", "lookupMLCoreBlocking", "Lcom/apple/android/music/storeapi/modelprivate/Response;", "personalized", "", "caller", "([Ljava/lang/String;Ljava/lang/String;ZLjava/lang/String;)Lcom/apple/android/music/storeapi/modelprivate/Response;", "SV_MediaPlayback_fuseRelease"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final class LookupHelper {
    public static final com.apple.android.music.playback.queue.LookupHelper INSTANCE = null;

    /* JADX INFO: renamed from: com.apple.android.music.playback.queue.LookupHelper$lookupItemsBlocking$1, reason: invalid class name */
    /* JADX INFO: compiled from: MusicApp */
    @kotlin.Metadata(d1 = {"\u0000\u001a\n\u0002\u0018\u0002\n\u0002\u0010%\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010$\n\u0002\b\u0002\u0010\u0006\u001aB\u0012\f\u0012\n \u0003*\u0004\u0018\u00010\u00020\u0002\u0012\f\u0012\n \u0003*\u0004\u0018\u00010\u00040\u0004 \u0003* \u0012\f\u0012\n \u0003*\u0004\u0018\u00010\u00020\u0002\u0012\f\u0012\n \u0003*\u0004\u0018\u00010\u00040\u0004\u0018\u00010\u00050\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0006\u0010\u0007"}, d2 = {"LNj/G;", "", "", "kotlin.jvm.PlatformType", "Lcom/apple/android/music/playback/model/StoreMediaItemContainer;", "", "<anonymous>", "(LNj/G;)Ljava/util/Map;"}, k = 3, mv = {2, 1, 0})
    @p150gi.e(c = "com.apple.android.music.playback.queue.LookupHelper$lookupItemsBlocking$1", f = "LookupHelper.kt", l = {28}, m = "invokeSuspend")
    public static final class AnonymousClass1 extends p150gi.i implements p308oi.p<Nj.G, kotlin.coroutines.Continuation<? super java.util.Map<java.lang.String, com.apple.android.music.playback.model.StoreMediaItemContainer>>, java.lang.Object> {
        final /* synthetic */ java.lang.String[] $itemIds;
        final /* synthetic */ java.lang.String $lookupType;
        int label;

        public AnonymousClass1(java.lang.String[] r1, java.lang.String r2, kotlin.coroutines.Continuation<? super com.apple.android.music.playback.queue.LookupHelper.AnonymousClass1> r3) {
                r0 = this;
                r0.$itemIds = r1
                r0.$lookupType = r2
                r1 = 2
                r0.<init>(r1, r3)
                return
        }

        @Override // p150gi.a
        public final kotlin.coroutines.Continuation<kotlin.Unit> create(java.lang.Object r2, kotlin.coroutines.Continuation<?> r3) {
                r1 = this;
                com.apple.android.music.playback.queue.LookupHelper$lookupItemsBlocking$1 r2 = new com.apple.android.music.playback.queue.LookupHelper$lookupItemsBlocking$1
                java.lang.String[] r0 = r1.$itemIds
                java.lang.String r1 = r1.$lookupType
                r2.<init>(r0, r1, r3)
                return r2
        }

        /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
        public final java.lang.Object invoke2(Nj.G r1, kotlin.coroutines.Continuation<? super java.util.Map<java.lang.String, com.apple.android.music.playback.model.StoreMediaItemContainer>> r2) {
                r0 = this;
                kotlin.coroutines.Continuation r0 = r0.create(r1, r2)
                com.apple.android.music.playback.queue.LookupHelper$lookupItemsBlocking$1 r0 = (com.apple.android.music.playback.queue.LookupHelper.AnonymousClass1) r0
                kotlin.Unit r1 = kotlin.Unit.f62964a
                java.lang.Object r0 = r0.invokeSuspend(r1)
                return r0
        }

        @Override // p308oi.p
        public /* bridge */ /* synthetic */ java.lang.Object invoke(Nj.G r1, kotlin.coroutines.Continuation<? super java.util.Map<java.lang.String, com.apple.android.music.playback.model.StoreMediaItemContainer>> r2) {
                r0 = this;
                Nj.G r1 = (Nj.G) r1
                kotlin.coroutines.Continuation r2 = (kotlin.coroutines.Continuation) r2
                java.lang.Object r0 = r0.invoke2(r1, r2)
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
                goto L2e
            Ld:
                java.lang.IllegalStateException r3 = new java.lang.IllegalStateException
                java.lang.String r4 = "call to 'resume' before 'invoke' with coroutine"
                r3.<init>(r4)
                throw r3
            L15:
                p020ai.r.b(r4)
                D1.v.e()
                java.lang.String[] r4 = r3.$itemIds
                java.util.List r4 = p042bi.n.m0(r4)
                java.lang.String r1 = r3.$lookupType
                r3.label = r2
                r2 = 12
                java.lang.Object r4 = p516zb.j.b(r4, r1, r3, r2)
                if (r4 != r0) goto L2e
                return r0
            L2e:
                com.apple.android.music.storeapi.modelprivate.Response r4 = (com.apple.android.music.storeapi.modelprivate.Response) r4
                if (r4 == 0) goto L3d
                java.io.InputStream r3 = r4.getBodyStream()
                if (r3 == 0) goto L3d
                java.util.Map r3 = com.apple.android.music.playback.util.LookupResponseParser.parseLookupResponse(r3)
                return r3
            L3d:
                java.io.IOException r3 = new java.io.IOException
                java.lang.String r4 = "Lookup request failed"
                r3.<init>(r4)
                throw r3
        }
    }

    /* JADX INFO: renamed from: com.apple.android.music.playback.queue.LookupHelper$lookupMLCoreBlocking$1, reason: invalid class name and case insensitive filesystem */
    /* JADX INFO: compiled from: MusicApp */
    @kotlin.Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"LNj/G;", "Lcom/apple/android/music/storeapi/modelprivate/Response;", "<anonymous>", "(LNj/G;)Lcom/apple/android/music/storeapi/modelprivate/Response;"}, k = 3, mv = {2, 1, 0})
    @p150gi.e(c = "com.apple.android.music.playback.queue.LookupHelper$lookupMLCoreBlocking$1", f = "LookupHelper.kt", l = {37}, m = "invokeSuspend")
    public static final class C38751 extends p150gi.i implements p308oi.p<Nj.G, kotlin.coroutines.Continuation<? super com.apple.android.music.storeapi.modelprivate.Response>, java.lang.Object> {
        final /* synthetic */ java.lang.String $caller;
        final /* synthetic */ java.lang.String[] $itemIds;
        final /* synthetic */ java.lang.String $lookupType;
        final /* synthetic */ boolean $personalized;
        int label;

        public C38751(java.lang.String[] r1, java.lang.String r2, boolean r3, java.lang.String r4, kotlin.coroutines.Continuation<? super com.apple.android.music.playback.queue.LookupHelper.C38751> r5) {
                r0 = this;
                r0.$itemIds = r1
                r0.$lookupType = r2
                r0.$personalized = r3
                r0.$caller = r4
                r1 = 2
                r0.<init>(r1, r5)
                return
        }

        @Override // p150gi.a
        public final kotlin.coroutines.Continuation<kotlin.Unit> create(java.lang.Object r7, kotlin.coroutines.Continuation<?> r8) {
                r6 = this;
                com.apple.android.music.playback.queue.LookupHelper$lookupMLCoreBlocking$1 r0 = new com.apple.android.music.playback.queue.LookupHelper$lookupMLCoreBlocking$1
                java.lang.String[] r1 = r6.$itemIds
                java.lang.String r2 = r6.$lookupType
                boolean r3 = r6.$personalized
                java.lang.String r4 = r6.$caller
                r5 = r8
                r0.<init>(r1, r2, r3, r4, r5)
                return r0
        }

        /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
        public final java.lang.Object invoke2(Nj.G r1, kotlin.coroutines.Continuation<? super com.apple.android.music.storeapi.modelprivate.Response> r2) {
                r0 = this;
                kotlin.coroutines.Continuation r0 = r0.create(r1, r2)
                com.apple.android.music.playback.queue.LookupHelper$lookupMLCoreBlocking$1 r0 = (com.apple.android.music.playback.queue.LookupHelper.C38751) r0
                kotlin.Unit r1 = kotlin.Unit.f62964a
                java.lang.Object r0 = r0.invokeSuspend(r1)
                return r0
        }

        @Override // p308oi.p
        public /* bridge */ /* synthetic */ java.lang.Object invoke(Nj.G r1, kotlin.coroutines.Continuation<? super com.apple.android.music.storeapi.modelprivate.Response> r2) {
                r0 = this;
                Nj.G r1 = (Nj.G) r1
                kotlin.coroutines.Continuation r2 = (kotlin.coroutines.Continuation) r2
                java.lang.Object r0 = r0.invoke2(r1, r2)
                return r0
        }

        @Override // p150gi.a
        public final java.lang.Object invokeSuspend(java.lang.Object r10) {
                r9 = this;
                fi.a r0 = p129fi.a.COROUTINE_SUSPENDED
                int r1 = r9.label
                r2 = 1
                if (r1 == 0) goto L15
                if (r1 != r2) goto Ld
                p020ai.r.b(r10)
                goto L36
            Ld:
                java.lang.IllegalStateException r9 = new java.lang.IllegalStateException
                java.lang.String r10 = "call to 'resume' before 'invoke' with coroutine"
                r9.<init>(r10)
                throw r9
            L15:
                p020ai.r.b(r10)
                D1.v.e()
                java.lang.String[] r10 = r9.$itemIds
                java.util.List r4 = p042bi.n.m0(r10)
                java.lang.String r7 = r9.$lookupType
                boolean r5 = r9.$personalized
                java.lang.String r6 = r9.$caller
                r9.label = r2
                zb.i r3 = new zb.i
                r8 = 0
                r3.<init>(r4, r5, r6, r7, r8)
                java.lang.Object r10 = Pb.e.b(r3, r9)
                if (r10 != r0) goto L36
                return r0
            L36:
                com.apple.android.music.storeapi.modelprivate.Response r10 = (com.apple.android.music.storeapi.modelprivate.Response) r10
                if (r10 == 0) goto L3b
                return r10
            L3b:
                java.io.IOException r9 = new java.io.IOException
                java.lang.String r10 = "Lookup request failed"
                r9.<init>(r10)
                throw r9
        }
    }

    static {
            com.apple.android.music.playback.queue.LookupHelper r0 = new com.apple.android.music.playback.queue.LookupHelper
            r0.<init>()
            com.apple.android.music.playback.queue.LookupHelper.INSTANCE = r0
            return
    }

    private LookupHelper() {
            r0 = this;
            r0.<init>()
            return
    }

    public static final java.util.Map<java.lang.String, com.apple.android.music.playback.model.StoreMediaItemContainer> lookupItemsBlocking(java.lang.String[] r2, java.lang.String r3) throws java.io.IOException {
            java.lang.String r0 = "itemIds"
            kotlin.jvm.internal.l.g(r2, r0)
            java.lang.String r0 = "lookupType"
            kotlin.jvm.internal.l.g(r3, r0)
            com.apple.android.music.playback.queue.LookupHelper$lookupItemsBlocking$1 r0 = new com.apple.android.music.playback.queue.LookupHelper$lookupItemsBlocking$1
            r1 = 0
            r0.<init>(r2, r3, r1)
            ei.f r2 = p108ei.f.f57341a
            java.lang.Object r2 = Nj.C1699g.d(r2, r0)
            kotlin.jvm.internal.l.d(r2)
            java.util.Map r2 = (java.util.Map) r2
            return r2
    }

    public static final com.apple.android.music.storeapi.modelprivate.Response lookupMLCoreBlocking(java.lang.String[] r7, java.lang.String r8, boolean r9, java.lang.String r10) throws java.io.IOException {
            java.lang.String r0 = "itemIds"
            kotlin.jvm.internal.l.g(r7, r0)
            java.lang.String r0 = "lookupType"
            kotlin.jvm.internal.l.g(r8, r0)
            java.lang.String r0 = "caller"
            kotlin.jvm.internal.l.g(r10, r0)
            com.apple.android.music.playback.queue.LookupHelper$lookupMLCoreBlocking$1 r1 = new com.apple.android.music.playback.queue.LookupHelper$lookupMLCoreBlocking$1
            r6 = 0
            r2 = r7
            r3 = r8
            r4 = r9
            r5 = r10
            r1.<init>(r2, r3, r4, r5, r6)
            ei.f r7 = p108ei.f.f57341a
            java.lang.Object r7 = Nj.C1699g.d(r7, r1)
            com.apple.android.music.storeapi.modelprivate.Response r7 = (com.apple.android.music.storeapi.modelprivate.Response) r7
            return r7
    }
}
