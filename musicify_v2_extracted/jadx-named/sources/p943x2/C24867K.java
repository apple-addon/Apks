package p943x2;

import android.view.View;
import android.view.ViewGroup;

/* JADX INFO: renamed from: x2.K */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final class C24867K {
    /* JADX INFO: renamed from: a */
    public static final View m30968a(ViewGroup viewGroup) {
        View childAt = viewGroup.getChildAt(0);
        if (childAt != null) {
            return childAt;
        }
        throw new IndexOutOfBoundsException("Index: 0, Size: " + viewGroup.getChildCount());
    }
}
