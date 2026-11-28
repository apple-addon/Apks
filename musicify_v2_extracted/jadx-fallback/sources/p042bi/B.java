package p042bi;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public final class B implements java.lang.Iterable, p328pi.a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f36210a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final java.lang.Object f36211b;

    public /* synthetic */ B(java.lang.Object r1, int r2) {
            r0 = this;
            r0.f36210a = r2
            r0.f36211b = r1
            r0.<init>()
            return
    }

    @Override // java.lang.Iterable
    public final java.util.Iterator iterator() {
            r1 = this;
            int r0 = r1.f36210a
            switch(r0) {
                case 0: goto Lf;
                default: goto L5;
            }
        L5:
            dk.g r0 = new dk.g
            java.lang.Object r1 = r1.f36211b
            fk.x r1 = (fk.C4980x) r1
            r0.<init>(r1)
            return r0
        Lf:
            bi.C r0 = new bi.C
            java.lang.Object r1 = r1.f36211b
            oi.a r1 = (p308oi.a) r1
            java.lang.Object r1 = r1.invoke()
            java.util.Iterator r1 = (java.util.Iterator) r1
            r0.<init>(r1)
            return r0
    }
}
