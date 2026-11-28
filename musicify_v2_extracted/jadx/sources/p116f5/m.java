package p116f5;

import p150gi.c;
import p150gi.e;
import p308oi.l;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
@e(c = "androidx.room.coroutines.PooledConnectionImpl", f = "ConnectionPoolImpl.kt", l = {554}, m = "usePrepared")
public final class m<R> extends c {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public i f57982a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public String f57983b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public l f57984c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public e f57985d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public /* synthetic */ Object f57986e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final /* synthetic */ i f57987f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public int f57988g;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public m(i iVar, c cVar) {
        super(cVar);
        this.f57987f = iVar;
    }

    @Override // p150gi.a
    public final Object invokeSuspend(Object obj) {
        this.f57986e = obj;
        this.f57988g |= Integer.MIN_VALUE;
        return this.f57987f.c(null, null, this);
    }
}
