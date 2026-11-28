package p083df;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public final class f extends p468x2.C6757a {

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final /* synthetic */ com.google.android.material.bottomsheet.b f56878d;

    public f(com.google.android.material.bottomsheet.b r1) {
            r0 = this;
            r0.f56878d = r1
            r0.<init>()
            return
    }

    @Override // p468x2.C6757a
    public final void d(android.view.View r3, p488y2.j r4) {
            r2 = this;
            android.view.View$AccessibilityDelegate r0 = r2.f82839a
            android.view.accessibility.AccessibilityNodeInfo r1 = r4.f84798a
            r0.onInitializeAccessibilityNodeInfo(r3, r1)
            com.google.android.material.bottomsheet.b r2 = r2.f56878d
            boolean r2 = r2.f54444k
            if (r2 == 0) goto L17
            r2 = 1048576(0x100000, float:1.469368E-39)
            r4.a(r2)
            r2 = 1
            r1.setDismissable(r2)
            return
        L17:
            r2 = 0
            r1.setDismissable(r2)
            return
    }

    @Override // p468x2.C6757a
    public final boolean g(android.view.View r3, int r4, android.os.Bundle r5) {
            r2 = this;
            r0 = 1048576(0x100000, float:1.469368E-39)
            if (r4 != r0) goto Lf
            com.google.android.material.bottomsheet.b r0 = r2.f56878d
            boolean r1 = r0.f54444k
            if (r1 == 0) goto Lf
            r0.cancel()
            r2 = 1
            return r2
        Lf:
            boolean r2 = super.g(r3, r4, r5)
            return r2
    }
}
