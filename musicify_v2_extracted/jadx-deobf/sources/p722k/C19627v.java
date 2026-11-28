package p722k;

import android.content.Context;
import android.view.KeyCharacterMap;
import android.view.KeyEvent;
import android.view.Menu;
import android.view.MenuItem;
import android.view.View;
import android.view.Window;
import androidx.appcompat.view.menu.C8606f;
import androidx.appcompat.view.menu.InterfaceC8610j;
import androidx.appcompat.widget.ActionMenuView;
import androidx.appcompat.widget.C8657a;
import androidx.appcompat.widget.C8659c;
import androidx.appcompat.widget.Toolbar;
import java.util.ArrayList;
import java.util.WeakHashMap;
import p755m.C20419b;
import p943x2.C24861E;
import p943x2.C24873Q;

/* JADX INFO: renamed from: k.v */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final class C19627v extends AbstractC19606a {

    /* JADX INFO: renamed from: a */
    public final C8659c f63273a;

    /* JADX INFO: renamed from: b */
    public final Window.Callback f63274b;

    /* JADX INFO: renamed from: c */
    public final e f63275c;

    /* JADX INFO: renamed from: d */
    public boolean f63276d;

    /* JADX INFO: renamed from: e */
    public boolean f63277e;

    /* JADX INFO: renamed from: f */
    public boolean f63278f;

    /* JADX INFO: renamed from: g */
    public final ArrayList<AbstractC19606a.b> f63279g = new ArrayList<>();

    /* JADX INFO: renamed from: h */
    public final a f63280h = new a();

    /* JADX INFO: renamed from: k.v$a */
    /* JADX INFO: compiled from: MusicApp */
    public class a implements Runnable {
        public a() {
        }

        @Override // java.lang.Runnable
        public final void run() {
            C19627v c19627v = C19627v.this;
            Window.Callback callback = c19627v.f63274b;
            Menu menuM26172y = c19627v.m26172y();
            C8606f c8606f = menuM26172y instanceof C8606f ? (C8606f) menuM26172y : null;
            if (c8606f != null) {
                c8606f.m11257y();
            }
            try {
                menuM26172y.clear();
                if (!callback.onCreatePanelMenu(0, menuM26172y) || !callback.onPreparePanel(0, null, menuM26172y)) {
                    menuM26172y.clear();
                }
            } finally {
                if (c8606f != null) {
                    c8606f.m11256x();
                }
            }
        }
    }

    /* JADX INFO: renamed from: k.v$b */
    /* JADX INFO: compiled from: MusicApp */
    public class b implements Toolbar.InterfaceC8654h {
        public b() {
        }
    }

    /* JADX INFO: renamed from: k.v$c */
    /* JADX INFO: compiled from: MusicApp */
    public final class c implements InterfaceC8610j.a {

        /* JADX INFO: renamed from: a */
        public boolean f63283a;

        public c() {
        }

        @Override // androidx.appcompat.view.menu.InterfaceC8610j.a
        /* JADX INFO: renamed from: c */
        public final void mo11260c(C8606f c8606f, boolean z10) {
            if (this.f63283a) {
                return;
            }
            this.f63283a = true;
            C19627v c19627v = C19627v.this;
            c19627v.f63273a.mo11370m();
            c19627v.f63274b.onPanelClosed(108, c8606f);
            this.f63283a = false;
        }

        @Override // androidx.appcompat.view.menu.InterfaceC8610j.a
        /* JADX INFO: renamed from: d */
        public final boolean mo11261d(C8606f c8606f) {
            C19627v.this.f63274b.onMenuOpened(108, c8606f);
            return true;
        }
    }

    /* JADX INFO: renamed from: k.v$d */
    /* JADX INFO: compiled from: MusicApp */
    public final class d implements C8606f.a {
        public d() {
        }

        @Override // androidx.appcompat.view.menu.C8606f.a
        /* JADX INFO: renamed from: a */
        public final boolean mo11258a(C8606f c8606f, MenuItem menuItem) {
            return false;
        }

        @Override // androidx.appcompat.view.menu.C8606f.a
        /* JADX INFO: renamed from: b */
        public final void mo11259b(C8606f c8606f) {
            C8657a c8657a;
            C19627v c19627v = C19627v.this;
            ActionMenuView actionMenuView = c19627v.f63273a.f30264a.f30171a;
            boolean z10 = (actionMenuView == null || (c8657a = actionMenuView.f30005V) == null || !c8657a.m11353m()) ? false : true;
            Window.Callback callback = c19627v.f63274b;
            if (z10) {
                callback.onPanelClosed(108, c8606f);
            } else if (callback.onPreparePanel(0, null, c8606f)) {
                callback.onMenuOpened(108, c8606f);
            }
        }
    }

    /* JADX INFO: renamed from: k.v$e */
    /* JADX INFO: compiled from: MusicApp */
    public class e {
        public e() {
        }
    }

    public C19627v(Toolbar toolbar, CharSequence charSequence, Window.Callback callback) {
        b bVar = new b();
        toolbar.getClass();
        C8659c c8659c = new C8659c(toolbar, false);
        this.f63273a = c8659c;
        callback.getClass();
        this.f63274b = callback;
        c8659c.f30274k = callback;
        toolbar.setOnMenuItemClickListener(bVar);
        c8659c.setWindowTitle(charSequence);
        this.f63275c = new e();
    }

    @Override // p722k.AbstractC19606a
    /* JADX INFO: renamed from: a */
    public final boolean mo26071a() {
        return this.f63273a.mo11360c();
    }

    @Override // p722k.AbstractC19606a
    /* JADX INFO: renamed from: b */
    public final boolean mo26072b() {
        C8659c c8659c = this.f63273a;
        Toolbar.C8652f c8652f = c8659c.f30264a.f30199r0;
        if (c8652f == null || c8652f.f30214b == null) {
            return false;
        }
        c8659c.collapseActionView();
        return true;
    }

    @Override // p722k.AbstractC19606a
    /* JADX INFO: renamed from: c */
    public final void mo26073c(boolean z10) {
        if (z10 == this.f63278f) {
            return;
        }
        this.f63278f = z10;
        ArrayList<AbstractC19606a.b> arrayList = this.f63279g;
        int size = arrayList.size();
        for (int i10 = 0; i10 < size; i10++) {
            arrayList.get(i10).m26095a();
        }
    }

    @Override // p722k.AbstractC19606a
    /* JADX INFO: renamed from: d */
    public final int mo26074d() {
        return this.f63273a.f30265b;
    }

    @Override // p722k.AbstractC19606a
    /* JADX INFO: renamed from: e */
    public final Context mo26075e() {
        return this.f63273a.f30264a.getContext();
    }

    @Override // p722k.AbstractC19606a
    /* JADX INFO: renamed from: f */
    public final boolean mo26076f() {
        C8659c c8659c = this.f63273a;
        Toolbar toolbar = c8659c.f30264a;
        a aVar = this.f63280h;
        toolbar.removeCallbacks(aVar);
        Toolbar toolbar2 = c8659c.f30264a;
        WeakHashMap<View, C24873Q> weakHashMap = C24861E.f84630a;
        toolbar2.postOnAnimation(aVar);
        return true;
    }

    @Override // p722k.AbstractC19606a
    /* JADX INFO: renamed from: h */
    public final void mo26078h() {
        this.f63273a.f30264a.removeCallbacks(this.f63280h);
    }

    @Override // p722k.AbstractC19606a
    /* JADX INFO: renamed from: i */
    public final boolean mo26079i(int i10, KeyEvent keyEvent) {
        Menu menuM26172y = m26172y();
        if (menuM26172y == null) {
            return false;
        }
        menuM26172y.setQwertyMode(KeyCharacterMap.load(keyEvent.getDeviceId()).getKeyboardType() != 1);
        return menuM26172y.performShortcut(i10, keyEvent, 0);
    }

    @Override // p722k.AbstractC19606a
    /* JADX INFO: renamed from: j */
    public final boolean mo26080j(KeyEvent keyEvent) {
        if (keyEvent.getAction() == 1) {
            mo26081k();
        }
        return true;
    }

    @Override // p722k.AbstractC19606a
    /* JADX INFO: renamed from: k */
    public final boolean mo26081k() {
        return this.f63273a.f30264a.m11343v();
    }

    @Override // p722k.AbstractC19606a
    /* JADX INFO: renamed from: m */
    public final void mo26083m(boolean z10) {
        m26173z(z10 ? 4 : 0, 4);
    }

    @Override // p722k.AbstractC19606a
    /* JADX INFO: renamed from: n */
    public final void mo26084n(boolean z10) {
        m26173z(z10 ? 2 : 0, 2);
    }

    @Override // p722k.AbstractC19606a
    /* JADX INFO: renamed from: o */
    public final void mo26085o(boolean z10) {
        m26173z(z10 ? 8 : 0, 8);
    }

    @Override // p722k.AbstractC19606a
    /* JADX INFO: renamed from: p */
    public final void mo26086p() {
        m26173z(0, 1);
    }

    @Override // p722k.AbstractC19606a
    /* JADX INFO: renamed from: q */
    public final void mo26087q(int i10) {
        this.f63273a.mo11368k(i10);
    }

    @Override // p722k.AbstractC19606a
    /* JADX INFO: renamed from: r */
    public final void mo26088r(String str) {
        this.f63273a.mo11375r(str);
    }

    @Override // p722k.AbstractC19606a
    /* JADX INFO: renamed from: s */
    public final void mo26089s(C20419b c20419b) {
        this.f63273a.mo11376s(c20419b);
    }

    @Override // p722k.AbstractC19606a
    /* JADX INFO: renamed from: v */
    public final void mo26092v() {
        this.f63273a.setTitle("");
    }

    @Override // p722k.AbstractC19606a
    /* JADX INFO: renamed from: w */
    public final void mo26093w(CharSequence charSequence) {
        this.f63273a.setWindowTitle(charSequence);
    }

    /* JADX INFO: renamed from: y */
    public final Menu m26172y() {
        boolean z10 = this.f63277e;
        C8659c c8659c = this.f63273a;
        if (!z10) {
            c cVar = new c();
            d dVar = new d();
            Toolbar toolbar = c8659c.f30264a;
            toolbar.f30200s0 = cVar;
            toolbar.f30201t0 = dVar;
            ActionMenuView actionMenuView = toolbar.f30171a;
            if (actionMenuView != null) {
                actionMenuView.f30006W = cVar;
                actionMenuView.f30007a0 = dVar;
            }
            this.f63277e = true;
        }
        return c8659c.f30264a.getMenu();
    }

    /* JADX INFO: renamed from: z */
    public final void m26173z(int i10, int i11) {
        C8659c c8659c = this.f63273a;
        c8659c.mo11366i((i10 & i11) | ((~i11) & c8659c.f30265b));
    }

    @Override // p722k.AbstractC19606a
    /* JADX INFO: renamed from: g */
    public final void mo26077g() {
    }

    @Override // p722k.AbstractC19606a
    /* JADX INFO: renamed from: l */
    public final void mo26082l(boolean z10) {
    }

    @Override // p722k.AbstractC19606a
    /* JADX INFO: renamed from: t */
    public final void mo26090t(boolean z10) {
    }

    @Override // p722k.AbstractC19606a
    /* JADX INFO: renamed from: u */
    public final void mo26091u(boolean z10) {
    }
}
