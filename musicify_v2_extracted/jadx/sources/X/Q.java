package X;

import I.C1269v0;
import I.InterfaceC1249l;
import O.O0;
import Ta.c0;
import kotlin.Unit;
import kotlin.coroutines.Continuation;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
@p150gi.e(c = "androidx.compose.foundation.pager.PagerState$animateScrollToPage$3", f = "PagerState.kt", l = {672}, m = "invokeSuspend", v = 1)
public final class Q extends p150gi.i implements p308oi.p<O0, Continuation<? super Unit>, Object> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public int f25214a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public /* synthetic */ Object f25215b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ U f25216c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final /* synthetic */ int f25217d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final /* synthetic */ float f25218e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final /* synthetic */ InterfaceC1249l<Float> f25219f;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public Q(U u9, int i10, float f10, InterfaceC1249l<Float> interfaceC1249l, Continuation<? super Q> continuation) {
        super(2, continuation);
        this.f25216c = u9;
        this.f25217d = i10;
        this.f25218e = f10;
        this.f25219f = interfaceC1249l;
    }

    @Override // p150gi.a
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        Q q2 = new Q(this.f25216c, this.f25217d, this.f25218e, this.f25219f, continuation);
        q2.f25215b = obj;
        return q2;
    }

    @Override // p308oi.p
    public final Object invoke(O0 o10, Continuation<? super Unit> continuation) {
        return ((Q) create(o10, continuation)).invokeSuspend(Unit.f62964a);
    }

    @Override // p150gi.a
    public final Object invokeSuspend(Object obj) {
        int i10;
        Object obj2 = p129fi.a.COROUTINE_SUSPENDED;
        int i11 = this.f25214a;
        if (i11 == 0) {
            p020ai.r.b(obj);
            O0 o10 = (O0) this.f25215b;
            U u9 = this.f25216c;
            N n10 = new N(o10, u9);
            this.f25214a = 1;
            float f10 = X.f25267a;
            int i12 = this.f25217d;
            u9.f25249s.f(u9.k(new Integer(i12).intValue()));
            Unit unit = Unit.f62964a;
            boolean z10 = i12 > u9.f25236e;
            int iA = (n10.a() - u9.f25236e) + 1;
            if (((z10 && i12 > n10.a()) || (!z10 && i12 < u9.f25236e)) && Math.abs(i12 - u9.f25236e) >= 3) {
                if (z10) {
                    i10 = i12 - iA;
                    int i13 = u9.f25236e;
                    if (i10 < i13) {
                        i10 = i13;
                    }
                } else {
                    int i14 = iA + i12;
                    i10 = u9.f25236e;
                    if (i14 <= i10) {
                        i10 = i14;
                    }
                }
                n10.d(i10);
            }
            Object objC = C1269v0.c(0.0f, n10.b(i12) + this.f25218e, this.f25219f, new c0(new kotlin.jvm.internal.C(), n10), this, 4);
            if (objC != obj2) {
                objC = Unit.f62964a;
            }
            if (objC == obj2) {
                return obj2;
            }
        } else {
            if (i11 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            p020ai.r.b(obj);
        }
        return Unit.f62964a;
    }
}
