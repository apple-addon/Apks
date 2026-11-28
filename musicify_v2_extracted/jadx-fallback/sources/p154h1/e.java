package p154h1;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
@kotlin.Metadata(d1 = {"\u0000\u000e\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\b\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001¨\u0006\u0003"}, d2 = {"Lh1/e;", "Lo1/Y;", "Lh1/g;", "ui"}, k = 1, mv = {2, 0, 0}, xi = 48)
final class e extends p291o1.Y<p154h1.g> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final p154h1.a f59018a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final p154h1.b f59019b;

    public e(p154h1.a r1, p154h1.b r2) {
            r0 = this;
            r0.<init>()
            r0.f59018a = r1
            r0.f59019b = r2
            return
    }

    @Override // p291o1.Y
    public final O0.i.c a() {
            r2 = this;
            h1.g r0 = new h1.g
            h1.a r1 = r2.f59018a
            h1.b r2 = r2.f59019b
            r0.<init>(r1, r2)
            return r0
    }

    @Override // p291o1.Y
    public final void c(O0.i.c r4) {
            r3 = this;
            h1.g r4 = (p154h1.g) r4
            h1.a r0 = r3.f59018a
            r4.f59020L = r0
            h1.b r0 = r4.f59021M
            h1.g r1 = r0.f59007a
            r2 = 0
            if (r1 != r4) goto Lf
            r0.f59007a = r2
        Lf:
            h1.b r3 = r3.f59019b
            if (r3 != 0) goto L1b
            h1.b r3 = new h1.b
            r3.<init>()
            r4.f59021M = r3
            goto L23
        L1b:
            boolean r0 = r3.equals(r0)
            if (r0 != 0) goto L23
            r4.f59021M = r3
        L23:
            boolean r3 = r4.f14366H
            if (r3 == 0) goto L3f
            h1.b r3 = r4.f59021M
            r3.f59007a = r4
            r3.f59008b = r2
            r4.f59022Q = r2
            R1.r r0 = new R1.r
            r1 = 1
            r0.<init>(r4, r1)
            r3.f59009c = r0
            h1.b r3 = r4.f59021M
            Nj.G r4 = r4.f2()
            r3.f59010d = r4
        L3f:
            return
    }

    public final boolean equals(java.lang.Object r4) {
            r3 = this;
            boolean r0 = r4 instanceof p154h1.e
            r1 = 0
            if (r0 != 0) goto L6
            return r1
        L6:
            h1.e r4 = (p154h1.e) r4
            h1.a r0 = r4.f59018a
            h1.a r2 = r3.f59018a
            boolean r0 = kotlin.jvm.internal.l.c(r0, r2)
            if (r0 != 0) goto L13
            return r1
        L13:
            h1.b r4 = r4.f59019b
            h1.b r3 = r3.f59019b
            boolean r3 = kotlin.jvm.internal.l.c(r4, r3)
            if (r3 != 0) goto L1e
            return r1
        L1e:
            r3 = 1
            return r3
    }

    public final int hashCode() {
            r1 = this;
            h1.a r0 = r1.f59018a
            int r0 = r0.hashCode()
            int r0 = r0 * 31
            h1.b r1 = r1.f59019b
            if (r1 == 0) goto L11
            int r1 = r1.hashCode()
            goto L12
        L11:
            r1 = 0
        L12:
            int r0 = r0 + r1
            return r0
    }
}
