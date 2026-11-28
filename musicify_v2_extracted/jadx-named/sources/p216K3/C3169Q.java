package p216K3;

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
import androidx.media3.exoplayer.C9200c;
import androidx.media3.exoplayer.InterfaceC9235k;
import com.apple.android.mediaservices.javanative.common.CFTypes;
import com.google.android.exoplayer2.C16311C;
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
import p003A3.C0059n;
import p003A3.C0060o;
import p047C3.C0487A;
import p047C3.C0503Q;
import p047C3.C0519d0;
import p047C3.C0534l;
import p047C3.C0550x;
import p047C3.RunnableC0523f0;
import p112F3.C1255m;
import p154H3.C1890f;
import p170I.C2084W;
import p174I3.C2208b;
import p174I3.C2209b0;
import p174I3.C2214e;
import p174I3.C2216f;
import p174I3.C2226k;
import p174I3.C2251w0;
import p174I3.InterfaceC2211c0;
import p195J3.C2478R0;
import p196J4.RunnableC2556D1;
import p196J4.RunnableC2606N1;
import p196J4.RunnableC2616P1;
import p297O3.AbstractC4338u;
import p297O3.C4331n;
import p297O3.C4335r;
import p297O3.C4340w;
import p297O3.C4341x;
import p297O3.C4342y;
import p297O3.InterfaceC4332o;
import p434Uf.AbstractC6765E;
import p434Uf.AbstractC6772L;
import p434Uf.C6809l0;
import p521Z3.C8203q;
import p987z3.C25700A;
import p987z3.C25704E;
import p987z3.C25727f;
import p987z3.C25728g;
import p987z3.C25739r;

/* JADX INFO: renamed from: K3.Q */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final class C3169Q extends AbstractC4338u implements InterfaceC2211c0 {

    /* JADX INFO: renamed from: k1 */
    public final Context f10386k1;

    /* JADX INFO: renamed from: l1 */
    public final C3192q f10387l1;

    /* JADX INFO: renamed from: m1 */
    public final C3165M f10388m1;

    /* JADX INFO: renamed from: n1 */
    public final C4331n f10389n1;

    /* JADX INFO: renamed from: o1 */
    public int f10390o1;

    /* JADX INFO: renamed from: p1 */
    public boolean f10391p1;

    /* JADX INFO: renamed from: q1 */
    public C25739r f10392q1;

    /* JADX INFO: renamed from: r1 */
    public C25739r f10393r1;

    /* JADX INFO: renamed from: s1 */
    public long f10394s1;

    /* JADX INFO: renamed from: t1 */
    public boolean f10395t1;

    /* JADX INFO: renamed from: u1 */
    public boolean f10396u1;

    /* JADX INFO: renamed from: v1 */
    public boolean f10397v1;

    /* JADX INFO: renamed from: w1 */
    public boolean f10398w1;

    /* JADX INFO: renamed from: x1 */
    public int f10399x1;

    /* JADX INFO: renamed from: y1 */
    public boolean f10400y1;

    /* JADX INFO: renamed from: z1 */
    public long f10401z1;

    /* JADX INFO: renamed from: K3.Q$a */
    /* JADX INFO: compiled from: MusicApp */
    public final class a {
        public a() {
        }

        /* JADX INFO: renamed from: a */
        public final void m5008a(Exception exc) {
            C0550x.m1060e("Audio sink error", exc);
            C3192q c3192q = C3169Q.this.f10387l1;
            Handler handler = c3192q.f10537a;
            if (handler != null) {
                handler.post(new RunnableC3190o(c3192q, 0, exc));
            }
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C3169Q(Context context, InterfaceC4332o.b bVar, Handler handler, C9200c.b bVar2, C3165M c3165m) {
        super(context.getApplicationContext(), 1, bVar, 44100.0f);
        C4331n c4331n = Build.VERSION.SDK_INT >= 35 ? new C4331n() : null;
        this.f10386k1 = context.getApplicationContext();
        this.f10388m1 = c3165m;
        this.f10389n1 = c4331n;
        this.f10399x1 = -1000;
        this.f10387l1 = new C3192q(handler, bVar2);
        this.f10401z1 = C16311C.TIME_UNSET;
    }

    /* JADX INFO: renamed from: A0 */
    public final int m4981A0(C25739r c25739r) {
        C3182g c3182gM5026a;
        C3165M c3165m = this.f10388m1;
        if (c3165m.f10328X) {
            c3182gM5026a = C3182g.f10461d;
        } else {
            InterfaceC3184i.c cVarMo4937a = c3165m.f10350r.mo4937a(c3165m.m4961g(c25739r));
            C3182g.a aVar = new C3182g.a();
            aVar.f10465a = cVarMo4937a.f10486a;
            aVar.f10466b = cVarMo4937a.f10487b;
            aVar.f10467c = cVarMo4937a.f10488c;
            c3182gM5026a = aVar.m5026a();
        }
        if (!c3182gM5026a.f10462a) {
            return 0;
        }
        int i10 = c3182gM5026a.f10463b ? CFTypes.kCFStringEncodingASCII : 512;
        return c3182gM5026a.f10464c ? i10 | C16311C.ROLE_FLAG_ENHANCED_DIALOG_INTELLIGIBILITY : i10;
    }

    @Override // p297O3.AbstractC4338u
    /* JADX INFO: renamed from: B */
    public final C2216f mo4982B(C4335r c4335r, C25739r c25739r, C25739r c25739r2, boolean z10) {
        C2216f c2216fM6600b = c4335r.m6600b(c25739r, c25739r2);
        boolean z11 = this.f14738j0 == null && mo5006v0(c25739r2);
        int i10 = c2216fM6600b.f7130e;
        if (z11) {
            i10 |= 32768;
        }
        "OMX.google.raw.decoder".equals(c4335r.f14672a);
        if (c25739r2.f88848p > this.f10390o1) {
            i10 |= 64;
        }
        int i11 = i10;
        return new C2216f(c4335r.f14672a, c25739r, c25739r2, i11 == 0 ? c2216fM6600b.f7129d : 0, i11);
    }

    /* JADX INFO: renamed from: B0 */
    public final void m4983B0() {
        long jMax;
        ArrayDeque<C3165M.f> arrayDeque;
        long j10;
        isEnded();
        C3165M c3165m = this.f10388m1;
        if (!c3165m.m4967n() || c3165m.f10310F) {
            jMax = Long.MIN_VALUE;
        } else {
            long jMin = Math.min(c3165m.f10352t.getPositionUs(), C0519d0.m975T(c3165m.f10348p.f10373e.f10495b, c3165m.m4963j()));
            while (true) {
                arrayDeque = c3165m.f10340h;
                if (arrayDeque.isEmpty() || jMin < arrayDeque.getFirst().f10380c) {
                    break;
                } else {
                    c3165m.f10355w = arrayDeque.remove();
                }
            }
            C3165M.f fVar = c3165m.f10355w;
            long jM977V = jMin - fVar.f10380c;
            long jM1011y = C0519d0.m1011y(jM977V, fVar.f10378a.f88372a);
            boolean zIsEmpty = arrayDeque.isEmpty();
            C3165M.e eVar = c3165m.f10333b;
            if (zIsEmpty) {
                C0060o c0060o = eVar.f10377c;
                if (c0060o.isActive()) {
                    if (c0060o.f222n >= 1024) {
                        long j11 = c0060o.f221m;
                        C0059n c0059n = c0060o.f218j;
                        c0059n.getClass();
                        long jMo174q = j11 - ((long) (c0059n.f185i.mo174q() * (c0059n.f186j * c0059n.f178b)));
                        int i10 = c0060o.f216h.f164a;
                        int i11 = c0060o.f215g.f164a;
                        jM977V = i10 == i11 ? C0519d0.m977V(jM977V, jMo174q, c0060o.f222n, RoundingMode.DOWN) : C0519d0.m977V(jM977V, jMo174q * ((long) i10), c0060o.f222n * ((long) i11), RoundingMode.DOWN);
                    } else {
                        jM977V = (long) (((double) c0060o.f211c) * jM977V);
                    }
                }
                C3165M.f fVar2 = c3165m.f10355w;
                j10 = fVar2.f10379b + jM977V;
                fVar2.f10381d = jM977V - jM1011y;
            } else {
                C3165M.f fVar3 = c3165m.f10355w;
                j10 = fVar3.f10379b + jM1011y + fVar3.f10381d;
            }
            long j12 = eVar.f10376b.f10416q;
            jMax = C0519d0.m975T(c3165m.f10348p.f10373e.f10495b, j12) + j10;
            long j13 = c3165m.f10330Z;
            if (j12 > j13) {
                long jM975T = C0519d0.m975T(c3165m.f10348p.f10373e.f10495b, j12 - j13);
                c3165m.f10330Z = j12;
                c3165m.f10332a0 += jM975T;
                if (c3165m.f10334b0 == null) {
                    c3165m.f10334b0 = new Handler(Looper.myLooper());
                }
                c3165m.f10334b0.removeCallbacksAndMessages(null);
                c3165m.f10334b0.postDelayed(new RunnableC3164L(c3165m, 0), 100L);
            }
        }
        if (jMax != Long.MIN_VALUE) {
            if (!this.f10395t1) {
                jMax = Math.max(this.f10394s1, jMax);
            }
            this.f10394s1 = jMax;
            this.f10395t1 = false;
        }
    }

    @Override // p297O3.AbstractC4338u
    /* JADX INFO: renamed from: L */
    public final float mo4984L(float f10, C25739r c25739r, C25739r[] c25739rArr) {
        int iMax = -1;
        for (C25739r c25739r2 : c25739rArr) {
            int i10 = c25739r2.f88817H;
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
    @Override // p297O3.AbstractC4338u
    /* JADX INFO: renamed from: M */
    public final ArrayList mo4985M(C2084W c2084w, C25739r c25739r, boolean z10) throws C4342y.b {
        C6809l0 c6809l0M6651g;
        if (c25739r.f88847o == null) {
            c6809l0M6651g = C6809l0.f23112e;
        } else if (this.f10388m1.m4962h(c25739r) != 0) {
            List<C4335r> listM6649e = C4342y.m6649e(MimeTypes.AUDIO_RAW, false, false);
            C4335r c4335r = listM6649e.isEmpty() ? null : listM6649e.get(0);
            if (c4335r != null) {
                c6809l0M6651g = AbstractC6765E.m9119E(c4335r);
            } else {
                c6809l0M6651g = C4342y.m6651g(c2084w, c25739r, z10, false);
            }
        } else {
            c6809l0M6651g = C4342y.m6651g(c2084w, c25739r, z10, false);
        }
        HashMap<C4342y.a, List<C4335r>> map = C4342y.f14771a;
        ArrayList arrayList = new ArrayList(c6809l0M6651g);
        Collections.sort(arrayList, new C4341x(new C4340w(this.f10386k1, c25739r)));
        return arrayList;
    }

    @Override // p297O3.AbstractC4338u
    /* JADX INFO: renamed from: N */
    public final long mo4986N(long j10, long j11, boolean z10) {
        long jM977V;
        C3165M c3165m = this.f10388m1;
        boolean z11 = c3165m.m4965l() && this.f10401z1 != C16311C.TIME_UNSET;
        if (this.f10400y1) {
            if (!c3165m.m4967n()) {
                jM977V = -9223372036854775807L;
            } else if (C3165M.d.m4978a(c3165m.f10348p)) {
                jM977V = C0519d0.m975T(c3165m.f10348p.f10373e.f10495b, c3165m.f10352t.mo5035i());
            } else {
                long jMo5035i = c3165m.f10352t.mo5035i();
                int iM10742b = C8203q.m10742b(c3165m.f10348p.f10373e.f10494a);
                C1255m.m2211y(iM10742b != -2147483647);
                jM977V = C0519d0.m977V(jMo5035i, 1000000L, iM10742b, RoundingMode.DOWN);
            }
            if (this.f10398w1 && z11 && jM977V != C16311C.TIME_UNSET) {
                float fMin = Math.min(jM977V, this.f10401z1 - j10);
                C25704E c25704e = c3165m.f10356x;
                return Math.max(10000L, (long) ((fMin / (c25704e != null ? c25704e.f88372a : 1.0f)) / 2.0f));
            }
        } else if (z11 || this.f14711V0) {
            return 1000000L;
        }
        return 10000L;
    }

    @Override // p297O3.AbstractC4338u
    /* JADX INFO: renamed from: P */
    public final InterfaceC4332o.a mo4987P(C4335r c4335r, C25739r c25739r, MediaCrypto mediaCrypto, float f10) {
        int iIntValue;
        Integer next;
        Pair<Integer, Integer> pairM1032b;
        boolean z10 = true;
        C25739r[] c25739rArr = this.f32124k;
        c25739rArr.getClass();
        String str = c4335r.f14672a;
        "OMX.google.raw.decoder".equals(str);
        int iMax = c25739r.f88848p;
        int i10 = 0;
        if (c25739rArr.length != 1) {
            for (C25739r c25739r2 : c25739rArr) {
                if (c4335r.m6600b(c25739r, c25739r2).f7129d != 0) {
                    "OMX.google.raw.decoder".equals(str);
                    iMax = Math.max(iMax, c25739r2.f88848p);
                }
            }
        }
        this.f10390o1 = iMax;
        if (!str.equals("OMX.google.opus.decoder") && !str.equals("c2.android.opus.decoder") && !str.equals("OMX.google.vorbis.decoder") && !str.equals("c2.android.vorbis.decoder")) {
            z10 = false;
        }
        this.f10391p1 = z10;
        int i11 = this.f10390o1;
        MediaFormat mediaFormat = new MediaFormat();
        mediaFormat.setString("mime", c4335r.f14674c);
        int i12 = c25739r.f88816G;
        mediaFormat.setInteger("channel-count", i12);
        int i13 = c25739r.f88817H;
        mediaFormat.setInteger("sample-rate", i13);
        C0487A.m836b(mediaFormat, c25739r.f88850r);
        C0487A.m835a(mediaFormat, "max-input-size", i11);
        mediaFormat.setInteger("priority", 0);
        if (f10 != -1.0f) {
            mediaFormat.setFloat("operating-rate", f10);
        }
        String str2 = c25739r.f88847o;
        if (MimeTypes.AUDIO_AC4.equals(str2) && (pairM1032b = C0534l.m1032b(c25739r)) != null) {
            C0487A.m835a(mediaFormat, "profile", ((Integer) pairM1032b.first).intValue());
            C0487A.m835a(mediaFormat, "level", ((Integer) pairM1032b.second).intValue());
        }
        int i14 = Build.VERSION.SDK_INT;
        C25739r.a aVar = new C25739r.a();
        aVar.f88893n = C25700A.m32069n(MimeTypes.AUDIO_RAW);
        aVar.f88864F = i12;
        aVar.f88865G = i13;
        aVar.f88866H = 4;
        C25739r c25739r3 = new C25739r(aVar);
        C3165M c3165m = this.f10388m1;
        if (c3165m.m4962h(c25739r3) == 2) {
            mediaFormat.setInteger("pcm-encoding", 4);
        }
        if (i14 >= 32) {
            mediaFormat.setInteger("max-output-channel-count", 99);
        }
        if (i14 >= 35) {
            mediaFormat.setInteger("importance", Math.max(0, -this.f10399x1));
        }
        C25739r c25739r4 = null;
        if (Objects.equals(str2, "audio/iamf")) {
            InterfaceC3184i interfaceC3184i = c3165m.f10350r;
            C3176a c3176a = interfaceC3184i instanceof C3157E ? ((C3157E) interfaceC3184i).f10259h : null;
            int i15 = 12;
            if (c3176a == null) {
                C0550x.m1062g("AudioCapabilities from the AudioSink are null, using default stereo output layout.");
                mediaFormat.setInteger("channel-mask", 12);
                mediaFormat.setInteger("max-output-channel-count", 2);
            } else {
                AbstractC6772L<Integer> abstractC6772L = C3168P.f10385a;
                Iterator<Integer> it = c3176a.f10438d.iterator();
                do {
                    if (!it.hasNext()) {
                        iIntValue = 0;
                        break;
                    }
                    next = it.next();
                    iIntValue = next.intValue();
                } while (!C3168P.f10385a.contains(next));
                if (iIntValue != 0) {
                    i15 = iIntValue;
                } else {
                    for (Integer num : c3176a.f10437c) {
                        int iIntValue2 = num.intValue();
                        if (C3168P.f10385a.contains(num)) {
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
        m6643z(mediaFormat);
        if (MimeTypes.AUDIO_RAW.equals(c4335r.f14673b) && !MimeTypes.AUDIO_RAW.equals(str2)) {
            c25739r4 = c25739r;
        }
        this.f10393r1 = c25739r4;
        return new InterfaceC4332o.a(c4335r, mediaFormat, c25739r, null, mediaCrypto, this.f10389n1);
    }

    @Override // p297O3.AbstractC4338u
    /* JADX INFO: renamed from: Q */
    public final void mo4988Q(C1890f c1890f) {
        C3165M.d dVar;
        C25739r c25739r = c1890f.f6116b;
        if (c25739r != null && Objects.equals(c25739r.f88847o, MimeTypes.AUDIO_OPUS) && this.f14697J0) {
            ByteBuffer byteBuffer = c1890f.f6121g;
            byteBuffer.getClass();
            C25739r c25739r2 = c1890f.f6116b;
            c25739r2.getClass();
            if (byteBuffer.remaining() == 8) {
                int i10 = (int) ((byteBuffer.order(ByteOrder.LITTLE_ENDIAN).getLong() * 48000) / C16311C.NANOS_PER_SECOND);
                C3165M c3165m = this.f10388m1;
                InterfaceC3183h interfaceC3183h = c3165m.f10352t;
                if (interfaceC3183h == null || !interfaceC3183h.mo5033g() || (dVar = c3165m.f10348p) == null || !dVar.f10373e.f10504k) {
                    return;
                }
                c3165m.f10352t.mo5032f(c25739r2.f88819J, i10);
            }
        }
    }

    @Override // p297O3.AbstractC4338u
    /* JADX INFO: renamed from: W */
    public final void mo4989W(Exception exc) {
        C0550x.m1060e("Audio codec error", exc);
        C3192q c3192q = this.f10387l1;
        Handler handler = c3192q.f10537a;
        if (handler != null) {
            handler.post(new RunnableC2556D1(c3192q, 2, exc));
        }
    }

    @Override // p297O3.AbstractC4338u
    /* JADX INFO: renamed from: X */
    public final void mo4990X(final String str, final long j10, final long j11) {
        final C3192q c3192q = this.f10387l1;
        Handler handler = c3192q.f10537a;
        if (handler != null) {
            handler.post(new Runnable() { // from class: K3.m
                @Override // java.lang.Runnable
                public final void run() {
                    C3192q c3192q2 = c3192q;
                    c3192q2.getClass();
                    int i10 = C0519d0.f1713a;
                    C9200c.this.f32213s.onAudioDecoderInitialized(str, j10, j11);
                }
            });
        }
    }

    @Override // p297O3.AbstractC4338u
    /* JADX INFO: renamed from: Y */
    public final void mo4991Y(C2208b c2208b) {
        C3192q c3192q = this.f10387l1;
        Handler handler = c3192q.f10537a;
        if (handler != null) {
            handler.post(new RunnableC2616P1(c3192q, 1, c2208b));
        }
    }

    @Override // p297O3.AbstractC4338u
    /* JADX INFO: renamed from: Z */
    public final void mo4992Z(String str) {
        C3192q c3192q = this.f10387l1;
        Handler handler = c3192q.f10537a;
        if (handler != null) {
            handler.post(new RunnableC0523f0(c3192q, 1, str));
        }
    }

    @Override // p297O3.AbstractC4338u
    /* JADX INFO: renamed from: a0 */
    public final C2216f mo4993a0(C2209b0 c2209b0) throws C2226k {
        C25739r c25739r = (C25739r) c2209b0.f7086b;
        c25739r.getClass();
        this.f10392q1 = c25739r;
        C2216f c2216fMo4993a0 = super.mo4993a0(c2209b0);
        C3192q c3192q = this.f10387l1;
        Handler handler = c3192q.f10537a;
        if (handler != null) {
            handler.post(new RunnableC2606N1(c3192q, c25739r, c2216fMo4993a0, 2));
        }
        return c2216fMo4993a0;
    }

    @Override // p174I3.InterfaceC2211c0
    /* JADX INFO: renamed from: b */
    public final void mo3557b(C25704E c25704e) {
        C3165M c3165m = this.f10388m1;
        if (c3165m.m4973t()) {
            c3165m.f10356x = c25704e;
            if (c3165m.m4967n()) {
                c3165m.f10352t.mo5028b(c3165m.f10356x);
                c3165m.f10356x = c3165m.f10352t.getPlaybackParameters();
                return;
            }
            return;
        }
        C25704E c25704e2 = new C25704E(C0519d0.m995i(c25704e.f88372a, 0.1f, 8.0f), C0519d0.m995i(c25704e.f88373b, 0.1f, 8.0f));
        c3165m.f10356x = c25704e2;
        C3165M.f fVar = new C3165M.f(c25704e2, C16311C.TIME_UNSET, C16311C.TIME_UNSET);
        if (c3165m.m4967n()) {
            c3165m.f10354v = fVar;
        } else {
            c3165m.f10355w = fVar;
        }
    }

    /* JADX WARN: Code duplicated, block: B:40:0x00da A[Catch: r -> 0x00d8, TryCatch #0 {r -> 0x00d8, blocks: (B:32:0x00bf, B:35:0x00c5, B:37:0x00ce, B:41:0x00dc, B:40:0x00da), top: B:45:0x00bf }] */
    @Override // p297O3.AbstractC4338u
    /* JADX INFO: renamed from: b0 */
    public final void mo4994b0(C25739r c25739r, MediaFormat mediaFormat) throws C2226k {
        int iM956A;
        C25739r c25739r2 = this.f10393r1;
        int[] iArr = null;
        if (c25739r2 != null) {
            c25739r = c25739r2;
        } else if (this.f14744p0 != null) {
            mediaFormat.getClass();
            if (MimeTypes.AUDIO_RAW.equals(c25739r.f88847o)) {
                iM956A = c25739r.f88818I;
            } else if (mediaFormat.containsKey("pcm-encoding")) {
                iM956A = mediaFormat.getInteger("pcm-encoding");
            } else {
                iM956A = mediaFormat.containsKey("v-bits-per-sample") ? C0519d0.m956A(mediaFormat.getInteger("v-bits-per-sample"), ByteOrder.LITTLE_ENDIAN) : 2;
            }
            C25739r.a aVar = new C25739r.a();
            aVar.f88893n = C25700A.m32069n(MimeTypes.AUDIO_RAW);
            aVar.f88866H = iM956A;
            aVar.f88867I = c25739r.f88819J;
            aVar.f88868J = c25739r.f88820K;
            aVar.f88890k = c25739r.f88844l;
            aVar.f88880a = c25739r.f88833a;
            aVar.f88881b = c25739r.f88834b;
            aVar.f88882c = AbstractC6765E.m9125y(c25739r.f88835c);
            aVar.f88883d = c25739r.f88836d;
            aVar.f88884e = c25739r.f88837e;
            aVar.f88885f = c25739r.f88838f;
            aVar.f88864F = mediaFormat.getInteger("channel-count");
            aVar.f88865G = mediaFormat.getInteger("sample-rate");
            c25739r = new C25739r(aVar);
            if (this.f10391p1) {
                int i10 = c25739r.f88816G;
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
            boolean z10 = this.f14697J0;
            C3165M c3165m = this.f10388m1;
            if (z10) {
                C2251w0 c2251w0 = this.f32118d;
                c2251w0.getClass();
                if (c2251w0.f7251a != 0) {
                    C2251w0 c2251w1 = this.f32118d;
                    c2251w1.getClass();
                    c3165m.f10341i = c2251w1.f7251a;
                } else {
                    c3165m.f10341i = 0;
                }
            } else {
                c3165m.f10341i = 0;
            }
            c3165m.m4957c(c25739r, iArr);
        } catch (C3193r e10) {
            throw m12836o(e10, e10.f10539a, false, 5001);
        }
    }

    @Override // p297O3.AbstractC4338u
    /* JADX INFO: renamed from: c0 */
    public final void mo4995c0(long j10) {
        this.f10388m1.getClass();
    }

    @Override // p297O3.AbstractC4338u
    /* JADX INFO: renamed from: e0 */
    public final void mo4996e0() {
        this.f10388m1.f10309E = true;
    }

    @Override // p174I3.InterfaceC2211c0
    /* JADX INFO: renamed from: g */
    public final boolean mo3576g() {
        boolean z10 = this.f10397v1;
        this.f10397v1 = false;
        return z10;
    }

    @Override // androidx.media3.exoplayer.InterfaceC9234j, androidx.media3.exoplayer.InterfaceC9235k
    public final String getName() {
        return "MediaCodecAudioRenderer";
    }

    @Override // p174I3.InterfaceC2211c0
    public final C25704E getPlaybackParameters() {
        return this.f10388m1.f10356x;
    }

    @Override // p174I3.InterfaceC2211c0
    public final long getPositionUs() {
        if (this.f32122h == 2) {
            m4983B0();
        }
        return this.f10394s1;
    }

    /* JADX WARN: Code duplicated, block: B:28:0x0055  */
    /* JADX WARN: Code duplicated, block: B:37:0x0071  */
    @Override // p297O3.AbstractC4338u
    /* JADX INFO: renamed from: h0 */
    public final boolean mo4997h0(long j10, long j11, InterfaceC4332o interfaceC4332o, ByteBuffer byteBuffer, int i10, int i11, int i12, long j12, boolean z10, boolean z11, C25739r c25739r) throws C2226k {
        int i13;
        int i14;
        byteBuffer.getClass();
        this.f10401z1 = C16311C.TIME_UNSET;
        if (this.f10393r1 != null && (i11 & 2) != 0) {
            interfaceC4332o.getClass();
            interfaceC4332o.mo6566j(i10);
            return true;
        }
        C3165M c3165m = this.f10388m1;
        if (z10) {
            if (interfaceC4332o != null) {
                interfaceC4332o.mo6566j(i10);
            }
            this.f14719Z0.f7108f += i12;
            c3165m.f10309E = true;
            return true;
        }
        try {
            if (!c3165m.m4964k(j12, i12, byteBuffer)) {
                this.f10401z1 = j12;
                return false;
            }
            if (interfaceC4332o != null) {
                interfaceC4332o.mo6566j(i10);
            }
            this.f14719Z0.f7107e += i12;
            return true;
        } catch (C3194s e10) {
            C25739r c25739r2 = this.f10392q1;
            if (this.f14697J0) {
                C2251w0 c2251w0 = this.f32118d;
                c2251w0.getClass();
                if (c2251w0.f7251a != 0) {
                    i14 = 5004;
                } else {
                    i14 = 5001;
                }
            } else {
                i14 = 5001;
            }
            throw m12836o(e10, c25739r2, e10.f10540a, i14);
        } catch (C3196u e11) {
            if (this.f14697J0) {
                C2251w0 c2251w1 = this.f32118d;
                c2251w1.getClass();
                if (c2251w1.f7251a != 0) {
                    i13 = 5003;
                } else {
                    i13 = 5002;
                }
            } else {
                i13 = 5002;
            }
            throw m12836o(e11, c25739r, e11.f10542b, i13);
        }
    }

    /* JADX WARN: Code duplicated, block: B:47:0x0081  */
    /* JADX WARN: Code duplicated, block: B:49:0x0085  */
    @Override // p297O3.AbstractC4338u, androidx.media3.exoplayer.AbstractC9198a, androidx.media3.exoplayer.C9232i.b
    public final void handleMessage(int i10, Object obj) throws C2226k {
        C4331n c4331n;
        C3165M c3165m = this.f10388m1;
        if (i10 == 2) {
            obj.getClass();
            float fFloatValue = ((Float) obj).floatValue();
            if (c3165m.f10312H != fFloatValue) {
                c3165m.f10312H = fFloatValue;
                if (c3165m.m4967n()) {
                    c3165m.f10352t.setVolume(c3165m.f10312H);
                    return;
                }
                return;
            }
            return;
        }
        if (i10 == 3) {
            C25727f c25727f = (C25727f) obj;
            c25727f.getClass();
            if (c3165m.f10353u.equals(c25727f)) {
                return;
            }
            c3165m.f10353u = c25727f;
            if (c3165m.f10326V) {
                return;
            }
            c3165m.m4970q();
            return;
        }
        if (i10 == 6) {
            C25728g c25728g = (C25728g) obj;
            c25728g.getClass();
            if (c3165m.f10323S.equals(c25728g)) {
                return;
            }
            if (c3165m.f10352t != null) {
                c3165m.f10323S.getClass();
            }
            c3165m.f10323S = c25728g;
            return;
        }
        if (i10 == 12) {
            AudioDeviceInfo audioDeviceInfo = (AudioDeviceInfo) obj;
            c3165m.f10324T = audioDeviceInfo;
            InterfaceC3183h interfaceC3183h = c3165m.f10352t;
            if (interfaceC3183h != null) {
                interfaceC3183h.mo5027a(audioDeviceInfo);
                return;
            }
            return;
        }
        if (i10 == 16) {
            obj.getClass();
            this.f10399x1 = ((Integer) obj).intValue();
            InterfaceC4332o interfaceC4332o = this.f14744p0;
            if (interfaceC4332o != null && Build.VERSION.SDK_INT >= 35) {
                Bundle bundle = new Bundle();
                bundle.putInt("importance", Math.max(0, -this.f10399x1));
                interfaceC4332o.mo6560b(bundle);
                return;
            }
            return;
        }
        if (i10 == 9) {
            obj.getClass();
            c3165m.f10357y = ((Boolean) obj).booleanValue();
            C3165M.f fVar = new C3165M.f(c3165m.m4973t() ? C25704E.f88369d : c3165m.f10356x, C16311C.TIME_UNSET, C16311C.TIME_UNSET);
            if (c3165m.m4967n()) {
                c3165m.f10354v = fVar;
                return;
            } else {
                c3165m.f10355w = fVar;
                return;
            }
        }
        if (i10 == 10) {
            obj.getClass();
            int iIntValue = ((Integer) obj).intValue();
            if (c3165m.f10322R) {
                if (c3165m.f10321Q == iIntValue) {
                    c3165m.f10322R = false;
                    if (c3165m.f10321Q != iIntValue) {
                        c3165m.f10321Q = iIntValue;
                        c3165m.f10320P = iIntValue != 0;
                        c3165m.m4970q();
                    }
                }
            } else if (c3165m.f10321Q != iIntValue) {
                c3165m.f10321Q = iIntValue;
                c3165m.f10320P = iIntValue != 0;
                c3165m.m4970q();
            }
            if (Build.VERSION.SDK_INT < 35 || (c4331n = this.f10389n1) == null) {
                return;
            }
            c4331n.m6597b(iIntValue);
            return;
        }
        if (i10 == 19) {
            obj.getClass();
            int iIntValue2 = ((Integer) obj).intValue();
            c3165m.getClass();
            if (iIntValue2 == 0 || iIntValue2 == -1) {
                iIntValue2 = -1;
            }
            if (c3165m.f10325U == iIntValue2) {
                return;
            }
            c3165m.f10325U = iIntValue2;
            c3165m.m4970q();
            return;
        }
        if (i10 != 20) {
            super.handleMessage(i10, obj);
            return;
        }
        obj.getClass();
        InterfaceC3184i interfaceC3184i = (InterfaceC3184i) obj;
        if (interfaceC3184i.equals(c3165m.f10350r)) {
            return;
        }
        c3165m.f10350r.release();
        c3165m.f10350r = interfaceC3184i;
        C3163K c3163k = c3165m.f10351s;
        if (c3163k != null) {
            interfaceC3184i.mo4938b(c3163k);
        }
        c3165m.m4970q();
    }

    @Override // androidx.media3.exoplayer.AbstractC9198a, androidx.media3.exoplayer.InterfaceC9234j
    public final boolean isEnded() {
        if (!this.f14711V0) {
            return false;
        }
        C3165M c3165m = this.f10388m1;
        if (c3165m.m4967n()) {
            return c3165m.f10316L && !c3165m.m4965l();
        }
        return true;
    }

    @Override // androidx.media3.exoplayer.InterfaceC9234j
    public final boolean isReady() {
        return this.f10388m1.m4965l();
    }

    @Override // p297O3.AbstractC4338u
    /* JADX INFO: renamed from: k0 */
    public final void mo4998k0() throws C2226k {
        try {
            C3165M c3165m = this.f10388m1;
            if (!c3165m.f10316L && c3165m.m4967n() && c3165m.m4959e()) {
                if (!c3165m.f10317M) {
                    c3165m.f10317M = true;
                    if (c3165m.f10352t.mo5033g()) {
                        c3165m.f10318N = false;
                    }
                    c3165m.f10352t.stop();
                }
                c3165m.f10316L = true;
            }
            long j10 = this.f14721a1.f14766f;
            if (j10 != C16311C.TIME_UNSET) {
                this.f10401z1 = j10;
            }
        } catch (C3196u e10) {
            throw m12836o(e10, e10.f10543c, e10.f10542b, this.f14697J0 ? 5003 : 5002);
        }
    }

    @Override // p297O3.AbstractC4338u, androidx.media3.exoplayer.AbstractC9198a
    /* JADX INFO: renamed from: p */
    public final void mo4999p() {
        C3192q c3192q = this.f10387l1;
        this.f10396u1 = true;
        this.f10392q1 = null;
        this.f10401z1 = C16311C.TIME_UNSET;
        this.f10398w1 = false;
        try {
            this.f10388m1.m4960f();
            try {
                super.mo4999p();
            } finally {
                c3192q.m5038a(this.f14719Z0);
            }
        } catch (Throwable th2) {
            try {
                super.mo4999p();
                throw th2;
            } finally {
                c3192q.m5038a(this.f14719Z0);
            }
        }
    }

    @Override // androidx.media3.exoplayer.AbstractC9198a
    /* JADX INFO: renamed from: q */
    public final void mo5000q(boolean z10, boolean z11) throws C2226k {
        C2214e c2214e = new C2214e();
        this.f14719Z0 = c2214e;
        C3192q c3192q = this.f10387l1;
        Handler handler = c3192q.f10537a;
        if (handler != null) {
            handler.post(new RunnableC3189n(c3192q, 0, c2214e));
        }
        C2251w0 c2251w0 = this.f32118d;
        c2251w0.getClass();
        boolean z12 = c2251w0.f7252b;
        C3165M c3165m = this.f10388m1;
        if (z12) {
            C1255m.m2211y(c3165m.f10320P);
            if (!c3165m.f10326V) {
                c3165m.f10326V = true;
                c3165m.m4970q();
            }
        } else if (c3165m.f10326V) {
            c3165m.f10326V = false;
            c3165m.m4970q();
        }
        C2478R0 c2478r0 = this.f32120f;
        c2478r0.getClass();
        c3165m.f10345m = c2478r0;
        C0503Q c0503q = this.f32121g;
        c0503q.getClass();
        c3165m.f10350r.mo4941e(c0503q);
        c3165m.f10346n = new a();
    }

    @Override // p297O3.AbstractC4338u, androidx.media3.exoplayer.AbstractC9198a
    /* JADX INFO: renamed from: r */
    public final void mo5001r(long j10, boolean z10, boolean z11) throws C2226k {
        super.mo5001r(j10, z10, z11);
        this.f10388m1.m4960f();
        this.f10394s1 = j10;
        this.f10401z1 = C16311C.TIME_UNSET;
        this.f10397v1 = false;
        this.f10398w1 = false;
        this.f10395t1 = true;
    }

    @Override // androidx.media3.exoplayer.AbstractC9198a
    /* JADX INFO: renamed from: s */
    public final void mo5002s() {
        C4331n c4331n;
        this.f10388m1.f10350r.release();
        if (Build.VERSION.SDK_INT < 35 || (c4331n = this.f10389n1) == null) {
            return;
        }
        c4331n.f14660a.clear();
        LoudnessCodecController loudnessCodecController = c4331n.f14662c;
        if (loudnessCodecController != null) {
            loudnessCodecController.close();
        }
    }

    @Override // androidx.media3.exoplayer.AbstractC9198a
    /* JADX INFO: renamed from: t */
    public final void mo5003t() {
        C3165M c3165m = this.f10388m1;
        this.f10397v1 = false;
        this.f10398w1 = false;
        this.f10401z1 = C16311C.TIME_UNSET;
        try {
            C0550x.m1057b("onReset()");
            try {
                this.f14697J0 = false;
                m6631l0();
                m6629j0();
                m6636q0(null);
                if (this.f10396u1) {
                    this.f10396u1 = false;
                    c3165m.m4971r();
                }
            } catch (Throwable th2) {
                m6636q0(null);
                throw th2;
            }
        } catch (Throwable th3) {
            if (this.f10396u1) {
                this.f10396u1 = false;
                c3165m.m4971r();
            }
            throw th3;
        }
    }

    @Override // androidx.media3.exoplayer.AbstractC9198a
    /* JADX INFO: renamed from: u */
    public final void mo5004u() {
        this.f10388m1.m4968o();
        this.f10400y1 = true;
    }

    @Override // androidx.media3.exoplayer.AbstractC9198a
    /* JADX INFO: renamed from: v */
    public final void mo5005v() {
        m4983B0();
        this.f10400y1 = false;
        C3165M c3165m = this.f10388m1;
        c3165m.f10319O = false;
        if (c3165m.m4967n()) {
            c3165m.f10352t.pause();
        }
        this.f10398w1 = false;
    }

    @Override // p297O3.AbstractC4338u
    /* JADX INFO: renamed from: v0 */
    public final boolean mo5006v0(C25739r c25739r) {
        C2251w0 c2251w0 = this.f32118d;
        c2251w0.getClass();
        if (c2251w0.f7251a != 0) {
            int iM4981A0 = m4981A0(c25739r);
            if ((iM4981A0 & 512) != 0) {
                C2251w0 c2251w1 = this.f32118d;
                c2251w1.getClass();
                if (c2251w1.f7251a == 2 || (iM4981A0 & 1024) != 0) {
                    return true;
                }
                if (c25739r.f88819J == 0 && c25739r.f88820K == 0) {
                    return true;
                }
            }
        }
        return this.f10388m1.m4962h(c25739r) != 0;
    }

    /* JADX WARN: Code duplicated, block: B:28:0x0054  */
    /* JADX WARN: Code duplicated, block: B:48:0x00ac  */
    @Override // p297O3.AbstractC4338u
    /* JADX INFO: renamed from: w0 */
    public final int mo5007w0(C2084W c2084w, C25739r c25739r) throws C4342y.b {
        int iM4981A0;
        C6809l0 c6809l0M6651g;
        boolean z10;
        if (!C25700A.m32064i(c25739r.f88847o)) {
            return InterfaceC9235k.m13040e(0, 0, 0, 0);
        }
        boolean z11 = true;
        int i10 = c25739r.f88825P;
        boolean z12 = i10 != 0;
        boolean z13 = i10 == 0 || i10 == 2;
        int i11 = 8;
        C3165M c3165m = this.f10388m1;
        if (z13) {
            if (z12) {
                List<C4335r> listM6649e = C4342y.m6649e(MimeTypes.AUDIO_RAW, false, false);
                if ((listM6649e.isEmpty() ? null : listM6649e.get(0)) == null) {
                    iM4981A0 = 0;
                }
            }
            iM4981A0 = m4981A0(c25739r);
            if (c3165m.m4962h(c25739r) != 0) {
                return InterfaceC9235k.m13040e(4, 8, 32, iM4981A0);
            }
        } else {
            iM4981A0 = 0;
        }
        String str = c25739r.f88847o;
        if (MimeTypes.AUDIO_RAW.equals(str) && c3165m.m4962h(c25739r) == 0) {
            return InterfaceC9235k.m13040e(1, 0, 0, 0);
        }
        C25739r.a aVar = new C25739r.a();
        aVar.f88893n = C25700A.m32069n(MimeTypes.AUDIO_RAW);
        aVar.f88864F = c25739r.f88816G;
        aVar.f88865G = c25739r.f88817H;
        aVar.f88866H = 2;
        if (c3165m.m4962h(new C25739r(aVar)) == 0) {
            return InterfaceC9235k.m13040e(1, 0, 0, 0);
        }
        if (str == null) {
            c6809l0M6651g = C6809l0.f23112e;
        } else if (c3165m.m4962h(c25739r) != 0) {
            List<C4335r> listM6649e2 = C4342y.m6649e(MimeTypes.AUDIO_RAW, false, false);
            C4335r c4335r = listM6649e2.isEmpty() ? null : listM6649e2.get(0);
            if (c4335r != null) {
                c6809l0M6651g = AbstractC6765E.m9119E(c4335r);
            } else {
                c6809l0M6651g = C4342y.m6651g(c2084w, c25739r, false, false);
            }
        } else {
            c6809l0M6651g = C4342y.m6651g(c2084w, c25739r, false, false);
        }
        if (c6809l0M6651g.isEmpty()) {
            return InterfaceC9235k.m13040e(1, 0, 0, 0);
        }
        if (!z13) {
            return InterfaceC9235k.m13040e(2, 0, 0, 0);
        }
        C4335r c4335r2 = (C4335r) c6809l0M6651g.get(0);
        Context context = this.f10386k1;
        boolean zM6603e = c4335r2.m6603e(context, c25739r);
        if (!zM6603e) {
            int i12 = 1;
            while (true) {
                if (i12 >= c6809l0M6651g.f23114d) {
                    z10 = true;
                    z11 = zM6603e;
                    break;
                }
                C4335r c4335r3 = (C4335r) c6809l0M6651g.get(i12);
                if (c4335r3.m6603e(context, c25739r)) {
                    z10 = false;
                    c4335r2 = c4335r3;
                    break;
                }
                i12++;
            }
        } else {
            z10 = true;
            z11 = zM6603e;
            break;
        }
        int i13 = z11 ? 4 : 3;
        if (z11 && c4335r2.m6604f(c25739r)) {
            i11 = 16;
        }
        return i13 | i11 | 32 | (c4335r2.f14678g ? 64 : 0) | (z10 ? 128 : 0) | iM4981A0;
    }

    @Override // androidx.media3.exoplayer.AbstractC9198a, androidx.media3.exoplayer.InterfaceC9234j
    public final InterfaceC2211c0 getMediaClock() {
        return this;
    }
}
