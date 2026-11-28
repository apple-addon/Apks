package p446w0;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final class I0 implements p446w0.H0 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final java.util.LinkedHashMap f78277a;

    public I0() {
            r1 = this;
            r1.<init>()
            java.util.LinkedHashMap r0 = new java.util.LinkedHashMap
            r0.<init>()
            r1.f78277a = r0
            return
    }

    @Override // p446w0.H0
    public final java.lang.String a(java.lang.Long r3, java.util.Locale r4) {
            r2 = this;
            long r0 = r3.longValue()
            java.util.LinkedHashMap r2 = r2.f78277a
            java.lang.String r3 = "yMMMM"
            java.lang.String r2 = p466x0.O.a(r0, r3, r4, r2)
            return r2
    }

    @Override // p446w0.H0
    public final java.lang.String b(java.lang.Long r3, java.util.Locale r4, boolean r5) {
            r2 = this;
            if (r3 != 0) goto L4
            r2 = 0
            return r2
        L4:
            long r0 = r3.longValue()
            if (r5 == 0) goto Ld
            java.lang.String r3 = "yMMMMEEEEd"
            goto Lf
        Ld:
            java.lang.String r3 = "yMMMd"
        Lf:
            java.util.LinkedHashMap r2 = r2.f78277a
            java.lang.String r2 = p466x0.O.a(r0, r3, r4, r2)
            return r2
    }

    public final boolean equals(java.lang.Object r1) {
            r0 = this;
            boolean r0 = r1 instanceof p446w0.I0
            if (r0 != 0) goto L6
            r0 = 0
            return r0
        L6:
            w0.I0 r1 = (p446w0.I0) r1
            r1.getClass()
            r0 = 1
            return r0
    }

    public final int hashCode() {
            r0 = this;
            r0 = 436998964(0x1a0c1334, float:2.8966834E-23)
            return r0
    }
}
