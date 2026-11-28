package Xc;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final class k {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final java.util.Set<p015ad.d> f26303a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final java.util.HashSet f26304b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public boolean f26305c;

    public k() {
            r1 = this;
            r1.<init>()
            java.util.WeakHashMap r0 = new java.util.WeakHashMap
            r0.<init>()
            java.util.Set r0 = java.util.Collections.newSetFromMap(r0)
            r1.f26303a = r0
            java.util.HashSet r0 = new java.util.HashSet
            r0.<init>()
            r1.f26304b = r0
            return
    }

    public final boolean a(p015ad.d r3) {
            r2 = this;
            r0 = 1
            if (r3 != 0) goto L4
            return r0
        L4:
            java.util.Set<ad.d> r1 = r2.f26303a
            boolean r1 = r1.remove(r3)
            java.util.HashSet r2 = r2.f26304b
            boolean r2 = r2.remove(r3)
            if (r2 != 0) goto L16
            if (r1 == 0) goto L15
            goto L16
        L15:
            r0 = 0
        L16:
            if (r0 == 0) goto L1b
            r3.clear()
        L1b:
            return r0
    }

    public final java.lang.String toString() {
            r2 = this;
            java.lang.StringBuilder r0 = new java.lang.StringBuilder
            r0.<init>()
            java.lang.String r1 = super.toString()
            r0.append(r1)
            java.lang.String r1 = "{numRequests="
            r0.append(r1)
            java.util.Set<ad.d> r1 = r2.f26303a
            int r1 = r1.size()
            r0.append(r1)
            java.lang.String r1 = ", isPaused="
            r0.append(r1)
            boolean r2 = r2.f26305c
            java.lang.String r1 = "}"
            java.lang.String r2 = J3.C1340h.b(r0, r2, r1)
            return r2
    }
}
