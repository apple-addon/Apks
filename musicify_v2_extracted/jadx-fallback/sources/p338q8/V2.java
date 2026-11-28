package p338q8;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
public final class V2 extends android.view.View.AccessibilityDelegate {
    @Override // android.view.View.AccessibilityDelegate
    public final void onInitializeAccessibilityNodeInfo(android.view.View r2, android.view.accessibility.AccessibilityNodeInfo r3) {
            r1 = this;
            super.onInitializeAccessibilityNodeInfo(r2, r3)
            android.view.accessibility.AccessibilityNodeInfo$AccessibilityAction r1 = new android.view.accessibility.AccessibilityNodeInfo$AccessibilityAction
            android.content.Context r2 = r2.getContext()
            r0 = 2132017699(0x7f140223, float:1.9673684E38)
            java.lang.String r2 = r2.getString(r0)
            r0 = 16
            r1.<init>(r0, r2)
            r3.addAction(r1)
            return
    }
}
