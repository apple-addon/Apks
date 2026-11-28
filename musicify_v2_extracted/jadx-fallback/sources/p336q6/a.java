package p336q6;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final class a implements android.view.ViewTreeObserver.OnGlobalLayoutListener {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ android.view.View f69399a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ com.airbnb.epoxy.stickyheader.StickyHeaderLinearLayoutManager f69400b;

    public a(android.view.View r1, com.airbnb.epoxy.stickyheader.StickyHeaderLinearLayoutManager r2) {
            r0 = this;
            r0.<init>()
            r0.f69399a = r1
            r0.f69400b = r2
            return
    }

    @Override // android.view.ViewTreeObserver.OnGlobalLayoutListener
    public final void onGlobalLayout() {
            r3 = this;
            android.view.View r0 = r3.f69399a
            android.view.ViewTreeObserver r0 = r0.getViewTreeObserver()
            r0.removeOnGlobalLayoutListener(r3)
            com.airbnb.epoxy.stickyheader.StickyHeaderLinearLayoutManager r3 = r3.f69400b
            int r0 = r3.f37545n0
            r1 = -1
            if (r0 == r1) goto L1b
            int r2 = r3.f37546o0
            r3.u1(r0, r2)
            r3.f37545n0 = r1
            r0 = -2147483648(0xffffffff80000000, float:-0.0)
            r3.f37546o0 = r0
        L1b:
            return
    }
}
