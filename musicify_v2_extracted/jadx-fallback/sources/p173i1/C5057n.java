package p173i1;

/* JADX INFO: renamed from: i1.n, reason: case insensitive filesystem */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public class C5057n {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final B0.c<p173i1.C5056m> f59516a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final F.H<p173i1.C5057n> f59517b;

    public C5057n() {
            r3 = this;
            r3.<init>()
            B0.c r0 = new B0.c
            r1 = 16
            i1.m[] r1 = new p173i1.C5056m[r1]
            r2 = 0
            r0.<init>(r2, r1)
            r3.f59516a = r0
            F.H r0 = new F.H
            r1 = 10
            r0.<init>(r1)
            r3.f59517b = r0
            return
    }

    public boolean a(F.C1112u<p173i1.x> r6, p252m1.A r7, p173i1.C5053j r8, boolean r9) {
            r5 = this;
            B0.c<i1.m> r5 = r5.f59516a
            T[] r0 = r5.f755a
            int r5 = r5.f757c
            r1 = 0
            r2 = r1
            r3 = r2
        L9:
            if (r2 >= r5) goto L1e
            r4 = r0[r2]
            i1.m r4 = (p173i1.C5056m) r4
            boolean r4 = r4.a(r6, r7, r8, r9)
            if (r4 != 0) goto L1a
            if (r3 == 0) goto L18
            goto L1a
        L18:
            r3 = r1
            goto L1b
        L1a:
            r3 = 1
        L1b:
            int r2 = r2 + 1
            goto L9
        L1e:
            return r3
    }

    public void b(p173i1.C5053j r2) {
            r1 = this;
            B0.c<i1.m> r1 = r1.f59516a
            int r2 = r1.f757c
            int r2 = r2 + (-1)
        L6:
            r0 = -1
            if (r0 >= r2) goto L1b
            T[] r0 = r1.f755a
            r0 = r0[r2]
            i1.m r0 = (p173i1.C5056m) r0
            j1.c r0 = r0.f59509d
            int r0 = r0.f59985a
            if (r0 != 0) goto L18
            r1.t(r2)
        L18:
            int r2 = r2 + (-1)
            goto L6
        L1b:
            return
    }
}
