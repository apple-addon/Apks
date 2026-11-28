package com.apple.android.music.room2;

import Nj.G;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import p020ai.r;
import p150gi.e;
import p150gi.i;
import p308oi.p;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes3.dex */
@e(c = "com.apple.android.music.room2.PathRoomFragment$PageContent$1$1$1", f = "PathRoomFragment.kt", l = {}, m = "invokeSuspend")
public final class a extends i implements p<G, Continuation<? super Unit>, Object> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ PathRoomFragment f48691a;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public a(PathRoomFragment pathRoomFragment, Continuation<? super a> continuation) {
        super(2, continuation);
        this.f48691a = pathRoomFragment;
    }

    @Override // p150gi.a
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        return new a(this.f48691a, continuation);
    }

    @Override // p308oi.p
    public final Object invoke(G g10, Continuation<? super Unit> continuation) {
        return ((a) create(g10, continuation)).invokeSuspend(Unit.f62964a);
    }

    @Override // p150gi.a
    public final Object invokeSuspend(Object obj) {
        p129fi.a aVar = p129fi.a.COROUTINE_SUSPENDED;
        r.b(obj);
        this.f48691a.invalidateOptionsMenu();
        return Unit.f62964a;
    }
}
