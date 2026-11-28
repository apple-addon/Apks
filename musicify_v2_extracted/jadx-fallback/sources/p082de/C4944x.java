package p082de;

/* JADX INFO: renamed from: de.x, reason: case insensitive filesystem */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public final class C4944x {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public p038be.Q f56865a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final java.util.concurrent.atomic.AtomicLong f56866b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ p082de.C4929h f56867c;

    public C4944x(p082de.C4929h r5) {
            r4 = this;
            r4.<init>()
            java.util.Objects.requireNonNull(r5)
            r4.f56867c = r5
            java.util.concurrent.atomic.AtomicLong r5 = new java.util.concurrent.atomic.AtomicLong
            java.util.Random r0 = p146ge.C4992a.f58769b
            long r0 = r0.nextLong()
            r2 = 65535(0xffff, double:3.23786E-319)
            long r0 = r0 & r2
            r2 = 10000(0x2710, double:4.9407E-320)
            long r0 = r0 * r2
            r5.<init>(r0)
            r4.f56866b = r5
            return
    }
}
