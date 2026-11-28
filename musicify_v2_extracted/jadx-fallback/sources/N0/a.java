package N0;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final class a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final java.lang.Object f12643a;

    public a(java.util.List<N0.d> r1) {
            r0 = this;
            r0.<init>()
            r0.f12643a = r1
            return
    }

    public final boolean a() {
            r4 = this;
            java.lang.Object r4 = r4.f12643a
            r0 = r4
            java.util.Collection r0 = (java.util.Collection) r0
            int r0 = r0.size()
            r1 = 0
            r2 = r1
        Lb:
            if (r2 >= r0) goto L19
            java.lang.Object r3 = r4.get(r2)
            N0.d r3 = (N0.d) r3
            r3.getClass()
            int r2 = r2 + 1
            goto Lb
        L19:
            return r1
    }
}
