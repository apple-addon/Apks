package p450w4;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final class o implements Z3.InterfaceC2808p {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final Z3.InterfaceC2808p f80237a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final w4.n.a f80238b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final android.util.SparseArray<p450w4.q> f80239c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public boolean f80240d;

    public o(Z3.InterfaceC2808p r1, w4.n.a r2) {
            r0 = this;
            r0.<init>()
            r0.f80237a = r1
            r0.f80238b = r2
            android.util.SparseArray r1 = new android.util.SparseArray
            r1.<init>()
            r0.f80239c = r1
            return
    }

    @Override // Z3.InterfaceC2808p
    public final void b(Z3.F r1) {
            r0 = this;
            Z3.p r0 = r0.f80237a
            r0.b(r1)
            return
    }

    @Override // Z3.InterfaceC2808p
    public final void endTracks() {
            r3 = this;
            Z3.p r0 = r3.f80237a
            r0.endTracks()
            boolean r0 = r3.f80240d
            if (r0 == 0) goto L1e
            r0 = 0
        La:
            android.util.SparseArray<w4.q> r1 = r3.f80239c
            int r2 = r1.size()
            if (r0 >= r2) goto L1e
            java.lang.Object r1 = r1.valueAt(r0)
            w4.q r1 = (p450w4.q) r1
            r2 = 1
            r1.f80252i = r2
            int r0 = r0 + 1
            goto La
        L1e:
            return
    }

    @Override // Z3.InterfaceC2808p
    public final Z3.M track(int r4, int r5) {
            r3 = this;
            r0 = 3
            if (r5 == r0) goto L9
            r1 = 5
            if (r5 == r1) goto L9
            r1 = 1
            r3.f80240d = r1
        L9:
            Z3.p r1 = r3.f80237a
            if (r5 == r0) goto L12
            Z3.M r3 = r1.track(r4, r5)
            return r3
        L12:
            android.util.SparseArray<w4.q> r0 = r3.f80239c
            java.lang.Object r2 = r0.get(r4)
            w4.q r2 = (p450w4.q) r2
            if (r2 == 0) goto L1d
            return r2
        L1d:
            w4.q r2 = new w4.q
            Z3.M r5 = r1.track(r4, r5)
            w4.n$a r3 = r3.f80238b
            r2.<init>(r5, r3)
            r0.put(r4, r2)
            return r2
    }
}
