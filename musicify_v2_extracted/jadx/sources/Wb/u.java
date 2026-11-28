package Wb;

import Nj.G;
import O.C1755i0;
import androidx.compose.ui.input.pointer.PointerInputEventHandler;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import p173i1.E;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes3.dex */
public final class u implements PointerInputEventHandler {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ A f24949a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ s f24950b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ int f24951c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final /* synthetic */ G f24952d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final /* synthetic */ C2668b f24953e;

    public u(A a10, s sVar, int i10, G g10, C2668b c2668b) {
        this.f24949a = a10;
        this.f24950b = sVar;
        this.f24951c = i10;
        this.f24952d = g10;
        this.f24953e = c2668b;
    }

    @Override // androidx.compose.ui.input.pointer.PointerInputEventHandler
    public final Object invoke(E e10, Continuation<? super Unit> continuation) {
        Object objB = C1755i0.b(e10, new w(this.f24950b, this.f24951c, this.f24949a, new Wi.v(1), this.f24952d, this.f24953e, null), continuation);
        p129fi.a aVar = p129fi.a.COROUTINE_SUSPENDED;
        if (objB != aVar) {
            objB = Unit.f62964a;
        }
        return objB == aVar ? objB : Unit.f62964a;
    }
}
