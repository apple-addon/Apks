package T4;

import androidx.paging.C2938k;
import com.apple.android.music.playback.BR;

/* JADX INFO: renamed from: T4.s, reason: case insensitive filesystem */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
@p150gi.e(c = "androidx.paging.FlattenedPageController", f = "CachedPageEventFlow.kt", l = {BR.memoryUsageString}, m = "getStateAsEvents")
public final class C2368s extends p150gi.c {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public C2938k f21067a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public Zj.c f21068b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public /* synthetic */ Object f21069c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final /* synthetic */ C2938k<Object> f21070d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public int f21071e;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C2368s(C2938k c2938k, p150gi.c cVar) {
        super(cVar);
        this.f21070d = c2938k;
    }

    @Override // p150gi.a
    public final Object invokeSuspend(Object obj) {
        this.f21069c = obj;
        this.f21071e |= Integer.MIN_VALUE;
        return this.f21070d.a(this);
    }
}
