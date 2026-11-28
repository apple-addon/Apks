package T4;

import com.apple.android.music.playback.BR;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
@p150gi.e(c = "androidx.paging.PageFetcher", f = "PageFetcher.kt", l = {BR.isCollaborative}, m = "generateNewPagingSource")
public final class I extends p150gi.c {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public androidx.paging.F f20858a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public androidx.paging.b0 f20859b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public /* synthetic */ Object f20860c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final /* synthetic */ androidx.paging.F<Object, Object> f20861d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public int f20862e;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public I(androidx.paging.F f10, p150gi.c cVar) {
        super(cVar);
        this.f20861d = f10;
    }

    @Override // p150gi.a
    public final Object invokeSuspend(Object obj) {
        this.f20860c = obj;
        this.f20862e |= Integer.MIN_VALUE;
        return androidx.paging.F.a(this.f20861d, null, this);
    }
}
