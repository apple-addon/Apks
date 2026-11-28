package p481X3;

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
import androidx.media3.exoplayer.C9200c;
import androidx.media3.exoplayer.InterfaceC9235k;
import com.apple.android.mediaservices.javanative.common.CFTypes;
import com.apple.android.music.replayinapp.ReplayShareViewModel;
import com.google.android.exoplayer2.C16311C;
import com.google.android.exoplayer2.util.MimeTypes;
import com.google.firebase.messaging.Constants;
import java.nio.ByteBuffer;
import java.util.ArrayList;
import java.util.Collections;
import java.util.HashMap;
import java.util.List;
import java.util.PriorityQueue;
import p047C3.C0487A;
import p047C3.C0498L;
import p047C3.C0503Q;
import p047C3.C0519d0;
import p047C3.C0534l;
import p047C3.C0550x;
import p047C3.RunnableC0543q;
import p060Cg.RunnableC0641d;
import p069D3.C0780h;
import p112F3.C1255m;
import p154H3.C1890f;
import p170I.C2084W;
import p174I3.C2208b;
import p174I3.C2209b0;
import p174I3.C2214e;
import p174I3.C2216f;
import p174I3.C2226k;
import p174I3.C2251w0;
import p174I3.C2257z0;
import p297O3.AbstractC4338u;
import p297O3.C4326i;
import p297O3.C4334q;
import p297O3.C4335r;
import p297O3.C4340w;
import p297O3.C4341x;
import p297O3.C4342y;
import p297O3.InterfaceC4332o;
import p360R3.InterfaceC4966J;
import p360R3.InterfaceC4999v;
import p434Uf.AbstractC6765E;
import p434Uf.C6809l0;
import p481X3.C7644k.c;
import p533Zf.EnumC8288h;
import p987z3.AbstractC25712M;
import p987z3.C25700A;
import p987z3.C25721W;
import p987z3.C25733l;
import p987z3.C25739r;
import p987z3.InterfaceC25719U;

/* JADX INFO: renamed from: X3.i */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final class C7642i extends AbstractC4338u {

    /* JADX INFO: renamed from: d2 */
    public static final int[] f25951d2 = {ReplayShareViewModel.SHARE_ASSET_HEIGHT, 1600, 1440, CFTypes.kCFStringEncodingWindowsLatin1, 960, 854, 640, 540, 480};

    /* JADX INFO: renamed from: e2 */
    public static boolean f25952e2;

    /* JADX INFO: renamed from: f2 */
    public static boolean f25953f2;

    /* JADX INFO: renamed from: A1 */
    public int f25954A1;

    /* JADX INFO: renamed from: B1 */
    public List<Object> f25955B1;

    /* JADX INFO: renamed from: C1 */
    public Surface f25956C1;

    /* JADX INFO: renamed from: D1 */
    public C7643j f25957D1;

    /* JADX INFO: renamed from: E1 */
    public C0498L f25958E1;

    /* JADX INFO: renamed from: F1 */
    public boolean f25959F1;

    /* JADX INFO: renamed from: G1 */
    public int f25960G1;

    /* JADX INFO: renamed from: H1 */
    public int f25961H1;

    /* JADX INFO: renamed from: I1 */
    public long f25962I1;

    /* JADX INFO: renamed from: J1 */
    public int f25963J1;

    /* JADX INFO: renamed from: K1 */
    public int f25964K1;

    /* JADX INFO: renamed from: L1 */
    public int f25965L1;

    /* JADX INFO: renamed from: M1 */
    public C2257z0 f25966M1;

    /* JADX INFO: renamed from: N1 */
    public long f25967N1;

    /* JADX INFO: renamed from: O1 */
    public boolean f25968O1;

    /* JADX INFO: renamed from: P1 */
    public long f25969P1;

    /* JADX INFO: renamed from: Q1 */
    public int f25970Q1;

    /* JADX INFO: renamed from: R1 */
    public long f25971R1;

    /* JADX INFO: renamed from: S1 */
    public C25721W f25972S1;

    /* JADX INFO: renamed from: T1 */
    public C25721W f25973T1;

    /* JADX INFO: renamed from: U1 */
    public int f25974U1;

    /* JADX INFO: renamed from: V1 */
    public boolean f25975V1;

    /* JADX INFO: renamed from: W1 */
    public int f25976W1;

    /* JADX INFO: renamed from: X1 */
    public e f25977X1;

    /* JADX INFO: renamed from: Y1 */
    public InterfaceC7647n f25978Y1;

    /* JADX INFO: renamed from: Z1 */
    public long f25979Z1;

    /* JADX INFO: renamed from: a2 */
    public long f25980a2;

    /* JADX INFO: renamed from: b2 */
    public boolean f25981b2;

    /* JADX INFO: renamed from: c2 */
    public int f25982c2;

    /* JADX INFO: renamed from: k1 */
    public final Context f25983k1;

    /* JADX INFO: renamed from: l1 */
    public final boolean f25984l1;

    /* JADX INFO: renamed from: m1 */
    public final C7632I f25985m1;

    /* JADX INFO: renamed from: n1 */
    public final int f25986n1;

    /* JADX INFO: renamed from: o1 */
    public final boolean f25987o1;

    /* JADX INFO: renamed from: p1 */
    public final C7648o f25988p1;

    /* JADX INFO: renamed from: q1 */
    public final C7648o.a f25989q1;

    /* JADX INFO: renamed from: r1 */
    public final C7634a f25990r1;

    /* JADX INFO: renamed from: s1 */
    public final long f25991s1;

    /* JADX INFO: renamed from: t1 */
    public final C7649p f25992t1;

    /* JADX INFO: renamed from: u1 */
    public final PriorityQueue<Long> f25993u1;

    /* JADX INFO: renamed from: v1 */
    public d f25994v1;

    /* JADX INFO: renamed from: w1 */
    public boolean f25995w1;

    /* JADX INFO: renamed from: x1 */
    public boolean f25996x1;

    /* JADX INFO: renamed from: y1 */
    public InterfaceC7633J f25997y1;

    /* JADX INFO: renamed from: z1 */
    public boolean f25998z1;

    /* JADX INFO: renamed from: X3.i$a */
    /* JADX INFO: compiled from: MusicApp */
    public class a implements InterfaceC7633J.b {

        /* JADX INFO: renamed from: a */
        public final /* synthetic */ InterfaceC4332o f25999a;

        /* JADX INFO: renamed from: b */
        public final /* synthetic */ int f26000b;

        public a(InterfaceC4332o interfaceC4332o, int i10, long j10) {
            this.f25999a = interfaceC4332o;
            this.f26000b = i10;
        }

        @Override // p481X3.InterfaceC7633J.b
        /* JADX INFO: renamed from: a */
        public final void mo10135a(long j10) {
            C7642i.this.m10150J0(this.f25999a, this.f26000b, j10);
        }

        @Override // p481X3.InterfaceC7633J.b
        /* JADX INFO: renamed from: b */
        public final void mo10136b() {
            C7642i c7642i = C7642i.this;
            c7642i.getClass();
            Trace.beginSection("dropVideoBuffer");
            this.f25999a.mo6566j(this.f26000b);
            Trace.endSection();
            c7642i.m10155O0(0, 1);
        }
    }

    /* JADX INFO: renamed from: X3.i$b */
    /* JADX INFO: compiled from: MusicApp */
    public static final class b {
        /* JADX INFO: renamed from: a */
        public static boolean m10161a(Context context) {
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

        /* JADX INFO: renamed from: a */
        public final Context f26002a;

        /* JADX INFO: renamed from: b */
        public boolean f26003b;

        /* JADX INFO: renamed from: c */
        public InterfaceC4332o.b f26004c;

        /* JADX INFO: renamed from: d */
        public long f26005d;

        /* JADX INFO: renamed from: e */
        public Handler f26006e;

        /* JADX INFO: renamed from: f */
        public C9200c.b f26007f;

        /* JADX INFO: renamed from: g */
        public int f26008g;

        public c(Context context) {
            this.f26002a = context;
            this.f26004c = new C4326i(context);
        }
    }

    /* JADX INFO: renamed from: X3.i$d */
    /* JADX INFO: compiled from: MusicApp */
    public static final class d {

        /* JADX INFO: renamed from: a */
        public final int f26009a;

        /* JADX INFO: renamed from: b */
        public final int f26010b;

        /* JADX INFO: renamed from: c */
        public final int f26011c;

        public d(int i10, int i11, int i12) {
            this.f26009a = i10;
            this.f26010b = i11;
            this.f26011c = i12;
        }
    }

    /* JADX INFO: renamed from: X3.i$e */
    /* JADX INFO: compiled from: MusicApp */
    public final class e implements Handler.Callback {
        public e(InterfaceC4332o interfaceC4332o) {
            interfaceC4332o.mo6573q(this, C0519d0.m1002p(this));
        }

        /* JADX INFO: renamed from: a */
        public final void m10162a(long j10) {
            Surface surface;
            C7642i c7642i = C7642i.this;
            if (this != c7642i.f25977X1 || c7642i.f14744p0 == null) {
                return;
            }
            if (j10 == Long.MAX_VALUE) {
                c7642i.f14715X0 = true;
                return;
            }
            try {
                c7642i.m6644z0(j10);
                C25721W c25721w = c7642i.f25972S1;
                boolean zEquals = c25721w.equals(C25721W.f88614d);
                C7632I c7632i = c7642i.f25985m1;
                if (!zEquals && !c25721w.equals(c7642i.f25973T1)) {
                    c7642i.f25973T1 = c25721w;
                    c7632i.m10111a(c25721w);
                }
                c7642i.f14719Z0.f7107e++;
                C7648o c7648o = c7642i.f25988p1;
                boolean z10 = c7648o.f26075e != 3;
                c7648o.f26075e = 3;
                c7648o.f26082l.getClass();
                c7648o.f26077g = C0519d0.m969N(SystemClock.elapsedRealtime());
                if (z10 && (surface = c7642i.f25956C1) != null) {
                    Handler handler = c7632i.f25917a;
                    if (handler != null) {
                        handler.post(new RunnableC7624A(c7632i, surface, SystemClock.elapsedRealtime()));
                    }
                    c7642i.f25959F1 = true;
                }
                c7642i.mo6624d0(j10);
            } catch (C2226k e10) {
                c7642i.f14717Y0 = e10;
            }
        }

        @Override // android.os.Handler.Callback
        public final boolean handleMessage(Message message) {
            if (message.what != 0) {
                return false;
            }
            int i10 = message.arg1;
            int i11 = message.arg2;
            int i12 = C0519d0.f1713a;
            m10162a(((((long) i10) & 4294967295L) << 32) | (4294967295L & ((long) i11)));
            return true;
        }
    }

    public C7642i(c cVar) {
        super(cVar.f26002a.getApplicationContext(), 2, cVar.f26004c, 30.0f);
        Context applicationContext = cVar.f26002a.getApplicationContext();
        this.f25983k1 = applicationContext;
        this.f25986n1 = cVar.f26008g;
        this.f25997y1 = null;
        this.f25985m1 = new C7632I(cVar.f26006e, cVar.f26007f);
        this.f25984l1 = this.f25997y1 == null;
        this.f25988p1 = new C7648o(applicationContext, this, cVar.f26005d);
        this.f25989q1 = new C7648o.a();
        this.f25987o1 = "NVIDIA".equals(Build.MANUFACTURER);
        this.f25958E1 = C0498L.f1634c;
        this.f25960G1 = 1;
        this.f25961H1 = 0;
        this.f25972S1 = C25721W.f88614d;
        this.f25976W1 = 0;
        this.f25973T1 = null;
        this.f25974U1 = -1000;
        this.f25979Z1 = C16311C.TIME_UNSET;
        this.f25980a2 = C16311C.TIME_UNSET;
        this.f25990r1 = new C7634a();
        this.f25993u1 = new PriorityQueue<>();
        this.f25991s1 = -15000L;
        this.f25992t1 = new C7649p();
        this.f25966M1 = null;
    }

    /* JADX INFO: renamed from: A0 */
    public static boolean m10141A0(String str) {
        boolean z10 = false;
        if (str.startsWith("OMX.google")) {
            return false;
        }
        synchronized (C7642i.class) {
            try {
                if (!f25952e2) {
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
                    f25953f2 = z10;
                    f25952e2 = true;
                }
            } catch (Throwable th2) {
                throw th2;
            }
        }
        return f25953f2;
    }

    /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
    /* JADX WARN: Code duplicated, block: B:20:0x0041  */
    /* JADX INFO: renamed from: B0 */
    public static int m10142B0(C4335r c4335r, C25739r c25739r) {
        int i10;
        byte b10 = 2;
        int i11 = c25739r.f88854v;
        if (i11 != -1 && (i10 = c25739r.f88855w) != -1) {
            String str = c25739r.f88847o;
            str.getClass();
            if (MimeTypes.VIDEO_DOLBY_VISION.equals(str)) {
                Pair<Integer, Integer> pairM1032b = C0534l.m1032b(c25739r);
                if (pairM1032b == null) {
                    str = MimeTypes.VIDEO_H265;
                } else {
                    int iIntValue = ((Integer) pairM1032b.first).intValue();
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
                    if (!"BRAVIA 4K 2015".equals(str2) && (!"Amazon".equals(Build.MANUFACTURER) || (!"KFSOWI".equals(str2) && (!"AFTS".equals(str2) || !c4335r.f14677f)))) {
                        return ((C0519d0.m993g(i10, 16) * C0519d0.m993g(i11, 16)) * 768) / 4;
                    }
                    break;
                case 6:
                    return ((i11 * i10) * 3) / 8;
            }
        }
        return -1;
    }

    /* JADX INFO: renamed from: C0 */
    public static List m10143C0(Context context, C2084W c2084w, C25739r c25739r, boolean z10, boolean z11) throws C4342y.b {
        List listM6649e;
        String str = c25739r.f88847o;
        if (str == null) {
            return C6809l0.f23112e;
        }
        if (MimeTypes.VIDEO_DOLBY_VISION.equals(str) && !b.m10161a(context)) {
            String strM6647c = C4342y.m6647c(c25739r);
            if (strM6647c == null) {
                listM6649e = C6809l0.f23112e;
            } else {
                c2084w.getClass();
                listM6649e = C4342y.m6649e(strM6647c, z10, z11);
            }
            if (!listM6649e.isEmpty()) {
                return listM6649e;
            }
        }
        return C4342y.m6651g(c2084w, c25739r, z10, z11);
    }

    /* JADX INFO: renamed from: D0 */
    public static int m10144D0(C4335r c4335r, C25739r c25739r) {
        if (c25739r.f88848p == -1) {
            return m10142B0(c4335r, c25739r);
        }
        List<byte[]> list = c25739r.f88850r;
        int size = list.size();
        int length = 0;
        for (int i10 = 0; i10 < size; i10++) {
            length += list.get(i10).length;
        }
        return c25739r.f88848p + length;
    }

    @Override // p297O3.AbstractC4338u
    /* JADX INFO: renamed from: B */
    public final C2216f mo4982B(C4335r c4335r, C25739r c25739r, C25739r c25739r2, boolean z10) {
        int i10;
        C2216f c2216fM6600b = c4335r.m6600b(c25739r, c25739r2);
        d dVar = this.f25994v1;
        dVar.getClass();
        int i11 = c25739r2.f88854v;
        int i12 = dVar.f26009a;
        int i13 = c2216fM6600b.f7130e;
        if (i11 > i12 || c25739r2.f88855w > dVar.f26010b) {
            i13 |= 256;
        }
        if (m10144D0(c4335r, c25739r2) > dVar.f26011c) {
            i13 |= 64;
        }
        if (this.f25961H1 != Integer.MIN_VALUE && (i10 = Build.VERSION.SDK_INT) < 31 && (i10 != 30 || Build.MODEL.startsWith("MiTV"))) {
            float f10 = c25739r.f88858z;
            if (f10 != -1.0f) {
                float f11 = c25739r2.f88858z;
                if (f11 != -1.0f && (!c4335r.f14677f || !z10)) {
                    float fMax = Math.max(f11, f10) / Math.min(f11, f10);
                    if (Math.abs(fMax - Math.round(fMax)) > 0.01f) {
                        i13 |= C16311C.DEFAULT_BUFFER_SEGMENT_SIZE;
                    }
                }
            }
        }
        int i14 = i13;
        return new C2216f(c4335r.f14672a, c25739r, c25739r2, i14 != 0 ? 0 : c2216fM6600b.f7129d, i14);
    }

    @Override // p297O3.AbstractC4338u
    /* JADX INFO: renamed from: C */
    public final C4334q mo6609C(IllegalStateException illegalStateException, C4335r c4335r) {
        Surface surface = this.f25956C1;
        C7640g c7640g = new C7640g(illegalStateException, c4335r);
        System.identityHashCode(surface);
        if (surface != null) {
            surface.isValid();
        }
        return c7640g;
    }

    /* JADX WARN: Code duplicated, block: B:32:0x0054  */
    /* JADX WARN: Code duplicated, block: B:33:0x0057  */
    /* JADX WARN: Code duplicated, block: B:50:0x008e  */
    /* JADX WARN: Code duplicated, block: B:53:0x0099  */
    /* JADX WARN: Code duplicated, block: B:55:0x009d  */
    /* JADX WARN: Code duplicated, block: B:56:0x00a5  */
    /* JADX WARN: Code duplicated, block: B:57:0x00a6  */
    /* JADX WARN: Code duplicated, block: B:62:0x006e A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /* JADX INFO: renamed from: E0 */
    public final Surface m10145E0(C4335r c4335r) {
        boolean z10;
        C7643j.a aVar;
        int i10;
        RuntimeException runtimeException;
        Error error;
        InterfaceC7633J interfaceC7633J = this.f25997y1;
        if (interfaceC7633J != null) {
            return interfaceC7633J.mo10113c();
        }
        Surface surface = this.f25956C1;
        if (surface != null) {
            return surface;
        }
        if (Build.VERSION.SDK_INT >= 35 && c4335r.f14679h) {
            return null;
        }
        C1255m.m2211y(m10153M0(c4335r));
        C7643j c7643j = this.f25957D1;
        if (c7643j != null && c7643j.f26015a != c4335r.f14677f && c7643j != null) {
            c7643j.release();
            this.f25957D1 = null;
        }
        if (this.f25957D1 == null) {
            boolean z11 = c4335r.f14677f;
            boolean z12 = false;
            if (z11) {
                if (!C7643j.m10163a()) {
                    z10 = false;
                }
                C1255m.m2211y(z10);
                aVar = new C7643j.a("ExoPlayer:PlaceholderSurface");
                if (z11) {
                    i10 = C7643j.f26013d;
                } else {
                    i10 = 0;
                }
                aVar.start();
                Handler handler = new Handler(aVar.getLooper(), aVar);
                aVar.f26019b = handler;
                aVar.f26018a = new RunnableC0543q(handler);
                synchronized (aVar) {
                    aVar.f26019b.obtainMessage(1, i10, 0).sendToTarget();
                    while (aVar.f26022e == null && aVar.f26021d == null && aVar.f26020c == null) {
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
                runtimeException = aVar.f26021d;
                if (runtimeException == null) {
                    throw runtimeException;
                }
                error = aVar.f26020c;
                if (error == null) {
                    throw error;
                }
                C7643j c7643j2 = aVar.f26022e;
                c7643j2.getClass();
                this.f25957D1 = c7643j2;
            } else {
                int i11 = C7643j.f26013d;
            }
            z10 = true;
            C1255m.m2211y(z10);
            aVar = new C7643j.a("ExoPlayer:PlaceholderSurface");
            if (z11) {
                i10 = C7643j.f26013d;
            } else {
                i10 = 0;
            }
            aVar.start();
            Handler handler2 = new Handler(aVar.getLooper(), aVar);
            aVar.f26019b = handler2;
            aVar.f26018a = new RunnableC0543q(handler2);
            synchronized (aVar) {
                aVar.f26019b.obtainMessage(1, i10, 0).sendToTarget();
                while (aVar.f26022e == null) {
                    aVar.wait();
                }
                if (z12) {
                    Thread.currentThread().interrupt();
                }
                runtimeException = aVar.f26021d;
                if (runtimeException == null) {
                    throw runtimeException;
                }
                error = aVar.f26020c;
                if (error == null) {
                    throw error;
                }
                C7643j c7643j3 = aVar.f26022e;
                c7643j3.getClass();
                this.f25957D1 = c7643j3;
            }
        }
        return this.f25957D1;
    }

    /* JADX INFO: renamed from: F0 */
    public final boolean m10146F0(C4335r c4335r) {
        if (this.f25997y1 != null) {
            return true;
        }
        Surface surface = this.f25956C1;
        if (surface == null || !surface.isValid()) {
            return (Build.VERSION.SDK_INT >= 35 && c4335r.f14679h) || m10153M0(c4335r);
        }
        return true;
    }

    /* JADX INFO: renamed from: G0 */
    public final boolean m10147G0(C1890f c1890f) {
        if (hasReadStreamToEnd() || c1890f.m3177e(536870912)) {
            return true;
        }
        long j10 = this.f25980a2;
        return j10 == C16311C.TIME_UNSET || j10 - (c1890f.f6120f - this.f14721a1.f14763c) <= 100000;
    }

    /* JADX INFO: renamed from: H0 */
    public final void m10148H0() {
        if (this.f25963J1 > 0) {
            this.f32121g.getClass();
            long jElapsedRealtime = SystemClock.elapsedRealtime();
            final long j10 = jElapsedRealtime - this.f25962I1;
            final int i10 = this.f25963J1;
            final C7632I c7632i = this.f25985m1;
            Handler handler = c7632i.f25917a;
            if (handler != null) {
                handler.post(new Runnable() { // from class: X3.D
                    @Override // java.lang.Runnable
                    public final void run() {
                        C7632I c7632i2 = c7632i;
                        c7632i2.getClass();
                        int i11 = C0519d0.f1713a;
                        C9200c.this.f32213s.onDroppedFrames(i10, j10);
                    }
                });
            }
            this.f25963J1 = 0;
            this.f25962I1 = jElapsedRealtime;
        }
    }

    /* JADX INFO: renamed from: I0 */
    public final void m10149I0() {
        InterfaceC4332o interfaceC4332o;
        if (this.f25975V1 && (interfaceC4332o = this.f14744p0) != null) {
            this.f25977X1 = new e(interfaceC4332o);
            if (Build.VERSION.SDK_INT >= 33) {
                Bundle bundle = new Bundle();
                bundle.putInt("tunnel-peek", 1);
                interfaceC4332o.mo6560b(bundle);
            }
        }
    }

    /* JADX INFO: renamed from: J0 */
    public final void m10150J0(InterfaceC4332o interfaceC4332o, int i10, long j10) {
        Surface surface;
        Trace.beginSection("releaseOutputBuffer");
        interfaceC4332o.mo6567k(i10, j10);
        Trace.endSection();
        this.f14719Z0.f7107e++;
        this.f25964K1 = 0;
        if (this.f25997y1 == null) {
            C25721W c25721w = this.f25972S1;
            boolean zEquals = c25721w.equals(C25721W.f88614d);
            C7632I c7632i = this.f25985m1;
            if (!zEquals && !c25721w.equals(this.f25973T1)) {
                this.f25973T1 = c25721w;
                c7632i.m10111a(c25721w);
            }
            C7648o c7648o = this.f25988p1;
            boolean z10 = c7648o.f26075e != 3;
            c7648o.f26075e = 3;
            c7648o.f26082l.getClass();
            c7648o.f26077g = C0519d0.m969N(SystemClock.elapsedRealtime());
            if (!z10 || (surface = this.f25956C1) == null) {
                return;
            }
            Handler handler = c7632i.f25917a;
            if (handler != null) {
                handler.post(new RunnableC7624A(c7632i, surface, SystemClock.elapsedRealtime()));
            }
            this.f25959F1 = true;
        }
    }

    @Override // p297O3.AbstractC4338u
    /* JADX INFO: renamed from: K */
    public final int mo6617K(C1890f c1890f) {
        if (Build.VERSION.SDK_INT >= 34 && ((this.f25966M1 != null || this.f25975V1) && c1890f.f6120f < this.f32126x && !m10147G0(c1890f))) {
            return 32;
        }
        C25739r c25739r = this.f14745q0;
        return (c25739r == null || (c25739r.f88838f & C16311C.ROLE_FLAG_HAS_CHAPTER_TRACK) == 0) ? 0 : 4;
    }

    /* JADX INFO: renamed from: K0 */
    public final void m10151K0(Object obj) throws C2226k {
        Handler handler;
        Surface surface = obj instanceof Surface ? (Surface) obj : null;
        C0550x.m1057b("setOutput() output: " + obj);
        Surface surface2 = this.f25956C1;
        C7632I c7632i = this.f25985m1;
        if (surface2 == surface) {
            if (surface != null) {
                C25721W c25721w = this.f25973T1;
                if (c25721w != null) {
                    c7632i.m10111a(c25721w);
                }
                Surface surface3 = this.f25956C1;
                if (surface3 == null || !this.f25959F1 || (handler = c7632i.f25917a) == null) {
                    return;
                }
                handler.post(new RunnableC7624A(c7632i, surface3, SystemClock.elapsedRealtime()));
                return;
            }
            return;
        }
        C0550x.m1057b("setOutput() updating surface display");
        this.f25956C1 = surface;
        InterfaceC7633J interfaceC7633J = this.f25997y1;
        C7648o c7648o = this.f25988p1;
        if (interfaceC7633J == null) {
            c7648o.m10178g(surface);
        }
        this.f25959F1 = false;
        int i10 = this.f32122h;
        InterfaceC4332o interfaceC4332o = this.f14744p0;
        C0550x.m1057b("setOutput() state: " + i10 + " codec: " + interfaceC4332o);
        if (interfaceC4332o != null && this.f25997y1 == null) {
            C4335r c4335r = this.f14751w0;
            c4335r.getClass();
            if (!m10146F0(c4335r) || this.f25995w1) {
                m6629j0();
                m6621T();
            } else {
                Surface surfaceM10145E0 = m10145E0(c4335r);
                if (surfaceM10145E0 != null) {
                    C0550x.m1057b("setOutputSurfaceV23() codec: " + interfaceC4332o + " surface: " + surfaceM10145E0);
                    interfaceC4332o.mo6565i(surfaceM10145E0);
                } else {
                    if (Build.VERSION.SDK_INT < 35) {
                        throw new IllegalStateException();
                    }
                    interfaceC4332o.mo6563g();
                }
            }
        }
        if (surface != null) {
            C25721W c25721w2 = this.f25973T1;
            if (c25721w2 != null) {
                c7632i.m10111a(c25721w2);
            }
        } else {
            this.f25973T1 = null;
            InterfaceC7633J interfaceC7633J2 = this.f25997y1;
            if (interfaceC7633J2 != null) {
                interfaceC7633J2.mo10124o();
            }
        }
        if (i10 == 2) {
            InterfaceC7633J interfaceC7633J3 = this.f25997y1;
            if (interfaceC7633J3 != null) {
                interfaceC7633J3.mo10131v(true);
            } else {
                c7648o.m10174c(true);
            }
        }
        m10149I0();
    }

    @Override // p297O3.AbstractC4338u
    /* JADX INFO: renamed from: L */
    public final float mo4984L(float f10, C25739r c25739r, C25739r[] c25739rArr) {
        C4335r c4335r;
        float fMax = -1.0f;
        for (C25739r c25739r2 : c25739rArr) {
            float f11 = c25739r2.f88858z;
            if (f11 != -1.0f) {
                fMax = Math.max(fMax, f11);
            }
        }
        float f12 = fMax == -1.0f ? -1.0f : fMax * f10;
        if (this.f25966M1 == null || (c4335r = this.f14751w0) == null) {
            return f12;
        }
        int i10 = c25739r.f88854v;
        float f13 = -3.4028235E38f;
        if (c4335r.f14680i) {
            float f14 = c4335r.f14683l;
            int i11 = c25739r.f88855w;
            if (f14 != -3.4028235E38f && c4335r.f14681j == i10 && c4335r.f14682k == i11) {
                f13 = f14;
            } else {
                float f15 = 1024.0f;
                if (!c4335r.m6605g(i10, i11, 1024.0f)) {
                    f13 = 0.0f;
                    while (true) {
                        float f16 = f15 - f13;
                        if (Math.abs(f16) <= 5.0f) {
                            break;
                        }
                        float f17 = (f16 / 2.0f) + f13;
                        if (c4335r.m6605g(i10, i11, f17)) {
                            f13 = f17;
                        } else {
                            f15 = f17;
                        }
                    }
                } else {
                    f13 = 1024.0f;
                }
                c4335r.f14683l = f13;
                c4335r.f14681j = i10;
                c4335r.f14682k = i11;
            }
        }
        return f12 != -1.0f ? Math.max(f12, f13) : f13;
    }

    /* JADX INFO: renamed from: L0 */
    public final boolean m10152L0(long j10, long j11, boolean z10, boolean z11) throws C2226k {
        if (this.f25997y1 != null && this.f25984l1) {
            j11 -= -this.f25979Z1;
        }
        if (j10 < -500000 && !z10) {
            InterfaceC4966J interfaceC4966J = this.f32123j;
            interfaceC4966J.getClass();
            int iSkipData = interfaceC4966J.skipData(j11 - this.f32125l);
            if (iSkipData != 0) {
                this.f25967N1 = j11;
                PriorityQueue<Long> priorityQueue = this.f25993u1;
                if (z11) {
                    C2214e c2214e = this.f14719Z0;
                    int i10 = c2214e.f7106d + iSkipData;
                    c2214e.f7106d = i10;
                    c2214e.f7108f += this.f25965L1;
                    c2214e.f7106d = priorityQueue.size() + i10;
                } else {
                    this.f14719Z0.f7112j++;
                    m10155O0(priorityQueue.size() + iSkipData, this.f25965L1);
                }
                if (m6615I()) {
                    m6621T();
                }
                InterfaceC7633J interfaceC7633J = this.f25997y1;
                if (interfaceC7633J != null) {
                    interfaceC7633J.mo10126q(false);
                }
                return true;
            }
        }
        return false;
    }

    @Override // p297O3.AbstractC4338u
    /* JADX INFO: renamed from: M */
    public final ArrayList mo4985M(C2084W c2084w, C25739r c25739r, boolean z10) throws C4342y.b {
        boolean z11 = this.f25975V1;
        Context context = this.f25983k1;
        List listM10143C0 = m10143C0(context, c2084w, c25739r, z10, z11);
        HashMap<C4342y.a, List<C4335r>> map = C4342y.f14771a;
        ArrayList arrayList = new ArrayList(listM10143C0);
        Collections.sort(arrayList, new C4341x(new C4340w(context, c25739r)));
        return arrayList;
    }

    /* JADX INFO: renamed from: M0 */
    public final boolean m10153M0(C4335r c4335r) {
        if (this.f25975V1 || m10141A0(c4335r.f14672a)) {
            return false;
        }
        return !c4335r.f14677f || C7643j.m10163a();
    }

    /* JADX INFO: renamed from: N0 */
    public final void m10154N0(InterfaceC4332o interfaceC4332o, int i10) {
        Trace.beginSection("skipVideoBuffer");
        interfaceC4332o.mo6566j(i10);
        Trace.endSection();
        this.f14719Z0.f7108f++;
    }

    /* JADX INFO: renamed from: O0 */
    public final void m10155O0(int i10, int i11) {
        C2214e c2214e = this.f14719Z0;
        c2214e.f7110h += i10;
        int i12 = i10 + i11;
        c2214e.f7109g += i12;
        this.f25963J1 += i12;
        int i13 = this.f25964K1 + i12;
        this.f25964K1 = i13;
        c2214e.f7111i = Math.max(i13, c2214e.f7111i);
        int i14 = this.f25986n1;
        if (i14 <= 0 || this.f25963J1 < i14) {
            return;
        }
        m10148H0();
    }

    /* JADX WARN: Code duplicated, block: B:67:0x013e  */
    /* JADX WARN: Instruction removed from duplicated block: B:67:0x013e, please report this as an issue */
    @Override // p297O3.AbstractC4338u
    /* JADX INFO: renamed from: P */
    public final InterfaceC4332o.a mo4987P(C4335r c4335r, C25739r c25739r, MediaCrypto mediaCrypto, float f10) {
        int i10;
        d dVar;
        Point point;
        MediaCodecInfo.VideoCapabilities videoCapabilities;
        Point point2;
        byte b10;
        boolean z10;
        Pair<Integer, Integer> pairM1032b;
        int iM10142B0;
        String str = c4335r.f14674c;
        C25739r[] c25739rArr = this.f32124k;
        c25739rArr.getClass();
        int iMax = c25739r.f88854v;
        int iM10144D0 = m10144D0(c4335r, c25739r);
        int length = c25739rArr.length;
        float f11 = c25739r.f88858z;
        int i11 = c25739r.f88854v;
        C25733l c25733l = c25739r.f88814E;
        int i12 = c25739r.f88855w;
        if (length == 1) {
            if (iM10144D0 != -1 && (iM10142B0 = m10142B0(c4335r, c25739r)) != -1) {
                iM10144D0 = Math.min((int) (iM10144D0 * 1.5f), iM10142B0);
            }
            dVar = new d(iMax, i12, iM10144D0);
            c25733l = c25733l;
            i10 = i12;
        } else {
            int length2 = c25739rArr.length;
            int iMax2 = i12;
            int i13 = 0;
            boolean z11 = false;
            while (i13 < length2) {
                C25739r c25739r2 = c25739rArr[i13];
                C25739r[] c25739rArr2 = c25739rArr;
                if (c25733l != null && c25739r2.f88814E == null) {
                    C25739r.a aVarM32155a = c25739r2.m32155a();
                    aVarM32155a.f88862D = c25733l;
                    c25739r2 = new C25739r(aVarM32155a);
                }
                if (c4335r.m6600b(c25739r, c25739r2).f7129d != 0) {
                    int i14 = c25739r2.f88855w;
                    int i15 = c25739r2.f88854v;
                    b10 = -1;
                    z11 |= i15 == -1 || i14 == -1;
                    iMax = Math.max(iMax, i15);
                    iMax2 = Math.max(iMax2, i14);
                    iM10144D0 = Math.max(iM10144D0, m10144D0(c4335r, c25739r2));
                } else {
                    b10 = -1;
                }
                length2 = length2;
                i13++;
                c25739rArr = c25739rArr2;
            }
            if (z11) {
                C0550x.m1062g("Resolutions unknown. Codec max resolution: " + iMax + "x" + iMax2);
                boolean z12 = i12 > i11;
                int i16 = z12 ? i12 : i11;
                int i17 = z12 ? i11 : i12;
                boolean z13 = z12;
                float f12 = i17 / i16;
                int[] iArr = f25951d2;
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
                            MediaCodecInfo.CodecCapabilities codecCapabilities = c4335r.f14675d;
                            if (codecCapabilities == null || (videoCapabilities = codecCapabilities.getVideoCapabilities()) == null) {
                                point2 = null;
                            } else {
                                int widthAlignment = videoCapabilities.getWidthAlignment();
                                int heightAlignment = videoCapabilities.getHeightAlignment();
                                point2 = new Point(C0519d0.m993g(i19, widthAlignment) * widthAlignment, C0519d0.m993g(i21, heightAlignment) * heightAlignment);
                            }
                            if (point2 != null) {
                                point = point2;
                                i10 = i12;
                                if (c4335r.m6605g(point2.x, point2.y, f11)) {
                                }
                            } else {
                                i10 = i12;
                            }
                            i18 = i20 + 1;
                            i12 = i10;
                            i16 = i22;
                            c25733l = c25733l;
                            i17 = i17;
                        }
                        if (point != null) {
                            iMax = Math.max(iMax, point.x);
                            iMax2 = Math.max(iMax2, point.y);
                            C25739r.a aVarM32155a2 = c25739r.m32155a();
                            aVarM32155a2.f88900u = iMax;
                            aVarM32155a2.f88901v = iMax2;
                            iM10144D0 = Math.max(iM10144D0, m10142B0(c4335r, new C25739r(aVarM32155a2)));
                            C0550x.m1062g("Codec max resolution adjusted to: " + iMax + "x" + iMax2);
                        }
                    }
                    c25733l = c25733l;
                    i10 = i12;
                    point = null;
                    if (point != null) {
                        iMax = Math.max(iMax, point.x);
                        iMax2 = Math.max(iMax2, point.y);
                        C25739r.a aVarM32155a3 = c25739r.m32155a();
                        aVarM32155a3.f88900u = iMax;
                        aVarM32155a3.f88901v = iMax2;
                        iM10144D0 = Math.max(iM10144D0, m10142B0(c4335r, new C25739r(aVarM32155a3)));
                        C0550x.m1062g("Codec max resolution adjusted to: " + iMax + "x" + iMax2);
                    }
                }
            } else {
                c25733l = c25733l;
                i10 = i12;
            }
            dVar = new d(iMax, iMax2, iM10144D0);
        }
        this.f25994v1 = dVar;
        int i23 = this.f25975V1 ? this.f25976W1 : 0;
        MediaFormat mediaFormat = new MediaFormat();
        mediaFormat.setString("mime", str);
        mediaFormat.setInteger("width", i11);
        mediaFormat.setInteger("height", i10);
        C0487A.m836b(mediaFormat, c25739r.f88850r);
        if (f11 != -1.0f) {
            mediaFormat.setFloat("frame-rate", f11);
        }
        C0487A.m835a(mediaFormat, "rotation-degrees", c25739r.f88810A);
        if (c25733l != null) {
            C25733l c25733l2 = c25733l;
            C0487A.m835a(mediaFormat, "color-transfer", c25733l2.f88709c);
            C0487A.m835a(mediaFormat, "color-standard", c25733l2.f88707a);
            C0487A.m835a(mediaFormat, "color-range", c25733l2.f88708b);
            byte[] bArr = c25733l2.f88710d;
            if (bArr != null) {
                mediaFormat.setByteBuffer("hdr-static-info", ByteBuffer.wrap(bArr));
            }
        }
        if (MimeTypes.VIDEO_DOLBY_VISION.equals(c25739r.f88847o) && (pairM1032b = C0534l.m1032b(c25739r)) != null) {
            C0487A.m835a(mediaFormat, "profile", ((Integer) pairM1032b.first).intValue());
        }
        mediaFormat.setInteger("max-width", dVar.f26009a);
        mediaFormat.setInteger("max-height", dVar.f26010b);
        C0487A.m835a(mediaFormat, "max-input-size", dVar.f26011c);
        mediaFormat.setInteger("priority", 0);
        if (f10 != -1.0f) {
            mediaFormat.setFloat("operating-rate", f10);
        }
        if (this.f25987o1) {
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
            mediaFormat.setInteger("importance", Math.max(0, -this.f25974U1));
        }
        m6643z(mediaFormat);
        Surface surfaceM10145E0 = m10145E0(c4335r);
        if (this.f25997y1 != null && !C0519d0.m965J(this.f25983k1)) {
            mediaFormat.setInteger("allow-frame-drop", 0);
        }
        return new InterfaceC4332o.a(c4335r, mediaFormat, c25739r, surfaceM10145E0, mediaCrypto, null);
    }

    /* JADX INFO: renamed from: P0 */
    public final void m10156P0(InterfaceC4999v.b bVar) {
        AbstractC25712M abstractC25712M = this.f32112M;
        if (abstractC25712M.m32091p()) {
            this.f25980a2 = C16311C.TIME_UNSET;
            return;
        }
        int iMo3564b = abstractC25712M.mo3564b(bVar.f17038a);
        if (iMo3564b == -1) {
            this.f25980a2 = C16311C.TIME_UNSET;
        } else {
            this.f25980a2 = abstractC25712M.mo3567f(iMo3564b, new AbstractC25712M.b(), false).f88427d;
        }
    }

    @Override // p297O3.AbstractC4338u
    @TargetApi(29)
    /* JADX INFO: renamed from: Q */
    public final void mo4988Q(C1890f c1890f) throws C2226k {
        if (this.f25996x1) {
            ByteBuffer byteBuffer = c1890f.f6121g;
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
                        InterfaceC4332o interfaceC4332o = this.f14744p0;
                        interfaceC4332o.getClass();
                        Bundle bundle = new Bundle();
                        bundle.putByteArray("hdr10-plus-info", bArr);
                        interfaceC4332o.mo6560b(bundle);
                    }
                }
            }
        }
    }

    /* JADX INFO: renamed from: Q0 */
    public final void m10157Q0(long j10) {
        C2214e c2214e = this.f14719Z0;
        c2214e.f7113k += j10;
        c2214e.f7114l++;
        this.f25969P1 += j10;
        this.f25970Q1++;
    }

    @Override // p297O3.AbstractC4338u
    /* JADX INFO: renamed from: V */
    public final boolean mo6623V(C25739r c25739r) throws C2226k {
        InterfaceC7633J interfaceC7633J = this.f25997y1;
        if (interfaceC7633J == null || interfaceC7633J.isInitialized()) {
            return true;
        }
        try {
            return this.f25997y1.mo10130u(c25739r);
        } catch (InterfaceC7633J.c e10) {
            throw m12836o(e10, c25739r, false, 7000);
        }
    }

    @Override // p297O3.AbstractC4338u
    /* JADX INFO: renamed from: W */
    public final void mo4989W(Exception exc) {
        C0550x.m1060e("Video codec error", exc);
        C7632I c7632i = this.f25985m1;
        Handler handler = c7632i.f25917a;
        if (handler != null) {
            handler.post(new RunnableC7625B(c7632i, 0, exc));
        }
    }

    @Override // p297O3.AbstractC4338u
    /* JADX INFO: renamed from: X */
    public final void mo4990X(String str, final long j10, final long j11) {
        final String str2;
        MediaCodecInfo.CodecProfileLevel[] codecProfileLevelArr;
        C0550x.m1057b("onCodecInitialized() name: " + str);
        final C7632I c7632i = this.f25985m1;
        Handler handler = c7632i.f25917a;
        if (handler != null) {
            str2 = str;
            handler.post(new Runnable() { // from class: X3.z
                @Override // java.lang.Runnable
                public final void run() {
                    C7632I c7632i2 = c7632i;
                    c7632i2.getClass();
                    int i10 = C0519d0.f1713a;
                    C9200c.this.f32213s.onVideoDecoderInitialized(str2, j10, j11);
                }
            });
        } else {
            str2 = str;
        }
        this.f25995w1 = m10141A0(str2);
        C4335r c4335r = this.f14751w0;
        c4335r.getClass();
        boolean z10 = false;
        if (MimeTypes.VIDEO_VP9.equals(c4335r.f14673b)) {
            MediaCodecInfo.CodecCapabilities codecCapabilities = c4335r.f14675d;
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
        this.f25996x1 = z10;
        m10149I0();
    }

    @Override // p297O3.AbstractC4338u
    /* JADX INFO: renamed from: Y */
    public final void mo4991Y(C2208b c2208b) {
        C7632I c7632i = this.f25985m1;
        Handler handler = c7632i.f25917a;
        if (handler != null) {
            handler.post(new RunnableC0641d(c7632i, 2, c2208b));
        }
    }

    @Override // p297O3.AbstractC4338u
    /* JADX INFO: renamed from: Z */
    public final void mo4992Z(final String str) {
        final C7632I c7632i = this.f25985m1;
        Handler handler = c7632i.f25917a;
        if (handler != null) {
            handler.post(new Runnable() { // from class: X3.C
                @Override // java.lang.Runnable
                public final void run() {
                    C7632I c7632i2 = c7632i;
                    c7632i2.getClass();
                    int i10 = C0519d0.f1713a;
                    C9200c.this.f32213s.mo3892b(str);
                }
            });
        }
    }

    @Override // p297O3.AbstractC4338u
    /* JADX INFO: renamed from: a0 */
    public final C2216f mo4993a0(C2209b0 c2209b0) throws C2226k {
        final C2216f c2216fMo4993a0 = super.mo4993a0(c2209b0);
        C0550x.m1057b("onInputFormatChanged " + c2216fMo4993a0);
        final C25739r c25739r = (C25739r) c2209b0.f7086b;
        c25739r.getClass();
        final C7632I c7632i = this.f25985m1;
        Handler handler = c7632i.f25917a;
        if (handler != null) {
            handler.post(new Runnable() { // from class: X3.G
                @Override // java.lang.Runnable
                public final void run() {
                    C7632I c7632i2 = c7632i;
                    c7632i2.getClass();
                    int i10 = C0519d0.f1713a;
                    C9200c c9200c = C9200c.this;
                    c9200c.getClass();
                    c9200c.f32213s.mo3898h(c25739r, c2216fMo4993a0);
                }
            });
        }
        C7649p c7649p = this.f25992t1;
        if (c7649p != null) {
            c7649p.m10181b();
        }
        return c2216fMo4993a0;
    }

    @Override // p297O3.AbstractC4338u
    /* JADX INFO: renamed from: b0 */
    public final void mo4994b0(C25739r c25739r, MediaFormat mediaFormat) {
        int integer;
        int i10;
        InterfaceC4332o interfaceC4332o = this.f14744p0;
        if (interfaceC4332o != null) {
            interfaceC4332o.setVideoScalingMode(this.f25960G1);
        }
        if (this.f25975V1) {
            i10 = c25739r.f88854v;
            integer = c25739r.f88855w;
        } else {
            mediaFormat.getClass();
            boolean z10 = mediaFormat.containsKey("crop-right") && mediaFormat.containsKey("crop-left") && mediaFormat.containsKey("crop-bottom") && mediaFormat.containsKey("crop-top");
            int integer2 = z10 ? (mediaFormat.getInteger("crop-right") - mediaFormat.getInteger("crop-left")) + 1 : mediaFormat.getInteger("width");
            integer = z10 ? (mediaFormat.getInteger("crop-bottom") - mediaFormat.getInteger("crop-top")) + 1 : mediaFormat.getInteger("height");
            i10 = integer2;
        }
        float f10 = c25739r.f88811B;
        int i11 = c25739r.f88810A;
        if (i11 == 90 || i11 == 270) {
            f10 = 1.0f / f10;
            int i12 = integer;
            integer = i10;
            i10 = i12;
        }
        this.f25972S1 = new C25721W(f10, i10, integer);
        InterfaceC7633J interfaceC7633J = this.f25997y1;
        if (interfaceC7633J == null || !this.f25981b2) {
            this.f25988p1.m10177f(c25739r.f88858z);
        } else {
            C25739r.a aVarM32155a = c25739r.m32155a();
            aVarM32155a.f88900u = i10;
            aVarM32155a.f88901v = integer;
            aVarM32155a.f88859A = f10;
            C25739r c25739r2 = new C25739r(aVarM32155a);
            int i13 = this.f25954A1;
            List list = this.f25955B1;
            if (list == null) {
                AbstractC6765E.b bVar = AbstractC6765E.f22962b;
                list = C6809l0.f23112e;
            }
            interfaceC7633J.mo10120k(c25739r2, this.f14721a1.f14762b, i13, list);
            this.f25954A1 = 2;
        }
        this.f25981b2 = false;
    }

    @Override // androidx.media3.exoplayer.InterfaceC9234j
    /* JADX INFO: renamed from: d */
    public final void mo10158d() {
        InterfaceC7633J interfaceC7633J = this.f25997y1;
        if (interfaceC7633J == null) {
            C7648o c7648o = this.f25988p1;
            if (c7648o.f26075e == 0) {
                c7648o.f26075e = 1;
                return;
            }
            return;
        }
        int i10 = this.f25954A1;
        if (i10 == 0 || i10 == 1) {
            this.f25954A1 = 0;
        } else {
            interfaceC7633J.mo10118i();
        }
    }

    @Override // p297O3.AbstractC4338u
    /* JADX INFO: renamed from: d0 */
    public final void mo6624d0(long j10) {
        super.mo6624d0(j10);
        if (this.f25975V1) {
            return;
        }
        this.f25965L1--;
    }

    @Override // p297O3.AbstractC4338u
    /* JADX INFO: renamed from: e0 */
    public final void mo4996e0() {
        InterfaceC7633J interfaceC7633J = this.f25997y1;
        if (interfaceC7633J != null) {
            interfaceC7633J.mo10115f();
            if (this.f25979Z1 == C16311C.TIME_UNSET) {
                this.f25979Z1 = this.f14721a1.f14762b;
            }
            this.f25997y1.mo10114e(-this.f25979Z1);
        } else {
            this.f25988p1.m10176e(2);
        }
        this.f25981b2 = true;
        m10149I0();
    }

    @Override // p297O3.AbstractC4338u
    /* JADX INFO: renamed from: f0 */
    public final void mo6625f0(C1890f c1890f) throws C2226k {
        ByteBuffer byteBuffer;
        C7634a c7634a = this.f25990r1;
        if (c7634a != null) {
            C4335r c4335r = this.f14751w0;
            c4335r.getClass();
            if (c4335r.f14673b.equals(MimeTypes.VIDEO_AV1) && c1890f.m3177e(1) && (byteBuffer = c1890f.f6118d) != null) {
                int iPosition = byteBuffer.position();
                int iLimit = byteBuffer.limit();
                byteBuffer.limit(Math.min(iLimit, iPosition + 500));
                ByteBuffer byteBuffer2 = c7634a.f25921a;
                byteBuffer2.clear();
                byteBuffer2.put(byteBuffer);
                byteBuffer2.flip();
                byteBuffer.position(iPosition);
                byteBuffer.limit(iLimit);
            }
        }
        this.f25982c2 = 0;
        int iMo6617K = mo6617K(c1890f);
        if ((Build.VERSION.SDK_INT < 34 || (iMo6617K & 32) == 0) && !this.f25975V1) {
            this.f25965L1++;
        }
    }

    @Override // androidx.media3.exoplayer.InterfaceC9234j, androidx.media3.exoplayer.InterfaceC9235k
    public final String getName() {
        return "MediaCodecVideoRenderer";
    }

    @Override // p297O3.AbstractC4338u
    /* JADX INFO: renamed from: h0 */
    public final boolean mo4997h0(long j10, long j11, InterfaceC4332o interfaceC4332o, ByteBuffer byteBuffer, int i10, int i11, int i12, long j12, boolean z10, boolean z11, C25739r c25739r) throws C2226k {
        int i13;
        interfaceC4332o.getClass();
        long j13 = j12 - this.f14721a1.f14763c;
        int i14 = 0;
        while (true) {
            PriorityQueue<Long> priorityQueue = this.f25993u1;
            Long lPeek = priorityQueue.peek();
            if (lPeek == null || lPeek.longValue() >= j12) {
                break;
            }
            i14++;
            priorityQueue.poll();
        }
        m10155O0(i14, 0);
        InterfaceC7633J interfaceC7633J = this.f25997y1;
        if (interfaceC7633J != null) {
            if (!z10 || z11) {
                return interfaceC7633J.mo10127r(j12, new a(interfaceC4332o, i10, j13));
            }
            m10154N0(interfaceC4332o, i10);
            return true;
        }
        int iM10172a = this.f25988p1.m10172a(j12, j10, j11, this.f14721a1.f14762b, z10, z11, this.f25989q1);
        C7648o.a aVar = this.f25989q1;
        C7649p c7649p = this.f25992t1;
        if (c7649p != null && iM10172a != 5 && iM10172a != 4) {
            c7649p.m10180a(j12, aVar.f26086a);
        }
        if (iM10172a == 0) {
            this.f32121g.getClass();
            long jNanoTime = System.nanoTime();
            InterfaceC7647n interfaceC7647n = this.f25978Y1;
            if (interfaceC7647n != null) {
                interfaceC7647n.mo3561a(j13, jNanoTime, c25739r, this.f14746r0);
            }
            m10150J0(interfaceC4332o, i10, jNanoTime);
            m10157Q0(aVar.f26086a);
            return true;
        }
        if (iM10172a == 1) {
            long j14 = aVar.f26087b;
            long j15 = aVar.f26086a;
            if (j14 == this.f25971R1) {
                m10154N0(interfaceC4332o, i10);
            } else {
                InterfaceC7647n interfaceC7647n2 = this.f25978Y1;
                if (interfaceC7647n2 != null) {
                    i13 = i10;
                    interfaceC7647n2.mo3561a(j13, j14, c25739r, this.f14746r0);
                } else {
                    i13 = i10;
                }
                m10150J0(interfaceC4332o, i13, j14);
            }
            m10157Q0(j15);
            this.f25971R1 = j14;
            return true;
        }
        if (iM10172a == 2) {
            Trace.beginSection("dropVideoBuffer");
            interfaceC4332o.mo6566j(i10);
            Trace.endSection();
            m10155O0(0, 1);
            m10157Q0(aVar.f26086a);
            return true;
        }
        if (iM10172a == 3) {
            m10154N0(interfaceC4332o, i10);
            m10157Q0(aVar.f26086a);
            return true;
        }
        if (iM10172a == 4 || iM10172a == 5) {
            return false;
        }
        throw new IllegalStateException(String.valueOf(iM10172a));
    }

    @Override // p297O3.AbstractC4338u, androidx.media3.exoplayer.AbstractC9198a, androidx.media3.exoplayer.C9232i.b
    public final void handleMessage(int i10, Object obj) throws C2226k {
        if (i10 == 1) {
            C0550x.m1057b("handleMessage() MSG_SET_VIDEO_OUTPUT");
            m10151K0(obj);
            return;
        }
        if (i10 == 7) {
            C0550x.m1057b("handleMessage() MSG_SET_VIDEO_FRAME_METADATA_LISTENER");
            obj.getClass();
            InterfaceC7647n interfaceC7647n = (InterfaceC7647n) obj;
            this.f25978Y1 = interfaceC7647n;
            InterfaceC7633J interfaceC7633J = this.f25997y1;
            if (interfaceC7633J != null) {
                interfaceC7633J.mo10129t(interfaceC7647n);
                return;
            }
            return;
        }
        if (i10 == 10) {
            C0550x.m1057b("handleMessage() MSG_SET_AUDIO_SESSION_ID");
            obj.getClass();
            int iIntValue = ((Integer) obj).intValue();
            if (this.f25976W1 != iIntValue) {
                this.f25976W1 = iIntValue;
                if (this.f25975V1) {
                    m6629j0();
                    return;
                }
                return;
            }
            return;
        }
        if (i10 == 4) {
            obj.getClass();
            this.f25960G1 = ((Integer) obj).intValue();
            C0550x.m1057b("handleMessage() MSG_SET_SCALING_MODE scalingMode: " + this.f25960G1);
            InterfaceC4332o interfaceC4332o = this.f14744p0;
            if (interfaceC4332o != null) {
                interfaceC4332o.setVideoScalingMode(this.f25960G1);
                return;
            }
            return;
        }
        if (i10 == 5) {
            C0550x.m1057b("handleMessage() MSG_SET_CHANGE_FRAME_RATE_STRATEGY");
            obj.getClass();
            int iIntValue2 = ((Integer) obj).intValue();
            this.f25961H1 = iIntValue2;
            InterfaceC7633J interfaceC7633J2 = this.f25997y1;
            if (interfaceC7633J2 != null) {
                interfaceC7633J2.mo10123n(iIntValue2);
                return;
            }
            C7650q c7650q = this.f25988p1.f26072b;
            if (c7650q.f26101j == iIntValue2) {
                return;
            }
            c7650q.f26101j = iIntValue2;
            c7650q.m10186d(true);
            return;
        }
        if (i10 == 13) {
            obj.getClass();
            List<Object> list = (List) obj;
            C0550x.m1057b("handleMessage() MSG_SET_VIDEO_EFFECTS");
            if (list.equals(InterfaceC25719U.f88613a)) {
                InterfaceC7633J interfaceC7633J3 = this.f25997y1;
                if (interfaceC7633J3 == null || !interfaceC7633J3.isInitialized()) {
                    return;
                }
                this.f25997y1.mo10112b();
                return;
            }
            this.f25955B1 = list;
            InterfaceC7633J interfaceC7633J4 = this.f25997y1;
            if (interfaceC7633J4 != null) {
                interfaceC7633J4.mo10116g(list);
                return;
            }
            return;
        }
        if (i10 == 14) {
            obj.getClass();
            C0498L c0498l = (C0498L) obj;
            C0550x.m1057b("handleMessage() MSG_SET_VIDEO_OUTPUT_RESOLUTION");
            if (c0498l.f1635a == 0 || c0498l.f1636b == 0) {
                return;
            }
            this.f25958E1 = c0498l;
            InterfaceC7633J interfaceC7633J5 = this.f25997y1;
            if (interfaceC7633J5 != null) {
                Surface surface = this.f25956C1;
                surface.getClass();
                interfaceC7633J5.mo10125p(surface, c0498l);
                return;
            }
            return;
        }
        switch (i10) {
            case 16:
                obj.getClass();
                this.f25974U1 = ((Integer) obj).intValue();
                InterfaceC4332o interfaceC4332o2 = this.f14744p0;
                if (interfaceC4332o2 != null && Build.VERSION.SDK_INT >= 35) {
                    Bundle bundle = new Bundle();
                    bundle.putInt("importance", Math.max(0, -this.f25974U1));
                    interfaceC4332o2.mo6560b(bundle);
                }
                break;
            case 17:
                Surface surface2 = this.f25956C1;
                m10151K0(null);
                obj.getClass();
                ((C7642i) obj).handleMessage(1, surface2);
                break;
            case 18:
                boolean z10 = this.f25966M1 != null;
                C2257z0 c2257z0 = (C2257z0) obj;
                this.f25966M1 = c2257z0;
                if (z10 != (c2257z0 != null)) {
                    m6641x0(this.f14745q0);
                }
                break;
            default:
                super.handleMessage(i10, obj);
                break;
        }
    }

    @Override // androidx.media3.exoplayer.InterfaceC9234j
    /* JADX INFO: renamed from: i */
    public final boolean mo10159i(long j10) {
        if (this.f14707T0 == C16311C.TIME_UNSET || j10 < this.f25967N1) {
            return false;
        }
        long j11 = this.f14723b1;
        return j11 == C16311C.TIME_UNSET || j10 > j11;
    }

    @Override // androidx.media3.exoplayer.AbstractC9198a, androidx.media3.exoplayer.InterfaceC9234j
    public final boolean isEnded() {
        if (!this.f14711V0) {
            return false;
        }
        InterfaceC7633J interfaceC7633J = this.f25997y1;
        return interfaceC7633J == null || interfaceC7633J.isEnded();
    }

    /* JADX WARN: Code duplicated, block: B:18:0x003d  */
    @Override // androidx.media3.exoplayer.InterfaceC9234j
    public final boolean isReady() {
        boolean zIsReady;
        boolean z10 = false;
        if (this.f14732g0 != null) {
            if (hasReadStreamToEnd()) {
                zIsReady = this.f32110H;
            } else {
                InterfaceC4966J interfaceC4966J = this.f32123j;
                interfaceC4966J.getClass();
                zIsReady = interfaceC4966J.isReady();
            }
            if (zIsReady) {
                z10 = true;
            } else {
                if (this.f14694G0 >= 0) {
                    z10 = true;
                } else if (this.f14692E0 != C16311C.TIME_UNSET) {
                    this.f32121g.getClass();
                    if (SystemClock.elapsedRealtime() < this.f14692E0) {
                        z10 = true;
                    }
                }
            }
        }
        InterfaceC7633J interfaceC7633J = this.f25997y1;
        if (interfaceC7633J != null) {
            return interfaceC7633J.mo10117h(z10);
        }
        if (z10 && (this.f14744p0 == null || this.f25975V1)) {
            return true;
        }
        return this.f25988p1.m10173b(z10);
    }

    @Override // p297O3.AbstractC4338u
    /* JADX INFO: renamed from: k0 */
    public final void mo4998k0() {
        InterfaceC7633J interfaceC7633J = this.f25997y1;
        if (interfaceC7633J != null) {
            interfaceC7633J.mo10115f();
        } else {
            long j10 = this.f14721a1.f14766f;
        }
    }

    @Override // p297O3.AbstractC4338u, androidx.media3.exoplayer.InterfaceC9234j
    /* JADX INFO: renamed from: l */
    public final void mo6630l(float f10, float f11) throws C2226k {
        super.mo6630l(f10, f11);
        InterfaceC7633J interfaceC7633J = this.f25997y1;
        if (interfaceC7633J != null) {
            interfaceC7633J.mo10119j(f10);
        } else {
            this.f25988p1.m10179h(f10);
        }
        C7649p c7649p = this.f25992t1;
        if (c7649p != null) {
            c7649p.m10182c(f10);
        }
    }

    @Override // p297O3.AbstractC4338u
    /* JADX INFO: renamed from: m0 */
    public final void mo6632m0() {
        super.mo6632m0();
        this.f25993u1.clear();
        this.f25965L1 = 0;
        this.f25982c2 = 0;
        this.f25968O1 = false;
        C7634a c7634a = this.f25990r1;
        if (c7634a != null) {
            c7634a.f25922b = null;
            ByteBuffer byteBuffer = c7634a.f25921a;
            byteBuffer.position(byteBuffer.limit());
        }
    }

    @Override // p297O3.AbstractC4338u, androidx.media3.exoplayer.AbstractC9198a
    /* JADX INFO: renamed from: p */
    public final void mo4999p() {
        C2214e c2214e;
        C7632I c7632i = this.f25985m1;
        C0550x.m1057b("onDisabled()");
        this.f25973T1 = null;
        this.f25980a2 = C16311C.TIME_UNSET;
        m10149I0();
        this.f25959F1 = false;
        this.f25977X1 = null;
        this.f25968O1 = true;
        try {
            super.mo4999p();
            c2214e = this.f14719Z0;
            c7632i.getClass();
            synchronized (c2214e) {
            }
        } finally {
            c2214e = this.f14719Z0;
            c7632i.getClass();
            synchronized (c2214e) {
                Handler handler = c7632i.f25917a;
                if (handler != null) {
                    handler.post(new RunnableC7631H(c7632i, 0, c2214e));
                }
                c7632i.m10111a(C25721W.f88614d);
            }
        }
    }

    @Override // androidx.media3.exoplayer.AbstractC9198a
    /* JADX INFO: renamed from: q */
    public final void mo5000q(boolean z10, boolean z11) throws C2226k {
        C7644k.c cVar;
        this.f14719Z0 = new C2214e();
        C2251w0 c2251w0 = this.f32118d;
        c2251w0.getClass();
        boolean z12 = c2251w0.f7252b;
        C1255m.m2211y((z12 && this.f25976W1 == 0) ? false : true);
        if (this.f25975V1 != z12) {
            this.f25975V1 = z12;
            m6629j0();
        }
        final C2214e c2214e = this.f14719Z0;
        final C7632I c7632i = this.f25985m1;
        Handler handler = c7632i.f25917a;
        if (handler != null) {
            handler.post(new Runnable() { // from class: X3.F
                @Override // java.lang.Runnable
                public final void run() {
                    C7632I c7632i2 = c7632i;
                    c7632i2.getClass();
                    int i10 = C0519d0.f1713a;
                    C9200c c9200c = C9200c.this;
                    c9200c.getClass();
                    c9200c.f32213s.mo3914x(c2214e);
                }
            });
        }
        boolean z13 = this.f25998z1;
        C7648o c7648o = this.f25988p1;
        if (!z13) {
            if (this.f25955B1 != null && this.f25997y1 == null) {
                C7644k.a aVar = new C7644k.a(this.f25983k1, c7648o);
                aVar.f26047d = true;
                long j10 = this.f25991s1;
                long j11 = C16311C.TIME_UNSET;
                if (j10 != C16311C.TIME_UNSET) {
                    j11 = -j10;
                }
                aVar.f26050g = j11;
                C0503Q c0503q = this.f32121g;
                c0503q.getClass();
                aVar.f26048e = c0503q;
                C1255m.m2211y(!aVar.f26049f);
                if (aVar.f26046c == null) {
                    aVar.f26046c = new C7644k.f();
                }
                C7644k c7644k = new C7644k(aVar);
                aVar.f26049f = true;
                if (1 >= c7644k.f26042s) {
                    c7644k.f26042s = 1;
                }
                SparseArray<C7644k.c> sparseArray = c7644k.f26026c;
                if (C0519d0.m998l(sparseArray, 0)) {
                    cVar = sparseArray.get(0);
                } else {
                    C7644k.c cVar2 = c7644k.new c(c7644k.f26024a);
                    c7644k.f26030g.add(cVar2);
                    sparseArray.put(0, cVar2);
                    cVar = cVar2;
                }
                this.f25997y1 = cVar;
            }
            this.f25998z1 = true;
        }
        InterfaceC7633J interfaceC7633J = this.f25997y1;
        if (interfaceC7633J == null) {
            C0503Q c0503q2 = this.f32121g;
            c0503q2.getClass();
            c7648o.f26082l = c0503q2;
            c7648o.m10176e(!z11 ? 1 : 0);
            return;
        }
        interfaceC7633J.mo10128s(new C7641h(this), EnumC8288h.INSTANCE);
        InterfaceC7647n interfaceC7647n = this.f25978Y1;
        if (interfaceC7647n != null) {
            this.f25997y1.mo10129t(interfaceC7647n);
        }
        if (this.f25956C1 != null && !this.f25958E1.equals(C0498L.f1634c)) {
            this.f25997y1.mo10125p(this.f25956C1, this.f25958E1);
        }
        this.f25997y1.mo10123n(this.f25961H1);
        this.f25997y1.mo10119j(this.f14742n0);
        List<Object> list = this.f25955B1;
        if (list != null) {
            this.f25997y1.mo10116g(list);
        }
        this.f25954A1 = !z11 ? 1 : 0;
        this.f14727d1 = true;
    }

    @Override // p297O3.AbstractC4338u, androidx.media3.exoplayer.AbstractC9198a
    /* JADX INFO: renamed from: r */
    public final void mo5001r(long j10, boolean z10, boolean z11) throws C2226k {
        InterfaceC7633J interfaceC7633J = this.f25997y1;
        if (interfaceC7633J != null && !z10) {
            interfaceC7633J.mo10126q(true);
        }
        if (z11) {
            this.f25967N1 = j10;
        }
        super.mo5001r(j10, z10, z11);
        InterfaceC7633J interfaceC7633J2 = this.f25997y1;
        C7648o c7648o = this.f25988p1;
        if (interfaceC7633J2 == null) {
            c7648o.f26072b.m10184b();
            c7648o.f26078h = C16311C.TIME_UNSET;
            c7648o.f26076f = C16311C.TIME_UNSET;
            c7648o.f26075e = Math.min(c7648o.f26075e, 1);
            c7648o.f26079i = C16311C.TIME_UNSET;
            c7648o.f26084n = false;
        }
        C7649p c7649p = this.f25992t1;
        if (c7649p != null) {
            c7649p.m10181b();
        }
        if (z10) {
            InterfaceC7633J interfaceC7633J3 = this.f25997y1;
            if (interfaceC7633J3 != null) {
                interfaceC7633J3.mo10131v(false);
            } else {
                c7648o.m10174c(false);
            }
        }
        m10149I0();
        this.f25964K1 = 0;
    }

    /* JADX WARN: Code duplicated, block: B:20:0x003b  */
    /* JADX WARN: Code duplicated, block: B:90:0x013a A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:91:0x013c  */
    /* JADX WARN: Code duplicated, block: B:92:0x0144  */
    @Override // p297O3.AbstractC4338u
    /* JADX INFO: renamed from: r0 */
    public final boolean mo6637r0(C1890f c1890f) {
        boolean z10;
        ByteBuffer byteBuffer;
        int iLimit;
        C0780h.d dVar;
        C0780h.a aVar;
        boolean z11 = false;
        if (!m10147G0(c1890f)) {
            long j10 = c1890f.f6120f;
            boolean z12 = j10 < this.f32126x;
            C7649p c7649p = this.f25992t1;
            if (c7649p != null) {
                long j11 = c7649p.f26088a;
                long j12 = j11 == C16311C.TIME_UNSET ? -9223372036854775807L : (long) (((j10 - j11) * c7649p.f26090c) + c7649p.f26089b);
                if (j12 == C16311C.TIME_UNSET || j12 >= this.f25991s1) {
                    z10 = false;
                } else {
                    z10 = true;
                }
            } else {
                z10 = false;
            }
            if ((z12 || z10) && !c1890f.m3177e(268435456)) {
                if (!c1890f.m3177e(67108864)) {
                    C7634a c7634a = this.f25990r1;
                    if (c7634a != null) {
                        C4335r c4335r = this.f14751w0;
                        c4335r.getClass();
                        if (c4335r.f14673b.equals(MimeTypes.VIDEO_AV1) && (byteBuffer = c1890f.f6118d) != null) {
                            boolean z13 = z12 || this.f25982c2 <= 0;
                            ByteBuffer byteBufferAsReadOnlyBuffer = byteBuffer.asReadOnlyBuffer();
                            byteBufferAsReadOnlyBuffer.flip();
                            ByteBuffer byteBuffer2 = c7634a.f25921a;
                            if (byteBuffer2.hasRemaining()) {
                                c7634a.m10137a(C0780h.m1423a(byteBuffer2));
                                byteBuffer2.position(byteBuffer2.limit());
                            }
                            ArrayList arrayListM1423a = C0780h.m1423a(byteBufferAsReadOnlyBuffer);
                            c7634a.m10137a(arrayListM1423a);
                            int size = arrayListM1423a.size() - 1;
                            int i10 = 0;
                            while (size >= 0) {
                                C0780h.c cVar = (C0780h.c) arrayListM1423a.get(size);
                                int i11 = cVar.f2625a;
                                if (i11 != 2 && i11 != 15) {
                                    if ((i11 == 3 && !z13) || ((i11 != 6 && i11 != 3) || (dVar = c7634a.f25922b) == null)) {
                                        break;
                                    }
                                    try {
                                        aVar = new C0780h.a(dVar, cVar);
                                    } catch (C0780h.b unused) {
                                        aVar = null;
                                    }
                                    if (aVar == null || aVar.f2624a) {
                                        break;
                                    }
                                }
                                if (((C0780h.c) arrayListM1423a.get(size)).f2625a == 6 || ((C0780h.c) arrayListM1423a.get(size)).f2625a == 3) {
                                    i10++;
                                }
                                size--;
                            }
                            if (i10 > 1 || size + 1 >= 8) {
                                iLimit = byteBufferAsReadOnlyBuffer.limit();
                            } else {
                                iLimit = size >= 0 ? ((C0780h.c) arrayListM1423a.get(size)).f2626b.limit() : byteBufferAsReadOnlyBuffer.position();
                            }
                            if (iLimit == 0) {
                                c1890f.mo3180g();
                            } else if (iLimit != byteBufferAsReadOnlyBuffer.limit()) {
                                d dVar2 = this.f25994v1;
                                dVar2.getClass();
                                if (dVar2.f26011c + iLimit < byteBufferAsReadOnlyBuffer.capacity() && !c1890f.m3177e(C16311C.BUFFER_FLAG_ENCRYPTED)) {
                                    ByteBuffer byteBuffer3 = c1890f.f6118d;
                                    byteBuffer3.getClass();
                                    byteBuffer3.position(iLimit);
                                }
                            }
                        }
                    }
                    if (z11) {
                        if (z12) {
                            this.f14719Z0.f7106d++;
                        } else {
                            this.f25993u1.add(Long.valueOf(c1890f.f6120f));
                            this.f25982c2++;
                        }
                    }
                    return z11;
                }
                c1890f.mo3180g();
                z11 = true;
                if (z11) {
                    if (z12) {
                        this.f14719Z0.f7106d++;
                    } else {
                        this.f25993u1.add(Long.valueOf(c1890f.f6120f));
                        this.f25982c2++;
                    }
                }
                return z11;
            }
        }
        return false;
    }

    @Override // p297O3.AbstractC4338u, androidx.media3.exoplayer.InterfaceC9234j
    public final void render(long j10, long j11) throws C2226k {
        if (this.f25997y1 != null) {
            try {
                C0550x.m1057b("render() positionUs: " + j10 + " elapsedRealtimeUs: " + j11);
                this.f25997y1.render(j10, j11);
            } catch (InterfaceC7633J.c e10) {
                throw m12836o(e10, e10.f25920a, false, 7001);
            }
        }
        super.render(j10, j11);
    }

    @Override // androidx.media3.exoplayer.AbstractC9198a
    /* JADX INFO: renamed from: s */
    public final void mo5002s() {
        C0550x.m1057b("onRelease()");
        InterfaceC7633J interfaceC7633J = this.f25997y1;
        if (interfaceC7633J == null || !this.f25984l1) {
            return;
        }
        interfaceC7633J.release();
    }

    /* JADX WARN: Code duplicated, block: B:8:0x0027  */
    @Override // p297O3.AbstractC4338u
    /* JADX INFO: renamed from: s0 */
    public final boolean mo6638s0() {
        boolean z10;
        C25739r c25739r = this.f14745q0;
        long j10 = this.f25980a2;
        if (j10 != C16311C.TIME_UNSET) {
            if (this.f14731f1 + 1 + j10 > Long.MAX_VALUE - (this.f14721a1.f14763c + j10)) {
                z10 = true;
            } else {
                z10 = false;
            }
        } else {
            z10 = true;
        }
        return this.f25966M1 == null || this.f25968O1 || this.f25975V1 || (c25739r != null && c25739r.f88849q > 0) || z10 || this.f14721a1.f14766f != C16311C.TIME_UNSET;
    }

    @Override // androidx.media3.exoplayer.AbstractC9198a
    /* JADX INFO: renamed from: t */
    public final void mo5003t() {
        C0550x.m1057b("onReset()");
        try {
            C0550x.m1057b("onReset()");
            try {
                this.f14697J0 = false;
                m6631l0();
                m6629j0();
                m6636q0(null);
                this.f25998z1 = false;
                this.f25979Z1 = C16311C.TIME_UNSET;
                C7643j c7643j = this.f25957D1;
                if (c7643j != null) {
                    c7643j.release();
                    this.f25957D1 = null;
                }
            } catch (Throwable th2) {
                m6636q0(null);
                throw th2;
            }
        } catch (Throwable th3) {
            this.f25998z1 = false;
            this.f25979Z1 = C16311C.TIME_UNSET;
            C7643j c7643j2 = this.f25957D1;
            if (c7643j2 != null) {
                c7643j2.release();
                this.f25957D1 = null;
            }
            throw th3;
        }
    }

    @Override // p297O3.AbstractC4338u
    /* JADX INFO: renamed from: t0 */
    public final boolean mo6639t0(C4335r c4335r) {
        return m10146F0(c4335r);
    }

    @Override // androidx.media3.exoplayer.AbstractC9198a
    /* JADX INFO: renamed from: u */
    public final void mo5004u() {
        C0550x.m1057b("onStarted()");
        this.f25963J1 = 0;
        this.f32121g.getClass();
        this.f25962I1 = SystemClock.elapsedRealtime();
        this.f25969P1 = 0L;
        this.f25970Q1 = 0;
        InterfaceC7633J interfaceC7633J = this.f25997y1;
        if (interfaceC7633J != null) {
            interfaceC7633J.mo10122m();
        } else {
            this.f25988p1.m10175d();
        }
    }

    @Override // p297O3.AbstractC4338u
    /* JADX INFO: renamed from: u0 */
    public final boolean mo6640u0() {
        C4335r c4335r = this.f14751w0;
        if (this.f25997y1 != null && c4335r != null) {
            String str = c4335r.f14672a;
            if (str.equals("c2.mtk.avc.decoder") || str.equals("c2.mtk.hevc.decoder")) {
                return true;
            }
        }
        return super.mo6640u0();
    }

    @Override // androidx.media3.exoplayer.AbstractC9198a
    /* JADX INFO: renamed from: v */
    public final void mo5005v() {
        C0550x.m1057b("onStopped()");
        m10148H0();
        final int i10 = this.f25970Q1;
        if (i10 != 0) {
            final long j10 = this.f25969P1;
            final C7632I c7632i = this.f25985m1;
            Handler handler = c7632i.f25917a;
            if (handler != null) {
                handler.post(new Runnable() { // from class: X3.E
                    @Override // java.lang.Runnable
                    public final void run() {
                        C7632I c7632i2 = c7632i;
                        c7632i2.getClass();
                        int i11 = C0519d0.f1713a;
                        C9200c.this.f32213s.mo3913w(i10, j10);
                    }
                });
            }
            this.f25969P1 = 0L;
            this.f25970Q1 = 0;
        }
        InterfaceC7633J interfaceC7633J = this.f25997y1;
        if (interfaceC7633J != null) {
            interfaceC7633J.mo10121l();
        } else {
            C7648o c7648o = this.f25988p1;
            c7648o.f26074d = false;
            c7648o.f26079i = C16311C.TIME_UNSET;
            C7650q c7650q = c7648o.f26072b;
            c7650q.f26095d = false;
            C7650q.a aVar = c7650q.f26094c;
            if (aVar != null) {
                aVar.mo10188b();
            }
            c7650q.m10183a();
        }
        C7649p c7649p = this.f25992t1;
        if (c7649p != null) {
            c7649p.m10181b();
        }
    }

    @Override // p297O3.AbstractC4338u, androidx.media3.exoplayer.AbstractC9198a
    /* JADX INFO: renamed from: w */
    public final void mo5815w(C25739r[] c25739rArr, long j10, long j11, InterfaceC4999v.b bVar) throws C2226k {
        super.mo5815w(c25739rArr, j10, j11, bVar);
        m10156P0(bVar);
        C7649p c7649p = this.f25992t1;
        if (c7649p != null) {
            c7649p.m10181b();
        }
    }

    @Override // p297O3.AbstractC4338u
    /* JADX INFO: renamed from: w0 */
    public final int mo5007w0(C2084W c2084w, C25739r c25739r) throws C4342y.b {
        boolean z10;
        int i10 = 0;
        if (!C25700A.m32068m(c25739r.f88847o)) {
            return InterfaceC9235k.m13040e(0, 0, 0, 0);
        }
        boolean z11 = c25739r.f88851s != null;
        Context context = this.f25983k1;
        List listM10143C0 = m10143C0(context, c2084w, c25739r, z11, false);
        if (z11 && listM10143C0.isEmpty()) {
            listM10143C0 = m10143C0(context, c2084w, c25739r, false, false);
        }
        if (listM10143C0.isEmpty()) {
            return InterfaceC9235k.m13040e(1, 0, 0, 0);
        }
        int i11 = c25739r.f88825P;
        if (i11 != 0 && i11 != 2) {
            return InterfaceC9235k.m13040e(2, 0, 0, 0);
        }
        C4335r c4335r = (C4335r) listM10143C0.get(0);
        boolean zM6603e = c4335r.m6603e(context, c25739r);
        if (!zM6603e) {
            int i12 = 1;
            while (true) {
                if (i12 >= listM10143C0.size()) {
                    z10 = true;
                    break;
                }
                C4335r c4335r2 = (C4335r) listM10143C0.get(i12);
                if (c4335r2.m6603e(context, c25739r)) {
                    zM6603e = true;
                    z10 = false;
                    c4335r = c4335r2;
                    break;
                }
                i12++;
            }
        } else {
            z10 = true;
            break;
        }
        int i13 = zM6603e ? 4 : 3;
        int i14 = c4335r.m6604f(c25739r) ? 16 : 8;
        int i15 = c4335r.f14678g ? 64 : 0;
        int i16 = z10 ? 128 : 0;
        if (MimeTypes.VIDEO_DOLBY_VISION.equals(c25739r.f88847o) && !b.m10161a(context)) {
            i16 = 256;
        }
        if (zM6603e) {
            List listM10143C1 = m10143C0(context, c2084w, c25739r, z11, true);
            if (!listM10143C1.isEmpty()) {
                HashMap<C4342y.a, List<C4335r>> map = C4342y.f14771a;
                ArrayList arrayList = new ArrayList(listM10143C1);
                Collections.sort(arrayList, new C4341x(new C4340w(context, c25739r)));
                C4335r c4335r3 = (C4335r) arrayList.get(0);
                if (c4335r3.m6603e(context, c25739r) && c4335r3.m6604f(c25739r)) {
                    i10 = 32;
                }
            }
        }
        return i13 | i14 | i10 | i15 | i16;
    }

    @Override // androidx.media3.exoplayer.AbstractC9198a
    /* JADX INFO: renamed from: x */
    public final void mo10160x() {
        InterfaceC4999v.b bVar = this.f32113Q;
        if (bVar != null) {
            m10156P0(bVar);
        }
    }
}
