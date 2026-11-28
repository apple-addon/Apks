package p153h0;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
@kotlin.Metadata(d1 = {"\u0000\u000e\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\b\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001¨\u0006\u0003"}, d2 = {"Lh0/f;", "Lo1/Y;", "Lh0/g;", "foundation"}, k = 1, mv = {2, 0, 0}, xi = 48)
final class f extends p291o1.Y<p153h0.g> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final p308oi.p<U0.c, kotlin.coroutines.Continuation<? super kotlin.Unit>, java.lang.Object> f58979a;

    public f(p308oi.p<? super U0.c, ? super kotlin.coroutines.Continuation<? super kotlin.Unit>, ? extends java.lang.Object> r1) {
            r0 = this;
            r0.<init>()
            r0.f58979a = r1
            return
    }

    @Override // p291o1.Y
    public final O0.i.c a() {
            r1 = this;
            h0.g r0 = new h0.g
            oi.p<U0.c, kotlin.coroutines.Continuation<? super kotlin.Unit>, java.lang.Object> r1 = r1.f58979a
            r0.<init>(r1)
            return r0
    }

    @Override // p291o1.Y
    public final void c(O0.i.c r1) {
            r0 = this;
            h0.g r1 = (p153h0.g) r1
            oi.p<U0.c, kotlin.coroutines.Continuation<? super kotlin.Unit>, java.lang.Object> r0 = r0.f58979a
            r1.f58980Q = r0
            return
    }

    public final boolean equals(java.lang.Object r4) {
            r3 = this;
            r0 = 1
            if (r3 != r4) goto L4
            return r0
        L4:
            boolean r1 = r4 instanceof p153h0.f
            r2 = 0
            if (r1 != 0) goto La
            return r2
        La:
            h0.f r4 = (p153h0.f) r4
            oi.p<U0.c, kotlin.coroutines.Continuation<? super kotlin.Unit>, java.lang.Object> r4 = r4.f58979a
            oi.p<U0.c, kotlin.coroutines.Continuation<? super kotlin.Unit>, java.lang.Object> r3 = r3.f58979a
            if (r3 == r4) goto L13
            return r2
        L13:
            return r0
    }

    public final int hashCode() {
            r0 = this;
            oi.p<U0.c, kotlin.coroutines.Continuation<? super kotlin.Unit>, java.lang.Object> r0 = r0.f58979a
            if (r0 == 0) goto L9
            int r0 = r0.hashCode()
            return r0
        L9:
            r0 = 0
            return r0
    }
}
