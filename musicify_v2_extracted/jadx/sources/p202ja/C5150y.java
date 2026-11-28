package p202ja;

import kotlin.Unit;
import kotlin.coroutines.Continuation;
import p020ai.r;
import p129fi.a;
import p150gi.e;
import p150gi.i;
import p308oi.p;

/* JADX INFO: renamed from: ja.y, reason: case insensitive filesystem */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
@e(c = "com.apple.android.music.preferences.ConcertsPreferencesManager$isConcertSelectedLocationNearbyFlow$1", f = "ConcertsPreferencesManager.kt", l = {}, m = "invokeSuspend")
public final class C5150y extends i implements p<Boolean, Continuation<? super Unit>, Object> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public /* synthetic */ boolean f61003a;

    public C5150y() {
        throw null;
    }

    @Override // p150gi.a
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        C5150y c5150y = new C5150y(2, continuation);
        c5150y.f61003a = ((Boolean) obj).booleanValue();
        return c5150y;
    }

    @Override // p308oi.p
    public final Object invoke(Boolean bool, Continuation<? super Unit> continuation) {
        Boolean bool2 = bool;
        bool2.booleanValue();
        return ((C5150y) create(bool2, continuation)).invokeSuspend(Unit.f62964a);
    }

    @Override // p150gi.a
    public final Object invokeSuspend(Object obj) {
        a aVar = a.COROUTINE_SUSPENDED;
        r.b(obj);
        boolean z10 = this.f61003a;
        r rVar = r.f60901a;
        r.f60914o = Boolean.valueOf(z10);
        return Unit.f62964a;
    }
}
