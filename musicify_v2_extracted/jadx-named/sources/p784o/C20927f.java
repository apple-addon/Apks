package p784o;

import android.content.Context;
import android.view.ActionMode;
import android.view.Menu;
import android.view.MenuInflater;
import android.view.MenuItem;
import android.view.View;
import androidx.appcompat.view.menu.C8606f;
import java.util.ArrayList;
import p108F.C1202b0;
import p806p.MenuC21292e;
import p806p.MenuItemC21290c;
import p809p2.InterfaceMenuItemC21507b;

/* JADX INFO: renamed from: o.f */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final class C20927f extends ActionMode {

    /* JADX INFO: renamed from: a */
    public final Context f67920a;

    /* JADX INFO: renamed from: b */
    public final AbstractC20923b f67921b;

    /* JADX INFO: renamed from: o.f$a */
    /* JADX INFO: compiled from: MusicApp */
    public static class a implements AbstractC20923b.a {

        /* JADX INFO: renamed from: a */
        public final ActionMode.Callback f67922a;

        /* JADX INFO: renamed from: b */
        public final Context f67923b;

        /* JADX INFO: renamed from: c */
        public final ArrayList<C20927f> f67924c = new ArrayList<>();

        /* JADX INFO: renamed from: d */
        public final C1202b0<Menu, Menu> f67925d = new C1202b0<>();

        public a(Context context, ActionMode.Callback callback) {
            this.f67923b = context;
            this.f67922a = callback;
        }

        @Override // p784o.AbstractC20923b.a
        /* JADX INFO: renamed from: G */
        public final boolean mo18968G(AbstractC20923b abstractC20923b, C8606f c8606f) {
            C20927f c20927fM27506a = m27506a(abstractC20923b);
            C1202b0<Menu, Menu> c1202b0 = this.f67925d;
            Menu menuC21292e = c1202b0.get(c8606f);
            if (menuC21292e == null) {
                menuC21292e = new MenuC21292e(this.f67923b, c8606f);
                c1202b0.put(c8606f, menuC21292e);
            }
            return this.f67922a.onCreateActionMode(c20927fM27506a, menuC21292e);
        }

        @Override // p784o.AbstractC20923b.a
        /* JADX INFO: renamed from: M */
        public final void mo18969M(AbstractC20923b abstractC20923b) {
            this.f67922a.onDestroyActionMode(m27506a(abstractC20923b));
        }

        /* JADX INFO: renamed from: a */
        public final C20927f m27506a(AbstractC20923b abstractC20923b) {
            ArrayList<C20927f> arrayList = this.f67924c;
            int size = arrayList.size();
            for (int i10 = 0; i10 < size; i10++) {
                C20927f c20927f = arrayList.get(i10);
                if (c20927f != null && c20927f.f67921b == abstractC20923b) {
                    return c20927f;
                }
            }
            C20927f c20927f2 = new C20927f(this.f67923b, abstractC20923b);
            arrayList.add(c20927f2);
            return c20927f2;
        }

        @Override // p784o.AbstractC20923b.a
        /* JADX INFO: renamed from: x */
        public final boolean mo18976x(AbstractC20923b abstractC20923b, C8606f c8606f) {
            C20927f c20927fM27506a = m27506a(abstractC20923b);
            C1202b0<Menu, Menu> c1202b0 = this.f67925d;
            Menu menuC21292e = c1202b0.get(c8606f);
            if (menuC21292e == null) {
                menuC21292e = new MenuC21292e(this.f67923b, c8606f);
                c1202b0.put(c8606f, menuC21292e);
            }
            return this.f67922a.onPrepareActionMode(c20927fM27506a, menuC21292e);
        }

        @Override // p784o.AbstractC20923b.a
        /* JADX INFO: renamed from: z0 */
        public final boolean mo18977z0(AbstractC20923b abstractC20923b, MenuItem menuItem) {
            return this.f67922a.onActionItemClicked(m27506a(abstractC20923b), new MenuItemC21290c(this.f67923b, (InterfaceMenuItemC21507b) menuItem));
        }
    }

    public C20927f(Context context, AbstractC20923b abstractC20923b) {
        this.f67920a = context;
        this.f67921b = abstractC20923b;
    }

    @Override // android.view.ActionMode
    public final void finish() {
        this.f67921b.mo26180c();
    }

    @Override // android.view.ActionMode
    public final View getCustomView() {
        return this.f67921b.mo26181d();
    }

    @Override // android.view.ActionMode
    public final Menu getMenu() {
        return new MenuC21292e(this.f67920a, this.f67921b.mo26182e());
    }

    @Override // android.view.ActionMode
    public final MenuInflater getMenuInflater() {
        return this.f67921b.mo26183f();
    }

    @Override // android.view.ActionMode
    public final CharSequence getSubtitle() {
        return this.f67921b.mo26184g();
    }

    @Override // android.view.ActionMode
    public final Object getTag() {
        return this.f67921b.f67906a;
    }

    @Override // android.view.ActionMode
    public final CharSequence getTitle() {
        return this.f67921b.mo26185h();
    }

    @Override // android.view.ActionMode
    public final boolean getTitleOptionalHint() {
        return this.f67921b.f67907b;
    }

    @Override // android.view.ActionMode
    public final void invalidate() {
        this.f67921b.mo26186i();
    }

    @Override // android.view.ActionMode
    public final boolean isTitleOptional() {
        return this.f67921b.mo26187j();
    }

    @Override // android.view.ActionMode
    public final void setCustomView(View view) {
        this.f67921b.mo26188k(view);
    }

    @Override // android.view.ActionMode
    public final void setSubtitle(CharSequence charSequence) {
        this.f67921b.mo26190m(charSequence);
    }

    @Override // android.view.ActionMode
    public final void setTag(Object obj) {
        this.f67921b.f67906a = obj;
    }

    @Override // android.view.ActionMode
    public final void setTitle(CharSequence charSequence) {
        this.f67921b.mo26192o(charSequence);
    }

    @Override // android.view.ActionMode
    public final void setTitleOptionalHint(boolean z10) {
        this.f67921b.mo26193p(z10);
    }

    @Override // android.view.ActionMode
    public final void setSubtitle(int i10) {
        this.f67921b.mo26189l(i10);
    }

    @Override // android.view.ActionMode
    public final void setTitle(int i10) {
        this.f67921b.mo26191n(i10);
    }
}
