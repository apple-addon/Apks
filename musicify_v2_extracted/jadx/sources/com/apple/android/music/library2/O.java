package com.apple.android.music.library2;

import Qj.InterfaceC1833h;
import android.util.Log;
import kotlin.Unit;
import kotlin.coroutines.Continuation;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
@p150gi.e(c = "com.apple.android.music.library2.LibraryTopNavigationFragment$onMediaLibraryCreated$1", f = "LibraryTopNavigationFragment.kt", l = {}, m = "invokeSuspend")
public final class O extends p150gi.i implements p308oi.q<InterfaceC1833h<? super Boolean>, Throwable, Continuation<? super Unit>, Object> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public /* synthetic */ Throwable f44213a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ p308oi.a<Unit> f44214b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ J f44215c;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public O(p308oi.a<Unit> aVar, J j10, Continuation<? super O> continuation) {
        super(3, continuation);
        this.f44214b = aVar;
        this.f44215c = j10;
    }

    @Override // p308oi.q
    public final Object invoke(InterfaceC1833h<? super Boolean> interfaceC1833h, Throwable th2, Continuation<? super Unit> continuation) {
        O o10 = new O(this.f44214b, this.f44215c, continuation);
        o10.f44213a = th2;
        return o10.invokeSuspend(Unit.f62964a);
    }

    @Override // p150gi.a
    public final Object invokeSuspend(Object obj) {
        p129fi.a aVar = p129fi.a.COROUTINE_SUSPENDED;
        p020ai.r.b(obj);
        Throwable th2 = this.f44213a;
        if (th2 == null) {
            this.f44214b.invoke();
        } else {
            Nj.K.c(Log.w(this.f44215c.b0(), "onMediaLibraryCreated(): canceled before MediaLibrary could be created!", th2));
        }
        return Unit.f62964a;
    }
}
