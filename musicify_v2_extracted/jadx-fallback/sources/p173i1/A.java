package p173i1;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final class A {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final long f59408a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final long f59409b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final long f59410c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final long f59411d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final boolean f59412e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final float f59413f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final int f59414g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final boolean f59415h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public final java.util.ArrayList f59416i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public final long f59417j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public final long f59418k;

    public A() {
            r0 = this;
            r0 = 0
            throw r0
    }

    public A(long r1, long r3, long r5, long r7, boolean r9, float r10, int r11, boolean r12, java.util.ArrayList r13, long r14, long r16) {
            r0 = this;
            r0.<init>()
            r0.f59408a = r1
            r0.f59409b = r3
            r0.f59410c = r5
            r0.f59411d = r7
            r0.f59412e = r9
            r0.f59413f = r10
            r0.f59414g = r11
            r0.f59415h = r12
            r0.f59416i = r13
            r0.f59417j = r14
            r1 = r16
            r0.f59418k = r1
            return
    }

    public final boolean equals(java.lang.Object r5) {
            r4 = this;
            if (r4 != r5) goto L4
            goto L77
        L4:
            boolean r0 = r5 instanceof p173i1.A
            if (r0 != 0) goto La
            goto L79
        La:
            i1.A r5 = (p173i1.A) r5
            long r0 = r5.f59408a
            long r2 = r4.f59408a
            boolean r0 = p173i1.w.a(r2, r0)
            if (r0 != 0) goto L18
            goto L79
        L18:
            long r0 = r4.f59409b
            long r2 = r5.f59409b
            int r0 = (r0 > r2 ? 1 : (r0 == r2 ? 0 : -1))
            if (r0 == 0) goto L21
            goto L79
        L21:
            long r0 = r4.f59410c
            long r2 = r5.f59410c
            boolean r0 = U0.c.b(r0, r2)
            if (r0 != 0) goto L2c
            goto L79
        L2c:
            long r0 = r4.f59411d
            long r2 = r5.f59411d
            boolean r0 = U0.c.b(r0, r2)
            if (r0 != 0) goto L37
            goto L79
        L37:
            boolean r0 = r4.f59412e
            boolean r1 = r5.f59412e
            if (r0 == r1) goto L3e
            goto L79
        L3e:
            float r0 = r4.f59413f
            float r1 = r5.f59413f
            int r0 = java.lang.Float.compare(r0, r1)
            if (r0 == 0) goto L49
            goto L79
        L49:
            int r0 = r4.f59414g
            int r1 = r5.f59414g
            if (r0 != r1) goto L79
            boolean r0 = r4.f59415h
            boolean r1 = r5.f59415h
            if (r0 == r1) goto L56
            goto L79
        L56:
            java.util.ArrayList r0 = r4.f59416i
            java.util.ArrayList r1 = r5.f59416i
            boolean r0 = kotlin.jvm.internal.l.c(r0, r1)
            if (r0 != 0) goto L61
            goto L79
        L61:
            long r0 = r4.f59417j
            long r2 = r5.f59417j
            boolean r0 = U0.c.b(r0, r2)
            if (r0 != 0) goto L6c
            goto L79
        L6c:
            long r0 = r4.f59418k
            long r4 = r5.f59418k
            boolean r4 = U0.c.b(r0, r4)
            if (r4 != 0) goto L77
            goto L79
        L77:
            r4 = 1
            return r4
        L79:
            r4 = 0
            return r4
    }

    public final int hashCode() {
            r5 = this;
            long r0 = r5.f59408a
            int r0 = java.lang.Long.hashCode(r0)
            r1 = 31
            int r0 = r0 * r1
            long r2 = r5.f59409b
            int r0 = F9.h.b(r0, r1, r2)
            long r2 = r5.f59410c
            int r0 = F9.h.b(r0, r1, r2)
            long r2 = r5.f59411d
            int r0 = F9.h.b(r0, r1, r2)
            boolean r2 = r5.f59412e
            int r0 = F9.j.b(r0, r1, r2)
            float r2 = r5.f59413f
            int r0 = F9.g.b(r2, r0, r1)
            int r2 = r5.f59414g
            int r0 = I.W.a(r2, r0, r1)
            boolean r2 = r5.f59415h
            int r0 = F9.j.b(r0, r1, r2)
            java.util.ArrayList r2 = r5.f59416i
            int r2 = r2.hashCode()
            int r2 = r2 + r0
            int r2 = r2 * r1
            long r3 = r5.f59417j
            int r0 = F9.h.b(r2, r1, r3)
            long r1 = r5.f59418k
            int r5 = java.lang.Long.hashCode(r1)
            int r5 = r5 + r0
            return r5
    }

    public final java.lang.String toString() {
            r3 = this;
            java.lang.StringBuilder r0 = new java.lang.StringBuilder
            java.lang.String r1 = "PointerInputEventData(id="
            r0.<init>(r1)
            long r1 = r3.f59408a
            java.lang.String r1 = p173i1.w.b(r1)
            r0.append(r1)
            java.lang.String r1 = ", uptime="
            r0.append(r1)
            long r1 = r3.f59409b
            r0.append(r1)
            java.lang.String r1 = ", positionOnScreen="
            r0.append(r1)
            long r1 = r3.f59410c
            java.lang.String r1 = U0.c.h(r1)
            r0.append(r1)
            java.lang.String r1 = ", position="
            r0.append(r1)
            long r1 = r3.f59411d
            java.lang.String r1 = U0.c.h(r1)
            r0.append(r1)
            java.lang.String r1 = ", down="
            r0.append(r1)
            boolean r1 = r3.f59412e
            r0.append(r1)
            java.lang.String r1 = ", pressure="
            r0.append(r1)
            float r1 = r3.f59413f
            r0.append(r1)
            java.lang.String r1 = ", type="
            r0.append(r1)
            int r1 = r3.f59414g
            java.lang.String r1 = p173i1.I.a(r1)
            r0.append(r1)
            java.lang.String r1 = ", activeHover="
            r0.append(r1)
            boolean r1 = r3.f59415h
            r0.append(r1)
            java.lang.String r1 = ", historical="
            r0.append(r1)
            java.util.ArrayList r1 = r3.f59416i
            r0.append(r1)
            java.lang.String r1 = ", scrollDelta="
            r0.append(r1)
            long r1 = r3.f59417j
            java.lang.String r1 = U0.c.h(r1)
            r0.append(r1)
            java.lang.String r1 = ", originalEventPosition="
            r0.append(r1)
            long r1 = r3.f59418k
            java.lang.String r3 = U0.c.h(r1)
            r0.append(r3)
            r3 = 41
            r0.append(r3)
            java.lang.String r3 = r0.toString()
            return r3
    }
}
