package p455w9;

import com.apple.android.music.mediaapi.repository.MediaApiSocialResponse;
import java.util.Map;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import p150gi.e;
import p150gi.i;
import p308oi.l;
import p474x9.P0;

/* JADX INFO: renamed from: w9.k1, reason: case insensitive filesystem */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
@e(c = "com.apple.android.music.mediaapi.network.MediaApiImpl$getSocialBadgingMap$3", f = "MediaApiImpl.kt", l = {780, 777}, m = "invokeSuspend")
public final class C6621k1 extends i implements l<Continuation<? super MediaApiSocialResponse>, Object> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public P0 f81492a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public Long f81493b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public String f81494c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public int f81495d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final /* synthetic */ Q f81496e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final /* synthetic */ Object f81497f;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C6621k1(Q q2, Map<String, String> map, Continuation<? super C6621k1> continuation) {
        super(1, continuation);
        this.f81496e = q2;
        this.f81497f = map;
    }

    /* JADX WARN: Type inference failed for: r1v0, types: [java.lang.Object, java.util.Map] */
    @Override // p150gi.a
    public final Continuation<Unit> create(Continuation<?> continuation) {
        return new C6621k1(this.f81496e, this.f81497f, continuation);
    }

    @Override // p308oi.l
    public final Object invoke(Continuation<? super MediaApiSocialResponse> continuation) {
        return ((C6621k1) create(continuation)).invokeSuspend(Unit.f62964a);
    }

    /* JADX WARN: Code restructure failed: missing block: B:18:0x0068, code lost:
    
        if (r13 == r0) goto L19;
     */
    /* JADX WARN: Type inference failed for: r13v5, types: [java.lang.Object, java.util.Map] */
    @Override // p150gi.a
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final java.lang.Object invokeSuspend(java.lang.Object r13) {
        /*
            r12 = this;
            fi.a r0 = p129fi.a.COROUTINE_SUSPENDED
            int r1 = r12.f81495d
            r2 = 2
            r3 = 1
            r4 = 0
            w9.Q r5 = r12.f81496e
            if (r1 == 0) goto L27
            if (r1 == r3) goto L1b
            if (r1 != r2) goto L13
            p020ai.r.b(r13)
            goto L6b
        L13:
            java.lang.IllegalStateException r12 = new java.lang.IllegalStateException
            java.lang.String r13 = "call to 'resume' before 'invoke' with coroutine"
            r12.<init>(r13)
            throw r12
        L1b:
            java.lang.String r1 = r12.f81494c
            java.lang.Long r3 = r12.f81493b
            x9.P0 r6 = r12.f81492a
            p020ai.r.b(r13)
            r7 = r3
        L25:
            r8 = r1
            goto L4d
        L27:
            p020ai.r.b(r13)
            x9.P0 r6 = r5.f80942e
            if (r6 == 0) goto L6e
            long r7 = p455w9.Q.v0()
            java.lang.Long r13 = new java.lang.Long
            r13.<init>(r7)
            java.lang.String r1 = r5.E0()
            r12.f81492a = r6
            r12.f81493b = r13
            r12.f81494c = r1
            r12.f81495d = r3
            java.lang.Object r3 = r5.w0(r12)
            if (r3 != r0) goto L4a
            goto L6a
        L4a:
            r7 = r13
            r13 = r3
            goto L25
        L4d:
            r9 = r13
            java.lang.String r9 = (java.lang.String) r9
            gk.r r13 = p455w9.Q.f80937x
            java.lang.Object r13 = r12.f81497f
            r5.getClass()
            java.util.LinkedHashMap r10 = p455w9.Q.q0(r13)
            r12.f81492a = r4
            r12.f81493b = r4
            r12.f81494c = r4
            r12.f81495d = r2
            r11 = r12
            java.lang.Object r13 = r6.z(r7, r8, r9, r10, r11)
            if (r13 != r0) goto L6b
        L6a:
            return r0
        L6b:
            com.apple.android.music.mediaapi.repository.MediaApiSocialResponse r13 = (com.apple.android.music.mediaapi.repository.MediaApiSocialResponse) r13
            return r13
        L6e:
            return r4
        */
        throw new UnsupportedOperationException("Method not decompiled: p455w9.C6621k1.invokeSuspend(java.lang.Object):java.lang.Object");
    }
}
