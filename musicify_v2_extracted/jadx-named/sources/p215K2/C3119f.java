package p215K2;

import ai.C8541r;
import fi.EnumC18475a;
import gi.AbstractC18781i;
import gi.InterfaceC18777e;
import java.util.List;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import p149Gj.C1710a;
import p803oi.InterfaceC21237p;

/* JADX INFO: renamed from: K2.f */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
@InterfaceC18777e(m24903c = "androidx.datastore.core.DataMigrationInitializer$Companion$getInitializer$1", m24904f = "DataMigrationInitializer.kt", m24905l = {33}, m24906m = "invokeSuspend")
public final class C3119f extends AbstractC18781i implements InterfaceC21237p<InterfaceC3106X<Object>, Continuation<? super Unit>, Object> {

    /* JADX INFO: renamed from: a */
    public int f10097a;

    /* JADX INFO: renamed from: b */
    public /* synthetic */ Object f10098b;

    /* JADX INFO: renamed from: c */
    public final /* synthetic */ List<InterfaceC3117e<Object>> f10099c;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    public C3119f(List<? extends InterfaceC3117e<Object>> list, Continuation<? super C3119f> continuation) {
        super(2, continuation);
        this.f10099c = list;
    }

    @Override // gi.AbstractC18773a
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        C3119f c3119f = new C3119f(this.f10099c, continuation);
        c3119f.f10098b = obj;
        return c3119f;
    }

    @Override // p803oi.InterfaceC21237p
    public final Object invoke(InterfaceC3106X<Object> interfaceC3106X, Continuation<? super Unit> continuation) {
        return ((C3119f) create(interfaceC3106X, continuation)).invokeSuspend(Unit.f64582a);
    }

    @Override // gi.AbstractC18773a
    public final Object invokeSuspend(Object obj) {
        EnumC18475a enumC18475a = EnumC18475a.COROUTINE_SUSPENDED;
        int i10 = this.f10097a;
        if (i10 == 0) {
            C8541r.m11034b(obj);
            InterfaceC3106X interfaceC3106X = (InterfaceC3106X) this.f10098b;
            this.f10097a = 1;
            if (C1710a.m2891e(this.f10099c, interfaceC3106X, this) == enumC18475a) {
                return enumC18475a;
            }
        } else {
            if (i10 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            C8541r.m11034b(obj);
        }
        return Unit.f64582a;
    }
}
