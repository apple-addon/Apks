package p455w9;

import kotlin.Unit;
import kotlin.coroutines.Continuation;
import p150gi.e;
import p150gi.i;
import p308oi.l;
import p474x9.P0;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
@e(c = "com.apple.android.music.mediaapi.network.MediaApiImpl$rawResponseFromUrl$apiCall$1", f = "MediaApiImpl.kt", l = {1064, 1064}, m = "invokeSuspend")
public final class H1 extends i implements l<Continuation<? super String>, Object> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public P0 f80751a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public Long f80752b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public String f80753c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public int f80754d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final /* synthetic */ String f80755e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final /* synthetic */ Q f80756f;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public H1(String str, Continuation continuation, Q q2) {
        super(1, continuation);
        this.f80755e = str;
        this.f80756f = q2;
    }

    @Override // p150gi.a
    public final Continuation<Unit> create(Continuation<?> continuation) {
        return new H1(this.f80755e, continuation, this.f80756f);
    }

    @Override // p308oi.l
    public final Object invoke(Continuation<? super String> continuation) {
        return ((H1) create(continuation)).invokeSuspend(Unit.f62964a);
    }

    /* JADX WARN: Code restructure failed: missing block: B:17:0x005e, code lost:
    
        if (r12 == r0) goto L18;
     */
    @Override // p150gi.a
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final java.lang.Object invokeSuspend(java.lang.Object r12) {
        /*
            r11 = this;
            fi.a r0 = p129fi.a.COROUTINE_SUSPENDED
            int r1 = r11.f80754d
            r2 = 2
            r3 = 1
            r4 = 0
            if (r1 == 0) goto L25
            if (r1 == r3) goto L19
            if (r1 != r2) goto L11
            p020ai.r.b(r12)
            goto L61
        L11:
            java.lang.IllegalStateException r11 = new java.lang.IllegalStateException
            java.lang.String r12 = "call to 'resume' before 'invoke' with coroutine"
            r11.<init>(r12)
            throw r11
        L19:
            java.lang.String r1 = r11.f80753c
            java.lang.Long r3 = r11.f80752b
            x9.P0 r5 = r11.f80751a
            p020ai.r.b(r12)
            r7 = r1
            r6 = r3
            goto L4c
        L25:
            p020ai.r.b(r12)
            w9.Q r12 = r11.f80756f
            x9.P0 r5 = r12.f80942e
            if (r5 == 0) goto L64
            long r6 = p455w9.Q.v0()
            java.lang.Long r1 = new java.lang.Long
            r1.<init>(r6)
            java.lang.String r6 = r12.E0()
            r11.f80751a = r5
            r11.f80752b = r1
            r11.f80753c = r6
            r11.f80754d = r3
            java.lang.Object r12 = r12.w0(r11)
            if (r12 != r0) goto L4a
            goto L60
        L4a:
            r7 = r6
            r6 = r1
        L4c:
            r8 = r12
            java.lang.String r8 = (java.lang.String) r8
            r11.f80751a = r4
            r11.f80752b = r4
            r11.f80753c = r4
            r11.f80754d = r2
            java.lang.String r9 = r11.f80755e
            r10 = r11
            java.lang.Object r12 = r5.j(r6, r7, r8, r9, r10)
            if (r12 != r0) goto L61
        L60:
            return r0
        L61:
            java.lang.String r12 = (java.lang.String) r12
            return r12
        L64:
            return r4
        */
        throw new UnsupportedOperationException("Method not decompiled: p455w9.H1.invokeSuspend(java.lang.Object):java.lang.Object");
    }
}
