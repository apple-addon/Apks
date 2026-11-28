package p293O;

import ai.C8541r;
import fi.EnumC18475a;
import gi.AbstractC18781i;
import gi.InterfaceC18777e;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import p292Nj.InterfaceC4052G;
import p803oi.InterfaceC21237p;

/* JADX INFO: renamed from: O.c1 */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
@InterfaceC18777e(m24903c = "androidx.compose.foundation.gestures.ScrollableNode$setScrollSemanticsActions$1$1", m24904f = "Scrollable.kt", m24905l = {575}, m24906m = "invokeSuspend", m24907v = 1)
public final class C4202c1 extends AbstractC18781i implements InterfaceC21237p<InterfaceC4052G, Continuation<? super Unit>, Object> {

    /* JADX INFO: renamed from: a */
    public int f14139a;

    /* JADX INFO: renamed from: b */
    public final /* synthetic */ C4196a1 f14140b;

    /* JADX INFO: renamed from: c */
    public final /* synthetic */ float f14141c;

    /* JADX INFO: renamed from: d */
    public final /* synthetic */ float f14142d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C4202c1(C4196a1 c4196a1, float f10, float f11, Continuation<? super C4202c1> continuation) {
        super(2, continuation);
        this.f14140b = c4196a1;
        this.f14141c = f10;
        this.f14142d = f11;
    }

    @Override // gi.AbstractC18773a
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        return new C4202c1(this.f14140b, this.f14141c, this.f14142d, continuation);
    }

    @Override // p803oi.InterfaceC21237p
    public final Object invoke(InterfaceC4052G interfaceC4052G, Continuation<? super Unit> continuation) {
        return ((C4202c1) create(interfaceC4052G, continuation)).invokeSuspend(Unit.f64582a);
    }

    @Override // gi.AbstractC18773a
    public final Object invokeSuspend(Object obj) {
        EnumC18475a enumC18475a = EnumC18475a.COROUTINE_SUSPENDED;
        int i10 = this.f14139a;
        if (i10 == 0) {
            C8541r.m11034b(obj);
            C4232m1 c4232m1 = this.f14140b.f14112p0;
            long jFloatToRawIntBits = (((long) Float.floatToRawIntBits(this.f14141c)) << 32) | (((long) Float.floatToRawIntBits(this.f14142d)) & 4294967295L);
            this.f14139a = 1;
            if (C4177R0.m6326a(c4232m1, jFloatToRawIntBits, this) == enumC18475a) {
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
