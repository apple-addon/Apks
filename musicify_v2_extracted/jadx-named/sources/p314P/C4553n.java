package p314P;

import ai.C8541r;
import com.apple.android.music.playback.C13449BR;
import fi.EnumC18475a;
import gi.AbstractC18775c;
import java.util.concurrent.CancellationException;
import kotlin.Unit;
import kotlin.jvm.internal.C19961C;
import p149Gj.C1725p;
import p170I.C2122k;
import p170I.C2126l0;
import p170I.C2131n;
import p170I.C2156v0;
import p170I.InterfaceC2164y;
import p212K.C2992a;
import p293O.C4220i1;
import p803oi.InterfaceC21233l;
import p984z0.C25512C0;

/* JADX INFO: renamed from: P.n */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final class C4553n {

    /* JADX INFO: renamed from: a */
    public static final float f15432a = C13449BR.sidePadding;

    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    /* JADX INFO: renamed from: a */
    public static final Object m6856a(final C4220i1.a aVar, final float f10, C2131n c2131n, InterfaceC2164y interfaceC2164y, final C2992a c2992a, AbstractC18775c abstractC18775c) {
        C4551l c4551l;
        C19961C c19961c;
        if (abstractC18775c instanceof C4551l) {
            c4551l = (C4551l) abstractC18775c;
            int i10 = c4551l.f15425e;
            if ((i10 & Integer.MIN_VALUE) != 0) {
                c4551l.f15425e = i10 - Integer.MIN_VALUE;
            } else {
                c4551l = new C4551l(abstractC18775c);
            }
        } else {
            c4551l = new C4551l(abstractC18775c);
        }
        Object obj = c4551l.f15424d;
        EnumC18475a enumC18475a = EnumC18475a.COROUTINE_SUSPENDED;
        int i11 = c4551l.f15425e;
        if (i11 == 0) {
            C8541r.m11034b(obj);
            final C19961C c19961c2 = new C19961C();
            boolean z10 = ((Number) c2131n.m3511d()).floatValue() == 0.0f;
            InterfaceC21233l interfaceC21233l = new InterfaceC21233l() { // from class: P.j
                /* JADX WARN: Multi-variable type inference failed */
                @Override // p803oi.InterfaceC21233l
                public final Object invoke(Object obj2) {
                    C2122k c2122k = (C2122k) obj2;
                    float fAbs = Math.abs(((Number) c2122k.f6849e.getValue()).floatValue());
                    float f11 = f10;
                    float fAbs2 = Math.abs(f11);
                    C19961C c19961c3 = c19961c2;
                    C25512C0 c25512c0 = c2122k.f6849e;
                    C4220i1.a aVar2 = aVar;
                    C2992a c2992a2 = c2992a;
                    if (fAbs >= fAbs2) {
                        float fM6859d = C4553n.m6859d(((Number) c25512c0.getValue()).floatValue(), f11);
                        C4553n.m6858c(c2122k, aVar2, c2992a2, fM6859d - c19961c3.f64584a);
                        c2122k.m3498a();
                        c19961c3.f64584a = fM6859d;
                    } else {
                        C4553n.m6858c(c2122k, aVar2, c2992a2, ((Number) c25512c0.getValue()).floatValue() - c19961c3.f64584a);
                        c19961c3.f64584a = ((Number) c25512c0.getValue()).floatValue();
                    }
                    return Unit.f64582a;
                }
            };
            c4551l.f15422b = c2131n;
            c4551l.f15423c = c19961c2;
            c4551l.f15421a = f10;
            c4551l.f15425e = 1;
            if (C2156v0.m3534d(c2131n, interfaceC2164y, !z10, interfaceC21233l, c4551l) == enumC18475a) {
                return enumC18475a;
            }
            c19961c = c19961c2;
        } else {
            if (i11 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            f10 = c4551l.f15421a;
            c19961c = c4551l.f15423c;
            c2131n = c4551l.f15422b;
            C8541r.m11034b(obj);
        }
        return new C4540a(new Float(f10 - c19961c.f64584a), c2131n);
    }

    /* JADX WARN: Code duplicated, block: B:8:0x0014  */
    /* JADX INFO: renamed from: b */
    public static final Object m6857b(final C4220i1.a aVar, float f10, final float f11, C2131n c2131n, C2126l0 c2126l0, final InterfaceC21233l interfaceC21233l, AbstractC18775c abstractC18775c) {
        C4552m c4552m;
        C19961C c19961c;
        C2131n c2131n2;
        float f12;
        if (abstractC18775c instanceof C4552m) {
            c4552m = (C4552m) abstractC18775c;
            int i10 = c4552m.f15431f;
            if ((i10 & Integer.MIN_VALUE) != 0) {
                c4552m.f15431f = i10 - Integer.MIN_VALUE;
            } else {
                c4552m = new C4552m(abstractC18775c);
            }
        } else {
            c4552m = new C4552m(abstractC18775c);
        }
        C4552m c4552m2 = c4552m;
        Object obj = c4552m2.f15430e;
        EnumC18475a enumC18475a = EnumC18475a.COROUTINE_SUSPENDED;
        int i11 = c4552m2.f15431f;
        if (i11 == 0) {
            C8541r.m11034b(obj);
            final C19961C c19961c2 = new C19961C();
            float fFloatValue = ((Number) c2131n.m3511d()).floatValue();
            Float f13 = new Float(f10);
            boolean z10 = ((Number) c2131n.m3511d()).floatValue() == 0.0f;
            InterfaceC21233l interfaceC21233l2 = new InterfaceC21233l() { // from class: P.k
                /* JADX WARN: Multi-variable type inference failed */
                @Override // p803oi.InterfaceC21233l
                public final Object invoke(Object obj2) {
                    float fMo6310c;
                    C4220i1.a aVar2 = aVar;
                    C2122k c2122k = (C2122k) obj2;
                    float fM6859d = C4553n.m6859d(((Number) c2122k.f6849e.getValue()).floatValue(), f11);
                    C19961C c19961c3 = c19961c2;
                    float f14 = fM6859d - c19961c3.f64584a;
                    try {
                        fMo6310c = aVar2.mo6310c(f14);
                    } catch (CancellationException unused) {
                        c2122k.m3498a();
                        fMo6310c = 0.0f;
                    }
                    interfaceC21233l.invoke(Float.valueOf(fMo6310c));
                    if (Math.abs(f14 - fMo6310c) > 0.5f || fM6859d != ((Number) c2122k.f6849e.getValue()).floatValue()) {
                        c2122k.m3498a();
                    }
                    c19961c3.f64584a += fMo6310c;
                    return Unit.f64582a;
                }
            };
            c4552m2.f15428c = c2131n;
            c4552m2.f15429d = c19961c2;
            c4552m2.f15426a = f10;
            c4552m2.f15427b = fFloatValue;
            c4552m2.f15431f = 1;
            if (C2156v0.m3535e(c2131n, f13, c2126l0, !z10, interfaceC21233l2, c4552m2) == enumC18475a) {
                return enumC18475a;
            }
            c19961c = c19961c2;
            c2131n2 = c2131n;
            f12 = fFloatValue;
        } else {
            if (i11 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            f12 = c4552m2.f15427b;
            f10 = c4552m2.f15426a;
            c19961c = c4552m2.f15429d;
            c2131n2 = c4552m2.f15428c;
            C8541r.m11034b(obj);
        }
        return new C4540a(new Float(f10 - c19961c.f64584a), C1725p.m2945e(c2131n2, 0.0f, m6859d(((Number) c2131n2.m3511d()).floatValue(), f12), 29));
    }

    /* JADX INFO: renamed from: c */
    public static final void m6858c(C2122k c2122k, C4220i1.a aVar, C2992a c2992a, float f10) {
        float fMo6310c;
        try {
            fMo6310c = aVar.mo6310c(f10);
        } catch (CancellationException unused) {
            c2122k.m3498a();
            fMo6310c = 0.0f;
        }
        c2992a.invoke(Float.valueOf(fMo6310c));
        if (Math.abs(f10 - fMo6310c) > 0.5f) {
            c2122k.m3498a();
        }
    }

    /* JADX INFO: renamed from: d */
    public static final float m6859d(float f10, float f11) {
        if (f11 == 0.0f) {
            return 0.0f;
        }
        return (f11 <= 0.0f ? f10 >= f11 : f10 <= f11) ? f10 : f11;
    }
}
