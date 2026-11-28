package G3;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final class l {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final java.util.HashMap f4610a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final java.util.ArrayList f4611b;

    public l() {
            r1 = this;
            r1.<init>()
            java.util.HashMap r0 = new java.util.HashMap
            r0.<init>()
            r1.f4610a = r0
            java.util.ArrayList r0 = new java.util.ArrayList
            r0.<init>()
            r1.f4611b = r0
            return
    }

    public final void a(java.lang.Object r2, java.lang.String r3) {
            r1 = this;
            java.util.HashMap r0 = r1.f4610a
            r2.getClass()
            r0.put(r3, r2)
            java.util.ArrayList r1 = r1.f4611b
            r1.remove(r3)
            return
    }
}
