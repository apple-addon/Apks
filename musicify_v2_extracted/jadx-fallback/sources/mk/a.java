package mk;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public abstract class a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final java.lang.String f65624a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final boolean f65625b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public mk.c f65626c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public long f65627d;

    public a(java.lang.String r2, boolean r3) {
            r1 = this;
            java.lang.String r0 = "name"
            kotlin.jvm.internal.l.g(r2, r0)
            r1.<init>()
            r1.f65624a = r2
            r1.f65625b = r3
            r2 = -1
            r1.f65627d = r2
            return
    }

    public abstract long a();

    public final java.lang.String toString() {
            r0 = this;
            java.lang.String r0 = r0.f65624a
            return r0
    }
}
