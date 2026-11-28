package p312p1;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final class o1 {
    public static final p312p1.n1 a(p312p1.AbstractC5643a r2, androidx.lifecycle.AbstractC2922u r3) {
            androidx.lifecycle.u$b r0 = r3.b()
            androidx.lifecycle.u$b r1 = androidx.lifecycle.AbstractC2922u.b.DESTROYED
            int r0 = r0.compareTo(r1)
            if (r0 <= 0) goto L1a
            p1.m1 r0 = new p1.m1
            r0.<init>(r2)
            r3.a(r0)
            p1.n1 r2 = new p1.n1
            r2.<init>(r3, r0)
            return r2
        L1a:
            java.lang.StringBuilder r0 = new java.lang.StringBuilder
            java.lang.String r1 = "Cannot configure "
            r0.<init>(r1)
            r0.append(r2)
            java.lang.String r2 = " to disposeComposition at Lifecycle ON_DESTROY: "
            r0.append(r2)
            r0.append(r3)
            java.lang.String r2 = "is already destroyed"
            r0.append(r2)
            java.lang.String r2 = r0.toString()
            java.lang.IllegalStateException r3 = new java.lang.IllegalStateException
            java.lang.String r2 = r2.toString()
            r3.<init>(r2)
            throw r3
    }
}
