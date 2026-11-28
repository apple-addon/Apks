package T0;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
@kotlin.Metadata(d1 = {"\u0000\u000e\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\b\u0082\b\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001¨\u0006\u0003"}, d2 = {"LT0/B;", "Lo1/Y;", "LT0/F;", "ui"}, k = 1, mv = {2, 0, 0}, xi = 48)
final class B extends p291o1.Y<T0.F> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final T0.A f20682a;

    public B(T0.A r1) {
            r0 = this;
            r0.<init>()
            r0.f20682a = r1
            return
    }

    @Override // p291o1.Y
    public final O0.i.c a() {
            r1 = this;
            T0.F r0 = new T0.F
            r0.<init>()
            T0.A r1 = r1.f20682a
            r0.f20683L = r1
            return r0
    }

    @Override // p291o1.Y
    public final void c(O0.i.c r2) {
            r1 = this;
            T0.F r2 = (T0.F) r2
            T0.A r0 = r2.f20683L
            B0.c<T0.E> r0 = r0.f20681a
            r0.s(r2)
            T0.A r1 = r1.f20682a
            r2.f20683L = r1
            B0.c<T0.E> r1 = r1.f20681a
            r1.e(r2)
            return
    }

    public final boolean equals(java.lang.Object r4) {
            r3 = this;
            r0 = 1
            if (r3 != r4) goto L4
            return r0
        L4:
            boolean r1 = r4 instanceof T0.B
            r2 = 0
            if (r1 != 0) goto La
            return r2
        La:
            T0.B r4 = (T0.B) r4
            T0.A r3 = r3.f20682a
            T0.A r4 = r4.f20682a
            boolean r3 = kotlin.jvm.internal.l.c(r3, r4)
            if (r3 != 0) goto L17
            return r2
        L17:
            return r0
    }

    public final int hashCode() {
            r0 = this;
            T0.A r0 = r0.f20682a
            int r0 = r0.hashCode()
            return r0
    }

    public final java.lang.String toString() {
            r2 = this;
            java.lang.StringBuilder r0 = new java.lang.StringBuilder
            java.lang.String r1 = "FocusRequesterElement(focusRequester="
            r0.<init>(r1)
            T0.A r2 = r2.f20682a
            r0.append(r2)
            r2 = 41
            r0.append(r2)
            java.lang.String r2 = r0.toString()
            return r2
    }
}
