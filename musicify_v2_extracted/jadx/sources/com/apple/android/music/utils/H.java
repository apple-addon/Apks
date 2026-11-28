package com.apple.android.music.utils;

import Nj.C1699g;
import kotlin.Unit;
import kotlin.coroutines.Continuation;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes3.dex */
public final class H {

    /* JADX INFO: compiled from: MusicApp */
    public static final class a extends p108ei.a implements Nj.D {
        @Override // Nj.D
        public final void handleException(p108ei.e eVar, Throwable th2) {
            L0.a.w(th2);
        }
    }

    /* JADX INFO: compiled from: MusicApp */
    @p150gi.e(c = "com.apple.android.music.utils.CoroutineUtilsKt$fireAndForgetOnIo$1", f = "CoroutineUtils.kt", l = {}, m = "invokeSuspend")
    public static final class b extends p150gi.i implements p308oi.p<Nj.G, Continuation<? super Unit>, Object> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final /* synthetic */ Runnable f51129a;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public b(Runnable runnable, Continuation<? super b> continuation) {
            super(2, continuation);
            this.f51129a = runnable;
        }

        @Override // p150gi.a
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return new b(this.f51129a, continuation);
        }

        @Override // p308oi.p
        public final Object invoke(Nj.G g10, Continuation<? super Unit> continuation) {
            return ((b) create(g10, continuation)).invokeSuspend(Unit.f62964a);
        }

        @Override // p150gi.a
        public final Object invokeSuspend(Object obj) {
            p129fi.a aVar = p129fi.a.COROUTINE_SUSPENDED;
            p020ai.r.b(obj);
            this.f51129a.run();
            return Unit.f62964a;
        }
    }

    public static final void a(String tag, Nj.C dispatcher, p308oi.p<? super Nj.G, ? super Continuation<? super Unit>, ? extends Object> pVar) {
        kotlin.jvm.internal.l.g(tag, "tag");
        kotlin.jvm.internal.l.g(dispatcher, "dispatcher");
        new Throwable("fireAndForget launched here");
        C1699g.c(Nj.H.a(dispatcher.plus(new a(Nj.D.a.f13561a))), null, null, pVar, 3);
    }

    public static final void b(String tag, Runnable runnable) {
        kotlin.jvm.internal.l.g(tag, "tag");
        Xj.c cVar = Nj.Y.f13596a;
        a(tag, Xj.b.f26480b, new b(runnable, null));
    }
}
