package p312p1;

/* JADX INFO: renamed from: p1.b1, reason: case insensitive filesystem */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
@kotlin.Metadata(d1 = {"\u0000\u000e\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\b\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001¨\u0006\u0003"}, d2 = {"Lp1/b1;", "Lo1/Y;", "Lp1/d1;", "ui"}, k = 1, mv = {2, 0, 0}, xi = 48)
final class C5648b1 extends p291o1.Y<p312p1.d1> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final java.lang.String f67886a;

    public C5648b1(java.lang.String r1) {
            r0 = this;
            r0.<init>()
            r0.f67886a = r1
            return
    }

    @Override // p291o1.Y
    public final O0.i.c a() {
            r1 = this;
            p1.d1 r0 = new p1.d1
            r0.<init>()
            java.lang.String r1 = r1.f67886a
            r0.f67901L = r1
            return r0
    }

    @Override // p291o1.Y
    public final void c(O0.i.c r1) {
            r0 = this;
            p1.d1 r1 = (p312p1.d1) r1
            java.lang.String r0 = r0.f67886a
            r1.f67901L = r0
            return
    }

    public final boolean equals(java.lang.Object r2) {
            r1 = this;
            if (r1 != r2) goto L4
            r1 = 1
            return r1
        L4:
            boolean r0 = r2 instanceof p312p1.C5648b1
            if (r0 != 0) goto La
            r1 = 0
            return r1
        La:
            p1.b1 r2 = (p312p1.C5648b1) r2
            java.lang.String r2 = r2.f67886a
            java.lang.String r1 = r1.f67886a
            boolean r1 = kotlin.jvm.internal.l.c(r1, r2)
            return r1
    }

    public final int hashCode() {
            r0 = this;
            java.lang.String r0 = r0.f67886a
            int r0 = r0.hashCode()
            return r0
    }
}
