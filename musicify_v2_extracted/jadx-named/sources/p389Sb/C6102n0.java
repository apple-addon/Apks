package p389Sb;

import androidx.compose.p555ui.input.pointer.PointerInputEventHandler;
import fi.EnumC18475a;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import p010Aa.C0103i;
import p032Ba.C0287J;
import p135G5.C1550f;
import p293O.C4171O;
import p293O.C4178S;
import p293O.C4219i0;
import p683i1.InterfaceC19043E;

/* JADX INFO: renamed from: Sb.n0 */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes3.dex */
public final class C6102n0 implements PointerInputEventHandler {

    /* JADX INFO: renamed from: a */
    public final /* synthetic */ C5948S0 f20586a;

    /* JADX INFO: renamed from: b */
    public final /* synthetic */ String f20587b;

    public C6102n0(C5948S0 c5948s0, String str) {
        this.f20586a = c5948s0;
        this.f20587b = str;
    }

    @Override // androidx.compose.p555ui.input.pointer.PointerInputEventHandler
    public final Object invoke(InterfaceC19043E interfaceC19043E, Continuation<? super Unit> continuation) {
        String str = this.f20587b;
        C5948S0 c5948s0 = this.f20586a;
        C0103i c0103i = new C0103i(c5948s0, 1, str);
        C1550f c1550f = new C1550f(c5948s0, 3);
        C0287J c0287j = new C0287J(c5948s0, 3);
        C6095m0 c6095m0 = new C6095m0(c5948s0, 0);
        float f10 = C4178S.f14026a;
        Object objM6373b = C4219i0.m6373b(interfaceC19043E, new C4171O(c0103i, c1550f, c0287j, c6095m0, null), continuation);
        EnumC18475a enumC18475a = EnumC18475a.COROUTINE_SUSPENDED;
        if (objM6373b != enumC18475a) {
            objM6373b = Unit.f64582a;
        }
        return objM6373b == enumC18475a ? objM6373b : Unit.f64582a;
    }
}
