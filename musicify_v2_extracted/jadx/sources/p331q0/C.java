package p331q0;

import Nj.G;
import com.apple.android.music.playback.BR;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import p020ai.r;
import p129fi.a;
import p150gi.e;
import p150gi.i;
import p308oi.p;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
@e(c = "androidx.compose.material.DefaultFloatingActionButtonElevation$elevation$1$1", f = "FloatingActionButton.kt", l = {BR.lineSpacing}, m = "invokeSuspend", v = 1)
public final class C extends i implements p<G, Continuation<? super Unit>, Object> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public int f68931a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ X f68932b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ F f68933c;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C(X x10, F f10, Continuation<? super C> continuation) {
        super(2, continuation);
        this.f68932b = x10;
        this.f68933c = f10;
    }

    @Override // p150gi.a
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        return new C(this.f68932b, this.f68933c, continuation);
    }

    @Override // p308oi.p
    public final Object invoke(G g10, Continuation<? super Unit> continuation) {
        return ((C) create(g10, continuation)).invokeSuspend(Unit.f62964a);
    }

    @Override // p150gi.a
    public final Object invokeSuspend(Object obj) {
        a aVar = a.COROUTINE_SUSPENDED;
        int i10 = this.f68931a;
        if (i10 == 0) {
            r.b(obj);
            F f10 = this.f68933c;
            float f11 = f10.f68948a;
            this.f68931a = 1;
            X x10 = this.f68932b;
            x10.f69045a = f11;
            x10.f69046b = f10.f68949b;
            x10.f69047c = f10.f68950c;
            x10.f69048d = f10.f68951d;
            Object objB = x10.b(this);
            if (objB != aVar) {
                objB = Unit.f62964a;
            }
            if (objB == aVar) {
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
