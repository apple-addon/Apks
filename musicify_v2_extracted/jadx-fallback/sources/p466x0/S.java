package p466x0;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
@kotlin.Metadata(d1 = {"\u0000\u000e\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\b\u0001\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001¨\u0006\u0003"}, d2 = {"Lx0/S;", "Lo1/Y;", "Lx0/Q;", "material3"}, k = 1, mv = {2, 0, 0}, xi = 48)
public final class S extends p291o1.Y<p466x0.Q> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final Sa.C2150y f82559a;

    public S(Sa.C2150y r1) {
            r0 = this;
            r0.<init>()
            r0.f82559a = r1
            return
    }

    @Override // p291o1.Y
    public final O0.i.c a() {
            r1 = this;
            x0.Q r0 = new x0.Q
            r0.<init>()
            Sa.y r1 = r1.f82559a
            r0.f82558L = r1
            return r0
    }

    @Override // p291o1.Y
    public final void c(O0.i.c r1) {
            r0 = this;
            x0.Q r1 = (p466x0.Q) r1
            Sa.y r0 = r0.f82559a
            r1.f82558L = r0
            o1.E r0 = p291o1.C5571k.g(r1)
            r0.Q()
            return
    }

    public final boolean equals(java.lang.Object r2) {
            r1 = this;
            if (r1 != r2) goto L3
            goto L10
        L3:
            boolean r0 = r2 instanceof p466x0.S
            if (r0 != 0) goto L8
            goto L12
        L8:
            x0.S r2 = (p466x0.S) r2
            Sa.y r2 = r2.f82559a
            Sa.y r1 = r1.f82559a
            if (r1 != r2) goto L12
        L10:
            r1 = 1
            return r1
        L12:
            r1 = 0
            return r1
    }

    public final int hashCode() {
            r0 = this;
            Sa.y r0 = r0.f82559a
            int r0 = r0.hashCode()
            return r0
    }
}
