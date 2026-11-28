package com.apple.android.music.collection.mediaapi.fragment;

import I.C1251m;
import X.C2677d;
import kotlin.Unit;
import kotlin.coroutines.Continuation;

/* JADX INFO: renamed from: com.apple.android.music.collection.mediaapi.fragment.n0, reason: case insensitive filesystem */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
@p150gi.e(c = "com.apple.android.music.collection.mediaapi.fragment.PlaylistEditCoverFragment$CoverArtItem$2$imageModifier$2$1$1", f = "PlaylistEditCoverFragment.kt", l = {568}, m = "invokeSuspend")
public final class C3304n0 extends p150gi.i implements p308oi.p<Nj.G, Continuation<? super Unit>, Object> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public int f39224a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ C2677d f39225b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ int f39226c;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C3304n0(C2677d c2677d, int i10, Continuation continuation) {
        super(2, continuation);
        this.f39225b = c2677d;
        this.f39226c = i10;
    }

    @Override // p150gi.a
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        return new C3304n0(this.f39225b, this.f39226c, continuation);
    }

    @Override // p308oi.p
    public final Object invoke(Nj.G g10, Continuation<? super Unit> continuation) {
        return ((C3304n0) create(g10, continuation)).invokeSuspend(Unit.f62964a);
    }

    @Override // p150gi.a
    public final Object invokeSuspend(Object obj) {
        p129fi.a aVar = p129fi.a.COROUTINE_SUSPENDED;
        int i10 = this.f39224a;
        if (i10 == 0) {
            p020ai.r.b(obj);
            this.f39224a = 1;
            if (this.f39225b.f(this.f39226c, C1251m.e(0.0f, 0.0f, null, 7), this) == aVar) {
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
