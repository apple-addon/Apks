package O3;

import C3.C1005x;
import C3.T;
import C3.d0;
import I.W;
import I3.C1280b;
import I3.C1281b0;
import I3.C1284e;
import I3.C1285f;
import I3.C1290k;
import J3.R0;
import K3.S;
import R3.J;
import Uf.L;
import Uf.o0;
import Uf.z0;
import W.K;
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
import com.google.android.exoplayer2.C;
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
import p509z3.C7048k;
import p509z3.C7053p;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public abstract class u extends androidx.media3.exoplayer.a {

    /* JADX INFO: renamed from: j1, reason: collision with root package name */
    public static final byte[] f14501j1 = {0, 0, 1, 103, 66, -64, 11, -38, 37, -112, 0, 0, 1, 104, -50, 15, 19, 32, 0, 0, 1, 101, -120, -124, 13, -50, 113, 24, -96, 0, 47, -65, 28, 49, -61, 39, 93, 120};

    /* JADX INFO: renamed from: A0, reason: collision with root package name */
    public boolean f14502A0;

    /* JADX INFO: renamed from: B0, reason: collision with root package name */
    public boolean f14503B0;

    /* JADX INFO: renamed from: C0, reason: collision with root package name */
    public long f14504C0;

    /* JADX INFO: renamed from: D0, reason: collision with root package name */
    public boolean f14505D0;

    /* JADX INFO: renamed from: E0, reason: collision with root package name */
    public long f14506E0;

    /* JADX INFO: renamed from: F0, reason: collision with root package name */
    public int f14507F0;

    /* JADX INFO: renamed from: G0, reason: collision with root package name */
    public int f14508G0;

    /* JADX INFO: renamed from: H0, reason: collision with root package name */
    public ByteBuffer f14509H0;

    /* JADX INFO: renamed from: I0, reason: collision with root package name */
    public boolean f14510I0;

    /* JADX INFO: renamed from: J0, reason: collision with root package name */
    public boolean f14511J0;

    /* JADX INFO: renamed from: K0, reason: collision with root package name */
    public boolean f14512K0;

    /* JADX INFO: renamed from: L0, reason: collision with root package name */
    public boolean f14513L0;

    /* JADX INFO: renamed from: M0, reason: collision with root package name */
    public boolean f14514M0;

    /* JADX INFO: renamed from: N0, reason: collision with root package name */
    public int f14515N0;

    /* JADX INFO: renamed from: O0, reason: collision with root package name */
    public int f14516O0;

    /* JADX INFO: renamed from: P0, reason: collision with root package name */
    public int f14517P0;

    /* JADX INFO: renamed from: Q0, reason: collision with root package name */
    public boolean f14518Q0;

    /* JADX INFO: renamed from: R0, reason: collision with root package name */
    public boolean f14519R0;

    /* JADX INFO: renamed from: S0, reason: collision with root package name */
    public boolean f14520S0;

    /* JADX INFO: renamed from: T0, reason: collision with root package name */
    public long f14521T0;

    /* JADX INFO: renamed from: U, reason: collision with root package name */
    public final Context f14522U;

    /* JADX INFO: renamed from: U0, reason: collision with root package name */
    public boolean f14523U0;

    /* JADX INFO: renamed from: V, reason: collision with root package name */
    public final o.b f14524V;

    /* JADX INFO: renamed from: V0, reason: collision with root package name */
    public boolean f14525V0;

    /* JADX INFO: renamed from: W, reason: collision with root package name */
    public final W f14526W;

    /* JADX INFO: renamed from: W0, reason: collision with root package name */
    public boolean f14527W0;

    /* JADX INFO: renamed from: X, reason: collision with root package name */
    public final float f14528X;

    /* JADX INFO: renamed from: X0, reason: collision with root package name */
    public boolean f14529X0;

    /* JADX INFO: renamed from: Y, reason: collision with root package name */
    public final H3.f f14530Y;

    /* JADX INFO: renamed from: Y0, reason: collision with root package name */
    public C1290k f14531Y0;

    /* JADX INFO: renamed from: Z, reason: collision with root package name */
    public final H3.f f14532Z;

    /* JADX INFO: renamed from: Z0, reason: collision with root package name */
    public C1284e f14533Z0;

    /* JADX INFO: renamed from: a0, reason: collision with root package name */
    public final H3.f f14534a0;

    /* JADX INFO: renamed from: a1, reason: collision with root package name */
    public c f14535a1;

    /* JADX INFO: renamed from: b0, reason: collision with root package name */
    public final h f14536b0;

    /* JADX INFO: renamed from: b1, reason: collision with root package name */
    public long f14537b1;

    /* JADX INFO: renamed from: c0, reason: collision with root package name */
    public final MediaCodec.BufferInfo f14538c0;

    /* JADX INFO: renamed from: c1, reason: collision with root package name */
    public boolean f14539c1;

    /* JADX INFO: renamed from: d0, reason: collision with root package name */
    public final ArrayDeque<c> f14540d0;

    /* JADX INFO: renamed from: d1, reason: collision with root package name */
    public boolean f14541d1;

    /* JADX INFO: renamed from: e0, reason: collision with root package name */
    public final S f14542e0;

    /* JADX INFO: renamed from: e1, reason: collision with root package name */
    public boolean f14543e1;

    /* JADX INFO: renamed from: f0, reason: collision with root package name */
    public final AtomicInteger f14544f0;

    /* JADX INFO: renamed from: f1, reason: collision with root package name */
    public long f14545f1;

    /* JADX INFO: renamed from: g0, reason: collision with root package name */
    public p509z3.r f14546g0;

    /* JADX INFO: renamed from: g1, reason: collision with root package name */
    public C1280b f14547g1;

    /* JADX INFO: renamed from: h0, reason: collision with root package name */
    public p509z3.r f14548h0;

    /* JADX INFO: renamed from: h1, reason: collision with root package name */
    public C1280b f14549h1;

    /* JADX INFO: renamed from: i0, reason: collision with root package name */
    public androidx.media3.exoplayer.drm.f f14550i0;

    /* JADX INFO: renamed from: i1, reason: collision with root package name */
    public L<String> f14551i1;

    /* JADX INFO: renamed from: j0, reason: collision with root package name */
    public androidx.media3.exoplayer.drm.f f14552j0;

    /* JADX INFO: renamed from: k0, reason: collision with root package name */
    public androidx.media3.exoplayer.j.a f14553k0;

    /* JADX INFO: renamed from: l0, reason: collision with root package name */
    public MediaCrypto f14554l0;

    /* JADX INFO: renamed from: m0, reason: collision with root package name */
    public final long f14555m0;

    /* JADX INFO: renamed from: n0, reason: collision with root package name */
    public float f14556n0;

    /* JADX INFO: renamed from: o0, reason: collision with root package name */
    public float f14557o0;

    /* JADX INFO: renamed from: p0, reason: collision with root package name */
    public o f14558p0;

    /* JADX INFO: renamed from: q0, reason: collision with root package name */
    public p509z3.r f14559q0;

    /* JADX INFO: renamed from: r0, reason: collision with root package name */
    public MediaFormat f14560r0;

    /* JADX INFO: renamed from: s0, reason: collision with root package name */
    public boolean f14561s0;

    /* JADX INFO: renamed from: t0, reason: collision with root package name */
    public float f14562t0;

    /* JADX INFO: renamed from: u0, reason: collision with root package name */
    public ArrayDeque<r> f14563u0;

    /* JADX INFO: renamed from: v0, reason: collision with root package name */
    public a f14564v0;

    /* JADX INFO: renamed from: w0, reason: collision with root package name */
    public r f14565w0;

    /* JADX INFO: renamed from: x0, reason: collision with root package name */
    public boolean f14566x0;

    /* JADX INFO: renamed from: y0, reason: collision with root package name */
    public boolean f14567y0;

    /* JADX INFO: renamed from: z0, reason: collision with root package name */
    public boolean f14568z0;

    /* JADX INFO: compiled from: MusicApp */
    public final class b {
        public b() {
        }
    }

    /* JADX INFO: compiled from: MusicApp */
    public static final class c {

        /* JADX INFO: renamed from: g, reason: collision with root package name */
        public static final c f14574g = new c(C.TIME_UNSET, C.TIME_UNSET, C.TIME_UNSET);

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final long f14575a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public final long f14576b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public final long f14577c;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        public boolean f14579e;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        public final T<p509z3.r> f14578d = new T<>();

        /* JADX INFO: renamed from: f, reason: collision with root package name */
        public long f14580f = C.TIME_UNSET;

        public c(long j10, long j11, long j12) {
            this.f14575a = j10;
            this.f14576b = j11;
            this.f14577c = j12;
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public u(Context context, int i10, o.b bVar, float f10) {
        super(i10);
        W w = v.f14581o;
        this.f14522U = context.getApplicationContext();
        this.f14524V = bVar;
        this.f14526W = w;
        this.f14528X = f10;
        this.f14544f0 = new AtomicInteger();
        this.f14530Y = new H3.f(0);
        this.f14532Z = new H3.f(0);
        this.f14534a0 = new H3.f(2);
        h hVar = new h(2);
        hVar.l = 32;
        this.f14536b0 = hVar;
        this.f14538c0 = new MediaCodec.BufferInfo();
        this.f14556n0 = 1.0f;
        this.f14557o0 = 1.0f;
        this.f14555m0 = C.TIME_UNSET;
        this.f14540d0 = new ArrayDeque<>();
        this.f14535a1 = c.f14574g;
        hVar.o(0);
        hVar.f6068d.order(ByteOrder.nativeOrder());
        S s10 = new S();
        s10.f10288a = A3.l.f201a;
        s10.f10290c = 0;
        s10.f10289b = 2;
        this.f14542e0 = s10;
        this.f14562t0 = -1.0f;
        this.f14515N0 = 0;
        this.f14507F0 = -1;
        this.f14508G0 = -1;
        this.f14506E0 = C.TIME_UNSET;
        this.f14521T0 = C.TIME_UNSET;
        this.f14537b1 = C.TIME_UNSET;
        this.f14504C0 = C.TIME_UNSET;
        this.f14516O0 = 0;
        this.f14517P0 = 0;
        this.f14533Z0 = new C1284e();
        this.f14543e1 = false;
        this.f14545f1 = 0L;
        int i11 = L.f22705c;
        this.f14551i1 = o0.f22849k;
        C1280b c1280b = C1280b.f7015b;
        this.f14547g1 = c1280b;
        this.f14549h1 = c1280b;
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
    public final boolean A(long j10, long j11) throws C1290k {
        h hVar;
        ?? r10;
        ?? r23;
        F3.m.y(!this.f14525V0);
        h hVar2 = this.f14536b0;
        if (hVar2.r()) {
            ByteBuffer byteBuffer = hVar2.f6068d;
            int i10 = this.f14508G0;
            int i11 = hVar2.f14473k;
            long j12 = hVar2.f6070f;
            boolean zS = S(this.f31658x, hVar2.f14472j);
            boolean zE = hVar2.e(4);
            p509z3.r rVar = this.f14548h0;
            rVar.getClass();
            hVar = hVar2;
            if (h0(j10, j11, null, byteBuffer, i10, 0, i11, j12, zS, zE, rVar)) {
                d0(hVar.f14472j);
                hVar.g();
            }
        }
        hVar = hVar2;
        if (this.f14523U0) {
            this.f14525V0 = true;
            return false;
        }
        ?? r11 = 0;
        boolean z10 = this.f14512K0;
        H3.f fVar = this.f14534a0;
        if (z10) {
            F3.m.y(hVar.q(fVar));
            this.f14512K0 = false;
        }
        if (this.f14513L0) {
            if (hVar.r()) {
                return true;
            }
            this.f14511J0 = false;
            l0();
            this.f14513L0 = false;
            T();
            if (!this.f14511J0) {
                return false;
            }
        }
        F3.m.y(!this.f14523U0);
        C1281b0 c1281b0 = this.f31650c;
        c1281b0.a();
        fVar.g();
        while (true) {
            fVar.g();
            int iY = y(c1281b0, fVar, r11);
            if (iY == -5) {
                a0(c1281b0);
            } else if (iY != -4) {
                if (iY != -3) {
                    throw new IllegalStateException();
                }
                if (hasReadStreamToEnd()) {
                    O().f14580f = this.f14521T0;
                }
            } else if (fVar.e(4)) {
                this.f14523U0 = true;
                O().f14580f = this.f14521T0;
            } else {
                this.f14521T0 = Math.max(this.f14521T0, fVar.f6070f);
                if (hasReadStreamToEnd() || this.f14532Z.e(536870912)) {
                    O().f14580f = this.f14521T0;
                }
                byte[] bArr = null;
                if (this.f14527W0) {
                    p509z3.r rVar2 = this.f14546g0;
                    rVar2.getClass();
                    this.f14548h0 = rVar2;
                    if (Objects.equals(rVar2.f86915o, MimeTypes.AUDIO_OPUS) && !this.f14548h0.f86918r.isEmpty()) {
                        byte[] bArr2 = this.f14548h0.f86918r.get(r11);
                        int i12 = (bArr2[10] & 255) | ((bArr2[11] & 255) << 8);
                        z3.r.a aVarA = this.f14548h0.a();
                        aVarA.f86934I = i12;
                        this.f14548h0 = new p509z3.r(aVarA);
                    }
                    b0(this.f14548h0, null);
                    this.f14527W0 = r11;
                }
                fVar.p();
                p509z3.r rVar3 = this.f14548h0;
                if (rVar3 != null && Objects.equals(rVar3.f86915o, MimeTypes.AUDIO_OPUS)) {
                    if (fVar.e(268435456)) {
                        fVar.f6066b = this.f14548h0;
                        Q(fVar);
                    }
                    if (this.f31658x - fVar.f6070f <= 80000) {
                        List<byte[]> list = this.f14548h0.f86918r;
                        S s10 = this.f14542e0;
                        s10.getClass();
                        fVar.f6068d.getClass();
                        if (fVar.f6068d.limit() - fVar.f6068d.position() != 0) {
                            if (s10.f10289b == 2 && (list.size() == 1 || list.size() == 3)) {
                                bArr = list.get(r11);
                            }
                            ByteBuffer byteBuffer2 = fVar.f6068d;
                            int iPosition = byteBuffer2.position();
                            int iLimit = byteBuffer2.limit();
                            int i13 = iLimit - iPosition;
                            int i14 = (i13 + 255) / 255;
                            int i15 = i14 + 27 + i13;
                            if (s10.f10289b == 2) {
                                int length = bArr != null ? bArr.length + 28 : 47;
                                i15 = (length == true ? 1 : 0) + 44 + i15;
                                r10 = length;
                            } else {
                                r10 = r11;
                            }
                            if (s10.f10288a.capacity() < i15) {
                                s10.f10288a = ByteBuffer.allocate(i15).order(ByteOrder.LITTLE_ENDIAN);
                            } else {
                                s10.f10288a.clear();
                            }
                            ByteBuffer byteBuffer3 = s10.f10288a;
                            if (s10.f10289b == 2) {
                                if (bArr != null) {
                                    S.a(0, 0L, byteBuffer3, 1, true);
                                    byteBuffer3.put(K.c(bArr.length));
                                    byteBuffer3.put(bArr);
                                    byteBuffer3.putInt(22, d0.o(byteBuffer3.array(), byteBuffer3.arrayOffset(), bArr.length + 28, 0));
                                    byteBuffer3.position(bArr.length + 28);
                                } else {
                                    byteBuffer3.put(S.f10286d);
                                }
                                byteBuffer3.put(S.f10287e);
                                r23 = r10;
                            } else {
                                r23 = r10 == true ? 1 : 0;
                                iLimit = iLimit;
                            }
                            int iF = s10.f10290c + ((int) ((Nj.K.f(byteBuffer2.get(0), byteBuffer2.limit() > 1 ? byteBuffer2.get(1) : (byte) 0) * 48000) / 1000000));
                            s10.f10290c = iF;
                            S.a(s10.f10289b, iF, byteBuffer3, i14, false);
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
                            if (s10.f10289b == 2) {
                                byteBuffer3.putInt(r23 + 66, d0.o(byteBuffer3.array(), byteBuffer3.arrayOffset() + r23 + 44, byteBuffer3.limit() - byteBuffer3.position(), 0));
                            } else {
                                byteBuffer3.putInt(22, d0.o(byteBuffer3.array(), byteBuffer3.arrayOffset(), byteBuffer3.limit() - byteBuffer3.position(), 0));
                            }
                            s10.f10289b++;
                            s10.f10288a = byteBuffer3;
                            fVar.g();
                            fVar.o(s10.f10288a.remaining());
                            fVar.f6068d.put(s10.f10288a);
                            fVar.p();
                        }
                    }
                }
                if (hVar.r()) {
                    long j13 = this.f31658x;
                    if (S(j13, hVar.f14472j) == S(j13, fVar.f6070f)) {
                        if (!hVar.q(fVar)) {
                            r11 = 0;
                        }
                    }
                } else if (!hVar.q(fVar)) {
                    r11 = 0;
                }
                this.f14512K0 = true;
            }
            if (hVar.r()) {
                hVar.p();
            }
            return hVar.r() || this.f14523U0 || this.f14513L0;
        }
    }

    public abstract C1285f B(r rVar, p509z3.r rVar2, p509z3.r rVar3, boolean z10);

    public q C(IllegalStateException illegalStateException, r rVar) {
        return new q(illegalStateException, rVar);
    }

    public final void D() throws C1290k {
        C1005x.b("drainAndReinitializeCodec()");
        if (this.f14518Q0) {
            this.f14516O0 = 1;
            this.f14517P0 = 3;
        } else {
            C1005x.b("reinitializeCodec()");
            j0();
            T();
        }
    }

    public final boolean E() throws C1290k {
        if (!this.f14518Q0) {
            y0();
            return true;
        }
        this.f14516O0 = 1;
        if (this.f14567y0) {
            this.f14517P0 = 3;
            return false;
        }
        this.f14517P0 = 2;
        return true;
    }

    public final boolean F(long j10, long j11) throws C1290k {
        o oVar = this.f14558p0;
        oVar.getClass();
        boolean z10 = this.f14508G0 >= 0;
        MediaCodec.BufferInfo bufferInfo = this.f14538c0;
        if (!z10) {
            int iM = oVar.m(bufferInfo);
            if (iM < 0) {
                if (iM != -2) {
                    if (this.f14503B0 && (this.f14523U0 || this.f14516O0 == 2)) {
                        g0();
                    }
                    long j12 = this.f14504C0;
                    if (j12 != C.TIME_UNSET) {
                        long j13 = j12 + 100;
                        this.f31654g.getClass();
                        if (j13 < System.currentTimeMillis()) {
                            g0();
                            return false;
                        }
                    }
                    return false;
                }
                this.f14520S0 = true;
                o oVar2 = this.f14558p0;
                oVar2.getClass();
                MediaFormat mediaFormatF = oVar2.f();
                if (!this.f14551i1.isEmpty()) {
                    L<String> l = this.f14551i1;
                    C1280b c1280b = C1280b.f7015b;
                    HashMap map = new HashMap();
                    for (String str : l) {
                        if (mediaFormatF.containsKey(str)) {
                            int valueTypeForKey = mediaFormatF.getValueTypeForKey(str);
                            if (valueTypeForKey == 1) {
                                map.put(str, Integer.valueOf(mediaFormatF.getInteger(str)));
                            } else if (valueTypeForKey == 2) {
                                map.put(str, Long.valueOf(mediaFormatF.getLong(str)));
                            } else if (valueTypeForKey == 3) {
                                map.put(str, Float.valueOf(mediaFormatF.getFloat(str)));
                            } else if (valueTypeForKey == 4) {
                                map.put(str, mediaFormatF.getString(str));
                            } else if (valueTypeForKey == 5) {
                                ByteBuffer byteBuffer = mediaFormatF.getByteBuffer(str);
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
                    C1280b c1280b2 = new C1280b(map);
                    if (!c1280b2.equals(this.f14549h1)) {
                        this.f14549h1 = c1280b2;
                        Y(c1280b2);
                    }
                }
                this.f14560r0 = mediaFormatF;
                this.f14561s0 = true;
                return true;
            }
            bufferInfo.presentationTimeUs -= this.f14545f1;
            if (this.f14502A0) {
                this.f14502A0 = false;
                oVar.j(iM);
                return true;
            }
            if (bufferInfo.size == 0 && (bufferInfo.flags & 4) != 0) {
                g0();
                return false;
            }
            this.f14508G0 = iM;
            ByteBuffer byteBufferN = oVar.n(iM);
            this.f14509H0 = byteBufferN;
            if (byteBufferN != null) {
                byteBufferN.position(bufferInfo.offset);
                this.f14509H0.limit(bufferInfo.offset + bufferInfo.size);
            }
            z0(bufferInfo.presentationTimeUs);
        }
        boolean z11 = this.f14543e1 || bufferInfo.presentationTimeUs < this.f31658x;
        long j14 = this.f14535a1.f14580f;
        boolean z12 = j14 != C.TIME_UNSET && j14 <= bufferInfo.presentationTimeUs;
        this.f14510I0 = z12;
        ByteBuffer byteBuffer2 = this.f14509H0;
        int i10 = this.f14508G0;
        int i11 = bufferInfo.flags;
        long j15 = bufferInfo.presentationTimeUs;
        p509z3.r rVar = this.f14548h0;
        rVar.getClass();
        if (!h0(j10, j11, oVar, byteBuffer2, i10, i11, 1, j15, z11, z12, rVar)) {
            return false;
        }
        d0(bufferInfo.presentationTimeUs);
        boolean z13 = (bufferInfo.flags & 4) != 0;
        if (!z13 && this.f14519R0 && this.f14510I0) {
            this.f31654g.getClass();
            this.f14504C0 = System.currentTimeMillis();
        }
        this.f14508G0 = -1;
        this.f14509H0 = null;
        if (!z13) {
            return true;
        }
        g0();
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
    public final boolean G() throws C1290k {
        int iPosition;
        C1281b0 c1281b0;
        int i10;
        long j10;
        boolean zE;
        H3.c cVar;
        int iK;
        long j11;
        androidx.media3.exoplayer.drm.f fVar;
        androidx.media3.exoplayer.drm.f fVar2;
        p509z3.r rVar;
        int i11;
        byte[] bArr;
        C7053p c7053p;
        byte[] bArr2;
        C7053p.b bVar;
        p509z3.r rVar2;
        int i12;
        byte[] bArr3;
        C7053p c7053p2;
        byte[] bArr4;
        C7053p.b bVar2;
        long j12;
        int i13;
        p509z3.r rVar3;
        o oVar = this.f14558p0;
        if (oVar != null && this.f14516O0 != 2 && !this.f14523U0) {
            int i14 = this.f14507F0;
            H3.f fVar3 = this.f14532Z;
            if (i14 < 0) {
                int iL = oVar.l();
                this.f14507F0 = iL;
                if (iL >= 0) {
                    fVar3.f6068d = oVar.h(iL);
                    fVar3.g();
                    if (this.f14516O0 == 1) {
                        if (!this.f14503B0) {
                            this.f14519R0 = true;
                            oVar.c(this.f14507F0, 0, 0L, 4);
                            this.f14507F0 = -1;
                            fVar3.f6068d = null;
                        }
                        this.f14516O0 = 2;
                        return false;
                    }
                    if (this.f14568z0) {
                        this.f14568z0 = false;
                        ByteBuffer byteBuffer = fVar3.f6068d;
                        byteBuffer.getClass();
                        byteBuffer.put(f14501j1);
                        oVar.c(this.f14507F0, 38, 0L, 0);
                        this.f14507F0 = -1;
                        fVar3.f6068d = null;
                        this.f14518Q0 = true;
                        return true;
                    }
                    if (this.f14515N0 == 1) {
                        i13 = 0;
                        while (true) {
                            rVar3 = this.f14559q0;
                            rVar3.getClass();
                            if (i13 < rVar3.f86918r.size()) {
                                break;
                            }
                            byte[] bArr5 = this.f14559q0.f86918r.get(i13);
                            ByteBuffer byteBuffer2 = fVar3.f6068d;
                            byteBuffer2.getClass();
                            byteBuffer2.put(bArr5);
                            i13++;
                        }
                        this.f14515N0 = 2;
                    }
                    ByteBuffer byteBuffer3 = fVar3.f6068d;
                    byteBuffer3.getClass();
                    iPosition = byteBuffer3.position();
                    c1281b0 = this.f31650c;
                    c1281b0.a();
                    try {
                        oVar.d(new t(this, c1281b0));
                        i10 = this.f14544f0.get();
                        if (i10 == -3) {
                            if (hasReadStreamToEnd()) {
                                O().f14580f = this.f14521T0;
                                return false;
                            }
                        } else {
                            if (i10 == -5) {
                                if (this.f14515N0 == 2) {
                                    fVar3.g();
                                    this.f14515N0 = 1;
                                }
                                a0(c1281b0);
                                return true;
                            }
                            if (fVar3.e(4)) {
                                if (!this.f14518Q0 || fVar3.e(1)) {
                                    j10 = fVar3.f6070f;
                                    if (!r0(fVar3)) {
                                        zE = fVar3.e(C.BUFFER_FLAG_ENCRYPTED);
                                        cVar = fVar3.f6067c;
                                        if (zE) {
                                            if (iPosition == 0) {
                                                cVar.getClass();
                                            } else {
                                                if (cVar.f6057d == null) {
                                                    int[] iArr = new int[1];
                                                    cVar.f6057d = iArr;
                                                    cVar.f6062i.numBytesOfClearData = iArr;
                                                }
                                                int[] iArr2 = cVar.f6057d;
                                                iArr2[0] = iArr2[0] + iPosition;
                                            }
                                        }
                                        if (this.f14527W0) {
                                            c cVarO = O();
                                            T<p509z3.r> t9 = cVarO.f14578d;
                                            p509z3.r rVar4 = this.f14546g0;
                                            rVar4.getClass();
                                            t9.a(j10, rVar4);
                                            cVarO.f14579e = true;
                                            this.f14527W0 = false;
                                        }
                                        this.f14521T0 = Math.max(this.f14521T0, j10);
                                        if (hasReadStreamToEnd() || fVar3.e(536870912)) {
                                            O().f14580f = this.f14521T0;
                                        }
                                        fVar3.p();
                                        if (fVar3.e(268435456)) {
                                            Q(fVar3);
                                        }
                                        if (this.f14543e1) {
                                            j12 = this.f14521T0;
                                            if (j10 <= j12) {
                                                this.f14545f1 = (j12 - j10) + 1 + this.f14545f1;
                                            }
                                            this.f14521T0 = j10;
                                            this.f14543e1 = false;
                                        }
                                        f0(fVar3);
                                        iK = K(fVar3);
                                        j11 = j10 + this.f14545f1;
                                        if (zE) {
                                            fVar = this.f14550i0;
                                            if (fVar != null && fVar.a().equals(C7048k.f86768e) && (rVar2 = this.f14546g0) != null && rVar2.f86919s != null) {
                                                i12 = 0;
                                                bArr3 = null;
                                                while (true) {
                                                    c7053p2 = this.f14546g0.f86919s;
                                                    if (i12 >= c7053p2.f86823d) {
                                                        break;
                                                    }
                                                    bVar2 = c7053p2.f86820a[i12];
                                                    if (bVar2.f86825b.equals(C7048k.f86768e)) {
                                                        bArr3 = bVar2.f86830g;
                                                    }
                                                    i12++;
                                                }
                                                if (bArr3 != null && (bArr4 = cVar.f6054a) != null && !Arrays.equals(bArr3, bArr4)) {
                                                    byte[] bArr6 = cVar.f6054a;
                                                    System.arraycopy(bArr3, 0, bArr6, 0, bArr6.length);
                                                }
                                            }
                                            fVar2 = this.f14550i0;
                                            if (fVar2 != null && fVar2.a().equals(C7048k.f86768e) && (rVar = this.f14546g0) != null && rVar.f86919s != null) {
                                                i11 = 0;
                                                bArr = null;
                                                while (true) {
                                                    c7053p = this.f14546g0.f86919s;
                                                    if (i11 >= c7053p.f86823d) {
                                                        break;
                                                    }
                                                    bVar = c7053p.f86820a[i11];
                                                    if (bVar.f86825b.equals(C7048k.f86768e)) {
                                                        bArr = bVar.f86831h;
                                                    }
                                                    i11++;
                                                }
                                                if (bArr != null && (bArr2 = cVar.f6055b) != null && !Arrays.equals(bArr, bArr2)) {
                                                    C1005x.b("patchKeyIfNeeded() formatKeyId: " + d0.c0(bArr) + " bufferKeyId: " + d0.c0(cVar.f6055b));
                                                    byte[] bArr7 = cVar.f6055b;
                                                    System.arraycopy(bArr, 0, bArr7, 0, Math.min(bArr.length, bArr7.length));
                                                }
                                            }
                                            oVar.a(this.f14507F0, fVar3.f6067c, j11, iK);
                                        } else {
                                            int i15 = this.f14507F0;
                                            ByteBuffer byteBuffer4 = fVar3.f6068d;
                                            byteBuffer4.getClass();
                                            oVar.c(i15, byteBuffer4.limit(), j11, iK);
                                            fVar3.f6068d.limit();
                                        }
                                        this.f14507F0 = -1;
                                        fVar3.f6068d = null;
                                        this.f14518Q0 = true;
                                        this.f14515N0 = 0;
                                        this.f14533Z0.f7036c++;
                                        return true;
                                    }
                                } else {
                                    fVar3.g();
                                    if (this.f14515N0 == 2) {
                                        this.f14515N0 = 1;
                                        return true;
                                    }
                                }
                                return true;
                            }
                            O().f14580f = this.f14521T0;
                            if (this.f14515N0 == 2) {
                                fVar3.g();
                                this.f14515N0 = 1;
                            }
                            this.f14523U0 = true;
                            if (!this.f14518Q0) {
                                g0();
                                return false;
                            }
                            if (!this.f14503B0) {
                                this.f14519R0 = true;
                                oVar.c(this.f14507F0, 0, 0L, 4);
                                this.f14507F0 = -1;
                                fVar3.f6068d = null;
                                return false;
                            }
                        }
                    } catch (H3.f.a e10) {
                        W(e10);
                        i0(0);
                        H();
                        return true;
                    }
                }
            } else {
                if (this.f14516O0 == 1) {
                    if (!this.f14503B0) {
                        this.f14519R0 = true;
                        oVar.c(this.f14507F0, 0, 0L, 4);
                        this.f14507F0 = -1;
                        fVar3.f6068d = null;
                    }
                    this.f14516O0 = 2;
                    return false;
                }
                if (this.f14568z0) {
                    this.f14568z0 = false;
                    ByteBuffer byteBuffer5 = fVar3.f6068d;
                    byteBuffer5.getClass();
                    byteBuffer5.put(f14501j1);
                    oVar.c(this.f14507F0, 38, 0L, 0);
                    this.f14507F0 = -1;
                    fVar3.f6068d = null;
                    this.f14518Q0 = true;
                    return true;
                }
                if (this.f14515N0 == 1) {
                    i13 = 0;
                    while (true) {
                        rVar3 = this.f14559q0;
                        rVar3.getClass();
                        if (i13 < rVar3.f86918r.size()) {
                            break;
                            break;
                        }
                        byte[] bArr8 = this.f14559q0.f86918r.get(i13);
                        ByteBuffer byteBuffer6 = fVar3.f6068d;
                        byteBuffer6.getClass();
                        byteBuffer6.put(bArr8);
                        i13++;
                    }
                    this.f14515N0 = 2;
                }
                ByteBuffer byteBuffer7 = fVar3.f6068d;
                byteBuffer7.getClass();
                iPosition = byteBuffer7.position();
                c1281b0 = this.f31650c;
                c1281b0.a();
                oVar.d(new t(this, c1281b0));
                i10 = this.f14544f0.get();
                if (i10 == -3) {
                    if (hasReadStreamToEnd()) {
                        O().f14580f = this.f14521T0;
                        return false;
                    }
                } else {
                    if (i10 == -5) {
                        if (this.f14515N0 == 2) {
                            fVar3.g();
                            this.f14515N0 = 1;
                        }
                        a0(c1281b0);
                        return true;
                    }
                    if (fVar3.e(4)) {
                        if (this.f14518Q0) {
                            j10 = fVar3.f6070f;
                            if (!r0(fVar3)) {
                                zE = fVar3.e(C.BUFFER_FLAG_ENCRYPTED);
                                cVar = fVar3.f6067c;
                                if (zE) {
                                    if (iPosition == 0) {
                                        cVar.getClass();
                                    } else {
                                        if (cVar.f6057d == null) {
                                            int[] iArr3 = new int[1];
                                            cVar.f6057d = iArr3;
                                            cVar.f6062i.numBytesOfClearData = iArr3;
                                        }
                                        int[] iArr4 = cVar.f6057d;
                                        iArr4[0] = iArr4[0] + iPosition;
                                    }
                                }
                                if (this.f14527W0) {
                                    c cVarO2 = O();
                                    T<p509z3.r> t10 = cVarO2.f14578d;
                                    p509z3.r rVar5 = this.f14546g0;
                                    rVar5.getClass();
                                    t10.a(j10, rVar5);
                                    cVarO2.f14579e = true;
                                    this.f14527W0 = false;
                                }
                                this.f14521T0 = Math.max(this.f14521T0, j10);
                                if (hasReadStreamToEnd()) {
                                    O().f14580f = this.f14521T0;
                                } else {
                                    O().f14580f = this.f14521T0;
                                }
                                fVar3.p();
                                if (fVar3.e(268435456)) {
                                    Q(fVar3);
                                }
                                if (this.f14543e1) {
                                    j12 = this.f14521T0;
                                    if (j10 <= j12) {
                                        this.f14545f1 = (j12 - j10) + 1 + this.f14545f1;
                                    }
                                    this.f14521T0 = j10;
                                    this.f14543e1 = false;
                                }
                                f0(fVar3);
                                iK = K(fVar3);
                                j11 = j10 + this.f14545f1;
                                if (zE) {
                                    fVar = this.f14550i0;
                                    if (fVar != null) {
                                        i12 = 0;
                                        bArr3 = null;
                                        while (true) {
                                            c7053p2 = this.f14546g0.f86919s;
                                            if (i12 >= c7053p2.f86823d) {
                                                break;
                                                break;
                                            }
                                            bVar2 = c7053p2.f86820a[i12];
                                            if (bVar2.f86825b.equals(C7048k.f86768e)) {
                                                bArr3 = bVar2.f86830g;
                                            }
                                            i12++;
                                        }
                                        if (bArr3 != null) {
                                            byte[] bArr9 = cVar.f6054a;
                                            System.arraycopy(bArr3, 0, bArr9, 0, bArr9.length);
                                        }
                                    }
                                    fVar2 = this.f14550i0;
                                    if (fVar2 != null) {
                                        i11 = 0;
                                        bArr = null;
                                        while (true) {
                                            c7053p = this.f14546g0.f86919s;
                                            if (i11 >= c7053p.f86823d) {
                                                break;
                                                break;
                                            }
                                            bVar = c7053p.f86820a[i11];
                                            if (bVar.f86825b.equals(C7048k.f86768e)) {
                                                bArr = bVar.f86831h;
                                            }
                                            i11++;
                                        }
                                        if (bArr != null) {
                                            C1005x.b("patchKeyIfNeeded() formatKeyId: " + d0.c0(bArr) + " bufferKeyId: " + d0.c0(cVar.f6055b));
                                            byte[] bArr10 = cVar.f6055b;
                                            System.arraycopy(bArr, 0, bArr10, 0, Math.min(bArr.length, bArr10.length));
                                        }
                                    }
                                    oVar.a(this.f14507F0, fVar3.f6067c, j11, iK);
                                } else {
                                    int i16 = this.f14507F0;
                                    ByteBuffer byteBuffer8 = fVar3.f6068d;
                                    byteBuffer8.getClass();
                                    oVar.c(i16, byteBuffer8.limit(), j11, iK);
                                    fVar3.f6068d.limit();
                                }
                                this.f14507F0 = -1;
                                fVar3.f6068d = null;
                                this.f14518Q0 = true;
                                this.f14515N0 = 0;
                                this.f14533Z0.f7036c++;
                                return true;
                            }
                        } else {
                            j10 = fVar3.f6070f;
                            if (!r0(fVar3)) {
                                zE = fVar3.e(C.BUFFER_FLAG_ENCRYPTED);
                                cVar = fVar3.f6067c;
                                if (zE) {
                                    if (iPosition == 0) {
                                        cVar.getClass();
                                    } else {
                                        if (cVar.f6057d == null) {
                                            int[] iArr5 = new int[1];
                                            cVar.f6057d = iArr5;
                                            cVar.f6062i.numBytesOfClearData = iArr5;
                                        }
                                        int[] iArr6 = cVar.f6057d;
                                        iArr6[0] = iArr6[0] + iPosition;
                                    }
                                }
                                if (this.f14527W0) {
                                    c cVarO3 = O();
                                    T<p509z3.r> t11 = cVarO3.f14578d;
                                    p509z3.r rVar6 = this.f14546g0;
                                    rVar6.getClass();
                                    t11.a(j10, rVar6);
                                    cVarO3.f14579e = true;
                                    this.f14527W0 = false;
                                }
                                this.f14521T0 = Math.max(this.f14521T0, j10);
                                if (hasReadStreamToEnd()) {
                                    O().f14580f = this.f14521T0;
                                } else {
                                    O().f14580f = this.f14521T0;
                                }
                                fVar3.p();
                                if (fVar3.e(268435456)) {
                                    Q(fVar3);
                                }
                                if (this.f14543e1) {
                                    j12 = this.f14521T0;
                                    if (j10 <= j12) {
                                        this.f14545f1 = (j12 - j10) + 1 + this.f14545f1;
                                    }
                                    this.f14521T0 = j10;
                                    this.f14543e1 = false;
                                }
                                f0(fVar3);
                                iK = K(fVar3);
                                j11 = j10 + this.f14545f1;
                                if (zE) {
                                    fVar = this.f14550i0;
                                    if (fVar != null) {
                                        i12 = 0;
                                        bArr3 = null;
                                        while (true) {
                                            c7053p2 = this.f14546g0.f86919s;
                                            if (i12 >= c7053p2.f86823d) {
                                                break;
                                                break;
                                            }
                                            bVar2 = c7053p2.f86820a[i12];
                                            if (bVar2.f86825b.equals(C7048k.f86768e)) {
                                                bArr3 = bVar2.f86830g;
                                            }
                                            i12++;
                                        }
                                        if (bArr3 != null) {
                                            byte[] bArr11 = cVar.f6054a;
                                            System.arraycopy(bArr3, 0, bArr11, 0, bArr11.length);
                                        }
                                    }
                                    fVar2 = this.f14550i0;
                                    if (fVar2 != null) {
                                        i11 = 0;
                                        bArr = null;
                                        while (true) {
                                            c7053p = this.f14546g0.f86919s;
                                            if (i11 >= c7053p.f86823d) {
                                                break;
                                                break;
                                            }
                                            bVar = c7053p.f86820a[i11];
                                            if (bVar.f86825b.equals(C7048k.f86768e)) {
                                                bArr = bVar.f86831h;
                                            }
                                            i11++;
                                        }
                                        if (bArr != null) {
                                            C1005x.b("patchKeyIfNeeded() formatKeyId: " + d0.c0(bArr) + " bufferKeyId: " + d0.c0(cVar.f6055b));
                                            byte[] bArr12 = cVar.f6055b;
                                            System.arraycopy(bArr, 0, bArr12, 0, Math.min(bArr.length, bArr12.length));
                                        }
                                    }
                                    oVar.a(this.f14507F0, fVar3.f6067c, j11, iK);
                                } else {
                                    int i17 = this.f14507F0;
                                    ByteBuffer byteBuffer9 = fVar3.f6068d;
                                    byteBuffer9.getClass();
                                    oVar.c(i17, byteBuffer9.limit(), j11, iK);
                                    fVar3.f6068d.limit();
                                }
                                this.f14507F0 = -1;
                                fVar3.f6068d = null;
                                this.f14518Q0 = true;
                                this.f14515N0 = 0;
                                this.f14533Z0.f7036c++;
                                return true;
                            }
                        }
                        return true;
                    }
                    O().f14580f = this.f14521T0;
                    if (this.f14515N0 == 2) {
                        fVar3.g();
                        this.f14515N0 = 1;
                    }
                    this.f14523U0 = true;
                    if (!this.f14518Q0) {
                        g0();
                        return false;
                    }
                    if (!this.f14503B0) {
                        this.f14519R0 = true;
                        oVar.c(this.f14507F0, 0, 0L, 4);
                        this.f14507F0 = -1;
                        fVar3.f6068d = null;
                        return false;
                    }
                }
            }
        }
        return false;
    }

    public final void H() {
        try {
            o oVar = this.f14558p0;
            oVar.getClass();
            oVar.flush();
        } finally {
            m0();
        }
    }

    public final boolean I() {
        if (this.f14558p0 == null) {
            return false;
        }
        C1005x.b("flushOrReleaseCodec()");
        if (u0()) {
            j0();
            return true;
        }
        if (s0()) {
            H();
            return false;
        }
        this.f14543e1 = true;
        return false;
    }

    public final List<r> J(boolean z10) throws y.b {
        p509z3.r rVar = this.f14546g0;
        rVar.getClass();
        W w = this.f14526W;
        ArrayList arrayListM = M(w, rVar, z10);
        if (!arrayListM.isEmpty() || !z10) {
            return arrayListM;
        }
        ArrayList arrayListM2 = M(w, rVar, false);
        if (!arrayListM2.isEmpty()) {
            C1005x.g("Drm session requires secure decoder for " + rVar.f86915o + ", but no secure decoder available. Trying to proceed with " + arrayListM2 + ".");
        }
        return arrayListM2;
    }

    public int K(H3.f fVar) {
        return 0;
    }

    public abstract float L(float f10, p509z3.r rVar, p509z3.r[] rVarArr);

    public abstract ArrayList M(W w, p509z3.r rVar, boolean z10) throws y.b;

    public long N(long j10, long j11, boolean z10) {
        return super.j(j10, j11);
    }

    public final c O() {
        ArrayDeque<c> arrayDeque = this.f14540d0;
        return !arrayDeque.isEmpty() ? arrayDeque.getLast() : this.f14535a1;
    }

    public abstract o.a P(r rVar, p509z3.r rVar2, MediaCrypto mediaCrypto, float f10);

    public abstract void Q(H3.f fVar) throws C1290k;

    public final void R(r rVar, MediaCrypto mediaCrypto) throws Exception {
        this.f14565w0 = rVar;
        p509z3.r rVar2 = this.f14546g0;
        rVar2.getClass();
        String str = rVar.f14487a;
        float f10 = this.f14557o0;
        p509z3.r[] rVarArr = this.f31657k;
        rVarArr.getClass();
        float fL = L(f10, rVar2, rVarArr);
        if (fL <= this.f14528X) {
            fL = -1.0f;
        }
        this.f31654g.getClass();
        long jElapsedRealtime = SystemClock.elapsedRealtime();
        o.a aVarP = P(rVar, rVar2, mediaCrypto, fL);
        int i10 = Build.VERSION.SDK_INT;
        if (i10 >= 31) {
            R0 r10 = this.f31653f;
            r10.getClass();
            LogSessionId logSessionIdA = r10.a();
            LogSessionId unused = LogSessionId.LOG_SESSION_ID_NONE;
            if (!logSessionIdA.equals(LogSessionId.LOG_SESSION_ID_NONE)) {
                aVarP.f14481b.setString("log-session-id", logSessionIdA.getStringId());
            }
        }
        try {
            Trace.beginSection("createCodec:" + str);
            o oVarA = this.f14524V.a(aVarP);
            this.f14558p0 = oVarA;
            this.f14505D0 = oVarA.e(new b());
            Trace.endSection();
            this.f31654g.getClass();
            long jElapsedRealtime2 = SystemClock.elapsedRealtime();
            if (!rVar.e(this.f14522U, rVar2)) {
                String strC = p509z3.r.c(rVar2);
                Locale locale = Locale.US;
                C1005x.g("Format exceeds selected codec's capabilities [" + strC + ", " + str + "]");
            }
            this.f14562t0 = fL;
            this.f14559q0 = rVar2;
            String str2 = Build.MODEL;
            boolean z10 = false;
            this.f14566x0 = str2.startsWith("SM-X200") && ("OMX.sprd.h264.decoder".equals(str) || "OMX.sprd.h264.decoder.secure".equals(str));
            this.f14567y0 = str2.startsWith("SM-X200") && ("OMX.sprd.h264.decoder".equals(str) || "OMX.sprd.h264.decoder.secure".equals(str));
            if ("Amazon".equals(Build.MANUFACTURER) && "AFTS".equals(str2) && rVar.f14492f) {
                z10 = true;
            }
            this.f14503B0 = z10;
            this.f14558p0.getClass();
            if (this.f31655h == 2) {
                this.f31654g.getClass();
                this.f14506E0 = SystemClock.elapsedRealtime() + 1000;
            }
            this.f14533Z0.f7034a++;
            long j10 = jElapsedRealtime2 - jElapsedRealtime;
            if (i10 >= 31 && !this.f14551i1.isEmpty()) {
                o oVar = this.f14558p0;
                oVar.getClass();
                oVar.o(new ArrayList(this.f14551i1));
            }
            X(str, jElapsedRealtime2, j10);
        } catch (Throwable th2) {
            Trace.endSection();
            throw th2;
        }
    }

    public final boolean S(long j10, long j11) {
        if (j11 >= j10) {
            return false;
        }
        p509z3.r rVar = this.f14548h0;
        return rVar == null || !Objects.equals(rVar.f86915o, MimeTypes.AUDIO_OPUS) || j10 - j11 > 80000;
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
    public final void T() throws C1290k {
        p509z3.r rVar;
        androidx.media3.exoplayer.drm.f fVar;
        androidx.media3.exoplayer.drm.f.a error;
        if (this.f14558p0 != null || this.f14511J0 || (rVar = this.f14546g0) == null) {
            return;
        }
        boolean z10 = true;
        boolean z11 = this.f14552j0 == null && v0(rVar);
        String str = rVar.f86915o;
        if (z11) {
            this.f14511J0 = false;
            l0();
            boolean zEquals = MimeTypes.AUDIO_AAC.equals(str);
            h hVar = this.f14536b0;
            if (zEquals || MimeTypes.AUDIO_MPEG.equals(str) || MimeTypes.AUDIO_OPUS.equals(str)) {
                hVar.getClass();
                hVar.l = 32;
            } else {
                hVar.getClass();
                hVar.l = 1;
            }
            this.f14511J0 = true;
            return;
        }
        C1005x.b("maybeInitCodecOrBypass()");
        o0(this.f14552j0);
        if (this.f14550i0 != null) {
            StringBuilder sb2 = new StringBuilder("initMediaCryptoIfDrmSessionReady() mediaCrypto: ");
            sb2.append(this.f14554l0);
            sb2.append(" codecDrmSession: ");
            sb2.append(this.f14550i0);
            sb2.append(" mimeType: ");
            p509z3.r rVar2 = this.f14546g0;
            rVar2.getClass();
            sb2.append(rVar2.f86915o);
            C1005x.b(sb2.toString());
            F3.m.y(this.f14554l0 == null);
            androidx.media3.exoplayer.drm.f fVar2 = this.f14550i0;
            H3.b bVarB = fVar2.b();
            if (androidx.media3.exoplayer.drm.q.f31956c && (bVarB instanceof androidx.media3.exoplayer.drm.q)) {
                int state = fVar2.getState();
                if (state == 1) {
                    androidx.media3.exoplayer.drm.f.a error2 = fVar2.getError();
                    error2.getClass();
                    throw o(error2, this.f14546g0, false, error2.f31931a);
                }
                if (state == 4) {
                    if (bVarB == null) {
                        error = fVar2.getError();
                        if (error != null) {
                            C1005x.b("initMediaCryptoIfDrmSessionReady() drmError: " + error.getMessage());
                        } else {
                            C1005x.b("initMediaCryptoIfDrmSessionReady() The drm session isn't open yet");
                        }
                    } else if (bVarB instanceof androidx.media3.exoplayer.drm.q) {
                        androidx.media3.exoplayer.drm.q qVar = (androidx.media3.exoplayer.drm.q) bVarB;
                        byte[] bArr = qVar.f31958b;
                        UUID uuid = qVar.f31957a;
                        C1005x.b("initMediaCryptoIfDrmSessionReady() creating MediaCrypto with uuid: " + uuid + " sessionId: " + Base64.encodeToString(bArr, 2));
                        this.f14554l0 = new MediaCrypto(uuid, bArr);
                    }
                    fVar = this.f14550i0;
                    if (fVar == null) {
                        z10 = false;
                    } else {
                        z10 = false;
                    }
                    U(this.f14554l0, z10);
                }
            } else {
                if (bVarB == null) {
                    error = fVar2.getError();
                    if (error != null) {
                        C1005x.b("initMediaCryptoIfDrmSessionReady() drmError: " + error.getMessage());
                    } else {
                        C1005x.b("initMediaCryptoIfDrmSessionReady() The drm session isn't open yet");
                    }
                } else if (bVarB instanceof androidx.media3.exoplayer.drm.q) {
                    androidx.media3.exoplayer.drm.q qVar2 = (androidx.media3.exoplayer.drm.q) bVarB;
                    byte[] bArr2 = qVar2.f31958b;
                    UUID uuid2 = qVar2.f31957a;
                    try {
                        C1005x.b("initMediaCryptoIfDrmSessionReady() creating MediaCrypto with uuid: " + uuid2 + " sessionId: " + Base64.encodeToString(bArr2, 2));
                        this.f14554l0 = new MediaCrypto(uuid2, bArr2);
                    } catch (MediaCryptoException e10) {
                        C1005x.b("initMediaCryptoIfDrmSessionReady() ERROR msg: " + e10.getMessage());
                        throw o(e10, this.f14546g0, false, 6006);
                    }
                }
                try {
                    fVar = this.f14550i0;
                    if (fVar == null && (fVar.getState() == 3 || this.f14550i0.getState() == 4)) {
                        androidx.media3.exoplayer.drm.f fVar3 = this.f14550i0;
                        str.getClass();
                        if (!fVar3.e(str)) {
                            z10 = false;
                        }
                    } else {
                        z10 = false;
                    }
                    U(this.f14554l0, z10);
                } catch (a e11) {
                    throw o(e11, rVar, false, 4001);
                }
            }
        } else {
            fVar = this.f14550i0;
            if (fVar == null) {
                z10 = false;
            } else {
                z10 = false;
            }
            U(this.f14554l0, z10);
        }
        MediaCrypto mediaCrypto = this.f14554l0;
        if (mediaCrypto == null || this.f14558p0 != null) {
            return;
        }
        mediaCrypto.release();
        this.f14554l0 = null;
    }

    public final void U(MediaCrypto mediaCrypto, boolean z10) throws C1290k, a {
        p509z3.r rVar = this.f14546g0;
        rVar.getClass();
        C1005x.b("maybeInitCodecOrBypass() inputFormat: " + rVar);
        if (this.f14563u0 == null) {
            try {
                List<r> listJ = J(z10);
                this.f14563u0 = new ArrayDeque<>();
                ArrayList arrayList = (ArrayList) listJ;
                if (!arrayList.isEmpty()) {
                    this.f14563u0.add((r) arrayList.get(0));
                }
                this.f14564v0 = null;
            } catch (y.b e10) {
                throw new a(rVar, e10, z10, -49998);
            }
        }
        if (this.f14563u0.isEmpty()) {
            throw new a(rVar, null, z10, -49999);
        }
        ArrayDeque<r> arrayDeque = this.f14563u0;
        arrayDeque.getClass();
        while (this.f14558p0 == null) {
            r rVarPeekFirst = arrayDeque.peekFirst();
            rVarPeekFirst.getClass();
            if (!V(rVar) || !t0(rVarPeekFirst)) {
                return;
            }
            try {
                R(rVarPeekFirst, mediaCrypto);
            } catch (Exception e11) {
                C1005x.h("Failed to initialize decoder: " + rVarPeekFirst, e11);
                arrayDeque.removeFirst();
                a aVar = new a("Decoder init failed: " + rVarPeekFirst.f14487a + ", " + rVar, e11, rVar.f86915o, z10, rVarPeekFirst, e11 instanceof MediaCodec.CodecException ? ((MediaCodec.CodecException) e11).getDiagnosticInfo() : null);
                W(aVar);
                a aVar2 = this.f14564v0;
                if (aVar2 == null) {
                    this.f14564v0 = aVar;
                } else {
                    this.f14564v0 = new a(aVar2.getMessage(), aVar2.getCause(), aVar2.f14569a, aVar2.f14570b, aVar2.f14571c, aVar2.f14572d);
                }
                if (arrayDeque.isEmpty()) {
                    throw this.f14564v0;
                }
            }
        }
        this.f14563u0 = null;
    }

    public boolean V(p509z3.r rVar) throws C1290k {
        return true;
    }

    public abstract void W(Exception exc);

    public abstract void X(String str, long j10, long j11);

    public abstract void Y(C1280b c1280b);

    public abstract void Z(String str);

    @Override // androidx.media3.exoplayer.k
    public final int a(p509z3.r rVar) throws C1290k {
        try {
            return w0(this.f14526W, rVar);
        } catch (y.b e10) {
            throw o(e10, rVar, false, 4002);
        }
    }

    /* JADX WARN: Code duplicated, block: B:12:0x0032  */
    /* JADX WARN: Code duplicated, block: B:32:0x0063  */
    /* JADX WARN: Code duplicated, block: B:34:0x006b  */
    /* JADX WARN: Code duplicated, block: B:91:0x013f  */
    /* JADX WARN: Code duplicated, block: B:96:0x014b  */
    /* JADX WARN: Code restructure failed: missing block: B:78:0x0118, code lost:
    
        if (r4.e(r3) != false) goto L131;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public I3.C1285f a0(I3.C1281b0 r15) throws I3.C1290k {
        /*
            Method dump skipped, instruction units count: 449
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: O3.u.a0(I3.b0):I3.f");
    }

    public abstract void b0(p509z3.r rVar, MediaFormat mediaFormat) throws C1290k;

    public void d0(long j10) {
        this.f14537b1 = j10;
        while (true) {
            ArrayDeque<c> arrayDeque = this.f14540d0;
            if (arrayDeque.isEmpty() || j10 < arrayDeque.peek().f14575a) {
                return;
            }
            c cVarPoll = arrayDeque.poll();
            cVarPoll.getClass();
            p0(cVarPoll);
            e0();
        }
    }

    public abstract void e0();

    public final void g0() throws C1290k {
        int i10 = this.f14517P0;
        if (i10 == 1) {
            H();
            return;
        }
        if (i10 == 2) {
            H();
            y0();
        } else if (i10 != 3) {
            this.f14525V0 = true;
            k0();
        } else {
            C1005x.b("reinitializeCodec()");
            j0();
            T();
        }
    }

    public abstract boolean h0(long j10, long j11, o oVar, ByteBuffer byteBuffer, int i10, int i11, int i12, long j12, boolean z10, boolean z11, p509z3.r rVar) throws C1290k;

    @Override // androidx.media3.exoplayer.a, androidx.media3.exoplayer.i.b
    public void handleMessage(int i10, Object obj) throws C1290k {
        if (i10 == 11) {
            androidx.media3.exoplayer.j.a aVar = (androidx.media3.exoplayer.j.a) obj;
            aVar.getClass();
            this.f14553k0 = aVar;
            return;
        }
        if (i10 != 21) {
            if (i10 != 22) {
                return;
            }
            int i11 = Build.VERSION.SDK_INT;
            obj.getClass();
            L<String> l = (L) obj;
            if (this.f14551i1.equals(l)) {
                return;
            }
            if (i11 >= 31) {
                HashSet hashSet = new HashSet(l);
                HashSet hashSet2 = new HashSet();
                z0<String> it = this.f14551i1.iterator();
                while (it.hasNext()) {
                    String next = it.next();
                    if (!hashSet.remove(next)) {
                        hashSet2.add(next);
                    }
                }
                o oVar = this.f14558p0;
                if (oVar != null) {
                    if (!hashSet2.isEmpty()) {
                        oVar.p(new ArrayList(hashSet2));
                    }
                    if (!hashSet.isEmpty()) {
                        oVar.o(new ArrayList(hashSet));
                    }
                }
            }
            this.f14551i1 = l;
            return;
        }
        obj.getClass();
        C1280b c1280b = (C1280b) obj;
        this.f14547g1 = c1280b;
        o oVar2 = this.f14558p0;
        if (oVar2 != null) {
            Bundle bundle = new Bundle();
            for (Map.Entry<String, Object> entry : c1280b.f7016a.entrySet()) {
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
            oVar2.b(bundle);
        }
    }

    public final boolean i0(int i10) throws C1290k {
        C1281b0 c1281b0 = this.f31650c;
        c1281b0.a();
        H3.f fVar = this.f14530Y;
        fVar.g();
        int iY = y(c1281b0, fVar, i10 | 4);
        if (iY == -5) {
            a0(c1281b0);
            return true;
        }
        if (iY != -4 || !fVar.e(4)) {
            return false;
        }
        this.f14523U0 = true;
        g0();
        return false;
    }

    @Override // androidx.media3.exoplayer.j
    public final long j(long j10, long j11) {
        return N(j10, j11, this.f14505D0);
    }

    /* JADX WARN: Multi-variable type inference failed */
    public final void j0() {
        C1005x.b("releaseCodec()");
        try {
            o oVar = this.f14558p0;
            if (oVar != null) {
                oVar.release();
                this.f14533Z0.f7035b++;
                r rVar = this.f14565w0;
                rVar.getClass();
                Z(rVar.f14487a);
            }
            this.f14558p0 = null;
            try {
                MediaCrypto mediaCrypto = this.f14554l0;
                if (mediaCrypto != null) {
                    mediaCrypto.release();
                }
            } finally {
                this.f14554l0 = null;
                o0(null);
                n0();
            }
        } catch (Throwable th2) {
            this.f14558p0 = null;
            try {
                MediaCrypto mediaCrypto2 = this.f14554l0;
                if (mediaCrypto2 != null) {
                    mediaCrypto2.release();
                }
                throw th2;
            } finally {
                this.f14554l0 = null;
                o0(null);
                n0();
            }
        }
    }

    public abstract void k0() throws C1290k;

    @Override // androidx.media3.exoplayer.j
    public void l(float f10, float f11) throws C1290k {
        this.f14556n0 = f10;
        this.f14557o0 = f11;
        x0(this.f14559q0);
    }

    public final void l0() {
        this.f14521T0 = C.TIME_UNSET;
        O().f14580f = C.TIME_UNSET;
        this.f14537b1 = C.TIME_UNSET;
        this.f14513L0 = false;
        this.f14536b0.g();
        this.f14534a0.g();
        this.f14512K0 = false;
        S s10 = this.f14542e0;
        s10.getClass();
        s10.f10288a = A3.l.f201a;
        s10.f10290c = 0;
        s10.f10289b = 2;
    }

    public void m0() {
        this.f14507F0 = -1;
        this.f14532Z.f6068d = null;
        this.f14508G0 = -1;
        this.f14509H0 = null;
        this.f14521T0 = C.TIME_UNSET;
        O().f14580f = C.TIME_UNSET;
        this.f14537b1 = C.TIME_UNSET;
        this.f14506E0 = C.TIME_UNSET;
        this.f14519R0 = false;
        this.f14504C0 = C.TIME_UNSET;
        this.f14518Q0 = false;
        this.f14568z0 = false;
        this.f14502A0 = false;
        this.f14510I0 = false;
        this.f14516O0 = 0;
        this.f14517P0 = 0;
        this.f14515N0 = this.f14514M0 ? 1 : 0;
        this.f14543e1 = false;
        this.f14545f1 = 0L;
    }

    public final void n0() {
        m0();
        this.f14531Y0 = null;
        this.f14563u0 = null;
        this.f14565w0 = null;
        this.f14559q0 = null;
        this.f14560r0 = null;
        this.f14561s0 = false;
        this.f14520S0 = false;
        this.f14562t0 = -1.0f;
        this.f14566x0 = false;
        this.f14567y0 = false;
        this.f14503B0 = false;
        this.f14505D0 = false;
        this.f14514M0 = false;
        this.f14515N0 = 0;
    }

    public final void o0(androidx.media3.exoplayer.drm.f fVar) {
        if (fVar != null) {
            C1005x.b("setCodecDrmSession() sessionState: " + fVar.getState() + " uuid: " + fVar.a());
        }
        androidx.media3.exoplayer.drm.f fVar2 = this.f14550i0;
        if (fVar2 != fVar) {
            if (fVar != null) {
                fVar.c(null);
            }
            if (fVar2 != null) {
                fVar2.d(null);
            }
        }
        this.f14550i0 = fVar;
    }

    @Override // androidx.media3.exoplayer.a
    public void p() {
        this.f14546g0 = null;
        p0(c.f14574g);
        this.f14540d0.clear();
        if (!this.f14511J0) {
            I();
        } else {
            this.f14511J0 = false;
            l0();
        }
    }

    public final void p0(c cVar) {
        this.f14535a1 = cVar;
        long j10 = cVar.f14577c;
        if (j10 != C.TIME_UNSET) {
            this.f14539c1 = true;
            c0(j10);
        }
    }

    public final void q0(androidx.media3.exoplayer.drm.f fVar) {
        if (fVar != null) {
            C1005x.b("setCodecDrmSession() sessionState: " + fVar.getState() + " uuid: " + fVar.a());
        }
        androidx.media3.exoplayer.drm.f fVar2 = this.f14552j0;
        if (fVar2 != fVar) {
            if (fVar != null) {
                fVar.c(null);
            }
            if (fVar2 != null) {
                fVar2.d(null);
            }
        }
        this.f14552j0 = fVar;
    }

    @Override // androidx.media3.exoplayer.a
    public void r(long j10, boolean z10, boolean z11) throws C1290k {
        ArrayDeque<c> arrayDeque = this.f14540d0;
        if (!arrayDeque.isEmpty()) {
            this.f14535a1 = arrayDeque.getLast();
        }
        arrayDeque.clear();
        if (z11) {
            this.f14523U0 = false;
            this.f14525V0 = false;
            this.f14529X0 = false;
            if (this.f14511J0) {
                l0();
            } else if (I()) {
                T();
            }
            if (this.f14535a1.f14578d.h() > 0) {
                this.f14527W0 = true;
            }
            this.f14535a1.f14578d.b();
            this.f14535a1.f14579e = false;
        }
    }

    public boolean r0(H3.f fVar) {
        return false;
    }

    @Override // androidx.media3.exoplayer.j
    public void render(long j10, long j11) throws C1290k {
        boolean z10;
        boolean z11;
        boolean z12 = false;
        if (this.f14529X0) {
            this.f14529X0 = false;
            g0();
        }
        C1290k c1290k = this.f14531Y0;
        if (c1290k != null) {
            this.f14531Y0 = null;
            throw c1290k;
        }
        try {
            if (this.f14525V0) {
                k0();
                return;
            }
            if (this.f14546g0 != null || i0(2)) {
                T();
                if (this.f14511J0) {
                    Trace.beginSection("bypassRender");
                    while (A(j10, j11)) {
                    }
                    Trace.endSection();
                } else if (this.f14558p0 != null) {
                    this.f31654g.getClass();
                    long jElapsedRealtime = SystemClock.elapsedRealtime();
                    Trace.beginSection("drainAndFeed");
                    while (F(j10, j11)) {
                        long j12 = this.f14555m0;
                        if (j12 != C.TIME_UNSET) {
                            this.f31654g.getClass();
                            z11 = SystemClock.elapsedRealtime() - jElapsedRealtime < j12;
                        }
                        if (!z11) {
                            break;
                        }
                    }
                    while (G()) {
                        long j13 = this.f14555m0;
                        if (j13 != C.TIME_UNSET) {
                            this.f31654g.getClass();
                            z10 = SystemClock.elapsedRealtime() - jElapsedRealtime < j13;
                        }
                        if (!z10) {
                            break;
                        }
                    }
                    Trace.endSection();
                } else {
                    C1284e c1284e = this.f14533Z0;
                    int i10 = c1284e.f7037d;
                    J j14 = this.f31656j;
                    j14.getClass();
                    c1284e.f7037d = i10 + j14.skipData(j10 - this.l);
                    i0(1);
                }
                synchronized (this.f14533Z0) {
                }
            }
        } catch (MediaCodec.CryptoException e10) {
            throw o(e10, this.f14546g0, false, d0.w(e10.getErrorCode()));
        } catch (IllegalStateException e11) {
            boolean z13 = e11 instanceof MediaCodec.CodecException;
            if (!z13) {
                StackTraceElement[] stackTrace = e11.getStackTrace();
                if (stackTrace.length <= 0 || !stackTrace[0].getClassName().equals("android.media.MediaCodec")) {
                    throw e11;
                }
            }
            W(e11);
            if (z13 && ((MediaCodec.CodecException) e11).isRecoverable()) {
                z12 = true;
            }
            if (z12) {
                j0();
            }
            q qVarC = C(e11, this.f14565w0);
            throw o(qVarC, this.f14546g0, z12, qVarC.f14486a == 1101 ? 4006 : 4003);
        }
    }

    public boolean s0() {
        return true;
    }

    @Override // androidx.media3.exoplayer.a, androidx.media3.exoplayer.k
    public final int supportsMixedMimeTypeAdaptation() {
        return 8;
    }

    public boolean t0(r rVar) {
        return true;
    }

    public boolean u0() {
        int i10 = this.f14517P0;
        if (i10 == 3 || ((this.f14566x0 && !this.f14520S0) || (this.f14567y0 && this.f14519R0))) {
            return true;
        }
        if (i10 != 2) {
            return false;
        }
        try {
            y0();
            return false;
        } catch (C1290k e10) {
            C1005x.h("Failed to update the DRM session, releasing the codec instead.", e10);
            return true;
        }
    }

    public boolean v0(p509z3.r rVar) {
        return false;
    }

    /* JADX WARN: Code restructure failed: missing block: B:15:0x003a, code lost:
    
        if (r4 >= r0) goto L16;
     */
    @Override // androidx.media3.exoplayer.a
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public void w(p509z3.r[] r12, long r13, long r15, R3.InterfaceC1871v.b r17) throws I3.C1290k {
        /*
            r11 = this;
            O3.u$c r12 = r11.f14535a1
            long r0 = r12.f14577c
            r2 = -9223372036854775807(0x8000000000000001, double:-4.9E-324)
            int r12 = (r0 > r2 ? 1 : (r0 == r2 ? 0 : -1))
            if (r12 != 0) goto L24
            O3.u$c r4 = new O3.u$c
            r5 = -9223372036854775807(0x8000000000000001, double:-4.9E-324)
            r7 = r13
            r9 = r15
            r4.<init>(r5, r7, r9)
            r11.p0(r4)
            boolean r12 = r11.f14541d1
            if (r12 == 0) goto L56
            r11.e0()
            return
        L24:
            java.util.ArrayDeque<O3.u$c> r12 = r11.f14540d0
            boolean r0 = r12.isEmpty()
            if (r0 == 0) goto L57
            long r0 = r11.f14521T0
            int r4 = (r0 > r2 ? 1 : (r0 == r2 ? 0 : -1))
            if (r4 == 0) goto L3c
            long r4 = r11.f14537b1
            int r6 = (r4 > r2 ? 1 : (r4 == r2 ? 0 : -1))
            if (r6 == 0) goto L57
            int r0 = (r4 > r0 ? 1 : (r4 == r0 ? 0 : -1))
            if (r0 < 0) goto L57
        L3c:
            O3.u$c r4 = new O3.u$c
            r5 = -9223372036854775807(0x8000000000000001, double:-4.9E-324)
            r7 = r13
            r9 = r15
            r4.<init>(r5, r7, r9)
            r11.p0(r4)
            O3.u$c r12 = r11.f14535a1
            long r12 = r12.f14577c
            int r12 = (r12 > r2 ? 1 : (r12 == r2 ? 0 : -1))
            if (r12 == 0) goto L56
            r11.e0()
        L56:
            return
        L57:
            O3.u$c r0 = new O3.u$c
            long r1 = r11.f14521T0
            r3 = r13
            r5 = r15
            r0.<init>(r1, r3, r5)
            r12.add(r0)
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: O3.u.w(z3.r[], long, long, R3.v$b):void");
    }

    public abstract int w0(W w, p509z3.r rVar) throws y.b;

    public final boolean x0(p509z3.r rVar) throws C1290k {
        if (this.f14558p0 != null && this.f14517P0 != 3 && this.f31655h != 0) {
            float f10 = this.f14557o0;
            rVar.getClass();
            p509z3.r[] rVarArr = this.f31657k;
            rVarArr.getClass();
            float fL = L(f10, rVar, rVarArr);
            float f11 = this.f14562t0;
            if (f11 != fL) {
                if (fL == -1.0f) {
                    D();
                    return false;
                }
                if (f11 != -1.0f || fL > this.f14528X) {
                    Bundle bundle = new Bundle();
                    bundle.putFloat("operating-rate", fL);
                    o oVar = this.f14558p0;
                    oVar.getClass();
                    oVar.b(bundle);
                    this.f14562t0 = fL;
                }
            }
        }
        return true;
    }

    public final void y0() throws C1290k {
        C1005x.b("updateDrmSessionV()");
        androidx.media3.exoplayer.drm.f fVar = this.f14552j0;
        fVar.getClass();
        H3.b bVarB = fVar.b();
        if (bVarB instanceof androidx.media3.exoplayer.drm.q) {
            try {
                MediaCrypto mediaCrypto = this.f14554l0;
                mediaCrypto.getClass();
                mediaCrypto.setMediaDrmSession(((androidx.media3.exoplayer.drm.q) bVarB).f31958b);
            } catch (MediaCryptoException e10) {
                throw o(e10, this.f14546g0, false, 6006);
            }
        }
        o0(this.f14552j0);
        this.f14516O0 = 0;
        this.f14517P0 = 0;
    }

    public final void z(MediaFormat mediaFormat) {
        for (Map.Entry<String, Object> entry : this.f14547g1.f7016a.entrySet()) {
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

    public final void z0(long j10) throws C1290k {
        p509z3.r rVarF = this.f14535a1.f14578d.f(j10);
        if (rVarF == null && this.f14539c1 && this.f14560r0 != null) {
            rVarF = this.f14535a1.f14578d.e();
        }
        if (rVarF != null) {
            this.f14548h0 = rVarF;
        } else if (!this.f14561s0 || this.f14548h0 == null) {
            return;
        }
        p509z3.r rVar = this.f14548h0;
        rVar.getClass();
        b0(rVar, this.f14560r0);
        this.f14561s0 = false;
        this.f14539c1 = false;
    }

    /* JADX INFO: compiled from: MusicApp */
    public static class a extends Exception {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final String f14569a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public final boolean f14570b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public final r f14571c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        public final String f14572d;

        public a(p509z3.r rVar, y.b bVar, boolean z10, int i10) {
            this("Decoder init failed: [" + i10 + "], " + rVar, bVar, rVar.f86915o, z10, null, "androidx.media3.exoplayer.mediacodec.MediaCodecRenderer_" + (i10 < 0 ? "neg_" : "") + Math.abs(i10));
        }

        public a(String str, Throwable th2, String str2, boolean z10, r rVar, String str3) {
            super(str, th2);
            this.f14569a = str2;
            this.f14570b = z10;
            this.f14571c = rVar;
            this.f14572d = str3;
        }
    }

    public void c0(long j10) {
    }

    public void f0(H3.f fVar) throws C1290k {
    }
}
