package p455w9;

import com.apple.android.music.mediaapi.repository.MediaApiResponse;
import jk.B;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import p150gi.e;
import p150gi.i;
import p308oi.l;
import p474x9.P0;

/* JADX INFO: renamed from: w9.l, reason: case insensitive filesystem */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
@e(c = "com.apple.android.music.mediaapi.network.MediaApiImpl$changeStation$2", f = "MediaApiImpl.kt", l = {575, 572}, m = "invokeSuspend")
public final class C6622l extends i implements l<Continuation<? super MediaApiResponse>, Object> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public B f81498a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public P0 f81499b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public Long f81500c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public String f81501d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public int f81502e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final /* synthetic */ String f81503f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final /* synthetic */ Q f81504g;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C6622l(String str, Continuation continuation, Q q2) {
        super(1, continuation);
        this.f81503f = str;
        this.f81504g = q2;
    }

    @Override // p150gi.a
    public final Continuation<Unit> create(Continuation<?> continuation) {
        return new C6622l(this.f81503f, continuation, this.f81504g);
    }

    @Override // p308oi.l
    public final Object invoke(Continuation<? super MediaApiResponse> continuation) {
        return ((C6622l) create(continuation)).invokeSuspend(Unit.f62964a);
    }

    /* JADX WARN: Code restructure failed: missing block: B:17:0x00c6, code lost:
    
        if (r14 == r0) goto L18;
     */
    @Override // p150gi.a
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final java.lang.Object invokeSuspend(java.lang.Object r14) {
        /*
            Method dump skipped, instruction units count: 205
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: p455w9.C6622l.invokeSuspend(java.lang.Object):java.lang.Object");
    }
}
