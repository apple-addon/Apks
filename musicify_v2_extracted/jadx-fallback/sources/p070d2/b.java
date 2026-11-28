package p070d2;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final class b {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final java.util.ArrayList<p048c2.e> f56512a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final d2.b.a f56513b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final p048c2.f f56514c;

    /* JADX INFO: compiled from: MusicApp */
    public static class a {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public c2.e.b f56515a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public c2.e.b f56516b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public int f56517c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        public int f56518d;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        public int f56519e;

        /* JADX INFO: renamed from: f, reason: collision with root package name */
        public int f56520f;

        /* JADX INFO: renamed from: g, reason: collision with root package name */
        public int f56521g;

        /* JADX INFO: renamed from: h, reason: collision with root package name */
        public boolean f56522h;

        /* JADX INFO: renamed from: i, reason: collision with root package name */
        public boolean f56523i;

        /* JADX INFO: renamed from: j, reason: collision with root package name */
        public int f56524j;
    }

    /* JADX INFO: renamed from: d2.b$b, reason: collision with other inner class name */
    /* JADX INFO: compiled from: MusicApp */
    public interface InterfaceC0658b {
        void a();

        void b(p048c2.e r1, d2.b.a r2);
    }

    public b(p048c2.f r2) {
            r1 = this;
            r1.<init>()
            java.util.ArrayList r0 = new java.util.ArrayList
            r0.<init>()
            r1.f56512a = r0
            d2.b$a r0 = new d2.b$a
            r0.<init>()
            r1.f56513b = r0
            r1.f56514c = r2
            return
    }

    public final boolean a(int r6, p048c2.e r7, p070d2.b.InterfaceC0658b r8) {
            r5 = this;
            c2.e$b[] r0 = r7.f36422V
            r1 = 0
            r2 = r0[r1]
            d2.b$a r5 = r5.f56513b
            r5.f56515a = r2
            r2 = 1
            r0 = r0[r2]
            r5.f56516b = r0
            int r0 = r7.v()
            r5.f56517c = r0
            int r0 = r7.p()
            r5.f56518d = r0
            r5.f56523i = r1
            r5.f56524j = r6
            c2.e$b r6 = r5.f56515a
            c2.e$b r0 = c2.e.b.MATCH_CONSTRAINT
            if (r6 != r0) goto L26
            r6 = r2
            goto L27
        L26:
            r6 = r1
        L27:
            c2.e$b r3 = r5.f56516b
            if (r3 != r0) goto L2d
            r0 = r2
            goto L2e
        L2d:
            r0 = r1
        L2e:
            r3 = 0
            if (r6 == 0) goto L39
            float r6 = r7.f36426Z
            int r6 = (r6 > r3 ? 1 : (r6 == r3 ? 0 : -1))
            if (r6 <= 0) goto L39
            r6 = r2
            goto L3a
        L39:
            r6 = r1
        L3a:
            if (r0 == 0) goto L44
            float r0 = r7.f36426Z
            int r0 = (r0 > r3 ? 1 : (r0 == r3 ? 0 : -1))
            if (r0 <= 0) goto L44
            r0 = r2
            goto L45
        L44:
            r0 = r1
        L45:
            r3 = 4
            int[] r4 = r7.f36466u
            if (r6 == 0) goto L52
            r6 = r4[r1]
            if (r6 != r3) goto L52
            c2.e$b r6 = c2.e.b.FIXED
            r5.f56515a = r6
        L52:
            if (r0 == 0) goto L5c
            r6 = r4[r2]
            if (r6 != r3) goto L5c
            c2.e$b r6 = c2.e.b.FIXED
            r5.f56516b = r6
        L5c:
            r8.b(r7, r5)
            int r6 = r5.f56519e
            r7.W(r6)
            int r6 = r5.f56520f
            r7.R(r6)
            boolean r6 = r5.f56522h
            r7.f36406F = r6
            int r6 = r5.f56521g
            r7.N(r6)
            r5.f56524j = r1
            boolean r5 = r5.f56523i
            return r5
    }

    public final void b(p048c2.f r4, int r5, int r6, int r7) {
            r3 = this;
            r4.getClass()
            int r0 = r4.f36436e0
            int r1 = r4.f36438f0
            r2 = 0
            r4.f36436e0 = r2
            r4.f36438f0 = r2
            r4.W(r6)
            r4.R(r7)
            if (r0 >= 0) goto L17
            r4.f36436e0 = r2
            goto L19
        L17:
            r4.f36436e0 = r0
        L19:
            if (r1 >= 0) goto L1e
            r4.f36438f0 = r2
            goto L20
        L1e:
            r4.f36438f0 = r1
        L20:
            c2.f r3 = r3.f56514c
            r3.f36492y0 = r5
            r3.Z()
            return
    }

    public final void c(p048c2.f r9) {
            r8 = this;
            java.util.ArrayList<c2.e> r8 = r8.f56512a
            r8.clear()
            java.util.ArrayList<c2.e> r0 = r9.f36557v0
            int r0 = r0.size()
            r1 = 0
            r2 = r1
        Ld:
            r3 = 1
            if (r2 >= r0) goto L2a
            java.util.ArrayList<c2.e> r4 = r9.f36557v0
            java.lang.Object r4 = r4.get(r2)
            c2.e r4 = (p048c2.e) r4
            c2.e$b[] r5 = r4.f36422V
            r6 = r5[r1]
            c2.e$b r7 = c2.e.b.MATCH_CONSTRAINT
            if (r6 == r7) goto L24
            r3 = r5[r3]
            if (r3 != r7) goto L27
        L24:
            r8.add(r4)
        L27:
            int r2 = r2 + 1
            goto Ld
        L2a:
            d2.e r8 = r9.f36491x0
            r8.f56527b = r3
            return
    }
}
