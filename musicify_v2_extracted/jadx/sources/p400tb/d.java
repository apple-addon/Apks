package p400tb;

import H1.n;
import Nj.G;
import com.apple.android.music.playback.BR;
import com.apple.android.music.storeapi.modelprivate.Response;
import java.io.IOException;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import p020ai.r;
import p129fi.a;
import p150gi.e;
import p150gi.i;
import p308oi.p;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes3.dex */
@e(c = "com.apple.android.music.storeapi.operations.AMOperation$executeAndBlock$1", f = "AMOperation.kt", l = {BR.hasNext}, m = "invokeSuspend")
public final class d extends i implements p<G, Continuation<? super f<? extends Response>>, Object> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public int f76208a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ c f76209b;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public d(c cVar, Continuation<? super d> continuation) {
        super(2, continuation);
        this.f76209b = cVar;
    }

    @Override // p150gi.a
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        return new d(this.f76209b, continuation);
    }

    @Override // p308oi.p
    public final Object invoke(G g10, Continuation<? super f<? extends Response>> continuation) {
        return ((d) create(g10, continuation)).invokeSuspend(Unit.f62964a);
    }

    @Override // p150gi.a
    public final Object invokeSuspend(Object obj) throws IOException {
        a aVar = a.COROUTINE_SUSPENDED;
        int i10 = this.f76208a;
        if (i10 == 0) {
            r.b(obj);
            this.f76208a = 1;
            c cVar = this.f76209b;
            cVar.getClass();
            obj = c.a(cVar, this);
            if (obj == aVar) {
                return aVar;
            }
        } else {
            if (i10 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            r.b(obj);
        }
        f fVar = (f) obj;
        n.i(fVar);
        return fVar;
    }
}
