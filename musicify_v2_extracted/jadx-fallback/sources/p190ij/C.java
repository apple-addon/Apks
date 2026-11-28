package p190ij;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public final class C extends p190ij.r {
    public C(short r1) {
            r0 = this;
            java.lang.Short r1 = java.lang.Short.valueOf(r1)
            r0.<init>(r1)
            return
    }

    @Override // p190ij.g
    public final p426uj.AbstractC6333z a(Ei.D r1) {
            r0 = this;
            java.lang.String r0 = "module"
            kotlin.jvm.internal.l.g(r1, r0)
            dj.b r0 = Bi.s.a.f1512T
            Ei.e r0 = Ei.C1087u.a(r1, r0)
            if (r0 == 0) goto L14
            uj.H r0 = r0.m()
            if (r0 == 0) goto L14
            return r0
        L14:
            wj.k r0 = wj.k.NOT_FOUND_UNSIGNED_TYPE
            java.lang.String r1 = "UShort"
            java.lang.String[] r1 = new java.lang.String[]{r1}
            wj.i r0 = wj.l.c(r0, r1)
            return r0
    }

    @Override // p190ij.g
    public final java.lang.String toString() {
            r1 = this;
            java.lang.StringBuilder r0 = new java.lang.StringBuilder
            r0.<init>()
            T r1 = r1.f59905a
            java.lang.Number r1 = (java.lang.Number) r1
            int r1 = r1.intValue()
            r0.append(r1)
            java.lang.String r1 = ".toUShort()"
            r0.append(r1)
            java.lang.String r1 = r0.toString()
            return r1
    }
}
