package Wb;

/* JADX INFO: renamed from: Wb.b, reason: case insensitive filesystem */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes3.dex */
public final class C2668b {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final Wb.x f24862a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final float f24863b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final float f24864c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final float f24865d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final float f24866e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final float f24867f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final float f24868g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final float f24869h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public final float f24870i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public final float f24871j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public final float f24872k;

    public C2668b() {
            r1 = this;
            r0 = 0
            r1.<init>(r0)
            return
    }

    public C2668b(int r2) {
            r1 = this;
            Wb.x r2 = Wb.x.Both
            java.lang.String r0 = "mode"
            kotlin.jvm.internal.l.g(r2, r0)
            r1.<init>()
            r1.f24862a = r2
            r2 = 1048576000(0x3e800000, float:0.25)
            r1.f24863b = r2
            r2 = 1045220557(0x3e4ccccd, float:0.2)
            r1.f24864c = r2
            r2 = 1086324736(0x40c00000, float:6.0)
            r1.f24865d = r2
            r2 = 1050253722(0x3e99999a, float:0.3)
            r1.f24866e = r2
            r1.f24867f = r2
            r2 = 1106247680(0x41f00000, float:30.0)
            r1.f24868g = r2
            r2 = 1065353216(0x3f800000, float:1.0)
            r1.f24869h = r2
            r2 = 1058642330(0x3f19999a, float:0.6)
            r1.f24870i = r2
            r2 = 1137180672(0x43c80000, float:400.0)
            r1.f24871j = r2
            r2 = 1153138688(0x44bb8000, float:1500.0)
            r1.f24872k = r2
            return
    }

    public final boolean equals(java.lang.Object r5) {
            r4 = this;
            r0 = 1
            if (r4 != r5) goto L4
            return r0
        L4:
            boolean r1 = r5 instanceof Wb.C2668b
            r2 = 0
            if (r1 != 0) goto La
            return r2
        La:
            Wb.b r5 = (Wb.C2668b) r5
            Wb.x r1 = r5.f24862a
            Wb.x r3 = r4.f24862a
            if (r3 == r1) goto L13
            return r2
        L13:
            float r1 = r4.f24863b
            float r3 = r5.f24863b
            int r1 = java.lang.Float.compare(r1, r3)
            if (r1 == 0) goto L1e
            return r2
        L1e:
            float r1 = r4.f24864c
            float r3 = r5.f24864c
            int r1 = java.lang.Float.compare(r1, r3)
            if (r1 == 0) goto L29
            return r2
        L29:
            float r1 = r4.f24865d
            float r3 = r5.f24865d
            int r1 = java.lang.Float.compare(r1, r3)
            if (r1 == 0) goto L34
            return r2
        L34:
            float r1 = r4.f24866e
            float r3 = r5.f24866e
            int r1 = java.lang.Float.compare(r1, r3)
            if (r1 == 0) goto L3f
            return r2
        L3f:
            float r1 = r4.f24867f
            float r3 = r5.f24867f
            int r1 = java.lang.Float.compare(r1, r3)
            if (r1 == 0) goto L4a
            return r2
        L4a:
            float r1 = r4.f24868g
            float r3 = r5.f24868g
            int r1 = java.lang.Float.compare(r1, r3)
            if (r1 == 0) goto L55
            return r2
        L55:
            float r1 = r4.f24869h
            float r3 = r5.f24869h
            int r1 = java.lang.Float.compare(r1, r3)
            if (r1 == 0) goto L60
            return r2
        L60:
            float r1 = r4.f24870i
            float r3 = r5.f24870i
            int r1 = java.lang.Float.compare(r1, r3)
            if (r1 == 0) goto L6b
            return r2
        L6b:
            float r1 = r4.f24871j
            float r3 = r5.f24871j
            int r1 = java.lang.Float.compare(r1, r3)
            if (r1 == 0) goto L76
            return r2
        L76:
            float r4 = r4.f24872k
            float r5 = r5.f24872k
            int r4 = java.lang.Float.compare(r4, r5)
            if (r4 == 0) goto L81
            return r2
        L81:
            return r0
    }

    public final int hashCode() {
            r3 = this;
            Wb.x r0 = r3.f24862a
            int r0 = r0.hashCode()
            r1 = 31
            int r0 = r0 * r1
            float r2 = r3.f24863b
            int r0 = F9.g.b(r2, r0, r1)
            float r2 = r3.f24864c
            int r0 = F9.g.b(r2, r0, r1)
            float r2 = r3.f24865d
            int r0 = F9.g.b(r2, r0, r1)
            float r2 = r3.f24866e
            int r0 = F9.g.b(r2, r0, r1)
            float r2 = r3.f24867f
            int r0 = F9.g.b(r2, r0, r1)
            float r2 = r3.f24868g
            int r0 = F9.g.b(r2, r0, r1)
            float r2 = r3.f24869h
            int r0 = F9.g.b(r2, r0, r1)
            float r2 = r3.f24870i
            int r0 = F9.g.b(r2, r0, r1)
            float r2 = r3.f24871j
            int r0 = F9.g.b(r2, r0, r1)
            float r3 = r3.f24872k
            int r3 = java.lang.Float.hashCode(r3)
            int r3 = r3 + r0
            return r3
    }

    public final java.lang.String toString() {
            r2 = this;
            java.lang.StringBuilder r0 = new java.lang.StringBuilder
            java.lang.String r1 = "SwipeActionsConfig(mode="
            r0.<init>(r1)
            Wb.x r1 = r2.f24862a
            r0.append(r1)
            java.lang.String r1 = ", actionWidthFraction="
            r0.append(r1)
            float r1 = r2.f24863b
            r0.append(r1)
            java.lang.String r1 = ", fullSwipeRatio="
            r0.append(r1)
            float r1 = r2.f24864c
            r0.append(r1)
            java.lang.String r1 = ", fullSwipeVelocityThreshold="
            r0.append(r1)
            float r1 = r2.f24865d
            r0.append(r1)
            java.lang.String r1 = ", fullSwipeMinDragFraction="
            r0.append(r1)
            float r1 = r2.f24866e
            r0.append(r1)
            java.lang.String r1 = ", snapThresholdFraction="
            r0.append(r1)
            float r1 = r2.f24867f
            r0.append(r1)
            java.lang.String r1 = ", angleThresholdDegrees="
            r0.append(r1)
            float r1 = r2.f24868g
            r0.append(r1)
            java.lang.String r1 = ", snapVelocityThreshold="
            r0.append(r1)
            float r1 = r2.f24869h
            r0.append(r1)
            java.lang.String r1 = ", revealResistance="
            r0.append(r1)
            float r1 = r2.f24870i
            r0.append(r1)
            java.lang.String r1 = ", animationStiffness="
            r0.append(r1)
            float r1 = r2.f24871j
            r0.append(r1)
            java.lang.String r1 = ", closeAnimationStiffness="
            r0.append(r1)
            float r2 = r2.f24872k
            r0.append(r2)
            java.lang.String r2 = ")"
            r0.append(r2)
            java.lang.String r2 = r0.toString()
            return r2
    }
}
