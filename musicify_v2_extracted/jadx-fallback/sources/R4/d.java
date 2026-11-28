package R4;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final class d {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final java.lang.String f16862a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final int f16863b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final android.os.Bundle f16864c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final android.os.Bundle f16865d;

    public d(O4.C1808s r2, int r3) {
            r1 = this;
            r1.<init>()
            java.lang.String r0 = r2.f14725f
            r1.f16862a = r0
            r1.f16863b = r3
            R4.c r2 = r2.f14727h
            android.os.Bundle r3 = r2.a()
            r1.f16864c = r3
            r3 = 0
            kotlin.Pair[] r0 = new kotlin.Pair[r3]
            java.lang.Object[] r3 = java.util.Arrays.copyOf(r0, r3)
            kotlin.Pair[] r3 = (kotlin.Pair[]) r3
            android.os.Bundle r3 = p352r2.c.a(r3)
            r1.f16865d = r3
            k5.d r1 = r2.f16856h
            r1.b(r3)
            return
    }

    public d(android.os.Bundle r3) {
            r2 = this;
            java.lang.String r0 = "state"
            kotlin.jvm.internal.l.g(r3, r0)
            r2.<init>()
            java.lang.String r0 = "nav-entry-state:id"
            java.lang.String r1 = r3.getString(r0)
            if (r1 == 0) goto L2b
            r2.f16862a = r1
            java.lang.String r0 = "nav-entry-state:destination-id"
            int r0 = p218k5.b.a(r0, r3)
            r2.f16863b = r0
            java.lang.String r0 = "nav-entry-state:args"
            android.os.Bundle r0 = p218k5.b.b(r0, r3)
            r2.f16864c = r0
            java.lang.String r0 = "nav-entry-state:saved-state"
            android.os.Bundle r3 = p218k5.b.b(r0, r3)
            r2.f16865d = r3
            return
        L2b:
            B3.h.n(r0)
            r2 = 0
            throw r2
    }
}
