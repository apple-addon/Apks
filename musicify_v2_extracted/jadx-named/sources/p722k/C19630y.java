package p722k;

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
import androidx.appcompat.view.menu.C8606f;
import androidx.appcompat.widget.ActionBarContainer;
import androidx.appcompat.widget.ActionBarContextView;
import androidx.appcompat.widget.ActionBarOverlayLayout;
import androidx.appcompat.widget.C8657a;
import androidx.appcompat.widget.Toolbar;
import java.lang.ref.WeakReference;
import java.util.ArrayList;
import java.util.WeakHashMap;
import p315P0.C4569o;
import p701j.C19253a;
import p722k.C19630y;
import p755m.C20419b;
import p784o.AbstractC20923b;
import p784o.C20922a;
import p784o.C20928g;
import p784o.C20929h;
import p821q.InterfaceC21677E;
import p943x2.C24861E;
import p943x2.C24873Q;

/* JADX INFO: renamed from: k.y */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final class C19630y extends AbstractC19606a implements ActionBarOverlayLayout.InterfaceC8618d {

    /* JADX INFO: renamed from: y */
    public static final AccelerateInterpolator f63297y = new AccelerateInterpolator();

    /* JADX INFO: renamed from: z */
    public static final DecelerateInterpolator f63298z = new DecelerateInterpolator();

    /* JADX INFO: renamed from: a */
    public Context f63299a;

    /* JADX INFO: renamed from: b */
    public Context f63300b;

    /* JADX INFO: renamed from: c */
    public ActionBarOverlayLayout f63301c;

    /* JADX INFO: renamed from: d */
    public ActionBarContainer f63302d;

    /* JADX INFO: renamed from: e */
    public InterfaceC21677E f63303e;

    /* JADX INFO: renamed from: f */
    public ActionBarContextView f63304f;

    /* JADX INFO: renamed from: g */
    public final View f63305g;

    /* JADX INFO: renamed from: h */
    public boolean f63306h;

    /* JADX INFO: renamed from: i */
    public d f63307i;

    /* JADX INFO: renamed from: j */
    public d f63308j;

    /* JADX INFO: renamed from: k */
    public LayoutInflaterFactory2C19613h.d f63309k;

    /* JADX INFO: renamed from: l */
    public boolean f63310l;

    /* JADX INFO: renamed from: m */
    public final ArrayList<AbstractC19606a.b> f63311m;

    /* JADX INFO: renamed from: n */
    public int f63312n;

    /* JADX INFO: renamed from: o */
    public boolean f63313o;

    /* JADX INFO: renamed from: p */
    public boolean f63314p;

    /* JADX INFO: renamed from: q */
    public boolean f63315q;

    /* JADX INFO: renamed from: r */
    public boolean f63316r;

    /* JADX INFO: renamed from: s */
    public C20929h f63317s;

    /* JADX INFO: renamed from: t */
    public boolean f63318t;

    /* JADX INFO: renamed from: u */
    public boolean f63319u;

    /* JADX INFO: renamed from: v */
    public final a f63320v;

    /* JADX INFO: renamed from: w */
    public final b f63321w;

    /* JADX INFO: renamed from: x */
    public final c f63322x;

    /* JADX INFO: renamed from: k.y$a */
    /* JADX INFO: compiled from: MusicApp */
    public class a extends C4569o {

        /* JADX INFO: renamed from: b */
        public final /* synthetic */ C19630y f63323b;

        public a(C19630y c19630y) {
            super(11);
            this.f63323b = c19630y;
        }

        @Override // p943x2.InterfaceC24874S
        /* JADX INFO: renamed from: b */
        public final void mo11379b() {
            View view;
            C19630y c19630y = this.f63323b;
            if (c19630y.f63313o && (view = c19630y.f63305g) != null) {
                view.setTranslationY(0.0f);
                c19630y.f63302d.setTranslationY(0.0f);
            }
            c19630y.f63302d.setVisibility(8);
            c19630y.f63302d.setTransitioning(false);
            c19630y.f63317s = null;
            LayoutInflaterFactory2C19613h.d dVar = c19630y.f63309k;
            if (dVar != null) {
                dVar.mo18969M(c19630y.f63308j);
                c19630y.f63308j = null;
                c19630y.f63309k = null;
            }
            ActionBarOverlayLayout actionBarOverlayLayout = c19630y.f63301c;
            if (actionBarOverlayLayout != null) {
                WeakHashMap<View, C24873Q> weakHashMap = C24861E.f84630a;
                C24861E.c.m30931b(actionBarOverlayLayout);
            }
        }
    }

    /* JADX INFO: renamed from: k.y$b */
    /* JADX INFO: compiled from: MusicApp */
    public class b extends C4569o {

        /* JADX INFO: renamed from: b */
        public final /* synthetic */ C19630y f63324b;

        public b(C19630y c19630y) {
            super(11);
            this.f63324b = c19630y;
        }

        @Override // p943x2.InterfaceC24874S
        /* JADX INFO: renamed from: b */
        public final void mo11379b() {
            C19630y c19630y = this.f63324b;
            c19630y.f63317s = null;
            c19630y.f63302d.requestLayout();
        }
    }

    /* JADX INFO: renamed from: k.y$c */
    /* JADX INFO: compiled from: MusicApp */
    public class c {
        public c() {
        }
    }

    /* JADX INFO: renamed from: k.y$d */
    /* JADX INFO: compiled from: MusicApp */
    public class d extends AbstractC20923b implements C8606f.a {

        /* JADX INFO: renamed from: c */
        public final Context f63326c;

        /* JADX INFO: renamed from: d */
        public final C8606f f63327d;

        /* JADX INFO: renamed from: e */
        public LayoutInflaterFactory2C19613h.d f63328e;

        /* JADX INFO: renamed from: f */
        public WeakReference<View> f63329f;

        public d(Context context, LayoutInflaterFactory2C19613h.d dVar) {
            this.f63326c = context;
            this.f63328e = dVar;
            C8606f c8606f = new C8606f(context);
            c8606f.f29863l = 1;
            this.f63327d = c8606f;
            c8606f.f29856e = this;
        }

        @Override // androidx.appcompat.view.menu.C8606f.a
        /* JADX INFO: renamed from: a */
        public final boolean mo11258a(C8606f c8606f, MenuItem menuItem) {
            LayoutInflaterFactory2C19613h.d dVar = this.f63328e;
            if (dVar != null) {
                return dVar.f63221a.mo18977z0(this, menuItem);
            }
            return false;
        }

        @Override // androidx.appcompat.view.menu.C8606f.a
        /* JADX INFO: renamed from: b */
        public final void mo11259b(C8606f c8606f) {
            if (this.f63328e == null) {
                return;
            }
            mo26186i();
            C8657a c8657a = C19630y.this.f63304f.f70488d;
            if (c8657a != null) {
                c8657a.m11354n();
            }
        }

        @Override // p784o.AbstractC20923b
        /* JADX INFO: renamed from: c */
        public final void mo26180c() {
            C19630y c19630y = C19630y.this;
            if (c19630y.f63307i != this) {
                return;
            }
            if (c19630y.f63314p) {
                c19630y.f63308j = this;
                c19630y.f63309k = this.f63328e;
            } else {
                this.f63328e.mo18969M(this);
            }
            this.f63328e = null;
            c19630y.m26178y(false);
            ActionBarContextView actionBarContextView = c19630y.f63304f;
            if (actionBarContextView.f29963l == null) {
                actionBarContextView.m11276h();
            }
            c19630y.f63301c.setHideOnContentScrollEnabled(c19630y.f63319u);
            c19630y.f63307i = null;
        }

        @Override // p784o.AbstractC20923b
        /* JADX INFO: renamed from: d */
        public final View mo26181d() {
            WeakReference<View> weakReference = this.f63329f;
            if (weakReference != null) {
                return weakReference.get();
            }
            return null;
        }

        @Override // p784o.AbstractC20923b
        /* JADX INFO: renamed from: e */
        public final C8606f mo26182e() {
            return this.f63327d;
        }

        @Override // p784o.AbstractC20923b
        /* JADX INFO: renamed from: f */
        public final MenuInflater mo26183f() {
            return new C20928g(this.f63326c);
        }

        @Override // p784o.AbstractC20923b
        /* JADX INFO: renamed from: g */
        public final CharSequence mo26184g() {
            return C19630y.this.f63304f.getSubtitle();
        }

        @Override // p784o.AbstractC20923b
        /* JADX INFO: renamed from: h */
        public final CharSequence mo26185h() {
            return C19630y.this.f63304f.getTitle();
        }

        @Override // p784o.AbstractC20923b
        /* JADX INFO: renamed from: i */
        public final void mo26186i() {
            if (C19630y.this.f63307i != this) {
                return;
            }
            C8606f c8606f = this.f63327d;
            c8606f.m11257y();
            try {
                this.f63328e.mo18976x(this, c8606f);
            } finally {
                c8606f.m11256x();
            }
        }

        @Override // p784o.AbstractC20923b
        /* JADX INFO: renamed from: j */
        public final boolean mo26187j() {
            return C19630y.this.f63304f.f29959U;
        }

        @Override // p784o.AbstractC20923b
        /* JADX INFO: renamed from: k */
        public final void mo26188k(View view) {
            C19630y.this.f63304f.setCustomView(view);
            this.f63329f = new WeakReference<>(view);
        }

        @Override // p784o.AbstractC20923b
        /* JADX INFO: renamed from: l */
        public final void mo26189l(int i10) {
            mo26190m(C19630y.this.f63299a.getResources().getString(i10));
        }

        @Override // p784o.AbstractC20923b
        /* JADX INFO: renamed from: m */
        public final void mo26190m(CharSequence charSequence) {
            C19630y.this.f63304f.setSubtitle(charSequence);
        }

        @Override // p784o.AbstractC20923b
        /* JADX INFO: renamed from: n */
        public final void mo26191n(int i10) {
            mo26192o(C19630y.this.f63299a.getResources().getString(i10));
        }

        @Override // p784o.AbstractC20923b
        /* JADX INFO: renamed from: o */
        public final void mo26192o(CharSequence charSequence) {
            C19630y.this.f63304f.setTitle(charSequence);
        }

        @Override // p784o.AbstractC20923b
        /* JADX INFO: renamed from: p */
        public final void mo26193p(boolean z10) {
            this.f67907b = z10;
            C19630y.this.f63304f.setTitleOptional(z10);
        }
    }

    public C19630y(Activity activity, boolean z10) {
        new ArrayList();
        this.f63311m = new ArrayList<>();
        this.f63312n = 0;
        this.f63313o = true;
        this.f63316r = true;
        this.f63320v = new a(this);
        this.f63321w = new b(this);
        this.f63322x = new c();
        View decorView = activity.getWindow().getDecorView();
        m26179z(decorView);
        if (z10) {
            return;
        }
        this.f63305g = decorView.findViewById(R.id.content);
    }

    /* JADX INFO: renamed from: A */
    public final void m26175A(int i10, int i11) {
        int iMo11374q = this.f63303e.mo11374q();
        if ((i11 & 4) != 0) {
            this.f63306h = true;
        }
        this.f63303e.mo11366i((i10 & i11) | ((~i11) & iMo11374q));
    }

    /* JADX INFO: renamed from: B */
    public final void m26176B(boolean z10) {
        if (z10) {
            this.f63302d.setTabContainer(null);
            this.f63303e.mo11371n();
        } else {
            this.f63303e.mo11371n();
            this.f63302d.setTabContainer(null);
        }
        this.f63303e.getClass();
        this.f63303e.mo11369l(false);
        this.f63301c.setHasNonEmbeddedTabs(false);
    }

    /* JADX INFO: renamed from: C */
    public final void m26177C(boolean z10) {
        boolean z11 = this.f63315q || !this.f63314p;
        View view = this.f63305g;
        final c cVar = this.f63322x;
        if (!z11) {
            if (this.f63316r) {
                this.f63316r = false;
                C20929h c20929h = this.f63317s;
                if (c20929h != null) {
                    c20929h.m27511a();
                }
                int i10 = this.f63312n;
                a aVar = this.f63320v;
                if (i10 != 0 || (!this.f63318t && !z10)) {
                    aVar.mo11379b();
                    return;
                }
                this.f63302d.setAlpha(1.0f);
                this.f63302d.setTransitioning(true);
                C20929h c20929h2 = new C20929h();
                float f10 = -this.f63302d.getHeight();
                if (z10) {
                    int[] iArr = {0, 0};
                    this.f63302d.getLocationInWindow(iArr);
                    f10 -= iArr[1];
                }
                C24873Q c24873qM30917b = C24861E.m30917b(this.f63302d);
                c24873qM30917b.m30974e(f10);
                final View view2 = c24873qM30917b.f84655a.get();
                if (view2 != null) {
                    view2.animate().setUpdateListener(cVar != null ? new ValueAnimator.AnimatorUpdateListener() { // from class: x2.O
                        @Override // android.animation.ValueAnimator.AnimatorUpdateListener
                        public final void onAnimationUpdate(ValueAnimator valueAnimator) {
                            ((View) C19630y.this.f63302d.getParent()).invalidate();
                        }
                    } : null);
                }
                boolean z12 = c20929h2.f67970e;
                ArrayList<C24873Q> arrayList = c20929h2.f67966a;
                if (!z12) {
                    arrayList.add(c24873qM30917b);
                }
                if (this.f63313o && view != null) {
                    C24873Q c24873qM30917b2 = C24861E.m30917b(view);
                    c24873qM30917b2.m30974e(f10);
                    if (!c20929h2.f67970e) {
                        arrayList.add(c24873qM30917b2);
                    }
                }
                AccelerateInterpolator accelerateInterpolator = f63297y;
                boolean z13 = c20929h2.f67970e;
                if (!z13) {
                    c20929h2.f67968c = accelerateInterpolator;
                }
                if (!z13) {
                    c20929h2.f67967b = 250L;
                }
                if (!z13) {
                    c20929h2.f67969d = aVar;
                }
                this.f63317s = c20929h2;
                c20929h2.m27512b();
                return;
            }
            return;
        }
        if (this.f63316r) {
            return;
        }
        this.f63316r = true;
        C20929h c20929h3 = this.f63317s;
        if (c20929h3 != null) {
            c20929h3.m27511a();
        }
        this.f63302d.setVisibility(0);
        int i11 = this.f63312n;
        b bVar = this.f63321w;
        if (i11 == 0 && (this.f63318t || z10)) {
            this.f63302d.setTranslationY(0.0f);
            float f11 = -this.f63302d.getHeight();
            if (z10) {
                int[] iArr2 = {0, 0};
                this.f63302d.getLocationInWindow(iArr2);
                f11 -= iArr2[1];
            }
            this.f63302d.setTranslationY(f11);
            C20929h c20929h4 = new C20929h();
            C24873Q c24873qM30917b3 = C24861E.m30917b(this.f63302d);
            c24873qM30917b3.m30974e(0.0f);
            final View view3 = c24873qM30917b3.f84655a.get();
            if (view3 != null) {
                view3.animate().setUpdateListener(cVar != null ? new ValueAnimator.AnimatorUpdateListener() { // from class: x2.O
                    @Override // android.animation.ValueAnimator.AnimatorUpdateListener
                    public final void onAnimationUpdate(ValueAnimator valueAnimator) {
                        ((View) C19630y.this.f63302d.getParent()).invalidate();
                    }
                } : null);
            }
            boolean z14 = c20929h4.f67970e;
            ArrayList<C24873Q> arrayList2 = c20929h4.f67966a;
            if (!z14) {
                arrayList2.add(c24873qM30917b3);
            }
            if (this.f63313o && view != null) {
                view.setTranslationY(f11);
                C24873Q c24873qM30917b4 = C24861E.m30917b(view);
                c24873qM30917b4.m30974e(0.0f);
                if (!c20929h4.f67970e) {
                    arrayList2.add(c24873qM30917b4);
                }
            }
            DecelerateInterpolator decelerateInterpolator = f63298z;
            boolean z15 = c20929h4.f67970e;
            if (!z15) {
                c20929h4.f67968c = decelerateInterpolator;
            }
            if (!z15) {
                c20929h4.f67967b = 250L;
            }
            if (!z15) {
                c20929h4.f67969d = bVar;
            }
            this.f63317s = c20929h4;
            c20929h4.m27512b();
        } else {
            this.f63302d.setAlpha(1.0f);
            this.f63302d.setTranslationY(0.0f);
            if (this.f63313o && view != null) {
                view.setTranslationY(0.0f);
            }
            bVar.mo11379b();
        }
        ActionBarOverlayLayout actionBarOverlayLayout = this.f63301c;
        if (actionBarOverlayLayout != null) {
            WeakHashMap<View, C24873Q> weakHashMap = C24861E.f84630a;
            C24861E.c.m30931b(actionBarOverlayLayout);
        }
    }

    @Override // p722k.AbstractC19606a
    /* JADX INFO: renamed from: b */
    public final boolean mo26072b() {
        InterfaceC21677E interfaceC21677E = this.f63303e;
        if (interfaceC21677E == null || !interfaceC21677E.mo11365h()) {
            return false;
        }
        this.f63303e.collapseActionView();
        return true;
    }

    @Override // p722k.AbstractC19606a
    /* JADX INFO: renamed from: c */
    public final void mo26073c(boolean z10) {
        if (z10 == this.f63310l) {
            return;
        }
        this.f63310l = z10;
        ArrayList<AbstractC19606a.b> arrayList = this.f63311m;
        int size = arrayList.size();
        for (int i10 = 0; i10 < size; i10++) {
            arrayList.get(i10).m26095a();
        }
    }

    @Override // p722k.AbstractC19606a
    /* JADX INFO: renamed from: d */
    public final int mo26074d() {
        return this.f63303e.mo11374q();
    }

    @Override // p722k.AbstractC19606a
    /* JADX INFO: renamed from: e */
    public final Context mo26075e() {
        if (this.f63300b == null) {
            TypedValue typedValue = new TypedValue();
            this.f63299a.getTheme().resolveAttribute(com.apple.android.music.R.attr.actionBarWidgetTheme, typedValue, true);
            int i10 = typedValue.resourceId;
            if (i10 != 0) {
                this.f63300b = new ContextThemeWrapper(this.f63299a, i10);
            } else {
                this.f63300b = this.f63299a;
            }
        }
        return this.f63300b;
    }

    @Override // p722k.AbstractC19606a
    /* JADX INFO: renamed from: g */
    public final void mo26077g() {
        m26176B(C20922a.m27501a(this.f63299a).f67905a.getResources().getBoolean(com.apple.android.music.R.bool.abc_action_bar_embed_tabs));
    }

    @Override // p722k.AbstractC19606a
    /* JADX INFO: renamed from: i */
    public final boolean mo26079i(int i10, KeyEvent keyEvent) {
        C8606f c8606f;
        d dVar = this.f63307i;
        if (dVar == null || (c8606f = dVar.f63327d) == null) {
            return false;
        }
        c8606f.setQwertyMode(KeyCharacterMap.load(keyEvent.getDeviceId()).getKeyboardType() != 1);
        return c8606f.performShortcut(i10, keyEvent, 0);
    }

    @Override // p722k.AbstractC19606a
    /* JADX INFO: renamed from: l */
    public final void mo26082l(boolean z10) {
        if (this.f63306h) {
            return;
        }
        mo26083m(z10);
    }

    @Override // p722k.AbstractC19606a
    /* JADX INFO: renamed from: m */
    public final void mo26083m(boolean z10) {
        m26175A(z10 ? 4 : 0, 4);
    }

    @Override // p722k.AbstractC19606a
    /* JADX INFO: renamed from: n */
    public final void mo26084n(boolean z10) {
        m26175A(z10 ? 2 : 0, 2);
    }

    @Override // p722k.AbstractC19606a
    /* JADX INFO: renamed from: o */
    public final void mo26085o(boolean z10) {
        m26175A(z10 ? 8 : 0, 8);
    }

    @Override // p722k.AbstractC19606a
    /* JADX INFO: renamed from: p */
    public final void mo26086p() {
        m26175A(0, 1);
    }

    @Override // p722k.AbstractC19606a
    /* JADX INFO: renamed from: q */
    public final void mo26087q(int i10) {
        this.f63303e.mo11368k(i10);
    }

    @Override // p722k.AbstractC19606a
    /* JADX INFO: renamed from: r */
    public final void mo26088r(String str) {
        this.f63303e.mo11375r(str);
    }

    @Override // p722k.AbstractC19606a
    /* JADX INFO: renamed from: s */
    public final void mo26089s(C20419b c20419b) {
        this.f63303e.mo11376s(c20419b);
    }

    @Override // p722k.AbstractC19606a
    /* JADX INFO: renamed from: t */
    public final void mo26090t(boolean z10) {
        this.f63303e.getClass();
    }

    @Override // p722k.AbstractC19606a
    /* JADX INFO: renamed from: u */
    public final void mo26091u(boolean z10) {
        C20929h c20929h;
        this.f63318t = z10;
        if (z10 || (c20929h = this.f63317s) == null) {
            return;
        }
        c20929h.m27511a();
    }

    @Override // p722k.AbstractC19606a
    /* JADX INFO: renamed from: v */
    public final void mo26092v() {
        this.f63303e.setTitle("");
    }

    @Override // p722k.AbstractC19606a
    /* JADX INFO: renamed from: w */
    public final void mo26093w(CharSequence charSequence) {
        this.f63303e.setWindowTitle(charSequence);
    }

    @Override // p722k.AbstractC19606a
    /* JADX INFO: renamed from: x */
    public final AbstractC20923b mo26094x(LayoutInflaterFactory2C19613h.d dVar) {
        d dVar2 = this.f63307i;
        if (dVar2 != null) {
            dVar2.mo26180c();
        }
        this.f63301c.setHideOnContentScrollEnabled(false);
        this.f63304f.m11276h();
        d dVar3 = new d(this.f63304f.getContext(), dVar);
        C8606f c8606f = dVar3.f63327d;
        c8606f.m11257y();
        try {
            boolean zMo18968G = dVar3.f63328e.f63221a.mo18968G(dVar3, c8606f);
            c8606f.m11256x();
            if (!zMo18968G) {
                return null;
            }
            this.f63307i = dVar3;
            dVar3.mo26186i();
            this.f63304f.m11274f(dVar3);
            m26178y(true);
            return dVar3;
        } catch (Throwable th2) {
            c8606f.m11256x();
            throw th2;
        }
    }

    /* JADX INFO: renamed from: y */
    public final void m26178y(boolean z10) {
        C24873Q c24873qM28390e;
        C24873Q c24873qM28390e2;
        if (z10) {
            if (!this.f63315q) {
                this.f63315q = true;
                ActionBarOverlayLayout actionBarOverlayLayout = this.f63301c;
                if (actionBarOverlayLayout != null) {
                    actionBarOverlayLayout.setShowingForActionMode(true);
                }
                m26177C(false);
            }
        } else if (this.f63315q) {
            this.f63315q = false;
            ActionBarOverlayLayout actionBarOverlayLayout2 = this.f63301c;
            if (actionBarOverlayLayout2 != null) {
                actionBarOverlayLayout2.setShowingForActionMode(false);
            }
            m26177C(false);
        }
        if (!this.f63302d.isLaidOut()) {
            if (z10) {
                this.f63303e.mo11373p(4);
                this.f63304f.setVisibility(0);
                return;
            } else {
                this.f63303e.mo11373p(0);
                this.f63304f.setVisibility(8);
                return;
            }
        }
        if (z10) {
            c24873qM28390e = this.f63303e.mo11367j(4, 100L);
            c24873qM28390e2 = this.f63304f.m28390e(0, 200L);
        } else {
            C24873Q c24873qMo11367j = this.f63303e.mo11367j(0, 200L);
            c24873qM28390e = this.f63304f.m28390e(8, 100L);
            c24873qM28390e2 = c24873qMo11367j;
        }
        C20929h c20929h = new C20929h();
        ArrayList<C24873Q> arrayList = c20929h.f67966a;
        arrayList.add(c24873qM28390e);
        View view = c24873qM28390e.f84655a.get();
        long duration = view != null ? view.animate().getDuration() : 0L;
        View view2 = c24873qM28390e2.f84655a.get();
        if (view2 != null) {
            view2.animate().setStartDelay(duration);
        }
        arrayList.add(c24873qM28390e2);
        c20929h.m27512b();
    }

    /* JADX INFO: renamed from: z */
    public final void m26179z(View view) {
        InterfaceC21677E wrapper;
        ActionBarOverlayLayout actionBarOverlayLayout = (ActionBarOverlayLayout) view.findViewById(com.apple.android.music.R.id.decor_content_parent);
        this.f63301c = actionBarOverlayLayout;
        if (actionBarOverlayLayout != null) {
            actionBarOverlayLayout.setActionBarVisibilityCallback(this);
        }
        KeyEvent.Callback callbackFindViewById = view.findViewById(com.apple.android.music.R.id.action_bar);
        if (callbackFindViewById instanceof InterfaceC21677E) {
            wrapper = (InterfaceC21677E) callbackFindViewById;
        } else {
            if (!(callbackFindViewById instanceof Toolbar)) {
                throw new IllegalStateException("Can't make a decor toolbar out of ".concat(callbackFindViewById != null ? callbackFindViewById.getClass().getSimpleName() : "null"));
            }
            wrapper = ((Toolbar) callbackFindViewById).getWrapper();
        }
        this.f63303e = wrapper;
        this.f63304f = (ActionBarContextView) view.findViewById(com.apple.android.music.R.id.action_context_bar);
        ActionBarContainer actionBarContainer = (ActionBarContainer) view.findViewById(com.apple.android.music.R.id.action_bar_container);
        this.f63302d = actionBarContainer;
        InterfaceC21677E interfaceC21677E = this.f63303e;
        if (interfaceC21677E == null || this.f63304f == null || actionBarContainer == null) {
            throw new IllegalStateException(C19630y.class.getSimpleName().concat(" can only be used with a compatible window decor layout"));
        }
        this.f63299a = interfaceC21677E.getContext();
        boolean z10 = (this.f63303e.mo11374q() & 4) != 0;
        if (z10) {
            this.f63306h = true;
        }
        C20922a c20922aM27501a = C20922a.m27501a(this.f63299a);
        mo26090t(c20922aM27501a.f67905a.getApplicationInfo().targetSdkVersion < 14 || z10);
        m26176B(c20922aM27501a.f67905a.getResources().getBoolean(com.apple.android.music.R.bool.abc_action_bar_embed_tabs));
        TypedArray typedArrayObtainStyledAttributes = this.f63299a.obtainStyledAttributes(null, C19253a.f61512a, com.apple.android.music.R.attr.actionBarStyle, 0);
        if (typedArrayObtainStyledAttributes.getBoolean(14, false)) {
            ActionBarOverlayLayout actionBarOverlayLayout2 = this.f63301c;
            if (!actionBarOverlayLayout2.f29990g) {
                throw new IllegalStateException("Action bar must be in overlay mode (Window.FEATURE_OVERLAY_ACTION_BAR) to enable hide on content scroll");
            }
            this.f63319u = true;
            actionBarOverlayLayout2.setHideOnContentScrollEnabled(true);
        }
        int dimensionPixelSize = typedArrayObtainStyledAttributes.getDimensionPixelSize(12, 0);
        if (dimensionPixelSize != 0) {
            ActionBarContainer actionBarContainer2 = this.f63302d;
            WeakHashMap<View, C24873Q> weakHashMap = C24861E.f84630a;
            C24861E.d.m30942k(actionBarContainer2, dimensionPixelSize);
        }
        typedArrayObtainStyledAttributes.recycle();
    }

    public C19630y(Dialog dialog) {
        new ArrayList();
        this.f63311m = new ArrayList<>();
        this.f63312n = 0;
        this.f63313o = true;
        this.f63316r = true;
        this.f63320v = new a(this);
        this.f63321w = new b(this);
        this.f63322x = new c();
        m26179z(dialog.getWindow().getDecorView());
    }
}
