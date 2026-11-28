package p215K2;

import ai.C8541r;
import fi.EnumC18475a;
import gi.AbstractC18781i;
import gi.InterfaceC18777e;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import p803oi.InterfaceC21238q;

/* JADX INFO: renamed from: K2.m0 */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
@InterfaceC18777e(m24903c = "androidx.datastore.core.StorageConnectionKt$readData$2", m24904f = "StorageConnection.kt", m24905l = {74}, m24906m = "invokeSuspend")
public final class C3134m0 extends AbstractC18781i implements InterfaceC21238q<InterfaceC3112b0<Object>, Boolean, Continuation<Object>, Object> {

    /* JADX INFO: renamed from: a */
    public int f10173a;

    /* JADX INFO: renamed from: b */
    public /* synthetic */ InterfaceC3112b0 f10174b;

    @Override // p803oi.InterfaceC21238q
    public final Object invoke(InterfaceC3112b0<Object> interfaceC3112b0, Boolean bool, Continuation<Object> continuation) {
        bool.getClass();
        C3134m0 c3134m0 = new C3134m0(3, continuation);
        c3134m0.f10174b = interfaceC3112b0;
        return c3134m0.invokeSuspend(Unit.f64582a);
    }

    @Override // gi.AbstractC18773a
    public final Object invokeSuspend(Object obj) {
        EnumC18475a enumC18475a = EnumC18475a.COROUTINE_SUSPENDED;
        int i10 = this.f10173a;
        if (i10 != 0) {
            if (i10 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            C8541r.m11034b(obj);
            return obj;
        }
        C8541r.m11034b(obj);
        InterfaceC3112b0 interfaceC3112b0 = this.f10174b;
        this.f10173a = 1;
        Object objMo4903d = interfaceC3112b0.mo4903d(this);
        return objMo4903d == enumC18475a ? enumC18475a : objMo4903d;
    }
}
