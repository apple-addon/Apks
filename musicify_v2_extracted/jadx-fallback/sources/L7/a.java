package L7;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
public final class a extends android.view.View.AccessibilityDelegate {
    @Override // android.view.View.AccessibilityDelegate
    public final void onInitializeAccessibilityNodeInfo(android.view.View r2, android.view.accessibility.AccessibilityNodeInfo r3) {
            r1 = this;
            java.lang.String r0 = "host"
            kotlin.jvm.internal.l.g(r2, r0)
            java.lang.String r0 = "info"
            kotlin.jvm.internal.l.g(r3, r0)
            super.onInitializeAccessibilityNodeInfo(r2, r3)
            android.view.accessibility.AccessibilityNodeInfo$AccessibilityAction r1 = android.view.accessibility.AccessibilityNodeInfo.AccessibilityAction.ACTION_CLICK
            r3.removeAction(r1)
            r1 = 0
            r3.setClickable(r1)
            return
    }
}
