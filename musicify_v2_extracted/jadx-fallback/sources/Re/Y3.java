package Re;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public abstract class Y3 extends Re.T3 {

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public boolean f17685c;

    public Y3(Re.c4 r1) {
            r0 = this;
            r0.<init>(r1)
            Re.c4 r0 = r0.f17645b
            int r1 = r0.f17749T
            int r1 = r1 + 1
            r0.f17749T = r1
            return
    }

    public final void m() {
            r1 = this;
            boolean r1 = r1.f17685c
            if (r1 == 0) goto L5
            return
        L5:
            java.lang.IllegalStateException r1 = new java.lang.IllegalStateException
            java.lang.String r0 = "Not initialized"
            r1.<init>(r0)
            throw r1
    }

    public final void n() {
            r3 = this;
            boolean r0 = r3.f17685c
            if (r0 != 0) goto L12
            r3.o()
            Re.c4 r0 = r3.f17645b
            int r1 = r0.f17750U
            r2 = 1
            int r1 = r1 + r2
            r0.f17750U = r1
            r3.f17685c = r2
            return
        L12:
            java.lang.IllegalStateException r3 = new java.lang.IllegalStateException
            java.lang.String r0 = "Can't initialize twice"
            r3.<init>(r0)
            throw r3
    }

    public abstract boolean o();
}
