package androidx.appcompat.view.menu;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final class ExpandedMenuView extends android.widget.ListView implements androidx.appcompat.view.menu.f.b, androidx.appcompat.view.menu.k, android.widget.AdapterView.OnItemClickListener {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public static final int[] f29353b = null;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public androidx.appcompat.view.menu.f f29354a;

    static {
            r0 = 16842964(0x10100d4, float:2.3694152E-38)
            r1 = 16843049(0x1010129, float:2.369439E-38)
            int[] r0 = new int[]{r0, r1}
            androidx.appcompat.view.menu.ExpandedMenuView.f29353b = r0
            return
    }

    public ExpandedMenuView(android.content.Context r2, android.util.AttributeSet r3) {
            r1 = this;
            r0 = 16842868(0x1010074, float:2.3693883E-38)
            r1.<init>(r2, r3, r0)
            return
    }

    public ExpandedMenuView(android.content.Context r2, android.util.AttributeSet r3, int r4) {
            r1 = this;
            r1.<init>(r2, r3)
            r1.setOnItemClickListener(r1)
            int[] r0 = androidx.appcompat.view.menu.ExpandedMenuView.f29353b
            q.X r2 = p330q.X.f(r2, r3, r0, r4)
            android.content.res.TypedArray r3 = r2.f68786b
            r4 = 0
            boolean r0 = r3.hasValue(r4)
            if (r0 == 0) goto L1c
            android.graphics.drawable.Drawable r4 = r2.b(r4)
            r1.setBackgroundDrawable(r4)
        L1c:
            r4 = 1
            boolean r3 = r3.hasValue(r4)
            if (r3 == 0) goto L2a
            android.graphics.drawable.Drawable r3 = r2.b(r4)
            r1.setDivider(r3)
        L2a:
            r2.g()
            return
    }

    @Override // androidx.appcompat.view.menu.k
    public final void a(androidx.appcompat.view.menu.f r1) {
            r0 = this;
            r0.f29354a = r1
            return
    }

    @Override // androidx.appcompat.view.menu.f.b
    public final boolean d(androidx.appcompat.view.menu.h r3) {
            r2 = this;
            androidx.appcompat.view.menu.f r2 = r2.f29354a
            r0 = 0
            r1 = 0
            boolean r2 = r2.q(r3, r0, r1)
            return r2
    }

    public int getWindowAnimations() {
            r0 = this;
            r0 = 0
            return r0
    }

    @Override // android.widget.ListView, android.widget.AbsListView, android.widget.AdapterView, android.view.ViewGroup, android.view.View
    public final void onDetachedFromWindow() {
            r1 = this;
            super.onDetachedFromWindow()
            r0 = 0
            r1.setChildrenDrawingCacheEnabled(r0)
            return
    }

    @Override // android.widget.AdapterView.OnItemClickListener
    public final void onItemClick(android.widget.AdapterView r1, android.view.View r2, int r3, long r4) {
            r0 = this;
            android.widget.ListAdapter r1 = r0.getAdapter()
            java.lang.Object r1 = r1.getItem(r3)
            androidx.appcompat.view.menu.h r1 = (androidx.appcompat.view.menu.h) r1
            r0.d(r1)
            return
    }
}
