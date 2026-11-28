package F7;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
@p150gi.e(c = "com.apple.android.music.collection2.viewmodel.CollectionLibraryStateMachine$attributesRefresher$1", f = "CollectionLibraryStateMachine.kt", l = {115}, m = "invokeSuspend")
public final class y extends p150gi.i implements p308oi.l<kotlin.coroutines.Continuation<? super com.apple.android.music.mediaapi.models.internals.LibraryAttributes>, java.lang.Object> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public int f4044a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ F7.x f4045b;

    public y(F7.x r1, kotlin.coroutines.Continuation<? super F7.y> r2) {
            r0 = this;
            r0.f4045b = r1
            r1 = 1
            r0.<init>(r1, r2)
            return
    }

    @Override // p150gi.a
    public final kotlin.coroutines.Continuation<kotlin.Unit> create(kotlin.coroutines.Continuation<?> r2) {
            r1 = this;
            F7.y r0 = new F7.y
            F7.x r1 = r1.f4045b
            r0.<init>(r1, r2)
            return r0
    }

    @Override // p308oi.l
    public final java.lang.Object invoke(kotlin.coroutines.Continuation<? super com.apple.android.music.mediaapi.models.internals.LibraryAttributes> r1) {
            r0 = this;
            kotlin.coroutines.Continuation r1 = (kotlin.coroutines.Continuation) r1
            kotlin.coroutines.Continuation r0 = r0.create(r1)
            F7.y r0 = (F7.y) r0
            kotlin.Unit r1 = kotlin.Unit.f62964a
            java.lang.Object r0 = r0.invokeSuspend(r1)
            return r0
    }

    @Override // p150gi.a
    public final java.lang.Object invokeSuspend(java.lang.Object r4) {
            r3 = this;
            fi.a r0 = p129fi.a.COROUTINE_SUSPENDED
            int r1 = r3.f4044a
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
            F7.x r4 = r3.f4045b
            com.apple.android.music.collection2.viewmodel.BaseCollectionViewModel r4 = r4.f4027b
            r3.f4044a = r2
            java.lang.Object r3 = r4.fetchLibraryAttributesFromSource(r3)
            if (r3 != r0) goto L25
            return r0
        L25:
            return r3
    }
}
