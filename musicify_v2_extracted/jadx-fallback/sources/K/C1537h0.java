package K;

/* JADX INFO: renamed from: K.h0, reason: case insensitive filesystem */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
@kotlin.Metadata(d1 = {"\u0000\u000e\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\b\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001¨\u0006\u0003"}, d2 = {"LK/h0;", "Lo1/Y;", "LK/l0;", "foundation"}, k = 1, mv = {2, 0, 0}, xi = 48)
final class C1537h0 extends p291o1.Y<K.C1545l0> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final Q.k f9694a;

    public C1537h0(Q.k r1) {
            r0 = this;
            r0.<init>()
            r0.f9694a = r1
            return
    }

    @Override // p291o1.Y
    public final O0.i.c a() {
            r3 = this;
            K.l0 r0 = new K.l0
            Q.k r3 = r3.f9694a
            r1 = 6
            r2 = 0
            r0.<init>(r3, r2, r1)
            return r0
    }

    @Override // p291o1.Y
    public final void c(O0.i.c r1) {
            r0 = this;
            K.l0 r1 = (K.C1545l0) r1
            Q.k r0 = r0.f9694a
            r1.w2(r0)
            return
    }

    public final boolean equals(java.lang.Object r4) {
            r3 = this;
            r0 = 1
            if (r3 != r4) goto L4
            return r0
        L4:
            boolean r1 = r4 instanceof K.C1537h0
            r2 = 0
            if (r1 != 0) goto La
            return r2
        La:
            K.h0 r4 = (K.C1537h0) r4
            Q.k r4 = r4.f9694a
            Q.k r3 = r3.f9694a
            boolean r3 = kotlin.jvm.internal.l.c(r3, r4)
            if (r3 != 0) goto L17
            return r2
        L17:
            return r0
    }

    public final int hashCode() {
            r0 = this;
            Q.k r0 = r0.f9694a
            if (r0 == 0) goto L9
            int r0 = r0.hashCode()
            return r0
        L9:
            r0 = 0
            return r0
    }
}
