package p822q0;

import ai.C8541r;
import fi.EnumC18475a;
import gi.AbstractC18781i;
import gi.InterfaceC18777e;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import p170I.C2075R0;
import p170I.C2098c;
import p170I.C2134o;
import p292Nj.InterfaceC4052G;
import p803oi.InterfaceC21237p;

/* JADX INFO: renamed from: q0.M0 */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
@InterfaceC18777e(m24903c = "androidx.compose.material.SnackbarHostKt$animatedScale$1$1", m24904f = "SnackbarHost.kt", m24905l = {354}, m24906m = "invokeSuspend", m24907v = 1)
public final class C21754M0 extends AbstractC18781i implements InterfaceC21237p<InterfaceC4052G, Continuation<? super Unit>, Object> {

    /* JADX INFO: renamed from: a */
    public int f70682a;

    /* JADX INFO: renamed from: b */
    public final /* synthetic */ C2098c<Float, C2134o> f70683b;

    /* JADX INFO: renamed from: c */
    public final /* synthetic */ boolean f70684c;

    /* JADX INFO: renamed from: d */
    public final /* synthetic */ C2075R0 f70685d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C21754M0(C2098c c2098c, boolean z10, C2075R0 c2075r0, Continuation continuation) {
        super(2, continuation);
        this.f70683b = c2098c;
        this.f70684c = z10;
        this.f70685d = c2075r0;
    }

    @Override // gi.AbstractC18773a
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        return new C21754M0(this.f70683b, this.f70684c, this.f70685d, continuation);
    }

    @Override // p803oi.InterfaceC21237p
    public final Object invoke(InterfaceC4052G interfaceC4052G, Continuation<? super Unit> continuation) {
        return ((C21754M0) create(interfaceC4052G, continuation)).invokeSuspend(Unit.f64582a);
    }

    @Override // gi.AbstractC18773a
    public final Object invokeSuspend(Object obj) {
        EnumC18475a enumC18475a = EnumC18475a.COROUTINE_SUSPENDED;
        int i10 = this.f70682a;
        if (i10 == 0) {
            C8541r.m11034b(obj);
            Float f10 = new Float(this.f70684c ? 1.0f : 0.8f);
            this.f70682a = 1;
            if (C2098c.m3480c(this.f70683b, f10, this.f70685d, null, this, 12) == enumC18475a) {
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
