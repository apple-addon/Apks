package p116f5;

import androidx.room.G;
import p150gi.c;
import p150gi.e;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
@e(c = "androidx.room.coroutines.PooledConnectionImpl", f = "ConnectionPoolImpl.kt", l = {543}, m = "beginTransaction")
public final class j extends c {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public i f57964a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public G.a f57965b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public e f57966c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public /* synthetic */ Object f57967d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final /* synthetic */ i f57968e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public int f57969f;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public j(i iVar, c cVar) {
        super(cVar);
        this.f57968e = iVar;
    }

    @Override // p150gi.a
    public final Object invokeSuspend(Object obj) {
        this.f57967d = obj;
        this.f57969f |= Integer.MIN_VALUE;
        return this.f57968e.e(null, this);
    }
}
