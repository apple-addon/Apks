package p060ce;

/* JADX INFO: renamed from: ce.l, reason: case insensitive filesystem */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public abstract class AbstractC3212l {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final android.content.Context f37274a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final java.lang.String f37275b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final p060ce.L f37276c;

    public AbstractC3212l(android.content.Context r2, java.lang.String r3) {
            r1 = this;
            r1.<init>()
            ce.L r0 = new ce.L
            r0.<init>(r1)
            r1.f37276c = r0
            android.content.Context r2 = r2.getApplicationContext()
            r1.f37274a = r2
            p283ne.C5538m.e(r3)
            r1.f37275b = r3
            return
    }

    public abstract p060ce.C3205e a(java.lang.String r1);

    public abstract boolean b();
}
