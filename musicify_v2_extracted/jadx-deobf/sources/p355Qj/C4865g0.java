package p355Qj;

import ai.C8541r;
import fi.EnumC18475a;
import gi.AbstractC18781i;
import gi.InterfaceC18777e;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import p803oi.InterfaceC21238q;

/* JADX INFO: renamed from: Qj.g0 */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
@InterfaceC18777e(m24903c = "kotlinx.coroutines.flow.FlowKt__ZipKt$combine$1$1", m24904f = "Zip.kt", m24905l = {29, 29}, m24906m = "invokeSuspend")
public final class C4865g0 extends AbstractC18781i implements InterfaceC21238q<InterfaceC4866h<Object>, Object[], Continuation<? super Unit>, Object> {

    /* JADX INFO: renamed from: a */
    public int f16311a;

    /* JADX INFO: renamed from: b */
    public /* synthetic */ InterfaceC4866h f16312b;

    /* JADX INFO: renamed from: c */
    public /* synthetic */ Object[] f16313c;

    /* JADX INFO: renamed from: d */
    public final /* synthetic */ AbstractC18781i f16314d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    public C4865g0(InterfaceC21238q<Object, Object, ? super Continuation<Object>, ? extends Object> interfaceC21238q, Continuation<? super C4865g0> continuation) {
        super(3, continuation);
        this.f16314d = (AbstractC18781i) interfaceC21238q;
    }

    /* JADX WARN: Type inference failed for: r1v1, types: [gi.i, oi.q] */
    @Override // p803oi.InterfaceC21238q
    public final Object invoke(InterfaceC4866h<Object> interfaceC4866h, Object[] objArr, Continuation<? super Unit> continuation) {
        C4865g0 c4865g0 = new C4865g0(this.f16314d, continuation);
        c4865g0.f16312b = interfaceC4866h;
        c4865g0.f16313c = objArr;
        return c4865g0.invokeSuspend(Unit.f64582a);
    }

    /* JADX WARN: Code restructure failed: missing block: B:14:0x0040, code lost:
    
        if (r1.emit(r6, r5) == r0) goto L15;
     */
    /* JADX WARN: Type inference failed for: r3v1, types: [gi.i, oi.q] */
    @Override // gi.AbstractC18773a
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object invokeSuspend(Object obj) {
        InterfaceC4866h interfaceC4866h;
        EnumC18475a enumC18475a = EnumC18475a.COROUTINE_SUSPENDED;
        int i10 = this.f16311a;
        if (i10 != 0) {
            if (i10 == 1) {
                interfaceC4866h = this.f16312b;
                C8541r.m11034b(obj);
            } else {
                if (i10 != 2) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                C8541r.m11034b(obj);
            }
            return Unit.f64582a;
        }
        C8541r.m11034b(obj);
        interfaceC4866h = this.f16312b;
        Object[] objArr = this.f16313c;
        Object obj2 = objArr[0];
        Object obj3 = objArr[1];
        this.f16312b = interfaceC4866h;
        this.f16311a = 1;
        obj = this.f16314d.invoke(obj2, obj3, this);
        if (obj != enumC18475a) {
        }
        return enumC18475a;
        this.f16312b = null;
        this.f16311a = 2;
    }
}
