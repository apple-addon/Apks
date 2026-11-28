package Y5;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
@kotlin.Metadata(d1 = {"\u0000\u000e\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\b\u0080\b\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001¨\u0006\u0003"}, d2 = {"LY5/j;", "Lo1/Y;", "LY5/k;", "coil-compose-base_release"}, k = 1, mv = {1, 9, 0}, xi = 48)
public final class j extends p291o1.Y<Y5.k> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final Y5.b f26758a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final O0.c f26759b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final p252m1.InterfaceC5453k f26760c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final float f26761d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final V0.C2559z f26762e;

    public j(Y5.b r1, O0.c r2, p252m1.InterfaceC5453k r3, float r4, V0.C2559z r5) {
            r0 = this;
            r0.<init>()
            r0.f26758a = r1
            r0.f26759b = r2
            r0.f26760c = r3
            r0.f26761d = r4
            r0.f26762e = r5
            return
    }

    @Override // p291o1.Y
    public final O0.i.c a() {
            r2 = this;
            Y5.k r0 = new Y5.k
            r0.<init>()
            Y5.b r1 = r2.f26758a
            r0.f26763L = r1
            O0.c r1 = r2.f26759b
            r0.f26764M = r1
            m1.k r1 = r2.f26760c
            r0.f26765Q = r1
            float r1 = r2.f26761d
            r0.f26766T = r1
            V0.z r2 = r2.f26762e
            r0.f26767U = r2
            return r0
    }

    @Override // p291o1.Y
    public final void c(O0.i.c r6) {
            r5 = this;
            Y5.k r6 = (Y5.k) r6
            Y5.b r0 = r6.f26763L
            long r0 = r0.h()
            Y5.b r2 = r5.f26758a
            long r3 = r2.h()
            boolean r0 = U0.f.a(r0, r3)
            r6.f26763L = r2
            O0.c r1 = r5.f26759b
            r6.f26764M = r1
            m1.k r1 = r5.f26760c
            r6.f26765Q = r1
            float r1 = r5.f26761d
            r6.f26766T = r1
            V0.z r5 = r5.f26762e
            r6.f26767U = r5
            if (r0 != 0) goto L2d
            o1.E r5 = p291o1.C5571k.g(r6)
            r5.P()
        L2d:
            p291o1.C5583s.a(r6)
            return
    }

    public final boolean equals(java.lang.Object r3) {
            r2 = this;
            if (r2 != r3) goto L3
            goto L42
        L3:
            boolean r0 = r3 instanceof Y5.j
            if (r0 != 0) goto L8
            goto L40
        L8:
            Y5.j r3 = (Y5.j) r3
            Y5.b r0 = r3.f26758a
            Y5.b r1 = r2.f26758a
            boolean r0 = kotlin.jvm.internal.l.c(r1, r0)
            if (r0 != 0) goto L15
            goto L40
        L15:
            O0.c r0 = r2.f26759b
            O0.c r1 = r3.f26759b
            boolean r0 = kotlin.jvm.internal.l.c(r0, r1)
            if (r0 != 0) goto L20
            goto L40
        L20:
            m1.k r0 = r2.f26760c
            m1.k r1 = r3.f26760c
            boolean r0 = kotlin.jvm.internal.l.c(r0, r1)
            if (r0 != 0) goto L2b
            goto L40
        L2b:
            float r0 = r2.f26761d
            float r1 = r3.f26761d
            int r0 = java.lang.Float.compare(r0, r1)
            if (r0 == 0) goto L36
            goto L40
        L36:
            V0.z r2 = r2.f26762e
            V0.z r3 = r3.f26762e
            boolean r2 = kotlin.jvm.internal.l.c(r2, r3)
            if (r2 != 0) goto L42
        L40:
            r2 = 0
            return r2
        L42:
            r2 = 1
            return r2
    }

    public final int hashCode() {
            r3 = this;
            Y5.b r0 = r3.f26758a
            int r0 = r0.hashCode()
            r1 = 31
            int r0 = r0 * r1
            O0.c r2 = r3.f26759b
            int r2 = r2.hashCode()
            int r2 = r2 + r0
            int r2 = r2 * r1
            m1.k r0 = r3.f26760c
            int r0 = r0.hashCode()
            int r0 = r0 + r2
            int r0 = r0 * r1
            float r2 = r3.f26761d
            int r0 = F9.g.b(r2, r0, r1)
            V0.z r3 = r3.f26762e
            if (r3 != 0) goto L25
            r3 = 0
            goto L29
        L25:
            int r3 = r3.hashCode()
        L29:
            int r0 = r0 + r3
            return r0
    }

    public final java.lang.String toString() {
            r2 = this;
            java.lang.StringBuilder r0 = new java.lang.StringBuilder
            java.lang.String r1 = "ContentPainterElement(painter="
            r0.<init>(r1)
            Y5.b r1 = r2.f26758a
            r0.append(r1)
            java.lang.String r1 = ", alignment="
            r0.append(r1)
            O0.c r1 = r2.f26759b
            r0.append(r1)
            java.lang.String r1 = ", contentScale="
            r0.append(r1)
            m1.k r1 = r2.f26760c
            r0.append(r1)
            java.lang.String r1 = ", alpha="
            r0.append(r1)
            float r1 = r2.f26761d
            r0.append(r1)
            java.lang.String r1 = ", colorFilter="
            r0.append(r1)
            V0.z r2 = r2.f26762e
            r0.append(r2)
            r2 = 41
            r0.append(r2)
            java.lang.String r2 = r0.toString()
            return r2
    }
}
