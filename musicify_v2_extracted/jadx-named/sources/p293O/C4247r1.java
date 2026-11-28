package p293O;

import ai.C8541r;
import fi.EnumC18475a;
import gi.AbstractC18781i;
import gi.InterfaceC18777e;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import p292Nj.InterfaceC4052G;
import p292Nj.InterfaceC4124r0;
import p803oi.InterfaceC21237p;

/* JADX INFO: renamed from: O.r1 */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
@InterfaceC18777e(m24903c = "androidx.compose.foundation.gestures.TapGestureDetectorKt$launchAwaitingReset$1", m24904f = "TapGestureDetector.kt", m24905l = {498, 500}, m24906m = "invokeSuspend", m24907v = 1)
public final class C4247r1 extends AbstractC18781i implements InterfaceC21237p<InterfaceC4052G, Continuation<? super Unit>, Object> {

    /* JADX INFO: renamed from: a */
    public int f14407a;

    /* JADX INFO: renamed from: b */
    public /* synthetic */ Object f14408b;

    /* JADX INFO: renamed from: c */
    public final /* synthetic */ InterfaceC4124r0 f14409c;

    /* JADX INFO: renamed from: d */
    public final /* synthetic */ AbstractC18781i f14410d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    public C4247r1(InterfaceC4124r0 interfaceC4124r0, InterfaceC21237p<? super InterfaceC4052G, ? super Continuation<? super Unit>, ? extends Object> interfaceC21237p, Continuation<? super C4247r1> continuation) {
        super(2, continuation);
        this.f14409c = interfaceC4124r0;
        this.f14410d = (AbstractC18781i) interfaceC21237p;
    }

    /* JADX WARN: Type inference failed for: r1v0, types: [gi.i, oi.p] */
    @Override // gi.AbstractC18773a
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        C4247r1 c4247r1 = new C4247r1(this.f14409c, this.f14410d, continuation);
        c4247r1.f14408b = obj;
        return c4247r1;
    }

    @Override // p803oi.InterfaceC21237p
    public final Object invoke(InterfaceC4052G interfaceC4052G, Continuation<? super Unit> continuation) {
        return ((C4247r1) create(interfaceC4052G, continuation)).invokeSuspend(Unit.f64582a);
    }

    /* JADX WARN: Code restructure failed: missing block: B:14:0x0040, code lost:
    
        if (r4.f14410d.invoke(r1, r4) == r0) goto L15;
     */
    /* JADX WARN: Type inference failed for: r5v5, types: [gi.i, oi.p] */
    @Override // gi.AbstractC18773a
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object invokeSuspend(Object obj) {
        InterfaceC4052G interfaceC4052G;
        EnumC18475a enumC18475a = EnumC18475a.COROUTINE_SUSPENDED;
        int i10 = this.f14407a;
        if (i10 == 0) {
            C8541r.m11034b(obj);
            interfaceC4052G = (InterfaceC4052G) this.f14408b;
            this.f14408b = interfaceC4052G;
            this.f14407a = 1;
            if (this.f14409c.mo6130L(this) != enumC18475a) {
            }
            return enumC18475a;
        }
        if (i10 == 1) {
            interfaceC4052G = (InterfaceC4052G) this.f14408b;
            C8541r.m11034b(obj);
        } else {
            if (i10 != 2) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            C8541r.m11034b(obj);
        }
        return Unit.f64582a;
        this.f14408b = null;
        this.f14407a = 2;
    }
}
