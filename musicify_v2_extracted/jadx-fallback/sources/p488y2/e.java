package p488y2;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final class e implements android.view.accessibility.AccessibilityManager.TouchExplorationStateChangeListener {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final p488y2.d f84797a;

    public e(p488y2.d r1) {
            r0 = this;
            r0.<init>()
            r0.f84797a = r1
            return
    }

    public final boolean equals(java.lang.Object r2) {
            r1 = this;
            if (r1 != r2) goto L4
            r1 = 1
            return r1
        L4:
            boolean r0 = r2 instanceof p488y2.e
            if (r0 != 0) goto La
            r1 = 0
            return r1
        La:
            y2.e r2 = (p488y2.e) r2
            y2.d r1 = r1.f84797a
            y2.d r2 = r2.f84797a
            boolean r1 = r1.equals(r2)
            return r1
    }

    public final int hashCode() {
            r0 = this;
            y2.d r0 = r0.f84797a
            int r0 = r0.hashCode()
            return r0
    }

    @Override // android.view.accessibility.AccessibilityManager.TouchExplorationStateChangeListener
    public final void onTouchExplorationStateChanged(boolean r1) {
            r0 = this;
            y2.d r0 = r0.f84797a
            r0.onTouchExplorationStateChanged(r1)
            return
    }
}
