package com.google.android.material.search;

import A6.k;
import J4.RunnableC1421k1;
import N5.b0;
import R3.D;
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
import com.apple.android.music.library2.ViewOnClickListenerC3664w;
import com.apple.android.music.search.fragments.viewpager.RunnableC4068g;
import com.google.android.material.appbar.MaterialToolbar;
import com.google.android.material.internal.ClippableRoundedCornerLayout;
import com.google.android.material.internal.TouchObserverFrameLayout;
import com.google.android.material.search.SearchView;
import java.util.HashMap;
import java.util.Iterator;
import java.util.LinkedHashSet;
import java.util.WeakHashMap;
import p089e.C4946b;
import p312p1.RunnableC5678q;
import p365rf.A;
import p365rf.q;
import p365rf.x;
import p365rf.y;
import p404tf.h;
import p468x2.E;
import p468x2.InterfaceC6773q;
import p468x2.Q;
import p468x2.V;
import p520zf.f;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public class SearchView extends FrameLayout implements CoordinatorLayout.b, p404tf.b {

    /* JADX INFO: renamed from: i0, reason: collision with root package name */
    public static final /* synthetic */ int f54946i0 = 0;

    /* JADX INFO: renamed from: H, reason: collision with root package name */
    public final boolean f54947H;

    /* JADX INFO: renamed from: L, reason: collision with root package name */
    public final e f54948L;

    /* JADX INFO: renamed from: M, reason: collision with root package name */
    public final p404tf.d f54949M;

    /* JADX INFO: renamed from: Q, reason: collision with root package name */
    public final boolean f54950Q;

    /* JADX INFO: renamed from: T, reason: collision with root package name */
    public final p305of.a f54951T;

    /* JADX INFO: renamed from: U, reason: collision with root package name */
    public final LinkedHashSet f54952U;

    /* JADX INFO: renamed from: V, reason: collision with root package name */
    public SearchBar f54953V;

    /* JADX INFO: renamed from: W, reason: collision with root package name */
    public int f54954W;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final View f54955a;

    /* JADX INFO: renamed from: a0, reason: collision with root package name */
    public boolean f54956a0;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final ClippableRoundedCornerLayout f54957b;

    /* JADX INFO: renamed from: b0, reason: collision with root package name */
    public boolean f54958b0;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final View f54959c;

    /* JADX INFO: renamed from: c0, reason: collision with root package name */
    public boolean f54960c0;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final View f54961d;

    /* JADX INFO: renamed from: d0, reason: collision with root package name */
    public final int f54962d0;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final FrameLayout f54963e;

    /* JADX INFO: renamed from: e0, reason: collision with root package name */
    public boolean f54964e0;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final FrameLayout f54965f;

    /* JADX INFO: renamed from: f0, reason: collision with root package name */
    public boolean f54966f0;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final MaterialToolbar f54967g;

    /* JADX INFO: renamed from: g0, reason: collision with root package name */
    public c f54968g0;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final Toolbar f54969h;

    /* JADX INFO: renamed from: h0, reason: collision with root package name */
    public HashMap f54970h0;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public final TextView f54971j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public final EditText f54972k;
    public final ImageButton l;

    /* JADX INFO: renamed from: x, reason: collision with root package name */
    public final View f54973x;

    /* JADX INFO: renamed from: y, reason: collision with root package name */
    public final TouchObserverFrameLayout f54974y;

    /* JADX INFO: compiled from: MusicApp */
    public static class Behavior extends CoordinatorLayout.c<SearchView> {
        public Behavior() {
        }

        @Override // androidx.coordinatorlayout.widget.CoordinatorLayout.c
        public final boolean i(CoordinatorLayout coordinatorLayout, View view, View view2) {
            SearchView searchView = (SearchView) view;
            if (searchView.f54953V != null || !(view2 instanceof SearchBar)) {
                return false;
            }
            searchView.setupWithSearchBar((SearchBar) view2);
            return false;
        }

        public Behavior(Context context, AttributeSet attributeSet) {
            super(context, attributeSet);
        }
    }

    /* JADX INFO: compiled from: MusicApp */
    public static class a extends G2.a {
        public static final Parcelable.Creator<a> CREATOR = new C0638a();

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public String f54975c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        public int f54976d;

        /* JADX INFO: renamed from: com.google.android.material.search.SearchView$a$a, reason: collision with other inner class name */
        /* JADX INFO: compiled from: MusicApp */
        public class C0638a implements Parcelable.ClassLoaderCreator<a> {
            @Override // android.os.Parcelable.ClassLoaderCreator
            public final a createFromParcel(Parcel parcel, ClassLoader classLoader) {
                return new a(parcel, classLoader);
            }

            @Override // android.os.Parcelable.Creator
            public final Object[] newArray(int i10) {
                return new a[i10];
            }

            @Override // android.os.Parcelable.Creator
            public final Object createFromParcel(Parcel parcel) {
                return new a(parcel, null);
            }
        }

        public a(Parcel parcel, ClassLoader classLoader) {
            super(parcel, classLoader);
            this.f54975c = parcel.readString();
            this.f54976d = parcel.readInt();
        }

        @Override // G2.a, android.os.Parcelable
        public final void writeToParcel(Parcel parcel, int i10) {
            super.writeToParcel(parcel, i10);
            parcel.writeString(this.f54975c);
            parcel.writeInt(this.f54976d);
        }
    }

    /* JADX INFO: compiled from: MusicApp */
    public interface b {
        void a();
    }

    /* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
    /* JADX WARN: Unknown enum class pattern. Please report as an issue! */
    /* JADX INFO: compiled from: MusicApp */
    public static final class c {
        private static final /* synthetic */ c[] $VALUES;
        public static final c HIDDEN;
        public static final c HIDING;
        public static final c SHOWING;
        public static final c SHOWN;

        static {
            c cVar = new c("HIDING", 0);
            HIDING = cVar;
            c cVar2 = new c("HIDDEN", 1);
            HIDDEN = cVar2;
            c cVar3 = new c("SHOWING", 2);
            SHOWING = cVar3;
            c cVar4 = new c("SHOWN", 3);
            SHOWN = cVar4;
            $VALUES = new c[]{cVar, cVar2, cVar3, cVar4};
        }

        public c() {
            throw null;
        }

        public static c valueOf(String str) {
            return (c) Enum.valueOf(c.class, str);
        }

        public static c[] values() {
            return (c[]) $VALUES.clone();
        }
    }

    public SearchView(Context context) {
        this(context, null);
    }

    public static /* synthetic */ void e(SearchView searchView, V v9) {
        int iD = v9.d();
        searchView.setUpStatusBarSpacer(iD);
        if (searchView.f54966f0) {
            return;
        }
        searchView.setStatusBarSpacerEnabledInternal(iD > 0);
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
        SearchBar searchBar = this.f54953V;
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
        this.f54961d.setVisibility(z10 ? 0 : 8);
    }

    private void setUpBackgroundViewElevationOverlay(float f10) {
        View view;
        p305of.a aVar = this.f54951T;
        if (aVar == null || (view = this.f54959c) == null) {
            return;
        }
        view.setBackgroundColor(aVar.a(f10, this.f54962d0));
    }

    private void setUpHeaderLayout(int i10) {
        if (i10 != -1) {
            LayoutInflater layoutInflaterFrom = LayoutInflater.from(getContext());
            FrameLayout frameLayout = this.f54963e;
            frameLayout.addView(layoutInflaterFrom.inflate(i10, (ViewGroup) frameLayout, false));
            frameLayout.setVisibility(0);
        }
    }

    private void setUpStatusBarSpacer(int i10) {
        View view = this.f54961d;
        if (view.getLayoutParams().height != i10) {
            view.getLayoutParams().height = i10;
            view.requestLayout();
        }
    }

    @Override // p404tf.b
    public final void a(C4946b c4946b) {
        if (h() || this.f54953V == null || Build.VERSION.SDK_INT < 34) {
            return;
        }
        e eVar = this.f54948L;
        eVar.getClass();
        float f10 = c4946b.f56990c;
        if (f10 <= 0.0f) {
            return;
        }
        SearchBar searchBar = eVar.f54994o;
        float cornerSize = searchBar.getCornerSize();
        h hVar = eVar.f54992m;
        C4946b c4946b2 = hVar.f76255f;
        hVar.f76255f = c4946b;
        if (c4946b2 != null) {
            if (searchBar.getVisibility() != 4) {
                searchBar.setVisibility(4);
            }
            boolean z10 = c4946b.f56991d == 0;
            float interpolation = hVar.f76250a.getInterpolation(f10);
            V v9 = hVar.f76251b;
            float width = v9.getWidth();
            float height = v9.getHeight();
            if (width > 0.0f && height > 0.0f) {
                float fA = Xe.b.a(1.0f, 0.9f, interpolation);
                float f11 = hVar.f76267g;
                float fA2 = Xe.b.a(0.0f, Math.max(0.0f, ((width - (0.9f * width)) / 2.0f) - f11), interpolation) * (z10 ? 1 : -1);
                float fMin = Math.min(Math.max(0.0f, ((height - (fA * height)) / 2.0f) - f11), hVar.f76268h);
                float f12 = c4946b.f56989b - hVar.f76269i;
                float fA3 = Xe.b.a(0.0f, fMin, Math.abs(f12) / height) * Math.signum(f12);
                v9.setScaleX(fA);
                v9.setScaleY(fA);
                v9.setTranslationX(fA2);
                v9.setTranslationY(fA3);
                if (v9 instanceof ClippableRoundedCornerLayout) {
                    ClippableRoundedCornerLayout clippableRoundedCornerLayout = (ClippableRoundedCornerLayout) v9;
                    clippableRoundedCornerLayout.a(clippableRoundedCornerLayout.getLeft(), clippableRoundedCornerLayout.getTop(), clippableRoundedCornerLayout.getRight(), clippableRoundedCornerLayout.getBottom(), Xe.b.a(hVar.b(), cornerSize, interpolation));
                }
            }
        }
        AnimatorSet animatorSet = eVar.f54993n;
        if (animatorSet != null) {
            animatorSet.setCurrentPlayTime((long) (f10 * animatorSet.getDuration()));
            return;
        }
        SearchView searchView = eVar.f54981a;
        if (searchView.g()) {
            searchView.f();
        }
        if (searchView.f54956a0) {
            AnimatorSet animatorSet2 = new AnimatorSet();
            eVar.b(animatorSet2);
            animatorSet2.setDuration(250L);
            animatorSet2.setInterpolator(q.a(false, Xe.b.f26356b));
            eVar.f54993n = animatorSet2;
            animatorSet2.start();
            eVar.f54993n.pause();
        }
    }

    @Override // android.view.ViewGroup
    public final void addView(View view, int i10, ViewGroup.LayoutParams layoutParams) {
        if (this.f54947H) {
            this.f54974y.addView(view, i10, layoutParams);
        } else {
            super.addView(view, i10, layoutParams);
        }
    }

    @Override // p404tf.b
    public final void b() {
        if (h() || this.f54953V == null || Build.VERSION.SDK_INT < 34) {
            return;
        }
        e eVar = this.f54948L;
        SearchBar searchBar = eVar.f54994o;
        h hVar = eVar.f54992m;
        C4946b c4946b = hVar.f76255f;
        hVar.f76255f = null;
        if (c4946b != null) {
            AnimatorSet animatorSetA = hVar.a(searchBar);
            V v9 = hVar.f76251b;
            if (v9 instanceof ClippableRoundedCornerLayout) {
                final ClippableRoundedCornerLayout clippableRoundedCornerLayout = (ClippableRoundedCornerLayout) v9;
                ValueAnimator valueAnimatorOfFloat = ValueAnimator.ofFloat(clippableRoundedCornerLayout.getCornerRadius(), hVar.b());
                valueAnimatorOfFloat.addUpdateListener(new ValueAnimator.AnimatorUpdateListener() { // from class: tf.g
                    @Override // android.animation.ValueAnimator.AnimatorUpdateListener
                    public final void onAnimationUpdate(ValueAnimator valueAnimator) {
                        float fFloatValue = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                        ClippableRoundedCornerLayout clippableRoundedCornerLayout2 = clippableRoundedCornerLayout;
                        clippableRoundedCornerLayout2.a(clippableRoundedCornerLayout2.getLeft(), clippableRoundedCornerLayout2.getTop(), clippableRoundedCornerLayout2.getRight(), clippableRoundedCornerLayout2.getBottom(), fFloatValue);
                    }
                });
                animatorSetA.playTogether(valueAnimatorOfFloat);
            }
            animatorSetA.setDuration(hVar.f76254e);
            animatorSetA.start();
            hVar.f76269i = 0.0f;
            hVar.f76270j = null;
            hVar.f76271k = null;
        }
        AnimatorSet animatorSet = eVar.f54993n;
        if (animatorSet != null) {
            animatorSet.reverse();
        }
        eVar.f54993n = null;
    }

    @Override // p404tf.b
    public final void c(C4946b c4946b) {
        if (h() || this.f54953V == null) {
            return;
        }
        e eVar = this.f54948L;
        SearchBar searchBar = eVar.f54994o;
        h hVar = eVar.f54992m;
        hVar.f76255f = c4946b;
        V v9 = hVar.f76251b;
        hVar.f76270j = new Rect(v9.getLeft(), v9.getTop(), v9.getRight(), v9.getBottom());
        if (searchBar != null) {
            hVar.f76271k = A.a(v9, searchBar);
        }
        hVar.f76269i = c4946b.f56989b;
    }

    @Override // p404tf.b
    public final void d() {
        if (h()) {
            return;
        }
        e eVar = this.f54948L;
        h hVar = eVar.f54992m;
        C4946b c4946b = hVar.f76255f;
        hVar.f76255f = null;
        if (Build.VERSION.SDK_INT < 34 || this.f54953V == null || c4946b == null) {
            if (this.f54968g0.equals(c.HIDDEN) || this.f54968g0.equals(c.HIDING)) {
                return;
            }
            eVar.j();
            return;
        }
        long totalDuration = eVar.j().getTotalDuration();
        SearchBar searchBar = eVar.f54994o;
        h hVar2 = eVar.f54992m;
        AnimatorSet animatorSetA = hVar2.a(searchBar);
        animatorSetA.setDuration(totalDuration);
        animatorSetA.start();
        hVar2.f76269i = 0.0f;
        hVar2.f76270j = null;
        hVar2.f76271k = null;
        if (eVar.f54993n != null) {
            eVar.c(false).start();
            eVar.f54993n.resume();
        }
        eVar.f54993n = null;
    }

    public final void f() {
        this.f54972k.post(new Cf.h(this, 4));
    }

    public final boolean g() {
        return this.f54954W == 48;
    }

    public h getBackHelper() {
        return this.f54948L.f54992m;
    }

    @Override // androidx.coordinatorlayout.widget.CoordinatorLayout.b
    public CoordinatorLayout.c<SearchView> getBehavior() {
        return new Behavior();
    }

    public c getCurrentTransitionState() {
        return this.f54968g0;
    }

    public int getDefaultNavigationIconResource() {
        return R.drawable.ic_arrow_back_black_24;
    }

    public EditText getEditText() {
        return this.f54972k;
    }

    public CharSequence getHint() {
        return this.f54972k.getHint();
    }

    public TextView getSearchPrefix() {
        return this.f54971j;
    }

    public CharSequence getSearchPrefixText() {
        return this.f54971j.getText();
    }

    @SuppressLint({"KotlinPropertyAccess"})
    public int getSoftInputMode() {
        return this.f54954W;
    }

    @SuppressLint({"KotlinPropertyAccess"})
    public Editable getText() {
        return this.f54972k.getText();
    }

    public Toolbar getToolbar() {
        return this.f54967g;
    }

    public final boolean h() {
        return this.f54968g0.equals(c.HIDDEN) || this.f54968g0.equals(c.HIDING);
    }

    public final void i() {
        if (this.f54960c0) {
            this.f54972k.postDelayed(new D(this, 3), 100L);
        }
    }

    public final void j(c cVar, boolean z10) {
        if (this.f54968g0.equals(cVar)) {
            return;
        }
        if (z10) {
            if (cVar == c.SHOWN) {
                setModalForAccessibility(true);
            } else if (cVar == c.HIDDEN) {
                setModalForAccessibility(false);
            }
        }
        this.f54968g0 = cVar;
        Iterator it = new LinkedHashSet(this.f54952U).iterator();
        while (it.hasNext()) {
            ((b) it.next()).a();
        }
        m(cVar);
    }

    public final void k() {
        if (this.f54968g0.equals(c.SHOWN)) {
            return;
        }
        c cVar = this.f54968g0;
        c cVar2 = c.SHOWING;
        if (cVar.equals(cVar2)) {
            return;
        }
        e eVar = this.f54948L;
        SearchBar searchBar = eVar.f54994o;
        SearchView searchView = eVar.f54981a;
        ClippableRoundedCornerLayout clippableRoundedCornerLayout = eVar.f54983c;
        if (searchBar == null) {
            if (searchView.g()) {
                searchView.postDelayed(new RunnableC5678q(searchView, 1), 150L);
            }
            clippableRoundedCornerLayout.setVisibility(4);
            clippableRoundedCornerLayout.post(new Gf.A(eVar, 3));
            return;
        }
        if (searchView.g()) {
            searchView.i();
        }
        searchView.setTransitionState(cVar2);
        Toolbar toolbar = eVar.f54987g;
        Menu menu = toolbar.getMenu();
        if (menu != null) {
            menu.clear();
        }
        if (eVar.f54994o.getMenuResId() == -1 || !searchView.f54958b0) {
            toolbar.setVisibility(8);
        } else {
            toolbar.m(eVar.f54994o.getMenuResId());
            ActionMenuView actionMenuViewA = y.a(toolbar);
            if (actionMenuViewA != null) {
                for (int i10 = 0; i10 < actionMenuViewA.getChildCount(); i10++) {
                    View childAt = actionMenuViewA.getChildAt(i10);
                    childAt.setClickable(false);
                    childAt.setFocusable(false);
                    childAt.setFocusableInTouchMode(false);
                }
            }
            toolbar.setVisibility(0);
        }
        CharSequence text = eVar.f54994o.getText();
        EditText editText = eVar.f54989i;
        editText.setText(text);
        editText.setSelection(editText.getText().length());
        clippableRoundedCornerLayout.setVisibility(4);
        clippableRoundedCornerLayout.post(new RunnableC1421k1(eVar, 2));
    }

    @SuppressLint({"InlinedApi"})
    public final void l(ViewGroup viewGroup, boolean z10) {
        for (int i10 = 0; i10 < viewGroup.getChildCount(); i10++) {
            View childAt = viewGroup.getChildAt(i10);
            if (childAt != this) {
                if (childAt.findViewById(this.f54957b.getId()) != null) {
                    l((ViewGroup) childAt, z10);
                } else if (z10) {
                    this.f54970h0.put(childAt, Integer.valueOf(childAt.getImportantForAccessibility()));
                    WeakHashMap<View, Q> weakHashMap = E.f82782a;
                    childAt.setImportantForAccessibility(4);
                } else {
                    HashMap map = this.f54970h0;
                    if (map != null && map.containsKey(childAt)) {
                        int iIntValue = ((Integer) this.f54970h0.get(childAt)).intValue();
                        WeakHashMap<View, Q> weakHashMap2 = E.f82782a;
                        childAt.setImportantForAccessibility(iIntValue);
                    }
                }
            }
        }
    }

    public final void m(c cVar) {
        tf.d.a aVar;
        if (this.f54953V == null || !this.f54950Q) {
            return;
        }
        boolean zEquals = cVar.equals(c.SHOWN);
        p404tf.d dVar = this.f54949M;
        if (zEquals) {
            dVar.a(false);
        } else {
            if (!cVar.equals(c.HIDDEN) || (aVar = dVar.f76257a) == null) {
                return;
            }
            aVar.c(dVar.f76259c);
        }
    }

    public final void n() {
        ImageButton imageButtonB = y.b(this.f54967g);
        if (imageButtonB == null) {
            return;
        }
        int i10 = this.f54957b.getVisibility() == 0 ? 1 : 0;
        Drawable drawableB = p292o2.a.b(imageButtonB.getDrawable());
        if (drawableB instanceof p250m.b) {
            ((p250m.b) drawableB).setProgress(i10);
        }
        if (drawableB instanceof p365rf.e) {
            ((p365rf.e) drawableB).a(i10);
        }
    }

    @Override // android.view.ViewGroup, android.view.View
    public final void onAttachedToWindow() {
        super.onAttachedToWindow();
        b0.l(this);
    }

    @Override // android.view.View
    public final void onFinishInflate() {
        super.onFinishInflate();
        Window activityWindow = getActivityWindow();
        if (activityWindow != null) {
            this.f54954W = activityWindow.getAttributes().softInputMode;
        }
    }

    @Override // android.view.View
    public final void onRestoreInstanceState(Parcelable parcelable) {
        if (!(parcelable instanceof a)) {
            super.onRestoreInstanceState(parcelable);
            return;
        }
        a aVar = (a) parcelable;
        super.onRestoreInstanceState(aVar.f4542a);
        setText(aVar.f54975c);
        setVisible(aVar.f54976d == 0);
    }

    @Override // android.view.View
    public final Parcelable onSaveInstanceState() {
        a aVar = new a(super.onSaveInstanceState());
        Editable text = getText();
        aVar.f54975c = text == null ? null : text.toString();
        aVar.f54976d = this.f54957b.getVisibility();
        return aVar;
    }

    public void setAnimatedNavigationIcon(boolean z10) {
        this.f54956a0 = z10;
    }

    public void setAutoShowKeyboard(boolean z10) {
        this.f54960c0 = z10;
    }

    @Override // android.view.View
    public void setElevation(float f10) {
        super.setElevation(f10);
        setUpBackgroundViewElevationOverlay(f10);
    }

    public void setHint(CharSequence charSequence) {
        this.f54972k.setHint(charSequence);
    }

    public void setMenuItemsAnimated(boolean z10) {
        this.f54958b0 = z10;
    }

    public void setModalForAccessibility(boolean z10) {
        ViewGroup viewGroup = (ViewGroup) getRootView();
        if (z10) {
            this.f54970h0 = new HashMap(viewGroup.getChildCount());
        }
        l(viewGroup, z10);
        if (z10) {
            return;
        }
        this.f54970h0 = null;
    }

    public void setOnMenuItemClickListener(Toolbar.h hVar) {
        this.f54967g.setOnMenuItemClickListener(hVar);
    }

    public void setSearchPrefixText(CharSequence charSequence) {
        TextView textView = this.f54971j;
        textView.setText(charSequence);
        textView.setVisibility(TextUtils.isEmpty(charSequence) ? 8 : 0);
    }

    public void setStatusBarSpacerEnabled(boolean z10) {
        this.f54966f0 = true;
        setStatusBarSpacerEnabledInternal(z10);
    }

    @SuppressLint({"KotlinPropertyAccess"})
    public void setText(CharSequence charSequence) {
        this.f54972k.setText(charSequence);
    }

    public void setToolbarTouchscreenBlocksFocus(boolean z10) {
        this.f54967g.setTouchscreenBlocksFocus(z10);
    }

    public void setTransitionState(c cVar) {
        j(cVar, true);
    }

    public void setUseWindowInsetsController(boolean z10) {
        this.f54964e0 = z10;
    }

    public void setVisible(boolean z10) {
        ClippableRoundedCornerLayout clippableRoundedCornerLayout = this.f54957b;
        boolean z11 = clippableRoundedCornerLayout.getVisibility() == 0;
        clippableRoundedCornerLayout.setVisibility(z10 ? 0 : 8);
        n();
        j(z10 ? c.SHOWN : c.HIDDEN, z11 != z10);
    }

    public void setupWithSearchBar(SearchBar searchBar) {
        this.f54953V = searchBar;
        this.f54948L.f54994o = searchBar;
        if (searchBar != null) {
            searchBar.setOnClickListener(new Wa.c(this, 2));
            if (Build.VERSION.SDK_INT >= 34) {
                try {
                    searchBar.setHandwritingDelegatorCallback(new RunnableC4068g(this, 2));
                    this.f54972k.setIsHandwritingDelegate(true);
                } catch (LinkageError unused) {
                }
            }
        }
        MaterialToolbar materialToolbar = this.f54967g;
        if (materialToolbar != null && !(p292o2.a.b(materialToolbar.getNavigationIcon()) instanceof p250m.b)) {
            int defaultNavigationIconResource = getDefaultNavigationIconResource();
            if (this.f54953V == null) {
                materialToolbar.setNavigationIcon(defaultNavigationIconResource);
            } else {
                Drawable drawableMutate = Bj.a.f(getContext(), defaultNavigationIconResource).mutate();
                if (materialToolbar.getNavigationIconTint() != null) {
                    drawableMutate.setTint(materialToolbar.getNavigationIconTint().intValue());
                }
                materialToolbar.setNavigationIcon(new p365rf.e(this.f54953V.getNavigationIcon(), drawableMutate));
                n();
            }
        }
        setUpBackgroundViewElevationOverlay(getOverlayElevation());
        m(getCurrentTransitionState());
    }

    public SearchView(Context context, AttributeSet attributeSet) {
        this(context, attributeSet, R.attr.materialSearchViewStyle);
    }

    public void setHint(int i10) {
        this.f54972k.setHint(i10);
    }

    public void setText(int i10) {
        this.f54972k.setText(i10);
    }

    public SearchView(Context context, AttributeSet attributeSet, int i10) {
        super(If.a.a(context, attributeSet, i10, R.style.Widget_Material3_SearchView), attributeSet, i10);
        this.f54949M = new p404tf.d(this, this);
        this.f54952U = new LinkedHashSet();
        this.f54954W = 16;
        this.f54968g0 = c.HIDDEN;
        Context context2 = getContext();
        TypedArray typedArrayD = x.d(context2, attributeSet, We.a.f25021Q, i10, R.style.Widget_Material3_SearchView, new int[0]);
        this.f54962d0 = typedArrayD.getColor(11, 0);
        int resourceId = typedArrayD.getResourceId(16, -1);
        int resourceId2 = typedArrayD.getResourceId(0, -1);
        String string = typedArrayD.getString(3);
        String string2 = typedArrayD.getString(4);
        String string3 = typedArrayD.getString(24);
        boolean z10 = typedArrayD.getBoolean(27, false);
        this.f54956a0 = typedArrayD.getBoolean(8, true);
        this.f54958b0 = typedArrayD.getBoolean(7, true);
        boolean z11 = typedArrayD.getBoolean(17, false);
        this.f54960c0 = typedArrayD.getBoolean(9, true);
        this.f54950Q = typedArrayD.getBoolean(10, true);
        typedArrayD.recycle();
        LayoutInflater.from(context2).inflate(R.layout.mtrl_search_view, this);
        this.f54947H = true;
        this.f54955a = findViewById(R.id.open_search_view_scrim);
        ClippableRoundedCornerLayout clippableRoundedCornerLayout = (ClippableRoundedCornerLayout) findViewById(R.id.open_search_view_root);
        this.f54957b = clippableRoundedCornerLayout;
        this.f54959c = findViewById(R.id.open_search_view_background);
        View viewFindViewById = findViewById(R.id.open_search_view_status_bar_spacer);
        this.f54961d = viewFindViewById;
        this.f54963e = (FrameLayout) findViewById(R.id.open_search_view_header_container);
        this.f54965f = (FrameLayout) findViewById(R.id.open_search_view_toolbar_container);
        MaterialToolbar materialToolbar = (MaterialToolbar) findViewById(R.id.open_search_view_toolbar);
        this.f54967g = materialToolbar;
        this.f54969h = (Toolbar) findViewById(R.id.open_search_view_dummy_toolbar);
        this.f54971j = (TextView) findViewById(R.id.open_search_view_search_prefix);
        EditText editText = (EditText) findViewById(R.id.open_search_view_edit_text);
        this.f54972k = editText;
        ImageButton imageButton = (ImageButton) findViewById(R.id.open_search_view_clear_button);
        this.l = imageButton;
        View viewFindViewById2 = findViewById(R.id.open_search_view_divider);
        this.f54973x = viewFindViewById2;
        TouchObserverFrameLayout touchObserverFrameLayout = (TouchObserverFrameLayout) findViewById(R.id.open_search_view_content_container);
        this.f54974y = touchObserverFrameLayout;
        this.f54948L = new e(this);
        this.f54951T = new p305of.a(context2);
        clippableRoundedCornerLayout.setOnTouchListener(new p520zf.d());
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
            materialToolbar.setNavigationOnClickListener(new D9.b(this, 6));
            if (z10) {
                p250m.b bVar = new p250m.b(getContext());
                int iG = F2.a.g(this, R.attr.colorOnSurface);
                Paint paint = bVar.f64607a;
                if (iG != paint.getColor()) {
                    paint.setColor(iG);
                    bVar.invalidateSelf();
                }
                materialToolbar.setNavigationIcon(bVar);
            }
        }
        imageButton.setOnClickListener(new ViewOnClickListenerC3664w(this, 2));
        editText.addTextChangedListener(new f(this));
        touchObserverFrameLayout.setOnTouchListener(new View.OnTouchListener() { // from class: zf.e
            @Override // android.view.View.OnTouchListener
            public final boolean onTouch(View view, MotionEvent motionEvent) {
                int i11 = SearchView.f54946i0;
                SearchView searchView = this.f87510a;
                if (!searchView.g()) {
                    return false;
                }
                searchView.f();
                return false;
            }
        });
        A.b(materialToolbar, new k(this));
        final ViewGroup.MarginLayoutParams marginLayoutParams = (ViewGroup.MarginLayoutParams) viewFindViewById2.getLayoutParams();
        final int i11 = marginLayoutParams.leftMargin;
        final int i12 = marginLayoutParams.rightMargin;
        InterfaceC6773q interfaceC6773q = new InterfaceC6773q() { // from class: zf.c
            @Override // p468x2.InterfaceC6773q
            public final V f(View view, V v9) {
                int i13 = SearchView.f54946i0;
                int iB = v9.b() + i11;
                ViewGroup.MarginLayoutParams marginLayoutParams2 = marginLayoutParams;
                marginLayoutParams2.leftMargin = iB;
                marginLayoutParams2.rightMargin = v9.c() + i12;
                return v9;
            }
        };
        WeakHashMap<View, Q> weakHashMap = E.f82782a;
        E.d.m(viewFindViewById2, interfaceC6773q);
        setUpStatusBarSpacer(getStatusBarHeight());
        E.d.m(viewFindViewById, new G4.E(this, 7));
    }
}
