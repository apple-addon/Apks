package p202ja;

/* JADX INFO: renamed from: ja.r0, reason: case insensitive filesystem */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
@p150gi.e(c = "com.apple.android.music.preferences.NotificationsPreferencesManager$onboardingArtistShowNotificationEnabledFlow$1", f = "NotificationsPreferencesManager.kt", l = {}, m = "invokeSuspend")
public final class C5137r0 extends p150gi.i implements p308oi.p<java.lang.Integer, kotlin.coroutines.Continuation<? super kotlin.Unit>, java.lang.Object> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public /* synthetic */ int f60934a;

    public C5137r0() {
            r0 = this;
            r0 = 0
            throw r0
    }

    @Override // p150gi.a
    public final kotlin.coroutines.Continuation<kotlin.Unit> create(java.lang.Object r2, kotlin.coroutines.Continuation<?> r3) {
            r1 = this;
            ja.r0 r1 = new ja.r0
            r0 = 2
            r1.<init>(r0, r3)
            java.lang.Number r2 = (java.lang.Number) r2
            int r2 = r2.intValue()
            r1.f60934a = r2
            return r1
    }

    @Override // p308oi.p
    public final java.lang.Object invoke(java.lang.Integer r1, kotlin.coroutines.Continuation<? super kotlin.Unit> r2) {
            r0 = this;
            java.lang.Number r1 = (java.lang.Number) r1
            int r1 = r1.intValue()
            kotlin.coroutines.Continuation r2 = (kotlin.coroutines.Continuation) r2
            java.lang.Integer r1 = java.lang.Integer.valueOf(r1)
            kotlin.coroutines.Continuation r0 = r0.create(r1, r2)
            ja.r0 r0 = (p202ja.C5137r0) r0
            kotlin.Unit r1 = kotlin.Unit.f62964a
            java.lang.Object r0 = r0.invokeSuspend(r1)
            return r0
    }

    @Override // p150gi.a
    public final java.lang.Object invokeSuspend(java.lang.Object r2) {
            r1 = this;
            fi.a r0 = p129fi.a.COROUTINE_SUSPENDED
            p020ai.r.b(r2)
            int r1 = r1.f60934a
            ja.t0 r2 = p202ja.C5141t0.f60939a
            java.lang.Integer r2 = new java.lang.Integer
            r2.<init>(r1)
            p202ja.C5141t0.f60954q = r2
            kotlin.Unit r1 = kotlin.Unit.f62964a
            return r1
    }
}
