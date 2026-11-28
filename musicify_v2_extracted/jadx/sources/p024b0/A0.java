package p024b0;

import androidx.compose.ui.input.pointer.PointerInputEventHandler;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import p129fi.a;
import p173i1.E;
import p311p0.J;
import p311p0.p0;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final class A0 implements PointerInputEventHandler {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ p0 f34141a;

    public A0(p0 p0Var) {
        this.f34141a = p0Var;
    }

    @Override // androidx.compose.ui.input.pointer.PointerInputEventHandler
    public final Object invoke(E e10, Continuation<? super Unit> continuation) {
        p0 p0Var = this.f34141a;
        Object objC = J.c(e10, p0Var.f67656B, p0Var.f67655A, continuation);
        return objC == a.COROUTINE_SUSPENDED ? objC : Unit.f62964a;
    }
}
