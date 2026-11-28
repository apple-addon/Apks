package Df;

import android.os.Bundle;
import android.view.View;
import android.view.accessibility.AccessibilityNodeInfo;
import com.google.android.material.snackbar.BaseTransientBottomBar;
import p468x2.C6757a;
import p488y2.j;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public final class e extends C6757a {

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final /* synthetic */ BaseTransientBottomBar f2861d;

    public e(BaseTransientBottomBar baseTransientBottomBar) {
        this.f2861d = baseTransientBottomBar;
    }

    @Override // p468x2.C6757a
    public final void d(View view, j jVar) {
        View.AccessibilityDelegate accessibilityDelegate = this.f82839a;
        AccessibilityNodeInfo accessibilityNodeInfo = jVar.f84798a;
        accessibilityDelegate.onInitializeAccessibilityNodeInfo(view, accessibilityNodeInfo);
        jVar.a(1048576);
        accessibilityNodeInfo.setDismissable(true);
    }

    @Override // p468x2.C6757a
    public final boolean g(View view, int i10, Bundle bundle) {
        if (i10 != 1048576) {
            return super.g(view, i10, bundle);
        }
        this.f2861d.b();
        return true;
    }
}
