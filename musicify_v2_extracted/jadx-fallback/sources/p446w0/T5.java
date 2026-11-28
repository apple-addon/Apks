package p446w0;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
@kotlin.Metadata(d1 = {"\u0000\u000e\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\b\u0082\b\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001¨\u0006\u0003"}, d2 = {"Lw0/T5;", "Lo1/Y;", "Lw0/U5;", "material3"}, k = 1, mv = {2, 0, 0}, xi = 48)
final class T5 extends p291o1.Y<p446w0.U5> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final Q.k f78625a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final boolean f78626b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final I.E<java.lang.Float> f78627c;

    public T5(Q.k r1, boolean r2, I.E r3) {
            r0 = this;
            r0.<init>()
            r0.f78625a = r1
            r0.f78626b = r2
            r0.f78627c = r3
            return
    }

    @Override // p291o1.Y
    public final O0.i.c a() {
            r2 = this;
            w0.U5 r0 = new w0.U5
            r0.<init>()
            Q.k r1 = r2.f78625a
            r0.f78645L = r1
            boolean r1 = r2.f78626b
            r0.f78646M = r1
            I.E<java.lang.Float> r2 = r2.f78627c
            r0.f78647Q = r2
            r2 = 2143289344(0x7fc00000, float:NaN)
            r0.f78651W = r2
            r0.f78652X = r2
            return r0
    }

    @Override // p291o1.Y
    public final void c(O0.i.c r3) {
            r2 = this;
            w0.U5 r3 = (p446w0.U5) r3
            Q.k r0 = r2.f78625a
            r3.f78645L = r0
            boolean r0 = r3.f78646M
            boolean r1 = r2.f78626b
            if (r0 == r1) goto L13
            o1.E r0 = p291o1.C5571k.g(r3)
            r0.P()
        L13:
            r3.f78646M = r1
            I.E<java.lang.Float> r2 = r2.f78627c
            r3.f78647Q = r2
            I.c<java.lang.Float, I.o> r2 = r3.f78650V
            if (r2 != 0) goto L2d
            float r2 = r3.f78652X
            boolean r2 = java.lang.Float.isNaN(r2)
            if (r2 != 0) goto L2d
            float r2 = r3.f78652X
            I.c r2 = I.C1235e.a(r2)
            r3.f78650V = r2
        L2d:
            I.c<java.lang.Float, I.o> r2 = r3.f78649U
            if (r2 != 0) goto L41
            float r2 = r3.f78651W
            boolean r2 = java.lang.Float.isNaN(r2)
            if (r2 != 0) goto L41
            float r2 = r3.f78651W
            I.c r2 = I.C1235e.a(r2)
            r3.f78649U = r2
        L41:
            return
    }

    public final boolean equals(java.lang.Object r3) {
            r2 = this;
            if (r2 != r3) goto L3
            goto L28
        L3:
            boolean r0 = r3 instanceof p446w0.T5
            if (r0 != 0) goto L8
            goto L26
        L8:
            w0.T5 r3 = (p446w0.T5) r3
            Q.k r0 = r3.f78625a
            Q.k r1 = r2.f78625a
            boolean r0 = kotlin.jvm.internal.l.c(r1, r0)
            if (r0 != 0) goto L15
            goto L26
        L15:
            boolean r0 = r2.f78626b
            boolean r1 = r3.f78626b
            if (r0 == r1) goto L1c
            goto L26
        L1c:
            I.E<java.lang.Float> r2 = r2.f78627c
            I.E<java.lang.Float> r3 = r3.f78627c
            boolean r2 = kotlin.jvm.internal.l.c(r2, r3)
            if (r2 != 0) goto L28
        L26:
            r2 = 0
            return r2
        L28:
            r2 = 1
            return r2
    }

    public final int hashCode() {
            r3 = this;
            Q.k r0 = r3.f78625a
            int r0 = r0.hashCode()
            r1 = 31
            int r0 = r0 * r1
            boolean r2 = r3.f78626b
            int r0 = F9.j.b(r0, r1, r2)
            I.E<java.lang.Float> r3 = r3.f78627c
            int r3 = r3.hashCode()
            int r3 = r3 + r0
            return r3
    }

    public final java.lang.String toString() {
            r2 = this;
            java.lang.StringBuilder r0 = new java.lang.StringBuilder
            java.lang.String r1 = "ThumbElement(interactionSource="
            r0.<init>(r1)
            Q.k r1 = r2.f78625a
            r0.append(r1)
            java.lang.String r1 = ", checked="
            r0.append(r1)
            boolean r1 = r2.f78626b
            r0.append(r1)
            java.lang.String r1 = ", animationSpec="
            r0.append(r1)
            I.E<java.lang.Float> r2 = r2.f78627c
            r0.append(r2)
            r2 = 41
            r0.append(r2)
            java.lang.String r2 = r0.toString()
            return r2
    }
}
