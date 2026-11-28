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
@e(c = "com.apple.android.music.preferences.SearchPreferencesManager$searchNonsubUpsellCloseTimeFlow$1", f = "SearchPreferencesManager.kt", l = {}, m = "invokeSuspend")
public final class R0 extends i implements p<Long, Continuation<? super Unit>, Object> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public /* synthetic */ long f60550a;

    public R0() {
        throw null;
    }

    @Override // p150gi.a
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        R0 r10 = new R0(2, continuation);
        r10.f60550a = ((Number) obj).longValue();
        return r10;
    }

    @Override // p308oi.p
    public final Object invoke(Long l, Continuation<? super Unit> continuation) {
        return ((R0) create(Long.valueOf(l.longValue()), continuation)).invokeSuspend(Unit.f62964a);
    }

    @Override // p150gi.a
    public final Object invokeSuspend(Object obj) {
        a aVar = a.COROUTINE_SUSPENDED;
        r.b(obj);
        long j10 = this.f60550a;
        M0 m10 = M0.f60526a;
        M0.f60531f = new Long(j10);
        return Unit.f62964a;
    }
}
