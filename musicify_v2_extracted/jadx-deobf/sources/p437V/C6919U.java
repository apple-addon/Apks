package p437V;

import ai.C8541r;
import fi.EnumC18475a;
import gi.AbstractC18781i;
import gi.InterfaceC18777e;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import p234L0.C3428u;
import p293O.InterfaceC4172O0;
import p295O1.InterfaceC4289c;
import p457W.C7341n0;
import p803oi.InterfaceC21237p;
import p984z0.C25512C0;

/* JADX INFO: renamed from: V.U */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
@InterfaceC18777e(m24903c = "androidx.compose.foundation.lazy.grid.LazyGridState$animateScrollToItem$2", m24904f = "LazyGridState.kt", m24905l = {615}, m24906m = "invokeSuspend", m24907v = 1)
public final class C6919U extends AbstractC18781i implements InterfaceC21237p<InterfaceC4172O0, Continuation<? super Unit>, Object> {

    /* JADX INFO: renamed from: a */
    public int f23364a;

    /* JADX INFO: renamed from: b */
    public /* synthetic */ Object f23365b;

    /* JADX INFO: renamed from: c */
    public final /* synthetic */ C6924Z f23366c;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C6919U(C6924Z c6924z, Continuation continuation) {
        super(2, continuation);
        this.f23366c = c6924z;
    }

    @Override // gi.AbstractC18773a
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        C6919U c6919u = new C6919U(this.f23366c, continuation);
        c6919u.f23365b = obj;
        return c6919u;
    }

    @Override // p803oi.InterfaceC21237p
    public final Object invoke(InterfaceC4172O0 interfaceC4172O0, Continuation<? super Unit> continuation) {
        return ((C6919U) create(interfaceC4172O0, continuation)).invokeSuspend(Unit.f64582a);
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // gi.AbstractC18773a
    public final Object invokeSuspend(Object obj) {
        EnumC18475a enumC18475a = EnumC18475a.COROUTINE_SUSPENDED;
        int i10 = this.f23364a;
        if (i10 == 0) {
            C8541r.m11034b(obj);
            InterfaceC4172O0 interfaceC4172O0 = (InterfaceC4172O0) this.f23365b;
            C6924Z c6924z = this.f23366c;
            C6914O c6914o = new C6914O(interfaceC4172O0, c6924z);
            C3428u c3428u = C6924Z.f23375w;
            C25512C0 c25512c0 = c6924z.f23380e;
            int i11 = ((C6907H) c25512c0.getValue()).f23291j * 100;
            InterfaceC4289c interfaceC4289c = ((C6907H) c25512c0.getValue()).f23290i;
            this.f23364a = 1;
            if (C7341n0.m9786a(c6914o, 0, i11, interfaceC4289c, this) == enumC18475a) {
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
