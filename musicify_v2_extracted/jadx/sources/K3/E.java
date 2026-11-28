package K3;

import C3.C1004w;
import C3.InterfaceC0992j;
import C3.d0;
import J4.C1416j1;
import Uf.l0;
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
import p509z3.C7043f;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final class E implements InterfaceC1606i {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final Context f10139a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final N f10140b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final J f10141c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final b f10142d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final float f10143e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public C1004w<InterfaceC1606i.e> f10144f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public C3.Q f10145g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public C1598a f10146h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public C1600c f10147i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public Looper f10148j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public Context f10149k;

    /* JADX INFO: compiled from: MusicApp */
    public static final class a {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final Context f10150a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public J f10151b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public N f10152c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        public C1598a f10153d;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        public final float f10154e;

        public a(Context context) {
            this.f10150a = context != null ? context.getApplicationContext() : null;
            this.f10152c = M.b.f10244a;
            if (context == null) {
                this.f10153d = C1598a.f10313f;
            }
            this.f10154e = 8.0f;
        }
    }

    /* JADX INFO: compiled from: MusicApp */
    public final class b implements C1620x.a {
        public b() {
        }
    }

    public E(a aVar) {
        Context context = aVar.f10150a;
        this.f10139a = context;
        J j10 = aVar.f10151b;
        j10.getClass();
        this.f10141c = j10;
        this.f10140b = aVar.f10152c;
        this.f10146h = aVar.f10153d;
        this.f10142d = context == null ? null : new b();
        this.f10143e = aVar.f10154e;
        this.f10145g = InterfaceC0992j.f1768a;
    }

    @Override // K3.InterfaceC1606i
    public final InterfaceC1606i.c a(InterfaceC1606i.b bVar) {
        f(bVar);
        J j10 = this.f10141c;
        p509z3.r rVar = bVar.f10351a;
        C7043f c7043f = bVar.f10352b;
        C1604g c1604gA = j10.a(rVar, c7043f);
        InterfaceC1606i.c.a aVar = new InterfaceC1606i.c.a();
        int i10 = 0;
        if (!Objects.equals(rVar.f86915o, MimeTypes.AUDIO_RAW) ? this.f10146h.c(rVar, c7043f) != null : rVar.f86887I == 2) {
            i10 = 2;
        }
        aVar.f10374d = i10;
        aVar.f10371a = c1604gA.f10343a;
        aVar.f10372b = c1604gA.f10344b;
        aVar.f10373c = c1604gA.f10345c;
        return aVar.a();
    }

    @Override // K3.InterfaceC1606i
    public final void b(K k10) {
        g();
        if (this.f10144f == null) {
            this.f10144f = new C1004w<>(Thread.currentThread());
        }
        this.f10144f.a(k10);
    }

    @Override // K3.InterfaceC1606i
    public final C1620x c(InterfaceC1606i.f fVar) throws InterfaceC1606i.d {
        Context context;
        Context context2;
        try {
            int i10 = fVar.f10382h;
            int i11 = fVar.f10383i;
            if (i11 == -1 || (context2 = this.f10139a) == null || Build.VERSION.SDK_INT < 34) {
                context = null;
            } else {
                Context context3 = this.f10149k;
                if (context3 == null || context3.getDeviceId() != i11) {
                    this.f10149k = context2.createDeviceContext(i11);
                }
                context = this.f10149k;
                i10 = 0;
            }
            AudioTrack.Builder sessionId = new AudioTrack.Builder().setAudioAttributes(fVar.f10378d ? new AudioAttributes.Builder().setContentType(3).setFlags(16).setUsage(1).build() : fVar.f10381g.c()).setAudioFormat(new AudioFormat.Builder().setSampleRate(fVar.f10376b).setChannelMask(fVar.f10377c).setEncoding(fVar.f10375a).build()).setTransferMode(1).setBufferSizeInBytes(fVar.f10380f).setSessionId(i10);
            int i12 = Build.VERSION.SDK_INT;
            sessionId.setOffloadedPlayback(fVar.f10379e);
            if (i12 >= 34 && context != null) {
                sessionId.setContext(context);
            }
            AudioTrack audioTrackBuild = sessionId.build();
            if (audioTrackBuild.getState() == 1) {
                return new C1620x(audioTrackBuild, fVar, this.f10142d, this.f10143e, this.f10145g);
            }
            try {
                audioTrackBuild.release();
            } catch (Exception unused) {
            }
            throw new InterfaceC1606i.d();
        } catch (IllegalArgumentException | UnsupportedOperationException e10) {
            throw new InterfaceC1606i.d(e10);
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
    @Override // K3.InterfaceC1606i
    public final InterfaceC1606i.f d(InterfaceC1606i.b bVar) throws InterfaceC1606i.a {
        int iIntValue;
        int iS;
        int iC;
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
        int iJ;
        int iB;
        boolean z14;
        int i12;
        int iB2;
        boolean z15;
        boolean z16;
        boolean z17;
        f(bVar);
        p509z3.r rVar = bVar.f10351a;
        boolean zEquals2 = Objects.equals(rVar.f86915o, MimeTypes.AUDIO_RAW);
        C7043f c7043f = bVar.f10352b;
        String str = rVar.f86915o;
        int i13 = rVar.f86885G;
        if (!zEquals2) {
            boolean z18 = bVar.f10354d;
            C1604g c1604gA = z18 ? this.f10141c.a(rVar, c7043f) : C1604g.f10342d;
            if (z18 && c1604gA.f10343a) {
                str.getClass();
                iC = p509z3.A.c(str, rVar.f86912k);
                int iR = d0.r(i13);
                boolean z19 = c1604gA.f10344b;
                iIntValue = iR;
                z10 = z19;
                iS = -1;
                c10 = 1;
                z11 = true;
            } else {
                Pair<Integer, Integer> pairC = this.f10146h.c(rVar, c7043f);
                if (pairC == null) {
                    String str2 = "Unable to configure passthrough for: " + rVar;
                    str2.getClass();
                    throw new InterfaceC1606i.a(str2);
                }
                int iIntValue2 = ((Integer) pairC.first).intValue();
                iIntValue = ((Integer) pairC.second).intValue();
                iS = -1;
                iC = iIntValue2;
                z10 = false;
                c10 = 2;
            }
            zEquals = Objects.equals(str, MimeTypes.AUDIO_DTS_EXPRESS);
            i10 = rVar.f86911j;
            if (zEquals && i10 == -1) {
                i10 = 768000;
            }
            i11 = rVar.f86886H;
            iMax = bVar.f10358h;
            if (iMax != -1) {
                z13 = true;
            } else {
                minBufferSize = AudioTrack.getMinBufferSize(i11, iIntValue, iC);
                if (minBufferSize != -2) {
                    z12 = true;
                } else {
                    z12 = false;
                }
                F3.m.y(z12);
                if (iS == -1) {
                    iS = 1;
                }
                if (z11) {
                    d10 = this.f10143e;
                } else {
                    d10 = 1.0d;
                }
                this.f10140b.getClass();
                if (c10 != 0) {
                    z13 = true;
                    long j10 = i11;
                    long j11 = iS;
                    iJ = d0.j(minBufferSize * 4, Yf.b.i1(((((long) 250000) * j10) * j11) / 1000000), Yf.b.i1(((((long) 750000) * j10) * j11) / 1000000));
                } else if (c10 != 1) {
                    z13 = true;
                    if (c10 == 2) {
                        throw new IllegalArgumentException();
                    }
                    if (iC == 5) {
                        i12 = 500000;
                    } else if (iC == 8) {
                        i12 = 1000000;
                    } else {
                        i12 = 250000;
                    }
                    if (i10 != -1) {
                        RoundingMode roundingMode = RoundingMode.CEILING;
                        iB2 = Wf.b.b(i10, 8);
                    } else {
                        iB2 = Z3.q.b(iC);
                        if (iB2 != -2147483647) {
                            z15 = true;
                        } else {
                            z15 = false;
                        }
                        F3.m.y(z15);
                    }
                    iJ = Yf.b.i1((((long) i12) * ((long) iB2)) / 1000000);
                } else {
                    z13 = true;
                    iB = Z3.q.b(iC);
                    if (iB != -2147483647) {
                        z14 = true;
                    } else {
                        z14 = false;
                    }
                    F3.m.y(z14);
                    iJ = Yf.b.i1((((long) 50000000) * ((long) iB)) / 1000000);
                }
                iMax = (((Math.max(minBufferSize, (int) (((double) iJ) * d10)) + iS) - 1) / iS) * iS;
            }
            InterfaceC1606i.f.a aVar = new InterfaceC1606i.f.a();
            C7043f c7043f2 = C7043f.f86736i;
            aVar.f10394i = -1;
            aVar.f10387b = i11;
            aVar.f10388c = iIntValue;
            aVar.f10386a = iC;
            aVar.f10391f = iMax;
            aVar.f10393h = bVar.f10355e;
            aVar.f10392g = c7043f;
            z16 = z13;
            if (c10 == z16) {
                z17 = z16;
            } else {
                z17 = false;
            }
            aVar.f10390e = z17;
            aVar.f10389d = bVar.f10357g;
            aVar.f10395j = z11;
            aVar.f10396k = z10;
            aVar.f10394i = bVar.f10356f;
            return new InterfaceC1606i.f(aVar);
        }
        iC = rVar.f86887I;
        F3.m.n(d0.I(iC));
        iIntValue = d0.r(i13);
        iS = d0.s(iC) * i13;
        z10 = false;
        c10 = 0;
        z11 = false;
        zEquals = Objects.equals(str, MimeTypes.AUDIO_DTS_EXPRESS);
        i10 = rVar.f86911j;
        if (zEquals) {
            i10 = 768000;
        }
        i11 = rVar.f86886H;
        iMax = bVar.f10358h;
        if (iMax != -1) {
            z13 = true;
        } else {
            minBufferSize = AudioTrack.getMinBufferSize(i11, iIntValue, iC);
            if (minBufferSize != -2) {
                z12 = true;
            } else {
                z12 = false;
            }
            F3.m.y(z12);
            if (iS == -1) {
                iS = 1;
            }
            if (z11) {
                d10 = this.f10143e;
            } else {
                d10 = 1.0d;
            }
            this.f10140b.getClass();
            if (c10 != 0) {
                z13 = true;
                long j12 = i11;
                long j13 = iS;
                iJ = d0.j(minBufferSize * 4, Yf.b.i1(((((long) 250000) * j12) * j13) / 1000000), Yf.b.i1(((((long) 750000) * j12) * j13) / 1000000));
            } else if (c10 != 1) {
                z13 = true;
                if (c10 == 2) {
                    throw new IllegalArgumentException();
                }
                if (iC == 5) {
                    i12 = 500000;
                } else if (iC == 8) {
                    i12 = 1000000;
                } else {
                    i12 = 250000;
                }
                if (i10 != -1) {
                    RoundingMode roundingMode2 = RoundingMode.CEILING;
                    iB2 = Wf.b.b(i10, 8);
                } else {
                    iB2 = Z3.q.b(iC);
                    if (iB2 != -2147483647) {
                        z15 = true;
                    } else {
                        z15 = false;
                    }
                    F3.m.y(z15);
                }
                iJ = Yf.b.i1((((long) i12) * ((long) iB2)) / 1000000);
            } else {
                z13 = true;
                iB = Z3.q.b(iC);
                if (iB != -2147483647) {
                    z14 = true;
                } else {
                    z14 = false;
                }
                F3.m.y(z14);
                iJ = Yf.b.i1((((long) 50000000) * ((long) iB)) / 1000000);
            }
            iMax = (((Math.max(minBufferSize, (int) (((double) iJ) * d10)) + iS) - 1) / iS) * iS;
        }
        InterfaceC1606i.f.a aVar2 = new InterfaceC1606i.f.a();
        C7043f c7043f3 = C7043f.f86736i;
        aVar2.f10394i = -1;
        aVar2.f10387b = i11;
        aVar2.f10388c = iIntValue;
        aVar2.f10386a = iC;
        aVar2.f10391f = iMax;
        aVar2.f10393h = bVar.f10355e;
        aVar2.f10392g = c7043f;
        z16 = z13;
        if (c10 == z16) {
            z17 = z16;
        } else {
            z17 = false;
        }
        aVar2.f10390e = z17;
        aVar2.f10389d = bVar.f10357g;
        aVar2.f10395j = z11;
        aVar2.f10396k = z10;
        aVar2.f10394i = bVar.f10356f;
        return new InterfaceC1606i.f(aVar2);
    }

    @Override // K3.InterfaceC1606i
    public final void e(C3.Q q2) {
        this.f10145g = q2;
    }

    public final void f(InterfaceC1606i.b bVar) {
        Context context;
        C1598a c1598aB;
        g();
        C1600c c1600c = this.f10147i;
        AudioDeviceInfo audioDeviceInfo = bVar.f10353c;
        C7043f c7043f = bVar.f10352b;
        if (c1600c == null && (context = this.f10139a) != null) {
            C1600c c1600c2 = new C1600c(context, new C1416j1(this), c7043f, audioDeviceInfo);
            this.f10147i = c1600c2;
            if (c1600c2.f10336k) {
                c1598aB = c1600c2.f10333h;
                c1598aB.getClass();
            } else {
                c1600c2.f10336k = true;
                C1600c.b bVar2 = c1600c2.f10331f;
                if (bVar2 != null) {
                    bVar2.f10338a.registerContentObserver(bVar2.f10339b, false, bVar2);
                }
                Context context2 = c1600c2.f10326a;
                AudioManager audioManagerA = A3.j.a(context2);
                Handler handler = c1600c2.f10328c;
                audioManagerA.registerAudioDeviceCallback(c1600c2.f10329d, handler);
                if (Build.VERSION.SDK_INT >= 32 && c1600c2.f10332g == null) {
                    c1600c2.f10332g = new W3.j(context2, new RunnableC1599b(c1600c2, 0), Boolean.valueOf(d0.L(context2)));
                }
                c1598aB = C1598a.b(context2, context2.registerReceiver(c1600c2.f10330e, new IntentFilter("android.media.action.HDMI_AUDIO_PLUG"), null, handler), c1600c2.f10335j, c1600c2.f10334i, c1600c2.a());
                c1600c2.f10333h = c1598aB;
            }
            this.f10146h = c1598aB;
        } else if (c1600c != null) {
            if (audioDeviceInfo != null && !audioDeviceInfo.equals(c1600c.f10334i)) {
                c1600c.f10334i = audioDeviceInfo;
                C7043f c7043f2 = c1600c.f10335j;
                l0 l0VarA = c1600c.a();
                l0 l0Var = C1598a.f10312e;
                IntentFilter intentFilter = new IntentFilter("android.media.action.HDMI_AUDIO_PLUG");
                Context context3 = c1600c.f10326a;
                c1600c.b(C1598a.b(context3, context3.registerReceiver(null, intentFilter), c7043f2, audioDeviceInfo, l0VarA));
            }
            C1600c c1600c3 = this.f10147i;
            if (!Objects.equals(c7043f, c1600c3.f10335j)) {
                c1600c3.f10335j = c7043f;
                AudioDeviceInfo audioDeviceInfo2 = c1600c3.f10334i;
                l0 l0VarA2 = c1600c3.a();
                l0 l0Var2 = C1598a.f10312e;
                IntentFilter intentFilter2 = new IntentFilter("android.media.action.HDMI_AUDIO_PLUG");
                Context context4 = c1600c3.f10326a;
                c1600c3.b(C1598a.b(context4, context4.registerReceiver(null, intentFilter2), c7043f, audioDeviceInfo2, l0VarA2));
            }
        }
        this.f10146h.getClass();
    }

    public final void g() {
        if (this.f10139a == null) {
            return;
        }
        Looper looperMyLooper = Looper.myLooper();
        Looper looper = this.f10148j;
        boolean z10 = looper == null || looper == looperMyLooper;
        String name = looper == null ? "null" : looper.getThread().getName();
        String name2 = looperMyLooper != null ? looperMyLooper.getThread().getName() : "null";
        if (!z10) {
            throw new IllegalStateException(Bd.c.k("AudioTrackAudioOutputProvider accessed on multiple threads: %s and %s", name, name2));
        }
        this.f10148j = looperMyLooper;
    }

    @Override // K3.InterfaceC1606i
    public final void release() {
        W3.j jVar;
        W3.j.a aVar;
        Handler handler;
        C1004w<InterfaceC1606i.e> c1004w = this.f10144f;
        if (c1004w != null) {
            c1004w.d();
        }
        C1600c c1600c = this.f10147i;
        if (c1600c == null || !c1600c.f10336k) {
            return;
        }
        c1600c.f10333h = null;
        Context context = c1600c.f10326a;
        A3.j.a(context).unregisterAudioDeviceCallback(c1600c.f10329d);
        if (Build.VERSION.SDK_INT >= 32 && (jVar = c1600c.f10332g) != null) {
            Spatializer spatializer = jVar.f24737a;
            if (spatializer != null && (aVar = jVar.f24740d) != null && (handler = jVar.f24739c) != null) {
                spatializer.removeOnSpatializerStateChangedListener(aVar);
                handler.removeCallbacksAndMessages(null);
            }
            c1600c.f10332g = null;
        }
        context.unregisterReceiver(c1600c.f10330e);
        C1600c.b bVar = c1600c.f10331f;
        if (bVar != null) {
            bVar.f10338a.unregisterContentObserver(bVar);
        }
        c1600c.f10336k = false;
    }
}
