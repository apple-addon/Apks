package p786o1;

import fi.EnumC18475a;
import gi.AbstractC18775c;
import p067D1.AbstractC0751f;
import p067D1.InterfaceC0750e;
import p089E1.C0954N;
import p192J0.InterfaceC2438f;
import p295O1.EnumC4300n;
import p295O1.InterfaceC4289c;
import p315P0.AbstractC4564j;
import p315P0.C4566l;
import p315P0.InterfaceC4562h;
import p357R0.InterfaceC4913e;
import p398T0.InterfaceC6254r;
import p438V0.InterfaceC6963I;
import p592d1.InterfaceC18030a;
import p611e1.InterfaceC18225b;
import p625ei.InterfaceC18310e;
import p683i1.InterfaceC19078u;
import p757m1.AbstractC20556y0;
import p757m1.C20548u0;
import p757m1.C20558z0;
import p770n1.C20723e;
import p803oi.InterfaceC21237p;
import p808p1.InterfaceC21430a1;
import p808p1.InterfaceC21442e1;
import p808p1.InterfaceC21446g;
import p808p1.InterfaceC21462l0;
import p808p1.InterfaceC21465m0;
import p808p1.InterfaceC21475p1;
import p808p1.InterfaceC21481r1;
import p921w1.C24243B;
import p942x1.C24854d;

/* JADX INFO: renamed from: o1.q0 */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public interface InterfaceC21021q0 {

    /* JADX INFO: renamed from: o1.q0$a */
    /* JADX INFO: compiled from: MusicApp */
    public interface a {
        /* JADX INFO: renamed from: i */
        void mo27587i();
    }

    /* JADX INFO: renamed from: b */
    EnumC18475a mo11474b(InterfaceC21237p interfaceC21237p, AbstractC18775c abstractC18775c);

    /* JADX INFO: renamed from: e */
    void mo11477e();

    InterfaceC21446g getAccessibilityManager();

    InterfaceC4562h getAutofill();

    AbstractC4564j getAutofillManager();

    C4566l getAutofillTree();

    InterfaceC21462l0 getClipboard();

    InterfaceC21465m0 getClipboardManager();

    InterfaceC18310e getCoroutineContext();

    InterfaceC4289c getDensity();

    InterfaceC4913e getDragAndDropManager();

    InterfaceC6254r getFocusOwner();

    AbstractC0751f.a getFontFamilyResolver();

    InterfaceC0750e.a getFontLoader();

    InterfaceC6963I getGraphicsContext();

    InterfaceC18030a getHapticFeedBack();

    InterfaceC18225b getInputModeManager();

    EnumC4300n getLayoutDirection();

    C20723e getModifierLocalManager();

    default InterfaceC21017o0 getOutOfFrameExecutor() {
        return null;
    }

    default AbstractC20556y0.a getPlacementScope() {
        C20558z0.a aVar = C20558z0.f66678a;
        return new C20548u0(this);
    }

    InterfaceC19078u getPointerIconService();

    C24854d getRectManager();

    InterfaceC2438f getRetainedValuesStore();

    C20956E getRoot();

    C24243B getSemanticsOwner();

    C20962H getSharedDrawScope();

    boolean getShowLayoutBounds();

    C20949A0 getSnapshotObserver();

    InterfaceC21430a1 getSoftwareKeyboardController();

    C0954N getTextInputService();

    InterfaceC21442e1 getTextToolbar();

    InterfaceC21475p1 getViewConfiguration();

    InterfaceC21481r1 getWindowInfo();

    void setShowLayoutBounds(boolean z10);
}
