package M9;

import O4.C1812w;
import O4.J;
import O4.L;
import O4.Q;
import O4.S;
import android.app.Activity;
import android.content.Context;
import android.os.Bundle;
import android.view.ContextThemeWrapper;
import android.view.View;
import android.view.accessibility.AccessibilityManager;
import androidx.fragment.app.ActivityC2871t;
import androidx.fragment.app.ComponentCallbacksC2867o;
import androidx.fragment.app.G;
import androidx.navigation.fragment.FragmentNavigator;
import androidx.navigation.fragment.NavHostFragment;
import com.apple.android.music.AppleMusicApplication;
import com.apple.android.music.R;
import com.apple.android.music.collection.fragment.DialogHostFragment;
import com.apple.android.music.collection.fragment.DialogHostFragmentKt;
import com.apple.android.music.common.EnumC3570z;
import com.apple.android.music.common.MainActivity;
import com.apple.android.music.common.fragment.NavHostContainerFragment;
import java.util.Objects;
import java.util.Set;
import p020ai.InterfaceC2824d;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
public final class p {

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public static boolean f12362e;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final p f12358a = new p();

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public static final Set<Integer> f12359b = p042bi.n.q0(new Integer[]{Integer.valueOf(R.id.top_level_home_page), Integer.valueOf(R.id.top_level_library_page), Integer.valueOf(R.id.top_level_new_page), Integer.valueOf(R.id.top_level_radio_page), Integer.valueOf(R.id.top_level_search_page)});

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public static final String f12360c = Q.class.getName().concat(".ARG_KEY_DOCUMENT_TITLE");

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public static final String f12361d = Q.class.getName().concat(".ARG_KEY_BOTTOM_TAB");

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public static final Pj.c f12363f = Pj.k.a(-1, 6, null);

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public static final Pj.c f12364g = Pj.k.a(-1, 6, null);

    public static final void a(Context context, int i10) {
        kotlin.jvm.internal.l.g(context, "<this>");
        d(context, i10, null, 6);
    }

    public static final void b(Context context, int i10, Bundle bundle) {
        kotlin.jvm.internal.l.g(context, "<this>");
        d(context, i10, bundle, 4);
    }

    public static final void c(Context context, int i10, Bundle bundle, boolean z10) {
        kotlin.jvm.internal.l.g(context, "<this>");
        if (!(context instanceof Activity)) {
            context = context instanceof ContextThemeWrapper ? ((ContextThemeWrapper) context).getBaseContext() : null;
        }
        if (context instanceof MainActivity) {
            C1812w c1812wI = com.apple.android.music.library3.librarypin.q.i((Activity) context);
            boolean z11 = c1812wI.f14735b.g().f(i10) != null;
            f12358a.getClass();
            c1812wI.e(m(c1812wI, i10, bundle), bundle, !z11 ? new L(z10, false, -1, false, false, -1, -1, -1, -1) : null, null);
        }
    }

    public static /* synthetic */ void d(Context context, int i10, Bundle bundle, int i11) {
        if ((i11 & 2) != 0) {
            bundle = null;
        }
        c(context, i10, bundle, true);
    }

    public static C1812w e(Context context, boolean z10) {
        J jD1;
        NavHostFragment navHostFragmentG = g(context);
        if (navHostFragmentG != null && (jD1 = navHostFragmentG.d1()) != null) {
            return jD1;
        }
        if (z10) {
            if (context instanceof ActivityC2871t) {
                return com.apple.android.music.library3.librarypin.q.i((Activity) context);
            }
            if (context instanceof ContextThemeWrapper) {
                Context baseContext = ((ContextThemeWrapper) context).getBaseContext();
                ActivityC2871t activityC2871t = baseContext instanceof ActivityC2871t ? (ActivityC2871t) baseContext : null;
                if (activityC2871t != null) {
                    return com.apple.android.music.library3.librarypin.q.i(activityC2871t);
                }
            }
        }
        return null;
    }

    public static C1812w f(View view, boolean z10) {
        kotlin.jvm.internal.l.g(view, "view");
        Context context = view.getContext();
        if (!view.isAttachedToWindow()) {
            kotlin.jvm.internal.l.d(context);
            return e(context, z10);
        }
        try {
            C1812w c1812wA = Q.a(view);
            if (c1812wA.f14735b.g().f14644g.f16926c != R.id.activity_level_navigation) {
                return c1812wA;
            }
            p pVar = f12358a;
            kotlin.jvm.internal.l.d(context);
            pVar.getClass();
            return e(context, z10);
        } catch (IllegalStateException unused) {
            kotlin.jvm.internal.l.d(context);
            return e(context, z10);
        }
    }

    public static final NavHostFragment g(Context context) {
        boolean z10 = context instanceof ActivityC2871t;
        p pVar = f12358a;
        if (z10) {
            pVar.getClass();
            return h((ActivityC2871t) context);
        }
        if (context instanceof ContextThemeWrapper) {
            Context baseContext = ((ContextThemeWrapper) context).getBaseContext();
            ActivityC2871t activityC2871t = baseContext instanceof ActivityC2871t ? (ActivityC2871t) baseContext : null;
            if (activityC2871t != null) {
                pVar.getClass();
                return h(activityC2871t);
            }
        }
        return null;
    }

    public static NavHostFragment h(ActivityC2871t activityC2871t) {
        G childFragmentManager;
        G childFragmentManager2;
        ComponentCallbacksC2867o componentCallbacksC2867oI = i(activityC2871t);
        ComponentCallbacksC2867o componentCallbacksC2867o = (componentCallbacksC2867oI == null || (childFragmentManager2 = componentCallbacksC2867oI.getChildFragmentManager()) == null) ? null : childFragmentManager2.f30903y;
        ComponentCallbacksC2867o componentCallbacksC2867oD = (componentCallbacksC2867o == null || (childFragmentManager = componentCallbacksC2867o.getChildFragmentManager()) == null) ? null : childFragmentManager.D(R.id.nested_nav_host_fragment);
        if (componentCallbacksC2867oD instanceof NavHostFragment) {
            return (NavHostFragment) componentCallbacksC2867oD;
        }
        return null;
    }

    public static ComponentCallbacksC2867o i(ActivityC2871t activityC2871t) {
        G childFragmentManager;
        ComponentCallbacksC2867o componentCallbacksC2867oD = activityC2871t.M().D(R.id.nav_host_fragment_activity_main);
        if (componentCallbacksC2867oD == null || (childFragmentManager = componentCallbacksC2867oD.getChildFragmentManager()) == null) {
            return null;
        }
        return childFragmentManager.f30903y;
    }

    public static final ComponentCallbacksC2867o j(Context context) {
        G childFragmentManager;
        NavHostFragment navHostFragmentG = g(context);
        if (navHostFragmentG == null || (childFragmentManager = navHostFragmentG.getChildFragmentManager()) == null) {
            return null;
        }
        return childFragmentManager.f30903y;
    }

    /* JADX WARN: Code duplicated, block: B:12:0x001c  */
    public static final boolean k(Context context) {
        EnumC3570z enumC3570z;
        NavHostFragment navHostFragmentG = g(context);
        if (navHostFragmentG != null) {
            ComponentCallbacksC2867o parentFragment = navHostFragmentG.getParentFragment();
            while (parentFragment != null && !(parentFragment instanceof NavHostContainerFragment)) {
                parentFragment = parentFragment.getParentFragment();
            }
            NavHostContainerFragment navHostContainerFragment = (NavHostContainerFragment) parentFragment;
            if (navHostContainerFragment != null) {
                enumC3570z = navHostContainerFragment.f41508b;
            } else {
                enumC3570z = null;
            }
        } else {
            enumC3570z = null;
        }
        return enumC3570z == EnumC3570z.LIBRARY;
    }

    public static final void l() {
        AppleMusicApplication appleMusicApplication = AppleMusicApplication.f37873Q;
        Object systemService = AppleMusicApplication.a.a().getSystemService("accessibility");
        AccessibilityManager accessibilityManager = systemService instanceof AccessibilityManager ? (AccessibilityManager) systemService : null;
        boolean z10 = false;
        if (accessibilityManager != null && accessibilityManager.isTouchExplorationEnabled()) {
            z10 = true;
        }
        f12362e = !z10;
    }

    public static int m(C1812w c1812w, int i10, Bundle bundle) {
        if (bundle != null && DialogHostFragmentKt.c(bundle)) {
            bundle.getString("playActivityFeatureName");
            O4.G gY = c1812w.f14735b.g().y(i10);
            Context context = c1812w.f14734a;
            Objects.requireNonNull(gY, "Unable to find navigation node for nav id: " + context.getResources().getResourceName(i10));
            if (gY instanceof FragmentNavigator.a) {
                String strU = ((FragmentNavigator.a) gY).u();
                try {
                    DialogHostFragmentKt.a(bundle, Class.forName(strU));
                    return R.id.action_dialog_flow;
                } catch (ClassNotFoundException unused) {
                    throw new IllegalArgumentException("No concrete class found: ".concat(strU));
                }
            }
            if (gY instanceof androidx.navigation.fragment.b.a) {
                androidx.navigation.fragment.b.a aVar = (androidx.navigation.fragment.b.a) gY;
                if (DialogHostFragment.class.getName().equals(aVar.u())) {
                    CharSequence charSequence = aVar.f14635d;
                    Objects.requireNonNull(charSequence, "Unable to find class name label for nav id: " + context.getResources().getResourceName(i10));
                    String string = charSequence.toString();
                    try {
                        DialogHostFragmentKt.a(bundle, Class.forName(string));
                        return i10;
                    } catch (ClassNotFoundException unused2) {
                        throw new IllegalArgumentException(A.b.e("No concrete class found: ", string));
                    }
                }
                aVar.u();
                new Throwable().fillInStackTrace();
            }
        }
        return i10;
    }

    public static final void n(C1812w c1812w, int i10, Bundle bundle, L l, S.a aVar) {
        kotlin.jvm.internal.l.g(c1812w, "<this>");
        f12358a.getClass();
        c1812w.e(m(c1812w, i10, bundle), bundle, l, aVar);
    }

    @InterfaceC2824d
    public static final void o(View view, int i10, Bundle bundle) {
        kotlin.jvm.internal.l.g(view, "<this>");
        f12358a.getClass();
        C1812w c1812wF = f(view, true);
        if (c1812wF != null) {
            n(c1812wF, i10, bundle, null, null);
            return;
        }
        Context context = view.getContext();
        view.toString();
        Objects.toString(context);
        new Throwable().fillInStackTrace();
    }

    public static /* synthetic */ void p(C1812w c1812w, int i10, Bundle bundle, L l, n.a aVar, int i11) {
        if ((i11 & 2) != 0) {
            bundle = null;
        }
        if ((i11 & 4) != 0) {
            l = null;
        }
        if ((i11 & 8) != 0) {
            aVar = null;
        }
        n(c1812w, i10, bundle, l, aVar);
    }
}
