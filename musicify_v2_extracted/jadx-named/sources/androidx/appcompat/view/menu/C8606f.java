package androidx.appcompat.view.menu;

import android.content.ActivityNotFoundException;
import android.content.ComponentName;
import android.content.Context;
import android.content.Intent;
import android.content.pm.ActivityInfo;
import android.content.pm.PackageManager;
import android.content.pm.ResolveInfo;
import android.content.res.Resources;
import android.graphics.drawable.Drawable;
import android.os.Bundle;
import android.os.Parcelable;
import android.util.SparseArray;
import android.view.KeyCharacterMap;
import android.view.KeyEvent;
import android.view.MenuItem;
import android.view.SubMenu;
import android.view.View;
import android.view.ViewConfiguration;
import java.lang.ref.WeakReference;
import java.util.ArrayList;
import java.util.List;
import java.util.concurrent.CopyOnWriteArrayList;
import p809p2.InterfaceMenuC21506a;
import p943x2.AbstractC24880b;

/* JADX INFO: renamed from: androidx.appcompat.view.menu.f */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public class C8606f implements InterfaceMenuC21506a {

    /* JADX INFO: renamed from: y */
    public static final int[] f29851y = {1, 4, 5, 3, 2, 0};

    /* JADX INFO: renamed from: a */
    public final Context f29852a;

    /* JADX INFO: renamed from: b */
    public final Resources f29853b;

    /* JADX INFO: renamed from: c */
    public boolean f29854c;

    /* JADX INFO: renamed from: d */
    public final boolean f29855d;

    /* JADX INFO: renamed from: e */
    public a f29856e;

    /* JADX INFO: renamed from: f */
    public final ArrayList<C8608h> f29857f;

    /* JADX INFO: renamed from: g */
    public final ArrayList<C8608h> f29858g;

    /* JADX INFO: renamed from: h */
    public boolean f29859h;

    /* JADX INFO: renamed from: i */
    public final ArrayList<C8608h> f29860i;

    /* JADX INFO: renamed from: j */
    public final ArrayList<C8608h> f29861j;

    /* JADX INFO: renamed from: k */
    public boolean f29862k;

    /* JADX INFO: renamed from: m */
    public CharSequence f29864m;

    /* JADX INFO: renamed from: n */
    public Drawable f29865n;

    /* JADX INFO: renamed from: o */
    public View f29866o;

    /* JADX INFO: renamed from: v */
    public C8608h f29873v;

    /* JADX INFO: renamed from: x */
    public boolean f29875x;

    /* JADX INFO: renamed from: l */
    public int f29863l = 0;

    /* JADX INFO: renamed from: p */
    public boolean f29867p = false;

    /* JADX INFO: renamed from: q */
    public boolean f29868q = false;

    /* JADX INFO: renamed from: r */
    public boolean f29869r = false;

    /* JADX INFO: renamed from: s */
    public boolean f29870s = false;

    /* JADX INFO: renamed from: t */
    public final ArrayList<C8608h> f29871t = new ArrayList<>();

    /* JADX INFO: renamed from: u */
    public final CopyOnWriteArrayList<WeakReference<InterfaceC8610j>> f29872u = new CopyOnWriteArrayList<>();

    /* JADX INFO: renamed from: w */
    public boolean f29874w = false;

    /* JADX INFO: renamed from: androidx.appcompat.view.menu.f$a */
    /* JADX INFO: compiled from: MusicApp */
    public interface a {
        /* JADX INFO: renamed from: a */
        boolean mo11258a(C8606f c8606f, MenuItem menuItem);

        /* JADX INFO: renamed from: b */
        void mo11259b(C8606f c8606f);
    }

    /* JADX INFO: renamed from: androidx.appcompat.view.menu.f$b */
    /* JADX INFO: compiled from: MusicApp */
    public interface b {
        /* JADX INFO: renamed from: d */
        boolean mo11204d(C8608h c8608h);
    }

    public C8606f(Context context) {
        boolean z10 = false;
        this.f29852a = context;
        Resources resources = context.getResources();
        this.f29853b = resources;
        this.f29857f = new ArrayList<>();
        this.f29858g = new ArrayList<>();
        this.f29859h = true;
        this.f29860i = new ArrayList<>();
        this.f29861j = new ArrayList<>();
        this.f29862k = true;
        if (resources.getConfiguration().keyboard != 1 && ViewConfiguration.get(context).shouldShowMenuShortcutsWhenKeyboardPresent()) {
            z10 = true;
        }
        this.f29855d = z10;
    }

    /* JADX INFO: renamed from: a */
    public C8608h mo11233a(int i10, int i11, int i12, CharSequence charSequence) {
        int i13;
        int i14 = ((-65536) & i12) >> 16;
        if (i14 < 0 || i14 >= 6) {
            throw new IllegalArgumentException("order does not contain a valid category.");
        }
        int i15 = (f29851y[i14] << 16) | (65535 & i12);
        C8608h c8608h = new C8608h(this, i10, i11, i12, i15, charSequence, this.f29863l);
        ArrayList<C8608h> arrayList = this.f29857f;
        for (int size = arrayList.size() - 1; size >= 0; size--) {
            if (arrayList.get(size).f29885d <= i15) {
                i13 = size + 1;
                arrayList.add(i13, c8608h);
                mo11248p(true);
                return c8608h;
            }
        }
        i13 = 0;
        arrayList.add(i13, c8608h);
        mo11248p(true);
        return c8608h;
    }

    @Override // android.view.Menu
    public final MenuItem add(CharSequence charSequence) {
        return mo11233a(0, 0, 0, charSequence);
    }

    @Override // android.view.Menu
    public final int addIntentOptions(int i10, int i11, int i12, ComponentName componentName, Intent[] intentArr, Intent intent, int i13, MenuItem[] menuItemArr) {
        int i14;
        PackageManager packageManager = this.f29852a.getPackageManager();
        List<ResolveInfo> listQueryIntentActivityOptions = packageManager.queryIntentActivityOptions(componentName, intentArr, intent, 0);
        int size = listQueryIntentActivityOptions != null ? listQueryIntentActivityOptions.size() : 0;
        if ((i13 & 1) == 0) {
            removeGroup(i10);
        }
        for (int i15 = 0; i15 < size; i15++) {
            ResolveInfo resolveInfo = listQueryIntentActivityOptions.get(i15);
            int i16 = resolveInfo.specificIndex;
            Intent intent2 = new Intent(i16 < 0 ? intent : intentArr[i16]);
            ActivityInfo activityInfo = resolveInfo.activityInfo;
            intent2.setComponent(new ComponentName(activityInfo.applicationInfo.packageName, activityInfo.name));
            C8608h c8608hMo11233a = mo11233a(i10, i11, i12, resolveInfo.loadLabel(packageManager));
            c8608hMo11233a.setIcon(resolveInfo.loadIcon(packageManager));
            c8608hMo11233a.f29888g = intent2;
            if (menuItemArr != null && (i14 = resolveInfo.specificIndex) >= 0) {
                menuItemArr[i14] = c8608hMo11233a;
            }
        }
        return size;
    }

    @Override // android.view.Menu
    public final SubMenu addSubMenu(CharSequence charSequence) {
        return addSubMenu(0, 0, 0, charSequence);
    }

    /* JADX INFO: renamed from: b */
    public final void m11234b(InterfaceC8610j interfaceC8610j, Context context) {
        this.f29872u.add(new WeakReference<>(interfaceC8610j));
        interfaceC8610j.mo11228l(context, this);
        this.f29862k = true;
    }

    /* JADX INFO: renamed from: c */
    public final void m11235c(boolean z10) {
        if (this.f29870s) {
            return;
        }
        this.f29870s = true;
        CopyOnWriteArrayList<WeakReference<InterfaceC8610j>> copyOnWriteArrayList = this.f29872u;
        for (WeakReference<InterfaceC8610j> weakReference : copyOnWriteArrayList) {
            InterfaceC8610j interfaceC8610j = weakReference.get();
            if (interfaceC8610j == null) {
                copyOnWriteArrayList.remove(weakReference);
            } else {
                interfaceC8610j.mo11209c(this, z10);
            }
        }
        this.f29870s = false;
    }

    @Override // android.view.Menu
    public final void clear() {
        C8608h c8608h = this.f29873v;
        if (c8608h != null) {
            mo11236d(c8608h);
        }
        this.f29857f.clear();
        mo11248p(true);
    }

    public final void clearHeader() {
        this.f29865n = null;
        this.f29864m = null;
        this.f29866o = null;
        mo11248p(false);
    }

    @Override // android.view.Menu
    public final void close() {
        m11235c(true);
    }

    /* JADX INFO: renamed from: d */
    public boolean mo11236d(C8608h c8608h) {
        CopyOnWriteArrayList<WeakReference<InterfaceC8610j>> copyOnWriteArrayList = this.f29872u;
        boolean zMo11205e = false;
        if (!copyOnWriteArrayList.isEmpty() && this.f29873v == c8608h) {
            m11257y();
            for (WeakReference<InterfaceC8610j> weakReference : copyOnWriteArrayList) {
                InterfaceC8610j interfaceC8610j = weakReference.get();
                if (interfaceC8610j != null) {
                    zMo11205e = interfaceC8610j.mo11205e(c8608h);
                    if (zMo11205e) {
                        break;
                    }
                } else {
                    copyOnWriteArrayList.remove(weakReference);
                }
            }
            m11256x();
            if (zMo11205e) {
                this.f29873v = null;
            }
        }
        return zMo11205e;
    }

    /* JADX INFO: renamed from: e */
    public boolean mo11237e(C8606f c8606f, MenuItem menuItem) {
        a aVar = this.f29856e;
        return aVar != null && aVar.mo11258a(c8606f, menuItem);
    }

    /* JADX INFO: renamed from: f */
    public boolean mo11238f(C8608h c8608h) {
        CopyOnWriteArrayList<WeakReference<InterfaceC8610j>> copyOnWriteArrayList = this.f29872u;
        boolean zMo11206i = false;
        if (copyOnWriteArrayList.isEmpty()) {
            return false;
        }
        m11257y();
        for (WeakReference<InterfaceC8610j> weakReference : copyOnWriteArrayList) {
            InterfaceC8610j interfaceC8610j = weakReference.get();
            if (interfaceC8610j != null) {
                zMo11206i = interfaceC8610j.mo11206i(c8608h);
                if (zMo11206i) {
                    break;
                }
            } else {
                copyOnWriteArrayList.remove(weakReference);
            }
        }
        m11256x();
        if (zMo11206i) {
            this.f29873v = c8608h;
        }
        return zMo11206i;
    }

    @Override // android.view.Menu
    public final MenuItem findItem(int i10) {
        MenuItem menuItemFindItem;
        ArrayList<C8608h> arrayList = this.f29857f;
        int size = arrayList.size();
        for (int i11 = 0; i11 < size; i11++) {
            C8608h c8608h = arrayList.get(i11);
            if (c8608h.f29882a == i10) {
                return c8608h;
            }
            if (c8608h.hasSubMenu() && (menuItemFindItem = c8608h.f29896o.findItem(i10)) != null) {
                return menuItemFindItem;
            }
        }
        return null;
    }

    /* JADX INFO: renamed from: g */
    public final C8608h m11239g(int i10, KeyEvent keyEvent) {
        ArrayList<C8608h> arrayList = this.f29871t;
        arrayList.clear();
        m11240h(arrayList, i10, keyEvent);
        if (arrayList.isEmpty()) {
            return null;
        }
        int metaState = keyEvent.getMetaState();
        KeyCharacterMap.KeyData keyData = new KeyCharacterMap.KeyData();
        keyEvent.getKeyData(keyData);
        int size = arrayList.size();
        if (size == 1) {
            return arrayList.get(0);
        }
        boolean zMo11246n = mo11246n();
        for (int i11 = 0; i11 < size; i11++) {
            C8608h c8608h = arrayList.get(i11);
            char c10 = zMo11246n ? c8608h.f29891j : c8608h.f29889h;
            char[] cArr = keyData.meta;
            if ((c10 == cArr[0] && (metaState & 2) == 0) || ((c10 == cArr[2] && (metaState & 2) != 0) || (zMo11246n && c10 == '\b' && i10 == 67))) {
                return c8608h;
            }
        }
        return null;
    }

    @Override // android.view.Menu
    public final MenuItem getItem(int i10) {
        return this.f29857f.get(i10);
    }

    /* JADX INFO: renamed from: h */
    public final void m11240h(ArrayList arrayList, int i10, KeyEvent keyEvent) {
        boolean zMo11246n = mo11246n();
        int modifiers = keyEvent.getModifiers();
        KeyCharacterMap.KeyData keyData = new KeyCharacterMap.KeyData();
        if (keyEvent.getKeyData(keyData) || i10 == 67) {
            ArrayList<C8608h> arrayList2 = this.f29857f;
            int size = arrayList2.size();
            for (int i11 = 0; i11 < size; i11++) {
                C8608h c8608h = arrayList2.get(i11);
                if (c8608h.hasSubMenu()) {
                    c8608h.f29896o.m11240h(arrayList, i10, keyEvent);
                }
                char c10 = zMo11246n ? c8608h.f29891j : c8608h.f29889h;
                if ((modifiers & 69647) == ((zMo11246n ? c8608h.f29892k : c8608h.f29890i) & 69647) && c10 != 0) {
                    char[] cArr = keyData.meta;
                    if ((c10 == cArr[0] || c10 == cArr[2] || (zMo11246n && c10 == '\b' && i10 == 67)) && c8608h.isEnabled()) {
                        arrayList.add(c8608h);
                    }
                }
            }
        }
    }

    @Override // android.view.Menu
    public final boolean hasVisibleItems() {
        if (this.f29875x) {
            return true;
        }
        ArrayList<C8608h> arrayList = this.f29857f;
        int size = arrayList.size();
        for (int i10 = 0; i10 < size; i10++) {
            if (arrayList.get(i10).isVisible()) {
                return true;
            }
        }
        return false;
    }

    /* JADX INFO: renamed from: i */
    public final void m11241i() {
        ArrayList<C8608h> arrayListM11244l = m11244l();
        if (this.f29862k) {
            CopyOnWriteArrayList<WeakReference<InterfaceC8610j>> copyOnWriteArrayList = this.f29872u;
            boolean zMo11215k = false;
            for (WeakReference<InterfaceC8610j> weakReference : copyOnWriteArrayList) {
                InterfaceC8610j interfaceC8610j = weakReference.get();
                if (interfaceC8610j == null) {
                    copyOnWriteArrayList.remove(weakReference);
                } else {
                    zMo11215k |= interfaceC8610j.mo11215k();
                }
            }
            ArrayList<C8608h> arrayList = this.f29860i;
            ArrayList<C8608h> arrayList2 = this.f29861j;
            if (zMo11215k) {
                arrayList.clear();
                arrayList2.clear();
                int size = arrayListM11244l.size();
                for (int i10 = 0; i10 < size; i10++) {
                    C8608h c8608h = arrayListM11244l.get(i10);
                    if ((c8608h.f29905x & 32) == 32) {
                        arrayList.add(c8608h);
                    } else {
                        arrayList2.add(c8608h);
                    }
                }
            } else {
                arrayList.clear();
                arrayList2.clear();
                arrayList2.addAll(m11244l());
            }
            this.f29862k = false;
        }
    }

    @Override // android.view.Menu
    public final boolean isShortcutKey(int i10, KeyEvent keyEvent) {
        return m11239g(i10, keyEvent) != null;
    }

    /* JADX INFO: renamed from: j */
    public String mo11242j() {
        return "android:menu:actionviewstates";
    }

    /* JADX INFO: renamed from: l */
    public final ArrayList<C8608h> m11244l() {
        boolean z10 = this.f29859h;
        ArrayList<C8608h> arrayList = this.f29858g;
        if (!z10) {
            return arrayList;
        }
        arrayList.clear();
        ArrayList<C8608h> arrayList2 = this.f29857f;
        int size = arrayList2.size();
        for (int i10 = 0; i10 < size; i10++) {
            C8608h c8608h = arrayList2.get(i10);
            if (c8608h.isVisible()) {
                arrayList.add(c8608h);
            }
        }
        this.f29859h = false;
        this.f29862k = true;
        return arrayList;
    }

    /* JADX INFO: renamed from: m */
    public boolean mo11245m() {
        return this.f29874w;
    }

    /* JADX INFO: renamed from: n */
    public boolean mo11246n() {
        return this.f29854c;
    }

    /* JADX INFO: renamed from: o */
    public boolean mo11247o() {
        return this.f29855d;
    }

    /* JADX INFO: renamed from: p */
    public void mo11248p(boolean z10) {
        if (this.f29867p) {
            this.f29868q = true;
            if (z10) {
                this.f29869r = true;
                return;
            }
            return;
        }
        if (z10) {
            this.f29859h = true;
            this.f29862k = true;
        }
        CopyOnWriteArrayList<WeakReference<InterfaceC8610j>> copyOnWriteArrayList = this.f29872u;
        if (copyOnWriteArrayList.isEmpty()) {
            return;
        }
        m11257y();
        for (WeakReference<InterfaceC8610j> weakReference : copyOnWriteArrayList) {
            InterfaceC8610j interfaceC8610j = weakReference.get();
            if (interfaceC8610j == null) {
                copyOnWriteArrayList.remove(weakReference);
            } else {
                interfaceC8610j.mo11214j(z10);
            }
        }
        m11256x();
    }

    @Override // android.view.Menu
    public final boolean performIdentifierAction(int i10, int i11) {
        return m11249q(findItem(i10), null, i11);
    }

    @Override // android.view.Menu
    public final boolean performShortcut(int i10, KeyEvent keyEvent, int i11) {
        C8608h c8608hM11239g = m11239g(i10, keyEvent);
        boolean zM11249q = c8608hM11239g != null ? m11249q(c8608hM11239g, null, i11) : false;
        if ((i11 & 2) != 0) {
            m11235c(true);
        }
        return zM11249q;
    }

    /* JADX WARN: Code duplicated, block: B:11:0x0018  */
    /* JADX WARN: Code duplicated, block: B:30:0x0045  */
    /* JADX WARN: Code duplicated, block: B:33:0x004c  */
    /* JADX WARN: Code duplicated, block: B:35:0x0053  */
    /* JADX WARN: Code duplicated, block: B:36:0x0058  */
    /* JADX WARN: Code duplicated, block: B:43:0x0069  */
    /* JADX WARN: Code duplicated, block: B:45:0x006d  */
    /* JADX WARN: Code duplicated, block: B:48:0x0076  */
    /* JADX WARN: Code duplicated, block: B:51:0x0088  */
    /* JADX WARN: Code duplicated, block: B:55:0x0094 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:56:0x0096  */
    /* JADX WARN: Code duplicated, block: B:60:0x00a4  */
    /* JADX WARN: Code duplicated, block: B:67:0x00c0  */
    /* JADX WARN: Code duplicated, block: B:74:0x00b6 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:75:0x00b2 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:76:0x00b8 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:78:0x009e A[SYNTHETIC] */
    /* JADX INFO: renamed from: q */
    public final boolean m11249q(MenuItem menuItem, InterfaceC8610j interfaceC8610j, int i10) {
        AbstractC24880b abstractC24880b;
        boolean zExpandActionView;
        AbstractC24880b abstractC24880b2;
        boolean z10;
        SubMenuC8613m subMenuC8613m;
        CopyOnWriteArrayList<WeakReference<InterfaceC8610j>> copyOnWriteArrayList;
        InterfaceC8610j interfaceC8610j2;
        C8608h c8608h = (C8608h) menuItem;
        boolean zMo11212g = false;
        if (c8608h == null || !c8608h.isEnabled()) {
            return false;
        }
        MenuItem.OnMenuItemClickListener onMenuItemClickListener = c8608h.f29897p;
        if (onMenuItemClickListener == null || !onMenuItemClickListener.onMenuItemClick(c8608h)) {
            C8606f c8606f = c8608h.f29895n;
            if (c8606f.mo11237e(c8606f, c8608h)) {
                zExpandActionView = true;
            } else {
                Intent intent = c8608h.f29888g;
                if (intent != null) {
                    try {
                        c8606f.f29852a.startActivity(intent);
                    } catch (ActivityNotFoundException unused) {
                        abstractC24880b = c8608h.f29879A;
                        if (abstractC24880b == null) {
                        }
                        zExpandActionView = false;
                        abstractC24880b2 = c8608h.f29879A;
                        if (abstractC24880b2 == null) {
                            z10 = false;
                        } else {
                            z10 = false;
                        }
                        if (c8608h.m11264c()) {
                            zExpandActionView |= c8608h.expandActionView();
                            if (zExpandActionView) {
                                m11235c(true);
                            }
                        } else if (c8608h.hasSubMenu()) {
                            if ((i10 & 4) == 0) {
                                m11235c(false);
                            }
                            if (!c8608h.hasSubMenu()) {
                                SubMenuC8613m subMenuC8613m2 = new SubMenuC8613m(this.f29852a, this, c8608h);
                                c8608h.f29896o = subMenuC8613m2;
                                subMenuC8613m2.setHeaderTitle(c8608h.f29886e);
                            }
                            subMenuC8613m = c8608h.f29896o;
                            if (z10) {
                                abstractC24880b2.onPrepareSubMenu(subMenuC8613m);
                            }
                            copyOnWriteArrayList = this.f29872u;
                            if (!copyOnWriteArrayList.isEmpty()) {
                                if (interfaceC8610j != null) {
                                }
                                for (WeakReference<InterfaceC8610j> weakReference : copyOnWriteArrayList) {
                                    interfaceC8610j2 = weakReference.get();
                                    if (interfaceC8610j2 == null) {
                                        copyOnWriteArrayList.remove(weakReference);
                                    } else if (!zMo11212g) {
                                        zMo11212g = interfaceC8610j2.mo11212g(subMenuC8613m);
                                    }
                                }
                            }
                            zExpandActionView |= zMo11212g;
                            if (!zExpandActionView) {
                                m11235c(true);
                            }
                        } else {
                            if ((i10 & 4) == 0) {
                                m11235c(false);
                            }
                            if (!c8608h.hasSubMenu()) {
                                SubMenuC8613m subMenuC8613m3 = new SubMenuC8613m(this.f29852a, this, c8608h);
                                c8608h.f29896o = subMenuC8613m3;
                                subMenuC8613m3.setHeaderTitle(c8608h.f29886e);
                            }
                            subMenuC8613m = c8608h.f29896o;
                            if (z10) {
                                abstractC24880b2.onPrepareSubMenu(subMenuC8613m);
                            }
                            copyOnWriteArrayList = this.f29872u;
                            if (!copyOnWriteArrayList.isEmpty()) {
                                zMo11212g = interfaceC8610j != null ? interfaceC8610j.mo11212g(subMenuC8613m) : false;
                                while (r8.hasNext()) {
                                    interfaceC8610j2 = weakReference.get();
                                    if (interfaceC8610j2 == null) {
                                        copyOnWriteArrayList.remove(weakReference);
                                    } else if (!zMo11212g) {
                                        zMo11212g = interfaceC8610j2.mo11212g(subMenuC8613m);
                                    }
                                }
                            }
                            zExpandActionView |= zMo11212g;
                            if (!zExpandActionView) {
                                m11235c(true);
                            }
                        }
                        return zExpandActionView;
                    }
                    zExpandActionView = true;
                } else {
                    abstractC24880b = c8608h.f29879A;
                    if (abstractC24880b == null && abstractC24880b.onPerformDefaultAction()) {
                        zExpandActionView = true;
                    } else {
                        zExpandActionView = false;
                    }
                }
            }
        } else {
            zExpandActionView = true;
        }
        abstractC24880b2 = c8608h.f29879A;
        if (abstractC24880b2 == null && abstractC24880b2.hasSubMenu()) {
            z10 = true;
        } else {
            z10 = false;
        }
        if (c8608h.m11264c()) {
            zExpandActionView |= c8608h.expandActionView();
            if (zExpandActionView) {
                m11235c(true);
            }
        } else if (c8608h.hasSubMenu() || z10) {
            if ((i10 & 4) == 0) {
                m11235c(false);
            }
            if (!c8608h.hasSubMenu()) {
                SubMenuC8613m subMenuC8613m4 = new SubMenuC8613m(this.f29852a, this, c8608h);
                c8608h.f29896o = subMenuC8613m4;
                subMenuC8613m4.setHeaderTitle(c8608h.f29886e);
            }
            subMenuC8613m = c8608h.f29896o;
            if (z10) {
                abstractC24880b2.onPrepareSubMenu(subMenuC8613m);
            }
            copyOnWriteArrayList = this.f29872u;
            if (!copyOnWriteArrayList.isEmpty()) {
                if (interfaceC8610j != null) {
                }
                while (r8.hasNext()) {
                    interfaceC8610j2 = weakReference.get();
                    if (interfaceC8610j2 == null) {
                        copyOnWriteArrayList.remove(weakReference);
                    } else if (!zMo11212g) {
                        zMo11212g = interfaceC8610j2.mo11212g(subMenuC8613m);
                    }
                }
            }
            zExpandActionView |= zMo11212g;
            if (!zExpandActionView) {
                m11235c(true);
            }
        } else if ((i10 & 1) == 0) {
            m11235c(true);
        }
        return zExpandActionView;
    }

    /* JADX INFO: renamed from: r */
    public final void m11250r(InterfaceC8610j interfaceC8610j) {
        CopyOnWriteArrayList<WeakReference<InterfaceC8610j>> copyOnWriteArrayList = this.f29872u;
        for (WeakReference<InterfaceC8610j> weakReference : copyOnWriteArrayList) {
            InterfaceC8610j interfaceC8610j2 = weakReference.get();
            if (interfaceC8610j2 == null || interfaceC8610j2 == interfaceC8610j) {
                copyOnWriteArrayList.remove(weakReference);
            }
        }
    }

    @Override // android.view.Menu
    public final void removeGroup(int i10) {
        ArrayList<C8608h> arrayList = this.f29857f;
        int size = arrayList.size();
        int i11 = 0;
        int i12 = 0;
        while (true) {
            if (i12 >= size) {
                i12 = -1;
                break;
            } else if (arrayList.get(i12).f29883b == i10) {
                break;
            } else {
                i12++;
            }
        }
        if (i12 >= 0) {
            int size2 = arrayList.size() - i12;
            while (true) {
                int i13 = i11 + 1;
                if (i11 >= size2 || arrayList.get(i12).f29883b != i10) {
                    break;
                }
                if (i12 >= 0) {
                    ArrayList<C8608h> arrayList2 = this.f29857f;
                    if (i12 < arrayList2.size()) {
                        arrayList2.remove(i12);
                    }
                }
                i11 = i13;
            }
            mo11248p(true);
        }
    }

    @Override // android.view.Menu
    public final void removeItem(int i10) {
        ArrayList<C8608h> arrayList = this.f29857f;
        int size = arrayList.size();
        int i11 = 0;
        while (true) {
            if (i11 >= size) {
                i11 = -1;
                break;
            } else if (arrayList.get(i11).f29882a == i10) {
                break;
            } else {
                i11++;
            }
        }
        if (i11 >= 0) {
            ArrayList<C8608h> arrayList2 = this.f29857f;
            if (i11 >= arrayList2.size()) {
                return;
            }
            arrayList2.remove(i11);
            mo11248p(true);
        }
    }

    /* JADX INFO: renamed from: s */
    public final void m11251s(Bundle bundle) {
        MenuItem menuItemFindItem;
        if (bundle == null) {
            return;
        }
        SparseArray<Parcelable> sparseParcelableArray = bundle.getSparseParcelableArray(mo11242j());
        int size = this.f29857f.size();
        for (int i10 = 0; i10 < size; i10++) {
            MenuItem item = getItem(i10);
            View actionView = item.getActionView();
            if (actionView != null && actionView.getId() != -1) {
                actionView.restoreHierarchyState(sparseParcelableArray);
            }
            if (item.hasSubMenu()) {
                ((SubMenuC8613m) item.getSubMenu()).m11251s(bundle);
            }
        }
        int i11 = bundle.getInt("android:menu:expandedactionview");
        if (i11 <= 0 || (menuItemFindItem = findItem(i11)) == null) {
            return;
        }
        menuItemFindItem.expandActionView();
    }

    @Override // android.view.Menu
    public final void setGroupCheckable(int i10, boolean z10, boolean z11) {
        ArrayList<C8608h> arrayList = this.f29857f;
        int size = arrayList.size();
        for (int i11 = 0; i11 < size; i11++) {
            C8608h c8608h = arrayList.get(i11);
            if (c8608h.f29883b == i10) {
                c8608h.m11265d(z11);
                c8608h.setCheckable(z10);
            }
        }
    }

    @Override // android.view.Menu
    public void setGroupDividerEnabled(boolean z10) {
        this.f29874w = z10;
    }

    @Override // android.view.Menu
    public final void setGroupEnabled(int i10, boolean z10) {
        ArrayList<C8608h> arrayList = this.f29857f;
        int size = arrayList.size();
        for (int i11 = 0; i11 < size; i11++) {
            C8608h c8608h = arrayList.get(i11);
            if (c8608h.f29883b == i10) {
                c8608h.setEnabled(z10);
            }
        }
    }

    @Override // android.view.Menu
    public final void setGroupVisible(int i10, boolean z10) {
        ArrayList<C8608h> arrayList = this.f29857f;
        int size = arrayList.size();
        boolean z11 = false;
        for (int i11 = 0; i11 < size; i11++) {
            C8608h c8608h = arrayList.get(i11);
            if (c8608h.f29883b == i10) {
                int i12 = c8608h.f29905x;
                int i13 = (i12 & (-9)) | (z10 ? 0 : 8);
                c8608h.f29905x = i13;
                if (i12 != i13) {
                    z11 = true;
                }
            }
        }
        if (z11) {
            mo11248p(true);
        }
    }

    @Override // android.view.Menu
    public void setQwertyMode(boolean z10) {
        this.f29854c = z10;
        mo11248p(false);
    }

    @Override // android.view.Menu
    public final int size() {
        return this.f29857f.size();
    }

    /* JADX INFO: renamed from: t */
    public final void m11252t(Bundle bundle) {
        Parcelable parcelable;
        SparseArray sparseParcelableArray = bundle.getSparseParcelableArray("android:menu:presenters");
        if (sparseParcelableArray != null) {
            CopyOnWriteArrayList<WeakReference<InterfaceC8610j>> copyOnWriteArrayList = this.f29872u;
            if (copyOnWriteArrayList.isEmpty()) {
                return;
            }
            for (WeakReference<InterfaceC8610j> weakReference : copyOnWriteArrayList) {
                InterfaceC8610j interfaceC8610j = weakReference.get();
                if (interfaceC8610j == null) {
                    copyOnWriteArrayList.remove(weakReference);
                } else {
                    int id2 = interfaceC8610j.getId();
                    if (id2 > 0 && (parcelable = (Parcelable) sparseParcelableArray.get(id2)) != null) {
                        interfaceC8610j.mo11211f(parcelable);
                    }
                }
            }
        }
    }

    /* JADX INFO: renamed from: u */
    public final void m11253u(Bundle bundle) {
        int size = this.f29857f.size();
        SparseArray<? extends Parcelable> sparseArray = null;
        for (int i10 = 0; i10 < size; i10++) {
            MenuItem item = getItem(i10);
            View actionView = item.getActionView();
            if (actionView != null && actionView.getId() != -1) {
                if (sparseArray == null) {
                    sparseArray = new SparseArray<>();
                }
                actionView.saveHierarchyState(sparseArray);
                if (item.isActionViewExpanded()) {
                    bundle.putInt("android:menu:expandedactionview", item.getItemId());
                }
            }
            if (item.hasSubMenu()) {
                ((SubMenuC8613m) item.getSubMenu()).m11253u(bundle);
            }
        }
        if (sparseArray != null) {
            bundle.putSparseParcelableArray(mo11242j(), sparseArray);
        }
    }

    /* JADX INFO: renamed from: v */
    public final void m11254v(Bundle bundle) {
        Parcelable parcelableMo11213h;
        CopyOnWriteArrayList<WeakReference<InterfaceC8610j>> copyOnWriteArrayList = this.f29872u;
        if (copyOnWriteArrayList.isEmpty()) {
            return;
        }
        SparseArray<? extends Parcelable> sparseArray = new SparseArray<>();
        for (WeakReference<InterfaceC8610j> weakReference : copyOnWriteArrayList) {
            InterfaceC8610j interfaceC8610j = weakReference.get();
            if (interfaceC8610j == null) {
                copyOnWriteArrayList.remove(weakReference);
            } else {
                int id2 = interfaceC8610j.getId();
                if (id2 > 0 && (parcelableMo11213h = interfaceC8610j.mo11213h()) != null) {
                    sparseArray.put(id2, parcelableMo11213h);
                }
            }
        }
        bundle.putSparseParcelableArray("android:menu:presenters", sparseArray);
    }

    /* JADX INFO: renamed from: w */
    public final void m11255w(int i10, CharSequence charSequence, int i11, Drawable drawable, View view) {
        if (view != null) {
            this.f29866o = view;
            this.f29864m = null;
            this.f29865n = null;
        } else {
            if (i10 > 0) {
                this.f29864m = this.f29853b.getText(i10);
            } else if (charSequence != null) {
                this.f29864m = charSequence;
            }
            if (i11 > 0) {
                this.f29865n = this.f29852a.getDrawable(i11);
            } else if (drawable != null) {
                this.f29865n = drawable;
            }
            this.f29866o = null;
        }
        mo11248p(false);
    }

    /* JADX INFO: renamed from: x */
    public final void m11256x() {
        this.f29867p = false;
        if (this.f29868q) {
            this.f29868q = false;
            mo11248p(this.f29869r);
        }
    }

    /* JADX INFO: renamed from: y */
    public final void m11257y() {
        if (this.f29867p) {
            return;
        }
        this.f29867p = true;
        this.f29868q = false;
        this.f29869r = false;
    }

    @Override // android.view.Menu
    public final MenuItem add(int i10) {
        return mo11233a(0, 0, 0, this.f29853b.getString(i10));
    }

    @Override // android.view.Menu
    public final SubMenu addSubMenu(int i10) {
        return addSubMenu(0, 0, 0, this.f29853b.getString(i10));
    }

    @Override // android.view.Menu
    public final MenuItem add(int i10, int i11, int i12, CharSequence charSequence) {
        return mo11233a(i10, i11, i12, charSequence);
    }

    @Override // android.view.Menu
    public SubMenu addSubMenu(int i10, int i11, int i12, CharSequence charSequence) {
        C8608h c8608hMo11233a = mo11233a(i10, i11, i12, charSequence);
        SubMenuC8613m subMenuC8613m = new SubMenuC8613m(this.f29852a, this, c8608hMo11233a);
        c8608hMo11233a.f29896o = subMenuC8613m;
        subMenuC8613m.setHeaderTitle(c8608hMo11233a.f29886e);
        return subMenuC8613m;
    }

    @Override // android.view.Menu
    public final MenuItem add(int i10, int i11, int i12, int i13) {
        return mo11233a(i10, i11, i12, this.f29853b.getString(i13));
    }

    @Override // android.view.Menu
    public final SubMenu addSubMenu(int i10, int i11, int i12, int i13) {
        return addSubMenu(i10, i11, i12, this.f29853b.getString(i13));
    }

    /* JADX INFO: renamed from: k */
    public C8606f mo11243k() {
        return this;
    }
}
