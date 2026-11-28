package androidx.navigation.fragment;

import ai.C8535l;
import ai.C8543t;
import android.content.Context;
import android.content.res.TypedArray;
import android.os.Bundle;
import android.util.AttributeSet;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import androidx.fragment.app.AbstractC8989G;
import androidx.fragment.app.C9008a;
import androidx.fragment.app.ComponentCallbacksC9028o;
import androidx.fragment.app.FragmentContainerView;
import com.apple.android.music.R;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.internal.C19981l;
import p093E5.C0999a;
import p298O4.C4353J;
import p298O4.C4360Q;
import p298O4.C4364V;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
@Metadata(m26486d1 = {"\u0000\u0010\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\b\u0016\u0018\u00002\u00020\u00012\u00020\u0002B\u0007¢\u0006\u0004\b\u0003\u0010\u0004¨\u0006\u0005"}, m26487d2 = {"Landroidx/navigation/fragment/NavHostFragment;", "Landroidx/fragment/app/o;", "", "<init>", "()V", "navigation-fragment_release"}, m26488k = 1, m26489mv = {2, 0, 0}, m26491xi = 48)
public class NavHostFragment extends ComponentCallbacksC9028o {

    /* JADX INFO: renamed from: a */
    public final C8543t f32907a = C8535l.m11031b(new C0999a(this, 4));

    /* JADX INFO: renamed from: b */
    public View f32908b;

    /* JADX INFO: renamed from: c */
    public int f32909c;

    /* JADX INFO: renamed from: d */
    public boolean f32910d;

    /* JADX INFO: renamed from: d1 */
    public final C4353J m13112d1() {
        return (C4353J) this.f32907a.getValue();
    }

    @Override // androidx.fragment.app.ComponentCallbacksC9028o
    public final void onAttach(Context context) {
        C19981l.m26525g(context, "context");
        super.onAttach(context);
        if (this.f32910d) {
            AbstractC8989G parentFragmentManager = getParentFragmentManager();
            parentFragmentManager.getClass();
            C9008a c9008a = new C9008a(parentFragmentManager);
            c9008a.m12304o(this);
            c9008a.m12297h(false);
        }
    }

    @Override // androidx.fragment.app.ComponentCallbacksC9028o
    public final void onCreate(Bundle bundle) {
        m13112d1();
        if (bundle != null && bundle.getBoolean("android-support-nav:fragment:defaultHost", false)) {
            this.f32910d = true;
            AbstractC8989G parentFragmentManager = getParentFragmentManager();
            parentFragmentManager.getClass();
            C9008a c9008a = new C9008a(parentFragmentManager);
            c9008a.m12304o(this);
            c9008a.m12297h(false);
        }
        super.onCreate(bundle);
    }

    @Override // androidx.fragment.app.ComponentCallbacksC9028o
    public final View onCreateView(LayoutInflater inflater, ViewGroup viewGroup, Bundle bundle) {
        C19981l.m26525g(inflater, "inflater");
        Context context = inflater.getContext();
        C19981l.m26524f(context, "getContext(...)");
        FragmentContainerView fragmentContainerView = new FragmentContainerView(context);
        int id2 = getId();
        if (id2 == 0 || id2 == -1) {
            id2 = R.id.nav_host_fragment_container;
        }
        fragmentContainerView.setId(id2);
        return fragmentContainerView;
    }

    @Override // androidx.fragment.app.ComponentCallbacksC9028o
    public final void onDestroyView() {
        super.onDestroyView();
        View view = this.f32908b;
        if (view != null && C4360Q.m6690a(view) == m13112d1()) {
            view.setTag(R.id.nav_controller_view_tag, null);
        }
        this.f32908b = null;
    }

    @Override // androidx.fragment.app.ComponentCallbacksC9028o
    public final void onInflate(Context context, AttributeSet attrs, Bundle bundle) {
        C19981l.m26525g(context, "context");
        C19981l.m26525g(attrs, "attrs");
        super.onInflate(context, attrs, bundle);
        TypedArray typedArrayObtainStyledAttributes = context.obtainStyledAttributes(attrs, C4364V.f14893b);
        C19981l.m26524f(typedArrayObtainStyledAttributes, "obtainStyledAttributes(...)");
        int resourceId = typedArrayObtainStyledAttributes.getResourceId(0, 0);
        if (resourceId != 0) {
            this.f32909c = resourceId;
        }
        Unit unit = Unit.f64582a;
        typedArrayObtainStyledAttributes.recycle();
        TypedArray typedArrayObtainStyledAttributes2 = context.obtainStyledAttributes(attrs, C9278j.f32935c);
        C19981l.m26524f(typedArrayObtainStyledAttributes2, "obtainStyledAttributes(...)");
        if (typedArrayObtainStyledAttributes2.getBoolean(0, false)) {
            this.f32910d = true;
        }
        typedArrayObtainStyledAttributes2.recycle();
    }

    @Override // androidx.fragment.app.ComponentCallbacksC9028o
    public final void onSaveInstanceState(Bundle outState) {
        C19981l.m26525g(outState, "outState");
        super.onSaveInstanceState(outState);
        if (this.f32910d) {
            outState.putBoolean("android-support-nav:fragment:defaultHost", true);
        }
    }

    @Override // androidx.fragment.app.ComponentCallbacksC9028o
    public final void onViewCreated(View view, Bundle bundle) {
        C19981l.m26525g(view, "view");
        super.onViewCreated(view, bundle);
        if (!(view instanceof ViewGroup)) {
            throw new IllegalStateException(("created host view " + view + " is not a ViewGroup").toString());
        }
        C4353J c4353jM13112d1 = m13112d1();
        C4360Q c4360q = C4360Q.f14881a;
        view.setTag(R.id.nav_controller_view_tag, c4353jM13112d1);
        ViewGroup viewGroup = (ViewGroup) view;
        if (viewGroup.getParent() != null) {
            Object parent = viewGroup.getParent();
            C19981l.m26523e(parent, "null cannot be cast to non-null type android.view.View");
            View view2 = (View) parent;
            this.f32908b = view2;
            if (view2.getId() == getId()) {
                View view3 = this.f32908b;
                C19981l.m26522d(view3);
                view3.setTag(R.id.nav_controller_view_tag, m13112d1());
            }
        }
    }
}
