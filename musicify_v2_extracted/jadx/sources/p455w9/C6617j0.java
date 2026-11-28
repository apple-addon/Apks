package p455w9;

import E8.g;
import com.apple.android.music.mediaapi.repository.MediaApiMultiplexResponse;
import java.util.HashMap;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import p150gi.e;
import p150gi.i;
import p308oi.l;

/* JADX INFO: renamed from: w9.j0, reason: case insensitive filesystem */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
@e(c = "com.apple.android.music.mediaapi.network.MediaApiImpl$getMultiplex$2", f = "MediaApiImpl.kt", l = {1407, 1408, 1404}, m = "invokeSuspend")
public final class C6617j0 extends i implements l<Continuation<? super MediaApiMultiplexResponse>, Object> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public g f81457a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public Long f81458b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public String f81459c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public String f81460d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public int f81461e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final /* synthetic */ Q f81462f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final /* synthetic */ String f81463g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final /* synthetic */ HashMap f81464h;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C6617j0(Q q2, String str, HashMap map, Continuation continuation) {
        super(1, continuation);
        this.f81462f = q2;
        this.f81463g = str;
        this.f81464h = map;
    }

    @Override // p150gi.a
    public final Continuation<Unit> create(Continuation<?> continuation) {
        return new C6617j0(this.f81462f, this.f81463g, this.f81464h, continuation);
    }

    @Override // p308oi.l
    public final Object invoke(Continuation<? super MediaApiMultiplexResponse> continuation) {
        return ((C6617j0) create(continuation)).invokeSuspend(Unit.f62964a);
    }

    /* JADX WARN: Code restructure failed: missing block: B:22:0x009a, code lost:
    
        if (r0 == r8) goto L23;
     */
    @Override // p150gi.a
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final java.lang.Object invokeSuspend(java.lang.Object r13) throws java.lang.Throwable {
        /*
            r12 = this;
            fi.a r8 = p129fi.a.COROUTINE_SUSPENDED
            int r0 = r12.f81461e
            r1 = 3
            r2 = 2
            r3 = 1
            r4 = 0
            w9.Q r5 = r12.f81462f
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
            java.lang.String r0 = r12.f81460d
            java.lang.String r2 = r12.f81459c
            java.lang.Long r3 = r12.f81458b
            E8.g r6 = r12.f81457a
            p020ai.r.b(r13)
            r9 = r6
            r6 = r3
            r3 = r0
            r0 = r2
            r2 = r13
            goto L77
        L31:
            java.lang.String r0 = r12.f81459c
            java.lang.Long r3 = r12.f81458b
            E8.g r6 = r12.f81457a
            p020ai.r.b(r13)
            r9 = r6
            r6 = r3
            r3 = r13
            goto L64
        L3e:
            p020ai.r.b(r13)
            E8.g r0 = r5.f80950n
            if (r0 == 0) goto La0
            long r9 = p455w9.Q.v0()
            java.lang.Long r6 = new java.lang.Long
            r6.<init>(r9)
            java.lang.String r9 = r5.E0()
            r12.f81457a = r0
            r12.f81458b = r6
            r12.f81459c = r9
            r12.f81461e = r3
            java.lang.Object r3 = r5.w0(r12)
            if (r3 != r8) goto L61
            goto L9c
        L61:
            r11 = r9
            r9 = r0
            r0 = r11
        L64:
            java.lang.String r3 = (java.lang.String) r3
            r12.f81457a = r9
            r12.f81458b = r6
            r12.f81459c = r0
            r12.f81460d = r3
            r12.f81461e = r2
            java.lang.Object r2 = r5.f0(r12)
            if (r2 != r8) goto L77
            goto L9c
        L77:
            java.lang.String r2 = (java.lang.String) r2
            gk.r r10 = p455w9.Q.f80937x
            java.util.HashMap r10 = r12.f81464h
            r5.getClass()
            java.util.LinkedHashMap r5 = p455w9.Q.q0(r10)
            r12.f81457a = r4
            r12.f81458b = r4
            r12.f81459c = r4
            r12.f81460d = r4
            r12.f81461e = r1
            r1 = r6
            r6 = r5
            java.lang.String r5 = r12.f81463g
            r7 = r12
            r4 = r2
            r2 = r0
            r0 = r9
            java.lang.Object r0 = r0.d(r1, r2, r3, r4, r5, r6, r7)
            if (r0 != r8) goto L9d
        L9c:
            return r8
        L9d:
            com.apple.android.music.mediaapi.repository.MediaApiMultiplexResponse r0 = (com.apple.android.music.mediaapi.repository.MediaApiMultiplexResponse) r0
            return r0
        La0:
            return r4
        */
        throw new UnsupportedOperationException("Method not decompiled: p455w9.C6617j0.invokeSuspend(java.lang.Object):java.lang.Object");
    }
}
