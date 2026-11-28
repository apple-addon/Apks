package p495y9;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
@p150gi.e(c = "com.apple.android.music.mediaapi.network.retrofit.FootHillMInterceptor$sign$1", f = "FootHillMInterceptor.kt", l = {70}, m = "invokeSuspend")
public final class b extends p150gi.i implements p308oi.p<Nj.G, kotlin.coroutines.Continuation<? super java.lang.String>, java.lang.Object> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public int f85102a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ java.lang.String f85103b;

    public b(java.lang.String r1, kotlin.coroutines.Continuation<? super p495y9.b> r2) {
            r0 = this;
            r0.f85103b = r1
            r1 = 2
            r0.<init>(r1, r2)
            return
    }

    @Override // p150gi.a
    public final kotlin.coroutines.Continuation<kotlin.Unit> create(java.lang.Object r1, kotlin.coroutines.Continuation<?> r2) {
            r0 = this;
            y9.b r1 = new y9.b
            java.lang.String r0 = r0.f85103b
            r1.<init>(r0, r2)
            return r1
    }

    @Override // p308oi.p
    public final java.lang.Object invoke(Nj.G r1, kotlin.coroutines.Continuation<? super java.lang.String> r2) {
            r0 = this;
            Nj.G r1 = (Nj.G) r1
            kotlin.coroutines.Continuation r2 = (kotlin.coroutines.Continuation) r2
            kotlin.coroutines.Continuation r0 = r0.create(r1, r2)
            y9.b r0 = (p495y9.b) r0
            kotlin.Unit r1 = kotlin.Unit.f62964a
            java.lang.Object r0 = r0.invokeSuspend(r1)
            return r0
    }

    @Override // p150gi.a
    public final java.lang.Object invokeSuspend(java.lang.Object r5) {
            r4 = this;
            fi.a r0 = p129fi.a.COROUTINE_SUSPENDED
            int r1 = r4.f85102a
            r2 = 1
            if (r1 == 0) goto L15
            if (r1 != r2) goto Ld
            p020ai.r.b(r5)
            goto L3d
        Ld:
            java.lang.IllegalStateException r4 = new java.lang.IllegalStateException
            java.lang.String r5 = "call to 'resume' before 'invoke' with coroutine"
            r4.<init>(r5)
            throw r4
        L15:
            p020ai.r.b(r5)
            ob.e r5 = new ob.e
            lb.b r1 = D1.v.e()
            lb.b$b r1 = r1.h()
            com.apple.android.music.foothill.impl.e r1 = r1.f64311b
            r5.<init>(r1)
            java.lang.String r1 = r4.f85103b
            java.nio.charset.Charset r3 = Gj.C1150b.f5517b
            byte[] r1 = r1.getBytes(r3)
            java.lang.String r3 = "getBytes(...)"
            kotlin.jvm.internal.l.f(r1, r3)
            r4.f85102a = r2
            java.io.Serializable r5 = r5.g(r1, r4)
            if (r5 != r0) goto L3d
            return r0
        L3d:
            byte[] r5 = (byte[]) r5
            if (r5 == 0) goto L4d
            byte[] r4 = com.apple.android.music.storeapi.bplist.e.b(r5)
            java.lang.String r5 = new java.lang.String
            java.nio.charset.Charset r0 = Gj.C1150b.f5517b
            r5.<init>(r4, r0)
            return r5
        L4d:
            r4 = 0
            return r4
    }
}
