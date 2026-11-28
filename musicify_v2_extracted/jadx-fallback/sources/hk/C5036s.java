package hk;

/* JADX INFO: renamed from: hk.s, reason: case insensitive filesystem */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public final class C5036s {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final java.util.concurrent.ConcurrentHashMap f59371a;

    /* JADX INFO: renamed from: hk.s$a */
    /* JADX INFO: compiled from: MusicApp */
    public static final class a<T> {
    }

    public C5036s() {
            r2 = this;
            r2.<init>()
            java.util.concurrent.ConcurrentHashMap r0 = new java.util.concurrent.ConcurrentHashMap
            r1 = 16
            r0.<init>(r1)
            r2.f59371a = r0
            return
    }

    public final <T> T a(p088dk.e r2, hk.C5036s.a<T> r3) {
            r1 = this;
            java.lang.String r0 = "descriptor"
            kotlin.jvm.internal.l.g(r2, r0)
            java.util.concurrent.ConcurrentHashMap r1 = r1.f59371a
            java.lang.Object r1 = r1.get(r2)
            java.util.Map r1 = (java.util.Map) r1
            r2 = 0
            if (r1 == 0) goto L15
            java.lang.Object r1 = r1.get(r3)
            goto L16
        L15:
            r1 = r2
        L16:
            if (r1 != 0) goto L19
            return r2
        L19:
            return r1
    }
}
