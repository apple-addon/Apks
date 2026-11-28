package p455w9;

import com.apple.android.music.mediaapi.repository.MediaApiResponse;
import com.apple.android.music.playback.BR;
import java.util.LinkedHashMap;
import java.util.Map;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import p150gi.e;
import p150gi.i;
import p308oi.l;
import p495y9.h;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
@e(c = "com.apple.android.music.mediaapi.network.MediaApiImpl$getResourceTypedEntities$2", f = "MediaApiImpl.kt", l = {336, 337, BR.pointerCenterX}, m = "invokeSuspend")
public final class R0 extends i implements l<Continuation<? super MediaApiResponse>, Object> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public h f81038a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public Long f81039b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public String f81040c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public String f81041d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public int f81042e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final /* synthetic */ Q f81043f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final /* synthetic */ LinkedHashMap f81044g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final /* synthetic */ Map<String, String> f81045h;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public R0(Q q2, LinkedHashMap linkedHashMap, Map map, Continuation continuation) {
        super(1, continuation);
        this.f81043f = q2;
        this.f81044g = linkedHashMap;
        this.f81045h = map;
    }

    @Override // p150gi.a
    public final Continuation<Unit> create(Continuation<?> continuation) {
        return new R0(this.f81043f, this.f81044g, this.f81045h, continuation);
    }

    @Override // p308oi.l
    public final Object invoke(Continuation<? super MediaApiResponse> continuation) {
        return ((R0) create(continuation)).invokeSuspend(Unit.f62964a);
    }

    /* JADX WARN: Code restructure failed: missing block: B:22:0x009a, code lost:
    
        if (r0 == r8) goto L23;
     */
    @Override // p150gi.a
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final java.lang.Object invokeSuspend(java.lang.Object r13) {
        /*
            r12 = this;
            fi.a r8 = p129fi.a.COROUTINE_SUSPENDED
            int r0 = r12.f81042e
            r1 = 3
            r2 = 2
            r3 = 1
            r4 = 0
            w9.Q r5 = r12.f81043f
            if (r0 == 0) goto L3e
            if (r0 == r3) goto L31
            if (r0 == r2) goto L20
            if (r0 != r1) goto L18
            p020ai.r.b(r13)
            r0 = r13
            goto L9d
        L18:
            java.lang.IllegalStateException r0 = new java.lang.IllegalStateException
            java.lang.String r1 = "call to 'resume' before 'invoke' with coroutine"
            r0.<init>(r1)
            throw r0
        L20:
            java.lang.String r0 = r12.f81041d
            java.lang.String r2 = r12.f81040c
            java.lang.Long r3 = r12.f81039b
            y9.h r6 = r12.f81038a
            p020ai.r.b(r13)
            r9 = r6
            r6 = r3
            r3 = r0
            r0 = r2
            r2 = r13
            goto L77
        L31:
            java.lang.String r0 = r12.f81040c
            java.lang.Long r3 = r12.f81039b
            y9.h r6 = r12.f81038a
            p020ai.r.b(r13)
            r9 = r6
            r6 = r3
            r3 = r13
            goto L64
        L3e:
            p020ai.r.b(r13)
            x9.D r0 = r5.f80948k
            if (r0 == 0) goto La0
            long r9 = p455w9.Q.v0()
            java.lang.Long r6 = new java.lang.Long
            r6.<init>(r9)
            java.lang.String r9 = r5.E0()
            r12.f81038a = r0
            r12.f81039b = r6
            r12.f81040c = r9
            r12.f81042e = r3
            java.lang.Object r3 = r5.w0(r12)
            if (r3 != r8) goto L61
            goto L9c
        L61:
            r11 = r9
            r9 = r0
            r0 = r11
        L64:
            java.lang.String r3 = (java.lang.String) r3
            r12.f81038a = r9
            r12.f81039b = r6
            r12.f81040c = r0
            r12.f81041d = r3
            r12.f81042e = r2
            java.lang.Object r2 = r5.f0(r12)
            if (r2 != r8) goto L77
            goto L9c
        L77:
            java.lang.String r2 = (java.lang.String) r2
            gk.r r10 = p455w9.Q.f80937x
            r5.getClass()
            java.util.Map<java.lang.String, java.lang.String> r5 = r12.f81045h
            java.util.LinkedHashMap r5 = p455w9.Q.q0(r5)
            r12.f81038a = r4
            r12.f81039b = r4
            r12.f81040c = r4
            r12.f81041d = r4
            r12.f81042e = r1
            r1 = r6
            r6 = r5
            java.util.LinkedHashMap r5 = r12.f81044g
            r7 = r12
            r4 = r2
            r2 = r0
            r0 = r9
            java.lang.Object r0 = r0.e(r1, r2, r3, r4, r5, r6, r7)
            if (r0 != r8) goto L9d
        L9c:
            return r8
        L9d:
            com.apple.android.music.mediaapi.repository.MediaApiResponse r0 = (com.apple.android.music.mediaapi.repository.MediaApiResponse) r0
            return r0
        La0:
            return r4
        */
        throw new UnsupportedOperationException("Method not decompiled: p455w9.R0.invokeSuspend(java.lang.Object):java.lang.Object");
    }
}
