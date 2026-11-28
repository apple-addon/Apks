package p036bc;

import H0.h;
import H0.i;
import Rb.I;
import Rb.n;
import android.content.res.Configuration;
import android.content.res.Resources;
import android.os.Build;
import androidx.compose.ui.platform.AndroidCompositionLocals_androidKt;
import com.apple.android.music.R;
import com.apple.android.music.library3.librarypin.o;
import com.apple.applemediaservices.onboardingkit.theme.OnBoardingKitColorScheme;
import com.apple.applemediaservices.onboardingkit.theme.OnBoardingKitThemeKt;
import com.apple.applemediaservices.onboardingkit.theme.OnBoardingKitTypography;
import kotlin.Pair;
import kotlin.Unit;
import p024b0.C3026n0;
import p308oi.p;
import p446w0.C6464o0;
import p506z0.C6994q;
import p506z0.E1;
import p506z0.F;
import p506z0.InterfaceC6988n;
import p506z0.P0;
import p506z0.S0;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes3.dex */
public final class e {

    /* JADX INFO: compiled from: MusicApp */
    public /* synthetic */ class a {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public static final /* synthetic */ int[] f35675a;

        static {
            int[] iArr = new int[W8.a.values().length];
            try {
                iArr[W8.a.CLASS_1.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                iArr[W8.a.CLASS_2.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                iArr[W8.a.CLASS_3.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            try {
                iArr[W8.a.CLASS_4.ordinal()] = 4;
            } catch (NoSuchFieldError unused4) {
            }
            try {
                iArr[W8.a.CLASS_5.ordinal()] = 5;
            } catch (NoSuchFieldError unused5) {
            }
            try {
                iArr[W8.a.CLASS_6.ordinal()] = 6;
            } catch (NoSuchFieldError unused6) {
            }
            f35675a = iArr;
        }
    }

    public static final void a(h hVar, InterfaceC6988n interfaceC6988n, int i10) {
        C6994q c6994qI = interfaceC6988n.i(-2052792352);
        int i11 = (c6994qI.C(hVar) ? 4 : 2) | i10;
        if ((i11 & 3) == 2 && c6994qI.j()) {
            c6994qI.I();
        } else {
            E1 e10 = n.f17009d;
            OnBoardingKitColorScheme onBoardingKitColorScheme = new OnBoardingKitColorScheme(((p036bc.a) c6994qI.y(e10)).f35623J, ((p036bc.a) c6994qI.y(e10)).f35642b, ((p036bc.a) c6994qI.y(e10)).f35662t, ((p036bc.a) c6994qI.y(e10)).f35663u, ((p036bc.a) c6994qI.y(e10)).f35667z, null);
            E1 e11 = n.f17010e;
            OnBoardingKitThemeKt.OnBoardingKitTheme(onBoardingKitColorScheme, new OnBoardingKitTypography(((g) c6994qI.y(e11)).f35689B.d(c6994qI), ((g) c6994qI.y(e11)).l.d(c6994qI), ((g) c6994qI.y(e11)).w.d(c6994qI), ((g) c6994qI.y(e11)).f35701d.d(c6994qI)), I.a(c6994qI), hVar, c6994qI, (i11 << 9) & 7168, 0);
        }
        S0 s0A0 = c6994qI.a0();
        if (s0A0 != null) {
            s0A0.f85921d = new C3026n0(i10, 1, hVar);
        }
    }

    public static final void b(final boolean z10, final h hVar, InterfaceC6988n interfaceC6988n, final int i10, final int i11) {
        int i12;
        l lVar;
        Pair pair;
        C6994q c6994qI = interfaceC6988n.i(-618444347);
        if ((i10 & 6) == 0) {
            i12 = (((i11 & 1) == 0 && c6994qI.c(z10)) ? 4 : 2) | i10;
        } else {
            i12 = i10;
        }
        if ((i10 & 48) == 0) {
            i12 |= c6994qI.C(hVar) ? 32 : 16;
        }
        if ((i12 & 19) == 18 && c6994qI.j()) {
            c6994qI.I();
        } else {
            c6994qI.z0();
            if ((i10 & 1) != 0 && !c6994qI.g0()) {
                c6994qI.I();
                int i13 = i11 & 1;
            } else if ((i11 & 1) != 0) {
                z10 = B3.h.m(c6994qI);
            }
            c6994qI.Z();
            W8.e.f24820a.getClass();
            switch (a.f35675a[W8.e.a(c6994qI).ordinal()]) {
                case 1:
                    lVar = m.f35840a;
                    break;
                case 2:
                    lVar = n.f35843a;
                    break;
                case 3:
                    lVar = o.f35846a;
                    break;
                case 4:
                    lVar = p.f35849a;
                    break;
                case 5:
                    lVar = q.f35852a;
                    break;
                case 6:
                    lVar = r.f35855a;
                    break;
                default:
                    throw new p020ai.n();
            }
            boolean z11 = ((Resources) c6994qI.y(AndroidCompositionLocals_androidKt.f29973c)).getBoolean(R.bool.is_ligature_script);
            if (z10) {
                pair = new Pair(z11 ? j.f35806a : i.f35805a, k.f35807a);
            } else {
                pair = new Pair(z11 ? u.f35861a : t.f35860a, v.f35862a);
            }
            p036bc.a aVar = (p036bc.a) pair.component1();
            C6464o0 c6464o0 = (C6464o0) pair.component2();
            c6994qI.P(935668378);
            boolean z12 = Build.VERSION.SDK_INT >= 31 && ((Configuration) c6994qI.y(AndroidCompositionLocals_androidKt.f29971a)).fontWeightAdjustment > 0;
            c6994qI.Y(false);
            F.b(new P0[]{n.f17008c.b(lVar), n.f17009d.b(aVar), n.f17010e.b(x.f35864a.invoke(Boolean.valueOf(z12))), n.f17011f.b(w.f35863a)}, i.c(133496453, true, new d(c6464o0, hVar), c6994qI), c6994qI, 56);
        }
        S0 s0A0 = c6994qI.a0();
        if (s0A0 != null) {
            s0A0.f85921d = new p() { // from class: bc.b
                @Override // p308oi.p
                public final Object invoke(Object obj, Object obj2) {
                    ((Integer) obj2).getClass();
                    int iM = o.m(i10 | 1);
                    h hVar2 = hVar;
                    int i14 = i11;
                    e.b(z10, hVar2, (InterfaceC6988n) obj, iM, i14);
                    return Unit.f62964a;
                }
            };
        }
    }
}
