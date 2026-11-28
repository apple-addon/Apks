package H;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final class f1 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final H.Q0 f5792a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final H.c1 f5793b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final H.X f5794c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final H.V0 f5795d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final boolean f5796e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final java.util.Map<java.lang.Object, java.lang.Object> f5797f;

    public f1() {
            r7 = this;
            r4 = 0
            r5 = 0
            r1 = 0
            r2 = 0
            r3 = 0
            r6 = 127(0x7f, float:1.78E-43)
            r0 = r7
            r0.<init>(r1, r2, r3, r4, r5, r6)
            return
    }

    public /* synthetic */ f1(H.Q0 r3, H.c1 r4, H.X r5, H.V0 r6, java.util.LinkedHashMap r7, int r8) {
            r2 = this;
            r0 = r8 & 1
            r1 = 0
            if (r0 == 0) goto L6
            r3 = r1
        L6:
            r0 = r8 & 2
            if (r0 == 0) goto Lb
            r4 = r1
        Lb:
            r0 = r8 & 4
            if (r0 == 0) goto L10
            r5 = r1
        L10:
            r0 = r8 & 8
            if (r0 == 0) goto L15
            r6 = r1
        L15:
            r0 = r8 & 32
            if (r0 == 0) goto L1b
            r0 = 0
            goto L1c
        L1b:
            r0 = 1
        L1c:
            r8 = r8 & 64
            if (r8 == 0) goto L22
            bi.y r7 = p042bi.y.f36259a
        L22:
            r8 = r7
            r7 = r0
            r2.<init>(r3, r4, r5, r6, r7, r8)
            return
    }

    public f1(H.Q0 r1, H.c1 r2, H.X r3, H.V0 r4, boolean r5, java.util.Map r6) {
            r0 = this;
            r0.<init>()
            r0.f5792a = r1
            r0.f5793b = r2
            r0.f5794c = r3
            r0.f5795d = r4
            r0.f5796e = r5
            r0.f5797f = r6
            return
    }

    public final boolean equals(java.lang.Object r5) {
            r4 = this;
            r0 = 1
            if (r4 != r5) goto L4
            return r0
        L4:
            boolean r1 = r5 instanceof H.f1
            r2 = 0
            if (r1 != 0) goto La
            return r2
        La:
            H.f1 r5 = (H.f1) r5
            H.Q0 r1 = r5.f5792a
            H.Q0 r3 = r4.f5792a
            boolean r1 = kotlin.jvm.internal.l.c(r3, r1)
            if (r1 != 0) goto L17
            return r2
        L17:
            H.c1 r1 = r4.f5793b
            H.c1 r3 = r5.f5793b
            boolean r1 = kotlin.jvm.internal.l.c(r1, r3)
            if (r1 != 0) goto L22
            return r2
        L22:
            H.X r1 = r4.f5794c
            H.X r3 = r5.f5794c
            boolean r1 = kotlin.jvm.internal.l.c(r1, r3)
            if (r1 != 0) goto L2d
            return r2
        L2d:
            H.V0 r1 = r4.f5795d
            H.V0 r3 = r5.f5795d
            boolean r1 = kotlin.jvm.internal.l.c(r1, r3)
            if (r1 != 0) goto L38
            return r2
        L38:
            boolean r1 = r4.f5796e
            boolean r3 = r5.f5796e
            if (r1 == r3) goto L3f
            return r2
        L3f:
            java.util.Map<java.lang.Object, java.lang.Object> r4 = r4.f5797f
            java.util.Map<java.lang.Object, java.lang.Object> r5 = r5.f5797f
            boolean r4 = kotlin.jvm.internal.l.c(r4, r5)
            if (r4 != 0) goto L4a
            return r2
        L4a:
            return r0
    }

    public final int hashCode() {
            r4 = this;
            r0 = 0
            H.Q0 r1 = r4.f5792a
            if (r1 != 0) goto L7
            r1 = r0
            goto Lb
        L7:
            int r1 = r1.hashCode()
        Lb:
            r2 = 31
            int r1 = r1 * r2
            H.c1 r3 = r4.f5793b
            if (r3 != 0) goto L14
            r3 = r0
            goto L18
        L14:
            int r3 = r3.hashCode()
        L18:
            int r1 = r1 + r3
            int r1 = r1 * r2
            H.X r3 = r4.f5794c
            if (r3 != 0) goto L20
            r3 = r0
            goto L24
        L20:
            int r3 = r3.hashCode()
        L24:
            int r1 = r1 + r3
            int r1 = r1 * r2
            H.V0 r3 = r4.f5795d
            if (r3 != 0) goto L2b
            goto L2f
        L2b:
            int r0 = r3.hashCode()
        L2f:
            int r1 = r1 + r0
            int r1 = r1 * 961
            boolean r0 = r4.f5796e
            int r0 = F9.j.b(r1, r2, r0)
            java.util.Map<java.lang.Object, java.lang.Object> r4 = r4.f5797f
            int r4 = r4.hashCode()
            int r4 = r4 + r0
            return r4
    }

    public final java.lang.String toString() {
            r2 = this;
            java.lang.StringBuilder r0 = new java.lang.StringBuilder
            java.lang.String r1 = "TransitionData(fade="
            r0.<init>(r1)
            H.Q0 r1 = r2.f5792a
            r0.append(r1)
            java.lang.String r1 = ", slide="
            r0.append(r1)
            H.c1 r1 = r2.f5793b
            r0.append(r1)
            java.lang.String r1 = ", changeSize="
            r0.append(r1)
            H.X r1 = r2.f5794c
            r0.append(r1)
            java.lang.String r1 = ", scale="
            r0.append(r1)
            H.V0 r1 = r2.f5795d
            r0.append(r1)
            java.lang.String r1 = ", veil=null, hold="
            r0.append(r1)
            boolean r1 = r2.f5796e
            r0.append(r1)
            java.lang.String r1 = ", effectsMap="
            r0.append(r1)
            java.util.Map<java.lang.Object, java.lang.Object> r2 = r2.f5797f
            r0.append(r2)
            r2 = 41
            r0.append(r2)
            java.lang.String r2 = r0.toString()
            return r2
    }
}
