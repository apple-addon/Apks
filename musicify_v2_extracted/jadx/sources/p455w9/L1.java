package p455w9;

import com.apple.android.music.mediaapi.repository.MediaApiResponse;
import jk.C;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import p150gi.e;
import p150gi.i;
import p308oi.l;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
@e(c = "com.apple.android.music.mediaapi.network.MediaApiImpl$reportAConcern$2", f = "MediaApiImpl.kt", l = {1373, 1374, 1370}, m = "invokeSuspend")
public final class L1 extends i implements l<Continuation<? super MediaApiResponse>, Object> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public C f80844a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public p495y9.i f80845b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public Long f80846c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public String f80847d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public String f80848e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public int f80849f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final /* synthetic */ String f80850g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final /* synthetic */ Q f80851h;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public L1(String str, Continuation continuation, Q q2) {
        super(1, continuation);
        this.f80850g = str;
        this.f80851h = q2;
    }

    @Override // p150gi.a
    public final Continuation<Unit> create(Continuation<?> continuation) {
        return new L1(this.f80850g, continuation, this.f80851h);
    }

    @Override // p308oi.l
    public final Object invoke(Continuation<? super MediaApiResponse> continuation) {
        return ((L1) create(continuation)).invokeSuspend(Unit.f62964a);
    }

    /* JADX WARN: Code restructure failed: missing block: B:24:0x00a6, code lost:
    
        if (r15 == r0) goto L25;
     */
    @Override // p150gi.a
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final java.lang.Object invokeSuspend(java.lang.Object r15) {
        /*
            r14 = this;
            fi.a r0 = p129fi.a.COROUTINE_SUSPENDED
            int r1 = r14.f80849f
            r2 = 3
            r3 = 2
            r4 = 1
            w9.Q r5 = r14.f80851h
            r6 = 0
            if (r1 == 0) goto L3f
            if (r1 == r4) goto L33
            if (r1 == r3) goto L1f
            if (r1 != r2) goto L17
            p020ai.r.b(r15)
            goto La9
        L17:
            java.lang.IllegalStateException r14 = new java.lang.IllegalStateException
            java.lang.String r15 = "call to 'resume' before 'invoke' with coroutine"
            r14.<init>(r15)
            throw r14
        L1f:
            java.lang.String r1 = r14.f80848e
            java.lang.String r3 = r14.f80847d
            java.lang.Long r4 = r14.f80846c
            y9.i r5 = r14.f80845b
            jk.C r7 = r14.f80844a
            p020ai.r.b(r15)
            r10 = r1
            r9 = r3
            r12 = r7
            r7 = r5
        L30:
            r8 = r4
            goto L92
        L33:
            java.lang.String r1 = r14.f80847d
            java.lang.Long r4 = r14.f80846c
            y9.i r7 = r14.f80845b
            jk.C r8 = r14.f80844a
            p020ai.r.b(r15)
            goto L78
        L3f:
            p020ai.r.b(r15)
            java.util.regex.Pattern r15 = jk.w.f61470e
            java.lang.String r15 = "application/json"
            jk.w r15 = jk.w.a.a(r15)
            java.lang.String r1 = r14.f80850g
            jk.B r15 = jk.C.a.b(r1, r15)
            x9.P0 r1 = r5.f80942e
            if (r1 == 0) goto Lac
            long r7 = p455w9.Q.v0()
            java.lang.Long r9 = new java.lang.Long
            r9.<init>(r7)
            java.lang.String r7 = r5.E0()
            r14.f80844a = r15
            r14.f80845b = r1
            r14.f80846c = r9
            r14.f80847d = r7
            r14.f80849f = r4
            java.lang.Object r4 = r5.w0(r14)
            if (r4 != r0) goto L72
            goto La8
        L72:
            r8 = r7
            r7 = r1
            r1 = r8
            r8 = r15
            r15 = r4
            r4 = r9
        L78:
            java.lang.String r15 = (java.lang.String) r15
            r14.f80844a = r8
            r14.f80845b = r7
            r14.f80846c = r4
            r14.f80847d = r1
            r14.f80848e = r15
            r14.f80849f = r3
            java.lang.Object r3 = r5.f0(r14)
            if (r3 != r0) goto L8d
            goto La8
        L8d:
            r10 = r15
            r9 = r1
            r15 = r3
            r12 = r8
            goto L30
        L92:
            r11 = r15
            java.lang.String r11 = (java.lang.String) r11
            r14.f80844a = r6
            r14.f80845b = r6
            r14.f80846c = r6
            r14.f80847d = r6
            r14.f80848e = r6
            r14.f80849f = r2
            r13 = r14
            java.lang.Object r15 = r7.s(r8, r9, r10, r11, r12, r13)
            if (r15 != r0) goto La9
        La8:
            return r0
        La9:
            com.apple.android.music.mediaapi.repository.MediaApiResponse r15 = (com.apple.android.music.mediaapi.repository.MediaApiResponse) r15
            return r15
        Lac:
            return r6
        */
        throw new UnsupportedOperationException("Method not decompiled: p455w9.L1.invokeSuspend(java.lang.Object):java.lang.Object");
    }
}
