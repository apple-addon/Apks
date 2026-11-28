package T4;

import com.apple.android.music.playback.BR;
import kotlin.coroutines.Continuation;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
@p150gi.e(c = "androidx.paging.PageFetcherSnapshot", f = "PageFetcherSnapshot.kt", l = {647, 658, BR.stationProviderName, BR.subtitle, 679, 720, 472, 741, 495, 521, 752}, m = "doLoad")
public final class S extends p150gi.c {

    /* JADX INFO: renamed from: H, reason: collision with root package name */
    public int f20895H;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public androidx.paging.H f20896a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public D f20897b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public C2374y f20898c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public Object f20899d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public Object f20900e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public Object f20901f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public Object f20902g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public Object f20903h;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public Object f20904j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public Object f20905k;
    public Zj.c l;

    /* JADX INFO: renamed from: x, reason: collision with root package name */
    public /* synthetic */ Object f20906x;

    /* JADX INFO: renamed from: y, reason: collision with root package name */
    public final /* synthetic */ androidx.paging.H<Object, Object> f20907y;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public S(androidx.paging.H<Object, Object> h3, Continuation<? super S> continuation) {
        super(continuation);
        this.f20907y = h3;
    }

    @Override // p150gi.a
    public final Object invokeSuspend(Object obj) {
        this.f20906x = obj;
        this.f20895H |= Integer.MIN_VALUE;
        return androidx.paging.H.b(this.f20907y, null, null, this);
    }
}
