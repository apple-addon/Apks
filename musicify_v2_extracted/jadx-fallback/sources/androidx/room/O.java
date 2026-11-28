package androidx.room;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
@p150gi.e(c = "androidx.room.TriggerBasedInvalidationTracker", f = "InvalidationTracker.kt", l = {323, 328}, m = "startTrackingTable")
public final class O extends p150gi.c {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public androidx.room.I f33673a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public androidx.room.InterfaceC2984s f33674b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public java.lang.String f33675c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public java.lang.String[] f33676d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public int f33677e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public int f33678f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public int f33679g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public /* synthetic */ java.lang.Object f33680h;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public final /* synthetic */ androidx.room.I f33681j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public int f33682k;

    public O(androidx.room.I r1, p150gi.c r2) {
            r0 = this;
            r0.f33681j = r1
            r0.<init>(r2)
            return
    }

    @Override // p150gi.a
    public final java.lang.Object invokeSuspend(java.lang.Object r3) {
            r2 = this;
            r2.f33680h = r3
            int r3 = r2.f33682k
            r0 = -2147483648(0xffffffff80000000, float:-0.0)
            r3 = r3 | r0
            r2.f33682k = r3
            r3 = 0
            androidx.room.I r0 = r2.f33681j
            r1 = 0
            java.lang.Object r2 = androidx.room.I.c(r0, r1, r3, r2)
            return r2
    }
}
