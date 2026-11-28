package T4;

import androidx.paging.C2938k;
import com.apple.android.music.playback.BR;

/* JADX INFO: renamed from: T4.t, reason: case insensitive filesystem */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
@p150gi.e(c = "androidx.paging.FlattenedPageController", f = "CachedPageEventFlow.kt", l = {BR.memoryUsageString}, m = "record")
public final class C2369t extends p150gi.c {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public C2938k f21078a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public p042bi.A f21079b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public Zj.c f21080c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public /* synthetic */ Object f21081d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final /* synthetic */ C2938k<Object> f21082e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public int f21083f;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C2369t(C2938k c2938k, p150gi.c cVar) {
        super(cVar);
        this.f21082e = c2938k;
    }

    @Override // p150gi.a
    public final Object invokeSuspend(Object obj) {
        this.f21081d = obj;
        this.f21083f |= Integer.MIN_VALUE;
        return this.f21082e.b(null, this);
    }
}
