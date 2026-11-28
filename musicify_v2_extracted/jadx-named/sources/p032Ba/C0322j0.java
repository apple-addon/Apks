package p032Ba;

import ai.C8541r;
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
import androidx.lifecycle.AbstractC9159b0;
import androidx.lifecycle.InterfaceC9169g0;
import androidx.lifecycle.InterfaceC9183q;
import bi.C10083v;
import com.apple.android.music.C10595U;
import com.apple.android.music.R;
import com.apple.android.music.common.MainActivityViewModel;
import com.apple.android.music.library3.librarypin.C13012j;
import com.apple.android.music.library3.librarypin.C13017o;
import com.apple.android.music.playback.C13449BR;
import com.apple.android.music.utils.ExtensionsKt;
import com.apple.android.music.viewmodel.FloatingElementsViewModel;
import com.google.android.exoplayer2.C16311C;
import fi.EnumC18475a;
import gi.AbstractC18781i;
import gi.InterfaceC18777e;
import java.util.Arrays;
import java.util.WeakHashMap;
import kotlin.Pair;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.jvm.internal.C19965G;
import kotlin.jvm.internal.C19981l;
import p047C3.C0514b;
import p048C4.C0558f;
import p089E1.C0953M;
import p112F3.C1255m;
import p118F9.C1364j;
import p170I.C2110g;
import p170I.C2126l0;
import p170I.C2128m;
import p212K.C3058w;
import p292Nj.InterfaceC4052G;
import p294O0.InterfaceC4280i;
import p295O1.C4292f;
import p355Qj.C4877m0;
import p355Qj.C4903z0;
import p355Qj.InterfaceC4866h;
import p355Qj.InterfaceC4871j0;
import p377S.C5589f1;
import p377S.C5605l;
import p377S.C5640w1;
import p377S.C5643x1;
import p378S0.C5662l;
import p418U.C6509L;
import p418U.InterfaceC6526l;
import p438V0.AbstractC7014v;
import p438V0.C6966L;
import p438V0.C7017y;
import p609e.ActivityC18198i;
import p628f.C18348g;
import p803oi.InterfaceC21222a;
import p803oi.InterfaceC21233l;
import p803oi.InterfaceC21237p;
import p837qi.C22829a;
import p865s3.AbstractC23015a;
import p876t3.C23264a;
import p876t3.C23265b;
import p888u1.C23396a;
import p902ui.C23530a;
import p902ui.C23539j;
import p984z0.C25550S0;
import p984z0.C25555V;
import p984z0.C25613q;
import p984z0.InterfaceC25516D1;
import p984z0.InterfaceC25546Q;
import p984z0.InterfaceC25604n;
import p984z0.InterfaceC25623t0;

/* JADX INFO: renamed from: Ba.j0 */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes3.dex */
public final class C0322j0 {

    /* JADX INFO: renamed from: a */
    public static final C0322j0 f1125a = new C0322j0();

    /* JADX INFO: renamed from: b */
    public static final float f1126b = ((Number) C23539j.m29863k(Float.valueOf(0.55f), new C23530a(0.0f, 1.0f))).floatValue();

    /* JADX INFO: renamed from: c */
    public static final float f1127c = ((Number) C23539j.m29863k(Float.valueOf(0.6f), new C23530a(0.0f, 1.0f))).floatValue();

    /* JADX INFO: renamed from: Ba.j0$a */
    /* JADX INFO: compiled from: MusicApp */
    @InterfaceC18777e(m24903c = "com.apple.android.music.scaffold.FloatingElement$connectActionToListScroll$1$1", m24904f = "FloatingElement.kt", m24905l = {C13449BR.sideImage}, m24906m = "invokeSuspend")
    public static final class a extends AbstractC18781i implements InterfaceC21237p<InterfaceC4052G, Continuation<? super Unit>, Object> {

        /* JADX INFO: renamed from: a */
        public int f1128a;

        /* JADX INFO: renamed from: b */
        public final /* synthetic */ boolean f1129b;

        /* JADX INFO: renamed from: c */
        public final /* synthetic */ C6509L f1130c;

        /* JADX INFO: renamed from: d */
        public final /* synthetic */ InterfaceC4871j0<Boolean> f1131d;

        /* JADX INFO: renamed from: e */
        public final /* synthetic */ int f1132e;

        /* JADX INFO: renamed from: Ba.j0$a$a, reason: collision with other inner class name */
        /* JADX INFO: compiled from: MusicApp */
        public static final class C25954a<T> implements InterfaceC4866h {

            /* JADX INFO: renamed from: a */
            public final /* synthetic */ InterfaceC4871j0<Boolean> f1133a;

            /* JADX INFO: renamed from: b */
            public final /* synthetic */ int f1134b;

            public C25954a(InterfaceC4871j0<Boolean> interfaceC4871j0, int i10) {
                this.f1133a = interfaceC4871j0;
                this.f1134b = i10;
            }

            @Override // p355Qj.InterfaceC4866h
            public final Object emit(Object obj, Continuation continuation) {
                Integer num = (Integer) obj;
                Object objEmit = this.f1133a.emit(Boolean.valueOf(num != null && num.intValue() == this.f1134b), continuation);
                return objEmit == EnumC18475a.COROUTINE_SUSPENDED ? objEmit : Unit.f64582a;
            }
        }

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public a(boolean z10, C6509L c6509l, InterfaceC4871j0<Boolean> interfaceC4871j0, int i10, Continuation<? super a> continuation) {
            super(2, continuation);
            this.f1129b = z10;
            this.f1130c = c6509l;
            this.f1131d = interfaceC4871j0;
            this.f1132e = i10;
        }

        @Override // gi.AbstractC18773a
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return new a(this.f1129b, this.f1130c, this.f1131d, this.f1132e, continuation);
        }

        @Override // p803oi.InterfaceC21237p
        public final Object invoke(InterfaceC4052G interfaceC4052G, Continuation<? super Unit> continuation) {
            return ((a) create(interfaceC4052G, continuation)).invokeSuspend(Unit.f64582a);
        }

        @Override // gi.AbstractC18773a
        public final Object invokeSuspend(Object obj) {
            EnumC18475a enumC18475a = EnumC18475a.COROUTINE_SUSPENDED;
            int i10 = this.f1128a;
            if (i10 == 0) {
                C8541r.m11034b(obj);
                final boolean z10 = this.f1129b;
                final C6509L c6509l = this.f1130c;
                C4877m0 c4877m0M1097l = C0558f.m1097l(new InterfaceC21222a() { // from class: Ba.i0
                    @Override // p803oi.InterfaceC21222a
                    public final Object invoke() {
                        boolean z11 = z10;
                        C6509L c6509l2 = c6509l;
                        if (z11) {
                            return Integer.valueOf(c6509l2.m8757h());
                        }
                        InterfaceC6526l interfaceC6526l = (InterfaceC6526l) C10083v.m14457m0(c6509l2.m8759j().mo8799h());
                        if (interfaceC6526l != null) {
                            return Integer.valueOf(interfaceC6526l.getIndex());
                        }
                        return null;
                    }
                });
                C25954a c25954a = new C25954a(this.f1131d, this.f1132e);
                this.f1128a = 1;
                if (c4877m0M1097l.collect(c25954a, this) == enumC18475a) {
                    return enumC18475a;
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

    /* JADX INFO: renamed from: c */
    public static final void m543c(LayerDrawable layerDrawable, C0326l0 scheme) {
        C19981l.m26525g(layerDrawable, "<this>");
        C19981l.m26525g(scheme, "scheme");
        Drawable drawableFindDrawableByLayerId = layerDrawable.findDrawableByLayerId(R.id.artwork_color_scheme_layer);
        Drawable drawable = null;
        Drawable drawableMutate = drawableFindDrawableByLayerId != null ? drawableFindDrawableByLayerId.mutate() : null;
        GradientDrawable gradientDrawable = drawableMutate instanceof GradientDrawable ? (GradientDrawable) drawableMutate : null;
        boolean z10 = scheme.f1143a;
        int iM29134b = C22829a.m29134b((z10 ? f1127c : f1126b) * 255);
        if (scheme.equals(C0326l0.f1142c)) {
            Drawable drawable2 = C10595U.m15213a().getDrawable(R.drawable.layer_apple_material);
            GradientDrawable gradientDrawable2 = drawable2 instanceof GradientDrawable ? (GradientDrawable) drawable2 : null;
            if (gradientDrawable2 != null) {
                m545h(gradientDrawable2, iM29134b);
                Unit unit = Unit.f64582a;
            } else {
                gradientDrawable2 = null;
            }
            layerDrawable.setDrawableByLayerId(R.id.material_layer, gradientDrawable2);
            if (gradientDrawable != null) {
                gradientDrawable.setColorFilter(null);
            }
        } else {
            Drawable drawable3 = C10595U.m15213a().getDrawable(z10 ? R.drawable.layer_apple_material_dark : R.drawable.layer_apple_material_light);
            GradientDrawable gradientDrawable3 = drawable3 instanceof GradientDrawable ? (GradientDrawable) drawable3 : null;
            if (gradientDrawable3 != null) {
                m545h(gradientDrawable3, iM29134b);
                Unit unit2 = Unit.f64582a;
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
            gradientDrawable.setColor(scheme.f1144b.invoke().intValue());
        }
        if (gradientDrawable != null) {
            m545h(gradientDrawable, iM29134b);
        }
    }

    /* JADX INFO: renamed from: d */
    public static InterfaceC4280i m544d(InterfaceC4280i interfaceC4280i, C0326l0 c0326l0) {
        C19981l.m26525g(interfaceC4280i, "<this>");
        return (c0326l0 == null || c0326l0.equals(C0326l0.f1142c)) ? interfaceC4280i : C5662l.m8256a(interfaceC4280i, new C0308c0(c0326l0, 0));
    }

    /* JADX INFO: renamed from: h */
    public static void m545h(GradientDrawable gradientDrawable, int i10) {
        gradientDrawable.mutate();
        ColorStateList color = gradientDrawable.getColor();
        gradientDrawable.setColor(color != null ? color.withAlpha(i10) : null);
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX INFO: renamed from: a */
    public final void m546a(InterfaceC25604n interfaceC25604n, int i10) {
        float fM1665f;
        int i11 = 0;
        C25613q c25613qMo31819i = interfaceC25604n.mo31819i(-232015918);
        if ((i10 & 1) == 0 && c25613qMo31819i.mo31820j()) {
            c25613qMo31819i.mo31803I();
        } else {
            c25613qMo31819i.mo31810P(-351148074);
            ComponentCallbacks2 componentCallbacks2 = (Activity) c25613qMo31819i.mo31835y(C18348g.f58979a);
            if (!(componentCallbacks2 instanceof ActivityC18198i)) {
                throw new ActivityNotFoundException(C1364j.m2297c("Activity (", componentCallbacks2 != null ? C0514b.m948f(componentCallbacks2) : null, ") is not a ViewModelStoreOwner"));
            }
            InterfaceC9169g0 interfaceC9169g0 = (InterfaceC9169g0) componentCallbacks2;
            AbstractC9159b0 abstractC9159b0M29556a = C23265b.m29556a(C19965G.f64588a.mo26494b(MainActivityViewModel.class), interfaceC9169g0, interfaceC9169g0 instanceof InterfaceC9183q ? ((InterfaceC9183q) interfaceC9169g0).getDefaultViewModelCreationExtras() : AbstractC23015a.a.f76903b, c25613qMo31819i);
            c25613qMo31819i.m31917Y(false);
            MainActivityViewModel mainActivityViewModel = (MainActivityViewModel) abstractC9159b0M29556a;
            float f10 = C19981l.m26521c((Boolean) C13012j.m16722g(mainActivityViewModel.isBottomGradientVisible(), c25613qMo31819i).getValue(), Boolean.TRUE) ? 1.0f : 0.0f;
            C2126l0 c2126l0M3508e = C2128m.m3508e(0.0f, 200.0f, null, 5);
            String name = View.ALPHA.getName();
            C19981l.m26524f(name, "getName(...)");
            InterfaceC25516D1 interfaceC25516D1M3487b = C2110g.m3487b(f10, c2126l0M3508e, name, c25613qMo31819i, 48, 20);
            InterfaceC25623t0 interfaceC25623t0M16721f = C13012j.m16721f(mainActivityViewModel.getLiveNavTabsHeight(), 0, c25613qMo31819i, 48);
            WeakHashMap<View, C5640w1> weakHashMap = C5640w1.f19107x;
            float fMo8153a = C5643x1.m8246b(C5640w1.a.m8242c(c25613qMo31819i).f19112e, c25613qMo31819i).mo8153a();
            if (((Integer) interfaceC25623t0M16721f.getValue()).intValue() > 0) {
                c25613qMo31819i.mo31810P(1680271632);
                Integer num = (Integer) interfaceC25623t0M16721f.getValue();
                C19981l.m26524f(num, "BottomGradient$lambda$18(...)");
                fM1665f = ExtensionsKt.m19316v(c25613qMo31819i, num.intValue());
                c25613qMo31819i.m31917Y(false);
            } else {
                c25613qMo31819i.mo31810P(1680326409);
                fM1665f = C0953M.m1665f(c25613qMo31819i, R.dimen.system_bars_alpha_gradient_extension);
                c25613qMo31819i.m31917Y(false);
            }
            float f11 = 0;
            if (C4292f.m6471a(fMo8153a, f11) > 0) {
                f11 = fMo8153a + fM1665f;
            }
            InterfaceC25623t0 interfaceC25623t0M16721f2 = C13012j.m16721f(mainActivityViewModel.getMusicContentContainerGradientsBaseColor(), Integer.valueOf(C1255m.m2187L(C23396a.m29690a(c25613qMo31819i, R.color.background_color))), c25613qMo31819i, 0);
            InterfaceC25623t0 interfaceC25623t0M16721f3 = C13012j.m16721f(mainActivityViewModel.getMusicContentContainerBottomGradientOverlayColor(), 0, c25613qMo31819i, 48);
            Integer num2 = (Integer) interfaceC25623t0M16721f2.getValue();
            C19981l.m26524f(num2, "BottomGradient$lambda$19(...)");
            long jM2189c = C1255m.m2189c(num2.intValue());
            Integer num3 = (Integer) interfaceC25623t0M16721f3.getValue();
            C19981l.m26524f(num3, "BottomGradient$lambda$20(...)");
            Pair[] pairArr = {new Pair(Float.valueOf(0.0f), new C7017y(C7017y.f23611h)), new Pair(Float.valueOf(1.0f), new C7017y(C1255m.m2176A(C1255m.m2189c(num3.intValue()), jM2189c)))};
            InterfaceC4280i interfaceC4280iM8198i = C5589f1.m8198i(C5589f1.m8194e(InterfaceC4280i.a.f14547a, 1.0f), f11);
            c25613qMo31819i.mo31810P(-638486337);
            boolean zMo31809O = c25613qMo31819i.mo31809O(interfaceC25516D1M3487b);
            Object objMo31795A = c25613qMo31819i.mo31795A();
            if (zMo31809O || objMo31795A == InterfaceC25604n.a.f87992a) {
                objMo31795A = new C0304a0(interfaceC25516D1M3487b, i11);
                c25613qMo31819i.mo31830t(objMo31795A);
            }
            c25613qMo31819i.m31917Y(false);
            C5605l.m8222a(C3058w.m4885a(C6966L.m9336a(interfaceC4280iM8198i, (InterfaceC21233l) objMo31795A), AbstractC7014v.a.m9465h((Pair[]) Arrays.copyOf(pairArr, 2), 0.0f, 0.0f, 14), null, 6), c25613qMo31819i, 0);
        }
        C25550S0 c25550s0M31919a0 = c25613qMo31819i.m31919a0();
        if (c25550s0M31919a0 != null) {
            c25550s0M31919a0.f87827d = new C0306b0(this, i10);
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX INFO: renamed from: b */
    public final void m547b(InterfaceC25604n interfaceC25604n, int i10) {
        C25613q c25613qMo31819i = interfaceC25604n.mo31819i(1224811524);
        if ((i10 & 1) == 0 && c25613qMo31819i.mo31820j()) {
            c25613qMo31819i.mo31803I();
        } else {
            c25613qMo31819i.mo31810P(-351148074);
            ComponentCallbacks2 componentCallbacks2 = (Activity) c25613qMo31819i.mo31835y(C18348g.f58979a);
            if (!(componentCallbacks2 instanceof ActivityC18198i)) {
                throw new ActivityNotFoundException(C1364j.m2297c("Activity (", componentCallbacks2 != null ? C0514b.m948f(componentCallbacks2) : null, ") is not a ViewModelStoreOwner"));
            }
            InterfaceC9169g0 interfaceC9169g0 = (InterfaceC9169g0) componentCallbacks2;
            AbstractC9159b0 abstractC9159b0M29556a = C23265b.m29556a(C19965G.f64588a.mo26494b(MainActivityViewModel.class), interfaceC9169g0, interfaceC9169g0 instanceof InterfaceC9183q ? ((InterfaceC9183q) interfaceC9169g0).getDefaultViewModelCreationExtras() : AbstractC23015a.a.f76903b, c25613qMo31819i);
            c25613qMo31819i.m31917Y(false);
            MainActivityViewModel mainActivityViewModel = (MainActivityViewModel) abstractC9159b0M29556a;
            float f10 = C19981l.m26521c((Boolean) C13012j.m16722g(mainActivityViewModel.isTopGradientVisible(), c25613qMo31819i).getValue(), Boolean.TRUE) ? 1.0f : 0.0f;
            C2126l0 c2126l0M3508e = C2128m.m3508e(0.0f, 200.0f, null, 5);
            String name = View.ALPHA.getName();
            C19981l.m26524f(name, "getName(...)");
            InterfaceC25516D1 interfaceC25516D1M3487b = C2110g.m3487b(f10, c2126l0M3508e, name, c25613qMo31819i, 48, 20);
            Integer num = (Integer) C13012j.m16721f(mainActivityViewModel.getLiveStatusBarHeight(), 0, c25613qMo31819i, 48).getValue();
            C19981l.m26524f(num, "TopGradient$lambda$10(...)");
            float fM19316v = ExtensionsKt.m19316v(c25613qMo31819i, num.intValue()) * 2;
            InterfaceC25623t0 interfaceC25623t0M16721f = C13012j.m16721f(mainActivityViewModel.getMusicContentContainerGradientsBaseColor(), Integer.valueOf(C1255m.m2187L(C23396a.m29690a(c25613qMo31819i, R.color.background_color))), c25613qMo31819i, 0);
            InterfaceC25623t0 interfaceC25623t0M16721f2 = C13012j.m16721f(mainActivityViewModel.getMusicContentContainerTopGradientOverlayColor(), 0, c25613qMo31819i, 48);
            Integer num2 = (Integer) interfaceC25623t0M16721f.getValue();
            C19981l.m26524f(num2, "TopGradient$lambda$11(...)");
            long jM2189c = C1255m.m2189c(num2.intValue());
            Integer num3 = (Integer) interfaceC25623t0M16721f2.getValue();
            C19981l.m26524f(num3, "TopGradient$lambda$12(...)");
            Pair[] pairArr = {new Pair(Float.valueOf(0.0f), new C7017y(C1255m.m2176A(C1255m.m2189c(num3.intValue()), jM2189c))), new Pair(Float.valueOf(1.0f), new C7017y(C7017y.f23611h))};
            InterfaceC4280i interfaceC4280iM8198i = C5589f1.m8198i(C5589f1.m8194e(InterfaceC4280i.a.f14547a, 1.0f), fM19316v);
            c25613qMo31819i.mo31810P(-668957605);
            boolean zMo31809O = c25613qMo31819i.mo31809O(interfaceC25516D1M3487b);
            Object objMo31795A = c25613qMo31819i.mo31795A();
            if (zMo31809O || objMo31795A == InterfaceC25604n.a.f87992a) {
                objMo31795A = new C0299W(interfaceC25516D1M3487b, 0);
                c25613qMo31819i.mo31830t(objMo31795A);
            }
            c25613qMo31819i.m31917Y(false);
            C5605l.m8222a(C3058w.m4885a(C6966L.m9336a(interfaceC4280iM8198i, (InterfaceC21233l) objMo31795A), AbstractC7014v.a.m9465h((Pair[]) Arrays.copyOf(pairArr, 2), 0.0f, 0.0f, 14), null, 6), c25613qMo31819i, 0);
        }
        C25550S0 c25550s0M31919a0 = c25613qMo31819i.m31919a0();
        if (c25550s0M31919a0 != null) {
            c25550s0M31919a0.f87827d = new C0302Z(i10, 0, this);
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    @SuppressLint({"ComposableNaming"})
    /* JADX INFO: renamed from: e */
    public final void m548e(final C6509L lazyListState, final int i10, final boolean z10, final InterfaceC21233l<? super Boolean, Unit> action, InterfaceC25604n interfaceC25604n, final int i11) {
        int i12;
        int i13;
        boolean z11;
        InterfaceC4871j0 interfaceC4871j0;
        C19981l.m26525g(lazyListState, "lazyListState");
        C19981l.m26525g(action, "action");
        C25613q c25613qMo31819i = interfaceC25604n.mo31819i(-58026386);
        if ((i11 & 6) == 0) {
            i12 = (c25613qMo31819i.mo31809O(lazyListState) ? 4 : 2) | i11;
        } else {
            i12 = i11;
        }
        if ((i11 & 48) == 0) {
            i13 = i10;
            i12 |= c25613qMo31819i.mo31815e(i13) ? 32 : 16;
        } else {
            i13 = i10;
        }
        if ((i11 & C13449BR.showDescription) == 0) {
            z11 = z10;
            i12 |= c25613qMo31819i.mo31813c(z11) ? 256 : 128;
        } else {
            z11 = z10;
        }
        if ((i11 & 3072) == 0) {
            i12 |= c25613qMo31819i.mo31797C(action) ? C16311C.ROLE_FLAG_ENHANCED_DIALOG_INTELLIGIBILITY : 1024;
        }
        if ((i12 & 1171) == 1170 && c25613qMo31819i.mo31820j()) {
            c25613qMo31819i.mo31803I();
        } else {
            c25613qMo31819i.mo31810P(2034768983);
            Object objMo31795A = c25613qMo31819i.mo31795A();
            InterfaceC25604n.a.C26305a c26305a = InterfaceC25604n.a.f87992a;
            if (objMo31795A == c26305a) {
                objMo31795A = C4903z0.m7132a(Boolean.FALSE);
                c25613qMo31819i.mo31830t(objMo31795A);
            }
            InterfaceC4871j0 interfaceC4871j1 = (InterfaceC4871j0) objMo31795A;
            c25613qMo31819i.m31917Y(false);
            Integer numValueOf = Integer.valueOf(i13);
            Boolean boolValueOf = Boolean.valueOf(z11);
            c25613qMo31819i.mo31810P(2034773771);
            boolean zMo31797C = ((i12 & 14) == 4) | ((i12 & 896) == 256) | c25613qMo31819i.mo31797C(interfaceC4871j1) | ((i12 & 112) == 32);
            Object objMo31795A2 = c25613qMo31819i.mo31795A();
            if (zMo31797C || objMo31795A2 == c26305a) {
                int i14 = i13;
                interfaceC4871j0 = interfaceC4871j1;
                a aVar = new a(z10, lazyListState, interfaceC4871j0, i14, null);
                c25613qMo31819i.mo31830t(aVar);
                objMo31795A2 = aVar;
            } else {
                interfaceC4871j0 = interfaceC4871j1;
            }
            c25613qMo31819i.m31917Y(false);
            C25555V.m31752e(lazyListState, numValueOf, boolValueOf, (InterfaceC21237p) objMo31795A2, c25613qMo31819i);
            InterfaceC25623t0 interfaceC25623t0M1089c = C0558f.m1089c(interfaceC4871j0, c25613qMo31819i);
            InterfaceC25623t0 interfaceC25623t0M1095j = C0558f.m1095j(action, c25613qMo31819i);
            Boolean bool = (Boolean) interfaceC25623t0M1089c.getValue();
            bool.getClass();
            c25613qMo31819i.mo31810P(2034795022);
            boolean zMo31809O = c25613qMo31819i.mo31809O(interfaceC25623t0M1095j) | c25613qMo31819i.mo31809O(interfaceC25623t0M1089c);
            Object objMo31795A3 = c25613qMo31819i.mo31795A();
            if (zMo31809O || objMo31795A3 == c26305a) {
                objMo31795A3 = new C0310d0(interfaceC25623t0M1095j, 0, interfaceC25623t0M1089c);
                c25613qMo31819i.mo31830t(objMo31795A3);
            }
            c25613qMo31819i.m31917Y(false);
            C25555V.m31750c(bool, (InterfaceC21233l) objMo31795A3, c25613qMo31819i);
        }
        C25550S0 c25550s0M31919a0 = c25613qMo31819i.m31919a0();
        if (c25550s0M31919a0 != null) {
            c25550s0M31919a0.f87827d = new InterfaceC21237p() { // from class: Ba.e0
                @Override // p803oi.InterfaceC21237p
                public final Object invoke(Object obj, Object obj2) {
                    ((Integer) obj2).getClass();
                    int iM16738m = C13017o.m16738m(i11 | 1);
                    boolean z12 = z10;
                    InterfaceC21233l<? super Boolean, Unit> interfaceC21233l = action;
                    this.f1089a.m548e(lazyListState, i10, z12, interfaceC21233l, (InterfaceC25604n) obj, iM16738m);
                    return Unit.f64582a;
                }
            };
        }
    }

    @SuppressLint({"ComposableNaming"})
    /* JADX INFO: renamed from: f */
    public final void m549f(int i10, int i11, C6509L c6509l, InterfaceC25604n interfaceC25604n) {
        C0322j0 c0322j0;
        int i12;
        C6509L c6509l2;
        C25613q c25613qMo31819i = interfaceC25604n.mo31819i(-917644468);
        int i13 = (c25613qMo31819i.mo31809O(c6509l) ? 4 : 2) | i11 | (c25613qMo31819i.mo31815e(i10) ? 32 : 16);
        if ((i13 & C13449BR.forceLyricsButtonEnabled) == 146 && c25613qMo31819i.mo31820j()) {
            c25613qMo31819i.mo31803I();
            c0322j0 = this;
            i12 = i10;
            c6509l2 = c6509l;
        } else {
            InterfaceC9169g0 interfaceC9169g0M29555a = C23264a.m29555a(c25613qMo31819i);
            if (interfaceC9169g0M29555a == null) {
                throw new IllegalStateException("No ViewModelStoreOwner was provided via LocalViewModelStoreOwner");
            }
            FloatingElementsViewModel floatingElementsViewModel = (FloatingElementsViewModel) C23265b.m29556a(C19965G.f64588a.mo26494b(FloatingElementsViewModel.class), interfaceC9169g0M29555a, interfaceC9169g0M29555a instanceof InterfaceC9183q ? ((InterfaceC9183q) interfaceC9169g0M29555a).getDefaultViewModelCreationExtras() : AbstractC23015a.a.f76903b, c25613qMo31819i);
            c25613qMo31819i.mo31810P(622394631);
            boolean zMo31797C = c25613qMo31819i.mo31797C(floatingElementsViewModel);
            Object objMo31795A = c25613qMo31819i.mo31795A();
            if (zMo31797C || objMo31795A == InterfaceC25604n.a.f87992a) {
                objMo31795A = new C0300X(floatingElementsViewModel, 0);
                c25613qMo31819i.mo31830t(objMo31795A);
            }
            c25613qMo31819i.m31917Y(false);
            c0322j0 = this;
            i12 = i10;
            c6509l2 = c6509l;
            c0322j0.m548e(c6509l2, i12, false, (InterfaceC21233l) objMo31795A, c25613qMo31819i, (i13 & 112) | (i13 & 14) | C13449BR.showDescription | 24576);
        }
        C25550S0 c25550s0M31919a0 = c25613qMo31819i.m31919a0();
        if (c25550s0M31919a0 != null) {
            c25550s0M31919a0.f87827d = new C0301Y(c0322j0, c6509l2, i12, i11);
        }
    }

    @SuppressLint({"ComposableNaming"})
    /* JADX INFO: renamed from: g */
    public final void m550g(C6509L lazyListState, InterfaceC25604n interfaceC25604n, final int i10) {
        int i11;
        final C0322j0 c0322j0;
        final C6509L c6509l;
        C19981l.m26525g(lazyListState, "lazyListState");
        C25613q c25613qMo31819i = interfaceC25604n.mo31819i(-338780326);
        if ((i10 & 6) == 0) {
            i11 = (c25613qMo31819i.mo31809O(lazyListState) ? 4 : 2) | i10;
        } else {
            i11 = i10;
        }
        if ((i10 & 48) == 0) {
            i11 |= c25613qMo31819i.mo31815e(0) ? 32 : 16;
        }
        if ((i10 & C13449BR.showDescription) == 0) {
            i11 |= c25613qMo31819i.mo31809O(this) ? 256 : 128;
        }
        if ((i11 & C13449BR.forceLyricsButtonEnabled) == 146 && c25613qMo31819i.mo31820j()) {
            c25613qMo31819i.mo31803I();
            c0322j0 = this;
            c6509l = lazyListState;
        } else {
            InterfaceC9169g0 interfaceC9169g0M29555a = C23264a.m29555a(c25613qMo31819i);
            if (interfaceC9169g0M29555a == null) {
                throw new IllegalStateException("No ViewModelStoreOwner was provided via LocalViewModelStoreOwner");
            }
            FloatingElementsViewModel floatingElementsViewModel = (FloatingElementsViewModel) C23265b.m29556a(C19965G.f64588a.mo26494b(FloatingElementsViewModel.class), interfaceC9169g0M29555a, interfaceC9169g0M29555a instanceof InterfaceC9183q ? ((InterfaceC9183q) interfaceC9169g0M29555a).getDefaultViewModelCreationExtras() : AbstractC23015a.a.f76903b, c25613qMo31819i);
            c25613qMo31819i.mo31810P(-1415070144);
            boolean zMo31797C = c25613qMo31819i.mo31797C(floatingElementsViewModel);
            Object objMo31795A = c25613qMo31819i.mo31795A();
            if (zMo31797C || objMo31795A == InterfaceC25604n.a.f87992a) {
                objMo31795A = new C0314f0(floatingElementsViewModel, 0);
                c25613qMo31819i.mo31830t(objMo31795A);
            }
            c25613qMo31819i.m31917Y(false);
            c0322j0 = this;
            c6509l = lazyListState;
            c0322j0.m548e(c6509l, 0, true, (InterfaceC21233l) objMo31795A, c25613qMo31819i, (i11 & 14) | C13449BR.showDescription | (i11 & 112) | ((i11 << 6) & 57344));
        }
        C25550S0 c25550s0M31919a0 = c25613qMo31819i.m31919a0();
        if (c25550s0M31919a0 != null) {
            c25550s0M31919a0.f87827d = new InterfaceC21237p() { // from class: Ba.g0
                @Override // p803oi.InterfaceC21237p
                public final Object invoke(Object obj, Object obj2) {
                    ((Integer) obj2).getClass();
                    int iM16738m = C13017o.m16738m(i10 | 1);
                    this.f1103a.m550g(c6509l, (InterfaceC25604n) obj, iM16738m);
                    return Unit.f64582a;
                }
            };
        }
    }

    /* JADX INFO: renamed from: Ba.j0$b */
    /* JADX INFO: compiled from: MusicApp */
    public static final class b implements InterfaceC25546Q {
        @Override // p984z0.InterfaceC25546Q
        public final void dispose() {
        }
    }
}
