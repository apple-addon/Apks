package p428v0;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final class a extends p428v0.h implements p428v0.e {

    /* JADX INFO: renamed from: a0, reason: collision with root package name */
    public p428v0.d f77097a0;

    /* JADX INFO: renamed from: b0, reason: collision with root package name */
    public p428v0.f f77098b0;

    @Override // O0.i.c
    public final void k2() {
            r5 = this;
            v0.d r0 = r5.f77097a0
            if (r0 == 0) goto L36
            r5.n1()
            ee.h r1 = r0.f77107d
            java.lang.Object r2 = r1.f57256a
            java.util.LinkedHashMap r2 = (java.util.LinkedHashMap) r2
            java.lang.Object r2 = r2.get(r5)
            v0.f r2 = (p428v0.f) r2
            if (r2 == 0) goto L36
            r2.c()
            java.lang.Object r3 = r1.f57256a
            java.util.LinkedHashMap r3 = (java.util.LinkedHashMap) r3
            java.lang.Object r4 = r3.get(r5)
            v0.f r4 = (p428v0.f) r4
            if (r4 == 0) goto L2e
            java.lang.Object r1 = r1.f57257b
            java.util.LinkedHashMap r1 = (java.util.LinkedHashMap) r1
            java.lang.Object r1 = r1.remove(r4)
            v0.e r1 = (p428v0.e) r1
        L2e:
            r3.remove(r5)
            java.util.ArrayList r5 = r0.f77106c
            r5.add(r2)
        L36:
            return
    }

    @Override // p428v0.e
    public final void n1() {
            r1 = this;
            r0 = 0
            r1.f77098b0 = r0
            p291o1.C5583s.a(r1)
            return
    }
}
