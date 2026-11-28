package androidx.navigation.fragment;

import O4.J;
import O4.Q;
import O4.V;
import android.content.Context;
import android.content.res.TypedArray;
import android.os.Bundle;
import android.util.AttributeSet;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import androidx.fragment.app.C2853a;
import androidx.fragment.app.ComponentCallbacksC2867o;
import androidx.fragment.app.FragmentContainerView;
import androidx.fragment.app.G;
import com.apple.android.music.R;
import kotlin.Metadata;
import kotlin.Unit;
import p020ai.l;
import p020ai.t;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
@Metadata(d1 = {"\u0000\u0010\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\b\u0016\u0018\u00002\u00020\u00012\u00020\u0002B\u0007¢\u0006\u0004\b\u0003\u0010\u0004¨\u0006\u0005"}, d2 = {"Landroidx/navigation/fragment/NavHostFragment;", "Landroidx/fragment/app/o;", "", "<init>", "()V", "navigation-fragment_release"}, k = 1, mv = {2, 0, 0}, xi = 48)
public class NavHostFragment extends ComponentCallbacksC2867o {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final t f32414a = l.b(new E5.a(this, 4));

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public View f32415b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public int f32416c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public boolean f32417d;

    public final J d1() {
        return (J) this.f32414a.getValue();
    }

    @Override // androidx.fragment.app.ComponentCallbacksC2867o
    public final void onAttach(Context context) {
        kotlin.jvm.internal.l.g(context, "context");
        super.onAttach(context);
        if (this.f32417d) {
            G parentFragmentManager = getParentFragmentManager();
            parentFragmentManager.getClass();
            C2853a c2853a = new C2853a(parentFragmentManager);
            c2853a.o(this);
            c2853a.h(false);
        }
    }

    @Override // androidx.fragment.app.ComponentCallbacksC2867o
    public final void onCreate(Bundle bundle) {
        d1();
        if (bundle != null && bundle.getBoolean("android-support-nav:fragment:defaultHost", false)) {
            this.f32417d = true;
            G parentFragmentManager = getParentFragmentManager();
            parentFragmentManager.getClass();
            C2853a c2853a = new C2853a(parentFragmentManager);
            c2853a.o(this);
            c2853a.h(false);
        }
        super.onCreate(bundle);
    }

    @Override // androidx.fragment.app.ComponentCallbacksC2867o
    public final View onCreateView(LayoutInflater inflater, ViewGroup viewGroup, Bundle bundle) {
        kotlin.jvm.internal.l.g(inflater, "inflater");
        Context context = inflater.getContext();
        kotlin.jvm.internal.l.f(context, "getContext(...)");
        FragmentContainerView fragmentContainerView = new FragmentContainerView(context);
        int id2 = getId();
        if (id2 == 0 || id2 == -1) {
            id2 = R.id.nav_host_fragment_container;
        }
        fragmentContainerView.setId(id2);
        return fragmentContainerView;
    }

    @Override // androidx.fragment.app.ComponentCallbacksC2867o
    public final void onDestroyView() {
        super.onDestroyView();
        View view = this.f32415b;
        if (view != null && Q.a(view) == d1()) {
            view.setTag(R.id.nav_controller_view_tag, null);
        }
        this.f32415b = null;
    }

    @Override // androidx.fragment.app.ComponentCallbacksC2867o
    public final void onInflate(Context context, AttributeSet attrs, Bundle bundle) {
        kotlin.jvm.internal.l.g(context, "context");
        kotlin.jvm.internal.l.g(attrs, "attrs");
        super.onInflate(context, attrs, bundle);
        TypedArray typedArrayObtainStyledAttributes = context.obtainStyledAttributes(attrs, V.f14705b);
        kotlin.jvm.internal.l.f(typedArrayObtainStyledAttributes, "obtainStyledAttributes(...)");
        int resourceId = typedArrayObtainStyledAttributes.getResourceId(0, 0);
        if (resourceId != 0) {
            this.f32416c = resourceId;
        }
        Unit unit = Unit.f62964a;
        typedArrayObtainStyledAttributes.recycle();
        TypedArray typedArrayObtainStyledAttributes2 = context.obtainStyledAttributes(attrs, j.f32442c);
        kotlin.jvm.internal.l.f(typedArrayObtainStyledAttributes2, "obtainStyledAttributes(...)");
        if (typedArrayObtainStyledAttributes2.getBoolean(0, false)) {
            this.f32417d = true;
        }
        typedArrayObtainStyledAttributes2.recycle();
    }

    @Override // androidx.fragment.app.ComponentCallbacksC2867o
    public final void onSaveInstanceState(Bundle outState) {
        kotlin.jvm.internal.l.g(outState, "outState");
        super.onSaveInstanceState(outState);
        if (this.f32417d) {
            outState.putBoolean("android-support-nav:fragment:defaultHost", true);
        }
    }

    @Override // androidx.fragment.app.ComponentCallbacksC2867o
    public final void onViewCreated(View view, Bundle bundle) {
        kotlin.jvm.internal.l.g(view, "view");
        super.onViewCreated(view, bundle);
        if (!(view instanceof ViewGroup)) {
            throw new IllegalStateException(("created host view " + view + " is not a ViewGroup").toString());
        }
        J jD1 = d1();
        Q q2 = Q.f14693a;
        view.setTag(R.id.nav_controller_view_tag, jD1);
        ViewGroup viewGroup = (ViewGroup) view;
        if (viewGroup.getParent() != null) {
            Object parent = viewGroup.getParent();
            kotlin.jvm.internal.l.e(parent, "null cannot be cast to non-null type android.view.View");
            View view2 = (View) parent;
            this.f32415b = view2;
            if (view2.getId() == getId()) {
                View view3 = this.f32415b;
                kotlin.jvm.internal.l.d(view3);
                view3.setTag(R.id.nav_controller_view_tag, d1());
            }
        }
    }
}
