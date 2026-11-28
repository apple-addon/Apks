package p488y2;

import android.os.Bundle;
import android.view.accessibility.AccessibilityNodeInfo;
import android.view.accessibility.AccessibilityNodeProvider;
import java.util.List;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public class k {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final AccessibilityNodeProvider f84821a;

    /* JADX INFO: compiled from: MusicApp */
    public static class a extends AccessibilityNodeProvider {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final k f84822a;

        public a(k kVar) {
            this.f84822a = kVar;
        }

        @Override // android.view.accessibility.AccessibilityNodeProvider
        public final AccessibilityNodeInfo createAccessibilityNodeInfo(int i10) {
            j jVarB = this.f84822a.b(i10);
            if (jVarB == null) {
                return null;
            }
            return jVarB.f84798a;
        }

        @Override // android.view.accessibility.AccessibilityNodeProvider
        public final List<AccessibilityNodeInfo> findAccessibilityNodeInfosByText(String str, int i10) {
            this.f84822a.getClass();
            return null;
        }

        @Override // android.view.accessibility.AccessibilityNodeProvider
        public final AccessibilityNodeInfo findFocus(int i10) {
            j jVarC = this.f84822a.c(i10);
            if (jVarC == null) {
                return null;
            }
            return jVarC.f84798a;
        }

        @Override // android.view.accessibility.AccessibilityNodeProvider
        public final boolean performAction(int i10, int i11, Bundle bundle) {
            return this.f84822a.d(i10, i11, bundle);
        }
    }

    /* JADX INFO: compiled from: MusicApp */
    public static class b extends a {
        @Override // android.view.accessibility.AccessibilityNodeProvider
        public final void addExtraDataToAccessibilityNodeInfo(int i10, AccessibilityNodeInfo accessibilityNodeInfo, String str, Bundle bundle) {
            this.f84822a.a(i10, new j(accessibilityNodeInfo), str, bundle);
        }
    }

    public k() {
        this.f84821a = new b(this);
    }

    public j b(int i10) {
        return null;
    }

    public j c(int i10) {
        return null;
    }

    public boolean d(int i10, int i11, Bundle bundle) {
        return false;
    }

    public k(AccessibilityNodeProvider accessibilityNodeProvider) {
        this.f84821a = accessibilityNodeProvider;
    }

    public void a(int i10, j jVar, String str, Bundle bundle) {
    }
}
