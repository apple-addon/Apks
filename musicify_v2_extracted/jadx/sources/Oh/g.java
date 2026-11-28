package Oh;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public final class g extends p522zh.l {

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public static final i f15125d = new i("RxNewThreadScheduler", Math.max(1, Math.min(10, Integer.getInteger("rx3.newthread-priority", 5).intValue())), false);

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final i f15126c = f15125d;

    @Override // p522zh.l
    public final zh.l.b b() {
        return new h(this.f15126c);
    }
}
