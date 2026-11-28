package p190ij;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public final class B extends p190ij.r {
    public B(long r1) {
            r0 = this;
            java.lang.Long r1 = java.lang.Long.valueOf(r1)
            r0.<init>(r1)
            return
    }

    @Override // p190ij.g
    public final p426uj.AbstractC6333z a(Ei.D r1) {
            r0 = this;
            java.lang.String r0 = "module"
            kotlin.jvm.internal.l.g(r1, r0)
            dj.b r0 = Bi.s.a.f1514V
            Ei.e r0 = Ei.C1087u.a(r1, r0)
            if (r0 == 0) goto L14
            uj.H r0 = r0.m()
            if (r0 == 0) goto L14
            return r0
        L14:
            wj.k r0 = wj.k.NOT_FOUND_UNSIGNED_TYPE
            java.lang.String r1 = "ULong"
            java.lang.String[] r1 = new java.lang.String[]{r1}
            wj.i r0 = wj.l.c(r0, r1)
            return r0
    }

    @Override // p190ij.g
    public final java.lang.String toString() {
            r3 = this;
            java.lang.StringBuilder r0 = new java.lang.StringBuilder
            r0.<init>()
            T r3 = r3.f59905a
            java.lang.Number r3 = (java.lang.Number) r3
            long r1 = r3.longValue()
            r0.append(r1)
            java.lang.String r3 = ".toULong()"
            r0.append(r3)
            java.lang.String r3 = r0.toString()
            return r3
    }
}
