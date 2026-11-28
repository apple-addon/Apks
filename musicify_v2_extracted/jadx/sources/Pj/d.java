package Pj;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
@p150gi.e(c = "kotlinx.coroutines.channels.BufferedChannel", f = "BufferedChannel.kt", l = {759}, m = "receiveCatching-JP2dKIU$suspendImpl")
public final class d<E> extends p150gi.c {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public /* synthetic */ Object f15516a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ c<E> f15517b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public int f15518c;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public d(c cVar, p150gi.c cVar2) {
        super(cVar2);
        this.f15517b = cVar;
    }

    @Override // p150gi.a
    public final Object invokeSuspend(Object obj) throws Throwable {
        this.f15516a = obj;
        this.f15518c |= Integer.MIN_VALUE;
        Object objC = c.C(this.f15517b, this);
        return objC == p129fi.a.COROUTINE_SUSPENDED ? objC : new l(objC);
    }
}
