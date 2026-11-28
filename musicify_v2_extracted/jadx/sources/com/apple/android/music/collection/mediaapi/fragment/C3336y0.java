package com.apple.android.music.collection.mediaapi.fragment;

import I.C1251m;
import X.C2677d;
import kotlin.Unit;
import kotlin.coroutines.Continuation;

/* JADX INFO: renamed from: com.apple.android.music.collection.mediaapi.fragment.y0, reason: case insensitive filesystem */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
@p150gi.e(c = "com.apple.android.music.collection.mediaapi.fragment.PlaylistEditCoverFragment$PageIndicator$1$1$modifier$2$1$1", f = "PlaylistEditCoverFragment.kt", l = {621}, m = "invokeSuspend")
public final class C3336y0 extends p150gi.i implements p308oi.p<Nj.G, Continuation<? super Unit>, Object> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public int f39330a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ C2677d f39331b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ int f39332c;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C3336y0(C2677d c2677d, int i10, Continuation continuation) {
        super(2, continuation);
        this.f39331b = c2677d;
        this.f39332c = i10;
    }

    @Override // p150gi.a
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        return new C3336y0(this.f39331b, this.f39332c, continuation);
    }

    @Override // p308oi.p
    public final Object invoke(Nj.G g10, Continuation<? super Unit> continuation) {
        return ((C3336y0) create(g10, continuation)).invokeSuspend(Unit.f62964a);
    }

    @Override // p150gi.a
    public final Object invokeSuspend(Object obj) {
        p129fi.a aVar = p129fi.a.COROUTINE_SUSPENDED;
        int i10 = this.f39330a;
        if (i10 == 0) {
            p020ai.r.b(obj);
            this.f39330a = 1;
            if (this.f39331b.f(this.f39332c, C1251m.e(0.0f, 0.0f, null, 7), this) == aVar) {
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
