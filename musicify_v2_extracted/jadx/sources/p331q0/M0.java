package p331q0;

import I.C1231c;
import I.C1255o;
import I.R0;
import Nj.G;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import p020ai.r;
import p129fi.a;
import p150gi.e;
import p150gi.i;
import p308oi.p;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
@e(c = "androidx.compose.material.SnackbarHostKt$animatedScale$1$1", f = "SnackbarHost.kt", l = {354}, m = "invokeSuspend", v = 1)
public final class M0 extends i implements p<G, Continuation<? super Unit>, Object> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public int f68985a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ C1231c<Float, C1255o> f68986b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ boolean f68987c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final /* synthetic */ R0 f68988d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public M0(C1231c c1231c, boolean z10, R0 r10, Continuation continuation) {
        super(2, continuation);
        this.f68986b = c1231c;
        this.f68987c = z10;
        this.f68988d = r10;
    }

    @Override // p150gi.a
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        return new M0(this.f68986b, this.f68987c, this.f68988d, continuation);
    }

    @Override // p308oi.p
    public final Object invoke(G g10, Continuation<? super Unit> continuation) {
        return ((M0) create(g10, continuation)).invokeSuspend(Unit.f62964a);
    }

    @Override // p150gi.a
    public final Object invokeSuspend(Object obj) {
        a aVar = a.COROUTINE_SUSPENDED;
        int i10 = this.f68985a;
        if (i10 == 0) {
            r.b(obj);
            Float f10 = new Float(this.f68987c ? 1.0f : 0.8f);
            this.f68985a = 1;
            if (C1231c.c(this.f68986b, f10, this.f68988d, null, this, 12) == aVar) {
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
