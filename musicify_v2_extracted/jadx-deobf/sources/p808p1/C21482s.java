package p808p1;

import androidx.compose.p555ui.platform.ViewTreeObserverOnGlobalLayoutListenerC8824a;
import kotlin.jvm.internal.AbstractC19983n;
import p292Nj.InterfaceC4052G;
import p803oi.InterfaceC21233l;

/* JADX INFO: renamed from: p1.s */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final class C21482s extends AbstractC19983n implements InterfaceC21233l<InterfaceC4052G, C21407P> {

    /* JADX INFO: renamed from: a */
    public final /* synthetic */ ViewTreeObserverOnGlobalLayoutListenerC8824a f69715a;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C21482s(ViewTreeObserverOnGlobalLayoutListenerC8824a viewTreeObserverOnGlobalLayoutListenerC8824a) {
        super(1);
        this.f69715a = viewTreeObserverOnGlobalLayoutListenerC8824a;
    }

    @Override // p803oi.InterfaceC21233l
    public final C21407P invoke(InterfaceC4052G interfaceC4052G) {
        ViewTreeObserverOnGlobalLayoutListenerC8824a viewTreeObserverOnGlobalLayoutListenerC8824a = this.f69715a;
        return new C21407P(viewTreeObserverOnGlobalLayoutListenerC8824a, viewTreeObserverOnGlobalLayoutListenerC8824a.getTextInputService(), interfaceC4052G);
    }
}
