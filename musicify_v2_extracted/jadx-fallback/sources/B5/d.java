package B5;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final class d implements androidx.recyclerview.widget.RecyclerView.p {
    @Override // androidx.recyclerview.widget.RecyclerView.p
    public final void b(android.view.View r1) {
            r0 = this;
            return
    }

    @Override // androidx.recyclerview.widget.RecyclerView.p
    public final void d(android.view.View r2) {
            r1 = this;
            android.view.ViewGroup$LayoutParams r1 = r2.getLayoutParams()
            androidx.recyclerview.widget.RecyclerView$o r1 = (androidx.recyclerview.widget.RecyclerView.o) r1
            int r2 = r1.width
            r0 = -1
            if (r2 != r0) goto L10
            int r1 = r1.height
            if (r1 != r0) goto L10
            return
        L10:
            java.lang.IllegalStateException r1 = new java.lang.IllegalStateException
            java.lang.String r2 = "Pages must fill the whole ViewPager2 (use match_parent)"
            r1.<init>(r2)
            throw r1
    }
}
