package p195j3;

import android.content.Context;
import p150gi.c;
import p150gi.e;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
@e(c = "androidx.glance.session.SessionManagerImpl$scope$1", f = "SessionManager.kt", l = {122, 128}, m = "startSession", v = 1)
public final class p extends c {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public Context f60100a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public /* synthetic */ Object f60101b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ q f60102c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public int f60103d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public p(q qVar, c cVar) {
        super(cVar);
        this.f60102c = qVar;
    }

    @Override // p150gi.a
    public final Object invokeSuspend(Object obj) {
        this.f60101b = obj;
        this.f60103d |= Integer.MIN_VALUE;
        return this.f60102c.e(null, null, this);
    }
}
