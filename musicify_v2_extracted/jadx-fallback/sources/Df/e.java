package Df;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public final class e extends p468x2.C6757a {

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final /* synthetic */ com.google.android.material.snackbar.BaseTransientBottomBar f2861d;

    public e(com.google.android.material.snackbar.BaseTransientBottomBar r1) {
            r0 = this;
            r0.f2861d = r1
            r0.<init>()
            return
    }

    @Override // p468x2.C6757a
    public final void d(android.view.View r2, p488y2.j r3) {
            r1 = this;
            android.view.View$AccessibilityDelegate r1 = r1.f82839a
            android.view.accessibility.AccessibilityNodeInfo r0 = r3.f84798a
            r1.onInitializeAccessibilityNodeInfo(r2, r0)
            r1 = 1048576(0x100000, float:1.469368E-39)
            r3.a(r1)
            r1 = 1
            r0.setDismissable(r1)
            return
    }

    @Override // p468x2.C6757a
    public final boolean g(android.view.View r2, int r3, android.os.Bundle r4) {
            r1 = this;
            r0 = 1048576(0x100000, float:1.469368E-39)
            if (r3 != r0) goto Lb
            com.google.android.material.snackbar.BaseTransientBottomBar r1 = r1.f2861d
            r1.b()
            r1 = 1
            return r1
        Lb:
            boolean r1 = super.g(r2, r3, r4)
            return r1
    }
}
