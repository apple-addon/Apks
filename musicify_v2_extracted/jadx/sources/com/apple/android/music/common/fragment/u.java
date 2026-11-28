package com.apple.android.music.common.fragment;

import K2.InterfaceC1581i;
import Nj.G;
import android.content.Context;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import p202ja.B0;
import p202ja.C0;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
@p150gi.e(c = "com.apple.android.music.common.fragment.MusicContentFragment$persistLastSeenBottomTab$1", f = "MusicContentFragment.kt", l = {802}, m = "invokeSuspend")
public final class u extends p150gi.i implements p308oi.p<G, Continuation<? super Unit>, Object> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public int f41596a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ MusicContentFragment f41597b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ String f41598c;

    /* JADX INFO: compiled from: MusicApp */
    @p150gi.e(c = "com.apple.android.music.common.fragment.MusicContentFragment$persistLastSeenBottomTab$1$1", f = "MusicContentFragment.kt", l = {}, m = "invokeSuspend")
    public static final class a extends p150gi.i implements p308oi.p<O2.a, Continuation<? super Unit>, Object> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public /* synthetic */ Object f41599a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public final /* synthetic */ String f41600b;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public a(String str, Continuation<? super a> continuation) {
            super(2, continuation);
            this.f41600b = str;
        }

        @Override // p150gi.a
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            a aVar = new a(this.f41600b, continuation);
            aVar.f41599a = obj;
            return aVar;
        }

        @Override // p308oi.p
        public final Object invoke(O2.a aVar, Continuation<? super Unit> continuation) {
            return ((a) create(aVar, continuation)).invokeSuspend(Unit.f62964a);
        }

        @Override // p150gi.a
        public final Object invokeSuspend(Object obj) {
            p129fi.a aVar = p129fi.a.COROUTINE_SUSPENDED;
            p020ai.r.b(obj);
            O2.a aVar2 = (O2.a) this.f41599a;
            O2.e.a<String> aVar3 = B0.f60400a;
            aVar2.h(B0.f60400a, this.f41600b);
            return Unit.f62964a;
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public u(MusicContentFragment musicContentFragment, String str, Continuation<? super u> continuation) {
        super(2, continuation);
        this.f41597b = musicContentFragment;
        this.f41598c = str;
    }

    @Override // p150gi.a
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        return new u(this.f41597b, this.f41598c, continuation);
    }

    @Override // p308oi.p
    public final Object invoke(G g10, Continuation<? super Unit> continuation) {
        return ((u) create(g10, continuation)).invokeSuspend(Unit.f62964a);
    }

    @Override // p150gi.a
    public final Object invokeSuspend(Object obj) {
        p129fi.a aVar = p129fi.a.COROUTINE_SUSPENDED;
        int i10 = this.f41596a;
        if (i10 == 0) {
            p020ai.r.b(obj);
            Context context = this.f41597b.getContext();
            if (context != null) {
                InterfaceC1581i<O2.e> interfaceC1581iA = C0.a(context);
                a aVar2 = new a(this.f41598c, null);
                this.f41596a = 1;
                obj = O2.j.f(interfaceC1581iA, aVar2, this);
                if (obj == aVar) {
                    return aVar;
                }
            }
            return Unit.f62964a;
        }
        if (i10 != 1) {
            throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
        }
        p020ai.r.b(obj);
        return Unit.f62964a;
    }
}
