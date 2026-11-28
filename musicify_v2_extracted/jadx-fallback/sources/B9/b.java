package B9;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
@p150gi.e(c = "com.apple.android.music.mediaapi.token.MediaApiTokenProviderImpl$clearTokens$2", f = "MediaApiTokenProviderImpl.kt", l = {}, m = "invokeSuspend")
public final class b extends p150gi.i implements p308oi.p<Nj.G, kotlin.coroutines.Continuation<? super kotlin.Unit>, java.lang.Object> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ B9.h f966a;

    public b(B9.h r1, kotlin.coroutines.Continuation<? super B9.b> r2) {
            r0 = this;
            r0.f966a = r1
            r1 = 2
            r0.<init>(r1, r2)
            return
    }

    @Override // p150gi.a
    public final kotlin.coroutines.Continuation<kotlin.Unit> create(java.lang.Object r1, kotlin.coroutines.Continuation<?> r2) {
            r0 = this;
            B9.b r1 = new B9.b
            B9.h r0 = r0.f966a
            r1.<init>(r0, r2)
            return r1
    }

    @Override // p308oi.p
    public final java.lang.Object invoke(Nj.G r1, kotlin.coroutines.Continuation<? super kotlin.Unit> r2) {
            r0 = this;
            Nj.G r1 = (Nj.G) r1
            kotlin.coroutines.Continuation r2 = (kotlin.coroutines.Continuation) r2
            kotlin.coroutines.Continuation r0 = r0.create(r1, r2)
            B9.b r0 = (B9.b) r0
            kotlin.Unit r1 = kotlin.Unit.f62964a
            java.lang.Object r0 = r0.invokeSuspend(r1)
            return r0
    }

    @Override // p150gi.a
    public final java.lang.Object invokeSuspend(java.lang.Object r2) {
            r1 = this;
            fi.a r0 = p129fi.a.COROUTINE_SUSPENDED
            p020ai.r.b(r2)
            B9.h r1 = r1.f966a
            java.lang.String r2 = r1.f981b
            s9.c r2 = r1.f980a
            java.lang.String r0 = ""
            r2.g(r0)
            s9.c r1 = r1.f980a
            java.lang.String r2 = "musicAndroid"
            r1.b(r2, r0)
            kotlin.Unit r1 = kotlin.Unit.f62964a
            return r1
    }
}
