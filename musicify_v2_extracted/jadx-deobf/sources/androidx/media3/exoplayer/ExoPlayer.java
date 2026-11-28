package androidx.media3.exoplayer;

import android.content.Context;
import android.os.Build;
import android.os.Looper;
import androidx.media3.exoplayer.image.ImageOutput;
import com.google.android.exoplayer2.trackselection.AdaptiveTrackSelection;
import com.google.android.exoplayer2.util.Log;
import p047C3.C0503Q;
import p047C3.C0519d0;
import p047C3.InterfaceC0530j;
import p112F3.C1257o;
import p127Fi.C1443i;
import p155H4.C1893a;
import p174I3.C2180A0;
import p174I3.C2218g;
import p174I3.C2226k;
import p174I3.C2230m;
import p174I3.C2234o;
import p174I3.C2236p;
import p174I3.C2238q;
import p174I3.C2257z0;
import p360R3.C4991n;
import p360R3.InterfaceC4999v;
import p413Tf.InterfaceC6476r;
import p521Z3.C8197k;
import p987z3.C25727f;
import p987z3.InterfaceC25705F;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public interface ExoPlayer extends InterfaceC25705F {

    /* JADX INFO: renamed from: androidx.media3.exoplayer.ExoPlayer$b */
    /* JADX INFO: compiled from: MusicApp */
    public static final class C9196b {

        /* JADX INFO: renamed from: D */
        public static final int f32078D;

        /* JADX INFO: renamed from: E */
        public static final boolean f32079E;

        /* JADX INFO: renamed from: A */
        public boolean f32080A;

        /* JADX INFO: renamed from: B */
        public final String f32081B;

        /* JADX INFO: renamed from: C */
        public final boolean f32082C;

        /* JADX INFO: renamed from: a */
        public final Context f32083a;

        /* JADX INFO: renamed from: b */
        public final C0503Q f32084b;

        /* JADX INFO: renamed from: c */
        public final C2230m f32085c;

        /* JADX INFO: renamed from: d */
        public InterfaceC6476r<InterfaceC4999v.a> f32086d;

        /* JADX INFO: renamed from: e */
        public final C2234o f32087e;

        /* JADX INFO: renamed from: f */
        public final C2236p f32088f;

        /* JADX INFO: renamed from: g */
        public final C2238q f32089g;

        /* JADX INFO: renamed from: h */
        public final C1893a f32090h;

        /* JADX INFO: renamed from: i */
        public final Looper f32091i;

        /* JADX INFO: renamed from: j */
        public final int f32092j;

        /* JADX INFO: renamed from: k */
        public final C25727f f32093k;

        /* JADX INFO: renamed from: l */
        public final int f32094l;

        /* JADX INFO: renamed from: m */
        public final boolean f32095m;

        /* JADX INFO: renamed from: n */
        public final C2180A0 f32096n;

        /* JADX INFO: renamed from: o */
        public final C2257z0 f32097o;

        /* JADX INFO: renamed from: p */
        public final long f32098p;

        /* JADX INFO: renamed from: q */
        public final long f32099q;

        /* JADX INFO: renamed from: r */
        public final long f32100r;

        /* JADX INFO: renamed from: s */
        public final C2218g f32101s;

        /* JADX INFO: renamed from: t */
        public final long f32102t;

        /* JADX INFO: renamed from: u */
        public final long f32103u;

        /* JADX INFO: renamed from: v */
        public final int f32104v;

        /* JADX INFO: renamed from: w */
        public final int f32105w;

        /* JADX INFO: renamed from: x */
        public final int f32106x;

        /* JADX INFO: renamed from: y */
        public final int f32107y;

        /* JADX INFO: renamed from: z */
        public final boolean f32108z;

        static {
            int i10 = C0519d0.f1713a;
            String strM2492l = C1443i.m2492l(Build.DEVICE);
            f32078D = (strM2492l.contains("emulator") || strM2492l.contains("emu64a") || strM2492l.contains("emu64x") || strM2492l.contains("generic")) ? 30000 : 10000;
            f32079E = true;
        }

        public C9196b(final Context context) {
            C2230m c2230m = new C2230m(context);
            InterfaceC6476r<InterfaceC4999v.a> interfaceC6476r = new InterfaceC6476r() { // from class: I3.n
                @Override // p413Tf.InterfaceC6476r
                public final Object get() {
                    return new C4991n(new C1257o.a(context), new C8197k());
                }
            };
            C2234o c2234o = new C2234o(context);
            C2236p c2236p = new C2236p();
            C2238q c2238q = new C2238q(context);
            C1893a c1893a = new C1893a();
            context.getClass();
            this.f32083a = context;
            this.f32085c = c2230m;
            this.f32086d = interfaceC6476r;
            this.f32087e = c2234o;
            this.f32088f = c2236p;
            this.f32089g = c2238q;
            this.f32090h = c1893a;
            int i10 = C0519d0.f1713a;
            Looper looperMyLooper = Looper.myLooper();
            this.f32091i = looperMyLooper == null ? Looper.getMainLooper() : looperMyLooper;
            this.f32093k = C25727f.f88664i;
            this.f32094l = 1;
            this.f32095m = true;
            this.f32096n = C2180A0.f7034d;
            this.f32098p = 5000L;
            this.f32099q = 15000L;
            this.f32100r = 3000L;
            this.f32097o = C2257z0.f7264b;
            this.f32101s = new C2218g(C0519d0.m969N(20L), C0519d0.m969N(500L));
            this.f32084b = InterfaceC0530j.f1762a;
            this.f32102t = 500L;
            this.f32103u = AdaptiveTrackSelection.DEFAULT_MIN_TIME_BETWEEN_BUFFER_REEVALUTATION_MS;
            this.f32104v = 600000;
            boolean z10 = f32079E;
            int i11 = Log.LOG_LEVEL_OFF;
            this.f32105w = z10 ? f32078D : Integer.MAX_VALUE;
            this.f32106x = z10 ? 60000 : i11;
            this.f32107y = 600000;
            this.f32108z = true;
            this.f32081B = "";
            this.f32092j = -1000;
            if (Build.VERSION.SDK_INT >= 35) {
            }
            this.f32082C = true;
        }
    }

    /* JADX INFO: renamed from: androidx.media3.exoplayer.ExoPlayer$c */
    /* JADX INFO: compiled from: MusicApp */
    public static class C9197c {

        /* JADX INFO: renamed from: a */
        public static final C9197c f32109a = new C9197c();
    }

    @Override // p987z3.InterfaceC25705F
    /* JADX INFO: renamed from: a */
    C2226k mo4096a();

    boolean isScrubbingModeEnabled();

    void release();

    void setImageOutput(ImageOutput imageOutput);

    void setScrubbingModeEnabled(boolean z10);

    /* JADX INFO: renamed from: androidx.media3.exoplayer.ExoPlayer$a */
    /* JADX INFO: compiled from: MusicApp */
    public interface InterfaceC9195a {
        /* JADX INFO: renamed from: b */
        default void mo12830b() {
        }
    }
}
