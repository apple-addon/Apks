package N2;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final class j {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final java.util.LinkedHashSet f12677a = null;

    static {
            java.util.LinkedHashSet r0 = new java.util.LinkedHashSet
            r0.<init>()
            N2.j.f12677a = r0
            return
    }

    public static M2.b a(android.content.Context r9, java.lang.String r10) {
            java.util.LinkedHashSet r0 = N2.j.f12677a
            java.lang.String r1 = "context"
            kotlin.jvm.internal.l.g(r9, r1)
            java.lang.String r1 = "keysToMigrate"
            kotlin.jvm.internal.l.g(r0, r1)
            M2.b r2 = new M2.b
            N2.i r5 = new N2.i
            r1 = 0
            r5.<init>(r0, r1)
            N2.h r6 = new N2.h
            r0 = 3
            r6.<init>(r0, r1)
            java.util.LinkedHashSet r4 = M2.c.f11975a
            java.lang.String r0 = "context"
            kotlin.jvm.internal.l.g(r9, r0)
            java.lang.String r0 = "keysToMigrate"
            kotlin.jvm.internal.l.g(r4, r0)
            M2.a r3 = new M2.a
            r3.<init>(r9, r10)
            r7 = r9
            r8 = r10
            r2.<init>(r3, r4, r5, r6, r7, r8)
            return r2
    }
}
