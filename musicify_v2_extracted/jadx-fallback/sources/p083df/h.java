package p083df;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public final class h extends x2.U.b {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final android.view.View f56879b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public int f56880c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public int f56881d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final int[] f56882e;

    public h(android.view.View r2) {
            r1 = this;
            r0 = 0
            r1.<init>(r0)
            r0 = 2
            int[] r0 = new int[r0]
            r1.f56882e = r0
            r1.f56879b = r2
            return
    }

    @Override // x2.U.b
    public final void a(p468x2.U r1) {
            r0 = this;
            android.view.View r0 = r0.f56879b
            r1 = 0
            r0.setTranslationY(r1)
            return
    }

    @Override // x2.U.b
    public final void b() {
            r2 = this;
            android.view.View r0 = r2.f56879b
            int[] r1 = r2.f56882e
            r0.getLocationOnScreen(r1)
            r0 = 1
            r0 = r1[r0]
            r2.f56880c = r0
            return
    }

    @Override // x2.U.b
    public final p468x2.V c(p468x2.V r3, java.util.List<p468x2.U> r4) {
            r2 = this;
            java.util.Iterator r4 = r4.iterator()
        L4:
            boolean r0 = r4.hasNext()
            if (r0 == 0) goto L31
            java.lang.Object r0 = r4.next()
            x2.U r0 = (p468x2.U) r0
            x2.U$c r1 = r0.f82808a
            android.view.WindowInsetsAnimation r1 = r1.f82812a
            int r1 = r1.getTypeMask()
            r1 = r1 & 8
            if (r1 == 0) goto L4
            int r4 = r2.f56881d
            x2.U$c r0 = r0.f82808a
            android.view.WindowInsetsAnimation r0 = r0.f82812a
            float r0 = r0.getInterpolatedFraction()
            r1 = 0
            int r4 = Xe.b.c(r0, r4, r1)
            float r4 = (float) r4
            android.view.View r2 = r2.f56879b
            r2.setTranslationY(r4)
        L31:
            return r3
    }

    @Override // x2.U.b
    public final x2.U.a d(p468x2.U r3, x2.U.a r4) {
            r2 = this;
            android.view.View r3 = r2.f56879b
            int[] r0 = r2.f56882e
            r3.getLocationOnScreen(r0)
            r1 = 1
            r0 = r0[r1]
            int r1 = r2.f56880c
            int r1 = r1 - r0
            r2.f56881d = r1
            float r2 = (float) r1
            r3.setTranslationY(r2)
            return r4
    }
}
