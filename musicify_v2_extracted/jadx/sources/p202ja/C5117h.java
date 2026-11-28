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

/* JADX INFO: renamed from: ja.h, reason: case insensitive filesystem */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
@e(c = "com.apple.android.music.preferences.AppStatePreferencesManager$getBatteryBackgroundAlertStateBlocking$1", f = "AppStatePreferencesManager.kt", l = {1078}, m = "invokeSuspend")
public final class C5117h extends i implements p<G, Continuation<? super C5107c.a>, Object> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public int f60823a;

    public C5117h() {
        throw null;
    }

    @Override // p150gi.a
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        return new C5117h(2, continuation);
    }

    @Override // p308oi.p
    public final Object invoke(G g10, Continuation<? super C5107c.a> continuation) {
        return ((C5117h) create(g10, continuation)).invokeSuspend(Unit.f62964a);
    }

    @Override // p150gi.a
    public final Object invokeSuspend(Object obj) {
        a aVar = a.COROUTINE_SUSPENDED;
        int i10 = this.f60823a;
        if (i10 == 0) {
            r.b(obj);
            C5107c.f60731a.getClass();
            InterfaceC1832g<O2.e> data = C5107c.f().f60418a.getData();
            this.f60823a = 1;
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
        Boolean bool = (Boolean) eVar.c(C5107c.f60713I);
        boolean zBooleanValue = bool != null ? bool.booleanValue() : false;
        Long l = (Long) eVar.c(C5107c.f60712H);
        return new C5107c.a(l != null ? l.longValue() : 0L, zBooleanValue);
    }
}
