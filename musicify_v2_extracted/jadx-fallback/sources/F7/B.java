package F7;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
@p150gi.e(c = "com.apple.android.music.collection2.viewmodel.CollectionLibraryStateMachine$onAddToLibrarySuccess$2", f = "CollectionLibraryStateMachine.kt", l = {666}, m = "invokeSuspend")
public final class B extends p150gi.i implements p308oi.p<Nj.G, kotlin.coroutines.Continuation<? super kotlin.Unit>, java.lang.Object> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public F7.x f3955a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public com.apple.android.music.medialibrary.events.AddToLibrarySuccessMLEvent f3956b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public java.util.Iterator f3957c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public int f3958d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final /* synthetic */ java.util.Set<java.lang.Integer> f3959e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final /* synthetic */ F7.x f3960f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final /* synthetic */ java.lang.String f3961g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final /* synthetic */ com.apple.android.music.medialibrary.events.AddToLibrarySuccessMLEvent f3962h;

    public B(java.util.Set<java.lang.Integer> r1, F7.x r2, java.lang.String r3, com.apple.android.music.medialibrary.events.AddToLibrarySuccessMLEvent r4, kotlin.coroutines.Continuation<? super F7.B> r5) {
            r0 = this;
            r0.f3959e = r1
            r0.f3960f = r2
            r0.f3961g = r3
            r0.f3962h = r4
            r1 = 2
            r0.<init>(r1, r5)
            return
    }

    @Override // p150gi.a
    public final kotlin.coroutines.Continuation<kotlin.Unit> create(java.lang.Object r7, kotlin.coroutines.Continuation<?> r8) {
            r6 = this;
            F7.B r0 = new F7.B
            java.lang.String r3 = r6.f3961g
            com.apple.android.music.medialibrary.events.AddToLibrarySuccessMLEvent r4 = r6.f3962h
            java.util.Set<java.lang.Integer> r1 = r6.f3959e
            F7.x r2 = r6.f3960f
            r5 = r8
            r0.<init>(r1, r2, r3, r4, r5)
            return r0
    }

    @Override // p308oi.p
    public final java.lang.Object invoke(Nj.G r1, kotlin.coroutines.Continuation<? super kotlin.Unit> r2) {
            r0 = this;
            Nj.G r1 = (Nj.G) r1
            kotlin.coroutines.Continuation r2 = (kotlin.coroutines.Continuation) r2
            kotlin.coroutines.Continuation r0 = r0.create(r1, r2)
            F7.B r0 = (F7.B) r0
            kotlin.Unit r1 = kotlin.Unit.f62964a
            java.lang.Object r0 = r0.invokeSuspend(r1)
            return r0
    }

    @Override // p150gi.a
    public final java.lang.Object invokeSuspend(java.lang.Object r13) {
            r12 = this;
            fi.a r0 = p129fi.a.COROUTINE_SUSPENDED
            int r1 = r12.f3958d
            F7.x r2 = r12.f3960f
            r3 = 1
            if (r1 == 0) goto L1d
            if (r1 != r3) goto L15
            java.util.Iterator r1 = r12.f3957c
            com.apple.android.music.medialibrary.events.AddToLibrarySuccessMLEvent r4 = r12.f3956b
            F7.x r5 = r12.f3955a
            p020ai.r.b(r13)     // Catch: java.lang.Exception -> L2d java.util.concurrent.CancellationException -> L8c
            goto L2d
        L15:
            java.lang.IllegalStateException r12 = new java.lang.IllegalStateException
            java.lang.String r13 = "call to 'resume' before 'invoke' with coroutine"
            r12.<init>(r13)
            throw r12
        L1d:
            p020ai.r.b(r13)
            java.util.Set<java.lang.Integer> r13 = r12.f3959e
            java.lang.Iterable r13 = (java.lang.Iterable) r13
            java.util.Iterator r13 = r13.iterator()
            com.apple.android.music.medialibrary.events.AddToLibrarySuccessMLEvent r1 = r12.f3962h
            r4 = r1
            r5 = r2
            r1 = r13
        L2d:
            boolean r13 = r1.hasNext()
            if (r13 == 0) goto L8e
            java.lang.Object r13 = r1.next()
            java.lang.Number r13 = (java.lang.Number) r13
            int r13 = r13.intValue()
            com.apple.android.music.collection2.viewmodel.BaseCollectionViewModel r6 = r5.f4027b
            com.apple.android.music.mediaapi.models.MediaEntity r6 = r6.getItemAtPos(r13)
            if (r6 == 0) goto L2d
            E7.s r7 = E7.s.f3251a
            long r8 = r4.f3288b
            r7.getClass()
            com.apple.android.music.mediaapi.models.internals.LibraryAttributes r7 = r6.getLibraryAttributes()
            if (r7 != 0) goto L69
            boolean r7 = r6.isAvailable()
            com.apple.android.music.mediaapi.models.internals.ItemLibraryAttributes r10 = new com.apple.android.music.mediaapi.models.internals.ItemLibraryAttributes
            java.lang.Long r11 = r6.getPersistentId()
            if (r11 == 0) goto L62
            long r8 = r11.longValue()
        L62:
            r10.<init>(r8)
            r10.setAvailable(r7)
            r7 = r10
        L69:
            r7.setInMyLibrary(r3)
            boolean r8 = r7.isDownloaded()
            if (r8 == 0) goto L74
            r8 = 3
            goto L75
        L74:
            r8 = r3
        L75:
            r7.setActionButtonState(r8)
            r6.setLibraryAttributes(r7)
            com.apple.android.music.collection2.viewmodel.BaseCollectionViewModel r7 = r5.f4027b     // Catch: java.lang.Exception -> L2d java.util.concurrent.CancellationException -> L8c
            r12.f3955a = r5     // Catch: java.lang.Exception -> L2d java.util.concurrent.CancellationException -> L8c
            r12.f3956b = r4     // Catch: java.lang.Exception -> L2d java.util.concurrent.CancellationException -> L8c
            r12.f3957c = r1     // Catch: java.lang.Exception -> L2d java.util.concurrent.CancellationException -> L8c
            r12.f3958d = r3     // Catch: java.lang.Exception -> L2d java.util.concurrent.CancellationException -> L8c
            java.lang.Object r13 = r7.onTrackAddedToLibrary(r6, r13, r12)     // Catch: java.lang.Exception -> L2d java.util.concurrent.CancellationException -> L8c
            if (r13 != r0) goto L2d
            return r0
        L8c:
            r12 = move-exception
            throw r12
        L8e:
            E7.r r13 = r2.f4029d
            r13.a()
            java.lang.String r12 = r12.f3961g
            r2.d(r12)
            kotlin.Unit r12 = kotlin.Unit.f62964a
            return r12
    }
}
