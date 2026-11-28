package p116f5;

import com.apple.android.music.playback.BR;
import p150gi.c;
import p150gi.e;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
@e(c = "androidx.room.coroutines.PooledConnectionImpl", f = "ConnectionPoolImpl.kt", l = {BR.seeking, BR.showBottomMargin, BR.showShareButtons, BR.showShareButtons, BR.showShareButtons}, m = "transaction")
public final class l<R> extends c {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public Object f57976a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public Object f57977b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public int f57978c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public /* synthetic */ Object f57979d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final /* synthetic */ i f57980e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public int f57981f;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public l(i iVar, c cVar) {
        super(cVar);
        this.f57980e = iVar;
    }

    @Override // p150gi.a
    public final Object invokeSuspend(Object obj) {
        this.f57979d = obj;
        this.f57981f |= Integer.MIN_VALUE;
        return this.f57980e.g(null, null, this);
    }
}
