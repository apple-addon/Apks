package p455w9;

import com.apple.android.music.mediaapi.repository.MediaApiResponse;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import p150gi.e;
import p150gi.i;
import p308oi.l;
import p474x9.Z1;

/* JADX INFO: renamed from: w9.m1, reason: case insensitive filesystem */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
@e(c = "com.apple.android.music.mediaapi.network.MediaApiImpl$getSocialProfile$apiCall$1", f = "MediaApiImpl.kt", l = {866, 866}, m = "invokeSuspend")
public final class C6627m1 extends i implements l<Continuation<? super MediaApiResponse>, Object> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public Z1 f81540a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public Long f81541b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public String f81542c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public int f81543d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final /* synthetic */ Q f81544e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final /* synthetic */ String f81545f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final /* synthetic */ String f81546g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final /* synthetic */ String f81547h;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C6627m1(Q q2, String str, String str2, String str3, Continuation<? super C6627m1> continuation) {
        super(1, continuation);
        this.f81544e = q2;
        this.f81545f = str;
        this.f81546g = str2;
        this.f81547h = str3;
    }

    @Override // p150gi.a
    public final Continuation<Unit> create(Continuation<?> continuation) {
        return new C6627m1(this.f81544e, this.f81545f, this.f81546g, this.f81547h, continuation);
    }

    @Override // p308oi.l
    public final Object invoke(Continuation<? super MediaApiResponse> continuation) {
        return ((C6627m1) create(continuation)).invokeSuspend(Unit.f62964a);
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
            int r1 = r13.f81543d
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
            java.lang.String r1 = r13.f81542c
            java.lang.Long r3 = r13.f81541b
            x9.Z1 r5 = r13.f81540a
            p020ai.r.b(r14)
            r7 = r1
            r6 = r3
            goto L4c
        L25:
            p020ai.r.b(r14)
            w9.Q r14 = r13.f81544e
            x9.Z1 r5 = r14.l
            if (r5 == 0) goto L68
            long r6 = p455w9.Q.v0()
            java.lang.Long r1 = new java.lang.Long
            r1.<init>(r6)
            java.lang.String r6 = r14.E0()
            r13.f81540a = r5
            r13.f81541b = r1
            r13.f81542c = r6
            r13.f81543d = r3
            java.lang.Object r14 = r14.w0(r13)
            if (r14 != r0) goto L4a
            goto L64
        L4a:
            r7 = r6
            r6 = r1
        L4c:
            r8 = r14
            java.lang.String r8 = (java.lang.String) r8
            r13.f81540a = r4
            r13.f81541b = r4
            r13.f81542c = r4
            r13.f81543d = r2
            java.lang.String r9 = r13.f81545f
            java.lang.String r10 = r13.f81546g
            java.lang.String r11 = r13.f81547h
            r12 = r13
            java.lang.Object r14 = r5.l(r6, r7, r8, r9, r10, r11, r12)
            if (r14 != r0) goto L65
        L64:
            return r0
        L65:
            com.apple.android.music.mediaapi.repository.MediaApiResponse r14 = (com.apple.android.music.mediaapi.repository.MediaApiResponse) r14
            return r14
        L68:
            return r4
        */
        throw new UnsupportedOperationException("Method not decompiled: p455w9.C6627m1.invokeSuspend(java.lang.Object):java.lang.Object");
    }
}
