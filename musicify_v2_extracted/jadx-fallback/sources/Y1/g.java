package Y1;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final class g extends java.lang.Exception {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final java.lang.String f26600a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final java.lang.String f26601b;

    public g(java.lang.String r1, Y1.c r2) {
            r0 = this;
            r0.<init>(r1)
            r0.f26600a = r1
            if (r2 == 0) goto Le
            java.lang.String r1 = r2.q()
            r0.f26601b = r1
            return
        Le:
            java.lang.String r1 = "unknown"
            r0.f26601b = r1
            return
    }

    @Override // java.lang.Throwable
    public final java.lang.String toString() {
            r3 = this;
            java.lang.StringBuilder r0 = new java.lang.StringBuilder
            java.lang.String r1 = "CLParsingException ("
            r0.<init>(r1)
            int r1 = r3.hashCode()
            r0.append(r1)
            java.lang.String r1 = ") : "
            r0.append(r1)
            java.lang.StringBuilder r1 = new java.lang.StringBuilder
            r1.<init>()
            java.lang.String r2 = r3.f26600a
            r1.append(r2)
            java.lang.String r2 = " ("
            r1.append(r2)
            java.lang.String r3 = r3.f26601b
            r1.append(r3)
            java.lang.String r3 = " at line 0)"
            r1.append(r3)
            java.lang.String r3 = r1.toString()
            r0.append(r3)
            java.lang.String r3 = r0.toString()
            return r3
    }
}
