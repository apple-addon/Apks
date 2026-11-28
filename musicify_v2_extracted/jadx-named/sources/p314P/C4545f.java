package p314P;

import ai.C8541r;
import com.apple.android.music.library3.C12941N0;
import com.apple.android.music.playback.C13449BR;
import fi.EnumC18475a;
import gi.AbstractC18781i;
import gi.InterfaceC18777e;
import java.util.List;
import kotlin.Pair;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.jvm.internal.C19961C;
import p149Gj.C1715f;
import p149Gj.C1725p;
import p170I.C2126l0;
import p170I.C2131n;
import p170I.C2134o;
import p170I.InterfaceC2164y;
import p212K.C2992a;
import p292Nj.InterfaceC4052G;
import p293O.C4220i1;
import p356R.C4907d;
import p363R6.C5033b;
import p477X.C7522J;
import p477X.C7527O;
import p477X.C7541d;
import p477X.C7555r;
import p477X.InterfaceC7550m;
import p803oi.InterfaceC21233l;
import p803oi.InterfaceC21237p;
import p902ui.C23539j;

/* JADX INFO: renamed from: P.f */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
@InterfaceC18777e(m24903c = "androidx.compose.foundation.gestures.snapping.SnapFlingBehavior$fling$result$1", m24904f = "SnapFlingBehavior.kt", m24905l = {134, C13449BR.friendsSetting}, m24906m = "invokeSuspend", m24907v = 1)
public final class C4545f extends AbstractC18781i implements InterfaceC21237p<InterfaceC4052G, Continuation<? super C4540a<Float, C2134o>>, Object> {

    /* JADX INFO: renamed from: a */
    public C19961C f15397a;

    /* JADX INFO: renamed from: b */
    public int f15398b;

    /* JADX INFO: renamed from: c */
    public final /* synthetic */ C4548i f15399c;

    /* JADX INFO: renamed from: d */
    public final /* synthetic */ float f15400d;

    /* JADX INFO: renamed from: e */
    public final /* synthetic */ InterfaceC21233l<Float, Unit> f15401e;

    /* JADX INFO: renamed from: f */
    public final /* synthetic */ C4220i1.a f15402f;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C4545f(C4548i c4548i, float f10, InterfaceC21233l interfaceC21233l, C4220i1.a aVar, Continuation continuation) {
        super(2, continuation);
        this.f15399c = c4548i;
        this.f15400d = f10;
        this.f15401e = interfaceC21233l;
        this.f15402f = aVar;
    }

    @Override // gi.AbstractC18773a
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        return new C4545f(this.f15399c, this.f15400d, this.f15401e, this.f15402f, continuation);
    }

    @Override // p803oi.InterfaceC21237p
    public final Object invoke(InterfaceC4052G interfaceC4052G, Continuation<? super C4540a<Float, C2134o>> continuation) {
        return ((C4545f) create(interfaceC4052G, continuation)).invokeSuspend(Unit.f64582a);
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // gi.AbstractC18773a
    public final Object invokeSuspend(Object obj) {
        float f10;
        float fSignum;
        C19961C c19961c;
        Object objM6854c;
        EnumC18475a enumC18475a = EnumC18475a.COROUTINE_SUSPENDED;
        int i10 = this.f15398b;
        InterfaceC21233l<Float, Unit> interfaceC21233l = this.f15401e;
        C4548i c4548i = this.f15399c;
        if (i10 == 0) {
            C8541r.m11034b(obj);
            InterfaceC2164y<Float> interfaceC2164y = c4548i.f15410b;
            float f11 = this.f15400d;
            float fM7329e = C5033b.m7329e(interfaceC2164y, 0.0f, f11);
            C4542c c4542c = c4548i.f15409a;
            C7541d c7541d = (C7541d) c4542c.f15387a;
            int iM9987p = ((C7522J) c7541d.f25585p.getValue()).f25518c + c7541d.m9987p();
            if (iM9987p == 0) {
                f11 = f11;
                fSignum = 0.0f;
                f10 = 0.0f;
            } else {
                int i11 = f11 < 0.0f ? c7541d.f25574e + 1 : c7541d.f25574e;
                int iM29860h = C23539j.m29860h(((int) (fM7329e / iM9987p)) + i11, 0, c7541d.mo9986o());
                c7541d.m9987p();
                int i12 = ((C7522J) c7541d.f25585p.getValue()).f25518c;
                long j10 = i11;
                f10 = 0.0f;
                long j11 = ((C7527O) c4542c.f15389c).f25546a;
                long j12 = j10 - j11;
                int i13 = (int) (j12 < 0 ? 0L : j12);
                long j13 = j10 + j11;
                if (j13 > 2147483647L) {
                    j13 = 2147483647L;
                }
                int iAbs = Math.abs((C23539j.m29860h(C23539j.m29860h(iM29860h, i13, (int) j13), 0, c7541d.mo9986o()) - i11) * iM9987p) - iM9987p;
                if (iAbs < 0) {
                    iAbs = 0;
                }
                fSignum = iAbs == 0 ? iAbs : iAbs * Math.signum(f11);
            }
            if (Float.isNaN(fSignum)) {
                C4907d.m7141c("calculateApproachOffset returned NaN. Please use a valid value.");
            }
            c19961c = new C19961C();
            float fSignum2 = Math.signum(f11) * Math.abs(fSignum);
            c19961c.f64584a = fSignum2;
            interfaceC21233l.invoke(new Float(fSignum2));
            float f12 = c19961c.f64584a;
            C2992a c2992a = new C2992a(c19961c, 1, interfaceC21233l);
            this.f15397a = c19961c;
            this.f15398b = 1;
            objM6854c = C4548i.m6854c(this.f15399c, this.f15402f, f12, this.f15400d, c2992a, this);
            if (objM6854c != enumC18475a) {
            }
        }
        if (i10 != 1) {
            if (i10 != 2) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            C8541r.m11034b(obj);
            return obj;
        }
        C19961C c19961c2 = this.f15397a;
        C8541r.m11034b(obj);
        f10 = 0.0f;
        c19961c = c19961c2;
        objM6854c = obj;
        C2131n c2131n = (C2131n) objM6854c;
        C4542c c4542c2 = c4548i.f15409a;
        float fFloatValue = ((Number) c2131n.m3511d()).floatValue();
        C7541d c7541d2 = (C7541d) c4542c2.f15387a;
        InterfaceC4554o interfaceC4554oMo9973l = c7541d2.m9985n().mo9973l();
        List<InterfaceC7550m> listMo9971i = c7541d2.m9985n().mo9971i();
        int size = listMo9971i.size();
        float f13 = Float.NEGATIVE_INFINITY;
        float f14 = Float.POSITIVE_INFINITY;
        for (int i14 = 0; i14 < size; i14++) {
            InterfaceC7550m interfaceC7550m = listMo9971i.get(i14);
            C12941N0.m16659g(c7541d2.m9985n());
            c7541d2.m9985n().mo9968d();
            c7541d2.m9985n().mo9969f();
            c7541d2.m9985n().mo9970h();
            int iMo9997a = interfaceC7550m.mo9997a();
            c7541d2.mo9986o();
            interfaceC4554oMo9973l.getClass();
            float f15 = iMo9997a - 0;
            if (f15 <= f10 && f15 > f13) {
                f13 = f15;
            }
            if (f15 >= f10 && f15 < f14) {
                f14 = f15;
            }
        }
        if (f13 == Float.NEGATIVE_INFINITY) {
            f13 = f14;
        }
        if (f14 == Float.POSITIVE_INFINITY) {
            f14 = f13;
        }
        if (!c7541d2.mo4866d()) {
            if (C1715f.m2926l(c7541d2, fFloatValue)) {
                f13 = f10;
                f14 = f13;
            } else {
                f14 = f10;
            }
        }
        if (!c7541d2.mo4865c()) {
            f13 = f10;
            if (!C1715f.m2926l(c7541d2, fFloatValue)) {
                f14 = f13;
            }
        }
        Pair pair = new Pair(Float.valueOf(f13), Float.valueOf(f14));
        float fFloatValue2 = ((Number) pair.component1()).floatValue();
        float fFloatValue3 = ((Number) pair.component2()).floatValue();
        float fFloatValue4 = ((Number) ((C7555r) c4542c2.f15388b).invoke(Float.valueOf(fFloatValue), Float.valueOf(fFloatValue2), Float.valueOf(fFloatValue3))).floatValue();
        if (fFloatValue4 != fFloatValue2 && fFloatValue4 != fFloatValue3 && fFloatValue4 != f10) {
            C4907d.m7141c("Final Snapping Offset Should Be one of " + fFloatValue2 + ", " + fFloatValue3 + " or 0.0");
        }
        if (fFloatValue4 == Float.POSITIVE_INFINITY || fFloatValue4 == Float.NEGATIVE_INFINITY) {
            fFloatValue4 = f10;
        }
        if (Float.isNaN(fFloatValue4)) {
            C4907d.m7141c("calculateSnapOffset returned NaN. Please use a valid value.");
        }
        c19961c.f64584a = fFloatValue4;
        float f16 = f10;
        C2131n c2131nM2945e = C1725p.m2945e(c2131n, f16, f16, 30);
        C2126l0 c2126l0 = c4548i.f15411c;
        C4544e c4544e = new C4544e(c19961c, 0, interfaceC21233l);
        this.f15397a = null;
        this.f15398b = 2;
        Object objM6857b = C4553n.m6857b(this.f15402f, fFloatValue4, fFloatValue4, c2131nM2945e, c2126l0, c4544e, this);
        return objM6857b == enumC18475a ? enumC18475a : objM6857b;
    }
}
