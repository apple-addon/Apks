package p455w9;

import com.apple.android.music.mediaapi.repository.MediaApiResponse;
import java.util.Map;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import p150gi.e;
import p150gi.i;
import p308oi.l;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
@e(c = "com.apple.android.music.mediaapi.network.MediaApiImpl$getPlaylistCollaboratorsView$2", f = "MediaApiImpl.kt", l = {554, 555, 551}, m = "invokeSuspend")
public final class B0 extends i implements l<Continuation<? super MediaApiResponse>, Object> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public Map f80602a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public p495y9.i f80603b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public Long f80604c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public String f80605d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public String f80606e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public int f80607f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final /* synthetic */ boolean f80608g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final /* synthetic */ Q f80609h;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public final /* synthetic */ String f80610j;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public B0(boolean z10, Q q2, String str, Continuation<? super B0> continuation) {
        super(1, continuation);
        this.f80608g = z10;
        this.f80609h = q2;
        this.f80610j = str;
    }

    @Override // p150gi.a
    public final Continuation<Unit> create(Continuation<?> continuation) {
        return new B0(this.f80608g, this.f80609h, this.f80610j, continuation);
    }

    @Override // p308oi.l
    public final Object invoke(Continuation<? super MediaApiResponse> continuation) {
        return ((B0) create(continuation)).invokeSuspend(Unit.f62964a);
    }

    /* JADX WARN: Code restructure failed: missing block: B:27:0x00cc, code lost:
    
        if (r0 == r8) goto L28;
     */
    @Override // p150gi.a
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final java.lang.Object invokeSuspend(java.lang.Object r14) {
        /*
            Method dump skipped, instruction units count: 211
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: p455w9.B0.invokeSuspend(java.lang.Object):java.lang.Object");
    }
}
