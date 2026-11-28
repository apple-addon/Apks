package p116f5;

import p150gi.c;
import p150gi.e;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
@e(c = "androidx.room.coroutines.PooledConnectionImpl", f = "ConnectionPoolImpl.kt", l = {543}, m = "endTransaction")
public final class k extends c {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public i f57970a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public e f57971b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public boolean f57972c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public /* synthetic */ Object f57973d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final /* synthetic */ i f57974e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public int f57975f;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public k(i iVar, c cVar) {
        super(cVar);
        this.f57974e = iVar;
    }

    @Override // p150gi.a
    public final Object invokeSuspend(Object obj) {
        this.f57973d = obj;
        this.f57975f |= Integer.MIN_VALUE;
        return this.f57974e.f(false, this);
    }
}
