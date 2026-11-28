package p455w9;

import com.apple.android.music.mediaapi.models.AutoPlayRequestBody;
import com.apple.android.music.mediaapi.repository.MediaApiAutoPlayResponse;
import java.util.Map;
import jk.B;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import p150gi.e;
import p150gi.i;
import p308oi.l;
import p474x9.P0;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
@e(c = "com.apple.android.music.mediaapi.network.MediaApiImpl$getAutoPlay$2", f = "MediaApiImpl.kt", l = {511, 508}, m = "invokeSuspend")
public final class J extends i implements l<Continuation<? super MediaApiAutoPlayResponse>, Object> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public B f80784a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public P0 f80785b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public Long f80786c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public String f80787d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public int f80788e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final /* synthetic */ AutoPlayRequestBody f80789f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final /* synthetic */ Q f80790g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final /* synthetic */ Object f80791h;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public J(AutoPlayRequestBody autoPlayRequestBody, Q q2, Map<String, String> map, Continuation<? super J> continuation) {
        super(1, continuation);
        this.f80789f = autoPlayRequestBody;
        this.f80790g = q2;
        this.f80791h = map;
    }

    /* JADX WARN: Type inference failed for: r1v0, types: [java.lang.Object, java.util.Map] */
    @Override // p150gi.a
    public final Continuation<Unit> create(Continuation<?> continuation) {
        return new J(this.f80789f, this.f80790g, this.f80791h, continuation);
    }

    @Override // p308oi.l
    public final Object invoke(Continuation<? super MediaApiAutoPlayResponse> continuation) {
        return ((J) create(continuation)).invokeSuspend(Unit.f62964a);
    }

    /* JADX WARN: Code restructure failed: missing block: B:18:0x008e, code lost:
    
        if (r14 == r0) goto L19;
     */
    /* JADX WARN: Type inference failed for: r14v7, types: [java.lang.Object, java.util.Map] */
    @Override // p150gi.a
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final java.lang.Object invokeSuspend(java.lang.Object r14) {
        /*
            r13 = this;
            fi.a r0 = p129fi.a.COROUTINE_SUSPENDED
            int r1 = r13.f80788e
            r2 = 2
            r3 = 1
            w9.Q r4 = r13.f80790g
            r5 = 0
            if (r1 == 0) goto L2b
            if (r1 == r3) goto L1c
            if (r1 != r2) goto L14
            p020ai.r.b(r14)
            goto L91
        L14:
            java.lang.IllegalStateException r13 = new java.lang.IllegalStateException
            java.lang.String r14 = "call to 'resume' before 'invoke' with coroutine"
            r13.<init>(r14)
            throw r13
        L1c:
            java.lang.String r1 = r13.f80787d
            java.lang.Long r3 = r13.f80786c
            x9.P0 r6 = r13.f80785b
            jk.B r7 = r13.f80784a
            p020ai.r.b(r14)
            r10 = r7
            r7 = r3
        L29:
            r8 = r1
            goto L71
        L2b:
            p020ai.r.b(r14)
            gk.r r14 = p455w9.Q.f80937x
            r14.getClass()
            com.apple.android.music.mediaapi.models.AutoPlayRequestBody$Companion r1 = com.apple.android.music.mediaapi.models.AutoPlayRequestBody.INSTANCE
            bk.c r1 = r1.serializer()
            com.apple.android.music.mediaapi.models.AutoPlayRequestBody r6 = r13.f80789f
            java.lang.String r14 = r14.d(r1, r6)
            java.util.regex.Pattern r1 = jk.w.f61470e
            java.lang.String r1 = "application/json"
            jk.w r1 = jk.w.a.b(r1)
            jk.B r7 = jk.C.a.b(r14, r1)
            x9.P0 r6 = r4.f80942e
            if (r6 == 0) goto L94
            long r8 = p455w9.Q.v0()
            java.lang.Long r14 = new java.lang.Long
            r14.<init>(r8)
            java.lang.String r1 = r4.E0()
            r13.f80784a = r7
            r13.f80785b = r6
            r13.f80786c = r14
            r13.f80787d = r1
            r13.f80788e = r3
            java.lang.Object r3 = r4.w0(r13)
            if (r3 != r0) goto L6d
            goto L90
        L6d:
            r10 = r7
            r7 = r14
            r14 = r3
            goto L29
        L71:
            r9 = r14
            java.lang.String r9 = (java.lang.String) r9
            gk.r r14 = p455w9.Q.f80937x
            java.lang.Object r14 = r13.f80791h
            r4.getClass()
            java.util.LinkedHashMap r11 = p455w9.Q.q0(r14)
            r13.f80784a = r5
            r13.f80785b = r5
            r13.f80786c = r5
            r13.f80787d = r5
            r13.f80788e = r2
            r12 = r13
            java.lang.Object r14 = r6.A(r7, r8, r9, r10, r11, r12)
            if (r14 != r0) goto L91
        L90:
            return r0
        L91:
            com.apple.android.music.mediaapi.repository.MediaApiAutoPlayResponse r14 = (com.apple.android.music.mediaapi.repository.MediaApiAutoPlayResponse) r14
            return r14
        L94:
            return r5
        */
        throw new UnsupportedOperationException("Method not decompiled: p455w9.J.invokeSuspend(java.lang.Object):java.lang.Object");
    }
}
