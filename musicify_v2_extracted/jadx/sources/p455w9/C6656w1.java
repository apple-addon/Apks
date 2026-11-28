package p455w9;

import com.apple.android.music.mediaapi.models.mli.MliProgress;
import java.util.LinkedHashMap;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import p150gi.e;
import p150gi.i;
import p308oi.l;
import p474x9.P0;

/* JADX INFO: renamed from: w9.w1, reason: case insensitive filesystem */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
@e(c = "com.apple.android.music.mediaapi.network.MediaApiImpl$getTransferProgress$2", f = "MediaApiImpl.kt", l = {1387, 1384}, m = "invokeSuspend")
public final class C6656w1 extends i implements l<Continuation<? super MliProgress>, Object> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public P0 f81776a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public Long f81777b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public String f81778c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public int f81779d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final /* synthetic */ Q f81780e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final /* synthetic */ String f81781f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final /* synthetic */ LinkedHashMap f81782g;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C6656w1(Q q2, String str, LinkedHashMap linkedHashMap, Continuation continuation) {
        super(1, continuation);
        this.f81780e = q2;
        this.f81781f = str;
        this.f81782g = linkedHashMap;
    }

    @Override // p150gi.a
    public final Continuation<Unit> create(Continuation<?> continuation) {
        return new C6656w1(this.f81780e, this.f81781f, this.f81782g, continuation);
    }

    @Override // p308oi.l
    public final Object invoke(Continuation<? super MliProgress> continuation) {
        return ((C6656w1) create(continuation)).invokeSuspend(Unit.f62964a);
    }

    /* JADX WARN: Code restructure failed: missing block: B:17:0x0060, code lost:
    
        if (r13 == r0) goto L18;
     */
    @Override // p150gi.a
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final java.lang.Object invokeSuspend(java.lang.Object r13) {
        /*
            r12 = this;
            fi.a r0 = p129fi.a.COROUTINE_SUSPENDED
            int r1 = r12.f81779d
            r2 = 2
            r3 = 1
            r4 = 0
            if (r1 == 0) goto L25
            if (r1 == r3) goto L19
            if (r1 != r2) goto L11
            p020ai.r.b(r13)
            goto L63
        L11:
            java.lang.IllegalStateException r12 = new java.lang.IllegalStateException
            java.lang.String r13 = "call to 'resume' before 'invoke' with coroutine"
            r12.<init>(r13)
            throw r12
        L19:
            java.lang.String r1 = r12.f81778c
            java.lang.Long r3 = r12.f81777b
            x9.P0 r5 = r12.f81776a
            p020ai.r.b(r13)
            r7 = r1
            r6 = r3
            goto L4c
        L25:
            p020ai.r.b(r13)
            w9.Q r13 = r12.f81780e
            x9.P0 r5 = r13.f80942e
            if (r5 == 0) goto L66
            long r6 = p455w9.Q.v0()
            java.lang.Long r1 = new java.lang.Long
            r1.<init>(r6)
            java.lang.String r6 = r13.E0()
            r12.f81776a = r5
            r12.f81777b = r1
            r12.f81778c = r6
            r12.f81779d = r3
            java.lang.Object r13 = r13.w0(r12)
            if (r13 != r0) goto L4a
            goto L62
        L4a:
            r7 = r6
            r6 = r1
        L4c:
            r8 = r13
            java.lang.String r8 = (java.lang.String) r8
            r12.f81776a = r4
            r12.f81777b = r4
            r12.f81778c = r4
            r12.f81779d = r2
            java.util.LinkedHashMap r10 = r12.f81782g
            java.lang.String r9 = r12.f81781f
            r11 = r12
            java.lang.Object r13 = r5.t(r6, r7, r8, r9, r10, r11)
            if (r13 != r0) goto L63
        L62:
            return r0
        L63:
            com.apple.android.music.mediaapi.models.mli.MliProgress r13 = (com.apple.android.music.mediaapi.models.mli.MliProgress) r13
            return r13
        L66:
            return r4
        */
        throw new UnsupportedOperationException("Method not decompiled: p455w9.C6656w1.invokeSuspend(java.lang.Object):java.lang.Object");
    }
}
