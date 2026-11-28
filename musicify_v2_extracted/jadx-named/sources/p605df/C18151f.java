package p605df;

import android.os.Bundle;
import android.view.View;
import android.view.accessibility.AccessibilityNodeInfo;
import com.google.android.material.bottomsheet.DialogC17562b;
import p943x2.C24879a;
import p965y2.C25281j;

/* JADX INFO: renamed from: df.f */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public final class C18151f extends C24879a {

    /* JADX INFO: renamed from: d */
    public final /* synthetic */ DialogC17562b f58387d;

    public C18151f(DialogC17562b dialogC17562b) {
        this.f58387d = dialogC17562b;
    }

    @Override // p943x2.C24879a
    /* JADX INFO: renamed from: d */
    public final void mo1513d(View view, C25281j c25281j) {
        View.AccessibilityDelegate accessibilityDelegate = this.f84688a;
        AccessibilityNodeInfo accessibilityNodeInfo = c25281j.f86683a;
        accessibilityDelegate.onInitializeAccessibilityNodeInfo(view, accessibilityNodeInfo);
        if (!this.f58387d.f55894k) {
            accessibilityNodeInfo.setDismissable(false);
        } else {
            c25281j.m31336a(1048576);
            accessibilityNodeInfo.setDismissable(true);
        }
    }

    @Override // p943x2.C24879a
    /* JADX INFO: renamed from: g */
    public final boolean mo1514g(View view, int i10, Bundle bundle) {
        if (i10 == 1048576) {
            DialogC17562b dialogC17562b = this.f58387d;
            if (dialogC17562b.f55894k) {
                dialogC17562b.cancel();
                return true;
            }
        }
        return super.mo1514g(view, i10, bundle);
    }
}
