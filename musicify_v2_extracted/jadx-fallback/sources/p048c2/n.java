package p048c2;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public class n extends p048c2.e {

    /* JADX INFO: renamed from: v0, reason: collision with root package name */
    public java.util.ArrayList<p048c2.e> f36557v0;

    public n() {
            r1 = this;
            r1.<init>()
            java.util.ArrayList r0 = new java.util.ArrayList
            r0.<init>()
            r1.f36557v0 = r0
            return
    }

    @Override // p048c2.e
    public void H() {
            r1 = this;
            java.util.ArrayList<c2.e> r0 = r1.f36557v0
            r0.clear()
            super.H()
            return
    }

    @Override // p048c2.e
    public final void K(V1.c r4) {
            r3 = this;
            super.K(r4)
            java.util.ArrayList<c2.e> r0 = r3.f36557v0
            int r0 = r0.size()
            r1 = 0
        La:
            if (r1 >= r0) goto L1a
            java.util.ArrayList<c2.e> r2 = r3.f36557v0
            java.lang.Object r2 = r2.get(r1)
            c2.e r2 = (p048c2.e) r2
            r2.K(r4)
            int r1 = r1 + 1
            goto La
        L1a:
            return
    }

    public void Z() {
            r4 = this;
            java.util.ArrayList<c2.e> r0 = r4.f36557v0
            if (r0 != 0) goto L5
            goto L20
        L5:
            int r0 = r0.size()
            r1 = 0
        La:
            if (r1 >= r0) goto L20
            java.util.ArrayList<c2.e> r2 = r4.f36557v0
            java.lang.Object r2 = r2.get(r1)
            c2.e r2 = (p048c2.e) r2
            boolean r3 = r2 instanceof p048c2.n
            if (r3 == 0) goto L1d
            c2.n r2 = (p048c2.n) r2
            r2.Z()
        L1d:
            int r1 = r1 + 1
            goto La
        L20:
            return
    }

    public final void a(p048c2.e r2) {
            r1 = this;
            java.util.ArrayList<c2.e> r0 = r1.f36557v0
            r0.add(r2)
            c2.e r0 = r2.f36423W
            if (r0 == 0) goto L13
            c2.n r0 = (p048c2.n) r0
            java.util.ArrayList<c2.e> r0 = r0.f36557v0
            r0.remove(r2)
            r2.H()
        L13:
            r2.f36423W = r1
            return
    }
}
