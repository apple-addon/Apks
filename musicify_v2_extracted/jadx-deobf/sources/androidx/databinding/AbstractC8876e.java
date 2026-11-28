package androidx.databinding;

import android.view.View;
import java.util.Collections;
import java.util.List;

/* JADX INFO: renamed from: androidx.databinding.e */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public abstract class AbstractC8876e {
    public List<AbstractC8876e> collectDependencies() {
        return Collections.EMPTY_LIST;
    }

    public abstract String convertBrIdToString(int i10);

    public abstract ViewDataBinding getDataBinder(InterfaceC8877f interfaceC8877f, View view, int i10);

    public abstract ViewDataBinding getDataBinder(InterfaceC8877f interfaceC8877f, View[] viewArr, int i10);

    public abstract int getLayoutId(String str);
}
