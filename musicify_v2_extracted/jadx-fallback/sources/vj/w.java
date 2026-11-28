package vj;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public final class w {
    public static final java.lang.String a(p426uj.Y r4) {
            java.lang.StringBuilder r0 = new java.lang.StringBuilder
            r0.<init>()
            java.lang.StringBuilder r1 = new java.lang.StringBuilder
            java.lang.String r2 = "type: "
            r1.<init>(r2)
            r1.append(r4)
            java.lang.String r1 = r1.toString()
            b(r1, r0)
            java.lang.StringBuilder r1 = new java.lang.StringBuilder
            java.lang.String r2 = "hashCode: "
            r1.<init>(r2)
            int r2 = r4.hashCode()
            r1.append(r2)
            java.lang.String r1 = r1.toString()
            b(r1, r0)
            java.lang.StringBuilder r1 = new java.lang.StringBuilder
            java.lang.String r2 = "javaClass: "
            r1.<init>(r2)
            java.lang.Class r3 = r4.getClass()
            java.lang.String r3 = r3.getCanonicalName()
            r1.append(r3)
            java.lang.String r1 = r1.toString()
            b(r1, r0)
            Ei.h r4 = r4.d()
        L48:
            if (r4 == 0) goto L7d
            java.lang.StringBuilder r1 = new java.lang.StringBuilder
            java.lang.String r3 = "fqName: "
            r1.<init>(r3)
            fj.q r3 = p130fj.n.f58189a
            java.lang.String r3 = r3.w(r4)
            r1.append(r3)
            java.lang.String r1 = r1.toString()
            b(r1, r0)
            java.lang.StringBuilder r1 = new java.lang.StringBuilder
            r1.<init>(r2)
            java.lang.Class r3 = r4.getClass()
            java.lang.String r3 = r3.getCanonicalName()
            r1.append(r3)
            java.lang.String r1 = r1.toString()
            b(r1, r0)
            Ei.k r4 = r4.d()
            goto L48
        L7d:
            java.lang.String r4 = r0.toString()
            return r4
    }

    public static final void b(java.lang.String r1, java.lang.StringBuilder r2) {
            java.lang.String r0 = "<this>"
            kotlin.jvm.internal.l.g(r1, r0)
            r2.append(r1)
            r1 = 10
            r2.append(r1)
            return
    }
}
