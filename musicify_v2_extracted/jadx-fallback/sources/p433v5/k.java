package p433v5;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
@android.annotation.SuppressLint({"ViewConstructor"})
public final class k extends android.widget.FrameLayout {

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public static final /* synthetic */ int f77316c = 0;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public android.view.ViewGroup f77317a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public boolean f77318b;

    public static void a(android.view.View r2, java.util.ArrayList<android.view.View> r3) {
            android.view.ViewParent r0 = r2.getParent()
            boolean r1 = r0 instanceof android.view.ViewGroup
            if (r1 == 0) goto Ld
            android.view.View r0 = (android.view.View) r0
            a(r0, r3)
        Ld:
            r3.add(r2)
            return
    }

    @Override // android.view.ViewGroup
    public final void onViewAdded(android.view.View r2) {
            r1 = this;
            boolean r0 = r1.f77318b
            if (r0 == 0) goto L8
            super.onViewAdded(r2)
            return
        L8:
            java.lang.IllegalStateException r1 = new java.lang.IllegalStateException
            java.lang.String r2 = "This GhostViewHolder is detached!"
            r1.<init>(r2)
            throw r1
    }

    @Override // android.view.ViewGroup
    public final void onViewRemoved(android.view.View r4) {
            r3 = this;
            super.onViewRemoved(r4)
            int r0 = r3.getChildCount()
            r1 = 1
            r2 = 0
            if (r0 != r1) goto L11
            android.view.View r0 = r3.getChildAt(r2)
            if (r0 == r4) goto L17
        L11:
            int r4 = r3.getChildCount()
            if (r4 != 0) goto L29
        L17:
            r4 = 2131362833(0x7f0a0411, float:1.8345458E38)
            r0 = 0
            android.view.ViewGroup r1 = r3.f77317a
            r1.setTag(r4, r0)
            android.view.ViewGroupOverlay r4 = r1.getOverlay()
            r4.remove(r3)
            r3.f77318b = r2
        L29:
            return
    }
}
