package p455w9;

import com.apple.android.music.mediaapi.repository.MediaApiResponse;
import com.google.android.gms.internal.cast.C4401g0;
import java.util.LinkedHashMap;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import p150gi.e;
import p150gi.i;
import p308oi.l;

/* JADX INFO: renamed from: w9.c1, reason: case insensitive filesystem */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
@e(c = "com.apple.android.music.mediaapi.network.MediaApiImpl$getSearchRecommendations$2", f = "MediaApiImpl.kt", l = {619, 620, 616}, m = "invokeSuspend")
public final class C6597c1 extends i implements l<Continuation<? super MediaApiResponse>, Object> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public C4401g0 f81293a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public Long f81294b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public String f81295c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public String f81296d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public int f81297e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final /* synthetic */ Q f81298f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final /* synthetic */ LinkedHashMap f81299g;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C6597c1(Q q2, LinkedHashMap linkedHashMap, Continuation continuation) {
        super(1, continuation);
        this.f81298f = q2;
        this.f81299g = linkedHashMap;
    }

    @Override // p150gi.a
    public final Continuation<Unit> create(Continuation<?> continuation) {
        return new C6597c1(this.f81298f, this.f81299g, continuation);
    }

    @Override // p308oi.l
    public final Object invoke(Continuation<? super MediaApiResponse> continuation) {
        return ((C6597c1) create(continuation)).invokeSuspend(Unit.f62964a);
    }

    /* JADX WARN: Code restructure failed: missing block: B:22:0x0095, code lost:
    
        if (r0 == r7) goto L23;
     */
    @Override // p150gi.a
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final java.lang.Object invokeSuspend(java.lang.Object r13) throws java.lang.Throwable {
        /*
            r12 = this;
            fi.a r7 = p129fi.a.COROUTINE_SUSPENDED
            int r0 = r12.f81297e
            r1 = 3
            r2 = 2
            r3 = 1
            r4 = 0
            w9.Q r5 = r12.f81298f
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
            java.lang.String r0 = r12.f81296d
            java.lang.String r2 = r12.f81295c
            java.lang.Long r3 = r12.f81294b
            com.google.android.gms.internal.cast.g0 r8 = r12.f81293a
            p020ai.r.b(r13)
            r10 = r3
            r3 = r0
            r0 = r2
            r2 = r13
            goto L75
        L30:
            java.lang.String r0 = r12.f81295c
            java.lang.Long r3 = r12.f81294b
            com.google.android.gms.internal.cast.g0 r8 = r12.f81293a
            p020ai.r.b(r13)
            r10 = r3
            r3 = r13
            goto L62
        L3c:
            p020ai.r.b(r13)
            com.google.android.gms.internal.cast.g0 r0 = r5.f80947j
            if (r0 == 0) goto L9b
            long r8 = p455w9.Q.v0()
            java.lang.Long r10 = new java.lang.Long
            r10.<init>(r8)
            java.lang.String r8 = r5.E0()
            r12.f81293a = r0
            r12.f81294b = r10
            r12.f81295c = r8
            r12.f81297e = r3
            java.lang.Object r3 = r5.w0(r12)
            if (r3 != r7) goto L5f
            goto L97
        L5f:
            r11 = r8
            r8 = r0
            r0 = r11
        L62:
            java.lang.String r3 = (java.lang.String) r3
            r12.f81293a = r8
            r12.f81294b = r10
            r12.f81295c = r0
            r12.f81296d = r3
            r12.f81297e = r2
            java.lang.Object r2 = r5.f0(r12)
            if (r2 != r7) goto L75
            goto L97
        L75:
            java.lang.String r2 = (java.lang.String) r2
            gk.r r9 = p455w9.Q.f80937x
            java.util.LinkedHashMap r9 = r12.f81299g
            r5.getClass()
            java.util.LinkedHashMap r5 = p455w9.Q.q0(r9)
            r12.f81293a = r4
            r12.f81294b = r4
            r12.f81295c = r4
            r12.f81296d = r4
            r12.f81297e = r1
            r6 = r12
            r4 = r2
            r1 = r10
            r2 = r0
            r0 = r8
            java.lang.Object r0 = r0.a(r1, r2, r3, r4, r5, r6)
            if (r0 != r7) goto L98
        L97:
            return r7
        L98:
            com.apple.android.music.mediaapi.repository.MediaApiResponse r0 = (com.apple.android.music.mediaapi.repository.MediaApiResponse) r0
            return r0
        L9b:
            return r4
        */
        throw new UnsupportedOperationException("Method not decompiled: p455w9.C6597c1.invokeSuspend(java.lang.Object):java.lang.Object");
    }
}
