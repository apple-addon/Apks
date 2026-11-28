package p958xh;

import ai.C8541r;
import fi.EnumC18475a;
import gi.AbstractC18781i;
import gi.InterfaceC18777e;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.jvm.internal.AbstractC19983n;
import kotlin.jvm.internal.C19961C;
import p170I.C2156v0;
import p170I.InterfaceC2125l;
import p803oi.InterfaceC21237p;
import p803oi.InterfaceC21239r;

/* JADX INFO: renamed from: xh.f */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
@InterfaceC18777e(m24903c = "io.morfly.compose.bottomsheet.material3.AnchoredDraggableKt$animateTo$2", m24904f = "AnchoredDraggable.kt", m24905l = {694}, m24906m = "invokeSuspend")
public final class C25166f extends AbstractC18781i implements InterfaceC21239r<InterfaceC25162b, InterfaceC25158Y<Object>, Object, Continuation<? super Unit>, Object> {

    /* JADX INFO: renamed from: a */
    public int f85867a;

    /* JADX INFO: renamed from: b */
    public /* synthetic */ InterfaceC25162b f85868b;

    /* JADX INFO: renamed from: c */
    public /* synthetic */ InterfaceC25158Y f85869c;

    /* JADX INFO: renamed from: d */
    public /* synthetic */ Object f85870d;

    /* JADX INFO: renamed from: e */
    public final /* synthetic */ C25175o<Object> f85871e;

    /* JADX INFO: renamed from: f */
    public final /* synthetic */ float f85872f;

    /* JADX INFO: renamed from: xh.f$a */
    /* JADX INFO: compiled from: MusicApp */
    public static final class a extends AbstractC19983n implements InterfaceC21237p<Float, Float, Unit> {

        /* JADX INFO: renamed from: a */
        public final /* synthetic */ InterfaceC25162b f85873a;

        /* JADX INFO: renamed from: b */
        public final /* synthetic */ C19961C f85874b;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public a(InterfaceC25162b interfaceC25162b, C19961C c19961c) {
            super(2);
            this.f85873a = interfaceC25162b;
            this.f85874b = c19961c;
        }

        @Override // p803oi.InterfaceC21237p
        public final Unit invoke(Float f10, Float f11) {
            float fFloatValue = f10.floatValue();
            this.f85873a.mo31296a(fFloatValue, f11.floatValue());
            this.f85874b.f64584a = fFloatValue;
            return Unit.f64582a;
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C25166f(C25175o<Object> c25175o, float f10, Continuation<? super C25166f> continuation) {
        super(4, continuation);
        this.f85871e = c25175o;
        this.f85872f = f10;
    }

    @Override // p803oi.InterfaceC21239r
    public final Object invoke(InterfaceC25162b interfaceC25162b, InterfaceC25158Y<Object> interfaceC25158Y, Object obj, Continuation<? super Unit> continuation) {
        C25166f c25166f = new C25166f(this.f85871e, this.f85872f, continuation);
        c25166f.f85868b = interfaceC25162b;
        c25166f.f85869c = interfaceC25158Y;
        c25166f.f85870d = obj;
        return c25166f.invokeSuspend(Unit.f64582a);
    }

    @Override // gi.AbstractC18773a
    public final Object invokeSuspend(Object obj) {
        EnumC18475a enumC18475a = EnumC18475a.COROUTINE_SUSPENDED;
        int i10 = this.f85867a;
        if (i10 == 0) {
            C8541r.m11034b(obj);
            InterfaceC25162b interfaceC25162b = this.f85868b;
            float fMo31292c = this.f85869c.mo31292c(this.f85870d);
            if (!Float.isNaN(fMo31292c)) {
                C19961C c19961c = new C19961C();
                C25175o<Object> c25175o = this.f85871e;
                float fMo31756a = Float.isNaN(c25175o.f85933j.mo31756a()) ? 0.0f : c25175o.f85933j.mo31756a();
                c19961c.f64584a = fMo31756a;
                InterfaceC2125l<Float> interfaceC2125l = c25175o.f85926c;
                a aVar = new a(interfaceC25162b, c19961c);
                this.f85868b = null;
                this.f85869c = null;
                this.f85867a = 1;
                if (C2156v0.m3531a(fMo31756a, fMo31292c, this.f85872f, interfaceC2125l, aVar, this) == enumC18475a) {
                    return enumC18475a;
                }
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
