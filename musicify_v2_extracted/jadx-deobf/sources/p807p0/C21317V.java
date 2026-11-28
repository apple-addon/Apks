package p807p0;

import ai.C8541r;
import fi.EnumC18475a;
import gi.AbstractC18781i;
import gi.InterfaceC18777e;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import p170I.C2098c;
import p170I.C2126l0;
import p170I.C2137p;
import p292Nj.InterfaceC4052G;
import p419U0.C6543c;
import p803oi.InterfaceC21237p;

/* JADX INFO: renamed from: p0.V */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
@InterfaceC18777e(m24903c = "androidx.compose.foundation.text.selection.SelectionMagnifierKt$rememberAnimatedMagnifierPosition$1$1$2$1", m24904f = "SelectionMagnifier.kt", m24905l = {96}, m24906m = "invokeSuspend", m24907v = 1)
public final class C21317V extends AbstractC18781i implements InterfaceC21237p<InterfaceC4052G, Continuation<? super Unit>, Object> {

    /* JADX INFO: renamed from: a */
    public int f69239a;

    /* JADX INFO: renamed from: b */
    public final /* synthetic */ C2098c<C6543c, C2137p> f69240b;

    /* JADX INFO: renamed from: c */
    public final /* synthetic */ long f69241c;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C21317V(C2098c<C6543c, C2137p> c2098c, long j10, Continuation<? super C21317V> continuation) {
        super(2, continuation);
        this.f69240b = c2098c;
        this.f69241c = j10;
    }

    @Override // gi.AbstractC18773a
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        return new C21317V(this.f69240b, this.f69241c, continuation);
    }

    @Override // p803oi.InterfaceC21237p
    public final Object invoke(InterfaceC4052G interfaceC4052G, Continuation<? super Unit> continuation) {
        return ((C21317V) create(interfaceC4052G, continuation)).invokeSuspend(Unit.f64582a);
    }

    @Override // gi.AbstractC18773a
    public final Object invokeSuspend(Object obj) {
        EnumC18475a enumC18475a = EnumC18475a.COROUTINE_SUSPENDED;
        int i10 = this.f69239a;
        if (i10 == 0) {
            C8541r.m11034b(obj);
            C6543c c6543c = new C6543c(this.f69241c);
            C2126l0<C6543c> c2126l0 = C21319X.f69251d;
            this.f69239a = 1;
            if (C2098c.m3480c(this.f69240b, c6543c, c2126l0, null, this, 12) == enumC18475a) {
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
