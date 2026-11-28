package p064Ck;

import ai.C8541r;
import fi.EnumC18475a;
import gi.AbstractC18781i;
import gi.InterfaceC18777e;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import p292Nj.InterfaceC4052G;
import p295O1.C4298l;
import p419U0.C6543c;
import p803oi.InterfaceC21237p;
import p984z0.InterfaceC25623t0;

/* JADX INFO: renamed from: Ck.s */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
@InterfaceC18777e(m24903c = "sh.calvin.reorderable.ReorderableCollectionItemScopeImpl$draggableHandle$1$2$1$1", m24904f = "ReorderableLazyCollection.kt", m24905l = {760}, m24906m = "invokeSuspend")
public final class C0714s extends AbstractC18781i implements InterfaceC21237p<InterfaceC4052G, Continuation<? super Unit>, Object> {

    /* JADX INFO: renamed from: a */
    public int f2395a;

    /* JADX INFO: renamed from: b */
    public final /* synthetic */ C0716t f2396b;

    /* JADX INFO: renamed from: c */
    public final /* synthetic */ InterfaceC25623t0<C6543c> f2397c;

    /* JADX INFO: renamed from: d */
    public final /* synthetic */ InterfaceC25623t0<C4298l> f2398d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C0714s(C0716t c0716t, InterfaceC25623t0<C6543c> interfaceC25623t0, InterfaceC25623t0<C4298l> interfaceC25623t1, Continuation<? super C0714s> continuation) {
        super(2, continuation);
        this.f2396b = c0716t;
        this.f2397c = interfaceC25623t0;
        this.f2398d = interfaceC25623t1;
    }

    @Override // gi.AbstractC18773a
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        return new C0714s(this.f2396b, this.f2397c, this.f2398d, continuation);
    }

    @Override // p803oi.InterfaceC21237p
    public final Object invoke(InterfaceC4052G interfaceC4052G, Continuation<? super Unit> continuation) {
        return ((C0714s) create(interfaceC4052G, continuation)).invokeSuspend(Unit.f64582a);
    }

    @Override // gi.AbstractC18773a
    public final Object invokeSuspend(Object obj) {
        EnumC18475a enumC18475a = EnumC18475a.COROUTINE_SUSPENDED;
        int i10 = this.f2395a;
        if (i10 == 0) {
            C8541r.m11034b(obj);
            long j10 = this.f2397c.getValue().f22019a;
            C0716t c0716t = this.f2396b;
            long jM8815e = C6543c.m8815e(j10, ((C6543c) c0716t.f2403c.invoke()).f22019a);
            float fIntBitsToFloat = Float.intBitsToFloat((int) (jM8815e >> 32));
            InterfaceC25623t0<C4298l> interfaceC25623t0 = this.f2398d;
            float f10 = (((int) (interfaceC25623t0.getValue().f14589a >> 32)) / 2.0f) + fIntBitsToFloat;
            float fIntBitsToFloat2 = (((int) (interfaceC25623t0.getValue().f14589a & 4294967295L)) / 2.0f) + Float.intBitsToFloat((int) (jM8815e & 4294967295L));
            long jFloatToRawIntBits = Float.floatToRawIntBits(f10);
            long jFloatToRawIntBits2 = ((long) Float.floatToRawIntBits(fIntBitsToFloat2)) & 4294967295L;
            Object obj2 = c0716t.f2402b;
            this.f2395a = 1;
            if (c0716t.f2401a.m1259g(obj2, jFloatToRawIntBits2 | (jFloatToRawIntBits << 32), this) == enumC18475a) {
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
