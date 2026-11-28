package p310p;

import F.b0;
import android.content.ComponentName;
import android.content.Context;
import android.content.Intent;
import android.view.KeyEvent;
import android.view.Menu;
import android.view.MenuItem;
import android.view.SubMenu;
import p313p2.a;
import p313p2.b;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public class e extends b implements Menu {

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final a f67487d;

    public e(Context context, a aVar) {
        super(context);
        if (aVar == null) {
            throw new IllegalArgumentException("Wrapped Object can not be null.");
        }
        this.f67487d = aVar;
    }

    @Override // android.view.Menu
    public final MenuItem add(CharSequence charSequence) {
        return m(this.f67487d.add(charSequence));
    }

    @Override // android.view.Menu
    public final int addIntentOptions(int i10, int i11, int i12, ComponentName componentName, Intent[] intentArr, Intent intent, int i13, MenuItem[] menuItemArr) {
        MenuItem[] menuItemArr2 = menuItemArr != null ? new MenuItem[menuItemArr.length] : null;
        int iAddIntentOptions = this.f67487d.addIntentOptions(i10, i11, i12, componentName, intentArr, intent, i13, menuItemArr2);
        if (menuItemArr2 != null) {
            int length = menuItemArr2.length;
            for (int i14 = 0; i14 < length; i14++) {
                menuItemArr[i14] = m(menuItemArr2[i14]);
            }
        }
        return iAddIntentOptions;
    }

    @Override // android.view.Menu
    public final SubMenu addSubMenu(CharSequence charSequence) {
        return n(this.f67487d.addSubMenu(charSequence));
    }

    @Override // p310p.b, android.view.Menu
    public final void clear() {
        b0 b0Var = (b0) this.f67474b;
        if (b0Var != null) {
            b0Var.clear();
        }
        b0 b0Var2 = (b0) this.f67475c;
        if (b0Var2 != null) {
            b0Var2.clear();
        }
        this.f67487d.clear();
    }

    @Override // android.view.Menu
    public final void close() {
        this.f67487d.close();
    }

    @Override // android.view.Menu
    public final MenuItem findItem(int i10) {
        return m(this.f67487d.findItem(i10));
    }

    @Override // android.view.Menu
    public final MenuItem getItem(int i10) {
        return m(this.f67487d.getItem(i10));
    }

    @Override // android.view.Menu
    public final boolean hasVisibleItems() {
        return this.f67487d.hasVisibleItems();
    }

    @Override // android.view.Menu
    public final boolean isShortcutKey(int i10, KeyEvent keyEvent) {
        return this.f67487d.isShortcutKey(i10, keyEvent);
    }

    @Override // android.view.Menu
    public final boolean performIdentifierAction(int i10, int i11) {
        return this.f67487d.performIdentifierAction(i10, i11);
    }

    @Override // android.view.Menu
    public final boolean performShortcut(int i10, KeyEvent keyEvent, int i11) {
        return this.f67487d.performShortcut(i10, keyEvent, i11);
    }

    @Override // android.view.Menu
    public final void removeGroup(int i10) {
        if (((b0) this.f67474b) != null) {
            int i11 = 0;
            while (true) {
                b0 b0Var = (b0) this.f67474b;
                if (i11 >= b0Var.f3590c) {
                    break;
                }
                if (((b) b0Var.h(i11)).getGroupId() == i10) {
                    ((b0) this.f67474b).j(i11);
                    i11--;
                }
                i11++;
            }
        }
        this.f67487d.removeGroup(i10);
    }

    @Override // android.view.Menu
    public final void removeItem(int i10) {
        if (((b0) this.f67474b) != null) {
            int i11 = 0;
            while (true) {
                b0 b0Var = (b0) this.f67474b;
                if (i11 >= b0Var.f3590c) {
                    break;
                }
                if (((b) b0Var.h(i11)).getItemId() == i10) {
                    ((b0) this.f67474b).j(i11);
                    break;
                }
                i11++;
            }
        }
        this.f67487d.removeItem(i10);
    }

    @Override // android.view.Menu
    public final void setGroupCheckable(int i10, boolean z10, boolean z11) {
        this.f67487d.setGroupCheckable(i10, z10, z11);
    }

    @Override // android.view.Menu
    public final void setGroupEnabled(int i10, boolean z10) {
        this.f67487d.setGroupEnabled(i10, z10);
    }

    @Override // android.view.Menu
    public final void setGroupVisible(int i10, boolean z10) {
        this.f67487d.setGroupVisible(i10, z10);
    }

    @Override // android.view.Menu
    public final void setQwertyMode(boolean z10) {
        this.f67487d.setQwertyMode(z10);
    }

    @Override // android.view.Menu
    public final int size() {
        return this.f67487d.size();
    }

    @Override // android.view.Menu
    public final MenuItem add(int i10) {
        return m(this.f67487d.add(i10));
    }

    @Override // android.view.Menu
    public final SubMenu addSubMenu(int i10) {
        return n(this.f67487d.addSubMenu(i10));
    }

    @Override // android.view.Menu
    public final MenuItem add(int i10, int i11, int i12, CharSequence charSequence) {
        return m(this.f67487d.add(i10, i11, i12, charSequence));
    }

    @Override // android.view.Menu
    public final SubMenu addSubMenu(int i10, int i11, int i12, CharSequence charSequence) {
        return n(this.f67487d.addSubMenu(i10, i11, i12, charSequence));
    }

    @Override // android.view.Menu
    public final MenuItem add(int i10, int i11, int i12, int i13) {
        return m(this.f67487d.add(i10, i11, i12, i13));
    }

    @Override // android.view.Menu
    public final SubMenu addSubMenu(int i10, int i11, int i12, int i13) {
        return n(this.f67487d.addSubMenu(i10, i11, i12, i13));
    }
}
