package androidx.media3.exoplayer;

import android.content.Context;
import android.media.MediaFormat;
import android.os.Handler;
import android.os.HandlerThread;
import android.os.Looper;
import android.os.Message;
import android.os.SystemClock;
import android.os.Trace;
import android.util.Pair;
import androidx.media3.exoplayer.C9201d;
import androidx.media3.exoplayer.drm.InterfaceC9207f;
import com.apple.android.music.remoteclient.generated.ContentItemMetadataProtobuf;
import com.google.android.exoplayer2.C16311C;
import java.io.IOException;
import java.util.ArrayList;
import java.util.Collections;
import java.util.HashMap;
import java.util.List;
import java.util.Objects;
import p003A3.C0051f;
import p003A3.C0052g;
import p047C3.C0502P;
import p047C3.C0503Q;
import p047C3.C0504S;
import p047C3.C0519d0;
import p047C3.C0538n;
import p047C3.C0550x;
import p047C3.InterfaceC0546t;
import p112F3.C1253k;
import p112F3.C1255m;
import p174I3.C2180A0;
import p174I3.C2182B0;
import p174I3.C2202W;
import p174I3.C2213d0;
import p174I3.C2215e0;
import p174I3.C2218g;
import p174I3.C2220h;
import p174I3.C2226k;
import p174I3.C2243s0;
import p174I3.C2245t0;
import p174I3.C2247u0;
import p174I3.C2248v;
import p174I3.C2249v0;
import p174I3.C2251w0;
import p174I3.C2253x0;
import p174I3.C2257z0;
import p174I3.InterfaceC2211c0;
import p174I3.RunnableC2179A;
import p174I3.RunnableC2205Z;
import p195J3.C2478R0;
import p195J3.InterfaceC2487a;
import p277N3.InterfaceC3817d;
import p360R3.C4975T;
import p360R3.C4979b;
import p360R3.InterfaceC4966J;
import p360R3.InterfaceC4967K;
import p360R3.InterfaceC4968L;
import p360R3.InterfaceC4998u;
import p360R3.InterfaceC4999v;
import p422U3.AbstractC6605v;
import p422U3.C6606w;
import p422U3.InterfaceC6600q;
import p434Uf.AbstractC6765E;
import p434Uf.C6809l0;
import p441V3.C7033g;
import p441V3.InterfaceC7030d;
import p481X3.InterfaceC7647n;
import p987z3.AbstractC25712M;
import p987z3.C25700A;
import p987z3.C25701B;
import p987z3.C25704E;
import p987z3.C25722a;
import p987z3.C25727f;
import p987z3.C25739r;
import p987z3.C25744w;
import p987z3.C25747z;

/* JADX INFO: renamed from: androidx.media3.exoplayer.d */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final class C9201d implements Handler.Callback, InterfaceC4998u.a, C9232i.a, InterfaceC7647n {

    /* JADX INFO: renamed from: J0 */
    public static final long f32234J0 = C0519d0.m991e0(10000);

    /* JADX INFO: renamed from: A0 */
    public long f32235A0;

    /* JADX INFO: renamed from: B0 */
    public int f32236B0;

    /* JADX INFO: renamed from: C0 */
    public boolean f32237C0;

    /* JADX INFO: renamed from: D0 */
    public C2226k f32238D0;

    /* JADX INFO: renamed from: E0 */
    public long f32239E0;

    /* JADX INFO: renamed from: F0 */
    public ExoPlayer.C9197c f32240F0;

    /* JADX INFO: renamed from: G0 */
    public long f32241G0;

    /* JADX INFO: renamed from: H */
    public final boolean f32242H;

    /* JADX INFO: renamed from: H0 */
    public boolean f32243H0;

    /* JADX INFO: renamed from: I0 */
    public float f32244I0;

    /* JADX INFO: renamed from: L */
    public final C2220h f32245L;

    /* JADX INFO: renamed from: M */
    public final ArrayList<d> f32246M;

    /* JADX INFO: renamed from: Q */
    public final C0503Q f32247Q;

    /* JADX INFO: renamed from: T */
    public final C2248v f32248T;

    /* JADX INFO: renamed from: U */
    public final C9230g f32249U;

    /* JADX INFO: renamed from: V */
    public final C9231h f32250V;

    /* JADX INFO: renamed from: W */
    public final C2218g f32251W;

    /* JADX INFO: renamed from: X */
    public final long f32252X;

    /* JADX INFO: renamed from: Y */
    public final C2478R0 f32253Y;

    /* JADX INFO: renamed from: Z */
    public final InterfaceC2487a f32254Z;

    /* JADX INFO: renamed from: a */
    public final C2253x0[] f32255a;

    /* JADX INFO: renamed from: a0 */
    public final InterfaceC0546t f32256a0;

    /* JADX INFO: renamed from: b */
    public final InterfaceC9235k[] f32257b;

    /* JADX INFO: renamed from: b0 */
    public final boolean f32258b0;

    /* JADX INFO: renamed from: c */
    public final boolean[] f32259c;

    /* JADX INFO: renamed from: c0 */
    public final C0052g f32260c0;

    /* JADX INFO: renamed from: d */
    public final AbstractC6605v f32261d;

    /* JADX INFO: renamed from: d0 */
    public final boolean f32262d0;

    /* JADX INFO: renamed from: e */
    public final C6606w f32263e;

    /* JADX INFO: renamed from: e0 */
    public C2180A0 f32264e0;

    /* JADX INFO: renamed from: f */
    public final InterfaceC9228e f32265f;

    /* JADX INFO: renamed from: f0 */
    public C2257z0 f32266f0;

    /* JADX INFO: renamed from: g */
    public final InterfaceC7030d f32267g;

    /* JADX INFO: renamed from: g0 */
    public boolean f32268g0;

    /* JADX INFO: renamed from: h */
    public final InterfaceC0546t f32269h;

    /* JADX INFO: renamed from: h0 */
    public boolean f32270h0;

    /* JADX INFO: renamed from: i0 */
    public g f32271i0;

    /* JADX INFO: renamed from: j */
    public final C2245t0 f32272j;

    /* JADX INFO: renamed from: j0 */
    public int f32273j0;

    /* JADX INFO: renamed from: k */
    public final Looper f32274k;

    /* JADX INFO: renamed from: k0 */
    public C2243s0 f32275k0;

    /* JADX INFO: renamed from: l */
    public final AbstractC25712M.d f32276l;

    /* JADX INFO: renamed from: l0 */
    public e f32277l0;

    /* JADX INFO: renamed from: m0 */
    public boolean f32278m0;

    /* JADX INFO: renamed from: n0 */
    public boolean f32279n0;

    /* JADX INFO: renamed from: o0 */
    public boolean f32280o0;

    /* JADX INFO: renamed from: p0 */
    public boolean f32281p0;

    /* JADX INFO: renamed from: q0 */
    public long f32282q0;

    /* JADX INFO: renamed from: r0 */
    public boolean f32283r0;

    /* JADX INFO: renamed from: s0 */
    public int f32284s0;

    /* JADX INFO: renamed from: t0 */
    public boolean f32285t0;

    /* JADX INFO: renamed from: u0 */
    public boolean f32286u0;

    /* JADX INFO: renamed from: v0 */
    public boolean f32287v0;

    /* JADX INFO: renamed from: w0 */
    public boolean f32288w0;

    /* JADX INFO: renamed from: x */
    public final AbstractC25712M.b f32289x;

    /* JADX INFO: renamed from: x0 */
    public int f32290x0;

    /* JADX INFO: renamed from: y */
    public final long f32291y;

    /* JADX INFO: renamed from: y0 */
    public g f32292y0;

    /* JADX INFO: renamed from: z0 */
    public long f32293z0;

    /* JADX INFO: renamed from: androidx.media3.exoplayer.d$a */
    /* JADX INFO: compiled from: MusicApp */
    public class a implements InterfaceC9234j.a {
        public a() {
        }

        @Override // androidx.media3.exoplayer.InterfaceC9234j.a
        /* JADX INFO: renamed from: a */
        public final void mo12956a() {
            C9201d.this.f32287v0 = true;
        }

        @Override // androidx.media3.exoplayer.InterfaceC9234j.a
        /* JADX INFO: renamed from: b */
        public final void mo12957b() {
            C9201d c9201d = C9201d.this;
            if (c9201d.f32268g0) {
                c9201d.f32266f0.getClass();
            } else if (!c9201d.f32288w0) {
                return;
            }
            c9201d.f32269h.sendEmptyMessage(2);
        }
    }

    /* JADX INFO: renamed from: androidx.media3.exoplayer.d$b */
    /* JADX INFO: compiled from: MusicApp */
    public static final class b {

        /* JADX INFO: renamed from: a */
        public final ArrayList f32295a;

        /* JADX INFO: renamed from: b */
        public final InterfaceC4968L f32296b;

        /* JADX INFO: renamed from: c */
        public final int f32297c;

        /* JADX INFO: renamed from: d */
        public final long f32298d;

        public b() {
            throw null;
        }

        public b(ArrayList arrayList, InterfaceC4968L interfaceC4968L, int i10, long j10) {
            this.f32295a = arrayList;
            this.f32296b = interfaceC4968L;
            this.f32297c = i10;
            this.f32298d = j10;
        }
    }

    /* JADX INFO: renamed from: androidx.media3.exoplayer.d$c */
    /* JADX INFO: compiled from: MusicApp */
    public static class c {

        /* JADX INFO: renamed from: a */
        public final int f32299a;

        /* JADX INFO: renamed from: b */
        public final int f32300b;

        /* JADX INFO: renamed from: c */
        public final int f32301c;

        /* JADX INFO: renamed from: d */
        public final InterfaceC4968L f32302d;

        public c(int i10, int i11, int i12, InterfaceC4968L interfaceC4968L) {
            this.f32299a = i10;
            this.f32300b = i11;
            this.f32301c = i12;
            this.f32302d = interfaceC4968L;
        }
    }

    /* JADX INFO: renamed from: androidx.media3.exoplayer.d$d */
    /* JADX INFO: compiled from: MusicApp */
    public static final class d implements Comparable<d> {
        @Override // java.lang.Comparable
        public final int compareTo(d dVar) {
            dVar.getClass();
            return 0;
        }
    }

    /* JADX INFO: renamed from: androidx.media3.exoplayer.d$e */
    /* JADX INFO: compiled from: MusicApp */
    public static final class e {

        /* JADX INFO: renamed from: a */
        public boolean f32303a;

        /* JADX INFO: renamed from: b */
        public C2243s0 f32304b;

        /* JADX INFO: renamed from: c */
        public int f32305c;

        /* JADX INFO: renamed from: d */
        public boolean f32306d;

        /* JADX INFO: renamed from: e */
        public int f32307e;

        public e(C2243s0 c2243s0) {
            this.f32304b = c2243s0;
        }

        /* JADX INFO: renamed from: a */
        public final void m12958a(int i10) {
            this.f32303a |= i10 > 0;
            this.f32305c += i10;
        }
    }

    /* JADX INFO: renamed from: androidx.media3.exoplayer.d$f */
    /* JADX INFO: compiled from: MusicApp */
    public static final class f {

        /* JADX INFO: renamed from: a */
        public final InterfaceC4999v.b f32308a;

        /* JADX INFO: renamed from: b */
        public final long f32309b;

        /* JADX INFO: renamed from: c */
        public final long f32310c;

        /* JADX INFO: renamed from: d */
        public final boolean f32311d;

        /* JADX INFO: renamed from: e */
        public final boolean f32312e;

        /* JADX INFO: renamed from: f */
        public final boolean f32313f;

        /* JADX INFO: renamed from: g */
        public final boolean f32314g;

        /* JADX INFO: renamed from: h */
        public final boolean f32315h;

        /* JADX INFO: renamed from: i */
        public final int f32316i;

        public f(InterfaceC4999v.b bVar, long j10, long j11, boolean z10, boolean z11, boolean z12, boolean z13, boolean z14, int i10) {
            this.f32308a = bVar;
            this.f32309b = j10;
            this.f32310c = j11;
            this.f32311d = z10;
            this.f32312e = z11;
            this.f32313f = z12;
            this.f32314g = z13;
            this.f32315h = z14;
            this.f32316i = i10;
        }
    }

    /* JADX INFO: renamed from: androidx.media3.exoplayer.d$g */
    /* JADX INFO: compiled from: MusicApp */
    public static final class g {

        /* JADX INFO: renamed from: a */
        public final AbstractC25712M f32317a;

        /* JADX INFO: renamed from: b */
        public final int f32318b;

        /* JADX INFO: renamed from: c */
        public final long f32319c;

        public g(AbstractC25712M abstractC25712M, int i10, long j10) {
            this.f32317a = abstractC25712M;
            this.f32318b = i10;
            this.f32319c = j10;
        }
    }

    public C9201d(Context context, InterfaceC9234j[] interfaceC9234jArr, InterfaceC9234j[] interfaceC9234jArr2, AbstractC6605v abstractC6605v, C6606w c6606w, InterfaceC9228e interfaceC9228e, InterfaceC7030d interfaceC7030d, int i10, boolean z10, InterfaceC2487a interfaceC2487a, C2180A0 c2180a0, C2218g c2218g, long j10, Looper looper, C0503Q c0503q, C2248v c2248v, C2478R0 c2478r0, final InterfaceC7647n interfaceC7647n, boolean z11) {
        Looper looper2;
        ExoPlayer.C9197c c9197c = ExoPlayer.C9197c.f32109a;
        this.f32241G0 = C16311C.TIME_UNSET;
        this.f32248T = c2248v;
        this.f32261d = abstractC6605v;
        this.f32263e = c6606w;
        this.f32265f = interfaceC9228e;
        this.f32267g = interfaceC7030d;
        this.f32284s0 = i10;
        this.f32285t0 = z10;
        this.f32264e0 = c2180a0;
        this.f32251W = c2218g;
        this.f32252X = j10;
        boolean z12 = false;
        this.f32279n0 = false;
        this.f32247Q = c0503q;
        this.f32253Y = c2478r0;
        this.f32240F0 = c9197c;
        this.f32254Z = interfaceC2487a;
        this.f32244I0 = 1.0f;
        this.f32266f0 = C2257z0.f7264b;
        this.f32262d0 = z11;
        this.f32239E0 = C16311C.TIME_UNSET;
        this.f32282q0 = C16311C.TIME_UNSET;
        this.f32291y = interfaceC9228e.getBackBufferDurationUs();
        this.f32242H = interfaceC9228e.retainBackBufferFromKeyframe();
        AbstractC25712M.a aVar = AbstractC25712M.f88414a;
        C2243s0 c2243s0M3602k = C2243s0.m3602k(c6606w);
        this.f32275k0 = c2243s0M3602k;
        this.f32277l0 = new e(c2243s0M3602k);
        this.f32257b = new InterfaceC9235k[interfaceC9234jArr.length];
        this.f32259c = new boolean[interfaceC9234jArr.length];
        InterfaceC9235k.a aVarMo8935b = abstractC6605v.mo8935b();
        this.f32255a = new C2253x0[interfaceC9234jArr.length];
        boolean z13 = false;
        for (int i11 = 0; i11 < interfaceC9234jArr.length; i11++) {
            interfaceC9234jArr[i11].mo12834m(i11, c2478r0, c0503q);
            this.f32257b[i11] = interfaceC9234jArr[i11].getCapabilities();
            if (aVarMo8935b != null) {
                AbstractC9198a abstractC9198a = (AbstractC9198a) this.f32257b[i11];
                synchronized (abstractC9198a.f32115a) {
                    abstractC9198a.f32114T = aVarMo8935b;
                }
            }
            InterfaceC9234j interfaceC9234j = interfaceC9234jArr2[i11];
            if (interfaceC9234j != null) {
                interfaceC9234j.mo12834m(i11, c2478r0, c0503q);
                z13 = true;
            }
            this.f32255a[i11] = new C2253x0(interfaceC9234jArr[i11], interfaceC9234jArr2[i11], i11);
        }
        this.f32258b0 = z13;
        this.f32245L = new C2220h(this, c0503q);
        this.f32246M = new ArrayList<>();
        this.f32276l = new AbstractC25712M.d();
        this.f32289x = new AbstractC25712M.b();
        C1255m.m2211y(abstractC6605v.f22332a == null);
        abstractC6605v.f22332a = this;
        abstractC6605v.f22333b = interfaceC7030d;
        this.f32237C0 = true;
        C0504S c0504sCreateHandler = c0503q.createHandler(looper, null);
        this.f32256a0 = c0504sCreateHandler;
        this.f32249U = new C9230g(interfaceC2487a, c0504sCreateHandler, new C2202W(this, 0));
        this.f32250V = new C9231h(this, interfaceC2487a, c0504sCreateHandler, c2478r0);
        C2245t0 c2245t0 = new C2245t0();
        this.f32272j = c2245t0;
        synchronized (c2245t0.f7233a) {
            try {
                if (c2245t0.f7234b == null) {
                    if (c2245t0.f7236d == 0 && c2245t0.f7235c == null) {
                        z12 = true;
                    }
                    C1255m.m2211y(z12);
                    HandlerThread handlerThread = new HandlerThread("ExoPlayer:Playback", -16);
                    c2245t0.f7235c = handlerThread;
                    handlerThread.start();
                    c2245t0.f7234b = c2245t0.f7235c.getLooper();
                }
                c2245t0.f7236d++;
                looper2 = c2245t0.f7234b;
            } catch (Throwable th2) {
                throw th2;
            }
        }
        this.f32274k = looper2;
        C0504S c0504sCreateHandler2 = c0503q.createHandler(looper2, this);
        this.f32269h = c0504sCreateHandler2;
        this.f32260c0 = new C0052g(context, looper2, this);
        c0504sCreateHandler2.obtainMessage(35, new InterfaceC7647n() { // from class: I3.X
            @Override // p481X3.InterfaceC7647n
            /* JADX INFO: renamed from: a */
            public final void mo3561a(long j11, long j12, C25739r c25739r, MediaFormat mediaFormat) {
                C9201d c9201d = this.f7074a;
                c9201d.getClass();
                interfaceC7647n.mo3561a(j11, j12, c25739r, mediaFormat);
                c9201d.mo3561a(j11, j12, c25739r, mediaFormat);
            }
        }).m920b();
        c0504sCreateHandler2.obtainMessage(39, new InterfaceC3817d() { // from class: I3.Y
            @Override // p277N3.InterfaceC3817d
            /* JADX INFO: renamed from: a */
            public final void mo3562a() {
                C9201d c9201d = this.f7076a;
                if (c9201d.f32270h0) {
                    c9201d.f32269h.obtainMessage(37).m920b();
                }
            }
        }).m920b();
    }

    /* JADX INFO: renamed from: S */
    public static Pair<Object, Long> m12877S(AbstractC25712M abstractC25712M, g gVar, boolean z10, int i10, boolean z11, AbstractC25712M.d dVar, AbstractC25712M.b bVar) {
        int iM12878T;
        AbstractC25712M abstractC25712M2 = gVar.f32317a;
        if (abstractC25712M.m32091p()) {
            return null;
        }
        AbstractC25712M abstractC25712M3 = abstractC25712M2.m32091p() ? abstractC25712M : abstractC25712M2;
        try {
            Pair<Object, Long> pairM32088i = abstractC25712M3.m32088i(dVar, bVar, gVar.f32318b, gVar.f32319c);
            if (!abstractC25712M.equals(abstractC25712M3)) {
                if (abstractC25712M.mo3564b(pairM32088i.first) == -1) {
                    if (!z10 || (iM12878T = m12878T(dVar, bVar, i10, z11, pairM32088i.first, abstractC25712M3, abstractC25712M)) == -1) {
                        return null;
                    }
                    return abstractC25712M.m32088i(dVar, bVar, iM12878T, C16311C.TIME_UNSET);
                }
                if (abstractC25712M3.mo3568g(pairM32088i.first, bVar).f88429f && abstractC25712M3.mo3571m(bVar.f88426c, dVar, 0L).f88467o == abstractC25712M3.mo3564b(pairM32088i.first)) {
                    return abstractC25712M.m32088i(dVar, bVar, abstractC25712M.mo3568g(pairM32088i.first, bVar).f88426c, gVar.f32319c);
                }
            }
            return pairM32088i;
        } catch (IndexOutOfBoundsException unused) {
            return null;
        }
    }

    /* JADX INFO: renamed from: T */
    public static int m12878T(AbstractC25712M.d dVar, AbstractC25712M.b bVar, int i10, boolean z10, Object obj, AbstractC25712M abstractC25712M, AbstractC25712M abstractC25712M2) {
        AbstractC25712M abstractC25712M3 = abstractC25712M;
        Object obj2 = abstractC25712M3.mo3571m(abstractC25712M3.mo3568g(obj, bVar).f88426c, dVar, 0L).f88453a;
        for (int i11 = 0; i11 < abstractC25712M2.mo3618o(); i11++) {
            if (abstractC25712M2.mo3571m(i11, dVar, 0L).f88453a.equals(obj2)) {
                return i11;
            }
        }
        int iMo3564b = abstractC25712M3.mo3564b(obj);
        int iMo3617h = abstractC25712M3.mo3617h();
        int iMo3564b2 = -1;
        int i12 = 0;
        while (i12 < iMo3617h && iMo3564b2 == -1) {
            AbstractC25712M abstractC25712M4 = abstractC25712M3;
            int iM32087d = abstractC25712M4.m32087d(iMo3564b, bVar, dVar, i10, z10);
            if (iM32087d == -1) {
                break;
            }
            iMo3564b2 = abstractC25712M2.mo3564b(abstractC25712M4.mo3570l(iM32087d));
            i12++;
            abstractC25712M3 = abstractC25712M4;
            iMo3564b = iM32087d;
        }
        if (iMo3564b2 == -1) {
            return -1;
        }
        return abstractC25712M2.mo3567f(iMo3564b2, bVar, false).f88426c;
    }

    /* JADX WARN: Type inference failed for: r1v0, types: [R3.K, R3.u, java.lang.Object] */
    /* JADX INFO: renamed from: z */
    public static boolean m12879z(C2213d0 c2213d0) {
        if (c2213d0 != null) {
            try {
                ?? r10 = c2213d0.f7087a;
                if (c2213d0.f7091e) {
                    for (InterfaceC4966J interfaceC4966J : c2213d0.f7089c) {
                        if (interfaceC4966J != null) {
                            interfaceC4966J.maybeThrowError();
                        }
                    }
                } else {
                    r10.maybeThrowPrepareError();
                }
                if ((!c2213d0.f7091e ? 0L : r10.getNextLoadPositionUs()) != Long.MIN_VALUE) {
                    return true;
                }
            } catch (IOException unused) {
            }
        }
        return false;
    }

    /* JADX INFO: renamed from: A */
    public final boolean m12880A(int i10, InterfaceC4999v.b bVar) {
        C9230g c9230g = this.f32249U;
        C2213d0 c2213d0 = c9230g.f32478l;
        if (c2213d0 != null && c2213d0.f7093g.f7115a.equals(bVar)) {
            C2253x0 c2253x0 = this.f32255a[i10];
            C2213d0 c2213d1 = c9230g.f32478l;
            int i11 = c2253x0.f7258d;
            boolean z10 = (i11 == 2 || i11 == 4) && c2253x0.m3623c(c2213d1) == c2253x0.f7255a;
            boolean z11 = c2253x0.f7258d == 3 && c2253x0.m3623c(c2213d1) == c2253x0.f7257c;
            if (z10 || z11) {
                return true;
            }
        }
        return false;
    }

    /* JADX INFO: renamed from: A0 */
    public final void m12881A0(int i10, int i11, int i12, boolean z10) throws C2226k {
        boolean z11 = z10 && i10 != -1;
        if (i10 == -1) {
            i12 = 2;
        } else if (i12 == 2) {
            i12 = 1;
        }
        boolean z12 = this.f32268g0;
        if (i10 == 0) {
            i11 = 1;
        } else if (i11 == 1) {
            i11 = z12 ? 4 : 0;
        }
        C2243s0 c2243s0 = this.f32275k0;
        if (c2243s0.f7223l == z11 && c2243s0.f7225n == i11 && c2243s0.f7224m == i12) {
            return;
        }
        this.f32275k0 = c2243s0.m3607e(i12, i11, z11);
        m12887D0(false, false);
        C9230g c9230g = this.f32249U;
        for (C2213d0 c2213d0 = c9230g.f32476j; c2213d0 != null; c2213d0 = c2213d0.f7099m) {
            for (InterfaceC6600q interfaceC6600q : c2213d0.f7101o.f22336c) {
                if (interfaceC6600q != null) {
                    interfaceC6600q.mo8922e(z11);
                }
            }
        }
        if (!m12940r0()) {
            m12948v0();
            m12883B0();
            C2243s0 c2243s1 = this.f32275k0;
            if (c2243s1.f7227p) {
                this.f32275k0 = c2243s1.m3611i(false);
            }
            c9230g.m13020n(this.f32293z0);
            return;
        }
        int i13 = this.f32275k0.f7216e;
        InterfaceC0546t interfaceC0546t = this.f32269h;
        if (i13 != 3) {
            if (i13 == 2) {
                interfaceC0546t.sendEmptyMessage(2);
                return;
            }
            return;
        }
        C2220h c2220h = this.f32245L;
        c2220h.f7153f = true;
        C2182B0 c2182b0 = c2220h.f7148a;
        if (!c2182b0.f7039b) {
            c2182b0.f7038a.getClass();
            c2182b0.f7041d = SystemClock.elapsedRealtime();
            c2182b0.f7039b = true;
        }
        m12944t0();
        interfaceC0546t.sendEmptyMessage(2);
    }

    /* JADX INFO: renamed from: B */
    public final boolean m12882B() {
        C2213d0 c2213d0 = this.f32249U.f32476j;
        long j10 = c2213d0.f7093g.f7120f;
        if (c2213d0.f7091e) {
            return j10 == C16311C.TIME_UNSET || this.f32275k0.f7230s < j10 || !m12940r0();
        }
        return false;
    }

    /* JADX WARN: Code duplicated, block: B:49:0x00e1  */
    /* JADX WARN: Type inference failed for: r2v21, types: [R3.u, java.lang.Object] */
    /* JADX INFO: renamed from: B0 */
    public final void m12883B0() throws C2226k {
        int i10;
        long j10;
        C25704E playbackParameters;
        long j11;
        float f10;
        C2213d0 c2213d0 = this.f32249U.f32476j;
        if (c2213d0 == null) {
            return;
        }
        long discontinuity = c2213d0.f7091e ? c2213d0.f7087a.readDiscontinuity() : -9223372036854775807L;
        if (discontinuity != C16311C.TIME_UNSET) {
            if (!c2213d0.m3587g()) {
                this.f32249U.m13022p(c2213d0);
                m12945u(false);
                m12884C();
            }
            m12900Q(discontinuity, true);
            if (discontinuity != this.f32275k0.f7230s) {
                C2243s0 c2243s0 = this.f32275k0;
                i10 = 16;
                j10 = 0;
                this.f32275k0 = m12953y(c2243s0.f7213b, discontinuity, c2243s0.f7214c, discontinuity, true, 5);
            } else {
                i10 = 16;
                j10 = 0;
            }
        } else {
            i10 = 16;
            j10 = 0;
            C2220h c2220h = this.f32245L;
            boolean z10 = c2213d0 != this.f32249U.f32477k;
            InterfaceC9234j interfaceC9234j = c2220h.f7150c;
            C2182B0 c2182b0 = c2220h.f7148a;
            if (interfaceC9234j == null || interfaceC9234j.isEnded() || ((z10 && c2220h.f7150c.getState() != 2) || (!c2220h.f7150c.isReady() && (z10 || c2220h.f7150c.hasReadStreamToEnd())))) {
                c2220h.f7152e = true;
                if (c2220h.f7153f && !c2182b0.f7039b) {
                    c2182b0.f7038a.getClass();
                    c2182b0.f7041d = SystemClock.elapsedRealtime();
                    c2182b0.f7039b = true;
                }
            } else {
                InterfaceC2211c0 interfaceC2211c0 = c2220h.f7151d;
                interfaceC2211c0.getClass();
                long positionUs = interfaceC2211c0.getPositionUs();
                if (!c2220h.f7152e) {
                    c2182b0.m3556a(positionUs);
                    playbackParameters = interfaceC2211c0.getPlaybackParameters();
                    if (!playbackParameters.equals(c2182b0.f7042e)) {
                        c2182b0.mo3557b(playbackParameters);
                        c2220h.f7149b.f32269h.obtainMessage(16, playbackParameters).m920b();
                    }
                } else if (positionUs >= c2182b0.getPositionUs()) {
                    c2220h.f7152e = false;
                    if (c2220h.f7153f && !c2182b0.f7039b) {
                        c2182b0.f7038a.getClass();
                        c2182b0.f7041d = SystemClock.elapsedRealtime();
                        c2182b0.f7039b = true;
                    }
                    c2182b0.m3556a(positionUs);
                    playbackParameters = interfaceC2211c0.getPlaybackParameters();
                    if (!playbackParameters.equals(c2182b0.f7042e)) {
                        c2182b0.mo3557b(playbackParameters);
                        c2220h.f7149b.f32269h.obtainMessage(16, playbackParameters).m920b();
                    }
                } else if (c2182b0.f7039b) {
                    c2182b0.m3556a(c2182b0.getPositionUs());
                    c2182b0.f7039b = false;
                }
            }
            long positionUs2 = c2220h.getPositionUs();
            this.f32293z0 = positionUs2;
            long j12 = positionUs2 - c2213d0.f7102p;
            long j13 = this.f32275k0.f7230s;
            if (!this.f32246M.isEmpty() && !this.f32275k0.f7213b.m7293b()) {
                if (this.f32237C0) {
                    j13--;
                    this.f32237C0 = false;
                }
                C2243s0 c2243s1 = this.f32275k0;
                int iMo3564b = c2243s1.f7212a.mo3564b(c2243s1.f7213b.f17038a);
                int iMin = Math.min(this.f32236B0, this.f32246M.size());
                d dVar = iMin > 0 ? this.f32246M.get(iMin - 1) : null;
                while (dVar != null && (iMo3564b < 0 || (iMo3564b == 0 && 0 > j13))) {
                    int i11 = iMin - 1;
                    dVar = i11 > 0 ? this.f32246M.get(iMin - 2) : null;
                    iMin = i11;
                }
                if (iMin < this.f32246M.size()) {
                    this.f32246M.get(iMin);
                }
                this.f32236B0 = iMin;
            }
            if (this.f32245L.mo3576g()) {
                boolean z11 = !this.f32277l0.f32306d;
                C2243s0 c2243s2 = this.f32275k0;
                this.f32275k0 = m12953y(c2243s2.f7213b, j12, c2243s2.f7214c, j12, z11, 6);
            } else {
                C2243s0 c2243s3 = this.f32275k0;
                c2243s3.f7230s = j12;
                c2243s3.f7231t = SystemClock.elapsedRealtime();
            }
        }
        this.f32275k0.f7228q = this.f32249U.f32479m.m3584d();
        C2243s0 c2243s4 = this.f32275k0;
        c2243s4.f7229r = m12935p(c2243s4.f7228q);
        C2243s0 c2243s5 = this.f32275k0;
        if (c2243s5.f7223l && c2243s5.f7216e == 3 && m12942s0(c2243s5.f7212a, c2243s5.f7213b)) {
            C2243s0 c2243s6 = this.f32275k0;
            float f11 = 1.0f;
            if (c2243s6.f7226o.f88372a == 1.0f) {
                C2218g c2218g = this.f32251W;
                long jM12929m = m12929m(c2243s6.f7212a, c2243s6.f7213b.f17038a, c2243s6.f7230s);
                long j14 = this.f32275k0.f7229r;
                if (c2218g.f7136c != C16311C.TIME_UNSET) {
                    long j15 = jM12929m - j14;
                    long j16 = c2218g.f7146m;
                    if (j16 == C16311C.TIME_UNSET) {
                        c2218g.f7146m = j15;
                        c2218g.f7147n = j10;
                    } else {
                        long jMax = Math.max(j15, (long) ((j15 * 9.999871E-4f) + (j16 * 0.999f)));
                        c2218g.f7146m = jMax;
                        c2218g.f7147n = (long) ((9.999871E-4f * Math.abs(j15 - jMax)) + (c2218g.f7147n * 0.999f));
                    }
                    if (c2218g.f7145l != C16311C.TIME_UNSET) {
                        j11 = 1000;
                        if (SystemClock.elapsedRealtime() - c2218g.f7145l < 1000) {
                            f11 = c2218g.f7144k;
                        }
                    } else {
                        j11 = 1000;
                    }
                    c2218g.f7145l = SystemClock.elapsedRealtime();
                    long j17 = (c2218g.f7147n * 3) + c2218g.f7146m;
                    if (c2218g.f7141h > j17) {
                        float fM969N = C0519d0.m969N(j11);
                        f10 = 1.0E-7f;
                        long[] jArr = {j17, c2218g.f7138e, c2218g.f7141h - (((long) ((c2218g.f7144k - 1.0f) * fM969N)) + ((long) ((c2218g.f7142i - 1.0f) * fM969N)))};
                        long j18 = jArr[0];
                        for (int i12 = 1; i12 < 3; i12++) {
                            long j19 = jArr[i12];
                            if (j19 > j18) {
                                j18 = j19;
                            }
                        }
                        c2218g.f7141h = j18;
                    } else {
                        f10 = 1.0E-7f;
                        long jM997k = C0519d0.m997k(jM12929m - ((long) (Math.max(0.0f, c2218g.f7144k - 1.0f) / 1.0E-7f)), c2218g.f7141h, j17);
                        c2218g.f7141h = jM997k;
                        long j20 = c2218g.f7140g;
                        if (j20 != C16311C.TIME_UNSET && jM997k > j20) {
                            c2218g.f7141h = j20;
                        }
                    }
                    long j21 = jM12929m - c2218g.f7141h;
                    if (Math.abs(j21) < c2218g.f7134a) {
                        c2218g.f7144k = 1.0f;
                    } else {
                        c2218g.f7144k = C0519d0.m995i((f10 * j21) + 1.0f, c2218g.f7143j, c2218g.f7142i);
                    }
                    f11 = c2218g.f7144k;
                }
                if (this.f32245L.getPlaybackParameters().f88372a != f11) {
                    C25704E c25704e = new C25704E(f11, this.f32275k0.f7226o.f88373b);
                    this.f32269h.removeMessages(i10);
                    this.f32245L.mo3557b(c25704e);
                    m12951x(this.f32275k0.f7226o, this.f32245L.getPlaybackParameters().f88372a, false, false);
                }
            }
        }
    }

    /* JADX WARN: Type inference failed for: r1v11, types: [R3.u, java.lang.Object] */
    /* JADX WARN: Type inference failed for: r1v17, types: [R3.K, java.lang.Object] */
    /* JADX WARN: Type inference failed for: r7v1, types: [R3.K, java.lang.Object] */
    /* JADX INFO: renamed from: C */
    public final void m12884C() {
        long j10;
        long j11;
        boolean zMo12843e;
        if (m12879z(this.f32249U.f32479m)) {
            C2213d0 c2213d0 = this.f32249U.f32479m;
            long jM12935p = m12935p(!c2213d0.f7091e ? 0L : c2213d0.f7087a.getNextLoadPositionUs());
            if (c2213d0 == this.f32249U.f32476j) {
                j10 = this.f32293z0;
                j11 = c2213d0.f7102p;
            } else {
                j10 = this.f32293z0 - c2213d0.f7102p;
                j11 = c2213d0.f7093g.f7116b;
            }
            long j12 = j10 - j11;
            long j13 = m12942s0(this.f32275k0.f7212a, c2213d0.f7093g.f7115a) ? this.f32251W.f7141h : -9223372036854775807L;
            C2478R0 c2478r0 = this.f32253Y;
            AbstractC25712M abstractC25712M = this.f32275k0.f7212a;
            InterfaceC4999v.b bVar = c2213d0.f7093g.f7115a;
            float f10 = this.f32245L.getPlaybackParameters().f88372a;
            boolean z10 = this.f32275k0.f7223l;
            InterfaceC9228e.a aVar = new InterfaceC9228e.a(c2478r0, abstractC25712M, bVar, j12, jM12935p, f10, this.f32281p0, j13);
            zMo12843e = this.f32265f.mo12843e(aVar);
            C2213d0 c2213d1 = this.f32249U.f32476j;
            if (!zMo12843e && c2213d1.f7091e && jM12935p < 500000 && (this.f32291y > 0 || this.f32242H)) {
                c2213d1.f7087a.discardBuffer(this.f32275k0.f7230s, false);
                zMo12843e = this.f32265f.mo12843e(aVar);
            }
        } else {
            zMo12843e = false;
        }
        this.f32283r0 = zMo12843e;
        if (zMo12843e) {
            C2213d0 c2213d2 = this.f32249U.f32479m;
            c2213d2.getClass();
            C9229f.a aVar2 = new C9229f.a();
            aVar2.f32464a = this.f32293z0 - c2213d2.f7102p;
            float f11 = this.f32245L.getPlaybackParameters().f88372a;
            C1255m.m2200n(f11 > 0.0f || f11 == -3.4028235E38f);
            aVar2.f32465b = f11;
            long j14 = this.f32282q0;
            C1255m.m2200n(j14 >= 0 || j14 == C16311C.TIME_UNSET);
            aVar2.f32466c = j14;
            C9229f c9229f = new C9229f(aVar2);
            C1255m.m2211y(c2213d2.f7099m == null);
            c2213d2.f7087a.mo5351a(c9229f);
        }
        m12950w0();
    }

    /* JADX INFO: renamed from: C0 */
    public final void m12885C0(AbstractC25712M abstractC25712M, InterfaceC4999v.b bVar, AbstractC25712M abstractC25712M2, InterfaceC4999v.b bVar2, long j10, boolean z10) throws C2226k {
        if (!m12942s0(abstractC25712M, bVar)) {
            C25704E c25704e = bVar.m7293b() ? C25704E.f88369d : this.f32275k0.f7226o;
            C2220h c2220h = this.f32245L;
            if (c2220h.getPlaybackParameters().equals(c25704e)) {
                return;
            }
            this.f32269h.removeMessages(16);
            c2220h.mo3557b(c25704e);
            m12951x(this.f32275k0.f7226o, c25704e.f88372a, false, false);
            return;
        }
        Object obj = bVar.f17038a;
        AbstractC25712M.b bVar3 = this.f32289x;
        int i10 = abstractC25712M.mo3568g(obj, bVar3).f88426c;
        AbstractC25712M.d dVar = this.f32276l;
        abstractC25712M.m32090n(i10, dVar);
        C25744w.f fVar = dVar.f88463k;
        C2218g c2218g = this.f32251W;
        c2218g.getClass();
        c2218g.f7136c = C0519d0.m969N(fVar.f89004a);
        c2218g.f7139f = C0519d0.m969N(fVar.f89005b);
        c2218g.f7140g = C0519d0.m969N(fVar.f89006c);
        float f10 = fVar.f89007d;
        if (f10 == -3.4028235E38f) {
            f10 = 0.97f;
        }
        c2218g.f7143j = f10;
        float f11 = fVar.f89008e;
        if (f11 == -3.4028235E38f) {
            f11 = 1.03f;
        }
        c2218g.f7142i = f11;
        if (f10 == 1.0f && f11 == 1.0f) {
            c2218g.f7136c = C16311C.TIME_UNSET;
        }
        c2218g.m3594a();
        if (j10 != C16311C.TIME_UNSET) {
            c2218g.f7137d = m12929m(abstractC25712M, obj, j10);
            c2218g.m3594a();
            return;
        }
        if (!Objects.equals(!abstractC25712M2.m32091p() ? abstractC25712M2.mo3571m(abstractC25712M2.mo3568g(bVar2.f17038a, bVar3).f88426c, dVar, 0L).f88453a : null, dVar.f88453a) || z10) {
            c2218g.f7137d = C16311C.TIME_UNSET;
            c2218g.m3594a();
        }
    }

    /* JADX WARN: Type inference failed for: r1v1, types: [R3.K, R3.u, java.lang.Object] */
    /* JADX INFO: renamed from: D */
    public final void m12886D() {
        C9230g c9230g = this.f32249U;
        c9230g.m13018l();
        C2213d0 c2213d0 = c9230g.f32480n;
        if (c2213d0 != null) {
            if (!c2213d0.f7090d || c2213d0.f7091e) {
                ?? r10 = c2213d0.f7087a;
                if (r10.isLoading()) {
                    return;
                }
                AbstractC25712M abstractC25712M = this.f32275k0.f7212a;
                if (c2213d0.f7091e) {
                    r10.getBufferedPositionUs();
                }
                if (this.f32265f.mo12845g()) {
                    if (!c2213d0.f7090d) {
                        C2215e0 c2215e0 = c2213d0.f7093g;
                        c2213d0.f7090d = true;
                        r10.mo5354d(this, c2215e0.f7116b);
                        return;
                    }
                    C9229f.a aVar = new C9229f.a();
                    aVar.f32464a = this.f32293z0 - c2213d0.f7102p;
                    float f10 = this.f32245L.getPlaybackParameters().f88372a;
                    C1255m.m2200n(f10 > 0.0f || f10 == -3.4028235E38f);
                    aVar.f32465b = f10;
                    long j10 = this.f32282q0;
                    C1255m.m2200n(j10 >= 0 || j10 == C16311C.TIME_UNSET);
                    aVar.f32466c = j10;
                    C9229f c9229f = new C9229f(aVar);
                    C1255m.m2211y(c2213d0.f7099m == null);
                    r10.mo5351a(c9229f);
                }
            }
        }
    }

    /* JADX INFO: renamed from: D0 */
    public final void m12887D0(boolean z10, boolean z11) {
        long jElapsedRealtime;
        this.f32281p0 = z10;
        if (!z10 || z11) {
            jElapsedRealtime = C16311C.TIME_UNSET;
        } else {
            this.f32247Q.getClass();
            jElapsedRealtime = SystemClock.elapsedRealtime();
        }
        this.f32282q0 = jElapsedRealtime;
    }

    /* JADX INFO: renamed from: E */
    public final void m12888E() {
        e eVar = this.f32277l0;
        C2243s0 c2243s0 = this.f32275k0;
        boolean z10 = eVar.f32303a | (eVar.f32304b != c2243s0);
        eVar.f32303a = z10;
        eVar.f32304b = c2243s0;
        if (z10) {
            C9200c c9200c = (C9200c) this.f32248T.f7240b;
            c9200c.getClass();
            c9200c.f32196j.post(new RunnableC2179A(c9200c, 0, eVar));
            this.f32277l0 = new e(this.f32275k0);
        }
    }

    /* JADX INFO: renamed from: F */
    public final void m12889F(int i10) throws C2226k, IOException {
        C2253x0 c2253x0 = this.f32255a[i10];
        try {
            C2213d0 c2213d0 = this.f32249U.f32476j;
            c2213d0.getClass();
            InterfaceC9234j interfaceC9234jM3623c = c2253x0.m3623c(c2213d0);
            interfaceC9234jM3623c.getClass();
            interfaceC9234jM3623c.maybeThrowStreamError();
        } catch (IOException | RuntimeException e10) {
            int trackType = c2253x0.f7255a.getTrackType();
            if (trackType != 3 && trackType != 5) {
                throw e10;
            }
            C6606w c6606w = this.f32249U.f32476j.f7101o;
            C0550x.m1060e("Disabling track due to error: " + C25739r.m32154c(c6606w.f22336c[i10].getSelectedFormat()), e10);
            C6606w c6606w2 = new C6606w((C2251w0[]) c6606w.f22335b.clone(), (InterfaceC6600q[]) c6606w.f22336c.clone(), c6606w.f22337d, c6606w.f22338e);
            c6606w2.f22335b[i10] = null;
            c6606w2.f22336c[i10] = null;
            m12921i(i10);
            C2213d0 c2213d1 = this.f32249U.f32476j;
            c2213d1.m3581a(c6606w2, this.f32275k0.f7230s, false, new boolean[c2213d1.f7096j.length]);
        }
    }

    /* JADX INFO: renamed from: G */
    public final void m12890G(final int i10, final boolean z10) {
        boolean[] zArr = this.f32259c;
        if (zArr[i10] != z10) {
            zArr[i10] = z10;
            this.f32256a0.post(new Runnable() { // from class: I3.V
                @Override // java.lang.Runnable
                public final void run() {
                    C9201d c9201d = this.f7069a;
                    C2253x0[] c2253x0Arr = c9201d.f32255a;
                    int i11 = i10;
                    c9201d.f32254Z.mo3882A(i11, c2253x0Arr[i11].f7255a.getTrackType(), z10);
                }
            });
        }
    }

    /* JADX INFO: renamed from: H */
    public final void m12891H() throws Throwable {
        m12947v(this.f32250V.m13028b(), true);
    }

    /* JADX INFO: renamed from: I */
    public final void m12892I(c cVar) throws Throwable {
        AbstractC25712M abstractC25712MM13028b;
        this.f32277l0.m12958a(1);
        int i10 = cVar.f32299a;
        C9231h c9231h = this.f32250V;
        c9231h.getClass();
        ArrayList arrayList = c9231h.f32486b;
        int i11 = cVar.f32300b;
        int i12 = cVar.f32301c;
        C1255m.m2200n(i10 >= 0 && i10 <= i11 && i11 <= arrayList.size() && i12 >= 0);
        c9231h.f32494j = cVar.f32302d;
        if (i10 == i11 || i10 == i12) {
            abstractC25712MM13028b = c9231h.m13028b();
        } else {
            int iMin = Math.min(i10, i12);
            int iMax = Math.max(((i11 - i10) + i12) - 1, i11 - 1);
            int iMo3618o = ((C9231h.c) arrayList.get(iMin)).f32505d;
            C0519d0.m968M(i10, i11, i12, arrayList);
            while (iMin <= iMax) {
                C9231h.c cVar2 = (C9231h.c) arrayList.get(iMin);
                cVar2.f32505d = iMo3618o;
                iMo3618o += cVar2.f32502a.f17022o.f16998e.mo3618o();
                iMin++;
            }
            abstractC25712MM13028b = c9231h.m13028b();
        }
        m12947v(abstractC25712MM13028b, false);
    }

    /* JADX INFO: renamed from: J */
    public final void m12893J() throws C2226k {
        this.f32277l0.m12958a(1);
        int i10 = 0;
        m12898O(false, false, false, true);
        this.f32265f.mo12840b(this.f32253Y);
        m12932n0(this.f32275k0.f7212a.m32091p() ? 4 : 2);
        C2243s0 c2243s0 = this.f32275k0;
        boolean z10 = c2243s0.f7223l;
        m12881A0(this.f32260c0.m140d(c2243s0.f7216e, z10), c2243s0.f7225n, c2243s0.f7224m, z10);
        C7033g transferListener = this.f32267g.getTransferListener();
        C9231h c9231h = this.f32250V;
        C1255m.m2211y(!c9231h.f32495k);
        c9231h.f32496l = transferListener;
        while (true) {
            ArrayList arrayList = c9231h.f32486b;
            if (i10 >= arrayList.size()) {
                c9231h.f32495k = true;
                this.f32269h.sendEmptyMessage(2);
                return;
            } else {
                C9231h.c cVar = (C9231h.c) arrayList.get(i10);
                c9231h.m13031e(cVar);
                c9231h.f32491g.add(cVar);
                i10++;
            }
        }
    }

    /* JADX INFO: renamed from: K */
    public final void m12894K(C0538n c0538n) {
        C2245t0 c2245t0 = this.f32272j;
        InterfaceC0546t interfaceC0546t = this.f32269h;
        try {
            m12898O(true, false, true, false);
            m12895L();
            this.f32265f.mo12842d(this.f32253Y);
            C0052g c0052g = this.f32260c0;
            c0052g.f138c = null;
            c0052g.m137a();
            c0052g.m139c(0);
            this.f32261d.mo8936d();
            m12932n0(1);
        } finally {
            interfaceC0546t.mo914b();
            c2245t0.m3615a();
            c0538n.m1038d();
        }
    }

    /* JADX INFO: renamed from: L */
    public final void m12895L() {
        for (int i10 = 0; i10 < this.f32255a.length; i10++) {
            AbstractC9198a abstractC9198a = (AbstractC9198a) this.f32257b[i10];
            synchronized (abstractC9198a.f32115a) {
                abstractC9198a.f32114T = null;
            }
            C2253x0 c2253x0 = this.f32255a[i10];
            c2253x0.f7255a.release();
            c2253x0.f7259e = false;
            InterfaceC9234j interfaceC9234j = c2253x0.f7257c;
            if (interfaceC9234j != null) {
                interfaceC9234j.release();
                c2253x0.f7260f = false;
            }
        }
    }

    /* JADX INFO: renamed from: M */
    public final void m12896M(int i10, int i11, InterfaceC4968L interfaceC4968L) throws Throwable {
        this.f32277l0.m12958a(1);
        C9231h c9231h = this.f32250V;
        c9231h.getClass();
        C1255m.m2200n(i10 >= 0 && i10 <= i11 && i11 <= c9231h.f32486b.size());
        c9231h.f32494j = interfaceC4968L;
        c9231h.m13033g(i10, i11);
        m12947v(c9231h.m13028b(), false);
    }

    /* JADX WARN: Code duplicated, block: B:78:0x016b  */
    /* JADX WARN: Code duplicated, block: B:91:? A[RETURN, SYNTHETIC] */
    /* JADX INFO: renamed from: N */
    public final void m12897N() throws C2226k {
        int i10;
        int i11;
        float f10 = this.f32245L.getPlaybackParameters().f88372a;
        C9230g c9230g = this.f32249U;
        C2213d0 c2213d0 = c9230g.f32476j;
        C2213d0 c2213d1 = c9230g.f32477k;
        C6606w c6606w = null;
        C2213d0 c2213d2 = c2213d0;
        boolean z10 = true;
        while (c2213d2 != null && c2213d2.f7091e) {
            C2243s0 c2243s0 = this.f32275k0;
            C6606w c6606wM3590j = c2213d2.m3590j(f10, c2243s0.f7212a, c2243s0.f7223l);
            C6606w c6606w2 = c2213d2 == this.f32249U.f32476j ? c6606wM3590j : c6606w;
            C6606w c6606w3 = c2213d2.f7101o;
            if (c6606w3 != null) {
                int length = c6606w3.f22336c.length;
                InterfaceC6600q[] interfaceC6600qArr = c6606wM3590j.f22336c;
                if (length == interfaceC6600qArr.length) {
                    int i12 = 0;
                    while (true) {
                        if (i12 >= interfaceC6600qArr.length) {
                            if (c2213d2 == c2213d1) {
                                z10 = false;
                            }
                            c2213d2 = c2213d2.f7099m;
                            c6606w = c6606w2;
                        } else if (c6606wM3590j.m8958a(c6606w3, i12)) {
                            i12++;
                        }
                    }
                }
            }
            if (!z10) {
                i10 = 4;
                this.f32249U.m13022p(c2213d2);
                if (c2213d2.f7091e) {
                    long jMax = Math.max(c2213d2.f7093g.f7116b, this.f32293z0 - c2213d2.f7102p);
                    if (this.f32258b0 && m12915f() && this.f32249U.f32478l == c2213d2) {
                        m12919h();
                    }
                    i11 = 4;
                    c2213d2.m3581a(c6606wM3590j, jMax, false, new boolean[c2213d2.f7096j.length]);
                }
                m12945u(true);
                if (this.f32275k0.f7216e != i11) {
                    m12884C();
                    m12883B0();
                    this.f32269h.sendEmptyMessage(2);
                    return;
                }
                return;
            }
            C9230g c9230g2 = this.f32249U;
            C2213d0 c2213d3 = c9230g2.f32476j;
            boolean z11 = (c9230g2.m13022p(c2213d3) & 1) != 0;
            boolean[] zArr = new boolean[this.f32255a.length];
            c6606w2.getClass();
            long jM3581a = c2213d3.m3581a(c6606w2, this.f32275k0.f7230s, z11, zArr);
            C2243s0 c2243s1 = this.f32275k0;
            boolean z12 = (c2243s1.f7216e == 4 || jM3581a == c2243s1.f7230s) ? false : true;
            C2243s0 c2243s2 = this.f32275k0;
            i10 = 4;
            this.f32275k0 = m12953y(c2243s2.f7213b, jM3581a, c2243s2.f7214c, c2243s2.f7215d, z12, 5);
            if (z12) {
                m12900Q(jM3581a, true);
            }
            m12919h();
            boolean[] zArr2 = new boolean[this.f32255a.length];
            int i13 = 0;
            while (true) {
                C2253x0[] c2253x0Arr = this.f32255a;
                if (i13 >= c2253x0Arr.length) {
                    break;
                }
                int iM3622b = c2253x0Arr[i13].m3622b();
                zArr2[i13] = this.f32255a[i13].m3626f();
                C2253x0 c2253x0 = this.f32255a[i13];
                InterfaceC4966J interfaceC4966J = c2213d3.f7089c[i13];
                C2220h c2220h = this.f32245L;
                long j10 = this.f32293z0;
                boolean z13 = zArr[i13];
                InterfaceC9234j interfaceC9234j = c2253x0.f7255a;
                if (C2253x0.m3619g(interfaceC9234j)) {
                    if (interfaceC4966J != interfaceC9234j.getStream()) {
                        c2253x0.m3621a(interfaceC9234j, c2220h);
                    } else if (z13) {
                        interfaceC9234j.mo12833k(j10, true);
                    }
                }
                InterfaceC9234j interfaceC9234j2 = c2253x0.f7257c;
                if (interfaceC9234j2 != null && C2253x0.m3619g(interfaceC9234j2)) {
                    if (interfaceC4966J != interfaceC9234j2.getStream()) {
                        c2253x0.m3621a(interfaceC9234j2, c2220h);
                    } else if (z13) {
                        interfaceC9234j2.mo12833k(j10, true);
                    }
                }
                if (iM3622b - this.f32255a[i13].m3622b() > 0) {
                    m12890G(i13, false);
                }
                this.f32290x0 -= iM3622b - this.f32255a[i13].m3622b();
                i13++;
            }
            m12927l(zArr2, this.f32293z0);
            c2213d3.f7094h = true;
            i11 = i10;
            m12945u(true);
            if (this.f32275k0.f7216e != i11) {
                m12884C();
                m12883B0();
                this.f32269h.sendEmptyMessage(2);
                return;
            }
            return;
        }
    }

    /* JADX WARN: Code duplicated, block: B:104:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:34:0x0096  */
    /* JADX WARN: Code duplicated, block: B:61:0x0130  */
    /* JADX WARN: Code duplicated, block: B:63:0x0135  */
    /* JADX WARN: Code duplicated, block: B:65:0x013a  */
    /* JADX WARN: Code duplicated, block: B:67:0x013f  */
    /* JADX WARN: Code duplicated, block: B:69:0x0144  */
    /* JADX WARN: Code duplicated, block: B:71:0x0149  */
    /* JADX WARN: Code duplicated, block: B:73:0x0150  */
    /* JADX WARN: Code duplicated, block: B:76:0x017a  */
    /* JADX WARN: Code duplicated, block: B:78:0x0184  */
    /* JADX WARN: Code duplicated, block: B:82:0x019e  */
    /* JADX INFO: renamed from: O */
    public final void m12898O(boolean z10, boolean z11, boolean z12, boolean z13) {
        long j10;
        boolean z14;
        long j11;
        long j12;
        AbstractC25712M abstractC25712M;
        InterfaceC4999v.b bVar;
        C2243s0 c2243s0;
        C4975T c4975t;
        C6606w c6606w;
        List list;
        C9230g c9230g;
        this.f32269h.removeMessages(2);
        this.f32270h0 = false;
        if (this.f32271i0 != null) {
            this.f32277l0.m12958a(1);
            this.f32271i0 = null;
        }
        this.f32238D0 = null;
        m12887D0(false, true);
        C2220h c2220h = this.f32245L;
        c2220h.f7153f = false;
        C2182B0 c2182b0 = c2220h.f7148a;
        if (c2182b0.f7039b) {
            c2182b0.m3556a(c2182b0.getPositionUs());
            c2182b0.f7039b = false;
        }
        this.f32293z0 = 1000000000000L;
        for (int i10 = 0; i10 < this.f32255a.length; i10++) {
            try {
                m12921i(i10);
            } catch (C2226k | RuntimeException e10) {
                C0550x.m1060e("Disable failed.", e10);
            }
        }
        this.f32241G0 = C16311C.TIME_UNSET;
        if (z10) {
            for (C2253x0 c2253x0 : this.f32255a) {
                try {
                    c2253x0.m3629j();
                } catch (RuntimeException e11) {
                    C0550x.m1060e("Reset failed.", e11);
                }
            }
        }
        this.f32290x0 = 0;
        C2243s0 c2243s1 = this.f32275k0;
        InterfaceC4999v.b bVar2 = c2243s1.f7213b;
        long j13 = c2243s1.f7230s;
        if (this.f32275k0.f7213b.m7293b()) {
            j10 = this.f32275k0.f7214c;
        } else {
            C2243s0 c2243s2 = this.f32275k0;
            AbstractC25712M.b bVar3 = this.f32289x;
            InterfaceC4999v.b bVar4 = c2243s2.f7213b;
            AbstractC25712M abstractC25712M2 = c2243s2.f7212a;
            if (abstractC25712M2.m32091p() || abstractC25712M2.mo3568g(bVar4.f17038a, bVar3).f88429f) {
                j10 = this.f32275k0.f7214c;
            } else {
                j10 = this.f32275k0.f7230s;
            }
        }
        if (z11) {
            this.f32292y0 = null;
            Pair<InterfaceC4999v.b, Long> pairM12933o = m12933o(this.f32275k0.f7212a);
            bVar2 = (InterfaceC4999v.b) pairM12933o.first;
            long jLongValue = ((Long) pairM12933o.second).longValue();
            z14 = !bVar2.equals(this.f32275k0.f7213b);
            j12 = -9223372036854775807L;
            j11 = jLongValue;
        } else {
            z14 = false;
            j11 = j13;
            j12 = j10;
        }
        this.f32249U.m13008b();
        this.f32283r0 = false;
        AbstractC25712M abstractC25712M3 = this.f32275k0.f7212a;
        if (z12 && (abstractC25712M3 instanceof C2249v0)) {
            C2249v0 c2249v0 = (C2249v0) abstractC25712M3;
            InterfaceC4968L interfaceC4968L = this.f32250V.f32494j;
            AbstractC25712M[] abstractC25712MArr = c2249v0.f7245l;
            AbstractC25712M[] abstractC25712MArr2 = new AbstractC25712M[abstractC25712MArr.length];
            for (int i11 = 0; i11 < abstractC25712MArr.length; i11++) {
                abstractC25712MArr2[i11] = new C2247u0(abstractC25712MArr[i11]);
            }
            C2249v0 c2249v1 = new C2249v0(abstractC25712MArr2, c2249v0.f7246m, interfaceC4968L);
            if (bVar2.f17039b != -1) {
                c2249v1.mo3568g(bVar2.f17038a, this.f32289x);
                int i12 = this.f32289x.f88426c;
                AbstractC25712M.d dVar = this.f32276l;
                c2249v1.mo3571m(i12, dVar, 0L);
                if (dVar.m32101a()) {
                    abstractC25712M = c2249v1;
                    bVar = new InterfaceC4999v.b(bVar2.f17038a, bVar2.f17041d);
                }
                c2243s0 = this.f32275k0;
                int i13 = c2243s0.f7216e;
                C2226k c2226k = z13 ? null : c2243s0.f7217f;
                if (z14) {
                    c4975t = C4975T.f16904d;
                } else {
                    c4975t = c2243s0.f7219h;
                }
                C4975T c4975t2 = c4975t;
                if (z14) {
                    c6606w = this.f32263e;
                } else {
                    c6606w = c2243s0.f7220i;
                }
                C6606w c6606w2 = c6606w;
                if (z14) {
                    AbstractC6765E.b bVar5 = AbstractC6765E.f22962b;
                    list = C6809l0.f23112e;
                } else {
                    list = c2243s0.f7221j;
                }
                this.f32275k0 = new C2243s0(abstractC25712M, bVar, j12, j11, i13, c2226k, false, c4975t2, c6606w2, list, bVar, c2243s0.f7223l, c2243s0.f7224m, c2243s0.f7225n, c2243s0.f7226o, j11, 0L, j11, 0L, false);
                if (z12) {
                    c9230g = this.f32249U;
                    if (!c9230g.f32484r.isEmpty()) {
                        c9230g.m13021o(new ArrayList());
                    }
                    C9231h c9231h = this.f32250V;
                    HashMap<C9231h.c, C9231h.b> map = c9231h.f32490f;
                    for (C9231h.b bVar6 : map.values()) {
                        try {
                            bVar6.f32499a.mo7267d(bVar6.f32500b);
                        } catch (RuntimeException e12) {
                            C0550x.m1060e("Failed to release child source.", e12);
                        }
                        InterfaceC4999v interfaceC4999v = bVar6.f32499a;
                        C9231h.a aVar = bVar6.f32501c;
                        interfaceC4999v.mo7271n(aVar);
                        bVar6.f32499a.mo7269f(aVar);
                    }
                    map.clear();
                    c9231h.f32491g.clear();
                    c9231h.f32495k = false;
                }
            }
            abstractC25712M = c2249v1;
        } else {
            abstractC25712M = abstractC25712M3;
        }
        bVar = bVar2;
        c2243s0 = this.f32275k0;
        int i14 = c2243s0.f7216e;
        C2226k c2226k2 = z13 ? null : c2243s0.f7217f;
        if (z14) {
            c4975t = C4975T.f16904d;
        } else {
            c4975t = c2243s0.f7219h;
        }
        C4975T c4975t3 = c4975t;
        if (z14) {
            c6606w = this.f32263e;
        } else {
            c6606w = c2243s0.f7220i;
        }
        C6606w c6606w3 = c6606w;
        if (z14) {
            AbstractC6765E.b bVar7 = AbstractC6765E.f22962b;
            list = C6809l0.f23112e;
        } else {
            list = c2243s0.f7221j;
        }
        this.f32275k0 = new C2243s0(abstractC25712M, bVar, j12, j11, i14, c2226k2, false, c4975t3, c6606w3, list, bVar, c2243s0.f7223l, c2243s0.f7224m, c2243s0.f7225n, c2243s0.f7226o, j11, 0L, j11, 0L, false);
        if (z12) {
            c9230g = this.f32249U;
            if (!c9230g.f32484r.isEmpty()) {
                c9230g.m13021o(new ArrayList());
            }
            C9231h c9231h2 = this.f32250V;
            HashMap<C9231h.c, C9231h.b> map2 = c9231h2.f32490f;
            while (r4.hasNext()) {
                bVar6.f32499a.mo7267d(bVar6.f32500b);
                InterfaceC4999v interfaceC4999v2 = bVar6.f32499a;
                C9231h.a aVar2 = bVar6.f32501c;
                interfaceC4999v2.mo7271n(aVar2);
                bVar6.f32499a.mo7269f(aVar2);
            }
            map2.clear();
            c9231h2.f32491g.clear();
            c9231h2.f32495k = false;
        }
    }

    /* JADX INFO: renamed from: P */
    public final void m12899P() {
        C2213d0 c2213d0 = this.f32249U.f32476j;
        this.f32280o0 = c2213d0 != null && c2213d0.f7093g.f7124j && this.f32279n0;
    }

    /* JADX INFO: renamed from: Q */
    public final void m12900Q(long j10, boolean z10) throws C2226k {
        C2213d0 c2213d0 = this.f32249U.f32476j;
        long j11 = j10 + (c2213d0 == null ? 1000000000000L : c2213d0.f7102p);
        this.f32293z0 = j11;
        this.f32245L.f7148a.m3556a(j11);
        for (C2253x0 c2253x0 : this.f32255a) {
            long j12 = this.f32293z0;
            InterfaceC9234j interfaceC9234jM3623c = c2253x0.m3623c(c2213d0);
            if (interfaceC9234jM3623c != null) {
                interfaceC9234jM3623c.mo12833k(j12, z10);
            }
        }
        for (C2213d0 c2213d1 = r0.f32476j; c2213d1 != null; c2213d1 = c2213d1.f7099m) {
            for (InterfaceC6600q interfaceC6600q : c2213d1.f7101o.f22336c) {
                if (interfaceC6600q != null) {
                    interfaceC6600q.onDiscontinuity();
                }
            }
        }
    }

    /* JADX INFO: renamed from: R */
    public final void m12901R(AbstractC25712M abstractC25712M, AbstractC25712M abstractC25712M2) {
        if (abstractC25712M.m32091p() && abstractC25712M2.m32091p()) {
            return;
        }
        ArrayList<d> arrayList = this.f32246M;
        int size = arrayList.size() - 1;
        if (size < 0) {
            Collections.sort(arrayList);
        } else {
            arrayList.get(size).getClass();
            throw null;
        }
    }

    /* JADX INFO: renamed from: U */
    public final void m12902U(long j10) {
        boolean z10;
        if (this.f32268g0) {
            this.f32266f0.getClass();
            z10 = true;
        } else {
            z10 = false;
        }
        long jMin = 1000;
        long j11 = f32234J0;
        if (z10) {
            jMin = this.f32275k0.f7216e != 3 ? j11 : 1000L;
            for (C2253x0 c2253x0 : this.f32255a) {
                long j12 = this.f32293z0;
                long j13 = this.f32235A0;
                InterfaceC9234j interfaceC9234j = c2253x0.f7255a;
                long jMo6628j = C2253x0.m3619g(interfaceC9234j) ? interfaceC9234j.mo6628j(j12, j13) : Long.MAX_VALUE;
                InterfaceC9234j interfaceC9234j2 = c2253x0.f7257c;
                if (interfaceC9234j2 != null && interfaceC9234j2.getState() != 0) {
                    jMo6628j = Math.min(jMo6628j, interfaceC9234j2.mo6628j(j12, j13));
                }
                jMin = Math.min(jMin, C0519d0.m991e0(jMo6628j));
            }
            if (this.f32275k0.m3614m()) {
                C2213d0 c2213d0 = this.f32249U.f32476j;
                C2213d0 c2213d1 = c2213d0 != null ? c2213d0.f7099m : null;
                if (c2213d1 != null) {
                    if ((C0519d0.m969N(jMin) * this.f32275k0.f7226o.f88372a) + this.f32293z0 >= c2213d1.m3585e()) {
                        jMin = Math.min(jMin, j11);
                    }
                }
            }
        } else if (this.f32275k0.f7216e != 3 || m12940r0()) {
            jMin = j11;
        }
        this.f32269h.mo918f(j10 + jMin);
    }

    /* JADX INFO: renamed from: V */
    public final void m12903V(boolean z10) throws C2226k {
        InterfaceC4999v.b bVar = this.f32249U.f32476j.f7093g.f7115a;
        long jM12905X = m12905X(bVar, this.f32275k0.f7230s, true, false);
        if (jM12905X != this.f32275k0.f7230s) {
            C2243s0 c2243s0 = this.f32275k0;
            this.f32275k0 = m12953y(bVar, jM12905X, c2243s0.f7214c, c2243s0.f7215d, z10, 5);
        }
    }

    /* JADX WARN: Type inference failed for: r0v18, types: [R3.u, java.lang.Object] */
    /* JADX INFO: renamed from: W */
    public final void m12904W(g gVar) throws Throwable {
        long jLongValue;
        long jMax;
        InterfaceC4999v.b bVarM13023r;
        long j10;
        long j11;
        boolean z10;
        long j12;
        boolean z11;
        long j13;
        long jMo5357i;
        C2243s0 c2243s0;
        int i10;
        long j14;
        int i11;
        long j15;
        InterfaceC4999v.b bVar;
        long j16;
        C9201d c9201d = this;
        if (c9201d.f32270h0) {
            if (c9201d.f32271i0 != null) {
                c9201d.f32273j0++;
                c9201d.f32277l0.m12958a(1);
            }
            c9201d.f32271i0 = gVar;
            return;
        }
        c9201d.f32277l0.m12958a(1);
        Pair<Object, Long> pairM12877S = m12877S(c9201d.f32275k0.f7212a, gVar, true, c9201d.f32284s0, c9201d.f32285t0, c9201d.f32276l, c9201d.f32289x);
        if (pairM12877S == null) {
            Pair<InterfaceC4999v.b, Long> pairM12933o = c9201d.m12933o(c9201d.f32275k0.f7212a);
            bVarM13023r = (InterfaceC4999v.b) pairM12933o.first;
            jLongValue = ((Long) pairM12933o.second).longValue();
            z10 = !c9201d.f32275k0.f7212a.m32091p();
            jMax = -9223372036854775807L;
            j10 = -9223372036854775807L;
            j11 = 0;
        } else {
            Object obj = pairM12877S.first;
            jLongValue = ((Long) pairM12877S.second).longValue();
            jMax = gVar.f32319c == C16311C.TIME_UNSET ? -9223372036854775807L : jLongValue;
            bVarM13023r = c9201d.f32249U.m13023r(c9201d.f32275k0.f7212a, obj, jLongValue);
            if (bVarM13023r.m7293b()) {
                c9201d.f32275k0.f7212a.mo3568g(bVarM13023r.f17038a, c9201d.f32289x);
                jLongValue = c9201d.f32289x.m32097f(bVarM13023r.f17039b) == bVarM13023r.f17040c ? c9201d.f32289x.f88430g.f88628b : 0L;
                C25722a.a aVarM32122a = c9201d.f32289x.f88430g.m32122a(bVarM13023r.f17039b);
                j11 = 0;
                j10 = -9223372036854775807L;
                jMax = Math.max(jMax, aVarM32122a.f88645a + aVarM32122a.f88654j);
            } else {
                j10 = -9223372036854775807L;
                j11 = 0;
                if (gVar.f32319c != C16311C.TIME_UNSET) {
                    z10 = false;
                }
            }
            z10 = true;
        }
        try {
            try {
                if (!c9201d.f32275k0.f7212a.m32091p()) {
                    if (pairM12877S == null) {
                        if (c9201d.f32275k0.f7216e != 1) {
                            c9201d.m12932n0(4);
                        }
                        c9201d.m12898O(false, true, false, true);
                    } else {
                        if (bVarM13023r.equals(c9201d.f32275k0.f7213b)) {
                            try {
                                C2213d0 c2213d0 = c9201d.f32249U.f32476j;
                                if (c2213d0 == null || !c2213d0.f7091e || jLongValue == j11) {
                                    jMo5357i = jLongValue;
                                } else {
                                    ?? r10 = c2213d0.f7087a;
                                    long j17 = c9201d.f32276l.f88466n;
                                    if (c9201d.f32268g0 && j17 != j10) {
                                        c9201d.f32266f0.getClass();
                                    }
                                    jMo5357i = r10.mo5357i(jLongValue, c9201d.f32264e0);
                                }
                                if (C0519d0.m991e0(jMo5357i) == C0519d0.m991e0(c9201d.f32275k0.f7230s) && ((i10 = (c2243s0 = c9201d.f32275k0).f7216e) == 2 || i10 == 3)) {
                                    j14 = c2243s0.f7230s;
                                    i11 = 2;
                                    j15 = j14;
                                    z11 = z10;
                                    bVar = bVarM13023r;
                                    j16 = jMax;
                                }
                            } catch (Throwable th2) {
                                th = th2;
                                z11 = z10;
                                j13 = jLongValue;
                                j12 = jMax;
                                c9201d.f32275k0 = c9201d.m12953y(bVarM13023r, j13, j12, j13, z11, 2);
                                throw th;
                            }
                        } else {
                            jMo5357i = jLongValue;
                        }
                        try {
                            boolean z12 = c9201d.f32275k0.f7216e == 4;
                            try {
                                C9230g c9230g = c9201d.f32249U;
                                long jM12905X = c9201d.m12905X(bVarM13023r, jMo5357i, c9230g.f32476j != c9230g.f32477k, z12);
                                z11 = (jLongValue != jM12905X) | z10;
                                try {
                                    C2243s0 c2243s1 = c9201d.f32275k0;
                                    InterfaceC4999v.b bVar2 = bVarM13023r;
                                    try {
                                        AbstractC25712M abstractC25712M = c2243s1.f7212a;
                                        long j18 = jMax;
                                        try {
                                            c9201d.m12885C0(abstractC25712M, bVar2, abstractC25712M, c2243s1.f7213b, j18, true);
                                            bVar = bVar2;
                                            j16 = j18;
                                            j14 = jM12905X;
                                            i11 = 2;
                                            j15 = j14;
                                            c9201d = this;
                                        } catch (Throwable th3) {
                                            th = th3;
                                            bVarM13023r = bVar2;
                                            j12 = j18;
                                            j13 = jM12905X;
                                            c9201d.f32275k0 = c9201d.m12953y(bVarM13023r, j13, j12, j13, z11, 2);
                                            throw th;
                                        }
                                    } catch (Throwable th4) {
                                        th = th4;
                                        bVarM13023r = bVar2;
                                        j12 = jMax;
                                        j13 = jM12905X;
                                        c9201d.f32275k0 = c9201d.m12953y(bVarM13023r, j13, j12, j13, z11, 2);
                                        throw th;
                                    }
                                } catch (Throwable th5) {
                                    th = th5;
                                }
                            } catch (Throwable th6) {
                                th = th6;
                                j12 = jMax;
                                z11 = z10;
                                j13 = jLongValue;
                                c9201d.f32275k0 = c9201d.m12953y(bVarM13023r, j13, j12, j13, z11, 2);
                                throw th;
                            }
                        } catch (Throwable th7) {
                            th = th7;
                        }
                    }
                    c9201d.f32275k0 = c9201d.m12953y(bVar, j14, j16, j15, z11, i11);
                }
                c9201d.f32292y0 = gVar;
                z11 = z10;
                bVar = bVarM13023r;
                j14 = jLongValue;
                j16 = jMax;
                i11 = 2;
                j15 = j14;
                c9201d = this;
                c9201d.f32275k0 = c9201d.m12953y(bVar, j14, j16, j15, z11, i11);
            } catch (Throwable th8) {
                th = th8;
                z11 = z10;
            }
        } catch (Throwable th9) {
            th = th9;
            z10 = z10;
            bVarM13023r = bVarM13023r;
        }
    }

    /* JADX WARN: Code duplicated, block: B:71:0x011b  */
    /* JADX WARN: Type inference failed for: r10v14, types: [R3.u, java.lang.Object] */
    /* JADX WARN: Type inference failed for: r10v15, types: [R3.u, java.lang.Object] */
    /* JADX WARN: Type inference failed for: r10v24, types: [R3.u, java.lang.Object] */
    /* JADX WARN: Type inference failed for: r10v25, types: [R3.u, java.lang.Object] */
    /* JADX INFO: renamed from: X */
    public final long m12905X(InterfaceC4999v.b bVar, long j10, boolean z10, boolean z11) throws C2226k {
        C9230g c9230g;
        m12948v0();
        boolean z12 = true;
        m12887D0(false, true);
        if (z11 || this.f32275k0.f7216e == 3) {
            m12932n0(2);
        }
        C2213d0 c2213d0 = this.f32249U.f32476j;
        C2213d0 c2213d1 = c2213d0;
        while (c2213d1 != null && !bVar.equals(c2213d1.f7093g.f7115a)) {
            c2213d1 = c2213d1.f7099m;
        }
        if (z10 || c2213d0 != c2213d1 || (c2213d1 != null && c2213d1.f7102p + j10 < 0)) {
            for (int i10 = 0; i10 < this.f32255a.length; i10++) {
                m12921i(i10);
            }
            this.f32241G0 = C16311C.TIME_UNSET;
            if (c2213d1 != null) {
                while (true) {
                    c9230g = this.f32249U;
                    if (c9230g.f32476j == c2213d1) {
                        break;
                    }
                    c9230g.m13007a();
                }
                c9230g.m13022p(c2213d1);
                c2213d1.f7102p = 1000000000000L;
                m12927l(new boolean[this.f32255a.length], this.f32249U.f32477k.m3585e());
                c2213d1.f7094h = true;
            }
        }
        m12919h();
        if (this.f32268g0) {
            for (C2253x0 c2253x0 : this.f32255a) {
                if (c2253x0.m3626f() && (c2253x0.f7255a.getTrackType() == 2 || c2253x0.f7255a.getTrackType() == 4)) {
                    this.f32270h0 = true;
                    break;
                }
            }
        }
        if (c2213d1 != null) {
            this.f32249U.m13022p(c2213d1);
            if (!c2213d1.f7091e) {
                c2213d1.f7093g = c2213d1.f7093g.m3593b(j10, C16311C.TIME_UNSET);
            } else if (c2213d1.f7092f) {
                if (this.f32268g0) {
                    this.f32266f0.getClass();
                    if (this.f32275k0.f7212a.m32091p() || !c2213d1.f7093g.f7115a.equals(this.f32275k0.f7213b)) {
                        j10 = c2213d1.f7087a.seekToUs(j10);
                        c2213d1.f7087a.discardBuffer(j10 - this.f32291y, this.f32242H);
                    } else {
                        long j11 = c2213d1.f7102p + j10;
                        boolean z13 = true;
                        for (C2253x0 c2253x1 : this.f32255a) {
                            if (c2253x1.m3626f()) {
                                InterfaceC9234j interfaceC9234jM3623c = c2253x1.m3623c(c2213d1);
                                z13 &= interfaceC9234jM3623c != null && interfaceC9234jM3623c.mo10159i(j11);
                            }
                        }
                        if (z13) {
                            ?? r10 = c2213d1.f7087a;
                            long j12 = this.f32275k0.f7230s;
                            C2180A0 c2180a0 = C2180A0.f7033c;
                            if (r10.mo5357i(j12, c2180a0) == c2213d1.f7087a.mo5357i(j10, c2180a0)) {
                                z12 = false;
                            } else {
                                j10 = c2213d1.f7087a.seekToUs(j10);
                                c2213d1.f7087a.discardBuffer(j10 - this.f32291y, this.f32242H);
                            }
                        } else {
                            j10 = c2213d1.f7087a.seekToUs(j10);
                            c2213d1.f7087a.discardBuffer(j10 - this.f32291y, this.f32242H);
                        }
                    }
                } else {
                    j10 = c2213d1.f7087a.seekToUs(j10);
                    c2213d1.f7087a.discardBuffer(j10 - this.f32291y, this.f32242H);
                }
            }
            m12900Q(j10, z12);
            m12884C();
            C0550x.m1061f("Seek done");
        } else {
            this.f32249U.m13008b();
            m12900Q(j10, true);
        }
        m12945u(false);
        this.f32269h.sendEmptyMessage(2);
        return j10;
    }

    /* JADX INFO: renamed from: Y */
    public final void m12906Y(C9232i c9232i) throws C2226k {
        c9232i.getClass();
        Looper looper = c9232i.f32539e;
        Looper looper2 = this.f32274k;
        InterfaceC0546t interfaceC0546t = this.f32269h;
        if (looper != looper2) {
            interfaceC0546t.obtainMessage(15, c9232i).m920b();
            return;
        }
        synchronized (c9232i) {
        }
        try {
            c9232i.f32535a.handleMessage(c9232i.f32537c, c9232i.f32538d);
            c9232i.m13037a(true);
            int i10 = this.f32275k0.f7216e;
            if (i10 == 3 || i10 == 2) {
                interfaceC0546t.sendEmptyMessage(2);
            }
        } catch (Throwable th2) {
            c9232i.m13037a(true);
            throw th2;
        }
    }

    /* JADX INFO: renamed from: Z */
    public final void m12907Z(C9232i c9232i) {
        Looper looper = c9232i.f32539e;
        if (looper.getThread().isAlive()) {
            this.f32247Q.createHandler(looper, null).post(new RunnableC2205Z(this, 0, c9232i));
        } else {
            C0550x.m1062g("Trying to send message on a dead thread.");
            c9232i.m13037a(false);
        }
    }

    @Override // p481X3.InterfaceC7647n
    /* JADX INFO: renamed from: a */
    public final void mo3561a(long j10, long j11, C25739r c25739r, MediaFormat mediaFormat) {
        if (this.f32270h0) {
            this.f32269h.obtainMessage(37).m920b();
        }
    }

    /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
    /* JADX WARN: Code duplicated, block: B:10:0x0019  */
    /* JADX WARN: Code duplicated, block: B:17:0x002e  */
    /* JADX INFO: renamed from: a0 */
    public final void m12908a0(C25727f c25727f, boolean z10) throws C2226k {
        int i10;
        this.f32261d.mo8937f(c25727f);
        if (!z10) {
            c25727f = null;
        }
        C0052g c0052g = this.f32260c0;
        if (!Objects.equals(c0052g.f139d, c25727f)) {
            c0052g.f139d = c25727f;
            if (c25727f != null) {
                i10 = 3;
                int i11 = c25727f.f88674c;
                switch (i11) {
                    case 0:
                        C0550x.m1062g("Specify a proper usage in the audio attributes for audio focus handling. Using AUDIOFOCUS_GAIN by default.");
                        i10 = 1;
                        break;
                    case 1:
                    case 14:
                        i10 = 1;
                        break;
                    case 2:
                    case 4:
                        i10 = 2;
                        break;
                    case 3:
                        i10 = 0;
                        break;
                    case 5:
                    case 6:
                    case 7:
                    case 8:
                    case 9:
                    case 10:
                    case 12:
                    case 13:
                        break;
                    case 11:
                        if (c25727f.f88672a == 1) {
                            i10 = 2;
                        }
                        break;
                    case 15:
                    default:
                        C0051f.m134f(i11, "Unidentified audio usage: ");
                        i10 = 0;
                        break;
                    case 16:
                        i10 = 4;
                        break;
                }
            } else {
                i10 = 0;
            }
            c0052g.f141f = i10;
            C1255m.m2199m("Automatic handling of audio focus is only available for USAGE_MEDIA and USAGE_GAME.", i10 == 1 || i10 == 0);
        }
        C2243s0 c2243s0 = this.f32275k0;
        boolean z11 = c2243s0.f7223l;
        m12881A0(c0052g.m140d(c2243s0.f7216e, z11), c2243s0.f7225n, c2243s0.f7224m, z11);
    }

    @Override // p360R3.InterfaceC4998u.a
    /* JADX INFO: renamed from: b */
    public final void mo7197b(InterfaceC4998u interfaceC4998u) {
        this.f32269h.obtainMessage(8, interfaceC4998u).m920b();
    }

    /* JADX INFO: renamed from: b0 */
    public final void m12909b0(boolean z10, C0538n c0538n) {
        if (this.f32286u0 != z10) {
            this.f32286u0 = z10;
            if (!z10) {
                for (C2253x0 c2253x0 : this.f32255a) {
                    c2253x0.m3629j();
                }
            }
        }
        if (c0538n != null) {
            c0538n.m1038d();
        }
    }

    @Override // p360R3.InterfaceC4967K.a
    /* JADX INFO: renamed from: c */
    public final void mo5359c(InterfaceC4967K interfaceC4967K) {
        this.f32269h.obtainMessage(9, (InterfaceC4998u) interfaceC4967K).m920b();
    }

    /* JADX INFO: renamed from: c0 */
    public final void m12910c0(InterfaceC3817d interfaceC3817d) throws C2226k {
        for (C2253x0 c2253x0 : this.f32255a) {
            InterfaceC9234j interfaceC9234j = c2253x0.f7255a;
            if (interfaceC9234j.getTrackType() == 4) {
                interfaceC9234j.handleMessage(23, interfaceC3817d);
                InterfaceC9234j interfaceC9234j2 = c2253x0.f7257c;
                if (interfaceC9234j2 != null) {
                    interfaceC9234j2.handleMessage(23, interfaceC3817d);
                }
            }
        }
    }

    /* JADX INFO: renamed from: d */
    public final void m12911d(b bVar, int i10) throws Throwable {
        this.f32277l0.m12958a(1);
        C9231h c9231h = this.f32250V;
        if (i10 == -1) {
            i10 = c9231h.f32486b.size();
        }
        m12947v(c9231h.m13027a(i10, bVar.f32295a, bVar.f32296b), false);
    }

    /* JADX INFO: renamed from: d0 */
    public final void m12912d0(b bVar) throws Throwable {
        this.f32277l0.m12958a(1);
        int i10 = bVar.f32297c;
        ArrayList arrayList = bVar.f32295a;
        InterfaceC4968L interfaceC4968L = bVar.f32296b;
        if (i10 != -1) {
            this.f32292y0 = new g(new C2249v0(arrayList, interfaceC4968L), bVar.f32297c, bVar.f32298d);
        }
        C9231h c9231h = this.f32250V;
        ArrayList arrayList2 = c9231h.f32486b;
        c9231h.m13033g(0, arrayList2.size());
        m12947v(c9231h.m13027a(arrayList2.size(), arrayList, interfaceC4968L), false);
    }

    /* JADX INFO: renamed from: e */
    public final void m12913e() throws C2226k {
        for (C2253x0 c2253x0 : this.f32255a) {
            C2257z0 c2257z0 = this.f32268g0 ? this.f32266f0 : null;
            c2253x0.f7255a.handleMessage(18, c2257z0);
            InterfaceC9234j interfaceC9234j = c2253x0.f7257c;
            if (interfaceC9234j != null) {
                interfaceC9234j.handleMessage(18, c2257z0);
            }
        }
    }

    /* JADX INFO: renamed from: e0 */
    public final void m12914e0(boolean z10) throws C2226k {
        this.f32279n0 = z10;
        m12899P();
        if (this.f32280o0) {
            C9230g c9230g = this.f32249U;
            if (c9230g.f32477k != c9230g.f32476j) {
                m12903V(true);
                m12945u(false);
            }
        }
    }

    /* JADX INFO: renamed from: f */
    public final boolean m12915f() {
        if (!this.f32258b0) {
            return false;
        }
        for (C2253x0 c2253x0 : this.f32255a) {
            if (c2253x0.m3625e()) {
                return true;
            }
        }
        return false;
    }

    /* JADX INFO: renamed from: f0 */
    public final void m12916f0(C25704E c25704e) throws C2226k {
        this.f32269h.removeMessages(16);
        C2220h c2220h = this.f32245L;
        c2220h.mo3557b(c25704e);
        C25704E playbackParameters = c2220h.getPlaybackParameters();
        m12951x(playbackParameters, playbackParameters.f88372a, true, true);
    }

    /* JADX INFO: renamed from: g */
    public final void m12917g() throws C2226k {
        m12897N();
        m12903V(true);
    }

    /* JADX INFO: renamed from: g0 */
    public final void m12918g0(ExoPlayer.C9197c c9197c) {
        this.f32240F0 = c9197c;
        AbstractC25712M abstractC25712M = this.f32275k0.f7212a;
        C9230g c9230g = this.f32249U;
        c9230g.f32475i = c9197c;
        c9230g.f32475i.getClass();
        if (c9230g.f32484r.isEmpty()) {
            return;
        }
        c9230g.m13021o(new ArrayList());
    }

    /* JADX INFO: renamed from: h */
    public final void m12919h() {
        InterfaceC9234j interfaceC9234j;
        if (this.f32258b0 && m12915f()) {
            for (C2253x0 c2253x0 : this.f32255a) {
                int iM3622b = c2253x0.m3622b();
                C2220h c2220h = this.f32245L;
                if (c2253x0.m3625e()) {
                    int i10 = c2253x0.f7258d;
                    boolean z10 = i10 == 4 || i10 == 2;
                    int i11 = i10 != 4 ? 0 : 1;
                    if (z10) {
                        try {
                            interfaceC9234j = c2253x0.f7255a;
                        } catch (RuntimeException e10) {
                            C0550x.m1060e("Disable prewarming failed.", e10);
                        }
                    } else {
                        interfaceC9234j = c2253x0.f7257c;
                        interfaceC9234j.getClass();
                    }
                    c2253x0.m3621a(interfaceC9234j, c2220h);
                    try {
                        c2253x0.m3627h(z10);
                    } catch (RuntimeException e11) {
                        C0550x.m1060e("Reset prewarming failed.", e11);
                    }
                    c2253x0.f7258d = i11;
                }
                this.f32290x0 -= iM3622b - c2253x0.m3622b();
            }
            this.f32241G0 = C16311C.TIME_UNSET;
        }
    }

    /* JADX INFO: renamed from: h0 */
    public final void m12920h0(int i10) throws C2226k {
        this.f32284s0 = i10;
        AbstractC25712M abstractC25712M = this.f32275k0.f7212a;
        C9230g c9230g = this.f32249U;
        c9230g.f32473g = i10;
        int iM13025t = c9230g.m13025t(abstractC25712M);
        if ((iM13025t & 1) != 0) {
            m12903V(true);
        } else if ((iM13025t & 2) != 0) {
            m12919h();
        }
        m12945u(false);
    }

    @Override // android.os.Handler.Callback
    public final boolean handleMessage(Message message) throws Throwable {
        int i10;
        int i11;
        C2213d0 c2213d0;
        InterfaceC4999v.b bVar;
        C2213d0 c2213d1;
        int i12 = ContentItemMetadataProtobuf.AudioFormatJustification.BandwidthInsufficient_VALUE;
        try {
            switch (message.what) {
                case 1:
                    boolean z10 = message.arg1 != 0;
                    int i13 = message.arg2;
                    this.f32277l0.m12958a(1);
                    m12881A0(this.f32260c0.m140d(this.f32275k0.f7216e, z10), i13 >> 4, i13 & 15, z10);
                    break;
                case 2:
                    m12923j();
                    break;
                case 3:
                    m12904W((g) message.obj);
                    break;
                case 4:
                    m12916f0((C25704E) message.obj);
                    break;
                case 5:
                    m12926k0((C2180A0) message.obj);
                    break;
                case 6:
                    m12946u0(false, true);
                    break;
                case 7:
                    m12894K((C0538n) message.obj);
                    return true;
                case 8:
                    m12949w((InterfaceC4998u) message.obj);
                    break;
                case 9:
                    m12941s((InterfaceC4998u) message.obj);
                    break;
                case 10:
                    m12897N();
                    break;
                case 11:
                    m12920h0(message.arg1);
                    break;
                case 12:
                    m12928l0(message.arg1 != 0);
                    break;
                case 13:
                    m12909b0(message.arg1 != 0, (C0538n) message.obj);
                    break;
                case 14:
                    m12906Y((C9232i) message.obj);
                    break;
                case 15:
                    m12907Z((C9232i) message.obj);
                    break;
                case 16:
                    C25704E c25704e = (C25704E) message.obj;
                    m12951x(c25704e, c25704e.f88372a, true, false);
                    break;
                case 17:
                    m12912d0((b) message.obj);
                    break;
                case 18:
                    m12911d((b) message.obj, message.arg1);
                    break;
                case 19:
                    m12892I((c) message.obj);
                    break;
                case 20:
                    m12896M(message.arg1, message.arg2, (InterfaceC4968L) message.obj);
                    break;
                case 21:
                    m12930m0((InterfaceC4968L) message.obj);
                    break;
                case 22:
                    m12891H();
                    break;
                case 23:
                    m12914e0(message.arg1 != 0);
                    break;
                case 24:
                default:
                    return false;
                case 25:
                    m12917g();
                    break;
                case 26:
                    m12897N();
                    m12903V(true);
                    break;
                case 27:
                    m12954y0(message.arg1, message.arg2, (List) message.obj);
                    break;
                case 28:
                    m12918g0((ExoPlayer.C9197c) message.obj);
                    break;
                case 29:
                    m12893J();
                    break;
                case 30:
                    Pair pair = (Pair) message.obj;
                    m12936p0(pair.first, (C0538n) pair.second);
                    break;
                case 31:
                    m12908a0((C25727f) message.obj, message.arg1 != 0);
                    break;
                case 32:
                    m12938q0(((Float) message.obj).floatValue());
                    break;
                case 33:
                    m12937q(message.arg1);
                    break;
                case 34:
                    m12939r();
                    break;
                case 35:
                    m12934o0((InterfaceC7647n) message.obj);
                    break;
                case 36:
                    m12922i0(((Boolean) message.obj).booleanValue());
                    break;
                case 37:
                    this.f32270h0 = false;
                    g gVar = this.f32271i0;
                    if (gVar != null) {
                        m12904W(gVar);
                        this.f32271i0 = null;
                    }
                    break;
                case 38:
                    m12924j0((C2257z0) message.obj);
                    break;
                case 39:
                    m12910c0((InterfaceC3817d) message.obj);
                    break;
            }
        } catch (C1253k e10) {
            m12943t(e10.f3762a, e10);
        } catch (C2226k e11) {
            e = e11;
            int i14 = e.f7166k;
            C9230g c9230g = this.f32249U;
            if (i14 == 1 && (c2213d1 = c9230g.f32477k) != null && e.f7164L == null) {
                e = e.m3601b(c2213d1.f7093g.f7115a);
            }
            int i15 = e.f7166k;
            InterfaceC0546t interfaceC0546t = this.f32269h;
            if (i15 == 1 && (bVar = e.f7164L) != null && m12880A(e.f7168x, bVar)) {
                this.f32243H0 = true;
                m12919h();
                C2213d0 c2213d0M13014h = c9230g.m13014h();
                C2213d0 c2213d2 = c9230g.f32476j;
                if (c2213d2 != c2213d0M13014h) {
                    while (c2213d2 != null) {
                        C2213d0 c2213d3 = c2213d2.f7099m;
                        if (c2213d3 == c2213d0M13014h) {
                            break;
                        }
                        c2213d2 = c2213d3;
                    }
                }
                c9230g.m13022p(c2213d2);
                if (this.f32275k0.f7216e != 4) {
                    m12884C();
                    interfaceC0546t.sendEmptyMessage(2);
                }
            } else {
                C2226k c2226k = this.f32238D0;
                if (c2226k != null) {
                    c2226k.addSuppressed(e);
                    e = this.f32238D0;
                }
                if (e.f7166k == 1 && c9230g.f32476j != c9230g.f32477k) {
                    while (true) {
                        c2213d0 = c9230g.f32476j;
                        if (c2213d0 == c9230g.f32477k) {
                            break;
                        }
                        c9230g.m13007a();
                    }
                    C1255m.m2206t(c2213d0);
                    m12888E();
                    C2215e0 c2215e0 = c2213d0.f7093g;
                    InterfaceC4999v.b bVar2 = c2215e0.f7115a;
                    long j10 = c2215e0.f7116b;
                    this.f32275k0 = m12953y(bVar2, j10, c2215e0.f7118d, j10, true, 0);
                }
                if (e.f7165M && (this.f32238D0 == null || (i11 = e.f88366a) == 5004 || i11 == 5003)) {
                    C0550x.m1063h("Recoverable renderer error", e);
                    if (this.f32238D0 == null) {
                        this.f32238D0 = e;
                    }
                    interfaceC0546t.mo916d(interfaceC0546t.obtainMessage(25, e));
                } else {
                    C0550x.m1060e("Playback error", e);
                    m12946u0(true, false);
                    this.f32275k0 = this.f32275k0.m3608f(e);
                }
            }
        } catch (C4979b e12) {
            m12943t(1002, e12);
        } catch (InterfaceC9207f.a e13) {
            m12943t(e13.f32407a, e13);
        } catch (C25701B e14) {
            boolean z11 = e14.f88356a;
            int i16 = e14.f88357b;
            if (i16 == 1) {
                i10 = z11 ? 3001 : 3003;
            } else {
                if (i16 == 4) {
                    i10 = z11 ? 3002 : 3004;
                }
                m12943t(i12, e14);
            }
            i12 = i10;
            m12943t(i12, e14);
        } catch (IOException e15) {
            m12943t(2000, e15);
        } catch (RuntimeException e16) {
            if ((e16 instanceof IllegalStateException) || (e16 instanceof IllegalArgumentException)) {
                i12 = 1004;
            }
            C2226k c2226k2 = new C2226k(2, e16, i12);
            C0550x.m1060e("Playback error", c2226k2);
            m12946u0(true, false);
            this.f32275k0 = this.f32275k0.m3608f(c2226k2);
        }
        m12888E();
        return true;
    }

    /* JADX INFO: renamed from: i */
    public final void m12921i(int i10) throws C2226k {
        C2253x0[] c2253x0Arr = this.f32255a;
        int iM3622b = c2253x0Arr[i10].m3622b();
        C2253x0 c2253x0 = c2253x0Arr[i10];
        InterfaceC9234j interfaceC9234j = c2253x0.f7255a;
        C2220h c2220h = this.f32245L;
        c2253x0.m3621a(interfaceC9234j, c2220h);
        InterfaceC9234j interfaceC9234j2 = c2253x0.f7257c;
        if (interfaceC9234j2 != null) {
            boolean z10 = (interfaceC9234j2.getState() != 0) && c2253x0.f7258d != 3;
            c2253x0.m3621a(interfaceC9234j2, c2220h);
            c2253x0.m3627h(false);
            if (z10) {
                interfaceC9234j2.getClass();
                interfaceC9234j2.handleMessage(17, c2253x0.f7255a);
            }
        }
        c2253x0.f7258d = 0;
        m12890G(i10, false);
        this.f32290x0 -= iM3622b;
    }

    /* JADX INFO: renamed from: i0 */
    public final void m12922i0(boolean z10) throws Throwable {
        if (!z10) {
            g gVar = this.f32271i0;
            InterfaceC0546t interfaceC0546t = this.f32269h;
            if (gVar != null && this.f32270h0 && !interfaceC0546t.mo915c(37)) {
                this.f32273j0++;
            }
            final int i10 = this.f32273j0;
            if (i10 > 0) {
                this.f32256a0.post(new Runnable() { // from class: I3.U
                    @Override // java.lang.Runnable
                    public final void run() {
                        this.f7067a.f32254Z.mo3910t(i10);
                    }
                });
            }
            this.f32273j0 = 0;
            this.f32270h0 = false;
            interfaceC0546t.removeMessages(37);
            g gVar2 = this.f32271i0;
            if (gVar2 != null) {
                m12904W(gVar2);
                this.f32271i0 = null;
                this.f32270h0 = false;
            }
        }
        this.f32268g0 = z10;
        m12913e();
    }

    /* JADX WARN: Code duplicated, block: B:101:0x016d  */
    /* JADX WARN: Code duplicated, block: B:102:0x0174  */
    /* JADX WARN: Code duplicated, block: B:105:0x017e  */
    /* JADX WARN: Code duplicated, block: B:108:0x0186  */
    /* JADX WARN: Code duplicated, block: B:111:0x0191  */
    /* JADX WARN: Code duplicated, block: B:114:0x0197  */
    /* JADX WARN: Code duplicated, block: B:116:0x019a A[ADDED_TO_REGION] */
    /* JADX WARN: Code duplicated, block: B:120:0x01dc  */
    /* JADX WARN: Code duplicated, block: B:122:0x01e8  */
    /* JADX WARN: Code duplicated, block: B:124:0x01f6  */
    /* JADX WARN: Code duplicated, block: B:126:0x0207  */
    /* JADX WARN: Code duplicated, block: B:128:0x020e  */
    /* JADX WARN: Code duplicated, block: B:136:0x0229  */
    /* JADX WARN: Code duplicated, block: B:138:0x022f  */
    /* JADX WARN: Code duplicated, block: B:140:0x0237  */
    /* JADX WARN: Code duplicated, block: B:142:0x023b  */
    /* JADX WARN: Code duplicated, block: B:148:0x024d  */
    /* JADX WARN: Code duplicated, block: B:150:0x0258  */
    /* JADX WARN: Code duplicated, block: B:157:0x026b  */
    /* JADX WARN: Code duplicated, block: B:160:0x0271  */
    /* JADX WARN: Code duplicated, block: B:162:0x0279  */
    /* JADX WARN: Code duplicated, block: B:163:0x027b  */
    /* JADX WARN: Code duplicated, block: B:165:0x027e  */
    /* JADX WARN: Code duplicated, block: B:169:0x028a  */
    /* JADX WARN: Code duplicated, block: B:176:0x02a5  */
    /* JADX WARN: Code duplicated, block: B:178:0x02a8  */
    /* JADX WARN: Code duplicated, block: B:179:0x02b0  */
    /* JADX WARN: Code duplicated, block: B:181:0x02bb  */
    /* JADX WARN: Code duplicated, block: B:182:0x02c7  */
    /* JADX WARN: Code duplicated, block: B:186:0x02df  */
    /* JADX WARN: Code duplicated, block: B:189:0x02e7  */
    /* JADX WARN: Code duplicated, block: B:192:0x02ec  */
    /* JADX WARN: Code duplicated, block: B:196:0x02f4  */
    /* JADX WARN: Code duplicated, block: B:199:0x02fb  */
    /* JADX WARN: Code duplicated, block: B:202:0x0305  */
    /* JADX WARN: Code duplicated, block: B:213:0x031d  */
    /* JADX WARN: Code duplicated, block: B:220:0x0284 A[EDGE_INSN: B:220:0x0284->B:167:0x0284 BREAK  A[LOOP:1: B:158:0x026c->B:166:0x0281], SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:222:0x0281 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:226:0x023e A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:45:0x00b3  */
    /* JADX WARN: Code duplicated, block: B:80:0x0112  */
    /* JADX WARN: Code duplicated, block: B:85:0x0132  */
    /* JADX WARN: Code duplicated, block: B:88:0x013e  */
    /* JADX WARN: Code duplicated, block: B:89:0x0141  */
    /* JADX WARN: Code duplicated, block: B:91:0x0147  */
    /* JADX WARN: Code duplicated, block: B:93:0x014b  */
    /* JADX WARN: Code duplicated, block: B:94:0x0151 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:95:0x0153  */
    /* JADX WARN: Code duplicated, block: B:96:0x0156  */
    /* JADX WARN: Code duplicated, block: B:98:0x015a  */
    /* JADX WARN: Code duplicated, block: B:99:0x015d  */
    /* JADX WARN: Instruction removed from duplicated block: B:138:0x022f, please report this as an issue */
    /* JADX WARN: Type inference failed for: r5v1, types: [R3.u, java.lang.Object] */
    /* JADX WARN: Type inference failed for: r7v7, types: [R3.u, java.lang.Object] */
    /* JADX INFO: renamed from: j */
    public final void m12923j() throws C2226k, IOException {
        boolean z10;
        boolean z11;
        long j10;
        boolean z12;
        C2243s0 c2243s0;
        boolean z13;
        C2213d0 c2213d0;
        C2218g c2218g;
        long j11;
        long j12;
        int i10;
        C2213d0 c2213d1;
        long j13;
        C2213d0 c2213d2;
        boolean z14;
        boolean z15;
        boolean zMo12839a;
        C2182B0 c2182b0;
        boolean z16;
        boolean z17;
        boolean z18;
        C2243s0 c2243s1;
        int i11;
        int i12;
        C2253x0[] c2253x0Arr;
        C2243s0 c2243s2;
        boolean z19;
        this.f32247Q.getClass();
        long jUptimeMillis = SystemClock.uptimeMillis();
        this.f32269h.removeMessages(2);
        if (!this.f32262d0) {
            m12955z0();
        }
        int i13 = this.f32275k0.f7216e;
        if (i13 == 1 || i13 == 4) {
            return;
        }
        if (this.f32262d0) {
            m12955z0();
        }
        C2213d0 c2213d3 = this.f32249U.f32476j;
        if (c2213d3 == null) {
            m12902U(jUptimeMillis);
            return;
        }
        Trace.beginSection("doSomeWork");
        m12883B0();
        if (c2213d3.f7091e) {
            this.f32247Q.getClass();
            this.f32235A0 = C0519d0.m969N(SystemClock.elapsedRealtime());
            c2213d3.f7087a.discardBuffer(this.f32275k0.f7230s - this.f32291y, this.f32242H);
            z10 = true;
            z11 = true;
            int i14 = 0;
            while (true) {
                C2253x0[] c2253x0Arr2 = this.f32255a;
                if (i14 >= c2253x0Arr2.length) {
                    break;
                }
                C2253x0 c2253x0 = c2253x0Arr2[i14];
                if (c2253x0.m3622b() == 0) {
                    m12890G(i14, false);
                } else {
                    long j14 = this.f32293z0;
                    long j15 = this.f32235A0;
                    InterfaceC9234j interfaceC9234j = c2253x0.f7255a;
                    if (C2253x0.m3619g(interfaceC9234j)) {
                        interfaceC9234j.render(j14, j15);
                    }
                    InterfaceC9234j interfaceC9234j2 = c2253x0.f7257c;
                    if (interfaceC9234j2 != null && interfaceC9234j2.getState() != 0) {
                        interfaceC9234j2.render(j14, j15);
                    }
                    if (z10) {
                        InterfaceC9234j interfaceC9234j3 = c2253x0.f7255a;
                        boolean zIsEnded = C2253x0.m3619g(interfaceC9234j3) ? interfaceC9234j3.isEnded() : true;
                        InterfaceC9234j interfaceC9234j4 = c2253x0.f7257c;
                        if (interfaceC9234j4 != null && interfaceC9234j4.getState() != 0) {
                            zIsEnded &= interfaceC9234j4.isEnded();
                        }
                        if (zIsEnded) {
                            z10 = true;
                        } else {
                            z10 = false;
                        }
                    } else {
                        z10 = false;
                    }
                    InterfaceC9234j interfaceC9234jM3623c = c2253x0.m3623c(c2213d3);
                    boolean z20 = interfaceC9234jM3623c == null || interfaceC9234jM3623c.hasReadStreamToEnd() || interfaceC9234jM3623c.isReady() || interfaceC9234jM3623c.isEnded();
                    m12890G(i14, z20);
                    z11 = z11 && z20;
                    if (!z20) {
                        m12889F(i14);
                    }
                }
                i14++;
            }
        } else {
            c2213d3.f7087a.maybeThrowPrepareError();
            z10 = true;
            z11 = true;
        }
        long j16 = c2213d3.f7093g.f7120f;
        if (z10 && c2213d3.f7091e) {
            if (j16 != C16311C.TIME_UNSET) {
                j10 = -9223372036854775807L;
                if (j16 <= this.f32275k0.f7230s) {
                }
                if (z12 && this.f32280o0) {
                    this.f32280o0 = false;
                    int i15 = this.f32275k0.f7225n;
                    this.f32277l0.m12958a(0);
                    m12881A0(this.f32260c0.m140d(this.f32275k0.f7216e, false), i15, 5, false);
                }
                if (z12 || !c2213d3.f7093g.f7125k) {
                    c2243s0 = this.f32275k0;
                    if (c2243s0.f7216e != 2) {
                        z13 = true;
                        if (this.f32275k0.f7216e == 3 && (this.f32290x0 != 0 ? !z11 : !m12882B())) {
                            m12887D0(m12940r0(), false);
                            m12932n0(2);
                            if (this.f32281p0) {
                                for (c2213d0 = this.f32249U.f32476j; c2213d0 != null; c2213d0 = c2213d0.f7099m) {
                                    for (InterfaceC6600q interfaceC6600q : c2213d0.f7101o.f22336c) {
                                        if (interfaceC6600q != null) {
                                            interfaceC6600q.mo8955f();
                                        }
                                    }
                                }
                                c2218g = this.f32251W;
                                j11 = c2218g.f7141h;
                                if (j11 != j10) {
                                    long j17 = j11 + c2218g.f7135b;
                                    c2218g.f7141h = j17;
                                    j12 = c2218g.f7140g;
                                    if (j12 != j10 && j17 > j12) {
                                        c2218g.f7141h = j12;
                                    }
                                    c2218g.f7145l = j10;
                                }
                            }
                            m12948v0();
                        }
                    } else {
                        if (this.f32290x0 == 0) {
                            zMo12839a = m12882B();
                        } else if (!z11) {
                            zMo12839a = false;
                        } else if (c2243s0.f7218g) {
                            C9230g c9230g = this.f32249U;
                            c2213d1 = c9230g.f32476j;
                            if (m12942s0(c2243s0.f7212a, c2213d1.f7093g.f7115a)) {
                                j13 = this.f32251W.f7141h;
                            } else {
                                j13 = j10;
                            }
                            c2213d2 = c9230g.f32479m;
                            if (c2213d2.m3587g() || !c2213d2.f7093g.f7125k) {
                                z14 = false;
                            } else {
                                z14 = true;
                            }
                            if (c2213d2.f7093g.f7115a.m7293b() || c2213d2.f7091e) {
                                z15 = false;
                            } else {
                                z15 = true;
                            }
                            if (!z14 || z15) {
                                zMo12839a = true;
                            } else {
                                long jM12935p = m12935p(c2213d2.m3584d());
                                AbstractC25712M abstractC25712M = this.f32275k0.f7212a;
                                InterfaceC4999v.b bVar = c2213d1.f7093g.f7115a;
                                long j18 = this.f32293z0 - c2213d1.f7102p;
                                float f10 = this.f32245L.getPlaybackParameters().f88372a;
                                boolean z21 = this.f32275k0.f7223l;
                                zMo12839a = this.f32265f.mo12839a(new InterfaceC9228e.a(this.f32253Y, abstractC25712M, bVar, j18, jM12935p, f10, this.f32281p0, j13));
                            }
                        } else {
                            zMo12839a = true;
                        }
                        if (zMo12839a) {
                            m12932n0(3);
                            this.f32238D0 = null;
                            if (m12940r0()) {
                                m12887D0(false, false);
                                C2220h c2220h = this.f32245L;
                                z13 = true;
                                c2220h.f7153f = true;
                                c2182b0 = c2220h.f7148a;
                                if (!c2182b0.f7039b) {
                                    c2182b0.f7038a.getClass();
                                    c2182b0.f7041d = SystemClock.elapsedRealtime();
                                    c2182b0.f7039b = true;
                                }
                                m12944t0();
                            }
                        } else {
                            z13 = true;
                            if (this.f32275k0.f7216e == 3) {
                                m12887D0(m12940r0(), false);
                                m12932n0(2);
                                if (this.f32281p0) {
                                    while (c2213d0 != null) {
                                        while (i10 < r11) {
                                            if (interfaceC6600q != null) {
                                                interfaceC6600q.mo8955f();
                                            }
                                        }
                                    }
                                    c2218g = this.f32251W;
                                    j11 = c2218g.f7141h;
                                    if (j11 != j10) {
                                        long j19 = j11 + c2218g.f7135b;
                                        c2218g.f7141h = j19;
                                        j12 = c2218g.f7140g;
                                        if (j12 != j10) {
                                            c2218g.f7141h = j12;
                                        }
                                        c2218g.f7145l = j10;
                                    }
                                }
                                m12948v0();
                            }
                        }
                    }
                    if (this.f32275k0.f7216e == 2) {
                        i12 = 0;
                        while (true) {
                            c2253x0Arr = this.f32255a;
                            if (i12 < c2253x0Arr.length) {
                                break;
                            }
                            if (c2253x0Arr[i12].m3623c(c2213d3) != null) {
                                z19 = z13;
                            } else {
                                z19 = false;
                            }
                            if (z19) {
                                m12889F(i12);
                            }
                            i12++;
                        }
                        c2243s2 = this.f32275k0;
                        if (c2243s2.f7218g && c2243s2.f7229r < 500000 && m12879z(this.f32249U.f32479m) && m12940r0()) {
                            z16 = z13;
                        } else {
                            z16 = false;
                        }
                    } else {
                        z16 = false;
                    }
                    if (!z16) {
                        this.f32239E0 = C16311C.TIME_UNSET;
                    } else if (this.f32239E0 == C16311C.TIME_UNSET) {
                        this.f32247Q.getClass();
                        this.f32239E0 = SystemClock.elapsedRealtime();
                    } else {
                        this.f32247Q.getClass();
                        if (SystemClock.elapsedRealtime() - this.f32239E0 >= 4000) {
                            throw new C0502P(0, 4000);
                        }
                    }
                    if (m12940r0() || this.f32275k0.f7216e != 3) {
                        z17 = false;
                    } else {
                        z17 = z13;
                    }
                    if (!this.f32288w0 && this.f32287v0 && z17) {
                        z18 = z13;
                    } else {
                        z18 = false;
                    }
                    c2243s1 = this.f32275k0;
                    if (c2243s1.f7227p != z18) {
                        this.f32275k0 = c2243s1.m3611i(z18);
                    }
                    this.f32287v0 = false;
                    if (!z18 && (i11 = this.f32275k0.f7216e) != 4 && (z17 || i11 == 2 || (i11 == 3 && this.f32290x0 != 0))) {
                        m12902U(jUptimeMillis);
                    }
                    Trace.endSection();
                }
                m12932n0(4);
                m12948v0();
                z13 = true;
                if (this.f32275k0.f7216e == 2) {
                    i12 = 0;
                    while (true) {
                        c2253x0Arr = this.f32255a;
                        if (i12 < c2253x0Arr.length) {
                            break;
                            break;
                        }
                        if (c2253x0Arr[i12].m3623c(c2213d3) != null) {
                            z19 = z13;
                        } else {
                            z19 = false;
                        }
                        if (z19) {
                            m12889F(i12);
                        }
                        i12++;
                    }
                    c2243s2 = this.f32275k0;
                    if (c2243s2.f7218g) {
                        z16 = false;
                    } else {
                        z16 = false;
                    }
                } else {
                    z16 = false;
                }
                if (!z16) {
                    this.f32239E0 = C16311C.TIME_UNSET;
                } else if (this.f32239E0 == C16311C.TIME_UNSET) {
                    this.f32247Q.getClass();
                    this.f32239E0 = SystemClock.elapsedRealtime();
                } else {
                    this.f32247Q.getClass();
                    if (SystemClock.elapsedRealtime() - this.f32239E0 >= 4000) {
                        throw new C0502P(0, 4000);
                    }
                }
                if (m12940r0()) {
                    z17 = false;
                } else {
                    z17 = false;
                }
                if (!this.f32288w0) {
                    z18 = false;
                } else {
                    z18 = false;
                }
                c2243s1 = this.f32275k0;
                if (c2243s1.f7227p != z18) {
                    this.f32275k0 = c2243s1.m3611i(z18);
                }
                this.f32287v0 = false;
                if (!z18) {
                    m12902U(jUptimeMillis);
                }
                Trace.endSection();
            }
            j10 = -9223372036854775807L;
            z12 = true;
            if (z12) {
                this.f32280o0 = false;
                int i16 = this.f32275k0.f7225n;
                this.f32277l0.m12958a(0);
                m12881A0(this.f32260c0.m140d(this.f32275k0.f7216e, false), i16, 5, false);
            }
            if (z12) {
                c2243s0 = this.f32275k0;
                if (c2243s0.f7216e != 2) {
                    z13 = true;
                    if (this.f32275k0.f7216e == 3) {
                        m12887D0(m12940r0(), false);
                        m12932n0(2);
                        if (this.f32281p0) {
                            while (c2213d0 != null) {
                                while (i10 < r11) {
                                    if (interfaceC6600q != null) {
                                        interfaceC6600q.mo8955f();
                                    }
                                }
                            }
                            c2218g = this.f32251W;
                            j11 = c2218g.f7141h;
                            if (j11 != j10) {
                                long j110 = j11 + c2218g.f7135b;
                                c2218g.f7141h = j110;
                                j12 = c2218g.f7140g;
                                if (j12 != j10) {
                                    c2218g.f7141h = j12;
                                }
                                c2218g.f7145l = j10;
                            }
                        }
                        m12948v0();
                    }
                } else {
                    if (this.f32290x0 == 0) {
                        zMo12839a = m12882B();
                    } else if (!z11) {
                        zMo12839a = false;
                    } else if (c2243s0.f7218g) {
                        zMo12839a = true;
                    } else {
                        C9230g c9230g2 = this.f32249U;
                        c2213d1 = c9230g2.f32476j;
                        if (m12942s0(c2243s0.f7212a, c2213d1.f7093g.f7115a)) {
                            j13 = this.f32251W.f7141h;
                        } else {
                            j13 = j10;
                        }
                        c2213d2 = c9230g2.f32479m;
                        if (c2213d2.m3587g()) {
                            z14 = false;
                        } else {
                            z14 = false;
                        }
                        if (c2213d2.f7093g.f7115a.m7293b()) {
                            z15 = false;
                        } else {
                            z15 = false;
                        }
                        if (z14) {
                            zMo12839a = true;
                        } else {
                            zMo12839a = true;
                        }
                    }
                    if (zMo12839a) {
                        m12932n0(3);
                        this.f32238D0 = null;
                        if (m12940r0()) {
                            m12887D0(false, false);
                            C2220h c2220h2 = this.f32245L;
                            z13 = true;
                            c2220h2.f7153f = true;
                            c2182b0 = c2220h2.f7148a;
                            if (!c2182b0.f7039b) {
                                c2182b0.f7038a.getClass();
                                c2182b0.f7041d = SystemClock.elapsedRealtime();
                                c2182b0.f7039b = true;
                            }
                            m12944t0();
                        } else {
                            z13 = true;
                        }
                    } else {
                        z13 = true;
                        if (this.f32275k0.f7216e == 3) {
                            m12887D0(m12940r0(), false);
                            m12932n0(2);
                            if (this.f32281p0) {
                                while (c2213d0 != null) {
                                    while (i10 < r11) {
                                        if (interfaceC6600q != null) {
                                            interfaceC6600q.mo8955f();
                                        }
                                    }
                                }
                                c2218g = this.f32251W;
                                j11 = c2218g.f7141h;
                                if (j11 != j10) {
                                    long j111 = j11 + c2218g.f7135b;
                                    c2218g.f7141h = j111;
                                    j12 = c2218g.f7140g;
                                    if (j12 != j10) {
                                        c2218g.f7141h = j12;
                                    }
                                    c2218g.f7145l = j10;
                                }
                            }
                            m12948v0();
                        }
                    }
                }
            } else {
                c2243s0 = this.f32275k0;
                if (c2243s0.f7216e != 2) {
                    z13 = true;
                    if (this.f32275k0.f7216e == 3) {
                        m12887D0(m12940r0(), false);
                        m12932n0(2);
                        if (this.f32281p0) {
                            while (c2213d0 != null) {
                                while (i10 < r11) {
                                    if (interfaceC6600q != null) {
                                        interfaceC6600q.mo8955f();
                                    }
                                }
                            }
                            c2218g = this.f32251W;
                            j11 = c2218g.f7141h;
                            if (j11 != j10) {
                                long j112 = j11 + c2218g.f7135b;
                                c2218g.f7141h = j112;
                                j12 = c2218g.f7140g;
                                if (j12 != j10) {
                                    c2218g.f7141h = j12;
                                }
                                c2218g.f7145l = j10;
                            }
                        }
                        m12948v0();
                    }
                } else {
                    if (this.f32290x0 == 0) {
                        zMo12839a = m12882B();
                    } else if (!z11) {
                        zMo12839a = false;
                    } else if (c2243s0.f7218g) {
                        zMo12839a = true;
                    } else {
                        C9230g c9230g3 = this.f32249U;
                        c2213d1 = c9230g3.f32476j;
                        if (m12942s0(c2243s0.f7212a, c2213d1.f7093g.f7115a)) {
                            j13 = this.f32251W.f7141h;
                        } else {
                            j13 = j10;
                        }
                        c2213d2 = c9230g3.f32479m;
                        if (c2213d2.m3587g()) {
                            z14 = false;
                        } else {
                            z14 = false;
                        }
                        if (c2213d2.f7093g.f7115a.m7293b()) {
                            z15 = false;
                        } else {
                            z15 = false;
                        }
                        if (z14) {
                            zMo12839a = true;
                        } else {
                            zMo12839a = true;
                        }
                    }
                    if (zMo12839a) {
                        m12932n0(3);
                        this.f32238D0 = null;
                        if (m12940r0()) {
                            m12887D0(false, false);
                            C2220h c2220h3 = this.f32245L;
                            z13 = true;
                            c2220h3.f7153f = true;
                            c2182b0 = c2220h3.f7148a;
                            if (!c2182b0.f7039b) {
                                c2182b0.f7038a.getClass();
                                c2182b0.f7041d = SystemClock.elapsedRealtime();
                                c2182b0.f7039b = true;
                            }
                            m12944t0();
                        } else {
                            z13 = true;
                        }
                    } else {
                        z13 = true;
                        if (this.f32275k0.f7216e == 3) {
                            m12887D0(m12940r0(), false);
                            m12932n0(2);
                            if (this.f32281p0) {
                                while (c2213d0 != null) {
                                    while (i10 < r11) {
                                        if (interfaceC6600q != null) {
                                            interfaceC6600q.mo8955f();
                                        }
                                    }
                                }
                                c2218g = this.f32251W;
                                j11 = c2218g.f7141h;
                                if (j11 != j10) {
                                    long j113 = j11 + c2218g.f7135b;
                                    c2218g.f7141h = j113;
                                    j12 = c2218g.f7140g;
                                    if (j12 != j10) {
                                        c2218g.f7141h = j12;
                                    }
                                    c2218g.f7145l = j10;
                                }
                            }
                            m12948v0();
                        }
                    }
                }
            }
            if (this.f32275k0.f7216e == 2) {
                i12 = 0;
                while (true) {
                    c2253x0Arr = this.f32255a;
                    if (i12 < c2253x0Arr.length) {
                        break;
                        break;
                    }
                    if (c2253x0Arr[i12].m3623c(c2213d3) != null) {
                        z19 = z13;
                    } else {
                        z19 = false;
                    }
                    if (z19) {
                        m12889F(i12);
                    }
                    i12++;
                }
                c2243s2 = this.f32275k0;
                if (c2243s2.f7218g) {
                    z16 = false;
                } else {
                    z16 = false;
                }
            } else {
                z16 = false;
            }
            if (!z16) {
                this.f32239E0 = C16311C.TIME_UNSET;
            } else if (this.f32239E0 == C16311C.TIME_UNSET) {
                this.f32247Q.getClass();
                this.f32239E0 = SystemClock.elapsedRealtime();
            } else {
                this.f32247Q.getClass();
                if (SystemClock.elapsedRealtime() - this.f32239E0 >= 4000) {
                    throw new C0502P(0, 4000);
                }
            }
            if (m12940r0()) {
                z17 = false;
            } else {
                z17 = false;
            }
            if (!this.f32288w0) {
                z18 = false;
            } else {
                z18 = false;
            }
            c2243s1 = this.f32275k0;
            if (c2243s1.f7227p != z18) {
                this.f32275k0 = c2243s1.m3611i(z18);
            }
            this.f32287v0 = false;
            if (!z18) {
                m12902U(jUptimeMillis);
            }
            Trace.endSection();
        }
        j10 = -9223372036854775807L;
        z12 = false;
        if (z12) {
            this.f32280o0 = false;
            int i17 = this.f32275k0.f7225n;
            this.f32277l0.m12958a(0);
            m12881A0(this.f32260c0.m140d(this.f32275k0.f7216e, false), i17, 5, false);
        }
        if (z12) {
            c2243s0 = this.f32275k0;
            if (c2243s0.f7216e != 2) {
                z13 = true;
                if (this.f32275k0.f7216e == 3) {
                    m12887D0(m12940r0(), false);
                    m12932n0(2);
                    if (this.f32281p0) {
                        while (c2213d0 != null) {
                            while (i10 < r11) {
                                if (interfaceC6600q != null) {
                                    interfaceC6600q.mo8955f();
                                }
                            }
                        }
                        c2218g = this.f32251W;
                        j11 = c2218g.f7141h;
                        if (j11 != j10) {
                            long j114 = j11 + c2218g.f7135b;
                            c2218g.f7141h = j114;
                            j12 = c2218g.f7140g;
                            if (j12 != j10) {
                                c2218g.f7141h = j12;
                            }
                            c2218g.f7145l = j10;
                        }
                    }
                    m12948v0();
                }
            } else {
                if (this.f32290x0 == 0) {
                    zMo12839a = m12882B();
                } else if (!z11) {
                    zMo12839a = false;
                } else if (c2243s0.f7218g) {
                    zMo12839a = true;
                } else {
                    C9230g c9230g4 = this.f32249U;
                    c2213d1 = c9230g4.f32476j;
                    if (m12942s0(c2243s0.f7212a, c2213d1.f7093g.f7115a)) {
                        j13 = this.f32251W.f7141h;
                    } else {
                        j13 = j10;
                    }
                    c2213d2 = c9230g4.f32479m;
                    if (c2213d2.m3587g()) {
                        z14 = false;
                    } else {
                        z14 = false;
                    }
                    if (c2213d2.f7093g.f7115a.m7293b()) {
                        z15 = false;
                    } else {
                        z15 = false;
                    }
                    if (z14) {
                        zMo12839a = true;
                    } else {
                        zMo12839a = true;
                    }
                }
                if (zMo12839a) {
                    m12932n0(3);
                    this.f32238D0 = null;
                    if (m12940r0()) {
                        m12887D0(false, false);
                        C2220h c2220h4 = this.f32245L;
                        z13 = true;
                        c2220h4.f7153f = true;
                        c2182b0 = c2220h4.f7148a;
                        if (!c2182b0.f7039b) {
                            c2182b0.f7038a.getClass();
                            c2182b0.f7041d = SystemClock.elapsedRealtime();
                            c2182b0.f7039b = true;
                        }
                        m12944t0();
                    } else {
                        z13 = true;
                    }
                } else {
                    z13 = true;
                    if (this.f32275k0.f7216e == 3) {
                        m12887D0(m12940r0(), false);
                        m12932n0(2);
                        if (this.f32281p0) {
                            while (c2213d0 != null) {
                                while (i10 < r11) {
                                    if (interfaceC6600q != null) {
                                        interfaceC6600q.mo8955f();
                                    }
                                }
                            }
                            c2218g = this.f32251W;
                            j11 = c2218g.f7141h;
                            if (j11 != j10) {
                                long j115 = j11 + c2218g.f7135b;
                                c2218g.f7141h = j115;
                                j12 = c2218g.f7140g;
                                if (j12 != j10) {
                                    c2218g.f7141h = j12;
                                }
                                c2218g.f7145l = j10;
                            }
                        }
                        m12948v0();
                    }
                }
            }
        } else {
            c2243s0 = this.f32275k0;
            if (c2243s0.f7216e != 2) {
                z13 = true;
                if (this.f32275k0.f7216e == 3) {
                    m12887D0(m12940r0(), false);
                    m12932n0(2);
                    if (this.f32281p0) {
                        while (c2213d0 != null) {
                            while (i10 < r11) {
                                if (interfaceC6600q != null) {
                                    interfaceC6600q.mo8955f();
                                }
                            }
                        }
                        c2218g = this.f32251W;
                        j11 = c2218g.f7141h;
                        if (j11 != j10) {
                            long j116 = j11 + c2218g.f7135b;
                            c2218g.f7141h = j116;
                            j12 = c2218g.f7140g;
                            if (j12 != j10) {
                                c2218g.f7141h = j12;
                            }
                            c2218g.f7145l = j10;
                        }
                    }
                    m12948v0();
                }
            } else {
                if (this.f32290x0 == 0) {
                    zMo12839a = m12882B();
                } else if (!z11) {
                    zMo12839a = false;
                } else if (c2243s0.f7218g) {
                    zMo12839a = true;
                } else {
                    C9230g c9230g5 = this.f32249U;
                    c2213d1 = c9230g5.f32476j;
                    if (m12942s0(c2243s0.f7212a, c2213d1.f7093g.f7115a)) {
                        j13 = this.f32251W.f7141h;
                    } else {
                        j13 = j10;
                    }
                    c2213d2 = c9230g5.f32479m;
                    if (c2213d2.m3587g()) {
                        z14 = false;
                    } else {
                        z14 = false;
                    }
                    if (c2213d2.f7093g.f7115a.m7293b()) {
                        z15 = false;
                    } else {
                        z15 = false;
                    }
                    if (z14) {
                        zMo12839a = true;
                    } else {
                        zMo12839a = true;
                    }
                }
                if (zMo12839a) {
                    m12932n0(3);
                    this.f32238D0 = null;
                    if (m12940r0()) {
                        m12887D0(false, false);
                        C2220h c2220h5 = this.f32245L;
                        z13 = true;
                        c2220h5.f7153f = true;
                        c2182b0 = c2220h5.f7148a;
                        if (!c2182b0.f7039b) {
                            c2182b0.f7038a.getClass();
                            c2182b0.f7041d = SystemClock.elapsedRealtime();
                            c2182b0.f7039b = true;
                        }
                        m12944t0();
                    } else {
                        z13 = true;
                    }
                } else {
                    z13 = true;
                    if (this.f32275k0.f7216e == 3) {
                        m12887D0(m12940r0(), false);
                        m12932n0(2);
                        if (this.f32281p0) {
                            while (c2213d0 != null) {
                                while (i10 < r11) {
                                    if (interfaceC6600q != null) {
                                        interfaceC6600q.mo8955f();
                                    }
                                }
                            }
                            c2218g = this.f32251W;
                            j11 = c2218g.f7141h;
                            if (j11 != j10) {
                                long j117 = j11 + c2218g.f7135b;
                                c2218g.f7141h = j117;
                                j12 = c2218g.f7140g;
                                if (j12 != j10) {
                                    c2218g.f7141h = j12;
                                }
                                c2218g.f7145l = j10;
                            }
                        }
                        m12948v0();
                    }
                }
            }
        }
        if (this.f32275k0.f7216e == 2) {
            i12 = 0;
            while (true) {
                c2253x0Arr = this.f32255a;
                if (i12 < c2253x0Arr.length) {
                    break;
                    break;
                }
                if (c2253x0Arr[i12].m3623c(c2213d3) != null) {
                    z19 = z13;
                } else {
                    z19 = false;
                }
                if (z19) {
                    m12889F(i12);
                }
                i12++;
            }
            c2243s2 = this.f32275k0;
            if (c2243s2.f7218g) {
                z16 = false;
            } else {
                z16 = false;
            }
        } else {
            z16 = false;
        }
        if (!z16) {
            this.f32239E0 = C16311C.TIME_UNSET;
        } else if (this.f32239E0 == C16311C.TIME_UNSET) {
            this.f32247Q.getClass();
            this.f32239E0 = SystemClock.elapsedRealtime();
        } else {
            this.f32247Q.getClass();
            if (SystemClock.elapsedRealtime() - this.f32239E0 >= 4000) {
                throw new C0502P(0, 4000);
            }
        }
        if (m12940r0()) {
            z17 = false;
        } else {
            z17 = false;
        }
        if (!this.f32288w0) {
            z18 = false;
        } else {
            z18 = false;
        }
        c2243s1 = this.f32275k0;
        if (c2243s1.f7227p != z18) {
            this.f32275k0 = c2243s1.m3611i(z18);
        }
        this.f32287v0 = false;
        if (!z18) {
            m12902U(jUptimeMillis);
        }
        Trace.endSection();
    }

    /* JADX INFO: renamed from: j0 */
    public final void m12924j0(C2257z0 c2257z0) throws C2226k {
        this.f32266f0 = c2257z0;
        m12913e();
    }

    /* JADX INFO: renamed from: k */
    public final void m12925k(C2213d0 c2213d0, int i10, boolean z10, long j10) throws C2226k {
        C2253x0 c2253x0 = this.f32255a[i10];
        if (c2253x0.m3626f()) {
            return;
        }
        boolean z11 = c2213d0 == this.f32249U.f32476j;
        C6606w c6606w = c2213d0.f7101o;
        C2251w0 c2251w0 = c6606w.f22335b[i10];
        InterfaceC6600q interfaceC6600q = c6606w.f22336c[i10];
        boolean z12 = m12940r0() && this.f32275k0.f7216e == 3;
        boolean z13 = !z10 && z12;
        this.f32290x0++;
        InterfaceC4966J interfaceC4966J = c2213d0.f7089c[i10];
        long j11 = c2213d0.f7102p;
        C2215e0 c2215e0 = c2213d0.f7093g;
        int length = interfaceC6600q != null ? interfaceC6600q.length() : 0;
        C25739r[] c25739rArr = new C25739r[length];
        for (int i11 = 0; i11 < length; i11++) {
            interfaceC6600q.getClass();
            c25739rArr[i11] = interfaceC6600q.getFormat(i11);
        }
        int i12 = c2253x0.f7258d;
        InterfaceC4999v.b bVar = c2215e0.f7115a;
        C2220h c2220h = this.f32245L;
        if (i12 == 0 || i12 == 2 || i12 == 4) {
            c2253x0.f7259e = true;
            c2253x0.f7255a.mo12832h(c2251w0, c25739rArr, interfaceC4966J, z13, z11, j10, j11, bVar);
            c2220h.m3596a(c2253x0.f7255a);
        } else {
            c2253x0.f7260f = true;
            InterfaceC9234j interfaceC9234j = c2253x0.f7257c;
            interfaceC9234j.getClass();
            interfaceC9234j.mo12832h(c2251w0, c25739rArr, interfaceC4966J, z13, z11, j10, j11, bVar);
            c2220h.m3596a(interfaceC9234j);
        }
        a aVar = new a();
        InterfaceC9234j interfaceC9234jM3623c = c2253x0.m3623c(c2213d0);
        interfaceC9234jM3623c.getClass();
        interfaceC9234jM3623c.handleMessage(11, aVar);
        if (z12 && z11) {
            c2253x0.m3630l();
        }
    }

    /* JADX INFO: renamed from: k0 */
    public final void m12926k0(C2180A0 c2180a0) {
        this.f32264e0 = c2180a0;
    }

    /* JADX INFO: renamed from: l */
    public final void m12927l(boolean[] zArr, long j10) throws C2226k {
        C2253x0[] c2253x0Arr;
        C9201d c9201d;
        long j11;
        C2213d0 c2213d0 = this.f32249U.f32477k;
        C6606w c6606w = c2213d0.f7101o;
        int i10 = 0;
        while (true) {
            c2253x0Arr = this.f32255a;
            if (i10 >= c2253x0Arr.length) {
                break;
            }
            if (!c6606w.m8959b(i10)) {
                c2253x0Arr[i10].m3629j();
            }
            i10++;
        }
        int i11 = 0;
        while (i11 < c2253x0Arr.length) {
            if (c6606w.m8959b(i11) && c2253x0Arr[i11].m3623c(c2213d0) == null) {
                c9201d = this;
                j11 = j10;
                c9201d.m12925k(c2213d0, i11, zArr[i11], j11);
            } else {
                c9201d = this;
                j11 = j10;
            }
            i11++;
            this = c9201d;
            j10 = j11;
        }
    }

    /* JADX INFO: renamed from: l0 */
    public final void m12928l0(boolean z10) throws C2226k {
        this.f32285t0 = z10;
        AbstractC25712M abstractC25712M = this.f32275k0.f7212a;
        C9230g c9230g = this.f32249U;
        c9230g.f32474h = z10;
        int iM13025t = c9230g.m13025t(abstractC25712M);
        if ((iM13025t & 1) != 0) {
            m12903V(true);
        } else if ((iM13025t & 2) != 0) {
            m12919h();
        }
        m12945u(false);
    }

    /* JADX INFO: renamed from: m */
    public final long m12929m(AbstractC25712M abstractC25712M, Object obj, long j10) {
        AbstractC25712M.b bVar = this.f32289x;
        int i10 = abstractC25712M.mo3568g(obj, bVar).f88426c;
        AbstractC25712M.d dVar = this.f32276l;
        abstractC25712M.m32090n(i10, dVar);
        return (dVar.f88459g != C16311C.TIME_UNSET && dVar.m32101a() && dVar.f88462j) ? C0519d0.m969N(C0519d0.m1012z(dVar.f88460h) - dVar.f88459g) - (j10 + bVar.f88428e) : C16311C.TIME_UNSET;
    }

    /* JADX INFO: renamed from: m0 */
    public final void m12930m0(InterfaceC4968L interfaceC4968L) throws Throwable {
        this.f32277l0.m12958a(1);
        C9231h c9231h = this.f32250V;
        int size = c9231h.f32486b.size();
        if (interfaceC4968L.getLength() != size) {
            interfaceC4968L = interfaceC4968L.cloneAndClear().cloneAndInsert(0, size);
        }
        c9231h.f32494j = interfaceC4968L;
        m12947v(c9231h.m13028b(), false);
    }

    /* JADX INFO: renamed from: n */
    public final long m12931n(C2213d0 c2213d0) {
        if (c2213d0 == null) {
            return 0L;
        }
        long jMax = c2213d0.f7102p;
        if (!c2213d0.f7091e) {
            return jMax;
        }
        int i10 = 0;
        while (true) {
            C2253x0[] c2253x0Arr = this.f32255a;
            if (i10 >= c2253x0Arr.length) {
                return jMax;
            }
            if (c2253x0Arr[i10].m3623c(c2213d0) != null) {
                InterfaceC9234j interfaceC9234jM3623c = c2253x0Arr[i10].m3623c(c2213d0);
                Objects.requireNonNull(interfaceC9234jM3623c);
                long readingPositionUs = interfaceC9234jM3623c.getReadingPositionUs();
                if (readingPositionUs == Long.MIN_VALUE) {
                    return Long.MIN_VALUE;
                }
                jMax = Math.max(readingPositionUs, jMax);
            }
            i10++;
        }
    }

    /* JADX INFO: renamed from: n0 */
    public final void m12932n0(int i10) {
        C2243s0 c2243s0 = this.f32275k0;
        if (c2243s0.f7216e != i10) {
            if (i10 != 2) {
                this.f32239E0 = C16311C.TIME_UNSET;
            }
            if (i10 != 3 && c2243s0.f7227p) {
                this.f32275k0 = c2243s0.m3611i(false);
            }
            this.f32275k0 = this.f32275k0.m3610h(i10);
        }
    }

    /* JADX INFO: renamed from: o */
    public final Pair<InterfaceC4999v.b, Long> m12933o(AbstractC25712M abstractC25712M) {
        if (abstractC25712M.m32091p()) {
            return Pair.create(C2243s0.f7211u, 0L);
        }
        Pair<Object, Long> pairM32088i = abstractC25712M.m32088i(this.f32276l, this.f32289x, abstractC25712M.mo3563a(this.f32285t0), C16311C.TIME_UNSET);
        InterfaceC4999v.b bVarM13023r = this.f32249U.m13023r(abstractC25712M, pairM32088i.first, 0L);
        long jLongValue = ((Long) pairM32088i.second).longValue();
        if (bVarM13023r.m7293b()) {
            Object obj = bVarM13023r.f17038a;
            AbstractC25712M.b bVar = this.f32289x;
            abstractC25712M.mo3568g(obj, bVar);
            jLongValue = bVarM13023r.f17040c == bVar.m32097f(bVarM13023r.f17039b) ? bVar.f88430g.f88628b : 0L;
        }
        return Pair.create(bVarM13023r, Long.valueOf(jLongValue));
    }

    /* JADX INFO: renamed from: o0 */
    public final void m12934o0(InterfaceC7647n interfaceC7647n) throws C2226k {
        for (C2253x0 c2253x0 : this.f32255a) {
            InterfaceC9234j interfaceC9234j = c2253x0.f7255a;
            if (interfaceC9234j.getTrackType() == 2) {
                interfaceC9234j.handleMessage(7, interfaceC7647n);
                InterfaceC9234j interfaceC9234j2 = c2253x0.f7257c;
                if (interfaceC9234j2 != null) {
                    interfaceC9234j2.handleMessage(7, interfaceC7647n);
                }
            }
        }
    }

    /* JADX INFO: renamed from: p */
    public final long m12935p(long j10) {
        C2213d0 c2213d0 = this.f32249U.f32479m;
        if (c2213d0 == null) {
            return 0L;
        }
        return Math.max(0L, j10 - (this.f32293z0 - c2213d0.f7102p));
    }

    /* JADX INFO: renamed from: p0 */
    public final void m12936p0(Object obj, C0538n c0538n) throws C2226k {
        for (C2253x0 c2253x0 : this.f32255a) {
            InterfaceC9234j interfaceC9234j = c2253x0.f7255a;
            if (interfaceC9234j.getTrackType() == 2) {
                int i10 = c2253x0.f7258d;
                if (i10 == 4 || i10 == 1) {
                    InterfaceC9234j interfaceC9234j2 = c2253x0.f7257c;
                    interfaceC9234j2.getClass();
                    interfaceC9234j2.handleMessage(1, obj);
                } else {
                    interfaceC9234j.handleMessage(1, obj);
                }
            }
        }
        int i11 = this.f32275k0.f7216e;
        if (i11 == 3 || i11 == 2) {
            this.f32269h.sendEmptyMessage(2);
        }
        if (c0538n != null) {
            c0538n.m1038d();
        }
    }

    /* JADX INFO: renamed from: q */
    public final void m12937q(int i10) throws C2226k {
        C2243s0 c2243s0 = this.f32275k0;
        m12881A0(i10, c2243s0.f7225n, c2243s0.f7224m, c2243s0.f7223l);
    }

    /* JADX INFO: renamed from: q0 */
    public final void m12938q0(float f10) throws C2226k {
        this.f32244I0 = f10;
        float f11 = f10 * this.f32260c0.f142g;
        for (C2253x0 c2253x0 : this.f32255a) {
            InterfaceC9234j interfaceC9234j = c2253x0.f7255a;
            if (interfaceC9234j.getTrackType() == 1) {
                interfaceC9234j.handleMessage(2, Float.valueOf(f11));
                InterfaceC9234j interfaceC9234j2 = c2253x0.f7257c;
                if (interfaceC9234j2 != null) {
                    interfaceC9234j2.handleMessage(2, Float.valueOf(f11));
                }
            }
        }
    }

    /* JADX INFO: renamed from: r */
    public final void m12939r() throws C2226k {
        m12938q0(this.f32244I0);
    }

    /* JADX INFO: renamed from: r0 */
    public final boolean m12940r0() {
        C2243s0 c2243s0 = this.f32275k0;
        return c2243s0.f7223l && c2243s0.f7225n == 0;
    }

    /* JADX INFO: renamed from: s */
    public final void m12941s(InterfaceC4998u interfaceC4998u) {
        C9230g c9230g = this.f32249U;
        C2213d0 c2213d0 = c9230g.f32479m;
        if (c2213d0 != null && c2213d0.f7087a == interfaceC4998u) {
            c9230g.m13020n(this.f32293z0);
            m12884C();
            return;
        }
        C2213d0 c2213d1 = c9230g.f32480n;
        if (c2213d1 == null || c2213d1.f7087a != interfaceC4998u) {
            return;
        }
        m12886D();
    }

    /* JADX INFO: renamed from: s0 */
    public final boolean m12942s0(AbstractC25712M abstractC25712M, InterfaceC4999v.b bVar) {
        if (bVar.m7293b() || abstractC25712M.m32091p()) {
            return false;
        }
        int i10 = abstractC25712M.mo3568g(bVar.f17038a, this.f32289x).f88426c;
        AbstractC25712M.d dVar = this.f32276l;
        abstractC25712M.m32090n(i10, dVar);
        return dVar.m32101a() && dVar.f88462j && dVar.f88459g != C16311C.TIME_UNSET;
    }

    /* JADX INFO: renamed from: t */
    public final void m12943t(int i10, IOException iOException) {
        C2226k c2226k = new C2226k(0, iOException, i10);
        C2213d0 c2213d0 = this.f32249U.f32476j;
        if (c2213d0 != null) {
            c2226k = c2226k.m3601b(c2213d0.f7093g.f7115a);
        }
        C0550x.m1060e("Playback error", c2226k);
        m12946u0(false, false);
        this.f32275k0 = this.f32275k0.m3608f(c2226k);
    }

    /* JADX INFO: renamed from: t0 */
    public final void m12944t0() throws C2226k {
        C2213d0 c2213d0 = this.f32249U.f32476j;
        if (c2213d0 == null) {
            return;
        }
        C6606w c6606w = c2213d0.f7101o;
        int i10 = 0;
        while (true) {
            C2253x0[] c2253x0Arr = this.f32255a;
            if (i10 >= c2253x0Arr.length) {
                return;
            }
            if (c6606w.m8959b(i10)) {
                c2253x0Arr[i10].m3630l();
            }
            i10++;
        }
    }

    /* JADX INFO: renamed from: u */
    public final void m12945u(boolean z10) {
        C2213d0 c2213d0 = this.f32249U.f32479m;
        InterfaceC4999v.b bVar = c2213d0 == null ? this.f32275k0.f7213b : c2213d0.f7093g.f7115a;
        boolean zEquals = this.f32275k0.f7222k.equals(bVar);
        if (!zEquals) {
            this.f32275k0 = this.f32275k0.m3605c(bVar);
        }
        C2243s0 c2243s0 = this.f32275k0;
        c2243s0.f7228q = c2213d0 == null ? c2243s0.f7230s : c2213d0.m3584d();
        C2243s0 c2243s1 = this.f32275k0;
        c2243s1.f7229r = m12935p(c2243s1.f7228q);
        if ((!zEquals || z10) && c2213d0 != null && c2213d0.f7091e) {
            m12952x0(c2213d0.f7093g.f7115a, c2213d0.f7100n, c2213d0.f7101o);
        }
    }

    /* JADX INFO: renamed from: u0 */
    public final void m12946u0(boolean z10, boolean z11) {
        m12898O(z10 || !this.f32286u0, false, true, false);
        this.f32277l0.m12958a(z11 ? 1 : 0);
        this.f32265f.mo12841c(this.f32253Y);
        this.f32260c0.m140d(1, this.f32275k0.f7223l);
        m12932n0(1);
    }

    /* JADX WARN: Code duplicated, block: B:110:0x0242 A[PHI: r22
      0x0242: PHI (r22v6 long) = (r22v5 long), (r22v7 long) binds: [B:116:0x0256, B:109:0x0240] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Code duplicated, block: B:113:0x0247  */
    /* JADX WARN: Code duplicated, block: B:119:0x025b A[ADDED_TO_REGION] */
    /* JADX WARN: Code duplicated, block: B:120:0x025d  */
    /* JADX WARN: Code duplicated, block: B:123:0x0264  */
    /* JADX WARN: Code duplicated, block: B:125:0x026a  */
    /* JADX WARN: Code duplicated, block: B:127:0x0272  */
    /* JADX WARN: Code duplicated, block: B:129:0x0281  */
    /* JADX WARN: Code duplicated, block: B:130:0x0287  */
    /* JADX WARN: Code duplicated, block: B:131:0x028a  */
    /* JADX WARN: Code duplicated, block: B:132:0x028c  */
    /* JADX WARN: Code duplicated, block: B:141:0x02b7  */
    /* JADX WARN: Code duplicated, block: B:152:0x02e6  */
    /* JADX WARN: Code duplicated, block: B:156:0x02f0  */
    /* JADX WARN: Code duplicated, block: B:159:0x02fd  */
    /* JADX WARN: Code duplicated, block: B:160:0x02ff  */
    /* JADX WARN: Code duplicated, block: B:163:0x030c  */
    /* JADX WARN: Code duplicated, block: B:170:0x032d  */
    /* JADX WARN: Code duplicated, block: B:172:0x0331 A[ADDED_TO_REGION] */
    /* JADX WARN: Code duplicated, block: B:178:0x034c  */
    /* JADX WARN: Code duplicated, block: B:254:0x0431  */
    /* JADX WARN: Code duplicated, block: B:255:0x0433  */
    /* JADX WARN: Code duplicated, block: B:260:0x044c  */
    /* JADX WARN: Code duplicated, block: B:262:0x0452  */
    /* JADX WARN: Code duplicated, block: B:263:0x0454  */
    /* JADX WARN: Code duplicated, block: B:267:0x047a  */
    /* JADX WARN: Code duplicated, block: B:272:0x0491  */
    /* JADX WARN: Code duplicated, block: B:273:0x0493  */
    /* JADX WARN: Code duplicated, block: B:276:0x04a0  */
    /* JADX WARN: Code duplicated, block: B:278:0x04aa  */
    /* JADX WARN: Code duplicated, block: B:280:0x04b0  */
    /* JADX WARN: Code duplicated, block: B:281:0x04b2  */
    /* JADX WARN: Code duplicated, block: B:285:0x04d8  */
    /* JADX WARN: Type inference fix 'apply assigned field type' failed
    java.lang.UnsupportedOperationException: ArgType.getObject(), call class: class jadx.core.dex.instructions.args.ArgType$UnknownArg
    	at jadx.core.dex.instructions.args.ArgType.getObject(ArgType.java:596)
    	at jadx.core.dex.attributes.nodes.ClassTypeVarsAttr.getTypeVarsMapFor(ClassTypeVarsAttr.java:35)
    	at jadx.core.dex.nodes.utils.TypeUtils.replaceClassGenerics(TypeUtils.java:177)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.insertExplicitUseCast(FixTypesVisitor.java:397)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.tryFieldTypeWithNewCasts(FixTypesVisitor.java:359)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.applyFieldType(FixTypesVisitor.java:309)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.visit(FixTypesVisitor.java:94)
     */
    /* JADX INFO: renamed from: v */
    public final void m12947v(AbstractC25712M abstractC25712M, boolean z10) throws Throwable {
        long j10;
        InterfaceC4999v.b bVar;
        int i10;
        long j11;
        AbstractC25712M.d dVar;
        int iMo3563a;
        long jM997k;
        boolean z11;
        boolean z12;
        boolean z13;
        AbstractC25712M.b bVar2;
        int iMo3563a2;
        boolean z14;
        AbstractC25712M abstractC25712M2;
        AbstractC25712M.b bVar3;
        AbstractC25712M abstractC25712M3;
        long j12;
        long j13;
        boolean z15;
        int i11;
        int i12;
        long jMin;
        long j14;
        boolean z16;
        int i13;
        int i14;
        boolean z17;
        f fVar;
        int i15;
        long jLongValue;
        boolean z18;
        boolean z19;
        boolean z20;
        boolean z21;
        AbstractC25712M abstractC25712M4;
        AbstractC25712M abstractC25712M5;
        AbstractC25712M abstractC25712M6;
        InterfaceC4999v.b bVar4;
        long j15;
        InterfaceC4999v.b bVar5;
        boolean z22;
        long j16;
        boolean z23;
        AbstractC25712M abstractC25712M7;
        C2213d0 c2213d0;
        long j17;
        InterfaceC4999v.b bVar6;
        boolean z24;
        long j18;
        C2243s0 c2243s0 = this.f32275k0;
        g gVar = this.f32292y0;
        C9230g c9230g = this.f32249U;
        int i16 = this.f32284s0;
        boolean z25 = this.f32285t0;
        AbstractC25712M.d dVar2 = this.f32276l;
        AbstractC25712M.b bVar7 = this.f32289x;
        if (abstractC25712M.m32091p()) {
            InterfaceC4999v.b bVar8 = C2243s0.f7211u;
            boolean z26 = (bVar8.equals(c2243s0.f7213b) && c2243s0.f7230s == 0) ? false : true;
            f fVar2 = new f(bVar8, 0L, C16311C.TIME_UNSET, false, true, false, z26, z26 && z10 && !c2243s0.f7212a.m32091p() && !c2243s0.f7212a.mo3568g(c2243s0.f7213b.f17038a, bVar7).f88429f, 4);
            abstractC25712M5 = abstractC25712M;
            fVar = fVar2;
            j10 = -9223372036854775807L;
            abstractC25712M4 = bVar7;
        } else {
            InterfaceC4999v.b bVar9 = c2243s0.f7213b;
            j10 = -9223372036854775807L;
            Object obj = bVar9.f17038a;
            AbstractC25712M abstractC25712M8 = c2243s0.f7212a;
            boolean z27 = abstractC25712M8.m32091p() || abstractC25712M8.mo3568g(bVar9.f17038a, bVar7).f88429f;
            long jLongValue2 = (c2243s0.f7213b.m7293b() || z27) ? c2243s0.f7214c : c2243s0.f7230s;
            if (gVar != null) {
                i10 = -1;
                bVar = bVar9;
                j11 = 1;
                AbstractC25712M abstractC25712M9 = abstractC25712M;
                Pair<Object, Long> pairM12877S = m12877S(abstractC25712M9, gVar, true, i16, z25, dVar2, bVar7);
                if (pairM12877S == null) {
                    iMo3563a = abstractC25712M9.mo3563a(z25);
                    jLongValue = jLongValue2;
                    z21 = true;
                    z19 = false;
                    z20 = false;
                } else {
                    if (gVar.f32319c == C16311C.TIME_UNSET) {
                        iMo3563a = abstractC25712M9.mo3568g(pairM12877S.first, bVar7).f88426c;
                        jLongValue = jLongValue2;
                        z18 = false;
                    } else {
                        obj = pairM12877S.first;
                        jLongValue = ((Long) pairM12877S.second).longValue();
                        iMo3563a = -1;
                        z18 = true;
                    }
                    z19 = c2243s0.f7216e == 4;
                    z20 = z18;
                    z21 = false;
                }
                z12 = z21;
                z11 = z19;
                z13 = z20;
                long j19 = jLongValue;
                dVar = dVar2;
                jLongValue2 = j19;
                abstractC25712M3 = abstractC25712M9;
                bVar3 = bVar7;
            } else {
                bVar = bVar9;
                i10 = -1;
                j11 = 1;
                AbstractC25712M abstractC25712M10 = abstractC25712M;
                if (c2243s0.f7212a.m32091p()) {
                    iMo3563a = abstractC25712M10.mo3563a(z25);
                    dVar = dVar2;
                } else if (abstractC25712M10.mo3564b(obj) == -1) {
                    int iM12878T = m12878T(dVar2, bVar7, i16, z25, obj, c2243s0.f7212a, abstractC25712M10);
                    dVar = dVar2;
                    AbstractC25712M abstractC25712M11 = abstractC25712M10;
                    bVar2 = bVar7;
                    if (iM12878T == -1) {
                        iMo3563a2 = abstractC25712M11.mo3563a(z25);
                        z14 = true;
                    } else {
                        iMo3563a2 = iM12878T;
                        z14 = false;
                    }
                    z12 = z14;
                    obj = obj;
                    iMo3563a = iMo3563a2;
                    jLongValue2 = jLongValue2;
                    z11 = false;
                    abstractC25712M2 = abstractC25712M11;
                    z13 = false;
                    abstractC25712M3 = abstractC25712M2;
                    bVar3 = bVar2;
                } else {
                    dVar = dVar2;
                    if (jLongValue2 == C16311C.TIME_UNSET) {
                        int i17 = abstractC25712M10.mo3568g(obj, bVar7).f88426c;
                        obj = obj;
                        iMo3563a = i17;
                    } else if (z27 != 0) {
                        c2243s0.f7212a.mo3568g(bVar.f17038a, bVar7);
                        if (c2243s0.f7212a.mo3571m(bVar7.f88426c, dVar, 0L).f88467o == c2243s0.f7212a.mo3564b(bVar.f17038a)) {
                            Pair<Object, Long> pairM32088i = abstractC25712M10.m32088i(dVar, bVar7, abstractC25712M10.mo3568g(obj, bVar7).f88426c, jLongValue2 + bVar7.f88428e);
                            obj = pairM32088i.first;
                            jM997k = ((Long) pairM32088i.second).longValue();
                        } else if (abstractC25712M10.mo3568g(obj, bVar7).f88427d != C16311C.TIME_UNSET) {
                            jM997k = C0519d0.m997k(jLongValue2, 0L, bVar7.f88427d - 1);
                            obj = obj;
                        } else {
                            obj = obj;
                            jM997k = jLongValue2;
                        }
                        jLongValue2 = jM997k;
                        iMo3563a = -1;
                        z11 = false;
                        z12 = false;
                        z13 = true;
                        abstractC25712M3 = abstractC25712M10;
                        bVar3 = bVar7;
                    } else {
                        obj = obj;
                        iMo3563a = -1;
                        z11 = false;
                        z12 = false;
                        abstractC25712M2 = abstractC25712M10;
                        bVar2 = bVar7;
                        z13 = false;
                        abstractC25712M3 = abstractC25712M2;
                        bVar3 = bVar2;
                    }
                }
                z11 = false;
                z12 = false;
                abstractC25712M2 = abstractC25712M10;
                bVar2 = bVar7;
                z13 = false;
                abstractC25712M3 = abstractC25712M2;
                bVar3 = bVar2;
            }
            if (iMo3563a != i10) {
                Pair<Object, Long> pairM32088i2 = abstractC25712M3.m32088i(dVar, bVar3, iMo3563a, C16311C.TIME_UNSET);
                obj = pairM32088i2.first;
                jLongValue2 = ((Long) pairM32088i2.second).longValue();
                j12 = -9223372036854775807L;
            } else {
                j12 = jLongValue2;
            }
            InterfaceC4999v.b bVarM13023r = c9230g.m13023r(abstractC25712M3, obj, jLongValue2);
            int i18 = bVarM13023r.f17042e;
            boolean z28 = i18 == i10 || ((i15 = bVar.f17042e) != i10 && i18 >= i15);
            boolean zEquals = bVar.f17038a.equals(obj);
            boolean z29 = zEquals && !bVar.m7293b() && !bVarM13023r.m7293b() && z28;
            AbstractC25712M.b bVarMo3568g = abstractC25712M3.mo3568g(obj, bVar3);
            if (z27 || jLongValue2 != j12 || !bVar.f17038a.equals(bVarM13023r.f17038a)) {
                j13 = j12;
            } else if (bVar.m7293b()) {
                int i19 = bVar.f17039b;
                if (bVarMo3568g.m32099h(i19)) {
                    int i20 = bVar.f17040c;
                    j13 = j12;
                    if (bVarMo3568g.m32096e(i19, i20) != 4) {
                        z15 = bVarMo3568g.m32096e(i19, i20) != 2;
                    }
                } else {
                    j13 = j12;
                    if (bVarM13023r.m7293b() || !bVarMo3568g.m32099h(bVarM13023r.f17039b)) {
                    }
                }
                if (z29 || z15) {
                    bVarM13023r = bVar;
                }
                if (!bVarM13023r.m7293b()) {
                    if (!zEquals && bVar.m7293b()) {
                        C25722a.a aVarM32122a = abstractC25712M3.mo3568g(obj, bVar3).f88430g.m32122a(bVar.f17039b);
                        long j20 = aVarM32122a.f88654j;
                        long j21 = c2243s0.f7214c;
                        if (j21 != C16311C.TIME_UNSET) {
                            long j22 = aVarM32122a.f88645a;
                            if (j22 == Long.MIN_VALUE || j22 + j20 > j21) {
                                i11 = aVarM32122a.f88646b;
                                i12 = bVar.f17040c;
                                if (i11 <= i12 && aVarM32122a.f88650f[i12] == 2) {
                                    long j23 = abstractC25712M3.mo3568g(obj, bVar3).f88427d;
                                    jMin = j23 != C16311C.TIME_UNSET ? Math.min(j23 - j11, jLongValue2 + j20) : jLongValue2 + j20;
                                    j14 = jMin;
                                }
                            }
                        } else {
                            i11 = aVarM32122a.f88646b;
                            i12 = bVar.f17040c;
                            if (i11 <= i12) {
                            }
                        }
                    }
                    if (bVarM13023r.equals(c2243s0.f7213b) || jMin != c2243s0.f7230s) {
                        z16 = true;
                    } else {
                        z16 = false;
                    }
                    if (abstractC25712M3.mo3564b(c2243s0.f7213b.f17038a) == -1) {
                        i13 = 4;
                    } else {
                        i13 = 3;
                    }
                    if (bVarM13023r.f17038a.equals(c2243s0.f7213b.f17038a) || bVarM13023r.f17039b == -1) {
                        i14 = i13;
                    } else {
                        C25722a.a aVarM32122a2 = abstractC25712M3.mo3568g(bVarM13023r.f17038a, bVar3).f88430g.m32122a(bVarM13023r.f17039b);
                        int i21 = bVarM13023r.f17040c;
                        int[] iArr = aVarM32122a2.f88650f;
                        if (i21 >= iArr.length || iArr[i21] != 2) {
                            i14 = 0;
                        } else {
                            i14 = i13;
                        }
                    }
                    if (z16 || !z10 || c2243s0.f7212a.m32091p() || c2243s0.f7212a.mo3568g(c2243s0.f7213b.f17038a, bVar3).f88429f) {
                        z17 = false;
                    } else {
                        z17 = true;
                    }
                    fVar = new f(bVarM13023r, jMin, j14, z11, z12, z13, z16, z17, i14);
                    abstractC25712M5 = abstractC25712M3;
                    abstractC25712M4 = bVar3;
                } else if (bVarM13023r.equals(bVar)) {
                    jLongValue2 = c2243s0.f7230s;
                } else {
                    abstractC25712M3.mo3568g(bVarM13023r.f17038a, bVar3);
                    if (bVarM13023r.f17040c == bVar3.m32097f(bVarM13023r.f17039b)) {
                        jLongValue2 = bVar3.f88430g.f88628b;
                    } else {
                        jLongValue2 = 0;
                    }
                }
                jMin = jLongValue2;
                j14 = j13;
                if (bVarM13023r.equals(c2243s0.f7213b)) {
                    z16 = true;
                } else {
                    z16 = true;
                }
                if (abstractC25712M3.mo3564b(c2243s0.f7213b.f17038a) == -1) {
                    i13 = 4;
                } else {
                    i13 = 3;
                }
                if (bVarM13023r.f17038a.equals(c2243s0.f7213b.f17038a)) {
                    i14 = i13;
                } else {
                    i14 = i13;
                }
                if (z16) {
                    z17 = false;
                } else {
                    z17 = false;
                }
                fVar = new f(bVarM13023r, jMin, j14, z11, z12, z13, z16, z17, i14);
                abstractC25712M5 = abstractC25712M3;
                abstractC25712M4 = bVar3;
            } else {
                j13 = j12;
                if (bVarM13023r.m7293b()) {
                }
                if (z29) {
                    bVarM13023r = bVar;
                } else {
                    bVarM13023r = bVar;
                }
                if (!bVarM13023r.m7293b()) {
                    if (!zEquals) {
                    }
                    if (bVarM13023r.equals(c2243s0.f7213b)) {
                        z16 = true;
                    } else {
                        z16 = true;
                    }
                    if (abstractC25712M3.mo3564b(c2243s0.f7213b.f17038a) == -1) {
                        i13 = 4;
                    } else {
                        i13 = 3;
                    }
                    if (bVarM13023r.f17038a.equals(c2243s0.f7213b.f17038a)) {
                        i14 = i13;
                    } else {
                        i14 = i13;
                    }
                    if (z16) {
                        z17 = false;
                    } else {
                        z17 = false;
                    }
                    fVar = new f(bVarM13023r, jMin, j14, z11, z12, z13, z16, z17, i14);
                    abstractC25712M5 = abstractC25712M3;
                    abstractC25712M4 = bVar3;
                } else if (bVarM13023r.equals(bVar)) {
                    jLongValue2 = c2243s0.f7230s;
                } else {
                    abstractC25712M3.mo3568g(bVarM13023r.f17038a, bVar3);
                    if (bVarM13023r.f17040c == bVar3.m32097f(bVarM13023r.f17039b)) {
                        jLongValue2 = bVar3.f88430g.f88628b;
                    } else {
                        jLongValue2 = 0;
                    }
                }
                jMin = jLongValue2;
                j14 = j13;
                if (bVarM13023r.equals(c2243s0.f7213b)) {
                    z16 = true;
                } else {
                    z16 = true;
                }
                if (abstractC25712M3.mo3564b(c2243s0.f7213b.f17038a) == -1) {
                    i13 = 4;
                } else {
                    i13 = 3;
                }
                if (bVarM13023r.f17038a.equals(c2243s0.f7213b.f17038a)) {
                    i14 = i13;
                } else {
                    i14 = i13;
                }
                if (z16) {
                    z17 = false;
                } else {
                    z17 = false;
                }
                fVar = new f(bVarM13023r, jMin, j14, z11, z12, z13, z16, z17, i14);
                abstractC25712M5 = abstractC25712M3;
                abstractC25712M4 = bVar3;
            }
            if (z29) {
                bVarM13023r = bVar;
            } else {
                bVarM13023r = bVar;
            }
            if (!bVarM13023r.m7293b()) {
                if (!zEquals) {
                }
                if (bVarM13023r.equals(c2243s0.f7213b)) {
                    z16 = true;
                } else {
                    z16 = true;
                }
                if (abstractC25712M3.mo3564b(c2243s0.f7213b.f17038a) == -1) {
                    i13 = 4;
                } else {
                    i13 = 3;
                }
                if (bVarM13023r.f17038a.equals(c2243s0.f7213b.f17038a)) {
                    i14 = i13;
                } else {
                    i14 = i13;
                }
                if (z16) {
                    z17 = false;
                } else {
                    z17 = false;
                }
                fVar = new f(bVarM13023r, jMin, j14, z11, z12, z13, z16, z17, i14);
                abstractC25712M5 = abstractC25712M3;
                abstractC25712M4 = bVar3;
            } else if (bVarM13023r.equals(bVar)) {
                jLongValue2 = c2243s0.f7230s;
            } else {
                abstractC25712M3.mo3568g(bVarM13023r.f17038a, bVar3);
                if (bVarM13023r.f17040c == bVar3.m32097f(bVarM13023r.f17039b)) {
                    jLongValue2 = bVar3.f88430g.f88628b;
                } else {
                    jLongValue2 = 0;
                }
            }
            jMin = jLongValue2;
            j14 = j13;
            if (bVarM13023r.equals(c2243s0.f7213b)) {
                z16 = true;
            } else {
                z16 = true;
            }
            if (abstractC25712M3.mo3564b(c2243s0.f7213b.f17038a) == -1) {
                i13 = 4;
            } else {
                i13 = 3;
            }
            if (bVarM13023r.f17038a.equals(c2243s0.f7213b.f17038a)) {
                i14 = i13;
            } else {
                i14 = i13;
            }
            if (z16) {
                z17 = false;
            } else {
                z17 = false;
            }
            fVar = new f(bVarM13023r, jMin, j14, z11, z12, z13, z16, z17, i14);
            abstractC25712M5 = abstractC25712M3;
            abstractC25712M4 = bVar3;
        }
        InterfaceC4999v.b bVar10 = fVar.f32308a;
        long jM12905X = fVar.f32309b;
        try {
            if (fVar.f32312e) {
                z23 = true;
                if (this.f32275k0.f7216e != 1) {
                    m12932n0(4);
                }
                m12898O(false, false, false, true);
            } else {
                z23 = true;
            }
            for (C2253x0 c2253x0 : this.f32255a) {
                c2253x0.f7255a.mo12835n(abstractC25712M5);
                InterfaceC9234j interfaceC9234j = c2253x0.f7257c;
                if (interfaceC9234j != null) {
                    interfaceC9234j.mo12835n(abstractC25712M5);
                }
            }
            try {
                if (fVar.f32314g) {
                    abstractC25712M4 = abstractC25712M5;
                    if (abstractC25712M4.m32091p()) {
                        bVar4 = bVar10;
                    } else {
                        try {
                            for (C2213d0 c2213d1 = this.f32249U.f32476j; c2213d1 != null; c2213d1 = c2213d1.f7099m) {
                                if (c2213d1.f7093g.f7115a.equals(bVar10)) {
                                    c2213d1.f7093g = this.f32249U.m13015i(abstractC25712M4, c2213d1.f7093g);
                                    c2213d1.m3591k();
                                }
                            }
                            boolean z30 = fVar.f32311d;
                            C9230g c9230g2 = this.f32249U;
                            bVar4 = bVar10;
                            try {
                                jM12905X = m12905X(bVar4, jM12905X, c9230g2.f32476j != c9230g2.f32477k ? z23 : false, z30);
                            } catch (Throwable th2) {
                                th = th2;
                                jM12905X = jM12905X;
                                abstractC25712M7 = abstractC25712M4;
                                abstractC25712M6 = abstractC25712M7;
                                C2243s0 c2243s1 = this.f32275k0;
                                AbstractC25712M abstractC25712M12 = c2243s1.f7212a;
                                InterfaceC4999v.b bVar11 = c2243s1.f7213b;
                                if (fVar.f32313f) {
                                    j15 = jM12905X;
                                } else {
                                    j15 = j10;
                                }
                                bVar5 = bVar4;
                                m12885C0(abstractC25712M6, bVar5, abstractC25712M12, bVar11, j15, false);
                                if (fVar.f32314g) {
                                    long j24 = fVar.f32310c;
                                    z22 = fVar.f32315h;
                                    if (z22) {
                                        j16 = jM12905X;
                                    } else {
                                        j16 = this.f32275k0.f7215d;
                                    }
                                    this.f32275k0 = m12953y(bVar5, jM12905X, j24, j16, z22, fVar.f32316i);
                                } else {
                                    long j25 = fVar.f32310c;
                                    z22 = fVar.f32315h;
                                    if (z22) {
                                        j16 = jM12905X;
                                    } else {
                                        j16 = this.f32275k0.f7215d;
                                    }
                                    this.f32275k0 = m12953y(bVar5, jM12905X, j25, j16, z22, fVar.f32316i);
                                }
                                m12899P();
                                m12901R(abstractC25712M6, this.f32275k0.f7212a);
                                this.f32275k0 = this.f32275k0.m3612j(abstractC25712M6);
                                if (!abstractC25712M6.m32091p()) {
                                    this.f32292y0 = null;
                                }
                                m12945u(false);
                                this.f32269h.sendEmptyMessage(2);
                                throw th;
                            }
                        } catch (Throwable th3) {
                            th = th3;
                            bVar4 = bVar10;
                            abstractC25712M7 = abstractC25712M4;
                            abstractC25712M6 = abstractC25712M7;
                            C2243s0 c2243s2 = this.f32275k0;
                            AbstractC25712M abstractC25712M13 = c2243s2.f7212a;
                            InterfaceC4999v.b bVar12 = c2243s2.f7213b;
                            if (fVar.f32313f) {
                                j15 = jM12905X;
                            } else {
                                j15 = j10;
                            }
                            bVar5 = bVar4;
                            m12885C0(abstractC25712M6, bVar5, abstractC25712M13, bVar12, j15, false);
                            if (fVar.f32314g) {
                                long j26 = fVar.f32310c;
                                z22 = fVar.f32315h;
                                if (z22) {
                                    j16 = jM12905X;
                                } else {
                                    j16 = this.f32275k0.f7215d;
                                }
                                this.f32275k0 = m12953y(bVar5, jM12905X, j26, j16, z22, fVar.f32316i);
                            } else {
                                long j27 = fVar.f32310c;
                                z22 = fVar.f32315h;
                                if (z22) {
                                    j16 = jM12905X;
                                } else {
                                    j16 = this.f32275k0.f7215d;
                                }
                                this.f32275k0 = m12953y(bVar5, jM12905X, j27, j16, z22, fVar.f32316i);
                            }
                            m12899P();
                            m12901R(abstractC25712M6, this.f32275k0.f7212a);
                            this.f32275k0 = this.f32275k0.m3612j(abstractC25712M6);
                            if (!abstractC25712M6.m32091p()) {
                                this.f32292y0 = null;
                            }
                            m12945u(false);
                            this.f32269h.sendEmptyMessage(2);
                            throw th;
                        }
                    }
                    C2243s0 c2243s3 = this.f32275k0;
                    AbstractC25712M abstractC25712M14 = c2243s3.f7212a;
                    InterfaceC4999v.b bVar13 = c2243s3.f7213b;
                    if (fVar.f32313f) {
                        j17 = jM12905X;
                    } else {
                        j17 = j10;
                    }
                    bVar6 = bVar4;
                    m12885C0(abstractC25712M, bVar6, abstractC25712M14, bVar13, j17, false);
                    if (fVar.f32314g) {
                        long j28 = fVar.f32310c;
                        z24 = fVar.f32315h;
                        if (z24) {
                            j18 = jM12905X;
                        } else {
                            j18 = this.f32275k0.f7215d;
                        }
                        this.f32275k0 = m12953y(bVar6, jM12905X, j28, j18, z24, fVar.f32316i);
                    } else {
                        long j29 = fVar.f32310c;
                        z24 = fVar.f32315h;
                        if (z24) {
                            j18 = jM12905X;
                        } else {
                            j18 = this.f32275k0.f7215d;
                        }
                        this.f32275k0 = m12953y(bVar6, jM12905X, j29, j18, z24, fVar.f32316i);
                    }
                    m12899P();
                    m12901R(abstractC25712M, this.f32275k0.f7212a);
                    this.f32275k0 = this.f32275k0.m3612j(abstractC25712M);
                    if (!abstractC25712M.m32091p()) {
                        this.f32292y0 = null;
                    }
                    m12945u(false);
                    this.f32269h.sendEmptyMessage(2);
                    return;
                }
                try {
                    C2213d0 c2213d2 = this.f32249U.f32477k;
                    try {
                        try {
                            int iM13026u = this.f32249U.m13026u(abstractC25712M, this.f32293z0, c2213d2 == null ? 0L : m12931n(c2213d2), (!m12915f() || (c2213d0 = this.f32249U.f32478l) == null) ? 0L : m12931n(c2213d0));
                            if ((iM13026u & 1) != 0) {
                                m12903V(false);
                            } else if ((iM13026u & 2) != 0) {
                                m12919h();
                            }
                            bVar4 = bVar10;
                            C2243s0 c2243s4 = this.f32275k0;
                            AbstractC25712M abstractC25712M15 = c2243s4.f7212a;
                            InterfaceC4999v.b bVar14 = c2243s4.f7213b;
                            if (fVar.f32313f) {
                                j17 = jM12905X;
                            } else {
                                j17 = j10;
                            }
                            bVar6 = bVar4;
                            m12885C0(abstractC25712M, bVar6, abstractC25712M15, bVar14, j17, false);
                            if (fVar.f32314g || fVar.f32310c != this.f32275k0.f7214c) {
                                long j210 = fVar.f32310c;
                                z24 = fVar.f32315h;
                                if (z24) {
                                    j18 = jM12905X;
                                } else {
                                    j18 = this.f32275k0.f7215d;
                                }
                                this.f32275k0 = m12953y(bVar6, jM12905X, j210, j18, z24, fVar.f32316i);
                            }
                            m12899P();
                            m12901R(abstractC25712M, this.f32275k0.f7212a);
                            this.f32275k0 = this.f32275k0.m3612j(abstractC25712M);
                            if (!abstractC25712M.m32091p()) {
                                this.f32292y0 = null;
                            }
                            m12945u(false);
                            this.f32269h.sendEmptyMessage(2);
                            return;
                        } catch (Throwable th4) {
                            th = th4;
                            abstractC25712M4 = abstractC25712M;
                            bVar4 = bVar10;
                            abstractC25712M7 = abstractC25712M4;
                            abstractC25712M6 = abstractC25712M7;
                            C2243s0 c2243s5 = this.f32275k0;
                            AbstractC25712M abstractC25712M16 = c2243s5.f7212a;
                            InterfaceC4999v.b bVar15 = c2243s5.f7213b;
                            if (fVar.f32313f) {
                                j15 = jM12905X;
                            } else {
                                j15 = j10;
                            }
                            bVar5 = bVar4;
                            m12885C0(abstractC25712M6, bVar5, abstractC25712M16, bVar15, j15, false);
                            if (fVar.f32314g) {
                                long j211 = fVar.f32310c;
                                z22 = fVar.f32315h;
                                if (z22) {
                                    j16 = jM12905X;
                                } else {
                                    j16 = this.f32275k0.f7215d;
                                }
                                this.f32275k0 = m12953y(bVar5, jM12905X, j211, j16, z22, fVar.f32316i);
                            } else {
                                long j212 = fVar.f32310c;
                                z22 = fVar.f32315h;
                                if (z22) {
                                    j16 = jM12905X;
                                } else {
                                    j16 = this.f32275k0.f7215d;
                                }
                                this.f32275k0 = m12953y(bVar5, jM12905X, j212, j16, z22, fVar.f32316i);
                            }
                            m12899P();
                            m12901R(abstractC25712M6, this.f32275k0.f7212a);
                            this.f32275k0 = this.f32275k0.m3612j(abstractC25712M6);
                            if (!abstractC25712M6.m32091p()) {
                                this.f32292y0 = null;
                            }
                            m12945u(false);
                            this.f32269h.sendEmptyMessage(2);
                            throw th;
                        }
                    } catch (Throwable th5) {
                        th = th5;
                        abstractC25712M4 = abstractC25712M;
                    }
                } catch (Throwable th6) {
                    th = th6;
                    abstractC25712M4 = abstractC25712M5;
                }
            } catch (Throwable th7) {
                th = th7;
            }
        } catch (Throwable th8) {
            th = th8;
            abstractC25712M6 = abstractC25712M5;
            bVar4 = bVar10;
        }
        C2243s0 c2243s6 = this.f32275k0;
        AbstractC25712M abstractC25712M17 = c2243s6.f7212a;
        InterfaceC4999v.b bVar16 = c2243s6.f7213b;
        if (fVar.f32313f) {
            j15 = jM12905X;
        } else {
            j15 = j10;
        }
        bVar5 = bVar4;
        m12885C0(abstractC25712M6, bVar5, abstractC25712M17, bVar16, j15, false);
        if (fVar.f32314g || fVar.f32310c != this.f32275k0.f7214c) {
            long j213 = fVar.f32310c;
            z22 = fVar.f32315h;
            if (z22) {
                j16 = jM12905X;
            } else {
                j16 = this.f32275k0.f7215d;
            }
            this.f32275k0 = m12953y(bVar5, jM12905X, j213, j16, z22, fVar.f32316i);
        }
        m12899P();
        m12901R(abstractC25712M6, this.f32275k0.f7212a);
        this.f32275k0 = this.f32275k0.m3612j(abstractC25712M6);
        if (!abstractC25712M6.m32091p()) {
            this.f32292y0 = null;
        }
        m12945u(false);
        this.f32269h.sendEmptyMessage(2);
        throw th;
    }

    /* JADX INFO: renamed from: v0 */
    public final void m12948v0() throws C2226k {
        C2220h c2220h = this.f32245L;
        c2220h.f7153f = false;
        C2182B0 c2182b0 = c2220h.f7148a;
        if (c2182b0.f7039b) {
            c2182b0.m3556a(c2182b0.getPositionUs());
            c2182b0.f7039b = false;
        }
        for (C2253x0 c2253x0 : this.f32255a) {
            InterfaceC9234j interfaceC9234j = c2253x0.f7255a;
            if (C2253x0.m3619g(interfaceC9234j) && interfaceC9234j.getState() == 2) {
                interfaceC9234j.stop();
            }
            InterfaceC9234j interfaceC9234j2 = c2253x0.f7257c;
            if (interfaceC9234j2 != null && interfaceC9234j2.getState() != 0 && interfaceC9234j2.getState() == 2) {
                interfaceC9234j2.stop();
            }
        }
    }

    /* JADX INFO: renamed from: w */
    public final void m12949w(InterfaceC4998u interfaceC4998u) throws C2226k {
        C2213d0 c2213d0;
        C9201d c9201d;
        C9230g c9230g = this.f32249U;
        C2213d0 c2213d1 = c9230g.f32479m;
        int i10 = 0;
        boolean z10 = c2213d1 != null && c2213d1.f7087a == interfaceC4998u;
        C2220h c2220h = this.f32245L;
        if (!z10) {
            while (true) {
                if (i10 >= c9230g.f32484r.size()) {
                    c2213d0 = null;
                    break;
                }
                c2213d0 = (C2213d0) c9230g.f32484r.get(i10);
                if (c2213d0.f7087a == interfaceC4998u) {
                    break;
                } else {
                    i10++;
                }
            }
            if (c2213d0 != null) {
                C1255m.m2211y(!c2213d0.f7091e);
                float f10 = c2220h.getPlaybackParameters().f88372a;
                C2243s0 c2243s0 = this.f32275k0;
                c2213d0.m3586f(f10, c2243s0.f7212a, c2243s0.f7223l);
                C2213d0 c2213d2 = c9230g.f32480n;
                if (c2213d2 == null || c2213d2.f7087a != interfaceC4998u) {
                    return;
                }
                m12886D();
                return;
            }
            return;
        }
        c2213d1.getClass();
        if (!c2213d1.f7091e) {
            float f11 = c2220h.getPlaybackParameters().f88372a;
            C2243s0 c2243s1 = this.f32275k0;
            c2213d1.m3586f(f11, c2243s1.f7212a, c2243s1.f7223l);
        }
        m12952x0(c2213d1.f7093g.f7115a, c2213d1.f7100n, c2213d1.f7101o);
        if (c2213d1 == c9230g.f32476j) {
            m12900Q(c2213d1.f7093g.f7116b, true);
            m12927l(new boolean[this.f32255a.length], c9230g.f32477k.m3585e());
            c2213d1.f7094h = true;
            C2243s0 c2243s2 = this.f32275k0;
            InterfaceC4999v.b bVar = c2243s2.f7213b;
            C2215e0 c2215e0 = c2213d1.f7093g;
            long j10 = c2243s2.f7214c;
            long j11 = c2215e0.f7116b;
            c9201d = this;
            c9201d.f32275k0 = m12953y(bVar, j11, j10, j11, false, 5);
        } else {
            c9201d = this;
        }
        c9201d.m12884C();
    }

    /* JADX WARN: Type inference failed for: r1v4, types: [R3.K, java.lang.Object] */
    /* JADX WARN: Type inference failed for: r4v1, types: [R3.u, java.lang.Object] */
    /* JADX INFO: renamed from: w0 */
    public final void m12950w0() {
        C2213d0 c2213d0 = this.f32249U.f32479m;
        boolean z10 = this.f32283r0 || (c2213d0 != null && c2213d0.f7087a.isLoading());
        C2243s0 c2243s0 = this.f32275k0;
        if (z10 != c2243s0.f7218g) {
            this.f32275k0 = c2243s0.m3604b(z10);
            if (z10 || c2213d0 == null) {
                return;
            }
            c2213d0.f7087a.mo5356h();
        }
    }

    /* JADX INFO: renamed from: x */
    public final void m12951x(C25704E c25704e, float f10, boolean z10, boolean z11) throws C2226k {
        int i10;
        if (z10) {
            if (z11) {
                this.f32277l0.m12958a(1);
            }
            this.f32275k0 = this.f32275k0.m3609g(c25704e);
        }
        float f11 = c25704e.f88372a;
        C2213d0 c2213d0 = this.f32249U.f32476j;
        while (true) {
            i10 = 0;
            if (c2213d0 == null) {
                break;
            }
            InterfaceC6600q[] interfaceC6600qArr = c2213d0.f7101o.f22336c;
            int length = interfaceC6600qArr.length;
            while (i10 < length) {
                InterfaceC6600q interfaceC6600q = interfaceC6600qArr[i10];
                if (interfaceC6600q != null) {
                    interfaceC6600q.onPlaybackSpeed(f11);
                }
                i10++;
            }
            c2213d0 = c2213d0.f7099m;
        }
        C2253x0[] c2253x0Arr = this.f32255a;
        int length2 = c2253x0Arr.length;
        while (i10 < length2) {
            C2253x0 c2253x0 = c2253x0Arr[i10];
            InterfaceC9234j interfaceC9234j = c2253x0.f7255a;
            float f12 = c25704e.f88372a;
            interfaceC9234j.mo6630l(f10, f12);
            InterfaceC9234j interfaceC9234j2 = c2253x0.f7257c;
            if (interfaceC9234j2 != null) {
                interfaceC9234j2.mo6630l(f10, f12);
            }
            i10++;
        }
    }

    /* JADX INFO: renamed from: x0 */
    public final void m12952x0(InterfaceC4999v.b bVar, C4975T c4975t, C6606w c6606w) {
        long j10;
        long j11;
        C9230g c9230g = this.f32249U;
        C2213d0 c2213d0 = c9230g.f32479m;
        c2213d0.getClass();
        if (c2213d0 == c9230g.f32476j) {
            j10 = this.f32293z0;
            j11 = c2213d0.f7102p;
        } else {
            j10 = this.f32293z0 - c2213d0.f7102p;
            j11 = c2213d0.f7093g.f7116b;
        }
        long j12 = j10 - j11;
        long jM12935p = m12935p(c2213d0.m3584d());
        long j13 = m12942s0(this.f32275k0.f7212a, c2213d0.f7093g.f7115a) ? this.f32251W.f7141h : C16311C.TIME_UNSET;
        AbstractC25712M abstractC25712M = this.f32275k0.f7212a;
        float f10 = this.f32245L.getPlaybackParameters().f88372a;
        boolean z10 = this.f32275k0.f7223l;
        this.f32265f.mo12846h(new InterfaceC9228e.a(this.f32253Y, abstractC25712M, bVar, j12, jM12935p, f10, this.f32281p0, j13), c6606w.f22336c);
    }

    /* JADX INFO: renamed from: y */
    public final C2243s0 m12953y(InterfaceC4999v.b bVar, long j10, long j11, long j12, boolean z10, int i10) {
        C6809l0 c6809l0M9128g;
        boolean z11;
        int i11;
        this.f32237C0 = (!this.f32237C0 && j10 == this.f32275k0.f7230s && bVar.equals(this.f32275k0.f7213b)) ? false : true;
        m12899P();
        C2243s0 c2243s0 = this.f32275k0;
        C4975T c4975t = c2243s0.f7219h;
        C6606w c6606w = c2243s0.f7220i;
        List<C25747z> list = c2243s0.f7221j;
        if (this.f32250V.f32495k) {
            C2213d0 c2213d0 = this.f32249U.f32476j;
            c4975t = c2213d0 == null ? C4975T.f16904d : c2213d0.f7100n;
            c6606w = c2213d0 == null ? this.f32263e : c2213d0.f7101o;
            InterfaceC6600q[] interfaceC6600qArr = c6606w.f22336c;
            AbstractC6765E.a aVar = new AbstractC6765E.a();
            boolean z12 = false;
            for (InterfaceC6600q interfaceC6600q : interfaceC6600qArr) {
                if (interfaceC6600q != null) {
                    C25747z c25747z = interfaceC6600q.getFormat(0).f88844l;
                    if (c25747z == null) {
                        aVar.m9111c(new C25747z(new C25747z.a[0]));
                    } else {
                        aVar.m9111c(c25747z);
                        z12 = true;
                    }
                }
            }
            int i12 = 1;
            if (z12) {
                c6809l0M9128g = aVar.m9128g();
            } else {
                AbstractC6765E.b bVar2 = AbstractC6765E.f22962b;
                c6809l0M9128g = C6809l0.f23112e;
            }
            list = c6809l0M9128g;
            if (c2213d0 != null) {
                C2215e0 c2215e0 = c2213d0.f7093g;
                if (c2215e0.f7118d != j11) {
                    c2213d0.f7093g = c2215e0.m3592a(j11);
                }
            }
            C9230g c9230g = this.f32249U;
            C2213d0 c2213d1 = c9230g.f32476j;
            if (c2213d1 == c9230g.f32477k && c2213d1 != null) {
                C6606w c6606w2 = c2213d1.f7101o;
                int i13 = 0;
                int i14 = 0;
                while (true) {
                    C2253x0[] c2253x0Arr = this.f32255a;
                    if (i13 >= c2253x0Arr.length) {
                        z11 = true;
                        break;
                    }
                    if (c6606w2.m8959b(i13)) {
                        i11 = i12;
                        if (c2253x0Arr[i13].f7255a.getTrackType() != i11) {
                            z11 = false;
                            break;
                        }
                        if (c6606w2.f22335b[i13].f7251a != 0) {
                            i14 = i11;
                        }
                    } else {
                        i11 = i12;
                    }
                    i13 += i11;
                    i12 = i11;
                }
                boolean z13 = i14 != 0 && z11;
                if (z13 != this.f32288w0) {
                    this.f32288w0 = z13;
                    if (!z13 && this.f32275k0.f7227p) {
                        this.f32269h.sendEmptyMessage(2);
                    }
                }
            }
        } else if (!bVar.equals(c2243s0.f7213b)) {
            c4975t = C4975T.f16904d;
            c6606w = this.f32263e;
            list = C6809l0.f23112e;
        }
        C6606w c6606w3 = c6606w;
        List<C25747z> list2 = list;
        C4975T c4975t2 = c4975t;
        if (z10) {
            e eVar = this.f32277l0;
            if (!eVar.f32306d || eVar.f32307e == 5) {
                eVar.f32303a = true;
                eVar.f32306d = true;
                eVar.f32307e = i10;
            } else {
                C1255m.m2200n(i10 == 5);
            }
        }
        C2243s0 c2243s1 = this.f32275k0;
        return c2243s1.m3606d(bVar, j10, j11, j12, m12935p(c2243s1.f7228q), c4975t2, c6606w3, list2);
    }

    /* JADX INFO: renamed from: y0 */
    public final void m12954y0(int i10, int i11, List<C25744w> list) throws Throwable {
        this.f32277l0.m12958a(1);
        C9231h c9231h = this.f32250V;
        c9231h.getClass();
        ArrayList arrayList = c9231h.f32486b;
        C1255m.m2200n(i10 >= 0 && i10 <= i11 && i11 <= arrayList.size());
        C1255m.m2200n(list.size() == i11 - i10);
        for (int i12 = i10; i12 < i11; i12++) {
            ((C9231h.c) arrayList.get(i12)).f32502a.mo7201i(list.get(i12 - i10));
        }
        m12947v(c9231h.m13028b(), false);
    }

    /* JADX WARN: Code duplicated, block: B:150:0x02a7  */
    /* JADX WARN: Code duplicated, block: B:152:0x02af  */
    /* JADX WARN: Code duplicated, block: B:205:0x039b  */
    /* JADX WARN: Code duplicated, block: B:207:0x039f  */
    /* JADX WARN: Code duplicated, block: B:209:0x03b7  */
    /* JADX WARN: Code duplicated, block: B:211:0x03be A[ADDED_TO_REGION] */
    /* JADX WARN: Code duplicated, block: B:215:0x03c7  */
    /* JADX WARN: Code duplicated, block: B:218:0x03cc  */
    /* JADX WARN: Code duplicated, block: B:232:0x03f8  */
    /* JADX WARN: Code duplicated, block: B:325:0x053d  */
    /* JADX WARN: Code duplicated, block: B:73:0x0175  */
    /* JADX WARN: Type inference failed for: r2v65, types: [R3.u, java.lang.Object] */
    /* JADX WARN: Type inference failed for: r2v9, types: [R3.u, java.lang.Object] */
    /* JADX WARN: Type inference failed for: r3v53, types: [R3.u, java.lang.Object] */
    /* JADX WARN: Type inference fix 'apply assigned field type' failed
    java.lang.UnsupportedOperationException: ArgType.getObject(), call class: class jadx.core.dex.instructions.args.ArgType$UnknownArg
    	at jadx.core.dex.instructions.args.ArgType.getObject(ArgType.java:596)
    	at jadx.core.dex.attributes.nodes.ClassTypeVarsAttr.getTypeVarsMapFor(ClassTypeVarsAttr.java:35)
    	at jadx.core.dex.nodes.utils.TypeUtils.replaceClassGenerics(TypeUtils.java:177)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.insertExplicitUseCast(FixTypesVisitor.java:397)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.tryFieldTypeWithNewCasts(FixTypesVisitor.java:359)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.applyFieldType(FixTypesVisitor.java:309)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.visit(FixTypesVisitor.java:94)
     */
    /* JADX INFO: renamed from: z0 */
    public final void m12955z0() throws C2226k {
        C2213d0 c2213d0;
        long j10;
        C9230g c9230g;
        C2213d0 c2213d1;
        C2213d0 c2213d2;
        boolean z10;
        C2253x0[] c2253x0Arr;
        boolean z11;
        C2213d0 c2213d3;
        C2213d0 c2213d4;
        C2213d0 c2213d5;
        C6606w c6606w;
        C6606w c6606w2;
        int length;
        int i10;
        C2253x0 c2253x0;
        boolean zM8959b;
        InterfaceC9234j interfaceC9234j;
        int i11;
        int i12;
        boolean z12;
        int i13;
        C9230g c9230g2;
        C2213d0 c2213d6;
        C2213d0 c2213d7;
        boolean z13;
        long j11;
        C6606w c6606w3;
        int i14;
        int i15;
        if (this.f32275k0.f7212a.m32091p() || !this.f32250V.f32495k) {
            return;
        }
        this.f32249U.m13020n(this.f32293z0);
        C9230g c9230g3 = this.f32249U;
        C2213d0 c2213d8 = c9230g3.f32479m;
        if (c2213d8 == null || (!c2213d8.f7093g.f7125k && c2213d8.m3587g() && c9230g3.f32479m.f7093g.f7120f != C16311C.TIME_UNSET && c9230g3.f32481o < 100)) {
            C9230g c9230g4 = this.f32249U;
            long j12 = this.f32293z0;
            C2243s0 c2243s0 = this.f32275k0;
            C2213d0 c2213d9 = c9230g4.f32479m;
            C2215e0 c2215e0M13011e = c2213d9 == null ? c9230g4.m13011e(c2243s0.f7212a, c2243s0.f7213b, c2243s0.f7214c, c2243s0.f7230s, C16311C.TIME_UNSET) : c9230g4.m13010d(c2243s0.f7212a, c2213d9, j12);
            if (c2215e0M13011e != null) {
                C9230g c9230g5 = this.f32249U;
                C2213d0 c2213d10 = c9230g5.f32479m;
                long j13 = c2213d10 == null ? 1000000000000L : (c2213d10.f7102p + c2213d10.f7093g.f7120f) - c2215e0M13011e.f7116b;
                int i16 = 0;
                while (true) {
                    if (i16 >= c9230g5.f32484r.size()) {
                        c2213d0 = null;
                        break;
                    }
                    C2215e0 c2215e0 = ((C2213d0) c9230g5.f32484r.get(i16)).f7093g;
                    long j14 = c2215e0.f7120f;
                    if ((j14 == C16311C.TIME_UNSET || j14 == c2215e0M13011e.f7120f) && c2215e0.f7116b == c2215e0M13011e.f7116b && c2215e0.f7115a.equals(c2215e0M13011e.f7115a)) {
                        c2213d0 = (C2213d0) c9230g5.f32484r.remove(i16);
                        break;
                    }
                    i16++;
                }
                if (c2213d0 == null) {
                    C9201d c9201d = (C9201d) c9230g5.f32471e.f7073b;
                    C9199b.a aVarMo12844f = c9201d.f32265f.mo12844f(c9201d.f32253Y);
                    c9201d.f32240F0.getClass();
                    c2213d0 = new C2213d0(c9201d.f32257b, j13, c9201d.f32261d, aVarMo12844f, c9201d.f32250V, c2215e0M13011e, c9201d.f32263e);
                } else {
                    c2213d0.f7093g = c2215e0M13011e;
                    c2213d0.f7102p = j13;
                }
                C2213d0 c2213d11 = c9230g5.f32479m;
                if (c2213d11 == null) {
                    c9230g5.f32476j = c2213d0;
                    c9230g5.f32477k = c2213d0;
                    c9230g5.f32478l = c2213d0;
                } else if (c2213d0 != c2213d11.f7099m) {
                    c2213d11.m3582b();
                    c2213d11.f7099m = c2213d0;
                    c2213d11.m3583c();
                }
                c9230g5.f32482p = null;
                c9230g5.f32479m = c2213d0;
                c9230g5.f32481o++;
                c9230g5.m13019m();
                if (!c2213d0.f7090d) {
                    long j15 = c2215e0M13011e.f7116b;
                    c2213d0.f7090d = true;
                    c2213d0.f7087a.mo5354d(this, j15);
                } else if (c2213d0.f7091e) {
                    this.f32269h.obtainMessage(8, c2213d0.f7087a).m920b();
                }
                if (this.f32249U.f32476j == c2213d0) {
                    m12900Q(c2215e0M13011e.f7116b, true);
                }
                m12945u(false);
            }
        }
        if (this.f32283r0) {
            this.f32283r0 = m12879z(this.f32249U.f32479m);
            m12950w0();
        } else {
            m12884C();
        }
        long j16 = 10000000;
        if (this.f32280o0 || !this.f32258b0 || this.f32243H0 || m12915f() || (c2213d6 = (c9230g2 = this.f32249U).f32478l) == null || c2213d6 != c9230g2.f32477k || (c2213d7 = c2213d6.f7099m) == null || !(z13 = c2213d7.f7091e)) {
            j10 = 10000000;
        } else {
            C1255m.m2211y(z13);
            if (((long) ((c2213d7.m3585e() - this.f32293z0) / this.f32245L.getPlaybackParameters().f88372a)) > 10000000) {
                j10 = 10000000;
            } else {
                C2213d0 c2213d12 = c9230g2.f32478l;
                c2213d12.getClass();
                c9230g2.f32478l = c2213d12.f7099m;
                c9230g2.m13019m();
                c9230g2.f32478l.getClass();
                C2213d0 c2213d13 = c9230g2.f32478l;
                if (c2213d13 == null) {
                    j10 = 10000000;
                } else {
                    C6606w c6606w4 = c2213d13.f7101o;
                    int i17 = 0;
                    while (true) {
                        C2253x0[] c2253x0Arr2 = this.f32255a;
                        if (i17 >= c2253x0Arr2.length) {
                            break;
                        }
                        if (c6606w4.m8959b(i17)) {
                            C2253x0 c2253x1 = c2253x0Arr2[i17];
                            j11 = j16;
                            if (c2253x1.f7257c != null && !c2253x1.m3625e()) {
                                C2253x0 c2253x2 = c2253x0Arr2[i17];
                                C1255m.m2211y(!c2253x2.m3625e());
                                if (C2253x0.m3619g(c2253x2.f7255a)) {
                                    i15 = 3;
                                } else {
                                    InterfaceC9234j interfaceC9234j2 = c2253x2.f7257c;
                                    i15 = (interfaceC9234j2 == null || interfaceC9234j2.getState() == 0) ? 2 : 4;
                                }
                                c2253x2.f7258d = i15;
                                C6606w c6606w5 = c6606w4;
                                i14 = i17;
                                c6606w3 = c6606w5;
                                m12925k(c2213d13, i14, false, c2213d13.m3585e());
                            }
                            i17 = i14 + 1;
                            c6606w4 = c6606w3;
                            j16 = j11;
                        } else {
                            j11 = j16;
                        }
                        c6606w3 = c6606w4;
                        i14 = i17;
                        i17 = i14 + 1;
                        c6606w4 = c6606w3;
                        j16 = j11;
                    }
                    j10 = j16;
                    if (m12915f()) {
                        this.f32241G0 = c2213d13.f7087a.readDiscontinuity();
                        if (!c2213d13.m3587g()) {
                            c9230g2.m13022p(c2213d13);
                            m12945u(false);
                            m12884C();
                        }
                    }
                }
            }
        }
        C9230g c9230g6 = this.f32249U;
        C2213d0 c2213d14 = c9230g6.f32477k;
        if (c2213d14 != null) {
            C2213d0 c2213d15 = c2213d14.f7099m;
            C2253x0[] c2253x0Arr3 = this.f32255a;
            if (c2213d15 == null || this.f32280o0) {
                if (c2213d14.f7093g.f7125k || this.f32280o0) {
                    for (C2253x0 c2253x3 : c2253x0Arr3) {
                        if (c2253x3.m3623c(c2213d14) != null) {
                            InterfaceC9234j interfaceC9234jM3623c = c2253x3.m3623c(c2213d14);
                            interfaceC9234jM3623c.getClass();
                            if (interfaceC9234jM3623c.hasReadStreamToEnd()) {
                                long j17 = c2213d14.f7093g.f7120f;
                                long j18 = (j17 == C16311C.TIME_UNSET || j17 == Long.MIN_VALUE) ? -9223372036854775807L : c2213d14.f7102p + j17;
                                InterfaceC9234j interfaceC9234jM3623c2 = c2253x3.m3623c(c2213d14);
                                interfaceC9234jM3623c2.getClass();
                                C2253x0.m3620k(interfaceC9234jM3623c2, j18);
                            }
                        }
                    }
                }
            } else if (c2213d14.f7091e) {
                int i18 = 0;
                while (true) {
                    if (i18 >= c2253x0Arr3.length) {
                        if (!m12915f() || c9230g6.f32478l != c9230g6.f32477k) {
                            C2213d0 c2213d16 = c2213d14.f7099m;
                            if (!c2213d16.f7091e && this.f32293z0 < c2213d16.m3585e()) {
                                break;
                            }
                            C2213d0 c2213d17 = c2213d14.f7099m;
                            boolean z14 = c2213d17.f7091e;
                            if (!z14) {
                                C6606w c6606w6 = c2213d14.f7101o;
                                c2213d3 = c9230g6.f32478l;
                                c2213d4 = c9230g6.f32477k;
                                if (c2213d3 == c2213d4) {
                                    c2213d4.getClass();
                                    c9230g6.f32478l = c2213d4.f7099m;
                                }
                                C2213d0 c2213d18 = c9230g6.f32477k;
                                c2213d18.getClass();
                                c9230g6.f32477k = c2213d18.f7099m;
                                c9230g6.m13019m();
                                c2213d5 = c9230g6.f32477k;
                                c2213d5.getClass();
                                c6606w = c2213d5.f7101o;
                                AbstractC25712M abstractC25712M = this.f32275k0.f7212a;
                                c6606w2 = c6606w6;
                                m12885C0(abstractC25712M, c2213d5.f7093g.f7115a, abstractC25712M, c2213d14.f7093g.f7115a, C16311C.TIME_UNSET, false);
                                if (c2213d5.f7091e) {
                                    length = c2253x0Arr3.length;
                                    i10 = 0;
                                    while (i10 < length) {
                                        c2253x0 = c2253x0Arr3[i10];
                                        long jM3585e = c2213d5.m3585e();
                                        int i19 = c2253x0.f7256b;
                                        C6606w c6606w7 = c6606w2;
                                        zM8959b = c6606w7.m8959b(i19);
                                        boolean zM8959b2 = c6606w.m8959b(i19);
                                        InterfaceC9234j interfaceC9234j3 = c2253x0.f7255a;
                                        interfaceC9234j = c2253x0.f7257c;
                                        if (interfaceC9234j != null) {
                                            i12 = c2253x0.f7258d;
                                            i11 = length;
                                            if (i12 != 3) {
                                            }
                                            if (!zM8959b) {
                                            }
                                            i10++;
                                            c6606w2 = c6606w7;
                                            length = i11;
                                        } else {
                                            i11 = length;
                                        }
                                        interfaceC9234j = interfaceC9234j3;
                                        if (!zM8959b) {
                                        }
                                        i10++;
                                        c6606w2 = c6606w7;
                                        length = i11;
                                    }
                                    break;
                                    break;
                                }
                                length = c2253x0Arr3.length;
                                i10 = 0;
                                while (i10 < length) {
                                    c2253x0 = c2253x0Arr3[i10];
                                    long jM3585e2 = c2213d5.m3585e();
                                    int i110 = c2253x0.f7256b;
                                    C6606w c6606w8 = c6606w2;
                                    zM8959b = c6606w8.m8959b(i110);
                                    boolean zM8959b3 = c6606w.m8959b(i110);
                                    InterfaceC9234j interfaceC9234j4 = c2253x0.f7255a;
                                    interfaceC9234j = c2253x0.f7257c;
                                    if (interfaceC9234j != null) {
                                        i12 = c2253x0.f7258d;
                                        i11 = length;
                                        if (i12 != 3) {
                                        }
                                        if (!zM8959b) {
                                        }
                                        i10++;
                                        c6606w2 = c6606w8;
                                        length = i11;
                                    } else {
                                        i11 = length;
                                    }
                                    interfaceC9234j = interfaceC9234j4;
                                    if (!zM8959b) {
                                    }
                                    i10++;
                                    c6606w2 = c6606w8;
                                    length = i11;
                                }
                                break;
                                break;
                            }
                            C1255m.m2211y(z14);
                            if (((long) ((c2213d17.m3585e() - this.f32293z0) / this.f32245L.getPlaybackParameters().f88372a)) > j10) {
                                break;
                            }
                            C6606w c6606w9 = c2213d14.f7101o;
                            c2213d3 = c9230g6.f32478l;
                            c2213d4 = c9230g6.f32477k;
                            if (c2213d3 == c2213d4) {
                                c2213d4.getClass();
                                c9230g6.f32478l = c2213d4.f7099m;
                            }
                            C2213d0 c2213d19 = c9230g6.f32477k;
                            c2213d19.getClass();
                            c9230g6.f32477k = c2213d19.f7099m;
                            c9230g6.m13019m();
                            c2213d5 = c9230g6.f32477k;
                            c2213d5.getClass();
                            c6606w = c2213d5.f7101o;
                            AbstractC25712M abstractC25712M2 = this.f32275k0.f7212a;
                            c6606w2 = c6606w9;
                            m12885C0(abstractC25712M2, c2213d5.f7093g.f7115a, abstractC25712M2, c2213d14.f7093g.f7115a, C16311C.TIME_UNSET, false);
                            if (c2213d5.f7091e && (((z12 = this.f32258b0) && this.f32241G0 != C16311C.TIME_UNSET) || c2213d5.f7087a.readDiscontinuity() != C16311C.TIME_UNSET)) {
                                this.f32241G0 = C16311C.TIME_UNSET;
                                boolean z15 = z12 && !this.f32243H0;
                                if (z15) {
                                    for (int i20 = 0; i20 < c2253x0Arr3.length; i20++) {
                                        if (c6606w.m8959b(i20) && c2253x0Arr3[i20].f7255a.getTrackType() != -2) {
                                            InterfaceC6600q[] interfaceC6600qArr = c6606w.f22336c;
                                            if (!C25700A.m32056a(interfaceC6600qArr[i20].getSelectedFormat().f88847o, interfaceC6600qArr[i20].getSelectedFormat().f88843k) && !c2253x0Arr3[i20].m3625e()) {
                                                z15 = false;
                                                break;
                                            }
                                        }
                                    }
                                }
                                if (!z15) {
                                    long jM3585e3 = c2213d5.m3585e();
                                    for (C2253x0 c2253x4 : c2253x0Arr3) {
                                        InterfaceC9234j interfaceC9234j5 = c2253x4.f7255a;
                                        if (C2253x0.m3619g(interfaceC9234j5) && (i13 = c2253x4.f7258d) != 4 && i13 != 2) {
                                            C2253x0.m3620k(interfaceC9234j5, jM3585e3);
                                        }
                                        InterfaceC9234j interfaceC9234j6 = c2253x4.f7257c;
                                        if (interfaceC9234j6 != null) {
                                            if ((interfaceC9234j6.getState() != 0) && c2253x4.f7258d != 3) {
                                                C2253x0.m3620k(interfaceC9234j6, jM3585e3);
                                            }
                                        }
                                    }
                                    if (!c2213d5.m3587g()) {
                                        c9230g6.m13022p(c2213d5);
                                        m12945u(false);
                                        m12884C();
                                        break;
                                    }
                                    break;
                                }
                                length = c2253x0Arr3.length;
                                i10 = 0;
                                while (i10 < length) {
                                    c2253x0 = c2253x0Arr3[i10];
                                    long jM3585e4 = c2213d5.m3585e();
                                    int i111 = c2253x0.f7256b;
                                    C6606w c6606w10 = c6606w2;
                                    zM8959b = c6606w10.m8959b(i111);
                                    boolean zM8959b4 = c6606w.m8959b(i111);
                                    InterfaceC9234j interfaceC9234j7 = c2253x0.f7255a;
                                    interfaceC9234j = c2253x0.f7257c;
                                    if (interfaceC9234j != null) {
                                        i12 = c2253x0.f7258d;
                                        i11 = length;
                                        if (i12 != 3) {
                                        }
                                        if (!zM8959b) {
                                        }
                                        i10++;
                                        c6606w2 = c6606w10;
                                        length = i11;
                                    } else {
                                        i11 = length;
                                    }
                                    interfaceC9234j = interfaceC9234j7;
                                    if (!zM8959b) {
                                    }
                                    i10++;
                                    c6606w2 = c6606w10;
                                    length = i11;
                                }
                                break;
                                break;
                            }
                            length = c2253x0Arr3.length;
                            i10 = 0;
                            while (i10 < length) {
                                c2253x0 = c2253x0Arr3[i10];
                                long jM3585e5 = c2213d5.m3585e();
                                int i112 = c2253x0.f7256b;
                                C6606w c6606w11 = c6606w2;
                                zM8959b = c6606w11.m8959b(i112);
                                boolean zM8959b5 = c6606w.m8959b(i112);
                                InterfaceC9234j interfaceC9234j8 = c2253x0.f7255a;
                                interfaceC9234j = c2253x0.f7257c;
                                if (interfaceC9234j != null) {
                                    i12 = c2253x0.f7258d;
                                    i11 = length;
                                    if (i12 != 3 || (i12 == 0 && C2253x0.m3619g(interfaceC9234j8))) {
                                    }
                                    if (!zM8959b && !interfaceC9234j.isCurrentStreamFinal()) {
                                        boolean z16 = interfaceC9234j8.getTrackType() == -2;
                                        C2251w0 c2251w0 = c6606w11.f22335b[i112];
                                        C2251w0 c2251w1 = c6606w.f22335b[i112];
                                        if (!zM8959b5 || !Objects.equals(c2251w1, c2251w0) || z16 || c2253x0.m3625e()) {
                                            C2253x0.m3620k(interfaceC9234j, jM3585e5);
                                        }
                                    }
                                    i10++;
                                    c6606w2 = c6606w11;
                                    length = i11;
                                } else {
                                    i11 = length;
                                }
                                interfaceC9234j = interfaceC9234j8;
                                if (!zM8959b) {
                                }
                                i10++;
                                c6606w2 = c6606w11;
                                length = i11;
                            }
                            break;
                        }
                        break;
                    }
                    C2253x0 c2253x5 = c2253x0Arr3[i18];
                    if (!c2253x5.m3624d(c2213d14, c2253x5.f7255a) || !c2253x5.m3624d(c2213d14, c2253x5.f7257c)) {
                        break;
                    } else {
                        i18++;
                    }
                }
            }
        }
        C9230g c9230g7 = this.f32249U;
        C2213d0 c2213d20 = c9230g7.f32477k;
        if (c2213d20 != null && c9230g7.f32476j != c2213d20 && !c2213d20.f7094h) {
            C6606w c6606w12 = c2213d20.f7101o;
            int i21 = 0;
            boolean z17 = true;
            while (true) {
                c2253x0Arr = this.f32255a;
                if (i21 >= c2253x0Arr.length) {
                    break;
                }
                int iM3622b = c2253x0Arr[i21].m3622b();
                C2253x0 c2253x6 = c2253x0Arr[i21];
                InterfaceC9234j interfaceC9234j9 = c2253x6.f7255a;
                C2220h c2220h = this.f32245L;
                int iM3628i = c2253x6.m3628i(interfaceC9234j9, c2213d20, c6606w12, c2220h);
                int iM3628i2 = c2253x6.m3628i(c2253x6.f7257c, c2213d20, c6606w12, c2220h);
                if (iM3628i == 1) {
                    iM3628i = iM3628i2;
                }
                if ((iM3628i & 2) != 0 && (z11 = this.f32288w0) && z11) {
                    this.f32288w0 = false;
                    if (this.f32275k0.f7227p) {
                        this.f32269h.sendEmptyMessage(2);
                    }
                }
                this.f32290x0 -= iM3622b - c2253x0Arr[i21].m3622b();
                z17 &= (iM3628i & 1) != 0;
                i21++;
            }
            if (z17) {
                for (int i22 = 0; i22 < c2253x0Arr.length; i22++) {
                    if (c6606w12.m8959b(i22)) {
                        if (!(c2253x0Arr[i22].m3623c(c2213d20) != null)) {
                            m12925k(c2213d20, i22, false, c2213d20.m3585e());
                        }
                    }
                }
            }
            if (z17) {
                c9230g7.f32477k.f7094h = true;
            }
        }
        boolean z18 = false;
        while (m12940r0() && !this.f32280o0 && (c2213d1 = (c9230g = this.f32249U).f32476j) != null && (c2213d2 = c2213d1.f7099m) != null && this.f32293z0 >= c2213d2.m3585e() && c2213d2.f7094h) {
            if (z18) {
                m12888E();
            }
            this.f32243H0 = false;
            C2213d0 c2213d0M13007a = c9230g.m13007a();
            c2213d0M13007a.getClass();
            if (this.f32275k0.f7213b.f17038a.equals(c2213d0M13007a.f7093g.f7115a.f17038a)) {
                InterfaceC4999v.b bVar = this.f32275k0.f7213b;
                if (bVar.f17039b == -1) {
                    InterfaceC4999v.b bVar2 = c2213d0M13007a.f7093g.f7115a;
                    if (bVar2.f17039b != -1 || bVar.f17042e == bVar2.f17042e) {
                        z10 = false;
                    } else {
                        z10 = true;
                    }
                } else {
                    z10 = false;
                }
            } else {
                z10 = false;
            }
            C2215e0 c2215e1 = c2213d0M13007a.f7093g;
            boolean z19 = z10;
            InterfaceC4999v.b bVar3 = c2215e1.f7115a;
            long j19 = c2215e1.f7116b;
            this.f32275k0 = m12953y(bVar3, j19, c2215e1.f7118d, j19, !z19, 0);
            m12899P();
            m12883B0();
            boolean zM12915f = m12915f();
            C2253x0[] c2253x0Arr4 = this.f32255a;
            if (zM12915f && c2213d0M13007a == c9230g.f32478l) {
                for (C2253x0 c2253x7 : c2253x0Arr4) {
                    int i23 = c2253x7.f7258d;
                    if (i23 == 3 || i23 == 4) {
                        boolean z20 = i23 == 4;
                        InterfaceC9234j interfaceC9234j10 = c2253x7.f7255a;
                        InterfaceC9234j interfaceC9234j11 = c2253x7.f7257c;
                        if (z20) {
                            interfaceC9234j11.getClass();
                            interfaceC9234j11.handleMessage(17, interfaceC9234j10);
                        } else {
                            interfaceC9234j11.getClass();
                            interfaceC9234j10.handleMessage(17, interfaceC9234j11);
                        }
                        c2253x7.f7258d = c2253x7.f7258d == 4 ? 0 : 1;
                    } else if (i23 == 2) {
                        c2253x7.f7258d = 0;
                    }
                }
            }
            if (this.f32275k0.f7216e == 3) {
                m12944t0();
            }
            C6606w c6606w13 = c9230g.f32476j.f7101o;
            for (int i24 = 0; i24 < c2253x0Arr4.length; i24++) {
                if (c6606w13.m8959b(i24)) {
                    C2253x0 c2253x8 = c2253x0Arr4[i24];
                    InterfaceC9234j interfaceC9234j12 = c2253x8.f7255a;
                    if (C2253x0.m3619g(interfaceC9234j12)) {
                        interfaceC9234j12.mo10158d();
                    } else {
                        InterfaceC9234j interfaceC9234j13 = c2253x8.f7257c;
                        if (interfaceC9234j13 != null) {
                            if (interfaceC9234j13.getState() != 0) {
                                interfaceC9234j13.mo10158d();
                            }
                        }
                    }
                }
            }
            z18 = true;
        }
        this.f32240F0.getClass();
    }
}
