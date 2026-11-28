package p447w1;

/* JADX INFO: renamed from: w1.c, reason: case insensitive filesystem */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
@kotlin.Metadata(d1 = {"\u0000\u0012\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\b\u0001\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u00012\u00020\u0003¨\u0006\u0004"}, d2 = {"Lw1/c;", "Lo1/Y;", "Lw1/f;", "Lw1/u;", "ui"}, k = 1, mv = {2, 0, 0}, xi = 48)
public final class C6548c extends p291o1.Y<p447w1.C6551f> implements p447w1.u {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final p308oi.l<p447w1.L, kotlin.Unit> f80131a;

    public C6548c(p308oi.l<? super p447w1.L, kotlin.Unit> r1) {
            r0 = this;
            r0.<init>()
            r0.f80131a = r1
            return
    }

    @Override // p291o1.Y
    public final O0.i.c a() {
            r3 = this;
            w1.f r0 = new w1.f
            r1 = 0
            r2 = 1
            oi.l<w1.L, kotlin.Unit> r3 = r3.f80131a
            r0.<init>(r3, r1, r2)
            return r0
    }

    @Override // p291o1.Y
    public final void c(O0.i.c r1) {
            r0 = this;
            w1.f r1 = (p447w1.C6551f) r1
            oi.l<w1.L, kotlin.Unit> r0 = r0.f80131a
            r1.f80136Q = r0
            return
    }

    public final boolean equals(java.lang.Object r4) {
            r3 = this;
            r0 = 1
            if (r3 != r4) goto L4
            return r0
        L4:
            boolean r1 = r4 instanceof p447w1.C6548c
            r2 = 0
            if (r1 != 0) goto La
            return r2
        La:
            w1.c r4 = (p447w1.C6548c) r4
            oi.l<w1.L, kotlin.Unit> r4 = r4.f80131a
            oi.l<w1.L, kotlin.Unit> r3 = r3.f80131a
            if (r3 == r4) goto L13
            return r2
        L13:
            return r0
    }

    public final int hashCode() {
            r0 = this;
            oi.l<w1.L, kotlin.Unit> r0 = r0.f80131a
            int r0 = r0.hashCode()
            return r0
    }

    @Override // p447w1.u
    public final p447w1.C6562q u() {
            r2 = this;
            w1.q r0 = new w1.q
            r0.<init>()
            r1 = 0
            r0.f80180c = r1
            r1 = 1
            r0.f80181d = r1
            oi.l<w1.L, kotlin.Unit> r2 = r2.f80131a
            r2.invoke(r0)
            return r0
    }
}
