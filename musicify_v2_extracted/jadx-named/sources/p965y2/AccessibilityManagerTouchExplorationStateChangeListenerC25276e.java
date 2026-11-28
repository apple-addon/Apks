package p965y2;

import android.view.accessibility.AccessibilityManager;

/* JADX INFO: renamed from: y2.e */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final class AccessibilityManagerTouchExplorationStateChangeListenerC25276e implements AccessibilityManager.TouchExplorationStateChangeListener {

    /* JADX INFO: renamed from: a */
    public final InterfaceC25275d f86682a;

    public AccessibilityManagerTouchExplorationStateChangeListenerC25276e(InterfaceC25275d interfaceC25275d) {
        this.f86682a = interfaceC25275d;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof AccessibilityManagerTouchExplorationStateChangeListenerC25276e) {
            return this.f86682a.equals(((AccessibilityManagerTouchExplorationStateChangeListenerC25276e) obj).f86682a);
        }
        return false;
    }

    public final int hashCode() {
        return this.f86682a.hashCode();
    }

    @Override // android.view.accessibility.AccessibilityManager.TouchExplorationStateChangeListener
    public final void onTouchExplorationStateChanged(boolean z10) {
        this.f86682a.onTouchExplorationStateChanged(z10);
    }
}
