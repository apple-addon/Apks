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
import p330q.G;
import p330q.M;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final class l extends p310p.d implements PopupWindow.OnDismissListener, View.OnKeyListener {

    /* JADX INFO: renamed from: H, reason: collision with root package name */
    public j.a f29494H;

    /* JADX INFO: renamed from: L, reason: collision with root package name */
    public ViewTreeObserver f29495L;

    /* JADX INFO: renamed from: M, reason: collision with root package name */
    public boolean f29496M;

    /* JADX INFO: renamed from: Q, reason: collision with root package name */
    public boolean f29497Q;

    /* JADX INFO: renamed from: T, reason: collision with root package name */
    public int f29498T;

    /* JADX INFO: renamed from: V, reason: collision with root package name */
    public boolean f29500V;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final Context f29501b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final f f29502c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final e f29503d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final boolean f29504e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final int f29505f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final int f29506g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final M f29507h;
    public i.a l;

    /* JADX INFO: renamed from: x, reason: collision with root package name */
    public View f29510x;

    /* JADX INFO: renamed from: y, reason: collision with root package name */
    public View f29511y;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public final a f29508j = new a();

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public final b f29509k = new b();

    /* JADX INFO: renamed from: U, reason: collision with root package name */
    public int f29499U = 0;

    /* JADX INFO: compiled from: MusicApp */
    public class a implements ViewTreeObserver.OnGlobalLayoutListener {
        public a() {
        }

        @Override // android.view.ViewTreeObserver.OnGlobalLayoutListener
        public final void onGlobalLayout() {
            l lVar = l.this;
            if (lVar.b()) {
                M m10 = lVar.f29507h;
                if (m10.f68716a0) {
                    return;
                }
                View view = lVar.f29511y;
                if (view == null || !view.isShown()) {
                    lVar.dismiss();
                } else {
                    m10.a();
                }
            }
        }
    }

    public l(int i10, Context context, View view, f fVar, boolean z10) {
        this.f29501b = context;
        this.f29502c = fVar;
        this.f29504e = z10;
        this.f29503d = new e(fVar, LayoutInflater.from(context), z10, R.layout.abc_popup_menu_item_layout);
        this.f29506g = i10;
        Resources resources = context.getResources();
        this.f29505f = Math.max(resources.getDisplayMetrics().widthPixels / 2, resources.getDimensionPixelSize(R.dimen.abc_config_prefDialogWidth));
        this.f29510x = view;
        this.f29507h = new M(context, null, i10);
        fVar.b(this, context);
    }

    @Override // p310p.f
    public final void a() {
        View view;
        if (b()) {
            return;
        }
        if (this.f29496M || (view = this.f29510x) == null) {
            throw new IllegalStateException("StandardMenuPopup cannot be used without an anchor");
        }
        this.f29511y = view;
        M m10 = this.f29507h;
        m10.f68718b0.setOnDismissListener(this);
        m10.f68706M = this;
        m10.f68716a0 = true;
        m10.f68718b0.setFocusable(true);
        View view2 = this.f29511y;
        boolean z10 = this.f29495L == null;
        ViewTreeObserver viewTreeObserver = view2.getViewTreeObserver();
        this.f29495L = viewTreeObserver;
        if (z10) {
            viewTreeObserver.addOnGlobalLayoutListener(this.f29508j);
        }
        view2.addOnAttachStateChangeListener(this.f29509k);
        m10.f68705L = view2;
        m10.f68727x = this.f29499U;
        boolean z11 = this.f29497Q;
        Context context = this.f29501b;
        e eVar = this.f29503d;
        if (!z11) {
            this.f29498T = p310p.d.n(eVar, context, this.f29505f);
            this.f29497Q = true;
        }
        m10.r(this.f29498T);
        m10.f68718b0.setInputMethodMode(2);
        Rect rect = this.f67486a;
        m10.f68714Z = rect != null ? new Rect(rect) : null;
        m10.a();
        G g10 = m10.f68719c;
        g10.setOnKeyListener(this);
        if (this.f29500V) {
            f fVar = this.f29502c;
            if (fVar.f29440m != null) {
                FrameLayout frameLayout = (FrameLayout) LayoutInflater.from(context).inflate(R.layout.abc_popup_menu_header_item_layout, (ViewGroup) g10, false);
                TextView textView = (TextView) frameLayout.findViewById(android.R.id.title);
                if (textView != null) {
                    textView.setText(fVar.f29440m);
                }
                frameLayout.setEnabled(false);
                g10.addHeaderView(frameLayout, null, false);
            }
        }
        m10.n(eVar);
        m10.a();
    }

    @Override // p310p.f
    public final boolean b() {
        return !this.f29496M && this.f29507h.f68718b0.isShowing();
    }

    @Override // androidx.appcompat.view.menu.j
    public final void c(f fVar, boolean z10) {
        if (fVar != this.f29502c) {
            return;
        }
        dismiss();
        j.a aVar = this.f29494H;
        if (aVar != null) {
            aVar.c(fVar, z10);
        }
    }

    @Override // androidx.appcompat.view.menu.j
    public final void d(j.a aVar) {
        this.f29494H = aVar;
    }

    @Override // p310p.f
    public final void dismiss() {
        if (b()) {
            this.f29507h.dismiss();
        }
    }

    @Override // androidx.appcompat.view.menu.j
    public final boolean g(m mVar) {
        if (mVar.hasVisibleItems()) {
            View view = this.f29511y;
            i iVar = new i(this.f29506g, this.f29501b, view, mVar, this.f29504e);
            j.a aVar = this.f29494H;
            iVar.f29489h = aVar;
            p310p.d dVar = iVar.f29490i;
            if (dVar != null) {
                dVar.d(aVar);
            }
            boolean zW = p310p.d.w(mVar);
            iVar.f29488g = zW;
            p310p.d dVar2 = iVar.f29490i;
            if (dVar2 != null) {
                dVar2.q(zW);
            }
            iVar.f29491j = this.l;
            this.l = null;
            this.f29502c.c(false);
            M m10 = this.f29507h;
            int width = m10.f68722f;
            int iL = m10.l();
            if ((Gravity.getAbsoluteGravity(this.f29499U, this.f29510x.getLayoutDirection()) & 7) == 5) {
                width += this.f29510x.getWidth();
            }
            if (!iVar.b()) {
                if (iVar.f29486e != null) {
                    iVar.d(width, iL, true, true);
                }
            }
            j.a aVar2 = this.f29494H;
            if (aVar2 != null) {
                aVar2.d(mVar);
            }
            return true;
        }
        return false;
    }

    @Override // androidx.appcompat.view.menu.j
    public final Parcelable h() {
        return null;
    }

    @Override // androidx.appcompat.view.menu.j
    public final void j(boolean z10) {
        this.f29497Q = false;
        e eVar = this.f29503d;
        if (eVar != null) {
            eVar.notifyDataSetChanged();
        }
    }

    @Override // androidx.appcompat.view.menu.j
    public final boolean k() {
        return false;
    }

    @Override // p310p.f
    public final G o() {
        return this.f29507h.f68719c;
    }

    @Override // android.widget.PopupWindow.OnDismissListener
    public final void onDismiss() {
        this.f29496M = true;
        this.f29502c.c(true);
        ViewTreeObserver viewTreeObserver = this.f29495L;
        if (viewTreeObserver != null) {
            if (!viewTreeObserver.isAlive()) {
                this.f29495L = this.f29511y.getViewTreeObserver();
            }
            this.f29495L.removeGlobalOnLayoutListener(this.f29508j);
            this.f29495L = null;
        }
        this.f29511y.removeOnAttachStateChangeListener(this.f29509k);
        i.a aVar = this.l;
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

    @Override // p310p.d
    public final void p(View view) {
        this.f29510x = view;
    }

    @Override // p310p.d
    public final void q(boolean z10) {
        this.f29503d.f29424c = z10;
    }

    @Override // p310p.d
    public final void r(int i10) {
        this.f29499U = i10;
    }

    @Override // p310p.d
    public final void s(int i10) {
        this.f29507h.f68722f = i10;
    }

    @Override // p310p.d
    public final void t(PopupWindow.OnDismissListener onDismissListener) {
        this.l = (i.a) onDismissListener;
    }

    @Override // p310p.d
    public final void u(boolean z10) {
        this.f29500V = z10;
    }

    @Override // p310p.d
    public final void v(int i10) {
        this.f29507h.i(i10);
    }

    /* JADX INFO: compiled from: MusicApp */
    public class b implements View.OnAttachStateChangeListener {
        public b() {
        }

        @Override // android.view.View.OnAttachStateChangeListener
        public final void onViewDetachedFromWindow(View view) {
            l lVar = l.this;
            ViewTreeObserver viewTreeObserver = lVar.f29495L;
            if (viewTreeObserver != null) {
                if (!viewTreeObserver.isAlive()) {
                    lVar.f29495L = view.getViewTreeObserver();
                }
                lVar.f29495L.removeGlobalOnLayoutListener(lVar.f29508j);
            }
            view.removeOnAttachStateChangeListener(this);
        }

        @Override // android.view.View.OnAttachStateChangeListener
        public final void onViewAttachedToWindow(View view) {
        }
    }

    @Override // androidx.appcompat.view.menu.j
    public final void f(Parcelable parcelable) {
    }

    @Override // p310p.d
    public final void m(f fVar) {
    }
}
