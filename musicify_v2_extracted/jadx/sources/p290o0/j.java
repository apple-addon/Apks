package p290o0;

import androidx.compose.ui.input.pointer.PointerInputEventHandler;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import p129fi.a;
import p173i1.E;
import p311p0.J;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final class j implements PointerInputEventHandler {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ l f66375a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ k f66376b;

    public j(l lVar, k kVar) {
        this.f66375a = lVar;
        this.f66376b = kVar;
    }

    @Override // androidx.compose.ui.input.pointer.PointerInputEventHandler
    public final Object invoke(E e10, Continuation<? super Unit> continuation) {
        Object objC = J.c(e10, this.f66375a, this.f66376b, continuation);
        return objC == a.COROUTINE_SUSPENDED ? objC : Unit.f62964a;
    }
}
