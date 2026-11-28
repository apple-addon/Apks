package p474x9;

import com.apple.android.music.playback.BR;
import p150gi.c;
import p150gi.e;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
@e(c = "com.apple.android.music.mediaapi.network.okhttp.MediaApiListenNowImpl", f = "MediaApiListenNowImpl.kt", l = {141, BR.hasNext, BR.hasProfile, BR.hasProfile}, m = "getSeeAllRecommendation")
public final class Z0 extends c {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public Object f83350a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public String f83351b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public Object f83352c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public /* synthetic */ Object f83353d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final /* synthetic */ C6787c1 f83354e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public int f83355f;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public Z0(C6787c1 c6787c1, c cVar) {
        super(cVar);
        this.f83354e = c6787c1;
    }

    @Override // p150gi.a
    public final Object invokeSuspend(Object obj) {
        this.f83353d = obj;
        this.f83355f |= Integer.MIN_VALUE;
        return this.f83354e.d(null, null, null, null, null, this);
    }
}
