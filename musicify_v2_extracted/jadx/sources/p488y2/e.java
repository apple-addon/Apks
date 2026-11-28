package p488y2;

import android.view.accessibility.AccessibilityManager;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final class e implements AccessibilityManager.TouchExplorationStateChangeListener {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final d f84797a;

    public e(d dVar) {
        this.f84797a = dVar;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof e) {
            return this.f84797a.equals(((e) obj).f84797a);
        }
        return false;
    }

    public final int hashCode() {
        return this.f84797a.hashCode();
    }

    @Override // android.view.accessibility.AccessibilityManager.TouchExplorationStateChangeListener
    public final void onTouchExplorationStateChanged(boolean z10) {
        this.f84797a.onTouchExplorationStateChanged(z10);
    }
}
