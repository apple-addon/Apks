package p455w9;

import com.apple.android.music.mediaapi.repository.MediaApiSuggestedEntitiesResponse;
import java.util.LinkedHashMap;
import jk.B;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import p150gi.e;
import p150gi.i;
import p308oi.l;
import p474x9.C6787c1;

/* JADX INFO: renamed from: w9.s1, reason: case insensitive filesystem */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
@e(c = "com.apple.android.music.mediaapi.network.MediaApiImpl$getSuggestedRecommendations$2", f = "MediaApiImpl.kt", l = {680, 677}, m = "invokeSuspend")
public final class C6644s1 extends i implements l<Continuation<? super MediaApiSuggestedEntitiesResponse>, Object> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public C6787c1 f81677a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public Long f81678b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public String f81679c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public int f81680d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final /* synthetic */ Q f81681e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final /* synthetic */ LinkedHashMap f81682f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final /* synthetic */ B f81683g;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C6644s1(Q q2, LinkedHashMap linkedHashMap, B b10, Continuation continuation) {
        super(1, continuation);
        this.f81681e = q2;
        this.f81682f = linkedHashMap;
        this.f81683g = b10;
    }

    @Override // p150gi.a
    public final Continuation<Unit> create(Continuation<?> continuation) {
        return new C6644s1(this.f81681e, this.f81682f, this.f81683g, continuation);
    }

    @Override // p308oi.l
    public final Object invoke(Continuation<? super MediaApiSuggestedEntitiesResponse> continuation) {
        return ((C6644s1) create(continuation)).invokeSuspend(Unit.f62964a);
    }

    /* JADX WARN: Code restructure failed: missing block: B:18:0x006a, code lost:
    
        if (r14 == r0) goto L19;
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
            int r1 = r13.f81680d
            r2 = 2
            r3 = 1
            r4 = 0
            w9.Q r5 = r13.f81681e
            if (r1 == 0) goto L27
            if (r1 == r3) goto L1b
            if (r1 != r2) goto L13
            p020ai.r.b(r14)
            goto L6d
        L13:
            java.lang.IllegalStateException r13 = new java.lang.IllegalStateException
            java.lang.String r14 = "call to 'resume' before 'invoke' with coroutine"
            r13.<init>(r14)
            throw r13
        L1b:
            java.lang.String r1 = r13.f81679c
            java.lang.Long r3 = r13.f81678b
            x9.c1 r6 = r13.f81677a
            p020ai.r.b(r14)
            r7 = r3
        L25:
            r8 = r1
            goto L4d
        L27:
            p020ai.r.b(r14)
            x9.c1 r6 = r5.f80943f
            if (r6 == 0) goto L70
            long r7 = p455w9.Q.v0()
            java.lang.Long r14 = new java.lang.Long
            r14.<init>(r7)
            java.lang.String r1 = r5.E0()
            r13.f81677a = r6
            r13.f81678b = r14
            r13.f81679c = r1
            r13.f81680d = r3
            java.lang.Object r3 = r5.w0(r13)
            if (r3 != r0) goto L4a
            goto L6c
        L4a:
            r7 = r14
            r14 = r3
            goto L25
        L4d:
            r9 = r14
            java.lang.String r9 = (java.lang.String) r9
            gk.r r14 = p455w9.Q.f80937x
            java.util.LinkedHashMap r14 = r13.f81682f
            r5.getClass()
            java.util.LinkedHashMap r10 = p455w9.Q.q0(r14)
            r13.f81677a = r4
            r13.f81678b = r4
            r13.f81679c = r4
            r13.f81680d = r2
            jk.B r11 = r13.f81683g
            r12 = r13
            java.lang.Object r14 = r6.c(r7, r8, r9, r10, r11, r12)
            if (r14 != r0) goto L6d
        L6c:
            return r0
        L6d:
            com.apple.android.music.mediaapi.repository.MediaApiSuggestedEntitiesResponse r14 = (com.apple.android.music.mediaapi.repository.MediaApiSuggestedEntitiesResponse) r14
            return r14
        L70:
            return r4
        */
        throw new UnsupportedOperationException("Method not decompiled: p455w9.C6644s1.invokeSuspend(java.lang.Object):java.lang.Object");
    }
}
