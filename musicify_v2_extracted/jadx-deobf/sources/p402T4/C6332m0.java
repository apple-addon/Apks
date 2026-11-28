package p402T4;

import ai.C8541r;
import fi.EnumC18475a;
import gi.AbstractC18781i;
import gi.InterfaceC18777e;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import p095E7.C1018o;
import p803oi.InterfaceC21238q;

/* JADX INFO: renamed from: T4.m0 */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
@InterfaceC18777e(m24903c = "androidx.paging.SeparatorsKt$insertEventSeparators$separatorState$1", m24904f = "Separators.kt", m24905l = {604}, m24906m = "invokeSuspend")
public final class C6332m0 extends AbstractC18781i implements InterfaceC21238q<Object, Object, Continuation<Object>, Object> {

    /* JADX INFO: renamed from: a */
    public int f21284a;

    /* JADX INFO: renamed from: b */
    public /* synthetic */ Object f21285b;

    /* JADX INFO: renamed from: c */
    public /* synthetic */ Object f21286c;

    /* JADX INFO: renamed from: d */
    public final /* synthetic */ C1018o f21287d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C6332m0(C1018o c1018o, Continuation continuation) {
        super(3, continuation);
        this.f21287d = c1018o;
    }

    @Override // p803oi.InterfaceC21238q
    public final Object invoke(Object obj, Object obj2, Continuation<Object> continuation) {
        C6332m0 c6332m0 = new C6332m0(this.f21287d, continuation);
        c6332m0.f21285b = obj;
        c6332m0.f21286c = obj2;
        return c6332m0.invokeSuspend(Unit.f64582a);
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // gi.AbstractC18773a
    public final Object invokeSuspend(Object obj) {
        EnumC18475a enumC18475a = EnumC18475a.COROUTINE_SUSPENDED;
        int i10 = this.f21284a;
        if (i10 != 0) {
            if (i10 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            C8541r.m11034b(obj);
            return obj;
        }
        C8541r.m11034b(obj);
        Object obj2 = this.f21285b;
        Object obj3 = this.f21286c;
        this.f21285b = null;
        this.f21284a = 1;
        Object objInvoke = this.f21287d.invoke(obj2, obj3, this);
        return objInvoke == enumC18475a ? enumC18475a : objInvoke;
    }
}
