package androidx.room;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
@p150gi.e(c = "androidx.room.TriggerBasedInvalidationTracker", f = "InvalidationTracker.kt", l = {440, 448}, m = "checkInvalidatedTables")
public final class J extends p150gi.c {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public java.lang.Object f33633a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public /* synthetic */ java.lang.Object f33634b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ androidx.room.I f33635c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public int f33636d;

    public J(androidx.room.I r1, p150gi.c r2) {
            r0 = this;
            r0.f33635c = r1
            r0.<init>(r2)
            return
    }

    @Override // p150gi.a
    public final java.lang.Object invokeSuspend(java.lang.Object r2) {
            r1 = this;
            r1.f33634b = r2
            int r2 = r1.f33636d
            r0 = -2147483648(0xffffffff80000000, float:-0.0)
            r2 = r2 | r0
            r1.f33636d = r2
            androidx.room.I r2 = r1.f33635c
            r0 = 0
            java.lang.Object r1 = androidx.room.I.a(r2, r0, r1)
            return r1
    }
}
