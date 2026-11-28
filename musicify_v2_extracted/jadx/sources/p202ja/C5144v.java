package p202ja;

import kotlin.Unit;
import kotlin.coroutines.Continuation;
import p020ai.r;
import p129fi.a;
import p150gi.e;
import p150gi.i;
import p308oi.p;

/* JADX INFO: renamed from: ja.v, reason: case insensitive filesystem */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
@e(c = "com.apple.android.music.preferences.ConcertsPreferencesManager$concertSelectedLocationDisplayNameFlow$1", f = "ConcertsPreferencesManager.kt", l = {}, m = "invokeSuspend")
public final class C5144v extends i implements p<String, Continuation<? super Unit>, Object> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public /* synthetic */ Object f60992a;

    public C5144v() {
        throw null;
    }

    @Override // p150gi.a
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        C5144v c5144v = new C5144v(2, continuation);
        c5144v.f60992a = obj;
        return c5144v;
    }

    @Override // p308oi.p
    public final Object invoke(String str, Continuation<? super Unit> continuation) {
        return ((C5144v) create(str, continuation)).invokeSuspend(Unit.f62964a);
    }

    @Override // p150gi.a
    public final Object invokeSuspend(Object obj) {
        a aVar = a.COROUTINE_SUSPENDED;
        r.b(obj);
        String str = (String) this.f60992a;
        r rVar = r.f60901a;
        r.f60915p = str;
        return Unit.f62964a;
    }
}
