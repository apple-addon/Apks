package N3;

import F3.m;
import I3.C1281b0;
import I3.C1290k;
import android.graphics.Bitmap;
import android.os.Trace;
import androidx.media3.exoplayer.image.ImageOutput;
import androidx.media3.exoplayer.k;
import com.google.android.exoplayer2.C;
import java.nio.ByteBuffer;
import java.util.ArrayDeque;
import p509z3.r;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final class f extends androidx.media3.exoplayer.a {

    /* JADX INFO: renamed from: U, reason: collision with root package name */
    public final N3.b.a f12683U;

    /* JADX INFO: renamed from: V, reason: collision with root package name */
    public final H3.f f12684V;

    /* JADX INFO: renamed from: W, reason: collision with root package name */
    public final ArrayDeque<a> f12685W;

    /* JADX INFO: renamed from: X, reason: collision with root package name */
    public boolean f12686X;

    /* JADX INFO: renamed from: Y, reason: collision with root package name */
    public boolean f12687Y;

    /* JADX INFO: renamed from: Z, reason: collision with root package name */
    public a f12688Z;

    /* JADX INFO: renamed from: a0, reason: collision with root package name */
    public long f12689a0;

    /* JADX INFO: renamed from: b0, reason: collision with root package name */
    public long f12690b0;

    /* JADX INFO: renamed from: c0, reason: collision with root package name */
    public int f12691c0;

    /* JADX INFO: renamed from: d0, reason: collision with root package name */
    public int f12692d0;

    /* JADX INFO: renamed from: e0, reason: collision with root package name */
    public r f12693e0;

    /* JADX INFO: renamed from: f0, reason: collision with root package name */
    public N3.b f12694f0;

    /* JADX INFO: renamed from: g0, reason: collision with root package name */
    public H3.f f12695g0;

    /* JADX INFO: renamed from: h0, reason: collision with root package name */
    public ImageOutput f12696h0;

    /* JADX INFO: renamed from: i0, reason: collision with root package name */
    public d f12697i0;

    /* JADX INFO: renamed from: j0, reason: collision with root package name */
    public Bitmap f12698j0;

    /* JADX INFO: renamed from: k0, reason: collision with root package name */
    public boolean f12699k0;

    /* JADX INFO: renamed from: l0, reason: collision with root package name */
    public b f12700l0;

    /* JADX INFO: renamed from: m0, reason: collision with root package name */
    public b f12701m0;

    /* JADX INFO: renamed from: n0, reason: collision with root package name */
    public int f12702n0;

    /* JADX INFO: renamed from: o0, reason: collision with root package name */
    public boolean f12703o0;

    /* JADX INFO: compiled from: MusicApp */
    public static final class a {

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public static final a f12704c = new a(C.TIME_UNSET, C.TIME_UNSET);

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final long f12705a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public final long f12706b;

        public a(long j10, long j11) {
            this.f12705a = j10;
            this.f12706b = j11;
        }
    }

    /* JADX INFO: compiled from: MusicApp */
    public static class b {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final int f12707a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public final long f12708b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public Bitmap f12709c;

        public b(int i10, long j10) {
            this.f12707a = i10;
            this.f12708b = j10;
        }
    }

    public f(N3.b.a aVar) {
        super(4);
        this.f12683U = aVar;
        this.f12696h0 = ImageOutput.f32061a;
        this.f12684V = new H3.f(0);
        this.f12688Z = a.f12704c;
        this.f12685W = new ArrayDeque<>();
        this.f12690b0 = C.TIME_UNSET;
        this.f12689a0 = C.TIME_UNSET;
        this.f12691c0 = 0;
        this.f12692d0 = 1;
    }

    /* JADX WARN: Code duplicated, block: B:19:0x002f  */
    /* JADX WARN: Code duplicated, block: B:21:0x0036  */
    /* JADX WARN: Code duplicated, block: B:23:0x004e  */
    /* JADX WARN: Code duplicated, block: B:25:0x0058  */
    /* JADX WARN: Code duplicated, block: B:27:0x005b  */
    /* JADX WARN: Code duplicated, block: B:30:0x0060  */
    /* JADX WARN: Code duplicated, block: B:32:0x0066  */
    /* JADX WARN: Code duplicated, block: B:36:0x0077  */
    /* JADX WARN: Code duplicated, block: B:38:0x0082  */
    /* JADX WARN: Code duplicated, block: B:39:0x0084  */
    /* JADX WARN: Code duplicated, block: B:41:0x0087  */
    /* JADX WARN: Code duplicated, block: B:44:0x00aa  */
    /* JADX WARN: Code duplicated, block: B:45:0x00ae  */
    /* JADX WARN: Code duplicated, block: B:47:0x00c1  */
    /* JADX WARN: Code duplicated, block: B:52:0x00d0  */
    /* JADX WARN: Code duplicated, block: B:60:0x00e1  */
    /* JADX WARN: Code duplicated, block: B:69:0x00fb  */
    /* JADX WARN: Code duplicated, block: B:75:0x0105  */
    /* JADX WARN: Code duplicated, block: B:80:0x010d  */
    /* JADX WARN: Code duplicated, block: B:83:0x011e  */
    /* JADX WARN: Code duplicated, block: B:85:0x0123  */
    /* JADX WARN: Code duplicated, block: B:87:0x0134  */
    /* JADX WARN: Code duplicated, block: B:88:0x0137  */
    /* JADX WARN: Code duplicated, block: B:91:0x0143  */
    public final boolean A(long j10) throws H3.e {
        int iY;
        ByteBuffer byteBuffer;
        H3.f fVar;
        boolean z10;
        H3.f fVar2;
        long j11;
        boolean z11;
        b bVar;
        boolean z12;
        r rVar;
        boolean z13;
        boolean z14;
        r rVar2;
        int i10;
        H3.f fVar3;
        if (!this.f12699k0 || this.f12700l0 == null) {
            C1281b0 c1281b0 = this.f31650c;
            c1281b0.a();
            N3.b bVar2 = this.f12694f0;
            if (bVar2 != null && this.f12691c0 != 3 && !this.f12686X) {
                if (this.f12695g0 == null) {
                    H3.f fVar4 = (H3.f) bVar2.dequeueInputBuffer();
                    this.f12695g0 = fVar4;
                    if (fVar4 != null) {
                        if (this.f12691c0 == 2) {
                            this.f12695g0.getClass();
                            this.f12695g0.f6053a = 4;
                            N3.b bVar3 = this.f12694f0;
                            bVar3.getClass();
                            bVar3.b(this.f12695g0);
                            this.f12695g0 = null;
                            this.f12691c0 = 3;
                            return false;
                        }
                        iY = y(c1281b0, this.f12695g0, 0);
                        if (iY != -5) {
                            r rVar3 = (r) c1281b0.f7018b;
                            rVar3.getClass();
                            this.f12693e0 = rVar3;
                            this.f12703o0 = true;
                            this.f12691c0 = 2;
                            return true;
                        }
                        if (iY != -4) {
                            this.f12695g0.p();
                            byteBuffer = this.f12695g0.f6068d;
                            if (byteBuffer != null || byteBuffer.remaining() <= 0) {
                                fVar = this.f12695g0;
                                fVar.getClass();
                                if (fVar.e(4)) {
                                    z10 = true;
                                } else {
                                    z10 = false;
                                }
                            } else {
                                z10 = true;
                            }
                            if (z10) {
                                H3.f fVar5 = this.f12695g0;
                                fVar5.getClass();
                                fVar5.f6066b = this.f12693e0;
                                N3.b bVar4 = this.f12694f0;
                                bVar4.getClass();
                                H3.f fVar6 = this.f12695g0;
                                fVar6.getClass();
                                bVar4.b(fVar6);
                                this.f12702n0 = 0;
                            }
                            fVar2 = this.f12695g0;
                            fVar2.getClass();
                            if (fVar2.e(4)) {
                                this.f12699k0 = true;
                            } else {
                                int i11 = this.f12702n0;
                                j11 = fVar2.f6070f;
                                this.f12701m0 = new b(i11, j11);
                                this.f12702n0 = i11 + 1;
                                if (this.f12699k0) {
                                    this.f12700l0 = this.f12701m0;
                                    this.f12701m0 = null;
                                } else {
                                    if (j11 - 30000 <= j10 || j10 > 30000 + j11) {
                                        z11 = false;
                                    } else {
                                        z11 = true;
                                    }
                                    bVar = this.f12700l0;
                                    if (bVar != null || bVar.f12708b > j10 || j10 >= j11) {
                                        z12 = false;
                                    } else {
                                        z12 = true;
                                    }
                                    rVar = this.f12693e0;
                                    rVar.getClass();
                                    if (rVar.f86892N != -1 || (i10 = (rVar2 = this.f12693e0).f86893O) == -1 || i11 == (i10 * rVar2.f86892N) - 1) {
                                        z13 = true;
                                    } else {
                                        z13 = false;
                                    }
                                    if (!z11 || z12 || z13) {
                                        z14 = true;
                                    } else {
                                        z14 = false;
                                    }
                                    this.f12699k0 = z14;
                                    if (z12 || z11) {
                                        this.f12700l0 = this.f12701m0;
                                        this.f12701m0 = null;
                                    }
                                }
                            }
                            fVar3 = this.f12695g0;
                            fVar3.getClass();
                            if (fVar3.e(4)) {
                                this.f12686X = true;
                                this.f12695g0 = null;
                                return false;
                            }
                            long j12 = this.f12690b0;
                            H3.f fVar7 = this.f12695g0;
                            fVar7.getClass();
                            this.f12690b0 = Math.max(j12, fVar7.f6070f);
                            if (z10) {
                                this.f12695g0 = null;
                            } else {
                                H3.f fVar8 = this.f12695g0;
                                fVar8.getClass();
                                fVar8.g();
                            }
                            return !this.f12699k0;
                        }
                        if (iY != -3) {
                            throw new IllegalStateException();
                        }
                    }
                } else {
                    if (this.f12691c0 == 2) {
                        this.f12695g0.getClass();
                        this.f12695g0.f6053a = 4;
                        N3.b bVar5 = this.f12694f0;
                        bVar5.getClass();
                        bVar5.b(this.f12695g0);
                        this.f12695g0 = null;
                        this.f12691c0 = 3;
                        return false;
                    }
                    iY = y(c1281b0, this.f12695g0, 0);
                    if (iY != -5) {
                        r rVar4 = (r) c1281b0.f7018b;
                        rVar4.getClass();
                        this.f12693e0 = rVar4;
                        this.f12703o0 = true;
                        this.f12691c0 = 2;
                        return true;
                    }
                    if (iY != -4) {
                        this.f12695g0.p();
                        byteBuffer = this.f12695g0.f6068d;
                        if (byteBuffer != null) {
                            fVar = this.f12695g0;
                            fVar.getClass();
                            if (fVar.e(4)) {
                                z10 = true;
                            } else {
                                z10 = false;
                            }
                        } else {
                            fVar = this.f12695g0;
                            fVar.getClass();
                            if (fVar.e(4)) {
                                z10 = true;
                            } else {
                                z10 = false;
                            }
                        }
                        if (z10) {
                            H3.f fVar9 = this.f12695g0;
                            fVar9.getClass();
                            fVar9.f6066b = this.f12693e0;
                            N3.b bVar6 = this.f12694f0;
                            bVar6.getClass();
                            H3.f fVar10 = this.f12695g0;
                            fVar10.getClass();
                            bVar6.b(fVar10);
                            this.f12702n0 = 0;
                        }
                        fVar2 = this.f12695g0;
                        fVar2.getClass();
                        if (fVar2.e(4)) {
                            this.f12699k0 = true;
                        } else {
                            int i12 = this.f12702n0;
                            j11 = fVar2.f6070f;
                            this.f12701m0 = new b(i12, j11);
                            this.f12702n0 = i12 + 1;
                            if (this.f12699k0) {
                                this.f12700l0 = this.f12701m0;
                                this.f12701m0 = null;
                            } else {
                                if (j11 - 30000 <= j10) {
                                    z11 = false;
                                } else {
                                    z11 = false;
                                }
                                bVar = this.f12700l0;
                                if (bVar != null) {
                                    z12 = false;
                                } else {
                                    z12 = false;
                                }
                                rVar = this.f12693e0;
                                rVar.getClass();
                                if (rVar.f86892N != -1) {
                                    z13 = true;
                                } else {
                                    z13 = true;
                                }
                                if (z11) {
                                    z14 = true;
                                } else {
                                    z14 = true;
                                }
                                this.f12699k0 = z14;
                                if (z12) {
                                    this.f12700l0 = this.f12701m0;
                                    this.f12701m0 = null;
                                } else {
                                    this.f12700l0 = this.f12701m0;
                                    this.f12701m0 = null;
                                }
                            }
                        }
                        fVar3 = this.f12695g0;
                        fVar3.getClass();
                        if (fVar3.e(4)) {
                            this.f12686X = true;
                            this.f12695g0 = null;
                            return false;
                        }
                        long j13 = this.f12690b0;
                        H3.f fVar11 = this.f12695g0;
                        fVar11.getClass();
                        this.f12690b0 = Math.max(j13, fVar11.f6070f);
                        if (z10) {
                            this.f12695g0 = null;
                        } else {
                            H3.f fVar12 = this.f12695g0;
                            fVar12.getClass();
                            fVar12.g();
                        }
                        return !this.f12699k0;
                    }
                    if (iY != -3) {
                        throw new IllegalStateException();
                    }
                }
            }
        }
        return false;
    }

    public final void B() throws C1290k {
        if (this.f12703o0) {
            r rVar = this.f12693e0;
            rVar.getClass();
            N3.b.a aVar = this.f12683U;
            int iA = aVar.a(rVar);
            if (iA != k.e(4, 0, 0, 0) && iA != k.e(3, 0, 0, 0)) {
                throw o(new c("Provided decoder factory can't create decoder for format."), this.f12693e0, false, 4005);
            }
            N3.b bVar = this.f12694f0;
            if (bVar != null) {
                bVar.release();
            }
            this.f12694f0 = new N3.b(aVar.f12681a);
            this.f12703o0 = false;
        }
    }

    public final void C() {
        this.f12695g0 = null;
        this.f12691c0 = 0;
        this.f12690b0 = C.TIME_UNSET;
        N3.b bVar = this.f12694f0;
        if (bVar != null) {
            bVar.release();
            this.f12694f0 = null;
        }
    }

    @Override // androidx.media3.exoplayer.k
    public final int a(r rVar) {
        return this.f12683U.a(rVar);
    }

    @Override // androidx.media3.exoplayer.j, androidx.media3.exoplayer.k
    public final String getName() {
        return "ImageRenderer";
    }

    @Override // androidx.media3.exoplayer.a, androidx.media3.exoplayer.i.b
    public final void handleMessage(int i10, Object obj) throws C1290k {
        if (i10 != 15) {
            if (i10 != 23) {
                return;
            }
            this.f12697i0 = (d) obj;
        } else {
            ImageOutput imageOutput = obj instanceof ImageOutput ? (ImageOutput) obj : null;
            if (imageOutput == null) {
                imageOutput = ImageOutput.f32061a;
            }
            this.f12696h0 = imageOutput;
        }
    }

    @Override // androidx.media3.exoplayer.a, androidx.media3.exoplayer.j
    public final boolean isEnded() {
        return this.f12687Y;
    }

    @Override // androidx.media3.exoplayer.j
    public final boolean isReady() {
        int i10 = this.f12692d0;
        if (i10 != 3) {
            return i10 == 0 && this.f12699k0;
        }
        return true;
    }

    @Override // androidx.media3.exoplayer.a
    public final void p() {
        this.f12693e0 = null;
        this.f12688Z = a.f12704c;
        this.f12685W.clear();
        C();
        this.f12696h0.getClass();
    }

    @Override // androidx.media3.exoplayer.a
    public final void q(boolean z10, boolean z11) throws C1290k {
        this.f12692d0 = z11 ? 1 : 0;
    }

    @Override // androidx.media3.exoplayer.a
    public final void r(long j10, boolean z10, boolean z11) throws C1290k {
        this.f12692d0 = Math.min(this.f12692d0, 1);
        this.f12687Y = false;
        this.f12686X = false;
        this.f12698j0 = null;
        this.f12700l0 = null;
        this.f12701m0 = null;
        this.f12699k0 = false;
        this.f12695g0 = null;
        N3.b bVar = this.f12694f0;
        if (bVar != null) {
            bVar.flush();
        }
        this.f12685W.clear();
    }

    @Override // androidx.media3.exoplayer.j
    public final void render(long j10, long j11) throws C1290k {
        if (this.f12687Y) {
            return;
        }
        if (this.f12693e0 == null) {
            C1281b0 c1281b0 = this.f31650c;
            c1281b0.a();
            H3.f fVar = this.f12684V;
            fVar.g();
            int iY = y(c1281b0, fVar, 2);
            if (iY != -5) {
                if (iY == -4) {
                    m.y(fVar.e(4));
                    this.f12686X = true;
                    this.f12687Y = true;
                    return;
                }
                return;
            }
            r rVar = (r) c1281b0.f7018b;
            rVar.getClass();
            this.f12693e0 = rVar;
            this.f12703o0 = true;
        }
        if (this.f12694f0 == null) {
            B();
        }
        try {
            Trace.beginSection("drainAndFeedDecoder");
            while (z(j10)) {
            }
            while (A(j10)) {
            }
            Trace.endSection();
        } catch (c e10) {
            throw o(e10, null, false, 4003);
        }
    }

    @Override // androidx.media3.exoplayer.a
    public final void s() {
        C();
    }

    @Override // androidx.media3.exoplayer.a
    public final void t() {
        C();
        this.f12692d0 = Math.min(this.f12692d0, 1);
    }

    /* JADX WARN: Code restructure failed: missing block: B:11:0x0023, code lost:
    
        if (r2 >= r6) goto L15;
     */
    @Override // androidx.media3.exoplayer.a
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void w(p509z3.r[] r5, long r6, long r8, R3.InterfaceC1871v.b r10) throws I3.C1290k {
        /*
            r4 = this;
            N3.f$a r5 = r4.f12688Z
            long r5 = r5.f12706b
            r0 = -9223372036854775807(0x8000000000000001, double:-4.9E-324)
            int r5 = (r5 > r0 ? 1 : (r5 == r0 ? 0 : -1))
            if (r5 == 0) goto L31
            java.util.ArrayDeque<N3.f$a> r5 = r4.f12685W
            boolean r6 = r5.isEmpty()
            if (r6 == 0) goto L26
            long r6 = r4.f12690b0
            int r10 = (r6 > r0 ? 1 : (r6 == r0 ? 0 : -1))
            if (r10 == 0) goto L31
            long r2 = r4.f12689a0
            int r10 = (r2 > r0 ? 1 : (r2 == r0 ? 0 : -1))
            if (r10 == 0) goto L26
            int r6 = (r2 > r6 ? 1 : (r2 == r6 ? 0 : -1))
            if (r6 < 0) goto L26
            goto L31
        L26:
            N3.f$a r6 = new N3.f$a
            long r0 = r4.f12690b0
            r6.<init>(r0, r8)
            r5.add(r6)
            return
        L31:
            N3.f$a r5 = new N3.f$a
            r5.<init>(r0, r8)
            r4.f12688Z = r5
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: N3.f.w(z3.r[], long, long, R3.v$b):void");
    }

    /* JADX WARN: Code duplicated, block: B:45:0x0088 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:46:0x008a  */
    /* JADX WARN: Code duplicated, block: B:47:0x00bd  */
    /* JADX WARN: Code duplicated, block: B:51:0x00d5  */
    /* JADX WARN: Code duplicated, block: B:52:0x00d7  */
    /* JADX WARN: Code duplicated, block: B:55:0x00dc A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:56:0x00de A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:57:0x00e0  */
    /* JADX WARN: Code duplicated, block: B:58:0x00e2  */
    /* JADX WARN: Code duplicated, block: B:60:0x00e8  */
    /* JADX WARN: Code duplicated, block: B:66:0x00f4  */
    /* JADX WARN: Code duplicated, block: B:68:0x00f8  */
    /* JADX WARN: Code duplicated, block: B:72:0x0112  */
    /* JADX WARN: Code duplicated, block: B:80:0x013b  */
    /* JADX WARN: Code duplicated, block: B:82:0x0154  */
    public final boolean z(long j10) throws H3.e, C1290k {
        boolean z10;
        b bVar;
        Bitmap bitmap;
        long j11;
        boolean z11;
        int i10;
        d dVar;
        boolean z12;
        b bVar2;
        r rVar;
        r rVar2;
        Bitmap bitmapCreateBitmap;
        Bitmap bitmap2 = this.f12698j0;
        if ((bitmap2 == null || this.f12700l0 != null) && (this.f12692d0 != 0 || this.f31655h == 2)) {
            ArrayDeque<a> arrayDeque = this.f12685W;
            if (bitmap2 == null) {
                this.f12694f0.getClass();
                e eVarH = this.f12694f0.dequeueOutputBuffer();
                if (eVarH != null) {
                    if (!eVarH.e(4)) {
                        m.u(eVarH.f12682d, "Non-EOS buffer came back from the decoder without bitmap.");
                        this.f12698j0 = eVarH.f12682d;
                        eVarH.n();
                        if (this.f12699k0 && this.f12698j0 != null && this.f12700l0 != null) {
                            this.f12693e0.getClass();
                            r rVar3 = this.f12693e0;
                            int i11 = rVar3.f86892N;
                            int i12 = rVar3.f86893O;
                            z10 = ((i11 != 1 && i12 == 1) || i11 == -1 || i12 == -1) ? false : true;
                            bVar = this.f12700l0;
                            if (bVar.f12709c == null) {
                                if (z10) {
                                    this.f12698j0.getClass();
                                    int width = this.f12698j0.getWidth();
                                    r rVar4 = this.f12693e0;
                                    rVar4.getClass();
                                    int i13 = width / rVar4.f86892N;
                                    int height = this.f12698j0.getHeight();
                                    r rVar5 = this.f12693e0;
                                    rVar5.getClass();
                                    int i14 = height / rVar5.f86893O;
                                    int i15 = this.f12693e0.f86892N;
                                    int i16 = bVar.f12707a;
                                    bitmapCreateBitmap = Bitmap.createBitmap(this.f12698j0, (i16 % i15) * i13, (i16 / i15) * i14, i13, i14);
                                } else {
                                    bitmapCreateBitmap = this.f12698j0;
                                    bitmapCreateBitmap.getClass();
                                }
                                bVar.f12709c = bitmapCreateBitmap;
                            }
                            bitmap = this.f12700l0.f12709c;
                            bitmap.getClass();
                            j11 = this.f12700l0.f12708b;
                            long j12 = j11 - j10;
                            if (this.f31655h == 2) {
                                z11 = true;
                            } else {
                                z11 = false;
                            }
                            i10 = this.f12692d0;
                            if (i10 != 0) {
                                if (i10 != 1) {
                                    z11 = true;
                                } else {
                                    if (i10 == 3) {
                                        throw new IllegalStateException();
                                    }
                                    z11 = false;
                                }
                            }
                            if (!z11 || j12 < 30000) {
                                dVar = this.f12697i0;
                                if (dVar != null) {
                                    long j13 = this.f12688Z.f12706b;
                                    this.f12693e0.getClass();
                                    dVar.a();
                                }
                                this.f12696h0.onImageAvailable(j11 - this.f12688Z.f12706b, bitmap);
                                z12 = true;
                            } else {
                                z12 = false;
                            }
                            if (z12) {
                                b bVar3 = this.f12700l0;
                                bVar3.getClass();
                                long j14 = bVar3.f12708b;
                                this.f12689a0 = j14;
                                while (!arrayDeque.isEmpty() && j14 >= arrayDeque.peek().f12705a) {
                                    this.f12688Z = arrayDeque.removeFirst();
                                }
                                this.f12692d0 = 3;
                                if (z10) {
                                    bVar2 = this.f12700l0;
                                    bVar2.getClass();
                                    rVar = this.f12693e0;
                                    rVar.getClass();
                                    rVar2 = this.f12693e0;
                                    rVar2.getClass();
                                    if (bVar2.f12707a == (rVar.f86893O * rVar2.f86892N) - 1) {
                                        this.f12698j0 = null;
                                    }
                                } else {
                                    this.f12698j0 = null;
                                }
                                this.f12700l0 = this.f12701m0;
                                this.f12701m0 = null;
                                return true;
                            }
                        }
                    } else {
                        if (this.f12691c0 == 3) {
                            C();
                            this.f12693e0.getClass();
                            B();
                            return false;
                        }
                        eVarH.n();
                        if (arrayDeque.isEmpty()) {
                            this.f12687Y = true;
                            return false;
                        }
                    }
                }
            } else if (this.f12699k0) {
                this.f12693e0.getClass();
                r rVar6 = this.f12693e0;
                int i17 = rVar6.f86892N;
                int i18 = rVar6.f86893O;
                if (i17 != 1) {
                }
                bVar = this.f12700l0;
                if (bVar.f12709c == null) {
                    if (z10) {
                        this.f12698j0.getClass();
                        int width2 = this.f12698j0.getWidth();
                        r rVar7 = this.f12693e0;
                        rVar7.getClass();
                        int i19 = width2 / rVar7.f86892N;
                        int height2 = this.f12698j0.getHeight();
                        r rVar8 = this.f12693e0;
                        rVar8.getClass();
                        int i110 = height2 / rVar8.f86893O;
                        int i111 = this.f12693e0.f86892N;
                        int i112 = bVar.f12707a;
                        bitmapCreateBitmap = Bitmap.createBitmap(this.f12698j0, (i112 % i111) * i19, (i112 / i111) * i110, i19, i110);
                    } else {
                        bitmapCreateBitmap = this.f12698j0;
                        bitmapCreateBitmap.getClass();
                    }
                    bVar.f12709c = bitmapCreateBitmap;
                }
                bitmap = this.f12700l0.f12709c;
                bitmap.getClass();
                j11 = this.f12700l0.f12708b;
                long j15 = j11 - j10;
                if (this.f31655h == 2) {
                    z11 = true;
                } else {
                    z11 = false;
                }
                i10 = this.f12692d0;
                if (i10 != 0) {
                    if (i10 != 1) {
                        z11 = true;
                    } else {
                        if (i10 == 3) {
                            throw new IllegalStateException();
                        }
                        z11 = false;
                    }
                }
                if (z11) {
                    dVar = this.f12697i0;
                    if (dVar != null) {
                        long j16 = this.f12688Z.f12706b;
                        this.f12693e0.getClass();
                        dVar.a();
                    }
                    this.f12696h0.onImageAvailable(j11 - this.f12688Z.f12706b, bitmap);
                    z12 = true;
                } else {
                    dVar = this.f12697i0;
                    if (dVar != null) {
                        long j17 = this.f12688Z.f12706b;
                        this.f12693e0.getClass();
                        dVar.a();
                    }
                    this.f12696h0.onImageAvailable(j11 - this.f12688Z.f12706b, bitmap);
                    z12 = true;
                }
                if (z12) {
                    b bVar4 = this.f12700l0;
                    bVar4.getClass();
                    long j18 = bVar4.f12708b;
                    this.f12689a0 = j18;
                    while (!arrayDeque.isEmpty()) {
                        this.f12688Z = arrayDeque.removeFirst();
                    }
                    this.f12692d0 = 3;
                    if (z10) {
                        bVar2 = this.f12700l0;
                        bVar2.getClass();
                        rVar = this.f12693e0;
                        rVar.getClass();
                        rVar2 = this.f12693e0;
                        rVar2.getClass();
                        if (bVar2.f12707a == (rVar.f86893O * rVar2.f86892N) - 1) {
                            this.f12698j0 = null;
                        }
                    } else {
                        this.f12698j0 = null;
                    }
                    this.f12700l0 = this.f12701m0;
                    this.f12701m0 = null;
                    return true;
                }
            }
        }
        return false;
    }
}
