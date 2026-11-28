package Sb;

import O.C1756j;
import O.C1768p;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import p506z0.InterfaceC7000t0;

/* JADX INFO: renamed from: Sb.q4, reason: case insensitive filesystem */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes3.dex */
@p150gi.e(c = "com.apple.android.music.ui.component.SwipeToRevealKt$SwipeToReveal$1$1", f = "SwipeToReveal.kt", l = {104}, m = "invokeSuspend")
public final class C2269q4 extends p150gi.i implements p308oi.p<Nj.G, Continuation<? super Unit>, Object> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public int f20409a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ C1768p<C4> f20410b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ InterfaceC7000t0<Boolean> f20411c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final /* synthetic */ InterfaceC7000t0<Boolean> f20412d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C2269q4(C1768p<C4> c1768p, InterfaceC7000t0<Boolean> interfaceC7000t0, InterfaceC7000t0<Boolean> interfaceC7000t1, Continuation<? super C2269q4> continuation) {
        super(2, continuation);
        this.f20410b = c1768p;
        this.f20411c = interfaceC7000t0;
        this.f20412d = interfaceC7000t1;
    }

    @Override // p150gi.a
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        return new C2269q4(this.f20410b, this.f20411c, this.f20412d, continuation);
    }

    @Override // p308oi.p
    public final Object invoke(Nj.G g10, Continuation<? super Unit> continuation) {
        return ((C2269q4) create(g10, continuation)).invokeSuspend(Unit.f62964a);
    }

    @Override // p150gi.a
    public final Object invokeSuspend(Object obj) {
        Object obj2 = p129fi.a.COROUTINE_SUSPENDED;
        int i10 = this.f20409a;
        if (i10 == 0) {
            p020ai.r.b(obj);
            if (!this.f20411c.getValue().booleanValue()) {
                C4 c10 = C4.Neutral;
                this.f20409a = 1;
                C1756j c1756j = new C1756j(4, null);
                Object objA = this.f20410b.a(c10, K.O0.Default, c1756j, this);
                if (objA != obj2) {
                    objA = Unit.f62964a;
                }
                if (objA == obj2) {
                    return obj2;
                }
            }
            return Unit.f62964a;
        }
        if (i10 != 1) {
            throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
        }
        p020ai.r.b(obj);
        this.f20412d.setValue(Boolean.FALSE);
        return Unit.f62964a;
    }
}
