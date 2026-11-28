package com.apple.android.music.listennow;

import Qj.InterfaceC1832g;
import androidx.lifecycle.AbstractC2922u;
import com.apple.android.music.model.notifications.BannerTargetLocation;
import kotlin.Unit;
import kotlin.coroutines.Continuation;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
@p150gi.e(c = "com.apple.android.music.listennow.ListenNowFragment$observeListenNowContent$1$9", f = "ListenNowFragment.kt", l = {712}, m = "invokeSuspend")
public final class L extends p150gi.i implements p308oi.p<Nj.G, Continuation<? super Unit>, Object> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public int f44862a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ ListenNowFragment f44863b;

    /* JADX INFO: compiled from: MusicApp */
    @p150gi.e(c = "com.apple.android.music.listennow.ListenNowFragment$observeListenNowContent$1$9$1", f = "ListenNowFragment.kt", l = {713}, m = "invokeSuspend")
    public static final class a extends p150gi.i implements p308oi.p<Nj.G, Continuation<? super Unit>, Object> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public int f44864a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public final /* synthetic */ ListenNowFragment f44865b;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public a(ListenNowFragment listenNowFragment, Continuation<? super a> continuation) {
            super(2, continuation);
            this.f44865b = listenNowFragment;
        }

        @Override // p150gi.a
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return new a(this.f44865b, continuation);
        }

        @Override // p308oi.p
        public final Object invoke(Nj.G g10, Continuation<? super Unit> continuation) {
            return ((a) create(g10, continuation)).invokeSuspend(Unit.f62964a);
        }

        @Override // p150gi.a
        public final Object invokeSuspend(Object obj) {
            p129fi.a aVar = p129fi.a.COROUTINE_SUSPENDED;
            int i10 = this.f44864a;
            if (i10 == 0) {
                p020ai.r.b(obj);
                p202ja.r.f60901a.getClass();
                InterfaceC1832g interfaceC1832gB = p202ja.r.b();
                BannerTargetLocation bannerTargetLocation = ListenNowFragment.f45070d0;
                ListenNowFragment.c cVar = (ListenNowFragment.c) this.f44865b.f45083b0.getValue();
                this.f44864a = 1;
                if (interfaceC1832gB.collect(cVar, this) == aVar) {
                    return aVar;
                }
            } else {
                if (i10 != 1) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                p020ai.r.b(obj);
            }
            return Unit.f62964a;
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public L(ListenNowFragment listenNowFragment, Continuation<? super L> continuation) {
        super(2, continuation);
        this.f44863b = listenNowFragment;
    }

    @Override // p150gi.a
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        return new L(this.f44863b, continuation);
    }

    @Override // p308oi.p
    public final Object invoke(Nj.G g10, Continuation<? super Unit> continuation) {
        return ((L) create(g10, continuation)).invokeSuspend(Unit.f62964a);
    }

    @Override // p150gi.a
    public final Object invokeSuspend(Object obj) {
        p129fi.a aVar = p129fi.a.COROUTINE_SUSPENDED;
        int i10 = this.f44862a;
        if (i10 == 0) {
            p020ai.r.b(obj);
            ListenNowFragment listenNowFragment = this.f44863b;
            androidx.lifecycle.C viewLifecycleOwner = listenNowFragment.getViewLifecycleOwner();
            kotlin.jvm.internal.l.f(viewLifecycleOwner, "getViewLifecycleOwner(...)");
            AbstractC2922u.b bVar = AbstractC2922u.b.STARTED;
            a aVar2 = new a(listenNowFragment, null);
            this.f44862a = 1;
            if (androidx.lifecycle.P.b(viewLifecycleOwner, bVar, aVar2, this) == aVar) {
                return aVar;
            }
        } else {
            if (i10 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            p020ai.r.b(obj);
        }
        return Unit.f62964a;
    }
}
