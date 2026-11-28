package K3;

import C3.C0994l;
import C3.C1005x;
import C3.d0;
import C3.f0;
import I3.C1280b;
import I3.C1281b0;
import I3.C1284e;
import I3.C1285f;
import I3.C1290k;
import I3.c0;
import I3.w0;
import J3.R0;
import J4.D1;
import J4.N1;
import J4.P1;
import Uf.l0;
import android.content.Context;
import android.media.AudioDeviceInfo;
import android.media.LoudnessCodecController;
import android.media.MediaCrypto;
import android.media.MediaFormat;
import android.os.Build;
import android.os.Bundle;
import android.os.Handler;
import android.os.Looper;
import android.util.Pair;
import com.apple.android.mediaservices.javanative.common.CFTypes;
import com.google.android.exoplayer2.util.MimeTypes;
import java.math.RoundingMode;
import java.nio.ByteBuffer;
import java.nio.ByteOrder;
import java.util.ArrayDeque;
import java.util.ArrayList;
import java.util.Collections;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import java.util.Objects;
import p509z3.C7043f;
import p509z3.C7044g;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final class Q extends O3.u implements c0 {

    /* JADX INFO: renamed from: k1, reason: collision with root package name */
    public final Context f10269k1;

    /* JADX INFO: renamed from: l1, reason: collision with root package name */
    public final C1614q f10270l1;

    /* JADX INFO: renamed from: m1, reason: collision with root package name */
    public final M f10271m1;

    /* JADX INFO: renamed from: n1, reason: collision with root package name */
    public final O3.n f10272n1;

    /* JADX INFO: renamed from: o1, reason: collision with root package name */
    public int f10273o1;

    /* JADX INFO: renamed from: p1, reason: collision with root package name */
    public boolean f10274p1;

    /* JADX INFO: renamed from: q1, reason: collision with root package name */
    public p509z3.r f10275q1;

    /* JADX INFO: renamed from: r1, reason: collision with root package name */
    public p509z3.r f10276r1;

    /* JADX INFO: renamed from: s1, reason: collision with root package name */
    public long f10277s1;

    /* JADX INFO: renamed from: t1, reason: collision with root package name */
    public boolean f10278t1;

    /* JADX INFO: renamed from: u1, reason: collision with root package name */
    public boolean f10279u1;

    /* JADX INFO: renamed from: v1, reason: collision with root package name */
    public boolean f10280v1;

    /* JADX INFO: renamed from: w1, reason: collision with root package name */
    public boolean f10281w1;

    /* JADX INFO: renamed from: x1, reason: collision with root package name */
    public int f10282x1;

    /* JADX INFO: renamed from: y1, reason: collision with root package name */
    public boolean f10283y1;

    /* JADX INFO: renamed from: z1, reason: collision with root package name */
    public long f10284z1;

    /* JADX INFO: compiled from: MusicApp */
    public final class a {
        public a() {
        }

        public final void a(Exception exc) {
            C1005x.e("Audio sink error", exc);
            C1614q c1614q = Q.this.f10270l1;
            Handler handler = c1614q.f10418a;
            if (handler != null) {
                handler.post(new RunnableC1612o(c1614q, 0, exc));
            }
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public Q(Context context, O3.o.b bVar, Handler handler, androidx.media3.exoplayer.c.b bVar2, M m10) {
        super(context.getApplicationContext(), 1, bVar, 44100.0f);
        O3.n nVar = Build.VERSION.SDK_INT >= 35 ? new O3.n() : null;
        this.f10269k1 = context.getApplicationContext();
        this.f10271m1 = m10;
        this.f10272n1 = nVar;
        this.f10282x1 = -1000;
        this.f10270l1 = new C1614q(handler, bVar2);
        this.f10284z1 = com.google.android.exoplayer2.C.TIME_UNSET;
    }

    public final int A0(p509z3.r rVar) {
        C1604g c1604gA;
        M m10 = this.f10271m1;
        if (m10.f10213X) {
            c1604gA = C1604g.f10342d;
        } else {
            InterfaceC1606i.c cVarA = m10.f10234r.a(m10.g(rVar));
            C1604g.a aVar = new C1604g.a();
            aVar.f10346a = cVarA.f10367a;
            aVar.f10347b = cVarA.f10368b;
            aVar.f10348c = cVarA.f10369c;
            c1604gA = aVar.a();
        }
        if (!c1604gA.f10343a) {
            return 0;
        }
        int i10 = c1604gA.f10344b ? CFTypes.kCFStringEncodingASCII : 512;
        return c1604gA.f10345c ? i10 | com.google.android.exoplayer2.C.ROLE_FLAG_ENHANCED_DIALOG_INTELLIGIBILITY : i10;
    }

    @Override // O3.u
    public final C1285f B(O3.r rVar, p509z3.r rVar2, p509z3.r rVar3, boolean z10) {
        C1285f c1285fB = rVar.b(rVar2, rVar3);
        boolean z11 = this.f14552j0 == null && v0(rVar3);
        int i10 = c1285fB.f7060e;
        if (z11) {
            i10 |= 32768;
        }
        "OMX.google.raw.decoder".equals(rVar.f14487a);
        if (rVar3.f86916p > this.f10273o1) {
            i10 |= 64;
        }
        int i11 = i10;
        return new C1285f(rVar.f14487a, rVar2, rVar3, i11 == 0 ? c1285fB.f7059d : 0, i11);
    }

    public final void B0() {
        long jMax;
        ArrayDeque<M.f> arrayDeque;
        long j10;
        isEnded();
        M m10 = this.f10271m1;
        if (!m10.n() || m10.f10195F) {
            jMax = Long.MIN_VALUE;
        } else {
            long jMin = Math.min(m10.f10236t.getPositionUs(), d0.T(m10.f10232p.f10256e.f10376b, m10.j()));
            while (true) {
                arrayDeque = m10.f10225h;
                if (arrayDeque.isEmpty() || jMin < arrayDeque.getFirst().f10263c) {
                    break;
                } else {
                    m10.w = arrayDeque.remove();
                }
            }
            M.f fVar = m10.w;
            long jV = jMin - fVar.f10263c;
            long jY = d0.y(jV, fVar.f10261a.f86454a);
            boolean zIsEmpty = arrayDeque.isEmpty();
            M.e eVar = m10.f10218b;
            if (zIsEmpty) {
                A3.o oVar = eVar.f10260c;
                if (oVar.isActive()) {
                    if (oVar.f259n >= 1024) {
                        long j11 = oVar.f258m;
                        A3.n nVar = oVar.f256j;
                        nVar.getClass();
                        long jQ = j11 - ((long) (nVar.f224i.q() * (nVar.f225j * nVar.f217b)));
                        int i10 = oVar.f254h.f203a;
                        int i11 = oVar.f253g.f203a;
                        jV = i10 == i11 ? d0.V(jV, jQ, oVar.f259n, RoundingMode.DOWN) : d0.V(jV, jQ * ((long) i10), oVar.f259n * ((long) i11), RoundingMode.DOWN);
                    } else {
                        jV = (long) (((double) oVar.f249c) * jV);
                    }
                }
                M.f fVar2 = m10.w;
                j10 = fVar2.f10262b + jV;
                fVar2.f10264d = jV - jY;
            } else {
                M.f fVar3 = m10.w;
                j10 = fVar3.f10262b + jY + fVar3.f10264d;
            }
            long j12 = eVar.f10259b.f10298q;
            jMax = d0.T(m10.f10232p.f10256e.f10376b, j12) + j10;
            long j13 = m10.f10215Z;
            if (j12 > j13) {
                long jT = d0.T(m10.f10232p.f10256e.f10376b, j12 - j13);
                m10.f10215Z = j12;
                m10.f10217a0 += jT;
                if (m10.f10219b0 == null) {
                    m10.f10219b0 = new Handler(Looper.myLooper());
                }
                m10.f10219b0.removeCallbacksAndMessages(null);
                m10.f10219b0.postDelayed(new L(m10, 0), 100L);
            }
        }
        if (jMax != Long.MIN_VALUE) {
            if (!this.f10278t1) {
                jMax = Math.max(this.f10277s1, jMax);
            }
            this.f10277s1 = jMax;
            this.f10278t1 = false;
        }
    }

    @Override // O3.u
    public final float L(float f10, p509z3.r rVar, p509z3.r[] rVarArr) {
        int iMax = -1;
        for (p509z3.r rVar2 : rVarArr) {
            int i10 = rVar2.f86886H;
            if (i10 != -1) {
                iMax = Math.max(iMax, i10);
            }
        }
        if (iMax == -1) {
            return -1.0f;
        }
        return iMax * f10;
    }

    /* JADX WARN: Code duplicated, block: B:13:0x002b  */
    @Override // O3.u
    public final ArrayList M(I.W w, p509z3.r rVar, boolean z10) throws O3.y.b {
        l0 l0VarG;
        if (rVar.f86915o == null) {
            l0VarG = l0.f22820e;
        } else if (this.f10271m1.h(rVar) != 0) {
            List<O3.r> listE = O3.y.e(MimeTypes.AUDIO_RAW, false, false);
            O3.r rVar2 = listE.isEmpty() ? null : listE.get(0);
            if (rVar2 != null) {
                l0VarG = Uf.E.E(rVar2);
            } else {
                l0VarG = O3.y.g(w, rVar, z10, false);
            }
        } else {
            l0VarG = O3.y.g(w, rVar, z10, false);
        }
        HashMap<O3.y.a, List<O3.r>> map = O3.y.f14585a;
        ArrayList arrayList = new ArrayList(l0VarG);
        Collections.sort(arrayList, new O3.x(new O3.w(this.f10269k1, rVar)));
        return arrayList;
    }

    @Override // O3.u
    public final long N(long j10, long j11, boolean z10) {
        long jV;
        M m10 = this.f10271m1;
        boolean z11 = m10.l() && this.f10284z1 != com.google.android.exoplayer2.C.TIME_UNSET;
        if (this.f10283y1) {
            if (!m10.n()) {
                jV = -9223372036854775807L;
            } else if (M.d.a(m10.f10232p)) {
                jV = d0.T(m10.f10232p.f10256e.f10376b, m10.f10236t.i());
            } else {
                long jI = m10.f10236t.i();
                int iB = Z3.q.b(m10.f10232p.f10256e.f10375a);
                F3.m.y(iB != -2147483647);
                jV = d0.V(jI, 1000000L, iB, RoundingMode.DOWN);
            }
            if (this.f10281w1 && z11 && jV != com.google.android.exoplayer2.C.TIME_UNSET) {
                float fMin = Math.min(jV, this.f10284z1 - j10);
                p509z3.E e10 = m10.f10239x;
                return Math.max(10000L, (long) ((fMin / (e10 != null ? e10.f86454a : 1.0f)) / 2.0f));
            }
        } else if (z11 || this.f14525V0) {
            return 1000000L;
        }
        return 10000L;
    }

    @Override // O3.u
    public final O3.o.a P(O3.r rVar, p509z3.r rVar2, MediaCrypto mediaCrypto, float f10) {
        int iIntValue;
        Integer next;
        Pair<Integer, Integer> pairB;
        boolean z10 = true;
        p509z3.r[] rVarArr = this.f31657k;
        rVarArr.getClass();
        String str = rVar.f14487a;
        "OMX.google.raw.decoder".equals(str);
        int iMax = rVar2.f86916p;
        int i10 = 0;
        if (rVarArr.length != 1) {
            for (p509z3.r rVar3 : rVarArr) {
                if (rVar.b(rVar2, rVar3).f7059d != 0) {
                    "OMX.google.raw.decoder".equals(str);
                    iMax = Math.max(iMax, rVar3.f86916p);
                }
            }
        }
        this.f10273o1 = iMax;
        if (!str.equals("OMX.google.opus.decoder") && !str.equals("c2.android.opus.decoder") && !str.equals("OMX.google.vorbis.decoder") && !str.equals("c2.android.vorbis.decoder")) {
            z10 = false;
        }
        this.f10274p1 = z10;
        int i11 = this.f10273o1;
        MediaFormat mediaFormat = new MediaFormat();
        mediaFormat.setString("mime", rVar.f14489c);
        int i12 = rVar2.f86885G;
        mediaFormat.setInteger("channel-count", i12);
        int i13 = rVar2.f86886H;
        mediaFormat.setInteger("sample-rate", i13);
        C3.A.b(mediaFormat, rVar2.f86918r);
        C3.A.a(mediaFormat, "max-input-size", i11);
        mediaFormat.setInteger("priority", 0);
        if (f10 != -1.0f) {
            mediaFormat.setFloat("operating-rate", f10);
        }
        String str2 = rVar2.f86915o;
        if (MimeTypes.AUDIO_AC4.equals(str2) && (pairB = C0994l.b(rVar2)) != null) {
            C3.A.a(mediaFormat, "profile", ((Integer) pairB.first).intValue());
            C3.A.a(mediaFormat, "level", ((Integer) pairB.second).intValue());
        }
        int i14 = Build.VERSION.SDK_INT;
        z3.r.a aVar = new z3.r.a();
        aVar.f86959n = p509z3.A.n(MimeTypes.AUDIO_RAW);
        aVar.f86931F = i12;
        aVar.f86932G = i13;
        aVar.f86933H = 4;
        p509z3.r rVar4 = new p509z3.r(aVar);
        M m10 = this.f10271m1;
        if (m10.h(rVar4) == 2) {
            mediaFormat.setInteger("pcm-encoding", 4);
        }
        if (i14 >= 32) {
            mediaFormat.setInteger("max-output-channel-count", 99);
        }
        if (i14 >= 35) {
            mediaFormat.setInteger("importance", Math.max(0, -this.f10282x1));
        }
        p509z3.r rVar5 = null;
        if (Objects.equals(str2, "audio/iamf")) {
            InterfaceC1606i interfaceC1606i = m10.f10234r;
            C1598a c1598a = interfaceC1606i instanceof E ? ((E) interfaceC1606i).f10146h : null;
            int i15 = 12;
            if (c1598a == null) {
                C1005x.g("AudioCapabilities from the AudioSink are null, using default stereo output layout.");
                mediaFormat.setInteger("channel-mask", 12);
                mediaFormat.setInteger("max-output-channel-count", 2);
            } else {
                Uf.L<Integer> l = P.f10268a;
                Iterator<Integer> it = c1598a.f10319d.iterator();
                do {
                    if (!it.hasNext()) {
                        iIntValue = 0;
                        break;
                    }
                    next = it.next();
                    iIntValue = next.intValue();
                } while (!P.f10268a.contains(next));
                if (iIntValue != 0) {
                    i15 = iIntValue;
                } else {
                    for (Integer num : c1598a.f10318c) {
                        int iIntValue2 = num.intValue();
                        if (P.f10268a.contains(num)) {
                            i10 = iIntValue2;
                            break;
                        }
                    }
                    if (i10 != 0) {
                        i15 = i10;
                    }
                }
                int iBitCount = Integer.bitCount(i15);
                mediaFormat.setInteger("channel-mask", i15);
                mediaFormat.setInteger("max-output-channel-count", iBitCount);
            }
        }
        z(mediaFormat);
        if (MimeTypes.AUDIO_RAW.equals(rVar.f14488b) && !MimeTypes.AUDIO_RAW.equals(str2)) {
            rVar5 = rVar2;
        }
        this.f10276r1 = rVar5;
        return new O3.o.a(rVar, mediaFormat, rVar2, null, mediaCrypto, this.f10272n1);
    }

    @Override // O3.u
    public final void Q(H3.f fVar) {
        M.d dVar;
        p509z3.r rVar = fVar.f6066b;
        if (rVar != null && Objects.equals(rVar.f86915o, MimeTypes.AUDIO_OPUS) && this.f14511J0) {
            ByteBuffer byteBuffer = fVar.f6071g;
            byteBuffer.getClass();
            p509z3.r rVar2 = fVar.f6066b;
            rVar2.getClass();
            if (byteBuffer.remaining() == 8) {
                int i10 = (int) ((byteBuffer.order(ByteOrder.LITTLE_ENDIAN).getLong() * 48000) / com.google.android.exoplayer2.C.NANOS_PER_SECOND);
                M m10 = this.f10271m1;
                InterfaceC1605h interfaceC1605h = m10.f10236t;
                if (interfaceC1605h == null || !interfaceC1605h.g() || (dVar = m10.f10232p) == null || !dVar.f10256e.f10385k) {
                    return;
                }
                m10.f10236t.f(rVar2.f86888J, i10);
            }
        }
    }

    @Override // O3.u
    public final void W(Exception exc) {
        C1005x.e("Audio codec error", exc);
        C1614q c1614q = this.f10270l1;
        Handler handler = c1614q.f10418a;
        if (handler != null) {
            handler.post(new D1(c1614q, 2, exc));
        }
    }

    @Override // O3.u
    public final void X(final String str, final long j10, final long j11) {
        final C1614q c1614q = this.f10270l1;
        Handler handler = c1614q.f10418a;
        if (handler != null) {
            handler.post(new Runnable() { // from class: K3.m
                @Override // java.lang.Runnable
                public final void run() {
                    C1614q c1614q2 = c1614q;
                    c1614q2.getClass();
                    int i10 = d0.f1720a;
                    androidx.media3.exoplayer.c.this.f31743s.onAudioDecoderInitialized(str, j10, j11);
                }
            });
        }
    }

    @Override // O3.u
    public final void Y(C1280b c1280b) {
        C1614q c1614q = this.f10270l1;
        Handler handler = c1614q.f10418a;
        if (handler != null) {
            handler.post(new P1(c1614q, 1, c1280b));
        }
    }

    @Override // O3.u
    public final void Z(String str) {
        C1614q c1614q = this.f10270l1;
        Handler handler = c1614q.f10418a;
        if (handler != null) {
            handler.post(new f0(c1614q, 1, str));
        }
    }

    @Override // O3.u
    public final C1285f a0(C1281b0 c1281b0) throws C1290k {
        p509z3.r rVar = (p509z3.r) c1281b0.f7018b;
        rVar.getClass();
        this.f10275q1 = rVar;
        C1285f c1285fA0 = super.a0(c1281b0);
        C1614q c1614q = this.f10270l1;
        Handler handler = c1614q.f10418a;
        if (handler != null) {
            handler.post(new N1(c1614q, rVar, c1285fA0, 2));
        }
        return c1285fA0;
    }

    @Override // I3.c0
    public final void b(p509z3.E e10) {
        M m10 = this.f10271m1;
        if (m10.t()) {
            m10.f10239x = e10;
            if (m10.n()) {
                m10.f10236t.b(m10.f10239x);
                m10.f10239x = m10.f10236t.getPlaybackParameters();
                return;
            }
            return;
        }
        p509z3.E e11 = new p509z3.E(d0.i(e10.f86454a, 0.1f, 8.0f), d0.i(e10.f86455b, 0.1f, 8.0f));
        m10.f10239x = e11;
        M.f fVar = new M.f(e11, com.google.android.exoplayer2.C.TIME_UNSET, com.google.android.exoplayer2.C.TIME_UNSET);
        if (m10.n()) {
            m10.f10238v = fVar;
        } else {
            m10.w = fVar;
        }
    }

    /* JADX WARN: Code duplicated, block: B:40:0x00da A[Catch: r -> 0x00d8, TryCatch #0 {r -> 0x00d8, blocks: (B:32:0x00bf, B:35:0x00c5, B:37:0x00ce, B:41:0x00dc, B:40:0x00da), top: B:45:0x00bf }] */
    @Override // O3.u
    public final void b0(p509z3.r rVar, MediaFormat mediaFormat) throws C1290k {
        int iA;
        p509z3.r rVar2 = this.f10276r1;
        int[] iArr = null;
        if (rVar2 != null) {
            rVar = rVar2;
        } else if (this.f14558p0 != null) {
            mediaFormat.getClass();
            if (MimeTypes.AUDIO_RAW.equals(rVar.f86915o)) {
                iA = rVar.f86887I;
            } else if (mediaFormat.containsKey("pcm-encoding")) {
                iA = mediaFormat.getInteger("pcm-encoding");
            } else {
                iA = mediaFormat.containsKey("v-bits-per-sample") ? d0.A(mediaFormat.getInteger("v-bits-per-sample"), ByteOrder.LITTLE_ENDIAN) : 2;
            }
            z3.r.a aVar = new z3.r.a();
            aVar.f86959n = p509z3.A.n(MimeTypes.AUDIO_RAW);
            aVar.f86933H = iA;
            aVar.f86934I = rVar.f86888J;
            aVar.f86935J = rVar.f86889K;
            aVar.f86957k = rVar.l;
            aVar.f86947a = rVar.f86902a;
            aVar.f86948b = rVar.f86903b;
            aVar.f86949c = Uf.E.y(rVar.f86904c);
            aVar.f86950d = rVar.f86905d;
            aVar.f86951e = rVar.f86906e;
            aVar.f86952f = rVar.f86907f;
            aVar.f86931F = mediaFormat.getInteger("channel-count");
            aVar.f86932G = mediaFormat.getInteger("sample-rate");
            rVar = new p509z3.r(aVar);
            if (this.f10274p1) {
                int i10 = rVar.f86885G;
                if (i10 == 3) {
                    iArr = new int[]{0, 2, 1};
                } else if (i10 == 5) {
                    iArr = new int[]{0, 2, 1, 3, 4};
                } else if (i10 == 6) {
                    iArr = new int[]{0, 2, 1, 5, 3, 4};
                } else if (i10 == 7) {
                    iArr = new int[]{0, 2, 1, 6, 5, 3, 4};
                } else if (i10 == 8) {
                    iArr = new int[]{0, 2, 1, 7, 5, 6, 3, 4};
                }
            }
        }
        try {
            boolean z10 = this.f14511J0;
            M m10 = this.f10271m1;
            if (z10) {
                w0 w0Var = this.f31651d;
                w0Var.getClass();
                if (w0Var.f7177a != 0) {
                    w0 w0Var2 = this.f31651d;
                    w0Var2.getClass();
                    m10.f10226i = w0Var2.f7177a;
                } else {
                    m10.f10226i = 0;
                }
            } else {
                m10.f10226i = 0;
            }
            m10.c(rVar, iArr);
        } catch (r e10) {
            throw o(e10, e10.f10420a, false, 5001);
        }
    }

    @Override // O3.u
    public final void c0(long j10) {
        this.f10271m1.getClass();
    }

    @Override // O3.u
    public final void e0() {
        this.f10271m1.f10194E = true;
    }

    @Override // I3.c0
    public final boolean g() {
        boolean z10 = this.f10280v1;
        this.f10280v1 = false;
        return z10;
    }

    @Override // androidx.media3.exoplayer.j, androidx.media3.exoplayer.k
    public final String getName() {
        return "MediaCodecAudioRenderer";
    }

    @Override // I3.c0
    public final p509z3.E getPlaybackParameters() {
        return this.f10271m1.f10239x;
    }

    @Override // I3.c0
    public final long getPositionUs() {
        if (this.f31655h == 2) {
            B0();
        }
        return this.f10277s1;
    }

    /* JADX WARN: Code duplicated, block: B:28:0x0055  */
    /* JADX WARN: Code duplicated, block: B:37:0x0071  */
    @Override // O3.u
    public final boolean h0(long j10, long j11, O3.o oVar, ByteBuffer byteBuffer, int i10, int i11, int i12, long j12, boolean z10, boolean z11, p509z3.r rVar) throws C1290k {
        int i13;
        int i14;
        byteBuffer.getClass();
        this.f10284z1 = com.google.android.exoplayer2.C.TIME_UNSET;
        if (this.f10276r1 != null && (i11 & 2) != 0) {
            oVar.getClass();
            oVar.j(i10);
            return true;
        }
        M m10 = this.f10271m1;
        if (z10) {
            if (oVar != null) {
                oVar.j(i10);
            }
            this.f14533Z0.f7039f += i12;
            m10.f10194E = true;
            return true;
        }
        try {
            if (!m10.k(j12, i12, byteBuffer)) {
                this.f10284z1 = j12;
                return false;
            }
            if (oVar != null) {
                oVar.j(i10);
            }
            this.f14533Z0.f7038e += i12;
            return true;
        } catch (C1615s e10) {
            p509z3.r rVar2 = this.f10275q1;
            if (this.f14511J0) {
                w0 w0Var = this.f31651d;
                w0Var.getClass();
                if (w0Var.f7177a != 0) {
                    i14 = 5004;
                } else {
                    i14 = 5001;
                }
            } else {
                i14 = 5001;
            }
            throw o(e10, rVar2, e10.f10421a, i14);
        } catch (C1617u e11) {
            if (this.f14511J0) {
                w0 w0Var2 = this.f31651d;
                w0Var2.getClass();
                if (w0Var2.f7177a != 0) {
                    i13 = 5003;
                } else {
                    i13 = 5002;
                }
            } else {
                i13 = 5002;
            }
            throw o(e11, rVar, e11.f10423b, i13);
        }
    }

    /* JADX WARN: Code duplicated, block: B:47:0x0081  */
    /* JADX WARN: Code duplicated, block: B:49:0x0085  */
    @Override // O3.u, androidx.media3.exoplayer.a, androidx.media3.exoplayer.i.b
    public final void handleMessage(int i10, Object obj) throws C1290k {
        O3.n nVar;
        M m10 = this.f10271m1;
        if (i10 == 2) {
            obj.getClass();
            float fFloatValue = ((Float) obj).floatValue();
            if (m10.f10197H != fFloatValue) {
                m10.f10197H = fFloatValue;
                if (m10.n()) {
                    m10.f10236t.setVolume(m10.f10197H);
                    return;
                }
                return;
            }
            return;
        }
        if (i10 == 3) {
            C7043f c7043f = (C7043f) obj;
            c7043f.getClass();
            if (m10.f10237u.equals(c7043f)) {
                return;
            }
            m10.f10237u = c7043f;
            if (m10.f10211V) {
                return;
            }
            m10.q();
            return;
        }
        if (i10 == 6) {
            C7044g c7044g = (C7044g) obj;
            c7044g.getClass();
            if (m10.f10208S.equals(c7044g)) {
                return;
            }
            if (m10.f10236t != null) {
                m10.f10208S.getClass();
            }
            m10.f10208S = c7044g;
            return;
        }
        if (i10 == 12) {
            AudioDeviceInfo audioDeviceInfo = (AudioDeviceInfo) obj;
            m10.f10209T = audioDeviceInfo;
            InterfaceC1605h interfaceC1605h = m10.f10236t;
            if (interfaceC1605h != null) {
                interfaceC1605h.a(audioDeviceInfo);
                return;
            }
            return;
        }
        if (i10 == 16) {
            obj.getClass();
            this.f10282x1 = ((Integer) obj).intValue();
            O3.o oVar = this.f14558p0;
            if (oVar != null && Build.VERSION.SDK_INT >= 35) {
                Bundle bundle = new Bundle();
                bundle.putInt("importance", Math.max(0, -this.f10282x1));
                oVar.b(bundle);
                return;
            }
            return;
        }
        if (i10 == 9) {
            obj.getClass();
            m10.f10240y = ((Boolean) obj).booleanValue();
            M.f fVar = new M.f(m10.t() ? p509z3.E.f86451d : m10.f10239x, com.google.android.exoplayer2.C.TIME_UNSET, com.google.android.exoplayer2.C.TIME_UNSET);
            if (m10.n()) {
                m10.f10238v = fVar;
                return;
            } else {
                m10.w = fVar;
                return;
            }
        }
        if (i10 == 10) {
            obj.getClass();
            int iIntValue = ((Integer) obj).intValue();
            if (m10.f10207R) {
                if (m10.f10206Q == iIntValue) {
                    m10.f10207R = false;
                    if (m10.f10206Q != iIntValue) {
                        m10.f10206Q = iIntValue;
                        m10.f10205P = iIntValue != 0;
                        m10.q();
                    }
                }
            } else if (m10.f10206Q != iIntValue) {
                m10.f10206Q = iIntValue;
                m10.f10205P = iIntValue != 0;
                m10.q();
            }
            if (Build.VERSION.SDK_INT < 35 || (nVar = this.f10272n1) == null) {
                return;
            }
            nVar.b(iIntValue);
            return;
        }
        if (i10 == 19) {
            obj.getClass();
            int iIntValue2 = ((Integer) obj).intValue();
            m10.getClass();
            if (iIntValue2 == 0 || iIntValue2 == -1) {
                iIntValue2 = -1;
            }
            if (m10.f10210U == iIntValue2) {
                return;
            }
            m10.f10210U = iIntValue2;
            m10.q();
            return;
        }
        if (i10 != 20) {
            super.handleMessage(i10, obj);
            return;
        }
        obj.getClass();
        InterfaceC1606i interfaceC1606i = (InterfaceC1606i) obj;
        if (interfaceC1606i.equals(m10.f10234r)) {
            return;
        }
        m10.f10234r.release();
        m10.f10234r = interfaceC1606i;
        K k10 = m10.f10235s;
        if (k10 != null) {
            interfaceC1606i.b(k10);
        }
        m10.q();
    }

    @Override // androidx.media3.exoplayer.a, androidx.media3.exoplayer.j
    public final boolean isEnded() {
        if (!this.f14525V0) {
            return false;
        }
        M m10 = this.f10271m1;
        if (m10.n()) {
            return m10.f10201L && !m10.l();
        }
        return true;
    }

    @Override // androidx.media3.exoplayer.j
    public final boolean isReady() {
        return this.f10271m1.l();
    }

    @Override // O3.u
    public final void k0() throws C1290k {
        try {
            M m10 = this.f10271m1;
            if (!m10.f10201L && m10.n() && m10.e()) {
                if (!m10.f10202M) {
                    m10.f10202M = true;
                    if (m10.f10236t.g()) {
                        m10.f10203N = false;
                    }
                    m10.f10236t.stop();
                }
                m10.f10201L = true;
            }
            long j10 = this.f14535a1.f14580f;
            if (j10 != com.google.android.exoplayer2.C.TIME_UNSET) {
                this.f10284z1 = j10;
            }
        } catch (C1617u e10) {
            throw o(e10, e10.f10424c, e10.f10423b, this.f14511J0 ? 5003 : 5002);
        }
    }

    @Override // O3.u, androidx.media3.exoplayer.a
    public final void p() {
        C1614q c1614q = this.f10270l1;
        this.f10279u1 = true;
        this.f10275q1 = null;
        this.f10284z1 = com.google.android.exoplayer2.C.TIME_UNSET;
        this.f10281w1 = false;
        try {
            this.f10271m1.f();
            try {
                super.p();
            } finally {
                c1614q.a(this.f14533Z0);
            }
        } catch (Throwable th2) {
            try {
                super.p();
                throw th2;
            } finally {
                c1614q.a(this.f14533Z0);
            }
        }
    }

    @Override // androidx.media3.exoplayer.a
    public final void q(boolean z10, boolean z11) throws C1290k {
        C1284e c1284e = new C1284e();
        this.f14533Z0 = c1284e;
        C1614q c1614q = this.f10270l1;
        Handler handler = c1614q.f10418a;
        if (handler != null) {
            handler.post(new RunnableC1611n(c1614q, 0, c1284e));
        }
        w0 w0Var = this.f31651d;
        w0Var.getClass();
        boolean z12 = w0Var.f7178b;
        M m10 = this.f10271m1;
        if (z12) {
            F3.m.y(m10.f10205P);
            if (!m10.f10211V) {
                m10.f10211V = true;
                m10.q();
            }
        } else if (m10.f10211V) {
            m10.f10211V = false;
            m10.q();
        }
        R0 r10 = this.f31653f;
        r10.getClass();
        m10.f10229m = r10;
        C3.Q q2 = this.f31654g;
        q2.getClass();
        m10.f10234r.e(q2);
        m10.f10230n = new a();
    }

    @Override // O3.u, androidx.media3.exoplayer.a
    public final void r(long j10, boolean z10, boolean z11) throws C1290k {
        super.r(j10, z10, z11);
        this.f10271m1.f();
        this.f10277s1 = j10;
        this.f10284z1 = com.google.android.exoplayer2.C.TIME_UNSET;
        this.f10280v1 = false;
        this.f10281w1 = false;
        this.f10278t1 = true;
    }

    @Override // androidx.media3.exoplayer.a
    public final void s() {
        O3.n nVar;
        this.f10271m1.f10234r.release();
        if (Build.VERSION.SDK_INT < 35 || (nVar = this.f10272n1) == null) {
            return;
        }
        nVar.f14475a.clear();
        LoudnessCodecController loudnessCodecController = nVar.f14477c;
        if (loudnessCodecController != null) {
            loudnessCodecController.close();
        }
    }

    @Override // androidx.media3.exoplayer.a
    public final void t() {
        M m10 = this.f10271m1;
        this.f10280v1 = false;
        this.f10281w1 = false;
        this.f10284z1 = com.google.android.exoplayer2.C.TIME_UNSET;
        try {
            C1005x.b("onReset()");
            try {
                this.f14511J0 = false;
                l0();
                j0();
                q0(null);
                if (this.f10279u1) {
                    this.f10279u1 = false;
                    m10.r();
                }
            } catch (Throwable th2) {
                q0(null);
                throw th2;
            }
        } catch (Throwable th3) {
            if (this.f10279u1) {
                this.f10279u1 = false;
                m10.r();
            }
            throw th3;
        }
    }

    @Override // androidx.media3.exoplayer.a
    public final void u() {
        this.f10271m1.o();
        this.f10283y1 = true;
    }

    @Override // androidx.media3.exoplayer.a
    public final void v() {
        B0();
        this.f10283y1 = false;
        M m10 = this.f10271m1;
        m10.f10204O = false;
        if (m10.n()) {
            m10.f10236t.pause();
        }
        this.f10281w1 = false;
    }

    @Override // O3.u
    public final boolean v0(p509z3.r rVar) {
        w0 w0Var = this.f31651d;
        w0Var.getClass();
        if (w0Var.f7177a != 0) {
            int iA0 = A0(rVar);
            if ((iA0 & 512) != 0) {
                w0 w0Var2 = this.f31651d;
                w0Var2.getClass();
                if (w0Var2.f7177a == 2 || (iA0 & 1024) != 0) {
                    return true;
                }
                if (rVar.f86888J == 0 && rVar.f86889K == 0) {
                    return true;
                }
            }
        }
        return this.f10271m1.h(rVar) != 0;
    }

    /* JADX WARN: Code duplicated, block: B:28:0x0054  */
    /* JADX WARN: Code duplicated, block: B:48:0x00ac  */
    @Override // O3.u
    public final int w0(I.W w, p509z3.r rVar) throws O3.y.b {
        int iA0;
        l0 l0VarG;
        boolean z10;
        if (!p509z3.A.i(rVar.f86915o)) {
            return androidx.media3.exoplayer.k.e(0, 0, 0, 0);
        }
        boolean z11 = true;
        int i10 = rVar.f86894P;
        boolean z12 = i10 != 0;
        boolean z13 = i10 == 0 || i10 == 2;
        int i11 = 8;
        M m10 = this.f10271m1;
        if (z13) {
            if (z12) {
                List<O3.r> listE = O3.y.e(MimeTypes.AUDIO_RAW, false, false);
                if ((listE.isEmpty() ? null : listE.get(0)) == null) {
                    iA0 = 0;
                }
            }
            iA0 = A0(rVar);
            if (m10.h(rVar) != 0) {
                return androidx.media3.exoplayer.k.e(4, 8, 32, iA0);
            }
        } else {
            iA0 = 0;
        }
        String str = rVar.f86915o;
        if (MimeTypes.AUDIO_RAW.equals(str) && m10.h(rVar) == 0) {
            return androidx.media3.exoplayer.k.e(1, 0, 0, 0);
        }
        z3.r.a aVar = new z3.r.a();
        aVar.f86959n = p509z3.A.n(MimeTypes.AUDIO_RAW);
        aVar.f86931F = rVar.f86885G;
        aVar.f86932G = rVar.f86886H;
        aVar.f86933H = 2;
        if (m10.h(new p509z3.r(aVar)) == 0) {
            return androidx.media3.exoplayer.k.e(1, 0, 0, 0);
        }
        if (str == null) {
            l0VarG = l0.f22820e;
        } else if (m10.h(rVar) != 0) {
            List<O3.r> listE2 = O3.y.e(MimeTypes.AUDIO_RAW, false, false);
            O3.r rVar2 = listE2.isEmpty() ? null : listE2.get(0);
            if (rVar2 != null) {
                l0VarG = Uf.E.E(rVar2);
            } else {
                l0VarG = O3.y.g(w, rVar, false, false);
            }
        } else {
            l0VarG = O3.y.g(w, rVar, false, false);
        }
        if (l0VarG.isEmpty()) {
            return androidx.media3.exoplayer.k.e(1, 0, 0, 0);
        }
        if (!z13) {
            return androidx.media3.exoplayer.k.e(2, 0, 0, 0);
        }
        O3.r rVar3 = (O3.r) l0VarG.get(0);
        Context context = this.f10269k1;
        boolean zE = rVar3.e(context, rVar);
        if (!zE) {
            int i12 = 1;
            while (true) {
                if (i12 >= l0VarG.f22822d) {
                    z10 = true;
                    z11 = zE;
                    break;
                }
                O3.r rVar4 = (O3.r) l0VarG.get(i12);
                if (rVar4.e(context, rVar)) {
                    z10 = false;
                    rVar3 = rVar4;
                    break;
                }
                i12++;
            }
        } else {
            z10 = true;
            z11 = zE;
            break;
        }
        int i13 = z11 ? 4 : 3;
        if (z11 && rVar3.f(rVar)) {
            i11 = 16;
        }
        return i13 | i11 | 32 | (rVar3.f14493g ? 64 : 0) | (z10 ? 128 : 0) | iA0;
    }

    @Override // androidx.media3.exoplayer.a, androidx.media3.exoplayer.j
    public final c0 getMediaClock() {
        return this;
    }
}
