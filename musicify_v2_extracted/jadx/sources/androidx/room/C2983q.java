package androidx.room;

/* JADX INFO: renamed from: androidx.room.q, reason: case insensitive filesystem */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
@p150gi.e(c = "androidx.room.ObservedTableVersions", f = "InvalidationTracker.kt", l = {602}, m = "collect")
public final class C2983q extends p150gi.c {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public /* synthetic */ Object f33797a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ Dg.i f33798b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public int f33799c;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C2983q(Dg.i iVar, p150gi.c cVar) {
        super(cVar);
        this.f33798b = iVar;
    }

    @Override // p150gi.a
    public final Object invokeSuspend(Object obj) {
        this.f33797a = obj;
        this.f33799c |= Integer.MIN_VALUE;
        return this.f33798b.f(null, this);
    }
}
