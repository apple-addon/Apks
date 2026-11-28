package p495y9;

import com.apple.android.music.playback.BR;
import com.apple.android.music.storeapi.modelprivate.Request;
import p150gi.c;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
@p150gi.e(c = "com.apple.android.music.mediaapi.network.retrofit.LoggingInterceptor", f = "MediaApiOkHttp.kt", l = {BR.imageUrl}, m = "externalAnisetteSignature")
public final class e extends c {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public Request f85108a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public /* synthetic */ Object f85109b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ d f85110c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public int f85111d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public e(d dVar, c cVar) {
        super(cVar);
        this.f85110c = dVar;
    }

    @Override // p150gi.a
    public final Object invokeSuspend(Object obj) {
        this.f85109b = obj;
        this.f85111d |= Integer.MIN_VALUE;
        return this.f85110c.b(this);
    }
}
