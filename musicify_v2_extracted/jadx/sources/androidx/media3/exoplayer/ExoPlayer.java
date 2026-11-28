package androidx.media3.exoplayer;

import C3.InterfaceC0992j;
import C3.Q;
import C3.d0;
import I3.A0;
import I3.C1286g;
import I3.C1290k;
import I3.C1292m;
import I3.C1294o;
import I3.C1295p;
import I3.C1296q;
import I3.z0;
import R3.C1864n;
import R3.InterfaceC1871v;
import Tf.r;
import Z3.C2803k;
import android.content.Context;
import android.os.Build;
import android.os.Looper;
import androidx.media3.exoplayer.image.ImageOutput;
import com.google.android.exoplayer2.trackselection.AdaptiveTrackSelection;
import com.google.android.exoplayer2.util.Log;
import p509z3.C7043f;
import p509z3.F;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public interface ExoPlayer extends F {

    /* JADX INFO: compiled from: MusicApp */
    public static final class b {

        /* JADX INFO: renamed from: D, reason: collision with root package name */
        public static final int f31613D;

        /* JADX INFO: renamed from: E, reason: collision with root package name */
        public static final boolean f31614E;

        /* JADX INFO: renamed from: A, reason: collision with root package name */
        public boolean f31615A;

        /* JADX INFO: renamed from: B, reason: collision with root package name */
        public final String f31616B;

        /* JADX INFO: renamed from: C, reason: collision with root package name */
        public final boolean f31617C;

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final Context f31618a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public final Q f31619b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public final C1292m f31620c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        public r<InterfaceC1871v.a> f31621d;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        public final C1294o f31622e;

        /* JADX INFO: renamed from: f, reason: collision with root package name */
        public final C1295p f31623f;

        /* JADX INFO: renamed from: g, reason: collision with root package name */
        public final C1296q f31624g;

        /* JADX INFO: renamed from: h, reason: collision with root package name */
        public final H4.a f31625h;

        /* JADX INFO: renamed from: i, reason: collision with root package name */
        public final Looper f31626i;

        /* JADX INFO: renamed from: j, reason: collision with root package name */
        public final int f31627j;

        /* JADX INFO: renamed from: k, reason: collision with root package name */
        public final C7043f f31628k;
        public final int l;

        /* JADX INFO: renamed from: m, reason: collision with root package name */
        public final boolean f31629m;

        /* JADX INFO: renamed from: n, reason: collision with root package name */
        public final A0 f31630n;

        /* JADX INFO: renamed from: o, reason: collision with root package name */
        public final z0 f31631o;

        /* JADX INFO: renamed from: p, reason: collision with root package name */
        public final long f31632p;

        /* JADX INFO: renamed from: q, reason: collision with root package name */
        public final long f31633q;

        /* JADX INFO: renamed from: r, reason: collision with root package name */
        public final long f31634r;

        /* JADX INFO: renamed from: s, reason: collision with root package name */
        public final C1286g f31635s;

        /* JADX INFO: renamed from: t, reason: collision with root package name */
        public final long f31636t;

        /* JADX INFO: renamed from: u, reason: collision with root package name */
        public final long f31637u;

        /* JADX INFO: renamed from: v, reason: collision with root package name */
        public final int f31638v;
        public final int w;

        /* JADX INFO: renamed from: x, reason: collision with root package name */
        public final int f31639x;

        /* JADX INFO: renamed from: y, reason: collision with root package name */
        public final int f31640y;

        /* JADX INFO: renamed from: z, reason: collision with root package name */
        public final boolean f31641z;

        static {
            int i10 = d0.f1720a;
            String strL = Fi.i.l(Build.DEVICE);
            f31613D = (strL.contains("emulator") || strL.contains("emu64a") || strL.contains("emu64x") || strL.contains("generic")) ? 30000 : 10000;
            f31614E = true;
        }

        public b(final Context context) {
            C1292m c1292m = new C1292m(context);
            r<InterfaceC1871v.a> rVar = new r() { // from class: I3.n
                @Override // Tf.r
                public final Object get() {
                    return new C1864n(new F3.o.a(context), new C2803k());
                }
            };
            C1294o c1294o = new C1294o(context);
            C1295p c1295p = new C1295p();
            C1296q c1296q = new C1296q(context);
            H4.a aVar = new H4.a();
            context.getClass();
            this.f31618a = context;
            this.f31620c = c1292m;
            this.f31621d = rVar;
            this.f31622e = c1294o;
            this.f31623f = c1295p;
            this.f31624g = c1296q;
            this.f31625h = aVar;
            int i10 = d0.f1720a;
            Looper looperMyLooper = Looper.myLooper();
            this.f31626i = looperMyLooper == null ? Looper.getMainLooper() : looperMyLooper;
            this.f31628k = C7043f.f86736i;
            this.l = 1;
            this.f31629m = true;
            this.f31630n = A0.f6966d;
            this.f31632p = 5000L;
            this.f31633q = 15000L;
            this.f31634r = 3000L;
            this.f31631o = z0.f7190b;
            this.f31635s = new C1286g(d0.N(20L), d0.N(500L));
            this.f31619b = InterfaceC0992j.f1768a;
            this.f31636t = 500L;
            this.f31637u = AdaptiveTrackSelection.DEFAULT_MIN_TIME_BETWEEN_BUFFER_REEVALUTATION_MS;
            this.f31638v = 600000;
            boolean z10 = f31614E;
            int i11 = Log.LOG_LEVEL_OFF;
            this.w = z10 ? f31613D : Integer.MAX_VALUE;
            this.f31639x = z10 ? 60000 : i11;
            this.f31640y = 600000;
            this.f31641z = true;
            this.f31616B = "";
            this.f31627j = -1000;
            if (Build.VERSION.SDK_INT >= 35) {
            }
            this.f31617C = true;
        }
    }

    /* JADX INFO: compiled from: MusicApp */
    public static class c {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public static final c f31642a = new c();
    }

    @Override // p509z3.F
    C1290k a();

    boolean isScrubbingModeEnabled();

    void release();

    void setImageOutput(ImageOutput imageOutput);

    void setScrubbingModeEnabled(boolean z10);

    /* JADX INFO: compiled from: MusicApp */
    public interface a {
        default void b() {
        }
    }
}
