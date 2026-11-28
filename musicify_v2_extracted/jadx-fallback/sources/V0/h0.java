package V0;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final class h0 extends O0.i.c implements p291o1.B, p291o1.G0 {

    /* JADX INFO: renamed from: L, reason: collision with root package name */
    public float f23257L;

    /* JADX INFO: renamed from: M, reason: collision with root package name */
    public float f23258M;

    /* JADX INFO: renamed from: Q, reason: collision with root package name */
    public float f23259Q;

    /* JADX INFO: renamed from: T, reason: collision with root package name */
    public float f23260T;

    /* JADX INFO: renamed from: U, reason: collision with root package name */
    public float f23261U;

    /* JADX INFO: renamed from: V, reason: collision with root package name */
    public float f23262V;

    /* JADX INFO: renamed from: W, reason: collision with root package name */
    public long f23263W;

    /* JADX INFO: renamed from: X, reason: collision with root package name */
    public V0.f0 f23264X;

    /* JADX INFO: renamed from: Y, reason: collision with root package name */
    public boolean f23265Y;

    /* JADX INFO: renamed from: Z, reason: collision with root package name */
    public long f23266Z;

    /* JADX INFO: renamed from: a0, reason: collision with root package name */
    public long f23267a0;

    /* JADX INFO: renamed from: b0, reason: collision with root package name */
    public int f23268b0;

    /* JADX INFO: renamed from: c0, reason: collision with root package name */
    public int f23269c0;

    /* JADX INFO: renamed from: d0, reason: collision with root package name */
    public V0.g0 f23270d0;

    /* JADX INFO: compiled from: MusicApp */
    public static final class a extends kotlin.jvm.internal.n implements p308oi.l<m1.y0.a, kotlin.Unit> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final /* synthetic */ p252m1.y0 f23271a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public final /* synthetic */ V0.h0 f23272b;

        public a(p252m1.y0 r1, V0.h0 r2) {
                r0 = this;
                r0.f23271a = r1
                r0.f23272b = r2
                r1 = 1
                r0.<init>(r1)
                return
        }

        @Override // p308oi.l
        public final kotlin.Unit invoke(m1.y0.a r7) {
                r6 = this;
                r0 = r7
                m1.y0$a r0 = (m1.y0.a) r0
                V0.h0 r7 = r6.f23272b
                V0.g0 r4 = r7.f23270d0
                m1.y0 r1 = r6.f23271a
                r2 = 0
                r5 = 4
                r3 = 0
                m1.y0.a.p(r0, r1, r2, r3, r4, r5)
                kotlin.Unit r6 = kotlin.Unit.f62964a
                return r6
        }
    }

    @Override // p291o1.G0
    public final void I0(p447w1.L r2) {
            r1 = this;
            boolean r0 = r1.f23265Y
            if (r0 != 0) goto L5
            return
        L5:
            V0.f0 r1 = r1.f23264X
            p447w1.H.o(r2, r1)
            return
    }

    @Override // O0.i.c
    public final boolean g2() {
            r0 = this;
            r0 = 0
            return r0
    }

    @Override // p291o1.B
    public final p252m1.InterfaceC5436b0 o(p252m1.InterfaceC5440d0 r2, p252m1.Z r3, long r4) {
            r1 = this;
            m1.y0 r3 = r3.z(r4)
            int r4 = r3.f65019a
            int r5 = r3.f65020b
            V0.h0$a r0 = new V0.h0$a
            r0.<init>(r3, r1)
            bi.y r1 = p042bi.y.f36259a
            m1.b0 r1 = r2.G0(r4, r5, r1, r0)
            return r1
    }

    public final java.lang.String toString() {
            r4 = this;
            java.lang.StringBuilder r0 = new java.lang.StringBuilder
            java.lang.String r1 = "SimpleGraphicsLayerModifier(scaleX="
            r0.<init>(r1)
            float r1 = r4.f23257L
            r0.append(r1)
            java.lang.String r1 = ", scaleY="
            r0.append(r1)
            float r1 = r4.f23258M
            r0.append(r1)
            java.lang.String r1 = ", alpha = "
            r0.append(r1)
            float r1 = r4.f23259Q
            r0.append(r1)
            java.lang.String r1 = ", translationX=0.0, translationY=0.0, shadowElevation="
            r0.append(r1)
            float r1 = r4.f23260T
            r0.append(r1)
            java.lang.String r1 = ", rotationX=0.0, rotationY=0.0, rotationZ="
            r0.append(r1)
            float r1 = r4.f23261U
            r0.append(r1)
            java.lang.String r1 = ", cameraDistance="
            r0.append(r1)
            float r1 = r4.f23262V
            r0.append(r1)
            java.lang.String r1 = ", transformOrigin="
            r0.append(r1)
            long r1 = r4.f23263W
            java.lang.String r1 = V0.l0.d(r1)
            r0.append(r1)
            java.lang.String r1 = ", shape="
            r0.append(r1)
            V0.f0 r1 = r4.f23264X
            r0.append(r1)
            java.lang.String r1 = ", clip="
            r0.append(r1)
            boolean r1 = r4.f23265Y
            r0.append(r1)
            java.lang.String r1 = ", renderEffect=null, ambientShadowColor="
            r0.append(r1)
            long r1 = r4.f23266Z
            java.lang.String r3 = ", spotShadowColor="
            G4.C1135c.f(r1, r3, r0)
            long r1 = r4.f23267a0
            java.lang.String r3 = ", compositingStrategy="
            G4.C1135c.f(r1, r3, r0)
            int r1 = r4.f23268b0
            java.lang.StringBuilder r2 = new java.lang.StringBuilder
            java.lang.String r3 = "CompositingStrategy(value="
            r2.<init>(r3)
            r2.append(r1)
            r1 = 41
            r2.append(r1)
            java.lang.String r1 = r2.toString()
            r0.append(r1)
            java.lang.String r1 = ", blendMode="
            r0.append(r1)
            int r4 = r4.f23269c0
            java.lang.String r4 = V0.C2551q.b(r4)
            r0.append(r4)
            java.lang.String r4 = ", colorFilter=null)"
            r0.append(r4)
            java.lang.String r4 = r0.toString()
            return r4
    }

    @Override // p291o1.G0
    public final boolean w() {
            r0 = this;
            r0 = 0
            return r0
    }
}
