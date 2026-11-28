package p943x2;

import android.annotation.SuppressLint;
import android.content.Context;
import android.content.res.ColorStateList;
import android.content.res.TypedArray;
import android.graphics.PorterDuff;
import android.graphics.Rect;
import android.os.Build;
import android.util.AttributeSet;
import android.util.Log;
import android.view.ContentInfo;
import android.view.PointerIcon;
import android.view.View;
import android.view.ViewGroup;
import android.view.ViewTreeObserver;
import android.view.WindowInsets;
import android.view.WindowInsetsController;
import android.view.accessibility.AccessibilityEvent;
import android.view.accessibility.AccessibilityManager;
import com.apple.android.music.R;
import com.google.android.exoplayer2.C16311C;
import java.util.ArrayList;
import java.util.Objects;
import java.util.WeakHashMap;
import kotlin.jvm.internal.C19981l;
import p821q.C21713k;
import p965y2.C25281j;
import p965y2.InterfaceC25283l;

/* JADX INFO: renamed from: x2.E */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
@SuppressLint({"PrivateConstructorForUtilityClass"})
public final class C24861E {

    /* JADX INFO: renamed from: a */
    public static WeakHashMap<View, C24873Q> f84630a;

    /* JADX INFO: renamed from: b */
    public static final int[] f84631b = {R.id.accessibility_custom_action_0, R.id.accessibility_custom_action_1, R.id.accessibility_custom_action_2, R.id.accessibility_custom_action_3, R.id.accessibility_custom_action_4, R.id.accessibility_custom_action_5, R.id.accessibility_custom_action_6, R.id.accessibility_custom_action_7, R.id.accessibility_custom_action_8, R.id.accessibility_custom_action_9, R.id.accessibility_custom_action_10, R.id.accessibility_custom_action_11, R.id.accessibility_custom_action_12, R.id.accessibility_custom_action_13, R.id.accessibility_custom_action_14, R.id.accessibility_custom_action_15, R.id.accessibility_custom_action_16, R.id.accessibility_custom_action_17, R.id.accessibility_custom_action_18, R.id.accessibility_custom_action_19, R.id.accessibility_custom_action_20, R.id.accessibility_custom_action_21, R.id.accessibility_custom_action_22, R.id.accessibility_custom_action_23, R.id.accessibility_custom_action_24, R.id.accessibility_custom_action_25, R.id.accessibility_custom_action_26, R.id.accessibility_custom_action_27, R.id.accessibility_custom_action_28, R.id.accessibility_custom_action_29, R.id.accessibility_custom_action_30, R.id.accessibility_custom_action_31};

    /* JADX INFO: renamed from: c */
    public static final C24857A f84632c = new C24857A();

    /* JADX INFO: renamed from: d */
    public static final a f84633d = new a();

    /* JADX INFO: renamed from: x2.E$b */
    /* JADX INFO: compiled from: MusicApp */
    public static abstract class b<T> {

        /* JADX INFO: renamed from: a */
        public final int f84635a;

        /* JADX INFO: renamed from: b */
        public final Class<T> f84636b;

        /* JADX INFO: renamed from: c */
        public final int f84637c;

        /* JADX INFO: renamed from: d */
        public final int f84638d;

        public b(int i10, Class<T> cls, int i11, int i12) {
            this.f84635a = i10;
            this.f84636b = cls;
            this.f84638d = i11;
            this.f84637c = i12;
        }

        /* JADX INFO: renamed from: a */
        public abstract T mo30913a(View view);

        /* JADX INFO: renamed from: b */
        public abstract void mo30914b(View view, T t9);

        /* JADX WARN: Multi-variable type inference failed */
        /* JADX INFO: renamed from: c */
        public final void m30929c(View view, T t9) {
            Object tag;
            C24879a c24879a = null;
            int i10 = this.f84635a;
            int i11 = this.f84637c;
            if (Build.VERSION.SDK_INT >= i11) {
                mo30914b(view, t9);
                return;
            }
            if (Build.VERSION.SDK_INT >= i11) {
                tag = mo30913a(view);
            } else {
                tag = view.getTag(i10);
                if (!this.f84636b.isInstance(tag)) {
                    tag = null;
                }
            }
            if (mo30915d(tag, t9)) {
                WeakHashMap<View, C24873Q> weakHashMap = C24861E.f84630a;
                View.AccessibilityDelegate accessibilityDelegateM30958a = i.m30958a(view);
                if (accessibilityDelegateM30958a != null) {
                    c24879a = accessibilityDelegateM30958a instanceof C24879a.a ? ((C24879a.a) accessibilityDelegateM30958a).f84690a : new C24879a(accessibilityDelegateM30958a);
                }
                if (c24879a == null) {
                    c24879a = new C24879a();
                }
                C24861E.m30926k(view, c24879a);
                view.setTag(i10, t9);
                C24861E.m30921f(view, this.f84638d);
            }
        }

        /* JADX INFO: renamed from: d */
        public abstract boolean mo30915d(T t9, T t10);
    }

    /* JADX INFO: renamed from: x2.E$c */
    /* JADX INFO: compiled from: MusicApp */
    public static class c {
        /* JADX INFO: renamed from: a */
        public static WindowInsets m30930a(View view, WindowInsets windowInsets) {
            return view.onApplyWindowInsets(windowInsets);
        }

        /* JADX INFO: renamed from: b */
        public static void m30931b(View view) {
            view.requestApplyInsets();
        }
    }

    /* JADX INFO: renamed from: x2.E$d */
    /* JADX INFO: compiled from: MusicApp */
    public static class d {

        /* JADX INFO: renamed from: x2.E$d$a */
        /* JADX INFO: compiled from: MusicApp */
        public class a implements View.OnApplyWindowInsetsListener {

            /* JADX INFO: renamed from: a */
            public final /* synthetic */ View f84639a;

            /* JADX INFO: renamed from: b */
            public final /* synthetic */ InterfaceC24895q f84640b;

            public a(View view, InterfaceC24895q interfaceC24895q) {
                this.f84639a = view;
                this.f84640b = interfaceC24895q;
            }

            @Override // android.view.View.OnApplyWindowInsetsListener
            public WindowInsets onApplyWindowInsets(View view, WindowInsets windowInsets) {
                return this.f84640b.mo223f(view, C24877V.m30978h(view, windowInsets)).m30984g();
            }
        }

        /* JADX INFO: renamed from: a */
        public static C24877V m30932a(View view, C24877V c24877v, Rect rect) {
            WindowInsets windowInsetsM30984g = c24877v.m30984g();
            if (windowInsetsM30984g != null) {
                return C24877V.m30978h(view, view.computeSystemWindowInsets(windowInsetsM30984g, rect));
            }
            rect.setEmpty();
            return c24877v;
        }

        /* JADX INFO: renamed from: b */
        public static ColorStateList m30933b(View view) {
            return view.getBackgroundTintList();
        }

        /* JADX INFO: renamed from: c */
        public static PorterDuff.Mode m30934c(View view) {
            return view.getBackgroundTintMode();
        }

        /* JADX INFO: renamed from: d */
        public static float m30935d(View view) {
            return view.getElevation();
        }

        /* JADX INFO: renamed from: e */
        public static String m30936e(View view) {
            return view.getTransitionName();
        }

        /* JADX INFO: renamed from: f */
        public static float m30937f(View view) {
            return view.getTranslationZ();
        }

        /* JADX INFO: renamed from: g */
        public static float m30938g(View view) {
            return view.getZ();
        }

        /* JADX INFO: renamed from: h */
        public static boolean m30939h(View view) {
            return view.isNestedScrollingEnabled();
        }

        /* JADX INFO: renamed from: i */
        public static void m30940i(View view, ColorStateList colorStateList) {
            view.setBackgroundTintList(colorStateList);
        }

        /* JADX INFO: renamed from: j */
        public static void m30941j(View view, PorterDuff.Mode mode) {
            view.setBackgroundTintMode(mode);
        }

        /* JADX INFO: renamed from: k */
        public static void m30942k(View view, float f10) {
            view.setElevation(f10);
        }

        /* JADX INFO: renamed from: l */
        public static void m30943l(View view, boolean z10) {
            view.setNestedScrollingEnabled(z10);
        }

        /* JADX INFO: renamed from: m */
        public static void m30944m(View view, InterfaceC24895q interfaceC24895q) {
            a aVar = interfaceC24895q != null ? new a(view, interfaceC24895q) : null;
            if (view.getTag(R.id.tag_compat_insets_dispatch) != null) {
                return;
            }
            if (aVar != null) {
                view.setOnApplyWindowInsetsListener(aVar);
            } else {
                view.setOnApplyWindowInsetsListener((View.OnApplyWindowInsetsListener) view.getTag(R.id.tag_window_insets_animation_callback));
            }
        }

        /* JADX INFO: renamed from: n */
        public static void m30945n(View view, String str) {
            view.setTransitionName(str);
        }

        /* JADX INFO: renamed from: o */
        public static void m30946o(View view, float f10) {
            view.setTranslationZ(f10);
        }

        /* JADX INFO: renamed from: p */
        public static void m30947p(View view) {
            view.stopNestedScroll();
        }
    }

    /* JADX INFO: renamed from: x2.E$e */
    /* JADX INFO: compiled from: MusicApp */
    public static class e {
        /* JADX INFO: renamed from: a */
        public static C24877V m30948a(View view) {
            WindowInsets rootWindowInsets = view.getRootWindowInsets();
            if (rootWindowInsets == null) {
                return null;
            }
            C24877V c24877vM30978h = C24877V.m30978h(null, rootWindowInsets);
            C24877V.k kVar = c24877vM30978h.f84666a;
            kVar.mo31007t(c24877vM30978h);
            kVar.mo30997d(view.getRootView());
            return c24877vM30978h;
        }

        /* JADX INFO: renamed from: b */
        public static void m30949b(View view, int i10, int i11) {
            view.setScrollIndicators(i10, i11);
        }
    }

    /* JADX INFO: renamed from: x2.E$f */
    /* JADX INFO: compiled from: MusicApp */
    public static class f {
        /* JADX INFO: renamed from: a */
        public static void m30950a(View view, PointerIcon pointerIcon) {
            view.setPointerIcon(pointerIcon);
        }
    }

    /* JADX INFO: renamed from: x2.E$g */
    /* JADX INFO: compiled from: MusicApp */
    public static class g {
        /* JADX INFO: renamed from: a */
        public static int m30951a(View view) {
            return view.getImportantForAutofill();
        }

        /* JADX INFO: renamed from: b */
        public static void m30952b(View view, int i10) {
            view.setImportantForAutofill(i10);
        }
    }

    /* JADX INFO: renamed from: x2.E$h */
    /* JADX INFO: compiled from: MusicApp */
    public static class h {
        /* JADX INFO: renamed from: a */
        public static CharSequence m30953a(View view) {
            return view.getAccessibilityPaneTitle();
        }

        /* JADX INFO: renamed from: b */
        public static boolean m30954b(View view) {
            return view.isAccessibilityHeading();
        }

        /* JADX INFO: renamed from: c */
        public static boolean m30955c(View view) {
            return view.isScreenReaderFocusable();
        }

        /* JADX INFO: renamed from: d */
        public static void m30956d(View view, boolean z10) {
            view.setAccessibilityHeading(z10);
        }

        /* JADX INFO: renamed from: e */
        public static void m30957e(View view, CharSequence charSequence) {
            view.setAccessibilityPaneTitle(charSequence);
        }
    }

    /* JADX INFO: renamed from: x2.E$i */
    /* JADX INFO: compiled from: MusicApp */
    public static class i {
        /* JADX INFO: renamed from: a */
        public static View.AccessibilityDelegate m30958a(View view) {
            return view.getAccessibilityDelegate();
        }

        /* JADX INFO: renamed from: b */
        public static void m30959b(View view, Context context, int[] iArr, AttributeSet attributeSet, TypedArray typedArray, int i10, int i11) {
            view.saveAttributeDataForStyleable(context, iArr, attributeSet, typedArray, i10, i11);
        }
    }

    /* JADX INFO: renamed from: x2.E$j */
    /* JADX INFO: compiled from: MusicApp */
    public static class j {
        /* JADX INFO: renamed from: a */
        public static WindowInsets m30960a(View view, WindowInsets windowInsets) {
            return view.dispatchApplyWindowInsets(windowInsets);
        }

        /* JADX INFO: renamed from: b */
        public static CharSequence m30961b(View view) {
            return view.getStateDescription();
        }

        /* JADX INFO: renamed from: c */
        public static C24878W m30962c(View view) {
            WindowInsetsController windowInsetsController = view.getWindowInsetsController();
            if (windowInsetsController != null) {
                return new C24878W(windowInsetsController);
            }
            return null;
        }

        /* JADX INFO: renamed from: d */
        public static void m30963d(View view, CharSequence charSequence) {
            view.setStateDescription(charSequence);
        }
    }

    /* JADX INFO: renamed from: x2.E$k */
    /* JADX INFO: compiled from: MusicApp */
    public static final class k {
        /* JADX INFO: renamed from: a */
        public static String[] m30964a(View view) {
            return view.getReceiveContentMimeTypes();
        }

        /* JADX INFO: renamed from: b */
        public static C24881c m30965b(View view, C24881c c24881c) {
            ContentInfo contentInfoMo31034b = c24881c.f84691a.mo31034b();
            Objects.requireNonNull(contentInfoMo31034b);
            ContentInfo contentInfoPerformReceiveContent = view.performReceiveContent(contentInfoMo31034b);
            if (contentInfoPerformReceiveContent == null) {
                return null;
            }
            return contentInfoPerformReceiveContent == contentInfoMo31034b ? c24881c : new C24881c(new C24881c.d(contentInfoPerformReceiveContent));
        }
    }

    /* JADX INFO: renamed from: a */
    public static void m30916a(ViewGroup viewGroup, View view) {
        viewGroup.getOverlay().add(view);
        View view2 = (View) view.getParent();
        C19981l.m26525g(view2, "<this>");
        view2.setTag(R.id.view_tree_disjoint_parent, viewGroup);
    }

    @Deprecated
    /* JADX INFO: renamed from: b */
    public static C24873Q m30917b(View view) {
        if (f84630a == null) {
            f84630a = new WeakHashMap<>();
        }
        C24873Q c24873q = f84630a.get(view);
        if (c24873q != null) {
            return c24873q;
        }
        C24873Q c24873q2 = new C24873Q(view);
        f84630a.put(view, c24873q2);
        return c24873q2;
    }

    /* JADX INFO: renamed from: c */
    public static C24877V m30918c(View view, C24877V c24877v) {
        WindowInsets windowInsetsM30984g = c24877v.m30984g();
        if (windowInsetsM30984g != null) {
            WindowInsets windowInsetsM30960a = j.m30960a(view, windowInsetsM30984g);
            if (!windowInsetsM30960a.equals(windowInsetsM30984g)) {
                return C24877V.m30978h(view, windowInsetsM30960a);
            }
        }
        return c24877v;
    }

    /* JADX INFO: renamed from: d */
    public static ArrayList m30919d(View view) {
        ArrayList arrayList = (ArrayList) view.getTag(R.id.tag_accessibility_actions);
        if (arrayList != null) {
            return arrayList;
        }
        ArrayList arrayList2 = new ArrayList();
        view.setTag(R.id.tag_accessibility_actions, arrayList2);
        return arrayList2;
    }

    /* JADX INFO: renamed from: e */
    public static String[] m30920e(C21713k c21713k) {
        return Build.VERSION.SDK_INT >= 31 ? k.m30964a(c21713k) : (String[]) c21713k.getTag(R.id.tag_on_receive_content_mime_types);
    }

    /* JADX INFO: renamed from: f */
    public static void m30921f(View view, int i10) {
        AccessibilityManager accessibilityManager = (AccessibilityManager) view.getContext().getSystemService("accessibility");
        if (accessibilityManager.isEnabled()) {
            boolean z10 = h.m30953a(view) != null && view.isShown() && view.getWindowVisibility() == 0;
            if (view.getAccessibilityLiveRegion() != 0 || z10) {
                AccessibilityEvent accessibilityEventObtain = AccessibilityEvent.obtain();
                accessibilityEventObtain.setEventType(z10 ? 32 : C16311C.ROLE_FLAG_ENHANCED_DIALOG_INTELLIGIBILITY);
                accessibilityEventObtain.setContentChangeTypes(i10);
                if (z10) {
                    accessibilityEventObtain.getText().add(h.m30953a(view));
                    if (view.getImportantForAccessibility() == 0) {
                        view.setImportantForAccessibility(1);
                    }
                }
                view.sendAccessibilityEventUnchecked(accessibilityEventObtain);
                return;
            }
            if (i10 != 32) {
                if (view.getParent() != null) {
                    try {
                        view.getParent().notifySubtreeAccessibilityStateChanged(view, view, i10);
                        return;
                    } catch (AbstractMethodError unused) {
                        view.getParent().getClass();
                        return;
                    }
                }
                return;
            }
            AccessibilityEvent accessibilityEventObtain2 = AccessibilityEvent.obtain();
            view.onInitializeAccessibilityEvent(accessibilityEventObtain2);
            accessibilityEventObtain2.setEventType(32);
            accessibilityEventObtain2.setContentChangeTypes(i10);
            accessibilityEventObtain2.setSource(view);
            view.onPopulateAccessibilityEvent(accessibilityEventObtain2);
            accessibilityEventObtain2.getText().add(h.m30953a(view));
            accessibilityManager.sendAccessibilityEvent(accessibilityEventObtain2);
        }
    }

    /* JADX INFO: renamed from: g */
    public static C24877V m30922g(View view, C24877V c24877v) {
        WindowInsets windowInsetsM30984g = c24877v.m30984g();
        if (windowInsetsM30984g != null) {
            WindowInsets windowInsetsM30930a = c.m30930a(view, windowInsetsM30984g);
            if (!windowInsetsM30930a.equals(windowInsetsM30984g)) {
                return C24877V.m30978h(view, windowInsetsM30930a);
            }
        }
        return c24877v;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX INFO: renamed from: h */
    public static C24881c m30923h(View view, C24881c c24881c) {
        if (Log.isLoggable("ViewCompat", 3)) {
            Objects.toString(c24881c);
            view.getClass();
            view.getId();
        }
        if (Build.VERSION.SDK_INT >= 31) {
            return k.m30965b(view, c24881c);
        }
        InterfaceC24896r interfaceC24896r = (InterfaceC24896r) view.getTag(R.id.tag_on_receive_content_listener);
        InterfaceC24897s interfaceC24897s = f84632c;
        if (interfaceC24896r == null) {
            if (view instanceof InterfaceC24897s) {
                interfaceC24897s = (InterfaceC24897s) view;
            }
            return interfaceC24897s.mo28416a(c24881c);
        }
        C24881c c24881cMo473a = interfaceC24896r.mo473a(view, c24881c);
        if (c24881cMo473a == null) {
            return null;
        }
        if (view instanceof InterfaceC24897s) {
            interfaceC24897s = (InterfaceC24897s) view;
        }
        return interfaceC24897s.mo28416a(c24881cMo473a);
    }

    /* JADX INFO: renamed from: i */
    public static void m30924i(View view, int i10) {
        ArrayList arrayListM30919d = m30919d(view);
        for (int i11 = 0; i11 < arrayListM30919d.size(); i11++) {
            if (((C25281j.a) arrayListM30919d.get(i11)).m31347a() == i10) {
                arrayListM30919d.remove(i11);
                return;
            }
        }
    }

    /* JADX INFO: renamed from: j */
    public static void m30925j(View view, C25281j.a aVar, InterfaceC25283l interfaceC25283l) {
        C24879a c24879a;
        if (interfaceC25283l == null) {
            m30924i(view, aVar.m31347a());
            m30921f(view, 0);
            return;
        }
        C25281j.a aVar2 = new C25281j.a(null, aVar.f86701b, null, interfaceC25283l, aVar.f86702c);
        View.AccessibilityDelegate accessibilityDelegateM30958a = i.m30958a(view);
        if (accessibilityDelegateM30958a == null) {
            c24879a = null;
        } else {
            c24879a = accessibilityDelegateM30958a instanceof C24879a.a ? ((C24879a.a) accessibilityDelegateM30958a).f84690a : new C24879a(accessibilityDelegateM30958a);
        }
        if (c24879a == null) {
            c24879a = new C24879a();
        }
        m30926k(view, c24879a);
        m30924i(view, aVar2.m31347a());
        m30919d(view).add(aVar2);
        m30921f(view, 0);
    }

    /* JADX INFO: renamed from: k */
    public static void m30926k(View view, C24879a c24879a) {
        if (c24879a == null && (i.m30958a(view) instanceof C24879a.a)) {
            c24879a = new C24879a();
        }
        if (view.getImportantForAccessibility() == 0) {
            view.setImportantForAccessibility(1);
        }
        view.setAccessibilityDelegate(c24879a == null ? null : c24879a.f84689b);
    }

    /* JADX INFO: renamed from: l */
    public static void m30927l(View view, CharSequence charSequence) {
        new C24858B(R.id.tag_accessibility_pane_title, CharSequence.class, 8, 28).m30929c(view, charSequence);
        a aVar = f84633d;
        if (charSequence == null) {
            aVar.f84634a.remove(view);
            view.removeOnAttachStateChangeListener(aVar);
            view.getViewTreeObserver().removeOnGlobalLayoutListener(aVar);
        } else {
            aVar.f84634a.put(view, Boolean.valueOf(view.isShown() && view.getWindowVisibility() == 0));
            view.addOnAttachStateChangeListener(aVar);
            if (view.isAttachedToWindow()) {
                view.getViewTreeObserver().addOnGlobalLayoutListener(aVar);
            }
        }
    }

    /* JADX INFO: renamed from: m */
    public static void m30928m(View view, C24876U.b bVar) {
        view.setWindowInsetsAnimationCallback(bVar != null ? new C24876U.c.a(bVar) : null);
    }

    /* JADX INFO: renamed from: x2.E$a */
    /* JADX INFO: compiled from: MusicApp */
    public static class a implements ViewTreeObserver.OnGlobalLayoutListener, View.OnAttachStateChangeListener {

        /* JADX INFO: renamed from: a */
        public final WeakHashMap<View, Boolean> f84634a = new WeakHashMap<>();

        @Override // android.view.View.OnAttachStateChangeListener
        public final void onViewAttachedToWindow(View view) {
            view.getViewTreeObserver().addOnGlobalLayoutListener(this);
        }

        @Override // android.view.ViewTreeObserver.OnGlobalLayoutListener
        public final void onGlobalLayout() {
        }

        @Override // android.view.View.OnAttachStateChangeListener
        public final void onViewDetachedFromWindow(View view) {
        }
    }
}
