package p202ja;

import kotlin.Unit;
import kotlin.coroutines.Continuation;
import p020ai.r;
import p129fi.a;
import p150gi.e;
import p150gi.i;
import p308oi.p;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
@e(c = "com.apple.android.music.preferences.SearchPreferencesManager$lastUsedSearchTabFlow$1", f = "SearchPreferencesManager.kt", l = {}, m = "invokeSuspend")
public final class Q0 extends i implements p<Integer, Continuation<? super Unit>, Object> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public /* synthetic */ int f60549a;

    public Q0() {
        throw null;
    }

    @Override // p150gi.a
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        Q0 q2 = new Q0(2, continuation);
        q2.f60549a = ((Number) obj).intValue();
        return q2;
    }

    @Override // p308oi.p
    public final Object invoke(Integer num, Continuation<? super Unit> continuation) {
        return ((Q0) create(Integer.valueOf(num.intValue()), continuation)).invokeSuspend(Unit.f62964a);
    }

    @Override // p150gi.a
    public final Object invokeSuspend(Object obj) {
        a aVar = a.COROUTINE_SUSPENDED;
        r.b(obj);
        int i10 = this.f60549a;
        M0 m10 = M0.f60526a;
        M0.f60532g = new Integer(i10);
        return Unit.f62964a;
    }
}
