package p202ja;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
@p150gi.e(c = "com.apple.android.music.preferences.ConcertsPreferencesManager$setConcertRecentLocationsSuspend$2", f = "ConcertsPreferencesManager.kt", l = {}, m = "invokeSuspend")
public final class A extends p150gi.i implements p308oi.p<O2.a, kotlin.coroutines.Continuation<? super kotlin.Unit>, java.lang.Object> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public /* synthetic */ java.lang.Object f60368a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ org.json.JSONArray f60369b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ org.json.JSONArray f60370c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final /* synthetic */ org.json.JSONArray f60371d;

    public A(org.json.JSONArray r1, org.json.JSONArray r2, org.json.JSONArray r3, kotlin.coroutines.Continuation<? super p202ja.A> r4) {
            r0 = this;
            r0.f60369b = r1
            r0.f60370c = r2
            r0.f60371d = r3
            r1 = 2
            r0.<init>(r1, r4)
            return
    }

    @Override // p150gi.a
    public final kotlin.coroutines.Continuation<kotlin.Unit> create(java.lang.Object r4, kotlin.coroutines.Continuation<?> r5) {
            r3 = this;
            ja.A r0 = new ja.A
            org.json.JSONArray r1 = r3.f60370c
            org.json.JSONArray r2 = r3.f60371d
            org.json.JSONArray r3 = r3.f60369b
            r0.<init>(r3, r1, r2, r5)
            r0.f60368a = r4
            return r0
    }

    @Override // p308oi.p
    public final java.lang.Object invoke(O2.a r1, kotlin.coroutines.Continuation<? super kotlin.Unit> r2) {
            r0 = this;
            O2.a r1 = (O2.a) r1
            kotlin.coroutines.Continuation r2 = (kotlin.coroutines.Continuation) r2
            kotlin.coroutines.Continuation r0 = r0.create(r1, r2)
            ja.A r0 = (p202ja.A) r0
            kotlin.Unit r1 = kotlin.Unit.f62964a
            java.lang.Object r0 = r0.invokeSuspend(r1)
            return r0
    }

    @Override // p150gi.a
    public final java.lang.Object invokeSuspend(java.lang.Object r3) {
            r2 = this;
            fi.a r0 = p129fi.a.COROUTINE_SUSPENDED
            p020ai.r.b(r3)
            java.lang.Object r3 = r2.f60368a
            O2.a r3 = (O2.a) r3
            O2.e$a<java.lang.String> r0 = p202ja.r.f60906f
            org.json.JSONArray r1 = r2.f60369b
            java.lang.String r1 = r1.toString()
            r3.h(r0, r1)
            O2.e$a<java.lang.String> r0 = p202ja.r.f60907g
            org.json.JSONArray r1 = r2.f60370c
            java.lang.String r1 = r1.toString()
            r3.h(r0, r1)
            O2.e$a<java.lang.String> r0 = p202ja.r.f60908h
            org.json.JSONArray r2 = r2.f60371d
            java.lang.String r2 = r2.toString()
            r3.h(r0, r2)
            kotlin.Unit r2 = kotlin.Unit.f62964a
            return r2
    }
}
