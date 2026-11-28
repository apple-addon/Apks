package p558b0;

import androidx.compose.p555ui.input.pointer.PointerInputEventHandler;
import fi.EnumC18475a;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import p683i1.InterfaceC19043E;
import p807p0.C21306J;
import p807p0.C21353p0;

/* JADX INFO: renamed from: b0.A0 */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final class C9582A0 implements PointerInputEventHandler {

    /* JADX INFO: renamed from: a */
    public final /* synthetic */ C21353p0 f34662a;

    public C9582A0(C21353p0 c21353p0) {
        this.f34662a = c21353p0;
    }

    @Override // androidx.compose.p555ui.input.pointer.PointerInputEventHandler
    public final Object invoke(InterfaceC19043E interfaceC19043E, Continuation<? super Unit> continuation) {
        C21353p0 c21353p0 = this.f34662a;
        Object objM28066c = C21306J.m28066c(interfaceC19043E, c21353p0.f69337B, c21353p0.f69336A, continuation);
        return objM28066c == EnumC18475a.COROUTINE_SUSPENDED ? objM28066c : Unit.f64582a;
    }
}
