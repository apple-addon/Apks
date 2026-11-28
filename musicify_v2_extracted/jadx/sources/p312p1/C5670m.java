package p312p1;

import android.view.View;
import android.view.accessibility.AccessibilityNodeInfo;
import androidx.compose.ui.platform.a;
import androidx.compose.ui.platform.b;
import p291o1.E;
import p468x2.C6757a;
import p488y2.j;

/* JADX INFO: renamed from: p1.m, reason: case insensitive filesystem */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final class C5670m extends C6757a {

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final /* synthetic */ a f67948d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final /* synthetic */ E f67949e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final /* synthetic */ a f67950f;

    public C5670m(a aVar, E e10, a aVar2) {
        this.f67948d = aVar;
        this.f67949e = e10;
        this.f67950f = aVar2;
    }

    /* JADX WARN: Code duplicated, block: B:19:0x004a  */
    @Override // p468x2.C6757a
    public final void d(View view, j jVar) {
        View.AccessibilityDelegate accessibilityDelegate = this.f82839a;
        AccessibilityNodeInfo accessibilityNodeInfo = jVar.f84798a;
        accessibilityDelegate.onInitializeAccessibilityNodeInfo(view, accessibilityNodeInfo);
        a aVar = this.f67948d;
        b bVar = aVar.f30045d0;
        if (bVar.v()) {
            accessibilityNodeInfo.setVisibleToUser(false);
        }
        E e10 = this.f67949e;
        E eH = e10.H();
        while (true) {
            if (eH == null) {
                eH = null;
                break;
            } else if (eH.f66494i0.d(8)) {
                break;
            } else {
                eH = eH.H();
            }
        }
        Integer numValueOf = eH != null ? Integer.valueOf(eH.f66480b) : null;
        if (numValueOf != null) {
            if (numValueOf.intValue() == aVar.getSemanticsOwner().a().f80192g) {
                numValueOf = -1;
            }
        } else {
            numValueOf = -1;
        }
        int iIntValue = numValueOf.intValue();
        a aVar2 = this.f67950f;
        jVar.f84799b = iIntValue;
        accessibilityNodeInfo.setParent(aVar2, iIntValue);
        int i10 = e10.f66480b;
        int iB = bVar.f30124e0.b(i10);
        if (iB != -1) {
            R1.b bVarC = Y0.c(aVar.getAndroidViewsHandler$ui(), iB);
            if (bVarC != null) {
                accessibilityNodeInfo.setTraversalBefore(bVarC);
            } else {
                accessibilityNodeInfo.setTraversalBefore(aVar2, iB);
            }
            a.f(aVar, i10, accessibilityNodeInfo, bVar.f30128g0);
        }
        int iB2 = bVar.f30126f0.b(i10);
        if (iB2 != -1) {
            R1.b bVarC2 = Y0.c(aVar.getAndroidViewsHandler$ui(), iB2);
            if (bVarC2 != null) {
                accessibilityNodeInfo.setTraversalAfter(bVarC2);
            } else {
                accessibilityNodeInfo.setTraversalAfter(aVar2, iB2);
            }
            a.f(aVar, i10, accessibilityNodeInfo, bVar.f30130h0);
        }
    }
}
