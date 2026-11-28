package p175i3;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final class b implements X2.s.b {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final p175i3.a f59558a;

    public b(p175i3.a r1) {
            r0 = this;
            r0.<init>()
            r0.f59558a = r1
            return
    }

    public final boolean equals(java.lang.Object r4) {
            r3 = this;
            r0 = 1
            if (r3 != r4) goto L4
            return r0
        L4:
            boolean r1 = r4 instanceof p175i3.b
            r2 = 0
            if (r1 != 0) goto La
            return r2
        La:
            i3.b r4 = (p175i3.b) r4
            i3.a r3 = r3.f59558a
            i3.a r4 = r4.f59558a
            boolean r3 = kotlin.jvm.internal.l.c(r3, r4)
            if (r3 != 0) goto L17
            return r2
        L17:
            return r0
    }

    public final int hashCode() {
            r0 = this;
            i3.a r0 = r0.f59558a
            int r0 = r0.hashCode()
            return r0
    }

    public final java.lang.String toString() {
            r2 = this;
            java.lang.StringBuilder r0 = new java.lang.StringBuilder
            java.lang.String r1 = "SemanticsModifier(configuration="
            r0.<init>(r1)
            i3.a r2 = r2.f59558a
            r0.append(r2)
            r2 = 41
            r0.append(r2)
            java.lang.String r2 = r0.toString()
            return r2
    }
}
