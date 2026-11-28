package com.apple.android.music.common.fragment;

import Nj.C1722s;
import Nj.G;
import kotlin.Unit;
import kotlin.coroutines.Continuation;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
@p150gi.e(c = "com.apple.android.music.common.fragment.MusicContentFragment$awaitNavigationMenuPopulated$2", f = "MusicContentFragment.kt", l = {672}, m = "invokeSuspend")
public final class q extends p150gi.i implements p308oi.p<G, Continuation<? super Unit>, Object> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public int f41586a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ MusicContentFragment f41587b;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public q(MusicContentFragment musicContentFragment, Continuation<? super q> continuation) {
        super(2, continuation);
        this.f41587b = musicContentFragment;
    }

    @Override // p150gi.a
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        return new q(this.f41587b, continuation);
    }

    @Override // p308oi.p
    public final Object invoke(G g10, Continuation<? super Unit> continuation) {
        return ((q) create(g10, continuation)).invokeSuspend(Unit.f62964a);
    }

    @Override // p150gi.a
    public final Object invokeSuspend(Object obj) {
        p129fi.a aVar = p129fi.a.COROUTINE_SUSPENDED;
        int i10 = this.f41586a;
        if (i10 == 0) {
            p020ai.r.b(obj);
            C1722s c1722s = this.f41587b.f41450j;
            this.f41586a = 1;
            if (c1722s.O(this) == aVar) {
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
