package p262M9;

import ai.InterfaceC8527d;
import android.app.Activity;
import android.content.Context;
import android.os.Bundle;
import android.view.ContextThemeWrapper;
import android.view.View;
import android.view.accessibility.AccessibilityManager;
import androidx.fragment.app.AbstractC8989G;
import androidx.fragment.app.ActivityC9033t;
import androidx.fragment.app.ComponentCallbacksC9028o;
import androidx.navigation.fragment.C9270b;
import androidx.navigation.fragment.FragmentNavigator;
import androidx.navigation.fragment.NavHostFragment;
import bi.C10075n;
import com.apple.android.music.AppleMusicApplication;
import com.apple.android.music.R;
import com.apple.android.music.collection.fragment.DialogHostFragment;
import com.apple.android.music.collection.fragment.DialogHostFragmentKt;
import com.apple.android.music.common.EnumC12179z;
import com.apple.android.music.common.MainActivity;
import com.apple.android.music.common.fragment.NavHostContainerFragment;
import com.apple.android.music.library3.librarypin.C13019q;
import java.util.Objects;
import java.util.Set;
import kotlin.jvm.internal.C19981l;
import p000A.C0001b;
import p298O4.AbstractC4361S;
import p298O4.C4350G;
import p298O4.C4353J;
import p298O4.C4355L;
import p298O4.C4360Q;
import p298O4.C4390w;
import p334Pj.C4677c;
import p334Pj.C4685k;

/* JADX INFO: renamed from: M9.p */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
public final class C3671p {

    /* JADX INFO: renamed from: e */
    public static boolean f12514e;

    /* JADX INFO: renamed from: a */
    public static final C3671p f12510a = new C3671p();

    /* JADX INFO: renamed from: b */
    public static final Set<Integer> f12511b = C10075n.m14383q0(new Integer[]{Integer.valueOf(R.id.top_level_home_page), Integer.valueOf(R.id.top_level_library_page), Integer.valueOf(R.id.top_level_new_page), Integer.valueOf(R.id.top_level_radio_page), Integer.valueOf(R.id.top_level_search_page)});

    /* JADX INFO: renamed from: c */
    public static final String f12512c = C4360Q.class.getName().concat(".ARG_KEY_DOCUMENT_TITLE");

    /* JADX INFO: renamed from: d */
    public static final String f12513d = C4360Q.class.getName().concat(".ARG_KEY_BOTTOM_TAB");

    /* JADX INFO: renamed from: f */
    public static final C4677c f12515f = C4685k.m6971a(-1, 6, null);

    /* JADX INFO: renamed from: g */
    public static final C4677c f12516g = C4685k.m6971a(-1, 6, null);

    /* JADX INFO: renamed from: a */
    public static final void m5684a(Context context, int i10) {
        C19981l.m26525g(context, "<this>");
        m5687d(context, i10, null, 6);
    }

    /* JADX INFO: renamed from: b */
    public static final void m5685b(Context context, int i10, Bundle bundle) {
        C19981l.m26525g(context, "<this>");
        m5687d(context, i10, bundle, 4);
    }

    /* JADX INFO: renamed from: c */
    public static final void m5686c(Context context, int i10, Bundle bundle, boolean z10) {
        C19981l.m26525g(context, "<this>");
        if (!(context instanceof Activity)) {
            context = context instanceof ContextThemeWrapper ? ((ContextThemeWrapper) context).getBaseContext() : null;
        }
        if (context instanceof MainActivity) {
            C4390w c4390wM16761i = C13019q.m16761i((Activity) context);
            boolean z11 = c4390wM16761i.f14923b.m7308g().m6664f(i10) != null;
            f12510a.getClass();
            c4390wM16761i.m6720e(m5696m(c4390wM16761i, i10, bundle), bundle, !z11 ? new C4355L(z10, false, -1, false, false, -1, -1, -1, -1) : null, null);
        }
    }

    /* JADX INFO: renamed from: d */
    public static /* synthetic */ void m5687d(Context context, int i10, Bundle bundle, int i11) {
        if ((i11 & 2) != 0) {
            bundle = null;
        }
        m5686c(context, i10, bundle, true);
    }

    /* JADX INFO: renamed from: e */
    public static C4390w m5688e(Context context, boolean z10) {
        C4353J c4353jM13112d1;
        NavHostFragment navHostFragmentM5690g = m5690g(context);
        if (navHostFragmentM5690g != null && (c4353jM13112d1 = navHostFragmentM5690g.m13112d1()) != null) {
            return c4353jM13112d1;
        }
        if (z10) {
            if (context instanceof ActivityC9033t) {
                return C13019q.m16761i((Activity) context);
            }
            if (context instanceof ContextThemeWrapper) {
                Context baseContext = ((ContextThemeWrapper) context).getBaseContext();
                ActivityC9033t activityC9033t = baseContext instanceof ActivityC9033t ? (ActivityC9033t) baseContext : null;
                if (activityC9033t != null) {
                    return C13019q.m16761i(activityC9033t);
                }
            }
        }
        return null;
    }

    /* JADX INFO: renamed from: f */
    public static C4390w m5689f(View view, boolean z10) {
        C19981l.m26525g(view, "view");
        Context context = view.getContext();
        if (!view.isAttachedToWindow()) {
            C19981l.m26522d(context);
            return m5688e(context, z10);
        }
        try {
            C4390w c4390wM6690a = C4360Q.m6690a(view);
            if (c4390wM6690a.f14923b.m7308g().f14831g.f17142c != R.id.activity_level_navigation) {
                return c4390wM6690a;
            }
            C3671p c3671p = f12510a;
            C19981l.m26522d(context);
            c3671p.getClass();
            return m5688e(context, z10);
        } catch (IllegalStateException unused) {
            C19981l.m26522d(context);
            return m5688e(context, z10);
        }
    }

    /* JADX INFO: renamed from: g */
    public static final NavHostFragment m5690g(Context context) {
        boolean z10 = context instanceof ActivityC9033t;
        C3671p c3671p = f12510a;
        if (z10) {
            c3671p.getClass();
            return m5691h((ActivityC9033t) context);
        }
        if (context instanceof ContextThemeWrapper) {
            Context baseContext = ((ContextThemeWrapper) context).getBaseContext();
            ActivityC9033t activityC9033t = baseContext instanceof ActivityC9033t ? (ActivityC9033t) baseContext : null;
            if (activityC9033t != null) {
                c3671p.getClass();
                return m5691h(activityC9033t);
            }
        }
        return null;
    }

    /* JADX INFO: renamed from: h */
    public static NavHostFragment m5691h(ActivityC9033t activityC9033t) {
        AbstractC8989G childFragmentManager;
        AbstractC8989G childFragmentManager2;
        ComponentCallbacksC9028o componentCallbacksC9028oM5692i = m5692i(activityC9033t);
        ComponentCallbacksC9028o componentCallbacksC9028o = (componentCallbacksC9028oM5692i == null || (childFragmentManager2 = componentCallbacksC9028oM5692i.getChildFragmentManager()) == null) ? null : childFragmentManager2.f31362y;
        ComponentCallbacksC9028o componentCallbacksC9028oM12157D = (componentCallbacksC9028o == null || (childFragmentManager = componentCallbacksC9028o.getChildFragmentManager()) == null) ? null : childFragmentManager.m12157D(R.id.nested_nav_host_fragment);
        if (componentCallbacksC9028oM12157D instanceof NavHostFragment) {
            return (NavHostFragment) componentCallbacksC9028oM12157D;
        }
        return null;
    }

    /* JADX INFO: renamed from: i */
    public static ComponentCallbacksC9028o m5692i(ActivityC9033t activityC9033t) {
        AbstractC8989G childFragmentManager;
        ComponentCallbacksC9028o componentCallbacksC9028oM12157D = activityC9033t.m12337M().m12157D(R.id.nav_host_fragment_activity_main);
        if (componentCallbacksC9028oM12157D == null || (childFragmentManager = componentCallbacksC9028oM12157D.getChildFragmentManager()) == null) {
            return null;
        }
        return childFragmentManager.f31362y;
    }

    /* JADX INFO: renamed from: j */
    public static final ComponentCallbacksC9028o m5693j(Context context) {
        AbstractC8989G childFragmentManager;
        NavHostFragment navHostFragmentM5690g = m5690g(context);
        if (navHostFragmentM5690g == null || (childFragmentManager = navHostFragmentM5690g.getChildFragmentManager()) == null) {
            return null;
        }
        return childFragmentManager.f31362y;
    }

    /* JADX WARN: Code duplicated, block: B:12:0x001c  */
    /* JADX INFO: renamed from: k */
    public static final boolean m5694k(Context context) {
        EnumC12179z enumC12179z;
        NavHostFragment navHostFragmentM5690g = m5690g(context);
        if (navHostFragmentM5690g != null) {
            ComponentCallbacksC9028o parentFragment = navHostFragmentM5690g.getParentFragment();
            while (parentFragment != null && !(parentFragment instanceof NavHostContainerFragment)) {
                parentFragment = parentFragment.getParentFragment();
            }
            NavHostContainerFragment navHostContainerFragment = (NavHostContainerFragment) parentFragment;
            if (navHostContainerFragment != null) {
                enumC12179z = navHostContainerFragment.f42701b;
            } else {
                enumC12179z = null;
            }
        } else {
            enumC12179z = null;
        }
        return enumC12179z == EnumC12179z.LIBRARY;
    }

    /* JADX INFO: renamed from: l */
    public static final void m5695l() {
        AppleMusicApplication appleMusicApplication = AppleMusicApplication.f38470Q;
        Object systemService = AppleMusicApplication.C10541a.m15193a().getSystemService("accessibility");
        AccessibilityManager accessibilityManager = systemService instanceof AccessibilityManager ? (AccessibilityManager) systemService : null;
        boolean z10 = false;
        if (accessibilityManager != null && accessibilityManager.isTouchExplorationEnabled()) {
            z10 = true;
        }
        f12514e = !z10;
    }

    /* JADX INFO: renamed from: m */
    public static int m5696m(C4390w c4390w, int i10, Bundle bundle) {
        if (bundle != null && DialogHostFragmentKt.m15260c(bundle)) {
            bundle.getString("playActivityFeatureName");
            C4350G c4350gM6673y = c4390w.f14923b.m7308g().m6673y(i10);
            Context context = c4390w.f14922a;
            Objects.requireNonNull(c4350gM6673y, "Unable to find navigation node for nav id: " + context.getResources().getResourceName(i10));
            if (c4350gM6673y instanceof FragmentNavigator.C9267a) {
                String strM13111u = ((FragmentNavigator.C9267a) c4350gM6673y).m13111u();
                try {
                    DialogHostFragmentKt.m15258a(bundle, Class.forName(strM13111u));
                    return R.id.action_dialog_flow;
                } catch (ClassNotFoundException unused) {
                    throw new IllegalArgumentException("No concrete class found: ".concat(strM13111u));
                }
            }
            if (c4350gM6673y instanceof C9270b.a) {
                C9270b.a aVar = (C9270b.a) c4350gM6673y;
                if (DialogHostFragment.class.getName().equals(aVar.m13115u())) {
                    CharSequence charSequence = aVar.f14822d;
                    Objects.requireNonNull(charSequence, "Unable to find class name label for nav id: " + context.getResources().getResourceName(i10));
                    String string = charSequence.toString();
                    try {
                        DialogHostFragmentKt.m15258a(bundle, Class.forName(string));
                        return i10;
                    } catch (ClassNotFoundException unused2) {
                        throw new IllegalArgumentException(C0001b.m5e("No concrete class found: ", string));
                    }
                }
                aVar.m13115u();
                new Throwable().fillInStackTrace();
            }
        }
        return i10;
    }

    /* JADX INFO: renamed from: n */
    public static final void m5697n(C4390w c4390w, int i10, Bundle bundle, C4355L c4355l, AbstractC4361S.a aVar) {
        C19981l.m26525g(c4390w, "<this>");
        f12510a.getClass();
        c4390w.m6720e(m5696m(c4390w, i10, bundle), bundle, c4355l, aVar);
    }

    @InterfaceC8527d
    /* JADX INFO: renamed from: o */
    public static final void m5698o(View view, int i10, Bundle bundle) {
        C19981l.m26525g(view, "<this>");
        f12510a.getClass();
        C4390w c4390wM5689f = m5689f(view, true);
        if (c4390wM5689f != null) {
            m5697n(c4390wM5689f, i10, bundle, null, null);
            return;
        }
        Context context = view.getContext();
        view.toString();
        Objects.toString(context);
        new Throwable().fillInStackTrace();
    }

    /* JADX INFO: renamed from: p */
    public static /* synthetic */ void m5699p(C4390w c4390w, int i10, Bundle bundle, C4355L c4355l, C3669n.a aVar, int i11) {
        if ((i11 & 2) != 0) {
            bundle = null;
        }
        if ((i11 & 4) != 0) {
            c4355l = null;
        }
        if ((i11 & 8) != 0) {
            aVar = null;
        }
        m5697n(c4390w, i10, bundle, c4355l, aVar);
    }
}
