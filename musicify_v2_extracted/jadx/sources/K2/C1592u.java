package K2;

import com.apple.android.music.playback.BR;

/* JADX INFO: renamed from: K2.u, reason: case insensitive filesystem */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
@p150gi.e(c = "androidx.datastore.core.DataStoreImpl", f = "DataStoreImpl.kt", l = {BR.isUsedInSwipingLists, BR.label}, m = "readAndInitOrPropagateAndThrowFailure")
public final class C1592u extends p150gi.c {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public C1585m f10105a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public int f10106b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public /* synthetic */ Object f10107c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final /* synthetic */ C1585m<Object> f10108d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public int f10109e;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C1592u(C1585m c1585m, p150gi.c cVar) {
        super(cVar);
        this.f10108d = c1585m;
    }

    @Override // p150gi.a
    public final Object invokeSuspend(Object obj) {
        this.f10107c = obj;
        this.f10109e |= Integer.MIN_VALUE;
        return this.f10108d.h(this);
    }
}
