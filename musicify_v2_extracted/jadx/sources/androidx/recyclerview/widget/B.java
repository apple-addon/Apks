package androidx.recyclerview.widget;

import android.view.View;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final class B {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ RecyclerView f33045a;

    public B(RecyclerView recyclerView) {
        this.f33045a = recyclerView;
    }

    public final void a(int i10) {
        RecyclerView recyclerView = this.f33045a;
        View childAt = recyclerView.getChildAt(i10);
        if (childAt != null) {
            recyclerView.r(childAt);
            childAt.clearAnimation();
        }
        recyclerView.removeViewAt(i10);
    }
}
