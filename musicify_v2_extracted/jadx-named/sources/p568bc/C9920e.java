package p568bc;

import ai.C8537n;
import android.content.res.Configuration;
import android.content.res.Resources;
import android.os.Build;
import androidx.compose.p555ui.platform.AndroidCompositionLocals_androidKt;
import com.apple.android.music.R;
import com.apple.android.music.library3.librarypin.C13017o;
import com.apple.applemediaservices.onboardingkit.theme.OnBoardingKitColorScheme;
import com.apple.applemediaservices.onboardingkit.theme.OnBoardingKitThemeKt;
import com.apple.applemediaservices.onboardingkit.theme.OnBoardingKitTypography;
import kotlin.Pair;
import kotlin.Unit;
import p025B3.C0236h;
import p151H0.C1852h;
import p151H0.C1853i;
import p368Rb.C5054I;
import p368Rb.C5068n;
import p466W8.C7428e;
import p466W8.EnumC7424a;
import p558b0.C9702n0;
import p803oi.InterfaceC21237p;
import p920w0.C24158o0;
import p984z0.C25519E1;
import p984z0.C25520F;
import p984z0.C25545P0;
import p984z0.C25550S0;
import p984z0.C25613q;
import p984z0.InterfaceC25604n;

/* JADX INFO: renamed from: bc.e */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes3.dex */
public final class C9920e {

    /* JADX INFO: renamed from: bc.e$a */
    /* JADX INFO: compiled from: MusicApp */
    public /* synthetic */ class a {

        /* JADX INFO: renamed from: a */
        public static final /* synthetic */ int[] f36224a;

        static {
            int[] iArr = new int[EnumC7424a.values().length];
            try {
                iArr[EnumC7424a.CLASS_1.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                iArr[EnumC7424a.CLASS_2.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                iArr[EnumC7424a.CLASS_3.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            try {
                iArr[EnumC7424a.CLASS_4.ordinal()] = 4;
            } catch (NoSuchFieldError unused4) {
            }
            try {
                iArr[EnumC7424a.CLASS_5.ordinal()] = 5;
            } catch (NoSuchFieldError unused5) {
            }
            try {
                iArr[EnumC7424a.CLASS_6.ordinal()] = 6;
            } catch (NoSuchFieldError unused6) {
            }
            f36224a = iArr;
        }
    }

    /* JADX INFO: renamed from: a */
    public static final void m14194a(C1852h c1852h, InterfaceC25604n interfaceC25604n, int i10) {
        C25613q c25613qMo31819i = interfaceC25604n.mo31819i(-2052792352);
        int i11 = (c25613qMo31819i.mo31797C(c1852h) ? 4 : 2) | i10;
        if ((i11 & 3) == 2 && c25613qMo31819i.mo31820j()) {
            c25613qMo31819i.mo31803I();
        } else {
            C25519E1 c25519e1 = C5068n.f17225d;
            OnBoardingKitColorScheme onBoardingKitColorScheme = new OnBoardingKitColorScheme(((C9916a) c25613qMo31819i.mo31835y(c25519e1)).f36170J, ((C9916a) c25613qMo31819i.mo31835y(c25519e1)).f36189b, ((C9916a) c25613qMo31819i.mo31835y(c25519e1)).f36210t, ((C9916a) c25613qMo31819i.mo31835y(c25519e1)).f36211u, ((C9916a) c25613qMo31819i.mo31835y(c25519e1)).f36216z, null);
            C25519E1 c25519e2 = C5068n.f17226e;
            OnBoardingKitThemeKt.OnBoardingKitTheme(onBoardingKitColorScheme, new OnBoardingKitTypography(((C9922g) c25613qMo31819i.mo31835y(c25519e2)).f36238B.m24823d(c25613qMo31819i), ((C9922g) c25613qMo31819i.mo31835y(c25519e2)).f36258l.m24823d(c25613qMo31819i), ((C9922g) c25613qMo31819i.mo31835y(c25519e2)).f36269w.m24823d(c25613qMo31819i), ((C9922g) c25613qMo31819i.mo31835y(c25519e2)).f36250d.m24823d(c25613qMo31819i)), C5054I.m7345a(c25613qMo31819i), c1852h, c25613qMo31819i, (i11 << 9) & 7168, 0);
        }
        C25550S0 c25550s0M31919a0 = c25613qMo31819i.m31919a0();
        if (c25550s0M31919a0 != null) {
            c25550s0M31919a0.f87827d = new C9702n0(i10, 1, c1852h);
        }
    }

    /* JADX INFO: renamed from: b */
    public static final void m14195b(final boolean z10, final C1852h c1852h, InterfaceC25604n interfaceC25604n, final int i10, final int i11) {
        int i12;
        C9927l c9927l;
        Pair pair;
        C25613q c25613qMo31819i = interfaceC25604n.mo31819i(-618444347);
        if ((i10 & 6) == 0) {
            i12 = (((i11 & 1) == 0 && c25613qMo31819i.mo31813c(z10)) ? 4 : 2) | i10;
        } else {
            i12 = i10;
        }
        if ((i10 & 48) == 0) {
            i12 |= c25613qMo31819i.mo31797C(c1852h) ? 32 : 16;
        }
        if ((i12 & 19) == 18 && c25613qMo31819i.mo31820j()) {
            c25613qMo31819i.mo31803I();
        } else {
            c25613qMo31819i.m31941z0();
            if ((i10 & 1) != 0 && !c25613qMo31819i.m31925g0()) {
                c25613qMo31819i.mo31803I();
                int i13 = i11 & 1;
            } else if ((i11 & 1) != 0) {
                z10 = C0236h.m492m(c25613qMo31819i);
            }
            c25613qMo31819i.m31918Z();
            C7428e.f25154a.getClass();
            switch (a.f36224a[C7428e.m9873a(c25613qMo31819i).ordinal()]) {
                case 1:
                    c9927l = C9928m.f36395a;
                    break;
                case 2:
                    c9927l = C9929n.f36398a;
                    break;
                case 3:
                    c9927l = C9930o.f36401a;
                    break;
                case 4:
                    c9927l = C9931p.f36404a;
                    break;
                case 5:
                    c9927l = C9932q.f36407a;
                    break;
                case 6:
                    c9927l = C9933r.f36410a;
                    break;
                default:
                    throw new C8537n();
            }
            boolean z11 = ((Resources) c25613qMo31819i.mo31835y(AndroidCompositionLocals_androidKt.f30410c)).getBoolean(R.bool.is_ligature_script);
            if (z10) {
                pair = new Pair(z11 ? C9925j.f36359a : C9924i.f36358a, C9926k.f36360a);
            } else {
                pair = new Pair(z11 ? C9936u.f36416a : C9935t.f36415a, C9937v.f36417a);
            }
            C9916a c9916a = (C9916a) pair.component1();
            C24158o0 c24158o0 = (C24158o0) pair.component2();
            c25613qMo31819i.mo31810P(935668378);
            boolean z12 = Build.VERSION.SDK_INT >= 31 && ((Configuration) c25613qMo31819i.mo31835y(AndroidCompositionLocals_androidKt.f30408a)).fontWeightAdjustment > 0;
            c25613qMo31819i.m31917Y(false);
            C25520F.m31682b(new C25545P0[]{C5068n.f17224c.mo31680b(c9927l), C5068n.f17225d.mo31680b(c9916a), C5068n.f17226e.mo31680b(C9939x.f36419a.invoke(Boolean.valueOf(z12))), C5068n.f17227f.mo31680b(C9938w.f36418a)}, C1853i.m3073c(133496453, true, new C9919d(c24158o0, c1852h), c25613qMo31819i), c25613qMo31819i, 56);
        }
        C25550S0 c25550s0M31919a0 = c25613qMo31819i.m31919a0();
        if (c25550s0M31919a0 != null) {
            c25550s0M31919a0.f87827d = new InterfaceC21237p() { // from class: bc.b
                @Override // p803oi.InterfaceC21237p
                public final Object invoke(Object obj, Object obj2) {
                    ((Integer) obj2).getClass();
                    int iM16738m = C13017o.m16738m(i10 | 1);
                    C1852h c1852h2 = c1852h;
                    int i14 = i11;
                    C9920e.m14195b(z10, c1852h2, (InterfaceC25604n) obj, iM16738m, i14);
                    return Unit.f64582a;
                }
            };
        }
    }
}
