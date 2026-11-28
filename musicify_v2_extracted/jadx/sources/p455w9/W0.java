package p455w9;

import E8.g;
import com.apple.android.music.mediaapi.repository.MediaApiResponse;
import java.util.Map;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import p150gi.e;
import p150gi.i;
import p308oi.l;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
@e(c = "com.apple.android.music.mediaapi.network.MediaApiImpl$getRoomById$3", f = "MediaApiImpl.kt", l = {1360, 1361, 1358}, m = "invokeSuspend")
public final class W0 extends i implements l<Continuation<? super MediaApiResponse>, Object> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public g f81158a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public String f81159b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public String f81160c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public int f81161d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final /* synthetic */ Q f81162e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final /* synthetic */ String f81163f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final /* synthetic */ Map<String, String> f81164g;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public W0(String str, Map map, Continuation continuation, Q q2) {
        super(1, continuation);
        this.f81162e = q2;
        this.f81163f = str;
        this.f81164g = map;
    }

    @Override // p150gi.a
    public final Continuation<Unit> create(Continuation<?> continuation) {
        return new W0(this.f81163f, this.f81164g, continuation, this.f81162e);
    }

    @Override // p308oi.l
    public final Object invoke(Continuation<? super MediaApiResponse> continuation) {
        return ((W0) create(continuation)).invokeSuspend(Unit.f62964a);
    }

    /* JADX WARN: Code restructure failed: missing block: B:23:0x007d, code lost:
    
        if (r0 == r7) goto L24;
     */
    @Override // p150gi.a
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final java.lang.Object invokeSuspend(java.lang.Object r11) throws java.lang.Throwable {
        /*
            r10 = this;
            fi.a r7 = p129fi.a.COROUTINE_SUSPENDED
            int r0 = r10.f81161d
            r1 = 3
            r2 = 2
            r3 = 1
            w9.Q r4 = r10.f81162e
            r5 = 0
            if (r0 == 0) goto L37
            if (r0 == r3) goto L2d
            if (r0 == r2) goto L20
            if (r0 != r1) goto L18
            p020ai.r.b(r11)
            r0 = r11
            goto L80
        L18:
            java.lang.IllegalStateException r0 = new java.lang.IllegalStateException
            java.lang.String r1 = "call to 'resume' before 'invoke' with coroutine"
            r0.<init>(r1)
            throw r0
        L20:
            java.lang.String r0 = r10.f81160c
            java.lang.String r2 = r10.f81159b
            E8.g r3 = r10.f81158a
            p020ai.r.b(r11)
            r8 = r3
            r3 = r2
            r2 = r11
            goto L66
        L2d:
            java.lang.String r0 = r10.f81159b
            E8.g r3 = r10.f81158a
            p020ai.r.b(r11)
            r8 = r3
            r3 = r11
            goto L52
        L37:
            p020ai.r.b(r11)
            E8.g r0 = r4.f80950n
            if (r0 == 0) goto L83
            java.lang.String r8 = r4.E0()
            r10.f81158a = r0
            r10.f81159b = r8
            r10.f81161d = r3
            java.lang.Object r3 = r4.w0(r10)
            if (r3 != r7) goto L4f
            goto L7f
        L4f:
            r9 = r8
            r8 = r0
            r0 = r9
        L52:
            java.lang.String r3 = (java.lang.String) r3
            r10.f81158a = r8
            r10.f81159b = r0
            r10.f81160c = r3
            r10.f81161d = r2
            java.lang.Object r2 = r4.f0(r10)
            if (r2 != r7) goto L63
            goto L7f
        L63:
            r9 = r3
            r3 = r0
            r0 = r9
        L66:
            java.lang.String r2 = (java.lang.String) r2
            r10.f81158a = r5
            r10.f81159b = r5
            r10.f81160c = r5
            r10.f81161d = r1
            java.lang.String r4 = r10.f81163f
            java.util.Map<java.lang.String, java.lang.String> r5 = r10.f81164g
            r6 = r10
            r1 = r3
            r3 = r2
            r2 = r0
            r0 = r8
            java.lang.Object r0 = r0.g(r1, r2, r3, r4, r5, r6)
            if (r0 != r7) goto L80
        L7f:
            return r7
        L80:
            com.apple.android.music.mediaapi.repository.MediaApiResponse r0 = (com.apple.android.music.mediaapi.repository.MediaApiResponse) r0
            return r0
        L83:
            return r5
        */
        throw new UnsupportedOperationException("Method not decompiled: p455w9.W0.invokeSuspend(java.lang.Object):java.lang.Object");
    }
}
