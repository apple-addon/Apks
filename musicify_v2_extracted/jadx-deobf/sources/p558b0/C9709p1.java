package p558b0;

import ai.C8541r;
import fi.EnumC18475a;
import gi.AbstractC18781i;
import gi.InterfaceC18777e;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import p292Nj.C4054H;
import p292Nj.InterfaceC4052G;
import p740l0.C20000C;
import p740l0.C20002D;
import p803oi.InterfaceC21237p;

/* JADX INFO: renamed from: b0.p1 */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
@InterfaceC18777e(m24903c = "androidx.compose.foundation.text.TextFieldCursorKt$cursor$1$1$1", m24904f = "TextFieldCursor.kt", m24905l = {60}, m24906m = "invokeSuspend", m24907v = 1)
public final class C9709p1 extends AbstractC18781i implements InterfaceC21237p<InterfaceC4052G, Continuation<? super Unit>, Object> {

    /* JADX INFO: renamed from: a */
    public int f35165a;

    /* JADX INFO: renamed from: b */
    public final /* synthetic */ C20002D f35166b;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C9709p1(C20002D c20002d, Continuation<? super C9709p1> continuation) {
        super(2, continuation);
        this.f35166b = c20002d;
    }

    @Override // gi.AbstractC18773a
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        return new C9709p1(this.f35166b, continuation);
    }

    @Override // p803oi.InterfaceC21237p
    public final Object invoke(InterfaceC4052G interfaceC4052G, Continuation<? super Unit> continuation) {
        return ((C9709p1) create(interfaceC4052G, continuation)).invokeSuspend(Unit.f64582a);
    }

    @Override // gi.AbstractC18773a
    public final Object invokeSuspend(Object obj) {
        Object obj2 = EnumC18475a.COROUTINE_SUSPENDED;
        int i10 = this.f35165a;
        if (i10 == 0) {
            C8541r.m11034b(obj);
            this.f35165a = 1;
            C20002D c20002d = this.f35166b;
            c20002d.getClass();
            Object objM6146e = C4054H.m6146e(new C20000C(c20002d, null), this);
            if (objM6146e != obj2) {
                objM6146e = Unit.f64582a;
            }
            if (objM6146e == obj2) {
                return obj2;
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
