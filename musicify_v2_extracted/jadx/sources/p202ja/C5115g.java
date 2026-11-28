package p202ja;

import Nj.G;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import p020ai.r;
import p129fi.a;
import p150gi.e;
import p150gi.i;
import p308oi.p;

/* JADX INFO: renamed from: ja.g, reason: case insensitive filesystem */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
@e(c = "com.apple.android.music.preferences.AppStatePreferencesManager$clearAllPreferencesSuspending$2", f = "AppStatePreferencesManager.kt", l = {1428}, m = "invokeSuspend")
public final class C5115g extends i implements p<G, Continuation<? super Unit>, Object> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public int f60818a;

    public C5115g() {
        throw null;
    }

    @Override // p150gi.a
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        return new C5115g(2, continuation);
    }

    @Override // p308oi.p
    public final Object invoke(G g10, Continuation<? super Unit> continuation) {
        return ((C5115g) create(g10, continuation)).invokeSuspend(Unit.f62964a);
    }

    @Override // p150gi.a
    public final Object invokeSuspend(Object obj) {
        a aVar = a.COROUTINE_SUSPENDED;
        int i10 = this.f60818a;
        if (i10 == 0) {
            r.b(obj);
            C5107c c5107c = C5107c.f60731a;
            this.f60818a = 1;
            if (C5107c.a(c5107c, this) == aVar) {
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
