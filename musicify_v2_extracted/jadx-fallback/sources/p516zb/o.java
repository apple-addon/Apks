package p516zb;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes3.dex */
@p150gi.e(c = "com.apple.android.music.storeapi.requests.UserProfileRequestKt$getUserProfileRequest$2", f = "UserProfileRequest.kt", l = {27}, m = "invokeSuspend")
public final class o extends p150gi.i implements p308oi.l<kotlin.coroutines.Continuation<? super com.apple.android.music.storeapi.model.UserProfile>, java.lang.Object> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public com.apple.android.music.storeapi.model.UserProfile.Companion f87336a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public int f87337b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ long f87338c;

    public o(long r1, kotlin.coroutines.Continuation<? super p516zb.o> r3) {
            r0 = this;
            r0.f87338c = r1
            r1 = 1
            r0.<init>(r1, r3)
            return
    }

    @Override // p150gi.a
    public final kotlin.coroutines.Continuation<kotlin.Unit> create(kotlin.coroutines.Continuation<?> r4) {
            r3 = this;
            zb.o r0 = new zb.o
            long r1 = r3.f87338c
            r0.<init>(r1, r4)
            return r0
    }

    @Override // p308oi.l
    public final java.lang.Object invoke(kotlin.coroutines.Continuation<? super com.apple.android.music.storeapi.model.UserProfile> r1) {
            r0 = this;
            kotlin.coroutines.Continuation r1 = (kotlin.coroutines.Continuation) r1
            kotlin.coroutines.Continuation r0 = r0.create(r1)
            zb.o r0 = (p516zb.o) r0
            kotlin.Unit r1 = kotlin.Unit.f62964a
            java.lang.Object r0 = r0.invokeSuspend(r1)
            return r0
    }

    @Override // p150gi.a
    public final java.lang.Object invokeSuspend(java.lang.Object r7) {
            r6 = this;
            fi.a r0 = p129fi.a.COROUTINE_SUSPENDED
            int r1 = r6.f87337b
            r2 = 1
            if (r1 == 0) goto L17
            if (r1 != r2) goto Lf
            com.apple.android.music.storeapi.model.UserProfile$Companion r6 = r6.f87336a
            p020ai.r.b(r7)
            goto L42
        Lf:
            java.lang.IllegalStateException r6 = new java.lang.IllegalStateException
            java.lang.String r7 = "call to 'resume' before 'invoke' with coroutine"
            r6.<init>(r7)
            throw r6
        L17:
            p020ai.r.b(r7)
            com.apple.android.music.storeapi.model.UserProfile$Companion r7 = com.apple.android.music.storeapi.model.UserProfile.Companion
            tb.c$a r1 = new tb.c$a
            r1.<init>()
            java.lang.String r3 = "musicCommon/userProfile"
            r1.f76189a = r3
            long r3 = r6.f87338c
            java.lang.String r3 = java.lang.String.valueOf(r3)
            java.lang.String r4 = "user"
            r1.g(r4, r3)
            tb.b r1 = r1.a()
            r6.f87336a = r7
            r6.f87337b = r2
            java.lang.Object r6 = p400tb.c.a(r1, r6)
            if (r6 != r0) goto L3f
            return r0
        L3f:
            r5 = r7
            r7 = r6
            r6 = r5
        L42:
            tb.f r7 = (p400tb.f) r7
            H1.n.i(r7)
            com.apple.android.music.storeapi.model.UserProfile r6 = r6.toUserProfile(r7)
            return r6
    }
}
