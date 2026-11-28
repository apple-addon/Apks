package Ba;

import C3.C0984b;
import I.C1239g;
import I.C1250l0;
import I.C1251m;
import K.C1565w;
import Qj.InterfaceC1833h;
import Qj.m0;
import Qj.z0;
import S.C2062f1;
import S.C2076l;
import S.w1;
import S.x1;
import U.InterfaceC2412l;
import V0.AbstractC2555v;
import V0.C2558y;
import android.annotation.SuppressLint;
import android.app.Activity;
import android.content.ActivityNotFoundException;
import android.content.ComponentCallbacks2;
import android.content.res.ColorStateList;
import android.graphics.ColorMatrix;
import android.graphics.ColorMatrixColorFilter;
import android.graphics.drawable.Drawable;
import android.graphics.drawable.GradientDrawable;
import android.graphics.drawable.LayerDrawable;
import android.view.View;
import androidx.lifecycle.InterfaceC2919q;
import com.apple.android.music.R;
import com.apple.android.music.common.MainActivityViewModel;
import com.apple.android.music.playback.BR;
import com.apple.android.music.utils.ExtensionsKt;
import com.apple.android.music.viewmodel.FloatingElementsViewModel;
import java.util.Arrays;
import java.util.WeakHashMap;
import kotlin.Pair;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import p506z0.C6994q;
import p506z0.D1;
import p506z0.InterfaceC6988n;
import p506z0.InterfaceC7000t0;
import p506z0.S0;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes3.dex */
public final class j0 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final j0 f1143a = new j0();

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public static final float f1144b = ((Number) p425ui.j.k(Float.valueOf(0.55f), new p425ui.a(0.0f, 1.0f))).floatValue();

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public static final float f1145c = ((Number) p425ui.j.k(Float.valueOf(0.6f), new p425ui.a(0.0f, 1.0f))).floatValue();

    /* JADX INFO: compiled from: MusicApp */
    @p150gi.e(c = "com.apple.android.music.scaffold.FloatingElement$connectActionToListScroll$1$1", f = "FloatingElement.kt", l = {BR.sideImage}, m = "invokeSuspend")
    public static final class a extends p150gi.i implements p308oi.p<Nj.G, Continuation<? super Unit>, Object> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public int f1146a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public final /* synthetic */ boolean f1147b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public final /* synthetic */ U.L f1148c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        public final /* synthetic */ Qj.j0<Boolean> f1149d;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        public final /* synthetic */ int f1150e;

        /* JADX INFO: renamed from: Ba.j0$a$a, reason: collision with other inner class name */
        /* JADX INFO: compiled from: MusicApp */
        public static final class C0015a<T> implements InterfaceC1833h {

            /* JADX INFO: renamed from: a, reason: collision with root package name */
            public final /* synthetic */ Qj.j0<Boolean> f1151a;

            /* JADX INFO: renamed from: b, reason: collision with root package name */
            public final /* synthetic */ int f1152b;

            public C0015a(Qj.j0<Boolean> j0Var, int i10) {
                this.f1151a = j0Var;
                this.f1152b = i10;
            }

            @Override // Qj.InterfaceC1833h
            public final Object emit(Object obj, Continuation continuation) {
                Integer num = (Integer) obj;
                Object objEmit = this.f1151a.emit(Boolean.valueOf(num != null && num.intValue() == this.f1152b), continuation);
                return objEmit == p129fi.a.COROUTINE_SUSPENDED ? objEmit : Unit.f62964a;
            }
        }

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public a(boolean z10, U.L l, Qj.j0<Boolean> j0Var, int i10, Continuation<? super a> continuation) {
            super(2, continuation);
            this.f1147b = z10;
            this.f1148c = l;
            this.f1149d = j0Var;
            this.f1150e = i10;
        }

        @Override // p150gi.a
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return new a(this.f1147b, this.f1148c, this.f1149d, this.f1150e, continuation);
        }

        @Override // p308oi.p
        public final Object invoke(Nj.G g10, Continuation<? super Unit> continuation) {
            return ((a) create(g10, continuation)).invokeSuspend(Unit.f62964a);
        }

        @Override // p150gi.a
        public final Object invokeSuspend(Object obj) {
            p129fi.a aVar = p129fi.a.COROUTINE_SUSPENDED;
            int i10 = this.f1146a;
            if (i10 == 0) {
                p020ai.r.b(obj);
                final boolean z10 = this.f1147b;
                final U.L l = this.f1148c;
                m0 m0VarL = C4.f.l(new p308oi.a() { // from class: Ba.i0
                    @Override // p308oi.a
                    public final Object invoke() {
                        boolean z11 = z10;
                        U.L l10 = l;
                        if (z11) {
                            return Integer.valueOf(l10.h());
                        }
                        InterfaceC2412l interfaceC2412l = (InterfaceC2412l) p042bi.v.m0(l10.j().h());
                        if (interfaceC2412l != null) {
                            return Integer.valueOf(interfaceC2412l.getIndex());
                        }
                        return null;
                    }
                });
                C0015a c0015a = new C0015a(this.f1149d, this.f1150e);
                this.f1146a = 1;
                if (m0VarL.collect(c0015a, this) == aVar) {
                    return aVar;
                }
            } else {
                if (i10 != 1) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                p020ai.r.b(obj);
            }
            return Unit.f62964a;
        }
    }

    public static final void c(LayerDrawable layerDrawable, l0 scheme) {
        kotlin.jvm.internal.l.g(layerDrawable, "<this>");
        kotlin.jvm.internal.l.g(scheme, "scheme");
        Drawable drawableFindDrawableByLayerId = layerDrawable.findDrawableByLayerId(R.id.artwork_color_scheme_layer);
        Drawable drawable = null;
        Drawable drawableMutate = drawableFindDrawableByLayerId != null ? drawableFindDrawableByLayerId.mutate() : null;
        GradientDrawable gradientDrawable = drawableMutate instanceof GradientDrawable ? (GradientDrawable) drawableMutate : null;
        boolean z10 = scheme.f1161a;
        int iB = p347qi.a.b((z10 ? f1145c : f1144b) * 255);
        if (scheme.equals(l0.f1160c)) {
            Drawable drawable2 = com.apple.android.music.U.a().getDrawable(R.drawable.layer_apple_material);
            GradientDrawable gradientDrawable2 = drawable2 instanceof GradientDrawable ? (GradientDrawable) drawable2 : null;
            if (gradientDrawable2 != null) {
                h(gradientDrawable2, iB);
                Unit unit = Unit.f62964a;
            } else {
                gradientDrawable2 = null;
            }
            layerDrawable.setDrawableByLayerId(R.id.material_layer, gradientDrawable2);
            if (gradientDrawable != null) {
                gradientDrawable.setColorFilter(null);
            }
        } else {
            Drawable drawable3 = com.apple.android.music.U.a().getDrawable(z10 ? R.drawable.layer_apple_material_dark : R.drawable.layer_apple_material_light);
            GradientDrawable gradientDrawable3 = drawable3 instanceof GradientDrawable ? (GradientDrawable) drawable3 : null;
            if (gradientDrawable3 != null) {
                h(gradientDrawable3, iB);
                Unit unit2 = Unit.f62964a;
                drawable = gradientDrawable3;
            }
            layerDrawable.setDrawableByLayerId(R.id.material_layer, drawable);
            ColorMatrix colorMatrix = new ColorMatrix();
            colorMatrix.setSaturation(2.2f);
            if (gradientDrawable != null) {
                gradientDrawable.setColorFilter(new ColorMatrixColorFilter(colorMatrix));
            }
        }
        if (gradientDrawable != null) {
            gradientDrawable.setColor(scheme.f1162b.invoke().intValue());
        }
        if (gradientDrawable != null) {
            h(gradientDrawable, iB);
        }
    }

    public static O0.i d(O0.i iVar, l0 l0Var) {
        kotlin.jvm.internal.l.g(iVar, "<this>");
        return (l0Var == null || l0Var.equals(l0.f1160c)) ? iVar : S0.l.a(iVar, new c0(l0Var, 0));
    }

    public static void h(GradientDrawable gradientDrawable, int i10) {
        gradientDrawable.mutate();
        ColorStateList color = gradientDrawable.getColor();
        gradientDrawable.setColor(color != null ? color.withAlpha(i10) : null);
    }

    /* JADX WARN: Multi-variable type inference failed */
    public final void a(InterfaceC6988n interfaceC6988n, int i10) {
        float f10;
        int i11 = 0;
        C6994q c6994qI = interfaceC6988n.i(-232015918);
        if ((i10 & 1) == 0 && c6994qI.j()) {
            c6994qI.I();
        } else {
            c6994qI.P(-351148074);
            ComponentCallbacks2 componentCallbacks2 = (Activity) c6994qI.y(p110f.g.f57458a);
            if (!(componentCallbacks2 instanceof p089e.i)) {
                throw new ActivityNotFoundException(F9.j.c("Activity (", componentCallbacks2 != null ? C0984b.f(componentCallbacks2) : null, ") is not a ViewModelStoreOwner"));
            }
            androidx.lifecycle.g0 g0Var = (androidx.lifecycle.g0) componentCallbacks2;
            androidx.lifecycle.b0 b0VarA = p393t3.b.a(kotlin.jvm.internal.G.f62970a.b(MainActivityViewModel.class), g0Var, g0Var instanceof InterfaceC2919q ? ((InterfaceC2919q) g0Var).getDefaultViewModelCreationExtras() : p374s3.a.C0822a.f75177b, c6994qI);
            c6994qI.Y(false);
            MainActivityViewModel mainActivityViewModel = (MainActivityViewModel) b0VarA;
            float f11 = kotlin.jvm.internal.l.c((Boolean) com.apple.android.music.library3.librarypin.j.g(mainActivityViewModel.isBottomGradientVisible(), c6994qI).getValue(), Boolean.TRUE) ? 1.0f : 0.0f;
            C1250l0 c1250l0E = C1251m.e(0.0f, 200.0f, null, 5);
            String name = View.ALPHA.getName();
            kotlin.jvm.internal.l.f(name, "getName(...)");
            D1 d1B = C1239g.b(f11, c1250l0E, name, c6994qI, 48, 20);
            InterfaceC7000t0 interfaceC7000t0F = com.apple.android.music.library3.librarypin.j.f(mainActivityViewModel.getLiveNavTabsHeight(), 0, c6994qI, 48);
            WeakHashMap<View, w1> weakHashMap = w1.f18866x;
            float fA = x1.b(w1.a.c(c6994qI).f18871e, c6994qI).a();
            if (((Integer) interfaceC7000t0F.getValue()).intValue() > 0) {
                c6994qI.P(1680271632);
                Integer num = (Integer) interfaceC7000t0F.getValue();
                kotlin.jvm.internal.l.f(num, "BottomGradient$lambda$18(...)");
                f10 = ExtensionsKt.v(c6994qI, num.intValue());
                c6994qI.Y(false);
            } else {
                c6994qI.P(1680326409);
                f10 = E1.M.f(c6994qI, R.dimen.system_bars_alpha_gradient_extension);
                c6994qI.Y(false);
            }
            float f12 = 0;
            if (O1.f.a(fA, f12) > 0) {
                f12 = fA + f10;
            }
            InterfaceC7000t0 interfaceC7000t0F2 = com.apple.android.music.library3.librarypin.j.f(mainActivityViewModel.getMusicContentContainerGradientsBaseColor(), Integer.valueOf(F3.m.L(p411u1.a.a(c6994qI, R.color.background_color))), c6994qI, 0);
            InterfaceC7000t0 interfaceC7000t0F3 = com.apple.android.music.library3.librarypin.j.f(mainActivityViewModel.getMusicContentContainerBottomGradientOverlayColor(), 0, c6994qI, 48);
            Integer num2 = (Integer) interfaceC7000t0F2.getValue();
            kotlin.jvm.internal.l.f(num2, "BottomGradient$lambda$19(...)");
            long jC = F3.m.c(num2.intValue());
            Integer num3 = (Integer) interfaceC7000t0F3.getValue();
            kotlin.jvm.internal.l.f(num3, "BottomGradient$lambda$20(...)");
            Pair[] pairArr = {new Pair(Float.valueOf(0.0f), new C2558y(C2558y.f23310h)), new Pair(Float.valueOf(1.0f), new C2558y(F3.m.A(F3.m.c(num3.intValue()), jC)))};
            O0.i iVarI = C2062f1.i(C2062f1.e(O0.i.a.f14365a, 1.0f), f12);
            c6994qI.P(-638486337);
            boolean zO = c6994qI.O(d1B);
            Object objA = c6994qI.A();
            if (zO || objA == InterfaceC6988n.a.f86081a) {
                objA = new a0(d1B, i11);
                c6994qI.t(objA);
            }
            c6994qI.Y(false);
            C2076l.a(C1565w.a(V0.L.a(iVarI, (p308oi.l) objA), AbstractC2555v.a.h((Pair[]) Arrays.copyOf(pairArr, 2), 0.0f, 0.0f, 14), null, 6), c6994qI, 0);
        }
        S0 s0A0 = c6994qI.a0();
        if (s0A0 != null) {
            s0A0.f85921d = new b0(this, i10);
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    public final void b(InterfaceC6988n interfaceC6988n, int i10) {
        C6994q c6994qI = interfaceC6988n.i(1224811524);
        if ((i10 & 1) == 0 && c6994qI.j()) {
            c6994qI.I();
        } else {
            c6994qI.P(-351148074);
            ComponentCallbacks2 componentCallbacks2 = (Activity) c6994qI.y(p110f.g.f57458a);
            if (!(componentCallbacks2 instanceof p089e.i)) {
                throw new ActivityNotFoundException(F9.j.c("Activity (", componentCallbacks2 != null ? C0984b.f(componentCallbacks2) : null, ") is not a ViewModelStoreOwner"));
            }
            androidx.lifecycle.g0 g0Var = (androidx.lifecycle.g0) componentCallbacks2;
            androidx.lifecycle.b0 b0VarA = p393t3.b.a(kotlin.jvm.internal.G.f62970a.b(MainActivityViewModel.class), g0Var, g0Var instanceof InterfaceC2919q ? ((InterfaceC2919q) g0Var).getDefaultViewModelCreationExtras() : p374s3.a.C0822a.f75177b, c6994qI);
            c6994qI.Y(false);
            MainActivityViewModel mainActivityViewModel = (MainActivityViewModel) b0VarA;
            float f10 = kotlin.jvm.internal.l.c((Boolean) com.apple.android.music.library3.librarypin.j.g(mainActivityViewModel.isTopGradientVisible(), c6994qI).getValue(), Boolean.TRUE) ? 1.0f : 0.0f;
            C1250l0 c1250l0E = C1251m.e(0.0f, 200.0f, null, 5);
            String name = View.ALPHA.getName();
            kotlin.jvm.internal.l.f(name, "getName(...)");
            D1 d1B = C1239g.b(f10, c1250l0E, name, c6994qI, 48, 20);
            Integer num = (Integer) com.apple.android.music.library3.librarypin.j.f(mainActivityViewModel.getLiveStatusBarHeight(), 0, c6994qI, 48).getValue();
            kotlin.jvm.internal.l.f(num, "TopGradient$lambda$10(...)");
            float fV = ExtensionsKt.v(c6994qI, num.intValue()) * 2;
            InterfaceC7000t0 interfaceC7000t0F = com.apple.android.music.library3.librarypin.j.f(mainActivityViewModel.getMusicContentContainerGradientsBaseColor(), Integer.valueOf(F3.m.L(p411u1.a.a(c6994qI, R.color.background_color))), c6994qI, 0);
            InterfaceC7000t0 interfaceC7000t0F2 = com.apple.android.music.library3.librarypin.j.f(mainActivityViewModel.getMusicContentContainerTopGradientOverlayColor(), 0, c6994qI, 48);
            Integer num2 = (Integer) interfaceC7000t0F.getValue();
            kotlin.jvm.internal.l.f(num2, "TopGradient$lambda$11(...)");
            long jC = F3.m.c(num2.intValue());
            Integer num3 = (Integer) interfaceC7000t0F2.getValue();
            kotlin.jvm.internal.l.f(num3, "TopGradient$lambda$12(...)");
            Pair[] pairArr = {new Pair(Float.valueOf(0.0f), new C2558y(F3.m.A(F3.m.c(num3.intValue()), jC))), new Pair(Float.valueOf(1.0f), new C2558y(C2558y.f23310h))};
            O0.i iVarI = C2062f1.i(C2062f1.e(O0.i.a.f14365a, 1.0f), fV);
            c6994qI.P(-668957605);
            boolean zO = c6994qI.O(d1B);
            Object objA = c6994qI.A();
            if (zO || objA == InterfaceC6988n.a.f86081a) {
                objA = new W(d1B, 0);
                c6994qI.t(objA);
            }
            c6994qI.Y(false);
            C2076l.a(C1565w.a(V0.L.a(iVarI, (p308oi.l) objA), AbstractC2555v.a.h((Pair[]) Arrays.copyOf(pairArr, 2), 0.0f, 0.0f, 14), null, 6), c6994qI, 0);
        }
        S0 s0A0 = c6994qI.a0();
        if (s0A0 != null) {
            s0A0.f85921d = new Z(i10, 0, this);
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    @SuppressLint({"ComposableNaming"})
    public final void e(final U.L lazyListState, final int i10, final boolean z10, final p308oi.l<? super Boolean, Unit> action, InterfaceC6988n interfaceC6988n, final int i11) {
        int i12;
        int i13;
        boolean z11;
        Qj.j0 j0Var;
        kotlin.jvm.internal.l.g(lazyListState, "lazyListState");
        kotlin.jvm.internal.l.g(action, "action");
        C6994q c6994qI = interfaceC6988n.i(-58026386);
        if ((i11 & 6) == 0) {
            i12 = (c6994qI.O(lazyListState) ? 4 : 2) | i11;
        } else {
            i12 = i11;
        }
        if ((i11 & 48) == 0) {
            i13 = i10;
            i12 |= c6994qI.e(i13) ? 32 : 16;
        } else {
            i13 = i10;
        }
        if ((i11 & BR.showDescription) == 0) {
            z11 = z10;
            i12 |= c6994qI.c(z11) ? 256 : 128;
        } else {
            z11 = z10;
        }
        if ((i11 & 3072) == 0) {
            i12 |= c6994qI.C(action) ? com.google.android.exoplayer2.C.ROLE_FLAG_ENHANCED_DIALOG_INTELLIGIBILITY : 1024;
        }
        if ((i12 & 1171) == 1170 && c6994qI.j()) {
            c6994qI.I();
        } else {
            c6994qI.P(2034768983);
            Object objA = c6994qI.A();
            InterfaceC6988n.a.C0912a c0912a = InterfaceC6988n.a.f86081a;
            if (objA == c0912a) {
                objA = z0.a(Boolean.FALSE);
                c6994qI.t(objA);
            }
            Qj.j0 j0Var2 = (Qj.j0) objA;
            c6994qI.Y(false);
            Integer numValueOf = Integer.valueOf(i13);
            Boolean boolValueOf = Boolean.valueOf(z11);
            c6994qI.P(2034773771);
            boolean zC = ((i12 & 14) == 4) | ((i12 & 896) == 256) | c6994qI.C(j0Var2) | ((i12 & 112) == 32);
            Object objA2 = c6994qI.A();
            if (zC || objA2 == c0912a) {
                int i14 = i13;
                j0Var = j0Var2;
                a aVar = new a(z10, lazyListState, j0Var, i14, null);
                c6994qI.t(aVar);
                objA2 = aVar;
            } else {
                j0Var = j0Var2;
            }
            c6994qI.Y(false);
            p506z0.V.e(lazyListState, numValueOf, boolValueOf, (p308oi.p) objA2, c6994qI);
            InterfaceC7000t0 interfaceC7000t0C = C4.f.c(j0Var, c6994qI);
            InterfaceC7000t0 interfaceC7000t0J = C4.f.j(action, c6994qI);
            Boolean bool = (Boolean) interfaceC7000t0C.getValue();
            bool.getClass();
            c6994qI.P(2034795022);
            boolean zO = c6994qI.O(interfaceC7000t0J) | c6994qI.O(interfaceC7000t0C);
            Object objA3 = c6994qI.A();
            if (zO || objA3 == c0912a) {
                objA3 = new d0(interfaceC7000t0J, 0, interfaceC7000t0C);
                c6994qI.t(objA3);
            }
            c6994qI.Y(false);
            p506z0.V.c(bool, (p308oi.l) objA3, c6994qI);
        }
        S0 s0A0 = c6994qI.a0();
        if (s0A0 != null) {
            s0A0.f85921d = new p308oi.p() { // from class: Ba.e0
                @Override // p308oi.p
                public final Object invoke(Object obj, Object obj2) {
                    ((Integer) obj2).getClass();
                    int iM = com.apple.android.music.library3.librarypin.o.m(i11 | 1);
                    boolean z12 = z10;
                    p308oi.l<? super Boolean, Unit> lVar = action;
                    this.f1107a.e(lazyListState, i10, z12, lVar, (InterfaceC6988n) obj, iM);
                    return Unit.f62964a;
                }
            };
        }
    }

    @SuppressLint({"ComposableNaming"})
    public final void f(int i10, int i11, U.L l, InterfaceC6988n interfaceC6988n) {
        j0 j0Var;
        int i12;
        U.L l10;
        C6994q c6994qI = interfaceC6988n.i(-917644468);
        int i13 = (c6994qI.O(l) ? 4 : 2) | i11 | (c6994qI.e(i10) ? 32 : 16);
        if ((i13 & BR.forceLyricsButtonEnabled) == 146 && c6994qI.j()) {
            c6994qI.I();
            j0Var = this;
            i12 = i10;
            l10 = l;
        } else {
            androidx.lifecycle.g0 g0VarA = p393t3.a.a(c6994qI);
            if (g0VarA == null) {
                throw new IllegalStateException("No ViewModelStoreOwner was provided via LocalViewModelStoreOwner");
            }
            FloatingElementsViewModel floatingElementsViewModel = (FloatingElementsViewModel) p393t3.b.a(kotlin.jvm.internal.G.f62970a.b(FloatingElementsViewModel.class), g0VarA, g0VarA instanceof InterfaceC2919q ? ((InterfaceC2919q) g0VarA).getDefaultViewModelCreationExtras() : p374s3.a.C0822a.f75177b, c6994qI);
            c6994qI.P(622394631);
            boolean zC = c6994qI.C(floatingElementsViewModel);
            Object objA = c6994qI.A();
            if (zC || objA == InterfaceC6988n.a.f86081a) {
                objA = new X(floatingElementsViewModel, 0);
                c6994qI.t(objA);
            }
            c6994qI.Y(false);
            j0Var = this;
            i12 = i10;
            l10 = l;
            j0Var.e(l10, i12, false, (p308oi.l) objA, c6994qI, (i13 & 112) | (i13 & 14) | BR.showDescription | 24576);
        }
        S0 s0A0 = c6994qI.a0();
        if (s0A0 != null) {
            s0A0.f85921d = new Y(j0Var, l10, i12, i11);
        }
    }

    @SuppressLint({"ComposableNaming"})
    public final void g(U.L lazyListState, InterfaceC6988n interfaceC6988n, final int i10) {
        int i11;
        final j0 j0Var;
        final U.L l;
        kotlin.jvm.internal.l.g(lazyListState, "lazyListState");
        C6994q c6994qI = interfaceC6988n.i(-338780326);
        if ((i10 & 6) == 0) {
            i11 = (c6994qI.O(lazyListState) ? 4 : 2) | i10;
        } else {
            i11 = i10;
        }
        if ((i10 & 48) == 0) {
            i11 |= c6994qI.e(0) ? 32 : 16;
        }
        if ((i10 & BR.showDescription) == 0) {
            i11 |= c6994qI.O(this) ? 256 : 128;
        }
        if ((i11 & BR.forceLyricsButtonEnabled) == 146 && c6994qI.j()) {
            c6994qI.I();
            j0Var = this;
            l = lazyListState;
        } else {
            androidx.lifecycle.g0 g0VarA = p393t3.a.a(c6994qI);
            if (g0VarA == null) {
                throw new IllegalStateException("No ViewModelStoreOwner was provided via LocalViewModelStoreOwner");
            }
            FloatingElementsViewModel floatingElementsViewModel = (FloatingElementsViewModel) p393t3.b.a(kotlin.jvm.internal.G.f62970a.b(FloatingElementsViewModel.class), g0VarA, g0VarA instanceof InterfaceC2919q ? ((InterfaceC2919q) g0VarA).getDefaultViewModelCreationExtras() : p374s3.a.C0822a.f75177b, c6994qI);
            c6994qI.P(-1415070144);
            boolean zC = c6994qI.C(floatingElementsViewModel);
            Object objA = c6994qI.A();
            if (zC || objA == InterfaceC6988n.a.f86081a) {
                objA = new f0(floatingElementsViewModel, 0);
                c6994qI.t(objA);
            }
            c6994qI.Y(false);
            j0Var = this;
            l = lazyListState;
            j0Var.e(l, 0, true, (p308oi.l) objA, c6994qI, (i11 & 14) | BR.showDescription | (i11 & 112) | ((i11 << 6) & 57344));
        }
        S0 s0A0 = c6994qI.a0();
        if (s0A0 != null) {
            s0A0.f85921d = new p308oi.p() { // from class: Ba.g0
                @Override // p308oi.p
                public final Object invoke(Object obj, Object obj2) {
                    ((Integer) obj2).getClass();
                    int iM = com.apple.android.music.library3.librarypin.o.m(i10 | 1);
                    this.f1121a.g(l, (InterfaceC6988n) obj, iM);
                    return Unit.f62964a;
                }
            };
        }
    }

    /* JADX INFO: compiled from: MusicApp */
    public static final class b implements p506z0.Q {
        @Override // p506z0.Q
        public final void dispose() {
        }
    }
}
