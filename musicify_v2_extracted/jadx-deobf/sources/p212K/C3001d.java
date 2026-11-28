package p212K;

import ai.C8541r;
import fi.EnumC18475a;
import gi.AbstractC18781i;
import gi.InterfaceC18777e;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import p292Nj.InterfaceC4052G;
import p335Q.C4705g;
import p335Q.InterfaceC4709k;
import p803oi.InterfaceC21237p;

/* JADX INFO: renamed from: K.d */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
@InterfaceC18777e(m24903c = "androidx.compose.foundation.AbstractClickableNode$emitHoverEnter$1$1", m24904f = "Clickable.kt", m24905l = {1785}, m24906m = "invokeSuspend", m24907v = 1)
public final class C3001d extends AbstractC18781i implements InterfaceC21237p<InterfaceC4052G, Continuation<? super Unit>, Object> {

    /* JADX INFO: renamed from: a */
    public int f9751a;

    /* JADX INFO: renamed from: b */
    public final /* synthetic */ InterfaceC4709k f9752b;

    /* JADX INFO: renamed from: c */
    public final /* synthetic */ C4705g f9753c;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C3001d(InterfaceC4709k interfaceC4709k, C4705g c4705g, Continuation<? super C3001d> continuation) {
        super(2, continuation);
        this.f9752b = interfaceC4709k;
        this.f9753c = c4705g;
    }

    @Override // gi.AbstractC18773a
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        return new C3001d(this.f9752b, this.f9753c, continuation);
    }

    @Override // p803oi.InterfaceC21237p
    public final Object invoke(InterfaceC4052G interfaceC4052G, Continuation<? super Unit> continuation) {
        return ((C3001d) create(interfaceC4052G, continuation)).invokeSuspend(Unit.f64582a);
    }

    @Override // gi.AbstractC18773a
    public final Object invokeSuspend(Object obj) {
        EnumC18475a enumC18475a = EnumC18475a.COROUTINE_SUSPENDED;
        int i10 = this.f9751a;
        if (i10 == 0) {
            C8541r.m11034b(obj);
            this.f9751a = 1;
            if (this.f9752b.mo6986b(this.f9753c, this) == enumC18475a) {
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
