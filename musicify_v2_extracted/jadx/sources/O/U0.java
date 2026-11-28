package O;

import I.C1269v0;
import kotlin.Unit;
import kotlin.coroutines.Continuation;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
@p150gi.e(c = "androidx.compose.foundation.gestures.ScrollableKt$semanticsScrollBy$2", f = "Scrollable.kt", l = {1119}, m = "invokeSuspend", v = 1)
public final class U0 extends p150gi.i implements p308oi.p<B0, Continuation<? super Unit>, Object> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public int f13891a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public /* synthetic */ Object f13892b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ m1 f13893c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final /* synthetic */ long f13894d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final /* synthetic */ kotlin.jvm.internal.C f13895e;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public U0(m1 m1Var, long j10, kotlin.jvm.internal.C c10, Continuation<? super U0> continuation) {
        super(2, continuation);
        this.f13893c = m1Var;
        this.f13894d = j10;
        this.f13895e = c10;
    }

    @Override // p150gi.a
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        U0 u9 = new U0(this.f13893c, this.f13894d, this.f13895e, continuation);
        u9.f13892b = obj;
        return u9;
    }

    @Override // p308oi.p
    public final Object invoke(B0 b10, Continuation<? super Unit> continuation) {
        return ((U0) create(b10, continuation)).invokeSuspend(Unit.f62964a);
    }

    @Override // p150gi.a
    public final Object invokeSuspend(Object obj) {
        p129fi.a aVar = p129fi.a.COROUTINE_SUSPENDED;
        int i10 = this.f13891a;
        if (i10 == 0) {
            p020ai.r.b(obj);
            B0 b10 = (B0) this.f13892b;
            m1 m1Var = this.f13893c;
            float fG = m1Var.g(this.f13894d);
            T0 t9 = new T0(this.f13895e, m1Var, b10);
            this.f13891a = 1;
            if (C1269v0.c(0.0f, fG, null, t9, this, 12) == aVar) {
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
