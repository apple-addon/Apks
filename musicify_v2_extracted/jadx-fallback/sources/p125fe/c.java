package p125fe;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public final class c extends android.view.View.AccessibilityDelegate {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ com.google.android.gms.cast.framework.media.widget.CastSeekBar f58118a;

    public /* synthetic */ c(com.google.android.gms.cast.framework.media.widget.CastSeekBar r1) {
            r0 = this;
            r0.f58118a = r1
            r0.<init>()
            return
    }

    @Override // android.view.View.AccessibilityDelegate
    public final void onInitializeAccessibilityEvent(android.view.View r1, android.view.accessibility.AccessibilityEvent r2) {
            r0 = this;
            super.onInitializeAccessibilityEvent(r1, r2)
            java.lang.Class<android.widget.SeekBar> r1 = android.widget.SeekBar.class
            java.lang.String r1 = r1.getName()
            r2.setClassName(r1)
            com.google.android.gms.cast.framework.media.widget.CastSeekBar r0 = r0.f58118a
            fe.b r1 = r0.f52808a
            int r1 = r1.f58117a
            r2.setItemCount(r1)
            int r0 = r0.getProgress()
            r2.setCurrentItemIndex(r0)
            return
    }

    @Override // android.view.View.AccessibilityDelegate
    public final void onInitializeAccessibilityNodeInfo(android.view.View r1, android.view.accessibility.AccessibilityNodeInfo r2) {
            r0 = this;
            super.onInitializeAccessibilityNodeInfo(r1, r2)
            java.lang.Class<android.widget.SeekBar> r0 = android.widget.SeekBar.class
            java.lang.String r0 = r0.getName()
            r2.setClassName(r0)
            boolean r0 = r1.isEnabled()
            if (r0 == 0) goto L1c
            r0 = 4096(0x1000, float:5.74E-42)
            r2.addAction(r0)
            r0 = 8192(0x2000, float:1.148E-41)
            r2.addAction(r0)
        L1c:
            return
    }

    @Override // android.view.View.AccessibilityDelegate
    public final boolean performAccessibilityAction(android.view.View r3, int r4, android.os.Bundle r5) {
            r2 = this;
            boolean r0 = r3.isEnabled()
            r1 = 0
            if (r0 != 0) goto L8
            goto L18
        L8:
            boolean r3 = super.performAccessibilityAction(r3, r4, r5)
            if (r3 == 0) goto L10
            r2 = 1
            return r2
        L10:
            r3 = 4096(0x1000, float:5.74E-42)
            if (r4 == r3) goto L19
            r3 = 8192(0x2000, float:1.148E-41)
            if (r4 == r3) goto L19
        L18:
            return r1
        L19:
            com.google.android.gms.cast.framework.media.widget.CastSeekBar r2 = r2.f58118a
            r2.getClass()
            fe.b r3 = r2.f52808a
            int r3 = r3.f58117a
            r2.getProgress()
            fe.b r2 = r2.f52808a
            r2.getClass()
            return r1
    }
}
