package p293O;

import ai.C8541r;
import fi.EnumC18475a;
import gi.AbstractC18781i;
import gi.InterfaceC18777e;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.jvm.internal.C19961C;
import p170I.InterfaceC2125l;
import p170I.InterfaceC2164y;
import p803oi.InterfaceC21239r;

/* JADX INFO: renamed from: O.g */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
@InterfaceC18777e(m24903c = "androidx.compose.foundation.gestures.AnchoredDraggableKt$animateToWithDecay$2", m24904f = "AnchoredDraggable.kt", m24905l = {1394, 1412, 1436}, m24906m = "invokeSuspend", m24907v = 1)
public final class C4212g extends AbstractC18781i implements InterfaceC21239r<InterfaceC4197b, InterfaceC4190Y<Object>, Object, Continuation<? super Unit>, Object> {

    /* JADX INFO: renamed from: a */
    public int f14172a;

    /* JADX INFO: renamed from: b */
    public /* synthetic */ InterfaceC4197b f14173b;

    /* JADX INFO: renamed from: c */
    public /* synthetic */ InterfaceC4190Y f14174c;

    /* JADX INFO: renamed from: d */
    public /* synthetic */ Object f14175d;

    /* JADX INFO: renamed from: e */
    public final /* synthetic */ C4239p<Object> f14176e;

    /* JADX INFO: renamed from: f */
    public final /* synthetic */ InterfaceC2125l<Float> f14177f;

    /* JADX INFO: renamed from: g */
    public final /* synthetic */ C19961C f14178g;

    /* JADX INFO: renamed from: h */
    public final /* synthetic */ InterfaceC2164y<Float> f14179h;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C4212g(C4239p c4239p, InterfaceC2125l interfaceC2125l, C19961C c19961c, InterfaceC2164y interfaceC2164y, Continuation continuation) {
        super(4, continuation);
        this.f14176e = c4239p;
        this.f14177f = interfaceC2125l;
        this.f14178g = c19961c;
        this.f14179h = interfaceC2164y;
    }

    @Override // p803oi.InterfaceC21239r
    public final Object invoke(InterfaceC4197b interfaceC4197b, InterfaceC4190Y<Object> interfaceC4190Y, Object obj, Continuation<? super Unit> continuation) {
        C19961C c19961c = this.f14178g;
        InterfaceC2164y<Float> interfaceC2164y = this.f14179h;
        C4212g c4212g = new C4212g(this.f14176e, this.f14177f, c19961c, interfaceC2164y, continuation);
        c4212g.f14173b = interfaceC4197b;
        c4212g.f14174c = interfaceC4190Y;
        c4212g.f14175d = obj;
        return c4212g.invokeSuspend(Unit.f64582a);
    }

    @Override // gi.AbstractC18773a
    public final Object invokeSuspend(Object obj) {
        EnumC18475a enumC18475a = EnumC18475a.COROUTINE_SUSPENDED;
        int i10 = this.f14172a;
        C19961C c19961c = this.f14178g;
        if (i10 == 0) {
            C8541r.m11034b(obj);
            InterfaceC4197b interfaceC4197b = this.f14173b;
            InterfaceC4190Y interfaceC4190Y = this.f14174c;
            Object obj2 = this.f14175d;
            float fMo6361c = interfaceC4190Y.mo6361c(obj2);
            if (!Float.isNaN(fMo6361c)) {
                C19961C c19961c2 = new C19961C();
                C4239p<Object> c4239p = this.f14176e;
                float fMo31756a = Float.isNaN(c4239p.f14348j.mo31756a()) ? 0.0f : c4239p.f14348j.mo31756a();
                c19961c2.f64584a = fMo31756a;
                if (fMo31756a != fMo6361c) {
                    this.f14173b = null;
                    this.f14174c = null;
                    this.f14172a = 1;
                    if (C4224k.m6380a(this.f14176e, 0.0f, interfaceC4197b, interfaceC4190Y, obj2, this.f14177f, this) == enumC18475a) {
                        return enumC18475a;
                    }
                    c19961c.f64584a = 0.0f;
                }
            }
        } else if (i10 == 1) {
            C8541r.m11034b(obj);
            c19961c.f64584a = 0.0f;
        } else if (i10 == 2) {
            C8541r.m11034b(obj);
        } else {
            if (i10 != 3) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            C8541r.m11034b(obj);
            c19961c.f64584a = 0.0f;
        }
        return Unit.f64582a;
    }
}
