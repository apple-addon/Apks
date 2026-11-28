package com.apple.android.music.listennow;

import Qj.C1824b0;
import androidx.lifecycle.AbstractC2922u;
import com.apple.android.music.model.notifications.BannerTargetLocation;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import p202ja.C5143u0;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
@p150gi.e(c = "com.apple.android.music.listennow.ListenNowFragment$observeListenNowContent$1$8", f = "ListenNowFragment.kt", l = {702}, m = "invokeSuspend")
public final class K extends p150gi.i implements p308oi.p<Nj.G, Continuation<? super Unit>, Object> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public int f44858a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ ListenNowFragment f44859b;

    /* JADX INFO: compiled from: MusicApp */
    @p150gi.e(c = "com.apple.android.music.listennow.ListenNowFragment$observeListenNowContent$1$8$1", f = "ListenNowFragment.kt", l = {703}, m = "invokeSuspend")
    public static final class a extends p150gi.i implements p308oi.p<Nj.G, Continuation<? super Unit>, Object> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public int f44860a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public final /* synthetic */ ListenNowFragment f44861b;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public a(ListenNowFragment listenNowFragment, Continuation<? super a> continuation) {
            super(2, continuation);
            this.f44861b = listenNowFragment;
        }

        @Override // p150gi.a
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return new a(this.f44861b, continuation);
        }

        @Override // p308oi.p
        public final Object invoke(Nj.G g10, Continuation<? super Unit> continuation) {
            return ((a) create(g10, continuation)).invokeSuspend(Unit.f62964a);
        }

        @Override // p150gi.a
        public final Object invokeSuspend(Object obj) {
            p129fi.a aVar = p129fi.a.COROUTINE_SUSPENDED;
            int i10 = this.f44860a;
            if (i10 == 0) {
                p020ai.r.b(obj);
                C5143u0.f60961a.getClass();
                C1824b0 c1824b0L = C5143u0.l();
                BannerTargetLocation bannerTargetLocation = ListenNowFragment.f45070d0;
                ListenNowFragment.d dVar = (ListenNowFragment.d) this.f44861b.f45081Z.getValue();
                this.f44860a = 1;
                if (c1824b0L.collect(dVar, this) == aVar) {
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
    public K(ListenNowFragment listenNowFragment, Continuation<? super K> continuation) {
        super(2, continuation);
        this.f44859b = listenNowFragment;
    }

    @Override // p150gi.a
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        return new K(this.f44859b, continuation);
    }

    @Override // p308oi.p
    public final Object invoke(Nj.G g10, Continuation<? super Unit> continuation) {
        return ((K) create(g10, continuation)).invokeSuspend(Unit.f62964a);
    }

    @Override // p150gi.a
    public final Object invokeSuspend(Object obj) {
        p129fi.a aVar = p129fi.a.COROUTINE_SUSPENDED;
        int i10 = this.f44858a;
        if (i10 == 0) {
            p020ai.r.b(obj);
            ListenNowFragment listenNowFragment = this.f44859b;
            androidx.lifecycle.C viewLifecycleOwner = listenNowFragment.getViewLifecycleOwner();
            kotlin.jvm.internal.l.f(viewLifecycleOwner, "getViewLifecycleOwner(...)");
            AbstractC2922u.b bVar = AbstractC2922u.b.STARTED;
            a aVar2 = new a(listenNowFragment, null);
            this.f44858a = 1;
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
