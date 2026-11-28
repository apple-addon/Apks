package p785o0;

import androidx.compose.p555ui.input.pointer.PointerInputEventHandler;
import fi.EnumC18475a;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import p683i1.InterfaceC19043E;
import p807p0.C21306J;

/* JADX INFO: renamed from: o0.j */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final class C20940j implements PointerInputEventHandler {

    /* JADX INFO: renamed from: a */
    public final /* synthetic */ C20942l f68043a;

    /* JADX INFO: renamed from: b */
    public final /* synthetic */ C20941k f68044b;

    public C20940j(C20942l c20942l, C20941k c20941k) {
        this.f68043a = c20942l;
        this.f68044b = c20941k;
    }

    @Override // androidx.compose.p555ui.input.pointer.PointerInputEventHandler
    public final Object invoke(InterfaceC19043E interfaceC19043E, Continuation<? super Unit> continuation) {
        Object objM28066c = C21306J.m28066c(interfaceC19043E, this.f68043a, this.f68044b, continuation);
        return objM28066c == EnumC18475a.COROUTINE_SUSPENDED ? objM28066c : Unit.f64582a;
    }
}
