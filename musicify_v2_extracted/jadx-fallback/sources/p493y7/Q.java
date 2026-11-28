package p493y7;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
public final class Q {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final p493y7.F f84941a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final boolean f84942b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final Sb.J5 f84943c;

    public Q(p493y7.F r2, boolean r3, Sb.J5 r4) {
            r1 = this;
            java.lang.String r0 = "mode"
            kotlin.jvm.internal.l.g(r2, r0)
            java.lang.String r0 = "selectionState"
            kotlin.jvm.internal.l.g(r4, r0)
            r1.<init>()
            r1.f84941a = r2
            r1.f84942b = r3
            r1.f84943c = r4
            return
    }

    public final boolean equals(java.lang.Object r5) {
            r4 = this;
            r0 = 1
            if (r4 != r5) goto L4
            return r0
        L4:
            boolean r1 = r5 instanceof p493y7.Q
            r2 = 0
            if (r1 != 0) goto La
            return r2
        La:
            y7.Q r5 = (p493y7.Q) r5
            y7.F r1 = r5.f84941a
            y7.F r3 = r4.f84941a
            boolean r1 = kotlin.jvm.internal.l.c(r3, r1)
            if (r1 != 0) goto L17
            return r2
        L17:
            boolean r1 = r4.f84942b
            boolean r3 = r5.f84942b
            if (r1 == r3) goto L1e
            return r2
        L1e:
            Sb.J5 r4 = r4.f84943c
            Sb.J5 r5 = r5.f84943c
            if (r4 == r5) goto L25
            return r2
        L25:
            return r0
    }

    public final int hashCode() {
            r3 = this;
            y7.F r0 = r3.f84941a
            int r0 = r0.hashCode()
            r1 = 31
            int r0 = r0 * r1
            boolean r2 = r3.f84942b
            int r0 = F9.j.b(r0, r1, r2)
            Sb.J5 r3 = r3.f84943c
            int r3 = r3.hashCode()
            int r3 = r3 + r0
            return r3
    }

    public final java.lang.String toString() {
            r2 = this;
            java.lang.StringBuilder r0 = new java.lang.StringBuilder
            java.lang.String r1 = "TrackRowSignals(mode="
            r0.<init>(r1)
            y7.F r1 = r2.f84941a
            r0.append(r1)
            java.lang.String r1 = ", isPlaying="
            r0.append(r1)
            boolean r1 = r2.f84942b
            r0.append(r1)
            java.lang.String r1 = ", selectionState="
            r0.append(r1)
            Sb.J5 r2 = r2.f84943c
            r0.append(r2)
            java.lang.String r2 = ")"
            r0.append(r2)
            java.lang.String r2 = r0.toString()
            return r2
    }
}
