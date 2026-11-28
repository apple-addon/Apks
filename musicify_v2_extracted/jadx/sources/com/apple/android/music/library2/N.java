package com.apple.android.music.library2;

import Qj.InterfaceC1833h;
import com.apple.android.medialibrary.events.updateLibrary.UpdateLibraryEvent;
import kotlin.Unit;
import kotlin.coroutines.Continuation;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
@p150gi.e(c = "com.apple.android.music.library2.LibraryTopNavigationFragment$listenToMediaLibraryUpdateEvents$2", f = "LibraryTopNavigationFragment.kt", l = {}, m = "invokeSuspend")
public final class N extends p150gi.i implements p308oi.q<InterfaceC1833h<? super UpdateLibraryEvent>, Throwable, Continuation<? super Unit>, Object> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public /* synthetic */ Throwable f44211a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ J f44212b;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public N(J j10, Continuation<? super N> continuation) {
        super(3, continuation);
        this.f44212b = j10;
    }

    @Override // p308oi.q
    public final Object invoke(InterfaceC1833h<? super UpdateLibraryEvent> interfaceC1833h, Throwable th2, Continuation<? super Unit> continuation) {
        N n10 = new N(this.f44212b, continuation);
        n10.f44211a = th2;
        return n10.invokeSuspend(Unit.f62964a);
    }

    @Override // p150gi.a
    public final Object invokeSuspend(Object obj) {
        p129fi.a aVar = p129fi.a.COROUTINE_SUSPENDED;
        p020ai.r.b(obj);
        Throwable th2 = this.f44211a;
        J j10 = this.f44212b;
        j10.getClass();
        if (th2 != null) {
            kotlin.jvm.internal.G.f62970a.b(th2.getClass()).i();
        }
        if (th2 != null) {
            j10.S(null);
        }
        return Unit.f62964a;
    }
}
