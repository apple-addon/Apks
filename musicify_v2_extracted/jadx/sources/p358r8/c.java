package p358r8;

import Nj.G;
import Nj.O;
import com.apple.android.music.playback.BR;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import p020ai.r;
import p129fi.a;
import p150gi.e;
import p150gi.i;
import p308oi.p;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
@e(c = "com.apple.android.music.diagnostics.FpdiHealthProbe$probeKeyAttestation$outcome$1", f = "FpdiHealthProbe.kt", l = {BR.hasOwnerRequestedToFollow}, m = "invokeSuspend")
public final class c extends i implements p<G, Continuation<? super String>, Object> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public int f74853a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ O f74854b;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public c(O o10, Continuation continuation) {
        super(2, continuation);
        this.f74854b = o10;
    }

    @Override // p150gi.a
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        return new c(this.f74854b, continuation);
    }

    @Override // p308oi.p
    public final Object invoke(G g10, Continuation<? super String> continuation) {
        return ((c) create(g10, continuation)).invokeSuspend(Unit.f62964a);
    }

    @Override // p150gi.a
    public final Object invokeSuspend(Object obj) throws Throwable {
        a aVar = a.COROUTINE_SUSPENDED;
        int i10 = this.f74853a;
        if (i10 != 0) {
            if (i10 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            r.b(obj);
            return obj;
        }
        r.b(obj);
        this.f74853a = 1;
        Object objO = this.f74854b.O(this);
        return objO == aVar ? aVar : objO;
    }
}
