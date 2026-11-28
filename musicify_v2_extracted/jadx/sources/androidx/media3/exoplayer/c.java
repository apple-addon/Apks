package androidx.media3.exoplayer;

import C3.C0988f;
import C3.C0996n;
import C3.C1004w;
import C3.C1005x;
import C3.InterfaceC1001t;
import C3.O;
import C3.Q;
import C3.d0;
import C3.i0;
import C3.n0;
import F3.m;
import G4.E;
import G8.s;
import G8.t;
import I3.A;
import I3.A0;
import I3.B;
import I3.C1279a0;
import I3.C1280b;
import I3.C1290k;
import I3.C1299u;
import I3.C1300v;
import I3.C1301w;
import I3.C1302x;
import I3.C1304z;
import I3.G;
import I3.H;
import I3.I;
import I3.InterfaceC1282c;
import I3.J;
import I3.RunnableC1303y;
import I3.S;
import I3.T;
import I3.g0;
import I3.s0;
import I3.v0;
import I3.w0;
import I3.y0;
import I3.z0;
import J3.C1344j;
import J3.InterfaceC1326a;
import J3.K;
import J3.O0;
import J3.R0;
import J4.i4;
import R3.C1868s;
import R3.InterfaceC1871v;
import U3.q;
import U3.v;
import U3.w;
import Uf.L;
import Uf.l0;
import X3.n;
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
import androidx.media3.exoplayer.image.ImageOutput;
import com.google.android.exoplayer2.C;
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
import p509z3.AbstractC7045h;
import p509z3.C7043f;
import p509z3.C7052o;
import p509z3.C7054q;
import p509z3.C7057u;
import p509z3.C7059w;
import p509z3.F;
import p509z3.M;
import p509z3.P;
import p509z3.W;
import p509z3.r;
import p509z3.x;
import p509z3.y;
import p509z3.z;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final class c extends AbstractC7045h implements ExoPlayer {

    /* JADX INFO: renamed from: A, reason: collision with root package name */
    public final n0 f31684A;

    /* JADX INFO: renamed from: B, reason: collision with root package name */
    public final long f31685B;

    /* JADX INFO: renamed from: C, reason: collision with root package name */
    public final C0988f<Integer> f31686C;

    /* JADX INFO: renamed from: D, reason: collision with root package name */
    public final O f31687D;

    /* JADX INFO: renamed from: E, reason: collision with root package name */
    public final e f31688E;

    /* JADX INFO: renamed from: F, reason: collision with root package name */
    public final a f31689F;

    /* JADX INFO: renamed from: G, reason: collision with root package name */
    public final a f31690G;

    /* JADX INFO: renamed from: H, reason: collision with root package name */
    public int f31691H;

    /* JADX INFO: renamed from: I, reason: collision with root package name */
    public boolean f31692I;

    /* JADX INFO: renamed from: J, reason: collision with root package name */
    public int f31693J;

    /* JADX INFO: renamed from: K, reason: collision with root package name */
    public int f31694K;

    /* JADX INFO: renamed from: L, reason: collision with root package name */
    public boolean f31695L;

    /* JADX INFO: renamed from: M, reason: collision with root package name */
    public boolean f31696M;

    /* JADX INFO: renamed from: N, reason: collision with root package name */
    public L<Integer> f31697N;

    /* JADX INFO: renamed from: O, reason: collision with root package name */
    public final z0 f31698O;

    /* JADX INFO: renamed from: P, reason: collision with root package name */
    public R3.L f31699P;

    /* JADX INFO: renamed from: Q, reason: collision with root package name */
    public F.a f31700Q;

    /* JADX INFO: renamed from: R, reason: collision with root package name */
    public y f31701R;

    /* JADX INFO: renamed from: S, reason: collision with root package name */
    public y f31702S;

    /* JADX INFO: renamed from: T, reason: collision with root package name */
    public Surface f31703T;

    /* JADX INFO: renamed from: U, reason: collision with root package name */
    public Surface f31704U;

    /* JADX INFO: renamed from: V, reason: collision with root package name */
    public i4.g f31705V;

    /* JADX INFO: renamed from: W, reason: collision with root package name */
    public boolean f31706W;

    /* JADX INFO: renamed from: X, reason: collision with root package name */
    public final int f31707X;

    /* JADX INFO: renamed from: Y, reason: collision with root package name */
    public C3.L f31708Y;

    /* JADX INFO: renamed from: Z, reason: collision with root package name */
    public C7043f f31709Z;

    /* JADX INFO: renamed from: a0, reason: collision with root package name */
    public float f31710a0;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final w f31711b;

    /* JADX INFO: renamed from: b0, reason: collision with root package name */
    public float f31712b0;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final F.a f31713c;

    /* JADX INFO: renamed from: c0, reason: collision with root package name */
    public boolean f31714c0;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final C0996n f31715d = new C0996n();

    /* JADX INFO: renamed from: d0, reason: collision with root package name */
    public B3.c f31716d0;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final Context f31717e;

    /* JADX INFO: renamed from: e0, reason: collision with root package name */
    public final boolean f31718e0;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final c f31719f;

    /* JADX INFO: renamed from: f0, reason: collision with root package name */
    public boolean f31720f0;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final j[] f31721g;

    /* JADX INFO: renamed from: g0, reason: collision with root package name */
    public final int f31722g0;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final j[] f31723h;

    /* JADX INFO: renamed from: h0, reason: collision with root package name */
    public boolean f31724h0;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public final v f31725i;

    /* JADX INFO: renamed from: i0, reason: collision with root package name */
    public final C7052o f31726i0;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public final InterfaceC1001t f31727j;

    /* JADX INFO: renamed from: j0, reason: collision with root package name */
    public W f31728j0;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public final C1300v f31729k;

    /* JADX INFO: renamed from: k0, reason: collision with root package name */
    public final long f31730k0;
    public final androidx.media3.exoplayer.d l;

    /* JADX INFO: renamed from: l0, reason: collision with root package name */
    public final long f31731l0;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    public final C1004w<F.c> f31732m;

    /* JADX INFO: renamed from: m0, reason: collision with root package name */
    public final long f31733m0;

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    public final CopyOnWriteArraySet<ExoPlayer.a> f31734n;

    /* JADX INFO: renamed from: n0, reason: collision with root package name */
    public y f31735n0;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    public final M.b f31736o;

    /* JADX INFO: renamed from: o0, reason: collision with root package name */
    public s0 f31737o0;

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    public final ArrayList f31738p;

    /* JADX INFO: renamed from: p0, reason: collision with root package name */
    public int f31739p0;

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    public final boolean f31740q;

    /* JADX INFO: renamed from: q0, reason: collision with root package name */
    public long f31741q0;

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    public final InterfaceC1871v.a f31742r;

    /* JADX INFO: renamed from: s, reason: collision with root package name */
    public final InterfaceC1326a f31743s;

    /* JADX INFO: renamed from: t, reason: collision with root package name */
    public final Looper f31744t;

    /* JADX INFO: renamed from: u, reason: collision with root package name */
    public final V3.d f31745u;

    /* JADX INFO: renamed from: v, reason: collision with root package name */
    public final Q f31746v;
    public final b w;

    /* JADX INFO: renamed from: x, reason: collision with root package name */
    public final C0372c f31747x;

    /* JADX INFO: renamed from: y, reason: collision with root package name */
    public final A3.c f31748y;

    /* JADX INFO: renamed from: z, reason: collision with root package name */
    public final i0 f31749z;

    /* JADX INFO: compiled from: MusicApp */
    public final class a {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final HashMap f31750a = new HashMap();

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public C1280b f31751b = C1280b.f7015b;

        public static void a(a aVar, C1280b c1280b) {
            aVar.getClass();
            for (Map.Entry entry : new HashMap(aVar.f31750a).entrySet()) {
                InterfaceC1282c interfaceC1282c = (InterfaceC1282c) entry.getKey();
                List list = (List) entry.getValue();
                if (!b(c1280b, list).equals(b(aVar.f31751b, list))) {
                    interfaceC1282c.a();
                }
            }
            aVar.f31751b = c1280b;
        }

        public static C1280b b(C1280b c1280b, List list) {
            c1280b.getClass();
            Map<String, Object> map = c1280b.f7016a;
            HashMap map2 = new HashMap(map);
            HashSet hashSet = new HashSet(list);
            for (String str : map.keySet()) {
                if (!hashSet.contains(str)) {
                    map2.remove(str);
                }
            }
            return new C1280b(map2);
        }
    }

    /* JADX INFO: renamed from: androidx.media3.exoplayer.c$c, reason: collision with other inner class name */
    /* JADX INFO: compiled from: MusicApp */
    public static final class C0372c implements n, Y3.a, i.b {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public n f31753a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public Y3.a f31754b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public n f31755c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        public Y3.a f31756d;

        @Override // X3.n
        public final void a(long j10, long j11, r rVar, MediaFormat mediaFormat) {
            n nVar = this.f31755c;
            if (nVar != null) {
                nVar.a(j10, j11, rVar, mediaFormat);
            }
            n nVar2 = this.f31753a;
            if (nVar2 != null) {
                nVar2.a(j10, j11, rVar, mediaFormat);
            }
        }

        @Override // androidx.media3.exoplayer.i.b
        public final void handleMessage(int i10, Object obj) {
            if (i10 == 7) {
                this.f31753a = (n) obj;
                return;
            }
            if (i10 == 8) {
                this.f31754b = (Y3.a) obj;
                return;
            }
            if (i10 != 10000) {
                return;
            }
            Y3.j jVar = (Y3.j) obj;
            if (jVar == null) {
                this.f31755c = null;
                this.f31756d = null;
            } else {
                this.f31755c = jVar.getVideoFrameMetadataListener();
                this.f31756d = jVar.getCameraMotionListener();
            }
        }

        @Override // Y3.a
        public final void onCameraMotion(long j10, float[] fArr) {
            Y3.a aVar = this.f31756d;
            if (aVar != null) {
                aVar.onCameraMotion(j10, fArr);
            }
            Y3.a aVar2 = this.f31754b;
            if (aVar2 != null) {
                aVar2.onCameraMotion(j10, fArr);
            }
        }

        @Override // Y3.a
        public final void onCameraMotionReset() {
            Y3.a aVar = this.f31756d;
            if (aVar != null) {
                aVar.onCameraMotionReset();
            }
            Y3.a aVar2 = this.f31754b;
            if (aVar2 != null) {
                aVar2.onCameraMotionReset();
            }
        }
    }

    /* JADX INFO: compiled from: MusicApp */
    public static final class d implements g0 {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final Object f31757a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public final C1868s f31758b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public M f31759c;

        public d(Object obj, C1868s c1868s) {
            this.f31757a = obj;
            this.f31758b = c1868s;
            this.f31759c = c1868s.f16809o;
        }

        @Override // I3.g0
        public final M a() {
            return this.f31759c;
        }

        @Override // I3.g0
        public final Object getUid() {
            return this.f31757a;
        }
    }

    /* JADX INFO: compiled from: MusicApp */
    public final class e {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final WeakReference<Context> f31760a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public final S f31761b;

        /* JADX WARN: Type inference failed for: r0v1, types: [I3.S] */
        public e(Context context) {
            this.f31760a = new WeakReference<>(context);
            ?? r10 = new IntConsumer() { // from class: I3.S
                @Override // java.util.function.IntConsumer
                public final void accept(int i10) {
                    androidx.media3.exoplayer.c cVar = androidx.media3.exoplayer.c.this;
                    if (cVar.f31724h0) {
                        return;
                    }
                    cVar.E0(1, 19, Integer.valueOf(i10));
                }
            };
            this.f31761b = r10;
            context.registerDeviceIdChangeListener(new T(c.this.f31746v.createHandler(c.this.f31744t, null)), r10);
        }
    }

    static {
        x.a("media3.exoplayer");
    }

    /* JADX WARN: Multi-variable type inference failed */
    @SuppressLint({"HandlerLeak"})
    public c(ExoPlayer.b bVar) {
        int i10 = 0;
        try {
            C1005x.f("Init " + Integer.toHexString(System.identityHashCode(this)) + " [AndroidXMedia3/1.10.1] [" + d0.f1724e + "]");
            Context context = bVar.f31618a;
            this.f31717e = context.getApplicationContext();
            H4.a aVar = bVar.f31625h;
            Q q2 = bVar.f31619b;
            aVar.getClass();
            this.f31743s = new K(q2);
            this.f31722g0 = bVar.f31627j;
            this.f31709Z = bVar.f31628k;
            this.f31707X = bVar.l;
            this.f31714c0 = false;
            this.f31685B = bVar.f31637u;
            b bVar2 = new b();
            this.w = bVar2;
            this.f31747x = new C0372c();
            Handler handler = new Handler(bVar.f31626i);
            y0 y0Var = (y0) bVar.f31620c.get();
            j[] jVarArrA = y0Var.a(handler, bVar2, bVar2, bVar2, bVar2);
            this.f31721g = jVarArrA;
            m.y(jVarArrA.length > 0);
            this.f31723h = new j[jVarArrA.length];
            int i11 = 0;
            while (true) {
                j[] jVarArr = this.f31723h;
                if (i11 >= jVarArr.length) {
                    break;
                }
                y0Var.b(this.f31721g[i11]);
                jVarArr[i11] = null;
                i11++;
            }
            v vVar = (v) bVar.f31622e.get();
            this.f31725i = vVar;
            this.f31742r = bVar.f31621d.get();
            V3.d dVar = (V3.d) bVar.f31624g.get();
            this.f31745u = dVar;
            this.f31740q = bVar.f31629m;
            A0 a10 = bVar.f31630n;
            this.f31730k0 = bVar.f31632p;
            this.f31731l0 = bVar.f31633q;
            this.f31733m0 = bVar.f31634r;
            this.f31698O = bVar.f31631o;
            Looper looper = bVar.f31626i;
            this.f31744t = looper;
            this.f31746v = q2;
            this.f31719f = this;
            this.f31732m = new C1004w<>(looper, q2, new C1299u(this));
            CopyOnWriteArraySet<ExoPlayer.a> copyOnWriteArraySet = new CopyOnWriteArraySet<>();
            this.f31734n = copyOnWriteArraySet;
            this.f31738p = new ArrayList();
            this.f31699P = new R3.L.a();
            j[] jVarArr2 = this.f31721g;
            w wVar = new w(new w0[jVarArr2.length], new q[jVarArr2.length], p509z3.Q.f86674b, null);
            this.f31711b = wVar;
            this.f31736o = new M.b();
            SparseBooleanArray sparseBooleanArray = new SparseBooleanArray();
            for (int i12 : new int[]{1, 2, 3, 13, 14, 15, 16, 17, 18, 19, 31, 20, 30, 21, 35, 22, 24, 27, 28, 32}) {
                m.y(!false);
                sparseBooleanArray.append(i12, true);
            }
            if (vVar instanceof U3.n) {
                m.y(!false);
                sparseBooleanArray.append(29, true);
            }
            m.y(!false);
            C7054q c7054q = new C7054q(sparseBooleanArray);
            this.f31713c = new F.a(c7054q);
            SparseBooleanArray sparseBooleanArray2 = new SparseBooleanArray();
            for (int i13 = 0; i13 < c7054q.f86832a.size(); i13++) {
                int iB = c7054q.b(i13);
                m.y(!false);
                sparseBooleanArray2.append(iB, true);
            }
            m.y(!false);
            sparseBooleanArray2.append(4, true);
            m.y(!false);
            sparseBooleanArray2.append(10, true);
            m.y(!false);
            this.f31700Q = new F.a(new C7054q(sparseBooleanArray2));
            this.f31727j = q2.createHandler(looper, null);
            C1300v c1300v = new C1300v(this, i10);
            this.f31729k = c1300v;
            this.f31737o0 = s0.k(wVar);
            this.f31743s.c(this, looper);
            final R0 r10 = new R0(bVar.f31616B);
            Context context2 = this.f31717e;
            j[] jVarArr3 = this.f31721g;
            j[] jVarArr4 = this.f31723h;
            bVar.f31623f.getClass();
            androidx.media3.exoplayer.d dVar2 = new androidx.media3.exoplayer.d(context2, jVarArr3, jVarArr4, vVar, wVar, new androidx.media3.exoplayer.b(), dVar, this.f31691H, this.f31692I, this.f31743s, a10, bVar.f31635s, bVar.f31636t, looper, q2, c1300v, r10, this.f31747x, bVar.f31617C);
            InterfaceC1001t interfaceC1001t = dVar2.f31798h;
            this.l = dVar2;
            Looper looper2 = dVar2.f31803k;
            this.f31710a0 = 1.0f;
            this.f31691H = 0;
            y yVar = y.f87122L;
            this.f31701R = yVar;
            this.f31702S = yVar;
            this.f31735n0 = yVar;
            this.f31739p0 = -1;
            this.f31716d0 = B3.c.f869d;
            this.f31718e0 = true;
            Y(this.f31743s);
            dVar.a(new Handler(looper), this.f31743s);
            copyOnWriteArraySet.add(this.w);
            int i14 = Build.VERSION.SDK_INT;
            if (i14 >= 31) {
                final Context context3 = this.f31717e;
                final boolean z10 = bVar.f31641z;
                q2.createHandler(dVar2.f31803k, null).post(new Runnable() { // from class: I3.L
                    @Override // java.lang.Runnable
                    public final void run() {
                        Context context4 = context3;
                        boolean z11 = z10;
                        androidx.media3.exoplayer.c cVar = this;
                        R0 r11 = r10;
                        MediaMetricsManager mediaMetricsManagerA = J3.Z.a(context4.getSystemService("media_metrics"));
                        O0 o10 = mediaMetricsManagerA == null ? null : new O0(context4, mediaMetricsManagerA.createPlaybackSession());
                        if (o10 == null) {
                            C1005x.g("MediaMetricsService unavailable.");
                            return;
                        }
                        if (z11) {
                            cVar.getClass();
                            cVar.f31743s.d(o10);
                        }
                        LogSessionId sessionId = o10.f7918d.getSessionId();
                        synchronized (r11) {
                            R0.a aVar2 = r11.f7947b;
                            aVar2.getClass();
                            LogSessionId logSessionId = aVar2.f7948a;
                            LogSessionId unused = LogSessionId.LOG_SESSION_ID_NONE;
                            F3.m.y(logSessionId.equals(LogSessionId.LOG_SESSION_ID_NONE));
                            aVar2.f7948a = sessionId;
                        }
                    }
                });
            }
            int i15 = 0;
            C0988f<Integer> c0988f = new C0988f<>(0, looper2, looper, q2, new C1301w(this, i15));
            this.f31686C = c0988f;
            c0988f.a(new RunnableC1303y(this, i15));
            A3.c cVar = new A3.c(bVar.f31618a, looper2, bVar.f31626i, this.w, q2);
            this.f31748y = cVar;
            cVar.a();
            boolean z11 = (bVar.f31638v == Integer.MAX_VALUE || bVar.w == Integer.MAX_VALUE || bVar.f31639x == Integer.MAX_VALUE || bVar.f31640y == Integer.MAX_VALUE) ? 0 : 1;
            i0 i0Var = new i0(context, looper2, q2);
            this.f31749z = i0Var;
            if (i0Var.f1764d != z11) {
                i0Var.f1764d = z11;
                i0Var.a(z11, i0Var.f1765e);
            }
            n0 n0Var = new n0(context, looper2, q2);
            this.f31684A = n0Var;
            boolean z12 = z11 == 2;
            if (n0Var.f1794d != z12) {
                n0Var.f1794d = z12;
                n0Var.a(z12, n0Var.f1795e);
            }
            this.f31726i0 = C7052o.f86807e;
            this.f31728j0 = W.f86688d;
            this.f31708Y = C3.L.f1641c;
            this.f31688E = i14 >= 34 ? new e(context) : null;
            this.f31689F = new a();
            this.f31690G = new a();
            this.f31687D = new O(this, this.w, this.f31746v, bVar.f31638v, bVar.w, bVar.f31639x, bVar.f31640y);
            interfaceC1001t.obtainMessage(38, this.f31698O).b();
            interfaceC1001t.obtainMessage(31, 0, 0, this.f31709Z).b();
            E0(1, 3, this.f31709Z);
            E0(2, 4, Integer.valueOf(this.f31707X));
            E0(2, 5, 0);
            E0(1, 9, Boolean.valueOf(this.f31714c0));
            E0(6, 8, this.f31747x);
            E0(-1, 16, Integer.valueOf(this.f31722g0));
        } finally {
            this.f31715d.d();
        }
    }

    public static long x0(s0 s0Var) {
        M.d dVar = new M.d();
        M.b bVar = new M.b();
        s0Var.f7140a.g(s0Var.f7141b.f16825a, bVar);
        long j10 = s0Var.f7142c;
        if (j10 != C.TIME_UNSET) {
            return bVar.f86508e + j10;
        }
        return s0Var.f7140a.m(bVar.f86506c, dVar, 0L).f86543m;
    }

    public static s0 y0(s0 s0Var, int i10) {
        s0 s0VarH = s0Var.h(i10);
        return (i10 == 1 || i10 == 4) ? s0VarH.b(false) : s0VarH;
    }

    @Override // p509z3.F
    public final p509z3.Q A() {
        M0();
        return this.f31737o0.f7148i.f22054d;
    }

    public final Pair<Object, Long> A0(M m10, int i10, long j10) {
        if (m10.p()) {
            this.f31739p0 = i10;
            if (j10 == C.TIME_UNSET) {
                j10 = 0;
            }
            this.f31741q0 = j10;
            return null;
        }
        if (i10 == -1 || i10 >= m10.o()) {
            i10 = m10.a(this.f31692I);
            j10 = d0.e0(m10.m(i10, this.f86751a, 0L).f86543m);
        }
        return m10.i(this.f86751a, this.f31736o, i10, d0.N(j10));
    }

    public final void B0(final int i10, final int i11) {
        C3.L l = this.f31708Y;
        if (i10 == l.f1642a && i11 == l.f1643b) {
            return;
        }
        this.f31708Y = new C3.L(i10, i11);
        this.f31732m.f(24, new C1004w.a() { // from class: I3.s
            @Override // C3.C1004w.a
            public final void invoke(Object obj) {
                ((z3.F.c) obj).onSurfaceSizeChanged(i10, i11);
            }
        });
        E0(2, 14, new C3.L(i10, i11));
    }

    @Override // p509z3.F
    public final B3.c C() {
        M0();
        return this.f31716d0;
    }

    public final s0 C0(s0 s0Var, int i10, int i11) {
        ArrayList arrayList;
        int iV0 = v0(s0Var);
        long jT0 = t0(s0Var);
        this.f31693J++;
        int i12 = i11 - 1;
        while (true) {
            arrayList = this.f31738p;
            if (i12 < i10) {
                break;
            }
            arrayList.remove(i12);
            i12--;
        }
        this.f31699P = this.f31699P.cloneAndRemove(i10, i11);
        v0 v0Var = new v0(arrayList, this.f31699P);
        M m10 = s0Var.f7140a;
        s0 s0VarZ0 = z0(s0Var, v0Var, w0(m10, v0Var, iV0, jT0));
        int i13 = s0VarZ0.f7144e;
        if (i13 != 1 && i13 != 4 && iV0 >= i10 && iV0 < i11) {
            if (androidx.media3.exoplayer.d.T(this.f86751a, this.f31736o, this.f31691H, this.f31692I, s0Var.f7141b.f16825a, m10, v0Var) == -1) {
                s0VarZ0 = y0(s0VarZ0, 4);
            }
        }
        this.l.f31798h.obtainMessage(20, i10, i11, this.f31699P).b();
        return s0VarZ0;
    }

    @Override // p509z3.F
    @Deprecated
    public final void D(boolean z10) {
        M0();
    }

    public final void D0() {
        i4.g gVar = this.f31705V;
        if (gVar != null) {
            gVar.removeCallback(this.w);
            this.f31705V = null;
        }
    }

    @Override // p509z3.F
    public final void E(y yVar) {
        M0();
        yVar.getClass();
        if (yVar.equals(this.f31702S)) {
            return;
        }
        this.f31702S = yVar;
        this.f31732m.f(15, new A6.c(this));
    }

    public final void E0(int i10, int i11, Object obj) {
        for (j jVar : this.f31721g) {
            if (i10 == -1 || jVar.getTrackType() == i10) {
                i iVarS0 = s0(jVar);
                m.y(!iVarS0.f32060f);
                iVarS0.f32057c = i11;
                m.y(!iVarS0.f32060f);
                iVarS0.f32058d = obj;
                iVarS0.b();
            }
        }
        for (j jVar2 : this.f31723h) {
            if (jVar2 != null && (i10 == -1 || jVar2.getTrackType() == i10)) {
                i iVarS1 = s0(jVar2);
                m.y(!iVarS1.f32060f);
                iVarS1.f32057c = i11;
                m.y(!iVarS1.f32060f);
                iVarS1.f32058d = obj;
                iVarS1.b();
            }
        }
    }

    @Override // p509z3.F
    public final void F() {
        M0();
        if (this.f31710a0 != 0.0f) {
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
    public final void F0(ArrayList arrayList, int i10, long j10, boolean z10) {
        long j11;
        int i11;
        int i12;
        s0 s0VarY0;
        boolean z11;
        int iA = i10;
        int iV0 = v0(this.f31737o0);
        long currentPosition = getCurrentPosition();
        this.f31693J++;
        ArrayList arrayList2 = this.f31738p;
        arrayList2.clear();
        ArrayList arrayList3 = new ArrayList();
        for (int i13 = 0; i13 < arrayList.size(); i13++) {
            h.c cVar = new h.c((InterfaceC1871v) arrayList.get(i13), this.f31740q);
            arrayList3.add(cVar);
            arrayList2.add(i13, new d(cVar.f32025b, cVar.f32024a));
        }
        this.f31699P = this.f31699P.b(arrayList3.size());
        v0 v0Var = new v0(arrayList2, this.f31699P);
        boolean zP = v0Var.p();
        int i14 = v0Var.f7168h;
        if (!zP && iA >= i14) {
            throw new C7057u();
        }
        if (!z10) {
            if (iA == -1) {
                i11 = iV0;
                j11 = currentPosition;
            } else {
                j11 = j10;
            }
            s0 s0VarZ0 = z0(this.f31737o0, v0Var, A0(v0Var, i11, j11));
            i12 = s0VarZ0.f7144e;
            if (i12 == 1) {
                i12 = 1;
            } else if (!v0Var.p()) {
                i12 = 4;
            } else if (i11 != -1) {
                if (i11 >= i14) {
                    i12 = 4;
                } else {
                    i12 = 2;
                }
            }
            s0VarY0 = y0(s0VarZ0, i12);
            long jN = d0.N(j11);
            R3.L l = this.f31699P;
            androidx.media3.exoplayer.d dVar = this.l;
            dVar.getClass();
            dVar.f31798h.obtainMessage(17, new androidx.media3.exoplayer.d.b(arrayList3, l, i11, jN)).b();
            if (!this.f31737o0.f7141b.f16825a.equals(s0VarY0.f7141b.f16825a) || this.f31737o0.f7140a.p()) {
                z11 = false;
            } else {
                z11 = true;
            }
            K0(s0VarY0, 0, z11, 4, u0(s0VarY0), -1, false);
        }
        iA = v0Var.a(this.f31692I);
        j11 = C.TIME_UNSET;
        i11 = iA;
        s0 s0VarZ1 = z0(this.f31737o0, v0Var, A0(v0Var, i11, j11));
        i12 = s0VarZ1.f7144e;
        if (i12 == 1) {
            i12 = 1;
        } else if (!v0Var.p()) {
            i12 = 4;
        } else if (i11 != -1) {
            if (i11 >= i14) {
                i12 = 4;
            } else {
                i12 = 2;
            }
        }
        s0VarY0 = y0(s0VarZ1, i12);
        long jN2 = d0.N(j11);
        R3.L l10 = this.f31699P;
        androidx.media3.exoplayer.d dVar2 = this.l;
        dVar2.getClass();
        dVar2.f31798h.obtainMessage(17, new androidx.media3.exoplayer.d.b(arrayList3, l10, i11, jN2)).b();
        if (this.f31737o0.f7141b.f16825a.equals(s0VarY0.f7141b.f16825a)) {
            z11 = false;
        } else {
            z11 = false;
        }
        K0(s0VarY0, 0, z11, 4, u0(s0VarY0), -1, false);
    }

    @Override // p509z3.F
    @Deprecated
    public final void G() {
        M0();
    }

    public final void G0(Surface surface) {
        Surface surface2 = this.f31703T;
        boolean zC = true;
        boolean z10 = (surface2 == null || surface2 == surface) ? false : true;
        long j10 = z10 ? this.f31685B : -9223372036854775807L;
        androidx.media3.exoplayer.d dVar = this.l;
        if (!dVar.f31806m0 && dVar.f31803k.getThread().isAlive()) {
            C0996n c0996n = new C0996n(dVar.f31776Q);
            dVar.f31798h.obtainMessage(30, new Pair(surface, c0996n)).b();
            if (j10 != C.TIME_UNSET) {
                zC = c0996n.c(j10);
            }
        }
        if (z10) {
            Surface surface3 = this.f31703T;
            Surface surface4 = this.f31704U;
            if (surface3 == surface4) {
                surface4.release();
                this.f31704U = null;
            }
        }
        this.f31703T = surface;
        if (zC) {
            return;
        }
        H0(new C1290k(2, new C1279a0("Detaching surface timed out."), 1003));
    }

    @Override // p509z3.F
    public final P H() {
        M0();
        P pA = this.f31725i.a();
        return this.f31696M ? pA.a().f(this.f31697N).b() : pA;
    }

    public final void H0(C1290k c1290k) {
        s0 s0Var = this.f31737o0;
        s0 s0VarC = s0Var.c(s0Var.f7141b);
        s0VarC.f7155q = s0VarC.f7157s;
        s0VarC.f7156r = 0L;
        s0 s0VarY0 = y0(s0VarC, 1);
        if (c1290k != null) {
            s0VarY0 = s0VarY0.f(c1290k);
        }
        this.f31693J++;
        this.l.f31798h.obtainMessage(6).b();
        K0(s0VarY0, 0, false, 5, C.TIME_UNSET, -1, false);
    }

    public final void I0() {
        F.a aVar = this.f31700Q;
        int i10 = d0.f1720a;
        c cVar = this.f31719f;
        boolean zIsPlayingAd = cVar.isPlayingAd();
        boolean zK = cVar.k();
        boolean zD = cVar.d();
        boolean zB = cVar.B();
        boolean zL0 = cVar.l0();
        boolean zI = cVar.i();
        boolean zP = cVar.getCurrentTimeline().p();
        F.a.C0915a c0915a = new F.a.C0915a();
        c0915a.f86461a.b(this.f31713c.f86459a);
        boolean z10 = !zIsPlayingAd;
        c0915a.a(4, z10);
        c0915a.a(5, zK && !zIsPlayingAd);
        c0915a.a(6, zD && !zIsPlayingAd);
        c0915a.a(7, !zP && (zD || !zL0 || zK) && !zIsPlayingAd);
        c0915a.a(8, zB && !zIsPlayingAd);
        c0915a.a(9, !zP && (zB || (zL0 && zI)) && !zIsPlayingAd);
        c0915a.a(10, z10);
        c0915a.a(11, zK && !zIsPlayingAd);
        c0915a.a(12, zK && !zIsPlayingAd);
        F.a aVarB = c0915a.b();
        this.f31700Q = aVarB;
        if (aVarB.equals(aVar)) {
            return;
        }
        this.f31732m.c(13, new B(this));
    }

    @Override // p509z3.F
    public final int J() {
        M0();
        return 0;
    }

    public final void J0(boolean z10, int i10) {
        int i11;
        if (this.f31696M) {
            i11 = 4;
        } else {
            i11 = (this.f31737o0.f7152n != 1 || z10) ? 0 : 1;
        }
        s0 s0VarA = this.f31737o0;
        if (s0VarA.l == z10 && s0VarA.f7152n == i11 && s0VarA.f7151m == i10) {
            return;
        }
        this.f31693J++;
        if (s0VarA.f7154p) {
            s0VarA = s0VarA.a();
        }
        s0 s0VarE = s0VarA.e(i10, i11, z10);
        this.l.f31798h.obtainMessage(1, z10 ? 1 : 0, i10 | (i11 << 4)).b();
        K0(s0VarE, 0, false, 5, C.TIME_UNSET, -1, false);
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
    public final void K0(final s0 s0Var, final int i10, boolean z10, int i11, long j10, int i12, boolean z11) {
        int i13;
        int i14;
        int i15;
        Pair pair;
        int i16;
        boolean zBooleanValue;
        int iIntValue;
        C7059w c7059w;
        y.a aVarA;
        List<z> list;
        int i17;
        z zVar;
        int i18;
        z.a[] aVarArr;
        boolean zEquals;
        int i19;
        int i20;
        int i21;
        w wVar;
        w wVar2;
        Iterator<ExoPlayer.a> it;
        M.b bVar;
        int i22;
        int i23;
        Object obj;
        C7059w c7059w2;
        Object obj2;
        long j11;
        long j12;
        long jX0;
        long jX1;
        int iZ;
        int currentPeriodIndex;
        Object obj3;
        C7059w c7059w3;
        Object obj4;
        long jE0;
        long jE1;
        s0 s0Var2 = this.f31737o0;
        this.f31737o0 = s0Var;
        boolean zEquals2 = s0Var2.f7140a.equals(s0Var.f7140a);
        M m10 = s0Var2.f7140a;
        M m11 = s0Var.f7140a;
        if (!m11.p() || !m10.p()) {
            i13 = 3;
            if (m11.p() != m10.p()) {
                pair = new Pair(Boolean.TRUE, 3);
            } else {
                InterfaceC1871v.b bVar2 = s0Var2.f7141b;
                Object obj5 = bVar2.f16825a;
                i14 = 2;
                M.b bVar3 = this.f31736o;
                int i24 = m10.g(obj5, bVar3).f86506c;
                M.d dVar = this.f86751a;
                Object obj6 = m10.m(i24, dVar, 0L).f86532a;
                InterfaceC1871v.b bVar4 = s0Var.f7141b;
                i15 = 0;
                if (!obj6.equals(m11.m(m11.g(bVar4.f16825a, bVar3).f86506c, dVar, 0L).f86532a)) {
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
                } else if (z10 && i11 == 0 && bVar2.f16828d < bVar4.f16828d) {
                    pair = new Pair(Boolean.TRUE, 0);
                } else {
                    pair = (z10 && i11 == 1 && z11) ? new Pair(Boolean.TRUE, 2) : new Pair(Boolean.FALSE, -1);
                }
            }
            zBooleanValue = ((Boolean) pair.first).booleanValue();
            iIntValue = ((Integer) pair.second).intValue();
            if (zBooleanValue) {
                if (s0Var.f7140a.p()) {
                    c7059w = null;
                } else {
                    c7059w = s0Var.f7140a.m(s0Var.f7140a.g(s0Var.f7141b.f16825a, this.f31736o).f86506c, this.f86751a, 0L).f86534c;
                }
                this.f31735n0 = y.f87122L;
            } else {
                c7059w = null;
            }
            if (zBooleanValue || !s0Var2.f7149j.equals(s0Var.f7149j)) {
                aVarA = this.f31735n0.a();
                list = s0Var.f7149j;
                for (i17 = i15; i17 < list.size(); i17++) {
                    zVar = list.get(i17);
                    i18 = i15;
                    while (true) {
                        aVarArr = zVar.f87227a;
                        if (i18 < aVarArr.length) {
                            aVarArr[i18].a(aVarA);
                            i18++;
                        }
                    }
                }
                this.f31735n0 = new y(aVarA);
            }
            y yVarQ0 = q0();
            zEquals = yVarQ0.equals(this.f31701R);
            this.f31701R = yVarQ0;
            if (s0Var2.l != s0Var.l) {
                i19 = 1;
            } else {
                i19 = i15;
            }
            if (s0Var2.f7144e != s0Var.f7144e) {
                i20 = 1;
            } else {
                i20 = i15;
            }
            if (i20 == 0 || i19 != 0) {
                L0();
            }
            if (s0Var2.f7146g != s0Var.f7146g) {
                i21 = 1;
            } else {
                i21 = i15;
            }
            if (!zEquals2) {
                this.f31732m.c(i15, new C1004w.a() { // from class: I3.r
                    @Override // C3.C1004w.a
                    public final void invoke(Object obj7) {
                        ((z3.F.c) obj7).onTimelineChanged(s0Var.f7140a, i10);
                    }
                });
            }
            if (z10) {
                bVar = new M.b();
                if (s0Var2.f7140a.p()) {
                    i22 = i12;
                    i23 = i22;
                    obj = null;
                    c7059w2 = null;
                    obj2 = null;
                } else {
                    Object obj7 = s0Var2.f7141b.f16825a;
                    s0Var2.f7140a.g(obj7, bVar);
                    int i25 = bVar.f86506c;
                    int iB = s0Var2.f7140a.b(obj7);
                    obj = s0Var2.f7140a.m(i25, this.f86751a, 0L).f86532a;
                    c7059w2 = this.f86751a.f86534c;
                    obj2 = obj7;
                    i22 = i25;
                    i23 = iB;
                }
                if (i11 == 0) {
                    if (s0Var2.f7141b.b()) {
                        InterfaceC1871v.b bVar5 = s0Var2.f7141b;
                        jX0 = bVar.a(bVar5.f16826b, bVar5.f16827c);
                        jX1 = x0(s0Var2);
                    } else {
                        if (s0Var2.f7141b.f16829e != -1) {
                            jX0 = x0(this.f31737o0);
                        } else {
                            j11 = bVar.f86508e;
                            j12 = bVar.f86507d;
                            jX0 = j11 + j12;
                        }
                        jX1 = jX0;
                    }
                } else if (s0Var2.f7141b.b()) {
                    jX0 = s0Var2.f7157s;
                    jX1 = x0(s0Var2);
                } else {
                    j11 = bVar.f86508e;
                    j12 = s0Var2.f7157s;
                    jX0 = j11 + j12;
                    jX1 = jX0;
                }
                long jE2 = d0.e0(jX0);
                long jE3 = d0.e0(jX1);
                InterfaceC1871v.b bVar6 = s0Var2.f7141b;
                F.d dVar2 = new F.d(obj, i22, c7059w2, obj2, i23, jE2, jE3, bVar6.f16826b, bVar6.f16827c);
                iZ = Z();
                currentPeriodIndex = getCurrentPeriodIndex();
                if (this.f31737o0.f7140a.p()) {
                    obj3 = null;
                    c7059w3 = null;
                    obj4 = null;
                } else {
                    s0 s0Var3 = this.f31737o0;
                    Object obj8 = s0Var3.f7141b.f16825a;
                    s0Var3.f7140a.g(obj8, this.f31736o);
                    currentPeriodIndex = this.f31737o0.f7140a.b(obj8);
                    M m12 = this.f31737o0.f7140a;
                    M.d dVar3 = this.f86751a;
                    obj4 = obj8;
                    obj3 = m12.m(iZ, dVar3, 0L).f86532a;
                    c7059w3 = dVar3.f86534c;
                }
                int i26 = currentPeriodIndex;
                jE0 = d0.e0(j10);
                if (this.f31737o0.f7141b.b()) {
                    jE1 = d0.e0(x0(this.f31737o0));
                } else {
                    jE1 = jE0;
                }
                InterfaceC1871v.b bVar7 = this.f31737o0.f7141b;
                this.f31732m.c(11, new H(dVar2, new F.d(obj3, iZ, c7059w3, obj4, i26, jE0, jE1, bVar7.f16826b, bVar7.f16827c), i11));
            } else {
                zBooleanValue = zBooleanValue;
                zEquals = zEquals;
                i20 = i20;
            }
            if (zBooleanValue) {
                this.f31732m.c(1, new I(c7059w, iIntValue));
            }
            if (s0Var2.f7145f != s0Var.f7145f) {
                this.f31732m.c(10, new E(s0Var, 1));
                if (s0Var.f7145f != null) {
                    this.f31732m.c(10, new J(s0Var, 0));
                }
            }
            wVar = s0Var2.f7148i;
            wVar2 = s0Var.f7148i;
            if (wVar != wVar2) {
                this.f31725i.c(wVar2.f22055e);
                this.f31732m.c(i14, new I3.K(s0Var));
            }
            if (!zEquals) {
                this.f31732m.c(14, new G8.r(this.f31701R, 1));
            }
            if (i21 != 0) {
                this.f31732m.c(i13, new Ea.m(s0Var, 2));
            }
            if (i20 == 0 || i19 != 0) {
                this.f31732m.c(-1, new s(s0Var, 1));
            }
            if (i20 != 0) {
                this.f31732m.c(4, new t(s0Var, 2));
            }
            if (i19 == 0 || s0Var2.f7151m != s0Var.f7151m) {
                this.f31732m.c(5, new C1302x(s0Var, 0));
            }
            if (s0Var2.f7152n != s0Var.f7152n) {
                this.f31732m.c(6, new A6.g(s0Var, 1));
            }
            if (s0Var2.m() != s0Var.m()) {
                this.f31732m.c(7, new G(s0Var, 0));
            }
            if (!s0Var2.f7153o.equals(s0Var.f7153o)) {
                this.f31732m.c(12, new A6.i(s0Var, 1));
            }
            I0();
            this.f31732m.b();
            if (s0Var2.f7154p != s0Var.f7154p) {
                it = this.f31734n.iterator();
                while (it.hasNext()) {
                    it.next().b();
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
            if (s0Var.f7140a.p()) {
                c7059w = s0Var.f7140a.m(s0Var.f7140a.g(s0Var.f7141b.f16825a, this.f31736o).f86506c, this.f86751a, 0L).f86534c;
            } else {
                c7059w = null;
            }
            this.f31735n0 = y.f87122L;
        } else {
            c7059w = null;
        }
        if (zBooleanValue) {
            aVarA = this.f31735n0.a();
            list = s0Var.f7149j;
            while (i17 < list.size()) {
                zVar = list.get(i17);
                i18 = i15;
                while (true) {
                    aVarArr = zVar.f87227a;
                    if (i18 < aVarArr.length) {
                        aVarArr[i18].a(aVarA);
                        i18++;
                    }
                }
            }
            this.f31735n0 = new y(aVarA);
        } else {
            aVarA = this.f31735n0.a();
            list = s0Var.f7149j;
            while (i17 < list.size()) {
                zVar = list.get(i17);
                i18 = i15;
                while (true) {
                    aVarArr = zVar.f87227a;
                    if (i18 < aVarArr.length) {
                        aVarArr[i18].a(aVarA);
                        i18++;
                    }
                }
            }
            this.f31735n0 = new y(aVarA);
        }
        y yVarQ1 = q0();
        zEquals = yVarQ1.equals(this.f31701R);
        this.f31701R = yVarQ1;
        if (s0Var2.l != s0Var.l) {
            i19 = 1;
        } else {
            i19 = i15;
        }
        if (s0Var2.f7144e != s0Var.f7144e) {
            i20 = 1;
        } else {
            i20 = i15;
        }
        if (i20 == 0) {
            L0();
        } else {
            L0();
        }
        if (s0Var2.f7146g != s0Var.f7146g) {
            i21 = 1;
        } else {
            i21 = i15;
        }
        if (!zEquals2) {
            this.f31732m.c(i15, new C1004w.a() { // from class: I3.r
                @Override // C3.C1004w.a
                public final void invoke(Object obj9) {
                    ((z3.F.c) obj9).onTimelineChanged(s0Var.f7140a, i10);
                }
            });
        }
        if (z10) {
            bVar = new M.b();
            if (s0Var2.f7140a.p()) {
                Object obj9 = s0Var2.f7141b.f16825a;
                s0Var2.f7140a.g(obj9, bVar);
                int i27 = bVar.f86506c;
                int iB2 = s0Var2.f7140a.b(obj9);
                obj = s0Var2.f7140a.m(i27, this.f86751a, 0L).f86532a;
                c7059w2 = this.f86751a.f86534c;
                obj2 = obj9;
                i22 = i27;
                i23 = iB2;
            } else {
                i22 = i12;
                i23 = i22;
                obj = null;
                c7059w2 = null;
                obj2 = null;
            }
            if (i11 == 0) {
                if (s0Var2.f7141b.b()) {
                    InterfaceC1871v.b bVar8 = s0Var2.f7141b;
                    jX0 = bVar.a(bVar8.f16826b, bVar8.f16827c);
                    jX1 = x0(s0Var2);
                } else {
                    if (s0Var2.f7141b.f16829e != -1) {
                        jX0 = x0(this.f31737o0);
                    } else {
                        j11 = bVar.f86508e;
                        j12 = bVar.f86507d;
                        jX0 = j11 + j12;
                    }
                    jX1 = jX0;
                }
            } else if (s0Var2.f7141b.b()) {
                jX0 = s0Var2.f7157s;
                jX1 = x0(s0Var2);
            } else {
                j11 = bVar.f86508e;
                j12 = s0Var2.f7157s;
                jX0 = j11 + j12;
                jX1 = jX0;
            }
            long jE4 = d0.e0(jX0);
            long jE5 = d0.e0(jX1);
            InterfaceC1871v.b bVar9 = s0Var2.f7141b;
            F.d dVar4 = new F.d(obj, i22, c7059w2, obj2, i23, jE4, jE5, bVar9.f16826b, bVar9.f16827c);
            iZ = Z();
            currentPeriodIndex = getCurrentPeriodIndex();
            if (this.f31737o0.f7140a.p()) {
                s0 s0Var4 = this.f31737o0;
                Object obj10 = s0Var4.f7141b.f16825a;
                s0Var4.f7140a.g(obj10, this.f31736o);
                currentPeriodIndex = this.f31737o0.f7140a.b(obj10);
                M m13 = this.f31737o0.f7140a;
                M.d dVar5 = this.f86751a;
                obj4 = obj10;
                obj3 = m13.m(iZ, dVar5, 0L).f86532a;
                c7059w3 = dVar5.f86534c;
            } else {
                obj3 = null;
                c7059w3 = null;
                obj4 = null;
            }
            int i28 = currentPeriodIndex;
            jE0 = d0.e0(j10);
            if (this.f31737o0.f7141b.b()) {
                jE1 = d0.e0(x0(this.f31737o0));
            } else {
                jE1 = jE0;
            }
            InterfaceC1871v.b bVar10 = this.f31737o0.f7141b;
            this.f31732m.c(11, new H(dVar4, new F.d(obj3, iZ, c7059w3, obj4, i28, jE0, jE1, bVar10.f16826b, bVar10.f16827c), i11));
        } else {
            zBooleanValue = zBooleanValue;
            zEquals = zEquals;
            i20 = i20;
        }
        if (zBooleanValue) {
            this.f31732m.c(1, new I(c7059w, iIntValue));
        }
        if (s0Var2.f7145f != s0Var.f7145f) {
            this.f31732m.c(10, new E(s0Var, 1));
            if (s0Var.f7145f != null) {
                this.f31732m.c(10, new J(s0Var, 0));
            }
        }
        wVar = s0Var2.f7148i;
        wVar2 = s0Var.f7148i;
        if (wVar != wVar2) {
            this.f31725i.c(wVar2.f22055e);
            this.f31732m.c(i14, new I3.K(s0Var));
        }
        if (!zEquals) {
            this.f31732m.c(14, new G8.r(this.f31701R, 1));
        }
        if (i21 != 0) {
            this.f31732m.c(i13, new Ea.m(s0Var, 2));
        }
        if (i20 == 0) {
            this.f31732m.c(-1, new s(s0Var, 1));
        } else {
            this.f31732m.c(-1, new s(s0Var, 1));
        }
        if (i20 != 0) {
            this.f31732m.c(4, new t(s0Var, 2));
        }
        if (i19 == 0) {
            this.f31732m.c(5, new C1302x(s0Var, 0));
        } else {
            this.f31732m.c(5, new C1302x(s0Var, 0));
        }
        if (s0Var2.f7152n != s0Var.f7152n) {
            this.f31732m.c(6, new A6.g(s0Var, 1));
        }
        if (s0Var2.m() != s0Var.m()) {
            this.f31732m.c(7, new G(s0Var, 0));
        }
        if (!s0Var2.f7153o.equals(s0Var.f7153o)) {
            this.f31732m.c(12, new A6.i(s0Var, 1));
        }
        I0();
        this.f31732m.b();
        if (s0Var2.f7154p != s0Var.f7154p) {
            it = this.f31734n.iterator();
            while (it.hasNext()) {
                it.next().b();
            }
        }
    }

    @Override // p509z3.F
    public final F.a L() {
        M0();
        return this.f31700Q;
    }

    public final void L0() {
        int playbackState = getPlaybackState();
        n0 n0Var = this.f31684A;
        i0 i0Var = this.f31749z;
        if (playbackState != 1) {
            if (playbackState == 2 || playbackState == 3) {
                M0();
                i0Var.b(getPlayWhenReady() && !this.f31737o0.f7154p);
                n0Var.b(getPlayWhenReady());
                return;
            } else if (playbackState != 4) {
                throw new IllegalStateException();
            }
        }
        i0Var.b(false);
        n0Var.b(false);
    }

    @Override // p509z3.F
    public final void M(P p8) {
        P pB;
        M0();
        v vVar = this.f31725i;
        vVar.getClass();
        if (vVar instanceof U3.n) {
            P pH = H();
            if (this.f31696M) {
                this.f31697N = p8.f86606I;
                L<Integer> l = this.f31698O.f7191a;
                P.b bVarA = p8.a();
                Uf.z0<Integer> it = l.iterator();
                while (it.hasNext()) {
                    bVarA.h(it.next().intValue(), true);
                }
                pB = bVarA.b();
            } else {
                pB = p8;
            }
            if (!pB.equals(vVar.a())) {
                vVar.g(pB);
            }
            if (pH.equals(p8)) {
                return;
            }
            this.f31732m.f(19, new C1304z(p8));
        }
    }

    public final void M0() {
        this.f31715d.b();
        Thread threadCurrentThread = Thread.currentThread();
        Looper looper = this.f31744t;
        if (threadCurrentThread != looper.getThread()) {
            String name = Thread.currentThread().getName();
            String name2 = looper.getThread().getName();
            int i10 = d0.f1720a;
            Locale locale = Locale.US;
            String strE = C1344j.e("Player is accessed on the wrong thread.\nCurrent thread: '", name, "'\nExpected thread: '", name2, "'\nSee https://developer.android.com/guide/topics/media/issues/player-accessed-on-wrong-thread");
            if (this.f31718e0) {
                throw new IllegalStateException(strE);
            }
            C1005x.h(strE, this.f31720f0 ? null : new IllegalStateException());
            this.f31720f0 = true;
        }
    }

    @Override // p509z3.F
    public final long N() {
        M0();
        return this.f31733m0;
    }

    @Override // p509z3.F
    public final W O() {
        M0();
        return this.f31728j0;
    }

    @Override // p509z3.F
    public final C7052o Q() {
        M0();
        return this.f31726i0;
    }

    @Override // p509z3.F
    public final void R(int i10, int i11) {
        M0();
    }

    @Override // p509z3.F
    public final void T(List<C7059w> list, int i10, long j10) {
        M0();
        ArrayList arrayListR0 = r0(list);
        M0();
        F0(arrayListR0, i10, j10, false);
    }

    @Override // p509z3.F
    public final long U() {
        M0();
        return this.f31731l0;
    }

    @Override // p509z3.F
    public final void V(int i10, List<C7059w> list) {
        M0();
        ArrayList arrayListR0 = r0(list);
        M0();
        m.n(i10 >= 0);
        int iMin = Math.min(i10, this.f31738p.size());
        if (!this.f31737o0.f7140a.p()) {
            K0(p0(this.f31737o0, iMin, arrayListR0), 0, false, 5, C.TIME_UNSET, -1, false);
            return;
        }
        boolean z10 = this.f31739p0 == -1;
        M0();
        F0(arrayListR0, -1, C.TIME_UNSET, z10);
    }

    @Override // p509z3.F
    public final y X() {
        M0();
        return this.f31702S;
    }

    @Override // p509z3.F
    public final void Y(F.c cVar) {
        cVar.getClass();
        this.f31732m.a(cVar);
    }

    @Override // p509z3.F
    public final int Z() {
        M0();
        int iV0 = v0(this.f31737o0);
        if (iV0 == -1) {
            return 0;
        }
        return iV0;
    }

    @Override // p509z3.F
    public final void b(p509z3.E e10) {
        M0();
        if (this.f31737o0.f7153o.equals(e10)) {
            return;
        }
        s0 s0VarG = this.f31737o0.g(e10);
        this.f31693J++;
        this.l.f31798h.obtainMessage(4, e10).b();
        K0(s0VarG, 0, false, 5, C.TIME_UNSET, -1, false);
    }

    @Override // p509z3.F
    public final void b0(int i10, int i11, int i12) {
        M0();
        m.n(i10 >= 0 && i10 <= i11 && i12 >= 0);
        ArrayList arrayList = this.f31738p;
        int size = arrayList.size();
        int iMin = Math.min(i11, size);
        int iMin2 = Math.min(i12, size - (iMin - i10));
        if (i10 >= size || i10 == iMin || i10 == iMin2) {
            return;
        }
        M currentTimeline = getCurrentTimeline();
        this.f31693J++;
        d0.M(i10, iMin, iMin2, arrayList);
        this.f31699P = this.f31699P.a();
        v0 v0Var = new v0(arrayList, this.f31699P);
        s0 s0Var = this.f31737o0;
        s0 s0VarZ0 = z0(s0Var, v0Var, w0(currentTimeline, v0Var, v0(s0Var), t0(this.f31737o0)));
        R3.L l = this.f31699P;
        androidx.media3.exoplayer.d dVar = this.l;
        dVar.getClass();
        dVar.f31798h.obtainMessage(19, new androidx.media3.exoplayer.d.c(i10, iMin, iMin2, l)).b();
        K0(s0VarZ0, 0, false, 5, C.TIME_UNSET, -1, false);
    }

    @Override // p509z3.F
    public final boolean d0() {
        M0();
        return false;
    }

    @Override // p509z3.F
    @Deprecated
    public final void e0(int i10) {
        M0();
    }

    @Override // p509z3.F
    public final void f0(i4.g gVar) {
        M0();
        if (gVar == null) {
            M0();
            D0();
            G0(null);
            B0(0, 0);
            return;
        }
        D0();
        this.f31706W = true;
        this.f31705V = gVar;
        gVar.f8636c = this.w;
        Surface surface = gVar.f8634a;
        if (surface == null || !surface.isValid()) {
            G0(null);
            B0(0, 0);
        } else {
            G0(surface);
            Rect rect = gVar.f8635b;
            B0(rect.width(), rect.height());
        }
    }

    @Override // p509z3.F
    public final Looper getApplicationLooper() {
        return this.f31744t;
    }

    @Override // p509z3.F
    public final C7043f getAudioAttributes() {
        M0();
        return this.f31709Z;
    }

    @Override // p509z3.F
    public final long getBufferedPosition() {
        M0();
        if (!isPlayingAd()) {
            return getContentBufferedPosition();
        }
        s0 s0Var = this.f31737o0;
        return s0Var.f7150k.equals(s0Var.f7141b) ? d0.e0(this.f31737o0.f7155q) : getDuration();
    }

    @Override // p509z3.F
    public final long getContentBufferedPosition() {
        M0();
        if (this.f31737o0.f7140a.p()) {
            return this.f31741q0;
        }
        s0 s0Var = this.f31737o0;
        if (s0Var.f7150k.f16828d != s0Var.f7141b.f16828d) {
            return d0.e0(s0Var.f7140a.m(Z(), this.f86751a, 0L).f86544n);
        }
        long j10 = s0Var.f7155q;
        if (this.f31737o0.f7150k.b()) {
            s0 s0Var2 = this.f31737o0;
            M.b bVarG = s0Var2.f7140a.g(s0Var2.f7150k.f16825a, this.f31736o);
            long jD = bVarG.d(this.f31737o0.f7150k.f16826b);
            j10 = jD == Long.MIN_VALUE ? bVarG.f86507d : jD;
        }
        s0 s0Var3 = this.f31737o0;
        M m10 = s0Var3.f7140a;
        Object obj = s0Var3.f7150k.f16825a;
        M.b bVar = this.f31736o;
        m10.g(obj, bVar);
        return d0.e0(j10 + bVar.f86508e);
    }

    @Override // p509z3.F
    public final long getContentPosition() {
        M0();
        return t0(this.f31737o0);
    }

    @Override // p509z3.F
    public final int getCurrentAdGroupIndex() {
        M0();
        if (isPlayingAd()) {
            return this.f31737o0.f7141b.f16826b;
        }
        return -1;
    }

    @Override // p509z3.F
    public final int getCurrentAdIndexInAdGroup() {
        M0();
        if (isPlayingAd()) {
            return this.f31737o0.f7141b.f16827c;
        }
        return -1;
    }

    @Override // p509z3.F
    public final int getCurrentPeriodIndex() {
        M0();
        if (!this.f31737o0.f7140a.p()) {
            s0 s0Var = this.f31737o0;
            return s0Var.f7140a.b(s0Var.f7141b.f16825a);
        }
        int i10 = this.f31739p0;
        if (i10 == -1) {
            return 0;
        }
        return i10;
    }

    @Override // p509z3.F
    public final long getCurrentPosition() {
        M0();
        return d0.e0(u0(this.f31737o0));
    }

    @Override // p509z3.F
    public final M getCurrentTimeline() {
        M0();
        return this.f31737o0.f7140a;
    }

    @Override // p509z3.F
    public final long getDuration() {
        M0();
        if (!isPlayingAd()) {
            return getContentDuration();
        }
        s0 s0Var = this.f31737o0;
        InterfaceC1871v.b bVar = s0Var.f7141b;
        M m10 = s0Var.f7140a;
        Object obj = bVar.f16825a;
        M.b bVar2 = this.f31736o;
        m10.g(obj, bVar2);
        return d0.e0(bVar2.a(bVar.f16826b, bVar.f16827c));
    }

    @Override // p509z3.F
    public final boolean getPlayWhenReady() {
        M0();
        return this.f31737o0.l;
    }

    @Override // p509z3.F
    public final p509z3.E getPlaybackParameters() {
        M0();
        return this.f31737o0.f7153o;
    }

    @Override // p509z3.F
    public final int getPlaybackState() {
        M0();
        return this.f31737o0.f7144e;
    }

    @Override // p509z3.F
    public final int getPlaybackSuppressionReason() {
        M0();
        return this.f31737o0.f7152n;
    }

    @Override // p509z3.F
    public final int getRepeatMode() {
        M0();
        return this.f31691H;
    }

    @Override // p509z3.F
    public final boolean getShuffleModeEnabled() {
        M0();
        return this.f31692I;
    }

    @Override // p509z3.F
    public final long getTotalBufferedDuration() {
        M0();
        return d0.e0(this.f31737o0.f7156r);
    }

    @Override // p509z3.F
    public final float getVolume() {
        M0();
        return this.f31710a0;
    }

    @Override // p509z3.F
    public final y i0() {
        M0();
        return this.f31701R;
    }

    @Override // p509z3.F
    public final boolean isLoading() {
        M0();
        return this.f31737o0.f7146g;
    }

    @Override // p509z3.F
    public final boolean isPlayingAd() {
        M0();
        return this.f31737o0.f7141b.b();
    }

    @Override // androidx.media3.exoplayer.ExoPlayer
    public final boolean isScrubbingModeEnabled() {
        M0();
        return this.f31696M;
    }

    @Override // p509z3.F
    public final void j0(List list) {
        M0();
        ArrayList arrayListR0 = r0(list);
        M0();
        F0(arrayListR0, -1, C.TIME_UNSET, true);
    }

    @Override // p509z3.F
    public final long k0() {
        M0();
        return this.f31730k0;
    }

    @Override // p509z3.F
    public final void m(F.c cVar) {
        M0();
        cVar.getClass();
        this.f31732m.e(cVar);
    }

    @Override // p509z3.AbstractC7045h
    public final void m0(int i10, int i11, long j10, boolean z10) {
        M0();
        if (i10 == -1) {
            return;
        }
        m.n(i10 >= 0);
        M m10 = this.f31737o0.f7140a;
        if (m10.p() || i10 < m10.o()) {
            this.f31743s.e();
            this.f31693J++;
            if (isPlayingAd()) {
                C1005x.g("seekTo ignored because an ad is playing");
                androidx.media3.exoplayer.d.e eVar = new androidx.media3.exoplayer.d.e(this.f31737o0);
                eVar.a(1);
                c cVar = (c) this.f31729k.f7167b;
                cVar.getClass();
                cVar.f31727j.post(new A(cVar, 0, eVar));
                return;
            }
            s0 s0VarH = this.f31737o0;
            int i12 = s0VarH.f7144e;
            if (i12 == 3 || (i12 == 4 && !m10.p())) {
                s0VarH = this.f31737o0.h(2);
            }
            int iZ = Z();
            s0 s0VarZ0 = z0(s0VarH, m10, A0(m10, i10, j10));
            long jN = d0.N(j10);
            androidx.media3.exoplayer.d dVar = this.l;
            dVar.getClass();
            dVar.f31798h.obtainMessage(3, new androidx.media3.exoplayer.d.g(m10, i10, jN)).b();
            K0(s0VarZ0, 0, true, i11 == 11 ? 7 : 1, u0(s0VarZ0), iZ, z10);
        }
    }

    @Override // p509z3.F
    public final void o(int i10, boolean z10) {
        M0();
    }

    @Override // p509z3.F
    @Deprecated
    public final void p() {
        M0();
    }

    public final s0 p0(s0 s0Var, int i10, ArrayList arrayList) {
        M m10 = s0Var.f7140a;
        this.f31693J++;
        ArrayList arrayList2 = new ArrayList();
        int i11 = 0;
        while (true) {
            int size = arrayList.size();
            ArrayList arrayList3 = this.f31738p;
            if (i11 >= size) {
                this.f31699P = this.f31699P.cloneAndInsert(i10, arrayList2.size());
                v0 v0Var = new v0(arrayList3, this.f31699P);
                s0 s0VarZ0 = z0(s0Var, v0Var, w0(m10, v0Var, v0(s0Var), t0(s0Var)));
                R3.L l = this.f31699P;
                androidx.media3.exoplayer.d dVar = this.l;
                dVar.getClass();
                dVar.f31798h.obtainMessage(18, i10, 0, new androidx.media3.exoplayer.d.b(arrayList2, l, -1, C.TIME_UNSET)).b();
                return s0VarZ0;
            }
            h.c cVar = new h.c((InterfaceC1871v) arrayList.get(i11), this.f31740q);
            arrayList2.add(cVar);
            arrayList3.add(i11 + i10, new d(cVar.f32025b, cVar.f32024a));
            i11++;
        }
    }

    @Override // p509z3.F
    public final void prepare() {
        M0();
        s0 s0Var = this.f31737o0;
        if (s0Var.f7144e != 1) {
            return;
        }
        s0 s0VarF = s0Var.f(null);
        s0 s0VarY0 = y0(s0VarF, s0VarF.f7140a.p() ? 4 : 2);
        this.f31693J++;
        this.l.f31798h.obtainMessage(29).b();
        K0(s0VarY0, 1, false, 5, C.TIME_UNSET, -1, false);
    }

    @Override // p509z3.F
    public final void q(int i10) {
        M0();
    }

    public final y q0() {
        M currentTimeline = getCurrentTimeline();
        if (currentTimeline.p()) {
            return this.f31735n0;
        }
        C7059w c7059w = currentTimeline.m(Z(), this.f86751a, 0L).f86534c;
        y.a aVarA = this.f31735n0.a();
        y yVar = c7059w.f86992d;
        if (yVar != null) {
            CharSequence charSequence = yVar.f87169a;
            if (charSequence != null) {
                aVarA.f87203a = charSequence;
            }
            CharSequence charSequence2 = yVar.f87170b;
            if (charSequence2 != null) {
                aVarA.f87204b = charSequence2;
            }
            CharSequence charSequence3 = yVar.f87171c;
            if (charSequence3 != null) {
                aVarA.f87205c = charSequence3;
            }
            CharSequence charSequence4 = yVar.f87172d;
            if (charSequence4 != null) {
                aVarA.f87206d = charSequence4;
            }
            CharSequence charSequence5 = yVar.f87173e;
            if (charSequence5 != null) {
                aVarA.f87207e = charSequence5;
            }
            CharSequence charSequence6 = yVar.f87174f;
            if (charSequence6 != null) {
                aVarA.f87208f = charSequence6;
            }
            CharSequence charSequence7 = yVar.f87175g;
            if (charSequence7 != null) {
                aVarA.f87209g = charSequence7;
            }
            Long l = yVar.f87176h;
            if (l != null) {
                aVarA.c(l);
            }
            p509z3.G g10 = yVar.f87177i;
            if (g10 != null) {
                aVarA.f87211i = g10;
            }
            p509z3.G g11 = yVar.f87178j;
            if (g11 != null) {
                aVarA.f87212j = g11;
            }
            byte[] bArr = yVar.f87179k;
            Uri uri = yVar.f87181n;
            if (uri != null || bArr != null) {
                aVarA.f87215n = uri;
                aVarA.b(bArr, yVar.f87180m);
                aVarA.l = yVar.l;
            }
            Integer num = yVar.f87182o;
            if (num != null) {
                aVarA.f87216o = num;
            }
            Integer num2 = yVar.f87183p;
            if (num2 != null) {
                aVarA.f87217p = num2;
            }
            Integer num3 = yVar.f87184q;
            if (num3 != null) {
                aVarA.f87218q = num3;
            }
            Boolean bool = yVar.f87185r;
            if (bool != null) {
                aVarA.f87219r = bool;
            }
            Boolean bool2 = yVar.f87186s;
            if (bool2 != null) {
                aVarA.f87220s = bool2;
            }
            Integer num4 = yVar.f87187t;
            if (num4 != null) {
                aVarA.f87221t = num4;
            }
            Integer num5 = yVar.f87188u;
            if (num5 != null) {
                aVarA.f87221t = num5;
            }
            Integer num6 = yVar.f87189v;
            if (num6 != null) {
                aVarA.f87222u = num6;
            }
            Integer num7 = yVar.w;
            if (num7 != null) {
                aVarA.f87223v = num7;
            }
            Integer num8 = yVar.f87190x;
            if (num8 != null) {
                aVarA.w = num8;
            }
            Integer num9 = yVar.f87191y;
            if (num9 != null) {
                aVarA.f87224x = num9;
            }
            Integer num10 = yVar.f87192z;
            if (num10 != null) {
                aVarA.f87225y = num10;
            }
            CharSequence charSequence8 = yVar.f87158A;
            if (charSequence8 != null) {
                aVarA.f87226z = charSequence8;
            }
            CharSequence charSequence9 = yVar.f87159B;
            if (charSequence9 != null) {
                aVarA.f87193A = charSequence9;
            }
            CharSequence charSequence10 = yVar.f87160C;
            if (charSequence10 != null) {
                aVarA.f87194B = charSequence10;
            }
            Integer num11 = yVar.f87161D;
            if (num11 != null) {
                aVarA.f87195C = num11;
            }
            Integer num12 = yVar.f87162E;
            if (num12 != null) {
                aVarA.f87196D = num12;
            }
            CharSequence charSequence11 = yVar.f87163F;
            if (charSequence11 != null) {
                aVarA.f87197E = charSequence11;
            }
            CharSequence charSequence12 = yVar.f87164G;
            if (charSequence12 != null) {
                aVarA.f87198F = charSequence12;
            }
            CharSequence charSequence13 = yVar.f87165H;
            if (charSequence13 != null) {
                aVarA.f87199G = charSequence13;
            }
            Integer num13 = yVar.f87166I;
            if (num13 != null) {
                aVarA.f87200H = num13;
            }
            Bundle bundle = yVar.f87167J;
            if (bundle != null) {
                aVarA.f87201I = bundle;
            }
            Uf.E<String> e10 = yVar.f87168K;
            if (!e10.isEmpty()) {
                aVarA.f87202J = Uf.E.y(e10);
            }
        }
        return new y(aVarA);
    }

    public final ArrayList r0(List list) {
        ArrayList arrayList = new ArrayList();
        for (int i10 = 0; i10 < list.size(); i10++) {
            arrayList.add(this.f31742r.b((C7059w) list.get(i10)));
        }
        return arrayList;
    }

    @Override // androidx.media3.exoplayer.ExoPlayer
    public final void release() {
        String str;
        boolean zC;
        Context context;
        int i10 = 1;
        StringBuilder sb2 = new StringBuilder("Release ");
        sb2.append(Integer.toHexString(System.identityHashCode(this)));
        sb2.append(" [AndroidXMedia3/1.10.1] [");
        sb2.append(d0.f1724e);
        sb2.append("] [");
        HashSet<String> hashSet = x.f87120a;
        synchronized (x.class) {
            str = x.f87121b;
        }
        sb2.append(str);
        sb2.append("]");
        C1005x.f(sb2.toString());
        M0();
        this.f31748y.a();
        this.f31749z.b(false);
        this.f31684A.b(false);
        e eVar = this.f31688E;
        if (eVar != null && Build.VERSION.SDK_INT >= 34 && (context = eVar.f31760a.get()) != null) {
            context.unregisterDeviceIdChangeListener(eVar.f31761b);
        }
        O o10 = this.f31687D;
        o10.f1651f.b();
        o10.f1646a.m(o10.f1647b);
        androidx.media3.exoplayer.d dVar = this.l;
        if (dVar.f31806m0 || !dVar.f31803k.getThread().isAlive()) {
            zC = true;
        } else {
            dVar.f31806m0 = true;
            C0996n c0996n = new C0996n(dVar.f31776Q);
            dVar.f31798h.obtainMessage(7, c0996n).b();
            zC = c0996n.c(dVar.f31781X);
        }
        if (!zC) {
            this.f31732m.f(10, new H6.d(i10));
        }
        this.f31732m.d();
        this.f31727j.b();
        this.f31745u.b(this.f31743s);
        s0 s0Var = this.f31737o0;
        if (s0Var.f7154p) {
            this.f31737o0 = s0Var.a();
        }
        s0 s0VarY0 = y0(this.f31737o0, 1);
        this.f31737o0 = s0VarY0;
        s0 s0VarC = s0VarY0.c(s0VarY0.f7141b);
        this.f31737o0 = s0VarC;
        s0VarC.f7155q = s0VarC.f7157s;
        this.f31737o0.f7156r = 0L;
        this.f31743s.release();
        D0();
        Surface surface = this.f31704U;
        if (surface != null) {
            surface.release();
            this.f31704U = null;
        }
        this.f31716d0 = B3.c.f869d;
        this.f31724h0 = true;
    }

    @Override // p509z3.F
    public final void s(int i10, int i11, List<C7059w> list) {
        M0();
        m.n(i10 >= 0 && i11 >= i10);
        ArrayList arrayList = this.f31738p;
        int size = arrayList.size();
        if (i10 > size) {
            return;
        }
        int iMin = Math.min(i11, size);
        if (iMin - i10 == list.size()) {
            int i12 = i10;
            while (true) {
                if (i12 >= iMin) {
                    this.f31693J++;
                    this.l.f31798h.obtainMessage(27, i10, iMin, list).b();
                    for (int i13 = i10; i13 < iMin; i13++) {
                        d dVar = (d) arrayList.get(i13);
                        M m10 = dVar.f31759c;
                        C7059w c7059w = list.get(i13 - i10);
                        int i14 = R3.S.f16692g;
                        dVar.f31759c = m10 instanceof R3.S ? new R3.S(((R3.S) m10).f16786e, c7059w) : new R3.S(m10, c7059w);
                    }
                    K0(this.f31737o0.j(new v0(arrayList, this.f31699P)), 0, false, 4, C.TIME_UNSET, -1, false);
                    return;
                }
                if (!((d) arrayList.get(i12)).f31758b.f16700k.g(list.get(i12 - i10))) {
                    break;
                } else {
                    i12++;
                }
            }
        }
        ArrayList arrayListR0 = r0(list);
        if (!this.f31737o0.f7140a.p()) {
            s0 s0VarC0 = C0(p0(this.f31737o0, iMin, arrayListR0), i10, iMin);
            K0(s0VarC0, 0, !s0VarC0.f7141b.f16825a.equals(this.f31737o0.f7141b.f16825a), 4, u0(s0VarC0), -1, false);
        } else {
            boolean z10 = this.f31739p0 == -1;
            M0();
            F0(arrayListR0, -1, C.TIME_UNSET, z10);
        }
    }

    public final i s0(i.b bVar) {
        int iV0 = v0(this.f31737o0);
        M m10 = this.f31737o0.f7140a;
        if (iV0 == -1) {
            iV0 = 0;
        }
        androidx.media3.exoplayer.d dVar = this.l;
        return new i(dVar, bVar, m10, iV0, this.f31746v, dVar.f31803k);
    }

    @Override // androidx.media3.exoplayer.ExoPlayer
    public final void setImageOutput(ImageOutput imageOutput) {
        M0();
        E0(4, 15, imageOutput);
    }

    @Override // p509z3.F
    public final void setPlayWhenReady(boolean z10) {
        M0();
        J0(z10, 1);
    }

    @Override // p509z3.F
    public final void setRepeatMode(final int i10) {
        M0();
        if (this.f31691H != i10) {
            this.f31691H = i10;
            this.l.f31798h.obtainMessage(11, i10, 0).b();
            C1004w.a<F.c> aVar = new C1004w.a() { // from class: I3.t
                @Override // C3.C1004w.a
                public final void invoke(Object obj) {
                    ((z3.F.c) obj).onRepeatModeChanged(i10);
                }
            };
            C1004w<F.c> c1004w = this.f31732m;
            c1004w.c(8, aVar);
            I0();
            c1004w.b();
        }
    }

    @Override // androidx.media3.exoplayer.ExoPlayer
    public final void setScrubbingModeEnabled(boolean z10) {
        P pB;
        M0();
        if (z10 == this.f31696M) {
            return;
        }
        this.f31696M = z10;
        z0 z0Var = this.f31698O;
        if (!z0Var.f7191a.isEmpty()) {
            v vVar = this.f31725i;
            vVar.getClass();
            if (vVar instanceof U3.n) {
                P pA = vVar.a();
                if (z10) {
                    this.f31697N = pA.f86606I;
                    P.b bVarA = pA.a();
                    Uf.z0<Integer> it = z0Var.f7191a.iterator();
                    while (it.hasNext()) {
                        bVarA.h(it.next().intValue(), true);
                    }
                    pB = bVarA.b();
                } else {
                    pB = pA.a().f(this.f31697N).b();
                    this.f31697N = null;
                }
                if (!pB.equals(pA)) {
                    vVar.g(pB);
                }
            }
        }
        this.l.f31798h.obtainMessage(36, Boolean.valueOf(z10)).b();
        s0 s0Var = this.f31737o0;
        J0(s0Var.l, s0Var.f7151m);
    }

    @Override // p509z3.F
    public final void setShuffleModeEnabled(final boolean z10) {
        M0();
        if (this.f31692I != z10) {
            this.f31692I = z10;
            this.l.f31798h.obtainMessage(12, z10 ? 1 : 0, 0).b();
            C1004w.a<F.c> aVar = new C1004w.a() { // from class: I3.D
                @Override // C3.C1004w.a
                public final void invoke(Object obj) {
                    ((z3.F.c) obj).onShuffleModeEnabledChanged(z10);
                }
            };
            C1004w<F.c> c1004w = this.f31732m;
            c1004w.c(9, aVar);
            I0();
            c1004w.b();
        }
    }

    @Override // p509z3.F
    public final void setVideoSurface(Surface surface) {
        M0();
        D0();
        G0(surface);
        int i10 = surface == null ? 0 : -1;
        B0(i10, i10);
    }

    @Override // p509z3.F
    public final void setVolume(float f10) {
        M0();
        final float fI = d0.i(f10, 0.0f, 1.0f);
        float f11 = this.f31710a0;
        if (f11 == fI) {
            return;
        }
        if (fI != 0.0f) {
            f11 = fI;
        }
        this.f31712b0 = f11;
        this.f31710a0 = fI;
        this.l.f31798h.obtainMessage(32, Float.valueOf(fI)).b();
        this.f31732m.f(22, new C1004w.a() { // from class: I3.C
            @Override // C3.C1004w.a
            public final void invoke(Object obj) {
                ((z3.F.c) obj).onVolumeChanged(fI);
            }
        });
    }

    @Override // p509z3.F
    public final void stop() {
        M0();
        H0(null);
        this.f31716d0 = new B3.c(this.f31737o0.f7157s, l0.f22820e);
    }

    public final long t0(s0 s0Var) {
        if (!s0Var.f7141b.b()) {
            return d0.e0(u0(s0Var));
        }
        Object obj = s0Var.f7141b.f16825a;
        M m10 = s0Var.f7140a;
        M.b bVar = this.f31736o;
        m10.g(obj, bVar);
        long j10 = s0Var.f7142c;
        if (j10 == C.TIME_UNSET) {
            return d0.e0(m10.m(v0(s0Var), this.f86751a, 0L).f86543m);
        }
        return d0.e0(j10) + d0.e0(bVar.f86508e);
    }

    @Override // p509z3.F
    public final void u(C7043f c7043f, boolean z10) {
        M0();
        if (this.f31724h0) {
            return;
        }
        boolean zEquals = Objects.equals(this.f31709Z, c7043f);
        C1004w<F.c> c1004w = this.f31732m;
        if (!zEquals) {
            this.f31709Z = c7043f;
            E0(1, 3, c7043f);
            c1004w.c(20, new I3.F(c7043f, 0));
        }
        this.l.f31798h.obtainMessage(31, z10 ? 1 : 0, 0, this.f31709Z).b();
        c1004w.b();
    }

    public final long u0(s0 s0Var) {
        if (s0Var.f7140a.p()) {
            return d0.N(this.f31741q0);
        }
        long jL = s0Var.f7154p ? s0Var.l() : s0Var.f7157s;
        if (s0Var.f7141b.b()) {
            return jL;
        }
        M m10 = s0Var.f7140a;
        Object obj = s0Var.f7141b.f16825a;
        M.b bVar = this.f31736o;
        m10.g(obj, bVar);
        return jL + bVar.f86508e;
    }

    @Override // p509z3.F
    public final void v(int i10, int i11) {
        M0();
        m.n(i10 >= 0 && i11 >= i10);
        int size = this.f31738p.size();
        int iMin = Math.min(i11, size);
        if (i10 >= size || i10 == iMin) {
            return;
        }
        s0 s0VarC0 = C0(this.f31737o0, i10, iMin);
        K0(s0VarC0, 0, !s0VarC0.f7141b.f16825a.equals(this.f31737o0.f7141b.f16825a), 4, u0(s0VarC0), -1, false);
    }

    public final int v0(s0 s0Var) {
        if (s0Var.f7140a.p()) {
            return this.f31739p0;
        }
        return s0Var.f7140a.g(s0Var.f7141b.f16825a, this.f31736o).f86506c;
    }

    public final Pair w0(M m10, v0 v0Var, int i10, long j10) {
        boolean zP = m10.p();
        long j11 = C.TIME_UNSET;
        if (zP || v0Var.p()) {
            boolean z10 = !m10.p() && v0Var.p();
            int i11 = z10 ? -1 : i10;
            if (!z10) {
                j11 = j10;
            }
            return A0(v0Var, i11, j11);
        }
        Pair<Object, Long> pairI = m10.i(this.f86751a, this.f31736o, i10, d0.N(j10));
        Object obj = pairI.first;
        if (v0Var.b(obj) != -1) {
            return pairI;
        }
        int iT = androidx.media3.exoplayer.d.T(this.f86751a, this.f31736o, this.f31691H, this.f31692I, obj, m10, v0Var);
        if (iT == -1) {
            return A0(v0Var, -1, C.TIME_UNSET);
        }
        M.d dVar = this.f86751a;
        v0Var.m(iT, dVar, 0L);
        return A0(v0Var, iT, d0.e0(dVar.f86543m));
    }

    @Override // p509z3.F
    public final void x() {
        M0();
        if (this.f31710a0 == 0.0f) {
            float f10 = this.f31712b0;
            if (f10 != 0.0f) {
                setVolume(f10);
            }
        }
    }

    @Override // p509z3.F
    public final void z(int i10) {
        M0();
    }

    public final s0 z0(s0 s0Var, M m10, Pair<Object, Long> pair) {
        List<z> list;
        m.n(m10.p() || pair != null);
        M m11 = s0Var.f7140a;
        long jT0 = t0(s0Var);
        s0 s0VarJ = s0Var.j(m10);
        if (m10.p()) {
            InterfaceC1871v.b bVar = s0.f7139u;
            long jN = d0.N(this.f31741q0);
            s0 s0VarC = s0VarJ.d(bVar, jN, jN, jN, 0L, R3.T.f16694d, this.f31711b, l0.f22820e).c(bVar);
            s0VarC.f7155q = s0VarC.f7157s;
            return s0VarC;
        }
        Object obj = s0VarJ.f7141b.f16825a;
        int i10 = d0.f1720a;
        boolean zEquals = obj.equals(pair.first);
        InterfaceC1871v.b bVar2 = !zEquals ? new InterfaceC1871v.b(pair.first) : s0VarJ.f7141b;
        long jLongValue = ((Long) pair.second).longValue();
        long jN2 = d0.N(jT0);
        if (!m11.p()) {
            jN2 -= m11.g(obj, this.f31736o).f86508e;
            if (zEquals && jN2 - jLongValue == 1 && jN2 == m11.g(obj, this.f31736o).f86507d) {
                jN2--;
            }
        }
        if (!zEquals || jLongValue < jN2) {
            InterfaceC1871v.b bVar3 = bVar2;
            m.y(!bVar3.b());
            R3.T t9 = !zEquals ? R3.T.f16694d : s0VarJ.f7147h;
            w wVar = !zEquals ? this.f31711b : s0VarJ.f7148i;
            if (zEquals) {
                list = s0VarJ.f7149j;
            } else {
                Uf.E.b bVar4 = Uf.E.f22670b;
                list = l0.f22820e;
            }
            s0 s0VarC2 = s0VarJ.d(bVar3, jLongValue, jLongValue, jLongValue, 0L, t9, wVar, list).c(bVar3);
            s0VarC2.f7155q = jLongValue;
            return s0VarC2;
        }
        if (jLongValue != jN2) {
            InterfaceC1871v.b bVar5 = bVar2;
            m.y(!bVar5.b());
            long jMax = Math.max(0L, s0VarJ.f7156r - (jLongValue - jN2));
            long j10 = s0VarJ.f7155q;
            if (s0VarJ.f7150k.equals(s0VarJ.f7141b)) {
                j10 = jLongValue + jMax;
            }
            s0 s0VarD = s0VarJ.d(bVar5, jLongValue, jLongValue, jLongValue, jMax, s0VarJ.f7147h, s0VarJ.f7148i, s0VarJ.f7149j);
            s0VarD.f7155q = j10;
            return s0VarD;
        }
        int iB = m10.b(s0VarJ.f7150k.f16825a);
        if (iB != -1 && m10.f(iB, this.f31736o, false).f86506c == m10.g(bVar2.f16825a, this.f31736o).f86506c) {
            return s0VarJ;
        }
        m10.g(bVar2.f16825a, this.f31736o);
        long jA = bVar2.b() ? this.f31736o.a(bVar2.f16826b, bVar2.f16827c) : this.f31736o.f86507d;
        InterfaceC1871v.b bVar6 = bVar2;
        s0 s0VarC3 = s0VarJ.d(bVar6, s0VarJ.f7157s, s0VarJ.f7157s, s0VarJ.f7143d, jA - s0VarJ.f7157s, s0VarJ.f7147h, s0VarJ.f7148i, s0VarJ.f7149j).c(bVar6);
        s0VarC3.f7155q = jA;
        return s0VarC3;
    }

    @Override // p509z3.F
    public final C1290k a() {
        M0();
        return this.f31737o0.f7145f;
    }

    /* JADX INFO: compiled from: MusicApp */
    public final class b implements SurfaceHolder.Callback, TextureView.SurfaceTextureListener, Y3.j.b, A3.c.b, ExoPlayer.a, O.a {
        public b() {
        }

        @Override // Y3.j.b
        public final void a(Surface surface) {
            c.this.G0(surface);
        }

        @Override // androidx.media3.exoplayer.ExoPlayer.a
        public final void b() {
            c.this.L0();
        }

        @Override // Y3.j.b
        public final void c() {
            c.this.G0(null);
        }

        @Override // android.view.TextureView.SurfaceTextureListener
        public final void onSurfaceTextureAvailable(SurfaceTexture surfaceTexture, int i10, int i11) {
            c cVar = c.this;
            cVar.getClass();
            Surface surface = new Surface(surfaceTexture);
            cVar.G0(surface);
            cVar.f31704U = surface;
            cVar.B0(i10, i11);
        }

        @Override // android.view.TextureView.SurfaceTextureListener
        public final boolean onSurfaceTextureDestroyed(SurfaceTexture surfaceTexture) {
            c cVar = c.this;
            cVar.G0(null);
            cVar.B0(0, 0);
            return true;
        }

        @Override // android.view.TextureView.SurfaceTextureListener
        public final void onSurfaceTextureSizeChanged(SurfaceTexture surfaceTexture, int i10, int i11) {
            c.this.B0(i10, i11);
        }

        @Override // android.view.SurfaceHolder.Callback
        public final void surfaceChanged(SurfaceHolder surfaceHolder, int i10, int i11, int i12) {
            c.this.B0(i11, i12);
        }

        @Override // android.view.SurfaceHolder.Callback
        public final void surfaceCreated(SurfaceHolder surfaceHolder) {
            c cVar = c.this;
            if (cVar.f31706W) {
                cVar.G0(surfaceHolder.getSurface());
            }
        }

        @Override // android.view.SurfaceHolder.Callback
        public final void surfaceDestroyed(SurfaceHolder surfaceHolder) {
            c cVar = c.this;
            if (cVar.f31706W) {
                cVar.G0(null);
            }
            cVar.B0(0, 0);
        }

        @Override // android.view.TextureView.SurfaceTextureListener
        public final void onSurfaceTextureUpdated(SurfaceTexture surfaceTexture) {
        }
    }
}
