package androidx.room;

/* JADX INFO: renamed from: androidx.room.q, reason: case insensitive filesystem */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
@p150gi.e(c = "androidx.room.ObservedTableVersions", f = "InvalidationTracker.kt", l = {602}, m = "collect")
public final class C2983q extends p150gi.c {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public /* synthetic */ java.lang.Object f33797a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ Dg.i f33798b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public int f33799c;

    public C2983q(Dg.i r1, p150gi.c r2) {
            r0 = this;
            r0.f33798b = r1
            r0.<init>(r2)
            return
    }

    @Override // p150gi.a
    public final java.lang.Object invokeSuspend(java.lang.Object r2) {
            r1 = this;
            r1.f33797a = r2
            int r2 = r1.f33799c
            r0 = -2147483648(0xffffffff80000000, float:-0.0)
            r2 = r2 | r0
            r1.f33799c = r2
            Dg.i r2 = r1.f33798b
            r0 = 0
            fi.a r1 = r2.f(r0, r1)
            return r1
    }
}
