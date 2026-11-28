package p466x0;

import O.C1743c0;
import com.apple.android.music.playback.BR;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import p020ai.r;
import p129fi.a;
import p150gi.e;
import p150gi.i;
import p308oi.q;

/* JADX INFO: renamed from: x0.t, reason: case insensitive filesystem */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
@e(c = "androidx.compose.material3.internal.AnchoredDraggableState$draggableState$1$drag$2", f = "AnchoredDraggable.kt", l = {BR.loading}, m = "invokeSuspend")
public final class C6750t extends i implements q<InterfaceC6738i, V<Object>, Continuation<? super Unit>, Object> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public int f82703a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ C6751u f82704b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ C1743c0 f82705c;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C6750t(C6751u c6751u, C1743c0 c1743c0, Continuation continuation) {
        super(3, continuation);
        this.f82704b = c6751u;
        this.f82705c = c1743c0;
    }

    @Override // p308oi.q
    public final Object invoke(InterfaceC6738i interfaceC6738i, V<Object> v9, Continuation<? super Unit> continuation) {
        C1743c0 c1743c0 = this.f82705c;
        return new C6750t(this.f82704b, c1743c0, continuation).invokeSuspend(Unit.f62964a);
    }

    @Override // p150gi.a
    public final Object invokeSuspend(Object obj) {
        a aVar = a.COROUTINE_SUSPENDED;
        int i10 = this.f82703a;
        if (i10 == 0) {
            r.b(obj);
            C6751u.a aVar2 = this.f82704b.f82706a;
            this.f82703a = 1;
            if (this.f82705c.invoke(aVar2, this) == aVar) {
                return aVar;
            }
        } else {
            if (i10 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            r.b(obj);
        }
        return Unit.f62964a;
    }
}
