package p048c2;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public class j extends p048c2.e implements p048c2.i {

    /* JADX INFO: renamed from: v0, reason: collision with root package name */
    public p048c2.e[] f36543v0;

    /* JADX INFO: renamed from: w0, reason: collision with root package name */
    public int f36544w0;

    public j() {
            r1 = this;
            r1.<init>()
            r0 = 4
            c2.e[] r0 = new p048c2.e[r0]
            r1.f36543v0 = r0
            r0 = 0
            r1.f36544w0 = r0
            return
    }

    public final void Z(int r6, p070d2.o r7, java.util.ArrayList r8) {
            r5 = this;
            r0 = 0
            r1 = r0
        L2:
            int r2 = r5.f36544w0
            if (r1 >= r2) goto L19
            c2.e[] r2 = r5.f36543v0
            r2 = r2[r1]
            java.util.ArrayList<c2.e> r3 = r7.f56554a
            boolean r4 = r3.contains(r2)
            if (r4 == 0) goto L13
            goto L16
        L13:
            r3.add(r2)
        L16:
            int r1 = r1 + 1
            goto L2
        L19:
            int r1 = r5.f36544w0
            if (r0 >= r1) goto L27
            c2.e[] r1 = r5.f36543v0
            r1 = r1[r0]
            p070d2.i.a(r1, r6, r8, r7)
            int r0 = r0 + 1
            goto L19
        L27:
            return
    }

    @Override // p048c2.i
    public final void a(p048c2.e r4) {
            r3 = this;
            if (r4 == r3) goto L23
            if (r4 != 0) goto L5
            goto L23
        L5:
            int r0 = r3.f36544w0
            int r0 = r0 + 1
            c2.e[] r1 = r3.f36543v0
            int r2 = r1.length
            if (r0 <= r2) goto L19
            int r0 = r1.length
            int r0 = r0 * 2
            java.lang.Object[] r0 = java.util.Arrays.copyOf(r1, r0)
            c2.e[] r0 = (p048c2.e[]) r0
            r3.f36543v0 = r0
        L19:
            c2.e[] r0 = r3.f36543v0
            int r1 = r3.f36544w0
            r0[r1] = r4
            int r1 = r1 + 1
            r3.f36544w0 = r1
        L23:
            return
    }

    @Override // p048c2.i
    public final void b() {
            r1 = this;
            r0 = 0
            r1.f36544w0 = r0
            c2.e[] r1 = r1.f36543v0
            r0 = 0
            java.util.Arrays.fill(r1, r0)
            return
    }

    @Override // p048c2.i
    public void c() {
            r0 = this;
            return
    }

    @Override // p048c2.e
    public void k(p048c2.e r4, java.util.HashMap<p048c2.e, p048c2.e> r5) {
            r3 = this;
            super.k(r4, r5)
            c2.j r4 = (p048c2.j) r4
            r0 = 0
            r3.f36544w0 = r0
            int r1 = r4.f36544w0
        La:
            if (r0 >= r1) goto L1c
            c2.e[] r2 = r4.f36543v0
            r2 = r2[r0]
            java.lang.Object r2 = r5.get(r2)
            c2.e r2 = (p048c2.e) r2
            r3.a(r2)
            int r0 = r0 + 1
            goto La
        L1c:
            return
    }
}
