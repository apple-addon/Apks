package p474x9;

import com.apple.android.music.playback.BR;
import p150gi.c;
import p150gi.e;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
@e(c = "com.apple.android.music.mediaapi.network.okhttp.MediaApiListenNowImpl", f = "MediaApiListenNowImpl.kt", l = {141, BR.hasNext, BR.hasProfile, BR.hasProfile}, m = "getRecommendationSuggestions")
public final class T0 extends c {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public Object f83269a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public String f83270b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public Object f83271c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public /* synthetic */ Object f83272d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final /* synthetic */ C6787c1 f83273e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public int f83274f;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public T0(C6787c1 c6787c1, c cVar) {
        super(cVar);
        this.f83273e = c6787c1;
    }

    @Override // p150gi.a
    public final Object invokeSuspend(Object obj) {
        this.f83272d = obj;
        this.f83274f |= Integer.MIN_VALUE;
        return this.f83273e.c(null, null, null, null, null, this);
    }
}
