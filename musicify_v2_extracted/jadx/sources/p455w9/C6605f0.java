package p455w9;

import com.apple.android.music.mediaapi.repository.MediaApiResponse;
import com.apple.android.music.playback.BR;
import java.util.Map;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import p150gi.e;
import p150gi.i;
import p308oi.l;
import p495y9.h;

/* JADX INFO: renamed from: w9.f0, reason: case insensitive filesystem */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
@e(c = "com.apple.android.music.mediaapi.network.MediaApiImpl$getEntity$5", f = "MediaApiImpl.kt", l = {BR.shareCount, BR.sharedPlaylist, BR.seekBarHorizontalPadding}, m = "invokeSuspend")
public final class C6605f0 extends i implements l<Continuation<? super MediaApiResponse>, Object> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public h f81356a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public Long f81357b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public String f81358c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public String f81359d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public int f81360e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final /* synthetic */ Q f81361f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final /* synthetic */ String f81362g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final /* synthetic */ String f81363h;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public final /* synthetic */ String f81364j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public final /* synthetic */ Map<String, String> f81365k;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C6605f0(Q q2, String str, String str2, String str3, Map<String, String> map, Continuation<? super C6605f0> continuation) {
        super(1, continuation);
        this.f81361f = q2;
        this.f81362g = str;
        this.f81363h = str2;
        this.f81364j = str3;
        this.f81365k = map;
    }

    @Override // p150gi.a
    public final Continuation<Unit> create(Continuation<?> continuation) {
        return new C6605f0(this.f81361f, this.f81362g, this.f81363h, this.f81364j, this.f81365k, continuation);
    }

    @Override // p308oi.l
    public final Object invoke(Continuation<? super MediaApiResponse> continuation) {
        return ((C6605f0) create(continuation)).invokeSuspend(Unit.f62964a);
    }

    /* JADX WARN: Code restructure failed: missing block: B:22:0x009c, code lost:
    
        if (r0 == r10) goto L23;
     */
    @Override // p150gi.a
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final java.lang.Object invokeSuspend(java.lang.Object r13) {
        /*
            r12 = this;
            fi.a r10 = p129fi.a.COROUTINE_SUSPENDED
            int r0 = r12.f81360e
            r1 = 3
            r2 = 2
            r3 = 1
            r4 = 0
            w9.Q r5 = r12.f81361f
            if (r0 == 0) goto L3c
            if (r0 == r3) goto L30
            if (r0 == r2) goto L20
            if (r0 != r1) goto L18
            p020ai.r.b(r13)
            r0 = r13
            goto L9f
        L18:
            java.lang.IllegalStateException r0 = new java.lang.IllegalStateException
            java.lang.String r1 = "call to 'resume' before 'invoke' with coroutine"
            r0.<init>(r1)
            throw r0
        L20:
            java.lang.String r0 = r12.f81359d
            java.lang.String r2 = r12.f81358c
            java.lang.Long r3 = r12.f81357b
            y9.h r6 = r12.f81356a
            p020ai.r.b(r13)
            r8 = r3
            r3 = r0
            r0 = r2
            r2 = r13
            goto L75
        L30:
            java.lang.String r0 = r12.f81358c
            java.lang.Long r3 = r12.f81357b
            y9.h r6 = r12.f81356a
            p020ai.r.b(r13)
            r8 = r3
            r3 = r13
            goto L62
        L3c:
            p020ai.r.b(r13)
            x9.D r0 = r5.f80948k
            if (r0 == 0) goto La2
            long r6 = p455w9.Q.v0()
            java.lang.Long r8 = new java.lang.Long
            r8.<init>(r6)
            java.lang.String r6 = r5.E0()
            r12.f81356a = r0
            r12.f81357b = r8
            r12.f81358c = r6
            r12.f81360e = r3
            java.lang.Object r3 = r5.w0(r12)
            if (r3 != r10) goto L5f
            goto L9e
        L5f:
            r11 = r6
            r6 = r0
            r0 = r11
        L62:
            java.lang.String r3 = (java.lang.String) r3
            r12.f81356a = r6
            r12.f81357b = r8
            r12.f81358c = r0
            r12.f81359d = r3
            r12.f81360e = r2
            java.lang.Object r2 = r5.f0(r12)
            if (r2 != r10) goto L75
            goto L9e
        L75:
            java.lang.String r2 = (java.lang.String) r2
            gk.r r7 = p455w9.Q.f80937x
            r5.getClass()
            java.util.Map<java.lang.String, java.lang.String> r5 = r12.f81365k
            java.util.LinkedHashMap r5 = p455w9.Q.q0(r5)
            r12.f81356a = r4
            r12.f81357b = r4
            r12.f81358c = r4
            r12.f81359d = r4
            r12.f81360e = r1
            r4 = r2
            r2 = r0
            r0 = r6
            java.lang.String r6 = r12.f81363h
            java.lang.String r7 = r12.f81364j
            r1 = r8
            r8 = r5
            java.lang.String r5 = r12.f81362g
            r9 = r12
            java.lang.Object r0 = r0.d(r1, r2, r3, r4, r5, r6, r7, r8, r9)
            if (r0 != r10) goto L9f
        L9e:
            return r10
        L9f:
            com.apple.android.music.mediaapi.repository.MediaApiResponse r0 = (com.apple.android.music.mediaapi.repository.MediaApiResponse) r0
            return r0
        La2:
            return r4
        */
        throw new UnsupportedOperationException("Method not decompiled: p455w9.C6605f0.invokeSuspend(java.lang.Object):java.lang.Object");
    }
}
