package p808p1;

import ai.C8541r;
import fi.EnumC18475a;
import gi.AbstractC18781i;
import gi.InterfaceC18777e;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import p379S1.C5714q;
import p803oi.InterfaceC21233l;
import p984z0.C25602m0;

/* JADX INFO: renamed from: p1.E0 */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
@InterfaceC18777e(m24903c = "androidx.compose.ui.platform.InfiniteAnimationPolicyKt$withInfiniteAnimationFrameNanos$2", m24904f = "InfiniteAnimationPolicy.kt", m24905l = {66}, m24906m = "invokeSuspend", m24907v = 1)
public final class C21386E0 extends AbstractC18781i implements InterfaceC21233l<Continuation<Object>, Object> {

    /* JADX INFO: renamed from: a */
    public int f69472a;

    /* JADX INFO: renamed from: b */
    public final /* synthetic */ C5714q.a f69473b;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C21386E0(C5714q.a aVar, Continuation continuation) {
        super(1, continuation);
        this.f69473b = aVar;
    }

    @Override // gi.AbstractC18773a
    public final Continuation<Unit> create(Continuation<?> continuation) {
        return new C21386E0(this.f69473b, continuation);
    }

    @Override // p803oi.InterfaceC21233l
    public final Object invoke(Continuation<Object> continuation) {
        return ((C21386E0) create(continuation)).invokeSuspend(Unit.f64582a);
    }

    @Override // gi.AbstractC18773a
    public final Object invokeSuspend(Object obj) {
        EnumC18475a enumC18475a = EnumC18475a.COROUTINE_SUSPENDED;
        int i10 = this.f69472a;
        if (i10 != 0) {
            if (i10 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            C8541r.m11034b(obj);
            return obj;
        }
        C8541r.m11034b(obj);
        this.f69472a = 1;
        Object objMo25628o = C25602m0.m31793a(getContext()).mo25628o(this.f69473b, this);
        return objMo25628o == enumC18475a ? enumC18475a : objMo25628o;
    }
}
