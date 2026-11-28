package p822q0;

import ai.C8541r;
import fi.EnumC18475a;
import gi.AbstractC18781i;
import gi.InterfaceC18777e;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import p170I.C2098c;
import p170I.C2134o;
import p292Nj.InterfaceC4052G;
import p295O1.C4292f;
import p335Q.InterfaceC4708j;
import p363R6.C5033b;
import p803oi.InterfaceC21237p;

/* JADX INFO: renamed from: q0.A */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
@InterfaceC18777e(m24903c = "androidx.compose.material.DefaultButtonElevation$elevation$2$1", m24904f = "Button.kt", m24905l = {551, 560}, m24906m = "invokeSuspend", m24907v = 1)
public final class C21729A extends AbstractC18781i implements InterfaceC21237p<InterfaceC4052G, Continuation<? super Unit>, Object> {

    /* JADX INFO: renamed from: a */
    public int f70622a;

    /* JADX INFO: renamed from: b */
    public final /* synthetic */ C2098c<C4292f, C2134o> f70623b;

    /* JADX INFO: renamed from: c */
    public final /* synthetic */ float f70624c;

    /* JADX INFO: renamed from: d */
    public final /* synthetic */ InterfaceC4708j f70625d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C21729A(C2098c c2098c, float f10, C5033b c5033b, InterfaceC4708j interfaceC4708j, Continuation continuation) {
        super(2, continuation);
        this.f70623b = c2098c;
        this.f70624c = f10;
        this.f70625d = interfaceC4708j;
    }

    @Override // gi.AbstractC18773a
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        return new C21729A(this.f70623b, this.f70624c, null, this.f70625d, continuation);
    }

    @Override // p803oi.InterfaceC21237p
    public final Object invoke(InterfaceC4052G interfaceC4052G, Continuation<? super Unit> continuation) {
        return ((C21729A) create(interfaceC4052G, continuation)).invokeSuspend(Unit.f64582a);
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // gi.AbstractC18773a
    public final Object invokeSuspend(Object obj) {
        EnumC18475a enumC18475a = EnumC18475a.COROUTINE_SUSPENDED;
        int i10 = this.f70622a;
        if (i10 == 0) {
            C8541r.m11034b(obj);
            C2098c<C4292f, C2134o> c2098c = this.f70623b;
            if (!C4292f.m6472e(((C4292f) c2098c.f6784e.getValue()).f14580a, this.f70624c)) {
                float f10 = ((C4292f) c2098c.f6784e.getValue()).f14580a;
                throw null;
            }
        } else {
            if (i10 != 1 && i10 != 2) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            C8541r.m11034b(obj);
        }
        return Unit.f64582a;
    }
}
