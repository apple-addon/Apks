package p965y2;

import android.os.Bundle;
import android.view.accessibility.AccessibilityNodeInfo;
import android.view.accessibility.AccessibilityNodeProvider;
import java.util.List;

/* JADX INFO: renamed from: y2.k */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public class C25282k {

    /* JADX INFO: renamed from: a */
    public final AccessibilityNodeProvider f86707a;

    /* JADX INFO: renamed from: y2.k$a */
    /* JADX INFO: compiled from: MusicApp */
    public static class a extends AccessibilityNodeProvider {

        /* JADX INFO: renamed from: a */
        public final C25282k f86708a;

        public a(C25282k c25282k) {
            this.f86708a = c25282k;
        }

        @Override // android.view.accessibility.AccessibilityNodeProvider
        public final AccessibilityNodeInfo createAccessibilityNodeInfo(int i10) {
            C25281j c25281jMo3138b = this.f86708a.mo3138b(i10);
            if (c25281jMo3138b == null) {
                return null;
            }
            return c25281jMo3138b.f86683a;
        }

        @Override // android.view.accessibility.AccessibilityNodeProvider
        public final List<AccessibilityNodeInfo> findAccessibilityNodeInfosByText(String str, int i10) {
            this.f86708a.getClass();
            return null;
        }

        @Override // android.view.accessibility.AccessibilityNodeProvider
        public final AccessibilityNodeInfo findFocus(int i10) {
            C25281j c25281jMo3139c = this.f86708a.mo3139c(i10);
            if (c25281jMo3139c == null) {
                return null;
            }
            return c25281jMo3139c.f86683a;
        }

        @Override // android.view.accessibility.AccessibilityNodeProvider
        public final boolean performAction(int i10, int i11, Bundle bundle) {
            return this.f86708a.mo3140d(i10, i11, bundle);
        }
    }

    /* JADX INFO: renamed from: y2.k$b */
    /* JADX INFO: compiled from: MusicApp */
    public static class b extends a {
        @Override // android.view.accessibility.AccessibilityNodeProvider
        public final void addExtraDataToAccessibilityNodeInfo(int i10, AccessibilityNodeInfo accessibilityNodeInfo, String str, Bundle bundle) {
            this.f86708a.mo11526a(i10, new C25281j(accessibilityNodeInfo), str, bundle);
        }
    }

    public C25282k() {
        this.f86707a = new b(this);
    }

    /* JADX INFO: renamed from: b */
    public C25281j mo3138b(int i10) {
        return null;
    }

    /* JADX INFO: renamed from: c */
    public C25281j mo3139c(int i10) {
        return null;
    }

    /* JADX INFO: renamed from: d */
    public boolean mo3140d(int i10, int i11, Bundle bundle) {
        return false;
    }

    public C25282k(AccessibilityNodeProvider accessibilityNodeProvider) {
        this.f86707a = accessibilityNodeProvider;
    }

    /* JADX INFO: renamed from: a */
    public void mo11526a(int i10, C25281j c25281j, String str, Bundle bundle) {
    }
}
