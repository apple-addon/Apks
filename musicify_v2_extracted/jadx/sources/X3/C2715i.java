package X3;

import C3.C0994l;
import C3.C1005x;
import C3.L;
import C3.Q;
import C3.RunnableC0999q;
import C3.d0;
import I3.C1280b;
import I3.C1281b0;
import I3.C1284e;
import I3.C1285f;
import I3.C1290k;
import I3.w0;
import I3.z0;
import R3.InterfaceC1871v;
import Uf.l0;
import X3.k.c;
import android.annotation.TargetApi;
import android.content.Context;
import android.graphics.Point;
import android.hardware.display.DisplayManager;
import android.media.MediaCodecInfo;
import android.media.MediaCrypto;
import android.media.MediaFormat;
import android.os.Build;
import android.os.Bundle;
import android.os.Handler;
import android.os.Message;
import android.os.SystemClock;
import android.os.Trace;
import android.util.Pair;
import android.util.SparseArray;
import android.view.Display;
import android.view.Surface;
import com.apple.android.mediaservices.javanative.common.CFTypes;
import com.apple.android.music.replayinapp.ReplayShareViewModel;
import com.google.android.exoplayer2.util.MimeTypes;
import com.google.firebase.messaging.Constants;
import java.nio.ByteBuffer;
import java.util.ArrayList;
import java.util.Collections;
import java.util.HashMap;
import java.util.List;
import java.util.PriorityQueue;
import p509z3.C7049l;
import p509z3.M;
import p509z3.U;
import p509z3.W;

/* JADX INFO: renamed from: X3.i, reason: case insensitive filesystem */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final class C2715i extends O3.u {

    /* JADX INFO: renamed from: d2, reason: collision with root package name */
    public static final int[] f25606d2 = {ReplayShareViewModel.SHARE_ASSET_HEIGHT, 1600, 1440, CFTypes.kCFStringEncodingWindowsLatin1, 960, 854, 640, 540, 480};

    /* JADX INFO: renamed from: e2, reason: collision with root package name */
    public static boolean f25607e2;

    /* JADX INFO: renamed from: f2, reason: collision with root package name */
    public static boolean f25608f2;

    /* JADX INFO: renamed from: A1, reason: collision with root package name */
    public int f25609A1;

    /* JADX INFO: renamed from: B1, reason: collision with root package name */
    public List<Object> f25610B1;

    /* JADX INFO: renamed from: C1, reason: collision with root package name */
    public Surface f25611C1;

    /* JADX INFO: renamed from: D1, reason: collision with root package name */
    public C2716j f25612D1;

    /* JADX INFO: renamed from: E1, reason: collision with root package name */
    public L f25613E1;

    /* JADX INFO: renamed from: F1, reason: collision with root package name */
    public boolean f25614F1;

    /* JADX INFO: renamed from: G1, reason: collision with root package name */
    public int f25615G1;

    /* JADX INFO: renamed from: H1, reason: collision with root package name */
    public int f25616H1;

    /* JADX INFO: renamed from: I1, reason: collision with root package name */
    public long f25617I1;

    /* JADX INFO: renamed from: J1, reason: collision with root package name */
    public int f25618J1;

    /* JADX INFO: renamed from: K1, reason: collision with root package name */
    public int f25619K1;

    /* JADX INFO: renamed from: L1, reason: collision with root package name */
    public int f25620L1;

    /* JADX INFO: renamed from: M1, reason: collision with root package name */
    public z0 f25621M1;

    /* JADX INFO: renamed from: N1, reason: collision with root package name */
    public long f25622N1;

    /* JADX INFO: renamed from: O1, reason: collision with root package name */
    public boolean f25623O1;

    /* JADX INFO: renamed from: P1, reason: collision with root package name */
    public long f25624P1;

    /* JADX INFO: renamed from: Q1, reason: collision with root package name */
    public int f25625Q1;

    /* JADX INFO: renamed from: R1, reason: collision with root package name */
    public long f25626R1;

    /* JADX INFO: renamed from: S1, reason: collision with root package name */
    public W f25627S1;

    /* JADX INFO: renamed from: T1, reason: collision with root package name */
    public W f25628T1;

    /* JADX INFO: renamed from: U1, reason: collision with root package name */
    public int f25629U1;

    /* JADX INFO: renamed from: V1, reason: collision with root package name */
    public boolean f25630V1;

    /* JADX INFO: renamed from: W1, reason: collision with root package name */
    public int f25631W1;

    /* JADX INFO: renamed from: X1, reason: collision with root package name */
    public e f25632X1;

    /* JADX INFO: renamed from: Y1, reason: collision with root package name */
    public n f25633Y1;

    /* JADX INFO: renamed from: Z1, reason: collision with root package name */
    public long f25634Z1;

    /* JADX INFO: renamed from: a2, reason: collision with root package name */
    public long f25635a2;

    /* JADX INFO: renamed from: b2, reason: collision with root package name */
    public boolean f25636b2;

    /* JADX INFO: renamed from: c2, reason: collision with root package name */
    public int f25637c2;

    /* JADX INFO: renamed from: k1, reason: collision with root package name */
    public final Context f25638k1;

    /* JADX INFO: renamed from: l1, reason: collision with root package name */
    public final boolean f25639l1;

    /* JADX INFO: renamed from: m1, reason: collision with root package name */
    public final I f25640m1;

    /* JADX INFO: renamed from: n1, reason: collision with root package name */
    public final int f25641n1;

    /* JADX INFO: renamed from: o1, reason: collision with root package name */
    public final boolean f25642o1;

    /* JADX INFO: renamed from: p1, reason: collision with root package name */
    public final o f25643p1;

    /* JADX INFO: renamed from: q1, reason: collision with root package name */
    public final o.a f25644q1;

    /* JADX INFO: renamed from: r1, reason: collision with root package name */
    public final C2707a f25645r1;

    /* JADX INFO: renamed from: s1, reason: collision with root package name */
    public final long f25646s1;

    /* JADX INFO: renamed from: t1, reason: collision with root package name */
    public final p f25647t1;

    /* JADX INFO: renamed from: u1, reason: collision with root package name */
    public final PriorityQueue<Long> f25648u1;

    /* JADX INFO: renamed from: v1, reason: collision with root package name */
    public d f25649v1;

    /* JADX INFO: renamed from: w1, reason: collision with root package name */
    public boolean f25650w1;

    /* JADX INFO: renamed from: x1, reason: collision with root package name */
    public boolean f25651x1;

    /* JADX INFO: renamed from: y1, reason: collision with root package name */
    public J f25652y1;

    /* JADX INFO: renamed from: z1, reason: collision with root package name */
    public boolean f25653z1;

    /* JADX INFO: renamed from: X3.i$a */
    /* JADX INFO: compiled from: MusicApp */
    public class a implements J.b {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final /* synthetic */ O3.o f25654a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public final /* synthetic */ int f25655b;

        public a(O3.o oVar, int i10, long j10) {
            this.f25654a = oVar;
            this.f25655b = i10;
        }

        @Override // X3.J.b
        public final void a(long j10) {
            C2715i.this.J0(this.f25654a, this.f25655b, j10);
        }

        @Override // X3.J.b
        public final void b() {
            C2715i c2715i = C2715i.this;
            c2715i.getClass();
            Trace.beginSection("dropVideoBuffer");
            this.f25654a.j(this.f25655b);
            Trace.endSection();
            c2715i.O0(0, 1);
        }
    }

    /* JADX INFO: renamed from: X3.i$b */
    /* JADX INFO: compiled from: MusicApp */
    public static final class b {
        public static boolean a(Context context) {
            Display.HdrCapabilities hdrCapabilities;
            DisplayManager displayManager = (DisplayManager) context.getSystemService(Constants.ScionAnalytics.MessageType.DISPLAY_NOTIFICATION);
            Display display = displayManager != null ? displayManager.getDisplay(0) : null;
            if (display == null || !display.isHdr() || (hdrCapabilities = display.getHdrCapabilities()) == null) {
                return false;
            }
            for (int i10 : hdrCapabilities.getSupportedHdrTypes()) {
                if (i10 == 1) {
                    return true;
                }
            }
            return false;
        }
    }

    /* JADX INFO: renamed from: X3.i$c */
    /* JADX INFO: compiled from: MusicApp */
    public static final class c {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final Context f25657a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public boolean f25658b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public O3.o.b f25659c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        public long f25660d;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        public Handler f25661e;

        /* JADX INFO: renamed from: f, reason: collision with root package name */
        public androidx.media3.exoplayer.c.b f25662f;

        /* JADX INFO: renamed from: g, reason: collision with root package name */
        public int f25663g;

        public c(Context context) {
            this.f25657a = context;
            this.f25659c = new O3.i(context);
        }
    }

    /* JADX INFO: renamed from: X3.i$d */
    /* JADX INFO: compiled from: MusicApp */
    public static final class d {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final int f25664a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public final int f25665b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public final int f25666c;

        public d(int i10, int i11, int i12) {
            this.f25664a = i10;
            this.f25665b = i11;
            this.f25666c = i12;
        }
    }

    /* JADX INFO: renamed from: X3.i$e */
    /* JADX INFO: compiled from: MusicApp */
    public final class e implements Handler.Callback {
        public e(O3.o oVar) {
            oVar.q(this, d0.p(this));
        }

        public final void a(long j10) {
            Surface surface;
            C2715i c2715i = C2715i.this;
            if (this != c2715i.f25632X1 || c2715i.f14558p0 == null) {
                return;
            }
            if (j10 == Long.MAX_VALUE) {
                c2715i.f14529X0 = true;
                return;
            }
            try {
                c2715i.z0(j10);
                W w = c2715i.f25627S1;
                boolean zEquals = w.equals(W.f86688d);
                I i10 = c2715i.f25640m1;
                if (!zEquals && !w.equals(c2715i.f25628T1)) {
                    c2715i.f25628T1 = w;
                    i10.a(w);
                }
                c2715i.f14533Z0.f7038e++;
                o oVar = c2715i.f25643p1;
                boolean z10 = oVar.f25729e != 3;
                oVar.f25729e = 3;
                oVar.l.getClass();
                oVar.f25731g = d0.N(SystemClock.elapsedRealtime());
                if (z10 && (surface = c2715i.f25611C1) != null) {
                    Handler handler = i10.f25572a;
                    if (handler != null) {
                        handler.post(new A(i10, surface, SystemClock.elapsedRealtime()));
                    }
                    c2715i.f25614F1 = true;
                }
                c2715i.d0(j10);
            } catch (C1290k e10) {
                c2715i.f14531Y0 = e10;
            }
        }

        @Override // android.os.Handler.Callback
        public final boolean handleMessage(Message message) {
            if (message.what != 0) {
                return false;
            }
            int i10 = message.arg1;
            int i11 = message.arg2;
            int i12 = d0.f1720a;
            a(((((long) i10) & 4294967295L) << 32) | (4294967295L & ((long) i11)));
            return true;
        }
    }

    public C2715i(c cVar) {
        super(cVar.f25657a.getApplicationContext(), 2, cVar.f25659c, 30.0f);
        Context applicationContext = cVar.f25657a.getApplicationContext();
        this.f25638k1 = applicationContext;
        this.f25641n1 = cVar.f25663g;
        this.f25652y1 = null;
        this.f25640m1 = new I(cVar.f25661e, cVar.f25662f);
        this.f25639l1 = this.f25652y1 == null;
        this.f25643p1 = new o(applicationContext, this, cVar.f25660d);
        this.f25644q1 = new o.a();
        this.f25642o1 = "NVIDIA".equals(Build.MANUFACTURER);
        this.f25613E1 = L.f1641c;
        this.f25615G1 = 1;
        this.f25616H1 = 0;
        this.f25627S1 = W.f86688d;
        this.f25631W1 = 0;
        this.f25628T1 = null;
        this.f25629U1 = -1000;
        this.f25634Z1 = com.google.android.exoplayer2.C.TIME_UNSET;
        this.f25635a2 = com.google.android.exoplayer2.C.TIME_UNSET;
        this.f25645r1 = new C2707a();
        this.f25648u1 = new PriorityQueue<>();
        this.f25646s1 = -15000L;
        this.f25647t1 = new p();
        this.f25621M1 = null;
    }

    public static boolean A0(String str) {
        boolean z10 = false;
        if (str.startsWith("OMX.google")) {
            return false;
        }
        synchronized (C2715i.class) {
            try {
                if (!f25607e2) {
                    String str2 = Build.MODEL;
                    str2.getClass();
                    switch (str2) {
                        case "AFTJMST12":
                        case "AFTKMST12":
                        case "AFTA":
                        case "AFTN":
                        case "AFTR":
                        case "AFTEU011":
                        case "AFTEU014":
                        case "AFTSO001":
                        case "AFTEUFF014":
                            z10 = true;
                            break;
                    }
                    f25608f2 = z10;
                    f25607e2 = true;
                }
            } catch (Throwable th2) {
                throw th2;
            }
        }
        return f25608f2;
    }

    /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
    /* JADX WARN: Code duplicated, block: B:20:0x0041  */
    public static int B0(O3.r rVar, p509z3.r rVar2) {
        int i10;
        byte b10 = 2;
        int i11 = rVar2.f86922v;
        if (i11 != -1 && (i10 = rVar2.w) != -1) {
            String str = rVar2.f86915o;
            str.getClass();
            if (MimeTypes.VIDEO_DOLBY_VISION.equals(str)) {
                Pair<Integer, Integer> pairB = C0994l.b(rVar2);
                if (pairB == null) {
                    str = MimeTypes.VIDEO_H265;
                } else {
                    int iIntValue = ((Integer) pairB.first).intValue();
                    if (iIntValue == 512 || iIntValue == 1 || iIntValue == 2) {
                        str = MimeTypes.VIDEO_H264;
                    } else if (iIntValue == 1024) {
                        str = MimeTypes.VIDEO_AV1;
                    } else {
                        str = MimeTypes.VIDEO_H265;
                    }
                }
            }
            switch (str.hashCode()) {
                case -1664118616:
                    b10 = !str.equals(MimeTypes.VIDEO_H263) ? (byte) -1 : (byte) 0;
                    break;
                case -1662735862:
                    b10 = !str.equals(MimeTypes.VIDEO_AV1) ? (byte) -1 : (byte) 1;
                    break;
                case -1662541442:
                    if (!str.equals(MimeTypes.VIDEO_H265)) {
                        b10 = -1;
                    }
                    break;
                case 1187890754:
                    b10 = !str.equals(MimeTypes.VIDEO_MP4V) ? (byte) -1 : (byte) 3;
                    break;
                case 1331836730:
                    b10 = !str.equals(MimeTypes.VIDEO_H264) ? (byte) -1 : (byte) 4;
                    break;
                case 1599127256:
                    b10 = !str.equals(MimeTypes.VIDEO_VP8) ? (byte) -1 : (byte) 5;
                    break;
                case 1599127257:
                    b10 = !str.equals(MimeTypes.VIDEO_VP9) ? (byte) -1 : (byte) 6;
                    break;
                default:
                    b10 = -1;
                    break;
            }
            switch (b10) {
                case 0:
                case 1:
                case 3:
                case 5:
                    return ((i11 * i10) * 3) / 4;
                case 2:
                    return Math.max(2097152, ((i11 * i10) * 3) / 4);
                case 4:
                    String str2 = Build.MODEL;
                    if (!"BRAVIA 4K 2015".equals(str2) && (!"Amazon".equals(Build.MANUFACTURER) || (!"KFSOWI".equals(str2) && (!"AFTS".equals(str2) || !rVar.f14492f)))) {
                        return ((d0.g(i10, 16) * d0.g(i11, 16)) * 768) / 4;
                    }
                    break;
                case 6:
                    return ((i11 * i10) * 3) / 8;
            }
        }
        return -1;
    }

    public static List C0(Context context, I.W w, p509z3.r rVar, boolean z10, boolean z11) throws O3.y.b {
        List listE;
        String str = rVar.f86915o;
        if (str == null) {
            return l0.f22820e;
        }
        if (MimeTypes.VIDEO_DOLBY_VISION.equals(str) && !b.a(context)) {
            String strC = O3.y.c(rVar);
            if (strC == null) {
                listE = l0.f22820e;
            } else {
                w.getClass();
                listE = O3.y.e(strC, z10, z11);
            }
            if (!listE.isEmpty()) {
                return listE;
            }
        }
        return O3.y.g(w, rVar, z10, z11);
    }

    public static int D0(O3.r rVar, p509z3.r rVar2) {
        if (rVar2.f86916p == -1) {
            return B0(rVar, rVar2);
        }
        List<byte[]> list = rVar2.f86918r;
        int size = list.size();
        int length = 0;
        for (int i10 = 0; i10 < size; i10++) {
            length += list.get(i10).length;
        }
        return rVar2.f86916p + length;
    }

    @Override // O3.u
    public final C1285f B(O3.r rVar, p509z3.r rVar2, p509z3.r rVar3, boolean z10) {
        int i10;
        C1285f c1285fB = rVar.b(rVar2, rVar3);
        d dVar = this.f25649v1;
        dVar.getClass();
        int i11 = rVar3.f86922v;
        int i12 = dVar.f25664a;
        int i13 = c1285fB.f7060e;
        if (i11 > i12 || rVar3.w > dVar.f25665b) {
            i13 |= 256;
        }
        if (D0(rVar, rVar3) > dVar.f25666c) {
            i13 |= 64;
        }
        if (this.f25616H1 != Integer.MIN_VALUE && (i10 = Build.VERSION.SDK_INT) < 31 && (i10 != 30 || Build.MODEL.startsWith("MiTV"))) {
            float f10 = rVar2.f86925z;
            if (f10 != -1.0f) {
                float f11 = rVar3.f86925z;
                if (f11 != -1.0f && (!rVar.f14492f || !z10)) {
                    float fMax = Math.max(f11, f10) / Math.min(f11, f10);
                    if (Math.abs(fMax - Math.round(fMax)) > 0.01f) {
                        i13 |= com.google.android.exoplayer2.C.DEFAULT_BUFFER_SEGMENT_SIZE;
                    }
                }
            }
        }
        int i14 = i13;
        return new C1285f(rVar.f14487a, rVar2, rVar3, i14 != 0 ? 0 : c1285fB.f7059d, i14);
    }

    @Override // O3.u
    public final O3.q C(IllegalStateException illegalStateException, O3.r rVar) {
        Surface surface = this.f25611C1;
        C2713g c2713g = new C2713g(illegalStateException, rVar);
        System.identityHashCode(surface);
        if (surface != null) {
            surface.isValid();
        }
        return c2713g;
    }

    /* JADX WARN: Code duplicated, block: B:32:0x0054  */
    /* JADX WARN: Code duplicated, block: B:33:0x0057  */
    /* JADX WARN: Code duplicated, block: B:50:0x008e  */
    /* JADX WARN: Code duplicated, block: B:53:0x0099  */
    /* JADX WARN: Code duplicated, block: B:55:0x009d  */
    /* JADX WARN: Code duplicated, block: B:56:0x00a5  */
    /* JADX WARN: Code duplicated, block: B:57:0x00a6  */
    /* JADX WARN: Code duplicated, block: B:62:0x006e A[EXC_TOP_SPLITTER, SYNTHETIC] */
    public final Surface E0(O3.r rVar) {
        boolean z10;
        C2716j.a aVar;
        int i10;
        RuntimeException runtimeException;
        Error error;
        J j10 = this.f25652y1;
        if (j10 != null) {
            return j10.c();
        }
        Surface surface = this.f25611C1;
        if (surface != null) {
            return surface;
        }
        if (Build.VERSION.SDK_INT >= 35 && rVar.f14494h) {
            return null;
        }
        F3.m.y(M0(rVar));
        C2716j c2716j = this.f25612D1;
        if (c2716j != null && c2716j.f25670a != rVar.f14492f && c2716j != null) {
            c2716j.release();
            this.f25612D1 = null;
        }
        if (this.f25612D1 == null) {
            boolean z11 = rVar.f14492f;
            boolean z12 = false;
            if (z11) {
                if (!C2716j.a()) {
                    z10 = false;
                }
                F3.m.y(z10);
                aVar = new C2716j.a("ExoPlayer:PlaceholderSurface");
                if (z11) {
                    i10 = C2716j.f25668d;
                } else {
                    i10 = 0;
                }
                aVar.start();
                Handler handler = new Handler(aVar.getLooper(), aVar);
                aVar.f25674b = handler;
                aVar.f25673a = new RunnableC0999q(handler);
                synchronized (aVar) {
                    aVar.f25674b.obtainMessage(1, i10, 0).sendToTarget();
                    while (aVar.f25677e == null && aVar.f25676d == null && aVar.f25675c == null) {
                        try {
                            aVar.wait();
                        } catch (InterruptedException unused) {
                            z12 = true;
                        }
                    }
                }
                if (z12) {
                    Thread.currentThread().interrupt();
                }
                runtimeException = aVar.f25676d;
                if (runtimeException == null) {
                    throw runtimeException;
                }
                error = aVar.f25675c;
                if (error == null) {
                    throw error;
                }
                C2716j c2716j2 = aVar.f25677e;
                c2716j2.getClass();
                this.f25612D1 = c2716j2;
            } else {
                int i11 = C2716j.f25668d;
            }
            z10 = true;
            F3.m.y(z10);
            aVar = new C2716j.a("ExoPlayer:PlaceholderSurface");
            if (z11) {
                i10 = C2716j.f25668d;
            } else {
                i10 = 0;
            }
            aVar.start();
            Handler handler2 = new Handler(aVar.getLooper(), aVar);
            aVar.f25674b = handler2;
            aVar.f25673a = new RunnableC0999q(handler2);
            synchronized (aVar) {
                aVar.f25674b.obtainMessage(1, i10, 0).sendToTarget();
                while (aVar.f25677e == null) {
                    aVar.wait();
                }
                if (z12) {
                    Thread.currentThread().interrupt();
                }
                runtimeException = aVar.f25676d;
                if (runtimeException == null) {
                    throw runtimeException;
                }
                error = aVar.f25675c;
                if (error == null) {
                    throw error;
                }
                C2716j c2716j3 = aVar.f25677e;
                c2716j3.getClass();
                this.f25612D1 = c2716j3;
            }
        }
        return this.f25612D1;
    }

    public final boolean F0(O3.r rVar) {
        if (this.f25652y1 != null) {
            return true;
        }
        Surface surface = this.f25611C1;
        if (surface == null || !surface.isValid()) {
            return (Build.VERSION.SDK_INT >= 35 && rVar.f14494h) || M0(rVar);
        }
        return true;
    }

    public final boolean G0(H3.f fVar) {
        if (hasReadStreamToEnd() || fVar.e(536870912)) {
            return true;
        }
        long j10 = this.f25635a2;
        return j10 == com.google.android.exoplayer2.C.TIME_UNSET || j10 - (fVar.f6070f - this.f14535a1.f14577c) <= 100000;
    }

    public final void H0() {
        if (this.f25618J1 > 0) {
            this.f31654g.getClass();
            long jElapsedRealtime = SystemClock.elapsedRealtime();
            final long j10 = jElapsedRealtime - this.f25617I1;
            final int i10 = this.f25618J1;
            final I i11 = this.f25640m1;
            Handler handler = i11.f25572a;
            if (handler != null) {
                handler.post(new Runnable() { // from class: X3.D
                    @Override // java.lang.Runnable
                    public final void run() {
                        I i12 = i11;
                        i12.getClass();
                        int i13 = d0.f1720a;
                        androidx.media3.exoplayer.c.this.f31743s.onDroppedFrames(i10, j10);
                    }
                });
            }
            this.f25618J1 = 0;
            this.f25617I1 = jElapsedRealtime;
        }
    }

    public final void I0() {
        O3.o oVar;
        if (this.f25630V1 && (oVar = this.f14558p0) != null) {
            this.f25632X1 = new e(oVar);
            if (Build.VERSION.SDK_INT >= 33) {
                Bundle bundle = new Bundle();
                bundle.putInt("tunnel-peek", 1);
                oVar.b(bundle);
            }
        }
    }

    public final void J0(O3.o oVar, int i10, long j10) {
        Surface surface;
        Trace.beginSection("releaseOutputBuffer");
        oVar.k(i10, j10);
        Trace.endSection();
        this.f14533Z0.f7038e++;
        this.f25619K1 = 0;
        if (this.f25652y1 == null) {
            W w = this.f25627S1;
            boolean zEquals = w.equals(W.f86688d);
            I i11 = this.f25640m1;
            if (!zEquals && !w.equals(this.f25628T1)) {
                this.f25628T1 = w;
                i11.a(w);
            }
            o oVar2 = this.f25643p1;
            boolean z10 = oVar2.f25729e != 3;
            oVar2.f25729e = 3;
            oVar2.l.getClass();
            oVar2.f25731g = d0.N(SystemClock.elapsedRealtime());
            if (!z10 || (surface = this.f25611C1) == null) {
                return;
            }
            Handler handler = i11.f25572a;
            if (handler != null) {
                handler.post(new A(i11, surface, SystemClock.elapsedRealtime()));
            }
            this.f25614F1 = true;
        }
    }

    @Override // O3.u
    public final int K(H3.f fVar) {
        if (Build.VERSION.SDK_INT >= 34 && ((this.f25621M1 != null || this.f25630V1) && fVar.f6070f < this.f31658x && !G0(fVar))) {
            return 32;
        }
        p509z3.r rVar = this.f14559q0;
        return (rVar == null || (rVar.f86907f & com.google.android.exoplayer2.C.ROLE_FLAG_HAS_CHAPTER_TRACK) == 0) ? 0 : 4;
    }

    public final void K0(Object obj) throws C1290k {
        Handler handler;
        Surface surface = obj instanceof Surface ? (Surface) obj : null;
        C1005x.b("setOutput() output: " + obj);
        Surface surface2 = this.f25611C1;
        I i10 = this.f25640m1;
        if (surface2 == surface) {
            if (surface != null) {
                W w = this.f25628T1;
                if (w != null) {
                    i10.a(w);
                }
                Surface surface3 = this.f25611C1;
                if (surface3 == null || !this.f25614F1 || (handler = i10.f25572a) == null) {
                    return;
                }
                handler.post(new A(i10, surface3, SystemClock.elapsedRealtime()));
                return;
            }
            return;
        }
        C1005x.b("setOutput() updating surface display");
        this.f25611C1 = surface;
        J j10 = this.f25652y1;
        o oVar = this.f25643p1;
        if (j10 == null) {
            oVar.g(surface);
        }
        this.f25614F1 = false;
        int i11 = this.f31655h;
        O3.o oVar2 = this.f14558p0;
        C1005x.b("setOutput() state: " + i11 + " codec: " + oVar2);
        if (oVar2 != null && this.f25652y1 == null) {
            O3.r rVar = this.f14565w0;
            rVar.getClass();
            if (!F0(rVar) || this.f25650w1) {
                j0();
                T();
            } else {
                Surface surfaceE0 = E0(rVar);
                if (surfaceE0 != null) {
                    C1005x.b("setOutputSurfaceV23() codec: " + oVar2 + " surface: " + surfaceE0);
                    oVar2.i(surfaceE0);
                } else {
                    if (Build.VERSION.SDK_INT < 35) {
                        throw new IllegalStateException();
                    }
                    oVar2.g();
                }
            }
        }
        if (surface != null) {
            W w10 = this.f25628T1;
            if (w10 != null) {
                i10.a(w10);
            }
        } else {
            this.f25628T1 = null;
            J j11 = this.f25652y1;
            if (j11 != null) {
                j11.o();
            }
        }
        if (i11 == 2) {
            J j12 = this.f25652y1;
            if (j12 != null) {
                j12.v(true);
            } else {
                oVar.c(true);
            }
        }
        I0();
    }

    @Override // O3.u
    public final float L(float f10, p509z3.r rVar, p509z3.r[] rVarArr) {
        O3.r rVar2;
        float fMax = -1.0f;
        for (p509z3.r rVar3 : rVarArr) {
            float f11 = rVar3.f86925z;
            if (f11 != -1.0f) {
                fMax = Math.max(fMax, f11);
            }
        }
        float f12 = fMax == -1.0f ? -1.0f : fMax * f10;
        if (this.f25621M1 == null || (rVar2 = this.f14565w0) == null) {
            return f12;
        }
        int i10 = rVar.f86922v;
        float f13 = -3.4028235E38f;
        if (rVar2.f14495i) {
            float f14 = rVar2.l;
            int i11 = rVar.w;
            if (f14 != -3.4028235E38f && rVar2.f14496j == i10 && rVar2.f14497k == i11) {
                f13 = f14;
            } else {
                float f15 = 1024.0f;
                if (!rVar2.g(i10, i11, 1024.0f)) {
                    f13 = 0.0f;
                    while (true) {
                        float f16 = f15 - f13;
                        if (Math.abs(f16) <= 5.0f) {
                            break;
                        }
                        float f17 = (f16 / 2.0f) + f13;
                        if (rVar2.g(i10, i11, f17)) {
                            f13 = f17;
                        } else {
                            f15 = f17;
                        }
                    }
                } else {
                    f13 = 1024.0f;
                }
                rVar2.l = f13;
                rVar2.f14496j = i10;
                rVar2.f14497k = i11;
            }
        }
        return f12 != -1.0f ? Math.max(f12, f13) : f13;
    }

    public final boolean L0(long j10, long j11, boolean z10, boolean z11) throws C1290k {
        if (this.f25652y1 != null && this.f25639l1) {
            j11 -= -this.f25634Z1;
        }
        if (j10 < -500000 && !z10) {
            R3.J j12 = this.f31656j;
            j12.getClass();
            int iSkipData = j12.skipData(j11 - this.l);
            if (iSkipData != 0) {
                this.f25622N1 = j11;
                PriorityQueue<Long> priorityQueue = this.f25648u1;
                if (z11) {
                    C1284e c1284e = this.f14533Z0;
                    int i10 = c1284e.f7037d + iSkipData;
                    c1284e.f7037d = i10;
                    c1284e.f7039f += this.f25620L1;
                    c1284e.f7037d = priorityQueue.size() + i10;
                } else {
                    this.f14533Z0.f7043j++;
                    O0(priorityQueue.size() + iSkipData, this.f25620L1);
                }
                if (I()) {
                    T();
                }
                J j13 = this.f25652y1;
                if (j13 != null) {
                    j13.q(false);
                }
                return true;
            }
        }
        return false;
    }

    @Override // O3.u
    public final ArrayList M(I.W w, p509z3.r rVar, boolean z10) throws O3.y.b {
        boolean z11 = this.f25630V1;
        Context context = this.f25638k1;
        List listC0 = C0(context, w, rVar, z10, z11);
        HashMap<O3.y.a, List<O3.r>> map = O3.y.f14585a;
        ArrayList arrayList = new ArrayList(listC0);
        Collections.sort(arrayList, new O3.x(new O3.w(context, rVar)));
        return arrayList;
    }

    public final boolean M0(O3.r rVar) {
        if (this.f25630V1 || A0(rVar.f14487a)) {
            return false;
        }
        return !rVar.f14492f || C2716j.a();
    }

    public final void N0(O3.o oVar, int i10) {
        Trace.beginSection("skipVideoBuffer");
        oVar.j(i10);
        Trace.endSection();
        this.f14533Z0.f7039f++;
    }

    public final void O0(int i10, int i11) {
        C1284e c1284e = this.f14533Z0;
        c1284e.f7041h += i10;
        int i12 = i10 + i11;
        c1284e.f7040g += i12;
        this.f25618J1 += i12;
        int i13 = this.f25619K1 + i12;
        this.f25619K1 = i13;
        c1284e.f7042i = Math.max(i13, c1284e.f7042i);
        int i14 = this.f25641n1;
        if (i14 <= 0 || this.f25618J1 < i14) {
            return;
        }
        H0();
    }

    /* JADX WARN: Code duplicated, block: B:67:0x013e  */
    /* JADX WARN: Instruction removed from duplicated block: B:67:0x013e, please report this as an issue */
    @Override // O3.u
    public final O3.o.a P(O3.r rVar, p509z3.r rVar2, MediaCrypto mediaCrypto, float f10) {
        int i10;
        d dVar;
        Point point;
        MediaCodecInfo.VideoCapabilities videoCapabilities;
        Point point2;
        byte b10;
        boolean z10;
        Pair<Integer, Integer> pairB;
        int iB0;
        String str = rVar.f14489c;
        p509z3.r[] rVarArr = this.f31657k;
        rVarArr.getClass();
        int iMax = rVar2.f86922v;
        int iD0 = D0(rVar, rVar2);
        int length = rVarArr.length;
        float f11 = rVar2.f86925z;
        int i11 = rVar2.f86922v;
        C7049l c7049l = rVar2.f86883E;
        int i12 = rVar2.w;
        if (length == 1) {
            if (iD0 != -1 && (iB0 = B0(rVar, rVar2)) != -1) {
                iD0 = Math.min((int) (iD0 * 1.5f), iB0);
            }
            dVar = new d(iMax, i12, iD0);
            c7049l = c7049l;
            i10 = i12;
        } else {
            int length2 = rVarArr.length;
            int iMax2 = i12;
            int i13 = 0;
            boolean z11 = false;
            while (i13 < length2) {
                p509z3.r rVar3 = rVarArr[i13];
                p509z3.r[] rVarArr2 = rVarArr;
                if (c7049l != null && rVar3.f86883E == null) {
                    z3.r.a aVarA = rVar3.a();
                    aVarA.f86929D = c7049l;
                    rVar3 = new p509z3.r(aVarA);
                }
                if (rVar.b(rVar2, rVar3).f7059d != 0) {
                    int i14 = rVar3.w;
                    int i15 = rVar3.f86922v;
                    b10 = -1;
                    z11 |= i15 == -1 || i14 == -1;
                    iMax = Math.max(iMax, i15);
                    iMax2 = Math.max(iMax2, i14);
                    iD0 = Math.max(iD0, D0(rVar, rVar3));
                } else {
                    b10 = -1;
                }
                length2 = length2;
                i13++;
                rVarArr = rVarArr2;
            }
            if (z11) {
                C1005x.g("Resolutions unknown. Codec max resolution: " + iMax + "x" + iMax2);
                boolean z12 = i12 > i11;
                int i16 = z12 ? i12 : i11;
                int i17 = z12 ? i11 : i12;
                boolean z13 = z12;
                float f12 = i17 / i16;
                int[] iArr = f25606d2;
                int i18 = 0;
                while (true) {
                    if (i18 < 9) {
                        int i19 = iArr[i18];
                        int i20 = i18;
                        int i21 = (int) (i19 * f12);
                        if (i19 > i16 && i21 > i17) {
                            if (z13) {
                                i19 = i21;
                            }
                            if (z13) {
                                i21 = i19;
                            }
                            int i22 = i16;
                            MediaCodecInfo.CodecCapabilities codecCapabilities = rVar.f14490d;
                            if (codecCapabilities == null || (videoCapabilities = codecCapabilities.getVideoCapabilities()) == null) {
                                point2 = null;
                            } else {
                                int widthAlignment = videoCapabilities.getWidthAlignment();
                                int heightAlignment = videoCapabilities.getHeightAlignment();
                                point2 = new Point(d0.g(i19, widthAlignment) * widthAlignment, d0.g(i21, heightAlignment) * heightAlignment);
                            }
                            if (point2 != null) {
                                point = point2;
                                i10 = i12;
                                if (rVar.g(point2.x, point2.y, f11)) {
                                }
                            } else {
                                i10 = i12;
                            }
                            i18 = i20 + 1;
                            i12 = i10;
                            i16 = i22;
                            c7049l = c7049l;
                            i17 = i17;
                        }
                        if (point != null) {
                            iMax = Math.max(iMax, point.x);
                            iMax2 = Math.max(iMax2, point.y);
                            z3.r.a aVarA2 = rVar2.a();
                            aVarA2.f86966u = iMax;
                            aVarA2.f86967v = iMax2;
                            iD0 = Math.max(iD0, B0(rVar, new p509z3.r(aVarA2)));
                            C1005x.g("Codec max resolution adjusted to: " + iMax + "x" + iMax2);
                        }
                    }
                    c7049l = c7049l;
                    i10 = i12;
                    point = null;
                    if (point != null) {
                        iMax = Math.max(iMax, point.x);
                        iMax2 = Math.max(iMax2, point.y);
                        z3.r.a aVarA3 = rVar2.a();
                        aVarA3.f86966u = iMax;
                        aVarA3.f86967v = iMax2;
                        iD0 = Math.max(iD0, B0(rVar, new p509z3.r(aVarA3)));
                        C1005x.g("Codec max resolution adjusted to: " + iMax + "x" + iMax2);
                    }
                }
            } else {
                c7049l = c7049l;
                i10 = i12;
            }
            dVar = new d(iMax, iMax2, iD0);
        }
        this.f25649v1 = dVar;
        int i23 = this.f25630V1 ? this.f25631W1 : 0;
        MediaFormat mediaFormat = new MediaFormat();
        mediaFormat.setString("mime", str);
        mediaFormat.setInteger("width", i11);
        mediaFormat.setInteger("height", i10);
        C3.A.b(mediaFormat, rVar2.f86918r);
        if (f11 != -1.0f) {
            mediaFormat.setFloat("frame-rate", f11);
        }
        C3.A.a(mediaFormat, "rotation-degrees", rVar2.f86879A);
        if (c7049l != null) {
            C7049l c7049l2 = c7049l;
            C3.A.a(mediaFormat, "color-transfer", c7049l2.f86779c);
            C3.A.a(mediaFormat, "color-standard", c7049l2.f86777a);
            C3.A.a(mediaFormat, "color-range", c7049l2.f86778b);
            byte[] bArr = c7049l2.f86780d;
            if (bArr != null) {
                mediaFormat.setByteBuffer("hdr-static-info", ByteBuffer.wrap(bArr));
            }
        }
        if (MimeTypes.VIDEO_DOLBY_VISION.equals(rVar2.f86915o) && (pairB = C0994l.b(rVar2)) != null) {
            C3.A.a(mediaFormat, "profile", ((Integer) pairB.first).intValue());
        }
        mediaFormat.setInteger("max-width", dVar.f25664a);
        mediaFormat.setInteger("max-height", dVar.f25665b);
        C3.A.a(mediaFormat, "max-input-size", dVar.f25666c);
        mediaFormat.setInteger("priority", 0);
        if (f10 != -1.0f) {
            mediaFormat.setFloat("operating-rate", f10);
        }
        if (this.f25642o1) {
            z10 = true;
            mediaFormat.setInteger("no-post-process", 1);
            mediaFormat.setInteger("auto-frc", 0);
        } else {
            z10 = true;
        }
        if (i23 != 0) {
            mediaFormat.setFeatureEnabled("tunneled-playback", z10);
            mediaFormat.setInteger("audio-session-id", i23);
        }
        if (Build.VERSION.SDK_INT >= 35) {
            mediaFormat.setInteger("importance", Math.max(0, -this.f25629U1));
        }
        z(mediaFormat);
        Surface surfaceE0 = E0(rVar);
        if (this.f25652y1 != null && !d0.J(this.f25638k1)) {
            mediaFormat.setInteger("allow-frame-drop", 0);
        }
        return new O3.o.a(rVar, mediaFormat, rVar2, surfaceE0, mediaCrypto, null);
    }

    public final void P0(InterfaceC1871v.b bVar) {
        M m10 = this.f31645M;
        if (m10.p()) {
            this.f25635a2 = com.google.android.exoplayer2.C.TIME_UNSET;
            return;
        }
        int iB = m10.b(bVar.f16825a);
        if (iB == -1) {
            this.f25635a2 = com.google.android.exoplayer2.C.TIME_UNSET;
        } else {
            this.f25635a2 = m10.f(iB, new M.b(), false).f86507d;
        }
    }

    @Override // O3.u
    @TargetApi(29)
    public final void Q(H3.f fVar) throws C1290k {
        if (this.f25651x1) {
            ByteBuffer byteBuffer = fVar.f6071g;
            byteBuffer.getClass();
            if (byteBuffer.remaining() >= 7) {
                byte b10 = byteBuffer.get();
                short s10 = byteBuffer.getShort();
                short s11 = byteBuffer.getShort();
                byte b11 = byteBuffer.get();
                byte b12 = byteBuffer.get();
                byteBuffer.position(0);
                if (b10 == -75 && s10 == 60 && s11 == 1 && b11 == 4) {
                    if (b12 == 0 || b12 == 1) {
                        byte[] bArr = new byte[byteBuffer.remaining()];
                        byteBuffer.get(bArr);
                        byteBuffer.position(0);
                        O3.o oVar = this.f14558p0;
                        oVar.getClass();
                        Bundle bundle = new Bundle();
                        bundle.putByteArray("hdr10-plus-info", bArr);
                        oVar.b(bundle);
                    }
                }
            }
        }
    }

    public final void Q0(long j10) {
        C1284e c1284e = this.f14533Z0;
        c1284e.f7044k += j10;
        c1284e.l++;
        this.f25624P1 += j10;
        this.f25625Q1++;
    }

    @Override // O3.u
    public final boolean V(p509z3.r rVar) throws C1290k {
        J j10 = this.f25652y1;
        if (j10 == null || j10.isInitialized()) {
            return true;
        }
        try {
            return this.f25652y1.u(rVar);
        } catch (J.c e10) {
            throw o(e10, rVar, false, 7000);
        }
    }

    @Override // O3.u
    public final void W(Exception exc) {
        C1005x.e("Video codec error", exc);
        I i10 = this.f25640m1;
        Handler handler = i10.f25572a;
        if (handler != null) {
            handler.post(new B(i10, 0, exc));
        }
    }

    @Override // O3.u
    public final void X(String str, final long j10, final long j11) {
        final String str2;
        MediaCodecInfo.CodecProfileLevel[] codecProfileLevelArr;
        C1005x.b("onCodecInitialized() name: " + str);
        final I i10 = this.f25640m1;
        Handler handler = i10.f25572a;
        if (handler != null) {
            str2 = str;
            handler.post(new Runnable() { // from class: X3.z
                @Override // java.lang.Runnable
                public final void run() {
                    I i11 = i10;
                    i11.getClass();
                    int i12 = d0.f1720a;
                    androidx.media3.exoplayer.c.this.f31743s.onVideoDecoderInitialized(str2, j10, j11);
                }
            });
        } else {
            str2 = str;
        }
        this.f25650w1 = A0(str2);
        O3.r rVar = this.f14565w0;
        rVar.getClass();
        boolean z10 = false;
        if (MimeTypes.VIDEO_VP9.equals(rVar.f14488b)) {
            MediaCodecInfo.CodecCapabilities codecCapabilities = rVar.f14490d;
            if (codecCapabilities == null || (codecProfileLevelArr = codecCapabilities.profileLevels) == null) {
                codecProfileLevelArr = new MediaCodecInfo.CodecProfileLevel[0];
            }
            for (MediaCodecInfo.CodecProfileLevel codecProfileLevel : codecProfileLevelArr) {
                if (codecProfileLevel.profile == 16384) {
                    z10 = true;
                    break;
                }
            }
        }
        this.f25651x1 = z10;
        I0();
    }

    @Override // O3.u
    public final void Y(C1280b c1280b) {
        I i10 = this.f25640m1;
        Handler handler = i10.f25572a;
        if (handler != null) {
            handler.post(new Cg.d(i10, 2, c1280b));
        }
    }

    @Override // O3.u
    public final void Z(final String str) {
        final I i10 = this.f25640m1;
        Handler handler = i10.f25572a;
        if (handler != null) {
            handler.post(new Runnable() { // from class: X3.C
                @Override // java.lang.Runnable
                public final void run() {
                    I i11 = i10;
                    i11.getClass();
                    int i12 = d0.f1720a;
                    androidx.media3.exoplayer.c.this.f31743s.b(str);
                }
            });
        }
    }

    @Override // O3.u
    public final C1285f a0(C1281b0 c1281b0) throws C1290k {
        final C1285f c1285fA0 = super.a0(c1281b0);
        C1005x.b("onInputFormatChanged " + c1285fA0);
        final p509z3.r rVar = (p509z3.r) c1281b0.f7018b;
        rVar.getClass();
        final I i10 = this.f25640m1;
        Handler handler = i10.f25572a;
        if (handler != null) {
            handler.post(new Runnable() { // from class: X3.G
                @Override // java.lang.Runnable
                public final void run() {
                    I i11 = i10;
                    i11.getClass();
                    int i12 = d0.f1720a;
                    androidx.media3.exoplayer.c cVar = androidx.media3.exoplayer.c.this;
                    cVar.getClass();
                    cVar.f31743s.h(rVar, c1285fA0);
                }
            });
        }
        p pVar = this.f25647t1;
        if (pVar != null) {
            pVar.b();
        }
        return c1285fA0;
    }

    @Override // O3.u
    public final void b0(p509z3.r rVar, MediaFormat mediaFormat) {
        int integer;
        int i10;
        O3.o oVar = this.f14558p0;
        if (oVar != null) {
            oVar.setVideoScalingMode(this.f25615G1);
        }
        if (this.f25630V1) {
            i10 = rVar.f86922v;
            integer = rVar.w;
        } else {
            mediaFormat.getClass();
            boolean z10 = mediaFormat.containsKey("crop-right") && mediaFormat.containsKey("crop-left") && mediaFormat.containsKey("crop-bottom") && mediaFormat.containsKey("crop-top");
            int integer2 = z10 ? (mediaFormat.getInteger("crop-right") - mediaFormat.getInteger("crop-left")) + 1 : mediaFormat.getInteger("width");
            integer = z10 ? (mediaFormat.getInteger("crop-bottom") - mediaFormat.getInteger("crop-top")) + 1 : mediaFormat.getInteger("height");
            i10 = integer2;
        }
        float f10 = rVar.f86880B;
        int i11 = rVar.f86879A;
        if (i11 == 90 || i11 == 270) {
            f10 = 1.0f / f10;
            int i12 = integer;
            integer = i10;
            i10 = i12;
        }
        this.f25627S1 = new W(f10, i10, integer);
        J j10 = this.f25652y1;
        if (j10 == null || !this.f25636b2) {
            this.f25643p1.f(rVar.f86925z);
        } else {
            z3.r.a aVarA = rVar.a();
            aVarA.f86966u = i10;
            aVarA.f86967v = integer;
            aVarA.f86926A = f10;
            p509z3.r rVar2 = new p509z3.r(aVarA);
            int i13 = this.f25609A1;
            List list = this.f25610B1;
            if (list == null) {
                Uf.E.b bVar = Uf.E.f22670b;
                list = l0.f22820e;
            }
            j10.k(rVar2, this.f14535a1.f14576b, i13, list);
            this.f25609A1 = 2;
        }
        this.f25636b2 = false;
    }

    @Override // androidx.media3.exoplayer.j
    public final void d() {
        J j10 = this.f25652y1;
        if (j10 == null) {
            o oVar = this.f25643p1;
            if (oVar.f25729e == 0) {
                oVar.f25729e = 1;
                return;
            }
            return;
        }
        int i10 = this.f25609A1;
        if (i10 == 0 || i10 == 1) {
            this.f25609A1 = 0;
        } else {
            j10.i();
        }
    }

    @Override // O3.u
    public final void d0(long j10) {
        super.d0(j10);
        if (this.f25630V1) {
            return;
        }
        this.f25620L1--;
    }

    @Override // O3.u
    public final void e0() {
        J j10 = this.f25652y1;
        if (j10 != null) {
            j10.f();
            if (this.f25634Z1 == com.google.android.exoplayer2.C.TIME_UNSET) {
                this.f25634Z1 = this.f14535a1.f14576b;
            }
            this.f25652y1.e(-this.f25634Z1);
        } else {
            this.f25643p1.e(2);
        }
        this.f25636b2 = true;
        I0();
    }

    @Override // O3.u
    public final void f0(H3.f fVar) throws C1290k {
        ByteBuffer byteBuffer;
        C2707a c2707a = this.f25645r1;
        if (c2707a != null) {
            O3.r rVar = this.f14565w0;
            rVar.getClass();
            if (rVar.f14488b.equals(MimeTypes.VIDEO_AV1) && fVar.e(1) && (byteBuffer = fVar.f6068d) != null) {
                int iPosition = byteBuffer.position();
                int iLimit = byteBuffer.limit();
                byteBuffer.limit(Math.min(iLimit, iPosition + 500));
                ByteBuffer byteBuffer2 = c2707a.f25576a;
                byteBuffer2.clear();
                byteBuffer2.put(byteBuffer);
                byteBuffer2.flip();
                byteBuffer.position(iPosition);
                byteBuffer.limit(iLimit);
            }
        }
        this.f25637c2 = 0;
        int iK = K(fVar);
        if ((Build.VERSION.SDK_INT < 34 || (iK & 32) == 0) && !this.f25630V1) {
            this.f25620L1++;
        }
    }

    @Override // androidx.media3.exoplayer.j, androidx.media3.exoplayer.k
    public final String getName() {
        return "MediaCodecVideoRenderer";
    }

    @Override // O3.u
    public final boolean h0(long j10, long j11, O3.o oVar, ByteBuffer byteBuffer, int i10, int i11, int i12, long j12, boolean z10, boolean z11, p509z3.r rVar) throws C1290k {
        int i13;
        oVar.getClass();
        long j13 = j12 - this.f14535a1.f14577c;
        int i14 = 0;
        while (true) {
            PriorityQueue<Long> priorityQueue = this.f25648u1;
            Long lPeek = priorityQueue.peek();
            if (lPeek == null || lPeek.longValue() >= j12) {
                break;
            }
            i14++;
            priorityQueue.poll();
        }
        O0(i14, 0);
        J j14 = this.f25652y1;
        if (j14 != null) {
            if (!z10 || z11) {
                return j14.r(j12, new a(oVar, i10, j13));
            }
            N0(oVar, i10);
            return true;
        }
        int iA = this.f25643p1.a(j12, j10, j11, this.f14535a1.f14576b, z10, z11, this.f25644q1);
        o.a aVar = this.f25644q1;
        p pVar = this.f25647t1;
        if (pVar != null && iA != 5 && iA != 4) {
            pVar.a(j12, aVar.f25739a);
        }
        if (iA == 0) {
            this.f31654g.getClass();
            long jNanoTime = System.nanoTime();
            n nVar = this.f25633Y1;
            if (nVar != null) {
                nVar.a(j13, jNanoTime, rVar, this.f14560r0);
            }
            J0(oVar, i10, jNanoTime);
            Q0(aVar.f25739a);
            return true;
        }
        if (iA == 1) {
            long j15 = aVar.f25740b;
            long j16 = aVar.f25739a;
            if (j15 == this.f25626R1) {
                N0(oVar, i10);
            } else {
                n nVar2 = this.f25633Y1;
                if (nVar2 != null) {
                    i13 = i10;
                    nVar2.a(j13, j15, rVar, this.f14560r0);
                } else {
                    i13 = i10;
                }
                J0(oVar, i13, j15);
            }
            Q0(j16);
            this.f25626R1 = j15;
            return true;
        }
        if (iA == 2) {
            Trace.beginSection("dropVideoBuffer");
            oVar.j(i10);
            Trace.endSection();
            O0(0, 1);
            Q0(aVar.f25739a);
            return true;
        }
        if (iA == 3) {
            N0(oVar, i10);
            Q0(aVar.f25739a);
            return true;
        }
        if (iA == 4 || iA == 5) {
            return false;
        }
        throw new IllegalStateException(String.valueOf(iA));
    }

    @Override // O3.u, androidx.media3.exoplayer.a, androidx.media3.exoplayer.i.b
    public final void handleMessage(int i10, Object obj) throws C1290k {
        if (i10 == 1) {
            C1005x.b("handleMessage() MSG_SET_VIDEO_OUTPUT");
            K0(obj);
            return;
        }
        if (i10 == 7) {
            C1005x.b("handleMessage() MSG_SET_VIDEO_FRAME_METADATA_LISTENER");
            obj.getClass();
            n nVar = (n) obj;
            this.f25633Y1 = nVar;
            J j10 = this.f25652y1;
            if (j10 != null) {
                j10.t(nVar);
                return;
            }
            return;
        }
        if (i10 == 10) {
            C1005x.b("handleMessage() MSG_SET_AUDIO_SESSION_ID");
            obj.getClass();
            int iIntValue = ((Integer) obj).intValue();
            if (this.f25631W1 != iIntValue) {
                this.f25631W1 = iIntValue;
                if (this.f25630V1) {
                    j0();
                    return;
                }
                return;
            }
            return;
        }
        if (i10 == 4) {
            obj.getClass();
            this.f25615G1 = ((Integer) obj).intValue();
            C1005x.b("handleMessage() MSG_SET_SCALING_MODE scalingMode: " + this.f25615G1);
            O3.o oVar = this.f14558p0;
            if (oVar != null) {
                oVar.setVideoScalingMode(this.f25615G1);
                return;
            }
            return;
        }
        if (i10 == 5) {
            C1005x.b("handleMessage() MSG_SET_CHANGE_FRAME_RATE_STRATEGY");
            obj.getClass();
            int iIntValue2 = ((Integer) obj).intValue();
            this.f25616H1 = iIntValue2;
            J j11 = this.f25652y1;
            if (j11 != null) {
                j11.n(iIntValue2);
                return;
            }
            q qVar = this.f25643p1.f25726b;
            if (qVar.f25754j == iIntValue2) {
                return;
            }
            qVar.f25754j = iIntValue2;
            qVar.d(true);
            return;
        }
        if (i10 == 13) {
            obj.getClass();
            List<Object> list = (List) obj;
            C1005x.b("handleMessage() MSG_SET_VIDEO_EFFECTS");
            if (list.equals(U.f86687a)) {
                J j12 = this.f25652y1;
                if (j12 == null || !j12.isInitialized()) {
                    return;
                }
                this.f25652y1.b();
                return;
            }
            this.f25610B1 = list;
            J j13 = this.f25652y1;
            if (j13 != null) {
                j13.g(list);
                return;
            }
            return;
        }
        if (i10 == 14) {
            obj.getClass();
            L l = (L) obj;
            C1005x.b("handleMessage() MSG_SET_VIDEO_OUTPUT_RESOLUTION");
            if (l.f1642a == 0 || l.f1643b == 0) {
                return;
            }
            this.f25613E1 = l;
            J j14 = this.f25652y1;
            if (j14 != null) {
                Surface surface = this.f25611C1;
                surface.getClass();
                j14.p(surface, l);
                return;
            }
            return;
        }
        switch (i10) {
            case 16:
                obj.getClass();
                this.f25629U1 = ((Integer) obj).intValue();
                O3.o oVar2 = this.f14558p0;
                if (oVar2 != null && Build.VERSION.SDK_INT >= 35) {
                    Bundle bundle = new Bundle();
                    bundle.putInt("importance", Math.max(0, -this.f25629U1));
                    oVar2.b(bundle);
                }
                break;
            case 17:
                Surface surface2 = this.f25611C1;
                K0(null);
                obj.getClass();
                ((C2715i) obj).handleMessage(1, surface2);
                break;
            case 18:
                boolean z10 = this.f25621M1 != null;
                z0 z0Var = (z0) obj;
                this.f25621M1 = z0Var;
                if (z10 != (z0Var != null)) {
                    x0(this.f14559q0);
                }
                break;
            default:
                super.handleMessage(i10, obj);
                break;
        }
    }

    @Override // androidx.media3.exoplayer.j
    public final boolean i(long j10) {
        if (this.f14521T0 == com.google.android.exoplayer2.C.TIME_UNSET || j10 < this.f25622N1) {
            return false;
        }
        long j11 = this.f14537b1;
        return j11 == com.google.android.exoplayer2.C.TIME_UNSET || j10 > j11;
    }

    @Override // androidx.media3.exoplayer.a, androidx.media3.exoplayer.j
    public final boolean isEnded() {
        if (!this.f14525V0) {
            return false;
        }
        J j10 = this.f25652y1;
        return j10 == null || j10.isEnded();
    }

    /* JADX WARN: Code duplicated, block: B:18:0x003d  */
    @Override // androidx.media3.exoplayer.j
    public final boolean isReady() {
        boolean zIsReady;
        boolean z10 = false;
        if (this.f14546g0 != null) {
            if (hasReadStreamToEnd()) {
                zIsReady = this.f31643H;
            } else {
                R3.J j10 = this.f31656j;
                j10.getClass();
                zIsReady = j10.isReady();
            }
            if (zIsReady) {
                z10 = true;
            } else {
                if (this.f14508G0 >= 0) {
                    z10 = true;
                } else if (this.f14506E0 != com.google.android.exoplayer2.C.TIME_UNSET) {
                    this.f31654g.getClass();
                    if (SystemClock.elapsedRealtime() < this.f14506E0) {
                        z10 = true;
                    }
                }
            }
        }
        J j11 = this.f25652y1;
        if (j11 != null) {
            return j11.h(z10);
        }
        if (z10 && (this.f14558p0 == null || this.f25630V1)) {
            return true;
        }
        return this.f25643p1.b(z10);
    }

    @Override // O3.u
    public final void k0() {
        J j10 = this.f25652y1;
        if (j10 != null) {
            j10.f();
        } else {
            long j11 = this.f14535a1.f14580f;
        }
    }

    @Override // O3.u, androidx.media3.exoplayer.j
    public final void l(float f10, float f11) throws C1290k {
        super.l(f10, f11);
        J j10 = this.f25652y1;
        if (j10 != null) {
            j10.j(f10);
        } else {
            this.f25643p1.h(f10);
        }
        p pVar = this.f25647t1;
        if (pVar != null) {
            pVar.c(f10);
        }
    }

    @Override // O3.u
    public final void m0() {
        super.m0();
        this.f25648u1.clear();
        this.f25620L1 = 0;
        this.f25637c2 = 0;
        this.f25623O1 = false;
        C2707a c2707a = this.f25645r1;
        if (c2707a != null) {
            c2707a.f25577b = null;
            ByteBuffer byteBuffer = c2707a.f25576a;
            byteBuffer.position(byteBuffer.limit());
        }
    }

    @Override // O3.u, androidx.media3.exoplayer.a
    public final void p() {
        C1284e c1284e;
        I i10 = this.f25640m1;
        C1005x.b("onDisabled()");
        this.f25628T1 = null;
        this.f25635a2 = com.google.android.exoplayer2.C.TIME_UNSET;
        I0();
        this.f25614F1 = false;
        this.f25632X1 = null;
        this.f25623O1 = true;
        try {
            super.p();
            c1284e = this.f14533Z0;
            i10.getClass();
            synchronized (c1284e) {
            }
        } finally {
            c1284e = this.f14533Z0;
            i10.getClass();
            synchronized (c1284e) {
                Handler handler = i10.f25572a;
                if (handler != null) {
                    handler.post(new H(i10, 0, c1284e));
                }
                i10.a(W.f86688d);
            }
        }
    }

    @Override // androidx.media3.exoplayer.a
    public final void q(boolean z10, boolean z11) throws C1290k {
        k.c cVar;
        this.f14533Z0 = new C1284e();
        w0 w0Var = this.f31651d;
        w0Var.getClass();
        boolean z12 = w0Var.f7178b;
        F3.m.y((z12 && this.f25631W1 == 0) ? false : true);
        if (this.f25630V1 != z12) {
            this.f25630V1 = z12;
            j0();
        }
        final C1284e c1284e = this.f14533Z0;
        final I i10 = this.f25640m1;
        Handler handler = i10.f25572a;
        if (handler != null) {
            handler.post(new Runnable() { // from class: X3.F
                @Override // java.lang.Runnable
                public final void run() {
                    I i11 = i10;
                    i11.getClass();
                    int i12 = d0.f1720a;
                    androidx.media3.exoplayer.c cVar2 = androidx.media3.exoplayer.c.this;
                    cVar2.getClass();
                    cVar2.f31743s.x(c1284e);
                }
            });
        }
        boolean z13 = this.f25653z1;
        o oVar = this.f25643p1;
        if (!z13) {
            if (this.f25610B1 != null && this.f25652y1 == null) {
                k.a aVar = new k.a(this.f25638k1, oVar);
                aVar.f25701d = true;
                long j10 = this.f25646s1;
                long j11 = com.google.android.exoplayer2.C.TIME_UNSET;
                if (j10 != com.google.android.exoplayer2.C.TIME_UNSET) {
                    j11 = -j10;
                }
                aVar.f25704g = j11;
                Q q2 = this.f31654g;
                q2.getClass();
                aVar.f25702e = q2;
                F3.m.y(!aVar.f25703f);
                if (aVar.f25700c == null) {
                    aVar.f25700c = new k.f();
                }
                k kVar = new k(aVar);
                aVar.f25703f = true;
                if (1 >= kVar.f25696s) {
                    kVar.f25696s = 1;
                }
                SparseArray<k.c> sparseArray = kVar.f25681c;
                if (d0.l(sparseArray, 0)) {
                    cVar = sparseArray.get(0);
                } else {
                    k.c cVar2 = kVar.new c(kVar.f25679a);
                    kVar.f25685g.add(cVar2);
                    sparseArray.put(0, cVar2);
                    cVar = cVar2;
                }
                this.f25652y1 = cVar;
            }
            this.f25653z1 = true;
        }
        J j12 = this.f25652y1;
        if (j12 == null) {
            Q q10 = this.f31654g;
            q10.getClass();
            oVar.l = q10;
            oVar.e(!z11 ? 1 : 0);
            return;
        }
        j12.s(new C2714h(this), Zf.h.INSTANCE);
        n nVar = this.f25633Y1;
        if (nVar != null) {
            this.f25652y1.t(nVar);
        }
        if (this.f25611C1 != null && !this.f25613E1.equals(L.f1641c)) {
            this.f25652y1.p(this.f25611C1, this.f25613E1);
        }
        this.f25652y1.n(this.f25616H1);
        this.f25652y1.j(this.f14556n0);
        List<Object> list = this.f25610B1;
        if (list != null) {
            this.f25652y1.g(list);
        }
        this.f25609A1 = !z11 ? 1 : 0;
        this.f14541d1 = true;
    }

    @Override // O3.u, androidx.media3.exoplayer.a
    public final void r(long j10, boolean z10, boolean z11) throws C1290k {
        J j11 = this.f25652y1;
        if (j11 != null && !z10) {
            j11.q(true);
        }
        if (z11) {
            this.f25622N1 = j10;
        }
        super.r(j10, z10, z11);
        J j12 = this.f25652y1;
        o oVar = this.f25643p1;
        if (j12 == null) {
            oVar.f25726b.b();
            oVar.f25732h = com.google.android.exoplayer2.C.TIME_UNSET;
            oVar.f25730f = com.google.android.exoplayer2.C.TIME_UNSET;
            oVar.f25729e = Math.min(oVar.f25729e, 1);
            oVar.f25733i = com.google.android.exoplayer2.C.TIME_UNSET;
            oVar.f25737n = false;
        }
        p pVar = this.f25647t1;
        if (pVar != null) {
            pVar.b();
        }
        if (z10) {
            J j13 = this.f25652y1;
            if (j13 != null) {
                j13.v(false);
            } else {
                oVar.c(false);
            }
        }
        I0();
        this.f25619K1 = 0;
    }

    /* JADX WARN: Code duplicated, block: B:20:0x003b  */
    /* JADX WARN: Code duplicated, block: B:90:0x013a A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:91:0x013c  */
    /* JADX WARN: Code duplicated, block: B:92:0x0144  */
    @Override // O3.u
    public final boolean r0(H3.f fVar) {
        boolean z10;
        ByteBuffer byteBuffer;
        int iLimit;
        D3.h.d dVar;
        D3.h.a aVar;
        boolean z11 = false;
        if (!G0(fVar)) {
            long j10 = fVar.f6070f;
            boolean z12 = j10 < this.f31658x;
            p pVar = this.f25647t1;
            if (pVar != null) {
                long j11 = pVar.f25741a;
                long j12 = j11 == com.google.android.exoplayer2.C.TIME_UNSET ? -9223372036854775807L : (long) (((j10 - j11) * pVar.f25743c) + pVar.f25742b);
                if (j12 == com.google.android.exoplayer2.C.TIME_UNSET || j12 >= this.f25646s1) {
                    z10 = false;
                } else {
                    z10 = true;
                }
            } else {
                z10 = false;
            }
            if ((z12 || z10) && !fVar.e(268435456)) {
                if (!fVar.e(67108864)) {
                    C2707a c2707a = this.f25645r1;
                    if (c2707a != null) {
                        O3.r rVar = this.f14565w0;
                        rVar.getClass();
                        if (rVar.f14488b.equals(MimeTypes.VIDEO_AV1) && (byteBuffer = fVar.f6068d) != null) {
                            boolean z13 = z12 || this.f25637c2 <= 0;
                            ByteBuffer byteBufferAsReadOnlyBuffer = byteBuffer.asReadOnlyBuffer();
                            byteBufferAsReadOnlyBuffer.flip();
                            ByteBuffer byteBuffer2 = c2707a.f25576a;
                            if (byteBuffer2.hasRemaining()) {
                                c2707a.a(D3.h.a(byteBuffer2));
                                byteBuffer2.position(byteBuffer2.limit());
                            }
                            ArrayList arrayListA = D3.h.a(byteBufferAsReadOnlyBuffer);
                            c2707a.a(arrayListA);
                            int size = arrayListA.size() - 1;
                            int i10 = 0;
                            while (size >= 0) {
                                D3.h.c cVar = (D3.h.c) arrayListA.get(size);
                                int i11 = cVar.f2624a;
                                if (i11 != 2 && i11 != 15) {
                                    if ((i11 == 3 && !z13) || ((i11 != 6 && i11 != 3) || (dVar = c2707a.f25577b) == null)) {
                                        break;
                                    }
                                    try {
                                        aVar = new D3.h.a(dVar, cVar);
                                    } catch (D3.h.b unused) {
                                        aVar = null;
                                    }
                                    if (aVar == null || aVar.f2623a) {
                                        break;
                                    }
                                }
                                if (((D3.h.c) arrayListA.get(size)).f2624a == 6 || ((D3.h.c) arrayListA.get(size)).f2624a == 3) {
                                    i10++;
                                }
                                size--;
                            }
                            if (i10 > 1 || size + 1 >= 8) {
                                iLimit = byteBufferAsReadOnlyBuffer.limit();
                            } else {
                                iLimit = size >= 0 ? ((D3.h.c) arrayListA.get(size)).f2625b.limit() : byteBufferAsReadOnlyBuffer.position();
                            }
                            if (iLimit == 0) {
                                fVar.g();
                            } else if (iLimit != byteBufferAsReadOnlyBuffer.limit()) {
                                d dVar2 = this.f25649v1;
                                dVar2.getClass();
                                if (dVar2.f25666c + iLimit < byteBufferAsReadOnlyBuffer.capacity() && !fVar.e(com.google.android.exoplayer2.C.BUFFER_FLAG_ENCRYPTED)) {
                                    ByteBuffer byteBuffer3 = fVar.f6068d;
                                    byteBuffer3.getClass();
                                    byteBuffer3.position(iLimit);
                                }
                            }
                        }
                    }
                    if (z11) {
                        if (z12) {
                            this.f14533Z0.f7037d++;
                        } else {
                            this.f25648u1.add(Long.valueOf(fVar.f6070f));
                            this.f25637c2++;
                        }
                    }
                    return z11;
                }
                fVar.g();
                z11 = true;
                if (z11) {
                    if (z12) {
                        this.f14533Z0.f7037d++;
                    } else {
                        this.f25648u1.add(Long.valueOf(fVar.f6070f));
                        this.f25637c2++;
                    }
                }
                return z11;
            }
        }
        return false;
    }

    @Override // O3.u, androidx.media3.exoplayer.j
    public final void render(long j10, long j11) throws C1290k {
        if (this.f25652y1 != null) {
            try {
                C1005x.b("render() positionUs: " + j10 + " elapsedRealtimeUs: " + j11);
                this.f25652y1.render(j10, j11);
            } catch (J.c e10) {
                throw o(e10, e10.f25575a, false, 7001);
            }
        }
        super.render(j10, j11);
    }

    @Override // androidx.media3.exoplayer.a
    public final void s() {
        C1005x.b("onRelease()");
        J j10 = this.f25652y1;
        if (j10 == null || !this.f25639l1) {
            return;
        }
        j10.release();
    }

    /* JADX WARN: Code duplicated, block: B:8:0x0027  */
    @Override // O3.u
    public final boolean s0() {
        boolean z10;
        p509z3.r rVar = this.f14559q0;
        long j10 = this.f25635a2;
        if (j10 != com.google.android.exoplayer2.C.TIME_UNSET) {
            if (this.f14545f1 + 1 + j10 > Long.MAX_VALUE - (this.f14535a1.f14577c + j10)) {
                z10 = true;
            } else {
                z10 = false;
            }
        } else {
            z10 = true;
        }
        return this.f25621M1 == null || this.f25623O1 || this.f25630V1 || (rVar != null && rVar.f86917q > 0) || z10 || this.f14535a1.f14580f != com.google.android.exoplayer2.C.TIME_UNSET;
    }

    @Override // androidx.media3.exoplayer.a
    public final void t() {
        C1005x.b("onReset()");
        try {
            C1005x.b("onReset()");
            try {
                this.f14511J0 = false;
                l0();
                j0();
                q0(null);
                this.f25653z1 = false;
                this.f25634Z1 = com.google.android.exoplayer2.C.TIME_UNSET;
                C2716j c2716j = this.f25612D1;
                if (c2716j != null) {
                    c2716j.release();
                    this.f25612D1 = null;
                }
            } catch (Throwable th2) {
                q0(null);
                throw th2;
            }
        } catch (Throwable th3) {
            this.f25653z1 = false;
            this.f25634Z1 = com.google.android.exoplayer2.C.TIME_UNSET;
            C2716j c2716j2 = this.f25612D1;
            if (c2716j2 != null) {
                c2716j2.release();
                this.f25612D1 = null;
            }
            throw th3;
        }
    }

    @Override // O3.u
    public final boolean t0(O3.r rVar) {
        return F0(rVar);
    }

    @Override // androidx.media3.exoplayer.a
    public final void u() {
        C1005x.b("onStarted()");
        this.f25618J1 = 0;
        this.f31654g.getClass();
        this.f25617I1 = SystemClock.elapsedRealtime();
        this.f25624P1 = 0L;
        this.f25625Q1 = 0;
        J j10 = this.f25652y1;
        if (j10 != null) {
            j10.m();
        } else {
            this.f25643p1.d();
        }
    }

    @Override // O3.u
    public final boolean u0() {
        O3.r rVar = this.f14565w0;
        if (this.f25652y1 != null && rVar != null) {
            String str = rVar.f14487a;
            if (str.equals("c2.mtk.avc.decoder") || str.equals("c2.mtk.hevc.decoder")) {
                return true;
            }
        }
        return super.u0();
    }

    @Override // androidx.media3.exoplayer.a
    public final void v() {
        C1005x.b("onStopped()");
        H0();
        final int i10 = this.f25625Q1;
        if (i10 != 0) {
            final long j10 = this.f25624P1;
            final I i11 = this.f25640m1;
            Handler handler = i11.f25572a;
            if (handler != null) {
                handler.post(new Runnable() { // from class: X3.E
                    @Override // java.lang.Runnable
                    public final void run() {
                        I i12 = i11;
                        i12.getClass();
                        int i13 = d0.f1720a;
                        androidx.media3.exoplayer.c.this.f31743s.w(i10, j10);
                    }
                });
            }
            this.f25624P1 = 0L;
            this.f25625Q1 = 0;
        }
        J j11 = this.f25652y1;
        if (j11 != null) {
            j11.l();
        } else {
            o oVar = this.f25643p1;
            oVar.f25728d = false;
            oVar.f25733i = com.google.android.exoplayer2.C.TIME_UNSET;
            q qVar = oVar.f25726b;
            qVar.f25748d = false;
            q.a aVar = qVar.f25747c;
            if (aVar != null) {
                aVar.b();
            }
            qVar.a();
        }
        p pVar = this.f25647t1;
        if (pVar != null) {
            pVar.b();
        }
    }

    @Override // O3.u, androidx.media3.exoplayer.a
    public final void w(p509z3.r[] rVarArr, long j10, long j11, InterfaceC1871v.b bVar) throws C1290k {
        super.w(rVarArr, j10, j11, bVar);
        P0(bVar);
        p pVar = this.f25647t1;
        if (pVar != null) {
            pVar.b();
        }
    }

    @Override // O3.u
    public final int w0(I.W w, p509z3.r rVar) throws O3.y.b {
        boolean z10;
        int i10 = 0;
        if (!p509z3.A.m(rVar.f86915o)) {
            return androidx.media3.exoplayer.k.e(0, 0, 0, 0);
        }
        boolean z11 = rVar.f86919s != null;
        Context context = this.f25638k1;
        List listC0 = C0(context, w, rVar, z11, false);
        if (z11 && listC0.isEmpty()) {
            listC0 = C0(context, w, rVar, false, false);
        }
        if (listC0.isEmpty()) {
            return androidx.media3.exoplayer.k.e(1, 0, 0, 0);
        }
        int i11 = rVar.f86894P;
        if (i11 != 0 && i11 != 2) {
            return androidx.media3.exoplayer.k.e(2, 0, 0, 0);
        }
        O3.r rVar2 = (O3.r) listC0.get(0);
        boolean zE = rVar2.e(context, rVar);
        if (!zE) {
            int i12 = 1;
            while (true) {
                if (i12 >= listC0.size()) {
                    z10 = true;
                    break;
                }
                O3.r rVar3 = (O3.r) listC0.get(i12);
                if (rVar3.e(context, rVar)) {
                    zE = true;
                    z10 = false;
                    rVar2 = rVar3;
                    break;
                }
                i12++;
            }
        } else {
            z10 = true;
            break;
        }
        int i13 = zE ? 4 : 3;
        int i14 = rVar2.f(rVar) ? 16 : 8;
        int i15 = rVar2.f14493g ? 64 : 0;
        int i16 = z10 ? 128 : 0;
        if (MimeTypes.VIDEO_DOLBY_VISION.equals(rVar.f86915o) && !b.a(context)) {
            i16 = 256;
        }
        if (zE) {
            List listC1 = C0(context, w, rVar, z11, true);
            if (!listC1.isEmpty()) {
                HashMap<O3.y.a, List<O3.r>> map = O3.y.f14585a;
                ArrayList arrayList = new ArrayList(listC1);
                Collections.sort(arrayList, new O3.x(new O3.w(context, rVar)));
                O3.r rVar4 = (O3.r) arrayList.get(0);
                if (rVar4.e(context, rVar) && rVar4.f(rVar)) {
                    i10 = 32;
                }
            }
        }
        return i13 | i14 | i10 | i15 | i16;
    }

    @Override // androidx.media3.exoplayer.a
    public final void x() {
        InterfaceC1871v.b bVar = this.f31646Q;
        if (bVar != null) {
            P0(bVar);
        }
    }
}
