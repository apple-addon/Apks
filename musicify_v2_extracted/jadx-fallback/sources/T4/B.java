package T4;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final class B<T> extends p042bi.AbstractC3139c<T> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final int f20842a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final int f20843b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final java.util.ArrayList f20844c;

    public B(java.util.ArrayList r1, int r2, int r3) {
            r0 = this;
            r0.<init>()
            r0.f20842a = r2
            r0.f20843b = r3
            r0.f20844c = r1
            return
    }

    @Override // p042bi.AbstractC3137a
    public final int d() {
            r2 = this;
            java.util.ArrayList r0 = r2.f20844c
            int r0 = r0.size()
            int r1 = r2.f20842a
            int r0 = r0 + r1
            int r2 = r2.f20843b
            int r0 = r0 + r2
            return r0
    }

    @Override // java.util.List
    public final T get(int r4) {
            r3 = this;
            int r0 = r3.f20842a
            if (r4 < 0) goto L7
            if (r4 >= r0) goto L7
            goto L25
        L7:
            java.util.ArrayList r1 = r3.f20844c
            int r2 = r1.size()
            int r2 = r2 + r0
            if (r4 >= r2) goto L18
            if (r0 > r4) goto L18
            int r4 = r4 - r0
            java.lang.Object r3 = r1.get(r4)
            return r3
        L18:
            int r1 = r1.size()
            int r1 = r1 + r0
            int r0 = r3.d()
            if (r4 >= r0) goto L27
            if (r1 > r4) goto L27
        L25:
            r3 = 0
            return r3
        L27:
            java.lang.IndexOutOfBoundsException r0 = new java.lang.IndexOutOfBoundsException
            java.lang.String r1 = "Illegal attempt to access index "
            java.lang.String r2 = " in ItemSnapshotList of size "
            java.lang.StringBuilder r4 = J3.C1334e.c(r4, r1, r2)
            int r3 = r3.d()
            r4.append(r3)
            java.lang.String r3 = r4.toString()
            r0.<init>(r3)
            throw r0
    }
}
