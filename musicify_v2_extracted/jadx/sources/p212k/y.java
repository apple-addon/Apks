package p212k;

import P0.o;
import android.R;
import android.animation.ValueAnimator;
import android.app.Activity;
import android.app.Dialog;
import android.content.Context;
import android.content.res.TypedArray;
import android.util.TypedValue;
import android.view.ContextThemeWrapper;
import android.view.KeyCharacterMap;
import android.view.KeyEvent;
import android.view.MenuInflater;
import android.view.MenuItem;
import android.view.View;
import android.view.animation.AccelerateInterpolator;
import android.view.animation.DecelerateInterpolator;
import androidx.appcompat.view.menu.f;
import androidx.appcompat.widget.ActionBarContainer;
import androidx.appcompat.widget.ActionBarContextView;
import androidx.appcompat.widget.ActionBarOverlayLayout;
import androidx.appcompat.widget.Toolbar;
import java.lang.ref.WeakReference;
import java.util.ArrayList;
import java.util.WeakHashMap;
import p212k.y;
import p289o.g;
import p289o.h;
import p330q.E;
import p468x2.Q;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final class y extends p212k.a implements ActionBarOverlayLayout.d {

    /* JADX INFO: renamed from: y, reason: collision with root package name */
    public static final AccelerateInterpolator f61697y = new AccelerateInterpolator();

    /* JADX INFO: renamed from: z, reason: collision with root package name */
    public static final DecelerateInterpolator f61698z = new DecelerateInterpolator();

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public Context f61699a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public Context f61700b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public ActionBarOverlayLayout f61701c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public ActionBarContainer f61702d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public E f61703e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public ActionBarContextView f61704f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final View f61705g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public boolean f61706h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public d f61707i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public d f61708j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public h.d f61709k;
    public boolean l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    public final ArrayList<k.a.b> f61710m;

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    public int f61711n;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    public boolean f61712o;

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    public boolean f61713p;

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    public boolean f61714q;

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    public boolean f61715r;

    /* JADX INFO: renamed from: s, reason: collision with root package name */
    public h f61716s;

    /* JADX INFO: renamed from: t, reason: collision with root package name */
    public boolean f61717t;

    /* JADX INFO: renamed from: u, reason: collision with root package name */
    public boolean f61718u;

    /* JADX INFO: renamed from: v, reason: collision with root package name */
    public final a f61719v;
    public final b w;

    /* JADX INFO: renamed from: x, reason: collision with root package name */
    public final c f61720x;

    /* JADX INFO: compiled from: MusicApp */
    public class a extends o {

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public final /* synthetic */ y f61721b;

        public a(y yVar) {
            super(11);
            this.f61721b = yVar;
        }

        @Override // p468x2.S
        public final void b() {
            View view;
            y yVar = this.f61721b;
            if (yVar.f61712o && (view = yVar.f61705g) != null) {
                view.setTranslationY(0.0f);
                yVar.f61702d.setTranslationY(0.0f);
            }
            yVar.f61702d.setVisibility(8);
            yVar.f61702d.setTransitioning(false);
            yVar.f61716s = null;
            h.d dVar = yVar.f61709k;
            if (dVar != null) {
                dVar.M(yVar.f61708j);
                yVar.f61708j = null;
                yVar.f61709k = null;
            }
            ActionBarOverlayLayout actionBarOverlayLayout = yVar.f61701c;
            if (actionBarOverlayLayout != null) {
                WeakHashMap<View, Q> weakHashMap = p468x2.E.f82782a;
                x2.E.c.b(actionBarOverlayLayout);
            }
        }
    }

    /* JADX INFO: compiled from: MusicApp */
    public class b extends o {

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public final /* synthetic */ y f61722b;

        public b(y yVar) {
            super(11);
            this.f61722b = yVar;
        }

        @Override // p468x2.S
        public final void b() {
            y yVar = this.f61722b;
            yVar.f61716s = null;
            yVar.f61702d.requestLayout();
        }
    }

    /* JADX INFO: compiled from: MusicApp */
    public class c {
        public c() {
        }
    }

    /* JADX INFO: compiled from: MusicApp */
    public class d extends p289o.b implements f.a {

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public final Context f61724c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        public final f f61725d;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        public h.d f61726e;

        /* JADX INFO: renamed from: f, reason: collision with root package name */
        public WeakReference<View> f61727f;

        public d(Context context, h.d dVar) {
            this.f61724c = context;
            this.f61726e = dVar;
            f fVar = new f(context);
            fVar.l = 1;
            this.f61725d = fVar;
            fVar.f29433e = this;
        }

        @Override // androidx.appcompat.view.menu.f.a
        public final boolean a(f fVar, MenuItem menuItem) {
            h.d dVar = this.f61726e;
            if (dVar != null) {
                return dVar.f61622a.z0(this, menuItem);
            }
            return false;
        }

        @Override // androidx.appcompat.view.menu.f.a
        public final void b(f fVar) {
            if (this.f61726e == null) {
                return;
            }
            i();
            androidx.appcompat.widget.a aVar = y.this.f61704f.f68793d;
            if (aVar != null) {
                aVar.n();
            }
        }

        @Override // p289o.b
        public final void c() {
            y yVar = y.this;
            if (yVar.f61707i != this) {
                return;
            }
            if (yVar.f61713p) {
                yVar.f61708j = this;
                yVar.f61709k = this.f61726e;
            } else {
                this.f61726e.M(this);
            }
            this.f61726e = null;
            yVar.y(false);
            ActionBarContextView actionBarContextView = yVar.f61704f;
            if (actionBarContextView.l == null) {
                actionBarContextView.h();
            }
            yVar.f61701c.setHideOnContentScrollEnabled(yVar.f61718u);
            yVar.f61707i = null;
        }

        @Override // p289o.b
        public final View d() {
            WeakReference<View> weakReference = this.f61727f;
            if (weakReference != null) {
                return weakReference.get();
            }
            return null;
        }

        @Override // p289o.b
        public final f e() {
            return this.f61725d;
        }

        @Override // p289o.b
        public final MenuInflater f() {
            return new g(this.f61724c);
        }

        @Override // p289o.b
        public final CharSequence g() {
            return y.this.f61704f.getSubtitle();
        }

        @Override // p289o.b
        public final CharSequence h() {
            return y.this.f61704f.getTitle();
        }

        @Override // p289o.b
        public final void i() {
            if (y.this.f61707i != this) {
                return;
            }
            f fVar = this.f61725d;
            fVar.y();
            try {
                this.f61726e.x(this, fVar);
            } finally {
                fVar.x();
            }
        }

        @Override // p289o.b
        public final boolean j() {
            return y.this.f61704f.f29531U;
        }

        @Override // p289o.b
        public final void k(View view) {
            y.this.f61704f.setCustomView(view);
            this.f61727f = new WeakReference<>(view);
        }

        @Override // p289o.b
        public final void l(int i10) {
            m(y.this.f61699a.getResources().getString(i10));
        }

        @Override // p289o.b
        public final void m(CharSequence charSequence) {
            y.this.f61704f.setSubtitle(charSequence);
        }

        @Override // p289o.b
        public final void n(int i10) {
            o(y.this.f61699a.getResources().getString(i10));
        }

        @Override // p289o.b
        public final void o(CharSequence charSequence) {
            y.this.f61704f.setTitle(charSequence);
        }

        @Override // p289o.b
        public final void p(boolean z10) {
            this.f66244b = z10;
            y.this.f61704f.setTitleOptional(z10);
        }
    }

    public y(Activity activity, boolean z10) {
        new ArrayList();
        this.f61710m = new ArrayList<>();
        this.f61711n = 0;
        this.f61712o = true;
        this.f61715r = true;
        this.f61719v = new a(this);
        this.w = new b(this);
        this.f61720x = new c();
        View decorView = activity.getWindow().getDecorView();
        z(decorView);
        if (z10) {
            return;
        }
        this.f61705g = decorView.findViewById(R.id.content);
    }

    public final void A(int i10, int i11) {
        int iQ = this.f61703e.q();
        if ((i11 & 4) != 0) {
            this.f61706h = true;
        }
        this.f61703e.i((i10 & i11) | ((~i11) & iQ));
    }

    public final void B(boolean z10) {
        if (z10) {
            this.f61702d.setTabContainer(null);
            this.f61703e.n();
        } else {
            this.f61703e.n();
            this.f61702d.setTabContainer(null);
        }
        this.f61703e.getClass();
        this.f61703e.l(false);
        this.f61701c.setHasNonEmbeddedTabs(false);
    }

    public final void C(boolean z10) {
        boolean z11 = this.f61714q || !this.f61713p;
        View view = this.f61705g;
        final c cVar = this.f61720x;
        if (!z11) {
            if (this.f61715r) {
                this.f61715r = false;
                h hVar = this.f61716s;
                if (hVar != null) {
                    hVar.a();
                }
                int i10 = this.f61711n;
                a aVar = this.f61719v;
                if (i10 != 0 || (!this.f61717t && !z10)) {
                    aVar.b();
                    return;
                }
                this.f61702d.setAlpha(1.0f);
                this.f61702d.setTransitioning(true);
                h hVar2 = new h();
                float f10 = -this.f61702d.getHeight();
                if (z10) {
                    int[] iArr = {0, 0};
                    this.f61702d.getLocationInWindow(iArr);
                    f10 -= iArr[1];
                }
                Q qB = p468x2.E.b(this.f61702d);
                qB.e(f10);
                final View view2 = qB.f82807a.get();
                if (view2 != null) {
                    view2.animate().setUpdateListener(cVar != null ? new ValueAnimator.AnimatorUpdateListener() { // from class: x2.O
                        @Override // android.animation.ValueAnimator.AnimatorUpdateListener
                        public final void onAnimationUpdate(ValueAnimator valueAnimator) {
                            ((View) y.this.f61702d.getParent()).invalidate();
                        }
                    } : null);
                }
                boolean z12 = hVar2.f66305e;
                ArrayList<Q> arrayList = hVar2.f66301a;
                if (!z12) {
                    arrayList.add(qB);
                }
                if (this.f61712o && view != null) {
                    Q qB2 = p468x2.E.b(view);
                    qB2.e(f10);
                    if (!hVar2.f66305e) {
                        arrayList.add(qB2);
                    }
                }
                AccelerateInterpolator accelerateInterpolator = f61697y;
                boolean z13 = hVar2.f66305e;
                if (!z13) {
                    hVar2.f66303c = accelerateInterpolator;
                }
                if (!z13) {
                    hVar2.f66302b = 250L;
                }
                if (!z13) {
                    hVar2.f66304d = aVar;
                }
                this.f61716s = hVar2;
                hVar2.b();
                return;
            }
            return;
        }
        if (this.f61715r) {
            return;
        }
        this.f61715r = true;
        h hVar3 = this.f61716s;
        if (hVar3 != null) {
            hVar3.a();
        }
        this.f61702d.setVisibility(0);
        int i11 = this.f61711n;
        b bVar = this.w;
        if (i11 == 0 && (this.f61717t || z10)) {
            this.f61702d.setTranslationY(0.0f);
            float f11 = -this.f61702d.getHeight();
            if (z10) {
                int[] iArr2 = {0, 0};
                this.f61702d.getLocationInWindow(iArr2);
                f11 -= iArr2[1];
            }
            this.f61702d.setTranslationY(f11);
            h hVar4 = new h();
            Q qB3 = p468x2.E.b(this.f61702d);
            qB3.e(0.0f);
            final View view3 = qB3.f82807a.get();
            if (view3 != null) {
                view3.animate().setUpdateListener(cVar != null ? new ValueAnimator.AnimatorUpdateListener() { // from class: x2.O
                    @Override // android.animation.ValueAnimator.AnimatorUpdateListener
                    public final void onAnimationUpdate(ValueAnimator valueAnimator) {
                        ((View) y.this.f61702d.getParent()).invalidate();
                    }
                } : null);
            }
            boolean z14 = hVar4.f66305e;
            ArrayList<Q> arrayList2 = hVar4.f66301a;
            if (!z14) {
                arrayList2.add(qB3);
            }
            if (this.f61712o && view != null) {
                view.setTranslationY(f11);
                Q qB4 = p468x2.E.b(view);
                qB4.e(0.0f);
                if (!hVar4.f66305e) {
                    arrayList2.add(qB4);
                }
            }
            DecelerateInterpolator decelerateInterpolator = f61698z;
            boolean z15 = hVar4.f66305e;
            if (!z15) {
                hVar4.f66303c = decelerateInterpolator;
            }
            if (!z15) {
                hVar4.f66302b = 250L;
            }
            if (!z15) {
                hVar4.f66304d = bVar;
            }
            this.f61716s = hVar4;
            hVar4.b();
        } else {
            this.f61702d.setAlpha(1.0f);
            this.f61702d.setTranslationY(0.0f);
            if (this.f61712o && view != null) {
                view.setTranslationY(0.0f);
            }
            bVar.b();
        }
        ActionBarOverlayLayout actionBarOverlayLayout = this.f61701c;
        if (actionBarOverlayLayout != null) {
            WeakHashMap<View, Q> weakHashMap = p468x2.E.f82782a;
            x2.E.c.b(actionBarOverlayLayout);
        }
    }

    @Override // p212k.a
    public final boolean b() {
        E e10 = this.f61703e;
        if (e10 == null || !e10.h()) {
            return false;
        }
        this.f61703e.collapseActionView();
        return true;
    }

    @Override // p212k.a
    public final void c(boolean z10) {
        if (z10 == this.l) {
            return;
        }
        this.l = z10;
        ArrayList<k.a.b> arrayList = this.f61710m;
        int size = arrayList.size();
        for (int i10 = 0; i10 < size; i10++) {
            arrayList.get(i10).a();
        }
    }

    @Override // p212k.a
    public final int d() {
        return this.f61703e.q();
    }

    @Override // p212k.a
    public final Context e() {
        if (this.f61700b == null) {
            TypedValue typedValue = new TypedValue();
            this.f61699a.getTheme().resolveAttribute(com.apple.android.music.R.attr.actionBarWidgetTheme, typedValue, true);
            int i10 = typedValue.resourceId;
            if (i10 != 0) {
                this.f61700b = new ContextThemeWrapper(this.f61699a, i10);
            } else {
                this.f61700b = this.f61699a;
            }
        }
        return this.f61700b;
    }

    @Override // p212k.a
    public final void g() {
        B(p289o.a.a(this.f61699a).f66242a.getResources().getBoolean(com.apple.android.music.R.bool.abc_action_bar_embed_tabs));
    }

    @Override // p212k.a
    public final boolean i(int i10, KeyEvent keyEvent) {
        f fVar;
        d dVar = this.f61707i;
        if (dVar == null || (fVar = dVar.f61725d) == null) {
            return false;
        }
        fVar.setQwertyMode(KeyCharacterMap.load(keyEvent.getDeviceId()).getKeyboardType() != 1);
        return fVar.performShortcut(i10, keyEvent, 0);
    }

    @Override // p212k.a
    public final void l(boolean z10) {
        if (this.f61706h) {
            return;
        }
        m(z10);
    }

    @Override // p212k.a
    public final void m(boolean z10) {
        A(z10 ? 4 : 0, 4);
    }

    @Override // p212k.a
    public final void n(boolean z10) {
        A(z10 ? 2 : 0, 2);
    }

    @Override // p212k.a
    public final void o(boolean z10) {
        A(z10 ? 8 : 0, 8);
    }

    @Override // p212k.a
    public final void p() {
        A(0, 1);
    }

    @Override // p212k.a
    public final void q(int i10) {
        this.f61703e.k(i10);
    }

    @Override // p212k.a
    public final void r(String str) {
        this.f61703e.r(str);
    }

    @Override // p212k.a
    public final void s(p250m.b bVar) {
        this.f61703e.s(bVar);
    }

    @Override // p212k.a
    public final void t(boolean z10) {
        this.f61703e.getClass();
    }

    @Override // p212k.a
    public final void u(boolean z10) {
        h hVar;
        this.f61717t = z10;
        if (z10 || (hVar = this.f61716s) == null) {
            return;
        }
        hVar.a();
    }

    @Override // p212k.a
    public final void v() {
        this.f61703e.setTitle("");
    }

    @Override // p212k.a
    public final void w(CharSequence charSequence) {
        this.f61703e.setWindowTitle(charSequence);
    }

    @Override // p212k.a
    public final p289o.b x(h.d dVar) {
        d dVar2 = this.f61707i;
        if (dVar2 != null) {
            dVar2.c();
        }
        this.f61701c.setHideOnContentScrollEnabled(false);
        this.f61704f.h();
        d dVar3 = new d(this.f61704f.getContext(), dVar);
        f fVar = dVar3.f61725d;
        fVar.y();
        try {
            boolean zG = dVar3.f61726e.f61622a.G(dVar3, fVar);
            fVar.x();
            if (!zG) {
                return null;
            }
            this.f61707i = dVar3;
            dVar3.i();
            this.f61704f.f(dVar3);
            y(true);
            return dVar3;
        } catch (Throwable th2) {
            fVar.x();
            throw th2;
        }
    }

    public final void y(boolean z10) {
        Q qE;
        Q qE2;
        if (z10) {
            if (!this.f61714q) {
                this.f61714q = true;
                ActionBarOverlayLayout actionBarOverlayLayout = this.f61701c;
                if (actionBarOverlayLayout != null) {
                    actionBarOverlayLayout.setShowingForActionMode(true);
                }
                C(false);
            }
        } else if (this.f61714q) {
            this.f61714q = false;
            ActionBarOverlayLayout actionBarOverlayLayout2 = this.f61701c;
            if (actionBarOverlayLayout2 != null) {
                actionBarOverlayLayout2.setShowingForActionMode(false);
            }
            C(false);
        }
        if (!this.f61702d.isLaidOut()) {
            if (z10) {
                this.f61703e.p(4);
                this.f61704f.setVisibility(0);
                return;
            } else {
                this.f61703e.p(0);
                this.f61704f.setVisibility(8);
                return;
            }
        }
        if (z10) {
            qE = this.f61703e.j(4, 100L);
            qE2 = this.f61704f.e(0, 200L);
        } else {
            Q qJ = this.f61703e.j(0, 200L);
            qE = this.f61704f.e(8, 100L);
            qE2 = qJ;
        }
        h hVar = new h();
        ArrayList<Q> arrayList = hVar.f66301a;
        arrayList.add(qE);
        View view = qE.f82807a.get();
        long duration = view != null ? view.animate().getDuration() : 0L;
        View view2 = qE2.f82807a.get();
        if (view2 != null) {
            view2.animate().setStartDelay(duration);
        }
        arrayList.add(qE2);
        hVar.b();
    }

    public final void z(View view) {
        E wrapper;
        ActionBarOverlayLayout actionBarOverlayLayout = (ActionBarOverlayLayout) view.findViewById(com.apple.android.music.R.id.decor_content_parent);
        this.f61701c = actionBarOverlayLayout;
        if (actionBarOverlayLayout != null) {
            actionBarOverlayLayout.setActionBarVisibilityCallback(this);
        }
        KeyEvent.Callback callbackFindViewById = view.findViewById(com.apple.android.music.R.id.action_bar);
        if (callbackFindViewById instanceof E) {
            wrapper = (E) callbackFindViewById;
        } else {
            if (!(callbackFindViewById instanceof Toolbar)) {
                throw new IllegalStateException("Can't make a decor toolbar out of ".concat(callbackFindViewById != null ? callbackFindViewById.getClass().getSimpleName() : "null"));
            }
            wrapper = ((Toolbar) callbackFindViewById).getWrapper();
        }
        this.f61703e = wrapper;
        this.f61704f = (ActionBarContextView) view.findViewById(com.apple.android.music.R.id.action_context_bar);
        ActionBarContainer actionBarContainer = (ActionBarContainer) view.findViewById(com.apple.android.music.R.id.action_bar_container);
        this.f61702d = actionBarContainer;
        E e10 = this.f61703e;
        if (e10 == null || this.f61704f == null || actionBarContainer == null) {
            throw new IllegalStateException(y.class.getSimpleName().concat(" can only be used with a compatible window decor layout"));
        }
        this.f61699a = e10.getContext();
        boolean z10 = (this.f61703e.q() & 4) != 0;
        if (z10) {
            this.f61706h = true;
        }
        p289o.a aVarA = p289o.a.a(this.f61699a);
        t(aVarA.f66242a.getApplicationInfo().targetSdkVersion < 14 || z10);
        B(aVarA.f66242a.getResources().getBoolean(com.apple.android.music.R.bool.abc_action_bar_embed_tabs));
        TypedArray typedArrayObtainStyledAttributes = this.f61699a.obtainStyledAttributes(null, p191j.a.f59944a, com.apple.android.music.R.attr.actionBarStyle, 0);
        if (typedArrayObtainStyledAttributes.getBoolean(14, false)) {
            ActionBarOverlayLayout actionBarOverlayLayout2 = this.f61701c;
            if (!actionBarOverlayLayout2.f29561g) {
                throw new IllegalStateException("Action bar must be in overlay mode (Window.FEATURE_OVERLAY_ACTION_BAR) to enable hide on content scroll");
            }
            this.f61718u = true;
            actionBarOverlayLayout2.setHideOnContentScrollEnabled(true);
        }
        int dimensionPixelSize = typedArrayObtainStyledAttributes.getDimensionPixelSize(12, 0);
        if (dimensionPixelSize != 0) {
            ActionBarContainer actionBarContainer2 = this.f61702d;
            WeakHashMap<View, Q> weakHashMap = p468x2.E.f82782a;
            x2.E.d.k(actionBarContainer2, dimensionPixelSize);
        }
        typedArrayObtainStyledAttributes.recycle();
    }

    public y(Dialog dialog) {
        new ArrayList();
        this.f61710m = new ArrayList<>();
        this.f61711n = 0;
        this.f61712o = true;
        this.f61715r = true;
        this.f61719v = new a(this);
        this.w = new b(this);
        this.f61720x = new c();
        z(dialog.getWindow().getDecorView());
    }
}
