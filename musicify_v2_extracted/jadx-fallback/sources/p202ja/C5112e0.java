package p202ja;

/* JADX INFO: renamed from: ja.e0, reason: case insensitive filesystem */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
@p150gi.e(c = "com.apple.android.music.preferences.LibraryPreferencesManager$getDisplayedLibrarySectionsBlocking$1", f = "LibraryPreferencesManager.kt", l = {697}, m = "invokeSuspend")
public final class C5112e0 extends p150gi.i implements p308oi.p<Nj.G, kotlin.coroutines.Continuation<? super java.util.List<? extends com.apple.android.music.library.model.LibrarySections>>, java.lang.Object> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public int f60798a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ com.apple.android.music.library.model.LibraryState f60799b;

    public C5112e0(com.apple.android.music.library.model.LibraryState r1, kotlin.coroutines.Continuation<? super p202ja.C5112e0> r2) {
            r0 = this;
            r0.f60799b = r1
            r1 = 2
            r0.<init>(r1, r2)
            return
    }

    @Override // p150gi.a
    public final kotlin.coroutines.Continuation<kotlin.Unit> create(java.lang.Object r1, kotlin.coroutines.Continuation<?> r2) {
            r0 = this;
            ja.e0 r1 = new ja.e0
            com.apple.android.music.library.model.LibraryState r0 = r0.f60799b
            r1.<init>(r0, r2)
            return r1
    }

    @Override // p308oi.p
    public final java.lang.Object invoke(Nj.G r1, kotlin.coroutines.Continuation<? super java.util.List<? extends com.apple.android.music.library.model.LibrarySections>> r2) {
            r0 = this;
            Nj.G r1 = (Nj.G) r1
            kotlin.coroutines.Continuation r2 = (kotlin.coroutines.Continuation) r2
            kotlin.coroutines.Continuation r0 = r0.create(r1, r2)
            ja.e0 r0 = (p202ja.C5112e0) r0
            kotlin.Unit r1 = kotlin.Unit.f62964a
            java.lang.Object r0 = r0.invokeSuspend(r1)
            return r0
    }

    @Override // p150gi.a
    public final java.lang.Object invokeSuspend(java.lang.Object r4) {
            r3 = this;
            fi.a r0 = p129fi.a.COROUTINE_SUSPENDED
            int r1 = r3.f60798a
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
            ja.Y r4 = p202ja.Y.f60604a
            r3.f60798a = r2
            com.apple.android.music.library.model.LibraryState r1 = r3.f60799b
            java.lang.Object r3 = r4.i(r1, r3)
            if (r3 != r0) goto L25
            return r0
        L25:
            return r3
    }
}
