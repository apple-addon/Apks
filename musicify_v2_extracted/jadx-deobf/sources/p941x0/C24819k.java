package p941x0;

import ai.C8541r;
import fi.EnumC18475a;
import gi.AbstractC18781i;
import gi.InterfaceC18777e;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.jvm.internal.C19961C;
import p170I.C2156v0;
import p170I.InterfaceC2125l;
import p803oi.InterfaceC21237p;
import p803oi.InterfaceC21239r;
import p920w0.C24154n4;

/* JADX INFO: renamed from: x0.k */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
@InterfaceC18777e(m24903c = "androidx.compose.material3.internal.AnchoredDraggableKt$animateTo$2", m24904f = "AnchoredDraggable.kt", m24905l = {682}, m24906m = "invokeSuspend")
public final class C24819k extends AbstractC18781i implements InterfaceC21239r<InterfaceC24815i, InterfaceC24794V<Object>, Object, Continuation<? super Unit>, Object> {

    /* JADX INFO: renamed from: a */
    public int f84468a;

    /* JADX INFO: renamed from: b */
    public /* synthetic */ InterfaceC24815i f84469b;

    /* JADX INFO: renamed from: c */
    public /* synthetic */ InterfaceC24794V f84470c;

    /* JADX INFO: renamed from: d */
    public /* synthetic */ Object f84471d;

    /* JADX INFO: renamed from: e */
    public final /* synthetic */ C24841v<Object> f84472e;

    /* JADX INFO: renamed from: f */
    public final /* synthetic */ float f84473f;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C24819k(C24841v<Object> c24841v, float f10, Continuation<? super C24819k> continuation) {
        super(4, continuation);
        this.f84472e = c24841v;
        this.f84473f = f10;
    }

    @Override // p803oi.InterfaceC21239r
    public final Object invoke(InterfaceC24815i interfaceC24815i, InterfaceC24794V<Object> interfaceC24794V, Object obj, Continuation<? super Unit> continuation) {
        C24819k c24819k = new C24819k(this.f84472e, this.f84473f, continuation);
        c24819k.f84469b = interfaceC24815i;
        c24819k.f84470c = interfaceC24794V;
        c24819k.f84471d = obj;
        return c24819k.invokeSuspend(Unit.f64582a);
    }

    @Override // gi.AbstractC18773a
    public final Object invokeSuspend(Object obj) {
        EnumC18475a enumC18475a = EnumC18475a.COROUTINE_SUSPENDED;
        int i10 = this.f84468a;
        if (i10 == 0) {
            C8541r.m11034b(obj);
            final InterfaceC24815i interfaceC24815i = this.f84469b;
            float fMo30878c = this.f84470c.mo30878c(this.f84471d);
            if (!Float.isNaN(fMo30878c)) {
                final C19961C c19961c = new C19961C();
                C24841v<Object> c24841v = this.f84472e;
                float fMo31756a = Float.isNaN(c24841v.f84565j.mo31756a()) ? 0.0f : c24841v.f84565j.mo31756a();
                c19961c.f64584a = fMo31756a;
                InterfaceC2125l<Float> interfaceC2125l = ((C24154n4) c24841v.f84558c.f6621b).f81235c;
                InterfaceC21237p interfaceC21237p = new InterfaceC21237p() { // from class: x0.j
                    @Override // p803oi.InterfaceC21237p
                    public final Object invoke(Object obj2, Object obj3) {
                        float fFloatValue = ((Float) obj2).floatValue();
                        interfaceC24815i.mo30884a(fFloatValue, ((Float) obj3).floatValue());
                        c19961c.f64584a = fFloatValue;
                        return Unit.f64582a;
                    }
                };
                this.f84469b = null;
                this.f84470c = null;
                this.f84468a = 1;
                if (C2156v0.m3531a(fMo31756a, fMo30878c, this.f84473f, interfaceC2125l, interfaceC21237p, this) == enumC18475a) {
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
