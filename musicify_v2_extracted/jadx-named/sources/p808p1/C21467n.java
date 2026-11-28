package p808p1;

import android.view.MotionEvent;
import androidx.compose.p555ui.platform.ViewTreeObserverOnGlobalLayoutListenerC8824a;
import kotlin.jvm.internal.AbstractC19983n;
import p803oi.InterfaceC21222a;

/* JADX INFO: renamed from: p1.n */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final class C21467n extends AbstractC19983n implements InterfaceC21222a<Boolean> {

    /* JADX INFO: renamed from: a */
    public final /* synthetic */ ViewTreeObserverOnGlobalLayoutListenerC8824a f69637a;

    /* JADX INFO: renamed from: b */
    public final /* synthetic */ MotionEvent f69638b;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C21467n(MotionEvent motionEvent, ViewTreeObserverOnGlobalLayoutListenerC8824a viewTreeObserverOnGlobalLayoutListenerC8824a) {
        super(0);
        this.f69637a = viewTreeObserverOnGlobalLayoutListenerC8824a;
        this.f69638b = motionEvent;
    }

    @Override // p803oi.InterfaceC21222a
    public final Boolean invoke() {
        return Boolean.valueOf(super/*android.view.View*/.dispatchGenericMotionEvent(this.f69638b));
    }
}
