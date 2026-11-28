package p757m1;

import androidx.compose.p555ui.platform.ViewTreeObserverOnGlobalLayoutListenerC8824a;
import java.util.Map;
import kotlin.Unit;
import p741l1.C20115a;
import p803oi.InterfaceC21233l;

/* JADX INFO: renamed from: m1.d0 */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public interface InterfaceC20514d0 extends InterfaceC20549v {
    /* JADX INFO: renamed from: G0 */
    default InterfaceC20510b0 mo9770G0(int i10, int i11, Map<AbstractC20507a, Integer> map, InterfaceC21233l<? super AbstractC20556y0.a, Unit> interfaceC21233l) {
        return mo9772e2(i10, i11, map, null, interfaceC21233l);
    }

    /* JADX INFO: renamed from: e2 */
    default InterfaceC20510b0 mo9772e2(int i10, int i11, Map map, ViewTreeObserverOnGlobalLayoutListenerC8824a.a.c cVar, InterfaceC21233l interfaceC21233l) {
        if ((i10 & (-16777216)) != 0 || ((-16777216) & i11) != 0) {
            C20115a.m26657b("Size(" + i10 + " x " + i11 + ") is out of range. Each dimension must be between 0 and 16777215.");
        }
        return new C20512c0(i10, i11, map, cVar, this, interfaceC21233l);
    }
}
