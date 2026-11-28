package p212k;

import android.content.Context;
import android.view.KeyCharacterMap;
import android.view.KeyEvent;
import android.view.Menu;
import android.view.MenuItem;
import android.view.View;
import android.view.Window;
import androidx.appcompat.view.menu.f;
import androidx.appcompat.view.menu.j;
import androidx.appcompat.widget.ActionMenuView;
import androidx.appcompat.widget.Toolbar;
import java.util.ArrayList;
import java.util.WeakHashMap;
import p468x2.E;
import p468x2.Q;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final class v extends p212k.a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final androidx.appcompat.widget.c f61673a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final Window.Callback f61674b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final e f61675c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public boolean f61676d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public boolean f61677e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public boolean f61678f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final ArrayList<k.a.b> f61679g = new ArrayList<>();

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final a f61680h = new a();

    /* JADX INFO: compiled from: MusicApp */
    public class a implements Runnable {
        public a() {
        }

        @Override // java.lang.Runnable
        public final void run() {
            v vVar = v.this;
            Window.Callback callback = vVar.f61674b;
            Menu menuY = vVar.y();
            f fVar = menuY instanceof f ? (f) menuY : null;
            if (fVar != null) {
                fVar.y();
            }
            try {
                menuY.clear();
                if (!callback.onCreatePanelMenu(0, menuY) || !callback.onPreparePanel(0, null, menuY)) {
                    menuY.clear();
                }
            } finally {
                if (fVar != null) {
                    fVar.x();
                }
            }
        }
    }

    /* JADX INFO: compiled from: MusicApp */
    public class b implements Toolbar.h {
        public b() {
        }
    }

    /* JADX INFO: compiled from: MusicApp */
    public final class c implements j.a {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public boolean f61683a;

        public c() {
        }

        @Override // androidx.appcompat.view.menu.j.a
        public final void c(f fVar, boolean z10) {
            if (this.f61683a) {
                return;
            }
            this.f61683a = true;
            v vVar = v.this;
            vVar.f61673a.m();
            vVar.f61674b.onPanelClosed(108, fVar);
            this.f61683a = false;
        }

        @Override // androidx.appcompat.view.menu.j.a
        public final boolean d(f fVar) {
            v.this.f61674b.onMenuOpened(108, fVar);
            return true;
        }
    }

    /* JADX INFO: compiled from: MusicApp */
    public final class d implements f.a {
        public d() {
        }

        @Override // androidx.appcompat.view.menu.f.a
        public final boolean a(f fVar, MenuItem menuItem) {
            return false;
        }

        @Override // androidx.appcompat.view.menu.f.a
        public final void b(f fVar) {
            androidx.appcompat.widget.a aVar;
            v vVar = v.this;
            ActionMenuView actionMenuView = vVar.f61673a.f29828a.f29739a;
            boolean z10 = (actionMenuView == null || (aVar = actionMenuView.f29575V) == null || !aVar.m()) ? false : true;
            Window.Callback callback = vVar.f61674b;
            if (z10) {
                callback.onPanelClosed(108, fVar);
            } else if (callback.onPreparePanel(0, null, fVar)) {
                callback.onMenuOpened(108, fVar);
            }
        }
    }

    /* JADX INFO: compiled from: MusicApp */
    public class e {
        public e() {
        }
    }

    public v(Toolbar toolbar, CharSequence charSequence, Window.Callback callback) {
        b bVar = new b();
        toolbar.getClass();
        androidx.appcompat.widget.c cVar = new androidx.appcompat.widget.c(toolbar, false);
        this.f61673a = cVar;
        callback.getClass();
        this.f61674b = callback;
        cVar.f29838k = callback;
        toolbar.setOnMenuItemClickListener(bVar);
        cVar.setWindowTitle(charSequence);
        this.f61675c = new e();
    }

    @Override // p212k.a
    public final boolean a() {
        return this.f61673a.c();
    }

    @Override // p212k.a
    public final boolean b() {
        androidx.appcompat.widget.c cVar = this.f61673a;
        Toolbar.f fVar = cVar.f29828a.f29766r0;
        if (fVar == null || fVar.f29781b == null) {
            return false;
        }
        cVar.collapseActionView();
        return true;
    }

    @Override // p212k.a
    public final void c(boolean z10) {
        if (z10 == this.f61678f) {
            return;
        }
        this.f61678f = z10;
        ArrayList<k.a.b> arrayList = this.f61679g;
        int size = arrayList.size();
        for (int i10 = 0; i10 < size; i10++) {
            arrayList.get(i10).a();
        }
    }

    @Override // p212k.a
    public final int d() {
        return this.f61673a.f29829b;
    }

    @Override // p212k.a
    public final Context e() {
        return this.f61673a.f29828a.getContext();
    }

    @Override // p212k.a
    public final boolean f() {
        androidx.appcompat.widget.c cVar = this.f61673a;
        Toolbar toolbar = cVar.f29828a;
        a aVar = this.f61680h;
        toolbar.removeCallbacks(aVar);
        Toolbar toolbar2 = cVar.f29828a;
        WeakHashMap<View, Q> weakHashMap = E.f82782a;
        toolbar2.postOnAnimation(aVar);
        return true;
    }

    @Override // p212k.a
    public final void h() {
        this.f61673a.f29828a.removeCallbacks(this.f61680h);
    }

    @Override // p212k.a
    public final boolean i(int i10, KeyEvent keyEvent) {
        Menu menuY = y();
        if (menuY == null) {
            return false;
        }
        menuY.setQwertyMode(KeyCharacterMap.load(keyEvent.getDeviceId()).getKeyboardType() != 1);
        return menuY.performShortcut(i10, keyEvent, 0);
    }

    @Override // p212k.a
    public final boolean j(KeyEvent keyEvent) {
        if (keyEvent.getAction() == 1) {
            k();
        }
        return true;
    }

    @Override // p212k.a
    public final boolean k() {
        return this.f61673a.f29828a.v();
    }

    @Override // p212k.a
    public final void m(boolean z10) {
        z(z10 ? 4 : 0, 4);
    }

    @Override // p212k.a
    public final void n(boolean z10) {
        z(z10 ? 2 : 0, 2);
    }

    @Override // p212k.a
    public final void o(boolean z10) {
        z(z10 ? 8 : 0, 8);
    }

    @Override // p212k.a
    public final void p() {
        z(0, 1);
    }

    @Override // p212k.a
    public final void q(int i10) {
        this.f61673a.k(i10);
    }

    @Override // p212k.a
    public final void r(String str) {
        this.f61673a.r(str);
    }

    @Override // p212k.a
    public final void s(p250m.b bVar) {
        this.f61673a.s(bVar);
    }

    @Override // p212k.a
    public final void v() {
        this.f61673a.setTitle("");
    }

    @Override // p212k.a
    public final void w(CharSequence charSequence) {
        this.f61673a.setWindowTitle(charSequence);
    }

    public final Menu y() {
        boolean z10 = this.f61677e;
        androidx.appcompat.widget.c cVar = this.f61673a;
        if (!z10) {
            c cVar2 = new c();
            d dVar = new d();
            Toolbar toolbar = cVar.f29828a;
            toolbar.f29767s0 = cVar2;
            toolbar.f29768t0 = dVar;
            ActionMenuView actionMenuView = toolbar.f29739a;
            if (actionMenuView != null) {
                actionMenuView.f29576W = cVar2;
                actionMenuView.f29577a0 = dVar;
            }
            this.f61677e = true;
        }
        return cVar.f29828a.getMenu();
    }

    public final void z(int i10, int i11) {
        androidx.appcompat.widget.c cVar = this.f61673a;
        cVar.i((i10 & i11) | ((~i11) & cVar.f29829b));
    }

    @Override // p212k.a
    public final void g() {
    }

    @Override // p212k.a
    public final void l(boolean z10) {
    }

    @Override // p212k.a
    public final void t(boolean z10) {
    }

    @Override // p212k.a
    public final void u(boolean z10) {
    }
}
