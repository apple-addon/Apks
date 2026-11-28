package G1;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final class b {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final java.util.Locale f4536a;

    public b(java.util.Locale r1) {
            r0 = this;
            r0.<init>()
            r0.f4536a = r1
            return
    }

    public final boolean equals(java.lang.Object r3) {
            r2 = this;
            r0 = 0
            if (r3 != 0) goto L4
            return r0
        L4:
            boolean r1 = r3 instanceof G1.b
            if (r1 != 0) goto L9
            return r0
        L9:
            if (r2 != r3) goto Ld
            r2 = 1
            return r2
        Ld:
            java.util.Locale r2 = r2.f4536a
            java.lang.String r2 = r2.toLanguageTag()
            G1.b r3 = (G1.b) r3
            java.util.Locale r3 = r3.f4536a
            java.lang.String r3 = r3.toLanguageTag()
            boolean r2 = kotlin.jvm.internal.l.c(r2, r3)
            return r2
    }

    public final int hashCode() {
            r0 = this;
            java.util.Locale r0 = r0.f4536a
            java.lang.String r0 = r0.toLanguageTag()
            int r0 = r0.hashCode()
            return r0
    }

    public final java.lang.String toString() {
            r0 = this;
            java.util.Locale r0 = r0.f4536a
            java.lang.String r0 = r0.toLanguageTag()
            return r0
    }
}
