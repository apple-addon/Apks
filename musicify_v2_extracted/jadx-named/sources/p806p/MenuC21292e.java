package p806p;

import android.content.ComponentName;
import android.content.Context;
import android.content.Intent;
import android.view.KeyEvent;
import android.view.Menu;
import android.view.MenuItem;
import android.view.SubMenu;
import p108F.C1202b0;
import p809p2.InterfaceMenuC21506a;
import p809p2.InterfaceMenuItemC21507b;

/* JADX INFO: renamed from: p.e */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public class MenuC21292e extends AbstractC21289b implements Menu {

    /* JADX INFO: renamed from: d */
    public final InterfaceMenuC21506a f69167d;

    public MenuC21292e(Context context, InterfaceMenuC21506a interfaceMenuC21506a) {
        super(context);
        if (interfaceMenuC21506a == null) {
            throw new IllegalArgumentException("Wrapped Object can not be null.");
        }
        this.f69167d = interfaceMenuC21506a;
    }

    @Override // android.view.Menu
    public final MenuItem add(CharSequence charSequence) {
        return m28051m(this.f69167d.add(charSequence));
    }

    @Override // android.view.Menu
    public final int addIntentOptions(int i10, int i11, int i12, ComponentName componentName, Intent[] intentArr, Intent intent, int i13, MenuItem[] menuItemArr) {
        MenuItem[] menuItemArr2 = menuItemArr != null ? new MenuItem[menuItemArr.length] : null;
        int iAddIntentOptions = this.f69167d.addIntentOptions(i10, i11, i12, componentName, intentArr, intent, i13, menuItemArr2);
        if (menuItemArr2 != null) {
            int length = menuItemArr2.length;
            for (int i14 = 0; i14 < length; i14++) {
                menuItemArr[i14] = m28051m(menuItemArr2[i14]);
            }
        }
        return iAddIntentOptions;
    }

    @Override // android.view.Menu
    public final SubMenu addSubMenu(CharSequence charSequence) {
        return m28052n(this.f69167d.addSubMenu(charSequence));
    }

    @Override // p806p.AbstractC21289b, android.view.Menu
    public final void clear() {
        C1202b0 c1202b0 = (C1202b0) this.f69154b;
        if (c1202b0 != null) {
            c1202b0.clear();
        }
        C1202b0 c1202b1 = (C1202b0) this.f69155c;
        if (c1202b1 != null) {
            c1202b1.clear();
        }
        this.f69167d.clear();
    }

    @Override // android.view.Menu
    public final void close() {
        this.f69167d.close();
    }

    @Override // android.view.Menu
    public final MenuItem findItem(int i10) {
        return m28051m(this.f69167d.findItem(i10));
    }

    @Override // android.view.Menu
    public final MenuItem getItem(int i10) {
        return m28051m(this.f69167d.getItem(i10));
    }

    @Override // android.view.Menu
    public final boolean hasVisibleItems() {
        return this.f69167d.hasVisibleItems();
    }

    @Override // android.view.Menu
    public final boolean isShortcutKey(int i10, KeyEvent keyEvent) {
        return this.f69167d.isShortcutKey(i10, keyEvent);
    }

    @Override // android.view.Menu
    public final boolean performIdentifierAction(int i10, int i11) {
        return this.f69167d.performIdentifierAction(i10, i11);
    }

    @Override // android.view.Menu
    public final boolean performShortcut(int i10, KeyEvent keyEvent, int i11) {
        return this.f69167d.performShortcut(i10, keyEvent, i11);
    }

    @Override // android.view.Menu
    public final void removeGroup(int i10) {
        if (((C1202b0) this.f69154b) != null) {
            int i11 = 0;
            while (true) {
                C1202b0 c1202b0 = (C1202b0) this.f69154b;
                if (i11 >= c1202b0.f3600c) {
                    break;
                }
                if (((InterfaceMenuItemC21507b) c1202b0.m2095h(i11)).getGroupId() == i10) {
                    ((C1202b0) this.f69154b).mo2097j(i11);
                    i11--;
                }
                i11++;
            }
        }
        this.f69167d.removeGroup(i10);
    }

    @Override // android.view.Menu
    public final void removeItem(int i10) {
        if (((C1202b0) this.f69154b) != null) {
            int i11 = 0;
            while (true) {
                C1202b0 c1202b0 = (C1202b0) this.f69154b;
                if (i11 >= c1202b0.f3600c) {
                    break;
                }
                if (((InterfaceMenuItemC21507b) c1202b0.m2095h(i11)).getItemId() == i10) {
                    ((C1202b0) this.f69154b).mo2097j(i11);
                    break;
                }
                i11++;
            }
        }
        this.f69167d.removeItem(i10);
    }

    @Override // android.view.Menu
    public final void setGroupCheckable(int i10, boolean z10, boolean z11) {
        this.f69167d.setGroupCheckable(i10, z10, z11);
    }

    @Override // android.view.Menu
    public final void setGroupEnabled(int i10, boolean z10) {
        this.f69167d.setGroupEnabled(i10, z10);
    }

    @Override // android.view.Menu
    public final void setGroupVisible(int i10, boolean z10) {
        this.f69167d.setGroupVisible(i10, z10);
    }

    @Override // android.view.Menu
    public final void setQwertyMode(boolean z10) {
        this.f69167d.setQwertyMode(z10);
    }

    @Override // android.view.Menu
    public final int size() {
        return this.f69167d.size();
    }

    @Override // android.view.Menu
    public final MenuItem add(int i10) {
        return m28051m(this.f69167d.add(i10));
    }

    @Override // android.view.Menu
    public final SubMenu addSubMenu(int i10) {
        return m28052n(this.f69167d.addSubMenu(i10));
    }

    @Override // android.view.Menu
    public final MenuItem add(int i10, int i11, int i12, CharSequence charSequence) {
        return m28051m(this.f69167d.add(i10, i11, i12, charSequence));
    }

    @Override // android.view.Menu
    public final SubMenu addSubMenu(int i10, int i11, int i12, CharSequence charSequence) {
        return m28052n(this.f69167d.addSubMenu(i10, i11, i12, charSequence));
    }

    @Override // android.view.Menu
    public final MenuItem add(int i10, int i11, int i12, int i13) {
        return m28051m(this.f69167d.add(i10, i11, i12, i13));
    }

    @Override // android.view.Menu
    public final SubMenu addSubMenu(int i10, int i11, int i12, int i13) {
        return m28052n(this.f69167d.addSubMenu(i10, i11, i12, i13));
    }
}
