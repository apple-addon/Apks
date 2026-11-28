package p345qg;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public final class a implements java.util.concurrent.ThreadFactory {

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public static final java.util.concurrent.ThreadFactory f74327e = null;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final java.util.concurrent.atomic.AtomicLong f74328a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final java.lang.String f74329b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final int f74330c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final android.os.StrictMode.ThreadPolicy f74331d;

    static {
            java.util.concurrent.ThreadFactory r0 = java.util.concurrent.Executors.defaultThreadFactory()
            p345qg.a.f74327e = r0
            return
    }

    public a(java.lang.String r2, int r3, android.os.StrictMode.ThreadPolicy r4) {
            r1 = this;
            r1.<init>()
            java.util.concurrent.atomic.AtomicLong r0 = new java.util.concurrent.atomic.AtomicLong
            r0.<init>()
            r1.f74328a = r0
            r1.f74329b = r2
            r1.f74330c = r3
            r1.f74331d = r4
            return
    }

    @Override // java.util.concurrent.ThreadFactory
    public final java.lang.Thread newThread(java.lang.Runnable r4) {
            r3 = this;
            I3.n0 r0 = new I3.n0
            r1 = 1
            r0.<init>(r3, r1, r4)
            java.util.concurrent.ThreadFactory r4 = p345qg.a.f74327e
            java.lang.Thread r4 = r4.newThread(r0)
            java.util.Locale r0 = java.util.Locale.ROOT
            java.util.concurrent.atomic.AtomicLong r0 = r3.f74328a
            long r0 = r0.getAndIncrement()
            java.lang.StringBuilder r2 = new java.lang.StringBuilder
            r2.<init>()
            java.lang.String r3 = r3.f74329b
            r2.append(r3)
            java.lang.String r3 = " Thread #"
            r2.append(r3)
            r2.append(r0)
            java.lang.String r3 = r2.toString()
            r4.setName(r3)
            return r4
    }
}
