package p081Df;

import android.os.Bundle;
import android.view.View;
import android.view.accessibility.AccessibilityNodeInfo;
import com.google.android.material.snackbar.BaseTransientBottomBar;
import p943x2.C24879a;
import p965y2.C25281j;

/* JADX INFO: renamed from: Df.e */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public final class C0854e extends C24879a {

    /* JADX INFO: renamed from: d */
    public final /* synthetic */ BaseTransientBottomBar f2863d;

    public C0854e(BaseTransientBottomBar baseTransientBottomBar) {
        this.f2863d = baseTransientBottomBar;
    }

    @Override // p943x2.C24879a
    /* JADX INFO: renamed from: d */
    public final void mo1513d(View view, C25281j c25281j) {
        View.AccessibilityDelegate accessibilityDelegate = this.f84688a;
        AccessibilityNodeInfo accessibilityNodeInfo = c25281j.f86683a;
        accessibilityDelegate.onInitializeAccessibilityNodeInfo(view, accessibilityNodeInfo);
        c25281j.m31336a(1048576);
        accessibilityNodeInfo.setDismissable(true);
    }

    @Override // p943x2.C24879a
    /* JADX INFO: renamed from: g */
    public final boolean mo1514g(View view, int i10, Bundle bundle) {
        if (i10 != 1048576) {
            return super.mo1514g(view, i10, bundle);
        }
        this.f2863d.mo22481b();
        return true;
    }
}
