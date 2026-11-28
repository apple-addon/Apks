package p202ja;

import Nj.G;
import android.util.Pair;
import java.util.List;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import p020ai.r;
import p129fi.a;
import p150gi.e;
import p150gi.i;
import p308oi.p;

/* JADX INFO: renamed from: ja.b0, reason: case insensitive filesystem */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
@e(c = "com.apple.android.music.preferences.LibraryPreferencesManager$cachedUserSelectedSectionsPosition$1$initial$1", f = "LibraryPreferencesManager.kt", l = {653}, m = "invokeSuspend")
public final class C5106b0 extends i implements p<G, Continuation<? super List<? extends Pair<Integer, Boolean>>>, Object> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public int f60702a;

    public C5106b0() {
        throw null;
    }

    @Override // p150gi.a
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        return new C5106b0(2, continuation);
    }

    @Override // p308oi.p
    public final Object invoke(G g10, Continuation<? super List<? extends Pair<Integer, Boolean>>> continuation) {
        return ((C5106b0) create(g10, continuation)).invokeSuspend(Unit.f62964a);
    }

    @Override // p150gi.a
    public final Object invokeSuspend(Object obj) {
        a aVar = a.COROUTINE_SUSPENDED;
        int i10 = this.f60702a;
        if (i10 != 0) {
            if (i10 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            r.b(obj);
            return obj;
        }
        r.b(obj);
        Y y10 = Y.f60604a;
        this.f60702a = 1;
        Object objA = Y.a(y10, this);
        return objA == aVar ? aVar : objA;
    }
}
