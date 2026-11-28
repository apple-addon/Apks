package V0;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
@kotlin.Metadata(d1 = {"\u0000\u000e\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\b\u0082\b\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001¨\u0006\u0003"}, d2 = {"LV0/K;", "Lo1/Y;", "LV0/h0;", "ui"}, k = 1, mv = {2, 0, 0}, xi = 48)
final class K extends p291o1.Y<V0.h0> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final float f23184a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final float f23185b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final float f23186c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final float f23187d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final float f23188e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final float f23189f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final long f23190g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final V0.f0 f23191h;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public final boolean f23192j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public final long f23193k;
    public final long l;

    /* JADX INFO: renamed from: x, reason: collision with root package name */
    public final int f23194x;

    /* JADX INFO: renamed from: y, reason: collision with root package name */
    public final int f23195y;

    public K(float r1, float r2, float r3, float r4, float r5, long r6, V0.f0 r8, boolean r9, long r10, long r12, int r14, int r15) {
            r0 = this;
            r0.<init>()
            r0.f23184a = r1
            r0.f23185b = r2
            r0.f23186c = r3
            r0.f23187d = r4
            r0.f23188e = r5
            r1 = 1090519040(0x41000000, float:8.0)
            r0.f23189f = r1
            r0.f23190g = r6
            r0.f23191h = r8
            r0.f23192j = r9
            r0.f23193k = r10
            r0.l = r12
            r0.f23194x = r14
            r0.f23195y = r15
            return
    }

    @Override // p291o1.Y
    public final O0.i.c a() {
            r3 = this;
            V0.h0 r0 = new V0.h0
            r0.<init>()
            float r1 = r3.f23184a
            r0.f23257L = r1
            float r1 = r3.f23185b
            r0.f23258M = r1
            float r1 = r3.f23186c
            r0.f23259Q = r1
            float r1 = r3.f23187d
            r0.f23260T = r1
            float r1 = r3.f23188e
            r0.f23261U = r1
            float r1 = r3.f23189f
            r0.f23262V = r1
            long r1 = r3.f23190g
            r0.f23263W = r1
            V0.f0 r1 = r3.f23191h
            r0.f23264X = r1
            boolean r1 = r3.f23192j
            r0.f23265Y = r1
            long r1 = r3.f23193k
            r0.f23266Z = r1
            long r1 = r3.l
            r0.f23267a0 = r1
            int r1 = r3.f23194x
            r0.f23268b0 = r1
            int r3 = r3.f23195y
            r0.f23269c0 = r3
            V0.g0 r3 = new V0.g0
            r1 = 0
            r3.<init>(r0, r1)
            r0.f23270d0 = r3
            return r0
    }

    @Override // p291o1.Y
    public final void c(O0.i.c r3) {
            r2 = this;
            V0.h0 r3 = (V0.h0) r3
            float r0 = r2.f23184a
            r3.f23257L = r0
            float r0 = r2.f23185b
            r3.f23258M = r0
            float r0 = r2.f23186c
            r3.f23259Q = r0
            float r0 = r2.f23187d
            r3.f23260T = r0
            float r0 = r2.f23188e
            r3.f23261U = r0
            float r0 = r2.f23189f
            r3.f23262V = r0
            long r0 = r2.f23190g
            r3.f23263W = r0
            V0.f0 r0 = r2.f23191h
            r3.f23264X = r0
            boolean r0 = r2.f23192j
            r3.f23265Y = r0
            long r0 = r2.f23193k
            r3.f23266Z = r0
            long r0 = r2.l
            r3.f23267a0 = r0
            int r0 = r2.f23194x
            r3.f23268b0 = r0
            int r2 = r2.f23195y
            r3.f23269c0 = r2
            V0.g0 r2 = r3.f23270d0
            O0.i$c r0 = r3.f14367a
            boolean r0 = r0.f14366H
            if (r0 != 0) goto L3f
            goto L4c
        L3f:
            r0 = 2
            o1.d0 r3 = p291o1.C5571k.e(r3, r0)
            o1.d0 r3 = r3.f66711U
            if (r3 == 0) goto L4c
            r0 = 1
            r3.g2(r2, r0)
        L4c:
            return
    }

    public final boolean equals(java.lang.Object r5) {
            r4 = this;
            if (r4 != r5) goto L4
            goto Lb0
        L4:
            boolean r0 = r5 instanceof V0.K
            if (r0 != 0) goto La
            goto Lb2
        La:
            V0.K r5 = (V0.K) r5
            float r0 = r5.f23184a
            float r1 = r4.f23184a
            int r0 = java.lang.Float.compare(r1, r0)
            if (r0 == 0) goto L18
            goto Lb2
        L18:
            float r0 = r4.f23185b
            float r1 = r5.f23185b
            int r0 = java.lang.Float.compare(r0, r1)
            if (r0 == 0) goto L24
            goto Lb2
        L24:
            float r0 = r4.f23186c
            float r1 = r5.f23186c
            int r0 = java.lang.Float.compare(r0, r1)
            if (r0 == 0) goto L30
            goto Lb2
        L30:
            r0 = 0
            int r1 = java.lang.Float.compare(r0, r0)
            if (r1 == 0) goto L39
            goto Lb2
        L39:
            int r1 = java.lang.Float.compare(r0, r0)
            if (r1 == 0) goto L41
            goto Lb2
        L41:
            float r1 = r4.f23187d
            float r2 = r5.f23187d
            int r1 = java.lang.Float.compare(r1, r2)
            if (r1 == 0) goto L4d
            goto Lb2
        L4d:
            int r1 = java.lang.Float.compare(r0, r0)
            if (r1 == 0) goto L54
            goto Lb2
        L54:
            int r0 = java.lang.Float.compare(r0, r0)
            if (r0 == 0) goto L5b
            goto Lb2
        L5b:
            float r0 = r4.f23188e
            float r1 = r5.f23188e
            int r0 = java.lang.Float.compare(r0, r1)
            if (r0 == 0) goto L66
            goto Lb2
        L66:
            float r0 = r4.f23189f
            float r1 = r5.f23189f
            int r0 = java.lang.Float.compare(r0, r1)
            if (r0 == 0) goto L71
            goto Lb2
        L71:
            long r0 = r4.f23190g
            long r2 = r5.f23190g
            boolean r0 = V0.l0.a(r0, r2)
            if (r0 != 0) goto L7c
            goto Lb2
        L7c:
            V0.f0 r0 = r4.f23191h
            V0.f0 r1 = r5.f23191h
            boolean r0 = kotlin.jvm.internal.l.c(r0, r1)
            if (r0 != 0) goto L87
            goto Lb2
        L87:
            boolean r0 = r4.f23192j
            boolean r1 = r5.f23192j
            if (r0 == r1) goto L8e
            goto Lb2
        L8e:
            long r0 = r4.f23193k
            long r2 = r5.f23193k
            boolean r0 = V0.C2558y.c(r0, r2)
            if (r0 != 0) goto L99
            goto Lb2
        L99:
            long r0 = r4.l
            long r2 = r5.l
            boolean r0 = V0.C2558y.c(r0, r2)
            if (r0 != 0) goto La4
            goto Lb2
        La4:
            int r0 = r4.f23194x
            int r1 = r5.f23194x
            if (r0 != r1) goto Lb2
            int r4 = r4.f23195y
            int r5 = r5.f23195y
            if (r4 != r5) goto Lb2
        Lb0:
            r4 = 1
            return r4
        Lb2:
            r4 = 0
            return r4
    }

    public final int hashCode() {
            r4 = this;
            float r0 = r4.f23184a
            int r0 = java.lang.Float.hashCode(r0)
            r1 = 31
            int r0 = r0 * r1
            float r2 = r4.f23185b
            int r0 = F9.g.b(r2, r0, r1)
            float r2 = r4.f23186c
            int r0 = F9.g.b(r2, r0, r1)
            r2 = 0
            int r0 = F9.g.b(r2, r0, r1)
            int r0 = F9.g.b(r2, r0, r1)
            float r3 = r4.f23187d
            int r0 = F9.g.b(r3, r0, r1)
            int r0 = F9.g.b(r2, r0, r1)
            int r0 = F9.g.b(r2, r0, r1)
            float r2 = r4.f23188e
            int r0 = F9.g.b(r2, r0, r1)
            float r2 = r4.f23189f
            int r0 = F9.g.b(r2, r0, r1)
            int r2 = V0.l0.f23289c
            long r2 = r4.f23190g
            int r0 = F9.h.b(r0, r1, r2)
            V0.f0 r2 = r4.f23191h
            int r2 = r2.hashCode()
            int r2 = r2 + r0
            int r2 = r2 * r1
            boolean r0 = r4.f23192j
            r3 = 961(0x3c1, float:1.347E-42)
            int r0 = F9.j.b(r2, r3, r0)
            int r2 = V0.C2558y.f23312j
            long r2 = r4.f23193k
            int r0 = F9.h.b(r0, r1, r2)
            long r2 = r4.l
            int r0 = F9.h.b(r0, r1, r2)
            int r2 = r4.f23194x
            int r0 = I.W.a(r2, r0, r1)
            int r4 = r4.f23195y
            int r4 = I.W.a(r4, r0, r1)
            return r4
    }

    public final java.lang.String toString() {
            r4 = this;
            java.lang.StringBuilder r0 = new java.lang.StringBuilder
            java.lang.String r1 = "GraphicsLayerElement(scaleX="
            r0.<init>(r1)
            float r1 = r4.f23184a
            r0.append(r1)
            java.lang.String r1 = ", scaleY="
            r0.append(r1)
            float r1 = r4.f23185b
            r0.append(r1)
            java.lang.String r1 = ", alpha="
            r0.append(r1)
            float r1 = r4.f23186c
            r0.append(r1)
            java.lang.String r1 = ", translationX=0.0, translationY=0.0, shadowElevation="
            r0.append(r1)
            float r1 = r4.f23187d
            r0.append(r1)
            java.lang.String r1 = ", rotationX=0.0, rotationY=0.0, rotationZ="
            r0.append(r1)
            float r1 = r4.f23188e
            r0.append(r1)
            java.lang.String r1 = ", cameraDistance="
            r0.append(r1)
            float r1 = r4.f23189f
            r0.append(r1)
            java.lang.String r1 = ", transformOrigin="
            r0.append(r1)
            long r1 = r4.f23190g
            java.lang.String r1 = V0.l0.d(r1)
            r0.append(r1)
            java.lang.String r1 = ", shape="
            r0.append(r1)
            V0.f0 r1 = r4.f23191h
            r0.append(r1)
            java.lang.String r1 = ", clip="
            r0.append(r1)
            boolean r1 = r4.f23192j
            r0.append(r1)
            java.lang.String r1 = ", renderEffect=null, ambientShadowColor="
            r0.append(r1)
            long r1 = r4.f23193k
            java.lang.String r3 = ", spotShadowColor="
            G4.C1135c.f(r1, r3, r0)
            long r1 = r4.l
            java.lang.String r1 = V0.C2558y.i(r1)
            r0.append(r1)
            java.lang.String r1 = ", compositingStrategy="
            r0.append(r1)
            java.lang.StringBuilder r1 = new java.lang.StringBuilder
            java.lang.String r2 = "CompositingStrategy(value="
            r1.<init>(r2)
            int r2 = r4.f23194x
            r1.append(r2)
            r2 = 41
            r1.append(r2)
            java.lang.String r1 = r1.toString()
            r0.append(r1)
            java.lang.String r1 = ", blendMode="
            r0.append(r1)
            int r4 = r4.f23195y
            java.lang.String r4 = V0.C2551q.b(r4)
            r0.append(r4)
            java.lang.String r4 = ", colorFilter=null)"
            r0.append(r4)
            java.lang.String r4 = r0.toString()
            return r4
    }
}
