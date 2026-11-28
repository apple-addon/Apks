package androidx.appcompat.view.menu;

import android.content.Context;
import android.content.res.Resources;
import android.graphics.Rect;
import android.os.Parcelable;
import android.view.Gravity;
import android.view.KeyEvent;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.view.ViewTreeObserver;
import android.widget.FrameLayout;
import android.widget.PopupWindow;
import android.widget.TextView;
import com.apple.android.music.R;
import p806p.AbstractC21291d;
import p821q.C21679G;
import p821q.C21685M;

/* JADX INFO: renamed from: androidx.appcompat.view.menu.l */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final class ViewOnKeyListenerC8612l extends AbstractC21291d implements PopupWindow.OnDismissListener, View.OnKeyListener {

    /* JADX INFO: renamed from: H */
    public InterfaceC8610j.a f29921H;

    /* JADX INFO: renamed from: L */
    public ViewTreeObserver f29922L;

    /* JADX INFO: renamed from: M */
    public boolean f29923M;

    /* JADX INFO: renamed from: Q */
    public boolean f29924Q;

    /* JADX INFO: renamed from: T */
    public int f29925T;

    /* JADX INFO: renamed from: V */
    public boolean f29927V;

    /* JADX INFO: renamed from: b */
    public final Context f29928b;

    /* JADX INFO: renamed from: c */
    public final C8606f f29929c;

    /* JADX INFO: renamed from: d */
    public final C8605e f29930d;

    /* JADX INFO: renamed from: e */
    public final boolean f29931e;

    /* JADX INFO: renamed from: f */
    public final int f29932f;

    /* JADX INFO: renamed from: g */
    public final int f29933g;

    /* JADX INFO: renamed from: h */
    public final C21685M f29934h;

    /* JADX INFO: renamed from: l */
    public C8609i.a f29937l;

    /* JADX INFO: renamed from: x */
    public View f29938x;

    /* JADX INFO: renamed from: y */
    public View f29939y;

    /* JADX INFO: renamed from: j */
    public final a f29935j = new a();

    /* JADX INFO: renamed from: k */
    public final b f29936k = new b();

    /* JADX INFO: renamed from: U */
    public int f29926U = 0;

    /* JADX INFO: renamed from: androidx.appcompat.view.menu.l$a */
    /* JADX INFO: compiled from: MusicApp */
    public class a implements ViewTreeObserver.OnGlobalLayoutListener {
        public a() {
        }

        @Override // android.view.ViewTreeObserver.OnGlobalLayoutListener
        public final void onGlobalLayout() {
            ViewOnKeyListenerC8612l viewOnKeyListenerC8612l = ViewOnKeyListenerC8612l.this;
            if (viewOnKeyListenerC8612l.mo11208b()) {
                C21685M c21685m = viewOnKeyListenerC8612l.f29934h;
                if (c21685m.f70409a0) {
                    return;
                }
                View view = viewOnKeyListenerC8612l.f29939y;
                if (view == null || !view.isShown()) {
                    viewOnKeyListenerC8612l.dismiss();
                } else {
                    c21685m.mo11207a();
                }
            }
        }
    }

    public ViewOnKeyListenerC8612l(int i10, Context context, View view, C8606f c8606f, boolean z10) {
        this.f29928b = context;
        this.f29929c = c8606f;
        this.f29931e = z10;
        this.f29930d = new C8605e(c8606f, LayoutInflater.from(context), z10, R.layout.abc_popup_menu_item_layout);
        this.f29933g = i10;
        Resources resources = context.getResources();
        this.f29932f = Math.max(resources.getDisplayMetrics().widthPixels / 2, resources.getDimensionPixelSize(R.dimen.abc_config_prefDialogWidth));
        this.f29938x = view;
        this.f29934h = new C21685M(context, null, i10);
        c8606f.m11234b(this, context);
    }

    @Override // p806p.InterfaceC21293f
    /* JADX INFO: renamed from: a */
    public final void mo11207a() {
        View view;
        if (mo11208b()) {
            return;
        }
        if (this.f29923M || (view = this.f29938x) == null) {
            throw new IllegalStateException("StandardMenuPopup cannot be used without an anchor");
        }
        this.f29939y = view;
        C21685M c21685m = this.f29934h;
        c21685m.f70411b0.setOnDismissListener(this);
        c21685m.f70399M = this;
        c21685m.f70409a0 = true;
        c21685m.f70411b0.setFocusable(true);
        View view2 = this.f29939y;
        boolean z10 = this.f29922L == null;
        ViewTreeObserver viewTreeObserver = view2.getViewTreeObserver();
        this.f29922L = viewTreeObserver;
        if (z10) {
            viewTreeObserver.addOnGlobalLayoutListener(this.f29935j);
        }
        view2.addOnAttachStateChangeListener(this.f29936k);
        c21685m.f70398L = view2;
        c21685m.f70421x = this.f29926U;
        boolean z11 = this.f29924Q;
        Context context = this.f29928b;
        C8605e c8605e = this.f29930d;
        if (!z11) {
            this.f29925T = AbstractC21291d.m28053n(c8605e, context, this.f29932f);
            this.f29924Q = true;
        }
        c21685m.m28354r(this.f29925T);
        c21685m.f70411b0.setInputMethodMode(2);
        Rect rect = this.f69166a;
        c21685m.f70407Z = rect != null ? new Rect(rect) : null;
        c21685m.mo11207a();
        C21679G c21679g = c21685m.f70412c;
        c21679g.setOnKeyListener(this);
        if (this.f29927V) {
            C8606f c8606f = this.f29929c;
            if (c8606f.f29864m != null) {
                FrameLayout frameLayout = (FrameLayout) LayoutInflater.from(context).inflate(R.layout.abc_popup_menu_header_item_layout, (ViewGroup) c21679g, false);
                TextView textView = (TextView) frameLayout.findViewById(android.R.id.title);
                if (textView != null) {
                    textView.setText(c8606f.f29864m);
                }
                frameLayout.setEnabled(false);
                c21679g.addHeaderView(frameLayout, null, false);
            }
        }
        c21685m.mo28351n(c8605e);
        c21685m.mo11207a();
    }

    @Override // p806p.InterfaceC21293f
    /* JADX INFO: renamed from: b */
    public final boolean mo11208b() {
        return !this.f29923M && this.f29934h.f70411b0.isShowing();
    }

    @Override // androidx.appcompat.view.menu.InterfaceC8610j
    /* JADX INFO: renamed from: c */
    public final void mo11209c(C8606f c8606f, boolean z10) {
        if (c8606f != this.f29929c) {
            return;
        }
        dismiss();
        InterfaceC8610j.a aVar = this.f29921H;
        if (aVar != null) {
            aVar.mo11260c(c8606f, z10);
        }
    }

    @Override // androidx.appcompat.view.menu.InterfaceC8610j
    /* JADX INFO: renamed from: d */
    public final void mo11210d(InterfaceC8610j.a aVar) {
        this.f29921H = aVar;
    }

    @Override // p806p.InterfaceC21293f
    public final void dismiss() {
        if (mo11208b()) {
            this.f29934h.dismiss();
        }
    }

    @Override // androidx.appcompat.view.menu.InterfaceC8610j
    /* JADX INFO: renamed from: g */
    public final boolean mo11212g(SubMenuC8613m subMenuC8613m) {
        if (subMenuC8613m.hasVisibleItems()) {
            View view = this.f29939y;
            C8609i c8609i = new C8609i(this.f29933g, this.f29928b, view, subMenuC8613m, this.f29931e);
            InterfaceC8610j.a aVar = this.f29921H;
            c8609i.f29916h = aVar;
            AbstractC21291d abstractC21291d = c8609i.f29917i;
            if (abstractC21291d != null) {
                abstractC21291d.mo11210d(aVar);
            }
            boolean zM28054w = AbstractC21291d.m28054w(subMenuC8613m);
            c8609i.f29915g = zM28054w;
            AbstractC21291d abstractC21291d2 = c8609i.f29917i;
            if (abstractC21291d2 != null) {
                abstractC21291d2.mo11219q(zM28054w);
            }
            c8609i.f29918j = this.f29937l;
            this.f29937l = null;
            this.f29929c.m11235c(false);
            C21685M c21685m = this.f29934h;
            int width = c21685m.f70415f;
            int iM28350l = c21685m.m28350l();
            if ((Gravity.getAbsoluteGravity(this.f29926U, this.f29938x.getLayoutDirection()) & 7) == 5) {
                width += this.f29938x.getWidth();
            }
            if (!c8609i.m11270b()) {
                if (c8609i.f29913e != null) {
                    c8609i.m11272d(width, iM28350l, true, true);
                }
            }
            InterfaceC8610j.a aVar2 = this.f29921H;
            if (aVar2 != null) {
                aVar2.mo11261d(subMenuC8613m);
            }
            return true;
        }
        return false;
    }

    @Override // androidx.appcompat.view.menu.InterfaceC8610j
    /* JADX INFO: renamed from: h */
    public final Parcelable mo11213h() {
        return null;
    }

    @Override // androidx.appcompat.view.menu.InterfaceC8610j
    /* JADX INFO: renamed from: j */
    public final void mo11214j(boolean z10) {
        this.f29924Q = false;
        C8605e c8605e = this.f29930d;
        if (c8605e != null) {
            c8605e.notifyDataSetChanged();
        }
    }

    @Override // androidx.appcompat.view.menu.InterfaceC8610j
    /* JADX INFO: renamed from: k */
    public final boolean mo11215k() {
        return false;
    }

    @Override // p806p.InterfaceC21293f
    /* JADX INFO: renamed from: o */
    public final C21679G mo11217o() {
        return this.f29934h.f70412c;
    }

    @Override // android.widget.PopupWindow.OnDismissListener
    public final void onDismiss() {
        this.f29923M = true;
        this.f29929c.m11235c(true);
        ViewTreeObserver viewTreeObserver = this.f29922L;
        if (viewTreeObserver != null) {
            if (!viewTreeObserver.isAlive()) {
                this.f29922L = this.f29939y.getViewTreeObserver();
            }
            this.f29922L.removeGlobalOnLayoutListener(this.f29935j);
            this.f29922L = null;
        }
        this.f29939y.removeOnAttachStateChangeListener(this.f29936k);
        C8609i.a aVar = this.f29937l;
        if (aVar != null) {
            aVar.onDismiss();
        }
    }

    @Override // android.view.View.OnKeyListener
    public final boolean onKey(View view, int i10, KeyEvent keyEvent) {
        if (keyEvent.getAction() != 1 || i10 != 82) {
            return false;
        }
        dismiss();
        return true;
    }

    @Override // p806p.AbstractC21291d
    /* JADX INFO: renamed from: p */
    public final void mo11218p(View view) {
        this.f29938x = view;
    }

    @Override // p806p.AbstractC21291d
    /* JADX INFO: renamed from: q */
    public final void mo11219q(boolean z10) {
        this.f29930d.f29847c = z10;
    }

    @Override // p806p.AbstractC21291d
    /* JADX INFO: renamed from: r */
    public final void mo11220r(int i10) {
        this.f29926U = i10;
    }

    @Override // p806p.AbstractC21291d
    /* JADX INFO: renamed from: s */
    public final void mo11221s(int i10) {
        this.f29934h.f70415f = i10;
    }

    @Override // p806p.AbstractC21291d
    /* JADX INFO: renamed from: t */
    public final void mo11222t(PopupWindow.OnDismissListener onDismissListener) {
        this.f29937l = (C8609i.a) onDismissListener;
    }

    @Override // p806p.AbstractC21291d
    /* JADX INFO: renamed from: u */
    public final void mo11223u(boolean z10) {
        this.f29927V = z10;
    }

    @Override // p806p.AbstractC21291d
    /* JADX INFO: renamed from: v */
    public final void mo11224v(int i10) {
        this.f29934h.m28349i(i10);
    }

    /* JADX INFO: renamed from: androidx.appcompat.view.menu.l$b */
    /* JADX INFO: compiled from: MusicApp */
    public class b implements View.OnAttachStateChangeListener {
        public b() {
        }

        @Override // android.view.View.OnAttachStateChangeListener
        public final void onViewDetachedFromWindow(View view) {
            ViewOnKeyListenerC8612l viewOnKeyListenerC8612l = ViewOnKeyListenerC8612l.this;
            ViewTreeObserver viewTreeObserver = viewOnKeyListenerC8612l.f29922L;
            if (viewTreeObserver != null) {
                if (!viewTreeObserver.isAlive()) {
                    viewOnKeyListenerC8612l.f29922L = view.getViewTreeObserver();
                }
                viewOnKeyListenerC8612l.f29922L.removeGlobalOnLayoutListener(viewOnKeyListenerC8612l.f29935j);
            }
            view.removeOnAttachStateChangeListener(this);
        }

        @Override // android.view.View.OnAttachStateChangeListener
        public final void onViewAttachedToWindow(View view) {
        }
    }

    @Override // androidx.appcompat.view.menu.InterfaceC8610j
    /* JADX INFO: renamed from: f */
    public final void mo11211f(Parcelable parcelable) {
    }

    @Override // p806p.AbstractC21291d
    /* JADX INFO: renamed from: m */
    public final void mo11216m(C8606f c8606f) {
    }
}
