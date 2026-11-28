package p808p1;

import android.view.View;
import android.view.accessibility.AccessibilityNodeInfo;
import androidx.compose.p555ui.platform.ViewOnAttachStateChangeListenerC8825b;
import androidx.compose.p555ui.platform.ViewTreeObserverOnGlobalLayoutListenerC8824a;
import p358R1.C4923b;
import p786o1.C20956E;
import p943x2.C24879a;
import p965y2.C25281j;

/* JADX INFO: renamed from: p1.m */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final class C21464m extends C24879a {

    /* JADX INFO: renamed from: d */
    public final /* synthetic */ ViewTreeObserverOnGlobalLayoutListenerC8824a f69633d;

    /* JADX INFO: renamed from: e */
    public final /* synthetic */ C20956E f69634e;

    /* JADX INFO: renamed from: f */
    public final /* synthetic */ ViewTreeObserverOnGlobalLayoutListenerC8824a f69635f;

    public C21464m(ViewTreeObserverOnGlobalLayoutListenerC8824a viewTreeObserverOnGlobalLayoutListenerC8824a, C20956E c20956e, ViewTreeObserverOnGlobalLayoutListenerC8824a viewTreeObserverOnGlobalLayoutListenerC8824a2) {
        this.f69633d = viewTreeObserverOnGlobalLayoutListenerC8824a;
        this.f69634e = c20956e;
        this.f69635f = viewTreeObserverOnGlobalLayoutListenerC8824a2;
    }

    /* JADX WARN: Code duplicated, block: B:19:0x004a  */
    @Override // p943x2.C24879a
    /* JADX INFO: renamed from: d */
    public final void mo1513d(View view, C25281j c25281j) {
        View.AccessibilityDelegate accessibilityDelegate = this.f84688a;
        AccessibilityNodeInfo accessibilityNodeInfo = c25281j.f86683a;
        accessibilityDelegate.onInitializeAccessibilityNodeInfo(view, accessibilityNodeInfo);
        ViewTreeObserverOnGlobalLayoutListenerC8824a viewTreeObserverOnGlobalLayoutListenerC8824a = this.f69633d;
        ViewOnAttachStateChangeListenerC8825b viewOnAttachStateChangeListenerC8825b = viewTreeObserverOnGlobalLayoutListenerC8824a.f30483d0;
        if (viewOnAttachStateChangeListenerC8825b.m11523v()) {
            accessibilityNodeInfo.setVisibleToUser(false);
        }
        C20956E c20956e = this.f69634e;
        C20956E c20956eM27563H = c20956e.m27563H();
        while (true) {
            if (c20956eM27563H == null) {
                c20956eM27563H = null;
                break;
            } else if (c20956eM27563H.f68163i0.m27708d(8)) {
                break;
            } else {
                c20956eM27563H = c20956eM27563H.m27563H();
            }
        }
        Integer numValueOf = c20956eM27563H != null ? Integer.valueOf(c20956eM27563H.f68149b) : null;
        if (numValueOf != null) {
            if (numValueOf.intValue() == viewTreeObserverOnGlobalLayoutListenerC8824a.getSemanticsOwner().m30456a().f82019g) {
                numValueOf = -1;
            }
        } else {
            numValueOf = -1;
        }
        int iIntValue = numValueOf.intValue();
        ViewTreeObserverOnGlobalLayoutListenerC8824a viewTreeObserverOnGlobalLayoutListenerC8824a2 = this.f69635f;
        c25281j.f86684b = iIntValue;
        accessibilityNodeInfo.setParent(viewTreeObserverOnGlobalLayoutListenerC8824a2, iIntValue);
        int i10 = c20956e.f68149b;
        int iM2112b = viewOnAttachStateChangeListenerC8825b.f30563e0.m2112b(i10);
        if (iM2112b != -1) {
            C4923b c4923bM28166c = C21425Y0.m28166c(viewTreeObserverOnGlobalLayoutListenerC8824a.getAndroidViewsHandler$ui(), iM2112b);
            if (c4923bM28166c != null) {
                accessibilityNodeInfo.setTraversalBefore(c4923bM28166c);
            } else {
                accessibilityNodeInfo.setTraversalBefore(viewTreeObserverOnGlobalLayoutListenerC8824a2, iM2112b);
            }
            ViewTreeObserverOnGlobalLayoutListenerC8824a.m11448f(viewTreeObserverOnGlobalLayoutListenerC8824a, i10, accessibilityNodeInfo, viewOnAttachStateChangeListenerC8825b.f30567g0);
        }
        int iM2112b2 = viewOnAttachStateChangeListenerC8825b.f30565f0.m2112b(i10);
        if (iM2112b2 != -1) {
            C4923b c4923bM28166c2 = C21425Y0.m28166c(viewTreeObserverOnGlobalLayoutListenerC8824a.getAndroidViewsHandler$ui(), iM2112b2);
            if (c4923bM28166c2 != null) {
                accessibilityNodeInfo.setTraversalAfter(c4923bM28166c2);
            } else {
                accessibilityNodeInfo.setTraversalAfter(viewTreeObserverOnGlobalLayoutListenerC8824a2, iM2112b2);
            }
            ViewTreeObserverOnGlobalLayoutListenerC8824a.m11448f(viewTreeObserverOnGlobalLayoutListenerC8824a, i10, accessibilityNodeInfo, viewOnAttachStateChangeListenerC8825b.f30569h0);
        }
    }
}
