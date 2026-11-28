package p447w1;

/* JADX INFO: renamed from: w1.b, reason: case insensitive filesystem */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
@kotlin.Metadata(d1 = {"\u0000\u0012\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\b\u0001\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u00012\u00020\u0003¨\u0006\u0004"}, d2 = {"Lw1/b;", "Lo1/Y;", "Lw1/f;", "Lw1/u;", "ui"}, k = 1, mv = {2, 0, 0}, xi = 48)
public final class C6547b extends p291o1.Y<p447w1.C6551f> implements p447w1.u {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final boolean f80129a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final p308oi.l<p447w1.L, kotlin.Unit> f80130b;

    public C6547b(p308oi.l r1, boolean r2) {
            r0 = this;
            r0.<init>()
            r0.f80129a = r2
            r0.f80130b = r1
            return
    }

    @Override // p291o1.Y
    public final O0.i.c a() {
            r3 = this;
            w1.f r0 = new w1.f
            boolean r1 = r3.f80129a
            r2 = 0
            oi.l<w1.L, kotlin.Unit> r3 = r3.f80130b
            r0.<init>(r3, r1, r2)
            return r0
    }

    @Override // p291o1.Y
    public final void c(O0.i.c r2) {
            r1 = this;
            w1.f r2 = (p447w1.C6551f) r2
            boolean r0 = r1.f80129a
            r2.f80134L = r0
            oi.l<w1.L, kotlin.Unit> r1 = r1.f80130b
            r2.f80136Q = r1
            return
    }

    public final boolean equals(java.lang.Object r3) {
            r2 = this;
            if (r2 != r3) goto L3
            goto L19
        L3:
            boolean r0 = r3 instanceof p447w1.C6547b
            if (r0 != 0) goto L8
            goto L17
        L8:
            w1.b r3 = (p447w1.C6547b) r3
            boolean r0 = r3.f80129a
            boolean r1 = r2.f80129a
            if (r1 == r0) goto L11
            goto L17
        L11:
            oi.l<w1.L, kotlin.Unit> r2 = r2.f80130b
            oi.l<w1.L, kotlin.Unit> r3 = r3.f80130b
            if (r2 == r3) goto L19
        L17:
            r2 = 0
            return r2
        L19:
            r2 = 1
            return r2
    }

    public final int hashCode() {
            r1 = this;
            boolean r0 = r1.f80129a
            int r0 = java.lang.Boolean.hashCode(r0)
            int r0 = r0 * 31
            oi.l<w1.L, kotlin.Unit> r1 = r1.f80130b
            int r1 = r1.hashCode()
            int r1 = r1 + r0
            return r1
    }

    @Override // p447w1.u
    public final p447w1.C6562q u() {
            r2 = this;
            w1.q r0 = new w1.q
            r0.<init>()
            boolean r1 = r2.f80129a
            r0.f80180c = r1
            oi.l<w1.L, kotlin.Unit> r2 = r2.f80130b
            r2.invoke(r0)
            return r0
    }
}
