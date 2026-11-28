package p455w9;

import com.apple.android.music.mediaapi.repository.MediaApiResponse;
import java.util.HashMap;
import java.util.LinkedHashMap;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import p150gi.e;
import p150gi.i;
import p308oi.l;
import p474x9.Z1;

/* JADX INFO: renamed from: w9.n, reason: case insensitive filesystem */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
@e(c = "com.apple.android.music.mediaapi.network.MediaApiImpl$createLightSocialProfile$apiCall$1", f = "MediaApiImpl.kt", l = {819, 818}, m = "invokeSuspend")
public final class C6628n extends i implements l<Continuation<? super MediaApiResponse>, Object> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public Z1 f81548a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public Long f81549b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public String f81550c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public int f81551d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final /* synthetic */ Q f81552e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final /* synthetic */ HashMap f81553f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final /* synthetic */ LinkedHashMap f81554g;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C6628n(Q q2, HashMap map, LinkedHashMap linkedHashMap, Continuation continuation) {
        super(1, continuation);
        this.f81552e = q2;
        this.f81553f = map;
        this.f81554g = linkedHashMap;
    }

    @Override // p150gi.a
    public final Continuation<Unit> create(Continuation<?> continuation) {
        return new C6628n(this.f81552e, this.f81553f, this.f81554g, continuation);
    }

    @Override // p308oi.l
    public final Object invoke(Continuation<? super MediaApiResponse> continuation) {
        return ((C6628n) create(continuation)).invokeSuspend(Unit.f62964a);
    }

    /* JADX WARN: Code restructure failed: missing block: B:17:0x0062, code lost:
    
        if (r14 == r0) goto L18;
     */
    @Override // p150gi.a
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final java.lang.Object invokeSuspend(java.lang.Object r14) {
        /*
            r13 = this;
            fi.a r0 = p129fi.a.COROUTINE_SUSPENDED
            int r1 = r13.f81551d
            r2 = 2
            r3 = 1
            r4 = 0
            if (r1 == 0) goto L25
            if (r1 == r3) goto L19
            if (r1 != r2) goto L11
            p020ai.r.b(r14)
            goto L65
        L11:
            java.lang.IllegalStateException r13 = new java.lang.IllegalStateException
            java.lang.String r14 = "call to 'resume' before 'invoke' with coroutine"
            r13.<init>(r14)
            throw r13
        L19:
            java.lang.String r1 = r13.f81550c
            java.lang.Long r3 = r13.f81549b
            x9.Z1 r5 = r13.f81548a
            p020ai.r.b(r14)
            r7 = r1
            r6 = r3
            goto L4c
        L25:
            p020ai.r.b(r14)
            w9.Q r14 = r13.f81552e
            x9.Z1 r5 = r14.l
            if (r5 == 0) goto L68
            long r6 = p455w9.Q.v0()
            java.lang.Long r1 = new java.lang.Long
            r1.<init>(r6)
            java.lang.String r6 = r14.E0()
            r13.f81548a = r5
            r13.f81549b = r1
            r13.f81550c = r6
            r13.f81551d = r3
            java.lang.Object r14 = r14.w0(r13)
            if (r14 != r0) goto L4a
            goto L64
        L4a:
            r7 = r6
            r6 = r1
        L4c:
            r8 = r14
            java.lang.String r8 = (java.lang.String) r8
            r13.f81548a = r4
            r13.f81549b = r4
            r13.f81550c = r4
            r13.f81551d = r2
            java.util.HashMap r10 = r13.f81553f
            java.util.LinkedHashMap r11 = r13.f81554g
            java.lang.String r9 = "application/json"
            r12 = r13
            java.lang.Object r14 = r5.h(r6, r7, r8, r9, r10, r11, r12)
            if (r14 != r0) goto L65
        L64:
            return r0
        L65:
            com.apple.android.music.mediaapi.repository.MediaApiResponse r14 = (com.apple.android.music.mediaapi.repository.MediaApiResponse) r14
            return r14
        L68:
            return r4
        */
        throw new UnsupportedOperationException("Method not decompiled: p455w9.C6628n.invokeSuspend(java.lang.Object):java.lang.Object");
    }
}
