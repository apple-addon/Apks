package F7;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
@p150gi.e(c = "com.apple.android.music.collection2.viewmodel.CollectionLibraryStateMachine$onRemoveFromLibrarySuccess$3", f = "CollectionLibraryStateMachine.kt", l = {763}, m = "invokeSuspend")
public final class C extends p150gi.i implements p308oi.p<Nj.G, kotlin.coroutines.Continuation<? super kotlin.Unit>, java.lang.Object> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public int f3963a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ Nj.J0 f3964b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ F7.x f3965c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final /* synthetic */ com.apple.android.music.medialibrary.events.RemoveFromLibrarySuccessMLEvent f3966d;

    public C(Nj.J0 r1, F7.x r2, com.apple.android.music.medialibrary.events.RemoveFromLibrarySuccessMLEvent r3, kotlin.coroutines.Continuation r4) {
            r0 = this;
            r0.f3964b = r1
            r0.f3965c = r2
            r0.f3966d = r3
            r1 = 2
            r0.<init>(r1, r4)
            return
    }

    @Override // p150gi.a
    public final kotlin.coroutines.Continuation<kotlin.Unit> create(java.lang.Object r3, kotlin.coroutines.Continuation<?> r4) {
            r2 = this;
            F7.C r3 = new F7.C
            F7.x r0 = r2.f3965c
            com.apple.android.music.medialibrary.events.RemoveFromLibrarySuccessMLEvent r1 = r2.f3966d
            Nj.J0 r2 = r2.f3964b
            r3.<init>(r2, r0, r1, r4)
            return r3
    }

    @Override // p308oi.p
    public final java.lang.Object invoke(Nj.G r1, kotlin.coroutines.Continuation<? super kotlin.Unit> r2) {
            r0 = this;
            Nj.G r1 = (Nj.G) r1
            kotlin.coroutines.Continuation r2 = (kotlin.coroutines.Continuation) r2
            kotlin.coroutines.Continuation r0 = r0.create(r1, r2)
            F7.C r0 = (F7.C) r0
            kotlin.Unit r1 = kotlin.Unit.f62964a
            java.lang.Object r0 = r0.invokeSuspend(r1)
            return r0
    }

    @Override // p150gi.a
    public final java.lang.Object invokeSuspend(java.lang.Object r4) {
            r3 = this;
            fi.a r0 = p129fi.a.COROUTINE_SUSPENDED
            int r1 = r3.f3963a
            r2 = 1
            if (r1 == 0) goto L15
            if (r1 != r2) goto Ld
            p020ai.r.b(r4)
            goto L23
        Ld:
            java.lang.IllegalStateException r3 = new java.lang.IllegalStateException
            java.lang.String r4 = "call to 'resume' before 'invoke' with coroutine"
            r3.<init>(r4)
            throw r3
        L15:
            p020ai.r.b(r4)
            r3.f3963a = r2
            Nj.J0 r4 = r3.f3964b
            java.lang.Object r4 = r4.L(r3)
            if (r4 != r0) goto L23
            return r0
        L23:
            F7.x r4 = r3.f3965c
            com.apple.android.music.collection2.viewmodel.BaseCollectionViewModel r4 = r4.f4027b
            com.apple.android.music.medialibrary.events.RemoveFromLibrarySuccessMLEvent r3 = r3.f3966d
            r4.onTracksRemovedFromLibrary(r3)
            kotlin.Unit r3 = kotlin.Unit.f62964a
            return r3
    }
}
