package Y;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
@kotlin.Metadata(d1 = {"\u0000\u000e\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\b\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001¨\u0006\u0003"}, d2 = {"LY/b;", "Lo1/Y;", "LY/f;", "foundation"}, k = 1, mv = {2, 0, 0}, xi = 48)
final class b extends p291o1.Y<Y.f> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final Y.a f26500a;

    public b(Y.a r1) {
            r0 = this;
            r0.<init>()
            r0.f26500a = r1
            return
    }

    @Override // p291o1.Y
    public final O0.i.c a() {
            r1 = this;
            Y.f r0 = new Y.f
            Y.a r1 = r1.f26500a
            r0.<init>(r1)
            return r0
    }

    @Override // p291o1.Y
    public final void c(O0.i.c r1) {
            r0 = this;
            Y.f r1 = (Y.f) r1
            Y.a r0 = r0.f26500a
            r1.r2(r0)
            return
    }

    public final boolean equals(java.lang.Object r2) {
            r1 = this;
            if (r1 == r2) goto L15
            boolean r0 = r2 instanceof Y.b
            if (r0 == 0) goto L13
            Y.b r2 = (Y.b) r2
            Y.a r2 = r2.f26500a
            Y.a r1 = r1.f26500a
            boolean r1 = kotlin.jvm.internal.l.c(r1, r2)
            if (r1 == 0) goto L13
            goto L15
        L13:
            r1 = 0
            return r1
        L15:
            r1 = 1
            return r1
    }

    public final int hashCode() {
            r0 = this;
            Y.a r0 = r0.f26500a
            int r0 = r0.hashCode()
            return r0
    }
}
