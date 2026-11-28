package com.apple.android.music.profiles;

import com.apple.android.music.viewmodel.FloatingElementsViewModel;
import kotlin.Unit;
import kotlin.coroutines.Continuation;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
@p150gi.e(c = "com.apple.android.music.profiles.CuratorLabelFragment$PageContent$1$1$1$1", f = "CuratorLabelFragment.kt", l = {}, m = "invokeSuspend")
public final class C extends p150gi.i implements p308oi.p<Nj.G, Continuation<? super Unit>, Object> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ CuratorLabelFragment f47555a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ W.d f47556b;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C(CuratorLabelFragment curatorLabelFragment, W.d dVar, Continuation<? super C> continuation) {
        super(2, continuation);
        this.f47555a = curatorLabelFragment;
        this.f47556b = dVar;
    }

    @Override // p150gi.a
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        return new C(this.f47555a, this.f47556b, continuation);
    }

    @Override // p308oi.p
    public final Object invoke(Nj.G g10, Continuation<? super Unit> continuation) {
        return ((C) create(g10, continuation)).invokeSuspend(Unit.f62964a);
    }

    @Override // p150gi.a
    public final Object invokeSuspend(Object obj) {
        com.apple.android.music.viewmodel.h hVar;
        p129fi.a aVar = p129fi.a.COROUTINE_SUSPENDED;
        p020ai.r.b(obj);
        int i10 = CuratorLabelFragment.f47557c;
        FloatingElementsViewModel floatingElementsViewModel = this.f47555a.getFloatingElementsViewModel();
        d0 d0Var = this.f47556b.f47682c;
        if (d0Var.f47717f) {
            hVar = d0Var.f47719h ? com.apple.android.music.viewmodel.h.DARK : com.apple.android.music.viewmodel.h.LIGHT;
        } else {
            hVar = com.apple.android.music.viewmodel.h.AUTO;
        }
        floatingElementsViewModel.setSystemBarAppearance(hVar);
        return Unit.f62964a;
    }
}
