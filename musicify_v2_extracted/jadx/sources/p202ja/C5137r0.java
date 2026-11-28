package p202ja;

import kotlin.Unit;
import kotlin.coroutines.Continuation;
import p020ai.r;
import p129fi.a;
import p150gi.e;
import p150gi.i;
import p308oi.p;

/* JADX INFO: renamed from: ja.r0, reason: case insensitive filesystem */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
@e(c = "com.apple.android.music.preferences.NotificationsPreferencesManager$onboardingArtistShowNotificationEnabledFlow$1", f = "NotificationsPreferencesManager.kt", l = {}, m = "invokeSuspend")
public final class C5137r0 extends i implements p<Integer, Continuation<? super Unit>, Object> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public /* synthetic */ int f60934a;

    public C5137r0() {
        throw null;
    }

    @Override // p150gi.a
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        C5137r0 c5137r0 = new C5137r0(2, continuation);
        c5137r0.f60934a = ((Number) obj).intValue();
        return c5137r0;
    }

    @Override // p308oi.p
    public final Object invoke(Integer num, Continuation<? super Unit> continuation) {
        return ((C5137r0) create(Integer.valueOf(num.intValue()), continuation)).invokeSuspend(Unit.f62964a);
    }

    @Override // p150gi.a
    public final Object invokeSuspend(Object obj) {
        a aVar = a.COROUTINE_SUSPENDED;
        r.b(obj);
        int i10 = this.f60934a;
        C5141t0 c5141t0 = C5141t0.f60939a;
        C5141t0.f60954q = new Integer(i10);
        return Unit.f62964a;
    }
}
