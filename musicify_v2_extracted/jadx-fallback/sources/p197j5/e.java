package p197j5;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final class e implements java.lang.Comparable<p197j5.e> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final int f60191a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final int f60192b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final java.lang.String f60193c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final java.lang.String f60194d;

    public e(int r2, int r3, java.lang.String r4, java.lang.String r5) {
            r1 = this;
            java.lang.String r0 = "from"
            kotlin.jvm.internal.l.g(r4, r0)
            java.lang.String r0 = "to"
            kotlin.jvm.internal.l.g(r5, r0)
            r1.<init>()
            r1.f60191a = r2
            r1.f60192b = r3
            r1.f60193c = r4
            r1.f60194d = r5
            return
    }

    @Override // java.lang.Comparable
    public final int compareTo(p197j5.e r3) {
            r2 = this;
            j5.e r3 = (p197j5.e) r3
            java.lang.String r0 = "other"
            kotlin.jvm.internal.l.g(r3, r0)
            int r0 = r2.f60191a
            int r1 = r3.f60191a
            int r0 = r0 - r1
            if (r0 != 0) goto L14
            int r2 = r2.f60192b
            int r3 = r3.f60192b
            int r2 = r2 - r3
            return r2
        L14:
            return r0
    }
}
