package p293O;

import ai.C8541r;
import fi.EnumC18475a;
import gi.AbstractC18781i;
import gi.InterfaceC18777e;
import java.util.concurrent.CancellationException;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.jvm.internal.C19961C;
import p149Gj.C1725p;
import p170I.C2122k;
import p170I.C2131n;
import p170I.C2156v0;
import p170I.InterfaceC2164y;
import p292Nj.InterfaceC4052G;
import p803oi.InterfaceC21233l;
import p803oi.InterfaceC21237p;

/* JADX INFO: renamed from: O.B */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
@InterfaceC18777e(m24903c = "androidx.compose.foundation.gestures.DefaultFlingBehavior$performFling$2", m24904f = "Scrollable.kt", m24905l = {1048}, m24906m = "invokeSuspend", m24907v = 1)
public final class C4144B extends AbstractC18781i implements InterfaceC21237p<InterfaceC4052G, Continuation<? super Float>, Object> {

    /* JADX INFO: renamed from: a */
    public C19961C f13874a;

    /* JADX INFO: renamed from: b */
    public C2131n f13875b;

    /* JADX INFO: renamed from: c */
    public int f13876c;

    /* JADX INFO: renamed from: d */
    public final /* synthetic */ float f13877d;

    /* JADX INFO: renamed from: e */
    public final /* synthetic */ C4147C f13878e;

    /* JADX INFO: renamed from: f */
    public final /* synthetic */ C4220i1.a f13879f;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C4144B(float f10, C4147C c4147c, C4220i1.a aVar, Continuation continuation) {
        super(2, continuation);
        this.f13877d = f10;
        this.f13878e = c4147c;
        this.f13879f = aVar;
    }

    @Override // gi.AbstractC18773a
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        return new C4144B(this.f13877d, this.f13878e, this.f13879f, continuation);
    }

    @Override // p803oi.InterfaceC21237p
    public final Object invoke(InterfaceC4052G interfaceC4052G, Continuation<? super Float> continuation) {
        return ((C4144B) create(interfaceC4052G, continuation)).invokeSuspend(Unit.f64582a);
    }

    @Override // gi.AbstractC18773a
    public final Object invokeSuspend(Object obj) {
        float f10;
        C2131n c2131n;
        C19961C c19961c;
        EnumC18475a enumC18475a = EnumC18475a.COROUTINE_SUSPENDED;
        int i10 = this.f13876c;
        if (i10 == 0) {
            C8541r.m11034b(obj);
            f10 = this.f13877d;
            if (Math.abs(f10) > 1.0f) {
                final C19961C c19961c2 = new C19961C();
                c19961c2.f64584a = f10;
                final C19961C c19961c3 = new C19961C();
                C2131n c2131nM2942b = C1725p.m2942b(0.0f, f10, 28);
                try {
                    final C4147C c4147c = this.f13878e;
                    InterfaceC2164y<Float> interfaceC2164y = c4147c.f13886a;
                    final C4220i1.a aVar = this.f13879f;
                    InterfaceC21233l interfaceC21233l = new InterfaceC21233l() { // from class: O.A
                        /* JADX WARN: Multi-variable type inference failed */
                        @Override // p803oi.InterfaceC21233l
                        public final Object invoke(Object obj2) {
                            C2122k c2122k = (C2122k) obj2;
                            float fFloatValue = ((Number) c2122k.f6849e.getValue()).floatValue();
                            C19961C c19961c4 = c19961c3;
                            float f11 = fFloatValue - c19961c4.f64584a;
                            float fMo6310c = aVar.mo6310c(f11);
                            c19961c4.f64584a = ((Number) c2122k.f6849e.getValue()).floatValue();
                            c19961c2.f64584a = ((Number) c2122k.f6845a.mo3466b().invoke(c2122k.f6850f)).floatValue();
                            if (Math.abs(f11 - fMo6310c) > 0.5f) {
                                c2122k.m3498a();
                            }
                            c4147c.getClass();
                            return Unit.f64582a;
                        }
                    };
                    this.f13874a = c19961c2;
                    this.f13875b = c2131nM2942b;
                    this.f13876c = 1;
                    if (C2156v0.m3534d(c2131nM2942b, interfaceC2164y, false, interfaceC21233l, this) == enumC18475a) {
                        return enumC18475a;
                    }
                    c19961c = c19961c2;
                    f10 = c19961c.f64584a;
                } catch (CancellationException unused) {
                    c2131n = c2131nM2942b;
                    c19961c = c19961c2;
                    c19961c.f64584a = ((Number) c2131n.m3511d()).floatValue();
                }
            }
        } else {
            if (i10 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            c2131n = this.f13875b;
            c19961c = this.f13874a;
            try {
                C8541r.m11034b(obj);
            } catch (CancellationException unused2) {
                c19961c.f64584a = ((Number) c2131n.m3511d()).floatValue();
            }
            f10 = c19961c.f64584a;
        }
        return new Float(f10);
    }
}
