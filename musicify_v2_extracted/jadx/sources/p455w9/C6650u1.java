package p455w9;

import com.apple.android.music.mediaapi.repository.MediaApiResponse;
import com.apple.android.music.playback.BR;
import java.util.Map;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import p150gi.e;
import p150gi.i;
import p308oi.l;

/* JADX INFO: renamed from: w9.u1, reason: case insensitive filesystem */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
@e(c = "com.apple.android.music.mediaapi.network.MediaApiImpl$getSyllableLyrics$apiCall$1", f = "MediaApiImpl.kt", l = {BR.subtitle, BR.subtitle2, BR.subImageUrl}, m = "invokeSuspend")
public final class C6650u1 extends i implements l<Continuation<? super MediaApiResponse>, Object> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public Map f81728a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public p495y9.i f81729b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public Long f81730c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public String f81731d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public String f81732e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public int f81733f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final /* synthetic */ String[] f81734g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final /* synthetic */ String[] f81735h;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public final /* synthetic */ Q f81736j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public final /* synthetic */ String f81737k;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C6650u1(String[] strArr, String[] strArr2, Q q2, String str, Continuation<? super C6650u1> continuation) {
        super(1, continuation);
        this.f81734g = strArr;
        this.f81735h = strArr2;
        this.f81736j = q2;
        this.f81737k = str;
    }

    @Override // p150gi.a
    public final Continuation<Unit> create(Continuation<?> continuation) {
        return new C6650u1(this.f81734g, this.f81735h, this.f81736j, this.f81737k, continuation);
    }

    @Override // p308oi.l
    public final Object invoke(Continuation<? super MediaApiResponse> continuation) {
        return ((C6650u1) create(continuation)).invokeSuspend(Unit.f62964a);
    }

    /* JADX WARN: Code restructure failed: missing block: B:33:0x00e3, code lost:
    
        if (r0 == r8) goto L34;
     */
    @Override // p150gi.a
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final java.lang.Object invokeSuspend(java.lang.Object r18) {
        /*
            Method dump skipped, instruction units count: 234
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: p455w9.C6650u1.invokeSuspend(java.lang.Object):java.lang.Object");
    }
}
