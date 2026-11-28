package p202ja;

import Nj.G;
import Qj.InterfaceC1832g;
import com.apple.android.music.library3.Q0;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import p020ai.r;
import p129fi.a;
import p150gi.e;
import p150gi.i;
import p308oi.p;

/* JADX INFO: renamed from: ja.i, reason: case insensitive filesystem */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
@e(c = "com.apple.android.music.preferences.AppStatePreferencesManager$getInstallerRefStateBlocking$1", f = "AppStatePreferencesManager.kt", l = {633}, m = "invokeSuspend")
public final class C5119i extends i implements p<G, Continuation<? super C5107c.b>, Object> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public int f60833a;

    public C5119i() {
        throw null;
    }

    @Override // p150gi.a
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        return new C5119i(2, continuation);
    }

    @Override // p308oi.p
    public final Object invoke(G g10, Continuation<? super C5107c.b> continuation) {
        return ((C5119i) create(g10, continuation)).invokeSuspend(Unit.f62964a);
    }

    @Override // p150gi.a
    public final Object invokeSuspend(Object obj) {
        a aVar = a.COROUTINE_SUSPENDED;
        int i10 = this.f60833a;
        if (i10 == 0) {
            r.b(obj);
            C5107c.f60731a.getClass();
            InterfaceC1832g<O2.e> data = C5107c.f().f60418a.getData();
            this.f60833a = 1;
            obj = Q0.v(data, this);
            if (obj == aVar) {
                return aVar;
            }
        } else {
            if (i10 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            r.b(obj);
        }
        O2.e eVar = (O2.e) obj;
        Boolean bool = (Boolean) eVar.c(C5107c.f60752o);
        boolean zBooleanValue = bool != null ? bool.booleanValue() : false;
        Boolean bool2 = (Boolean) eVar.c(C5107c.f60751n);
        boolean zBooleanValue2 = bool2 != null ? bool2.booleanValue() : false;
        Boolean bool3 = (Boolean) eVar.c(C5107c.f60750m);
        return new C5107c.b(zBooleanValue, zBooleanValue2, bool3 != null ? bool3.booleanValue() : false);
    }
}
