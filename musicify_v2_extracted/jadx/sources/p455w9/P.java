package p455w9;

import com.apple.android.music.mediaapi.repository.MediaApiConcertHubResultsResponse;
import java.util.HashMap;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import p150gi.e;
import p150gi.i;
import p308oi.l;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
@e(c = "com.apple.android.music.mediaapi.network.MediaApiImpl$getConcertHub$2", f = "MediaApiImpl.kt", l = {1495, 1495, 1495}, m = "invokeSuspend")
public final class P extends i implements l<Continuation<? super MediaApiConcertHubResultsResponse>, Object> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public p495y9.i f80920a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public Long f80921b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public String f80922c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public String f80923d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public int f80924e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final /* synthetic */ Q f80925f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final /* synthetic */ HashMap f80926g;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public P(Q q2, HashMap map, Continuation continuation) {
        super(1, continuation);
        this.f80925f = q2;
        this.f80926g = map;
    }

    @Override // p150gi.a
    public final Continuation<Unit> create(Continuation<?> continuation) {
        return new P(this.f80925f, this.f80926g, continuation);
    }

    @Override // p308oi.l
    public final Object invoke(Continuation<? super MediaApiConcertHubResultsResponse> continuation) {
        return ((P) create(continuation)).invokeSuspend(Unit.f62964a);
    }

    /* JADX WARN: Code restructure failed: missing block: B:22:0x0095, code lost:
    
        if (r0 == r7) goto L23;
     */
    @Override // p150gi.a
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final java.lang.Object invokeSuspend(java.lang.Object r13) {
        /*
            r12 = this;
            fi.a r7 = p129fi.a.COROUTINE_SUSPENDED
            int r0 = r12.f80924e
            r1 = 3
            r2 = 2
            r3 = 1
            r4 = 0
            w9.Q r5 = r12.f80925f
            if (r0 == 0) goto L3c
            if (r0 == r3) goto L30
            if (r0 == r2) goto L20
            if (r0 != r1) goto L18
            p020ai.r.b(r13)
            r0 = r13
            goto L98
        L18:
            java.lang.IllegalStateException r0 = new java.lang.IllegalStateException
            java.lang.String r1 = "call to 'resume' before 'invoke' with coroutine"
            r0.<init>(r1)
            throw r0
        L20:
            java.lang.String r0 = r12.f80923d
            java.lang.String r2 = r12.f80922c
            java.lang.Long r3 = r12.f80921b
            y9.i r8 = r12.f80920a
            p020ai.r.b(r13)
            r10 = r3
            r3 = r0
            r0 = r2
            r2 = r13
            goto L75
        L30:
            java.lang.String r0 = r12.f80922c
            java.lang.Long r3 = r12.f80921b
            y9.i r8 = r12.f80920a
            p020ai.r.b(r13)
            r10 = r3
            r3 = r13
            goto L62
        L3c:
            p020ai.r.b(r13)
            x9.P0 r0 = r5.f80953q
            if (r0 == 0) goto L9b
            long r8 = p455w9.Q.v0()
            java.lang.Long r10 = new java.lang.Long
            r10.<init>(r8)
            java.lang.String r8 = r5.E0()
            r12.f80920a = r0
            r12.f80921b = r10
            r12.f80922c = r8
            r12.f80924e = r3
            java.lang.Object r3 = r5.w0(r12)
            if (r3 != r7) goto L5f
            goto L97
        L5f:
            r11 = r8
            r8 = r0
            r0 = r11
        L62:
            java.lang.String r3 = (java.lang.String) r3
            r12.f80920a = r8
            r12.f80921b = r10
            r12.f80922c = r0
            r12.f80923d = r3
            r12.f80924e = r2
            java.lang.Object r2 = r5.f0(r12)
            if (r2 != r7) goto L75
            goto L97
        L75:
            java.lang.String r2 = (java.lang.String) r2
            gk.r r9 = p455w9.Q.f80937x
            java.util.HashMap r9 = r12.f80926g
            r5.getClass()
            java.util.LinkedHashMap r5 = p455w9.Q.q0(r9)
            r12.f80920a = r4
            r12.f80921b = r4
            r12.f80922c = r4
            r12.f80923d = r4
            r12.f80924e = r1
            r6 = r12
            r4 = r2
            r1 = r10
            r2 = r0
            r0 = r8
            java.lang.Object r0 = r0.u(r1, r2, r3, r4, r5, r6)
            if (r0 != r7) goto L98
        L97:
            return r7
        L98:
            com.apple.android.music.mediaapi.repository.MediaApiConcertHubResultsResponse r0 = (com.apple.android.music.mediaapi.repository.MediaApiConcertHubResultsResponse) r0
            return r0
        L9b:
            return r4
        */
        throw new UnsupportedOperationException("Method not decompiled: p455w9.P.invokeSuspend(java.lang.Object):java.lang.Object");
    }
}
