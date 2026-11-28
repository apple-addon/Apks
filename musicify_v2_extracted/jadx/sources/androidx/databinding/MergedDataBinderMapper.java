package androidx.databinding;

import android.view.View;
import java.util.HashSet;
import java.util.Iterator;
import java.util.concurrent.CopyOnWriteArrayList;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public class MergedDataBinderMapper extends e {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final HashSet f30550a = new HashSet();

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final CopyOnWriteArrayList f30551b = new CopyOnWriteArrayList();

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final CopyOnWriteArrayList f30552c = new CopyOnWriteArrayList();

    public final void a(e eVar) {
        if (this.f30550a.add(eVar.getClass())) {
            this.f30551b.add(eVar);
            Iterator<e> it = eVar.collectDependencies().iterator();
            while (it.hasNext()) {
                a(it.next());
            }
        }
    }

    public final boolean b() {
        CopyOnWriteArrayList<String> copyOnWriteArrayList = this.f30552c;
        boolean z10 = false;
        for (String str : copyOnWriteArrayList) {
            try {
                Class<?> cls = Class.forName(str);
                if (e.class.isAssignableFrom(cls)) {
                    a((e) cls.newInstance());
                    copyOnWriteArrayList.remove(str);
                    z10 = true;
                }
            } catch (ClassNotFoundException | IllegalAccessException | InstantiationException unused) {
            }
        }
        return z10;
    }

    @Override // androidx.databinding.e
    public final String convertBrIdToString(int i10) {
        Iterator it = this.f30551b.iterator();
        while (it.hasNext()) {
            String strConvertBrIdToString = ((e) it.next()).convertBrIdToString(i10);
            if (strConvertBrIdToString != null) {
                return strConvertBrIdToString;
            }
        }
        if (b()) {
            return convertBrIdToString(i10);
        }
        return null;
    }

    @Override // androidx.databinding.e
    public final ViewDataBinding getDataBinder(f fVar, View view, int i10) {
        Iterator it = this.f30551b.iterator();
        while (it.hasNext()) {
            ViewDataBinding dataBinder = ((e) it.next()).getDataBinder(fVar, view, i10);
            if (dataBinder != null) {
                return dataBinder;
            }
        }
        if (b()) {
            return getDataBinder(fVar, view, i10);
        }
        return null;
    }

    @Override // androidx.databinding.e
    public final int getLayoutId(String str) {
        Iterator it = this.f30551b.iterator();
        while (it.hasNext()) {
            int layoutId = ((e) it.next()).getLayoutId(str);
            if (layoutId != 0) {
                return layoutId;
            }
        }
        if (b()) {
            return getLayoutId(str);
        }
        return 0;
    }

    @Override // androidx.databinding.e
    public final ViewDataBinding getDataBinder(f fVar, View[] viewArr, int i10) {
        Iterator it = this.f30551b.iterator();
        while (it.hasNext()) {
            ViewDataBinding dataBinder = ((e) it.next()).getDataBinder(fVar, viewArr, i10);
            if (dataBinder != null) {
                return dataBinder;
            }
        }
        if (b()) {
            return getDataBinder(fVar, viewArr, i10);
        }
        return null;
    }
}
