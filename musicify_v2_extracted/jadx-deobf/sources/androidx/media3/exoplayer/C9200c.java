package androidx.media3.exoplayer;

import android.annotation.SuppressLint;
import android.content.Context;
import android.graphics.Rect;
import android.graphics.SurfaceTexture;
import android.media.MediaFormat;
import android.media.metrics.LogSessionId;
import android.media.metrics.MediaMetricsManager;
import android.net.Uri;
import android.os.Build;
import android.os.Bundle;
import android.os.Handler;
import android.os.Looper;
import android.util.Pair;
import android.util.SparseBooleanArray;
import android.view.Surface;
import android.view.SurfaceHolder;
import android.view.TextureView;
import androidx.media3.exoplayer.C9200c;
import androidx.media3.exoplayer.image.ImageOutput;
import com.google.android.exoplayer2.C16311C;
import java.lang.ref.WeakReference;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.HashSet;
import java.util.Iterator;
import java.util.List;
import java.util.Locale;
import java.util.Map;
import java.util.Objects;
import java.util.concurrent.CopyOnWriteArraySet;
import java.util.function.IntConsumer;
import p003A3.C0048c;
import p006A6.C0077c;
import p006A6.C0081g;
import p006A6.C0083i;
import p025B3.C0231c;
import p047C3.C0498L;
import p047C3.C0501O;
import p047C3.C0503Q;
import p047C3.C0519d0;
import p047C3.C0522f;
import p047C3.C0529i0;
import p047C3.C0538n;
import p047C3.C0539n0;
import p047C3.C0549w;
import p047C3.C0550x;
import p047C3.InterfaceC0546t;
import p098Ea.C1054m;
import p112F3.C1255m;
import p134G4.C1509E;
import p138G8.C1597r;
import p138G8.C1598s;
import p138G8.C1599t;
import p155H4.C1893a;
import p157H6.C1903d;
import p174I3.C2180A0;
import p174I3.C2181B;
import p174I3.C2186F;
import p174I3.C2187G;
import p174I3.C2188H;
import p174I3.C2189I;
import p174I3.C2190J;
import p174I3.C2191K;
import p174I3.C2198S;
import p174I3.C2207a0;
import p174I3.C2208b;
import p174I3.C2226k;
import p174I3.C2243s0;
import p174I3.C2246u;
import p174I3.C2248v;
import p174I3.C2249v0;
import p174I3.C2250w;
import p174I3.C2251w0;
import p174I3.C2252x;
import p174I3.C2256z;
import p174I3.C2257z0;
import p174I3.ExecutorC2199T;
import p174I3.InterfaceC2210c;
import p174I3.InterfaceC2219g0;
import p174I3.InterfaceC2255y0;
import p174I3.RunnableC2179A;
import p174I3.RunnableC2254y;
import p195J3.C2464K;
import p195J3.C2473O0;
import p195J3.C2478R0;
import p195J3.C2486Z;
import p195J3.C2505j;
import p195J3.InterfaceC2487a;
import p196J4.BinderC2721i4;
import p360R3.C4974S;
import p360R3.C4975T;
import p360R3.C4996s;
import p360R3.InterfaceC4968L;
import p360R3.InterfaceC4999v;
import p422U3.AbstractC6605v;
import p422U3.C6597n;
import p422U3.C6606w;
import p422U3.InterfaceC6600q;
import p434Uf.AbstractC6765E;
import p434Uf.AbstractC6772L;
import p434Uf.AbstractC6837z0;
import p434Uf.C6809l0;
import p441V3.InterfaceC7030d;
import p481X3.InterfaceC7647n;
import p501Y3.C7914j;
import p501Y3.InterfaceC7905a;
import p987z3.AbstractC25706G;
import p987z3.AbstractC25712M;
import p987z3.AbstractC25729h;
import p987z3.C25704E;
import p987z3.C25715P;
import p987z3.C25716Q;
import p987z3.C25721W;
import p987z3.C25727f;
import p987z3.C25736o;
import p987z3.C25738q;
import p987z3.C25739r;
import p987z3.C25742u;
import p987z3.C25744w;
import p987z3.C25745x;
import p987z3.C25746y;
import p987z3.C25747z;
import p987z3.InterfaceC25705F;

/* JADX INFO: renamed from: androidx.media3.exoplayer.c */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final class C9200c extends AbstractC25729h implements ExoPlayer {

    /* JADX INFO: renamed from: A */
    public final C0539n0 f32153A;

    /* JADX INFO: renamed from: B */
    public final long f32154B;

    /* JADX INFO: renamed from: C */
    public final C0522f<Integer> f32155C;

    /* JADX INFO: renamed from: D */
    public final C0501O f32156D;

    /* JADX INFO: renamed from: E */
    public final e f32157E;

    /* JADX INFO: renamed from: F */
    public final a f32158F;

    /* JADX INFO: renamed from: G */
    public final a f32159G;

    /* JADX INFO: renamed from: H */
    public int f32160H;

    /* JADX INFO: renamed from: I */
    public boolean f32161I;

    /* JADX INFO: renamed from: J */
    public int f32162J;

    /* JADX INFO: renamed from: K */
    public int f32163K;

    /* JADX INFO: renamed from: L */
    public boolean f32164L;

    /* JADX INFO: renamed from: M */
    public boolean f32165M;

    /* JADX INFO: renamed from: N */
    public AbstractC6772L<Integer> f32166N;

    /* JADX INFO: renamed from: O */
    public final C2257z0 f32167O;

    /* JADX INFO: renamed from: P */
    public InterfaceC4968L f32168P;

    /* JADX INFO: renamed from: Q */
    public InterfaceC25705F.a f32169Q;

    /* JADX INFO: renamed from: R */
    public C25746y f32170R;

    /* JADX INFO: renamed from: S */
    public C25746y f32171S;

    /* JADX INFO: renamed from: T */
    public Surface f32172T;

    /* JADX INFO: renamed from: U */
    public Surface f32173U;

    /* JADX INFO: renamed from: V */
    public BinderC2721i4.g f32174V;

    /* JADX INFO: renamed from: W */
    public boolean f32175W;

    /* JADX INFO: renamed from: X */
    public final int f32176X;

    /* JADX INFO: renamed from: Y */
    public C0498L f32177Y;

    /* JADX INFO: renamed from: Z */
    public C25727f f32178Z;

    /* JADX INFO: renamed from: a0 */
    public float f32179a0;

    /* JADX INFO: renamed from: b */
    public final C6606w f32180b;

    /* JADX INFO: renamed from: b0 */
    public float f32181b0;

    /* JADX INFO: renamed from: c */
    public final InterfaceC25705F.a f32182c;

    /* JADX INFO: renamed from: c0 */
    public boolean f32183c0;

    /* JADX INFO: renamed from: d */
    public final C0538n f32184d = new C0538n();

    /* JADX INFO: renamed from: d0 */
    public C0231c f32185d0;

    /* JADX INFO: renamed from: e */
    public final Context f32186e;

    /* JADX INFO: renamed from: e0 */
    public final boolean f32187e0;

    /* JADX INFO: renamed from: f */
    public final C9200c f32188f;

    /* JADX INFO: renamed from: f0 */
    public boolean f32189f0;

    /* JADX INFO: renamed from: g */
    public final InterfaceC9234j[] f32190g;

    /* JADX INFO: renamed from: g0 */
    public final int f32191g0;

    /* JADX INFO: renamed from: h */
    public final InterfaceC9234j[] f32192h;

    /* JADX INFO: renamed from: h0 */
    public boolean f32193h0;

    /* JADX INFO: renamed from: i */
    public final AbstractC6605v f32194i;

    /* JADX INFO: renamed from: i0 */
    public final C25736o f32195i0;

    /* JADX INFO: renamed from: j */
    public final InterfaceC0546t f32196j;

    /* JADX INFO: renamed from: j0 */
    public C25721W f32197j0;

    /* JADX INFO: renamed from: k */
    public final C2248v f32198k;

    /* JADX INFO: renamed from: k0 */
    public final long f32199k0;

    /* JADX INFO: renamed from: l */
    public final C9201d f32200l;

    /* JADX INFO: renamed from: l0 */
    public final long f32201l0;

    /* JADX INFO: renamed from: m */
    public final C0549w<InterfaceC25705F.c> f32202m;

    /* JADX INFO: renamed from: m0 */
    public final long f32203m0;

    /* JADX INFO: renamed from: n */
    public final CopyOnWriteArraySet<ExoPlayer.InterfaceC9195a> f32204n;

    /* JADX INFO: renamed from: n0 */
    public C25746y f32205n0;

    /* JADX INFO: renamed from: o */
    public final AbstractC25712M.b f32206o;

    /* JADX INFO: renamed from: o0 */
    public C2243s0 f32207o0;

    /* JADX INFO: renamed from: p */
    public final ArrayList f32208p;

    /* JADX INFO: renamed from: p0 */
    public int f32209p0;

    /* JADX INFO: renamed from: q */
    public final boolean f32210q;

    /* JADX INFO: renamed from: q0 */
    public long f32211q0;

    /* JADX INFO: renamed from: r */
    public final InterfaceC4999v.a f32212r;

    /* JADX INFO: renamed from: s */
    public final InterfaceC2487a f32213s;

    /* JADX INFO: renamed from: t */
    public final Looper f32214t;

    /* JADX INFO: renamed from: u */
    public final InterfaceC7030d f32215u;

    /* JADX INFO: renamed from: v */
    public final C0503Q f32216v;

    /* JADX INFO: renamed from: w */
    public final b f32217w;

    /* JADX INFO: renamed from: x */
    public final c f32218x;

    /* JADX INFO: renamed from: y */
    public final C0048c f32219y;

    /* JADX INFO: renamed from: z */
    public final C0529i0 f32220z;

    /* JADX INFO: renamed from: androidx.media3.exoplayer.c$a */
    /* JADX INFO: compiled from: MusicApp */
    public final class a {

        /* JADX INFO: renamed from: a */
        public final HashMap f32221a = new HashMap();

        /* JADX INFO: renamed from: b */
        public C2208b f32222b = C2208b.f7083b;

        /* JADX INFO: renamed from: a */
        public static void m12875a(a aVar, C2208b c2208b) {
            aVar.getClass();
            for (Map.Entry entry : new HashMap(aVar.f32221a).entrySet()) {
                InterfaceC2210c interfaceC2210c = (InterfaceC2210c) entry.getKey();
                List list = (List) entry.getValue();
                if (!m12876b(c2208b, list).equals(m12876b(aVar.f32222b, list))) {
                    interfaceC2210c.m3575a();
                }
            }
            aVar.f32222b = c2208b;
        }

        /* JADX INFO: renamed from: b */
        public static C2208b m12876b(C2208b c2208b, List list) {
            c2208b.getClass();
            Map<String, Object> map = c2208b.f7084a;
            HashMap map2 = new HashMap(map);
            HashSet hashSet = new HashSet(list);
            for (String str : map.keySet()) {
                if (!hashSet.contains(str)) {
                    map2.remove(str);
                }
            }
            return new C2208b(map2);
        }
    }

    /* JADX INFO: renamed from: androidx.media3.exoplayer.c$c */
    /* JADX INFO: compiled from: MusicApp */
    public static final class c implements InterfaceC7647n, InterfaceC7905a, C9232i.b {

        /* JADX INFO: renamed from: a */
        public InterfaceC7647n f32224a;

        /* JADX INFO: renamed from: b */
        public InterfaceC7905a f32225b;

        /* JADX INFO: renamed from: c */
        public InterfaceC7647n f32226c;

        /* JADX INFO: renamed from: d */
        public InterfaceC7905a f32227d;

        @Override // p481X3.InterfaceC7647n
        /* JADX INFO: renamed from: a */
        public final void mo3561a(long j10, long j11, C25739r c25739r, MediaFormat mediaFormat) {
            InterfaceC7647n interfaceC7647n = this.f32226c;
            if (interfaceC7647n != null) {
                interfaceC7647n.mo3561a(j10, j11, c25739r, mediaFormat);
            }
            InterfaceC7647n interfaceC7647n2 = this.f32224a;
            if (interfaceC7647n2 != null) {
                interfaceC7647n2.mo3561a(j10, j11, c25739r, mediaFormat);
            }
        }

        @Override // androidx.media3.exoplayer.C9232i.b
        public final void handleMessage(int i10, Object obj) {
            if (i10 == 7) {
                this.f32224a = (InterfaceC7647n) obj;
                return;
            }
            if (i10 == 8) {
                this.f32225b = (InterfaceC7905a) obj;
                return;
            }
            if (i10 != 10000) {
                return;
            }
            C7914j c7914j = (C7914j) obj;
            if (c7914j == null) {
                this.f32226c = null;
                this.f32227d = null;
            } else {
                this.f32226c = c7914j.getVideoFrameMetadataListener();
                this.f32227d = c7914j.getCameraMotionListener();
            }
        }

        @Override // p501Y3.InterfaceC7905a
        public final void onCameraMotion(long j10, float[] fArr) {
            InterfaceC7905a interfaceC7905a = this.f32227d;
            if (interfaceC7905a != null) {
                interfaceC7905a.onCameraMotion(j10, fArr);
            }
            InterfaceC7905a interfaceC7905a2 = this.f32225b;
            if (interfaceC7905a2 != null) {
                interfaceC7905a2.onCameraMotion(j10, fArr);
            }
        }

        @Override // p501Y3.InterfaceC7905a
        public final void onCameraMotionReset() {
            InterfaceC7905a interfaceC7905a = this.f32227d;
            if (interfaceC7905a != null) {
                interfaceC7905a.onCameraMotionReset();
            }
            InterfaceC7905a interfaceC7905a2 = this.f32225b;
            if (interfaceC7905a2 != null) {
                interfaceC7905a2.onCameraMotionReset();
            }
        }
    }

    /* JADX INFO: renamed from: androidx.media3.exoplayer.c$d */
    /* JADX INFO: compiled from: MusicApp */
    public static final class d implements InterfaceC2219g0 {

        /* JADX INFO: renamed from: a */
        public final Object f32228a;

        /* JADX INFO: renamed from: b */
        public final C4996s f32229b;

        /* JADX INFO: renamed from: c */
        public AbstractC25712M f32230c;

        public d(Object obj, C4996s c4996s) {
            this.f32228a = obj;
            this.f32229b = c4996s;
            this.f32230c = c4996s.f17022o;
        }

        @Override // p174I3.InterfaceC2219g0
        /* JADX INFO: renamed from: a */
        public final AbstractC25712M mo3595a() {
            return this.f32230c;
        }

        @Override // p174I3.InterfaceC2219g0
        public final Object getUid() {
            return this.f32228a;
        }
    }

    /* JADX INFO: renamed from: androidx.media3.exoplayer.c$e */
    /* JADX INFO: compiled from: MusicApp */
    public final class e {

        /* JADX INFO: renamed from: a */
        public final WeakReference<Context> f32231a;

        /* JADX INFO: renamed from: b */
        public final C2198S f32232b;

        /* JADX WARN: Type inference failed for: r0v1, types: [I3.S] */
        public e(Context context) {
            this.f32231a = new WeakReference<>(context);
            ?? r10 = new IntConsumer() { // from class: I3.S
                @Override // java.util.function.IntConsumer
                public final void accept(int i10) {
                    C9200c c9200c = C9200c.this;
                    if (c9200c.f32193h0) {
                        return;
                    }
                    c9200c.m12856E0(1, 19, Integer.valueOf(i10));
                }
            };
            this.f32232b = r10;
            context.registerDeviceIdChangeListener(new ExecutorC2199T(C9200c.this.f32216v.createHandler(C9200c.this.f32214t, null)), r10);
        }
    }

    static {
        C25745x.m32169a("media3.exoplayer");
    }

    /* JADX WARN: Multi-variable type inference failed */
    @SuppressLint({"HandlerLeak"})
    public C9200c(ExoPlayer.C9196b c9196b) {
        int i10 = 0;
        try {
            C0550x.m1061f("Init " + Integer.toHexString(System.identityHashCode(this)) + " [AndroidXMedia3/1.10.1] [" + C0519d0.f1717e + "]");
            Context context = c9196b.f32083a;
            this.f32186e = context.getApplicationContext();
            C1893a c1893a = c9196b.f32090h;
            C0503Q c0503q = c9196b.f32084b;
            c1893a.getClass();
            this.f32213s = new C2464K(c0503q);
            this.f32191g0 = c9196b.f32092j;
            this.f32178Z = c9196b.f32093k;
            this.f32176X = c9196b.f32094l;
            this.f32183c0 = false;
            this.f32154B = c9196b.f32103u;
            b bVar = new b();
            this.f32217w = bVar;
            this.f32218x = new c();
            Handler handler = new Handler(c9196b.f32091i);
            InterfaceC2255y0 interfaceC2255y0 = (InterfaceC2255y0) c9196b.f32085c.get();
            InterfaceC9234j[] interfaceC9234jArrMo3598a = interfaceC2255y0.mo3598a(handler, bVar, bVar, bVar, bVar);
            this.f32190g = interfaceC9234jArrMo3598a;
            C1255m.m2211y(interfaceC9234jArrMo3598a.length > 0);
            this.f32192h = new InterfaceC9234j[interfaceC9234jArrMo3598a.length];
            int i11 = 0;
            while (true) {
                InterfaceC9234j[] interfaceC9234jArr = this.f32192h;
                if (i11 >= interfaceC9234jArr.length) {
                    break;
                }
                interfaceC2255y0.mo3599b(this.f32190g[i11]);
                interfaceC9234jArr[i11] = null;
                i11++;
            }
            AbstractC6605v abstractC6605v = (AbstractC6605v) c9196b.f32087e.get();
            this.f32194i = abstractC6605v;
            this.f32212r = c9196b.f32086d.get();
            InterfaceC7030d interfaceC7030d = (InterfaceC7030d) c9196b.f32089g.get();
            this.f32215u = interfaceC7030d;
            this.f32210q = c9196b.f32095m;
            C2180A0 c2180a0 = c9196b.f32096n;
            this.f32199k0 = c9196b.f32098p;
            this.f32201l0 = c9196b.f32099q;
            this.f32203m0 = c9196b.f32100r;
            this.f32167O = c9196b.f32097o;
            Looper looper = c9196b.f32091i;
            this.f32214t = looper;
            this.f32216v = c0503q;
            this.f32188f = this;
            this.f32202m = new C0549w<>(looper, c0503q, new C2246u(this));
            CopyOnWriteArraySet<ExoPlayer.InterfaceC9195a> copyOnWriteArraySet = new CopyOnWriteArraySet<>();
            this.f32204n = copyOnWriteArraySet;
            this.f32208p = new ArrayList();
            this.f32168P = new InterfaceC4968L.a();
            InterfaceC9234j[] interfaceC9234jArr2 = this.f32190g;
            C6606w c6606w = new C6606w(new C2251w0[interfaceC9234jArr2.length], new InterfaceC6600q[interfaceC9234jArr2.length], C25716Q.f88600b, null);
            this.f32180b = c6606w;
            this.f32206o = new AbstractC25712M.b();
            SparseBooleanArray sparseBooleanArray = new SparseBooleanArray();
            for (int i12 : new int[]{1, 2, 3, 13, 14, 15, 16, 17, 18, 19, 31, 20, 30, 21, 35, 22, 24, 27, 28, 32}) {
                C1255m.m2211y(!false);
                sparseBooleanArray.append(i12, true);
            }
            if (abstractC6605v instanceof C6597n) {
                C1255m.m2211y(!false);
                sparseBooleanArray.append(29, true);
            }
            C1255m.m2211y(!false);
            C25738q c25738q = new C25738q(sparseBooleanArray);
            this.f32182c = new InterfaceC25705F.a(c25738q);
            SparseBooleanArray sparseBooleanArray2 = new SparseBooleanArray();
            for (int i13 = 0; i13 < c25738q.f88763a.size(); i13++) {
                int iM32149b = c25738q.m32149b(i13);
                C1255m.m2211y(!false);
                sparseBooleanArray2.append(iM32149b, true);
            }
            C1255m.m2211y(!false);
            sparseBooleanArray2.append(4, true);
            C1255m.m2211y(!false);
            sparseBooleanArray2.append(10, true);
            C1255m.m2211y(!false);
            this.f32169Q = new InterfaceC25705F.a(new C25738q(sparseBooleanArray2));
            this.f32196j = c0503q.createHandler(looper, null);
            C2248v c2248v = new C2248v(this, i10);
            this.f32198k = c2248v;
            this.f32207o0 = C2243s0.m3602k(c6606w);
            this.f32213s.mo3893c(this, looper);
            final C2478R0 c2478r0 = new C2478R0(c9196b.f32081B);
            Context context2 = this.f32186e;
            InterfaceC9234j[] interfaceC9234jArr3 = this.f32190g;
            InterfaceC9234j[] interfaceC9234jArr4 = this.f32192h;
            c9196b.f32088f.getClass();
            C9201d c9201d = new C9201d(context2, interfaceC9234jArr3, interfaceC9234jArr4, abstractC6605v, c6606w, new C9199b(), interfaceC7030d, this.f32160H, this.f32161I, this.f32213s, c2180a0, c9196b.f32101s, c9196b.f32102t, looper, c0503q, c2248v, c2478r0, this.f32218x, c9196b.f32082C);
            InterfaceC0546t interfaceC0546t = c9201d.f32269h;
            this.f32200l = c9201d;
            Looper looper2 = c9201d.f32274k;
            this.f32179a0 = 1.0f;
            this.f32160H = 0;
            C25746y c25746y = C25746y.f89063L;
            this.f32170R = c25746y;
            this.f32171S = c25746y;
            this.f32205n0 = c25746y;
            this.f32209p0 = -1;
            this.f32185d0 = C0231c.f850d;
            this.f32187e0 = true;
            mo4094Y(this.f32213s);
            interfaceC7030d.mo9529a(new Handler(looper), this.f32213s);
            copyOnWriteArraySet.add(this.f32217w);
            int i14 = Build.VERSION.SDK_INT;
            if (i14 >= 31) {
                final Context context3 = this.f32186e;
                final boolean z10 = c9196b.f32108z;
                c0503q.createHandler(c9201d.f32274k, null).post(new Runnable() { // from class: I3.L
                    @Override // java.lang.Runnable
                    public final void run() {
                        Context context4 = context3;
                        boolean z11 = z10;
                        C9200c c9200c = this;
                        C2478R0 c2478r1 = c2478r0;
                        MediaMetricsManager mediaMetricsManagerM3966a = C2486Z.m3966a(context4.getSystemService("media_metrics"));
                        C2473O0 c2473o0 = mediaMetricsManagerM3966a == null ? null : new C2473O0(context4, mediaMetricsManagerM3966a.createPlaybackSession());
                        if (c2473o0 == null) {
                            C0550x.m1062g("MediaMetricsService unavailable.");
                            return;
                        }
                        if (z11) {
                            c9200c.getClass();
                            c9200c.f32213s.mo3894d(c2473o0);
                        }
                        LogSessionId sessionId = c2473o0.f8007d.getSessionId();
                        synchronized (c2478r1) {
                            C2478R0.a aVar = c2478r1.f8038b;
                            aVar.getClass();
                            LogSessionId logSessionId = aVar.f8039a;
                            LogSessionId unused = LogSessionId.LOG_SESSION_ID_NONE;
                            C1255m.m2211y(logSessionId.equals(LogSessionId.LOG_SESSION_ID_NONE));
                            aVar.f8039a = sessionId;
                        }
                    }
                });
            }
            int i15 = 0;
            C0522f<Integer> c0522f = new C0522f<>(0, looper2, looper, c0503q, new C2250w(this, i15));
            this.f32155C = c0522f;
            c0522f.m1013a(new RunnableC2254y(this, i15));
            C0048c c0048c = new C0048c(c9196b.f32083a, looper2, c9196b.f32091i, this.f32217w, c0503q);
            this.f32219y = c0048c;
            c0048c.m130a();
            boolean z11 = (c9196b.f32104v == Integer.MAX_VALUE || c9196b.f32105w == Integer.MAX_VALUE || c9196b.f32106x == Integer.MAX_VALUE || c9196b.f32107y == Integer.MAX_VALUE) ? 0 : 1;
            C0529i0 c0529i0 = new C0529i0(context, looper2, c0503q);
            this.f32220z = c0529i0;
            if (c0529i0.f1758d != z11) {
                c0529i0.f1758d = z11;
                c0529i0.m1022a(z11, c0529i0.f1759e);
            }
            C0539n0 c0539n0 = new C0539n0(context, looper2, c0503q);
            this.f32153A = c0539n0;
            boolean z12 = z11 == 2;
            if (c0539n0.f1788d != z12) {
                c0539n0.f1788d = z12;
                c0539n0.m1039a(z12, c0539n0.f1789e);
            }
            this.f32195i0 = C25736o.f88738e;
            this.f32197j0 = C25721W.f88614d;
            this.f32177Y = C0498L.f1634c;
            this.f32157E = i14 >= 34 ? new e(context) : null;
            this.f32158F = new a();
            this.f32159G = new a();
            this.f32156D = new C0501O(this, this.f32217w, this.f32216v, c9196b.f32104v, c9196b.f32105w, c9196b.f32106x, c9196b.f32107y);
            interfaceC0546t.obtainMessage(38, this.f32167O).m920b();
            interfaceC0546t.obtainMessage(31, 0, 0, this.f32178Z).m920b();
            m12856E0(1, 3, this.f32178Z);
            m12856E0(2, 4, Integer.valueOf(this.f32176X));
            m12856E0(2, 5, 0);
            m12856E0(1, 9, Boolean.valueOf(this.f32183c0));
            m12856E0(6, 8, this.f32218x);
            m12856E0(-1, 16, Integer.valueOf(this.f32191g0));
        } finally {
            this.f32184d.m1038d();
        }
    }

    /* JADX INFO: renamed from: x0 */
    public static long m12850x0(C2243s0 c2243s0) {
        AbstractC25712M.d dVar = new AbstractC25712M.d();
        AbstractC25712M.b bVar = new AbstractC25712M.b();
        c2243s0.f7212a.mo3568g(c2243s0.f7213b.f17038a, bVar);
        long j10 = c2243s0.f7214c;
        if (j10 != C16311C.TIME_UNSET) {
            return bVar.f88428e + j10;
        }
        return c2243s0.f7212a.mo3571m(bVar.f88426c, dVar, 0L).f88465m;
    }

    /* JADX INFO: renamed from: y0 */
    public static C2243s0 m12851y0(C2243s0 c2243s0, int i10) {
        C2243s0 c2243s0M3610h = c2243s0.m3610h(i10);
        return (i10 == 1 || i10 == 4) ? c2243s0M3610h.m3604b(false) : c2243s0M3610h;
    }

    @Override // p987z3.InterfaceC25705F
    /* JADX INFO: renamed from: A */
    public final C25716Q mo4070A() {
        m12864M0();
        return this.f32207o0.f7220i.f22337d;
    }

    /* JADX INFO: renamed from: A0 */
    public final Pair<Object, Long> m12852A0(AbstractC25712M abstractC25712M, int i10, long j10) {
        if (abstractC25712M.m32091p()) {
            this.f32209p0 = i10;
            if (j10 == C16311C.TIME_UNSET) {
                j10 = 0;
            }
            this.f32211q0 = j10;
            return null;
        }
        if (i10 == -1 || i10 >= abstractC25712M.mo3618o()) {
            i10 = abstractC25712M.mo3563a(this.f32161I);
            j10 = C0519d0.m991e0(abstractC25712M.mo3571m(i10, this.f88680a, 0L).f88465m);
        }
        return abstractC25712M.m32088i(this.f88680a, this.f32206o, i10, C0519d0.m969N(j10));
    }

    /* JADX INFO: renamed from: B0 */
    public final void m12853B0(final int i10, final int i11) {
        C0498L c0498l = this.f32177Y;
        if (i10 == c0498l.f1635a && i11 == c0498l.f1636b) {
            return;
        }
        this.f32177Y = new C0498L(i10, i11);
        this.f32202m.m1055f(24, new C0549w.a() { // from class: I3.s
            @Override // p047C3.C0549w.a
            public final void invoke(Object obj) {
                ((InterfaceC25705F.c) obj).onSurfaceSizeChanged(i10, i11);
            }
        });
        m12856E0(2, 14, new C0498L(i10, i11));
    }

    @Override // p987z3.InterfaceC25705F
    /* JADX INFO: renamed from: C */
    public final C0231c mo4072C() {
        m12864M0();
        return this.f32185d0;
    }

    /* JADX INFO: renamed from: C0 */
    public final C2243s0 m12854C0(C2243s0 c2243s0, int i10, int i11) {
        ArrayList arrayList;
        int iM12872v0 = m12872v0(c2243s0);
        long jM12870t0 = m12870t0(c2243s0);
        this.f32162J++;
        int i12 = i11 - 1;
        while (true) {
            arrayList = this.f32208p;
            if (i12 < i10) {
                break;
            }
            arrayList.remove(i12);
            i12--;
        }
        this.f32168P = this.f32168P.cloneAndRemove(i10, i11);
        C2249v0 c2249v0 = new C2249v0(arrayList, this.f32168P);
        AbstractC25712M abstractC25712M = c2243s0.f7212a;
        C2243s0 c2243s0M12874z0 = m12874z0(c2243s0, c2249v0, m12873w0(abstractC25712M, c2249v0, iM12872v0, jM12870t0));
        int i13 = c2243s0M12874z0.f7216e;
        if (i13 != 1 && i13 != 4 && iM12872v0 >= i10 && iM12872v0 < i11) {
            if (C9201d.m12878T(this.f88680a, this.f32206o, this.f32160H, this.f32161I, c2243s0.f7213b.f17038a, abstractC25712M, c2249v0) == -1) {
                c2243s0M12874z0 = m12851y0(c2243s0M12874z0, 4);
            }
        }
        this.f32200l.f32269h.obtainMessage(20, i10, i11, this.f32168P).m920b();
        return c2243s0M12874z0;
    }

    @Override // p987z3.InterfaceC25705F
    @Deprecated
    /* JADX INFO: renamed from: D */
    public final void mo4073D(boolean z10) {
        m12864M0();
    }

    /* JADX INFO: renamed from: D0 */
    public final void m12855D0() {
        BinderC2721i4.g gVar = this.f32174V;
        if (gVar != null) {
            gVar.removeCallback(this.f32217w);
            this.f32174V = null;
        }
    }

    @Override // p987z3.InterfaceC25705F
    /* JADX INFO: renamed from: E */
    public final void mo4074E(C25746y c25746y) {
        m12864M0();
        c25746y.getClass();
        if (c25746y.equals(this.f32171S)) {
            return;
        }
        this.f32171S = c25746y;
        this.f32202m.m1055f(15, new C0077c(this));
    }

    /* JADX INFO: renamed from: E0 */
    public final void m12856E0(int i10, int i11, Object obj) {
        for (InterfaceC9234j interfaceC9234j : this.f32190g) {
            if (i10 == -1 || interfaceC9234j.getTrackType() == i10) {
                C9232i c9232iM12869s0 = m12869s0(interfaceC9234j);
                C1255m.m2211y(!c9232iM12869s0.f32540f);
                c9232iM12869s0.f32537c = i11;
                C1255m.m2211y(!c9232iM12869s0.f32540f);
                c9232iM12869s0.f32538d = obj;
                c9232iM12869s0.m13038b();
            }
        }
        for (InterfaceC9234j interfaceC9234j2 : this.f32192h) {
            if (interfaceC9234j2 != null && (i10 == -1 || interfaceC9234j2.getTrackType() == i10)) {
                C9232i c9232iM12869s1 = m12869s0(interfaceC9234j2);
                C1255m.m2211y(!c9232iM12869s1.f32540f);
                c9232iM12869s1.f32537c = i11;
                C1255m.m2211y(!c9232iM12869s1.f32540f);
                c9232iM12869s1.f32538d = obj;
                c9232iM12869s1.m13038b();
            }
        }
    }

    @Override // p987z3.InterfaceC25705F
    /* JADX INFO: renamed from: F */
    public final void mo4075F() {
        m12864M0();
        if (this.f32179a0 != 0.0f) {
            setVolume(0.0f);
        }
    }

    /* JADX WARN: Code duplicated, block: B:21:0x008d  */
    /* JADX WARN: Code duplicated, block: B:22:0x008f  */
    /* JADX WARN: Code duplicated, block: B:24:0x0096  */
    /* JADX WARN: Code duplicated, block: B:25:0x0098  */
    /* JADX WARN: Code duplicated, block: B:27:0x009b A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:29:0x009e  */
    /* JADX WARN: Code duplicated, block: B:35:0x00da  */
    /* JADX INFO: renamed from: F0 */
    public final void m12857F0(ArrayList arrayList, int i10, long j10, boolean z10) {
        long j11;
        int i11;
        int i12;
        C2243s0 c2243s0M12851y0;
        boolean z11;
        int iMo3563a = i10;
        int iM12872v0 = m12872v0(this.f32207o0);
        long currentPosition = getCurrentPosition();
        this.f32162J++;
        ArrayList arrayList2 = this.f32208p;
        arrayList2.clear();
        ArrayList arrayList3 = new ArrayList();
        for (int i13 = 0; i13 < arrayList.size(); i13++) {
            C9231h.c cVar = new C9231h.c((InterfaceC4999v) arrayList.get(i13), this.f32210q);
            arrayList3.add(cVar);
            arrayList2.add(i13, new d(cVar.f32503b, cVar.f32502a));
        }
        this.f32168P = this.f32168P.m7252b(arrayList3.size());
        C2249v0 c2249v0 = new C2249v0(arrayList2, this.f32168P);
        boolean zM32091p = c2249v0.m32091p();
        int i14 = c2249v0.f7241h;
        if (!zM32091p && iMo3563a >= i14) {
            throw new C25742u();
        }
        if (!z10) {
            if (iMo3563a == -1) {
                i11 = iM12872v0;
                j11 = currentPosition;
            } else {
                j11 = j10;
            }
            C2243s0 c2243s0M12874z0 = m12874z0(this.f32207o0, c2249v0, m12852A0(c2249v0, i11, j11));
            i12 = c2243s0M12874z0.f7216e;
            if (i12 == 1) {
                i12 = 1;
            } else if (!c2249v0.m32091p()) {
                i12 = 4;
            } else if (i11 != -1) {
                if (i11 >= i14) {
                    i12 = 4;
                } else {
                    i12 = 2;
                }
            }
            c2243s0M12851y0 = m12851y0(c2243s0M12874z0, i12);
            long jM969N = C0519d0.m969N(j11);
            InterfaceC4968L interfaceC4968L = this.f32168P;
            C9201d c9201d = this.f32200l;
            c9201d.getClass();
            c9201d.f32269h.obtainMessage(17, new C9201d.b(arrayList3, interfaceC4968L, i11, jM969N)).m920b();
            if (!this.f32207o0.f7213b.f17038a.equals(c2243s0M12851y0.f7213b.f17038a) || this.f32207o0.f7212a.m32091p()) {
                z11 = false;
            } else {
                z11 = true;
            }
            m12862K0(c2243s0M12851y0, 0, z11, 4, m12871u0(c2243s0M12851y0), -1, false);
        }
        iMo3563a = c2249v0.mo3563a(this.f32161I);
        j11 = C16311C.TIME_UNSET;
        i11 = iMo3563a;
        C2243s0 c2243s0M12874z1 = m12874z0(this.f32207o0, c2249v0, m12852A0(c2249v0, i11, j11));
        i12 = c2243s0M12874z1.f7216e;
        if (i12 == 1) {
            i12 = 1;
        } else if (!c2249v0.m32091p()) {
            i12 = 4;
        } else if (i11 != -1) {
            if (i11 >= i14) {
                i12 = 4;
            } else {
                i12 = 2;
            }
        }
        c2243s0M12851y0 = m12851y0(c2243s0M12874z1, i12);
        long jM969N2 = C0519d0.m969N(j11);
        InterfaceC4968L interfaceC4968L2 = this.f32168P;
        C9201d c9201d2 = this.f32200l;
        c9201d2.getClass();
        c9201d2.f32269h.obtainMessage(17, new C9201d.b(arrayList3, interfaceC4968L2, i11, jM969N2)).m920b();
        if (this.f32207o0.f7213b.f17038a.equals(c2243s0M12851y0.f7213b.f17038a)) {
            z11 = false;
        } else {
            z11 = false;
        }
        m12862K0(c2243s0M12851y0, 0, z11, 4, m12871u0(c2243s0M12851y0), -1, false);
    }

    @Override // p987z3.InterfaceC25705F
    @Deprecated
    /* JADX INFO: renamed from: G */
    public final void mo4076G() {
        m12864M0();
    }

    /* JADX INFO: renamed from: G0 */
    public final void m12858G0(Surface surface) {
        Surface surface2 = this.f32172T;
        boolean zM1037c = true;
        boolean z10 = (surface2 == null || surface2 == surface) ? false : true;
        long j10 = z10 ? this.f32154B : -9223372036854775807L;
        C9201d c9201d = this.f32200l;
        if (!c9201d.f32278m0 && c9201d.f32274k.getThread().isAlive()) {
            C0538n c0538n = new C0538n(c9201d.f32247Q);
            c9201d.f32269h.obtainMessage(30, new Pair(surface, c0538n)).m920b();
            if (j10 != C16311C.TIME_UNSET) {
                zM1037c = c0538n.m1037c(j10);
            }
        }
        if (z10) {
            Surface surface3 = this.f32172T;
            Surface surface4 = this.f32173U;
            if (surface3 == surface4) {
                surface4.release();
                this.f32173U = null;
            }
        }
        this.f32172T = surface;
        if (zM1037c) {
            return;
        }
        m12859H0(new C2226k(2, new C2207a0("Detaching surface timed out."), 1003));
    }

    @Override // p987z3.InterfaceC25705F
    /* JADX INFO: renamed from: H */
    public final C25715P mo4077H() {
        m12864M0();
        C25715P c25715pMo8934a = this.f32194i.mo8934a();
        return this.f32165M ? c25715pMo8934a.mo8944a().mo8949f(this.f32166N).mo8947b() : c25715pMo8934a;
    }

    /* JADX INFO: renamed from: H0 */
    public final void m12859H0(C2226k c2226k) {
        C2243s0 c2243s0 = this.f32207o0;
        C2243s0 c2243s0M3605c = c2243s0.m3605c(c2243s0.f7213b);
        c2243s0M3605c.f7228q = c2243s0M3605c.f7230s;
        c2243s0M3605c.f7229r = 0L;
        C2243s0 c2243s0M12851y0 = m12851y0(c2243s0M3605c, 1);
        if (c2226k != null) {
            c2243s0M12851y0 = c2243s0M12851y0.m3608f(c2226k);
        }
        this.f32162J++;
        this.f32200l.f32269h.obtainMessage(6).m920b();
        m12862K0(c2243s0M12851y0, 0, false, 5, C16311C.TIME_UNSET, -1, false);
    }

    /* JADX INFO: renamed from: I0 */
    public final void m12860I0() {
        InterfaceC25705F.a aVar = this.f32169Q;
        int i10 = C0519d0.f1713a;
        C9200c c9200c = this.f32188f;
        boolean zIsPlayingAd = c9200c.isPlayingAd();
        boolean zMo4116k = c9200c.mo4116k();
        boolean zM32132d = c9200c.m32132d();
        boolean zMo4071B = c9200c.mo4071B();
        boolean zMo4119l0 = c9200c.mo4119l0();
        boolean zMo4112i = c9200c.mo4112i();
        boolean zM32091p = c9200c.getCurrentTimeline().m32091p();
        InterfaceC25705F.a.C26306a c26306a = new InterfaceC25705F.a.C26306a();
        c26306a.f88379a.m32151b(this.f32182c.f88377a);
        boolean z10 = !zIsPlayingAd;
        c26306a.m32079a(4, z10);
        c26306a.m32079a(5, zMo4116k && !zIsPlayingAd);
        c26306a.m32079a(6, zM32132d && !zIsPlayingAd);
        c26306a.m32079a(7, !zM32091p && (zM32132d || !zMo4119l0 || zMo4116k) && !zIsPlayingAd);
        c26306a.m32079a(8, zMo4071B && !zIsPlayingAd);
        c26306a.m32079a(9, !zM32091p && (zMo4071B || (zMo4119l0 && zMo4112i)) && !zIsPlayingAd);
        c26306a.m32079a(10, z10);
        c26306a.m32079a(11, zMo4116k && !zIsPlayingAd);
        c26306a.m32079a(12, zMo4116k && !zIsPlayingAd);
        InterfaceC25705F.a aVarM32080b = c26306a.m32080b();
        this.f32169Q = aVarM32080b;
        if (aVarM32080b.equals(aVar)) {
            return;
        }
        this.f32202m.m1052c(13, new C2181B(this));
    }

    @Override // p987z3.InterfaceC25705F
    /* JADX INFO: renamed from: J */
    public final int mo4079J() {
        m12864M0();
        return 0;
    }

    /* JADX INFO: renamed from: J0 */
    public final void m12861J0(boolean z10, int i10) {
        int i11;
        if (this.f32165M) {
            i11 = 4;
        } else {
            i11 = (this.f32207o0.f7225n != 1 || z10) ? 0 : 1;
        }
        C2243s0 c2243s0M3603a = this.f32207o0;
        if (c2243s0M3603a.f7223l == z10 && c2243s0M3603a.f7225n == i11 && c2243s0M3603a.f7224m == i10) {
            return;
        }
        this.f32162J++;
        if (c2243s0M3603a.f7227p) {
            c2243s0M3603a = c2243s0M3603a.m3603a();
        }
        C2243s0 c2243s0M3607e = c2243s0M3603a.m3607e(i10, i11, z10);
        this.f32200l.f32269h.obtainMessage(1, z10 ? 1 : 0, i10 | (i11 << 4)).m920b();
        m12862K0(c2243s0M3607e, 0, false, 5, C16311C.TIME_UNSET, -1, false);
    }

    /* JADX WARN: Code duplicated, block: B:100:0x02c1  */
    /* JADX WARN: Code duplicated, block: B:102:0x02c9  */
    /* JADX WARN: Code duplicated, block: B:105:0x02da  */
    /* JADX WARN: Code duplicated, block: B:107:0x02eb  */
    /* JADX WARN: Code duplicated, block: B:110:0x02fc  */
    /* JADX WARN: Code duplicated, block: B:112:0x0311  */
    /* JADX WARN: Code duplicated, block: B:114:0x0322  */
    /* JADX WARN: Code duplicated, block: B:117:0x0333  */
    /* JADX WARN: Code duplicated, block: B:119:0x0341  */
    /* JADX WARN: Code duplicated, block: B:123:0x0355  */
    /* JADX WARN: Code duplicated, block: B:126:0x0367  */
    /* JADX WARN: Code duplicated, block: B:129:0x037d  */
    /* JADX WARN: Code duplicated, block: B:132:0x0393  */
    /* JADX WARN: Code duplicated, block: B:135:0x03ae  */
    /* JADX WARN: Code duplicated, block: B:138:0x03ba A[LOOP:0: B:136:0x03b4->B:138:0x03ba, LOOP_END] */
    /* JADX WARN: Code duplicated, block: B:139:0x03c4 A[ORIG_RETURN, RETURN] */
    /* JADX WARN: Code duplicated, block: B:36:0x00e6  */
    /* JADX WARN: Code duplicated, block: B:38:0x00ee  */
    /* JADX WARN: Code duplicated, block: B:39:0x0107  */
    /* JADX WARN: Code duplicated, block: B:41:0x010d  */
    /* JADX WARN: Code duplicated, block: B:45:0x011a  */
    /* JADX WARN: Code duplicated, block: B:48:0x012a  */
    /* JADX WARN: Code duplicated, block: B:51:0x0137 A[LOOP:2: B:49:0x0132->B:51:0x0137, LOOP_END] */
    /* JADX WARN: Code duplicated, block: B:56:0x0160  */
    /* JADX WARN: Code duplicated, block: B:57:0x0162  */
    /* JADX WARN: Code duplicated, block: B:60:0x016a  */
    /* JADX WARN: Code duplicated, block: B:61:0x016c  */
    /* JADX WARN: Code duplicated, block: B:64:0x0172  */
    /* JADX WARN: Code duplicated, block: B:67:0x017b  */
    /* JADX WARN: Code duplicated, block: B:68:0x017d  */
    /* JADX WARN: Code duplicated, block: B:70:0x0181  */
    /* JADX WARN: Code duplicated, block: B:72:0x0191  */
    /* JADX WARN: Code duplicated, block: B:74:0x019e  */
    /* JADX WARN: Code duplicated, block: B:75:0x01d0  */
    /* JADX WARN: Code duplicated, block: B:77:0x01e2  */
    /* JADX WARN: Code duplicated, block: B:79:0x01ea  */
    /* JADX WARN: Code duplicated, block: B:80:0x01f9  */
    /* JADX WARN: Code duplicated, block: B:82:0x0200  */
    /* JADX WARN: Code duplicated, block: B:84:0x0208  */
    /* JADX WARN: Code duplicated, block: B:86:0x020e  */
    /* JADX WARN: Code duplicated, block: B:88:0x0216  */
    /* JADX WARN: Code duplicated, block: B:89:0x021d  */
    /* JADX WARN: Code duplicated, block: B:92:0x024d  */
    /* JADX WARN: Code duplicated, block: B:94:0x027b  */
    /* JADX WARN: Code duplicated, block: B:97:0x0292  */
    /* JADX WARN: Code duplicated, block: B:98:0x029f  */
    /* JADX INFO: renamed from: K0 */
    public final void m12862K0(final C2243s0 c2243s0, final int i10, boolean z10, int i11, long j10, int i12, boolean z11) {
        int i13;
        int i14;
        int i15;
        Pair pair;
        int i16;
        boolean zBooleanValue;
        int iIntValue;
        C25744w c25744w;
        C25746y.a aVarM32171a;
        List<C25747z> list;
        int i17;
        C25747z c25747z;
        int i18;
        C25747z.a[] aVarArr;
        boolean zEquals;
        int i19;
        int i20;
        int i21;
        C6606w c6606w;
        C6606w c6606w2;
        Iterator<ExoPlayer.InterfaceC9195a> it;
        AbstractC25712M.b bVar;
        int i22;
        int i23;
        Object obj;
        C25744w c25744w2;
        Object obj2;
        long j11;
        long j12;
        long jM12850x0;
        long jM12850x1;
        int iMo4095Z;
        int currentPeriodIndex;
        Object obj3;
        C25744w c25744w3;
        Object obj4;
        long jM991e0;
        long jM991e1;
        C2243s0 c2243s1 = this.f32207o0;
        this.f32207o0 = c2243s0;
        boolean zEquals2 = c2243s1.f7212a.equals(c2243s0.f7212a);
        AbstractC25712M abstractC25712M = c2243s1.f7212a;
        AbstractC25712M abstractC25712M2 = c2243s0.f7212a;
        if (!abstractC25712M2.m32091p() || !abstractC25712M.m32091p()) {
            i13 = 3;
            if (abstractC25712M2.m32091p() != abstractC25712M.m32091p()) {
                pair = new Pair(Boolean.TRUE, 3);
            } else {
                InterfaceC4999v.b bVar2 = c2243s1.f7213b;
                Object obj5 = bVar2.f17038a;
                i14 = 2;
                AbstractC25712M.b bVar3 = this.f32206o;
                int i24 = abstractC25712M.mo3568g(obj5, bVar3).f88426c;
                AbstractC25712M.d dVar = this.f88680a;
                Object obj6 = abstractC25712M.mo3571m(i24, dVar, 0L).f88453a;
                InterfaceC4999v.b bVar4 = c2243s0.f7213b;
                i15 = 0;
                if (!obj6.equals(abstractC25712M2.mo3571m(abstractC25712M2.mo3568g(bVar4.f17038a, bVar3).f88426c, dVar, 0L).f88453a)) {
                    if (z10 && i11 == 0) {
                        i16 = 1;
                    } else if (z10 && i11 == 1) {
                        i16 = 2;
                    } else {
                        if (zEquals2) {
                            throw new IllegalStateException();
                        }
                        i16 = 3;
                    }
                    pair = new Pair(Boolean.TRUE, Integer.valueOf(i16));
                } else if (z10 && i11 == 0 && bVar2.f17041d < bVar4.f17041d) {
                    pair = new Pair(Boolean.TRUE, 0);
                } else {
                    pair = (z10 && i11 == 1 && z11) ? new Pair(Boolean.TRUE, 2) : new Pair(Boolean.FALSE, -1);
                }
            }
            zBooleanValue = ((Boolean) pair.first).booleanValue();
            iIntValue = ((Integer) pair.second).intValue();
            if (zBooleanValue) {
                if (c2243s0.f7212a.m32091p()) {
                    c25744w = null;
                } else {
                    c25744w = c2243s0.f7212a.mo3571m(c2243s0.f7212a.mo3568g(c2243s0.f7213b.f17038a, this.f32206o).f88426c, this.f88680a, 0L).f88455c;
                }
                this.f32205n0 = C25746y.f89063L;
            } else {
                c25744w = null;
            }
            if (zBooleanValue || !c2243s1.f7221j.equals(c2243s0.f7221j)) {
                aVarM32171a = this.f32205n0.m32171a();
                list = c2243s0.f7221j;
                for (i17 = i15; i17 < list.size(); i17++) {
                    c25747z = list.get(i17);
                    i18 = i15;
                    while (true) {
                        aVarArr = c25747z.f89172a;
                        if (i18 < aVarArr.length) {
                            aVarArr[i18].mo26666a(aVarM32171a);
                            i18++;
                        }
                    }
                }
                this.f32205n0 = new C25746y(aVarM32171a);
            }
            C25746y c25746yM12867q0 = m12867q0();
            zEquals = c25746yM12867q0.equals(this.f32170R);
            this.f32170R = c25746yM12867q0;
            if (c2243s1.f7223l != c2243s0.f7223l) {
                i19 = 1;
            } else {
                i19 = i15;
            }
            if (c2243s1.f7216e != c2243s0.f7216e) {
                i20 = 1;
            } else {
                i20 = i15;
            }
            if (i20 == 0 || i19 != 0) {
                m12863L0();
            }
            if (c2243s1.f7218g != c2243s0.f7218g) {
                i21 = 1;
            } else {
                i21 = i15;
            }
            if (!zEquals2) {
                this.f32202m.m1052c(i15, new C0549w.a() { // from class: I3.r
                    @Override // p047C3.C0549w.a
                    public final void invoke(Object obj7) {
                        ((InterfaceC25705F.c) obj7).onTimelineChanged(c2243s0.f7212a, i10);
                    }
                });
            }
            if (z10) {
                bVar = new AbstractC25712M.b();
                if (c2243s1.f7212a.m32091p()) {
                    i22 = i12;
                    i23 = i22;
                    obj = null;
                    c25744w2 = null;
                    obj2 = null;
                } else {
                    Object obj7 = c2243s1.f7213b.f17038a;
                    c2243s1.f7212a.mo3568g(obj7, bVar);
                    int i25 = bVar.f88426c;
                    int iMo3564b = c2243s1.f7212a.mo3564b(obj7);
                    obj = c2243s1.f7212a.mo3571m(i25, this.f88680a, 0L).f88453a;
                    c25744w2 = this.f88680a.f88455c;
                    obj2 = obj7;
                    i22 = i25;
                    i23 = iMo3564b;
                }
                if (i11 == 0) {
                    if (c2243s1.f7213b.m7293b()) {
                        InterfaceC4999v.b bVar5 = c2243s1.f7213b;
                        jM12850x0 = bVar.m32092a(bVar5.f17039b, bVar5.f17040c);
                        jM12850x1 = m12850x0(c2243s1);
                    } else {
                        if (c2243s1.f7213b.f17042e != -1) {
                            jM12850x0 = m12850x0(this.f32207o0);
                        } else {
                            j11 = bVar.f88428e;
                            j12 = bVar.f88427d;
                            jM12850x0 = j11 + j12;
                        }
                        jM12850x1 = jM12850x0;
                    }
                } else if (c2243s1.f7213b.m7293b()) {
                    jM12850x0 = c2243s1.f7230s;
                    jM12850x1 = m12850x0(c2243s1);
                } else {
                    j11 = bVar.f88428e;
                    j12 = c2243s1.f7230s;
                    jM12850x0 = j11 + j12;
                    jM12850x1 = jM12850x0;
                }
                long jM991e2 = C0519d0.m991e0(jM12850x0);
                long jM991e3 = C0519d0.m991e0(jM12850x1);
                InterfaceC4999v.b bVar6 = c2243s1.f7213b;
                InterfaceC25705F.d dVar2 = new InterfaceC25705F.d(obj, i22, c25744w2, obj2, i23, jM991e2, jM991e3, bVar6.f17039b, bVar6.f17040c);
                iMo4095Z = mo4095Z();
                currentPeriodIndex = getCurrentPeriodIndex();
                if (this.f32207o0.f7212a.m32091p()) {
                    obj3 = null;
                    c25744w3 = null;
                    obj4 = null;
                } else {
                    C2243s0 c2243s2 = this.f32207o0;
                    Object obj8 = c2243s2.f7213b.f17038a;
                    c2243s2.f7212a.mo3568g(obj8, this.f32206o);
                    currentPeriodIndex = this.f32207o0.f7212a.mo3564b(obj8);
                    AbstractC25712M abstractC25712M3 = this.f32207o0.f7212a;
                    AbstractC25712M.d dVar3 = this.f88680a;
                    obj4 = obj8;
                    obj3 = abstractC25712M3.mo3571m(iMo4095Z, dVar3, 0L).f88453a;
                    c25744w3 = dVar3.f88455c;
                }
                int i26 = currentPeriodIndex;
                jM991e0 = C0519d0.m991e0(j10);
                if (this.f32207o0.f7213b.m7293b()) {
                    jM991e1 = C0519d0.m991e0(m12850x0(this.f32207o0));
                } else {
                    jM991e1 = jM991e0;
                }
                InterfaceC4999v.b bVar7 = this.f32207o0.f7213b;
                this.f32202m.m1052c(11, new C2188H(dVar2, new InterfaceC25705F.d(obj3, iMo4095Z, c25744w3, obj4, i26, jM991e0, jM991e1, bVar7.f17039b, bVar7.f17040c), i11));
            } else {
                zBooleanValue = zBooleanValue;
                zEquals = zEquals;
                i20 = i20;
            }
            if (zBooleanValue) {
                this.f32202m.m1052c(1, new C2189I(c25744w, iIntValue));
            }
            if (c2243s1.f7217f != c2243s0.f7217f) {
                this.f32202m.m1052c(10, new C1509E(c2243s0, 1));
                if (c2243s0.f7217f != null) {
                    this.f32202m.m1052c(10, new C2190J(c2243s0, 0));
                }
            }
            c6606w = c2243s1.f7220i;
            c6606w2 = c2243s0.f7220i;
            if (c6606w != c6606w2) {
                this.f32194i.mo8956c(c6606w2.f22338e);
                this.f32202m.m1052c(i14, new C2191K(c2243s0));
            }
            if (!zEquals) {
                this.f32202m.m1052c(14, new C1597r(this.f32170R, 1));
            }
            if (i21 != 0) {
                this.f32202m.m1052c(i13, new C1054m(c2243s0, 2));
            }
            if (i20 == 0 || i19 != 0) {
                this.f32202m.m1052c(-1, new C1598s(c2243s0, 1));
            }
            if (i20 != 0) {
                this.f32202m.m1052c(4, new C1599t(c2243s0, 2));
            }
            if (i19 == 0 || c2243s1.f7224m != c2243s0.f7224m) {
                this.f32202m.m1052c(5, new C2252x(c2243s0, 0));
            }
            if (c2243s1.f7225n != c2243s0.f7225n) {
                this.f32202m.m1052c(6, new C0081g(c2243s0, 1));
            }
            if (c2243s1.m3614m() != c2243s0.m3614m()) {
                this.f32202m.m1052c(7, new C2187G(c2243s0, 0));
            }
            if (!c2243s1.f7226o.equals(c2243s0.f7226o)) {
                this.f32202m.m1052c(12, new C0083i(c2243s0, 1));
            }
            m12860I0();
            this.f32202m.m1051b();
            if (c2243s1.f7227p != c2243s0.f7227p) {
                it = this.f32204n.iterator();
                while (it.hasNext()) {
                    it.next().mo12830b();
                }
            }
        }
        pair = new Pair(Boolean.FALSE, -1);
        i13 = 3;
        i14 = 2;
        i15 = 0;
        zBooleanValue = ((Boolean) pair.first).booleanValue();
        iIntValue = ((Integer) pair.second).intValue();
        if (zBooleanValue) {
            if (c2243s0.f7212a.m32091p()) {
                c25744w = c2243s0.f7212a.mo3571m(c2243s0.f7212a.mo3568g(c2243s0.f7213b.f17038a, this.f32206o).f88426c, this.f88680a, 0L).f88455c;
            } else {
                c25744w = null;
            }
            this.f32205n0 = C25746y.f89063L;
        } else {
            c25744w = null;
        }
        if (zBooleanValue) {
            aVarM32171a = this.f32205n0.m32171a();
            list = c2243s0.f7221j;
            while (i17 < list.size()) {
                c25747z = list.get(i17);
                i18 = i15;
                while (true) {
                    aVarArr = c25747z.f89172a;
                    if (i18 < aVarArr.length) {
                        aVarArr[i18].mo26666a(aVarM32171a);
                        i18++;
                    }
                }
            }
            this.f32205n0 = new C25746y(aVarM32171a);
        } else {
            aVarM32171a = this.f32205n0.m32171a();
            list = c2243s0.f7221j;
            while (i17 < list.size()) {
                c25747z = list.get(i17);
                i18 = i15;
                while (true) {
                    aVarArr = c25747z.f89172a;
                    if (i18 < aVarArr.length) {
                        aVarArr[i18].mo26666a(aVarM32171a);
                        i18++;
                    }
                }
            }
            this.f32205n0 = new C25746y(aVarM32171a);
        }
        C25746y c25746yM12867q1 = m12867q0();
        zEquals = c25746yM12867q1.equals(this.f32170R);
        this.f32170R = c25746yM12867q1;
        if (c2243s1.f7223l != c2243s0.f7223l) {
            i19 = 1;
        } else {
            i19 = i15;
        }
        if (c2243s1.f7216e != c2243s0.f7216e) {
            i20 = 1;
        } else {
            i20 = i15;
        }
        if (i20 == 0) {
            m12863L0();
        } else {
            m12863L0();
        }
        if (c2243s1.f7218g != c2243s0.f7218g) {
            i21 = 1;
        } else {
            i21 = i15;
        }
        if (!zEquals2) {
            this.f32202m.m1052c(i15, new C0549w.a() { // from class: I3.r
                @Override // p047C3.C0549w.a
                public final void invoke(Object obj9) {
                    ((InterfaceC25705F.c) obj9).onTimelineChanged(c2243s0.f7212a, i10);
                }
            });
        }
        if (z10) {
            bVar = new AbstractC25712M.b();
            if (c2243s1.f7212a.m32091p()) {
                Object obj9 = c2243s1.f7213b.f17038a;
                c2243s1.f7212a.mo3568g(obj9, bVar);
                int i27 = bVar.f88426c;
                int iMo3564b2 = c2243s1.f7212a.mo3564b(obj9);
                obj = c2243s1.f7212a.mo3571m(i27, this.f88680a, 0L).f88453a;
                c25744w2 = this.f88680a.f88455c;
                obj2 = obj9;
                i22 = i27;
                i23 = iMo3564b2;
            } else {
                i22 = i12;
                i23 = i22;
                obj = null;
                c25744w2 = null;
                obj2 = null;
            }
            if (i11 == 0) {
                if (c2243s1.f7213b.m7293b()) {
                    InterfaceC4999v.b bVar8 = c2243s1.f7213b;
                    jM12850x0 = bVar.m32092a(bVar8.f17039b, bVar8.f17040c);
                    jM12850x1 = m12850x0(c2243s1);
                } else {
                    if (c2243s1.f7213b.f17042e != -1) {
                        jM12850x0 = m12850x0(this.f32207o0);
                    } else {
                        j11 = bVar.f88428e;
                        j12 = bVar.f88427d;
                        jM12850x0 = j11 + j12;
                    }
                    jM12850x1 = jM12850x0;
                }
            } else if (c2243s1.f7213b.m7293b()) {
                jM12850x0 = c2243s1.f7230s;
                jM12850x1 = m12850x0(c2243s1);
            } else {
                j11 = bVar.f88428e;
                j12 = c2243s1.f7230s;
                jM12850x0 = j11 + j12;
                jM12850x1 = jM12850x0;
            }
            long jM991e4 = C0519d0.m991e0(jM12850x0);
            long jM991e5 = C0519d0.m991e0(jM12850x1);
            InterfaceC4999v.b bVar9 = c2243s1.f7213b;
            InterfaceC25705F.d dVar4 = new InterfaceC25705F.d(obj, i22, c25744w2, obj2, i23, jM991e4, jM991e5, bVar9.f17039b, bVar9.f17040c);
            iMo4095Z = mo4095Z();
            currentPeriodIndex = getCurrentPeriodIndex();
            if (this.f32207o0.f7212a.m32091p()) {
                C2243s0 c2243s3 = this.f32207o0;
                Object obj10 = c2243s3.f7213b.f17038a;
                c2243s3.f7212a.mo3568g(obj10, this.f32206o);
                currentPeriodIndex = this.f32207o0.f7212a.mo3564b(obj10);
                AbstractC25712M abstractC25712M4 = this.f32207o0.f7212a;
                AbstractC25712M.d dVar5 = this.f88680a;
                obj4 = obj10;
                obj3 = abstractC25712M4.mo3571m(iMo4095Z, dVar5, 0L).f88453a;
                c25744w3 = dVar5.f88455c;
            } else {
                obj3 = null;
                c25744w3 = null;
                obj4 = null;
            }
            int i28 = currentPeriodIndex;
            jM991e0 = C0519d0.m991e0(j10);
            if (this.f32207o0.f7213b.m7293b()) {
                jM991e1 = C0519d0.m991e0(m12850x0(this.f32207o0));
            } else {
                jM991e1 = jM991e0;
            }
            InterfaceC4999v.b bVar10 = this.f32207o0.f7213b;
            this.f32202m.m1052c(11, new C2188H(dVar4, new InterfaceC25705F.d(obj3, iMo4095Z, c25744w3, obj4, i28, jM991e0, jM991e1, bVar10.f17039b, bVar10.f17040c), i11));
        } else {
            zBooleanValue = zBooleanValue;
            zEquals = zEquals;
            i20 = i20;
        }
        if (zBooleanValue) {
            this.f32202m.m1052c(1, new C2189I(c25744w, iIntValue));
        }
        if (c2243s1.f7217f != c2243s0.f7217f) {
            this.f32202m.m1052c(10, new C1509E(c2243s0, 1));
            if (c2243s0.f7217f != null) {
                this.f32202m.m1052c(10, new C2190J(c2243s0, 0));
            }
        }
        c6606w = c2243s1.f7220i;
        c6606w2 = c2243s0.f7220i;
        if (c6606w != c6606w2) {
            this.f32194i.mo8956c(c6606w2.f22338e);
            this.f32202m.m1052c(i14, new C2191K(c2243s0));
        }
        if (!zEquals) {
            this.f32202m.m1052c(14, new C1597r(this.f32170R, 1));
        }
        if (i21 != 0) {
            this.f32202m.m1052c(i13, new C1054m(c2243s0, 2));
        }
        if (i20 == 0) {
            this.f32202m.m1052c(-1, new C1598s(c2243s0, 1));
        } else {
            this.f32202m.m1052c(-1, new C1598s(c2243s0, 1));
        }
        if (i20 != 0) {
            this.f32202m.m1052c(4, new C1599t(c2243s0, 2));
        }
        if (i19 == 0) {
            this.f32202m.m1052c(5, new C2252x(c2243s0, 0));
        } else {
            this.f32202m.m1052c(5, new C2252x(c2243s0, 0));
        }
        if (c2243s1.f7225n != c2243s0.f7225n) {
            this.f32202m.m1052c(6, new C0081g(c2243s0, 1));
        }
        if (c2243s1.m3614m() != c2243s0.m3614m()) {
            this.f32202m.m1052c(7, new C2187G(c2243s0, 0));
        }
        if (!c2243s1.f7226o.equals(c2243s0.f7226o)) {
            this.f32202m.m1052c(12, new C0083i(c2243s0, 1));
        }
        m12860I0();
        this.f32202m.m1051b();
        if (c2243s1.f7227p != c2243s0.f7227p) {
            it = this.f32204n.iterator();
            while (it.hasNext()) {
                it.next().mo12830b();
            }
        }
    }

    @Override // p987z3.InterfaceC25705F
    /* JADX INFO: renamed from: L */
    public final InterfaceC25705F.a mo4081L() {
        m12864M0();
        return this.f32169Q;
    }

    /* JADX INFO: renamed from: L0 */
    public final void m12863L0() {
        int playbackState = getPlaybackState();
        C0539n0 c0539n0 = this.f32153A;
        C0529i0 c0529i0 = this.f32220z;
        if (playbackState != 1) {
            if (playbackState == 2 || playbackState == 3) {
                m12864M0();
                c0529i0.m1023b(getPlayWhenReady() && !this.f32207o0.f7227p);
                c0539n0.m1040b(getPlayWhenReady());
                return;
            } else if (playbackState != 4) {
                throw new IllegalStateException();
            }
        }
        c0529i0.m1023b(false);
        c0539n0.m1040b(false);
    }

    @Override // p987z3.InterfaceC25705F
    /* JADX INFO: renamed from: M */
    public final void mo4082M(C25715P c25715p) {
        C25715P c25715pMo8947b;
        m12864M0();
        AbstractC6605v abstractC6605v = this.f32194i;
        abstractC6605v.getClass();
        if (abstractC6605v instanceof C6597n) {
            C25715P c25715pMo4077H = mo4077H();
            if (this.f32165M) {
                this.f32166N = c25715p.f88528I;
                AbstractC6772L<Integer> abstractC6772L = this.f32167O.f7265a;
                C25715P.b bVarMo8944a = c25715p.mo8944a();
                AbstractC6837z0<Integer> it = abstractC6772L.iterator();
                while (it.hasNext()) {
                    bVarMo8944a.mo8951h(it.next().intValue(), true);
                }
                c25715pMo8947b = bVarMo8944a.mo8947b();
            } else {
                c25715pMo8947b = c25715p;
            }
            if (!c25715pMo8947b.equals(abstractC6605v.mo8934a())) {
                abstractC6605v.mo8938g(c25715pMo8947b);
            }
            if (c25715pMo4077H.equals(c25715p)) {
                return;
            }
            this.f32202m.m1055f(19, new C2256z(c25715p));
        }
    }

    /* JADX INFO: renamed from: M0 */
    public final void m12864M0() {
        this.f32184d.m1036b();
        Thread threadCurrentThread = Thread.currentThread();
        Looper looper = this.f32214t;
        if (threadCurrentThread != looper.getThread()) {
            String name = Thread.currentThread().getName();
            String name2 = looper.getThread().getName();
            int i10 = C0519d0.f1713a;
            Locale locale = Locale.US;
            String strM3999e = C2505j.m3999e("Player is accessed on the wrong thread.\nCurrent thread: '", name, "'\nExpected thread: '", name2, "'\nSee https://developer.android.com/guide/topics/media/issues/player-accessed-on-wrong-thread");
            if (this.f32187e0) {
                throw new IllegalStateException(strM3999e);
            }
            C0550x.m1063h(strM3999e, this.f32189f0 ? null : new IllegalStateException());
            this.f32189f0 = true;
        }
    }

    @Override // p987z3.InterfaceC25705F
    /* JADX INFO: renamed from: N */
    public final long mo4083N() {
        m12864M0();
        return this.f32203m0;
    }

    @Override // p987z3.InterfaceC25705F
    /* JADX INFO: renamed from: O */
    public final C25721W mo4084O() {
        m12864M0();
        return this.f32197j0;
    }

    @Override // p987z3.InterfaceC25705F
    /* JADX INFO: renamed from: Q */
    public final C25736o mo4086Q() {
        m12864M0();
        return this.f32195i0;
    }

    @Override // p987z3.InterfaceC25705F
    /* JADX INFO: renamed from: R */
    public final void mo4087R(int i10, int i11) {
        m12864M0();
    }

    @Override // p987z3.InterfaceC25705F
    /* JADX INFO: renamed from: T */
    public final void mo4089T(List<C25744w> list, int i10, long j10) {
        m12864M0();
        ArrayList arrayListM12868r0 = m12868r0(list);
        m12864M0();
        m12857F0(arrayListM12868r0, i10, j10, false);
    }

    @Override // p987z3.InterfaceC25705F
    /* JADX INFO: renamed from: U */
    public final long mo4090U() {
        m12864M0();
        return this.f32201l0;
    }

    @Override // p987z3.InterfaceC25705F
    /* JADX INFO: renamed from: V */
    public final void mo4091V(int i10, List<C25744w> list) {
        m12864M0();
        ArrayList arrayListM12868r0 = m12868r0(list);
        m12864M0();
        C1255m.m2200n(i10 >= 0);
        int iMin = Math.min(i10, this.f32208p.size());
        if (!this.f32207o0.f7212a.m32091p()) {
            m12862K0(m12866p0(this.f32207o0, iMin, arrayListM12868r0), 0, false, 5, C16311C.TIME_UNSET, -1, false);
            return;
        }
        boolean z10 = this.f32209p0 == -1;
        m12864M0();
        m12857F0(arrayListM12868r0, -1, C16311C.TIME_UNSET, z10);
    }

    @Override // p987z3.InterfaceC25705F
    /* JADX INFO: renamed from: X */
    public final C25746y mo4093X() {
        m12864M0();
        return this.f32171S;
    }

    @Override // p987z3.InterfaceC25705F
    /* JADX INFO: renamed from: Y */
    public final void mo4094Y(InterfaceC25705F.c cVar) {
        cVar.getClass();
        this.f32202m.m1050a(cVar);
    }

    @Override // p987z3.InterfaceC25705F
    /* JADX INFO: renamed from: Z */
    public final int mo4095Z() {
        m12864M0();
        int iM12872v0 = m12872v0(this.f32207o0);
        if (iM12872v0 == -1) {
            return 0;
        }
        return iM12872v0;
    }

    @Override // p987z3.InterfaceC25705F
    /* JADX INFO: renamed from: b */
    public final void mo4098b(C25704E c25704e) {
        m12864M0();
        if (this.f32207o0.f7226o.equals(c25704e)) {
            return;
        }
        C2243s0 c2243s0M3609g = this.f32207o0.m3609g(c25704e);
        this.f32162J++;
        this.f32200l.f32269h.obtainMessage(4, c25704e).m920b();
        m12862K0(c2243s0M3609g, 0, false, 5, C16311C.TIME_UNSET, -1, false);
    }

    @Override // p987z3.InterfaceC25705F
    /* JADX INFO: renamed from: b0 */
    public final void mo4099b0(int i10, int i11, int i12) {
        m12864M0();
        C1255m.m2200n(i10 >= 0 && i10 <= i11 && i12 >= 0);
        ArrayList arrayList = this.f32208p;
        int size = arrayList.size();
        int iMin = Math.min(i11, size);
        int iMin2 = Math.min(i12, size - (iMin - i10));
        if (i10 >= size || i10 == iMin || i10 == iMin2) {
            return;
        }
        AbstractC25712M currentTimeline = getCurrentTimeline();
        this.f32162J++;
        C0519d0.m968M(i10, iMin, iMin2, arrayList);
        this.f32168P = this.f32168P.m7251a();
        C2249v0 c2249v0 = new C2249v0(arrayList, this.f32168P);
        C2243s0 c2243s0 = this.f32207o0;
        C2243s0 c2243s0M12874z0 = m12874z0(c2243s0, c2249v0, m12873w0(currentTimeline, c2249v0, m12872v0(c2243s0), m12870t0(this.f32207o0)));
        InterfaceC4968L interfaceC4968L = this.f32168P;
        C9201d c9201d = this.f32200l;
        c9201d.getClass();
        c9201d.f32269h.obtainMessage(19, new C9201d.c(i10, iMin, iMin2, interfaceC4968L)).m920b();
        m12862K0(c2243s0M12874z0, 0, false, 5, C16311C.TIME_UNSET, -1, false);
    }

    @Override // p987z3.InterfaceC25705F
    /* JADX INFO: renamed from: d0 */
    public final boolean mo4103d0() {
        m12864M0();
        return false;
    }

    @Override // p987z3.InterfaceC25705F
    @Deprecated
    /* JADX INFO: renamed from: e0 */
    public final void mo4105e0(int i10) {
        m12864M0();
    }

    @Override // p987z3.InterfaceC25705F
    /* JADX INFO: renamed from: f0 */
    public final void mo4107f0(BinderC2721i4.g gVar) {
        m12864M0();
        if (gVar == null) {
            m12864M0();
            m12855D0();
            m12858G0(null);
            m12853B0(0, 0);
            return;
        }
        m12855D0();
        this.f32175W = true;
        this.f32174V = gVar;
        gVar.f8735c = this.f32217w;
        Surface surface = gVar.f8733a;
        if (surface == null || !surface.isValid()) {
            m12858G0(null);
            m12853B0(0, 0);
        } else {
            m12858G0(surface);
            Rect rect = gVar.f8734b;
            m12853B0(rect.width(), rect.height());
        }
    }

    @Override // p987z3.InterfaceC25705F
    public final Looper getApplicationLooper() {
        return this.f32214t;
    }

    @Override // p987z3.InterfaceC25705F
    public final C25727f getAudioAttributes() {
        m12864M0();
        return this.f32178Z;
    }

    @Override // p987z3.InterfaceC25705F
    public final long getBufferedPosition() {
        m12864M0();
        if (!isPlayingAd()) {
            return getContentBufferedPosition();
        }
        C2243s0 c2243s0 = this.f32207o0;
        return c2243s0.f7222k.equals(c2243s0.f7213b) ? C0519d0.m991e0(this.f32207o0.f7228q) : getDuration();
    }

    @Override // p987z3.InterfaceC25705F
    public final long getContentBufferedPosition() {
        m12864M0();
        if (this.f32207o0.f7212a.m32091p()) {
            return this.f32211q0;
        }
        C2243s0 c2243s0 = this.f32207o0;
        if (c2243s0.f7222k.f17041d != c2243s0.f7213b.f17041d) {
            return C0519d0.m991e0(c2243s0.f7212a.mo3571m(mo4095Z(), this.f88680a, 0L).f88466n);
        }
        long j10 = c2243s0.f7228q;
        if (this.f32207o0.f7222k.m7293b()) {
            C2243s0 c2243s1 = this.f32207o0;
            AbstractC25712M.b bVarMo3568g = c2243s1.f7212a.mo3568g(c2243s1.f7222k.f17038a, this.f32206o);
            long jM32095d = bVarMo3568g.m32095d(this.f32207o0.f7222k.f17039b);
            j10 = jM32095d == Long.MIN_VALUE ? bVarMo3568g.f88427d : jM32095d;
        }
        C2243s0 c2243s2 = this.f32207o0;
        AbstractC25712M abstractC25712M = c2243s2.f7212a;
        Object obj = c2243s2.f7222k.f17038a;
        AbstractC25712M.b bVar = this.f32206o;
        abstractC25712M.mo3568g(obj, bVar);
        return C0519d0.m991e0(j10 + bVar.f88428e);
    }

    @Override // p987z3.InterfaceC25705F
    public final long getContentPosition() {
        m12864M0();
        return m12870t0(this.f32207o0);
    }

    @Override // p987z3.InterfaceC25705F
    public final int getCurrentAdGroupIndex() {
        m12864M0();
        if (isPlayingAd()) {
            return this.f32207o0.f7213b.f17039b;
        }
        return -1;
    }

    @Override // p987z3.InterfaceC25705F
    public final int getCurrentAdIndexInAdGroup() {
        m12864M0();
        if (isPlayingAd()) {
            return this.f32207o0.f7213b.f17040c;
        }
        return -1;
    }

    @Override // p987z3.InterfaceC25705F
    public final int getCurrentPeriodIndex() {
        m12864M0();
        if (!this.f32207o0.f7212a.m32091p()) {
            C2243s0 c2243s0 = this.f32207o0;
            return c2243s0.f7212a.mo3564b(c2243s0.f7213b.f17038a);
        }
        int i10 = this.f32209p0;
        if (i10 == -1) {
            return 0;
        }
        return i10;
    }

    @Override // p987z3.InterfaceC25705F
    public final long getCurrentPosition() {
        m12864M0();
        return C0519d0.m991e0(m12871u0(this.f32207o0));
    }

    @Override // p987z3.InterfaceC25705F
    public final AbstractC25712M getCurrentTimeline() {
        m12864M0();
        return this.f32207o0.f7212a;
    }

    @Override // p987z3.InterfaceC25705F
    public final long getDuration() {
        m12864M0();
        if (!isPlayingAd()) {
            return getContentDuration();
        }
        C2243s0 c2243s0 = this.f32207o0;
        InterfaceC4999v.b bVar = c2243s0.f7213b;
        AbstractC25712M abstractC25712M = c2243s0.f7212a;
        Object obj = bVar.f17038a;
        AbstractC25712M.b bVar2 = this.f32206o;
        abstractC25712M.mo3568g(obj, bVar2);
        return C0519d0.m991e0(bVar2.m32092a(bVar.f17039b, bVar.f17040c));
    }

    @Override // p987z3.InterfaceC25705F
    public final boolean getPlayWhenReady() {
        m12864M0();
        return this.f32207o0.f7223l;
    }

    @Override // p987z3.InterfaceC25705F
    public final C25704E getPlaybackParameters() {
        m12864M0();
        return this.f32207o0.f7226o;
    }

    @Override // p987z3.InterfaceC25705F
    public final int getPlaybackState() {
        m12864M0();
        return this.f32207o0.f7216e;
    }

    @Override // p987z3.InterfaceC25705F
    public final int getPlaybackSuppressionReason() {
        m12864M0();
        return this.f32207o0.f7225n;
    }

    @Override // p987z3.InterfaceC25705F
    public final int getRepeatMode() {
        m12864M0();
        return this.f32160H;
    }

    @Override // p987z3.InterfaceC25705F
    public final boolean getShuffleModeEnabled() {
        m12864M0();
        return this.f32161I;
    }

    @Override // p987z3.InterfaceC25705F
    public final long getTotalBufferedDuration() {
        m12864M0();
        return C0519d0.m991e0(this.f32207o0.f7229r);
    }

    @Override // p987z3.InterfaceC25705F
    public final float getVolume() {
        m12864M0();
        return this.f32179a0;
    }

    @Override // p987z3.InterfaceC25705F
    /* JADX INFO: renamed from: i0 */
    public final C25746y mo4113i0() {
        m12864M0();
        return this.f32170R;
    }

    @Override // p987z3.InterfaceC25705F
    public final boolean isLoading() {
        m12864M0();
        return this.f32207o0.f7218g;
    }

    @Override // p987z3.InterfaceC25705F
    public final boolean isPlayingAd() {
        m12864M0();
        return this.f32207o0.f7213b.m7293b();
    }

    @Override // androidx.media3.exoplayer.ExoPlayer
    public final boolean isScrubbingModeEnabled() {
        m12864M0();
        return this.f32165M;
    }

    @Override // p987z3.InterfaceC25705F
    /* JADX INFO: renamed from: j0 */
    public final void mo4115j0(List list) {
        m12864M0();
        ArrayList arrayListM12868r0 = m12868r0(list);
        m12864M0();
        m12857F0(arrayListM12868r0, -1, C16311C.TIME_UNSET, true);
    }

    @Override // p987z3.InterfaceC25705F
    /* JADX INFO: renamed from: k0 */
    public final long mo4117k0() {
        m12864M0();
        return this.f32199k0;
    }

    @Override // p987z3.InterfaceC25705F
    /* JADX INFO: renamed from: m */
    public final void mo4120m(InterfaceC25705F.c cVar) {
        m12864M0();
        cVar.getClass();
        this.f32202m.m1054e(cVar);
    }

    @Override // p987z3.AbstractC25729h
    /* JADX INFO: renamed from: m0 */
    public final void mo12865m0(int i10, int i11, long j10, boolean z10) {
        m12864M0();
        if (i10 == -1) {
            return;
        }
        C1255m.m2200n(i10 >= 0);
        AbstractC25712M abstractC25712M = this.f32207o0.f7212a;
        if (abstractC25712M.m32091p() || i10 < abstractC25712M.mo3618o()) {
            this.f32213s.mo3895e();
            this.f32162J++;
            if (isPlayingAd()) {
                C0550x.m1062g("seekTo ignored because an ad is playing");
                C9201d.e eVar = new C9201d.e(this.f32207o0);
                eVar.m12958a(1);
                C9200c c9200c = (C9200c) this.f32198k.f7240b;
                c9200c.getClass();
                c9200c.f32196j.post(new RunnableC2179A(c9200c, 0, eVar));
                return;
            }
            C2243s0 c2243s0M3610h = this.f32207o0;
            int i12 = c2243s0M3610h.f7216e;
            if (i12 == 3 || (i12 == 4 && !abstractC25712M.m32091p())) {
                c2243s0M3610h = this.f32207o0.m3610h(2);
            }
            int iMo4095Z = mo4095Z();
            C2243s0 c2243s0M12874z0 = m12874z0(c2243s0M3610h, abstractC25712M, m12852A0(abstractC25712M, i10, j10));
            long jM969N = C0519d0.m969N(j10);
            C9201d c9201d = this.f32200l;
            c9201d.getClass();
            c9201d.f32269h.obtainMessage(3, new C9201d.g(abstractC25712M, i10, jM969N)).m920b();
            m12862K0(c2243s0M12874z0, 0, true, i11 == 11 ? 7 : 1, m12871u0(c2243s0M12874z0), iMo4095Z, z10);
        }
    }

    @Override // p987z3.InterfaceC25705F
    /* JADX INFO: renamed from: o */
    public final void mo4124o(int i10, boolean z10) {
        m12864M0();
    }

    @Override // p987z3.InterfaceC25705F
    @Deprecated
    /* JADX INFO: renamed from: p */
    public final void mo4125p() {
        m12864M0();
    }

    /* JADX INFO: renamed from: p0 */
    public final C2243s0 m12866p0(C2243s0 c2243s0, int i10, ArrayList arrayList) {
        AbstractC25712M abstractC25712M = c2243s0.f7212a;
        this.f32162J++;
        ArrayList arrayList2 = new ArrayList();
        int i11 = 0;
        while (true) {
            int size = arrayList.size();
            ArrayList arrayList3 = this.f32208p;
            if (i11 >= size) {
                this.f32168P = this.f32168P.cloneAndInsert(i10, arrayList2.size());
                C2249v0 c2249v0 = new C2249v0(arrayList3, this.f32168P);
                C2243s0 c2243s0M12874z0 = m12874z0(c2243s0, c2249v0, m12873w0(abstractC25712M, c2249v0, m12872v0(c2243s0), m12870t0(c2243s0)));
                InterfaceC4968L interfaceC4968L = this.f32168P;
                C9201d c9201d = this.f32200l;
                c9201d.getClass();
                c9201d.f32269h.obtainMessage(18, i10, 0, new C9201d.b(arrayList2, interfaceC4968L, -1, C16311C.TIME_UNSET)).m920b();
                return c2243s0M12874z0;
            }
            C9231h.c cVar = new C9231h.c((InterfaceC4999v) arrayList.get(i11), this.f32210q);
            arrayList2.add(cVar);
            arrayList3.add(i11 + i10, new d(cVar.f32503b, cVar.f32502a));
            i11++;
        }
    }

    @Override // p987z3.InterfaceC25705F
    public final void prepare() {
        m12864M0();
        C2243s0 c2243s0 = this.f32207o0;
        if (c2243s0.f7216e != 1) {
            return;
        }
        C2243s0 c2243s0M3608f = c2243s0.m3608f(null);
        C2243s0 c2243s0M12851y0 = m12851y0(c2243s0M3608f, c2243s0M3608f.f7212a.m32091p() ? 4 : 2);
        this.f32162J++;
        this.f32200l.f32269h.obtainMessage(29).m920b();
        m12862K0(c2243s0M12851y0, 1, false, 5, C16311C.TIME_UNSET, -1, false);
    }

    @Override // p987z3.InterfaceC25705F
    /* JADX INFO: renamed from: q */
    public final void mo4127q(int i10) {
        m12864M0();
    }

    /* JADX INFO: renamed from: q0 */
    public final C25746y m12867q0() {
        AbstractC25712M currentTimeline = getCurrentTimeline();
        if (currentTimeline.m32091p()) {
            return this.f32205n0;
        }
        C25744w c25744w = currentTimeline.mo3571m(mo4095Z(), this.f88680a, 0L).f88455c;
        C25746y.a aVarM32171a = this.f32205n0.m32171a();
        C25746y c25746y = c25744w.f88928d;
        if (c25746y != null) {
            CharSequence charSequence = c25746y.f89110a;
            if (charSequence != null) {
                aVarM32171a.f89146a = charSequence;
            }
            CharSequence charSequence2 = c25746y.f89111b;
            if (charSequence2 != null) {
                aVarM32171a.f89147b = charSequence2;
            }
            CharSequence charSequence3 = c25746y.f89112c;
            if (charSequence3 != null) {
                aVarM32171a.f89148c = charSequence3;
            }
            CharSequence charSequence4 = c25746y.f89113d;
            if (charSequence4 != null) {
                aVarM32171a.f89149d = charSequence4;
            }
            CharSequence charSequence5 = c25746y.f89114e;
            if (charSequence5 != null) {
                aVarM32171a.f89150e = charSequence5;
            }
            CharSequence charSequence6 = c25746y.f89115f;
            if (charSequence6 != null) {
                aVarM32171a.f89151f = charSequence6;
            }
            CharSequence charSequence7 = c25746y.f89116g;
            if (charSequence7 != null) {
                aVarM32171a.f89152g = charSequence7;
            }
            Long l = c25746y.f89117h;
            if (l != null) {
                aVarM32171a.m32175c(l);
            }
            AbstractC25706G abstractC25706G = c25746y.f89118i;
            if (abstractC25706G != null) {
                aVarM32171a.f89154i = abstractC25706G;
            }
            AbstractC25706G abstractC25706G2 = c25746y.f89119j;
            if (abstractC25706G2 != null) {
                aVarM32171a.f89155j = abstractC25706G2;
            }
            byte[] bArr = c25746y.f89120k;
            Uri uri = c25746y.f89123n;
            if (uri != null || bArr != null) {
                aVarM32171a.f89159n = uri;
                aVarM32171a.m32174b(bArr, c25746y.f89122m);
                aVarM32171a.f89157l = c25746y.f89121l;
            }
            Integer num = c25746y.f89124o;
            if (num != null) {
                aVarM32171a.f89160o = num;
            }
            Integer num2 = c25746y.f89125p;
            if (num2 != null) {
                aVarM32171a.f89161p = num2;
            }
            Integer num3 = c25746y.f89126q;
            if (num3 != null) {
                aVarM32171a.f89162q = num3;
            }
            Boolean bool = c25746y.f89127r;
            if (bool != null) {
                aVarM32171a.f89163r = bool;
            }
            Boolean bool2 = c25746y.f89128s;
            if (bool2 != null) {
                aVarM32171a.f89164s = bool2;
            }
            Integer num4 = c25746y.f89129t;
            if (num4 != null) {
                aVarM32171a.f89165t = num4;
            }
            Integer num5 = c25746y.f89130u;
            if (num5 != null) {
                aVarM32171a.f89165t = num5;
            }
            Integer num6 = c25746y.f89131v;
            if (num6 != null) {
                aVarM32171a.f89166u = num6;
            }
            Integer num7 = c25746y.f89132w;
            if (num7 != null) {
                aVarM32171a.f89167v = num7;
            }
            Integer num8 = c25746y.f89133x;
            if (num8 != null) {
                aVarM32171a.f89168w = num8;
            }
            Integer num9 = c25746y.f89134y;
            if (num9 != null) {
                aVarM32171a.f89169x = num9;
            }
            Integer num10 = c25746y.f89135z;
            if (num10 != null) {
                aVarM32171a.f89170y = num10;
            }
            CharSequence charSequence8 = c25746y.f89099A;
            if (charSequence8 != null) {
                aVarM32171a.f89171z = charSequence8;
            }
            CharSequence charSequence9 = c25746y.f89100B;
            if (charSequence9 != null) {
                aVarM32171a.f89136A = charSequence9;
            }
            CharSequence charSequence10 = c25746y.f89101C;
            if (charSequence10 != null) {
                aVarM32171a.f89137B = charSequence10;
            }
            Integer num11 = c25746y.f89102D;
            if (num11 != null) {
                aVarM32171a.f89138C = num11;
            }
            Integer num12 = c25746y.f89103E;
            if (num12 != null) {
                aVarM32171a.f89139D = num12;
            }
            CharSequence charSequence11 = c25746y.f89104F;
            if (charSequence11 != null) {
                aVarM32171a.f89140E = charSequence11;
            }
            CharSequence charSequence12 = c25746y.f89105G;
            if (charSequence12 != null) {
                aVarM32171a.f89141F = charSequence12;
            }
            CharSequence charSequence13 = c25746y.f89106H;
            if (charSequence13 != null) {
                aVarM32171a.f89142G = charSequence13;
            }
            Integer num13 = c25746y.f89107I;
            if (num13 != null) {
                aVarM32171a.f89143H = num13;
            }
            Bundle bundle = c25746y.f89108J;
            if (bundle != null) {
                aVarM32171a.f89144I = bundle;
            }
            AbstractC6765E<String> abstractC6765E = c25746y.f89109K;
            if (!abstractC6765E.isEmpty()) {
                aVarM32171a.f89145J = AbstractC6765E.m9125y(abstractC6765E);
            }
        }
        return new C25746y(aVarM32171a);
    }

    /* JADX INFO: renamed from: r0 */
    public final ArrayList m12868r0(List list) {
        ArrayList arrayList = new ArrayList();
        for (int i10 = 0; i10 < list.size(); i10++) {
            arrayList.add(this.f32212r.mo7224b((C25744w) list.get(i10)));
        }
        return arrayList;
    }

    @Override // androidx.media3.exoplayer.ExoPlayer
    public final void release() {
        String str;
        boolean zM1037c;
        Context context;
        int i10 = 1;
        StringBuilder sb2 = new StringBuilder("Release ");
        sb2.append(Integer.toHexString(System.identityHashCode(this)));
        sb2.append(" [AndroidXMedia3/1.10.1] [");
        sb2.append(C0519d0.f1717e);
        sb2.append("] [");
        HashSet<String> hashSet = C25745x.f89061a;
        synchronized (C25745x.class) {
            str = C25745x.f89062b;
        }
        sb2.append(str);
        sb2.append("]");
        C0550x.m1061f(sb2.toString());
        m12864M0();
        this.f32219y.m130a();
        this.f32220z.m1023b(false);
        this.f32153A.m1040b(false);
        e eVar = this.f32157E;
        if (eVar != null && Build.VERSION.SDK_INT >= 34 && (context = eVar.f32231a.get()) != null) {
            context.unregisterDeviceIdChangeListener(eVar.f32232b);
        }
        C0501O c0501o = this.f32156D;
        c0501o.f1644f.mo914b();
        c0501o.f1639a.mo4120m(c0501o.f1640b);
        C9201d c9201d = this.f32200l;
        if (c9201d.f32278m0 || !c9201d.f32274k.getThread().isAlive()) {
            zM1037c = true;
        } else {
            c9201d.f32278m0 = true;
            C0538n c0538n = new C0538n(c9201d.f32247Q);
            c9201d.f32269h.obtainMessage(7, c0538n).m920b();
            zM1037c = c0538n.m1037c(c9201d.f32252X);
        }
        if (!zM1037c) {
            this.f32202m.m1055f(10, new C1903d(i10));
        }
        this.f32202m.m1053d();
        this.f32196j.mo914b();
        this.f32215u.mo9530b(this.f32213s);
        C2243s0 c2243s0 = this.f32207o0;
        if (c2243s0.f7227p) {
            this.f32207o0 = c2243s0.m3603a();
        }
        C2243s0 c2243s0M12851y0 = m12851y0(this.f32207o0, 1);
        this.f32207o0 = c2243s0M12851y0;
        C2243s0 c2243s0M3605c = c2243s0M12851y0.m3605c(c2243s0M12851y0.f7213b);
        this.f32207o0 = c2243s0M3605c;
        c2243s0M3605c.f7228q = c2243s0M3605c.f7230s;
        this.f32207o0.f7229r = 0L;
        this.f32213s.release();
        m12855D0();
        Surface surface = this.f32173U;
        if (surface != null) {
            surface.release();
            this.f32173U = null;
        }
        this.f32185d0 = C0231c.f850d;
        this.f32193h0 = true;
    }

    @Override // p987z3.InterfaceC25705F
    /* JADX INFO: renamed from: s */
    public final void mo4131s(int i10, int i11, List<C25744w> list) {
        m12864M0();
        C1255m.m2200n(i10 >= 0 && i11 >= i10);
        ArrayList arrayList = this.f32208p;
        int size = arrayList.size();
        if (i10 > size) {
            return;
        }
        int iMin = Math.min(i11, size);
        if (iMin - i10 == list.size()) {
            int i12 = i10;
            while (true) {
                if (i12 >= iMin) {
                    this.f32162J++;
                    this.f32200l.f32269h.obtainMessage(27, i10, iMin, list).m920b();
                    for (int i13 = i10; i13 < iMin; i13++) {
                        d dVar = (d) arrayList.get(i13);
                        AbstractC25712M abstractC25712M = dVar.f32230c;
                        C25744w c25744w = list.get(i13 - i10);
                        int i14 = C4974S.f16902g;
                        dVar.f32230c = abstractC25712M instanceof C4974S ? new C4974S(((C4974S) abstractC25712M).f16998e, c25744w) : new C4974S(abstractC25712M, c25744w);
                    }
                    m12862K0(this.f32207o0.m3612j(new C2249v0(arrayList, this.f32168P)), 0, false, 4, C16311C.TIME_UNSET, -1, false);
                    return;
                }
                if (!((d) arrayList.get(i12)).f32229b.f16910k.mo7199g(list.get(i12 - i10))) {
                    break;
                } else {
                    i12++;
                }
            }
        }
        ArrayList arrayListM12868r0 = m12868r0(list);
        if (!this.f32207o0.f7212a.m32091p()) {
            C2243s0 c2243s0M12854C0 = m12854C0(m12866p0(this.f32207o0, iMin, arrayListM12868r0), i10, iMin);
            m12862K0(c2243s0M12854C0, 0, !c2243s0M12854C0.f7213b.f17038a.equals(this.f32207o0.f7213b.f17038a), 4, m12871u0(c2243s0M12854C0), -1, false);
        } else {
            boolean z10 = this.f32209p0 == -1;
            m12864M0();
            m12857F0(arrayListM12868r0, -1, C16311C.TIME_UNSET, z10);
        }
    }

    /* JADX INFO: renamed from: s0 */
    public final C9232i m12869s0(C9232i.b bVar) {
        int iM12872v0 = m12872v0(this.f32207o0);
        AbstractC25712M abstractC25712M = this.f32207o0.f7212a;
        if (iM12872v0 == -1) {
            iM12872v0 = 0;
        }
        C9201d c9201d = this.f32200l;
        return new C9232i(c9201d, bVar, abstractC25712M, iM12872v0, this.f32216v, c9201d.f32274k);
    }

    @Override // androidx.media3.exoplayer.ExoPlayer
    public final void setImageOutput(ImageOutput imageOutput) {
        m12864M0();
        m12856E0(4, 15, imageOutput);
    }

    @Override // p987z3.InterfaceC25705F
    public final void setPlayWhenReady(boolean z10) {
        m12864M0();
        m12861J0(z10, 1);
    }

    @Override // p987z3.InterfaceC25705F
    public final void setRepeatMode(final int i10) {
        m12864M0();
        if (this.f32160H != i10) {
            this.f32160H = i10;
            this.f32200l.f32269h.obtainMessage(11, i10, 0).m920b();
            C0549w.a<InterfaceC25705F.c> aVar = new C0549w.a() { // from class: I3.t
                @Override // p047C3.C0549w.a
                public final void invoke(Object obj) {
                    ((InterfaceC25705F.c) obj).onRepeatModeChanged(i10);
                }
            };
            C0549w<InterfaceC25705F.c> c0549w = this.f32202m;
            c0549w.m1052c(8, aVar);
            m12860I0();
            c0549w.m1051b();
        }
    }

    @Override // androidx.media3.exoplayer.ExoPlayer
    public final void setScrubbingModeEnabled(boolean z10) {
        C25715P c25715pMo8947b;
        m12864M0();
        if (z10 == this.f32165M) {
            return;
        }
        this.f32165M = z10;
        C2257z0 c2257z0 = this.f32167O;
        if (!c2257z0.f7265a.isEmpty()) {
            AbstractC6605v abstractC6605v = this.f32194i;
            abstractC6605v.getClass();
            if (abstractC6605v instanceof C6597n) {
                C25715P c25715pMo8934a = abstractC6605v.mo8934a();
                if (z10) {
                    this.f32166N = c25715pMo8934a.f88528I;
                    C25715P.b bVarMo8944a = c25715pMo8934a.mo8944a();
                    AbstractC6837z0<Integer> it = c2257z0.f7265a.iterator();
                    while (it.hasNext()) {
                        bVarMo8944a.mo8951h(it.next().intValue(), true);
                    }
                    c25715pMo8947b = bVarMo8944a.mo8947b();
                } else {
                    c25715pMo8947b = c25715pMo8934a.mo8944a().mo8949f(this.f32166N).mo8947b();
                    this.f32166N = null;
                }
                if (!c25715pMo8947b.equals(c25715pMo8934a)) {
                    abstractC6605v.mo8938g(c25715pMo8947b);
                }
            }
        }
        this.f32200l.f32269h.obtainMessage(36, Boolean.valueOf(z10)).m920b();
        C2243s0 c2243s0 = this.f32207o0;
        m12861J0(c2243s0.f7223l, c2243s0.f7224m);
    }

    @Override // p987z3.InterfaceC25705F
    public final void setShuffleModeEnabled(final boolean z10) {
        m12864M0();
        if (this.f32161I != z10) {
            this.f32161I = z10;
            this.f32200l.f32269h.obtainMessage(12, z10 ? 1 : 0, 0).m920b();
            C0549w.a<InterfaceC25705F.c> aVar = new C0549w.a() { // from class: I3.D
                @Override // p047C3.C0549w.a
                public final void invoke(Object obj) {
                    ((InterfaceC25705F.c) obj).onShuffleModeEnabledChanged(z10);
                }
            };
            C0549w<InterfaceC25705F.c> c0549w = this.f32202m;
            c0549w.m1052c(9, aVar);
            m12860I0();
            c0549w.m1051b();
        }
    }

    @Override // p987z3.InterfaceC25705F
    public final void setVideoSurface(Surface surface) {
        m12864M0();
        m12855D0();
        m12858G0(surface);
        int i10 = surface == null ? 0 : -1;
        m12853B0(i10, i10);
    }

    @Override // p987z3.InterfaceC25705F
    public final void setVolume(float f10) {
        m12864M0();
        final float fM995i = C0519d0.m995i(f10, 0.0f, 1.0f);
        float f11 = this.f32179a0;
        if (f11 == fM995i) {
            return;
        }
        if (fM995i != 0.0f) {
            f11 = fM995i;
        }
        this.f32181b0 = f11;
        this.f32179a0 = fM995i;
        this.f32200l.f32269h.obtainMessage(32, Float.valueOf(fM995i)).m920b();
        this.f32202m.m1055f(22, new C0549w.a() { // from class: I3.C
            @Override // p047C3.C0549w.a
            public final void invoke(Object obj) {
                ((InterfaceC25705F.c) obj).onVolumeChanged(fM995i);
            }
        });
    }

    @Override // p987z3.InterfaceC25705F
    public final void stop() {
        m12864M0();
        m12859H0(null);
        this.f32185d0 = new C0231c(this.f32207o0.f7230s, C6809l0.f23112e);
    }

    /* JADX INFO: renamed from: t0 */
    public final long m12870t0(C2243s0 c2243s0) {
        if (!c2243s0.f7213b.m7293b()) {
            return C0519d0.m991e0(m12871u0(c2243s0));
        }
        Object obj = c2243s0.f7213b.f17038a;
        AbstractC25712M abstractC25712M = c2243s0.f7212a;
        AbstractC25712M.b bVar = this.f32206o;
        abstractC25712M.mo3568g(obj, bVar);
        long j10 = c2243s0.f7214c;
        if (j10 == C16311C.TIME_UNSET) {
            return C0519d0.m991e0(abstractC25712M.mo3571m(m12872v0(c2243s0), this.f88680a, 0L).f88465m);
        }
        return C0519d0.m991e0(j10) + C0519d0.m991e0(bVar.f88428e);
    }

    @Override // p987z3.InterfaceC25705F
    /* JADX INFO: renamed from: u */
    public final void mo4133u(C25727f c25727f, boolean z10) {
        m12864M0();
        if (this.f32193h0) {
            return;
        }
        boolean zEquals = Objects.equals(this.f32178Z, c25727f);
        C0549w<InterfaceC25705F.c> c0549w = this.f32202m;
        if (!zEquals) {
            this.f32178Z = c25727f;
            m12856E0(1, 3, c25727f);
            c0549w.m1052c(20, new C2186F(c25727f, 0));
        }
        this.f32200l.f32269h.obtainMessage(31, z10 ? 1 : 0, 0, this.f32178Z).m920b();
        c0549w.m1051b();
    }

    /* JADX INFO: renamed from: u0 */
    public final long m12871u0(C2243s0 c2243s0) {
        if (c2243s0.f7212a.m32091p()) {
            return C0519d0.m969N(this.f32211q0);
        }
        long jM3613l = c2243s0.f7227p ? c2243s0.m3613l() : c2243s0.f7230s;
        if (c2243s0.f7213b.m7293b()) {
            return jM3613l;
        }
        AbstractC25712M abstractC25712M = c2243s0.f7212a;
        Object obj = c2243s0.f7213b.f17038a;
        AbstractC25712M.b bVar = this.f32206o;
        abstractC25712M.mo3568g(obj, bVar);
        return jM3613l + bVar.f88428e;
    }

    @Override // p987z3.InterfaceC25705F
    /* JADX INFO: renamed from: v */
    public final void mo4134v(int i10, int i11) {
        m12864M0();
        C1255m.m2200n(i10 >= 0 && i11 >= i10);
        int size = this.f32208p.size();
        int iMin = Math.min(i11, size);
        if (i10 >= size || i10 == iMin) {
            return;
        }
        C2243s0 c2243s0M12854C0 = m12854C0(this.f32207o0, i10, iMin);
        m12862K0(c2243s0M12854C0, 0, !c2243s0M12854C0.f7213b.f17038a.equals(this.f32207o0.f7213b.f17038a), 4, m12871u0(c2243s0M12854C0), -1, false);
    }

    /* JADX INFO: renamed from: v0 */
    public final int m12872v0(C2243s0 c2243s0) {
        if (c2243s0.f7212a.m32091p()) {
            return this.f32209p0;
        }
        return c2243s0.f7212a.mo3568g(c2243s0.f7213b.f17038a, this.f32206o).f88426c;
    }

    /* JADX INFO: renamed from: w0 */
    public final Pair m12873w0(AbstractC25712M abstractC25712M, C2249v0 c2249v0, int i10, long j10) {
        boolean zM32091p = abstractC25712M.m32091p();
        long j11 = C16311C.TIME_UNSET;
        if (zM32091p || c2249v0.m32091p()) {
            boolean z10 = !abstractC25712M.m32091p() && c2249v0.m32091p();
            int i11 = z10 ? -1 : i10;
            if (!z10) {
                j11 = j10;
            }
            return m12852A0(c2249v0, i11, j11);
        }
        Pair<Object, Long> pairM32088i = abstractC25712M.m32088i(this.f88680a, this.f32206o, i10, C0519d0.m969N(j10));
        Object obj = pairM32088i.first;
        if (c2249v0.mo3564b(obj) != -1) {
            return pairM32088i;
        }
        int iM12878T = C9201d.m12878T(this.f88680a, this.f32206o, this.f32160H, this.f32161I, obj, abstractC25712M, c2249v0);
        if (iM12878T == -1) {
            return m12852A0(c2249v0, -1, C16311C.TIME_UNSET);
        }
        AbstractC25712M.d dVar = this.f88680a;
        c2249v0.mo3571m(iM12878T, dVar, 0L);
        return m12852A0(c2249v0, iM12878T, C0519d0.m991e0(dVar.f88465m));
    }

    @Override // p987z3.InterfaceC25705F
    /* JADX INFO: renamed from: x */
    public final void mo4136x() {
        m12864M0();
        if (this.f32179a0 == 0.0f) {
            float f10 = this.f32181b0;
            if (f10 != 0.0f) {
                setVolume(f10);
            }
        }
    }

    @Override // p987z3.InterfaceC25705F
    /* JADX INFO: renamed from: z */
    public final void mo4138z(int i10) {
        m12864M0();
    }

    /* JADX INFO: renamed from: z0 */
    public final C2243s0 m12874z0(C2243s0 c2243s0, AbstractC25712M abstractC25712M, Pair<Object, Long> pair) {
        List<C25747z> list;
        C1255m.m2200n(abstractC25712M.m32091p() || pair != null);
        AbstractC25712M abstractC25712M2 = c2243s0.f7212a;
        long jM12870t0 = m12870t0(c2243s0);
        C2243s0 c2243s0M3612j = c2243s0.m3612j(abstractC25712M);
        if (abstractC25712M.m32091p()) {
            InterfaceC4999v.b bVar = C2243s0.f7211u;
            long jM969N = C0519d0.m969N(this.f32211q0);
            C2243s0 c2243s0M3605c = c2243s0M3612j.m3606d(bVar, jM969N, jM969N, jM969N, 0L, C4975T.f16904d, this.f32180b, C6809l0.f23112e).m3605c(bVar);
            c2243s0M3605c.f7228q = c2243s0M3605c.f7230s;
            return c2243s0M3605c;
        }
        Object obj = c2243s0M3612j.f7213b.f17038a;
        int i10 = C0519d0.f1713a;
        boolean zEquals = obj.equals(pair.first);
        InterfaceC4999v.b bVar2 = !zEquals ? new InterfaceC4999v.b(pair.first) : c2243s0M3612j.f7213b;
        long jLongValue = ((Long) pair.second).longValue();
        long jM969N2 = C0519d0.m969N(jM12870t0);
        if (!abstractC25712M2.m32091p()) {
            jM969N2 -= abstractC25712M2.mo3568g(obj, this.f32206o).f88428e;
            if (zEquals && jM969N2 - jLongValue == 1 && jM969N2 == abstractC25712M2.mo3568g(obj, this.f32206o).f88427d) {
                jM969N2--;
            }
        }
        if (!zEquals || jLongValue < jM969N2) {
            InterfaceC4999v.b bVar3 = bVar2;
            C1255m.m2211y(!bVar3.m7293b());
            C4975T c4975t = !zEquals ? C4975T.f16904d : c2243s0M3612j.f7219h;
            C6606w c6606w = !zEquals ? this.f32180b : c2243s0M3612j.f7220i;
            if (zEquals) {
                list = c2243s0M3612j.f7221j;
            } else {
                AbstractC6765E.b bVar4 = AbstractC6765E.f22962b;
                list = C6809l0.f23112e;
            }
            C2243s0 c2243s0M3605c2 = c2243s0M3612j.m3606d(bVar3, jLongValue, jLongValue, jLongValue, 0L, c4975t, c6606w, list).m3605c(bVar3);
            c2243s0M3605c2.f7228q = jLongValue;
            return c2243s0M3605c2;
        }
        if (jLongValue != jM969N2) {
            InterfaceC4999v.b bVar5 = bVar2;
            C1255m.m2211y(!bVar5.m7293b());
            long jMax = Math.max(0L, c2243s0M3612j.f7229r - (jLongValue - jM969N2));
            long j10 = c2243s0M3612j.f7228q;
            if (c2243s0M3612j.f7222k.equals(c2243s0M3612j.f7213b)) {
                j10 = jLongValue + jMax;
            }
            C2243s0 c2243s0M3606d = c2243s0M3612j.m3606d(bVar5, jLongValue, jLongValue, jLongValue, jMax, c2243s0M3612j.f7219h, c2243s0M3612j.f7220i, c2243s0M3612j.f7221j);
            c2243s0M3606d.f7228q = j10;
            return c2243s0M3606d;
        }
        int iMo3564b = abstractC25712M.mo3564b(c2243s0M3612j.f7222k.f17038a);
        if (iMo3564b != -1 && abstractC25712M.mo3567f(iMo3564b, this.f32206o, false).f88426c == abstractC25712M.mo3568g(bVar2.f17038a, this.f32206o).f88426c) {
            return c2243s0M3612j;
        }
        abstractC25712M.mo3568g(bVar2.f17038a, this.f32206o);
        long jM32092a = bVar2.m7293b() ? this.f32206o.m32092a(bVar2.f17039b, bVar2.f17040c) : this.f32206o.f88427d;
        InterfaceC4999v.b bVar6 = bVar2;
        C2243s0 c2243s0M3605c3 = c2243s0M3612j.m3606d(bVar6, c2243s0M3612j.f7230s, c2243s0M3612j.f7230s, c2243s0M3612j.f7215d, jM32092a - c2243s0M3612j.f7230s, c2243s0M3612j.f7219h, c2243s0M3612j.f7220i, c2243s0M3612j.f7221j).m3605c(bVar6);
        c2243s0M3605c3.f7228q = jM32092a;
        return c2243s0M3605c3;
    }

    @Override // p987z3.InterfaceC25705F
    /* JADX INFO: renamed from: a */
    public final C2226k mo4096a() {
        m12864M0();
        return this.f32207o0.f7217f;
    }

    /* JADX INFO: renamed from: androidx.media3.exoplayer.c$b */
    /* JADX INFO: compiled from: MusicApp */
    public final class b implements SurfaceHolder.Callback, TextureView.SurfaceTextureListener, C7914j.b, C0048c.b, ExoPlayer.InterfaceC9195a, C0501O.a {
        public b() {
        }

        @Override // p501Y3.C7914j.b
        /* JADX INFO: renamed from: a */
        public final void mo10377a(Surface surface) {
            C9200c.this.m12858G0(surface);
        }

        @Override // androidx.media3.exoplayer.ExoPlayer.InterfaceC9195a
        /* JADX INFO: renamed from: b */
        public final void mo12830b() {
            C9200c.this.m12863L0();
        }

        @Override // p501Y3.C7914j.b
        /* JADX INFO: renamed from: c */
        public final void mo10378c() {
            C9200c.this.m12858G0(null);
        }

        @Override // android.view.TextureView.SurfaceTextureListener
        public final void onSurfaceTextureAvailable(SurfaceTexture surfaceTexture, int i10, int i11) {
            C9200c c9200c = C9200c.this;
            c9200c.getClass();
            Surface surface = new Surface(surfaceTexture);
            c9200c.m12858G0(surface);
            c9200c.f32173U = surface;
            c9200c.m12853B0(i10, i11);
        }

        @Override // android.view.TextureView.SurfaceTextureListener
        public final boolean onSurfaceTextureDestroyed(SurfaceTexture surfaceTexture) {
            C9200c c9200c = C9200c.this;
            c9200c.m12858G0(null);
            c9200c.m12853B0(0, 0);
            return true;
        }

        @Override // android.view.TextureView.SurfaceTextureListener
        public final void onSurfaceTextureSizeChanged(SurfaceTexture surfaceTexture, int i10, int i11) {
            C9200c.this.m12853B0(i10, i11);
        }

        @Override // android.view.SurfaceHolder.Callback
        public final void surfaceChanged(SurfaceHolder surfaceHolder, int i10, int i11, int i12) {
            C9200c.this.m12853B0(i11, i12);
        }

        @Override // android.view.SurfaceHolder.Callback
        public final void surfaceCreated(SurfaceHolder surfaceHolder) {
            C9200c c9200c = C9200c.this;
            if (c9200c.f32175W) {
                c9200c.m12858G0(surfaceHolder.getSurface());
            }
        }

        @Override // android.view.SurfaceHolder.Callback
        public final void surfaceDestroyed(SurfaceHolder surfaceHolder) {
            C9200c c9200c = C9200c.this;
            if (c9200c.f32175W) {
                c9200c.m12858G0(null);
            }
            c9200c.m12853B0(0, 0);
        }

        @Override // android.view.TextureView.SurfaceTextureListener
        public final void onSurfaceTextureUpdated(SurfaceTexture surfaceTexture) {
        }
    }
}
