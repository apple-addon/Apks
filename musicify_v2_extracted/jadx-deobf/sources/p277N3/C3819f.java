package p277N3;

import android.graphics.Bitmap;
import android.os.Trace;
import androidx.media3.exoplayer.AbstractC9198a;
import androidx.media3.exoplayer.InterfaceC9235k;
import androidx.media3.exoplayer.image.ImageOutput;
import com.google.android.exoplayer2.C16311C;
import java.nio.ByteBuffer;
import java.util.ArrayDeque;
import p112F3.C1255m;
import p154H3.C1889e;
import p154H3.C1890f;
import p174I3.C2209b0;
import p174I3.C2226k;
import p360R3.InterfaceC4999v;
import p987z3.C25739r;

/* JADX INFO: renamed from: N3.f */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final class C3819f extends AbstractC9198a {

    /* JADX INFO: renamed from: U */
    public final C3815b.a f12837U;

    /* JADX INFO: renamed from: V */
    public final C1890f f12838V;

    /* JADX INFO: renamed from: W */
    public final ArrayDeque<a> f12839W;

    /* JADX INFO: renamed from: X */
    public boolean f12840X;

    /* JADX INFO: renamed from: Y */
    public boolean f12841Y;

    /* JADX INFO: renamed from: Z */
    public a f12842Z;

    /* JADX INFO: renamed from: a0 */
    public long f12843a0;

    /* JADX INFO: renamed from: b0 */
    public long f12844b0;

    /* JADX INFO: renamed from: c0 */
    public int f12845c0;

    /* JADX INFO: renamed from: d0 */
    public int f12846d0;

    /* JADX INFO: renamed from: e0 */
    public C25739r f12847e0;

    /* JADX INFO: renamed from: f0 */
    public C3815b f12848f0;

    /* JADX INFO: renamed from: g0 */
    public C1890f f12849g0;

    /* JADX INFO: renamed from: h0 */
    public ImageOutput f12850h0;

    /* JADX INFO: renamed from: i0 */
    public InterfaceC3817d f12851i0;

    /* JADX INFO: renamed from: j0 */
    public Bitmap f12852j0;

    /* JADX INFO: renamed from: k0 */
    public boolean f12853k0;

    /* JADX INFO: renamed from: l0 */
    public b f12854l0;

    /* JADX INFO: renamed from: m0 */
    public b f12855m0;

    /* JADX INFO: renamed from: n0 */
    public int f12856n0;

    /* JADX INFO: renamed from: o0 */
    public boolean f12857o0;

    /* JADX INFO: renamed from: N3.f$a */
    /* JADX INFO: compiled from: MusicApp */
    public static final class a {

        /* JADX INFO: renamed from: c */
        public static final a f12858c = new a(C16311C.TIME_UNSET, C16311C.TIME_UNSET);

        /* JADX INFO: renamed from: a */
        public final long f12859a;

        /* JADX INFO: renamed from: b */
        public final long f12860b;

        public a(long j10, long j11) {
            this.f12859a = j10;
            this.f12860b = j11;
        }
    }

    /* JADX INFO: renamed from: N3.f$b */
    /* JADX INFO: compiled from: MusicApp */
    public static class b {

        /* JADX INFO: renamed from: a */
        public final int f12861a;

        /* JADX INFO: renamed from: b */
        public final long f12862b;

        /* JADX INFO: renamed from: c */
        public Bitmap f12863c;

        public b(int i10, long j10) {
            this.f12861a = i10;
            this.f12862b = j10;
        }
    }

    public C3819f(C3815b.a aVar) {
        super(4);
        this.f12837U = aVar;
        this.f12850h0 = ImageOutput.f32541a;
        this.f12838V = new C1890f(0);
        this.f12842Z = a.f12858c;
        this.f12839W = new ArrayDeque<>();
        this.f12844b0 = C16311C.TIME_UNSET;
        this.f12843a0 = C16311C.TIME_UNSET;
        this.f12845c0 = 0;
        this.f12846d0 = 1;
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
    /* JADX INFO: renamed from: A */
    public final boolean m5811A(long j10) throws C1889e {
        int iM12837y;
        ByteBuffer byteBuffer;
        C1890f c1890f;
        boolean z10;
        C1890f c1890f2;
        long j11;
        boolean z11;
        b bVar;
        boolean z12;
        C25739r c25739r;
        boolean z13;
        boolean z14;
        C25739r c25739r2;
        int i10;
        C1890f c1890f3;
        if (!this.f12853k0 || this.f12854l0 == null) {
            C2209b0 c2209b0 = this.f32117c;
            c2209b0.m3573a();
            C3815b c3815b = this.f12848f0;
            if (c3815b != null && this.f12845c0 != 3 && !this.f12840X) {
                if (this.f12849g0 == null) {
                    C1890f c1890f4 = (C1890f) c3815b.dequeueInputBuffer();
                    this.f12849g0 = c1890f4;
                    if (c1890f4 != null) {
                        if (this.f12845c0 == 2) {
                            this.f12849g0.getClass();
                            this.f12849g0.f6103a = 4;
                            C3815b c3815b2 = this.f12848f0;
                            c3815b2.getClass();
                            c3815b2.mo3179b(this.f12849g0);
                            this.f12849g0 = null;
                            this.f12845c0 = 3;
                            return false;
                        }
                        iM12837y = m12837y(c2209b0, this.f12849g0, 0);
                        if (iM12837y != -5) {
                            C25739r c25739r3 = (C25739r) c2209b0.f7086b;
                            c25739r3.getClass();
                            this.f12847e0 = c25739r3;
                            this.f12857o0 = true;
                            this.f12845c0 = 2;
                            return true;
                        }
                        if (iM12837y != -4) {
                            this.f12849g0.m3183p();
                            byteBuffer = this.f12849g0.f6118d;
                            if (byteBuffer != null || byteBuffer.remaining() <= 0) {
                                c1890f = this.f12849g0;
                                c1890f.getClass();
                                if (c1890f.m3177e(4)) {
                                    z10 = true;
                                } else {
                                    z10 = false;
                                }
                            } else {
                                z10 = true;
                            }
                            if (z10) {
                                C1890f c1890f5 = this.f12849g0;
                                c1890f5.getClass();
                                c1890f5.f6116b = this.f12847e0;
                                C3815b c3815b3 = this.f12848f0;
                                c3815b3.getClass();
                                C1890f c1890f6 = this.f12849g0;
                                c1890f6.getClass();
                                c3815b3.mo3179b(c1890f6);
                                this.f12856n0 = 0;
                            }
                            c1890f2 = this.f12849g0;
                            c1890f2.getClass();
                            if (c1890f2.m3177e(4)) {
                                this.f12853k0 = true;
                            } else {
                                int i11 = this.f12856n0;
                                j11 = c1890f2.f6120f;
                                this.f12855m0 = new b(i11, j11);
                                this.f12856n0 = i11 + 1;
                                if (this.f12853k0) {
                                    this.f12854l0 = this.f12855m0;
                                    this.f12855m0 = null;
                                } else {
                                    if (j11 - 30000 <= j10 || j10 > 30000 + j11) {
                                        z11 = false;
                                    } else {
                                        z11 = true;
                                    }
                                    bVar = this.f12854l0;
                                    if (bVar != null || bVar.f12862b > j10 || j10 >= j11) {
                                        z12 = false;
                                    } else {
                                        z12 = true;
                                    }
                                    c25739r = this.f12847e0;
                                    c25739r.getClass();
                                    if (c25739r.f88823N != -1 || (i10 = (c25739r2 = this.f12847e0).f88824O) == -1 || i11 == (i10 * c25739r2.f88823N) - 1) {
                                        z13 = true;
                                    } else {
                                        z13 = false;
                                    }
                                    if (!z11 || z12 || z13) {
                                        z14 = true;
                                    } else {
                                        z14 = false;
                                    }
                                    this.f12853k0 = z14;
                                    if (z12 || z11) {
                                        this.f12854l0 = this.f12855m0;
                                        this.f12855m0 = null;
                                    }
                                }
                            }
                            c1890f3 = this.f12849g0;
                            c1890f3.getClass();
                            if (c1890f3.m3177e(4)) {
                                this.f12840X = true;
                                this.f12849g0 = null;
                                return false;
                            }
                            long j12 = this.f12844b0;
                            C1890f c1890f7 = this.f12849g0;
                            c1890f7.getClass();
                            this.f12844b0 = Math.max(j12, c1890f7.f6120f);
                            if (z10) {
                                this.f12849g0 = null;
                            } else {
                                C1890f c1890f8 = this.f12849g0;
                                c1890f8.getClass();
                                c1890f8.mo3180g();
                            }
                            return !this.f12853k0;
                        }
                        if (iM12837y != -3) {
                            throw new IllegalStateException();
                        }
                    }
                } else {
                    if (this.f12845c0 == 2) {
                        this.f12849g0.getClass();
                        this.f12849g0.f6103a = 4;
                        C3815b c3815b4 = this.f12848f0;
                        c3815b4.getClass();
                        c3815b4.mo3179b(this.f12849g0);
                        this.f12849g0 = null;
                        this.f12845c0 = 3;
                        return false;
                    }
                    iM12837y = m12837y(c2209b0, this.f12849g0, 0);
                    if (iM12837y != -5) {
                        C25739r c25739r4 = (C25739r) c2209b0.f7086b;
                        c25739r4.getClass();
                        this.f12847e0 = c25739r4;
                        this.f12857o0 = true;
                        this.f12845c0 = 2;
                        return true;
                    }
                    if (iM12837y != -4) {
                        this.f12849g0.m3183p();
                        byteBuffer = this.f12849g0.f6118d;
                        if (byteBuffer != null) {
                            c1890f = this.f12849g0;
                            c1890f.getClass();
                            if (c1890f.m3177e(4)) {
                                z10 = true;
                            } else {
                                z10 = false;
                            }
                        } else {
                            c1890f = this.f12849g0;
                            c1890f.getClass();
                            if (c1890f.m3177e(4)) {
                                z10 = true;
                            } else {
                                z10 = false;
                            }
                        }
                        if (z10) {
                            C1890f c1890f9 = this.f12849g0;
                            c1890f9.getClass();
                            c1890f9.f6116b = this.f12847e0;
                            C3815b c3815b5 = this.f12848f0;
                            c3815b5.getClass();
                            C1890f c1890f10 = this.f12849g0;
                            c1890f10.getClass();
                            c3815b5.mo3179b(c1890f10);
                            this.f12856n0 = 0;
                        }
                        c1890f2 = this.f12849g0;
                        c1890f2.getClass();
                        if (c1890f2.m3177e(4)) {
                            this.f12853k0 = true;
                        } else {
                            int i12 = this.f12856n0;
                            j11 = c1890f2.f6120f;
                            this.f12855m0 = new b(i12, j11);
                            this.f12856n0 = i12 + 1;
                            if (this.f12853k0) {
                                this.f12854l0 = this.f12855m0;
                                this.f12855m0 = null;
                            } else {
                                if (j11 - 30000 <= j10) {
                                    z11 = false;
                                } else {
                                    z11 = false;
                                }
                                bVar = this.f12854l0;
                                if (bVar != null) {
                                    z12 = false;
                                } else {
                                    z12 = false;
                                }
                                c25739r = this.f12847e0;
                                c25739r.getClass();
                                if (c25739r.f88823N != -1) {
                                    z13 = true;
                                } else {
                                    z13 = true;
                                }
                                if (z11) {
                                    z14 = true;
                                } else {
                                    z14 = true;
                                }
                                this.f12853k0 = z14;
                                if (z12) {
                                    this.f12854l0 = this.f12855m0;
                                    this.f12855m0 = null;
                                } else {
                                    this.f12854l0 = this.f12855m0;
                                    this.f12855m0 = null;
                                }
                            }
                        }
                        c1890f3 = this.f12849g0;
                        c1890f3.getClass();
                        if (c1890f3.m3177e(4)) {
                            this.f12840X = true;
                            this.f12849g0 = null;
                            return false;
                        }
                        long j13 = this.f12844b0;
                        C1890f c1890f11 = this.f12849g0;
                        c1890f11.getClass();
                        this.f12844b0 = Math.max(j13, c1890f11.f6120f);
                        if (z10) {
                            this.f12849g0 = null;
                        } else {
                            C1890f c1890f12 = this.f12849g0;
                            c1890f12.getClass();
                            c1890f12.mo3180g();
                        }
                        return !this.f12853k0;
                    }
                    if (iM12837y != -3) {
                        throw new IllegalStateException();
                    }
                }
            }
        }
        return false;
    }

    /* JADX INFO: renamed from: B */
    public final void m5812B() throws C2226k {
        if (this.f12857o0) {
            C25739r c25739r = this.f12847e0;
            c25739r.getClass();
            C3815b.a aVar = this.f12837U;
            int iM5810a = aVar.m5810a(c25739r);
            if (iM5810a != InterfaceC9235k.m13040e(4, 0, 0, 0) && iM5810a != InterfaceC9235k.m13040e(3, 0, 0, 0)) {
                throw m12836o(new C3816c("Provided decoder factory can't create decoder for format."), this.f12847e0, false, 4005);
            }
            C3815b c3815b = this.f12848f0;
            if (c3815b != null) {
                c3815b.release();
            }
            this.f12848f0 = new C3815b(aVar.f12835a);
            this.f12857o0 = false;
        }
    }

    /* JADX INFO: renamed from: C */
    public final void m5813C() {
        this.f12849g0 = null;
        this.f12845c0 = 0;
        this.f12844b0 = C16311C.TIME_UNSET;
        C3815b c3815b = this.f12848f0;
        if (c3815b != null) {
            c3815b.release();
            this.f12848f0 = null;
        }
    }

    @Override // androidx.media3.exoplayer.InterfaceC9235k
    /* JADX INFO: renamed from: a */
    public final int mo5814a(C25739r c25739r) {
        return this.f12837U.m5810a(c25739r);
    }

    @Override // androidx.media3.exoplayer.InterfaceC9234j, androidx.media3.exoplayer.InterfaceC9235k
    public final String getName() {
        return "ImageRenderer";
    }

    @Override // androidx.media3.exoplayer.AbstractC9198a, androidx.media3.exoplayer.C9232i.b
    public final void handleMessage(int i10, Object obj) throws C2226k {
        if (i10 != 15) {
            if (i10 != 23) {
                return;
            }
            this.f12851i0 = (InterfaceC3817d) obj;
        } else {
            ImageOutput imageOutput = obj instanceof ImageOutput ? (ImageOutput) obj : null;
            if (imageOutput == null) {
                imageOutput = ImageOutput.f32541a;
            }
            this.f12850h0 = imageOutput;
        }
    }

    @Override // androidx.media3.exoplayer.AbstractC9198a, androidx.media3.exoplayer.InterfaceC9234j
    public final boolean isEnded() {
        return this.f12841Y;
    }

    @Override // androidx.media3.exoplayer.InterfaceC9234j
    public final boolean isReady() {
        int i10 = this.f12846d0;
        if (i10 != 3) {
            return i10 == 0 && this.f12853k0;
        }
        return true;
    }

    @Override // androidx.media3.exoplayer.AbstractC9198a
    /* JADX INFO: renamed from: p */
    public final void mo4999p() {
        this.f12847e0 = null;
        this.f12842Z = a.f12858c;
        this.f12839W.clear();
        m5813C();
        this.f12850h0.getClass();
    }

    @Override // androidx.media3.exoplayer.AbstractC9198a
    /* JADX INFO: renamed from: q */
    public final void mo5000q(boolean z10, boolean z11) throws C2226k {
        this.f12846d0 = z11 ? 1 : 0;
    }

    @Override // androidx.media3.exoplayer.AbstractC9198a
    /* JADX INFO: renamed from: r */
    public final void mo5001r(long j10, boolean z10, boolean z11) throws C2226k {
        this.f12846d0 = Math.min(this.f12846d0, 1);
        this.f12841Y = false;
        this.f12840X = false;
        this.f12852j0 = null;
        this.f12854l0 = null;
        this.f12855m0 = null;
        this.f12853k0 = false;
        this.f12849g0 = null;
        C3815b c3815b = this.f12848f0;
        if (c3815b != null) {
            c3815b.flush();
        }
        this.f12839W.clear();
    }

    @Override // androidx.media3.exoplayer.InterfaceC9234j
    public final void render(long j10, long j11) throws C2226k {
        if (this.f12841Y) {
            return;
        }
        if (this.f12847e0 == null) {
            C2209b0 c2209b0 = this.f32117c;
            c2209b0.m3573a();
            C1890f c1890f = this.f12838V;
            c1890f.mo3180g();
            int iM12837y = m12837y(c2209b0, c1890f, 2);
            if (iM12837y != -5) {
                if (iM12837y == -4) {
                    C1255m.m2211y(c1890f.m3177e(4));
                    this.f12840X = true;
                    this.f12841Y = true;
                    return;
                }
                return;
            }
            C25739r c25739r = (C25739r) c2209b0.f7086b;
            c25739r.getClass();
            this.f12847e0 = c25739r;
            this.f12857o0 = true;
        }
        if (this.f12848f0 == null) {
            m5812B();
        }
        try {
            Trace.beginSection("drainAndFeedDecoder");
            while (m5816z(j10)) {
            }
            while (m5811A(j10)) {
            }
            Trace.endSection();
        } catch (C3816c e10) {
            throw m12836o(e10, null, false, 4003);
        }
    }

    @Override // androidx.media3.exoplayer.AbstractC9198a
    /* JADX INFO: renamed from: s */
    public final void mo5002s() {
        m5813C();
    }

    @Override // androidx.media3.exoplayer.AbstractC9198a
    /* JADX INFO: renamed from: t */
    public final void mo5003t() {
        m5813C();
        this.f12846d0 = Math.min(this.f12846d0, 1);
    }

    /* JADX WARN: Code restructure failed: missing block: B:11:0x0023, code lost:
    
        if (r2 >= r6) goto L15;
     */
    @Override // androidx.media3.exoplayer.AbstractC9198a
    /* JADX INFO: renamed from: w */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void mo5815w(C25739r[] c25739rArr, long j10, long j11, InterfaceC4999v.b bVar) throws C2226k {
        if (this.f12842Z.f12860b != C16311C.TIME_UNSET) {
            ArrayDeque<a> arrayDeque = this.f12839W;
            if (arrayDeque.isEmpty()) {
                long j12 = this.f12844b0;
                if (j12 != C16311C.TIME_UNSET) {
                    long j13 = this.f12843a0;
                    if (j13 != C16311C.TIME_UNSET) {
                    }
                }
            }
            arrayDeque.add(new a(this.f12844b0, j11));
            return;
        }
        this.f12842Z = new a(C16311C.TIME_UNSET, j11);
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
    /* JADX INFO: renamed from: z */
    public final boolean m5816z(long j10) throws C1889e, C2226k {
        boolean z10;
        b bVar;
        Bitmap bitmap;
        long j11;
        boolean z11;
        int i10;
        InterfaceC3817d interfaceC3817d;
        boolean z12;
        b bVar2;
        C25739r c25739r;
        C25739r c25739r2;
        Bitmap bitmapCreateBitmap;
        Bitmap bitmap2 = this.f12852j0;
        if ((bitmap2 == null || this.f12854l0 != null) && (this.f12846d0 != 0 || this.f32122h == 2)) {
            ArrayDeque<a> arrayDeque = this.f12839W;
            if (bitmap2 == null) {
                this.f12848f0.getClass();
                AbstractC3818e abstractC3818eM3191h = this.f12848f0.dequeueOutputBuffer();
                if (abstractC3818eM3191h != null) {
                    if (!abstractC3818eM3191h.m3177e(4)) {
                        C1255m.m2207u(abstractC3818eM3191h.f12836d, "Non-EOS buffer came back from the decoder without bitmap.");
                        this.f12852j0 = abstractC3818eM3191h.f12836d;
                        abstractC3818eM3191h.mo3185n();
                        if (this.f12853k0 && this.f12852j0 != null && this.f12854l0 != null) {
                            this.f12847e0.getClass();
                            C25739r c25739r3 = this.f12847e0;
                            int i11 = c25739r3.f88823N;
                            int i12 = c25739r3.f88824O;
                            z10 = ((i11 != 1 && i12 == 1) || i11 == -1 || i12 == -1) ? false : true;
                            bVar = this.f12854l0;
                            if (bVar.f12863c == null) {
                                if (z10) {
                                    this.f12852j0.getClass();
                                    int width = this.f12852j0.getWidth();
                                    C25739r c25739r4 = this.f12847e0;
                                    c25739r4.getClass();
                                    int i13 = width / c25739r4.f88823N;
                                    int height = this.f12852j0.getHeight();
                                    C25739r c25739r5 = this.f12847e0;
                                    c25739r5.getClass();
                                    int i14 = height / c25739r5.f88824O;
                                    int i15 = this.f12847e0.f88823N;
                                    int i16 = bVar.f12861a;
                                    bitmapCreateBitmap = Bitmap.createBitmap(this.f12852j0, (i16 % i15) * i13, (i16 / i15) * i14, i13, i14);
                                } else {
                                    bitmapCreateBitmap = this.f12852j0;
                                    bitmapCreateBitmap.getClass();
                                }
                                bVar.f12863c = bitmapCreateBitmap;
                            }
                            bitmap = this.f12854l0.f12863c;
                            bitmap.getClass();
                            j11 = this.f12854l0.f12862b;
                            long j12 = j11 - j10;
                            if (this.f32122h == 2) {
                                z11 = true;
                            } else {
                                z11 = false;
                            }
                            i10 = this.f12846d0;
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
                                interfaceC3817d = this.f12851i0;
                                if (interfaceC3817d != null) {
                                    long j13 = this.f12842Z.f12860b;
                                    this.f12847e0.getClass();
                                    interfaceC3817d.mo3562a();
                                }
                                this.f12850h0.onImageAvailable(j11 - this.f12842Z.f12860b, bitmap);
                                z12 = true;
                            } else {
                                z12 = false;
                            }
                            if (z12) {
                                b bVar3 = this.f12854l0;
                                bVar3.getClass();
                                long j14 = bVar3.f12862b;
                                this.f12843a0 = j14;
                                while (!arrayDeque.isEmpty() && j14 >= arrayDeque.peek().f12859a) {
                                    this.f12842Z = arrayDeque.removeFirst();
                                }
                                this.f12846d0 = 3;
                                if (z10) {
                                    bVar2 = this.f12854l0;
                                    bVar2.getClass();
                                    c25739r = this.f12847e0;
                                    c25739r.getClass();
                                    c25739r2 = this.f12847e0;
                                    c25739r2.getClass();
                                    if (bVar2.f12861a == (c25739r.f88824O * c25739r2.f88823N) - 1) {
                                        this.f12852j0 = null;
                                    }
                                } else {
                                    this.f12852j0 = null;
                                }
                                this.f12854l0 = this.f12855m0;
                                this.f12855m0 = null;
                                return true;
                            }
                        }
                    } else {
                        if (this.f12845c0 == 3) {
                            m5813C();
                            this.f12847e0.getClass();
                            m5812B();
                            return false;
                        }
                        abstractC3818eM3191h.mo3185n();
                        if (arrayDeque.isEmpty()) {
                            this.f12841Y = true;
                            return false;
                        }
                    }
                }
            } else if (this.f12853k0) {
                this.f12847e0.getClass();
                C25739r c25739r6 = this.f12847e0;
                int i17 = c25739r6.f88823N;
                int i18 = c25739r6.f88824O;
                if (i17 != 1) {
                }
                bVar = this.f12854l0;
                if (bVar.f12863c == null) {
                    if (z10) {
                        this.f12852j0.getClass();
                        int width2 = this.f12852j0.getWidth();
                        C25739r c25739r7 = this.f12847e0;
                        c25739r7.getClass();
                        int i19 = width2 / c25739r7.f88823N;
                        int height2 = this.f12852j0.getHeight();
                        C25739r c25739r8 = this.f12847e0;
                        c25739r8.getClass();
                        int i110 = height2 / c25739r8.f88824O;
                        int i111 = this.f12847e0.f88823N;
                        int i112 = bVar.f12861a;
                        bitmapCreateBitmap = Bitmap.createBitmap(this.f12852j0, (i112 % i111) * i19, (i112 / i111) * i110, i19, i110);
                    } else {
                        bitmapCreateBitmap = this.f12852j0;
                        bitmapCreateBitmap.getClass();
                    }
                    bVar.f12863c = bitmapCreateBitmap;
                }
                bitmap = this.f12854l0.f12863c;
                bitmap.getClass();
                j11 = this.f12854l0.f12862b;
                long j15 = j11 - j10;
                if (this.f32122h == 2) {
                    z11 = true;
                } else {
                    z11 = false;
                }
                i10 = this.f12846d0;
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
                    interfaceC3817d = this.f12851i0;
                    if (interfaceC3817d != null) {
                        long j16 = this.f12842Z.f12860b;
                        this.f12847e0.getClass();
                        interfaceC3817d.mo3562a();
                    }
                    this.f12850h0.onImageAvailable(j11 - this.f12842Z.f12860b, bitmap);
                    z12 = true;
                } else {
                    interfaceC3817d = this.f12851i0;
                    if (interfaceC3817d != null) {
                        long j17 = this.f12842Z.f12860b;
                        this.f12847e0.getClass();
                        interfaceC3817d.mo3562a();
                    }
                    this.f12850h0.onImageAvailable(j11 - this.f12842Z.f12860b, bitmap);
                    z12 = true;
                }
                if (z12) {
                    b bVar4 = this.f12854l0;
                    bVar4.getClass();
                    long j18 = bVar4.f12862b;
                    this.f12843a0 = j18;
                    while (!arrayDeque.isEmpty()) {
                        this.f12842Z = arrayDeque.removeFirst();
                    }
                    this.f12846d0 = 3;
                    if (z10) {
                        bVar2 = this.f12854l0;
                        bVar2.getClass();
                        c25739r = this.f12847e0;
                        c25739r.getClass();
                        c25739r2 = this.f12847e0;
                        c25739r2.getClass();
                        if (bVar2.f12861a == (c25739r.f88824O * c25739r2.f88823N) - 1) {
                            this.f12852j0 = null;
                        }
                    } else {
                        this.f12852j0 = null;
                    }
                    this.f12854l0 = this.f12855m0;
                    this.f12855m0 = null;
                    return true;
                }
            }
        }
        return false;
    }
}
