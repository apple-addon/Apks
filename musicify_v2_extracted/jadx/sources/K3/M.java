package K3;

import C3.C1004w;
import C3.d0;
import C3.h0;
import J3.R0;
import J4.U0;
import Uf.l0;
import Z3.C2794b;
import Z3.C2795c;
import android.content.Context;
import android.media.AudioDeviceInfo;
import android.os.Build;
import android.os.Handler;
import android.os.SystemClock;
import com.apple.android.mediaservices.javanative.common.CFTypes;
import com.apple.android.music.playback.BR;
import com.google.android.exoplayer2.util.MimeTypes;
import java.math.RoundingMode;
import java.nio.ByteBuffer;
import java.nio.ByteOrder;
import java.util.ArrayDeque;
import java.util.Objects;
import java.util.concurrent.atomic.AtomicInteger;
import p509z3.C7043f;
import p509z3.C7044g;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final class M {

    /* JADX INFO: renamed from: c0, reason: collision with root package name */
    public static final AtomicInteger f10189c0 = new AtomicInteger();

    /* JADX INFO: renamed from: A, reason: collision with root package name */
    public long f10190A;

    /* JADX INFO: renamed from: B, reason: collision with root package name */
    public long f10191B;

    /* JADX INFO: renamed from: C, reason: collision with root package name */
    public long f10192C;

    /* JADX INFO: renamed from: D, reason: collision with root package name */
    public int f10193D;

    /* JADX INFO: renamed from: E, reason: collision with root package name */
    public boolean f10194E;

    /* JADX INFO: renamed from: F, reason: collision with root package name */
    public boolean f10195F;

    /* JADX INFO: renamed from: G, reason: collision with root package name */
    public long f10196G;

    /* JADX INFO: renamed from: H, reason: collision with root package name */
    public float f10197H;

    /* JADX INFO: renamed from: I, reason: collision with root package name */
    public ByteBuffer f10198I;

    /* JADX INFO: renamed from: J, reason: collision with root package name */
    public int f10199J;

    /* JADX INFO: renamed from: K, reason: collision with root package name */
    public ByteBuffer f10200K;

    /* JADX INFO: renamed from: L, reason: collision with root package name */
    public boolean f10201L;

    /* JADX INFO: renamed from: M, reason: collision with root package name */
    public boolean f10202M;

    /* JADX INFO: renamed from: N, reason: collision with root package name */
    public boolean f10203N;

    /* JADX INFO: renamed from: O, reason: collision with root package name */
    public boolean f10204O;

    /* JADX INFO: renamed from: P, reason: collision with root package name */
    public boolean f10205P;

    /* JADX INFO: renamed from: Q, reason: collision with root package name */
    public int f10206Q;

    /* JADX INFO: renamed from: R, reason: collision with root package name */
    public boolean f10207R;

    /* JADX INFO: renamed from: S, reason: collision with root package name */
    public C7044g f10208S;

    /* JADX INFO: renamed from: T, reason: collision with root package name */
    public AudioDeviceInfo f10209T;

    /* JADX INFO: renamed from: U, reason: collision with root package name */
    public int f10210U;

    /* JADX INFO: renamed from: V, reason: collision with root package name */
    public boolean f10211V;

    /* JADX INFO: renamed from: W, reason: collision with root package name */
    public long f10212W;

    /* JADX INFO: renamed from: X, reason: collision with root package name */
    public boolean f10213X;

    /* JADX INFO: renamed from: Y, reason: collision with root package name */
    public boolean f10214Y;

    /* JADX INFO: renamed from: Z, reason: collision with root package name */
    public long f10215Z;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final Context f10216a;

    /* JADX INFO: renamed from: a0, reason: collision with root package name */
    public long f10217a0;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final e f10218b;

    /* JADX INFO: renamed from: b0, reason: collision with root package name */
    public Handler f10219b0;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final G f10220c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final X f10221d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final A3.p f10222e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final W f10223f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final l0 f10224g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final ArrayDeque<f> f10225h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public int f10226i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public a f10227j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public final g<C1615s> f10228k;
    public final g<C1617u> l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    public R0 f10229m;

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    public Q.a f10230n;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    public d f10231o;

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    public d f10232p;

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    public A3.k f10233q;

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    public InterfaceC1606i f10234r;

    /* JADX INFO: renamed from: s, reason: collision with root package name */
    public K f10235s;

    /* JADX INFO: renamed from: t, reason: collision with root package name */
    public InterfaceC1605h f10236t;

    /* JADX INFO: renamed from: u, reason: collision with root package name */
    public C7043f f10237u;

    /* JADX INFO: renamed from: v, reason: collision with root package name */
    public f f10238v;
    public f w;

    /* JADX INFO: renamed from: x, reason: collision with root package name */
    public p509z3.E f10239x;

    /* JADX INFO: renamed from: y, reason: collision with root package name */
    public boolean f10240y;

    /* JADX INFO: renamed from: z, reason: collision with root package name */
    public long f10241z;

    /* JADX INFO: compiled from: MusicApp */
    public final class a implements InterfaceC1605h.a {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final InterfaceC1606i.f f10242a;

        public a(InterfaceC1606i.f fVar) {
            this.f10242a = fVar;
        }

        @Override // K3.InterfaceC1605h.a
        public final void a() {
            Q.a aVar;
            androidx.media3.exoplayer.j.a aVar2;
            M m10 = M.this;
            if (equals(m10.f10227j) && (aVar = m10.f10230n) != null && m10.f10204O && (aVar2 = Q.this.f14553k0) != null) {
                aVar2.b();
            }
        }

        @Override // K3.InterfaceC1605h.a
        public final void b() {
            M m10 = M.this;
            if (equals(m10.f10227j) && m10.f10202M) {
                m10.f10203N = true;
            }
        }

        @Override // K3.InterfaceC1605h.a
        public final void c(final long j10) {
            Q.a aVar;
            M m10 = M.this;
            if (equals(m10.f10227j) && (aVar = m10.f10230n) != null) {
                Q q2 = Q.this;
                q2.f10281w1 = true;
                final C1614q c1614q = q2.f10270l1;
                Handler handler = c1614q.f10418a;
                if (handler != null) {
                    handler.post(new Runnable() { // from class: K3.k
                        @Override // java.lang.Runnable
                        public final void run() {
                            C1614q c1614q2 = c1614q;
                            c1614q2.getClass();
                            int i10 = d0.f1720a;
                            androidx.media3.exoplayer.c.this.f31743s.o(j10);
                        }
                    });
                }
            }
        }

        @Override // K3.InterfaceC1605h.a
        public final void d() {
            long jT;
            M m10 = M.this;
            if (equals(m10.f10227j) && m10.f10230n != null) {
                d dVar = m10.f10232p;
                int i10 = dVar.f10255d;
                if (i10 != -1) {
                    long j10 = dVar.f10256e.f10380f / i10;
                    InterfaceC1605h interfaceC1605h = m10.f10236t;
                    interfaceC1605h.getClass();
                    jT = d0.T(interfaceC1605h.getSampleRate(), j10);
                } else {
                    jT = com.google.android.exoplayer2.C.TIME_UNSET;
                }
                final long jElapsedRealtime = SystemClock.elapsedRealtime() - m10.f10212W;
                Q.a aVar = m10.f10230n;
                final int i11 = m10.f10232p.f10256e.f10380f;
                final long jE0 = d0.e0(jT);
                final C1614q c1614q = Q.this.f10270l1;
                Handler handler = c1614q.f10418a;
                if (handler != null) {
                    handler.post(new Runnable() { // from class: K3.j
                        @Override // java.lang.Runnable
                        public final void run() {
                            C1614q c1614q2 = c1614q;
                            c1614q2.getClass();
                            int i12 = d0.f1720a;
                            androidx.media3.exoplayer.c.this.f31743s.C(i11, jE0, jElapsedRealtime);
                        }
                    });
                }
            }
        }

        @Override // K3.InterfaceC1605h.a
        public final void onReleased() {
            M.f10189c0.getAndDecrement();
            Q.a aVar = M.this.f10230n;
            if (aVar != null) {
                int i10 = this.f10242a.f10375a;
                C4.f fVar = new C4.f(1);
                C1614q c1614q = Q.this.f10270l1;
                Handler handler = c1614q.f10418a;
                if (handler != null) {
                    handler.post(new RunnableC1609l(c1614q, 0, fVar));
                }
            }
        }
    }

    /* JADX INFO: compiled from: MusicApp */
    public interface b {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public static final N f10244a = new N();
    }

    /* JADX INFO: compiled from: MusicApp */
    public static final class c {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final Context f10245a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public final C1598a f10246b = C1598a.f10313f;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public e f10247c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        public boolean f10248d;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        public N f10249e;

        /* JADX INFO: renamed from: f, reason: collision with root package name */
        public E f10250f;

        /* JADX INFO: renamed from: g, reason: collision with root package name */
        public J f10251g;

        public c(Context context) {
            this.f10245a = context;
        }
    }

    /* JADX INFO: compiled from: MusicApp */
    public static final class d {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final p509z3.r f10252a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public final p509z3.r f10253b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public final int f10254c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        public final int f10255d;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        public final InterfaceC1606i.f f10256e;

        /* JADX INFO: renamed from: f, reason: collision with root package name */
        public final A3.k f10257f;

        public d(p509z3.r rVar, p509z3.r rVar2, int i10, int i11, InterfaceC1606i.f fVar, A3.k kVar) {
            this.f10252a = rVar;
            this.f10253b = rVar2;
            this.f10254c = i10;
            this.f10255d = i11;
            this.f10256e = fVar;
            this.f10257f = kVar;
        }

        public static boolean a(d dVar) {
            return Objects.equals(dVar.f10252a.f86915o, MimeTypes.AUDIO_RAW);
        }
    }

    /* JADX INFO: compiled from: MusicApp */
    public static class e {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final A3.l[] f10258a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public final T f10259b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public final A3.o f10260c;

        public e(A3.l... lVarArr) {
            T t9 = new T();
            A3.o oVar = new A3.o();
            oVar.f249c = 1.0f;
            oVar.f250d = 1.0f;
            A3.l.a aVar = A3.l.a.f202e;
            oVar.f251e = aVar;
            oVar.f252f = aVar;
            oVar.f253g = aVar;
            oVar.f254h = aVar;
            ByteBuffer byteBuffer = A3.l.f201a;
            oVar.f257k = byteBuffer;
            oVar.l = byteBuffer;
            oVar.f248b = -1;
            A3.l[] lVarArr2 = new A3.l[lVarArr.length + 2];
            this.f10258a = lVarArr2;
            System.arraycopy(lVarArr, 0, lVarArr2, 0, lVarArr.length);
            this.f10259b = t9;
            this.f10260c = oVar;
            lVarArr2[lVarArr.length] = t9;
            lVarArr2[lVarArr.length + 1] = oVar;
        }
    }

    /* JADX INFO: compiled from: MusicApp */
    public static final class f {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final p509z3.E f10261a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public final long f10262b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public final long f10263c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        public long f10264d;

        public f(p509z3.E e10, long j10, long j11) {
            this.f10261a = e10;
            this.f10262b = j10;
            this.f10263c = j11;
        }
    }

    /* JADX INFO: compiled from: MusicApp */
    public static final class g<T extends Exception> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public T f10265a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public long f10266b = com.google.android.exoplayer2.C.TIME_UNSET;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public long f10267c = com.google.android.exoplayer2.C.TIME_UNSET;

        /* JADX INFO: Thrown type has an unknown type hierarchy: T extends java.lang.Exception */
        public final void a(T t9) throws Exception {
            long jElapsedRealtime = SystemClock.elapsedRealtime();
            if (this.f10265a == null) {
                this.f10265a = t9;
            }
            if (this.f10266b == com.google.android.exoplayer2.C.TIME_UNSET && M.f10189c0.get() <= 0) {
                this.f10266b = 200 + jElapsedRealtime;
            }
            long j10 = this.f10266b;
            if (j10 == com.google.android.exoplayer2.C.TIME_UNSET || jElapsedRealtime < j10) {
                this.f10267c = jElapsedRealtime + 50;
                return;
            }
            T t10 = this.f10265a;
            if (t10 != t9) {
                t10.addSuppressed(t9);
            }
            T t11 = this.f10265a;
            this.f10265a = null;
            this.f10266b = com.google.android.exoplayer2.C.TIME_UNSET;
            this.f10267c = com.google.android.exoplayer2.C.TIME_UNSET;
            throw t11;
        }
    }

    public M(c cVar) {
        int deviceId;
        Context context = cVar.f10245a;
        this.f10216a = context == null ? null : context.getApplicationContext();
        this.f10237u = C7043f.f86736i;
        this.f10218b = cVar.f10247c;
        this.f10226i = 0;
        this.f10234r = cVar.f10250f;
        G g10 = new G();
        this.f10220c = g10;
        X x10 = new X();
        x10.f10309m = d0.f1725f;
        this.f10221d = x10;
        this.f10222e = new A3.p();
        this.f10223f = new W();
        this.f10224g = Uf.E.F(x10, g10);
        this.f10197H = 1.0f;
        this.f10206Q = 0;
        this.f10208S = new C7044g();
        p509z3.E e10 = p509z3.E.f86451d;
        this.w = new f(e10, 0L, 0L);
        this.f10239x = e10;
        this.f10240y = false;
        this.f10225h = new ArrayDeque<>();
        this.f10228k = new g<>();
        this.l = new g<>();
        int i10 = -1;
        if (Build.VERSION.SDK_INT >= 34 && context != null && (deviceId = context.getDeviceId()) != 0 && deviceId != -1) {
            i10 = deviceId;
        }
        this.f10210U = i10;
    }

    /* JADX WARN: Code duplicated, block: B:49:0x00c4  */
    public static int i(int i10, ByteBuffer byteBuffer) {
        int i11;
        int i12;
        byte b10;
        int i13;
        byte b11;
        int i14;
        int i15;
        int i16;
        int i17;
        if (i10 == 20) {
            if ((byteBuffer.get(5) & 2) == 0) {
                i11 = 0;
            } else {
                byte b12 = byteBuffer.get(26);
                int i18 = 28;
                int i19 = 28;
                for (int i20 = 0; i20 < b12; i20++) {
                    i19 += byteBuffer.get(i20 + 27);
                }
                byte b13 = byteBuffer.get(i19 + 26);
                for (int i21 = 0; i21 < b13; i21++) {
                    i18 += byteBuffer.get(i19 + 27 + i21);
                }
                i11 = i19 + i18;
            }
            int i22 = byteBuffer.get(26 + i11) + 27 + i11;
            return (int) ((Nj.K.f(byteBuffer.get(i22), byteBuffer.limit() - i22 > 1 ? byteBuffer.get(i22 + 1) : (byte) 0) * 48000) / 1000000);
        }
        if (i10 != 30) {
            switch (i10) {
                case 5:
                case 6:
                    break;
                case 7:
                case 8:
                    break;
                case 9:
                    int iPosition = byteBuffer.position();
                    int i23 = d0.f1720a;
                    int iReverseBytes = byteBuffer.getInt(iPosition);
                    if (byteBuffer.order() != ByteOrder.BIG_ENDIAN) {
                        iReverseBytes = Integer.reverseBytes(iReverseBytes);
                    }
                    if ((iReverseBytes & (-2097152)) != -2097152 || (i15 = (iReverseBytes >>> 19) & 3) == 1 || (i16 = (iReverseBytes >>> 17) & 3) == 0) {
                        i14 = -1;
                    } else {
                        int i24 = (iReverseBytes >>> 12) & 15;
                        int i25 = (iReverseBytes >>> 10) & 3;
                        if (i24 == 0 || i24 == 15 || i25 == 3) {
                            i14 = -1;
                        } else {
                            i14 = 1152;
                            if (i16 != 1) {
                                if (i16 != 2) {
                                    if (i16 != 3) {
                                        throw new IllegalArgumentException();
                                    }
                                    i14 = BR.showDescription;
                                }
                            } else if (i15 != 3) {
                                i14 = 576;
                            }
                        }
                    }
                    if (i14 != -1) {
                        return i14;
                    }
                    throw new IllegalArgumentException();
                case 10:
                    return 1024;
                case 11:
                case 12:
                    return com.google.android.exoplayer2.C.ROLE_FLAG_ENHANCED_DIALOG_INTELLIGIBILITY;
                default:
                    switch (i10) {
                        case 14:
                            int iPosition2 = byteBuffer.position();
                            int iLimit = byteBuffer.limit() - 10;
                            int i26 = iPosition2;
                            while (true) {
                                if (i26 <= iLimit) {
                                    int i27 = d0.f1720a;
                                    int iReverseBytes2 = byteBuffer.getInt(i26 + 4);
                                    if (byteBuffer.order() != ByteOrder.BIG_ENDIAN) {
                                        iReverseBytes2 = Integer.reverseBytes(iReverseBytes2);
                                    }
                                    if ((iReverseBytes2 & (-2)) == -126718022) {
                                        i17 = i26 - iPosition2;
                                    } else {
                                        i26++;
                                    }
                                } else {
                                    i17 = -1;
                                }
                            }
                            if (i17 == -1) {
                                return 0;
                            }
                            return (40 << ((byteBuffer.get((byteBuffer.position() + i17) + ((byteBuffer.get((byteBuffer.position() + i17) + 7) & 255) == 187 ? 9 : 8)) >> 4) & 7)) * 16;
                        case 15:
                            return 512;
                        case 16:
                            return 1024;
                        case 17:
                            byte[] bArr = new byte[16];
                            int iPosition3 = byteBuffer.position();
                            byteBuffer.get(bArr);
                            byteBuffer.position(iPosition3);
                            return C2795c.b(new C3.I(bArr, 16)).f28040c;
                        case 18:
                            break;
                        default:
                            throw new IllegalStateException(F9.c.a(i10, "Unexpected audio encoding: "));
                    }
                    break;
            }
            if (((byteBuffer.get(byteBuffer.position() + 5) & 248) >> 3) > 10) {
                return C2794b.f28024a[((byteBuffer.get(byteBuffer.position() + 4) & 192) >> 6) != 3 ? (byteBuffer.get(byteBuffer.position() + 4) & 48) >> 4 : 3] * 256;
            }
            return CFTypes.kCFStringEncodingASCII;
        }
        if (byteBuffer.getInt(0) == -233094848 || byteBuffer.getInt(0) == -398277519) {
            return 1024;
        }
        if (byteBuffer.getInt(0) == 622876772) {
            return 4096;
        }
        int iPosition4 = byteBuffer.position();
        byte b14 = byteBuffer.get(iPosition4);
        if (b14 != -2) {
            if (b14 == -1) {
                i12 = (byteBuffer.get(iPosition4 + 4) & 7) << 4;
                b11 = byteBuffer.get(iPosition4 + 7);
            } else if (b14 != 31) {
                i12 = (byteBuffer.get(iPosition4 + 4) & 1) << 6;
                b10 = byteBuffer.get(iPosition4 + 5);
            } else {
                i12 = (byteBuffer.get(5 + iPosition4) & 7) << 4;
                b11 = byteBuffer.get(iPosition4 + 6);
            }
            i13 = b11 & 60;
            return (((i13 >> 2) | i12) + 1) * 32;
        }
        i12 = (byteBuffer.get(5 + iPosition4) & 1) << 6;
        b10 = byteBuffer.get(iPosition4 + 4);
        i13 = b10 & 252;
        return (((i13 >> 2) | i12) + 1) * 32;
    }

    public final void a(long j10) {
        p509z3.E e10;
        boolean zT = t();
        boolean z10 = false;
        e eVar = this.f10218b;
        if (zT) {
            e10 = p509z3.E.f86451d;
        } else {
            if (this.f10211V || !d.a(this.f10232p)) {
                e10 = p509z3.E.f86451d;
            } else {
                int i10 = this.f10232p.f10252a.f86887I;
                e10 = this.f10239x;
                eVar.getClass();
                float f10 = e10.f86454a;
                A3.o oVar = eVar.f10260c;
                oVar.getClass();
                F3.m.n(f10 > 0.0f);
                if (oVar.f249c != f10) {
                    oVar.f249c = f10;
                    oVar.f255i = true;
                }
                float f11 = e10.f86455b;
                F3.m.n(f11 > 0.0f);
                if (oVar.f250d != f11) {
                    oVar.f250d = f11;
                    oVar.f255i = true;
                }
            }
            this.f10239x = e10;
        }
        p509z3.E e11 = e10;
        if (!this.f10211V && d.a(this.f10232p)) {
            int i11 = this.f10232p.f10252a.f86887I;
            z10 = this.f10240y;
            eVar.f10259b.f10296o = z10;
        }
        this.f10240y = z10;
        this.f10225h.add(new f(e11, Math.max(0L, j10), d0.T(this.f10232p.f10256e.f10376b, j())));
        A3.k kVar = this.f10232p.f10257f;
        this.f10233q = kVar;
        kVar.b();
        Q.a aVar = this.f10230n;
        if (aVar != null) {
            final boolean z11 = this.f10240y;
            final C1614q c1614q = Q.this.f10270l1;
            Handler handler = c1614q.f10418a;
            if (handler != null) {
                handler.post(new Runnable() { // from class: K3.p
                    @Override // java.lang.Runnable
                    public final void run() {
                        C1614q c1614q2 = c1614q;
                        c1614q2.getClass();
                        int i12 = d0.f1720a;
                        androidx.media3.exoplayer.c cVar = androidx.media3.exoplayer.c.this;
                        boolean z12 = cVar.f31714c0;
                        final boolean z13 = z11;
                        if (z12 == z13) {
                            return;
                        }
                        cVar.f31714c0 = z13;
                        cVar.f31732m.f(23, new C1004w.a() { // from class: I3.O
                            @Override // C3.C1004w.a
                            public final void invoke(Object obj) {
                                ((z3.F.c) obj).onSkipSilenceEnabledChanged(z13);
                            }
                        });
                    }
                });
            }
        }
    }

    public final InterfaceC1605h b(InterfaceC1606i.f fVar) throws C1615s {
        try {
            return this.f10234r.c(fVar);
        } catch (InterfaceC1606i.d e10) {
            int i10 = fVar.f10376b;
            p509z3.r rVar = this.f10232p.f10252a;
            C1615s c1615s = new C1615s(i10, fVar.f10377c, fVar.f10375a, fVar.f10380f, rVar, fVar.f10379e, e10);
            Q.a aVar = this.f10230n;
            if (aVar == null) {
                throw c1615s;
            }
            aVar.a(c1615s);
            throw c1615s;
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r0v15, types: [K3.K] */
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
    public final void c(p509z3.r rVar, int[] iArr) throws r {
        A3.k kVar;
        p509z3.r rVar2;
        int i10;
        int iS;
        if (this.f10235s == null && this.f10216a != null) {
            ?? r10 = new InterfaceC1606i.e() { // from class: K3.K
                @Override // K3.InterfaceC1606i.e
                public final void a() {
                    androidx.media3.exoplayer.k.a aVar;
                    Q.a aVar2 = this.f10186a.f10230n;
                    if (aVar2 != null) {
                        Q q2 = Q.this;
                        synchronized (q2.f31648a) {
                            aVar = q2.f31647T;
                        }
                        if (aVar != null) {
                            U3.n nVar = (U3.n) aVar;
                            synchronized (nVar.f21932c) {
                                nVar.f21935f.getClass();
                            }
                        }
                    }
                }
            };
            this.f10235s = r10;
            this.f10234r.b(r10);
        }
        if (MimeTypes.AUDIO_RAW.equals(rVar.f86915o)) {
            int i11 = rVar.f86887I;
            F3.m.n(d0.I(i11));
            int iS2 = d0.s(i11);
            int i12 = rVar.f86885G;
            int i13 = iS2 * i12;
            Uf.E.a aVar = new Uf.E.a();
            aVar.e(this.f10224g);
            aVar.c(this.f10222e);
            aVar.d(this.f10218b.f10258a);
            kVar = new A3.k(aVar.g());
            if (kVar.equals(this.f10233q)) {
                kVar = this.f10233q;
            }
            int i14 = rVar.f86888J;
            X x10 = this.f10221d;
            x10.f10306i = i14;
            x10.f10307j = rVar.f86889K;
            this.f10220c.f10182i = iArr;
            try {
                A3.l.a aVarA = kVar.a(new A3.l.a(rVar.f86886H, i12, i11));
                z3.r.a aVarA2 = rVar.a();
                int i15 = aVarA.f205c;
                aVarA2.f86933H = i15;
                aVarA2.f86932G = aVarA.f203a;
                int i16 = aVarA.f204b;
                aVarA2.f86931F = i16;
                p509z3.r rVar3 = new p509z3.r(aVarA2);
                iS = d0.s(i15) * i16;
                i10 = i13;
                rVar2 = rVar3;
            } catch (A3.l.c e10) {
                throw new r(e10, rVar);
            }
        } else {
            kVar = new A3.k(l0.f22820e);
            rVar2 = rVar;
            i10 = -1;
            iS = -1;
        }
        A3.k kVar2 = kVar;
        InterfaceC1606i.b bVarG = g(rVar2);
        try {
            InterfaceC1606i.f fVarD = this.f10234r.d(bVarG);
            int i17 = fVarD.f10375a;
            p509z3.r rVar4 = bVarG.f10351a;
            boolean z10 = fVarD.f10379e;
            if (i17 == 0) {
                throw new r("Invalid output encoding (isOffload=" + z10 + ")", rVar4);
            }
            if (fVarD.f10377c == 0) {
                throw new r("Invalid output channel config (isOffload=" + z10 + ")", rVar4);
            }
            this.f10213X = false;
            d dVar = new d(rVar, rVar2, i10, iS, fVarD, kVar2);
            if (n()) {
                this.f10231o = dVar;
            } else {
                this.f10232p = dVar;
            }
        } catch (InterfaceC1606i.a e11) {
            throw new r(e11, rVar);
        }
    }

    /* JADX WARN: Code duplicated, block: B:56:0x00cb  */
    public final void d(long j10) throws Exception {
        Q.a aVar;
        androidx.media3.exoplayer.j.a aVar2;
        if (this.f10200K == null) {
            return;
        }
        g<C1617u> gVar = this.l;
        if (gVar.f10265a != 0 && (f10189c0.get() > 0 || SystemClock.elapsedRealtime() < gVar.f10267c)) {
            return;
        }
        int iRemaining = this.f10200K.remaining();
        boolean z10 = true;
        try {
            boolean zH = this.f10236t.h(j10, this.f10199J, this.f10200K);
            this.f10212W = SystemClock.elapsedRealtime();
            gVar.f10265a = null;
            gVar.f10266b = com.google.android.exoplayer2.C.TIME_UNSET;
            gVar.f10267c = com.google.android.exoplayer2.C.TIME_UNSET;
            if (this.f10236t.g()) {
                if (this.f10192C > 0) {
                    this.f10214Y = false;
                }
                if (this.f10204O && (aVar = this.f10230n) != null && !zH && !this.f10214Y && (aVar2 = Q.this.f14553k0) != null) {
                    aVar2.a();
                }
            }
            if (d.a(this.f10232p)) {
                this.f10191B += (long) (iRemaining - this.f10200K.remaining());
            }
            if (zH) {
                if (!d.a(this.f10232p)) {
                    F3.m.y(this.f10200K == this.f10198I);
                    this.f10192C = (((long) this.f10193D) * ((long) this.f10199J)) + this.f10192C;
                }
                this.f10200K = null;
            }
        } catch (InterfaceC1605h.b e10) {
            boolean z11 = e10.f10350b;
            if (!z11) {
                z10 = false;
            } else if (j() <= 0) {
                if (!this.f10236t.g()) {
                    z10 = false;
                } else if (this.f10232p.f10256e.f10379e) {
                    this.f10213X = true;
                }
            }
            C1617u c1617u = new C1617u(e10.f10349a, this.f10232p.f10252a, z10);
            Q.a aVar3 = this.f10230n;
            if (aVar3 != null) {
                aVar3.a(c1617u);
            }
            if (z11) {
                throw c1617u;
            }
            gVar.a(c1617u);
        }
    }

    /* JADX WARN: Code duplicated, block: B:19:0x0043 A[RETURN] */
    /* JADX WARN: Code duplicated, block: B:20:0x0044 A[RETURN] */
    public final boolean e() throws Exception {
        ByteBuffer byteBuffer;
        if (!this.f10233q.e()) {
            d(Long.MIN_VALUE);
            if (this.f10200K == null) {
                return true;
            }
            return false;
        }
        A3.k kVar = this.f10233q;
        if (kVar.e() && !kVar.f200d) {
            kVar.f200d = true;
            ((A3.l) kVar.f198b.get(0)).queueEndOfStream();
        }
        p(Long.MIN_VALUE);
        if (!this.f10233q.d() || ((byteBuffer = this.f10200K) != null && byteBuffer.hasRemaining())) {
            return false;
        }
        return true;
    }

    public final void f() {
        if (n()) {
            this.f10241z = 0L;
            this.f10190A = 0L;
            this.f10191B = 0L;
            this.f10192C = 0L;
            this.f10214Y = false;
            this.f10193D = 0;
            this.w = new f(this.f10239x, 0L, 0L);
            this.f10196G = 0L;
            this.f10238v = null;
            this.f10225h.clear();
            this.f10198I = null;
            this.f10199J = 0;
            this.f10200K = null;
            this.f10202M = false;
            this.f10201L = false;
            this.f10203N = false;
            this.f10221d.f10311o = 0L;
            A3.k kVar = this.f10232p.f10257f;
            this.f10233q = kVar;
            kVar.b();
            this.f10227j = null;
            d dVar = this.f10231o;
            if (dVar != null) {
                this.f10232p = dVar;
                this.f10231o = null;
            }
            f10189c0.incrementAndGet();
            this.f10236t.release();
            this.f10236t = null;
        }
        g<C1617u> gVar = this.l;
        gVar.f10265a = null;
        gVar.f10266b = com.google.android.exoplayer2.C.TIME_UNSET;
        gVar.f10267c = com.google.android.exoplayer2.C.TIME_UNSET;
        g<C1615s> gVar2 = this.f10228k;
        gVar2.f10265a = null;
        gVar2.f10266b = com.google.android.exoplayer2.C.TIME_UNSET;
        gVar2.f10267c = com.google.android.exoplayer2.C.TIME_UNSET;
        this.f10215Z = 0L;
        this.f10217a0 = 0L;
        Handler handler = this.f10219b0;
        if (handler != null) {
            handler.removeCallbacksAndMessages(null);
        }
    }

    public final InterfaceC1606i.b g(p509z3.r rVar) {
        InterfaceC1606i.b.a aVar = new InterfaceC1606i.b.a(rVar);
        aVar.f10360b = this.f10237u;
        aVar.f10362d = this.f10226i != 0;
        aVar.f10361c = this.f10209T;
        aVar.f10363e = this.f10206Q;
        aVar.f10365g = this.f10211V;
        aVar.f10366h = -1;
        aVar.f10364f = this.f10210U;
        return new InterfaceC1606i.b(aVar);
    }

    public final int h(p509z3.r rVar) {
        boolean z10;
        if (!d0.I(rVar.f86887I) || rVar.f86887I == 2) {
            z10 = false;
        } else {
            z3.r.a aVarA = rVar.a();
            aVarA.f86933H = 2;
            rVar = new p509z3.r(aVarA);
            z10 = true;
        }
        int i10 = this.f10234r.a(g(rVar)).f10370d;
        if (i10 != 1) {
            if (i10 != 2) {
                return 0;
            }
            if (!z10) {
                return 2;
            }
        }
        return 1;
    }

    public final long j() {
        if (!d.a(this.f10232p)) {
            return this.f10192C;
        }
        long j10 = this.f10191B;
        long j11 = this.f10232p.f10255d;
        return ((j10 + j11) - 1) / j11;
    }

    /* JADX WARN: Code duplicated, block: B:102:0x01ac  */
    /* JADX WARN: Code duplicated, block: B:103:0x01b7  */
    /* JADX WARN: Code duplicated, block: B:105:0x01c5  */
    /* JADX WARN: Code duplicated, block: B:107:0x01d0  */
    /* JADX WARN: Code duplicated, block: B:109:0x01d5  */
    /* JADX WARN: Code duplicated, block: B:111:0x01dd  */
    /* JADX WARN: Code duplicated, block: B:114:0x0095 A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:27:0x005e  */
    /* JADX WARN: Code duplicated, block: B:46:0x00a7  */
    /* JADX WARN: Code duplicated, block: B:48:0x00b8  */
    /* JADX WARN: Code duplicated, block: B:50:0x00c8  */
    /* JADX WARN: Code duplicated, block: B:55:0x00e4  */
    /* JADX WARN: Code duplicated, block: B:58:0x00eb  */
    /* JADX WARN: Code duplicated, block: B:60:0x00f3  */
    /* JADX WARN: Code duplicated, block: B:61:0x00f5  */
    /* JADX WARN: Code duplicated, block: B:65:0x0100  */
    /* JADX WARN: Code duplicated, block: B:67:0x0108  */
    /* JADX WARN: Code duplicated, block: B:74:0x011f  */
    /* JADX WARN: Code duplicated, block: B:77:0x0127  */
    /* JADX WARN: Code duplicated, block: B:78:0x012c  */
    /* JADX WARN: Code duplicated, block: B:80:0x0136  */
    /* JADX WARN: Code duplicated, block: B:81:0x0141  */
    /* JADX WARN: Code duplicated, block: B:84:0x0157  */
    /* JADX WARN: Code duplicated, block: B:88:0x0168  */
    /* JADX WARN: Code duplicated, block: B:92:0x0185  */
    /* JADX WARN: Code duplicated, block: B:95:0x018c  */
    /* JADX WARN: Code duplicated, block: B:97:0x019c  */
    /* JADX WARN: Code restructure failed: missing block: B:70:0x0118, code lost:
    
        if (r5 == 0) goto L71;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final boolean k(long r19, int r21, java.nio.ByteBuffer r22) throws java.lang.Exception {
        /*
            Method dump skipped, instruction units count: 487
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: K3.M.k(long, int, java.nio.ByteBuffer):boolean");
    }

    public final boolean l() {
        if (!n()) {
            return false;
        }
        if (this.f10236t.g() && this.f10203N) {
            return false;
        }
        long j10 = j();
        long positionUs = this.f10236t.getPositionUs();
        InterfaceC1605h interfaceC1605h = this.f10236t;
        interfaceC1605h.getClass();
        return j10 > d0.V(positionUs, (long) interfaceC1605h.getSampleRate(), 1000000L, RoundingMode.UP);
    }

    public final boolean m() throws C1615s {
        InterfaceC1605h interfaceC1605hB;
        O3.n nVar;
        g<C1615s> gVar = this.f10228k;
        if (gVar.f10265a != 0 && (f10189c0.get() > 0 || SystemClock.elapsedRealtime() < gVar.f10267c)) {
            return false;
        }
        try {
            interfaceC1605hB = b(this.f10232p.f10256e);
        } catch (C1615s e10) {
            int i10 = this.f10232p.f10256e.f10380f;
            while (true) {
                if (i10 <= 1000000) {
                    if (!this.f10232p.f10256e.f10379e) {
                        throw e10;
                    }
                    this.f10213X = true;
                    throw e10;
                }
                int i11 = i10 / 2;
                d dVar = this.f10232p;
                int i12 = dVar.f10255d;
                if (i12 == -1) {
                    i12 = 1;
                }
                int i13 = i11 % i12;
                int i14 = i13 != 0 ? (i12 - i13) + i11 : i11;
                InterfaceC1606i.f.a aVarA = dVar.f10256e.a();
                aVarA.f10391f = i14;
                InterfaceC1606i.f fVar = new InterfaceC1606i.f(aVarA);
                try {
                    interfaceC1605hB = b(fVar);
                    d dVar2 = this.f10232p;
                    this.f10232p = new d(dVar2.f10252a, dVar2.f10253b, dVar2.f10254c, dVar2.f10255d, fVar, dVar2.f10257f);
                    break;
                } catch (C1615s e11) {
                    e10.addSuppressed(e11);
                    i10 = i14;
                }
            }
        }
        this.f10236t = interfaceC1605hB;
        a aVar = new a(this.f10232p.f10256e);
        this.f10227j = aVar;
        ((C1620x) interfaceC1605hB).f10454j.a(aVar);
        if (this.f10236t.g()) {
            d dVar3 = this.f10232p;
            if (dVar3.f10256e.f10385k) {
                InterfaceC1605h interfaceC1605h = this.f10236t;
                p509z3.r rVar = dVar3.f10252a;
                interfaceC1605h.f(rVar.f86888J, rVar.f86889K);
            }
        }
        R0 r10 = this.f10229m;
        if (r10 != null) {
            this.f10236t.e(r10);
        }
        if (n()) {
            this.f10236t.setVolume(this.f10197H);
        }
        this.f10208S.getClass();
        AudioDeviceInfo audioDeviceInfo = this.f10209T;
        if (audioDeviceInfo != null) {
            this.f10236t.a(audioDeviceInfo);
        }
        this.f10195F = true;
        int audioSessionId = this.f10236t.getAudioSessionId();
        boolean z10 = audioSessionId != this.f10206Q;
        this.f10206Q = audioSessionId;
        Q.a aVar2 = this.f10230n;
        if (aVar2 != null) {
            int i15 = this.f10232p.f10256e.f10375a;
            C4.f fVar2 = new C4.f(1);
            C1614q c1614q = Q.this.f10270l1;
            Handler handler = c1614q.f10418a;
            if (handler != null) {
                handler.post(new h0(c1614q, 1, fVar2));
            }
            if (z10) {
                this.f10207R = true;
                d dVar4 = this.f10232p;
                InterfaceC1606i.f.a aVarA2 = dVar4.f10256e.a();
                aVarA2.f10393h = this.f10206Q;
                this.f10232p = new d(dVar4.f10252a, dVar4.f10253b, dVar4.f10254c, dVar4.f10255d, new InterfaceC1606i.f(aVarA2), dVar4.f10257f);
                d dVar5 = this.f10231o;
                if (dVar5 != null) {
                    InterfaceC1606i.f.a aVarA3 = dVar5.f10256e.a();
                    aVarA3.f10393h = this.f10206Q;
                    this.f10231o = new d(dVar5.f10252a, dVar5.f10253b, dVar5.f10254c, dVar5.f10255d, new InterfaceC1606i.f(aVarA3), dVar5.f10257f);
                }
                Q.a aVar3 = this.f10230n;
                int i16 = this.f10206Q;
                int i17 = Build.VERSION.SDK_INT;
                Q q2 = Q.this;
                if (i17 >= 35 && (nVar = q2.f10272n1) != null) {
                    nVar.b(i16);
                }
                C1614q c1614q2 = q2.f10270l1;
                Handler handler2 = c1614q2.f10418a;
                if (handler2 != null) {
                    handler2.post(new U0(i16, 1, c1614q2));
                }
            }
        }
        return true;
    }

    public final boolean n() {
        return this.f10236t != null;
    }

    public final void o() {
        this.f10204O = true;
        if (n()) {
            this.f10236t.play();
        }
    }

    public final void p(long j10) throws Exception {
        ByteBuffer byteBuffer;
        d(j10);
        if (this.f10200K != null) {
            return;
        }
        if (!this.f10233q.e()) {
            ByteBuffer byteBuffer2 = this.f10198I;
            if (byteBuffer2 != null) {
                s(byteBuffer2);
                d(j10);
                return;
            }
            return;
        }
        while (!this.f10233q.d()) {
            do {
                A3.k kVar = this.f10233q;
                if (kVar.e()) {
                    ByteBuffer byteBuffer3 = kVar.f199c[kVar.c()];
                    if (byteBuffer3.hasRemaining()) {
                        byteBuffer = byteBuffer3;
                    } else {
                        kVar.f(A3.l.f201a);
                        byteBuffer = kVar.f199c[kVar.c()];
                    }
                } else {
                    byteBuffer = A3.l.f201a;
                }
                if (byteBuffer.hasRemaining()) {
                    s(byteBuffer);
                    d(j10);
                } else {
                    ByteBuffer byteBuffer4 = this.f10198I;
                    if (byteBuffer4 == null || !byteBuffer4.hasRemaining()) {
                        return;
                    }
                    A3.k kVar2 = this.f10233q;
                    ByteBuffer byteBuffer5 = this.f10198I;
                    if (kVar2.e() && !kVar2.f200d) {
                        kVar2.f(byteBuffer5);
                    }
                }
            } while (this.f10200K == null);
            return;
        }
    }

    public final void q() {
        if (this.f10232p != null) {
            d dVar = this.f10231o;
            if (dVar != null) {
                this.f10232p = dVar;
                this.f10231o = null;
            }
            try {
                InterfaceC1606i.f fVarD = this.f10234r.d(g(this.f10232p.f10253b));
                d dVar2 = this.f10232p;
                this.f10232p = new d(dVar2.f10252a, dVar2.f10253b, dVar2.f10254c, dVar2.f10255d, fVarD, dVar2.f10257f);
            } catch (InterfaceC1606i.a e10) {
                throw new IllegalStateException(new r(e10, this.f10232p.f10252a));
            }
        }
        f();
    }

    public final void r() {
        f();
        Uf.E.b bVarListIterator = this.f10224g.listIterator(0);
        while (bVarListIterator.hasNext()) {
            ((A3.l) bVarListIterator.next()).reset();
        }
        this.f10222e.reset();
        this.f10223f.reset();
        A3.k kVar = this.f10233q;
        if (kVar != null) {
            int i10 = 0;
            while (true) {
                l0 l0Var = kVar.f197a;
                if (i10 >= l0Var.f22822d) {
                    break;
                }
                A3.l lVar = (A3.l) l0Var.get(i10);
                lVar.c(A3.l.b.f207b);
                lVar.reset();
                i10++;
            }
            kVar.f198b.clear();
            kVar.f199c = new ByteBuffer[0];
            A3.l.a aVar = A3.l.a.f202e;
            kVar.f200d = false;
        }
        this.f10204O = false;
        this.f10213X = false;
    }

    /* JADX WARN: Code duplicated, block: B:14:0x003c  */
    /* JADX WARN: Code duplicated, block: B:54:0x016f A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:55:0x0171  */
    /* JADX WARN: Code duplicated, block: B:57:0x0174  */
    /* JADX WARN: Code duplicated, block: B:59:0x0178  */
    /* JADX WARN: Code duplicated, block: B:61:0x017c  */
    /* JADX WARN: Code duplicated, block: B:63:0x0180  */
    /* JADX WARN: Code duplicated, block: B:65:0x0184  */
    /* JADX WARN: Code duplicated, block: B:67:0x0188  */
    /* JADX WARN: Code duplicated, block: B:69:0x018c A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:70:0x018e  */
    /* JADX WARN: Code duplicated, block: B:71:0x0197  */
    /* JADX WARN: Code duplicated, block: B:74:0x01a5  */
    /* JADX WARN: Code duplicated, block: B:75:0x01bd  */
    /* JADX WARN: Code duplicated, block: B:76:0x01d0  */
    /* JADX WARN: Code duplicated, block: B:77:0x01dd  */
    /* JADX WARN: Code duplicated, block: B:78:0x01f4  */
    /* JADX WARN: Code duplicated, block: B:79:0x0207 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:80:0x0209  */
    /* JADX WARN: Code duplicated, block: B:81:0x0211  */
    /* JADX WARN: Code duplicated, block: B:82:0x0218  */
    /* JADX WARN: Code duplicated, block: B:83:0x021f  */
    /* JADX WARN: Code duplicated, block: B:93:0x019f A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:94:0x0234 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:96:0x005b A[SYNTHETIC] */
    public final void s(ByteBuffer byteBuffer) {
        ByteBuffer byteBufferOrder;
        int i10;
        byte b10;
        int i11;
        int i12;
        int i13;
        F3.m.y(this.f10200K == null);
        if (byteBuffer.hasRemaining()) {
            if (d.a(this.f10232p)) {
                int iV = (int) d0.V(d0.N(20L), this.f10232p.f10256e.f10376b, 1000000L, RoundingMode.UP);
                long j10 = j();
                long j11 = iV;
                if (j10 >= j11) {
                    byteBufferOrder = byteBuffer;
                } else {
                    d dVar = this.f10232p;
                    int i14 = dVar.f10256e.f10375a;
                    int i15 = (int) j10;
                    byteBufferOrder = ByteBuffer.allocateDirect(byteBuffer.remaining()).order(ByteOrder.nativeOrder());
                    int iPosition = byteBuffer.position();
                    while (byteBuffer.hasRemaining() && i15 < iV) {
                        if (i14 != 2) {
                            if (i14 == 3) {
                                i12 = (byteBuffer.get() & 255) << 24;
                            } else if (i14 == 4) {
                                float fI = d0.i(byteBuffer.getFloat(), -1.0f, 1.0f);
                                i12 = (int) (fI < 0.0f ? (-fI) * (-2.1474836E9f) : fI * 2.1474836E9f);
                            } else if (i14 == 21) {
                                i10 = ((byteBuffer.get() & 255) << 8) | ((byteBuffer.get() & 255) << 16);
                                b10 = byteBuffer.get();
                            } else if (i14 != 22) {
                                if (i14 == 268435456) {
                                    i10 = (byteBuffer.get() & 255) << 24;
                                    i11 = (byteBuffer.get() & 255) << 16;
                                } else if (i14 == 1342177280) {
                                    i10 = ((byteBuffer.get() & 255) << 24) | ((byteBuffer.get() & 255) << 16);
                                    i11 = (byteBuffer.get() & 255) << 8;
                                } else if (i14 == 1610612736) {
                                    i10 = ((byteBuffer.get() & 255) << 24) | ((byteBuffer.get() & 255) << 16) | ((byteBuffer.get() & 255) << 8);
                                    i11 = byteBuffer.get() & 255;
                                } else {
                                    if (i14 != 1879048192) {
                                        throw new IllegalStateException();
                                    }
                                    double dMax = Math.max(-1.0d, Math.min(byteBuffer.getDouble(), 1.0d));
                                    i12 = (int) (dMax < 0.0d ? (-dMax) * (-2.147483648E9d) : dMax * 2.147483647E9d);
                                }
                                i12 = i10 | i11;
                            } else {
                                i10 = (byteBuffer.get() & 255) | ((byteBuffer.get() & 255) << 8) | ((byteBuffer.get() & 255) << 16);
                                b10 = byteBuffer.get();
                            }
                            i13 = (int) ((((long) i12) * ((long) i15)) / j11);
                            if (i14 != 2) {
                                byteBufferOrder.put((byte) (i13 >> 16));
                                byteBufferOrder.put((byte) (i13 >> 24));
                            } else if (i14 != 3) {
                                byteBufferOrder.put((byte) (i13 >> 24));
                            } else if (i14 != 4) {
                                if (i14 != 21) {
                                    byteBufferOrder.put((byte) (i13 >> 8));
                                    byteBufferOrder.put((byte) (i13 >> 16));
                                    byteBufferOrder.put((byte) (i13 >> 24));
                                } else if (i14 != 22) {
                                    byteBufferOrder.put((byte) i13);
                                    byteBufferOrder.put((byte) (i13 >> 8));
                                    byteBufferOrder.put((byte) (i13 >> 16));
                                    byteBufferOrder.put((byte) (i13 >> 24));
                                } else if (i14 != 268435456) {
                                    byteBufferOrder.put((byte) (i13 >> 24));
                                    byteBufferOrder.put((byte) (i13 >> 16));
                                } else if (i14 != 1342177280) {
                                    byteBufferOrder.put((byte) (i13 >> 24));
                                    byteBufferOrder.put((byte) (i13 >> 16));
                                    byteBufferOrder.put((byte) (i13 >> 8));
                                } else if (i14 != 1610612736) {
                                    byteBufferOrder.put((byte) (i13 >> 24));
                                    byteBufferOrder.put((byte) (i13 >> 16));
                                    byteBufferOrder.put((byte) (i13 >> 8));
                                    byteBufferOrder.put((byte) i13);
                                } else {
                                    if (i14 == 1879048192) {
                                        throw new IllegalStateException();
                                    }
                                    if (i13 < 0) {
                                        byteBufferOrder.putDouble((-i13) / (-2.147483648E9d));
                                    } else {
                                        byteBufferOrder.putDouble(((double) i13) / 2.147483647E9d);
                                    }
                                }
                            } else if (i13 < 0) {
                                byteBufferOrder.putFloat((-i13) / (-2.1474836E9f));
                            } else {
                                byteBufferOrder.putFloat(i13 / 2.1474836E9f);
                            }
                            if (byteBuffer.position() == dVar.f10255d + iPosition) {
                                i15++;
                                iPosition = byteBuffer.position();
                            }
                        } else {
                            i10 = (byteBuffer.get() & 255) << 16;
                            b10 = byteBuffer.get();
                        }
                        i11 = (b10 & 255) << 24;
                        i12 = i10 | i11;
                        i13 = (int) ((((long) i12) * ((long) i15)) / j11);
                        if (i14 != 2) {
                            byteBufferOrder.put((byte) (i13 >> 16));
                            byteBufferOrder.put((byte) (i13 >> 24));
                        } else if (i14 != 3) {
                            byteBufferOrder.put((byte) (i13 >> 24));
                        } else if (i14 != 4) {
                            if (i14 != 21) {
                                byteBufferOrder.put((byte) (i13 >> 8));
                                byteBufferOrder.put((byte) (i13 >> 16));
                                byteBufferOrder.put((byte) (i13 >> 24));
                            } else if (i14 != 22) {
                                byteBufferOrder.put((byte) i13);
                                byteBufferOrder.put((byte) (i13 >> 8));
                                byteBufferOrder.put((byte) (i13 >> 16));
                                byteBufferOrder.put((byte) (i13 >> 24));
                            } else if (i14 != 268435456) {
                                byteBufferOrder.put((byte) (i13 >> 24));
                                byteBufferOrder.put((byte) (i13 >> 16));
                            } else if (i14 != 1342177280) {
                                byteBufferOrder.put((byte) (i13 >> 24));
                                byteBufferOrder.put((byte) (i13 >> 16));
                                byteBufferOrder.put((byte) (i13 >> 8));
                            } else if (i14 != 1610612736) {
                                byteBufferOrder.put((byte) (i13 >> 24));
                                byteBufferOrder.put((byte) (i13 >> 16));
                                byteBufferOrder.put((byte) (i13 >> 8));
                                byteBufferOrder.put((byte) i13);
                            } else {
                                if (i14 == 1879048192) {
                                    throw new IllegalStateException();
                                }
                                if (i13 < 0) {
                                    byteBufferOrder.putDouble((-i13) / (-2.147483648E9d));
                                } else {
                                    byteBufferOrder.putDouble(((double) i13) / 2.147483647E9d);
                                }
                            }
                        } else if (i13 < 0) {
                            byteBufferOrder.putFloat((-i13) / (-2.1474836E9f));
                        } else {
                            byteBufferOrder.putFloat(i13 / 2.1474836E9f);
                        }
                        if (byteBuffer.position() == dVar.f10255d + iPosition) {
                            i15++;
                            iPosition = byteBuffer.position();
                        }
                    }
                    byteBufferOrder.put(byteBuffer);
                    byteBufferOrder.flip();
                }
            } else {
                byteBufferOrder = byteBuffer;
            }
            this.f10200K = byteBufferOrder;
        }
    }

    public final boolean t() {
        d dVar = this.f10232p;
        return dVar != null && dVar.f10256e.f10384j;
    }
}
