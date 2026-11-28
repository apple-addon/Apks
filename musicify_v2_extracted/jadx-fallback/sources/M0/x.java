package M0;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public abstract class x implements M0.w {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final H0.a f11954a;

    public x() {
            r2 = this;
            r2.<init>()
            H0.a r0 = new H0.a
            r1 = 0
            r0.<init>(r1)
            r2.f11954a = r0
            return
    }

    public final boolean h(int r1) {
            r0 = this;
            H0.a r0 = r0.f11954a
            int r0 = r0.get()
            r0 = r0 & r1
            if (r0 == 0) goto Lb
            r0 = 1
            return r0
        Lb:
            r0 = 0
            return r0
    }

    public final void j(int r4) {
            r3 = this;
        L0:
            H0.a r0 = r3.f11954a
            int r1 = r0.get()
            r2 = r1 & r4
            if (r2 == 0) goto Lb
            goto L13
        Lb:
            r2 = r1 | r4
            boolean r0 = r0.compareAndSet(r1, r2)
            if (r0 == 0) goto L0
        L13:
            return
    }
}
