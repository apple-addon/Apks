package Sb;

import C3.C0993k;
import S.C2062f1;
import android.app.Activity;
import android.view.View;
import com.apple.android.music.common.MainActivity;
import com.apple.android.music.common.MainActivityViewModel;
import com.apple.android.music.utils.ExtensionsKt;
import java.util.WeakHashMap;
import p446w0.k6;
import p506z0.C6994q;
import p506z0.InterfaceC6988n;
import p506z0.InterfaceC7000t0;

/* JADX INFO: renamed from: Sb.v, reason: case insensitive filesystem */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes3.dex */
public final class C2298v {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final C2298v f20504a = new C2298v();

    /* JADX WARN: Multi-variable type inference failed */
    public static float c(InterfaceC6988n interfaceC6988n) {
        InterfaceC7000t0 interfaceC7000t0G;
        InterfaceC7000t0 interfaceC7000t0G2;
        interfaceC6988n.P(-222726552);
        WeakHashMap<View, S.w1> weakHashMap = S.w1.f18866x;
        float fA = S.x1.b(S.w1.a.c(interfaceC6988n).l, interfaceC6988n).a();
        Activity activity = (Activity) interfaceC6988n.y(p110f.g.f57458a);
        interfaceC6988n.P(313589911);
        boolean z10 = activity instanceof MainActivity;
        if (z10) {
            p089e.i iVar = (p089e.i) activity;
            new C2257p(iVar);
            p445vi.d dVarB = kotlin.jvm.internal.G.f62970a.b(MainActivityViewModel.class);
            new C2264q(iVar);
            new r(iVar);
            androidx.lifecycle.f0 viewModelStore = iVar.getViewModelStore();
            androidx.lifecycle.e0.c defaultViewModelProviderFactory = iVar.getDefaultViewModelProviderFactory();
            p413u3.d dVarC = C0993k.c(defaultViewModelProviderFactory, "factory", viewModelStore, defaultViewModelProviderFactory, iVar.getDefaultViewModelCreationExtras());
            String strH = dVarB.h();
            if (strH == null) {
                throw new IllegalArgumentException("Local and anonymous classes can not be ViewModels");
            }
            interfaceC7000t0G = com.apple.android.music.library3.librarypin.j.g(((MainActivityViewModel) dVarC.a("androidx.lifecycle.ViewModelProvider.DefaultKey:".concat(strH), dVarB)).getLiveNavTabsHeight(), interfaceC6988n);
        } else {
            interfaceC7000t0G = null;
        }
        interfaceC6988n.J();
        Integer num = interfaceC7000t0G != null ? (Integer) interfaceC7000t0G.getValue() : null;
        interfaceC6988n.P(313598249);
        O1.f fVar = num == null ? null : new O1.f(ExtensionsKt.v(interfaceC6988n, num.intValue()));
        interfaceC6988n.J();
        float f10 = fVar != null ? fVar.f14397a : 0;
        interfaceC6988n.P(313600090);
        if (z10) {
            p089e.i iVar2 = (p089e.i) activity;
            new C2277s(iVar2);
            p445vi.d dVarB2 = kotlin.jvm.internal.G.f62970a.b(MainActivityViewModel.class);
            new C2284t(iVar2);
            new C2291u(iVar2);
            androidx.lifecycle.f0 viewModelStore2 = iVar2.getViewModelStore();
            androidx.lifecycle.e0.c defaultViewModelProviderFactory2 = iVar2.getDefaultViewModelProviderFactory();
            p413u3.d dVarC2 = C0993k.c(defaultViewModelProviderFactory2, "factory", viewModelStore2, defaultViewModelProviderFactory2, iVar2.getDefaultViewModelCreationExtras());
            String strH2 = dVarB2.h();
            if (strH2 == null) {
                throw new IllegalArgumentException("Local and anonymous classes can not be ViewModels");
            }
            interfaceC7000t0G2 = com.apple.android.music.library3.librarypin.j.g(((MainActivityViewModel) dVarC2.a("androidx.lifecycle.ViewModelProvider.DefaultKey:".concat(strH2), dVarB2)).getLiveMiniPlayerHeight(), interfaceC6988n);
        } else {
            interfaceC7000t0G2 = null;
        }
        interfaceC6988n.J();
        Integer num2 = interfaceC7000t0G2 != null ? (Integer) interfaceC7000t0G2.getValue() : null;
        O1.f fVar2 = num2 != null ? new O1.f(ExtensionsKt.v(interfaceC6988n, num2.intValue())) : null;
        float f11 = fVar2 != null ? fVar2.f14397a : 0;
        O1.f.g(fA);
        O1.f.g(f10);
        O1.f.g(f11);
        float f12 = fA + f10 + f11;
        interfaceC6988n.J();
        return f12;
    }

    public static S.T0 d(float f10, InterfaceC6988n interfaceC6988n, int i10, int i11) {
        interfaceC6988n.P(-1482219382);
        if ((i11 & 1) != 0) {
            f10 = 0;
        }
        S.T0 t0B = S.O0.b(0.0f, 0.0f, 0.0f, c(interfaceC6988n) + f10, 7);
        interfaceC6988n.J();
        return t0B;
    }

    public static S.T0 e(boolean z10, float f10, InterfaceC6988n interfaceC6988n, int i10, int i11) {
        interfaceC6988n.P(2138065039);
        if ((i11 & 1) != 0) {
            z10 = true;
        }
        if ((i11 & 2) != 0) {
            f10 = 0;
        }
        S.T0 t0B = S.O0.b(0.0f, f(z10, interfaceC6988n), 0.0f, c(interfaceC6988n) + f10, 5);
        interfaceC6988n.J();
        return t0B;
    }

    public static float f(boolean z10, InterfaceC6988n interfaceC6988n) {
        interfaceC6988n.P(-1156410150);
        WeakHashMap<View, S.w1> weakHashMap = S.w1.f18866x;
        float fD = S.x1.b(S.w1.a.c(interfaceC6988n).l, interfaceC6988n).d() + (z10 ? k6.f79333a : 0);
        interfaceC6988n.J();
        return fD;
    }

    public static S.T0 g(boolean z10, InterfaceC6988n interfaceC6988n, int i10, int i11) {
        interfaceC6988n.P(2006454806);
        if ((i11 & 1) != 0) {
            z10 = true;
        }
        S.T0 t0B = S.O0.b(0.0f, f(z10, interfaceC6988n), 0.0f, 0.0f, 13);
        interfaceC6988n.J();
        return t0B;
    }

    public final void a(InterfaceC6988n interfaceC6988n, int i10) {
        C6994q c6994qI = interfaceC6988n.i(1221929821);
        if ((i10 & 3) == 2 && c6994qI.j()) {
            c6994qI.I();
        } else {
            E1.M.c(C2062f1.f(O0.i.a.f14365a, c(c6994qI)), c6994qI);
        }
        p506z0.S0 s0A0 = c6994qI.a0();
        if (s0A0 != null) {
            s0A0.f85921d = new C2250o(i10, 0, this);
        }
    }

    public final void b(InterfaceC6988n interfaceC6988n, int i10) {
        C6994q c6994qI = interfaceC6988n.i(-1290869127);
        if ((i10 & 19) == 18 && c6994qI.j()) {
            c6994qI.I();
        } else {
            E1.M.c(C2062f1.f(O0.i.a.f14365a, f(true, c6994qI)), c6994qI);
        }
        p506z0.S0 s0A0 = c6994qI.a0();
        if (s0A0 != null) {
            s0A0.f85921d = new C2243n(i10, 0, this);
        }
    }
}
