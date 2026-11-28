package p468x2;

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
import com.google.android.exoplayer2.C;
import java.util.ArrayList;
import java.util.Objects;
import java.util.WeakHashMap;
import kotlin.jvm.internal.l;
import p330q.C5732k;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
@SuppressLint({"PrivateConstructorForUtilityClass"})
public final class E {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static WeakHashMap<View, Q> f82782a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public static final int[] f82783b = {R.id.accessibility_custom_action_0, R.id.accessibility_custom_action_1, R.id.accessibility_custom_action_2, R.id.accessibility_custom_action_3, R.id.accessibility_custom_action_4, R.id.accessibility_custom_action_5, R.id.accessibility_custom_action_6, R.id.accessibility_custom_action_7, R.id.accessibility_custom_action_8, R.id.accessibility_custom_action_9, R.id.accessibility_custom_action_10, R.id.accessibility_custom_action_11, R.id.accessibility_custom_action_12, R.id.accessibility_custom_action_13, R.id.accessibility_custom_action_14, R.id.accessibility_custom_action_15, R.id.accessibility_custom_action_16, R.id.accessibility_custom_action_17, R.id.accessibility_custom_action_18, R.id.accessibility_custom_action_19, R.id.accessibility_custom_action_20, R.id.accessibility_custom_action_21, R.id.accessibility_custom_action_22, R.id.accessibility_custom_action_23, R.id.accessibility_custom_action_24, R.id.accessibility_custom_action_25, R.id.accessibility_custom_action_26, R.id.accessibility_custom_action_27, R.id.accessibility_custom_action_28, R.id.accessibility_custom_action_29, R.id.accessibility_custom_action_30, R.id.accessibility_custom_action_31};

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public static final A f82784c = new A();

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public static final a f82785d = new a();

    /* JADX INFO: compiled from: MusicApp */
    public static abstract class b<T> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final int f82787a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public final Class<T> f82788b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public final int f82789c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        public final int f82790d;

        public b(int i10, Class<T> cls, int i11, int i12) {
            this.f82787a = i10;
            this.f82788b = cls;
            this.f82790d = i11;
            this.f82789c = i12;
        }

        public abstract T a(View view);

        public abstract void b(View view, T t9);

        /* JADX WARN: Multi-variable type inference failed */
        public final void c(View view, T t9) {
            Object tag;
            C6757a c6757a = null;
            int i10 = this.f82787a;
            int i11 = this.f82789c;
            if (Build.VERSION.SDK_INT >= i11) {
                b(view, t9);
                return;
            }
            if (Build.VERSION.SDK_INT >= i11) {
                tag = a(view);
            } else {
                tag = view.getTag(i10);
                if (!this.f82788b.isInstance(tag)) {
                    tag = null;
                }
            }
            if (d(tag, t9)) {
                WeakHashMap<View, Q> weakHashMap = E.f82782a;
                View.AccessibilityDelegate accessibilityDelegateA = i.a(view);
                if (accessibilityDelegateA != null) {
                    c6757a = accessibilityDelegateA instanceof C6757a.C0881a ? ((C6757a.C0881a) accessibilityDelegateA).f82841a : new C6757a(accessibilityDelegateA);
                }
                if (c6757a == null) {
                    c6757a = new C6757a();
                }
                E.k(view, c6757a);
                view.setTag(i10, t9);
                E.f(view, this.f82790d);
            }
        }

        public abstract boolean d(T t9, T t10);
    }

    /* JADX INFO: compiled from: MusicApp */
    public static class c {
        public static WindowInsets a(View view, WindowInsets windowInsets) {
            return view.onApplyWindowInsets(windowInsets);
        }

        public static void b(View view) {
            view.requestApplyInsets();
        }
    }

    /* JADX INFO: compiled from: MusicApp */
    public static class d {

        /* JADX INFO: compiled from: MusicApp */
        public class a implements View.OnApplyWindowInsetsListener {

            /* JADX INFO: renamed from: a, reason: collision with root package name */
            public final /* synthetic */ View f82791a;

            /* JADX INFO: renamed from: b, reason: collision with root package name */
            public final /* synthetic */ InterfaceC6773q f82792b;

            public a(View view, InterfaceC6773q interfaceC6773q) {
                this.f82791a = view;
                this.f82792b = interfaceC6773q;
            }

            @Override // android.view.View.OnApplyWindowInsetsListener
            public WindowInsets onApplyWindowInsets(View view, WindowInsets windowInsets) {
                return this.f82792b.f(view, V.h(view, windowInsets)).g();
            }
        }

        public static V a(View view, V v9, Rect rect) {
            WindowInsets windowInsetsG = v9.g();
            if (windowInsetsG != null) {
                return V.h(view, view.computeSystemWindowInsets(windowInsetsG, rect));
            }
            rect.setEmpty();
            return v9;
        }

        public static ColorStateList b(View view) {
            return view.getBackgroundTintList();
        }

        public static PorterDuff.Mode c(View view) {
            return view.getBackgroundTintMode();
        }

        public static float d(View view) {
            return view.getElevation();
        }

        public static String e(View view) {
            return view.getTransitionName();
        }

        public static float f(View view) {
            return view.getTranslationZ();
        }

        public static float g(View view) {
            return view.getZ();
        }

        public static boolean h(View view) {
            return view.isNestedScrollingEnabled();
        }

        public static void i(View view, ColorStateList colorStateList) {
            view.setBackgroundTintList(colorStateList);
        }

        public static void j(View view, PorterDuff.Mode mode) {
            view.setBackgroundTintMode(mode);
        }

        public static void k(View view, float f10) {
            view.setElevation(f10);
        }

        public static void l(View view, boolean z10) {
            view.setNestedScrollingEnabled(z10);
        }

        public static void m(View view, InterfaceC6773q interfaceC6773q) {
            a aVar = interfaceC6773q != null ? new a(view, interfaceC6773q) : null;
            if (view.getTag(R.id.tag_compat_insets_dispatch) != null) {
                return;
            }
            if (aVar != null) {
                view.setOnApplyWindowInsetsListener(aVar);
            } else {
                view.setOnApplyWindowInsetsListener((View.OnApplyWindowInsetsListener) view.getTag(R.id.tag_window_insets_animation_callback));
            }
        }

        public static void n(View view, String str) {
            view.setTransitionName(str);
        }

        public static void o(View view, float f10) {
            view.setTranslationZ(f10);
        }

        public static void p(View view) {
            view.stopNestedScroll();
        }
    }

    /* JADX INFO: compiled from: MusicApp */
    public static class e {
        public static V a(View view) {
            WindowInsets rootWindowInsets = view.getRootWindowInsets();
            if (rootWindowInsets == null) {
                return null;
            }
            V vH = V.h(null, rootWindowInsets);
            V.k kVar = vH.f82818a;
            kVar.t(vH);
            kVar.d(view.getRootView());
            return vH;
        }

        public static void b(View view, int i10, int i11) {
            view.setScrollIndicators(i10, i11);
        }
    }

    /* JADX INFO: compiled from: MusicApp */
    public static class f {
        public static void a(View view, PointerIcon pointerIcon) {
            view.setPointerIcon(pointerIcon);
        }
    }

    /* JADX INFO: compiled from: MusicApp */
    public static class g {
        public static int a(View view) {
            return view.getImportantForAutofill();
        }

        public static void b(View view, int i10) {
            view.setImportantForAutofill(i10);
        }
    }

    /* JADX INFO: compiled from: MusicApp */
    public static class h {
        public static CharSequence a(View view) {
            return view.getAccessibilityPaneTitle();
        }

        public static boolean b(View view) {
            return view.isAccessibilityHeading();
        }

        public static boolean c(View view) {
            return view.isScreenReaderFocusable();
        }

        public static void d(View view, boolean z10) {
            view.setAccessibilityHeading(z10);
        }

        public static void e(View view, CharSequence charSequence) {
            view.setAccessibilityPaneTitle(charSequence);
        }
    }

    /* JADX INFO: compiled from: MusicApp */
    public static class i {
        public static View.AccessibilityDelegate a(View view) {
            return view.getAccessibilityDelegate();
        }

        public static void b(View view, Context context, int[] iArr, AttributeSet attributeSet, TypedArray typedArray, int i10, int i11) {
            view.saveAttributeDataForStyleable(context, iArr, attributeSet, typedArray, i10, i11);
        }
    }

    /* JADX INFO: compiled from: MusicApp */
    public static class j {
        public static WindowInsets a(View view, WindowInsets windowInsets) {
            return view.dispatchApplyWindowInsets(windowInsets);
        }

        public static CharSequence b(View view) {
            return view.getStateDescription();
        }

        public static W c(View view) {
            WindowInsetsController windowInsetsController = view.getWindowInsetsController();
            if (windowInsetsController != null) {
                return new W(windowInsetsController);
            }
            return null;
        }

        public static void d(View view, CharSequence charSequence) {
            view.setStateDescription(charSequence);
        }
    }

    /* JADX INFO: compiled from: MusicApp */
    public static final class k {
        public static String[] a(View view) {
            return view.getReceiveContentMimeTypes();
        }

        public static C6759c b(View view, C6759c c6759c) {
            ContentInfo contentInfoB = c6759c.f82842a.b();
            Objects.requireNonNull(contentInfoB);
            ContentInfo contentInfoPerformReceiveContent = view.performReceiveContent(contentInfoB);
            if (contentInfoPerformReceiveContent == null) {
                return null;
            }
            return contentInfoPerformReceiveContent == contentInfoB ? c6759c : new C6759c(new C6759c.d(contentInfoPerformReceiveContent));
        }
    }

    public static void a(ViewGroup viewGroup, View view) {
        viewGroup.getOverlay().add(view);
        View view2 = (View) view.getParent();
        l.g(view2, "<this>");
        view2.setTag(R.id.view_tree_disjoint_parent, viewGroup);
    }

    @Deprecated
    public static Q b(View view) {
        if (f82782a == null) {
            f82782a = new WeakHashMap<>();
        }
        Q q2 = f82782a.get(view);
        if (q2 != null) {
            return q2;
        }
        Q q10 = new Q(view);
        f82782a.put(view, q10);
        return q10;
    }

    public static V c(View view, V v9) {
        WindowInsets windowInsetsG = v9.g();
        if (windowInsetsG != null) {
            WindowInsets windowInsetsA = j.a(view, windowInsetsG);
            if (!windowInsetsA.equals(windowInsetsG)) {
                return V.h(view, windowInsetsA);
            }
        }
        return v9;
    }

    public static ArrayList d(View view) {
        ArrayList arrayList = (ArrayList) view.getTag(R.id.tag_accessibility_actions);
        if (arrayList != null) {
            return arrayList;
        }
        ArrayList arrayList2 = new ArrayList();
        view.setTag(R.id.tag_accessibility_actions, arrayList2);
        return arrayList2;
    }

    public static String[] e(C5732k c5732k) {
        return Build.VERSION.SDK_INT >= 31 ? k.a(c5732k) : (String[]) c5732k.getTag(R.id.tag_on_receive_content_mime_types);
    }

    public static void f(View view, int i10) {
        AccessibilityManager accessibilityManager = (AccessibilityManager) view.getContext().getSystemService("accessibility");
        if (accessibilityManager.isEnabled()) {
            boolean z10 = h.a(view) != null && view.isShown() && view.getWindowVisibility() == 0;
            if (view.getAccessibilityLiveRegion() != 0 || z10) {
                AccessibilityEvent accessibilityEventObtain = AccessibilityEvent.obtain();
                accessibilityEventObtain.setEventType(z10 ? 32 : C.ROLE_FLAG_ENHANCED_DIALOG_INTELLIGIBILITY);
                accessibilityEventObtain.setContentChangeTypes(i10);
                if (z10) {
                    accessibilityEventObtain.getText().add(h.a(view));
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
            accessibilityEventObtain2.getText().add(h.a(view));
            accessibilityManager.sendAccessibilityEvent(accessibilityEventObtain2);
        }
    }

    public static V g(View view, V v9) {
        WindowInsets windowInsetsG = v9.g();
        if (windowInsetsG != null) {
            WindowInsets windowInsetsA = c.a(view, windowInsetsG);
            if (!windowInsetsA.equals(windowInsetsG)) {
                return V.h(view, windowInsetsA);
            }
        }
        return v9;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static C6759c h(View view, C6759c c6759c) {
        if (Log.isLoggable("ViewCompat", 3)) {
            Objects.toString(c6759c);
            view.getClass();
            view.getId();
        }
        if (Build.VERSION.SDK_INT >= 31) {
            return k.b(view, c6759c);
        }
        r rVar = (r) view.getTag(R.id.tag_on_receive_content_listener);
        InterfaceC6774s interfaceC6774s = f82784c;
        if (rVar == null) {
            if (view instanceof InterfaceC6774s) {
                interfaceC6774s = (InterfaceC6774s) view;
            }
            return interfaceC6774s.a(c6759c);
        }
        C6759c c6759cA = rVar.a(view, c6759c);
        if (c6759cA == null) {
            return null;
        }
        if (view instanceof InterfaceC6774s) {
            interfaceC6774s = (InterfaceC6774s) view;
        }
        return interfaceC6774s.a(c6759cA);
    }

    public static void i(View view, int i10) {
        ArrayList arrayListD = d(view);
        for (int i11 = 0; i11 < arrayListD.size(); i11++) {
            if (((y2.j.a) arrayListD.get(i11)).a() == i10) {
                arrayListD.remove(i11);
                return;
            }
        }
    }

    public static void j(View view, y2.j.a aVar, p488y2.l lVar) {
        C6757a c6757a;
        if (lVar == null) {
            i(view, aVar.a());
            f(view, 0);
            return;
        }
        y2.j.a aVar2 = new y2.j.a(null, aVar.f84815b, null, lVar, aVar.f84816c);
        View.AccessibilityDelegate accessibilityDelegateA = i.a(view);
        if (accessibilityDelegateA == null) {
            c6757a = null;
        } else {
            c6757a = accessibilityDelegateA instanceof C6757a.C0881a ? ((C6757a.C0881a) accessibilityDelegateA).f82841a : new C6757a(accessibilityDelegateA);
        }
        if (c6757a == null) {
            c6757a = new C6757a();
        }
        k(view, c6757a);
        i(view, aVar2.a());
        d(view).add(aVar2);
        f(view, 0);
    }

    public static void k(View view, C6757a c6757a) {
        if (c6757a == null && (i.a(view) instanceof C6757a.C0881a)) {
            c6757a = new C6757a();
        }
        if (view.getImportantForAccessibility() == 0) {
            view.setImportantForAccessibility(1);
        }
        view.setAccessibilityDelegate(c6757a == null ? null : c6757a.f82840b);
    }

    public static void l(View view, CharSequence charSequence) {
        new B(R.id.tag_accessibility_pane_title, CharSequence.class, 8, 28).c(view, charSequence);
        a aVar = f82785d;
        if (charSequence == null) {
            aVar.f82786a.remove(view);
            view.removeOnAttachStateChangeListener(aVar);
            view.getViewTreeObserver().removeOnGlobalLayoutListener(aVar);
        } else {
            aVar.f82786a.put(view, Boolean.valueOf(view.isShown() && view.getWindowVisibility() == 0));
            view.addOnAttachStateChangeListener(aVar);
            if (view.isAttachedToWindow()) {
                view.getViewTreeObserver().addOnGlobalLayoutListener(aVar);
            }
        }
    }

    public static void m(View view, U.b bVar) {
        view.setWindowInsetsAnimationCallback(bVar != null ? new U.c.a(bVar) : null);
    }

    /* JADX INFO: compiled from: MusicApp */
    public static class a implements ViewTreeObserver.OnGlobalLayoutListener, View.OnAttachStateChangeListener {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final WeakHashMap<View, Boolean> f82786a = new WeakHashMap<>();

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
