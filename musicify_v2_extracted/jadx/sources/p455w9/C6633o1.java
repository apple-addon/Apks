package p455w9;

import com.apple.android.music.mediaapi.repository.MediaApiResponse;
import java.util.Map;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import p150gi.e;
import p150gi.i;
import p308oi.l;

/* JADX INFO: renamed from: w9.o1, reason: case insensitive filesystem */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
@e(c = "com.apple.android.music.mediaapi.network.MediaApiImpl$getSocialProfiles$apiCall$1", f = "MediaApiImpl.kt", l = {805, 806, 802}, m = "invokeSuspend")
public final class C6633o1 extends i implements l<Continuation<? super MediaApiResponse>, Object> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public p495y9.i f81584a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public Long f81585b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public String f81586c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public String f81587d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public int f81588e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final /* synthetic */ Q f81589f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final /* synthetic */ Object f81590g;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C6633o1(Q q2, Map<String, String> map, Continuation<? super C6633o1> continuation) {
        super(1, continuation);
        this.f81589f = q2;
        this.f81590g = map;
    }

    /* JADX WARN: Type inference failed for: r1v0, types: [java.lang.Object, java.util.Map] */
    @Override // p150gi.a
    public final Continuation<Unit> create(Continuation<?> continuation) {
        return new C6633o1(this.f81589f, this.f81590g, continuation);
    }

    @Override // p308oi.l
    public final Object invoke(Continuation<? super MediaApiResponse> continuation) {
        return ((C6633o1) create(continuation)).invokeSuspend(Unit.f62964a);
    }

    /* JADX WARN: Code restructure failed: missing block: B:22:0x0095, code lost:
    
        if (r0 == r7) goto L23;
     */
    /* JADX WARN: Type inference failed for: r9v1, types: [java.lang.Object, java.util.Map] */
    @Override // p150gi.a
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final java.lang.Object invokeSuspend(java.lang.Object r13) {
        /*
            r12 = this;
            fi.a r7 = p129fi.a.COROUTINE_SUSPENDED
            int r0 = r12.f81588e
            r1 = 3
            r2 = 2
            r3 = 1
            r4 = 0
            w9.Q r5 = r12.f81589f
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
            java.lang.String r0 = r12.f81587d
            java.lang.String r2 = r12.f81586c
            java.lang.Long r3 = r12.f81585b
            y9.i r8 = r12.f81584a
            p020ai.r.b(r13)
            r10 = r3
            r3 = r0
            r0 = r2
            r2 = r13
            goto L75
        L30:
            java.lang.String r0 = r12.f81586c
            java.lang.Long r3 = r12.f81585b
            y9.i r8 = r12.f81584a
            p020ai.r.b(r13)
            r10 = r3
            r3 = r13
            goto L62
        L3c:
            p020ai.r.b(r13)
            x9.P0 r0 = r5.f80942e
            if (r0 == 0) goto L9b
            long r8 = p455w9.Q.v0()
            java.lang.Long r10 = new java.lang.Long
            r10.<init>(r8)
            java.lang.String r8 = r5.E0()
            r12.f81584a = r0
            r12.f81585b = r10
            r12.f81586c = r8
            r12.f81588e = r3
            java.lang.Object r3 = r5.w0(r12)
            if (r3 != r7) goto L5f
            goto L97
        L5f:
            r11 = r8
            r8 = r0
            r0 = r11
        L62:
            java.lang.String r3 = (java.lang.String) r3
            r12.f81584a = r8
            r12.f81585b = r10
            r12.f81586c = r0
            r12.f81587d = r3
            r12.f81588e = r2
            java.lang.Object r2 = r5.f0(r12)
            if (r2 != r7) goto L75
            goto L97
        L75:
            java.lang.String r2 = (java.lang.String) r2
            gk.r r9 = p455w9.Q.f80937x
            java.lang.Object r9 = r12.f81590g
            r5.getClass()
            java.util.LinkedHashMap r5 = p455w9.Q.q0(r9)
            r12.f81584a = r4
            r12.f81585b = r4
            r12.f81586c = r4
            r12.f81587d = r4
            r12.f81588e = r1
            r6 = r12
            r4 = r2
            r1 = r10
            r2 = r0
            r0 = r8
            java.lang.Object r0 = r0.B(r1, r2, r3, r4, r5, r6)
            if (r0 != r7) goto L98
        L97:
            return r7
        L98:
            com.apple.android.music.mediaapi.repository.MediaApiResponse r0 = (com.apple.android.music.mediaapi.repository.MediaApiResponse) r0
            return r0
        L9b:
            return r4
        */
        throw new UnsupportedOperationException("Method not decompiled: p455w9.C6633o1.invokeSuspend(java.lang.Object):java.lang.Object");
    }
}
