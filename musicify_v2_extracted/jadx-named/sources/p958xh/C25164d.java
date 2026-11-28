package p958xh;

import ai.C8541r;
import com.google.android.gms.internal.measurement.C17167h0;
import fi.EnumC18475a;
import gi.AbstractC18781i;
import gi.InterfaceC18777e;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import p292Nj.InterfaceC4052G;
import p803oi.InterfaceC21237p;

/* JADX INFO: renamed from: xh.d */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
@InterfaceC18777e(m24903c = "io.morfly.compose.bottomsheet.material3.AnchoredDraggableExtensionsKt$updateAnchorsAnimated$1", m24904f = "AnchoredDraggableExtensions.kt", m24905l = {48}, m24906m = "invokeSuspend")
public final class C25164d extends AbstractC18781i implements InterfaceC21237p<InterfaceC4052G, Continuation<? super Unit>, Object> {

    /* JADX INFO: renamed from: a */
    public int f85858a;

    /* JADX INFO: renamed from: b */
    public final /* synthetic */ C25175o<Object> f85859b;

    /* JADX INFO: renamed from: c */
    public final /* synthetic */ Object f85860c;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C25164d(C25175o<Object> c25175o, Object obj, Continuation<? super C25164d> continuation) {
        super(2, continuation);
        this.f85859b = c25175o;
        this.f85860c = obj;
    }

    @Override // gi.AbstractC18773a
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        return new C25164d(this.f85859b, this.f85860c, continuation);
    }

    @Override // p803oi.InterfaceC21237p
    public final Object invoke(InterfaceC4052G interfaceC4052G, Continuation<? super Unit> continuation) {
        return ((C25164d) create(interfaceC4052G, continuation)).invokeSuspend(Unit.f64582a);
    }

    @Override // gi.AbstractC18773a
    public final Object invokeSuspend(Object obj) {
        EnumC18475a enumC18475a = EnumC18475a.COROUTINE_SUSPENDED;
        int i10 = this.f85858a;
        if (i10 == 0) {
            C8541r.m11034b(obj);
            this.f85858a = 1;
            Object obj2 = this.f85860c;
            C25175o<Object> c25175o = this.f85859b;
            if (C17167h0.m21475c(c25175o, obj2, c25175o.f85934k.mo31756a(), this) == enumC18475a) {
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
