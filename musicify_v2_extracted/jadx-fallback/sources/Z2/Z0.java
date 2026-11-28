package Z2;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final class Z0 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final android.widget.RemoteViews f27715a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final Z2.C2788x0 f27716b;

    public Z0(android.widget.RemoteViews r1, Z2.C2788x0 r2) {
            r0 = this;
            r0.<init>()
            r0.f27715a = r1
            r0.f27716b = r2
            return
    }

    public final boolean equals(java.lang.Object r5) {
            r4 = this;
            r0 = 1
            if (r4 != r5) goto L4
            return r0
        L4:
            boolean r1 = r5 instanceof Z2.Z0
            r2 = 0
            if (r1 != 0) goto La
            return r2
        La:
            Z2.Z0 r5 = (Z2.Z0) r5
            android.widget.RemoteViews r1 = r5.f27715a
            android.widget.RemoteViews r3 = r4.f27715a
            boolean r1 = kotlin.jvm.internal.l.c(r3, r1)
            if (r1 != 0) goto L17
            return r2
        L17:
            Z2.x0 r4 = r4.f27716b
            Z2.x0 r5 = r5.f27716b
            boolean r4 = kotlin.jvm.internal.l.c(r4, r5)
            if (r4 != 0) goto L22
            return r2
        L22:
            return r0
    }

    public final int hashCode() {
            r1 = this;
            android.widget.RemoteViews r0 = r1.f27715a
            int r0 = r0.hashCode()
            int r0 = r0 * 31
            Z2.x0 r1 = r1.f27716b
            int r1 = r1.hashCode()
            int r1 = r1 + r0
            return r1
    }

    public final java.lang.String toString() {
            r2 = this;
            java.lang.StringBuilder r0 = new java.lang.StringBuilder
            java.lang.String r1 = "RemoteViewsInfo(remoteViews="
            r0.<init>(r1)
            android.widget.RemoteViews r1 = r2.f27715a
            r0.append(r1)
            java.lang.String r1 = ", view="
            r0.append(r1)
            Z2.x0 r2 = r2.f27716b
            r0.append(r2)
            r2 = 41
            r0.append(r2)
            java.lang.String r2 = r0.toString()
            return r2
    }
}
