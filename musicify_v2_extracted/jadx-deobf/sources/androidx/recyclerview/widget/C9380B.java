package androidx.recyclerview.widget;

import android.view.View;

/* JADX INFO: renamed from: androidx.recyclerview.widget.B */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final class C9380B {

    /* JADX INFO: renamed from: a */
    public final /* synthetic */ RecyclerView f33546a;

    public C9380B(RecyclerView recyclerView) {
        this.f33546a = recyclerView;
    }

    /* JADX INFO: renamed from: a */
    public final void m13297a(int i10) {
        RecyclerView recyclerView = this.f33546a;
        View childAt = recyclerView.getChildAt(i10);
        if (childAt != null) {
            recyclerView.m13492r(childAt);
            childAt.clearAnimation();
        }
        recyclerView.removeViewAt(i10);
    }
}
