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
import p468x2.AbstractC6758b;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public class f implements p313p2.a {

    /* JADX INFO: renamed from: y, reason: collision with root package name */
    public static final int[] f29428y = {1, 4, 5, 3, 2, 0};

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final Context f29429a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final Resources f29430b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public boolean f29431c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final boolean f29432d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public a f29433e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final ArrayList<h> f29434f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final ArrayList<h> f29435g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public boolean f29436h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public final ArrayList<h> f29437i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public final ArrayList<h> f29438j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public boolean f29439k;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    public CharSequence f29440m;

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    public Drawable f29441n;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    public View f29442o;

    /* JADX INFO: renamed from: v, reason: collision with root package name */
    public h f29449v;

    /* JADX INFO: renamed from: x, reason: collision with root package name */
    public boolean f29450x;
    public int l = 0;

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    public boolean f29443p = false;

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    public boolean f29444q = false;

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    public boolean f29445r = false;

    /* JADX INFO: renamed from: s, reason: collision with root package name */
    public boolean f29446s = false;

    /* JADX INFO: renamed from: t, reason: collision with root package name */
    public final ArrayList<h> f29447t = new ArrayList<>();

    /* JADX INFO: renamed from: u, reason: collision with root package name */
    public final CopyOnWriteArrayList<WeakReference<j>> f29448u = new CopyOnWriteArrayList<>();
    public boolean w = false;

    /* JADX INFO: compiled from: MusicApp */
    public interface a {
        boolean a(f fVar, MenuItem menuItem);

        void b(f fVar);
    }

    /* JADX INFO: compiled from: MusicApp */
    public interface b {
        boolean d(h hVar);
    }

    public f(Context context) {
        boolean z10 = false;
        this.f29429a = context;
        Resources resources = context.getResources();
        this.f29430b = resources;
        this.f29434f = new ArrayList<>();
        this.f29435g = new ArrayList<>();
        this.f29436h = true;
        this.f29437i = new ArrayList<>();
        this.f29438j = new ArrayList<>();
        this.f29439k = true;
        if (resources.getConfiguration().keyboard != 1 && ViewConfiguration.get(context).shouldShowMenuShortcutsWhenKeyboardPresent()) {
            z10 = true;
        }
        this.f29432d = z10;
    }

    public h a(int i10, int i11, int i12, CharSequence charSequence) {
        int i13;
        int i14 = ((-65536) & i12) >> 16;
        if (i14 < 0 || i14 >= 6) {
            throw new IllegalArgumentException("order does not contain a valid category.");
        }
        int i15 = (f29428y[i14] << 16) | (65535 & i12);
        h hVar = new h(this, i10, i11, i12, i15, charSequence, this.l);
        ArrayList<h> arrayList = this.f29434f;
        for (int size = arrayList.size() - 1; size >= 0; size--) {
            if (arrayList.get(size).f29460d <= i15) {
                i13 = size + 1;
                arrayList.add(i13, hVar);
                p(true);
                return hVar;
            }
        }
        i13 = 0;
        arrayList.add(i13, hVar);
        p(true);
        return hVar;
    }

    @Override // android.view.Menu
    public final MenuItem add(CharSequence charSequence) {
        return a(0, 0, 0, charSequence);
    }

    @Override // android.view.Menu
    public final int addIntentOptions(int i10, int i11, int i12, ComponentName componentName, Intent[] intentArr, Intent intent, int i13, MenuItem[] menuItemArr) {
        int i14;
        PackageManager packageManager = this.f29429a.getPackageManager();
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
            h hVarA = a(i10, i11, i12, resolveInfo.loadLabel(packageManager));
            hVarA.setIcon(resolveInfo.loadIcon(packageManager));
            hVarA.f29463g = intent2;
            if (menuItemArr != null && (i14 = resolveInfo.specificIndex) >= 0) {
                menuItemArr[i14] = hVarA;
            }
        }
        return size;
    }

    @Override // android.view.Menu
    public final SubMenu addSubMenu(CharSequence charSequence) {
        return addSubMenu(0, 0, 0, charSequence);
    }

    public final void b(j jVar, Context context) {
        this.f29448u.add(new WeakReference<>(jVar));
        jVar.l(context, this);
        this.f29439k = true;
    }

    public final void c(boolean z10) {
        if (this.f29446s) {
            return;
        }
        this.f29446s = true;
        CopyOnWriteArrayList<WeakReference<j>> copyOnWriteArrayList = this.f29448u;
        for (WeakReference<j> weakReference : copyOnWriteArrayList) {
            j jVar = weakReference.get();
            if (jVar == null) {
                copyOnWriteArrayList.remove(weakReference);
            } else {
                jVar.c(this, z10);
            }
        }
        this.f29446s = false;
    }

    @Override // android.view.Menu
    public final void clear() {
        h hVar = this.f29449v;
        if (hVar != null) {
            d(hVar);
        }
        this.f29434f.clear();
        p(true);
    }

    public final void clearHeader() {
        this.f29441n = null;
        this.f29440m = null;
        this.f29442o = null;
        p(false);
    }

    @Override // android.view.Menu
    public final void close() {
        c(true);
    }

    public boolean d(h hVar) {
        CopyOnWriteArrayList<WeakReference<j>> copyOnWriteArrayList = this.f29448u;
        boolean zE = false;
        if (!copyOnWriteArrayList.isEmpty() && this.f29449v == hVar) {
            y();
            for (WeakReference<j> weakReference : copyOnWriteArrayList) {
                j jVar = weakReference.get();
                if (jVar != null) {
                    zE = jVar.e(hVar);
                    if (zE) {
                        break;
                    }
                } else {
                    copyOnWriteArrayList.remove(weakReference);
                }
            }
            x();
            if (zE) {
                this.f29449v = null;
            }
        }
        return zE;
    }

    public boolean e(f fVar, MenuItem menuItem) {
        a aVar = this.f29433e;
        return aVar != null && aVar.a(fVar, menuItem);
    }

    public boolean f(h hVar) {
        CopyOnWriteArrayList<WeakReference<j>> copyOnWriteArrayList = this.f29448u;
        boolean zI = false;
        if (copyOnWriteArrayList.isEmpty()) {
            return false;
        }
        y();
        for (WeakReference<j> weakReference : copyOnWriteArrayList) {
            j jVar = weakReference.get();
            if (jVar != null) {
                zI = jVar.i(hVar);
                if (zI) {
                    break;
                }
            } else {
                copyOnWriteArrayList.remove(weakReference);
            }
        }
        x();
        if (zI) {
            this.f29449v = hVar;
        }
        return zI;
    }

    @Override // android.view.Menu
    public final MenuItem findItem(int i10) {
        MenuItem menuItemFindItem;
        ArrayList<h> arrayList = this.f29434f;
        int size = arrayList.size();
        for (int i11 = 0; i11 < size; i11++) {
            h hVar = arrayList.get(i11);
            if (hVar.f29457a == i10) {
                return hVar;
            }
            if (hVar.hasSubMenu() && (menuItemFindItem = hVar.f29470o.findItem(i10)) != null) {
                return menuItemFindItem;
            }
        }
        return null;
    }

    public final h g(int i10, KeyEvent keyEvent) {
        ArrayList<h> arrayList = this.f29447t;
        arrayList.clear();
        h(arrayList, i10, keyEvent);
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
        boolean zN = n();
        for (int i11 = 0; i11 < size; i11++) {
            h hVar = arrayList.get(i11);
            char c10 = zN ? hVar.f29466j : hVar.f29464h;
            char[] cArr = keyData.meta;
            if ((c10 == cArr[0] && (metaState & 2) == 0) || ((c10 == cArr[2] && (metaState & 2) != 0) || (zN && c10 == '\b' && i10 == 67))) {
                return hVar;
            }
        }
        return null;
    }

    @Override // android.view.Menu
    public final MenuItem getItem(int i10) {
        return this.f29434f.get(i10);
    }

    public final void h(ArrayList arrayList, int i10, KeyEvent keyEvent) {
        boolean zN = n();
        int modifiers = keyEvent.getModifiers();
        KeyCharacterMap.KeyData keyData = new KeyCharacterMap.KeyData();
        if (keyEvent.getKeyData(keyData) || i10 == 67) {
            ArrayList<h> arrayList2 = this.f29434f;
            int size = arrayList2.size();
            for (int i11 = 0; i11 < size; i11++) {
                h hVar = arrayList2.get(i11);
                if (hVar.hasSubMenu()) {
                    hVar.f29470o.h(arrayList, i10, keyEvent);
                }
                char c10 = zN ? hVar.f29466j : hVar.f29464h;
                if ((modifiers & 69647) == ((zN ? hVar.f29467k : hVar.f29465i) & 69647) && c10 != 0) {
                    char[] cArr = keyData.meta;
                    if ((c10 == cArr[0] || c10 == cArr[2] || (zN && c10 == '\b' && i10 == 67)) && hVar.isEnabled()) {
                        arrayList.add(hVar);
                    }
                }
            }
        }
    }

    @Override // android.view.Menu
    public final boolean hasVisibleItems() {
        if (this.f29450x) {
            return true;
        }
        ArrayList<h> arrayList = this.f29434f;
        int size = arrayList.size();
        for (int i10 = 0; i10 < size; i10++) {
            if (arrayList.get(i10).isVisible()) {
                return true;
            }
        }
        return false;
    }

    public final void i() {
        ArrayList<h> arrayListL = l();
        if (this.f29439k) {
            CopyOnWriteArrayList<WeakReference<j>> copyOnWriteArrayList = this.f29448u;
            boolean zK = false;
            for (WeakReference<j> weakReference : copyOnWriteArrayList) {
                j jVar = weakReference.get();
                if (jVar == null) {
                    copyOnWriteArrayList.remove(weakReference);
                } else {
                    zK |= jVar.k();
                }
            }
            ArrayList<h> arrayList = this.f29437i;
            ArrayList<h> arrayList2 = this.f29438j;
            if (zK) {
                arrayList.clear();
                arrayList2.clear();
                int size = arrayListL.size();
                for (int i10 = 0; i10 < size; i10++) {
                    h hVar = arrayListL.get(i10);
                    if ((hVar.f29478x & 32) == 32) {
                        arrayList.add(hVar);
                    } else {
                        arrayList2.add(hVar);
                    }
                }
            } else {
                arrayList.clear();
                arrayList2.clear();
                arrayList2.addAll(l());
            }
            this.f29439k = false;
        }
    }

    @Override // android.view.Menu
    public final boolean isShortcutKey(int i10, KeyEvent keyEvent) {
        return g(i10, keyEvent) != null;
    }

    public String j() {
        return "android:menu:actionviewstates";
    }

    public final ArrayList<h> l() {
        boolean z10 = this.f29436h;
        ArrayList<h> arrayList = this.f29435g;
        if (!z10) {
            return arrayList;
        }
        arrayList.clear();
        ArrayList<h> arrayList2 = this.f29434f;
        int size = arrayList2.size();
        for (int i10 = 0; i10 < size; i10++) {
            h hVar = arrayList2.get(i10);
            if (hVar.isVisible()) {
                arrayList.add(hVar);
            }
        }
        this.f29436h = false;
        this.f29439k = true;
        return arrayList;
    }

    public boolean m() {
        return this.w;
    }

    public boolean n() {
        return this.f29431c;
    }

    public boolean o() {
        return this.f29432d;
    }

    public void p(boolean z10) {
        if (this.f29443p) {
            this.f29444q = true;
            if (z10) {
                this.f29445r = true;
                return;
            }
            return;
        }
        if (z10) {
            this.f29436h = true;
            this.f29439k = true;
        }
        CopyOnWriteArrayList<WeakReference<j>> copyOnWriteArrayList = this.f29448u;
        if (copyOnWriteArrayList.isEmpty()) {
            return;
        }
        y();
        for (WeakReference<j> weakReference : copyOnWriteArrayList) {
            j jVar = weakReference.get();
            if (jVar == null) {
                copyOnWriteArrayList.remove(weakReference);
            } else {
                jVar.j(z10);
            }
        }
        x();
    }

    @Override // android.view.Menu
    public final boolean performIdentifierAction(int i10, int i11) {
        return q(findItem(i10), null, i11);
    }

    @Override // android.view.Menu
    public final boolean performShortcut(int i10, KeyEvent keyEvent, int i11) {
        h hVarG = g(i10, keyEvent);
        boolean zQ = hVarG != null ? q(hVarG, null, i11) : false;
        if ((i11 & 2) != 0) {
            c(true);
        }
        return zQ;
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
    public final boolean q(MenuItem menuItem, j jVar, int i10) {
        AbstractC6758b abstractC6758b;
        boolean zExpandActionView;
        AbstractC6758b abstractC6758b2;
        boolean z10;
        m mVar;
        CopyOnWriteArrayList<WeakReference<j>> copyOnWriteArrayList;
        j jVar2;
        h hVar = (h) menuItem;
        boolean zG = false;
        if (hVar == null || !hVar.isEnabled()) {
            return false;
        }
        MenuItem.OnMenuItemClickListener onMenuItemClickListener = hVar.f29471p;
        if (onMenuItemClickListener == null || !onMenuItemClickListener.onMenuItemClick(hVar)) {
            f fVar = hVar.f29469n;
            if (fVar.e(fVar, hVar)) {
                zExpandActionView = true;
            } else {
                Intent intent = hVar.f29463g;
                if (intent != null) {
                    try {
                        fVar.f29429a.startActivity(intent);
                    } catch (ActivityNotFoundException unused) {
                        abstractC6758b = hVar.f29454A;
                        if (abstractC6758b == null) {
                        }
                        zExpandActionView = false;
                        abstractC6758b2 = hVar.f29454A;
                        if (abstractC6758b2 == null) {
                            z10 = false;
                        } else {
                            z10 = false;
                        }
                        if (hVar.c()) {
                            zExpandActionView |= hVar.expandActionView();
                            if (zExpandActionView) {
                                c(true);
                            }
                        } else if (hVar.hasSubMenu()) {
                            if ((i10 & 4) == 0) {
                                c(false);
                            }
                            if (!hVar.hasSubMenu()) {
                                m mVar2 = new m(this.f29429a, this, hVar);
                                hVar.f29470o = mVar2;
                                mVar2.setHeaderTitle(hVar.f29461e);
                            }
                            mVar = hVar.f29470o;
                            if (z10) {
                                abstractC6758b2.onPrepareSubMenu(mVar);
                            }
                            copyOnWriteArrayList = this.f29448u;
                            if (!copyOnWriteArrayList.isEmpty()) {
                                if (jVar != null) {
                                }
                                for (WeakReference<j> weakReference : copyOnWriteArrayList) {
                                    jVar2 = weakReference.get();
                                    if (jVar2 == null) {
                                        copyOnWriteArrayList.remove(weakReference);
                                    } else if (!zG) {
                                        zG = jVar2.g(mVar);
                                    }
                                }
                            }
                            zExpandActionView |= zG;
                            if (!zExpandActionView) {
                                c(true);
                            }
                        } else {
                            if ((i10 & 4) == 0) {
                                c(false);
                            }
                            if (!hVar.hasSubMenu()) {
                                m mVar3 = new m(this.f29429a, this, hVar);
                                hVar.f29470o = mVar3;
                                mVar3.setHeaderTitle(hVar.f29461e);
                            }
                            mVar = hVar.f29470o;
                            if (z10) {
                                abstractC6758b2.onPrepareSubMenu(mVar);
                            }
                            copyOnWriteArrayList = this.f29448u;
                            if (!copyOnWriteArrayList.isEmpty()) {
                                zG = jVar != null ? jVar.g(mVar) : false;
                                while (r8.hasNext()) {
                                    jVar2 = weakReference.get();
                                    if (jVar2 == null) {
                                        copyOnWriteArrayList.remove(weakReference);
                                    } else if (!zG) {
                                        zG = jVar2.g(mVar);
                                    }
                                }
                            }
                            zExpandActionView |= zG;
                            if (!zExpandActionView) {
                                c(true);
                            }
                        }
                        return zExpandActionView;
                    }
                    zExpandActionView = true;
                } else {
                    abstractC6758b = hVar.f29454A;
                    if (abstractC6758b == null && abstractC6758b.onPerformDefaultAction()) {
                        zExpandActionView = true;
                    } else {
                        zExpandActionView = false;
                    }
                }
            }
        } else {
            zExpandActionView = true;
        }
        abstractC6758b2 = hVar.f29454A;
        if (abstractC6758b2 == null && abstractC6758b2.hasSubMenu()) {
            z10 = true;
        } else {
            z10 = false;
        }
        if (hVar.c()) {
            zExpandActionView |= hVar.expandActionView();
            if (zExpandActionView) {
                c(true);
            }
        } else if (hVar.hasSubMenu() || z10) {
            if ((i10 & 4) == 0) {
                c(false);
            }
            if (!hVar.hasSubMenu()) {
                m mVar4 = new m(this.f29429a, this, hVar);
                hVar.f29470o = mVar4;
                mVar4.setHeaderTitle(hVar.f29461e);
            }
            mVar = hVar.f29470o;
            if (z10) {
                abstractC6758b2.onPrepareSubMenu(mVar);
            }
            copyOnWriteArrayList = this.f29448u;
            if (!copyOnWriteArrayList.isEmpty()) {
                if (jVar != null) {
                }
                while (r8.hasNext()) {
                    jVar2 = weakReference.get();
                    if (jVar2 == null) {
                        copyOnWriteArrayList.remove(weakReference);
                    } else if (!zG) {
                        zG = jVar2.g(mVar);
                    }
                }
            }
            zExpandActionView |= zG;
            if (!zExpandActionView) {
                c(true);
            }
        } else if ((i10 & 1) == 0) {
            c(true);
        }
        return zExpandActionView;
    }

    public final void r(j jVar) {
        CopyOnWriteArrayList<WeakReference<j>> copyOnWriteArrayList = this.f29448u;
        for (WeakReference<j> weakReference : copyOnWriteArrayList) {
            j jVar2 = weakReference.get();
            if (jVar2 == null || jVar2 == jVar) {
                copyOnWriteArrayList.remove(weakReference);
            }
        }
    }

    @Override // android.view.Menu
    public final void removeGroup(int i10) {
        ArrayList<h> arrayList = this.f29434f;
        int size = arrayList.size();
        int i11 = 0;
        int i12 = 0;
        while (true) {
            if (i12 >= size) {
                i12 = -1;
                break;
            } else if (arrayList.get(i12).f29458b == i10) {
                break;
            } else {
                i12++;
            }
        }
        if (i12 >= 0) {
            int size2 = arrayList.size() - i12;
            while (true) {
                int i13 = i11 + 1;
                if (i11 >= size2 || arrayList.get(i12).f29458b != i10) {
                    break;
                }
                if (i12 >= 0) {
                    ArrayList<h> arrayList2 = this.f29434f;
                    if (i12 < arrayList2.size()) {
                        arrayList2.remove(i12);
                    }
                }
                i11 = i13;
            }
            p(true);
        }
    }

    @Override // android.view.Menu
    public final void removeItem(int i10) {
        ArrayList<h> arrayList = this.f29434f;
        int size = arrayList.size();
        int i11 = 0;
        while (true) {
            if (i11 >= size) {
                i11 = -1;
                break;
            } else if (arrayList.get(i11).f29457a == i10) {
                break;
            } else {
                i11++;
            }
        }
        if (i11 >= 0) {
            ArrayList<h> arrayList2 = this.f29434f;
            if (i11 >= arrayList2.size()) {
                return;
            }
            arrayList2.remove(i11);
            p(true);
        }
    }

    public final void s(Bundle bundle) {
        MenuItem menuItemFindItem;
        if (bundle == null) {
            return;
        }
        SparseArray<Parcelable> sparseParcelableArray = bundle.getSparseParcelableArray(j());
        int size = this.f29434f.size();
        for (int i10 = 0; i10 < size; i10++) {
            MenuItem item = getItem(i10);
            View actionView = item.getActionView();
            if (actionView != null && actionView.getId() != -1) {
                actionView.restoreHierarchyState(sparseParcelableArray);
            }
            if (item.hasSubMenu()) {
                ((m) item.getSubMenu()).s(bundle);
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
        ArrayList<h> arrayList = this.f29434f;
        int size = arrayList.size();
        for (int i11 = 0; i11 < size; i11++) {
            h hVar = arrayList.get(i11);
            if (hVar.f29458b == i10) {
                hVar.d(z11);
                hVar.setCheckable(z10);
            }
        }
    }

    @Override // android.view.Menu
    public void setGroupDividerEnabled(boolean z10) {
        this.w = z10;
    }

    @Override // android.view.Menu
    public final void setGroupEnabled(int i10, boolean z10) {
        ArrayList<h> arrayList = this.f29434f;
        int size = arrayList.size();
        for (int i11 = 0; i11 < size; i11++) {
            h hVar = arrayList.get(i11);
            if (hVar.f29458b == i10) {
                hVar.setEnabled(z10);
            }
        }
    }

    @Override // android.view.Menu
    public final void setGroupVisible(int i10, boolean z10) {
        ArrayList<h> arrayList = this.f29434f;
        int size = arrayList.size();
        boolean z11 = false;
        for (int i11 = 0; i11 < size; i11++) {
            h hVar = arrayList.get(i11);
            if (hVar.f29458b == i10) {
                int i12 = hVar.f29478x;
                int i13 = (i12 & (-9)) | (z10 ? 0 : 8);
                hVar.f29478x = i13;
                if (i12 != i13) {
                    z11 = true;
                }
            }
        }
        if (z11) {
            p(true);
        }
    }

    @Override // android.view.Menu
    public void setQwertyMode(boolean z10) {
        this.f29431c = z10;
        p(false);
    }

    @Override // android.view.Menu
    public final int size() {
        return this.f29434f.size();
    }

    public final void t(Bundle bundle) {
        Parcelable parcelable;
        SparseArray sparseParcelableArray = bundle.getSparseParcelableArray("android:menu:presenters");
        if (sparseParcelableArray != null) {
            CopyOnWriteArrayList<WeakReference<j>> copyOnWriteArrayList = this.f29448u;
            if (copyOnWriteArrayList.isEmpty()) {
                return;
            }
            for (WeakReference<j> weakReference : copyOnWriteArrayList) {
                j jVar = weakReference.get();
                if (jVar == null) {
                    copyOnWriteArrayList.remove(weakReference);
                } else {
                    int id2 = jVar.getId();
                    if (id2 > 0 && (parcelable = (Parcelable) sparseParcelableArray.get(id2)) != null) {
                        jVar.f(parcelable);
                    }
                }
            }
        }
    }

    public final void u(Bundle bundle) {
        int size = this.f29434f.size();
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
                ((m) item.getSubMenu()).u(bundle);
            }
        }
        if (sparseArray != null) {
            bundle.putSparseParcelableArray(j(), sparseArray);
        }
    }

    public final void v(Bundle bundle) {
        Parcelable parcelableH;
        CopyOnWriteArrayList<WeakReference<j>> copyOnWriteArrayList = this.f29448u;
        if (copyOnWriteArrayList.isEmpty()) {
            return;
        }
        SparseArray<? extends Parcelable> sparseArray = new SparseArray<>();
        for (WeakReference<j> weakReference : copyOnWriteArrayList) {
            j jVar = weakReference.get();
            if (jVar == null) {
                copyOnWriteArrayList.remove(weakReference);
            } else {
                int id2 = jVar.getId();
                if (id2 > 0 && (parcelableH = jVar.h()) != null) {
                    sparseArray.put(id2, parcelableH);
                }
            }
        }
        bundle.putSparseParcelableArray("android:menu:presenters", sparseArray);
    }

    public final void w(int i10, CharSequence charSequence, int i11, Drawable drawable, View view) {
        if (view != null) {
            this.f29442o = view;
            this.f29440m = null;
            this.f29441n = null;
        } else {
            if (i10 > 0) {
                this.f29440m = this.f29430b.getText(i10);
            } else if (charSequence != null) {
                this.f29440m = charSequence;
            }
            if (i11 > 0) {
                this.f29441n = this.f29429a.getDrawable(i11);
            } else if (drawable != null) {
                this.f29441n = drawable;
            }
            this.f29442o = null;
        }
        p(false);
    }

    public final void x() {
        this.f29443p = false;
        if (this.f29444q) {
            this.f29444q = false;
            p(this.f29445r);
        }
    }

    public final void y() {
        if (this.f29443p) {
            return;
        }
        this.f29443p = true;
        this.f29444q = false;
        this.f29445r = false;
    }

    @Override // android.view.Menu
    public final MenuItem add(int i10) {
        return a(0, 0, 0, this.f29430b.getString(i10));
    }

    @Override // android.view.Menu
    public final SubMenu addSubMenu(int i10) {
        return addSubMenu(0, 0, 0, this.f29430b.getString(i10));
    }

    @Override // android.view.Menu
    public final MenuItem add(int i10, int i11, int i12, CharSequence charSequence) {
        return a(i10, i11, i12, charSequence);
    }

    @Override // android.view.Menu
    public SubMenu addSubMenu(int i10, int i11, int i12, CharSequence charSequence) {
        h hVarA = a(i10, i11, i12, charSequence);
        m mVar = new m(this.f29429a, this, hVarA);
        hVarA.f29470o = mVar;
        mVar.setHeaderTitle(hVarA.f29461e);
        return mVar;
    }

    @Override // android.view.Menu
    public final MenuItem add(int i10, int i11, int i12, int i13) {
        return a(i10, i11, i12, this.f29430b.getString(i13));
    }

    @Override // android.view.Menu
    public final SubMenu addSubMenu(int i10, int i11, int i12, int i13) {
        return addSubMenu(i10, i11, i12, this.f29430b.getString(i13));
    }

    public f k() {
        return this;
    }
}
