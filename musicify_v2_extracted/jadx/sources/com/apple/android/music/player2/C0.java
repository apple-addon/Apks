package com.apple.android.music.player2;

import I.C1231c;
import I.C1251m;
import I.C1255o;
import I.R0;
import com.apple.android.music.playback.BR;
import kotlin.Unit;
import kotlin.coroutines.Continuation;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
@p150gi.e(c = "com.apple.android.music.player2.VideoSeek10SecondsButtonKt$VideoSeek10SecondsButton$animateRotation$1$1$1", f = "VideoSeek10SecondsButton.kt", l = {42}, m = "invokeSuspend")
public final class C0 extends p150gi.i implements p308oi.p<Nj.G, Continuation<? super Unit>, Object> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public int f47196a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ C1231c<Float, C1255o> f47197b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ boolean f47198c;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C0(C1231c c1231c, Continuation continuation, boolean z10) {
        super(2, continuation);
        this.f47197b = c1231c;
        this.f47198c = z10;
    }

    @Override // p150gi.a
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        return new C0(this.f47197b, continuation, this.f47198c);
    }

    @Override // p308oi.p
    public final Object invoke(Nj.G g10, Continuation<? super Unit> continuation) {
        return ((C0) create(g10, continuation)).invokeSuspend(Unit.f62964a);
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // p150gi.a
    public final Object invokeSuspend(Object obj) {
        p129fi.a aVar = p129fi.a.COROUTINE_SUSPENDED;
        int i10 = this.f47196a;
        if (i10 == 0) {
            p020ai.r.b(obj);
            C1231c<Float, C1255o> c1231c = this.f47197b;
            Float f10 = new Float(((Number) c1231c.f6719e.getValue()).floatValue() + (this.f47198c ? BR.repeatActionAllowed : -360));
            R0 r0F = C1251m.f(500, 0, null, 6);
            this.f47196a = 1;
            if (C1231c.c(c1231c, f10, r0F, null, this, 12) == aVar) {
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
