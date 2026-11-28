package p455w9;

import com.apple.android.music.mediaapi.models.anthem.AnthemResponse;
import jk.B;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import p150gi.e;
import p150gi.i;
import p308oi.l;
import p474x9.C6791e;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
@e(c = "com.apple.android.music.mediaapi.network.MediaApiImpl$initializeIntelligencePlaylist$2", f = "MediaApiImpl.kt", l = {1454, 1451}, m = "invokeSuspend")
public final class C1 extends i implements l<Continuation<? super AnthemResponse>, Object> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public C6791e f80638a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public Long f80639b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public String f80640c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public int f80641d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final /* synthetic */ Q f80642e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final /* synthetic */ B f80643f;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C1(Q q2, B b10, Continuation continuation) {
        super(1, continuation);
        this.f80642e = q2;
        this.f80643f = b10;
    }

    @Override // p150gi.a
    public final Continuation<Unit> create(Continuation<?> continuation) {
        return new C1(this.f80642e, this.f80643f, continuation);
    }

    @Override // p308oi.l
    public final Object invoke(Continuation<? super AnthemResponse> continuation) {
        return ((C1) create(continuation)).invokeSuspend(Unit.f62964a);
    }

    /* JADX WARN: Code restructure failed: missing block: B:17:0x0063, code lost:
    
        if (r15 == r0) goto L18;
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
            int r1 = r14.f80641d
            r2 = 2
            r3 = 1
            r4 = 0
            if (r1 == 0) goto L25
            if (r1 == r3) goto L19
            if (r1 != r2) goto L11
            p020ai.r.b(r15)
            goto L66
        L11:
            java.lang.IllegalStateException r14 = new java.lang.IllegalStateException
            java.lang.String r15 = "call to 'resume' before 'invoke' with coroutine"
            r14.<init>(r15)
            throw r14
        L19:
            java.lang.String r1 = r14.f80640c
            java.lang.Long r3 = r14.f80639b
            x9.e r5 = r14.f80638a
            p020ai.r.b(r15)
            r7 = r1
            r6 = r3
            goto L4c
        L25:
            p020ai.r.b(r15)
            w9.Q r15 = r14.f80642e
            x9.e r5 = r15.f80952p
            if (r5 == 0) goto L69
            long r6 = p455w9.Q.v0()
            java.lang.Long r1 = new java.lang.Long
            r1.<init>(r6)
            java.lang.String r6 = r15.E0()
            r14.f80638a = r5
            r14.f80639b = r1
            r14.f80640c = r6
            r14.f80641d = r3
            java.lang.Object r15 = r15.w0(r14)
            if (r15 != r0) goto L4a
            goto L65
        L4a:
            r7 = r6
            r6 = r1
        L4c:
            r8 = r15
            java.lang.String r8 = (java.lang.String) r8
            r14.f80638a = r4
            r14.f80639b = r4
            r14.f80640c = r4
            r14.f80641d = r2
            jk.B r11 = r14.f80643f
            r13 = 8080(0x1f90, float:1.1322E-41)
            java.lang.String r9 = "initialize"
            r10 = 0
            r12 = r14
            java.lang.Object r15 = y9.g.a.a(r5, r6, r7, r8, r9, r10, r11, r12, r13)
            if (r15 != r0) goto L66
        L65:
            return r0
        L66:
            com.apple.android.music.mediaapi.models.anthem.AnthemResponse r15 = (com.apple.android.music.mediaapi.models.anthem.AnthemResponse) r15
            return r15
        L69:
            return r4
        */
        throw new UnsupportedOperationException("Method not decompiled: p455w9.C1.invokeSuspend(java.lang.Object):java.lang.Object");
    }
}
