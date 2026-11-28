package p297O3;

import android.content.Context;
import android.media.MediaCodec;
import android.media.MediaCrypto;
import android.media.MediaCryptoException;
import android.media.MediaFormat;
import android.media.metrics.LogSessionId;
import android.os.Build;
import android.os.Bundle;
import android.os.SystemClock;
import android.os.Trace;
import android.util.Base64;
import android.util.Pair;
import androidx.media3.exoplayer.AbstractC9198a;
import androidx.media3.exoplayer.InterfaceC9234j;
import androidx.media3.exoplayer.drm.C9218q;
import androidx.media3.exoplayer.drm.InterfaceC9207f;
import com.google.android.exoplayer2.C16311C;
import com.google.android.exoplayer2.util.MimeTypes;
import java.nio.ByteBuffer;
import java.nio.ByteOrder;
import java.util.ArrayDeque;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.HashMap;
import java.util.HashSet;
import java.util.List;
import java.util.Locale;
import java.util.Map;
import java.util.Objects;
import java.util.UUID;
import java.util.concurrent.atomic.AtomicInteger;
import p003A3.InterfaceC0057l;
import p047C3.C0505T;
import p047C3.C0519d0;
import p047C3.C0534l;
import p047C3.C0550x;
import p112F3.C1255m;
import p154H3.C1887c;
import p154H3.C1890f;
import p154H3.InterfaceC1886b;
import p170I.C2084W;
import p174I3.C2208b;
import p174I3.C2209b0;
import p174I3.C2214e;
import p174I3.C2216f;
import p174I3.C2226k;
import p195J3.C2478R0;
import p216K3.C3170S;
import p292Nj.C4060K;
import p360R3.InterfaceC4966J;
import p360R3.InterfaceC4999v;
import p434Uf.AbstractC6772L;
import p434Uf.AbstractC6837z0;
import p434Uf.C6815o0;
import p457W.C7296K;
import p987z3.C25732k;
import p987z3.C25737p;
import p987z3.C25739r;

/* JADX INFO: renamed from: O3.u */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public abstract class AbstractC4338u extends AbstractC9198a {

    /* JADX INFO: renamed from: j1 */
    public static final byte[] f14687j1 = {0, 0, 1, 103, 66, -64, 11, -38, 37, -112, 0, 0, 1, 104, -50, 15, 19, 32, 0, 0, 1, 101, -120, -124, 13, -50, 113, 24, -96, 0, 47, -65, 28, 49, -61, 39, 93, 120};

    /* JADX INFO: renamed from: A0 */
    public boolean f14688A0;

    /* JADX INFO: renamed from: B0 */
    public boolean f14689B0;

    /* JADX INFO: renamed from: C0 */
    public long f14690C0;

    /* JADX INFO: renamed from: D0 */
    public boolean f14691D0;

    /* JADX INFO: renamed from: E0 */
    public long f14692E0;

    /* JADX INFO: renamed from: F0 */
    public int f14693F0;

    /* JADX INFO: renamed from: G0 */
    public int f14694G0;

    /* JADX INFO: renamed from: H0 */
    public ByteBuffer f14695H0;

    /* JADX INFO: renamed from: I0 */
    public boolean f14696I0;

    /* JADX INFO: renamed from: J0 */
    public boolean f14697J0;

    /* JADX INFO: renamed from: K0 */
    public boolean f14698K0;

    /* JADX INFO: renamed from: L0 */
    public boolean f14699L0;

    /* JADX INFO: renamed from: M0 */
    public boolean f14700M0;

    /* JADX INFO: renamed from: N0 */
    public int f14701N0;

    /* JADX INFO: renamed from: O0 */
    public int f14702O0;

    /* JADX INFO: renamed from: P0 */
    public int f14703P0;

    /* JADX INFO: renamed from: Q0 */
    public boolean f14704Q0;

    /* JADX INFO: renamed from: R0 */
    public boolean f14705R0;

    /* JADX INFO: renamed from: S0 */
    public boolean f14706S0;

    /* JADX INFO: renamed from: T0 */
    public long f14707T0;

    /* JADX INFO: renamed from: U */
    public final Context f14708U;

    /* JADX INFO: renamed from: U0 */
    public boolean f14709U0;

    /* JADX INFO: renamed from: V */
    public final InterfaceC4332o.b f14710V;

    /* JADX INFO: renamed from: V0 */
    public boolean f14711V0;

    /* JADX INFO: renamed from: W */
    public final C2084W f14712W;

    /* JADX INFO: renamed from: W0 */
    public boolean f14713W0;

    /* JADX INFO: renamed from: X */
    public final float f14714X;

    /* JADX INFO: renamed from: X0 */
    public boolean f14715X0;

    /* JADX INFO: renamed from: Y */
    public final C1890f f14716Y;

    /* JADX INFO: renamed from: Y0 */
    public C2226k f14717Y0;

    /* JADX INFO: renamed from: Z */
    public final C1890f f14718Z;

    /* JADX INFO: renamed from: Z0 */
    public C2214e f14719Z0;

    /* JADX INFO: renamed from: a0 */
    public final C1890f f14720a0;

    /* JADX INFO: renamed from: a1 */
    public c f14721a1;

    /* JADX INFO: renamed from: b0 */
    public final C4325h f14722b0;

    /* JADX INFO: renamed from: b1 */
    public long f14723b1;

    /* JADX INFO: renamed from: c0 */
    public final MediaCodec.BufferInfo f14724c0;

    /* JADX INFO: renamed from: c1 */
    public boolean f14725c1;

    /* JADX INFO: renamed from: d0 */
    public final ArrayDeque<c> f14726d0;

    /* JADX INFO: renamed from: d1 */
    public boolean f14727d1;

    /* JADX INFO: renamed from: e0 */
    public final C3170S f14728e0;

    /* JADX INFO: renamed from: e1 */
    public boolean f14729e1;

    /* JADX INFO: renamed from: f0 */
    public final AtomicInteger f14730f0;

    /* JADX INFO: renamed from: f1 */
    public long f14731f1;

    /* JADX INFO: renamed from: g0 */
    public C25739r f14732g0;

    /* JADX INFO: renamed from: g1 */
    public C2208b f14733g1;

    /* JADX INFO: renamed from: h0 */
    public C25739r f14734h0;

    /* JADX INFO: renamed from: h1 */
    public C2208b f14735h1;

    /* JADX INFO: renamed from: i0 */
    public InterfaceC9207f f14736i0;

    /* JADX INFO: renamed from: i1 */
    public AbstractC6772L<String> f14737i1;

    /* JADX INFO: renamed from: j0 */
    public InterfaceC9207f f14738j0;

    /* JADX INFO: renamed from: k0 */
    public InterfaceC9234j.a f14739k0;

    /* JADX INFO: renamed from: l0 */
    public MediaCrypto f14740l0;

    /* JADX INFO: renamed from: m0 */
    public final long f14741m0;

    /* JADX INFO: renamed from: n0 */
    public float f14742n0;

    /* JADX INFO: renamed from: o0 */
    public float f14743o0;

    /* JADX INFO: renamed from: p0 */
    public InterfaceC4332o f14744p0;

    /* JADX INFO: renamed from: q0 */
    public C25739r f14745q0;

    /* JADX INFO: renamed from: r0 */
    public MediaFormat f14746r0;

    /* JADX INFO: renamed from: s0 */
    public boolean f14747s0;

    /* JADX INFO: renamed from: t0 */
    public float f14748t0;

    /* JADX INFO: renamed from: u0 */
    public ArrayDeque<C4335r> f14749u0;

    /* JADX INFO: renamed from: v0 */
    public a f14750v0;

    /* JADX INFO: renamed from: w0 */
    public C4335r f14751w0;

    /* JADX INFO: renamed from: x0 */
    public boolean f14752x0;

    /* JADX INFO: renamed from: y0 */
    public boolean f14753y0;

    /* JADX INFO: renamed from: z0 */
    public boolean f14754z0;

    /* JADX INFO: renamed from: O3.u$b */
    /* JADX INFO: compiled from: MusicApp */
    public final class b {
        public b() {
        }
    }

    /* JADX INFO: renamed from: O3.u$c */
    /* JADX INFO: compiled from: MusicApp */
    public static final class c {

        /* JADX INFO: renamed from: g */
        public static final c f14760g = new c(C16311C.TIME_UNSET, C16311C.TIME_UNSET, C16311C.TIME_UNSET);

        /* JADX INFO: renamed from: a */
        public final long f14761a;

        /* JADX INFO: renamed from: b */
        public final long f14762b;

        /* JADX INFO: renamed from: c */
        public final long f14763c;

        /* JADX INFO: renamed from: e */
        public boolean f14765e;

        /* JADX INFO: renamed from: d */
        public final C0505T<C25739r> f14764d = new C0505T<>();

        /* JADX INFO: renamed from: f */
        public long f14766f = C16311C.TIME_UNSET;

        public c(long j10, long j11, long j12) {
            this.f14761a = j10;
            this.f14762b = j11;
            this.f14763c = j12;
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public AbstractC4338u(Context context, int i10, InterfaceC4332o.b bVar, float f10) {
        super(i10);
        C2084W c2084w = InterfaceC4339v.f14767o;
        this.f14708U = context.getApplicationContext();
        this.f14710V = bVar;
        this.f14712W = c2084w;
        this.f14714X = f10;
        this.f14730f0 = new AtomicInteger();
        this.f14716Y = new C1890f(0);
        this.f14718Z = new C1890f(0);
        this.f14720a0 = new C1890f(2);
        C4325h c4325h = new C4325h(2);
        c4325h.f14658l = 32;
        this.f14722b0 = c4325h;
        this.f14724c0 = new MediaCodec.BufferInfo();
        this.f14742n0 = 1.0f;
        this.f14743o0 = 1.0f;
        this.f14741m0 = C16311C.TIME_UNSET;
        this.f14726d0 = new ArrayDeque<>();
        this.f14721a1 = c.f14760g;
        c4325h.m3182o(0);
        c4325h.f6118d.order(ByteOrder.nativeOrder());
        C3170S c3170s = new C3170S();
        c3170s.f10405a = InterfaceC0057l.f162a;
        c3170s.f10407c = 0;
        c3170s.f10406b = 2;
        this.f14728e0 = c3170s;
        this.f14748t0 = -1.0f;
        this.f14701N0 = 0;
        this.f14693F0 = -1;
        this.f14694G0 = -1;
        this.f14692E0 = C16311C.TIME_UNSET;
        this.f14707T0 = C16311C.TIME_UNSET;
        this.f14723b1 = C16311C.TIME_UNSET;
        this.f14690C0 = C16311C.TIME_UNSET;
        this.f14702O0 = 0;
        this.f14703P0 = 0;
        this.f14719Z0 = new C2214e();
        this.f14729e1 = false;
        this.f14731f1 = 0L;
        int i11 = AbstractC6772L.f22997c;
        this.f14737i1 = C6815o0.f23141k;
        C2208b c2208b = C2208b.f7083b;
        this.f14733g1 = c2208b;
        this.f14735h1 = c2208b;
    }

    /* JADX WARN: Code duplicated, block: B:114:0x0309  */
    /* JADX WARN: Code duplicated, block: B:117:0x0311 A[LOOP:0: B:25:0x008e->B:117:0x0311, LOOP_END] */
    /* JADX WARN: Code duplicated, block: B:136:0x030f A[SYNTHETIC] */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r23v0 */
    /* JADX WARN: Type inference failed for: r23v1, types: [int] */
    /* JADX WARN: Type inference failed for: r24v0, types: [O3.u, androidx.media3.exoplayer.a] */
    /* JADX WARN: Type inference failed for: r2v2 */
    /* JADX WARN: Type inference failed for: r2v3, types: [boolean, int] */
    /* JADX WARN: Type inference failed for: r2v6 */
    /* JADX WARN: Type inference failed for: r4v22, types: [int] */
    /* JADX WARN: Type inference failed for: r5v35 */
    /* JADX WARN: Type inference failed for: r5v36 */
    /* JADX WARN: Type inference failed for: r5v4 */
    /* JADX WARN: Type inference failed for: r5v5 */
    /* JADX INFO: renamed from: A */
    public final boolean m6608A(long j10, long j11) throws C2226k {
        C4325h c4325h;
        ?? r10;
        ?? r23;
        C1255m.m2211y(!this.f14711V0);
        C4325h c4325h2 = this.f14722b0;
        if (c4325h2.m6590r()) {
            ByteBuffer byteBuffer = c4325h2.f6118d;
            int i10 = this.f14694G0;
            int i11 = c4325h2.f14657k;
            long j12 = c4325h2.f6120f;
            boolean zM6620S = m6620S(this.f32126x, c4325h2.f14656j);
            boolean zM3177e = c4325h2.m3177e(4);
            C25739r c25739r = this.f14734h0;
            c25739r.getClass();
            c4325h = c4325h2;
            if (mo4997h0(j10, j11, null, byteBuffer, i10, 0, i11, j12, zM6620S, zM3177e, c25739r)) {
                mo6624d0(c4325h.f14656j);
                c4325h.mo3180g();
            }
        }
        c4325h = c4325h2;
        if (this.f14709U0) {
            this.f14711V0 = true;
            return false;
        }
        ?? r11 = 0;
        boolean z10 = this.f14698K0;
        C1890f c1890f = this.f14720a0;
        if (z10) {
            C1255m.m2211y(c4325h.m6589q(c1890f));
            this.f14698K0 = false;
        }
        if (this.f14699L0) {
            if (c4325h.m6590r()) {
                return true;
            }
            this.f14697J0 = false;
            m6631l0();
            this.f14699L0 = false;
            m6621T();
            if (!this.f14697J0) {
                return false;
            }
        }
        C1255m.m2211y(!this.f14709U0);
        C2209b0 c2209b0 = this.f32117c;
        c2209b0.m3573a();
        c1890f.mo3180g();
        while (true) {
            c1890f.mo3180g();
            int iM12837y = m12837y(c2209b0, c1890f, r11);
            if (iM12837y == -5) {
                mo4993a0(c2209b0);
            } else if (iM12837y != -4) {
                if (iM12837y != -3) {
                    throw new IllegalStateException();
                }
                if (hasReadStreamToEnd()) {
                    m6618O().f14766f = this.f14707T0;
                }
            } else if (c1890f.m3177e(4)) {
                this.f14709U0 = true;
                m6618O().f14766f = this.f14707T0;
            } else {
                this.f14707T0 = Math.max(this.f14707T0, c1890f.f6120f);
                if (hasReadStreamToEnd() || this.f14718Z.m3177e(536870912)) {
                    m6618O().f14766f = this.f14707T0;
                }
                byte[] bArr = null;
                if (this.f14713W0) {
                    C25739r c25739r2 = this.f14732g0;
                    c25739r2.getClass();
                    this.f14734h0 = c25739r2;
                    if (Objects.equals(c25739r2.f88847o, MimeTypes.AUDIO_OPUS) && !this.f14734h0.f88850r.isEmpty()) {
                        byte[] bArr2 = this.f14734h0.f88850r.get(r11);
                        int i12 = (bArr2[10] & 255) | ((bArr2[11] & 255) << 8);
                        C25739r.a aVarM32155a = this.f14734h0.m32155a();
                        aVarM32155a.f88867I = i12;
                        this.f14734h0 = new C25739r(aVarM32155a);
                    }
                    mo4994b0(this.f14734h0, null);
                    this.f14713W0 = r11;
                }
                c1890f.m3183p();
                C25739r c25739r3 = this.f14734h0;
                if (c25739r3 != null && Objects.equals(c25739r3.f88847o, MimeTypes.AUDIO_OPUS)) {
                    if (c1890f.m3177e(268435456)) {
                        c1890f.f6116b = this.f14734h0;
                        mo4988Q(c1890f);
                    }
                    if (this.f32126x - c1890f.f6120f <= 80000) {
                        List<byte[]> list = this.f14734h0.f88850r;
                        C3170S c3170s = this.f14728e0;
                        c3170s.getClass();
                        c1890f.f6118d.getClass();
                        if (c1890f.f6118d.limit() - c1890f.f6118d.position() != 0) {
                            if (c3170s.f10406b == 2 && (list.size() == 1 || list.size() == 3)) {
                                bArr = list.get(r11);
                            }
                            ByteBuffer byteBuffer2 = c1890f.f6118d;
                            int iPosition = byteBuffer2.position();
                            int iLimit = byteBuffer2.limit();
                            int i13 = iLimit - iPosition;
                            int i14 = (i13 + 255) / 255;
                            int i15 = i14 + 27 + i13;
                            if (c3170s.f10406b == 2) {
                                int length = bArr != null ? bArr.length + 28 : 47;
                                i15 = (length == true ? 1 : 0) + 44 + i15;
                                r10 = length;
                            } else {
                                r10 = r11;
                            }
                            if (c3170s.f10405a.capacity() < i15) {
                                c3170s.f10405a = ByteBuffer.allocate(i15).order(ByteOrder.LITTLE_ENDIAN);
                            } else {
                                c3170s.f10405a.clear();
                            }
                            ByteBuffer byteBuffer3 = c3170s.f10405a;
                            if (c3170s.f10406b == 2) {
                                if (bArr != null) {
                                    C3170S.m5009a(0, 0L, byteBuffer3, 1, true);
                                    byteBuffer3.put(C7296K.m9760c(bArr.length));
                                    byteBuffer3.put(bArr);
                                    byteBuffer3.putInt(22, C0519d0.m1001o(byteBuffer3.array(), byteBuffer3.arrayOffset(), bArr.length + 28, 0));
                                    byteBuffer3.position(bArr.length + 28);
                                } else {
                                    byteBuffer3.put(C3170S.f10403d);
                                }
                                byteBuffer3.put(C3170S.f10404e);
                                r23 = r10;
                            } else {
                                r23 = r10 == true ? 1 : 0;
                                iLimit = iLimit;
                            }
                            int iM6154f = c3170s.f10407c + ((int) ((C4060K.m6154f(byteBuffer2.get(0), byteBuffer2.limit() > 1 ? byteBuffer2.get(1) : (byte) 0) * 48000) / 1000000));
                            c3170s.f10407c = iM6154f;
                            C3170S.m5009a(c3170s.f10406b, iM6154f, byteBuffer3, i14, false);
                            for (int i16 = 0; i16 < i14; i16++) {
                                if (i13 >= 255) {
                                    byteBuffer3.put((byte) -1);
                                    i13 -= 255;
                                } else {
                                    byteBuffer3.put((byte) i13);
                                    i13 = 0;
                                }
                            }
                            int i17 = iLimit;
                            while (iPosition < i17) {
                                byteBuffer3.put(byteBuffer2.get(iPosition));
                                iPosition++;
                            }
                            byteBuffer2.position(byteBuffer2.limit());
                            byteBuffer3.flip();
                            if (c3170s.f10406b == 2) {
                                byteBuffer3.putInt(r23 + 66, C0519d0.m1001o(byteBuffer3.array(), byteBuffer3.arrayOffset() + r23 + 44, byteBuffer3.limit() - byteBuffer3.position(), 0));
                            } else {
                                byteBuffer3.putInt(22, C0519d0.m1001o(byteBuffer3.array(), byteBuffer3.arrayOffset(), byteBuffer3.limit() - byteBuffer3.position(), 0));
                            }
                            c3170s.f10406b++;
                            c3170s.f10405a = byteBuffer3;
                            c1890f.mo3180g();
                            c1890f.m3182o(c3170s.f10405a.remaining());
                            c1890f.f6118d.put(c3170s.f10405a);
                            c1890f.m3183p();
                        }
                    }
                }
                if (c4325h.m6590r()) {
                    long j13 = this.f32126x;
                    if (m6620S(j13, c4325h.f14656j) == m6620S(j13, c1890f.f6120f)) {
                        if (!c4325h.m6589q(c1890f)) {
                            r11 = 0;
                        }
                    }
                } else if (!c4325h.m6589q(c1890f)) {
                    r11 = 0;
                }
                this.f14698K0 = true;
            }
            if (c4325h.m6590r()) {
                c4325h.m3183p();
            }
            return c4325h.m6590r() || this.f14709U0 || this.f14699L0;
        }
    }

    /* JADX INFO: renamed from: B */
    public abstract C2216f mo4982B(C4335r c4335r, C25739r c25739r, C25739r c25739r2, boolean z10);

    /* JADX INFO: renamed from: C */
    public C4334q mo6609C(IllegalStateException illegalStateException, C4335r c4335r) {
        return new C4334q(illegalStateException, c4335r);
    }

    /* JADX INFO: renamed from: D */
    public final void m6610D() throws C2226k {
        C0550x.m1057b("drainAndReinitializeCodec()");
        if (this.f14704Q0) {
            this.f14702O0 = 1;
            this.f14703P0 = 3;
        } else {
            C0550x.m1057b("reinitializeCodec()");
            m6629j0();
            m6621T();
        }
    }

    /* JADX INFO: renamed from: E */
    public final boolean m6611E() throws C2226k {
        if (!this.f14704Q0) {
            m6642y0();
            return true;
        }
        this.f14702O0 = 1;
        if (this.f14753y0) {
            this.f14703P0 = 3;
            return false;
        }
        this.f14703P0 = 2;
        return true;
    }

    /* JADX INFO: renamed from: F */
    public final boolean m6612F(long j10, long j11) throws C2226k {
        InterfaceC4332o interfaceC4332o = this.f14744p0;
        interfaceC4332o.getClass();
        boolean z10 = this.f14694G0 >= 0;
        MediaCodec.BufferInfo bufferInfo = this.f14724c0;
        if (!z10) {
            int iMo6569m = interfaceC4332o.mo6569m(bufferInfo);
            if (iMo6569m < 0) {
                if (iMo6569m != -2) {
                    if (this.f14689B0 && (this.f14709U0 || this.f14702O0 == 2)) {
                        m6626g0();
                    }
                    long j12 = this.f14690C0;
                    if (j12 != C16311C.TIME_UNSET) {
                        long j13 = j12 + 100;
                        this.f32121g.getClass();
                        if (j13 < System.currentTimeMillis()) {
                            m6626g0();
                            return false;
                        }
                    }
                    return false;
                }
                this.f14706S0 = true;
                InterfaceC4332o interfaceC4332o2 = this.f14744p0;
                interfaceC4332o2.getClass();
                MediaFormat mediaFormatMo6562f = interfaceC4332o2.mo6562f();
                if (!this.f14737i1.isEmpty()) {
                    AbstractC6772L<String> abstractC6772L = this.f14737i1;
                    C2208b c2208b = C2208b.f7083b;
                    HashMap map = new HashMap();
                    for (String str : abstractC6772L) {
                        if (mediaFormatMo6562f.containsKey(str)) {
                            int valueTypeForKey = mediaFormatMo6562f.getValueTypeForKey(str);
                            if (valueTypeForKey == 1) {
                                map.put(str, Integer.valueOf(mediaFormatMo6562f.getInteger(str)));
                            } else if (valueTypeForKey == 2) {
                                map.put(str, Long.valueOf(mediaFormatMo6562f.getLong(str)));
                            } else if (valueTypeForKey == 3) {
                                map.put(str, Float.valueOf(mediaFormatMo6562f.getFloat(str)));
                            } else if (valueTypeForKey == 4) {
                                map.put(str, mediaFormatMo6562f.getString(str));
                            } else if (valueTypeForKey == 5) {
                                ByteBuffer byteBuffer = mediaFormatMo6562f.getByteBuffer(str);
                                if (byteBuffer == null) {
                                    map.put(str, null);
                                } else {
                                    ByteBuffer byteBufferAllocate = ByteBuffer.allocate(byteBuffer.remaining());
                                    byteBufferAllocate.put(byteBuffer.duplicate());
                                    byteBufferAllocate.flip();
                                    map.put(str, byteBufferAllocate);
                                }
                            }
                        }
                    }
                    C2208b c2208b2 = new C2208b(map);
                    if (!c2208b2.equals(this.f14735h1)) {
                        this.f14735h1 = c2208b2;
                        mo4991Y(c2208b2);
                    }
                }
                this.f14746r0 = mediaFormatMo6562f;
                this.f14747s0 = true;
                return true;
            }
            bufferInfo.presentationTimeUs -= this.f14731f1;
            if (this.f14688A0) {
                this.f14688A0 = false;
                interfaceC4332o.mo6566j(iMo6569m);
                return true;
            }
            if (bufferInfo.size == 0 && (bufferInfo.flags & 4) != 0) {
                m6626g0();
                return false;
            }
            this.f14694G0 = iMo6569m;
            ByteBuffer byteBufferMo6570n = interfaceC4332o.mo6570n(iMo6569m);
            this.f14695H0 = byteBufferMo6570n;
            if (byteBufferMo6570n != null) {
                byteBufferMo6570n.position(bufferInfo.offset);
                this.f14695H0.limit(bufferInfo.offset + bufferInfo.size);
            }
            m6644z0(bufferInfo.presentationTimeUs);
        }
        boolean z11 = this.f14729e1 || bufferInfo.presentationTimeUs < this.f32126x;
        long j14 = this.f14721a1.f14766f;
        boolean z12 = j14 != C16311C.TIME_UNSET && j14 <= bufferInfo.presentationTimeUs;
        this.f14696I0 = z12;
        ByteBuffer byteBuffer2 = this.f14695H0;
        int i10 = this.f14694G0;
        int i11 = bufferInfo.flags;
        long j15 = bufferInfo.presentationTimeUs;
        C25739r c25739r = this.f14734h0;
        c25739r.getClass();
        if (!mo4997h0(j10, j11, interfaceC4332o, byteBuffer2, i10, i11, 1, j15, z11, z12, c25739r)) {
            return false;
        }
        mo6624d0(bufferInfo.presentationTimeUs);
        boolean z13 = (bufferInfo.flags & 4) != 0;
        if (!z13 && this.f14705R0 && this.f14696I0) {
            this.f32121g.getClass();
            this.f14690C0 = System.currentTimeMillis();
        }
        this.f14694G0 = -1;
        this.f14695H0 = null;
        if (!z13) {
            return true;
        }
        m6626g0();
        return false;
    }

    /* JADX WARN: Code duplicated, block: B:101:0x01af  */
    /* JADX WARN: Code duplicated, block: B:103:0x01b3  */
    /* JADX WARN: Code duplicated, block: B:112:0x01d1  */
    /* JADX WARN: Code duplicated, block: B:114:0x01df  */
    /* JADX WARN: Code duplicated, block: B:117:0x01e6  */
    /* JADX WARN: Code duplicated, block: B:124:0x01fa  */
    /* JADX WARN: Code duplicated, block: B:133:0x0218  */
    /* JADX WARN: Code duplicated, block: B:135:0x0226  */
    /* JADX WARN: Code duplicated, block: B:138:0x022d  */
    /* JADX WARN: Code duplicated, block: B:144:0x026e  */
    /* JADX WARN: Code duplicated, block: B:153:0x0091 A[EDGE_INSN: B:153:0x0091->B:33:0x0091 BREAK  A[LOOP:0: B:30:0x006f->B:32:0x007c], SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:154:0x01e4 A[EDGE_INSN: B:154:0x01e4->B:116:0x01e4 BREAK  A[LOOP:1: B:110:0x01c9->B:115:0x01e1], SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:156:0x01e1 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:157:0x022b A[EDGE_INSN: B:157:0x022b->B:137:0x022b BREAK  A[LOOP:2: B:131:0x0210->B:136:0x0228], SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:159:0x0228 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:17:0x0032  */
    /* JADX WARN: Code duplicated, block: B:20:0x0037  */
    /* JADX WARN: Code duplicated, block: B:23:0x0049  */
    /* JADX WARN: Code duplicated, block: B:25:0x004d  */
    /* JADX WARN: Code duplicated, block: B:27:0x006a  */
    /* JADX WARN: Code duplicated, block: B:29:0x006e  */
    /* JADX WARN: Code duplicated, block: B:32:0x007c A[LOOP:0: B:30:0x006f->B:32:0x007c, LOOP_END] */
    /* JADX WARN: Code duplicated, block: B:38:0x00b2  */
    /* JADX WARN: Code duplicated, block: B:40:0x00b8  */
    /* JADX WARN: Code duplicated, block: B:42:0x00c1  */
    /* JADX WARN: Code duplicated, block: B:44:0x00c4  */
    /* JADX WARN: Code duplicated, block: B:46:0x00c8  */
    /* JADX WARN: Code duplicated, block: B:49:0x00d1  */
    /* JADX WARN: Code duplicated, block: B:51:0x00d8  */
    /* JADX WARN: Code duplicated, block: B:53:0x00e4  */
    /* JADX WARN: Code duplicated, block: B:56:0x00ef  */
    /* JADX WARN: Code duplicated, block: B:58:0x00f3  */
    /* JADX WARN: Code duplicated, block: B:61:0x00f9  */
    /* JADX WARN: Code duplicated, block: B:63:0x0109  */
    /* JADX WARN: Code duplicated, block: B:71:0x011d  */
    /* JADX WARN: Code duplicated, block: B:74:0x0126  */
    /* JADX WARN: Code duplicated, block: B:76:0x0130 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:77:0x0132  */
    /* JADX WARN: Code duplicated, block: B:78:0x0136  */
    /* JADX WARN: Code duplicated, block: B:80:0x013a  */
    /* JADX WARN: Code duplicated, block: B:84:0x014d  */
    /* JADX WARN: Code duplicated, block: B:87:0x016d  */
    /* JADX WARN: Code duplicated, block: B:89:0x0175  */
    /* JADX WARN: Code duplicated, block: B:92:0x0188  */
    /* JADX WARN: Code duplicated, block: B:95:0x018f  */
    /* JADX WARN: Code duplicated, block: B:97:0x0195  */
    /* JADX INFO: renamed from: G */
    public final boolean m6613G() throws C2226k {
        int iPosition;
        C2209b0 c2209b0;
        int i10;
        long j10;
        boolean zM3177e;
        C1887c c1887c;
        int iMo6617K;
        long j11;
        InterfaceC9207f interfaceC9207f;
        InterfaceC9207f interfaceC9207f2;
        C25739r c25739r;
        int i11;
        byte[] bArr;
        C25737p c25737p;
        byte[] bArr2;
        C25737p.b bVar;
        C25739r c25739r2;
        int i12;
        byte[] bArr3;
        C25737p c25737p2;
        byte[] bArr4;
        C25737p.b bVar2;
        long j12;
        int i13;
        C25739r c25739r3;
        InterfaceC4332o interfaceC4332o = this.f14744p0;
        if (interfaceC4332o != null && this.f14702O0 != 2 && !this.f14709U0) {
            int i14 = this.f14693F0;
            C1890f c1890f = this.f14718Z;
            if (i14 < 0) {
                int iMo6568l = interfaceC4332o.mo6568l();
                this.f14693F0 = iMo6568l;
                if (iMo6568l >= 0) {
                    c1890f.f6118d = interfaceC4332o.mo6564h(iMo6568l);
                    c1890f.mo3180g();
                    if (this.f14702O0 == 1) {
                        if (!this.f14689B0) {
                            this.f14705R0 = true;
                            interfaceC4332o.mo6561c(this.f14693F0, 0, 0L, 4);
                            this.f14693F0 = -1;
                            c1890f.f6118d = null;
                        }
                        this.f14702O0 = 2;
                        return false;
                    }
                    if (this.f14754z0) {
                        this.f14754z0 = false;
                        ByteBuffer byteBuffer = c1890f.f6118d;
                        byteBuffer.getClass();
                        byteBuffer.put(f14687j1);
                        interfaceC4332o.mo6561c(this.f14693F0, 38, 0L, 0);
                        this.f14693F0 = -1;
                        c1890f.f6118d = null;
                        this.f14704Q0 = true;
                        return true;
                    }
                    if (this.f14701N0 == 1) {
                        i13 = 0;
                        while (true) {
                            c25739r3 = this.f14745q0;
                            c25739r3.getClass();
                            if (i13 < c25739r3.f88850r.size()) {
                                break;
                            }
                            byte[] bArr5 = this.f14745q0.f88850r.get(i13);
                            ByteBuffer byteBuffer2 = c1890f.f6118d;
                            byteBuffer2.getClass();
                            byteBuffer2.put(bArr5);
                            i13++;
                        }
                        this.f14701N0 = 2;
                    }
                    ByteBuffer byteBuffer3 = c1890f.f6118d;
                    byteBuffer3.getClass();
                    iPosition = byteBuffer3.position();
                    c2209b0 = this.f32117c;
                    c2209b0.m3573a();
                    try {
                        interfaceC4332o.mo6583d(new RunnableC4337t(this, c2209b0));
                        i10 = this.f14730f0.get();
                        if (i10 == -3) {
                            if (hasReadStreamToEnd()) {
                                m6618O().f14766f = this.f14707T0;
                                return false;
                            }
                        } else {
                            if (i10 == -5) {
                                if (this.f14701N0 == 2) {
                                    c1890f.mo3180g();
                                    this.f14701N0 = 1;
                                }
                                mo4993a0(c2209b0);
                                return true;
                            }
                            if (c1890f.m3177e(4)) {
                                if (!this.f14704Q0 || c1890f.m3177e(1)) {
                                    j10 = c1890f.f6120f;
                                    if (!mo6637r0(c1890f)) {
                                        zM3177e = c1890f.m3177e(C16311C.BUFFER_FLAG_ENCRYPTED);
                                        c1887c = c1890f.f6117c;
                                        if (zM3177e) {
                                            if (iPosition == 0) {
                                                c1887c.getClass();
                                            } else {
                                                if (c1887c.f6107d == null) {
                                                    int[] iArr = new int[1];
                                                    c1887c.f6107d = iArr;
                                                    c1887c.f6112i.numBytesOfClearData = iArr;
                                                }
                                                int[] iArr2 = c1887c.f6107d;
                                                iArr2[0] = iArr2[0] + iPosition;
                                            }
                                        }
                                        if (this.f14713W0) {
                                            c cVarM6618O = m6618O();
                                            C0505T<C25739r> c0505t = cVarM6618O.f14764d;
                                            C25739r c25739r4 = this.f14732g0;
                                            c25739r4.getClass();
                                            c0505t.m921a(j10, c25739r4);
                                            cVarM6618O.f14765e = true;
                                            this.f14713W0 = false;
                                        }
                                        this.f14707T0 = Math.max(this.f14707T0, j10);
                                        if (hasReadStreamToEnd() || c1890f.m3177e(536870912)) {
                                            m6618O().f14766f = this.f14707T0;
                                        }
                                        c1890f.m3183p();
                                        if (c1890f.m3177e(268435456)) {
                                            mo4988Q(c1890f);
                                        }
                                        if (this.f14729e1) {
                                            j12 = this.f14707T0;
                                            if (j10 <= j12) {
                                                this.f14731f1 = (j12 - j10) + 1 + this.f14731f1;
                                            }
                                            this.f14707T0 = j10;
                                            this.f14729e1 = false;
                                        }
                                        mo6625f0(c1890f);
                                        iMo6617K = mo6617K(c1890f);
                                        j11 = j10 + this.f14731f1;
                                        if (zM3177e) {
                                            interfaceC9207f = this.f14736i0;
                                            if (interfaceC9207f != null && interfaceC9207f.mo12959a().equals(C25732k.f88697e) && (c25739r2 = this.f14732g0) != null && c25739r2.f88851s != null) {
                                                i12 = 0;
                                                bArr3 = null;
                                                while (true) {
                                                    c25737p2 = this.f14732g0.f88851s;
                                                    if (i12 >= c25737p2.f88754d) {
                                                        break;
                                                    }
                                                    bVar2 = c25737p2.f88751a[i12];
                                                    if (bVar2.f88756b.equals(C25732k.f88697e)) {
                                                        bArr3 = bVar2.f88761g;
                                                    }
                                                    i12++;
                                                }
                                                if (bArr3 != null && (bArr4 = c1887c.f6104a) != null && !Arrays.equals(bArr3, bArr4)) {
                                                    byte[] bArr6 = c1887c.f6104a;
                                                    System.arraycopy(bArr3, 0, bArr6, 0, bArr6.length);
                                                }
                                            }
                                            interfaceC9207f2 = this.f14736i0;
                                            if (interfaceC9207f2 != null && interfaceC9207f2.mo12959a().equals(C25732k.f88697e) && (c25739r = this.f14732g0) != null && c25739r.f88851s != null) {
                                                i11 = 0;
                                                bArr = null;
                                                while (true) {
                                                    c25737p = this.f14732g0.f88851s;
                                                    if (i11 >= c25737p.f88754d) {
                                                        break;
                                                    }
                                                    bVar = c25737p.f88751a[i11];
                                                    if (bVar.f88756b.equals(C25732k.f88697e)) {
                                                        bArr = bVar.f88762h;
                                                    }
                                                    i11++;
                                                }
                                                if (bArr != null && (bArr2 = c1887c.f6105b) != null && !Arrays.equals(bArr, bArr2)) {
                                                    C0550x.m1057b("patchKeyIfNeeded() formatKeyId: " + C0519d0.m987c0(bArr) + " bufferKeyId: " + C0519d0.m987c0(c1887c.f6105b));
                                                    byte[] bArr7 = c1887c.f6105b;
                                                    System.arraycopy(bArr, 0, bArr7, 0, Math.min(bArr.length, bArr7.length));
                                                }
                                            }
                                            interfaceC4332o.mo6559a(this.f14693F0, c1890f.f6117c, j11, iMo6617K);
                                        } else {
                                            int i15 = this.f14693F0;
                                            ByteBuffer byteBuffer4 = c1890f.f6118d;
                                            byteBuffer4.getClass();
                                            interfaceC4332o.mo6561c(i15, byteBuffer4.limit(), j11, iMo6617K);
                                            c1890f.f6118d.limit();
                                        }
                                        this.f14693F0 = -1;
                                        c1890f.f6118d = null;
                                        this.f14704Q0 = true;
                                        this.f14701N0 = 0;
                                        this.f14719Z0.f7105c++;
                                        return true;
                                    }
                                } else {
                                    c1890f.mo3180g();
                                    if (this.f14701N0 == 2) {
                                        this.f14701N0 = 1;
                                        return true;
                                    }
                                }
                                return true;
                            }
                            m6618O().f14766f = this.f14707T0;
                            if (this.f14701N0 == 2) {
                                c1890f.mo3180g();
                                this.f14701N0 = 1;
                            }
                            this.f14709U0 = true;
                            if (!this.f14704Q0) {
                                m6626g0();
                                return false;
                            }
                            if (!this.f14689B0) {
                                this.f14705R0 = true;
                                interfaceC4332o.mo6561c(this.f14693F0, 0, 0L, 4);
                                this.f14693F0 = -1;
                                c1890f.f6118d = null;
                                return false;
                            }
                        }
                    } catch (C1890f.a e10) {
                        mo4989W(e10);
                        m6627i0(0);
                        m6614H();
                        return true;
                    }
                }
            } else {
                if (this.f14702O0 == 1) {
                    if (!this.f14689B0) {
                        this.f14705R0 = true;
                        interfaceC4332o.mo6561c(this.f14693F0, 0, 0L, 4);
                        this.f14693F0 = -1;
                        c1890f.f6118d = null;
                    }
                    this.f14702O0 = 2;
                    return false;
                }
                if (this.f14754z0) {
                    this.f14754z0 = false;
                    ByteBuffer byteBuffer5 = c1890f.f6118d;
                    byteBuffer5.getClass();
                    byteBuffer5.put(f14687j1);
                    interfaceC4332o.mo6561c(this.f14693F0, 38, 0L, 0);
                    this.f14693F0 = -1;
                    c1890f.f6118d = null;
                    this.f14704Q0 = true;
                    return true;
                }
                if (this.f14701N0 == 1) {
                    i13 = 0;
                    while (true) {
                        c25739r3 = this.f14745q0;
                        c25739r3.getClass();
                        if (i13 < c25739r3.f88850r.size()) {
                            break;
                            break;
                        }
                        byte[] bArr8 = this.f14745q0.f88850r.get(i13);
                        ByteBuffer byteBuffer6 = c1890f.f6118d;
                        byteBuffer6.getClass();
                        byteBuffer6.put(bArr8);
                        i13++;
                    }
                    this.f14701N0 = 2;
                }
                ByteBuffer byteBuffer7 = c1890f.f6118d;
                byteBuffer7.getClass();
                iPosition = byteBuffer7.position();
                c2209b0 = this.f32117c;
                c2209b0.m3573a();
                interfaceC4332o.mo6583d(new RunnableC4337t(this, c2209b0));
                i10 = this.f14730f0.get();
                if (i10 == -3) {
                    if (hasReadStreamToEnd()) {
                        m6618O().f14766f = this.f14707T0;
                        return false;
                    }
                } else {
                    if (i10 == -5) {
                        if (this.f14701N0 == 2) {
                            c1890f.mo3180g();
                            this.f14701N0 = 1;
                        }
                        mo4993a0(c2209b0);
                        return true;
                    }
                    if (c1890f.m3177e(4)) {
                        if (this.f14704Q0) {
                            j10 = c1890f.f6120f;
                            if (!mo6637r0(c1890f)) {
                                zM3177e = c1890f.m3177e(C16311C.BUFFER_FLAG_ENCRYPTED);
                                c1887c = c1890f.f6117c;
                                if (zM3177e) {
                                    if (iPosition == 0) {
                                        c1887c.getClass();
                                    } else {
                                        if (c1887c.f6107d == null) {
                                            int[] iArr3 = new int[1];
                                            c1887c.f6107d = iArr3;
                                            c1887c.f6112i.numBytesOfClearData = iArr3;
                                        }
                                        int[] iArr4 = c1887c.f6107d;
                                        iArr4[0] = iArr4[0] + iPosition;
                                    }
                                }
                                if (this.f14713W0) {
                                    c cVarM6618O2 = m6618O();
                                    C0505T<C25739r> c0505t2 = cVarM6618O2.f14764d;
                                    C25739r c25739r5 = this.f14732g0;
                                    c25739r5.getClass();
                                    c0505t2.m921a(j10, c25739r5);
                                    cVarM6618O2.f14765e = true;
                                    this.f14713W0 = false;
                                }
                                this.f14707T0 = Math.max(this.f14707T0, j10);
                                if (hasReadStreamToEnd()) {
                                    m6618O().f14766f = this.f14707T0;
                                } else {
                                    m6618O().f14766f = this.f14707T0;
                                }
                                c1890f.m3183p();
                                if (c1890f.m3177e(268435456)) {
                                    mo4988Q(c1890f);
                                }
                                if (this.f14729e1) {
                                    j12 = this.f14707T0;
                                    if (j10 <= j12) {
                                        this.f14731f1 = (j12 - j10) + 1 + this.f14731f1;
                                    }
                                    this.f14707T0 = j10;
                                    this.f14729e1 = false;
                                }
                                mo6625f0(c1890f);
                                iMo6617K = mo6617K(c1890f);
                                j11 = j10 + this.f14731f1;
                                if (zM3177e) {
                                    interfaceC9207f = this.f14736i0;
                                    if (interfaceC9207f != null) {
                                        i12 = 0;
                                        bArr3 = null;
                                        while (true) {
                                            c25737p2 = this.f14732g0.f88851s;
                                            if (i12 >= c25737p2.f88754d) {
                                                break;
                                                break;
                                            }
                                            bVar2 = c25737p2.f88751a[i12];
                                            if (bVar2.f88756b.equals(C25732k.f88697e)) {
                                                bArr3 = bVar2.f88761g;
                                            }
                                            i12++;
                                        }
                                        if (bArr3 != null) {
                                            byte[] bArr9 = c1887c.f6104a;
                                            System.arraycopy(bArr3, 0, bArr9, 0, bArr9.length);
                                        }
                                    }
                                    interfaceC9207f2 = this.f14736i0;
                                    if (interfaceC9207f2 != null) {
                                        i11 = 0;
                                        bArr = null;
                                        while (true) {
                                            c25737p = this.f14732g0.f88851s;
                                            if (i11 >= c25737p.f88754d) {
                                                break;
                                                break;
                                            }
                                            bVar = c25737p.f88751a[i11];
                                            if (bVar.f88756b.equals(C25732k.f88697e)) {
                                                bArr = bVar.f88762h;
                                            }
                                            i11++;
                                        }
                                        if (bArr != null) {
                                            C0550x.m1057b("patchKeyIfNeeded() formatKeyId: " + C0519d0.m987c0(bArr) + " bufferKeyId: " + C0519d0.m987c0(c1887c.f6105b));
                                            byte[] bArr10 = c1887c.f6105b;
                                            System.arraycopy(bArr, 0, bArr10, 0, Math.min(bArr.length, bArr10.length));
                                        }
                                    }
                                    interfaceC4332o.mo6559a(this.f14693F0, c1890f.f6117c, j11, iMo6617K);
                                } else {
                                    int i16 = this.f14693F0;
                                    ByteBuffer byteBuffer8 = c1890f.f6118d;
                                    byteBuffer8.getClass();
                                    interfaceC4332o.mo6561c(i16, byteBuffer8.limit(), j11, iMo6617K);
                                    c1890f.f6118d.limit();
                                }
                                this.f14693F0 = -1;
                                c1890f.f6118d = null;
                                this.f14704Q0 = true;
                                this.f14701N0 = 0;
                                this.f14719Z0.f7105c++;
                                return true;
                            }
                        } else {
                            j10 = c1890f.f6120f;
                            if (!mo6637r0(c1890f)) {
                                zM3177e = c1890f.m3177e(C16311C.BUFFER_FLAG_ENCRYPTED);
                                c1887c = c1890f.f6117c;
                                if (zM3177e) {
                                    if (iPosition == 0) {
                                        c1887c.getClass();
                                    } else {
                                        if (c1887c.f6107d == null) {
                                            int[] iArr5 = new int[1];
                                            c1887c.f6107d = iArr5;
                                            c1887c.f6112i.numBytesOfClearData = iArr5;
                                        }
                                        int[] iArr6 = c1887c.f6107d;
                                        iArr6[0] = iArr6[0] + iPosition;
                                    }
                                }
                                if (this.f14713W0) {
                                    c cVarM6618O3 = m6618O();
                                    C0505T<C25739r> c0505t3 = cVarM6618O3.f14764d;
                                    C25739r c25739r6 = this.f14732g0;
                                    c25739r6.getClass();
                                    c0505t3.m921a(j10, c25739r6);
                                    cVarM6618O3.f14765e = true;
                                    this.f14713W0 = false;
                                }
                                this.f14707T0 = Math.max(this.f14707T0, j10);
                                if (hasReadStreamToEnd()) {
                                    m6618O().f14766f = this.f14707T0;
                                } else {
                                    m6618O().f14766f = this.f14707T0;
                                }
                                c1890f.m3183p();
                                if (c1890f.m3177e(268435456)) {
                                    mo4988Q(c1890f);
                                }
                                if (this.f14729e1) {
                                    j12 = this.f14707T0;
                                    if (j10 <= j12) {
                                        this.f14731f1 = (j12 - j10) + 1 + this.f14731f1;
                                    }
                                    this.f14707T0 = j10;
                                    this.f14729e1 = false;
                                }
                                mo6625f0(c1890f);
                                iMo6617K = mo6617K(c1890f);
                                j11 = j10 + this.f14731f1;
                                if (zM3177e) {
                                    interfaceC9207f = this.f14736i0;
                                    if (interfaceC9207f != null) {
                                        i12 = 0;
                                        bArr3 = null;
                                        while (true) {
                                            c25737p2 = this.f14732g0.f88851s;
                                            if (i12 >= c25737p2.f88754d) {
                                                break;
                                                break;
                                            }
                                            bVar2 = c25737p2.f88751a[i12];
                                            if (bVar2.f88756b.equals(C25732k.f88697e)) {
                                                bArr3 = bVar2.f88761g;
                                            }
                                            i12++;
                                        }
                                        if (bArr3 != null) {
                                            byte[] bArr11 = c1887c.f6104a;
                                            System.arraycopy(bArr3, 0, bArr11, 0, bArr11.length);
                                        }
                                    }
                                    interfaceC9207f2 = this.f14736i0;
                                    if (interfaceC9207f2 != null) {
                                        i11 = 0;
                                        bArr = null;
                                        while (true) {
                                            c25737p = this.f14732g0.f88851s;
                                            if (i11 >= c25737p.f88754d) {
                                                break;
                                                break;
                                            }
                                            bVar = c25737p.f88751a[i11];
                                            if (bVar.f88756b.equals(C25732k.f88697e)) {
                                                bArr = bVar.f88762h;
                                            }
                                            i11++;
                                        }
                                        if (bArr != null) {
                                            C0550x.m1057b("patchKeyIfNeeded() formatKeyId: " + C0519d0.m987c0(bArr) + " bufferKeyId: " + C0519d0.m987c0(c1887c.f6105b));
                                            byte[] bArr12 = c1887c.f6105b;
                                            System.arraycopy(bArr, 0, bArr12, 0, Math.min(bArr.length, bArr12.length));
                                        }
                                    }
                                    interfaceC4332o.mo6559a(this.f14693F0, c1890f.f6117c, j11, iMo6617K);
                                } else {
                                    int i17 = this.f14693F0;
                                    ByteBuffer byteBuffer9 = c1890f.f6118d;
                                    byteBuffer9.getClass();
                                    interfaceC4332o.mo6561c(i17, byteBuffer9.limit(), j11, iMo6617K);
                                    c1890f.f6118d.limit();
                                }
                                this.f14693F0 = -1;
                                c1890f.f6118d = null;
                                this.f14704Q0 = true;
                                this.f14701N0 = 0;
                                this.f14719Z0.f7105c++;
                                return true;
                            }
                        }
                        return true;
                    }
                    m6618O().f14766f = this.f14707T0;
                    if (this.f14701N0 == 2) {
                        c1890f.mo3180g();
                        this.f14701N0 = 1;
                    }
                    this.f14709U0 = true;
                    if (!this.f14704Q0) {
                        m6626g0();
                        return false;
                    }
                    if (!this.f14689B0) {
                        this.f14705R0 = true;
                        interfaceC4332o.mo6561c(this.f14693F0, 0, 0L, 4);
                        this.f14693F0 = -1;
                        c1890f.f6118d = null;
                        return false;
                    }
                }
            }
        }
        return false;
    }

    /* JADX INFO: renamed from: H */
    public final void m6614H() {
        try {
            InterfaceC4332o interfaceC4332o = this.f14744p0;
            interfaceC4332o.getClass();
            interfaceC4332o.flush();
        } finally {
            mo6632m0();
        }
    }

    /* JADX INFO: renamed from: I */
    public final boolean m6615I() {
        if (this.f14744p0 == null) {
            return false;
        }
        C0550x.m1057b("flushOrReleaseCodec()");
        if (mo6640u0()) {
            m6629j0();
            return true;
        }
        if (mo6638s0()) {
            m6614H();
            return false;
        }
        this.f14729e1 = true;
        return false;
    }

    /* JADX INFO: renamed from: J */
    public final List<C4335r> m6616J(boolean z10) throws C4342y.b {
        C25739r c25739r = this.f14732g0;
        c25739r.getClass();
        C2084W c2084w = this.f14712W;
        ArrayList arrayListMo4985M = mo4985M(c2084w, c25739r, z10);
        if (!arrayListMo4985M.isEmpty() || !z10) {
            return arrayListMo4985M;
        }
        ArrayList arrayListMo4985M2 = mo4985M(c2084w, c25739r, false);
        if (!arrayListMo4985M2.isEmpty()) {
            C0550x.m1062g("Drm session requires secure decoder for " + c25739r.f88847o + ", but no secure decoder available. Trying to proceed with " + arrayListMo4985M2 + ".");
        }
        return arrayListMo4985M2;
    }

    /* JADX INFO: renamed from: K */
    public int mo6617K(C1890f c1890f) {
        return 0;
    }

    /* JADX INFO: renamed from: L */
    public abstract float mo4984L(float f10, C25739r c25739r, C25739r[] c25739rArr);

    /* JADX INFO: renamed from: M */
    public abstract ArrayList mo4985M(C2084W c2084w, C25739r c25739r, boolean z10) throws C4342y.b;

    /* JADX INFO: renamed from: N */
    public long mo4986N(long j10, long j11, boolean z10) {
        return super.mo6628j(j10, j11);
    }

    /* JADX INFO: renamed from: O */
    public final c m6618O() {
        ArrayDeque<c> arrayDeque = this.f14726d0;
        return !arrayDeque.isEmpty() ? arrayDeque.getLast() : this.f14721a1;
    }

    /* JADX INFO: renamed from: P */
    public abstract InterfaceC4332o.a mo4987P(C4335r c4335r, C25739r c25739r, MediaCrypto mediaCrypto, float f10);

    /* JADX INFO: renamed from: Q */
    public abstract void mo4988Q(C1890f c1890f) throws C2226k;

    /* JADX INFO: renamed from: R */
    public final void m6619R(C4335r c4335r, MediaCrypto mediaCrypto) throws Exception {
        this.f14751w0 = c4335r;
        C25739r c25739r = this.f14732g0;
        c25739r.getClass();
        String str = c4335r.f14672a;
        float f10 = this.f14743o0;
        C25739r[] c25739rArr = this.f32124k;
        c25739rArr.getClass();
        float fMo4984L = mo4984L(f10, c25739r, c25739rArr);
        if (fMo4984L <= this.f14714X) {
            fMo4984L = -1.0f;
        }
        this.f32121g.getClass();
        long jElapsedRealtime = SystemClock.elapsedRealtime();
        InterfaceC4332o.a aVarMo4987P = mo4987P(c4335r, c25739r, mediaCrypto, fMo4984L);
        int i10 = Build.VERSION.SDK_INT;
        if (i10 >= 31) {
            C2478R0 c2478r0 = this.f32120f;
            c2478r0.getClass();
            LogSessionId logSessionIdM3951a = c2478r0.m3951a();
            LogSessionId unused = LogSessionId.LOG_SESSION_ID_NONE;
            if (!logSessionIdM3951a.equals(LogSessionId.LOG_SESSION_ID_NONE)) {
                aVarMo4987P.f14666b.setString("log-session-id", logSessionIdM3951a.getStringId());
            }
        }
        try {
            Trace.beginSection("createCodec:" + str);
            InterfaceC4332o interfaceC4332oMo6575a = this.f14710V.mo6575a(aVarMo4987P);
            this.f14744p0 = interfaceC4332oMo6575a;
            this.f14691D0 = interfaceC4332oMo6575a.mo6584e(new b());
            Trace.endSection();
            this.f32121g.getClass();
            long jElapsedRealtime2 = SystemClock.elapsedRealtime();
            if (!c4335r.m6603e(this.f14708U, c25739r)) {
                String strM32154c = C25739r.m32154c(c25739r);
                Locale locale = Locale.US;
                C0550x.m1062g("Format exceeds selected codec's capabilities [" + strM32154c + ", " + str + "]");
            }
            this.f14748t0 = fMo4984L;
            this.f14745q0 = c25739r;
            String str2 = Build.MODEL;
            boolean z10 = false;
            this.f14752x0 = str2.startsWith("SM-X200") && ("OMX.sprd.h264.decoder".equals(str) || "OMX.sprd.h264.decoder.secure".equals(str));
            this.f14753y0 = str2.startsWith("SM-X200") && ("OMX.sprd.h264.decoder".equals(str) || "OMX.sprd.h264.decoder.secure".equals(str));
            if ("Amazon".equals(Build.MANUFACTURER) && "AFTS".equals(str2) && c4335r.f14677f) {
                z10 = true;
            }
            this.f14689B0 = z10;
            this.f14744p0.getClass();
            if (this.f32122h == 2) {
                this.f32121g.getClass();
                this.f14692E0 = SystemClock.elapsedRealtime() + 1000;
            }
            this.f14719Z0.f7103a++;
            long j10 = jElapsedRealtime2 - jElapsedRealtime;
            if (i10 >= 31 && !this.f14737i1.isEmpty()) {
                InterfaceC4332o interfaceC4332o = this.f14744p0;
                interfaceC4332o.getClass();
                interfaceC4332o.mo6571o(new ArrayList(this.f14737i1));
            }
            mo4990X(str, jElapsedRealtime2, j10);
        } catch (Throwable th2) {
            Trace.endSection();
            throw th2;
        }
    }

    /* JADX INFO: renamed from: S */
    public final boolean m6620S(long j10, long j11) {
        if (j11 >= j10) {
            return false;
        }
        C25739r c25739r = this.f14734h0;
        return c25739r == null || !Objects.equals(c25739r.f88847o, MimeTypes.AUDIO_OPUS) || j10 - j11 > 80000;
    }

    /* JADX WARN: Code duplicated, block: B:43:0x00bf A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:44:0x00c1  */
    /* JADX WARN: Code duplicated, block: B:46:0x00c7  */
    /* JADX WARN: Code duplicated, block: B:47:0x00dd  */
    /* JADX WARN: Code duplicated, block: B:48:0x00e4  */
    /* JADX WARN: Code duplicated, block: B:50:0x00e8  */
    /* JADX WARN: Code duplicated, block: B:58:0x0135 A[Catch: a -> 0x0145, TryCatch #0 {a -> 0x0145, blocks: (B:56:0x0131, B:58:0x0135, B:60:0x013c, B:65:0x0147, B:69:0x0154), top: B:79:0x0131 }] */
    /* JADX WARN: Code duplicated, block: B:68:0x0153  */
    /* JADX WARN: Instruction removed from duplicated block: B:46:0x00c7, please report this as an issue */
    /* JADX INFO: renamed from: T */
    public final void m6621T() throws C2226k {
        C25739r c25739r;
        InterfaceC9207f interfaceC9207f;
        InterfaceC9207f.a error;
        if (this.f14744p0 != null || this.f14697J0 || (c25739r = this.f14732g0) == null) {
            return;
        }
        boolean z10 = true;
        boolean z11 = this.f14738j0 == null && mo5006v0(c25739r);
        String str = c25739r.f88847o;
        if (z11) {
            this.f14697J0 = false;
            m6631l0();
            boolean zEquals = MimeTypes.AUDIO_AAC.equals(str);
            C4325h c4325h = this.f14722b0;
            if (zEquals || MimeTypes.AUDIO_MPEG.equals(str) || MimeTypes.AUDIO_OPUS.equals(str)) {
                c4325h.getClass();
                c4325h.f14658l = 32;
            } else {
                c4325h.getClass();
                c4325h.f14658l = 1;
            }
            this.f14697J0 = true;
            return;
        }
        C0550x.m1057b("maybeInitCodecOrBypass()");
        m6634o0(this.f14738j0);
        if (this.f14736i0 != null) {
            StringBuilder sb2 = new StringBuilder("initMediaCryptoIfDrmSessionReady() mediaCrypto: ");
            sb2.append(this.f14740l0);
            sb2.append(" codecDrmSession: ");
            sb2.append(this.f14736i0);
            sb2.append(" mimeType: ");
            C25739r c25739r2 = this.f14732g0;
            c25739r2.getClass();
            sb2.append(c25739r2.f88847o);
            C0550x.m1057b(sb2.toString());
            C1255m.m2211y(this.f14740l0 == null);
            InterfaceC9207f interfaceC9207f2 = this.f14736i0;
            InterfaceC1886b interfaceC1886bMo12960b = interfaceC9207f2.mo12960b();
            if (C9218q.f32432c && (interfaceC1886bMo12960b instanceof C9218q)) {
                int state = interfaceC9207f2.getState();
                if (state == 1) {
                    InterfaceC9207f.a error2 = interfaceC9207f2.getError();
                    error2.getClass();
                    throw m12836o(error2, this.f14732g0, false, error2.f32407a);
                }
                if (state == 4) {
                    if (interfaceC1886bMo12960b == null) {
                        error = interfaceC9207f2.getError();
                        if (error != null) {
                            C0550x.m1057b("initMediaCryptoIfDrmSessionReady() drmError: " + error.getMessage());
                        } else {
                            C0550x.m1057b("initMediaCryptoIfDrmSessionReady() The drm session isn't open yet");
                        }
                    } else if (interfaceC1886bMo12960b instanceof C9218q) {
                        C9218q c9218q = (C9218q) interfaceC1886bMo12960b;
                        byte[] bArr = c9218q.f32434b;
                        UUID uuid = c9218q.f32433a;
                        C0550x.m1057b("initMediaCryptoIfDrmSessionReady() creating MediaCrypto with uuid: " + uuid + " sessionId: " + Base64.encodeToString(bArr, 2));
                        this.f14740l0 = new MediaCrypto(uuid, bArr);
                    }
                    interfaceC9207f = this.f14736i0;
                    if (interfaceC9207f == null) {
                        z10 = false;
                    } else {
                        z10 = false;
                    }
                    m6622U(this.f14740l0, z10);
                }
            } else {
                if (interfaceC1886bMo12960b == null) {
                    error = interfaceC9207f2.getError();
                    if (error != null) {
                        C0550x.m1057b("initMediaCryptoIfDrmSessionReady() drmError: " + error.getMessage());
                    } else {
                        C0550x.m1057b("initMediaCryptoIfDrmSessionReady() The drm session isn't open yet");
                    }
                } else if (interfaceC1886bMo12960b instanceof C9218q) {
                    C9218q c9218q2 = (C9218q) interfaceC1886bMo12960b;
                    byte[] bArr2 = c9218q2.f32434b;
                    UUID uuid2 = c9218q2.f32433a;
                    try {
                        C0550x.m1057b("initMediaCryptoIfDrmSessionReady() creating MediaCrypto with uuid: " + uuid2 + " sessionId: " + Base64.encodeToString(bArr2, 2));
                        this.f14740l0 = new MediaCrypto(uuid2, bArr2);
                    } catch (MediaCryptoException e10) {
                        C0550x.m1057b("initMediaCryptoIfDrmSessionReady() ERROR msg: " + e10.getMessage());
                        throw m12836o(e10, this.f14732g0, false, 6006);
                    }
                }
                try {
                    interfaceC9207f = this.f14736i0;
                    if (interfaceC9207f == null && (interfaceC9207f.getState() == 3 || this.f14736i0.getState() == 4)) {
                        InterfaceC9207f interfaceC9207f3 = this.f14736i0;
                        str.getClass();
                        if (!interfaceC9207f3.mo12963e(str)) {
                            z10 = false;
                        }
                    } else {
                        z10 = false;
                    }
                    m6622U(this.f14740l0, z10);
                } catch (a e11) {
                    throw m12836o(e11, c25739r, false, 4001);
                }
            }
        } else {
            interfaceC9207f = this.f14736i0;
            if (interfaceC9207f == null) {
                z10 = false;
            } else {
                z10 = false;
            }
            m6622U(this.f14740l0, z10);
        }
        MediaCrypto mediaCrypto = this.f14740l0;
        if (mediaCrypto == null || this.f14744p0 != null) {
            return;
        }
        mediaCrypto.release();
        this.f14740l0 = null;
    }

    /* JADX INFO: renamed from: U */
    public final void m6622U(MediaCrypto mediaCrypto, boolean z10) throws C2226k, a {
        C25739r c25739r = this.f14732g0;
        c25739r.getClass();
        C0550x.m1057b("maybeInitCodecOrBypass() inputFormat: " + c25739r);
        if (this.f14749u0 == null) {
            try {
                List<C4335r> listM6616J = m6616J(z10);
                this.f14749u0 = new ArrayDeque<>();
                ArrayList arrayList = (ArrayList) listM6616J;
                if (!arrayList.isEmpty()) {
                    this.f14749u0.add((C4335r) arrayList.get(0));
                }
                this.f14750v0 = null;
            } catch (C4342y.b e10) {
                throw new a(c25739r, e10, z10, -49998);
            }
        }
        if (this.f14749u0.isEmpty()) {
            throw new a(c25739r, null, z10, -49999);
        }
        ArrayDeque<C4335r> arrayDeque = this.f14749u0;
        arrayDeque.getClass();
        while (this.f14744p0 == null) {
            C4335r c4335rPeekFirst = arrayDeque.peekFirst();
            c4335rPeekFirst.getClass();
            if (!mo6623V(c25739r) || !mo6639t0(c4335rPeekFirst)) {
                return;
            }
            try {
                m6619R(c4335rPeekFirst, mediaCrypto);
            } catch (Exception e11) {
                C0550x.m1063h("Failed to initialize decoder: " + c4335rPeekFirst, e11);
                arrayDeque.removeFirst();
                a aVar = new a("Decoder init failed: " + c4335rPeekFirst.f14672a + ", " + c25739r, e11, c25739r.f88847o, z10, c4335rPeekFirst, e11 instanceof MediaCodec.CodecException ? ((MediaCodec.CodecException) e11).getDiagnosticInfo() : null);
                mo4989W(aVar);
                a aVar2 = this.f14750v0;
                if (aVar2 == null) {
                    this.f14750v0 = aVar;
                } else {
                    this.f14750v0 = new a(aVar2.getMessage(), aVar2.getCause(), aVar2.f14755a, aVar2.f14756b, aVar2.f14757c, aVar2.f14758d);
                }
                if (arrayDeque.isEmpty()) {
                    throw this.f14750v0;
                }
            }
        }
        this.f14749u0 = null;
    }

    /* JADX INFO: renamed from: V */
    public boolean mo6623V(C25739r c25739r) throws C2226k {
        return true;
    }

    /* JADX INFO: renamed from: W */
    public abstract void mo4989W(Exception exc);

    /* JADX INFO: renamed from: X */
    public abstract void mo4990X(String str, long j10, long j11);

    /* JADX INFO: renamed from: Y */
    public abstract void mo4991Y(C2208b c2208b);

    /* JADX INFO: renamed from: Z */
    public abstract void mo4992Z(String str);

    @Override // androidx.media3.exoplayer.InterfaceC9235k
    /* JADX INFO: renamed from: a */
    public final int mo5814a(C25739r c25739r) throws C2226k {
        try {
            return mo5007w0(this.f14712W, c25739r);
        } catch (C4342y.b e10) {
            throw m12836o(e10, c25739r, false, 4002);
        }
    }

    /* JADX WARN: Code duplicated, block: B:12:0x0032  */
    /* JADX WARN: Code duplicated, block: B:32:0x0063  */
    /* JADX WARN: Code duplicated, block: B:34:0x006b  */
    /* JADX WARN: Code duplicated, block: B:91:0x013f  */
    /* JADX WARN: Code duplicated, block: B:96:0x014b  */
    /* JADX WARN: Code restructure failed: missing block: B:78:0x0118, code lost:
    
        if (r4.mo12963e(r3) != false) goto L131;
     */
    /* JADX INFO: renamed from: a0 */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public C2216f mo4993a0(C2209b0 c2209b0) throws C2226k {
        C25739r c25739r;
        int i10;
        InterfaceC1886b interfaceC1886bMo12960b;
        InterfaceC1886b interfaceC1886bMo12960b2;
        Pair<Integer, Integer> pairM1032b;
        String str;
        this.f14713W0 = true;
        C25739r c25739r2 = (C25739r) c2209b0.f7086b;
        c25739r2.getClass();
        String str2 = c25739r2.f88847o;
        if (str2 == null) {
            throw m12836o(new IllegalArgumentException("Sample MIME type is null."), c25739r2, false, 4005);
        }
        if (!str2.equals(MimeTypes.VIDEO_AV1) && !str2.equals(MimeTypes.VIDEO_VP9)) {
            if (str2.equals(MimeTypes.VIDEO_DOLBY_VISION)) {
                byte[] bArr = C0534l.f1769a;
                if (str2.equals(MimeTypes.VIDEO_DOLBY_VISION) && (pairM1032b = C0534l.m1032b(c25739r2)) != null) {
                    int iIntValue = ((Integer) pairM1032b.first).intValue();
                    if (iIntValue == 16 || iIntValue == 32 || iIntValue == 256) {
                        str = MimeTypes.VIDEO_H265;
                    } else if (iIntValue == 512) {
                        str = MimeTypes.VIDEO_H264;
                    } else if (iIntValue != 1024) {
                        str = null;
                    } else {
                        str = MimeTypes.VIDEO_AV1;
                    }
                } else {
                    str = null;
                }
                if (Objects.equals(str, MimeTypes.VIDEO_AV1)) {
                    if (c25739r2.f88850r.isEmpty()) {
                        C25739r.a aVarM32155a = c25739r2.m32155a();
                        aVarM32155a.f88896q = null;
                        c25739r = new C25739r(aVarM32155a);
                    }
                }
            }
            c25739r = c25739r2;
        } else if (c25739r2.f88850r.isEmpty()) {
            c25739r = c25739r2;
        } else {
            C25739r.a aVarM32155a2 = c25739r2.m32155a();
            aVarM32155a2.f88896q = null;
            c25739r = new C25739r(aVarM32155a2);
        }
        m6636q0((InterfaceC9207f) c2209b0.f7085a);
        this.f14732g0 = c25739r;
        if (this.f14697J0) {
            this.f14699L0 = true;
            return null;
        }
        InterfaceC4332o interfaceC4332o = this.f14744p0;
        if (interfaceC4332o == null) {
            this.f14749u0 = null;
            m6621T();
            return null;
        }
        C4335r c4335r = this.f14751w0;
        c4335r.getClass();
        C25739r c25739r3 = this.f14745q0;
        c25739r3.getClass();
        InterfaceC9207f interfaceC9207f = this.f14736i0;
        InterfaceC9207f interfaceC9207f2 = this.f14738j0;
        if (interfaceC9207f != interfaceC9207f2) {
            if (interfaceC9207f2 != null && interfaceC9207f != null && (interfaceC1886bMo12960b = interfaceC9207f2.mo12960b()) != null && (interfaceC1886bMo12960b2 = interfaceC9207f.mo12960b()) != null && interfaceC1886bMo12960b.getClass().equals(interfaceC1886bMo12960b2.getClass())) {
                if (interfaceC1886bMo12960b instanceof C9218q) {
                    if (interfaceC9207f2.mo12959a().equals(interfaceC9207f.mo12959a())) {
                        UUID uuid = C25732k.f88698f;
                        if (!uuid.equals(interfaceC9207f.mo12959a()) && !uuid.equals(interfaceC9207f2.mo12959a())) {
                            if (!c4335r.f14677f) {
                                if (interfaceC9207f2.getState() != 2) {
                                    if (interfaceC9207f2.getState() == 3 || interfaceC9207f2.getState() == 4) {
                                        String str3 = c25739r.f88847o;
                                        str3.getClass();
                                    }
                                }
                            }
                        }
                    }
                }
            }
            m6610D();
            return new C2216f(c4335r.f14672a, c25739r3, c25739r, 0, 128);
        }
        boolean z10 = this.f14738j0 != this.f14736i0;
        C2216f c2216fMo4982B = mo4982B(c4335r, c25739r3, c25739r, m6618O().f14765e);
        int i11 = c2216fMo4982B.f7129d;
        if (i11 != 0) {
            if (i11 != 1) {
                if (i11 != 2) {
                    if (i11 != 3) {
                        throw new IllegalStateException();
                    }
                    if (m6641x0(c25739r)) {
                        this.f14745q0 = c25739r;
                        if (z10 && !m6611E()) {
                            i10 = 2;
                        }
                    } else {
                        i10 = 16;
                    }
                } else if (m6641x0(c25739r)) {
                    this.f14700M0 = true;
                    this.f14701N0 = 1;
                    this.f14754z0 = false;
                    this.f14745q0 = c25739r;
                    if (z10 && !m6611E()) {
                        i10 = 2;
                    }
                } else {
                    i10 = 16;
                }
            } else if (m6641x0(c25739r)) {
                this.f14745q0 = c25739r;
                if (z10) {
                    if (!m6611E()) {
                        i10 = 2;
                    }
                } else if (this.f14704Q0) {
                    this.f14702O0 = 1;
                    if (this.f14753y0) {
                        this.f14703P0 = 3;
                        i10 = 2;
                    } else {
                        this.f14703P0 = 1;
                    }
                }
            } else {
                i10 = 16;
            }
            return (i11 != 0 || (this.f14744p0 == interfaceC4332o && this.f14703P0 != 3)) ? c2216fMo4982B : new C2216f(c4335r.f14672a, c25739r3, c25739r, 0, i10);
        }
        m6610D();
        i10 = 0;
        if (i11 != 0) {
        }
    }

    /* JADX INFO: renamed from: b0 */
    public abstract void mo4994b0(C25739r c25739r, MediaFormat mediaFormat) throws C2226k;

    /* JADX INFO: renamed from: d0 */
    public void mo6624d0(long j10) {
        this.f14723b1 = j10;
        while (true) {
            ArrayDeque<c> arrayDeque = this.f14726d0;
            if (arrayDeque.isEmpty() || j10 < arrayDeque.peek().f14761a) {
                return;
            }
            c cVarPoll = arrayDeque.poll();
            cVarPoll.getClass();
            m6635p0(cVarPoll);
            mo4996e0();
        }
    }

    /* JADX INFO: renamed from: e0 */
    public abstract void mo4996e0();

    /* JADX INFO: renamed from: g0 */
    public final void m6626g0() throws C2226k {
        int i10 = this.f14703P0;
        if (i10 == 1) {
            m6614H();
            return;
        }
        if (i10 == 2) {
            m6614H();
            m6642y0();
        } else if (i10 != 3) {
            this.f14711V0 = true;
            mo4998k0();
        } else {
            C0550x.m1057b("reinitializeCodec()");
            m6629j0();
            m6621T();
        }
    }

    /* JADX INFO: renamed from: h0 */
    public abstract boolean mo4997h0(long j10, long j11, InterfaceC4332o interfaceC4332o, ByteBuffer byteBuffer, int i10, int i11, int i12, long j12, boolean z10, boolean z11, C25739r c25739r) throws C2226k;

    @Override // androidx.media3.exoplayer.AbstractC9198a, androidx.media3.exoplayer.C9232i.b
    public void handleMessage(int i10, Object obj) throws C2226k {
        if (i10 == 11) {
            InterfaceC9234j.a aVar = (InterfaceC9234j.a) obj;
            aVar.getClass();
            this.f14739k0 = aVar;
            return;
        }
        if (i10 != 21) {
            if (i10 != 22) {
                return;
            }
            int i11 = Build.VERSION.SDK_INT;
            obj.getClass();
            AbstractC6772L<String> abstractC6772L = (AbstractC6772L) obj;
            if (this.f14737i1.equals(abstractC6772L)) {
                return;
            }
            if (i11 >= 31) {
                HashSet hashSet = new HashSet(abstractC6772L);
                HashSet hashSet2 = new HashSet();
                AbstractC6837z0<String> it = this.f14737i1.iterator();
                while (it.hasNext()) {
                    String next = it.next();
                    if (!hashSet.remove(next)) {
                        hashSet2.add(next);
                    }
                }
                InterfaceC4332o interfaceC4332o = this.f14744p0;
                if (interfaceC4332o != null) {
                    if (!hashSet2.isEmpty()) {
                        interfaceC4332o.mo6572p(new ArrayList(hashSet2));
                    }
                    if (!hashSet.isEmpty()) {
                        interfaceC4332o.mo6571o(new ArrayList(hashSet));
                    }
                }
            }
            this.f14737i1 = abstractC6772L;
            return;
        }
        obj.getClass();
        C2208b c2208b = (C2208b) obj;
        this.f14733g1 = c2208b;
        InterfaceC4332o interfaceC4332o2 = this.f14744p0;
        if (interfaceC4332o2 != null) {
            Bundle bundle = new Bundle();
            for (Map.Entry<String, Object> entry : c2208b.f7084a.entrySet()) {
                String key = entry.getKey();
                Object value = entry.getValue();
                if (value != null) {
                    if (value instanceof Integer) {
                        bundle.putInt(key, ((Integer) value).intValue());
                    } else if (value instanceof Long) {
                        bundle.putLong(key, ((Long) value).longValue());
                    } else if (value instanceof Float) {
                        bundle.putFloat(key, ((Float) value).floatValue());
                    } else if (value instanceof String) {
                        bundle.putString(key, (String) value);
                    } else if (value instanceof ByteBuffer) {
                        ByteBuffer byteBuffer = (ByteBuffer) value;
                        byte[] bArr = new byte[byteBuffer.remaining()];
                        byteBuffer.duplicate().get(bArr);
                        bundle.putByteArray(key, bArr);
                    }
                }
            }
            interfaceC4332o2.mo6560b(bundle);
        }
    }

    /* JADX INFO: renamed from: i0 */
    public final boolean m6627i0(int i10) throws C2226k {
        C2209b0 c2209b0 = this.f32117c;
        c2209b0.m3573a();
        C1890f c1890f = this.f14716Y;
        c1890f.mo3180g();
        int iM12837y = m12837y(c2209b0, c1890f, i10 | 4);
        if (iM12837y == -5) {
            mo4993a0(c2209b0);
            return true;
        }
        if (iM12837y != -4 || !c1890f.m3177e(4)) {
            return false;
        }
        this.f14709U0 = true;
        m6626g0();
        return false;
    }

    @Override // androidx.media3.exoplayer.InterfaceC9234j
    /* JADX INFO: renamed from: j */
    public final long mo6628j(long j10, long j11) {
        return mo4986N(j10, j11, this.f14691D0);
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX INFO: renamed from: j0 */
    public final void m6629j0() {
        C0550x.m1057b("releaseCodec()");
        try {
            InterfaceC4332o interfaceC4332o = this.f14744p0;
            if (interfaceC4332o != null) {
                interfaceC4332o.release();
                this.f14719Z0.f7104b++;
                C4335r c4335r = this.f14751w0;
                c4335r.getClass();
                mo4992Z(c4335r.f14672a);
            }
            this.f14744p0 = null;
            try {
                MediaCrypto mediaCrypto = this.f14740l0;
                if (mediaCrypto != null) {
                    mediaCrypto.release();
                }
            } finally {
                this.f14740l0 = null;
                m6634o0(null);
                m6633n0();
            }
        } catch (Throwable th2) {
            this.f14744p0 = null;
            try {
                MediaCrypto mediaCrypto2 = this.f14740l0;
                if (mediaCrypto2 != null) {
                    mediaCrypto2.release();
                }
                throw th2;
            } finally {
                this.f14740l0 = null;
                m6634o0(null);
                m6633n0();
            }
        }
    }

    /* JADX INFO: renamed from: k0 */
    public abstract void mo4998k0() throws C2226k;

    @Override // androidx.media3.exoplayer.InterfaceC9234j
    /* JADX INFO: renamed from: l */
    public void mo6630l(float f10, float f11) throws C2226k {
        this.f14742n0 = f10;
        this.f14743o0 = f11;
        m6641x0(this.f14745q0);
    }

    /* JADX INFO: renamed from: l0 */
    public final void m6631l0() {
        this.f14707T0 = C16311C.TIME_UNSET;
        m6618O().f14766f = C16311C.TIME_UNSET;
        this.f14723b1 = C16311C.TIME_UNSET;
        this.f14699L0 = false;
        this.f14722b0.mo3180g();
        this.f14720a0.mo3180g();
        this.f14698K0 = false;
        C3170S c3170s = this.f14728e0;
        c3170s.getClass();
        c3170s.f10405a = InterfaceC0057l.f162a;
        c3170s.f10407c = 0;
        c3170s.f10406b = 2;
    }

    /* JADX INFO: renamed from: m0 */
    public void mo6632m0() {
        this.f14693F0 = -1;
        this.f14718Z.f6118d = null;
        this.f14694G0 = -1;
        this.f14695H0 = null;
        this.f14707T0 = C16311C.TIME_UNSET;
        m6618O().f14766f = C16311C.TIME_UNSET;
        this.f14723b1 = C16311C.TIME_UNSET;
        this.f14692E0 = C16311C.TIME_UNSET;
        this.f14705R0 = false;
        this.f14690C0 = C16311C.TIME_UNSET;
        this.f14704Q0 = false;
        this.f14754z0 = false;
        this.f14688A0 = false;
        this.f14696I0 = false;
        this.f14702O0 = 0;
        this.f14703P0 = 0;
        this.f14701N0 = this.f14700M0 ? 1 : 0;
        this.f14729e1 = false;
        this.f14731f1 = 0L;
    }

    /* JADX INFO: renamed from: n0 */
    public final void m6633n0() {
        mo6632m0();
        this.f14717Y0 = null;
        this.f14749u0 = null;
        this.f14751w0 = null;
        this.f14745q0 = null;
        this.f14746r0 = null;
        this.f14747s0 = false;
        this.f14706S0 = false;
        this.f14748t0 = -1.0f;
        this.f14752x0 = false;
        this.f14753y0 = false;
        this.f14689B0 = false;
        this.f14691D0 = false;
        this.f14700M0 = false;
        this.f14701N0 = 0;
    }

    /* JADX INFO: renamed from: o0 */
    public final void m6634o0(InterfaceC9207f interfaceC9207f) {
        if (interfaceC9207f != null) {
            C0550x.m1057b("setCodecDrmSession() sessionState: " + interfaceC9207f.getState() + " uuid: " + interfaceC9207f.mo12959a());
        }
        InterfaceC9207f interfaceC9207f2 = this.f14736i0;
        if (interfaceC9207f2 != interfaceC9207f) {
            if (interfaceC9207f != null) {
                interfaceC9207f.mo12961c(null);
            }
            if (interfaceC9207f2 != null) {
                interfaceC9207f2.mo12962d(null);
            }
        }
        this.f14736i0 = interfaceC9207f;
    }

    @Override // androidx.media3.exoplayer.AbstractC9198a
    /* JADX INFO: renamed from: p */
    public void mo4999p() {
        this.f14732g0 = null;
        m6635p0(c.f14760g);
        this.f14726d0.clear();
        if (!this.f14697J0) {
            m6615I();
        } else {
            this.f14697J0 = false;
            m6631l0();
        }
    }

    /* JADX INFO: renamed from: p0 */
    public final void m6635p0(c cVar) {
        this.f14721a1 = cVar;
        long j10 = cVar.f14763c;
        if (j10 != C16311C.TIME_UNSET) {
            this.f14725c1 = true;
            mo4995c0(j10);
        }
    }

    /* JADX INFO: renamed from: q0 */
    public final void m6636q0(InterfaceC9207f interfaceC9207f) {
        if (interfaceC9207f != null) {
            C0550x.m1057b("setCodecDrmSession() sessionState: " + interfaceC9207f.getState() + " uuid: " + interfaceC9207f.mo12959a());
        }
        InterfaceC9207f interfaceC9207f2 = this.f14738j0;
        if (interfaceC9207f2 != interfaceC9207f) {
            if (interfaceC9207f != null) {
                interfaceC9207f.mo12961c(null);
            }
            if (interfaceC9207f2 != null) {
                interfaceC9207f2.mo12962d(null);
            }
        }
        this.f14738j0 = interfaceC9207f;
    }

    @Override // androidx.media3.exoplayer.AbstractC9198a
    /* JADX INFO: renamed from: r */
    public void mo5001r(long j10, boolean z10, boolean z11) throws C2226k {
        ArrayDeque<c> arrayDeque = this.f14726d0;
        if (!arrayDeque.isEmpty()) {
            this.f14721a1 = arrayDeque.getLast();
        }
        arrayDeque.clear();
        if (z11) {
            this.f14709U0 = false;
            this.f14711V0 = false;
            this.f14715X0 = false;
            if (this.f14697J0) {
                m6631l0();
            } else if (m6615I()) {
                m6621T();
            }
            if (this.f14721a1.f14764d.m928h() > 0) {
                this.f14713W0 = true;
            }
            this.f14721a1.f14764d.m922b();
            this.f14721a1.f14765e = false;
        }
    }

    /* JADX INFO: renamed from: r0 */
    public boolean mo6637r0(C1890f c1890f) {
        return false;
    }

    @Override // androidx.media3.exoplayer.InterfaceC9234j
    public void render(long j10, long j11) throws C2226k {
        boolean z10;
        boolean z11;
        boolean z12 = false;
        if (this.f14715X0) {
            this.f14715X0 = false;
            m6626g0();
        }
        C2226k c2226k = this.f14717Y0;
        if (c2226k != null) {
            this.f14717Y0 = null;
            throw c2226k;
        }
        try {
            if (this.f14711V0) {
                mo4998k0();
                return;
            }
            if (this.f14732g0 != null || m6627i0(2)) {
                m6621T();
                if (this.f14697J0) {
                    Trace.beginSection("bypassRender");
                    while (m6608A(j10, j11)) {
                    }
                    Trace.endSection();
                } else if (this.f14744p0 != null) {
                    this.f32121g.getClass();
                    long jElapsedRealtime = SystemClock.elapsedRealtime();
                    Trace.beginSection("drainAndFeed");
                    while (m6612F(j10, j11)) {
                        long j12 = this.f14741m0;
                        if (j12 != C16311C.TIME_UNSET) {
                            this.f32121g.getClass();
                            z11 = SystemClock.elapsedRealtime() - jElapsedRealtime < j12;
                        }
                        if (!z11) {
                            break;
                        }
                    }
                    while (m6613G()) {
                        long j13 = this.f14741m0;
                        if (j13 != C16311C.TIME_UNSET) {
                            this.f32121g.getClass();
                            z10 = SystemClock.elapsedRealtime() - jElapsedRealtime < j13;
                        }
                        if (!z10) {
                            break;
                        }
                    }
                    Trace.endSection();
                } else {
                    C2214e c2214e = this.f14719Z0;
                    int i10 = c2214e.f7106d;
                    InterfaceC4966J interfaceC4966J = this.f32123j;
                    interfaceC4966J.getClass();
                    c2214e.f7106d = i10 + interfaceC4966J.skipData(j10 - this.f32125l);
                    m6627i0(1);
                }
                synchronized (this.f14719Z0) {
                }
            }
        } catch (MediaCodec.CryptoException e10) {
            throw m12836o(e10, this.f14732g0, false, C0519d0.m1009w(e10.getErrorCode()));
        } catch (IllegalStateException e11) {
            boolean z13 = e11 instanceof MediaCodec.CodecException;
            if (!z13) {
                StackTraceElement[] stackTrace = e11.getStackTrace();
                if (stackTrace.length <= 0 || !stackTrace[0].getClassName().equals("android.media.MediaCodec")) {
                    throw e11;
                }
            }
            mo4989W(e11);
            if (z13 && ((MediaCodec.CodecException) e11).isRecoverable()) {
                z12 = true;
            }
            if (z12) {
                m6629j0();
            }
            C4334q c4334qMo6609C = mo6609C(e11, this.f14751w0);
            throw m12836o(c4334qMo6609C, this.f14732g0, z12, c4334qMo6609C.f14671a == 1101 ? 4006 : 4003);
        }
    }

    /* JADX INFO: renamed from: s0 */
    public boolean mo6638s0() {
        return true;
    }

    @Override // androidx.media3.exoplayer.AbstractC9198a, androidx.media3.exoplayer.InterfaceC9235k
    public final int supportsMixedMimeTypeAdaptation() {
        return 8;
    }

    /* JADX INFO: renamed from: t0 */
    public boolean mo6639t0(C4335r c4335r) {
        return true;
    }

    /* JADX INFO: renamed from: u0 */
    public boolean mo6640u0() {
        int i10 = this.f14703P0;
        if (i10 == 3 || ((this.f14752x0 && !this.f14706S0) || (this.f14753y0 && this.f14705R0))) {
            return true;
        }
        if (i10 != 2) {
            return false;
        }
        try {
            m6642y0();
            return false;
        } catch (C2226k e10) {
            C0550x.m1063h("Failed to update the DRM session, releasing the codec instead.", e10);
            return true;
        }
    }

    /* JADX INFO: renamed from: v0 */
    public boolean mo5006v0(C25739r c25739r) {
        return false;
    }

    /* JADX WARN: Code restructure failed: missing block: B:15:0x003a, code lost:
    
        if (r4 >= r0) goto L16;
     */
    @Override // androidx.media3.exoplayer.AbstractC9198a
    /* JADX INFO: renamed from: w */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public void mo5815w(C25739r[] c25739rArr, long j10, long j11, InterfaceC4999v.b bVar) throws C2226k {
        if (this.f14721a1.f14763c == C16311C.TIME_UNSET) {
            m6635p0(new c(C16311C.TIME_UNSET, j10, j11));
            if (this.f14727d1) {
                mo4996e0();
                return;
            }
            return;
        }
        ArrayDeque<c> arrayDeque = this.f14726d0;
        if (arrayDeque.isEmpty()) {
            long j12 = this.f14707T0;
            if (j12 != C16311C.TIME_UNSET) {
                long j13 = this.f14723b1;
                if (j13 != C16311C.TIME_UNSET) {
                }
            }
            m6635p0(new c(C16311C.TIME_UNSET, j10, j11));
            if (this.f14721a1.f14763c != C16311C.TIME_UNSET) {
                mo4996e0();
                return;
            }
            return;
        }
        arrayDeque.add(new c(this.f14707T0, j10, j11));
    }

    /* JADX INFO: renamed from: w0 */
    public abstract int mo5007w0(C2084W c2084w, C25739r c25739r) throws C4342y.b;

    /* JADX INFO: renamed from: x0 */
    public final boolean m6641x0(C25739r c25739r) throws C2226k {
        if (this.f14744p0 != null && this.f14703P0 != 3 && this.f32122h != 0) {
            float f10 = this.f14743o0;
            c25739r.getClass();
            C25739r[] c25739rArr = this.f32124k;
            c25739rArr.getClass();
            float fMo4984L = mo4984L(f10, c25739r, c25739rArr);
            float f11 = this.f14748t0;
            if (f11 != fMo4984L) {
                if (fMo4984L == -1.0f) {
                    m6610D();
                    return false;
                }
                if (f11 != -1.0f || fMo4984L > this.f14714X) {
                    Bundle bundle = new Bundle();
                    bundle.putFloat("operating-rate", fMo4984L);
                    InterfaceC4332o interfaceC4332o = this.f14744p0;
                    interfaceC4332o.getClass();
                    interfaceC4332o.mo6560b(bundle);
                    this.f14748t0 = fMo4984L;
                }
            }
        }
        return true;
    }

    /* JADX INFO: renamed from: y0 */
    public final void m6642y0() throws C2226k {
        C0550x.m1057b("updateDrmSessionV()");
        InterfaceC9207f interfaceC9207f = this.f14738j0;
        interfaceC9207f.getClass();
        InterfaceC1886b interfaceC1886bMo12960b = interfaceC9207f.mo12960b();
        if (interfaceC1886bMo12960b instanceof C9218q) {
            try {
                MediaCrypto mediaCrypto = this.f14740l0;
                mediaCrypto.getClass();
                mediaCrypto.setMediaDrmSession(((C9218q) interfaceC1886bMo12960b).f32434b);
            } catch (MediaCryptoException e10) {
                throw m12836o(e10, this.f14732g0, false, 6006);
            }
        }
        m6634o0(this.f14738j0);
        this.f14702O0 = 0;
        this.f14703P0 = 0;
    }

    /* JADX INFO: renamed from: z */
    public final void m6643z(MediaFormat mediaFormat) {
        for (Map.Entry<String, Object> entry : this.f14733g1.f7084a.entrySet()) {
            String key = entry.getKey();
            Object value = entry.getValue();
            if (value == null) {
                mediaFormat.setString(key, null);
            } else if (value instanceof Integer) {
                mediaFormat.setInteger(key, ((Integer) value).intValue());
            } else if (value instanceof Long) {
                mediaFormat.setLong(key, ((Long) value).longValue());
            } else if (value instanceof Float) {
                mediaFormat.setFloat(key, ((Float) value).floatValue());
            } else if (value instanceof String) {
                mediaFormat.setString(key, (String) value);
            } else if (value instanceof ByteBuffer) {
                mediaFormat.setByteBuffer(key, (ByteBuffer) value);
            }
        }
    }

    /* JADX INFO: renamed from: z0 */
    public final void m6644z0(long j10) throws C2226k {
        C25739r c25739rM926f = this.f14721a1.f14764d.m926f(j10);
        if (c25739rM926f == null && this.f14725c1 && this.f14746r0 != null) {
            c25739rM926f = this.f14721a1.f14764d.m925e();
        }
        if (c25739rM926f != null) {
            this.f14734h0 = c25739rM926f;
        } else if (!this.f14747s0 || this.f14734h0 == null) {
            return;
        }
        C25739r c25739r = this.f14734h0;
        c25739r.getClass();
        mo4994b0(c25739r, this.f14746r0);
        this.f14747s0 = false;
        this.f14725c1 = false;
    }

    /* JADX INFO: renamed from: O3.u$a */
    /* JADX INFO: compiled from: MusicApp */
    public static class a extends Exception {

        /* JADX INFO: renamed from: a */
        public final String f14755a;

        /* JADX INFO: renamed from: b */
        public final boolean f14756b;

        /* JADX INFO: renamed from: c */
        public final C4335r f14757c;

        /* JADX INFO: renamed from: d */
        public final String f14758d;

        public a(C25739r c25739r, C4342y.b bVar, boolean z10, int i10) {
            this("Decoder init failed: [" + i10 + "], " + c25739r, bVar, c25739r.f88847o, z10, null, "androidx.media3.exoplayer.mediacodec.MediaCodecRenderer_" + (i10 < 0 ? "neg_" : "") + Math.abs(i10));
        }

        public a(String str, Throwable th2, String str2, boolean z10, C4335r c4335r, String str3) {
            super(str, th2);
            this.f14755a = str2;
            this.f14756b = z10;
            this.f14757c = c4335r;
            this.f14758d = str3;
        }
    }

    /* JADX INFO: renamed from: c0 */
    public void mo4995c0(long j10) {
    }

    /* JADX INFO: renamed from: f0 */
    public void mo6625f0(C1890f c1890f) throws C2226k {
    }
}
