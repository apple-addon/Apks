package p291o1;

import D1.f;
import E1.N;
import O1.n;
import P0.h;
import P0.j;
import P0.l;
import T0.r;
import V0.I;
import p091e1.b;
import p108ei.e;
import p150gi.c;
import p173i1.u;
import p252m1.C5473u0;
import p252m1.y0;
import p252m1.z0;
import p308oi.p;
import p312p1.InterfaceC5645a1;
import p312p1.InterfaceC5658g;
import p312p1.InterfaceC5669l0;
import p312p1.InterfaceC5671m0;
import p312p1.e1;
import p312p1.p1;
import p312p1.r1;
import p447w1.B;
import p467x1.d;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public interface q0 {

    /* JADX INFO: compiled from: MusicApp */
    public interface a {
        void i();
    }

    p129fi.a b(p pVar, c cVar);

    void e();

    InterfaceC5658g getAccessibilityManager();

    h getAutofill();

    j getAutofillManager();

    l getAutofillTree();

    InterfaceC5669l0 getClipboard();

    InterfaceC5671m0 getClipboardManager();

    e getCoroutineContext();

    O1.c getDensity();

    R0.e getDragAndDropManager();

    r getFocusOwner();

    f.a getFontFamilyResolver();

    D1.e.a getFontLoader();

    I getGraphicsContext();

    p069d1.a getHapticFeedBack();

    b getInputModeManager();

    n getLayoutDirection();

    p271n1.e getModifierLocalManager();

    default InterfaceC5580o0 getOutOfFrameExecutor() {
        return null;
    }

    default y0.a getPlacementScope() {
        z0.a aVar = z0.f65027a;
        return new C5473u0(this);
    }

    u getPointerIconService();

    d getRectManager();

    J0.f getRetainedValuesStore();

    E getRoot();

    B getSemanticsOwner();

    H getSharedDrawScope();

    boolean getShowLayoutBounds();

    A0 getSnapshotObserver();

    InterfaceC5645a1 getSoftwareKeyboardController();

    N getTextInputService();

    e1 getTextToolbar();

    p1 getViewConfiguration();

    r1 getWindowInfo();

    void setShowLayoutBounds(boolean z10);
}
