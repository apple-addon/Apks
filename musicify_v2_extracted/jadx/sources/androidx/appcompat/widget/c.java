package androidx.appcompat.widget;

import P0.o;
import android.content.Context;
import android.content.res.TypedArray;
import android.graphics.drawable.Drawable;
import android.text.TextUtils;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.view.Window;
import androidx.appcompat.view.menu.f;
import androidx.appcompat.view.menu.h;
import androidx.appcompat.view.menu.j;
import androidx.appcompat.widget.Toolbar.f;
import com.apple.android.music.R;
import p330q.A;
import p330q.E;
import p330q.X;
import p330q.a0;
import p468x2.Q;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final class c implements E {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final Toolbar f29828a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public int f29829b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final View f29830c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public Drawable f29831d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public Drawable f29832e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public Drawable f29833f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public boolean f29834g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public CharSequence f29835h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public final CharSequence f29836i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public CharSequence f29837j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public Window.Callback f29838k;
    public boolean l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    public androidx.appcompat.widget.a f29839m;

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    public final int f29840n;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    public final Drawable f29841o;

    /* JADX INFO: compiled from: MusicApp */
    public class a extends o {

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public boolean f29842b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public final /* synthetic */ int f29843c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        public final /* synthetic */ c f29844d;

        public a(c cVar, int i10) {
            super(11);
            this.f29844d = cVar;
            this.f29843c = i10;
            this.f29842b = false;
        }

        @Override // p468x2.S
        public final void b() {
            if (this.f29842b) {
                return;
            }
            this.f29844d.f29828a.setVisibility(this.f29843c);
        }

        @Override // P0.o, p468x2.S
        public final void c() {
            this.f29842b = true;
        }

        @Override // P0.o, p468x2.S
        public final void d() {
            this.f29844d.f29828a.setVisibility(0);
        }
    }

    public c(Toolbar toolbar, boolean z10) {
        Drawable drawable;
        this.f29840n = 0;
        this.f29828a = toolbar;
        this.f29835h = toolbar.getTitle();
        this.f29836i = toolbar.getSubtitle();
        this.f29834g = this.f29835h != null;
        this.f29833f = toolbar.getNavigationIcon();
        X xF = X.f(toolbar.getContext(), null, p191j.a.f59944a, R.attr.actionBarStyle);
        int i10 = 15;
        this.f29841o = xF.b(15);
        if (z10) {
            TypedArray typedArray = xF.f68786b;
            CharSequence text = typedArray.getText(27);
            if (!TextUtils.isEmpty(text)) {
                setTitle(text);
            }
            CharSequence text2 = typedArray.getText(25);
            if (!TextUtils.isEmpty(text2)) {
                this.f29836i = text2;
                if ((this.f29829b & 8) != 0) {
                    toolbar.setSubtitle(text2);
                }
            }
            Drawable drawableB = xF.b(20);
            if (drawableB != null) {
                this.f29832e = drawableB;
                u();
            }
            Drawable drawableB2 = xF.b(17);
            if (drawableB2 != null) {
                setIcon(drawableB2);
            }
            if (this.f29833f == null && (drawable = this.f29841o) != null) {
                s(drawable);
            }
            i(typedArray.getInt(10, 0));
            int resourceId = typedArray.getResourceId(9, 0);
            if (resourceId != 0) {
                View viewInflate = LayoutInflater.from(toolbar.getContext()).inflate(resourceId, (ViewGroup) toolbar, false);
                View view = this.f29830c;
                if (view != null && (this.f29829b & 16) != 0) {
                    toolbar.removeView(view);
                }
                this.f29830c = viewInflate;
                if (viewInflate != null && (this.f29829b & 16) != 0) {
                    toolbar.addView(viewInflate);
                }
                i(this.f29829b | 16);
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
                toolbar.d();
                toolbar.f29737V.a(iMax, iMax2);
            }
            int resourceId2 = typedArray.getResourceId(28, 0);
            if (resourceId2 != 0) {
                Context context = toolbar.getContext();
                toolbar.f29772x = resourceId2;
                A a10 = toolbar.f29741b;
                if (a10 != null) {
                    a10.setTextAppearance(context, resourceId2);
                }
            }
            int resourceId3 = typedArray.getResourceId(26, 0);
            if (resourceId3 != 0) {
                Context context2 = toolbar.getContext();
                toolbar.f29774y = resourceId3;
                A a11 = toolbar.f29743c;
                if (a11 != null) {
                    a11.setTextAppearance(context2, resourceId3);
                }
            }
            int resourceId4 = typedArray.getResourceId(22, 0);
            if (resourceId4 != 0) {
                toolbar.setPopupTheme(resourceId4);
            }
        } else {
            if (toolbar.getNavigationIcon() != null) {
                this.f29841o = toolbar.getNavigationIcon();
            } else {
                i10 = 11;
            }
            this.f29829b = i10;
        }
        xF.g();
        if (R.string.abc_action_bar_up_description != this.f29840n) {
            this.f29840n = R.string.abc_action_bar_up_description;
            if (TextUtils.isEmpty(toolbar.getNavigationContentDescription())) {
                k(this.f29840n);
            }
        }
        this.f29837j = toolbar.getNavigationContentDescription();
        toolbar.setNavigationOnClickListener(new a0(this));
    }

    @Override // p330q.E
    public final boolean a() {
        ActionMenuView actionMenuView;
        Toolbar toolbar = this.f29828a;
        return toolbar.getVisibility() == 0 && (actionMenuView = toolbar.f29739a) != null && actionMenuView.f29574U;
    }

    @Override // p330q.E
    public final void b(f fVar, j.a aVar) {
        androidx.appcompat.widget.a aVar2 = this.f29839m;
        Toolbar toolbar = this.f29828a;
        if (aVar2 == null) {
            androidx.appcompat.widget.a aVar3 = new androidx.appcompat.widget.a(toolbar.getContext());
            this.f29839m = aVar3;
            aVar3.f29379j = R.id.action_menu_presenter;
        }
        androidx.appcompat.widget.a aVar4 = this.f29839m;
        aVar4.f29375e = aVar;
        if (fVar == null && toolbar.f29739a == null) {
            return;
        }
        toolbar.f();
        f fVar2 = toolbar.f29739a.f29571M;
        if (fVar2 == fVar) {
            return;
        }
        if (fVar2 != null) {
            fVar2.r(toolbar.f29765q0);
            fVar2.r(toolbar.f29766r0);
        }
        if (toolbar.f29766r0 == null) {
            toolbar.f29766r0 = toolbar.new f();
        }
        aVar4.f29794T = true;
        if (fVar != null) {
            fVar.b(aVar4, toolbar.f29758k);
            fVar.b(toolbar.f29766r0, toolbar.f29758k);
        } else {
            aVar4.l(toolbar.f29758k, null);
            toolbar.f29766r0.l(toolbar.f29758k, null);
            aVar4.j(true);
            toolbar.f29766r0.j(true);
        }
        toolbar.f29739a.setPopupTheme(toolbar.l);
        toolbar.f29739a.setPresenter(aVar4);
        toolbar.f29765q0 = aVar4;
        toolbar.w();
    }

    @Override // p330q.E
    public final boolean c() {
        androidx.appcompat.widget.a aVar;
        ActionMenuView actionMenuView = this.f29828a.f29739a;
        return (actionMenuView == null || (aVar = actionMenuView.f29575V) == null || !aVar.b()) ? false : true;
    }

    @Override // p330q.E
    public final void collapseActionView() {
        Toolbar.f fVar = this.f29828a.f29766r0;
        h hVar = fVar == null ? null : fVar.f29781b;
        if (hVar != null) {
            hVar.collapseActionView();
        }
    }

    @Override // p330q.E
    public final boolean d() {
        return this.f29828a.v();
    }

    @Override // p330q.E
    public final boolean e() {
        androidx.appcompat.widget.a aVar;
        ActionMenuView actionMenuView = this.f29828a.f29739a;
        return (actionMenuView == null || (aVar = actionMenuView.f29575V) == null || !aVar.m()) ? false : true;
    }

    @Override // p330q.E
    public final void f() {
        this.l = true;
    }

    @Override // p330q.E
    public final boolean g() {
        androidx.appcompat.widget.a aVar;
        ActionMenuView actionMenuView = this.f29828a.f29739a;
        if (actionMenuView == null || (aVar = actionMenuView.f29575V) == null) {
            return false;
        }
        return aVar.f29798X != null || aVar.m();
    }

    @Override // p330q.E
    public final Context getContext() {
        return this.f29828a.getContext();
    }

    @Override // p330q.E
    public final CharSequence getTitle() {
        return this.f29828a.getTitle();
    }

    @Override // p330q.E
    public final boolean h() {
        Toolbar.f fVar = this.f29828a.f29766r0;
        return (fVar == null || fVar.f29781b == null) ? false : true;
    }

    @Override // p330q.E
    public final void i(int i10) {
        View view;
        int i11 = this.f29829b ^ i10;
        this.f29829b = i10;
        if (i11 != 0) {
            if ((i11 & 4) != 0) {
                if ((i10 & 4) != 0) {
                    t();
                }
                int i12 = this.f29829b & 4;
                Toolbar toolbar = this.f29828a;
                if (i12 != 0) {
                    Drawable drawable = this.f29833f;
                    if (drawable == null) {
                        drawable = this.f29841o;
                    }
                    toolbar.setNavigationIcon(drawable);
                } else {
                    toolbar.setNavigationIcon((Drawable) null);
                }
            }
            if ((i11 & 3) != 0) {
                u();
            }
            int i13 = i11 & 8;
            Toolbar toolbar2 = this.f29828a;
            if (i13 != 0) {
                if ((i10 & 8) != 0) {
                    toolbar2.setTitle(this.f29835h);
                    toolbar2.setSubtitle(this.f29836i);
                } else {
                    toolbar2.setTitle((CharSequence) null);
                    toolbar2.setSubtitle((CharSequence) null);
                }
            }
            if ((i11 & 16) == 0 || (view = this.f29830c) == null) {
                return;
            }
            if ((i10 & 16) != 0) {
                toolbar2.addView(view);
            } else {
                toolbar2.removeView(view);
            }
        }
    }

    @Override // p330q.E
    public final Q j(int i10, long j10) {
        Q qB = p468x2.E.b(this.f29828a);
        qB.a(i10 == 0 ? 1.0f : 0.0f);
        qB.c(j10);
        qB.d(new a(this, i10));
        return qB;
    }

    @Override // p330q.E
    public final void k(int i10) {
        r(i10 == 0 ? null : this.f29828a.getContext().getString(i10));
    }

    @Override // p330q.E
    public final void l(boolean z10) {
        this.f29828a.setCollapsible(z10);
    }

    @Override // p330q.E
    public final void m() {
        androidx.appcompat.widget.a aVar;
        ActionMenuView actionMenuView = this.f29828a.f29739a;
        if (actionMenuView == null || (aVar = actionMenuView.f29575V) == null) {
            return;
        }
        aVar.b();
        androidx.appcompat.widget.a.C0343a c0343a = aVar.f29797W;
        if (c0343a == null || !c0343a.b()) {
            return;
        }
        c0343a.f29490i.dismiss();
    }

    @Override // p330q.E
    public final void o(int i10) {
        this.f29832e = i10 != 0 ? Bj.a.f(this.f29828a.getContext(), i10) : null;
        u();
    }

    @Override // p330q.E
    public final void p(int i10) {
        this.f29828a.setVisibility(i10);
    }

    @Override // p330q.E
    public final int q() {
        return this.f29829b;
    }

    @Override // p330q.E
    public final void r(String str) {
        this.f29837j = str;
        t();
    }

    @Override // p330q.E
    public final void s(Drawable drawable) {
        this.f29833f = drawable;
        int i10 = this.f29829b & 4;
        Toolbar toolbar = this.f29828a;
        if (i10 == 0) {
            toolbar.setNavigationIcon((Drawable) null);
            return;
        }
        if (drawable == null) {
            drawable = this.f29841o;
        }
        toolbar.setNavigationIcon(drawable);
    }

    @Override // p330q.E
    public final void setIcon(int i10) {
        setIcon(i10 != 0 ? Bj.a.f(this.f29828a.getContext(), i10) : null);
    }

    @Override // p330q.E
    public final void setTitle(CharSequence charSequence) {
        this.f29834g = true;
        this.f29835h = charSequence;
        if ((this.f29829b & 8) != 0) {
            Toolbar toolbar = this.f29828a;
            toolbar.setTitle(charSequence);
            if (this.f29834g) {
                p468x2.E.l(toolbar.getRootView(), charSequence);
            }
        }
    }

    @Override // p330q.E
    public final void setWindowCallback(Window.Callback callback) {
        this.f29838k = callback;
    }

    @Override // p330q.E
    public final void setWindowTitle(CharSequence charSequence) {
        if (this.f29834g) {
            return;
        }
        this.f29835h = charSequence;
        if ((this.f29829b & 8) != 0) {
            Toolbar toolbar = this.f29828a;
            toolbar.setTitle(charSequence);
            if (this.f29834g) {
                p468x2.E.l(toolbar.getRootView(), charSequence);
            }
        }
    }

    public final void t() {
        if ((this.f29829b & 4) != 0) {
            boolean zIsEmpty = TextUtils.isEmpty(this.f29837j);
            Toolbar toolbar = this.f29828a;
            if (zIsEmpty) {
                toolbar.setNavigationContentDescription(this.f29840n);
            } else {
                toolbar.setNavigationContentDescription(this.f29837j);
            }
        }
    }

    public final void u() {
        Drawable drawable;
        int i10 = this.f29829b;
        if ((i10 & 2) == 0) {
            drawable = null;
        } else if ((i10 & 1) == 0 || (drawable = this.f29832e) == null) {
            drawable = this.f29831d;
        }
        this.f29828a.setLogo(drawable);
    }

    @Override // p330q.E
    public final void setIcon(Drawable drawable) {
        this.f29831d = drawable;
        u();
    }

    @Override // p330q.E
    public final void n() {
    }
}
