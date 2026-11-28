package T4;

import com.apple.android.music.playback.BR;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
@p150gi.e(c = "androidx.paging.PageFetcherSnapshot", f = "PageFetcherSnapshot.kt", l = {646, BR.maskResource, BR.menuItem, 667, 688, 326, 709, 730, 354}, m = "doInitialLoad")
public final class Q extends p150gi.c {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public androidx.paging.H f20888a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public Object f20889b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public Object f20890c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public Zj.c f20891d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public /* synthetic */ Object f20892e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final /* synthetic */ androidx.paging.H<Object, Object> f20893f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public int f20894g;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public Q(androidx.paging.H h3, p150gi.c cVar) {
        super(cVar);
        this.f20893f = h3;
    }

    @Override // p150gi.a
    public final Object invokeSuspend(Object obj) {
        this.f20892e = obj;
        this.f20894g |= Integer.MIN_VALUE;
        return this.f20893f.f(this);
    }
}
