package p312p1;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final class X0 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final p447w1.C6562q f67870a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final F.C f67871b;

    public X0(p447w1.y r5, F.AbstractC1103k<p447w1.A> r6) {
            r4 = this;
            r4.<init>()
            w1.q r0 = r5.f80189d
            r4.f67870a = r0
            F.C r0 = new F.C
            r1 = 4
            java.util.List r2 = p447w1.y.j(r1, r5)
            int r2 = r2.size()
            r0.<init>(r2)
            r4.f67871b = r0
            java.util.List r5 = p447w1.y.j(r1, r5)
            r0 = r5
            java.util.Collection r0 = (java.util.Collection) r0
            int r0 = r0.size()
            r1 = 0
        L23:
            if (r1 >= r0) goto L3d
            java.lang.Object r2 = r5.get(r1)
            w1.y r2 = (p447w1.y) r2
            int r3 = r2.f80192g
            boolean r3 = r6.a(r3)
            if (r3 == 0) goto L3a
            F.C r3 = r4.f67871b
            int r2 = r2.f80192g
            r3.b(r2)
        L3a:
            int r1 = r1 + 1
            goto L23
        L3d:
            return
    }
}
