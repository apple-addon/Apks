package com.airbnb.epoxy.databinding;

import android.util.SparseArray;
import android.util.SparseIntArray;
import android.view.View;
import androidx.databinding.AbstractC8876e;
import androidx.databinding.InterfaceC8877f;
import androidx.databinding.ViewDataBinding;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public class DataBinderMapperImpl extends AbstractC8876e {

    /* JADX INFO: renamed from: a */
    public static final SparseIntArray f38059a = new SparseIntArray(0);

    /* JADX INFO: renamed from: com.airbnb.epoxy.databinding.DataBinderMapperImpl$a */
    /* JADX INFO: compiled from: MusicApp */
    public static class C10416a {

        /* JADX INFO: renamed from: a */
        public static final SparseArray<String> f38060a;

        static {
            SparseArray<String> sparseArray = new SparseArray<>(1);
            f38060a = sparseArray;
            sparseArray.put(0, "_all");
        }
    }

    /* JADX INFO: renamed from: com.airbnb.epoxy.databinding.DataBinderMapperImpl$b */
    /* JADX INFO: compiled from: MusicApp */
    public static class C10417b {

        /* JADX INFO: renamed from: a */
        public static final HashMap<String, Integer> f38061a = new HashMap<>(0);
    }

    @Override // androidx.databinding.AbstractC8876e
    public final List<AbstractC8876e> collectDependencies() {
        ArrayList arrayList = new ArrayList(1);
        arrayList.add(new androidx.databinding.library.baseAdapters.DataBinderMapperImpl());
        return arrayList;
    }

    @Override // androidx.databinding.AbstractC8876e
    public final String convertBrIdToString(int i10) {
        return C10416a.f38060a.get(i10);
    }

    @Override // androidx.databinding.AbstractC8876e
    public final ViewDataBinding getDataBinder(InterfaceC8877f interfaceC8877f, View view, int i10) {
        if (f38059a.get(i10) <= 0 || view.getTag() != null) {
            return null;
        }
        throw new RuntimeException("view must have a tag");
    }

    @Override // androidx.databinding.AbstractC8876e
    public final int getLayoutId(String str) {
        Integer num;
        if (str == null || (num = C10417b.f38061a.get(str)) == null) {
            return 0;
        }
        return num.intValue();
    }

    @Override // androidx.databinding.AbstractC8876e
    public final ViewDataBinding getDataBinder(InterfaceC8877f interfaceC8877f, View[] viewArr, int i10) {
        if (viewArr == null || viewArr.length == 0 || f38059a.get(i10) <= 0 || viewArr[0].getTag() != null) {
            return null;
        }
        throw new RuntimeException("view must have a tag");
    }
}
