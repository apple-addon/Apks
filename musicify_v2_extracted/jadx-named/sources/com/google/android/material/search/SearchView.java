package com.google.android.material.search;

import android.animation.AnimatorSet;
import android.animation.ValueAnimator;
import android.annotation.SuppressLint;
import android.app.Activity;
import android.content.Context;
import android.content.ContextWrapper;
import android.content.res.TypedArray;
import android.graphics.Paint;
import android.graphics.Rect;
import android.graphics.drawable.Drawable;
import android.os.Build;
import android.os.Parcel;
import android.os.Parcelable;
import android.text.Editable;
import android.text.TextUtils;
import android.util.AttributeSet;
import android.view.LayoutInflater;
import android.view.Menu;
import android.view.MotionEvent;
import android.view.View;
import android.view.ViewGroup;
import android.view.Window;
import android.widget.EditText;
import android.widget.FrameLayout;
import android.widget.ImageButton;
import android.widget.TextView;
import androidx.appcompat.widget.ActionMenuView;
import androidx.appcompat.widget.Toolbar;
import androidx.coordinatorlayout.widget.CoordinatorLayout;
import com.apple.android.music.R;
import com.apple.android.music.library2.ViewOnClickListenerC12873w;
import com.apple.android.music.search.fragments.viewpager.RunnableC14724g;
import com.google.android.material.appbar.MaterialToolbar;
import com.google.android.material.internal.ClippableRoundedCornerLayout;
import com.google.android.material.internal.TouchObserverFrameLayout;
import com.google.android.material.search.SearchView;
import java.util.HashMap;
import java.util.Iterator;
import java.util.LinkedHashSet;
import java.util.WeakHashMap;
import p006A6.C0085k;
import p041Bj.C0433a;
import p059Cf.RunnableC0636h;
import p075D9.ViewOnClickListenerC0825b;
import p111F2.C1236a;
import p132G2.AbstractC1485a;
import p134G4.C1509E;
import p145Gf.RunnableC1672A;
import p186If.C2395a;
import p196J4.RunnableC2730k1;
import p279N5.C3874b0;
import p360R3.RunnableC4960D;
import p468Wa.ViewOnClickListenerC7433c;
import p472We.C7477a;
import p491Xe.C7829b;
import p609e.C18191b;
import p755m.C20419b;
import p787o2.C21040a;
import p800of.C21209a;
import p808p1.RunnableC21476q;
import p855rf.C22957A;
import p855rf.C22965e;
import p855rf.C22977q;
import p855rf.C22984x;
import p855rf.C22985y;
import p943x2.C24861E;
import p943x2.C24873Q;
import p943x2.C24877V;
import p943x2.InterfaceC24895q;
import p998zf.C25910f;
import p998zf.ViewOnTouchListenerC25908d;
import tf.C23331d;
import tf.C23335h;
import tf.InterfaceC23329b;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public class SearchView extends FrameLayout implements CoordinatorLayout.InterfaceC8843b, InterfaceC23329b {

    /* JADX INFO: renamed from: i0 */
    public static final /* synthetic */ int f56408i0 = 0;

    /* JADX INFO: renamed from: H */
    public final boolean f56409H;

    /* JADX INFO: renamed from: L */
    public final C17648e f56410L;

    /* JADX INFO: renamed from: M */
    public final C23331d f56411M;

    /* JADX INFO: renamed from: Q */
    public final boolean f56412Q;

    /* JADX INFO: renamed from: T */
    public final C21209a f56413T;

    /* JADX INFO: renamed from: U */
    public final LinkedHashSet f56414U;

    /* JADX INFO: renamed from: V */
    public SearchBar f56415V;

    /* JADX INFO: renamed from: W */
    public int f56416W;

    /* JADX INFO: renamed from: a */
    public final View f56417a;

    /* JADX INFO: renamed from: a0 */
    public boolean f56418a0;

    /* JADX INFO: renamed from: b */
    public final ClippableRoundedCornerLayout f56419b;

    /* JADX INFO: renamed from: b0 */
    public boolean f56420b0;

    /* JADX INFO: renamed from: c */
    public final View f56421c;

    /* JADX INFO: renamed from: c0 */
    public boolean f56422c0;

    /* JADX INFO: renamed from: d */
    public final View f56423d;

    /* JADX INFO: renamed from: d0 */
    public final int f56424d0;

    /* JADX INFO: renamed from: e */
    public final FrameLayout f56425e;

    /* JADX INFO: renamed from: e0 */
    public boolean f56426e0;

    /* JADX INFO: renamed from: f */
    public final FrameLayout f56427f;

    /* JADX INFO: renamed from: f0 */
    public boolean f56428f0;

    /* JADX INFO: renamed from: g */
    public final MaterialToolbar f56429g;

    /* JADX INFO: renamed from: g0 */
    public EnumC17643c f56430g0;

    /* JADX INFO: renamed from: h */
    public final Toolbar f56431h;

    /* JADX INFO: renamed from: h0 */
    public HashMap f56432h0;

    /* JADX INFO: renamed from: j */
    public final TextView f56433j;

    /* JADX INFO: renamed from: k */
    public final EditText f56434k;

    /* JADX INFO: renamed from: l */
    public final ImageButton f56435l;

    /* JADX INFO: renamed from: x */
    public final View f56436x;

    /* JADX INFO: renamed from: y */
    public final TouchObserverFrameLayout f56437y;

    /* JADX INFO: compiled from: MusicApp */
    public static class Behavior extends CoordinatorLayout.AbstractC8844c<SearchView> {
        public Behavior() {
        }

        @Override // androidx.coordinatorlayout.widget.CoordinatorLayout.AbstractC8844c
        /* JADX INFO: renamed from: i */
        public final boolean mo11616i(CoordinatorLayout coordinatorLayout, View view, View view2) {
            SearchView searchView = (SearchView) view;
            if (searchView.f56415V != null || !(view2 instanceof SearchBar)) {
                return false;
            }
            searchView.setupWithSearchBar((SearchBar) view2);
            return false;
        }

        public Behavior(Context context, AttributeSet attributeSet) {
            super(context, attributeSet);
        }
    }

    /* JADX INFO: renamed from: com.google.android.material.search.SearchView$a */
    /* JADX INFO: compiled from: MusicApp */
    public static class C17641a extends AbstractC1485a {
        public static final Parcelable.Creator<C17641a> CREATOR = new a();

        /* JADX INFO: renamed from: c */
        public String f56438c;

        /* JADX INFO: renamed from: d */
        public int f56439d;

        /* JADX INFO: renamed from: com.google.android.material.search.SearchView$a$a */
        /* JADX INFO: compiled from: MusicApp */
        public class a implements Parcelable.ClassLoaderCreator<C17641a> {
            @Override // android.os.Parcelable.ClassLoaderCreator
            public final C17641a createFromParcel(Parcel parcel, ClassLoader classLoader) {
                return new C17641a(parcel, classLoader);
            }

            @Override // android.os.Parcelable.Creator
            public final Object[] newArray(int i10) {
                return new C17641a[i10];
            }

            @Override // android.os.Parcelable.Creator
            public final Object createFromParcel(Parcel parcel) {
                return new C17641a(parcel, null);
            }
        }

        public C17641a(Parcel parcel, ClassLoader classLoader) {
            super(parcel, classLoader);
            this.f56438c = parcel.readString();
            this.f56439d = parcel.readInt();
        }

        @Override // p132G2.AbstractC1485a, android.os.Parcelable
        public final void writeToParcel(Parcel parcel, int i10) {
            super.writeToParcel(parcel, i10);
            parcel.writeString(this.f56438c);
            parcel.writeInt(this.f56439d);
        }
    }

    /* JADX INFO: renamed from: com.google.android.material.search.SearchView$b */
    /* JADX INFO: compiled from: MusicApp */
    public interface InterfaceC17642b {
        /* JADX INFO: renamed from: a */
        void m22463a();
    }

    /* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
    /* JADX WARN: Unknown enum class pattern. Please report as an issue! */
    /* JADX INFO: renamed from: com.google.android.material.search.SearchView$c */
    /* JADX INFO: compiled from: MusicApp */
    public static final class EnumC17643c {
        private static final /* synthetic */ EnumC17643c[] $VALUES;
        public static final EnumC17643c HIDDEN;
        public static final EnumC17643c HIDING;
        public static final EnumC17643c SHOWING;
        public static final EnumC17643c SHOWN;

        static {
            EnumC17643c enumC17643c = new EnumC17643c("HIDING", 0);
            HIDING = enumC17643c;
            EnumC17643c enumC17643c2 = new EnumC17643c("HIDDEN", 1);
            HIDDEN = enumC17643c2;
            EnumC17643c enumC17643c3 = new EnumC17643c("SHOWING", 2);
            SHOWING = enumC17643c3;
            EnumC17643c enumC17643c4 = new EnumC17643c("SHOWN", 3);
            SHOWN = enumC17643c4;
            $VALUES = new EnumC17643c[]{enumC17643c, enumC17643c2, enumC17643c3, enumC17643c4};
        }

        public EnumC17643c() {
            throw null;
        }

        public static EnumC17643c valueOf(String str) {
            return (EnumC17643c) Enum.valueOf(EnumC17643c.class, str);
        }

        public static EnumC17643c[] values() {
            return (EnumC17643c[]) $VALUES.clone();
        }
    }

    public SearchView(Context context) {
        this(context, null);
    }

    /* JADX INFO: renamed from: e */
    public static /* synthetic */ void m22453e(SearchView searchView, C24877V c24877v) {
        int iM30982d = c24877v.m30982d();
        searchView.setUpStatusBarSpacer(iM30982d);
        if (searchView.f56428f0) {
            return;
        }
        searchView.setStatusBarSpacerEnabledInternal(iM30982d > 0);
    }

    /* JADX WARN: Code duplicated, block: B:11:0x001a A[RETURN] */
    /* JADX WARN: Code duplicated, block: B:12:0x001b  */
    private Window getActivityWindow() {
        Activity activity;
        for (Context context = getContext(); context instanceof ContextWrapper; context = ((ContextWrapper) context).getBaseContext()) {
            if (context instanceof Activity) {
                activity = (Activity) context;
                if (activity == null) {
                    return null;
                }
                return activity.getWindow();
            }
        }
        activity = null;
        if (activity == null) {
            return null;
        }
        return activity.getWindow();
    }

    private float getOverlayElevation() {
        SearchBar searchBar = this.f56415V;
        return searchBar != null ? searchBar.getCompatElevation() : getResources().getDimension(R.dimen.m3_searchview_elevation);
    }

    private int getStatusBarHeight() {
        int identifier = getResources().getIdentifier("status_bar_height", "dimen", "android");
        if (identifier > 0) {
            return getResources().getDimensionPixelSize(identifier);
        }
        return 0;
    }

    private void setStatusBarSpacerEnabledInternal(boolean z10) {
        this.f56423d.setVisibility(z10 ? 0 : 8);
    }

    private void setUpBackgroundViewElevationOverlay(float f10) {
        View view;
        C21209a c21209a = this.f56413T;
        if (c21209a == null || (view = this.f56421c) == null) {
            return;
        }
        view.setBackgroundColor(c21209a.m28009a(f10, this.f56424d0));
    }

    private void setUpHeaderLayout(int i10) {
        if (i10 != -1) {
            LayoutInflater layoutInflaterFrom = LayoutInflater.from(getContext());
            FrameLayout frameLayout = this.f56425e;
            frameLayout.addView(layoutInflaterFrom.inflate(i10, (ViewGroup) frameLayout, false));
            frameLayout.setVisibility(0);
        }
    }

    private void setUpStatusBarSpacer(int i10) {
        View view = this.f56423d;
        if (view.getLayoutParams().height != i10) {
            view.getLayoutParams().height = i10;
            view.requestLayout();
        }
    }

    @Override // tf.InterfaceC23329b
    /* JADX INFO: renamed from: a */
    public final void mo22247a(C18191b c18191b) {
        if (m22456h() || this.f56415V == null || Build.VERSION.SDK_INT < 34) {
            return;
        }
        C17648e c17648e = this.f56410L;
        c17648e.getClass();
        float f10 = c18191b.f58502c;
        if (f10 <= 0.0f) {
            return;
        }
        SearchBar searchBar = c17648e.f56458o;
        float cornerSize = searchBar.getCornerSize();
        C23335h c23335h = c17648e.f56456m;
        C18191b c18191b2 = c23335h.f78000f;
        c23335h.f78000f = c18191b;
        if (c18191b2 != null) {
            if (searchBar.getVisibility() != 4) {
                searchBar.setVisibility(4);
            }
            boolean z10 = c18191b.f58503d == 0;
            float interpolation = c23335h.f77995a.getInterpolation(f10);
            V v9 = c23335h.f77996b;
            float width = v9.getWidth();
            float height = v9.getHeight();
            if (width > 0.0f && height > 0.0f) {
                float fM10265a = C7829b.m10265a(1.0f, 0.9f, interpolation);
                float f11 = c23335h.f78012g;
                float fM10265a2 = C7829b.m10265a(0.0f, Math.max(0.0f, ((width - (0.9f * width)) / 2.0f) - f11), interpolation) * (z10 ? 1 : -1);
                float fMin = Math.min(Math.max(0.0f, ((height - (fM10265a * height)) / 2.0f) - f11), c23335h.f78013h);
                float f12 = c18191b.f58501b - c23335h.f78014i;
                float fM10265a3 = C7829b.m10265a(0.0f, fMin, Math.abs(f12) / height) * Math.signum(f12);
                v9.setScaleX(fM10265a);
                v9.setScaleY(fM10265a);
                v9.setTranslationX(fM10265a2);
                v9.setTranslationY(fM10265a3);
                if (v9 instanceof ClippableRoundedCornerLayout) {
                    ClippableRoundedCornerLayout clippableRoundedCornerLayout = (ClippableRoundedCornerLayout) v9;
                    clippableRoundedCornerLayout.m22444a(clippableRoundedCornerLayout.getLeft(), clippableRoundedCornerLayout.getTop(), clippableRoundedCornerLayout.getRight(), clippableRoundedCornerLayout.getBottom(), C7829b.m10265a(c23335h.m29640b(), cornerSize, interpolation));
                }
            }
        }
        AnimatorSet animatorSet = c17648e.f56457n;
        if (animatorSet != null) {
            animatorSet.setCurrentPlayTime((long) (f10 * animatorSet.getDuration()));
            return;
        }
        SearchView searchView = c17648e.f56444a;
        if (searchView.m22455g()) {
            searchView.m22454f();
        }
        if (searchView.f56418a0) {
            AnimatorSet animatorSet2 = new AnimatorSet();
            c17648e.m22465b(animatorSet2);
            animatorSet2.setDuration(250L);
            animatorSet2.setInterpolator(C22977q.m29310a(false, C7829b.f26709b));
            c17648e.f56457n = animatorSet2;
            animatorSet2.start();
            c17648e.f56457n.pause();
        }
    }

    @Override // android.view.ViewGroup
    public final void addView(View view, int i10, ViewGroup.LayoutParams layoutParams) {
        if (this.f56409H) {
            this.f56437y.addView(view, i10, layoutParams);
        } else {
            super.addView(view, i10, layoutParams);
        }
    }

    @Override // tf.InterfaceC23329b
    /* JADX INFO: renamed from: b */
    public final void mo22248b() {
        if (m22456h() || this.f56415V == null || Build.VERSION.SDK_INT < 34) {
            return;
        }
        C17648e c17648e = this.f56410L;
        SearchBar searchBar = c17648e.f56458o;
        C23335h c23335h = c17648e.f56456m;
        C18191b c18191b = c23335h.f78000f;
        c23335h.f78000f = null;
        if (c18191b != null) {
            AnimatorSet animatorSetM29639a = c23335h.m29639a(searchBar);
            V v9 = c23335h.f77996b;
            if (v9 instanceof ClippableRoundedCornerLayout) {
                final ClippableRoundedCornerLayout clippableRoundedCornerLayout = (ClippableRoundedCornerLayout) v9;
                ValueAnimator valueAnimatorOfFloat = ValueAnimator.ofFloat(clippableRoundedCornerLayout.getCornerRadius(), c23335h.m29640b());
                valueAnimatorOfFloat.addUpdateListener(new ValueAnimator.AnimatorUpdateListener() { // from class: tf.g
                    @Override // android.animation.ValueAnimator.AnimatorUpdateListener
                    public final void onAnimationUpdate(ValueAnimator valueAnimator) {
                        float fFloatValue = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                        ClippableRoundedCornerLayout clippableRoundedCornerLayout2 = clippableRoundedCornerLayout;
                        clippableRoundedCornerLayout2.m22444a(clippableRoundedCornerLayout2.getLeft(), clippableRoundedCornerLayout2.getTop(), clippableRoundedCornerLayout2.getRight(), clippableRoundedCornerLayout2.getBottom(), fFloatValue);
                    }
                });
                animatorSetM29639a.playTogether(valueAnimatorOfFloat);
            }
            animatorSetM29639a.setDuration(c23335h.f77999e);
            animatorSetM29639a.start();
            c23335h.f78014i = 0.0f;
            c23335h.f78015j = null;
            c23335h.f78016k = null;
        }
        AnimatorSet animatorSet = c17648e.f56457n;
        if (animatorSet != null) {
            animatorSet.reverse();
        }
        c17648e.f56457n = null;
    }

    @Override // tf.InterfaceC23329b
    /* JADX INFO: renamed from: c */
    public final void mo22249c(C18191b c18191b) {
        if (m22456h() || this.f56415V == null) {
            return;
        }
        C17648e c17648e = this.f56410L;
        SearchBar searchBar = c17648e.f56458o;
        C23335h c23335h = c17648e.f56456m;
        c23335h.f78000f = c18191b;
        V v9 = c23335h.f77996b;
        c23335h.f78015j = new Rect(v9.getLeft(), v9.getTop(), v9.getRight(), v9.getBottom());
        if (searchBar != null) {
            c23335h.f78016k = C22957A.m29275a(v9, searchBar);
        }
        c23335h.f78014i = c18191b.f58501b;
    }

    @Override // tf.InterfaceC23329b
    /* JADX INFO: renamed from: d */
    public final void mo22250d() {
        if (m22456h()) {
            return;
        }
        C17648e c17648e = this.f56410L;
        C23335h c23335h = c17648e.f56456m;
        C18191b c18191b = c23335h.f78000f;
        c23335h.f78000f = null;
        if (Build.VERSION.SDK_INT < 34 || this.f56415V == null || c18191b == null) {
            if (this.f56430g0.equals(EnumC17643c.HIDDEN) || this.f56430g0.equals(EnumC17643c.HIDING)) {
                return;
            }
            c17648e.m22473j();
            return;
        }
        long totalDuration = c17648e.m22473j().getTotalDuration();
        SearchBar searchBar = c17648e.f56458o;
        C23335h c23335h2 = c17648e.f56456m;
        AnimatorSet animatorSetM29639a = c23335h2.m29639a(searchBar);
        animatorSetM29639a.setDuration(totalDuration);
        animatorSetM29639a.start();
        c23335h2.f78014i = 0.0f;
        c23335h2.f78015j = null;
        c23335h2.f78016k = null;
        if (c17648e.f56457n != null) {
            c17648e.m22466c(false).start();
            c17648e.f56457n.resume();
        }
        c17648e.f56457n = null;
    }

    /* JADX INFO: renamed from: f */
    public final void m22454f() {
        this.f56434k.post(new RunnableC0636h(this, 4));
    }

    /* JADX INFO: renamed from: g */
    public final boolean m22455g() {
        return this.f56416W == 48;
    }

    public C23335h getBackHelper() {
        return this.f56410L.f56456m;
    }

    @Override // androidx.coordinatorlayout.widget.CoordinatorLayout.InterfaceC8843b
    public CoordinatorLayout.AbstractC8844c<SearchView> getBehavior() {
        return new Behavior();
    }

    public EnumC17643c getCurrentTransitionState() {
        return this.f56430g0;
    }

    public int getDefaultNavigationIconResource() {
        return R.drawable.ic_arrow_back_black_24;
    }

    public EditText getEditText() {
        return this.f56434k;
    }

    public CharSequence getHint() {
        return this.f56434k.getHint();
    }

    public TextView getSearchPrefix() {
        return this.f56433j;
    }

    public CharSequence getSearchPrefixText() {
        return this.f56433j.getText();
    }

    @SuppressLint({"KotlinPropertyAccess"})
    public int getSoftInputMode() {
        return this.f56416W;
    }

    @SuppressLint({"KotlinPropertyAccess"})
    public Editable getText() {
        return this.f56434k.getText();
    }

    public Toolbar getToolbar() {
        return this.f56429g;
    }

    /* JADX INFO: renamed from: h */
    public final boolean m22456h() {
        return this.f56430g0.equals(EnumC17643c.HIDDEN) || this.f56430g0.equals(EnumC17643c.HIDING);
    }

    /* JADX INFO: renamed from: i */
    public final void m22457i() {
        if (this.f56422c0) {
            this.f56434k.postDelayed(new RunnableC4960D(this, 3), 100L);
        }
    }

    /* JADX INFO: renamed from: j */
    public final void m22458j(EnumC17643c enumC17643c, boolean z10) {
        if (this.f56430g0.equals(enumC17643c)) {
            return;
        }
        if (z10) {
            if (enumC17643c == EnumC17643c.SHOWN) {
                setModalForAccessibility(true);
            } else if (enumC17643c == EnumC17643c.HIDDEN) {
                setModalForAccessibility(false);
            }
        }
        this.f56430g0 = enumC17643c;
        Iterator it = new LinkedHashSet(this.f56414U).iterator();
        while (it.hasNext()) {
            ((InterfaceC17642b) it.next()).m22463a();
        }
        m22461m(enumC17643c);
    }

    /* JADX INFO: renamed from: k */
    public final void m22459k() {
        if (this.f56430g0.equals(EnumC17643c.SHOWN)) {
            return;
        }
        EnumC17643c enumC17643c = this.f56430g0;
        EnumC17643c enumC17643c2 = EnumC17643c.SHOWING;
        if (enumC17643c.equals(enumC17643c2)) {
            return;
        }
        C17648e c17648e = this.f56410L;
        SearchBar searchBar = c17648e.f56458o;
        SearchView searchView = c17648e.f56444a;
        ClippableRoundedCornerLayout clippableRoundedCornerLayout = c17648e.f56446c;
        if (searchBar == null) {
            if (searchView.m22455g()) {
                searchView.postDelayed(new RunnableC21476q(searchView, 1), 150L);
            }
            clippableRoundedCornerLayout.setVisibility(4);
            clippableRoundedCornerLayout.post(new RunnableC1672A(c17648e, 3));
            return;
        }
        if (searchView.m22455g()) {
            searchView.m22457i();
        }
        searchView.setTransitionState(enumC17643c2);
        Toolbar toolbar = c17648e.f56450g;
        Menu menu = toolbar.getMenu();
        if (menu != null) {
            menu.clear();
        }
        if (c17648e.f56458o.getMenuResId() == -1 || !searchView.f56420b0) {
            toolbar.setVisibility(8);
        } else {
            toolbar.mo11334m(c17648e.f56458o.getMenuResId());
            ActionMenuView actionMenuViewM29320a = C22985y.m29320a(toolbar);
            if (actionMenuViewM29320a != null) {
                for (int i10 = 0; i10 < actionMenuViewM29320a.getChildCount(); i10++) {
                    View childAt = actionMenuViewM29320a.getChildAt(i10);
                    childAt.setClickable(false);
                    childAt.setFocusable(false);
                    childAt.setFocusableInTouchMode(false);
                }
            }
            toolbar.setVisibility(0);
        }
        CharSequence text = c17648e.f56458o.getText();
        EditText editText = c17648e.f56452i;
        editText.setText(text);
        editText.setSelection(editText.getText().length());
        clippableRoundedCornerLayout.setVisibility(4);
        clippableRoundedCornerLayout.post(new RunnableC2730k1(c17648e, 2));
    }

    @SuppressLint({"InlinedApi"})
    /* JADX INFO: renamed from: l */
    public final void m22460l(ViewGroup viewGroup, boolean z10) {
        for (int i10 = 0; i10 < viewGroup.getChildCount(); i10++) {
            View childAt = viewGroup.getChildAt(i10);
            if (childAt != this) {
                if (childAt.findViewById(this.f56419b.getId()) != null) {
                    m22460l((ViewGroup) childAt, z10);
                } else if (z10) {
                    this.f56432h0.put(childAt, Integer.valueOf(childAt.getImportantForAccessibility()));
                    WeakHashMap<View, C24873Q> weakHashMap = C24861E.f84630a;
                    childAt.setImportantForAccessibility(4);
                } else {
                    HashMap map = this.f56432h0;
                    if (map != null && map.containsKey(childAt)) {
                        int iIntValue = ((Integer) this.f56432h0.get(childAt)).intValue();
                        WeakHashMap<View, C24873Q> weakHashMap2 = C24861E.f84630a;
                        childAt.setImportantForAccessibility(iIntValue);
                    }
                }
            }
        }
    }

    /* JADX INFO: renamed from: m */
    public final void m22461m(EnumC17643c enumC17643c) {
        C23331d.a aVar;
        if (this.f56415V == null || !this.f56412Q) {
            return;
        }
        boolean zEquals = enumC17643c.equals(EnumC17643c.SHOWN);
        C23331d c23331d = this.f56411M;
        if (zEquals) {
            c23331d.m29633a(false);
        } else {
            if (!enumC17643c.equals(EnumC17643c.HIDDEN) || (aVar = c23331d.f78002a) == null) {
                return;
            }
            aVar.m29636c(c23331d.f78004c);
        }
    }

    /* JADX INFO: renamed from: n */
    public final void m22462n() {
        ImageButton imageButtonM29321b = C22985y.m29321b(this.f56429g);
        if (imageButtonM29321b == null) {
            return;
        }
        int i10 = this.f56419b.getVisibility() == 0 ? 1 : 0;
        Drawable drawableM27804b = C21040a.m27804b(imageButtonM29321b.getDrawable());
        if (drawableM27804b instanceof C20419b) {
            ((C20419b) drawableM27804b).setProgress(i10);
        }
        if (drawableM27804b instanceof C22965e) {
            ((C22965e) drawableM27804b).m29306a(i10);
        }
    }

    @Override // android.view.ViewGroup, android.view.View
    public final void onAttachedToWindow() {
        super.onAttachedToWindow();
        C3874b0.m5967l(this);
    }

    @Override // android.view.View
    public final void onFinishInflate() {
        super.onFinishInflate();
        Window activityWindow = getActivityWindow();
        if (activityWindow != null) {
            this.f56416W = activityWindow.getAttributes().softInputMode;
        }
    }

    @Override // android.view.View
    public final void onRestoreInstanceState(Parcelable parcelable) {
        if (!(parcelable instanceof C17641a)) {
            super.onRestoreInstanceState(parcelable);
            return;
        }
        C17641a c17641a = (C17641a) parcelable;
        super.onRestoreInstanceState(c17641a.f4562a);
        setText(c17641a.f56438c);
        setVisible(c17641a.f56439d == 0);
    }

    @Override // android.view.View
    public final Parcelable onSaveInstanceState() {
        C17641a c17641a = new C17641a(super.onSaveInstanceState());
        Editable text = getText();
        c17641a.f56438c = text == null ? null : text.toString();
        c17641a.f56439d = this.f56419b.getVisibility();
        return c17641a;
    }

    public void setAnimatedNavigationIcon(boolean z10) {
        this.f56418a0 = z10;
    }

    public void setAutoShowKeyboard(boolean z10) {
        this.f56422c0 = z10;
    }

    @Override // android.view.View
    public void setElevation(float f10) {
        super.setElevation(f10);
        setUpBackgroundViewElevationOverlay(f10);
    }

    public void setHint(CharSequence charSequence) {
        this.f56434k.setHint(charSequence);
    }

    public void setMenuItemsAnimated(boolean z10) {
        this.f56420b0 = z10;
    }

    public void setModalForAccessibility(boolean z10) {
        ViewGroup viewGroup = (ViewGroup) getRootView();
        if (z10) {
            this.f56432h0 = new HashMap(viewGroup.getChildCount());
        }
        m22460l(viewGroup, z10);
        if (z10) {
            return;
        }
        this.f56432h0 = null;
    }

    public void setOnMenuItemClickListener(Toolbar.InterfaceC8654h interfaceC8654h) {
        this.f56429g.setOnMenuItemClickListener(interfaceC8654h);
    }

    public void setSearchPrefixText(CharSequence charSequence) {
        TextView textView = this.f56433j;
        textView.setText(charSequence);
        textView.setVisibility(TextUtils.isEmpty(charSequence) ? 8 : 0);
    }

    public void setStatusBarSpacerEnabled(boolean z10) {
        this.f56428f0 = true;
        setStatusBarSpacerEnabledInternal(z10);
    }

    @SuppressLint({"KotlinPropertyAccess"})
    public void setText(CharSequence charSequence) {
        this.f56434k.setText(charSequence);
    }

    public void setToolbarTouchscreenBlocksFocus(boolean z10) {
        this.f56429g.setTouchscreenBlocksFocus(z10);
    }

    public void setTransitionState(EnumC17643c enumC17643c) {
        m22458j(enumC17643c, true);
    }

    public void setUseWindowInsetsController(boolean z10) {
        this.f56426e0 = z10;
    }

    public void setVisible(boolean z10) {
        ClippableRoundedCornerLayout clippableRoundedCornerLayout = this.f56419b;
        boolean z11 = clippableRoundedCornerLayout.getVisibility() == 0;
        clippableRoundedCornerLayout.setVisibility(z10 ? 0 : 8);
        m22462n();
        m22458j(z10 ? EnumC17643c.SHOWN : EnumC17643c.HIDDEN, z11 != z10);
    }

    public void setupWithSearchBar(SearchBar searchBar) {
        this.f56415V = searchBar;
        this.f56410L.f56458o = searchBar;
        if (searchBar != null) {
            searchBar.setOnClickListener(new ViewOnClickListenerC7433c(this, 2));
            if (Build.VERSION.SDK_INT >= 34) {
                try {
                    searchBar.setHandwritingDelegatorCallback(new RunnableC14724g(this, 2));
                    this.f56434k.setIsHandwritingDelegate(true);
                } catch (LinkageError unused) {
                }
            }
        }
        MaterialToolbar materialToolbar = this.f56429g;
        if (materialToolbar != null && !(C21040a.m27804b(materialToolbar.getNavigationIcon()) instanceof C20419b)) {
            int defaultNavigationIconResource = getDefaultNavigationIconResource();
            if (this.f56415V == null) {
                materialToolbar.setNavigationIcon(defaultNavigationIconResource);
            } else {
                Drawable drawableMutate = C0433a.m810f(getContext(), defaultNavigationIconResource).mutate();
                if (materialToolbar.getNavigationIconTint() != null) {
                    drawableMutate.setTint(materialToolbar.getNavigationIconTint().intValue());
                }
                materialToolbar.setNavigationIcon(new C22965e(this.f56415V.getNavigationIcon(), drawableMutate));
                m22462n();
            }
        }
        setUpBackgroundViewElevationOverlay(getOverlayElevation());
        m22461m(getCurrentTransitionState());
    }

    public SearchView(Context context, AttributeSet attributeSet) {
        this(context, attributeSet, R.attr.materialSearchViewStyle);
    }

    public void setHint(int i10) {
        this.f56434k.setHint(i10);
    }

    public void setText(int i10) {
        this.f56434k.setText(i10);
    }

    public SearchView(Context context, AttributeSet attributeSet, int i10) {
        super(C2395a.m3770a(context, attributeSet, i10, R.style.Widget_Material3_SearchView), attributeSet, i10);
        this.f56411M = new C23331d(this, this);
        this.f56414U = new LinkedHashSet();
        this.f56416W = 16;
        this.f56430g0 = EnumC17643c.HIDDEN;
        Context context2 = getContext();
        TypedArray typedArrayM29318d = C22984x.m29318d(context2, attributeSet, C7477a.f25356Q, i10, R.style.Widget_Material3_SearchView, new int[0]);
        this.f56424d0 = typedArrayM29318d.getColor(11, 0);
        int resourceId = typedArrayM29318d.getResourceId(16, -1);
        int resourceId2 = typedArrayM29318d.getResourceId(0, -1);
        String string = typedArrayM29318d.getString(3);
        String string2 = typedArrayM29318d.getString(4);
        String string3 = typedArrayM29318d.getString(24);
        boolean z10 = typedArrayM29318d.getBoolean(27, false);
        this.f56418a0 = typedArrayM29318d.getBoolean(8, true);
        this.f56420b0 = typedArrayM29318d.getBoolean(7, true);
        boolean z11 = typedArrayM29318d.getBoolean(17, false);
        this.f56422c0 = typedArrayM29318d.getBoolean(9, true);
        this.f56412Q = typedArrayM29318d.getBoolean(10, true);
        typedArrayM29318d.recycle();
        LayoutInflater.from(context2).inflate(R.layout.mtrl_search_view, this);
        this.f56409H = true;
        this.f56417a = findViewById(R.id.open_search_view_scrim);
        ClippableRoundedCornerLayout clippableRoundedCornerLayout = (ClippableRoundedCornerLayout) findViewById(R.id.open_search_view_root);
        this.f56419b = clippableRoundedCornerLayout;
        this.f56421c = findViewById(R.id.open_search_view_background);
        View viewFindViewById = findViewById(R.id.open_search_view_status_bar_spacer);
        this.f56423d = viewFindViewById;
        this.f56425e = (FrameLayout) findViewById(R.id.open_search_view_header_container);
        this.f56427f = (FrameLayout) findViewById(R.id.open_search_view_toolbar_container);
        MaterialToolbar materialToolbar = (MaterialToolbar) findViewById(R.id.open_search_view_toolbar);
        this.f56429g = materialToolbar;
        this.f56431h = (Toolbar) findViewById(R.id.open_search_view_dummy_toolbar);
        this.f56433j = (TextView) findViewById(R.id.open_search_view_search_prefix);
        EditText editText = (EditText) findViewById(R.id.open_search_view_edit_text);
        this.f56434k = editText;
        ImageButton imageButton = (ImageButton) findViewById(R.id.open_search_view_clear_button);
        this.f56435l = imageButton;
        View viewFindViewById2 = findViewById(R.id.open_search_view_divider);
        this.f56436x = viewFindViewById2;
        TouchObserverFrameLayout touchObserverFrameLayout = (TouchObserverFrameLayout) findViewById(R.id.open_search_view_content_container);
        this.f56437y = touchObserverFrameLayout;
        this.f56410L = new C17648e(this);
        this.f56413T = new C21209a(context2);
        clippableRoundedCornerLayout.setOnTouchListener(new ViewOnTouchListenerC25908d());
        setUpBackgroundViewElevationOverlay(getOverlayElevation());
        setUpHeaderLayout(resourceId);
        setSearchPrefixText(string3);
        if (resourceId2 != -1) {
            editText.setTextAppearance(resourceId2);
        }
        editText.setText(string);
        editText.setHint(string2);
        if (z11) {
            materialToolbar.setNavigationIcon((Drawable) null);
        } else {
            materialToolbar.setNavigationOnClickListener(new ViewOnClickListenerC0825b(this, 6));
            if (z10) {
                C20419b c20419b = new C20419b(getContext());
                int iM2155g = C1236a.m2155g(this, R.attr.colorOnSurface);
                Paint paint = c20419b.f66255a;
                if (iM2155g != paint.getColor()) {
                    paint.setColor(iM2155g);
                    c20419b.invalidateSelf();
                }
                materialToolbar.setNavigationIcon(c20419b);
            }
        }
        imageButton.setOnClickListener(new ViewOnClickListenerC12873w(this, 2));
        editText.addTextChangedListener(new C25910f(this));
        touchObserverFrameLayout.setOnTouchListener(new View.OnTouchListener() { // from class: zf.e
            @Override // android.view.View.OnTouchListener
            public final boolean onTouch(View view, MotionEvent motionEvent) {
                int i11 = SearchView.f56408i0;
                SearchView searchView = this.f89461a;
                if (!searchView.m22455g()) {
                    return false;
                }
                searchView.m22454f();
                return false;
            }
        });
        C22957A.m29276b(materialToolbar, new C0085k(this));
        final ViewGroup.MarginLayoutParams marginLayoutParams = (ViewGroup.MarginLayoutParams) viewFindViewById2.getLayoutParams();
        final int i11 = marginLayoutParams.leftMargin;
        final int i12 = marginLayoutParams.rightMargin;
        InterfaceC24895q interfaceC24895q = new InterfaceC24895q() { // from class: zf.c
            @Override // p943x2.InterfaceC24895q
            /* JADX INFO: renamed from: f */
            public final C24877V mo223f(View view, C24877V c24877v) {
                int i13 = SearchView.f56408i0;
                int iM30980b = c24877v.m30980b() + i11;
                ViewGroup.MarginLayoutParams marginLayoutParams2 = marginLayoutParams;
                marginLayoutParams2.leftMargin = iM30980b;
                marginLayoutParams2.rightMargin = c24877v.m30981c() + i12;
                return c24877v;
            }
        };
        WeakHashMap<View, C24873Q> weakHashMap = C24861E.f84630a;
        C24861E.d.m30944m(viewFindViewById2, interfaceC24895q);
        setUpStatusBarSpacer(getStatusBarHeight());
        C24861E.d.m30944m(viewFindViewById, new C1509E(this, 7));
    }
}
