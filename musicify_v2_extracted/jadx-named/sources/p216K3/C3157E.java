package p216K3;

import android.content.Context;
import android.content.IntentFilter;
import android.media.AudioAttributes;
import android.media.AudioDeviceInfo;
import android.media.AudioFormat;
import android.media.AudioManager;
import android.media.AudioTrack;
import android.media.Spatializer;
import android.os.Build;
import android.os.Handler;
import android.os.Looper;
import android.util.Pair;
import com.google.android.exoplayer2.util.MimeTypes;
import java.math.RoundingMode;
import java.util.Objects;
import p003A3.C0055j;
import p035Bd.C0354c;
import p047C3.C0503Q;
import p047C3.C0519d0;
import p047C3.C0549w;
import p047C3.InterfaceC0530j;
import p112F3.C1255m;
import p196J4.C2724j1;
import p434Uf.C6809l0;
import p461W3.C7407j;
import p473Wf.C7479b;
import p512Yf.C7992b;
import p521Z3.C8203q;
import p987z3.C25700A;
import p987z3.C25727f;
import p987z3.C25739r;

/* JADX INFO: renamed from: K3.E */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final class C3157E implements InterfaceC3184i {

    /* JADX INFO: renamed from: a */
    public final Context f10252a;

    /* JADX INFO: renamed from: b */
    public final C3166N f10253b;

    /* JADX INFO: renamed from: c */
    public final C3162J f10254c;

    /* JADX INFO: renamed from: d */
    public final b f10255d;

    /* JADX INFO: renamed from: e */
    public final float f10256e;

    /* JADX INFO: renamed from: f */
    public C0549w<InterfaceC3184i.e> f10257f;

    /* JADX INFO: renamed from: g */
    public C0503Q f10258g;

    /* JADX INFO: renamed from: h */
    public C3176a f10259h;

    /* JADX INFO: renamed from: i */
    public C3178c f10260i;

    /* JADX INFO: renamed from: j */
    public Looper f10261j;

    /* JADX INFO: renamed from: k */
    public Context f10262k;

    /* JADX INFO: renamed from: K3.E$a */
    /* JADX INFO: compiled from: MusicApp */
    public static final class a {

        /* JADX INFO: renamed from: a */
        public final Context f10263a;

        /* JADX INFO: renamed from: b */
        public C3162J f10264b;

        /* JADX INFO: renamed from: c */
        public C3166N f10265c;

        /* JADX INFO: renamed from: d */
        public C3176a f10266d;

        /* JADX INFO: renamed from: e */
        public final float f10267e;

        public a(Context context) {
            this.f10263a = context != null ? context.getApplicationContext() : null;
            this.f10265c = C3165M.b.f10361a;
            if (context == null) {
                this.f10266d = C3176a.f10432f;
            }
            this.f10267e = 8.0f;
        }
    }

    /* JADX INFO: renamed from: K3.E$b */
    /* JADX INFO: compiled from: MusicApp */
    public final class b implements C3199x.a {
        public b() {
        }
    }

    public C3157E(a aVar) {
        Context context = aVar.f10263a;
        this.f10252a = context;
        C3162J c3162j = aVar.f10264b;
        c3162j.getClass();
        this.f10254c = c3162j;
        this.f10253b = aVar.f10265c;
        this.f10259h = aVar.f10266d;
        this.f10255d = context == null ? null : new b();
        this.f10256e = aVar.f10267e;
        this.f10258g = InterfaceC0530j.f1762a;
    }

    @Override // p216K3.InterfaceC3184i
    /* JADX INFO: renamed from: a */
    public final InterfaceC3184i.c mo4937a(InterfaceC3184i.b bVar) {
        m4942f(bVar);
        C3162J c3162j = this.f10254c;
        C25739r c25739r = bVar.f10470a;
        C25727f c25727f = bVar.f10471b;
        C3182g c3182gM4952a = c3162j.m4952a(c25739r, c25727f);
        InterfaceC3184i.c.a aVar = new InterfaceC3184i.c.a();
        int i10 = 0;
        if (!Objects.equals(c25739r.f88847o, MimeTypes.AUDIO_RAW) ? this.f10259h.m5021c(c25739r, c25727f) != null : c25739r.f88818I == 2) {
            i10 = 2;
        }
        aVar.f10493d = i10;
        aVar.f10490a = c3182gM4952a.f10462a;
        aVar.f10491b = c3182gM4952a.f10463b;
        aVar.f10492c = c3182gM4952a.f10464c;
        return aVar.m5036a();
    }

    @Override // p216K3.InterfaceC3184i
    /* JADX INFO: renamed from: b */
    public final void mo4938b(C3163K c3163k) {
        m4943g();
        if (this.f10257f == null) {
            this.f10257f = new C0549w<>(Thread.currentThread());
        }
        this.f10257f.m1050a(c3163k);
    }

    @Override // p216K3.InterfaceC3184i
    /* JADX INFO: renamed from: c */
    public final C3199x mo4939c(InterfaceC3184i.f fVar) throws InterfaceC3184i.d {
        Context context;
        Context context2;
        try {
            int i10 = fVar.f10501h;
            int i11 = fVar.f10502i;
            if (i11 == -1 || (context2 = this.f10252a) == null || Build.VERSION.SDK_INT < 34) {
                context = null;
            } else {
                Context context3 = this.f10262k;
                if (context3 == null || context3.getDeviceId() != i11) {
                    this.f10262k = context2.createDeviceContext(i11);
                }
                context = this.f10262k;
                i10 = 0;
            }
            AudioTrack.Builder sessionId = new AudioTrack.Builder().setAudioAttributes(fVar.f10497d ? new AudioAttributes.Builder().setContentType(3).setFlags(16).setUsage(1).build() : fVar.f10500g.m32130c()).setAudioFormat(new AudioFormat.Builder().setSampleRate(fVar.f10495b).setChannelMask(fVar.f10496c).setEncoding(fVar.f10494a).build()).setTransferMode(1).setBufferSizeInBytes(fVar.f10499f).setSessionId(i10);
            int i12 = Build.VERSION.SDK_INT;
            sessionId.setOffloadedPlayback(fVar.f10498e);
            if (i12 >= 34 && context != null) {
                sessionId.setContext(context);
            }
            AudioTrack audioTrackBuild = sessionId.build();
            if (audioTrackBuild.getState() == 1) {
                return new C3199x(audioTrackBuild, fVar, this.f10255d, this.f10256e, this.f10258g);
            }
            try {
                audioTrackBuild.release();
            } catch (Exception unused) {
            }
            throw new InterfaceC3184i.d();
        } catch (IllegalArgumentException | UnsupportedOperationException e10) {
            throw new InterfaceC3184i.d(e10);
        }
    }

    /* JADX WARN: Code duplicated, block: B:23:0x008c  */
    /* JADX WARN: Code duplicated, block: B:24:0x0090  */
    /* JADX WARN: Code duplicated, block: B:26:0x0097  */
    /* JADX WARN: Code duplicated, block: B:27:0x0099  */
    /* JADX WARN: Code duplicated, block: B:31:0x00a0  */
    /* JADX WARN: Code duplicated, block: B:33:0x00a3  */
    /* JADX WARN: Code duplicated, block: B:34:0x00a7  */
    /* JADX WARN: Code duplicated, block: B:37:0x00b3 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:38:0x00b5  */
    /* JADX WARN: Code duplicated, block: B:40:0x00ba  */
    /* JADX WARN: Code duplicated, block: B:42:0x00bf  */
    /* JADX WARN: Code duplicated, block: B:44:0x00c4 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:45:0x00c6  */
    /* JADX WARN: Code duplicated, block: B:46:0x00ca  */
    /* JADX WARN: Code duplicated, block: B:48:0x00d0  */
    /* JADX WARN: Code duplicated, block: B:49:0x00d7  */
    /* JADX WARN: Code duplicated, block: B:51:0x00e0  */
    /* JADX WARN: Code duplicated, block: B:52:0x00e3  */
    /* JADX WARN: Code duplicated, block: B:55:0x00f3  */
    /* JADX WARN: Code duplicated, block: B:57:0x00f9  */
    /* JADX WARN: Code duplicated, block: B:59:0x0106  */
    /* JADX WARN: Code duplicated, block: B:60:0x0109  */
    /* JADX WARN: Code duplicated, block: B:62:0x011a  */
    /* JADX WARN: Code duplicated, block: B:66:0x016e  */
    /* JADX WARN: Code duplicated, block: B:67:0x0170  */
    @Override // p216K3.InterfaceC3184i
    /* JADX INFO: renamed from: d */
    public final InterfaceC3184i.f mo4940d(InterfaceC3184i.b bVar) throws InterfaceC3184i.a {
        int iIntValue;
        int iM1005s;
        int iM32058c;
        boolean z10;
        char c10;
        boolean z11;
        boolean zEquals;
        int i10;
        int i11;
        int iMax;
        int minBufferSize;
        boolean z12;
        double d10;
        boolean z13;
        int iM996j;
        int iM10742b;
        boolean z14;
        int i12;
        int iM10742b2;
        boolean z15;
        boolean z16;
        boolean z17;
        m4942f(bVar);
        C25739r c25739r = bVar.f10470a;
        boolean zEquals2 = Objects.equals(c25739r.f88847o, MimeTypes.AUDIO_RAW);
        C25727f c25727f = bVar.f10471b;
        String str = c25739r.f88847o;
        int i13 = c25739r.f88816G;
        if (!zEquals2) {
            boolean z18 = bVar.f10473d;
            C3182g c3182gM4952a = z18 ? this.f10254c.m4952a(c25739r, c25727f) : C3182g.f10461d;
            if (z18 && c3182gM4952a.f10462a) {
                str.getClass();
                iM32058c = C25700A.m32058c(str, c25739r.f88843k);
                int iM1004r = C0519d0.m1004r(i13);
                boolean z19 = c3182gM4952a.f10463b;
                iIntValue = iM1004r;
                z10 = z19;
                iM1005s = -1;
                c10 = 1;
                z11 = true;
            } else {
                Pair<Integer, Integer> pairM5021c = this.f10259h.m5021c(c25739r, c25727f);
                if (pairM5021c == null) {
                    String str2 = "Unable to configure passthrough for: " + c25739r;
                    str2.getClass();
                    throw new InterfaceC3184i.a(str2);
                }
                int iIntValue2 = ((Integer) pairM5021c.first).intValue();
                iIntValue = ((Integer) pairM5021c.second).intValue();
                iM1005s = -1;
                iM32058c = iIntValue2;
                z10 = false;
                c10 = 2;
            }
            zEquals = Objects.equals(str, MimeTypes.AUDIO_DTS_EXPRESS);
            i10 = c25739r.f88842j;
            if (zEquals && i10 == -1) {
                i10 = 768000;
            }
            i11 = c25739r.f88817H;
            iMax = bVar.f10477h;
            if (iMax != -1) {
                z13 = true;
            } else {
                minBufferSize = AudioTrack.getMinBufferSize(i11, iIntValue, iM32058c);
                if (minBufferSize != -2) {
                    z12 = true;
                } else {
                    z12 = false;
                }
                C1255m.m2211y(z12);
                if (iM1005s == -1) {
                    iM1005s = 1;
                }
                if (z11) {
                    d10 = this.f10256e;
                } else {
                    d10 = 1.0d;
                }
                this.f10253b.getClass();
                if (c10 != 0) {
                    z13 = true;
                    long j10 = i11;
                    long j11 = iM1005s;
                    iM996j = C0519d0.m996j(minBufferSize * 4, C7992b.m10449i1(((((long) 250000) * j10) * j11) / 1000000), C7992b.m10449i1(((((long) 750000) * j10) * j11) / 1000000));
                } else if (c10 != 1) {
                    z13 = true;
                    if (c10 == 2) {
                        throw new IllegalArgumentException();
                    }
                    if (iM32058c == 5) {
                        i12 = 500000;
                    } else if (iM32058c == 8) {
                        i12 = 1000000;
                    } else {
                        i12 = 250000;
                    }
                    if (i10 != -1) {
                        RoundingMode roundingMode = RoundingMode.CEILING;
                        iM10742b2 = C7479b.m9899b(i10, 8);
                    } else {
                        iM10742b2 = C8203q.m10742b(iM32058c);
                        if (iM10742b2 != -2147483647) {
                            z15 = true;
                        } else {
                            z15 = false;
                        }
                        C1255m.m2211y(z15);
                    }
                    iM996j = C7992b.m10449i1((((long) i12) * ((long) iM10742b2)) / 1000000);
                } else {
                    z13 = true;
                    iM10742b = C8203q.m10742b(iM32058c);
                    if (iM10742b != -2147483647) {
                        z14 = true;
                    } else {
                        z14 = false;
                    }
                    C1255m.m2211y(z14);
                    iM996j = C7992b.m10449i1((((long) 50000000) * ((long) iM10742b)) / 1000000);
                }
                iMax = (((Math.max(minBufferSize, (int) (((double) iM996j) * d10)) + iM1005s) - 1) / iM1005s) * iM1005s;
            }
            InterfaceC3184i.f.a aVar = new InterfaceC3184i.f.a();
            C25727f c25727f2 = C25727f.f88664i;
            aVar.f10513i = -1;
            aVar.f10506b = i11;
            aVar.f10507c = iIntValue;
            aVar.f10505a = iM32058c;
            aVar.f10510f = iMax;
            aVar.f10512h = bVar.f10474e;
            aVar.f10511g = c25727f;
            z16 = z13;
            if (c10 == z16) {
                z17 = z16;
            } else {
                z17 = false;
            }
            aVar.f10509e = z17;
            aVar.f10508d = bVar.f10476g;
            aVar.f10514j = z11;
            aVar.f10515k = z10;
            aVar.f10513i = bVar.f10475f;
            return new InterfaceC3184i.f(aVar);
        }
        iM32058c = c25739r.f88818I;
        C1255m.m2200n(C0519d0.m964I(iM32058c));
        iIntValue = C0519d0.m1004r(i13);
        iM1005s = C0519d0.m1005s(iM32058c) * i13;
        z10 = false;
        c10 = 0;
        z11 = false;
        zEquals = Objects.equals(str, MimeTypes.AUDIO_DTS_EXPRESS);
        i10 = c25739r.f88842j;
        if (zEquals) {
            i10 = 768000;
        }
        i11 = c25739r.f88817H;
        iMax = bVar.f10477h;
        if (iMax != -1) {
            z13 = true;
        } else {
            minBufferSize = AudioTrack.getMinBufferSize(i11, iIntValue, iM32058c);
            if (minBufferSize != -2) {
                z12 = true;
            } else {
                z12 = false;
            }
            C1255m.m2211y(z12);
            if (iM1005s == -1) {
                iM1005s = 1;
            }
            if (z11) {
                d10 = this.f10256e;
            } else {
                d10 = 1.0d;
            }
            this.f10253b.getClass();
            if (c10 != 0) {
                z13 = true;
                long j12 = i11;
                long j13 = iM1005s;
                iM996j = C0519d0.m996j(minBufferSize * 4, C7992b.m10449i1(((((long) 250000) * j12) * j13) / 1000000), C7992b.m10449i1(((((long) 750000) * j12) * j13) / 1000000));
            } else if (c10 != 1) {
                z13 = true;
                if (c10 == 2) {
                    throw new IllegalArgumentException();
                }
                if (iM32058c == 5) {
                    i12 = 500000;
                } else if (iM32058c == 8) {
                    i12 = 1000000;
                } else {
                    i12 = 250000;
                }
                if (i10 != -1) {
                    RoundingMode roundingMode2 = RoundingMode.CEILING;
                    iM10742b2 = C7479b.m9899b(i10, 8);
                } else {
                    iM10742b2 = C8203q.m10742b(iM32058c);
                    if (iM10742b2 != -2147483647) {
                        z15 = true;
                    } else {
                        z15 = false;
                    }
                    C1255m.m2211y(z15);
                }
                iM996j = C7992b.m10449i1((((long) i12) * ((long) iM10742b2)) / 1000000);
            } else {
                z13 = true;
                iM10742b = C8203q.m10742b(iM32058c);
                if (iM10742b != -2147483647) {
                    z14 = true;
                } else {
                    z14 = false;
                }
                C1255m.m2211y(z14);
                iM996j = C7992b.m10449i1((((long) 50000000) * ((long) iM10742b)) / 1000000);
            }
            iMax = (((Math.max(minBufferSize, (int) (((double) iM996j) * d10)) + iM1005s) - 1) / iM1005s) * iM1005s;
        }
        InterfaceC3184i.f.a aVar2 = new InterfaceC3184i.f.a();
        C25727f c25727f3 = C25727f.f88664i;
        aVar2.f10513i = -1;
        aVar2.f10506b = i11;
        aVar2.f10507c = iIntValue;
        aVar2.f10505a = iM32058c;
        aVar2.f10510f = iMax;
        aVar2.f10512h = bVar.f10474e;
        aVar2.f10511g = c25727f;
        z16 = z13;
        if (c10 == z16) {
            z17 = z16;
        } else {
            z17 = false;
        }
        aVar2.f10509e = z17;
        aVar2.f10508d = bVar.f10476g;
        aVar2.f10514j = z11;
        aVar2.f10515k = z10;
        aVar2.f10513i = bVar.f10475f;
        return new InterfaceC3184i.f(aVar2);
    }

    @Override // p216K3.InterfaceC3184i
    /* JADX INFO: renamed from: e */
    public final void mo4941e(C0503Q c0503q) {
        this.f10258g = c0503q;
    }

    /* JADX INFO: renamed from: f */
    public final void m4942f(InterfaceC3184i.b bVar) {
        Context context;
        C3176a c3176aM5020b;
        m4943g();
        C3178c c3178c = this.f10260i;
        AudioDeviceInfo audioDeviceInfo = bVar.f10472c;
        C25727f c25727f = bVar.f10471b;
        if (c3178c == null && (context = this.f10252a) != null) {
            C3178c c3178c2 = new C3178c(context, new C2724j1(this), c25727f, audioDeviceInfo);
            this.f10260i = c3178c2;
            if (c3178c2.f10455k) {
                c3176aM5020b = c3178c2.f10452h;
                c3176aM5020b.getClass();
            } else {
                c3178c2.f10455k = true;
                C3178c.b bVar2 = c3178c2.f10450f;
                if (bVar2 != null) {
                    bVar2.f10457a.registerContentObserver(bVar2.f10458b, false, bVar2);
                }
                Context context2 = c3178c2.f10445a;
                AudioManager audioManagerM141a = C0055j.m141a(context2);
                Handler handler = c3178c2.f10447c;
                audioManagerM141a.registerAudioDeviceCallback(c3178c2.f10448d, handler);
                if (Build.VERSION.SDK_INT >= 32 && c3178c2.f10451g == null) {
                    c3178c2.f10451g = new C7407j(context2, new RunnableC3177b(c3178c2, 0), Boolean.valueOf(C0519d0.m967L(context2)));
                }
                c3176aM5020b = C3176a.m5020b(context2, context2.registerReceiver(c3178c2.f10449e, new IntentFilter("android.media.action.HDMI_AUDIO_PLUG"), null, handler), c3178c2.f10454j, c3178c2.f10453i, c3178c2.m5022a());
                c3178c2.f10452h = c3176aM5020b;
            }
            this.f10259h = c3176aM5020b;
        } else if (c3178c != null) {
            if (audioDeviceInfo != null && !audioDeviceInfo.equals(c3178c.f10453i)) {
                c3178c.f10453i = audioDeviceInfo;
                C25727f c25727f2 = c3178c.f10454j;
                C6809l0 c6809l0M5022a = c3178c.m5022a();
                C6809l0 c6809l0 = C3176a.f10431e;
                IntentFilter intentFilter = new IntentFilter("android.media.action.HDMI_AUDIO_PLUG");
                Context context3 = c3178c.f10445a;
                c3178c.m5023b(C3176a.m5020b(context3, context3.registerReceiver(null, intentFilter), c25727f2, audioDeviceInfo, c6809l0M5022a));
            }
            C3178c c3178c3 = this.f10260i;
            if (!Objects.equals(c25727f, c3178c3.f10454j)) {
                c3178c3.f10454j = c25727f;
                AudioDeviceInfo audioDeviceInfo2 = c3178c3.f10453i;
                C6809l0 c6809l0M5022a2 = c3178c3.m5022a();
                C6809l0 c6809l1 = C3176a.f10431e;
                IntentFilter intentFilter2 = new IntentFilter("android.media.action.HDMI_AUDIO_PLUG");
                Context context4 = c3178c3.f10445a;
                c3178c3.m5023b(C3176a.m5020b(context4, context4.registerReceiver(null, intentFilter2), c25727f, audioDeviceInfo2, c6809l0M5022a2));
            }
        }
        this.f10259h.getClass();
    }

    /* JADX INFO: renamed from: g */
    public final void m4943g() {
        if (this.f10252a == null) {
            return;
        }
        Looper looperMyLooper = Looper.myLooper();
        Looper looper = this.f10261j;
        boolean z10 = looper == null || looper == looperMyLooper;
        String name = looper == null ? "null" : looper.getThread().getName();
        String name2 = looperMyLooper != null ? looperMyLooper.getThread().getName() : "null";
        if (!z10) {
            throw new IllegalStateException(C0354c.m567k("AudioTrackAudioOutputProvider accessed on multiple threads: %s and %s", name, name2));
        }
        this.f10261j = looperMyLooper;
    }

    @Override // p216K3.InterfaceC3184i
    public final void release() {
        C7407j c7407j;
        C7407j.a aVar;
        Handler handler;
        C0549w<InterfaceC3184i.e> c0549w = this.f10257f;
        if (c0549w != null) {
            c0549w.m1053d();
        }
        C3178c c3178c = this.f10260i;
        if (c3178c == null || !c3178c.f10455k) {
            return;
        }
        c3178c.f10452h = null;
        Context context = c3178c.f10445a;
        C0055j.m141a(context).unregisterAudioDeviceCallback(c3178c.f10448d);
        if (Build.VERSION.SDK_INT >= 32 && (c7407j = c3178c.f10451g) != null) {
            Spatializer spatializer = c7407j.f25062a;
            if (spatializer != null && (aVar = c7407j.f25065d) != null && (handler = c7407j.f25064c) != null) {
                spatializer.removeOnSpatializerStateChangedListener(aVar);
                handler.removeCallbacksAndMessages(null);
            }
            c3178c.f10451g = null;
        }
        context.unregisterReceiver(c3178c.f10449e);
        C3178c.b bVar = c3178c.f10450f;
        if (bVar != null) {
            bVar.f10457a.unregisterContentObserver(bVar);
        }
        c3178c.f10455k = false;
    }
}
