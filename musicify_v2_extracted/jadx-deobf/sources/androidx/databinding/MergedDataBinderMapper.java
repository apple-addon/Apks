package androidx.databinding;

import android.view.View;
import java.util.HashSet;
import java.util.Iterator;
import java.util.concurrent.CopyOnWriteArrayList;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public class MergedDataBinderMapper extends AbstractC8876e {

    /* JADX INFO: renamed from: a */
    public final HashSet f31003a = new HashSet();

    /* JADX INFO: renamed from: b */
    public final CopyOnWriteArrayList f31004b = new CopyOnWriteArrayList();

    /* JADX INFO: renamed from: c */
    public final CopyOnWriteArrayList f31005c = new CopyOnWriteArrayList();

    /* JADX INFO: renamed from: a */
    public final void m11669a(AbstractC8876e abstractC8876e) {
        if (this.f31003a.add(abstractC8876e.getClass())) {
            this.f31004b.add(abstractC8876e);
            Iterator<AbstractC8876e> it = abstractC8876e.collectDependencies().iterator();
            while (it.hasNext()) {
                m11669a(it.next());
            }
        }
    }

    /* JADX INFO: renamed from: b */
    public final boolean m11670b() {
        CopyOnWriteArrayList<String> copyOnWriteArrayList = this.f31005c;
        boolean z10 = false;
        for (String str : copyOnWriteArrayList) {
            try {
                Class<?> cls = Class.forName(str);
                if (AbstractC8876e.class.isAssignableFrom(cls)) {
                    m11669a((AbstractC8876e) cls.newInstance());
                    copyOnWriteArrayList.remove(str);
                    z10 = true;
                }
            } catch (ClassNotFoundException | IllegalAccessException | InstantiationException unused) {
            }
        }
        return z10;
    }

    @Override // androidx.databinding.AbstractC8876e
    public final String convertBrIdToString(int i10) {
        Iterator it = this.f31004b.iterator();
        while (it.hasNext()) {
            String strConvertBrIdToString = ((AbstractC8876e) it.next()).convertBrIdToString(i10);
            if (strConvertBrIdToString != null) {
                return strConvertBrIdToString;
            }
        }
        if (m11670b()) {
            return convertBrIdToString(i10);
        }
        return null;
    }

    @Override // androidx.databinding.AbstractC8876e
    public final ViewDataBinding getDataBinder(InterfaceC8877f interfaceC8877f, View view, int i10) {
        Iterator it = this.f31004b.iterator();
        while (it.hasNext()) {
            ViewDataBinding dataBinder = ((AbstractC8876e) it.next()).getDataBinder(interfaceC8877f, view, i10);
            if (dataBinder != null) {
                return dataBinder;
            }
        }
        if (m11670b()) {
            return getDataBinder(interfaceC8877f, view, i10);
        }
        return null;
    }

    @Override // androidx.databinding.AbstractC8876e
    public final int getLayoutId(String str) {
        Iterator it = this.f31004b.iterator();
        while (it.hasNext()) {
            int layoutId = ((AbstractC8876e) it.next()).getLayoutId(str);
            if (layoutId != 0) {
                return layoutId;
            }
        }
        if (m11670b()) {
            return getLayoutId(str);
        }
        return 0;
    }

    @Override // androidx.databinding.AbstractC8876e
    public final ViewDataBinding getDataBinder(InterfaceC8877f interfaceC8877f, View[] viewArr, int i10) {
        Iterator it = this.f31004b.iterator();
        while (it.hasNext()) {
            ViewDataBinding dataBinder = ((AbstractC8876e) it.next()).getDataBinder(interfaceC8877f, viewArr, i10);
            if (dataBinder != null) {
                return dataBinder;
            }
        }
        if (m11670b()) {
            return getDataBinder(interfaceC8877f, viewArr, i10);
        }
        return null;
    }
}
