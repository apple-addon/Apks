package p474x9;

import com.apple.android.music.playback.BR;
import p150gi.c;
import p150gi.e;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
@e(c = "com.apple.android.music.mediaapi.network.okhttp.MediaApiListenNowImpl", f = "MediaApiListenNowImpl.kt", l = {141, BR.hasNext, BR.hasProfile, BR.hasProfile}, m = "getRecommendations")
public final class V0 extends c {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public Object f83296a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public String f83297b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public Object f83298c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public /* synthetic */ Object f83299d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final /* synthetic */ C6787c1 f83300e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public int f83301f;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public V0(C6787c1 c6787c1, c cVar) {
        super(cVar);
        this.f83300e = c6787c1;
    }

    @Override // p150gi.a
    public final Object invokeSuspend(Object obj) {
        this.f83299d = obj;
        this.f83301f |= Integer.MIN_VALUE;
        return this.f83300e.f(null, null, null, null, this);
    }
}
