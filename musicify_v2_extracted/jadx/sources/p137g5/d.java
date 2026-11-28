package p137g5;

import p150gi.c;
import p150gi.e;
import p316p5.b;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
@e(c = "androidx.room.driver.SupportSQLitePooledConnection", f = "SupportSQLiteConnectionPool.android.kt", l = {83}, m = "transaction")
public final class d<R> extends c {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public c f58614a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public b f58615b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public /* synthetic */ Object f58616c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final /* synthetic */ c f58617d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public int f58618e;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public d(c cVar, c cVar2) {
        super(cVar2);
        this.f58617d = cVar;
    }

    @Override // p150gi.a
    public final Object invokeSuspend(Object obj) {
        this.f58616c = obj;
        this.f58618e |= Integer.MIN_VALUE;
        return this.f58617d.e(null, null, this);
    }
}
