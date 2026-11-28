package p083df;

import android.os.Bundle;
import android.view.View;
import android.view.accessibility.AccessibilityNodeInfo;
import com.google.android.material.bottomsheet.b;
import p468x2.C6757a;
import p488y2.j;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public final class f extends C6757a {

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final /* synthetic */ b f56878d;

    public f(b bVar) {
        this.f56878d = bVar;
    }

    @Override // p468x2.C6757a
    public final void d(View view, j jVar) {
        View.AccessibilityDelegate accessibilityDelegate = this.f82839a;
        AccessibilityNodeInfo accessibilityNodeInfo = jVar.f84798a;
        accessibilityDelegate.onInitializeAccessibilityNodeInfo(view, accessibilityNodeInfo);
        if (!this.f56878d.f54444k) {
            accessibilityNodeInfo.setDismissable(false);
        } else {
            jVar.a(1048576);
            accessibilityNodeInfo.setDismissable(true);
        }
    }

    @Override // p468x2.C6757a
    public final boolean g(View view, int i10, Bundle bundle) {
        if (i10 == 1048576) {
            b bVar = this.f56878d;
            if (bVar.f54444k) {
                bVar.cancel();
                return true;
            }
        }
        return super.g(view, i10, bundle);
    }
}
