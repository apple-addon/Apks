package p310p;

import F.b0;
import android.content.Context;
import android.view.MenuItem;
import android.view.SubMenu;
import java.util.ArrayList;
import p313p2.c;
import p506z0.InterfaceC6959c;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public abstract class b implements InterfaceC6959c {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final Object f67473a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public Object f67474b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public Object f67475c;

    public b(Context context) {
        this.f67473a = context;
    }

    @Override // p506z0.InterfaceC6959c
    public Object b() {
        return this.f67475c;
    }

    public void clear() {
        ((ArrayList) this.f67474b).clear();
        this.f67475c = this.f67473a;
        o();
    }

    @Override // p506z0.InterfaceC6959c
    public void j(Object obj) {
        ((ArrayList) this.f67474b).add(this.f67475c);
        this.f67475c = obj;
    }

    @Override // p506z0.InterfaceC6959c
    public void l() {
        ArrayList arrayList = (ArrayList) this.f67474b;
        this.f67475c = arrayList.remove(arrayList.size() - 1);
    }

    public MenuItem m(MenuItem menuItem) {
        if (!(menuItem instanceof p313p2.b)) {
            return menuItem;
        }
        p313p2.b bVar = (p313p2.b) menuItem;
        if (((b0) this.f67474b) == null) {
            this.f67474b = new b0();
        }
        MenuItem menuItem2 = (MenuItem) ((b0) this.f67474b).get(bVar);
        if (menuItem2 != null) {
            return menuItem2;
        }
        c cVar = new c((Context) this.f67473a, bVar);
        ((b0) this.f67474b).put(bVar, cVar);
        return cVar;
    }

    public SubMenu n(SubMenu subMenu) {
        if (!(subMenu instanceof c)) {
            return subMenu;
        }
        c cVar = (c) subMenu;
        if (((b0) this.f67475c) == null) {
            this.f67475c = new b0();
        }
        SubMenu subMenu2 = (SubMenu) ((b0) this.f67475c).get(cVar);
        if (subMenu2 != null) {
            return subMenu2;
        }
        g gVar = new g((Context) this.f67473a, cVar);
        ((b0) this.f67475c).put(cVar, gVar);
        return gVar;
    }

    public abstract void o();

    public b(Object obj) {
        this.f67473a = obj;
        this.f67474b = new ArrayList();
        this.f67475c = obj;
    }
}
