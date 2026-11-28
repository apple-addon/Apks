package Oh;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public final class g extends p522zh.l {

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public static final Oh.i f15125d = null;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final Oh.i f15126c;

    static {
            java.lang.String r0 = "rx3.newthread-priority"
            r1 = 5
            java.lang.Integer r0 = java.lang.Integer.getInteger(r0, r1)
            int r0 = r0.intValue()
            r1 = 10
            int r0 = java.lang.Math.min(r1, r0)
            r1 = 1
            int r0 = java.lang.Math.max(r1, r0)
            Oh.i r1 = new Oh.i
            r2 = 0
            java.lang.String r3 = "RxNewThreadScheduler"
            r1.<init>(r3, r0, r2)
            Oh.g.f15125d = r1
            return
    }

    public g() {
            r1 = this;
            r1.<init>()
            Oh.i r0 = Oh.g.f15125d
            r1.f15126c = r0
            return
    }

    @Override // p522zh.l
    public final zh.l.b b() {
            r1 = this;
            Oh.h r0 = new Oh.h
            Oh.i r1 = r1.f15126c
            r0.<init>(r1)
            return r0
    }
}
