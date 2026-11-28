package p150H;

import ai.C8541r;
import fi.EnumC18475a;
import gi.AbstractC18781i;
import gi.InterfaceC18777e;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.jvm.internal.AbstractC19983n;
import p048C4.C0558f;
import p170I.C2046C0;
import p355Qj.C4877m0;
import p355Qj.InterfaceC4866h;
import p803oi.InterfaceC21222a;
import p803oi.InterfaceC21237p;
import p984z0.InterfaceC25539M0;
import p984z0.InterfaceC25623t0;

/* JADX INFO: renamed from: H.C */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
@InterfaceC18777e(m24903c = "androidx.compose.animation.AnimatedVisibilityKt$AnimatedEnterExitImpl$shouldDisposeAfterExit$2$1", m24904f = "AnimatedVisibility.kt", m24905l = {736}, m24906m = "invokeSuspend", m24907v = 1)
public final class C1740C extends AbstractC18781i implements InterfaceC21237p<InterfaceC25539M0<Boolean>, Continuation<? super Unit>, Object> {

    /* JADX INFO: renamed from: a */
    public int f5635a;

    /* JADX INFO: renamed from: b */
    public /* synthetic */ Object f5636b;

    /* JADX INFO: renamed from: c */
    public final /* synthetic */ C2046C0<EnumC1818m0> f5637c;

    /* JADX INFO: renamed from: d */
    public final /* synthetic */ InterfaceC25623t0 f5638d;

    /* JADX INFO: renamed from: H.C$a */
    /* JADX INFO: compiled from: MusicApp */
    public static final class a extends AbstractC19983n implements InterfaceC21222a<Boolean> {

        /* JADX INFO: renamed from: a */
        public final /* synthetic */ C2046C0<EnumC1818m0> f5639a;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public a(C2046C0<EnumC1818m0> c2046c0) {
            super(0);
            this.f5639a = c2046c0;
        }

        @Override // p803oi.InterfaceC21222a
        public final Boolean invoke() {
            C2046C0<EnumC1818m0> c2046c0 = this.f5639a;
            T value = c2046c0.f6622a.f6777b.getValue();
            EnumC1818m0 enumC1818m0 = EnumC1818m0.PostExit;
            return Boolean.valueOf(value == enumC1818m0 && c2046c0.f6625d.getValue() == enumC1818m0);
        }
    }

    /* JADX INFO: renamed from: H.C$b */
    /* JADX INFO: compiled from: MusicApp */
    public static final class b<T> implements InterfaceC4866h {

        /* JADX INFO: renamed from: a */
        public final /* synthetic */ InterfaceC25539M0<Boolean> f5640a;

        /* JADX INFO: renamed from: b */
        public final /* synthetic */ C2046C0<EnumC1818m0> f5641b;

        /* JADX INFO: renamed from: c */
        public final /* synthetic */ InterfaceC25623t0 f5642c;

        public b(InterfaceC25539M0 interfaceC25539M0, C2046C0 c2046c0, InterfaceC25623t0 interfaceC25623t0) {
            this.f5640a = interfaceC25539M0;
            this.f5641b = c2046c0;
            this.f5642c = interfaceC25623t0;
        }

        @Override // p355Qj.InterfaceC4866h
        public final Object emit(Object obj, Continuation continuation) {
            boolean zBooleanValue;
            if (((Boolean) obj).booleanValue()) {
                InterfaceC21237p interfaceC21237p = (InterfaceC21237p) this.f5642c.getValue();
                C2046C0<EnumC1818m0> c2046c0 = this.f5641b;
                zBooleanValue = ((Boolean) interfaceC21237p.invoke(c2046c0.f6622a.f6777b.getValue(), c2046c0.f6625d.getValue())).booleanValue();
            } else {
                zBooleanValue = false;
            }
            this.f5640a.setValue(Boolean.valueOf(zBooleanValue));
            return Unit.f64582a;
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C1740C(C2046C0 c2046c0, InterfaceC25623t0 interfaceC25623t0, Continuation continuation) {
        super(2, continuation);
        this.f5637c = c2046c0;
        this.f5638d = interfaceC25623t0;
    }

    @Override // gi.AbstractC18773a
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        C1740C c1740c = new C1740C(this.f5637c, this.f5638d, continuation);
        c1740c.f5636b = obj;
        return c1740c;
    }

    @Override // p803oi.InterfaceC21237p
    public final Object invoke(InterfaceC25539M0<Boolean> interfaceC25539M0, Continuation<? super Unit> continuation) {
        return ((C1740C) create(interfaceC25539M0, continuation)).invokeSuspend(Unit.f64582a);
    }

    @Override // gi.AbstractC18773a
    public final Object invokeSuspend(Object obj) {
        EnumC18475a enumC18475a = EnumC18475a.COROUTINE_SUSPENDED;
        int i10 = this.f5635a;
        if (i10 == 0) {
            C8541r.m11034b(obj);
            InterfaceC25539M0 interfaceC25539M0 = (InterfaceC25539M0) this.f5636b;
            C2046C0<EnumC1818m0> c2046c0 = this.f5637c;
            C4877m0 c4877m0M1097l = C0558f.m1097l(new a(c2046c0));
            b bVar = new b(interfaceC25539M0, c2046c0, this.f5638d);
            this.f5635a = 1;
            if (c4877m0M1097l.collect(bVar, this) == enumC18475a) {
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
