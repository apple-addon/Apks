package H0;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final class j {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public int f5946a;

    public j() {
            r1 = this;
            r0 = 0
            r1.<init>(r0)
            return
    }

    public j(int r1) {
            r0 = this;
            r0.<init>()
            r1 = 0
            r0.f5946a = r1
            return
    }

    public final java.lang.String toString() {
            r2 = this;
            java.lang.StringBuilder r0 = new java.lang.StringBuilder
            java.lang.String r1 = "IntRef(element = "
            r0.<init>(r1)
            int r1 = r2.f5946a
            r0.append(r1)
            java.lang.String r1 = ")@"
            r0.append(r1)
            int r2 = r2.hashCode()
            r1 = 16
            Gj.C1149a.h(r1)
            java.lang.String r2 = java.lang.Integer.toString(r2, r1)
            java.lang.String r1 = "toString(...)"
            kotlin.jvm.internal.l.f(r2, r1)
            r0.append(r2)
            java.lang.String r2 = r0.toString()
            return r2
    }
}
