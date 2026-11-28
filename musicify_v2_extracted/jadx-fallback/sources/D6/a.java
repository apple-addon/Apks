package D6;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public abstract class a<T> extends p522zh.m<T> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final int f2671a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final java.lang.String f2672b;

    public a(int r1, java.lang.String r2) {
            r0 = this;
            r0.<init>()
            r0.f2671a = r1
            r0.f2672b = r2
            return
    }

    public abstract boolean o();

    public final java.lang.String p() {
            r1 = this;
            int r0 = r1.f2671a
            java.lang.Integer r0 = java.lang.Integer.valueOf(r0)
            java.lang.String r1 = r1.f2672b
            java.lang.Object[] r1 = new java.lang.Object[]{r0, r1}
            java.lang.String r0 = "id: %d name: %s"
            java.lang.String r1 = java.lang.String.format(r0, r1)
            return r1
    }

    public abstract Ah.b q();

    public final void r(p522zh.o<? super T> r2, T r3, java.lang.Runnable r4) {
            r1 = this;
            Ah.b r0 = r1.q()
            if (r0 == 0) goto L15
            boolean r0 = r0.e()
            if (r0 == 0) goto L15
            if (r4 == 0) goto L11
            r4.run()
        L11:
            r1.p()
            return
        L15:
            boolean r0 = r1.o()
            if (r0 == 0) goto L1f
            r2.onSuccess(r3)
            return
        L1f:
            if (r4 == 0) goto L24
            r4.run()
        L24:
            java.lang.String r1 = r1.p()
            java.lang.String r3 = " cannot notify result"
            java.lang.String r1 = r1.concat(r3)
            A6.b r3 = new A6.b
            r3.<init>(r1)
            r2.onError(r3)
            return
    }

    public abstract void s(Ah.b r1);
}
