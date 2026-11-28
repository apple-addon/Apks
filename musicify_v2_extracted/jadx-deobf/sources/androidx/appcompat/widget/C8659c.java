package androidx.appcompat.widget;

import android.content.Context;
import android.content.res.TypedArray;
import android.graphics.drawable.Drawable;
import android.text.TextUtils;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.view.Window;
import androidx.appcompat.view.menu.C8606f;
import androidx.appcompat.view.menu.C8608h;
import androidx.appcompat.view.menu.InterfaceC8610j;
import androidx.appcompat.widget.Toolbar.C8652f;
import com.apple.android.music.R;
import p041Bj.C0433a;
import p315P0.C4569o;
import p701j.C19253a;
import p821q.C21673A;
import p821q.C21695X;
import p821q.InterfaceC21677E;
import p821q.ViewOnClickListenerC21699a0;
import p943x2.C24861E;
import p943x2.C24873Q;

/* JADX INFO: renamed from: androidx.appcompat.widget.c */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final class C8659c implements InterfaceC21677E {

    /* JADX INFO: renamed from: a */
    public final Toolbar f30264a;

    /* JADX INFO: renamed from: b */
    public int f30265b;

    /* JADX INFO: renamed from: c */
    public final View f30266c;

    /* JADX INFO: renamed from: d */
    public Drawable f30267d;

    /* JADX INFO: renamed from: e */
    public Drawable f30268e;

    /* JADX INFO: renamed from: f */
    public Drawable f30269f;

    /* JADX INFO: renamed from: g */
    public boolean f30270g;

    /* JADX INFO: renamed from: h */
    public CharSequence f30271h;

    /* JADX INFO: renamed from: i */
    public final CharSequence f30272i;

    /* JADX INFO: renamed from: j */
    public CharSequence f30273j;

    /* JADX INFO: renamed from: k */
    public Window.Callback f30274k;

    /* JADX INFO: renamed from: l */
    public boolean f30275l;

    /* JADX INFO: renamed from: m */
    public C8657a f30276m;

    /* JADX INFO: renamed from: n */
    public final int f30277n;

    /* JADX INFO: renamed from: o */
    public final Drawable f30278o;

    /* JADX INFO: renamed from: androidx.appcompat.widget.c$a */
    /* JADX INFO: compiled from: MusicApp */
    public class a extends C4569o {

        /* JADX INFO: renamed from: b */
        public boolean f30279b;

        /* JADX INFO: renamed from: c */
        public final /* synthetic */ int f30280c;

        /* JADX INFO: renamed from: d */
        public final /* synthetic */ C8659c f30281d;

        public a(C8659c c8659c, int i10) {
            super(11);
            this.f30281d = c8659c;
            this.f30280c = i10;
            this.f30279b = false;
        }

        @Override // p943x2.InterfaceC24874S
        /* JADX INFO: renamed from: b */
        public final void mo11379b() {
            if (this.f30279b) {
                return;
            }
            this.f30281d.f30264a.setVisibility(this.f30280c);
        }

        @Override // p315P0.C4569o, p943x2.InterfaceC24874S
        /* JADX INFO: renamed from: c */
        public final void mo6877c() {
            this.f30279b = true;
        }

        @Override // p315P0.C4569o, p943x2.InterfaceC24874S
        /* JADX INFO: renamed from: d */
        public final void mo6878d() {
            this.f30281d.f30264a.setVisibility(0);
        }
    }

    public C8659c(Toolbar toolbar, boolean z10) {
        Drawable drawable;
        this.f30277n = 0;
        this.f30264a = toolbar;
        this.f30271h = toolbar.getTitle();
        this.f30272i = toolbar.getSubtitle();
        this.f30270g = this.f30271h != null;
        this.f30269f = toolbar.getNavigationIcon();
        C21695X c21695xM28380f = C21695X.m28380f(toolbar.getContext(), null, C19253a.f61512a, R.attr.actionBarStyle);
        int i10 = 15;
        this.f30278o = c21695xM28380f.m28382b(15);
        if (z10) {
            TypedArray typedArray = c21695xM28380f.f70481b;
            CharSequence text = typedArray.getText(27);
            if (!TextUtils.isEmpty(text)) {
                setTitle(text);
            }
            CharSequence text2 = typedArray.getText(25);
            if (!TextUtils.isEmpty(text2)) {
                this.f30272i = text2;
                if ((this.f30265b & 8) != 0) {
                    toolbar.setSubtitle(text2);
                }
            }
            Drawable drawableM28382b = c21695xM28380f.m28382b(20);
            if (drawableM28382b != null) {
                this.f30268e = drawableM28382b;
                m11378u();
            }
            Drawable drawableM28382b2 = c21695xM28380f.m28382b(17);
            if (drawableM28382b2 != null) {
                setIcon(drawableM28382b2);
            }
            if (this.f30269f == null && (drawable = this.f30278o) != null) {
                mo11376s(drawable);
            }
            mo11366i(typedArray.getInt(10, 0));
            int resourceId = typedArray.getResourceId(9, 0);
            if (resourceId != 0) {
                View viewInflate = LayoutInflater.from(toolbar.getContext()).inflate(resourceId, (ViewGroup) toolbar, false);
                View view = this.f30266c;
                if (view != null && (this.f30265b & 16) != 0) {
                    toolbar.removeView(view);
                }
                this.f30266c = viewInflate;
                if (viewInflate != null && (this.f30265b & 16) != 0) {
                    toolbar.addView(viewInflate);
                }
                mo11366i(this.f30265b | 16);
            }
            int layoutDimension = typedArray.getLayoutDimension(13, 0);
            if (layoutDimension > 0) {
                ViewGroup.LayoutParams layoutParams = toolbar.getLayoutParams();
                layoutParams.height = layoutDimension;
                toolbar.setLayoutParams(layoutParams);
            }
            int dimensionPixelOffset = typedArray.getDimensionPixelOffset(7, -1);
            int dimensionPixelOffset2 = typedArray.getDimensionPixelOffset(3, -1);
            if (dimensionPixelOffset >= 0 || dimensionPixelOffset2 >= 0) {
                int iMax = Math.max(dimensionPixelOffset, 0);
                int iMax2 = Math.max(dimensionPixelOffset2, 0);
                toolbar.m11329d();
                toolbar.f30169V.m28368a(iMax, iMax2);
            }
            int resourceId2 = typedArray.getResourceId(28, 0);
            if (resourceId2 != 0) {
                Context context = toolbar.getContext();
                toolbar.f30205x = resourceId2;
                C21673A c21673a = toolbar.f30173b;
                if (c21673a != null) {
                    c21673a.setTextAppearance(context, resourceId2);
                }
            }
            int resourceId3 = typedArray.getResourceId(26, 0);
            if (resourceId3 != 0) {
                Context context2 = toolbar.getContext();
                toolbar.f30207y = resourceId3;
                C21673A c21673a2 = toolbar.f30175c;
                if (c21673a2 != null) {
                    c21673a2.setTextAppearance(context2, resourceId3);
                }
            }
            int resourceId4 = typedArray.getResourceId(22, 0);
            if (resourceId4 != 0) {
                toolbar.setPopupTheme(resourceId4);
            }
        } else {
            if (toolbar.getNavigationIcon() != null) {
                this.f30278o = toolbar.getNavigationIcon();
            } else {
                i10 = 11;
            }
            this.f30265b = i10;
        }
        c21695xM28380f.m28385g();
        if (R.string.abc_action_bar_up_description != this.f30277n) {
            this.f30277n = R.string.abc_action_bar_up_description;
            if (TextUtils.isEmpty(toolbar.getNavigationContentDescription())) {
                mo11368k(this.f30277n);
            }
        }
        this.f30273j = toolbar.getNavigationContentDescription();
        toolbar.setNavigationOnClickListener(new ViewOnClickListenerC21699a0(this));
    }

    @Override // p821q.InterfaceC21677E
    /* JADX INFO: renamed from: a */
    public final boolean mo11358a() {
        ActionMenuView actionMenuView;
        Toolbar toolbar = this.f30264a;
        return toolbar.getVisibility() == 0 && (actionMenuView = toolbar.f30171a) != null && actionMenuView.f30004U;
    }

    @Override // p821q.InterfaceC21677E
    /* JADX INFO: renamed from: b */
    public final void mo11359b(C8606f c8606f, InterfaceC8610j.a aVar) {
        C8657a c8657a = this.f30276m;
        Toolbar toolbar = this.f30264a;
        if (c8657a == null) {
            C8657a c8657a2 = new C8657a(toolbar.getContext());
            this.f30276m = c8657a2;
            c8657a2.f29801j = R.id.action_menu_presenter;
        }
        C8657a c8657a3 = this.f30276m;
        c8657a3.f29797e = aVar;
        if (c8606f == null && toolbar.f30171a == null) {
            return;
        }
        toolbar.m11331f();
        C8606f c8606f2 = toolbar.f30171a.f30001M;
        if (c8606f2 == c8606f) {
            return;
        }
        if (c8606f2 != null) {
            c8606f2.m11250r(toolbar.f30198q0);
            c8606f2.m11250r(toolbar.f30199r0);
        }
        if (toolbar.f30199r0 == null) {
            toolbar.f30199r0 = toolbar.new C8652f();
        }
        c8657a3.f30227T = true;
        if (c8606f != null) {
            c8606f.m11234b(c8657a3, toolbar.f30190k);
            c8606f.m11234b(toolbar.f30199r0, toolbar.f30190k);
        } else {
            c8657a3.mo11228l(toolbar.f30190k, null);
            toolbar.f30199r0.mo11228l(toolbar.f30190k, null);
            c8657a3.mo11214j(true);
            toolbar.f30199r0.mo11214j(true);
        }
        toolbar.f30171a.setPopupTheme(toolbar.f30192l);
        toolbar.f30171a.setPresenter(c8657a3);
        toolbar.f30198q0 = c8657a3;
        toolbar.m11344w();
    }

    @Override // p821q.InterfaceC21677E
    /* JADX INFO: renamed from: c */
    public final boolean mo11360c() {
        C8657a c8657a;
        ActionMenuView actionMenuView = this.f30264a.f30171a;
        return (actionMenuView == null || (c8657a = actionMenuView.f30005V) == null || !c8657a.m11352b()) ? false : true;
    }

    @Override // p821q.InterfaceC21677E
    public final void collapseActionView() {
        Toolbar.C8652f c8652f = this.f30264a.f30199r0;
        C8608h c8608h = c8652f == null ? null : c8652f.f30214b;
        if (c8608h != null) {
            c8608h.collapseActionView();
        }
    }

    @Override // p821q.InterfaceC21677E
    /* JADX INFO: renamed from: d */
    public final boolean mo11361d() {
        return this.f30264a.m11343v();
    }

    @Override // p821q.InterfaceC21677E
    /* JADX INFO: renamed from: e */
    public final boolean mo11362e() {
        C8657a c8657a;
        ActionMenuView actionMenuView = this.f30264a.f30171a;
        return (actionMenuView == null || (c8657a = actionMenuView.f30005V) == null || !c8657a.m11353m()) ? false : true;
    }

    @Override // p821q.InterfaceC21677E
    /* JADX INFO: renamed from: f */
    public final void mo11363f() {
        this.f30275l = true;
    }

    @Override // p821q.InterfaceC21677E
    /* JADX INFO: renamed from: g */
    public final boolean mo11364g() {
        C8657a c8657a;
        ActionMenuView actionMenuView = this.f30264a.f30171a;
        if (actionMenuView == null || (c8657a = actionMenuView.f30005V) == null) {
            return false;
        }
        return c8657a.f30231X != null || c8657a.m11353m();
    }

    @Override // p821q.InterfaceC21677E
    public final Context getContext() {
        return this.f30264a.getContext();
    }

    @Override // p821q.InterfaceC21677E
    public final CharSequence getTitle() {
        return this.f30264a.getTitle();
    }

    @Override // p821q.InterfaceC21677E
    /* JADX INFO: renamed from: h */
    public final boolean mo11365h() {
        Toolbar.C8652f c8652f = this.f30264a.f30199r0;
        return (c8652f == null || c8652f.f30214b == null) ? false : true;
    }

    @Override // p821q.InterfaceC21677E
    /* JADX INFO: renamed from: i */
    public final void mo11366i(int i10) {
        View view;
        int i11 = this.f30265b ^ i10;
        this.f30265b = i10;
        if (i11 != 0) {
            if ((i11 & 4) != 0) {
                if ((i10 & 4) != 0) {
                    m11377t();
                }
                int i12 = this.f30265b & 4;
                Toolbar toolbar = this.f30264a;
                if (i12 != 0) {
                    Drawable drawable = this.f30269f;
                    if (drawable == null) {
                        drawable = this.f30278o;
                    }
                    toolbar.setNavigationIcon(drawable);
                } else {
                    toolbar.setNavigationIcon((Drawable) null);
                }
            }
            if ((i11 & 3) != 0) {
                m11378u();
            }
            int i13 = i11 & 8;
            Toolbar toolbar2 = this.f30264a;
            if (i13 != 0) {
                if ((i10 & 8) != 0) {
                    toolbar2.setTitle(this.f30271h);
                    toolbar2.setSubtitle(this.f30272i);
                } else {
                    toolbar2.setTitle((CharSequence) null);
                    toolbar2.setSubtitle((CharSequence) null);
                }
            }
            if ((i11 & 16) == 0 || (view = this.f30266c) == null) {
                return;
            }
            if ((i10 & 16) != 0) {
                toolbar2.addView(view);
            } else {
                toolbar2.removeView(view);
            }
        }
    }

    @Override // p821q.InterfaceC21677E
    /* JADX INFO: renamed from: j */
    public final C24873Q mo11367j(int i10, long j10) {
        C24873Q c24873qM30917b = C24861E.m30917b(this.f30264a);
        c24873qM30917b.m30970a(i10 == 0 ? 1.0f : 0.0f);
        c24873qM30917b.m30972c(j10);
        c24873qM30917b.m30973d(new a(this, i10));
        return c24873qM30917b;
    }

    @Override // p821q.InterfaceC21677E
    /* JADX INFO: renamed from: k */
    public final void mo11368k(int i10) {
        mo11375r(i10 == 0 ? null : this.f30264a.getContext().getString(i10));
    }

    @Override // p821q.InterfaceC21677E
    /* JADX INFO: renamed from: l */
    public final void mo11369l(boolean z10) {
        this.f30264a.setCollapsible(z10);
    }

    @Override // p821q.InterfaceC21677E
    /* JADX INFO: renamed from: m */
    public final void mo11370m() {
        C8657a c8657a;
        ActionMenuView actionMenuView = this.f30264a.f30171a;
        if (actionMenuView == null || (c8657a = actionMenuView.f30005V) == null) {
            return;
        }
        c8657a.m11352b();
        C8657a.a aVar = c8657a.f30230W;
        if (aVar == null || !aVar.m11270b()) {
            return;
        }
        aVar.f29917i.dismiss();
    }

    @Override // p821q.InterfaceC21677E
    /* JADX INFO: renamed from: o */
    public final void mo11372o(int i10) {
        this.f30268e = i10 != 0 ? C0433a.m810f(this.f30264a.getContext(), i10) : null;
        m11378u();
    }

    @Override // p821q.InterfaceC21677E
    /* JADX INFO: renamed from: p */
    public final void mo11373p(int i10) {
        this.f30264a.setVisibility(i10);
    }

    @Override // p821q.InterfaceC21677E
    /* JADX INFO: renamed from: q */
    public final int mo11374q() {
        return this.f30265b;
    }

    @Override // p821q.InterfaceC21677E
    /* JADX INFO: renamed from: r */
    public final void mo11375r(String str) {
        this.f30273j = str;
        m11377t();
    }

    @Override // p821q.InterfaceC21677E
    /* JADX INFO: renamed from: s */
    public final void mo11376s(Drawable drawable) {
        this.f30269f = drawable;
        int i10 = this.f30265b & 4;
        Toolbar toolbar = this.f30264a;
        if (i10 == 0) {
            toolbar.setNavigationIcon((Drawable) null);
            return;
        }
        if (drawable == null) {
            drawable = this.f30278o;
        }
        toolbar.setNavigationIcon(drawable);
    }

    @Override // p821q.InterfaceC21677E
    public final void setIcon(int i10) {
        setIcon(i10 != 0 ? C0433a.m810f(this.f30264a.getContext(), i10) : null);
    }

    @Override // p821q.InterfaceC21677E
    public final void setTitle(CharSequence charSequence) {
        this.f30270g = true;
        this.f30271h = charSequence;
        if ((this.f30265b & 8) != 0) {
            Toolbar toolbar = this.f30264a;
            toolbar.setTitle(charSequence);
            if (this.f30270g) {
                C24861E.m30927l(toolbar.getRootView(), charSequence);
            }
        }
    }

    @Override // p821q.InterfaceC21677E
    public final void setWindowCallback(Window.Callback callback) {
        this.f30274k = callback;
    }

    @Override // p821q.InterfaceC21677E
    public final void setWindowTitle(CharSequence charSequence) {
        if (this.f30270g) {
            return;
        }
        this.f30271h = charSequence;
        if ((this.f30265b & 8) != 0) {
            Toolbar toolbar = this.f30264a;
            toolbar.setTitle(charSequence);
            if (this.f30270g) {
                C24861E.m30927l(toolbar.getRootView(), charSequence);
            }
        }
    }

    /* JADX INFO: renamed from: t */
    public final void m11377t() {
        if ((this.f30265b & 4) != 0) {
            boolean zIsEmpty = TextUtils.isEmpty(this.f30273j);
            Toolbar toolbar = this.f30264a;
            if (zIsEmpty) {
                toolbar.setNavigationContentDescription(this.f30277n);
            } else {
                toolbar.setNavigationContentDescription(this.f30273j);
            }
        }
    }

    /* JADX INFO: renamed from: u */
    public final void m11378u() {
        Drawable drawable;
        int i10 = this.f30265b;
        if ((i10 & 2) == 0) {
            drawable = null;
        } else if ((i10 & 1) == 0 || (drawable = this.f30268e) == null) {
            drawable = this.f30267d;
        }
        this.f30264a.setLogo(drawable);
    }

    @Override // p821q.InterfaceC21677E
    public final void setIcon(Drawable drawable) {
        this.f30267d = drawable;
        m11378u();
    }

    @Override // p821q.InterfaceC21677E
    /* JADX INFO: renamed from: n */
    public final void mo11371n() {
    }
}
