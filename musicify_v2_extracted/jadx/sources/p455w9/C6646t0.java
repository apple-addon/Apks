package p455w9;

import com.apple.android.music.mediaapi.repository.MediaApiResponse;
import java.util.Map;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import p150gi.e;
import p150gi.i;
import p308oi.l;
import p474x9.P0;

/* JADX INFO: renamed from: w9.t0, reason: case insensitive filesystem */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
@e(c = "com.apple.android.music.mediaapi.network.MediaApiImpl$getMusicSummariesShareAsset$2", f = "MediaApiImpl.kt", l = {725, 722}, m = "invokeSuspend")
public final class C6646t0 extends i implements l<Continuation<? super MediaApiResponse>, Object> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public P0 f81690a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public Long f81691b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public String f81692c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public int f81693d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final /* synthetic */ Q f81694e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final /* synthetic */ String f81695f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final /* synthetic */ String f81696g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final /* synthetic */ String f81697h;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public final /* synthetic */ String f81698j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public final /* synthetic */ String f81699k;
    public final /* synthetic */ String l;

    /* JADX INFO: renamed from: x, reason: collision with root package name */
    public final /* synthetic */ Map<String, String> f81700x;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C6646t0(Q q2, String str, String str2, String str3, String str4, String str5, String str6, Map<String, String> map, Continuation<? super C6646t0> continuation) {
        super(1, continuation);
        this.f81694e = q2;
        this.f81695f = str;
        this.f81696g = str2;
        this.f81697h = str3;
        this.f81698j = str4;
        this.f81699k = str5;
        this.l = str6;
        this.f81700x = map;
    }

    @Override // p150gi.a
    public final Continuation<Unit> create(Continuation<?> continuation) {
        return new C6646t0(this.f81694e, this.f81695f, this.f81696g, this.f81697h, this.f81698j, this.f81699k, this.l, this.f81700x, continuation);
    }

    @Override // p308oi.l
    public final Object invoke(Continuation<? super MediaApiResponse> continuation) {
        return ((C6646t0) create(continuation)).invokeSuspend(Unit.f62964a);
    }

    /* JADX WARN: Code restructure failed: missing block: B:17:0x007b, code lost:
    
        if (r0 == r12) goto L18;
     */
    @Override // p150gi.a
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final java.lang.Object invokeSuspend(java.lang.Object r15) {
        /*
            r14 = this;
            fi.a r12 = p129fi.a.COROUTINE_SUSPENDED
            int r0 = r14.f81693d
            r1 = 2
            r2 = 1
            r3 = 0
            w9.Q r4 = r14.f81694e
            if (r0 == 0) goto L2a
            if (r0 == r2) goto L1d
            if (r0 != r1) goto L15
            p020ai.r.b(r15)
            r0 = r15
            goto L7e
        L15:
            java.lang.IllegalStateException r0 = new java.lang.IllegalStateException
            java.lang.String r1 = "call to 'resume' before 'invoke' with coroutine"
            r0.<init>(r1)
            throw r0
        L1d:
            java.lang.String r0 = r14.f81692c
            java.lang.Long r2 = r14.f81691b
            x9.P0 r5 = r14.f81690a
            p020ai.r.b(r15)
            r6 = r5
            r5 = r2
            r2 = r15
            goto L51
        L2a:
            p020ai.r.b(r15)
            x9.P0 r5 = r4.f80942e
            if (r5 == 0) goto L81
            long r6 = p455w9.Q.v0()
            java.lang.Long r0 = new java.lang.Long
            r0.<init>(r6)
            java.lang.String r6 = r4.E0()
            r14.f81690a = r5
            r14.f81691b = r0
            r14.f81692c = r6
            r14.f81693d = r2
            java.lang.Object r2 = r4.w0(r14)
            if (r2 != r12) goto L4d
            goto L7d
        L4d:
            r13 = r5
            r5 = r0
            r0 = r6
            r6 = r13
        L51:
            java.lang.String r2 = (java.lang.String) r2
            gk.r r7 = p455w9.Q.f80937x
            r4.getClass()
            java.util.Map<java.lang.String, java.lang.String> r4 = r14.f81700x
            java.util.LinkedHashMap r10 = p455w9.Q.q0(r4)
            r14.f81690a = r3
            r14.f81691b = r3
            r14.f81692c = r3
            r14.f81693d = r1
            java.lang.String r8 = r14.f81699k
            java.lang.String r9 = r14.l
            java.lang.String r4 = r14.f81695f
            r1 = r5
            java.lang.String r5 = r14.f81696g
            r3 = r2
            r2 = r0
            r0 = r6
            java.lang.String r6 = r14.f81697h
            java.lang.String r7 = r14.f81698j
            r11 = r14
            java.lang.Object r0 = r0.i(r1, r2, r3, r4, r5, r6, r7, r8, r9, r10, r11)
            if (r0 != r12) goto L7e
        L7d:
            return r12
        L7e:
            com.apple.android.music.mediaapi.repository.MediaApiResponse r0 = (com.apple.android.music.mediaapi.repository.MediaApiResponse) r0
            return r0
        L81:
            return r3
        */
        throw new UnsupportedOperationException("Method not decompiled: p455w9.C6646t0.invokeSuspend(java.lang.Object):java.lang.Object");
    }
}
