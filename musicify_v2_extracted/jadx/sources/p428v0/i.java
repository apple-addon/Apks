package p428v0;

import I.C1231c;
import I.R0;
import Nj.G;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import p020ai.r;
import p129fi.a;
import p150gi.e;
import p308oi.p;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
@e(c = "androidx.compose.material.ripple.StateLayer$handleInteraction$1", f = "Ripple.kt", l = {480}, m = "invokeSuspend", v = 1)
public final class i extends p150gi.i implements p<G, Continuation<? super Unit>, Object> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public int f77132a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ k f77133b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ float f77134c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final /* synthetic */ R0 f77135d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public i(k kVar, float f10, R0 r10, Continuation continuation) {
        super(2, continuation);
        this.f77133b = kVar;
        this.f77134c = f10;
        this.f77135d = r10;
    }

    @Override // p150gi.a
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        return new i(this.f77133b, this.f77134c, this.f77135d, continuation);
    }

    @Override // p308oi.p
    public final Object invoke(G g10, Continuation<? super Unit> continuation) {
        return ((i) create(g10, continuation)).invokeSuspend(Unit.f62964a);
    }

    @Override // p150gi.a
    public final Object invokeSuspend(Object obj) {
        a aVar = a.COROUTINE_SUSPENDED;
        int i10 = this.f77132a;
        if (i10 == 0) {
            r.b(obj);
            k kVar = this.f77133b;
            Float f10 = new Float(this.f77134c);
            this.f77132a = 1;
            if (C1231c.c(kVar.f77141c, f10, this.f77135d, null, this, 12) == aVar) {
                return aVar;
            }
        } else {
            if (i10 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            r.b(obj);
        }
        return Unit.f62964a;
    }
}
