package Sb;

import O.C1755i0;
import androidx.compose.ui.input.pointer.PointerInputEventHandler;
import kotlin.Unit;
import kotlin.coroutines.Continuation;

/* JADX INFO: renamed from: Sb.n0, reason: case insensitive filesystem */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes3.dex */
public final class C2244n0 implements PointerInputEventHandler {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ S0 f20325a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ String f20326b;

    public C2244n0(S0 s10, String str) {
        this.f20325a = s10;
        this.f20326b = str;
    }

    @Override // androidx.compose.ui.input.pointer.PointerInputEventHandler
    public final Object invoke(p173i1.E e10, Continuation<? super Unit> continuation) {
        String str = this.f20326b;
        S0 s10 = this.f20325a;
        Aa.i iVar = new Aa.i(s10, 1, str);
        G5.f fVar = new G5.f(s10, 3);
        Ba.J j10 = new Ba.J(s10, 3);
        C2237m0 c2237m0 = new C2237m0(s10, 0);
        float f10 = O.S.f13850a;
        Object objB = C1755i0.b(e10, new O.O(iVar, fVar, j10, c2237m0, null), continuation);
        p129fi.a aVar = p129fi.a.COROUTINE_SUSPENDED;
        if (objB != aVar) {
            objB = Unit.f62964a;
        }
        return objB == aVar ? objB : Unit.f62964a;
    }
}
