package androidx.room;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
@p150gi.e(c = "androidx.room.TriggerBasedInvalidationTracker", f = "InvalidationTracker.kt", l = {323, 328}, m = "startTrackingTable")
public final class O extends p150gi.c {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public I f33673a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public InterfaceC2984s f33674b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public String f33675c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public String[] f33676d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public int f33677e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public int f33678f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public int f33679g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public /* synthetic */ Object f33680h;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public final /* synthetic */ I f33681j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public int f33682k;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public O(I i10, p150gi.c cVar) {
        super(cVar);
        this.f33681j = i10;
    }

    @Override // p150gi.a
    public final Object invokeSuspend(Object obj) {
        this.f33680h = obj;
        this.f33682k |= Integer.MIN_VALUE;
        return I.c(this.f33681j, null, 0, this);
    }
}
