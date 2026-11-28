package Pj;

import java.util.concurrent.atomic.AtomicLongFieldUpdater;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
@p150gi.e(c = "kotlinx.coroutines.channels.BufferedChannel", f = "BufferedChannel.kt", l = {3117}, m = "receiveCatchingOnNoWaiterSuspend-GKJJFZk")
public final class e extends p150gi.c {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public /* synthetic */ Object f15519a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ c<Object> f15520b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public int f15521c;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public e(c cVar, p150gi.c cVar2) {
        super(cVar2);
        this.f15520b = cVar;
    }

    @Override // p150gi.a
    public final Object invokeSuspend(Object obj) throws Throwable {
        this.f15519a = obj;
        this.f15521c |= Integer.MIN_VALUE;
        AtomicLongFieldUpdater atomicLongFieldUpdater = c.f15499b;
        Object objE = this.f15520b.E(null, 0, 0L, this);
        return objE == p129fi.a.COROUTINE_SUSPENDED ? objE : new l(objE);
    }
}
