package p312p1;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final class A0 implements p291o1.p0 {

    /* JADX INFO: renamed from: H, reason: collision with root package name */
    public int f67747H;

    /* JADX INFO: renamed from: L, reason: collision with root package name */
    public long f67748L;

    /* JADX INFO: renamed from: M, reason: collision with root package name */
    public V0.U f67749M;

    /* JADX INFO: renamed from: Q, reason: collision with root package name */
    public boolean f67750Q;

    /* JADX INFO: renamed from: T, reason: collision with root package name */
    public boolean f67751T;

    /* JADX INFO: renamed from: U, reason: collision with root package name */
    public boolean f67752U;

    /* JADX INFO: renamed from: V, reason: collision with root package name */
    public boolean f67753V;

    /* JADX INFO: renamed from: W, reason: collision with root package name */
    public final p312p1.C5696z0 f67754W;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public Y0.e f67755a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final V0.I f67756b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final androidx.compose.ui.platform.a f67757c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public p308oi.p<? super V0.InterfaceC2557x, ? super Y0.e, kotlin.Unit> f67758d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public p291o1.AbstractC5558d0.f f67759e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public long f67760f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public boolean f67761g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final float[] f67762h;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public float[] f67763j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public boolean f67764k;
    public O1.c l;

    /* JADX INFO: renamed from: x, reason: collision with root package name */
    public O1.n f67765x;

    /* JADX INFO: renamed from: y, reason: collision with root package name */
    public final X0.a f67766y;

    public A0(Y0.e r3, V0.I r4, androidx.compose.ui.platform.a r5, p308oi.p r6, p291o1.AbstractC5558d0.f r7) {
            r2 = this;
            r2.<init>()
            r2.f67755a = r3
            r2.f67756b = r4
            r2.f67757c = r5
            r2.f67758d = r6
            r2.f67759e = r7
            r3 = 2147483647(0x7fffffff, float:NaN)
            long r3 = (long) r3
            r5 = 32
            long r5 = r3 << r5
            r0 = 4294967295(0xffffffff, double:2.1219957905E-314)
            long r3 = r3 & r0
            long r3 = r3 | r5
            r2.f67760f = r3
            float[] r3 = V0.T.a()
            r2.f67762h = r3
            O1.d r3 = p133g1.c.b()
            r2.l = r3
            O1.n r3 = O1.n.Ltr
            r2.f67765x = r3
            X0.a r3 = new X0.a
            r3.<init>()
            r2.f67766y = r3
            long r3 = V0.l0.f23288b
            r2.f67748L = r3
            r3 = 1
            r2.f67752U = r3
            p1.z0 r3 = new p1.z0
            r3.<init>(r2)
            r2.f67754W = r3
            return
    }

    @Override // p291o1.p0
    public final void a(float[] r1) {
            r0 = this;
            float[] r0 = r0.m()
            V0.T.e(r1, r0)
            return
    }

    @Override // p291o1.p0
    public final void b(U0.b r1, boolean r2) {
            r0 = this;
            if (r2 == 0) goto L7
            float[] r2 = r0.l()
            goto Lb
        L7:
            float[] r2 = r0.m()
        Lb:
            boolean r0 = r0.f67752U
            if (r0 != 0) goto L1e
            if (r2 != 0) goto L1b
            r0 = 0
            r1.f21739a = r0
            r1.f21740b = r0
            r1.f21741c = r0
            r1.f21742d = r0
            return
        L1b:
            V0.T.c(r2, r1)
        L1e:
            return
    }

    @Override // p291o1.p0
    public final long c(long r1, boolean r3) {
            r0 = this;
            if (r3 == 0) goto Le
            float[] r3 = r0.l()
            if (r3 != 0) goto L12
            r0 = 9187343241974906880(0x7f8000007f800000, double:1.404448428688076E306)
            return r0
        Le:
            float[] r3 = r0.m()
        L12:
            boolean r0 = r0.f67752U
            if (r0 == 0) goto L17
            return r1
        L17:
            long r0 = V0.T.b(r1, r3)
            return r0
    }

    @Override // p291o1.p0
    public final void d(long r3) {
            r2 = this;
            long r0 = r2.f67760f
            boolean r0 = O1.l.b(r3, r0)
            if (r0 != 0) goto L2a
            androidx.compose.ui.platform.a r0 = r2.f67757c
            boolean r1 = r0.f30079x
            if (r1 == 0) goto L13
            r1 = -1065353216(0xffffffffc0800000, float:-4.0)
            r0.R(r1)
        L13:
            r2.f67760f = r3
            boolean r3 = r2.f67764k
            if (r3 != 0) goto L2a
            boolean r3 = r2.f67761g
            if (r3 != 0) goto L2a
            r0.invalidate()
            boolean r3 = r2.f67764k
            r4 = 1
            if (r4 == r3) goto L2a
            r2.f67764k = r4
            r0.A(r2, r4)
        L2a:
            return
    }

    @Override // p291o1.p0
    public final void destroy() {
            r4 = this;
            r0 = 0
            r4.f67758d = r0
            r4.f67759e = r0
            r0 = 1
            r4.f67761g = r0
            boolean r0 = r4.f67764k
            androidx.compose.ui.platform.a r1 = r4.f67757c
            if (r0 == 0) goto L14
            r0 = 0
            r4.f67764k = r0
            r1.A(r4, r0)
        L14:
            V0.I r0 = r4.f67756b
            if (r0 == 0) goto L43
            Y0.e r2 = r4.f67755a
            r0.a(r2)
        L1d:
            Qg.b r0 = r1.f30032X0
            java.lang.Object r2 = r0.f15829b
            java.lang.ref.ReferenceQueue r2 = (java.lang.ref.ReferenceQueue) r2
            java.lang.ref.Reference r2 = r2.poll()
            java.lang.Object r3 = r0.f15828a
            B0.c r3 = (B0.c) r3
            if (r2 == 0) goto L30
            r3.s(r2)
        L30:
            if (r2 != 0) goto L1d
            java.lang.ref.WeakReference r2 = new java.lang.ref.WeakReference
            java.lang.Object r0 = r0.f15829b
            java.lang.ref.ReferenceQueue r0 = (java.lang.ref.ReferenceQueue) r0
            r2.<init>(r4, r0)
            r3.e(r2)
            F.H<o1.p0> r0 = r1.f30059i0
            r0.k(r4)
        L43:
            return
    }

    @Override // p291o1.p0
    public final void e(V0.c0 r15) {
            r14 = this;
            int r0 = r15.f23229a
            int r1 = r14.f67747H
            r0 = r0 | r1
            O1.n r1 = r15.f23225V
            r14.f67765x = r1
            O1.c r1 = r15.f23224U
            r14.l = r1
            r1 = r0 & 4096(0x1000, float:5.74E-42)
            if (r1 == 0) goto L15
            long r2 = r15.f23219H
            r14.f67748L = r2
        L15:
            r2 = r0 & 1
            if (r2 == 0) goto L2d
            Y0.e r2 = r14.f67755a
            float r3 = r15.f23230b
            Y0.h r2 = r2.f26542a
            float r4 = r2.f26575j
            int r4 = (r4 > r3 ? 1 : (r4 == r3 ? 0 : -1))
            if (r4 != 0) goto L26
            goto L2d
        L26:
            r2.f26575j = r3
            android.graphics.RenderNode r2 = r2.f26568c
            r2.setScaleX(r3)
        L2d:
            r2 = r0 & 2
            if (r2 == 0) goto L45
            Y0.e r2 = r14.f67755a
            float r3 = r15.f23231c
            Y0.h r2 = r2.f26542a
            float r4 = r2.f26576k
            int r4 = (r4 > r3 ? 1 : (r4 == r3 ? 0 : -1))
            if (r4 != 0) goto L3e
            goto L45
        L3e:
            r2.f26576k = r3
            android.graphics.RenderNode r2 = r2.f26568c
            r2.setScaleY(r3)
        L45:
            r2 = r0 & 4
            if (r2 == 0) goto L50
            Y0.e r2 = r14.f67755a
            float r3 = r15.f23232d
            r2.h(r3)
        L50:
            r2 = r0 & 8
            if (r2 == 0) goto L68
            Y0.e r2 = r14.f67755a
            float r3 = r15.f23233e
            Y0.h r2 = r2.f26542a
            float r4 = r2.l
            int r4 = (r4 > r3 ? 1 : (r4 == r3 ? 0 : -1))
            if (r4 != 0) goto L61
            goto L68
        L61:
            r2.l = r3
            android.graphics.RenderNode r2 = r2.f26568c
            r2.setTranslationX(r3)
        L68:
            r2 = r0 & 16
            if (r2 == 0) goto L80
            Y0.e r2 = r14.f67755a
            float r3 = r15.f23234f
            Y0.h r2 = r2.f26542a
            float r4 = r2.f26577m
            int r4 = (r4 > r3 ? 1 : (r4 == r3 ? 0 : -1))
            if (r4 != 0) goto L79
            goto L80
        L79:
            r2.f26577m = r3
            android.graphics.RenderNode r2 = r2.f26568c
            r2.setTranslationY(r3)
        L80:
            r2 = r0 & 32
            r3 = 0
            r4 = 1
            if (r2 == 0) goto Lb0
            Y0.e r2 = r14.f67755a
            float r5 = r15.f23235g
            Y0.h r6 = r2.f26542a
            float r7 = r6.f26578n
            int r7 = (r7 > r5 ? 1 : (r7 == r5 ? 0 : -1))
            if (r7 != 0) goto L93
            goto L9f
        L93:
            r6.f26578n = r5
            android.graphics.RenderNode r6 = r6.f26568c
            r6.setElevation(r5)
            r2.f26548g = r4
            r2.a()
        L9f:
            float r2 = r15.f23235g
            int r2 = (r2 > r3 ? 1 : (r2 == r3 ? 0 : -1))
            if (r2 <= 0) goto Lb0
            boolean r2 = r14.f67753V
            if (r2 != 0) goto Lb0
            o1.d0$f r2 = r14.f67759e
            if (r2 == 0) goto Lb0
            r2.invoke()
        Lb0:
            r2 = r0 & 64
            if (r2 == 0) goto Lcd
            Y0.e r2 = r14.f67755a
            long r5 = r15.f23236h
            Y0.h r2 = r2.f26542a
            long r7 = r2.f26579o
            boolean r7 = V0.C2558y.c(r5, r7)
            if (r7 != 0) goto Lcd
            r2.f26579o = r5
            android.graphics.RenderNode r2 = r2.f26568c
            int r5 = F3.m.L(r5)
            r2.setAmbientShadowColor(r5)
        Lcd:
            r2 = r0 & 128(0x80, float:1.8E-43)
            if (r2 == 0) goto Lea
            Y0.e r2 = r14.f67755a
            long r5 = r15.f23237j
            Y0.h r2 = r2.f26542a
            long r7 = r2.f26580p
            boolean r7 = V0.C2558y.c(r5, r7)
            if (r7 != 0) goto Lea
            r2.f26580p = r5
            android.graphics.RenderNode r2 = r2.f26568c
            int r5 = F3.m.L(r5)
            r2.setSpotShadowColor(r5)
        Lea:
            r2 = r0 & 1024(0x400, float:1.435E-42)
            if (r2 == 0) goto L102
            Y0.e r2 = r14.f67755a
            float r5 = r15.f23239x
            Y0.h r2 = r2.f26542a
            float r6 = r2.f26583s
            int r6 = (r6 > r5 ? 1 : (r6 == r5 ? 0 : -1))
            if (r6 != 0) goto Lfb
            goto L102
        Lfb:
            r2.f26583s = r5
            android.graphics.RenderNode r2 = r2.f26568c
            r2.setRotationZ(r5)
        L102:
            r2 = r0 & 256(0x100, float:3.59E-43)
            if (r2 == 0) goto L11a
            Y0.e r2 = r14.f67755a
            float r5 = r15.f23238k
            Y0.h r2 = r2.f26542a
            float r6 = r2.f26581q
            int r6 = (r6 > r5 ? 1 : (r6 == r5 ? 0 : -1))
            if (r6 != 0) goto L113
            goto L11a
        L113:
            r2.f26581q = r5
            android.graphics.RenderNode r2 = r2.f26568c
            r2.setRotationX(r5)
        L11a:
            r2 = r0 & 512(0x200, float:7.17E-43)
            if (r2 == 0) goto L132
            Y0.e r2 = r14.f67755a
            float r5 = r15.l
            Y0.h r2 = r2.f26542a
            float r6 = r2.f26582r
            int r6 = (r6 > r5 ? 1 : (r6 == r5 ? 0 : -1))
            if (r6 != 0) goto L12b
            goto L132
        L12b:
            r2.f26582r = r5
            android.graphics.RenderNode r2 = r2.f26568c
            r2.setRotationY(r5)
        L132:
            r2 = r0 & 2048(0x800, float:2.87E-42)
            if (r2 == 0) goto L14a
            Y0.e r2 = r14.f67755a
            float r5 = r15.f23240y
            Y0.h r2 = r2.f26542a
            float r6 = r2.f26584t
            int r6 = (r6 > r5 ? 1 : (r6 == r5 ? 0 : -1))
            if (r6 != 0) goto L143
            goto L14a
        L143:
            r2.f26584t = r5
            android.graphics.RenderNode r2 = r2.f26568c
            r2.setCameraDistance(r5)
        L14a:
            if (r1 == 0) goto L1cd
            long r1 = r14.f67748L
            long r5 = V0.l0.f23288b
            boolean r1 = V0.l0.a(r1, r5)
            r5 = 9205357640488583168(0x7fc000007fc00000, double:2.247117487993712E307)
            if (r1 == 0) goto L16f
            Y0.e r1 = r14.f67755a
            long r7 = r1.f26562v
            boolean r2 = U0.c.b(r7, r5)
            if (r2 != 0) goto L1cd
            r1.f26562v = r5
            Y0.h r1 = r1.f26542a
            android.graphics.RenderNode r1 = r1.f26568c
            r1.resetPivot()
            goto L1cd
        L16f:
            Y0.e r1 = r14.f67755a
            long r7 = r14.f67748L
            float r2 = V0.l0.b(r7)
            long r7 = r14.f67760f
            r9 = 32
            long r7 = r7 >> r9
            int r7 = (int) r7
            float r7 = (float) r7
            float r2 = r2 * r7
            long r7 = r14.f67748L
            float r7 = V0.l0.c(r7)
            long r10 = r14.f67760f
            r12 = 4294967295(0xffffffff, double:2.1219957905E-314)
            long r10 = r10 & r12
            int r8 = (int) r10
            float r8 = (float) r8
            float r7 = r7 * r8
            int r2 = java.lang.Float.floatToRawIntBits(r2)
            long r10 = (long) r2
            int r2 = java.lang.Float.floatToRawIntBits(r7)
            long r7 = (long) r2
            long r10 = r10 << r9
            long r7 = r7 & r12
            long r7 = r7 | r10
            long r10 = r1.f26562v
            boolean r2 = U0.c.b(r10, r7)
            if (r2 != 0) goto L1cd
            r1.f26562v = r7
            Y0.h r1 = r1.f26542a
            r10 = 9223372034707292159(0x7fffffff7fffffff, double:NaN)
            long r10 = r10 & r7
            int r2 = (r10 > r5 ? 1 : (r10 == r5 ? 0 : -1))
            android.graphics.RenderNode r1 = r1.f26568c
            if (r2 != 0) goto L1b9
            r1.resetPivot()
            goto L1cd
        L1b9:
            long r5 = r7 >> r9
            int r2 = (int) r5
            float r2 = java.lang.Float.intBitsToFloat(r2)
            r1.setPivotX(r2)
            long r5 = r7 & r12
            int r2 = (int) r5
            float r2 = java.lang.Float.intBitsToFloat(r2)
            r1.setPivotY(r2)
        L1cd:
            r1 = r0 & 16384(0x4000, float:2.2959E-41)
            if (r1 == 0) goto L1d8
            Y0.e r1 = r14.f67755a
            boolean r2 = r15.f23221M
            r1.i(r2)
        L1d8:
            r1 = 131072(0x20000, float:1.83671E-40)
            r1 = r1 & r0
            if (r1 == 0) goto L1e4
            Y0.e r1 = r14.f67755a
            V0.b0 r2 = r15.f23226W
            r1.j(r2)
        L1e4:
            r1 = 262144(0x40000, float:3.67342E-40)
            r1 = r1 & r0
            if (r1 == 0) goto L1ed
            Y0.e r1 = r14.f67755a
            Y0.h r1 = r1.f26542a
        L1ed:
            r1 = 524288(0x80000, float:7.34684E-40)
            r1 = r1 & r0
            if (r1 == 0) goto L214
            Y0.e r1 = r14.f67755a
            int r2 = r15.f23227X
            Y0.h r1 = r1.f26542a
            int r5 = r1.f26574i
            if (r5 != r2) goto L1fd
            goto L214
        L1fd:
            r1.f26574i = r2
            android.graphics.Paint r5 = r1.f26570e
            if (r5 != 0) goto L20a
            android.graphics.Paint r5 = new android.graphics.Paint
            r5.<init>()
            r1.f26570e = r5
        L20a:
            android.graphics.BlendMode r2 = V0.C2535a.a(r2)
            r5.setBlendMode(r2)
            r1.f()
        L214:
            r1 = 32768(0x8000, float:4.5918E-41)
            r1 = r1 & r0
            r2 = 0
            if (r1 == 0) goto L23f
            Y0.e r1 = r14.f67755a
            int r5 = r15.f23222Q
            if (r5 != 0) goto L223
            r6 = r2
            goto L22a
        L223:
            if (r5 != r4) goto L227
            r6 = r4
            goto L22a
        L227:
            r6 = 2
            if (r5 != r6) goto L237
        L22a:
            Y0.h r1 = r1.f26542a
            int r5 = r1.f26588y
            if (r5 != r6) goto L231
            goto L23f
        L231:
            r1.f26588y = r6
            r1.f()
            goto L23f
        L237:
            java.lang.IllegalStateException r14 = new java.lang.IllegalStateException
            java.lang.String r15 = "Not supported composition strategy"
            r14.<init>(r15)
            throw r14
        L23f:
            r1 = r0 & 7963(0x1f1b, float:1.1159E-41)
            if (r1 == 0) goto L247
            r14.f67750Q = r4
            r14.f67751T = r4
        L247:
            V0.U r1 = r14.f67749M
            V0.U r5 = r15.f23228Y
            boolean r1 = kotlin.jvm.internal.l.c(r1, r5)
            if (r1 != 0) goto L26f
            V0.U r1 = r15.f23228Y
            r14.f67749M = r1
            if (r1 != 0) goto L258
            goto L270
        L258:
            Y0.e r2 = r14.f67755a
            Y0.g.b(r2, r1)
            boolean r1 = r1 instanceof V0.U.a
            if (r1 == 0) goto L270
            int r1 = android.os.Build.VERSION.SDK_INT
            r2 = 33
            if (r1 >= r2) goto L270
            o1.d0$f r1 = r14.f67759e
            if (r1 == 0) goto L270
            r1.invoke()
            goto L270
        L26f:
            r4 = r2
        L270:
            int r15 = r15.f23229a
            r14.f67747H = r15
            if (r0 != 0) goto L278
            if (r4 == 0) goto L28a
        L278:
            androidx.compose.ui.platform.a r14 = r14.f67757c
            android.view.ViewParent r15 = r14.getParent()
            if (r15 == 0) goto L283
            r15.onDescendantInvalidated(r14, r14)
        L283:
            boolean r15 = r14.f30079x
            if (r15 == 0) goto L28a
            r14.R(r3)
        L28a:
            return
    }

    @Override // p291o1.p0
    public final void f(V0.InterfaceC2557x r3, Y0.e r4) {
            r2 = this;
            r2.k()
            Y0.e r0 = r2.f67755a
            Y0.h r0 = r0.f26542a
            float r0 = r0.f26578n
            r1 = 0
            int r0 = (r0 > r1 ? 1 : (r0 == r1 ? 0 : -1))
            if (r0 <= 0) goto L10
            r0 = 1
            goto L11
        L10:
            r0 = 0
        L11:
            r2.f67753V = r0
            X0.a r0 = r2.f67766y
            X0.a$b r1 = r0.f25367b
            r1.e(r3)
            r1.f25375b = r4
            Y0.e r2 = r2.f67755a
            Y0.g.a(r0, r2)
            return
    }

    @Override // p291o1.p0
    public final boolean g(long r22) {
            r21 = this;
            r0 = 32
            long r0 = r22 >> r0
            int r0 = (int) r0
            float r1 = java.lang.Float.intBitsToFloat(r0)
            r2 = 4294967295(0xffffffff, double:2.1219957905E-314)
            long r2 = r22 & r2
            int r0 = (int) r2
            float r2 = java.lang.Float.intBitsToFloat(r0)
            r0 = r21
            Y0.e r0 = r0.f67755a
            boolean r3 = r0.w
            if (r3 == 0) goto L17f
            V0.U r0 = r0.e()
            boolean r3 = r0 instanceof V0.U.b
            if (r3 == 0) goto L43
            V0.U$b r0 = (V0.U.b) r0
            U0.d r0 = r0.f23206a
            float r3 = r0.f21745a
            int r3 = (r3 > r1 ? 1 : (r3 == r1 ? 0 : -1))
            if (r3 > 0) goto L16a
            float r3 = r0.f21747c
            int r1 = (r1 > r3 ? 1 : (r1 == r3 ? 0 : -1))
            if (r1 >= 0) goto L16a
            float r1 = r0.f21746b
            int r1 = (r1 > r2 ? 1 : (r1 == r2 ? 0 : -1))
            if (r1 > 0) goto L16a
            float r0 = r0.f21748d
            int r0 = (r2 > r0 ? 1 : (r2 == r0 ? 0 : -1))
            if (r0 >= 0) goto L16a
            goto L158
        L43:
            boolean r3 = r0 instanceof V0.U.c
            if (r3 == 0) goto L16c
            V0.U$c r0 = (V0.U.c) r0
            U0.e r0 = r0.f23207a
            float r3 = r0.f21749a
            int r3 = (r1 > r3 ? 1 : (r1 == r3 ? 0 : -1))
            if (r3 < 0) goto L16a
            float r3 = r0.f21751c
            int r4 = (r1 > r3 ? 1 : (r1 == r3 ? 0 : -1))
            if (r4 >= 0) goto L16a
            float r4 = r0.f21750b
            int r5 = (r2 > r4 ? 1 : (r2 == r4 ? 0 : -1))
            if (r5 < 0) goto L16a
            float r5 = r0.f21752d
            int r6 = (r2 > r5 ? 1 : (r2 == r5 ? 0 : -1))
            if (r6 < 0) goto L65
            goto L16a
        L65:
            long r6 = r0.f21753e
            r8 = 32
            long r9 = r6 >> r8
            int r9 = (int) r9
            float r10 = java.lang.Float.intBitsToFloat(r9)
            long r11 = r0.f21754f
            long r13 = r11 >> r8
            int r13 = (int) r13
            float r14 = java.lang.Float.intBitsToFloat(r13)
            float r14 = r14 + r10
            float r10 = r0.b()
            int r10 = (r14 > r10 ? 1 : (r14 == r10 ? 0 : -1))
            if (r10 > 0) goto L15e
            long r14 = r0.f21756h
            r21 = r8
            r10 = r9
            long r8 = r14 >> r21
            int r8 = (int) r8
            float r9 = java.lang.Float.intBitsToFloat(r8)
            r16 = r1
            r22 = r2
            long r1 = r0.f21755g
            r17 = r1
            long r1 = r17 >> r21
            int r1 = (int) r1
            float r2 = java.lang.Float.intBitsToFloat(r1)
            float r2 = r2 + r9
            float r9 = r0.b()
            int r2 = (r2 > r9 ? 1 : (r2 == r9 ? 0 : -1))
            if (r2 > 0) goto L15a
            r19 = 4294967295(0xffffffff, double:2.1219957905E-314)
            long r6 = r6 & r19
            int r2 = (int) r6
            float r6 = java.lang.Float.intBitsToFloat(r2)
            long r14 = r14 & r19
            int r7 = (int) r14
            float r9 = java.lang.Float.intBitsToFloat(r7)
            float r9 = r9 + r6
            float r6 = r0.a()
            int r6 = (r9 > r6 ? 1 : (r9 == r6 ? 0 : -1))
            if (r6 > 0) goto L15a
            long r11 = r11 & r19
            int r6 = (int) r11
            float r9 = java.lang.Float.intBitsToFloat(r6)
            long r11 = r17 & r19
            int r11 = (int) r11
            float r12 = java.lang.Float.intBitsToFloat(r11)
            float r12 = r12 + r9
            float r9 = r0.a()
            int r9 = (r12 > r9 ? 1 : (r12 == r9 ? 0 : -1))
            if (r9 > 0) goto L15a
            float r9 = java.lang.Float.intBitsToFloat(r10)
            float r10 = r0.f21749a
            float r9 = r9 + r10
            float r2 = java.lang.Float.intBitsToFloat(r2)
            float r2 = r2 + r4
            float r12 = java.lang.Float.intBitsToFloat(r13)
            float r12 = r3 - r12
            float r6 = java.lang.Float.intBitsToFloat(r6)
            float r4 = r4 + r6
            float r1 = java.lang.Float.intBitsToFloat(r1)
            float r3 = r3 - r1
            float r1 = java.lang.Float.intBitsToFloat(r11)
            float r1 = r5 - r1
            float r6 = java.lang.Float.intBitsToFloat(r7)
            float r5 = r5 - r6
            float r6 = java.lang.Float.intBitsToFloat(r8)
            float r6 = r6 + r10
            int r7 = (r16 > r9 ? 1 : (r16 == r9 ? 0 : -1))
            if (r7 >= 0) goto L11b
            int r7 = (r22 > r2 ? 1 : (r22 == r2 ? 0 : -1))
            if (r7 >= 0) goto L11b
            long r5 = r0.f21753e
            r4 = r2
            r3 = r9
            r1 = r16
            r2 = r22
            boolean r0 = p312p1.Z0.b(r1, r2, r3, r4, r5)
            goto L178
        L11b:
            r2 = r22
            int r7 = (r16 > r6 ? 1 : (r16 == r6 ? 0 : -1))
            if (r7 >= 0) goto L130
            int r7 = (r2 > r5 ? 1 : (r2 == r5 ? 0 : -1))
            if (r7 <= 0) goto L130
            r4 = r5
            r3 = r6
            long r5 = r0.f21756h
            r1 = r16
            boolean r0 = p312p1.Z0.b(r1, r2, r3, r4, r5)
            goto L178
        L130:
            r5 = r3
            r6 = r4
            int r3 = (r16 > r12 ? 1 : (r16 == r12 ? 0 : -1))
            if (r3 <= 0) goto L145
            int r3 = (r2 > r6 ? 1 : (r2 == r6 ? 0 : -1))
            if (r3 >= 0) goto L145
            r4 = r6
            long r5 = r0.f21754f
            r3 = r12
            r1 = r16
            boolean r0 = p312p1.Z0.b(r1, r2, r3, r4, r5)
            goto L178
        L145:
            int r3 = (r16 > r5 ? 1 : (r16 == r5 ? 0 : -1))
            if (r3 <= 0) goto L158
            int r3 = (r2 > r1 ? 1 : (r2 == r1 ? 0 : -1))
            if (r3 <= 0) goto L158
            r3 = r5
            long r5 = r0.f21755g
            r4 = r1
            r1 = r16
            boolean r0 = p312p1.Z0.b(r1, r2, r3, r4, r5)
            goto L178
        L158:
            r0 = 1
            goto L178
        L15a:
            r2 = r22
            r1 = r16
        L15e:
            V0.k r3 = V0.C2547m.a()
            V0.X.F(r3, r0)
            boolean r0 = p312p1.Z0.a(r3, r1, r2)
            goto L178
        L16a:
            r0 = 0
            goto L178
        L16c:
            boolean r3 = r0 instanceof V0.U.a
            if (r3 == 0) goto L179
            V0.U$a r0 = (V0.U.a) r0
            V0.k r0 = r0.f23205a
            boolean r0 = p312p1.Z0.a(r0, r1, r2)
        L178:
            return r0
        L179:
            ai.n r0 = new ai.n
            r0.<init>()
            throw r0
        L17f:
            r0 = 1
            return r0
    }

    @Override // p291o1.p0
    /* JADX INFO: renamed from: getUnderlyingMatrix-sQKQjiQ */
    public final float[] mo570getUnderlyingMatrixsQKQjiQ() {
            r0 = this;
            float[] r0 = r0.m()
            return r0
    }

    @Override // p291o1.p0
    public final void h(p308oi.p r6, p291o1.AbstractC5558d0.f r7) {
            r5 = this;
            V0.I r0 = r5.f67756b
            if (r0 == 0) goto L4c
            Y0.e r1 = r5.f67755a
            boolean r1 = r1.f26559s
            if (r1 != 0) goto Lf
            java.lang.String r1 = "layer should have been released before reuse"
            p234l1.a.a(r1)
        Lf:
            Y0.e r0 = r0.c()
            r5.f67755a = r0
            r0 = 0
            r5.f67761g = r0
            r5.f67758d = r6
            r5.f67759e = r7
            r5.f67750Q = r0
            r5.f67751T = r0
            r6 = 1
            r5.f67752U = r6
            float[] r6 = r5.f67762h
            V0.T.d(r6)
            float[] r6 = r5.f67763j
            if (r6 == 0) goto L2f
            V0.T.d(r6)
        L2f:
            long r6 = V0.l0.f23288b
            r5.f67748L = r6
            r5.f67753V = r0
            r6 = 2147483647(0x7fffffff, float:NaN)
            long r6 = (long) r6
            r1 = 32
            long r1 = r6 << r1
            r3 = 4294967295(0xffffffff, double:2.1219957905E-314)
            long r6 = r6 & r3
            long r6 = r6 | r1
            r5.f67760f = r6
            r6 = 0
            r5.f67749M = r6
            r5.f67747H = r0
            return
        L4c:
            java.lang.String r5 = "currently reuse is only supported when we manage the layer lifecycle"
            ai.h r5 = J3.C1336f.a(r5)
            throw r5
    }

    @Override // p291o1.p0
    public final void i(float[] r1) {
            r0 = this;
            float[] r0 = r0.l()
            if (r0 == 0) goto L9
            V0.T.e(r1, r0)
        L9:
            return
    }

    @Override // p291o1.p0
    public final void invalidate() {
            r3 = this;
            boolean r0 = r3.f67764k
            if (r0 != 0) goto L17
            boolean r0 = r3.f67761g
            if (r0 != 0) goto L17
            androidx.compose.ui.platform.a r0 = r3.f67757c
            r0.invalidate()
            boolean r1 = r3.f67764k
            r2 = 1
            if (r2 == r1) goto L17
            r3.f67764k = r2
            r0.A(r3, r2)
        L17:
            return
    }

    @Override // p291o1.p0
    public final void j(long r10) {
            r9 = this;
            androidx.compose.ui.platform.a r0 = r9.f67757c
            boolean r1 = r0.f30079x
            if (r1 == 0) goto Lb
            r1 = -1065353216(0xffffffffc0800000, float:-4.0)
            r0.R(r1)
        Lb:
            Y0.e r9 = r9.f67755a
            long r1 = r9.f26560t
            boolean r1 = O1.j.b(r1, r10)
            if (r1 != 0) goto L39
            r9.f26560t = r10
            long r1 = r9.f26561u
            r3 = 32
            long r4 = r10 >> r3
            int r4 = (int) r4
            r5 = 4294967295(0xffffffff, double:2.1219957905E-314)
            long r10 = r10 & r5
            int r10 = (int) r10
            Y0.h r9 = r9.f26542a
            long r7 = r1 >> r3
            int r11 = (int) r7
            int r11 = r11 + r4
            long r5 = r5 & r1
            int r3 = (int) r5
            int r3 = r3 + r10
            android.graphics.RenderNode r5 = r9.f26568c
            r5.setPosition(r4, r10, r11, r3)
            long r10 = O1.m.c(r1)
            r9.f26569d = r10
        L39:
            android.view.ViewParent r9 = r0.getParent()
            if (r9 == 0) goto L42
            r9.onDescendantInvalidated(r0, r0)
        L42:
            return
    }

    @Override // p291o1.p0
    public final void k() {
            r12 = this;
            androidx.compose.ui.platform.a r0 = r12.f67757c
            boolean r1 = r0.f30079x
            boolean r1 = r12.f67764k
            if (r1 == 0) goto L97
            long r1 = r12.f67748L
            long r3 = V0.l0.f23288b
            boolean r1 = V0.l0.a(r1, r3)
            if (r1 != 0) goto L80
            Y0.e r1 = r12.f67755a
            long r1 = r1.f26561u
            long r3 = r12.f67760f
            boolean r1 = O1.l.b(r1, r3)
            if (r1 != 0) goto L80
            Y0.e r1 = r12.f67755a
            long r2 = r12.f67748L
            float r2 = V0.l0.b(r2)
            long r3 = r12.f67760f
            r5 = 32
            long r3 = r3 >> r5
            int r3 = (int) r3
            float r3 = (float) r3
            float r2 = r2 * r3
            long r3 = r12.f67748L
            float r3 = V0.l0.c(r3)
            long r6 = r12.f67760f
            r8 = 4294967295(0xffffffff, double:2.1219957905E-314)
            long r6 = r6 & r8
            int r4 = (int) r6
            float r4 = (float) r4
            float r3 = r3 * r4
            int r2 = java.lang.Float.floatToRawIntBits(r2)
            long r6 = (long) r2
            int r2 = java.lang.Float.floatToRawIntBits(r3)
            long r2 = (long) r2
            long r6 = r6 << r5
            long r2 = r2 & r8
            long r2 = r2 | r6
            long r6 = r1.f26562v
            boolean r4 = U0.c.b(r6, r2)
            if (r4 != 0) goto L80
            r1.f26562v = r2
            Y0.h r1 = r1.f26542a
            r6 = 9223372034707292159(0x7fffffff7fffffff, double:NaN)
            long r6 = r6 & r2
            r10 = 9205357640488583168(0x7fc000007fc00000, double:2.247117487993712E307)
            int r4 = (r6 > r10 ? 1 : (r6 == r10 ? 0 : -1))
            android.graphics.RenderNode r1 = r1.f26568c
            if (r4 != 0) goto L6d
            r1.resetPivot()
            goto L80
        L6d:
            long r4 = r2 >> r5
            int r4 = (int) r4
            float r4 = java.lang.Float.intBitsToFloat(r4)
            r1.setPivotX(r4)
            long r2 = r2 & r8
            int r2 = (int) r2
            float r2 = java.lang.Float.intBitsToFloat(r2)
            r1.setPivotY(r2)
        L80:
            Y0.e r3 = r12.f67755a
            O1.c r4 = r12.l
            O1.n r5 = r12.f67765x
            long r6 = r12.f67760f
            p1.z0 r8 = r12.f67754W
            r3.g(r4, r5, r6, r8)
            boolean r1 = r12.f67764k
            if (r1 == 0) goto L97
            r1 = 0
            r12.f67764k = r1
            r0.A(r12, r1)
        L97:
            return
    }

    public final float[] l() {
            r4 = this;
            float[] r0 = r4.f67763j
            if (r0 != 0) goto La
            float[] r0 = V0.T.a()
            r4.f67763j = r0
        La:
            boolean r1 = r4.f67751T
            r2 = 0
            r3 = 0
            if (r1 != 0) goto L19
            r4 = r0[r3]
            boolean r4 = java.lang.Float.isNaN(r4)
            if (r4 == 0) goto L2a
            return r2
        L19:
            r4.f67751T = r3
            float[] r1 = r4.m()
            boolean r4 = r4.f67752U
            if (r4 == 0) goto L24
            return r1
        L24:
            boolean r4 = H1.n.f(r1, r0)
            if (r4 == 0) goto L2b
        L2a:
            return r0
        L2b:
            r4 = 2143289344(0x7fc00000, float:NaN)
            r0[r3] = r4
            return r2
    }

    public final float[] m() {
            r24 = this;
            r0 = r24
            boolean r1 = r0.f67750Q
            float[] r2 = r0.f67762h
            if (r1 == 0) goto L11f
            Y0.e r1 = r0.f67755a
            long r3 = r1.f26562v
            r5 = 9223372034707292159(0x7fffffff7fffffff, double:NaN)
            long r5 = r5 & r3
            r7 = 9205357640488583168(0x7fc000007fc00000, double:2.247117487993712E307)
            int r5 = (r5 > r7 ? 1 : (r5 == r7 ? 0 : -1))
            if (r5 != 0) goto L25
            long r3 = r0.f67760f
            long r3 = O1.m.c(r3)
            long r3 = J2.a.g(r3)
        L25:
            r5 = 32
            long r5 = r3 >> r5
            int r5 = (int) r5
            float r5 = java.lang.Float.intBitsToFloat(r5)
            r6 = 4294967295(0xffffffff, double:2.1219957905E-314)
            long r3 = r3 & r6
            int r3 = (int) r3
            float r3 = java.lang.Float.intBitsToFloat(r3)
            Y0.h r1 = r1.f26542a
            float r4 = r1.l
            float r6 = r1.f26577m
            float r7 = r1.f26581q
            float r8 = r1.f26582r
            float r9 = r1.f26583s
            float r10 = r1.f26575j
            float r1 = r1.f26576k
            double r11 = (double) r7
            r13 = 4580687790476533049(0x3f91df46a2529d39, double:0.017453292519943295)
            double r11 = r11 * r13
            r15 = r13
            double r13 = java.lang.Math.sin(r11)
            float r7 = (float) r13
            double r11 = java.lang.Math.cos(r11)
            float r11 = (float) r11
            float r12 = -r7
            float r13 = r6 * r11
            r14 = 0
            float r17 = r14 * r7
            float r13 = r13 - r17
            float r6 = r6 * r7
            float r17 = r14 * r11
            float r17 = r17 + r6
            r6 = r14
            r18 = r15
            double r14 = (double) r8
            double r14 = r14 * r18
            r16 = r6
            r8 = r7
            double r6 = java.lang.Math.sin(r14)
            float r6 = (float) r6
            double r14 = java.lang.Math.cos(r14)
            float r7 = (float) r14
            float r14 = -r6
            float r15 = r8 * r6
            float r8 = r8 * r7
            float r20 = r11 * r6
            float r21 = r11 * r7
            float r22 = r4 * r7
            float r23 = r17 * r6
            float r23 = r23 + r22
            float r4 = -r4
            float r4 = r4 * r6
            float r17 = r17 * r7
            float r17 = r17 + r4
            r6 = r3
            double r3 = (double) r9
            double r3 = r3 * r18
            r18 = r3
            double r3 = java.lang.Math.sin(r18)
            float r3 = (float) r3
            r9 = r6
            r4 = r7
            double r6 = java.lang.Math.cos(r18)
            float r6 = (float) r6
            float r7 = -r3
            float r18 = r7 * r4
            float r19 = r6 * r15
            float r19 = r19 + r18
            float r4 = r4 * r6
            float r15 = r15 * r3
            float r15 = r15 + r4
            float r4 = r3 * r11
            float r11 = r11 * r6
            float r7 = r7 * r14
            float r18 = r6 * r8
            float r18 = r18 + r7
            float r6 = r6 * r14
            float r3 = r3 * r8
            float r3 = r3 + r6
            float r15 = r15 * r10
            float r4 = r4 * r10
            float r3 = r3 * r10
            float r19 = r19 * r1
            float r11 = r11 * r1
            float r18 = r18 * r1
            r1 = 1065353216(0x3f800000, float:1.0)
            float r20 = r20 * r1
            float r12 = r12 * r1
            float r21 = r21 * r1
            int r6 = r2.length
            r7 = 16
            r8 = 0
            if (r6 >= r7) goto Lcc
            goto L117
        Lcc:
            r2[r8] = r15
            r6 = 1
            r2[r6] = r4
            r6 = 2
            r2[r6] = r3
            r6 = 3
            r2[r6] = r16
            r6 = 4
            r2[r6] = r19
            r6 = 5
            r2[r6] = r11
            r6 = 6
            r2[r6] = r18
            r6 = 7
            r2[r6] = r16
            r6 = 8
            r2[r6] = r20
            r6 = 9
            r2[r6] = r12
            r6 = 10
            r2[r6] = r21
            r6 = 11
            r2[r6] = r16
            float r6 = -r5
            float r15 = r15 * r6
            float r7 = r9 * r19
            float r15 = r15 - r7
            float r15 = r15 + r23
            float r15 = r15 + r5
            r5 = 12
            r2[r5] = r15
            float r4 = r4 * r6
            float r5 = r9 * r11
            float r4 = r4 - r5
            float r4 = r4 + r13
            float r4 = r4 + r9
            r5 = 13
            r2[r5] = r4
            float r6 = r6 * r3
            float r3 = r9 * r18
            float r6 = r6 - r3
            float r6 = r6 + r17
            r3 = 14
            r2[r3] = r6
            r3 = 15
            r2[r3] = r1
        L117:
            r0.f67750Q = r8
            boolean r1 = com.apple.android.music.library3.librarypin.p.k(r2)
            r0.f67752U = r1
        L11f:
            return r2
    }
}
