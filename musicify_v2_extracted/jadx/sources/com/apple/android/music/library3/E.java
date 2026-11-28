package com.apple.android.music.library3;

import kotlin.Unit;
import kotlin.coroutines.Continuation;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
@p150gi.e(c = "com.apple.android.music.library3.LibraryComposeContentFragment$startPageRefresh$2$1$1", f = "LibraryComposeContentFragment.kt", l = {}, m = "invokeSuspend")
public final class E extends p150gi.i implements p308oi.p<Nj.G, Continuation<? super Unit>, Object> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ LibraryComposeContentFragment f44323a;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public E(LibraryComposeContentFragment libraryComposeContentFragment, Continuation<? super E> continuation) {
        super(2, continuation);
        this.f44323a = libraryComposeContentFragment;
    }

    @Override // p150gi.a
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        return new E(this.f44323a, continuation);
    }

    @Override // p308oi.p
    public final Object invoke(Nj.G g10, Continuation<? super Unit> continuation) {
        return ((E) create(g10, continuation)).invokeSuspend(Unit.f62964a);
    }

    @Override // p150gi.a
    public final Object invokeSuspend(Object obj) {
        p129fi.a aVar = p129fi.a.COROUTINE_SUSPENDED;
        p020ai.r.b(obj);
        this.f44323a.getLibraryViewModel().updatePullToRefreshState(false);
        return Unit.f62964a;
    }
}
