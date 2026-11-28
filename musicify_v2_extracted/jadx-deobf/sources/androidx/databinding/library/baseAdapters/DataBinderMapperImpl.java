package androidx.databinding.library.baseAdapters;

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
    public static final SparseIntArray f31043a = new SparseIntArray(0);

    /* JADX INFO: renamed from: androidx.databinding.library.baseAdapters.DataBinderMapperImpl$a */
    /* JADX INFO: compiled from: MusicApp */
    public static class C8884a {

        /* JADX INFO: renamed from: a */
        public static final SparseArray<String> f31044a;

        static {
            SparseArray<String> sparseArray = new SparseArray<>(1);
            f31044a = sparseArray;
            sparseArray.put(0, "_all");
        }
    }

    /* JADX INFO: renamed from: androidx.databinding.library.baseAdapters.DataBinderMapperImpl$b */
    /* JADX INFO: compiled from: MusicApp */
    public static class C8885b {

        /* JADX INFO: renamed from: a */
        public static final HashMap<String, Integer> f31045a = new HashMap<>(0);
    }

    @Override // androidx.databinding.AbstractC8876e
    public final List<AbstractC8876e> collectDependencies() {
        return new ArrayList(0);
    }

    @Override // androidx.databinding.AbstractC8876e
    public final String convertBrIdToString(int i10) {
        return C8884a.f31044a.get(i10);
    }

    @Override // androidx.databinding.AbstractC8876e
    public final ViewDataBinding getDataBinder(InterfaceC8877f interfaceC8877f, View view, int i10) {
        if (f31043a.get(i10) <= 0 || view.getTag() != null) {
            return null;
        }
        throw new RuntimeException("view must have a tag");
    }

    @Override // androidx.databinding.AbstractC8876e
    public final int getLayoutId(String str) {
        Integer num;
        if (str == null || (num = C8885b.f31045a.get(str)) == null) {
            return 0;
        }
        return num.intValue();
    }

    @Override // androidx.databinding.AbstractC8876e
    public final ViewDataBinding getDataBinder(InterfaceC8877f interfaceC8877f, View[] viewArr, int i10) {
        if (viewArr == null || viewArr.length == 0 || f31043a.get(i10) <= 0 || viewArr[0].getTag() != null) {
            return null;
        }
        throw new RuntimeException("view must have a tag");
    }
}
