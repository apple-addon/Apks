package p806p;

import android.content.Context;
import android.view.MenuItem;
import android.view.SubMenu;
import java.util.ArrayList;
import p108F.C1202b0;
import p809p2.InterfaceMenuItemC21507b;
import p809p2.InterfaceSubMenuC21508c;
import p984z0.InterfaceC25571c;

/* JADX INFO: renamed from: p.b */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public abstract class AbstractC21289b implements InterfaceC25571c {

    /* JADX INFO: renamed from: a */
    public final Object f69153a;

    /* JADX INFO: renamed from: b */
    public Object f69154b;

    /* JADX INFO: renamed from: c */
    public Object f69155c;

    public AbstractC21289b(Context context) {
        this.f69153a = context;
    }

    @Override // p984z0.InterfaceC25571c
    /* JADX INFO: renamed from: b */
    public Object mo28048b() {
        return this.f69155c;
    }

    public void clear() {
        ((ArrayList) this.f69154b).clear();
        this.f69155c = this.f69153a;
        mo10100o();
    }

    @Override // p984z0.InterfaceC25571c
    /* JADX INFO: renamed from: j */
    public void mo28049j(Object obj) {
        ((ArrayList) this.f69154b).add(this.f69155c);
        this.f69155c = obj;
    }

    @Override // p984z0.InterfaceC25571c
    /* JADX INFO: renamed from: l */
    public void mo28050l() {
        ArrayList arrayList = (ArrayList) this.f69154b;
        this.f69155c = arrayList.remove(arrayList.size() - 1);
    }

    /* JADX INFO: renamed from: m */
    public MenuItem m28051m(MenuItem menuItem) {
        if (!(menuItem instanceof InterfaceMenuItemC21507b)) {
            return menuItem;
        }
        InterfaceMenuItemC21507b interfaceMenuItemC21507b = (InterfaceMenuItemC21507b) menuItem;
        if (((C1202b0) this.f69154b) == null) {
            this.f69154b = new C1202b0();
        }
        MenuItem menuItem2 = (MenuItem) ((C1202b0) this.f69154b).get(interfaceMenuItemC21507b);
        if (menuItem2 != null) {
            return menuItem2;
        }
        MenuItemC21290c menuItemC21290c = new MenuItemC21290c((Context) this.f69153a, interfaceMenuItemC21507b);
        ((C1202b0) this.f69154b).put(interfaceMenuItemC21507b, menuItemC21290c);
        return menuItemC21290c;
    }

    /* JADX INFO: renamed from: n */
    public SubMenu m28052n(SubMenu subMenu) {
        if (!(subMenu instanceof InterfaceSubMenuC21508c)) {
            return subMenu;
        }
        InterfaceSubMenuC21508c interfaceSubMenuC21508c = (InterfaceSubMenuC21508c) subMenu;
        if (((C1202b0) this.f69155c) == null) {
            this.f69155c = new C1202b0();
        }
        SubMenu subMenu2 = (SubMenu) ((C1202b0) this.f69155c).get(interfaceSubMenuC21508c);
        if (subMenu2 != null) {
            return subMenu2;
        }
        SubMenuC21294g subMenuC21294g = new SubMenuC21294g((Context) this.f69153a, interfaceSubMenuC21508c);
        ((C1202b0) this.f69155c).put(interfaceSubMenuC21508c, subMenuC21294g);
        return subMenuC21294g;
    }

    /* JADX INFO: renamed from: o */
    public abstract void mo10100o();

    public AbstractC21289b(Object obj) {
        this.f69153a = obj;
        this.f69154b = new ArrayList();
        this.f69155c = obj;
    }
}
