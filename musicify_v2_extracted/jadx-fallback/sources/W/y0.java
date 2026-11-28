package W;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final class y0<T> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final B0.c<W.C2641g<T>> f24645a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public int f24646b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public W.C2641g<? extends T> f24647c;

    public y0() {
            r3 = this;
            r3.<init>()
            B0.c r0 = new B0.c
            r1 = 16
            W.g[] r1 = new W.C2641g[r1]
            r2 = 0
            r0.<init>(r2, r1)
            r3.f24645a = r0
            return
    }

    public final void a(int r3, W.r.a r4) {
            r2 = this;
            if (r3 < 0) goto L3
            goto L8
        L3:
            java.lang.String r0 = "size should be >=0"
            R.d.a(r0)
        L8:
            if (r3 != 0) goto Lb
            return
        Lb:
            W.g r0 = new W.g
            int r1 = r2.f24646b
            r0.<init>(r1, r3, r4)
            int r4 = r2.f24646b
            int r4 = r4 + r3
            r2.f24646b = r4
            B0.c<W.g<T>> r2 = r2.f24645a
            r2.e(r0)
            return
    }

    public final W.C2641g<T> b(int r4) {
            r3 = this;
            if (r4 < 0) goto L7
            int r0 = r3.f24646b
            if (r4 >= r0) goto L7
            goto L1b
        L7:
            java.lang.String r0 = "Index "
            java.lang.String r1 = ", size "
            java.lang.StringBuilder r0 = J3.C1334e.c(r4, r0, r1)
            int r1 = r3.f24646b
            r0.append(r1)
            java.lang.String r0 = r0.toString()
            R.d.e(r0)
        L1b:
            W.g<? extends T> r0 = r3.f24647c
            if (r0 == 0) goto L29
            int r1 = r0.f24503a
            int r2 = r0.f24504b
            int r2 = r2 + r1
            if (r4 >= r2) goto L29
            if (r1 > r4) goto L29
            return r0
        L29:
            B0.c<W.g<T>> r0 = r3.f24645a
            int r4 = Fi.i.b(r4, r0)
            T[] r0 = r0.f755a
            r4 = r0[r4]
            W.g r4 = (W.C2641g) r4
            r3.f24647c = r4
            return r4
    }
}
