package p020ai;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public final class u<A, B, C> implements java.io.Serializable {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final A f29119a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final B f29120b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final C f29121c;

    public u(A r1, B r2, C r3) {
            r0 = this;
            r0.<init>()
            r0.f29119a = r1
            r0.f29120b = r2
            r0.f29121c = r3
            return
    }

    public final boolean equals(java.lang.Object r5) {
            r4 = this;
            r0 = 1
            if (r4 != r5) goto L4
            return r0
        L4:
            boolean r1 = r5 instanceof p020ai.u
            r2 = 0
            if (r1 != 0) goto La
            return r2
        La:
            ai.u r5 = (p020ai.u) r5
            A r1 = r5.f29119a
            A r3 = r4.f29119a
            boolean r1 = kotlin.jvm.internal.l.c(r3, r1)
            if (r1 != 0) goto L17
            return r2
        L17:
            B r1 = r4.f29120b
            B r3 = r5.f29120b
            boolean r1 = kotlin.jvm.internal.l.c(r1, r3)
            if (r1 != 0) goto L22
            return r2
        L22:
            C r4 = r4.f29121c
            C r5 = r5.f29121c
            boolean r4 = kotlin.jvm.internal.l.c(r4, r5)
            if (r4 != 0) goto L2d
            return r2
        L2d:
            return r0
    }

    public final int hashCode() {
            r3 = this;
            r0 = 0
            A r1 = r3.f29119a
            if (r1 != 0) goto L7
            r1 = r0
            goto Lb
        L7:
            int r1 = r1.hashCode()
        Lb:
            int r1 = r1 * 31
            B r2 = r3.f29120b
            if (r2 != 0) goto L13
            r2 = r0
            goto L17
        L13:
            int r2 = r2.hashCode()
        L17:
            int r1 = r1 + r2
            int r1 = r1 * 31
            C r3 = r3.f29121c
            if (r3 != 0) goto L1f
            goto L23
        L1f:
            int r0 = r3.hashCode()
        L23:
            int r1 = r1 + r0
            return r1
    }

    public final java.lang.String toString() {
            r3 = this;
            java.lang.StringBuilder r0 = new java.lang.StringBuilder
            java.lang.String r1 = "("
            r0.<init>(r1)
            A r1 = r3.f29119a
            r0.append(r1)
            java.lang.String r1 = ", "
            r0.append(r1)
            B r2 = r3.f29120b
            r0.append(r2)
            r0.append(r1)
            C r3 = r3.f29121c
            r0.append(r3)
            r3 = 41
            r0.append(r3)
            java.lang.String r3 = r0.toString()
            return r3
    }
}
