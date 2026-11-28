package com.apple.android.music.player;

import kotlin.Unit;
import kotlin.coroutines.Continuation;
import p060ce.C3202b;
import p060ce.C3205e;
import p060ce.C3210j;

/* JADX INFO: renamed from: com.apple.android.music.player.n0, reason: case insensitive filesystem */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
@p150gi.e(c = "com.apple.android.music.player.MediaSessionManager$endCastSession$1", f = "MediaSessionManager.kt", l = {}, m = "invokeSuspend")
public final class C3956n0 extends p150gi.i implements p308oi.p<Nj.G, Continuation<? super Unit>, Object> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ C3946m0 f47035a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ boolean f47036b;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C3956n0(C3946m0 c3946m0, boolean z10, Continuation<? super C3956n0> continuation) {
        super(2, continuation);
        this.f47035a = c3946m0;
        this.f47036b = z10;
    }

    @Override // p150gi.a
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        return new C3956n0(this.f47035a, this.f47036b, continuation);
    }

    @Override // p308oi.p
    public final Object invoke(Nj.G g10, Continuation<? super Unit> continuation) {
        return ((C3956n0) create(g10, continuation)).invokeSuspend(Unit.f62964a);
    }

    @Override // p150gi.a
    public final Object invokeSuspend(Object obj) {
        C3210j c3210jC;
        C3205e c3205eC;
        C3202b c3202b;
        C3210j c3210jC2;
        p129fi.a aVar = p129fi.a.COROUTINE_SUSPENDED;
        p020ai.r.b(obj);
        C3946m0 c3946m0 = this.f47035a;
        C3202b c3202b2 = c3946m0.f46989e;
        if (c3202b2 != null && (c3210jC = c3202b2.c()) != null && (c3205eC = c3210jC.c()) != null && c3205eC.c() && (c3202b = c3946m0.f46989e) != null && (c3210jC2 = c3202b.c()) != null) {
            c3210jC2.b(this.f47036b);
        }
        return Unit.f62964a;
    }
}
