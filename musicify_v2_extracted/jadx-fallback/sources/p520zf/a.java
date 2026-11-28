package p520zf;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public final class a implements android.view.View.OnAttachStateChangeListener {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ com.google.android.material.search.SearchBar f87506a;

    public a(com.google.android.material.search.SearchBar r1) {
            r0 = this;
            r0.<init>()
            r0.f87506a = r1
            return
    }

    @Override // android.view.View.OnAttachStateChangeListener
    public final void onViewAttachedToWindow(android.view.View r2) {
            r1 = this;
            com.google.android.material.search.SearchBar r1 = r1.f87506a
            y2.e r2 = new y2.e
            J4.k0 r0 = r1.f54942N0
            r2.<init>(r0)
            android.view.accessibility.AccessibilityManager r1 = r1.f54941M0
            r1.addTouchExplorationStateChangeListener(r2)
            return
    }

    @Override // android.view.View.OnAttachStateChangeListener
    public final void onViewDetachedFromWindow(android.view.View r2) {
            r1 = this;
            com.google.android.material.search.SearchBar r1 = r1.f87506a
            y2.e r2 = new y2.e
            J4.k0 r0 = r1.f54942N0
            r2.<init>(r0)
            android.view.accessibility.AccessibilityManager r1 = r1.f54941M0
            r1.removeTouchExplorationStateChangeListener(r2)
            return
    }
}
