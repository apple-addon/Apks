package p291o1;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public interface q0 {

    /* JADX INFO: compiled from: MusicApp */
    public interface a {
        void i();
    }

    p129fi.a b(p308oi.p r1, p150gi.c r2);

    void e();

    p312p1.InterfaceC5658g getAccessibilityManager();

    P0.h getAutofill();

    P0.j getAutofillManager();

    P0.l getAutofillTree();

    p312p1.InterfaceC5669l0 getClipboard();

    p312p1.InterfaceC5671m0 getClipboardManager();

    p108ei.e getCoroutineContext();

    O1.c getDensity();

    R0.e getDragAndDropManager();

    T0.r getFocusOwner();

    D1.f.a getFontFamilyResolver();

    D1.e.a getFontLoader();

    V0.I getGraphicsContext();

    p069d1.a getHapticFeedBack();

    p091e1.b getInputModeManager();

    O1.n getLayoutDirection();

    p271n1.e getModifierLocalManager();

    default p291o1.InterfaceC5580o0 getOutOfFrameExecutor() {
            r0 = this;
            r0 = 0
            return r0
    }

    default m1.y0.a getPlacementScope() {
            r1 = this;
            m1.z0$a r0 = p252m1.z0.f65027a
            m1.u0 r0 = new m1.u0
            r0.<init>(r1)
            return r0
    }

    p173i1.u getPointerIconService();

    p467x1.d getRectManager();

    J0.f getRetainedValuesStore();

    p291o1.E getRoot();

    p447w1.B getSemanticsOwner();

    p291o1.H getSharedDrawScope();

    boolean getShowLayoutBounds();

    p291o1.A0 getSnapshotObserver();

    p312p1.InterfaceC5645a1 getSoftwareKeyboardController();

    E1.N getTextInputService();

    p312p1.e1 getTextToolbar();

    p312p1.p1 getViewConfiguration();

    p312p1.r1 getWindowInfo();

    void setShowLayoutBounds(boolean r1);
}
