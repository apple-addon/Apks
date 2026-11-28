package p216K3;

import android.content.Context;
import android.media.AudioDeviceInfo;
import android.os.Build;
import android.os.Handler;
import android.os.SystemClock;
import androidx.media3.exoplayer.C9200c;
import androidx.media3.exoplayer.InterfaceC9234j;
import androidx.media3.exoplayer.InterfaceC9235k;
import com.apple.android.mediaservices.javanative.common.CFTypes;
import com.apple.android.music.playback.C13449BR;
import com.google.android.exoplayer2.C16311C;
import com.google.android.exoplayer2.util.MimeTypes;
import java.math.RoundingMode;
import java.nio.ByteBuffer;
import java.nio.ByteOrder;
import java.util.ArrayDeque;
import java.util.Objects;
import java.util.concurrent.atomic.AtomicInteger;
import p003A3.C0056k;
import p003A3.C0060o;
import p003A3.C0061p;
import p003A3.InterfaceC0057l;
import p047C3.C0495I;
import p047C3.C0519d0;
import p047C3.C0549w;
import p047C3.C0550x;
import p047C3.RunnableC0527h0;
import p048C4.C0558f;
import p112F3.C1255m;
import p118F9.C1357c;
import p150H.C1787a;
import p195J3.C2478R0;
import p196J4.RunnableC2639U0;
import p292Nj.C4060K;
import p297O3.C4331n;
import p422U3.C6597n;
import p434Uf.AbstractC6765E;
import p434Uf.C6809l0;
import p521Z3.C8188b;
import p521Z3.C8189c;
import p987z3.C25704E;
import p987z3.C25727f;
import p987z3.C25728g;
import p987z3.C25739r;
import p987z3.InterfaceC25705F;

/* JADX INFO: renamed from: K3.M */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final class C3165M {

    /* JADX INFO: renamed from: c0 */
    public static final AtomicInteger f10304c0 = new AtomicInteger();

    /* JADX INFO: renamed from: A */
    public long f10305A;

    /* JADX INFO: renamed from: B */
    public long f10306B;

    /* JADX INFO: renamed from: C */
    public long f10307C;

    /* JADX INFO: renamed from: D */
    public int f10308D;

    /* JADX INFO: renamed from: E */
    public boolean f10309E;

    /* JADX INFO: renamed from: F */
    public boolean f10310F;

    /* JADX INFO: renamed from: G */
    public long f10311G;

    /* JADX INFO: renamed from: H */
    public float f10312H;

    /* JADX INFO: renamed from: I */
    public ByteBuffer f10313I;

    /* JADX INFO: renamed from: J */
    public int f10314J;

    /* JADX INFO: renamed from: K */
    public ByteBuffer f10315K;

    /* JADX INFO: renamed from: L */
    public boolean f10316L;

    /* JADX INFO: renamed from: M */
    public boolean f10317M;

    /* JADX INFO: renamed from: N */
    public boolean f10318N;

    /* JADX INFO: renamed from: O */
    public boolean f10319O;

    /* JADX INFO: renamed from: P */
    public boolean f10320P;

    /* JADX INFO: renamed from: Q */
    public int f10321Q;

    /* JADX INFO: renamed from: R */
    public boolean f10322R;

    /* JADX INFO: renamed from: S */
    public C25728g f10323S;

    /* JADX INFO: renamed from: T */
    public AudioDeviceInfo f10324T;

    /* JADX INFO: renamed from: U */
    public int f10325U;

    /* JADX INFO: renamed from: V */
    public boolean f10326V;

    /* JADX INFO: renamed from: W */
    public long f10327W;

    /* JADX INFO: renamed from: X */
    public boolean f10328X;

    /* JADX INFO: renamed from: Y */
    public boolean f10329Y;

    /* JADX INFO: renamed from: Z */
    public long f10330Z;

    /* JADX INFO: renamed from: a */
    public final Context f10331a;

    /* JADX INFO: renamed from: a0 */
    public long f10332a0;

    /* JADX INFO: renamed from: b */
    public final e f10333b;

    /* JADX INFO: renamed from: b0 */
    public Handler f10334b0;

    /* JADX INFO: renamed from: c */
    public final C3159G f10335c;

    /* JADX INFO: renamed from: d */
    public final C3175X f10336d;

    /* JADX INFO: renamed from: e */
    public final C0061p f10337e;

    /* JADX INFO: renamed from: f */
    public final C3174W f10338f;

    /* JADX INFO: renamed from: g */
    public final C6809l0 f10339g;

    /* JADX INFO: renamed from: h */
    public final ArrayDeque<f> f10340h;

    /* JADX INFO: renamed from: i */
    public int f10341i;

    /* JADX INFO: renamed from: j */
    public a f10342j;

    /* JADX INFO: renamed from: k */
    public final g<C3194s> f10343k;

    /* JADX INFO: renamed from: l */
    public final g<C3196u> f10344l;

    /* JADX INFO: renamed from: m */
    public C2478R0 f10345m;

    /* JADX INFO: renamed from: n */
    public C3169Q.a f10346n;

    /* JADX INFO: renamed from: o */
    public d f10347o;

    /* JADX INFO: renamed from: p */
    public d f10348p;

    /* JADX INFO: renamed from: q */
    public C0056k f10349q;

    /* JADX INFO: renamed from: r */
    public InterfaceC3184i f10350r;

    /* JADX INFO: renamed from: s */
    public C3163K f10351s;

    /* JADX INFO: renamed from: t */
    public InterfaceC3183h f10352t;

    /* JADX INFO: renamed from: u */
    public C25727f f10353u;

    /* JADX INFO: renamed from: v */
    public f f10354v;

    /* JADX INFO: renamed from: w */
    public f f10355w;

    /* JADX INFO: renamed from: x */
    public C25704E f10356x;

    /* JADX INFO: renamed from: y */
    public boolean f10357y;

    /* JADX INFO: renamed from: z */
    public long f10358z;

    /* JADX INFO: renamed from: K3.M$a */
    /* JADX INFO: compiled from: MusicApp */
    public final class a implements InterfaceC3183h.a {

        /* JADX INFO: renamed from: a */
        public final InterfaceC3184i.f f10359a;

        public a(InterfaceC3184i.f fVar) {
            this.f10359a = fVar;
        }

        @Override // p216K3.InterfaceC3183h.a
        /* JADX INFO: renamed from: a */
        public final void mo4974a() {
            C3169Q.a aVar;
            InterfaceC9234j.a aVar2;
            C3165M c3165m = C3165M.this;
            if (equals(c3165m.f10342j) && (aVar = c3165m.f10346n) != null && c3165m.f10319O && (aVar2 = C3169Q.this.f14739k0) != null) {
                aVar2.mo12957b();
            }
        }

        @Override // p216K3.InterfaceC3183h.a
        /* JADX INFO: renamed from: b */
        public final void mo4975b() {
            C3165M c3165m = C3165M.this;
            if (equals(c3165m.f10342j) && c3165m.f10317M) {
                c3165m.f10318N = true;
            }
        }

        @Override // p216K3.InterfaceC3183h.a
        /* JADX INFO: renamed from: c */
        public final void mo4976c(final long j10) {
            C3169Q.a aVar;
            C3165M c3165m = C3165M.this;
            if (equals(c3165m.f10342j) && (aVar = c3165m.f10346n) != null) {
                C3169Q c3169q = C3169Q.this;
                c3169q.f10398w1 = true;
                final C3192q c3192q = c3169q.f10387l1;
                Handler handler = c3192q.f10537a;
                if (handler != null) {
                    handler.post(new Runnable() { // from class: K3.k
                        @Override // java.lang.Runnable
                        public final void run() {
                            C3192q c3192q2 = c3192q;
                            c3192q2.getClass();
                            int i10 = C0519d0.f1713a;
                            C9200c.this.f32213s.mo3905o(j10);
                        }
                    });
                }
            }
        }

        @Override // p216K3.InterfaceC3183h.a
        /* JADX INFO: renamed from: d */
        public final void mo4977d() {
            long jM975T;
            C3165M c3165m = C3165M.this;
            if (equals(c3165m.f10342j) && c3165m.f10346n != null) {
                d dVar = c3165m.f10348p;
                int i10 = dVar.f10372d;
                if (i10 != -1) {
                    long j10 = dVar.f10373e.f10499f / i10;
                    InterfaceC3183h interfaceC3183h = c3165m.f10352t;
                    interfaceC3183h.getClass();
                    jM975T = C0519d0.m975T(interfaceC3183h.getSampleRate(), j10);
                } else {
                    jM975T = C16311C.TIME_UNSET;
                }
                final long jElapsedRealtime = SystemClock.elapsedRealtime() - c3165m.f10327W;
                C3169Q.a aVar = c3165m.f10346n;
                final int i11 = c3165m.f10348p.f10373e.f10499f;
                final long jM991e0 = C0519d0.m991e0(jM975T);
                final C3192q c3192q = C3169Q.this.f10387l1;
                Handler handler = c3192q.f10537a;
                if (handler != null) {
                    handler.post(new Runnable() { // from class: K3.j
                        @Override // java.lang.Runnable
                        public final void run() {
                            C3192q c3192q2 = c3192q;
                            c3192q2.getClass();
                            int i12 = C0519d0.f1713a;
                            C9200c.this.f32213s.mo3884C(i11, jM991e0, jElapsedRealtime);
                        }
                    });
                }
            }
        }

        @Override // p216K3.InterfaceC3183h.a
        public final void onReleased() {
            C3165M.f10304c0.getAndDecrement();
            C3169Q.a aVar = C3165M.this.f10346n;
            if (aVar != null) {
                int i10 = this.f10359a.f10494a;
                C0558f c0558f = new C0558f(1);
                C3192q c3192q = C3169Q.this.f10387l1;
                Handler handler = c3192q.f10537a;
                if (handler != null) {
                    handler.post(new RunnableC3187l(c3192q, 0, c0558f));
                }
            }
        }
    }

    /* JADX INFO: renamed from: K3.M$b */
    /* JADX INFO: compiled from: MusicApp */
    public interface b {

        /* JADX INFO: renamed from: a */
        public static final C3166N f10361a = new C3166N();
    }

    /* JADX INFO: renamed from: K3.M$c */
    /* JADX INFO: compiled from: MusicApp */
    public static final class c {

        /* JADX INFO: renamed from: a */
        public final Context f10362a;

        /* JADX INFO: renamed from: b */
        public final C3176a f10363b = C3176a.f10432f;

        /* JADX INFO: renamed from: c */
        public e f10364c;

        /* JADX INFO: renamed from: d */
        public boolean f10365d;

        /* JADX INFO: renamed from: e */
        public C3166N f10366e;

        /* JADX INFO: renamed from: f */
        public C3157E f10367f;

        /* JADX INFO: renamed from: g */
        public C3162J f10368g;

        public c(Context context) {
            this.f10362a = context;
        }
    }

    /* JADX INFO: renamed from: K3.M$d */
    /* JADX INFO: compiled from: MusicApp */
    public static final class d {

        /* JADX INFO: renamed from: a */
        public final C25739r f10369a;

        /* JADX INFO: renamed from: b */
        public final C25739r f10370b;

        /* JADX INFO: renamed from: c */
        public final int f10371c;

        /* JADX INFO: renamed from: d */
        public final int f10372d;

        /* JADX INFO: renamed from: e */
        public final InterfaceC3184i.f f10373e;

        /* JADX INFO: renamed from: f */
        public final C0056k f10374f;

        public d(C25739r c25739r, C25739r c25739r2, int i10, int i11, InterfaceC3184i.f fVar, C0056k c0056k) {
            this.f10369a = c25739r;
            this.f10370b = c25739r2;
            this.f10371c = i10;
            this.f10372d = i11;
            this.f10373e = fVar;
            this.f10374f = c0056k;
        }

        /* JADX INFO: renamed from: a */
        public static boolean m4978a(d dVar) {
            return Objects.equals(dVar.f10369a.f88847o, MimeTypes.AUDIO_RAW);
        }
    }

    /* JADX INFO: renamed from: K3.M$e */
    /* JADX INFO: compiled from: MusicApp */
    public static class e {

        /* JADX INFO: renamed from: a */
        public final InterfaceC0057l[] f10375a;

        /* JADX INFO: renamed from: b */
        public final C3171T f10376b;

        /* JADX INFO: renamed from: c */
        public final C0060o f10377c;

        public e(InterfaceC0057l... interfaceC0057lArr) {
            C3171T c3171t = new C3171T();
            C0060o c0060o = new C0060o();
            c0060o.f211c = 1.0f;
            c0060o.f212d = 1.0f;
            InterfaceC0057l.a aVar = InterfaceC0057l.a.f163e;
            c0060o.f213e = aVar;
            c0060o.f214f = aVar;
            c0060o.f215g = aVar;
            c0060o.f216h = aVar;
            ByteBuffer byteBuffer = InterfaceC0057l.f162a;
            c0060o.f219k = byteBuffer;
            c0060o.f220l = byteBuffer;
            c0060o.f210b = -1;
            InterfaceC0057l[] interfaceC0057lArr2 = new InterfaceC0057l[interfaceC0057lArr.length + 2];
            this.f10375a = interfaceC0057lArr2;
            System.arraycopy(interfaceC0057lArr, 0, interfaceC0057lArr2, 0, interfaceC0057lArr.length);
            this.f10376b = c3171t;
            this.f10377c = c0060o;
            interfaceC0057lArr2[interfaceC0057lArr.length] = c3171t;
            interfaceC0057lArr2[interfaceC0057lArr.length + 1] = c0060o;
        }
    }

    /* JADX INFO: renamed from: K3.M$f */
    /* JADX INFO: compiled from: MusicApp */
    public static final class f {

        /* JADX INFO: renamed from: a */
        public final C25704E f10378a;

        /* JADX INFO: renamed from: b */
        public final long f10379b;

        /* JADX INFO: renamed from: c */
        public final long f10380c;

        /* JADX INFO: renamed from: d */
        public long f10381d;

        public f(C25704E c25704e, long j10, long j11) {
            this.f10378a = c25704e;
            this.f10379b = j10;
            this.f10380c = j11;
        }
    }

    /* JADX INFO: renamed from: K3.M$g */
    /* JADX INFO: compiled from: MusicApp */
    public static final class g<T extends Exception> {

        /* JADX INFO: renamed from: a */
        public T f10382a;

        /* JADX INFO: renamed from: b */
        public long f10383b = C16311C.TIME_UNSET;

        /* JADX INFO: renamed from: c */
        public long f10384c = C16311C.TIME_UNSET;

        /* JADX INFO: Thrown type has an unknown type hierarchy: T extends java.lang.Exception */
        /* JADX INFO: renamed from: a */
        public final void m4979a(T t9) throws Exception {
            long jElapsedRealtime = SystemClock.elapsedRealtime();
            if (this.f10382a == null) {
                this.f10382a = t9;
            }
            if (this.f10383b == C16311C.TIME_UNSET && C3165M.f10304c0.get() <= 0) {
                this.f10383b = 200 + jElapsedRealtime;
            }
            long j10 = this.f10383b;
            if (j10 == C16311C.TIME_UNSET || jElapsedRealtime < j10) {
                this.f10384c = jElapsedRealtime + 50;
                return;
            }
            T t10 = this.f10382a;
            if (t10 != t9) {
                t10.addSuppressed(t9);
            }
            T t11 = this.f10382a;
            this.f10382a = null;
            this.f10383b = C16311C.TIME_UNSET;
            this.f10384c = C16311C.TIME_UNSET;
            throw t11;
        }
    }

    public C3165M(c cVar) {
        int deviceId;
        Context context = cVar.f10362a;
        this.f10331a = context == null ? null : context.getApplicationContext();
        this.f10353u = C25727f.f88664i;
        this.f10333b = cVar.f10364c;
        this.f10341i = 0;
        this.f10350r = cVar.f10367f;
        C3159G c3159g = new C3159G();
        this.f10335c = c3159g;
        C3175X c3175x = new C3175X();
        c3175x.f10428m = C0519d0.f1718f;
        this.f10336d = c3175x;
        this.f10337e = new C0061p();
        this.f10338f = new C3174W();
        this.f10339g = AbstractC6765E.m9120F(c3175x, c3159g);
        this.f10312H = 1.0f;
        this.f10321Q = 0;
        this.f10323S = new C25728g();
        C25704E c25704e = C25704E.f88369d;
        this.f10355w = new f(c25704e, 0L, 0L);
        this.f10356x = c25704e;
        this.f10357y = false;
        this.f10340h = new ArrayDeque<>();
        this.f10343k = new g<>();
        this.f10344l = new g<>();
        int i10 = -1;
        if (Build.VERSION.SDK_INT >= 34 && context != null && (deviceId = context.getDeviceId()) != 0 && deviceId != -1) {
            i10 = deviceId;
        }
        this.f10325U = i10;
    }

    /* JADX WARN: Code duplicated, block: B:49:0x00c4  */
    /* JADX INFO: renamed from: i */
    public static int m4954i(int i10, ByteBuffer byteBuffer) {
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
            return (int) ((C4060K.m6154f(byteBuffer.get(i22), byteBuffer.limit() - i22 > 1 ? byteBuffer.get(i22 + 1) : (byte) 0) * 48000) / 1000000);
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
                    int i23 = C0519d0.f1713a;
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
                                    i14 = C13449BR.showDescription;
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
                    return C16311C.ROLE_FLAG_ENHANCED_DIALOG_INTELLIGIBILITY;
                default:
                    switch (i10) {
                        case 14:
                            int iPosition2 = byteBuffer.position();
                            int iLimit = byteBuffer.limit() - 10;
                            int i26 = iPosition2;
                            while (true) {
                                if (i26 <= iLimit) {
                                    int i27 = C0519d0.f1713a;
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
                            return C8189c.m10712b(new C0495I(bArr, 16)).f28436c;
                        case 18:
                            break;
                        default:
                            throw new IllegalStateException(C1357c.m2282a(i10, "Unexpected audio encoding: "));
                    }
                    break;
            }
            if (((byteBuffer.get(byteBuffer.position() + 5) & 248) >> 3) > 10) {
                return C8188b.f28420a[((byteBuffer.get(byteBuffer.position() + 4) & 192) >> 6) != 3 ? (byteBuffer.get(byteBuffer.position() + 4) & 48) >> 4 : 3] * 256;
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

    /* JADX INFO: renamed from: a */
    public final void m4955a(long j10) {
        C25704E c25704e;
        boolean zM4973t = m4973t();
        boolean z10 = false;
        e eVar = this.f10333b;
        if (zM4973t) {
            c25704e = C25704E.f88369d;
        } else {
            if (this.f10326V || !d.m4978a(this.f10348p)) {
                c25704e = C25704E.f88369d;
            } else {
                int i10 = this.f10348p.f10369a.f88818I;
                c25704e = this.f10356x;
                eVar.getClass();
                float f10 = c25704e.f88372a;
                C0060o c0060o = eVar.f10377c;
                c0060o.getClass();
                C1255m.m2200n(f10 > 0.0f);
                if (c0060o.f211c != f10) {
                    c0060o.f211c = f10;
                    c0060o.f217i = true;
                }
                float f11 = c25704e.f88373b;
                C1255m.m2200n(f11 > 0.0f);
                if (c0060o.f212d != f11) {
                    c0060o.f212d = f11;
                    c0060o.f217i = true;
                }
            }
            this.f10356x = c25704e;
        }
        C25704E c25704e2 = c25704e;
        if (!this.f10326V && d.m4978a(this.f10348p)) {
            int i11 = this.f10348p.f10369a.f88818I;
            z10 = this.f10357y;
            eVar.f10376b.f10414o = z10;
        }
        this.f10357y = z10;
        this.f10340h.add(new f(c25704e2, Math.max(0L, j10), C0519d0.m975T(this.f10348p.f10373e.f10495b, m4963j())));
        C0056k c0056k = this.f10348p.f10374f;
        this.f10349q = c0056k;
        c0056k.m143b();
        C3169Q.a aVar = this.f10346n;
        if (aVar != null) {
            final boolean z11 = this.f10357y;
            final C3192q c3192q = C3169Q.this.f10387l1;
            Handler handler = c3192q.f10537a;
            if (handler != null) {
                handler.post(new Runnable() { // from class: K3.p
                    @Override // java.lang.Runnable
                    public final void run() {
                        C3192q c3192q2 = c3192q;
                        c3192q2.getClass();
                        int i12 = C0519d0.f1713a;
                        C9200c c9200c = C9200c.this;
                        boolean z12 = c9200c.f32183c0;
                        final boolean z13 = z11;
                        if (z12 == z13) {
                            return;
                        }
                        c9200c.f32183c0 = z13;
                        c9200c.f32202m.m1055f(23, new C0549w.a() { // from class: I3.O
                            @Override // p047C3.C0549w.a
                            public final void invoke(Object obj) {
                                ((InterfaceC25705F.c) obj).onSkipSilenceEnabledChanged(z13);
                            }
                        });
                    }
                });
            }
        }
    }

    /* JADX INFO: renamed from: b */
    public final InterfaceC3183h m4956b(InterfaceC3184i.f fVar) throws C3194s {
        try {
            return this.f10350r.mo4939c(fVar);
        } catch (InterfaceC3184i.d e10) {
            int i10 = fVar.f10495b;
            C25739r c25739r = this.f10348p.f10369a;
            C3194s c3194s = new C3194s(i10, fVar.f10496c, fVar.f10494a, fVar.f10499f, c25739r, fVar.f10498e, e10);
            C3169Q.a aVar = this.f10346n;
            if (aVar == null) {
                throw c3194s;
            }
            aVar.m5008a(c3194s);
            throw c3194s;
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
    /* JADX INFO: renamed from: c */
    public final void m4957c(C25739r c25739r, int[] iArr) throws C3193r {
        C0056k c0056k;
        C25739r c25739r2;
        int i10;
        int iM1005s;
        if (this.f10351s == null && this.f10331a != null) {
            ?? r10 = new InterfaceC3184i.e() { // from class: K3.K
                @Override // p216K3.InterfaceC3184i.e
                /* JADX INFO: renamed from: a */
                public final void mo4953a() {
                    InterfaceC9235k.a aVar;
                    C3169Q.a aVar2 = this.f10301a.f10346n;
                    if (aVar2 != null) {
                        C3169Q c3169q = C3169Q.this;
                        synchronized (c3169q.f32115a) {
                            aVar = c3169q.f32114T;
                        }
                        if (aVar != null) {
                            C6597n c6597n = (C6597n) aVar;
                            synchronized (c6597n.f22212c) {
                                c6597n.f22215f.getClass();
                            }
                        }
                    }
                }
            };
            this.f10351s = r10;
            this.f10350r.mo4938b(r10);
        }
        if (MimeTypes.AUDIO_RAW.equals(c25739r.f88847o)) {
            int i11 = c25739r.f88818I;
            C1255m.m2200n(C0519d0.m964I(i11));
            int iM1005s2 = C0519d0.m1005s(i11);
            int i12 = c25739r.f88816G;
            int i13 = iM1005s2 * i12;
            AbstractC6765E.a aVar = new AbstractC6765E.a();
            aVar.m9113e(this.f10339g);
            aVar.m9111c(this.f10337e);
            aVar.m9112d(this.f10333b.f10375a);
            c0056k = new C0056k(aVar.m9128g());
            if (c0056k.equals(this.f10349q)) {
                c0056k = this.f10349q;
            }
            int i14 = c25739r.f88819J;
            C3175X c3175x = this.f10336d;
            c3175x.f10424i = i14;
            c3175x.f10425j = c25739r.f88820K;
            this.f10335c.f10297i = iArr;
            try {
                InterfaceC0057l.a aVarM142a = c0056k.m142a(new InterfaceC0057l.a(c25739r.f88817H, i12, i11));
                C25739r.a aVarM32155a = c25739r.m32155a();
                int i15 = aVarM142a.f166c;
                aVarM32155a.f88866H = i15;
                aVarM32155a.f88865G = aVarM142a.f164a;
                int i16 = aVarM142a.f165b;
                aVarM32155a.f88864F = i16;
                C25739r c25739r3 = new C25739r(aVarM32155a);
                iM1005s = C0519d0.m1005s(i15) * i16;
                i10 = i13;
                c25739r2 = c25739r3;
            } catch (InterfaceC0057l.c e10) {
                throw new C3193r(e10, c25739r);
            }
        } else {
            c0056k = new C0056k(C6809l0.f23112e);
            c25739r2 = c25739r;
            i10 = -1;
            iM1005s = -1;
        }
        C0056k c0056k2 = c0056k;
        InterfaceC3184i.b bVarM4961g = m4961g(c25739r2);
        try {
            InterfaceC3184i.f fVarMo4940d = this.f10350r.mo4940d(bVarM4961g);
            int i17 = fVarMo4940d.f10494a;
            C25739r c25739r4 = bVarM4961g.f10470a;
            boolean z10 = fVarMo4940d.f10498e;
            if (i17 == 0) {
                throw new C3193r("Invalid output encoding (isOffload=" + z10 + ")", c25739r4);
            }
            if (fVarMo4940d.f10496c == 0) {
                throw new C3193r("Invalid output channel config (isOffload=" + z10 + ")", c25739r4);
            }
            this.f10328X = false;
            d dVar = new d(c25739r, c25739r2, i10, iM1005s, fVarMo4940d, c0056k2);
            if (m4967n()) {
                this.f10347o = dVar;
            } else {
                this.f10348p = dVar;
            }
        } catch (InterfaceC3184i.a e11) {
            throw new C3193r(e11, c25739r);
        }
    }

    /* JADX WARN: Code duplicated, block: B:56:0x00cb  */
    /* JADX INFO: renamed from: d */
    public final void m4958d(long j10) throws Exception {
        C3169Q.a aVar;
        InterfaceC9234j.a aVar2;
        if (this.f10315K == null) {
            return;
        }
        g<C3196u> gVar = this.f10344l;
        if (gVar.f10382a != 0 && (f10304c0.get() > 0 || SystemClock.elapsedRealtime() < gVar.f10384c)) {
            return;
        }
        int iRemaining = this.f10315K.remaining();
        boolean z10 = true;
        try {
            boolean zMo5034h = this.f10352t.mo5034h(j10, this.f10314J, this.f10315K);
            this.f10327W = SystemClock.elapsedRealtime();
            gVar.f10382a = null;
            gVar.f10383b = C16311C.TIME_UNSET;
            gVar.f10384c = C16311C.TIME_UNSET;
            if (this.f10352t.mo5033g()) {
                if (this.f10307C > 0) {
                    this.f10329Y = false;
                }
                if (this.f10319O && (aVar = this.f10346n) != null && !zMo5034h && !this.f10329Y && (aVar2 = C3169Q.this.f14739k0) != null) {
                    aVar2.mo12956a();
                }
            }
            if (d.m4978a(this.f10348p)) {
                this.f10306B += (long) (iRemaining - this.f10315K.remaining());
            }
            if (zMo5034h) {
                if (!d.m4978a(this.f10348p)) {
                    C1255m.m2211y(this.f10315K == this.f10313I);
                    this.f10307C = (((long) this.f10308D) * ((long) this.f10314J)) + this.f10307C;
                }
                this.f10315K = null;
            }
        } catch (InterfaceC3183h.b e10) {
            boolean z11 = e10.f10469b;
            if (!z11) {
                z10 = false;
            } else if (m4963j() <= 0) {
                if (!this.f10352t.mo5033g()) {
                    z10 = false;
                } else if (this.f10348p.f10373e.f10498e) {
                    this.f10328X = true;
                }
            }
            C3196u c3196u = new C3196u(e10.f10468a, this.f10348p.f10369a, z10);
            C3169Q.a aVar3 = this.f10346n;
            if (aVar3 != null) {
                aVar3.m5008a(c3196u);
            }
            if (z11) {
                throw c3196u;
            }
            gVar.m4979a(c3196u);
        }
    }

    /* JADX WARN: Code duplicated, block: B:19:0x0043 A[RETURN] */
    /* JADX WARN: Code duplicated, block: B:20:0x0044 A[RETURN] */
    /* JADX INFO: renamed from: e */
    public final boolean m4959e() throws Exception {
        ByteBuffer byteBuffer;
        if (!this.f10349q.m146e()) {
            m4958d(Long.MIN_VALUE);
            if (this.f10315K == null) {
                return true;
            }
            return false;
        }
        C0056k c0056k = this.f10349q;
        if (c0056k.m146e() && !c0056k.f161d) {
            c0056k.f161d = true;
            ((InterfaceC0057l) c0056k.f159b.get(0)).queueEndOfStream();
        }
        m4969p(Long.MIN_VALUE);
        if (!this.f10349q.m145d() || ((byteBuffer = this.f10315K) != null && byteBuffer.hasRemaining())) {
            return false;
        }
        return true;
    }

    /* JADX INFO: renamed from: f */
    public final void m4960f() {
        if (m4967n()) {
            this.f10358z = 0L;
            this.f10305A = 0L;
            this.f10306B = 0L;
            this.f10307C = 0L;
            this.f10329Y = false;
            this.f10308D = 0;
            this.f10355w = new f(this.f10356x, 0L, 0L);
            this.f10311G = 0L;
            this.f10354v = null;
            this.f10340h.clear();
            this.f10313I = null;
            this.f10314J = 0;
            this.f10315K = null;
            this.f10317M = false;
            this.f10316L = false;
            this.f10318N = false;
            this.f10336d.f10430o = 0L;
            C0056k c0056k = this.f10348p.f10374f;
            this.f10349q = c0056k;
            c0056k.m143b();
            this.f10342j = null;
            d dVar = this.f10347o;
            if (dVar != null) {
                this.f10348p = dVar;
                this.f10347o = null;
            }
            f10304c0.incrementAndGet();
            this.f10352t.release();
            this.f10352t = null;
        }
        g<C3196u> gVar = this.f10344l;
        gVar.f10382a = null;
        gVar.f10383b = C16311C.TIME_UNSET;
        gVar.f10384c = C16311C.TIME_UNSET;
        g<C3194s> gVar2 = this.f10343k;
        gVar2.f10382a = null;
        gVar2.f10383b = C16311C.TIME_UNSET;
        gVar2.f10384c = C16311C.TIME_UNSET;
        this.f10330Z = 0L;
        this.f10332a0 = 0L;
        Handler handler = this.f10334b0;
        if (handler != null) {
            handler.removeCallbacksAndMessages(null);
        }
    }

    /* JADX INFO: renamed from: g */
    public final InterfaceC3184i.b m4961g(C25739r c25739r) {
        InterfaceC3184i.b.a aVar = new InterfaceC3184i.b.a(c25739r);
        aVar.f10479b = this.f10353u;
        aVar.f10481d = this.f10341i != 0;
        aVar.f10480c = this.f10324T;
        aVar.f10482e = this.f10321Q;
        aVar.f10484g = this.f10326V;
        aVar.f10485h = -1;
        aVar.f10483f = this.f10325U;
        return new InterfaceC3184i.b(aVar);
    }

    /* JADX INFO: renamed from: h */
    public final int m4962h(C25739r c25739r) {
        boolean z10;
        if (!C0519d0.m964I(c25739r.f88818I) || c25739r.f88818I == 2) {
            z10 = false;
        } else {
            C25739r.a aVarM32155a = c25739r.m32155a();
            aVarM32155a.f88866H = 2;
            c25739r = new C25739r(aVarM32155a);
            z10 = true;
        }
        int i10 = this.f10350r.mo4937a(m4961g(c25739r)).f10489d;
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

    /* JADX INFO: renamed from: j */
    public final long m4963j() {
        if (!d.m4978a(this.f10348p)) {
            return this.f10307C;
        }
        long j10 = this.f10306B;
        long j11 = this.f10348p.f10372d;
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
    /* JADX INFO: renamed from: k */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final boolean m4964k(long j10, int i10, ByteBuffer byteBuffer) throws Exception {
        boolean zM4967n;
        g<C3194s> gVar;
        boolean z10;
        d dVar;
        long j11;
        long jM975T;
        C3169Q.a aVar;
        C3169Q.a aVar2;
        InterfaceC3183h interfaceC3183h;
        ByteBuffer byteBuffer2 = this.f10313I;
        C1255m.m2200n(byteBuffer2 == null || byteBuffer == byteBuffer2);
        if (this.f10347o == null) {
            zM4967n = m4967n();
            gVar = this.f10343k;
            if (zM4967n) {
                gVar.f10382a = null;
                gVar.f10383b = C16311C.TIME_UNSET;
                gVar.f10384c = C16311C.TIME_UNSET;
                if (this.f10310F) {
                    this.f10311G = Math.max(0L, j10);
                    this.f10309E = false;
                    this.f10310F = false;
                    if (m4973t()) {
                        this.f10352t.mo5028b(this.f10356x);
                        this.f10356x = this.f10352t.getPlaybackParameters();
                    }
                    m4955a(j10);
                    if (this.f10319O) {
                        m4968o();
                    }
                }
                if (this.f10313I != null) {
                    if (byteBuffer.order() == ByteOrder.LITTLE_ENDIAN) {
                        z10 = true;
                    } else {
                        z10 = false;
                    }
                    C1255m.m2200n(z10);
                    if (byteBuffer.hasRemaining()) {
                        if (!d.m4978a(this.f10348p)) {
                            int iM4954i = m4954i(this.f10348p.f10373e.f10494a, byteBuffer);
                            this.f10308D = iM4954i;
                        }
                        if (this.f10354v == null) {
                            long j12 = this.f10311G;
                            dVar = this.f10348p;
                            if (d.m4978a(dVar)) {
                                j11 = this.f10358z / ((long) this.f10348p.f10371c);
                            } else {
                                j11 = this.f10305A;
                            }
                            jM975T = C0519d0.m975T(dVar.f10369a.f88817H, j11 - this.f10336d.f10430o) + j12;
                            if (!this.f10309E) {
                                aVar2 = this.f10346n;
                                if (aVar2 != null) {
                                    StringBuilder sbM3021g = C1787a.m3021g(jM975T, "Unexpected audio track timestamp discontinuity: expected ", ", got ");
                                    sbM3021g.append(j10);
                                    aVar2.m5008a(new C3195t(sbM3021g.toString()));
                                }
                                this.f10309E = true;
                            }
                            if (this.f10309E) {
                                if (m4959e()) {
                                    long j13 = j10 - jM975T;
                                    this.f10311G += j13;
                                    this.f10309E = false;
                                    m4955a(j10);
                                    aVar = this.f10346n;
                                    if (aVar != null) {
                                        C3169Q.this.f10395t1 = true;
                                    }
                                }
                            }
                            if (d.m4978a(this.f10348p)) {
                                this.f10358z += (long) byteBuffer.remaining();
                            } else {
                                this.f10305A = (((long) this.f10308D) * ((long) i10)) + this.f10305A;
                            }
                            this.f10313I = byteBuffer;
                            this.f10314J = i10;
                            m4969p(j10);
                            if (!this.f10313I.hasRemaining()) {
                                this.f10313I = null;
                                this.f10314J = 0;
                                return true;
                            }
                            if (this.f10352t.mo5029c()) {
                                C0550x.m1062g("Resetting stalled audio output");
                                m4960f();
                                return true;
                            }
                        } else if (m4959e()) {
                            m4955a(j10);
                            this.f10354v = null;
                            long j14 = this.f10311G;
                            dVar = this.f10348p;
                            if (d.m4978a(dVar)) {
                                j11 = this.f10358z / ((long) this.f10348p.f10371c);
                            } else {
                                j11 = this.f10305A;
                            }
                            jM975T = C0519d0.m975T(dVar.f10369a.f88817H, j11 - this.f10336d.f10430o) + j14;
                            if (!this.f10309E) {
                                aVar2 = this.f10346n;
                                if (aVar2 != null) {
                                    StringBuilder sbM3021g2 = C1787a.m3021g(jM975T, "Unexpected audio track timestamp discontinuity: expected ", ", got ");
                                    sbM3021g2.append(j10);
                                    aVar2.m5008a(new C3195t(sbM3021g2.toString()));
                                }
                                this.f10309E = true;
                            }
                            if (this.f10309E) {
                                if (m4959e()) {
                                    long j15 = j10 - jM975T;
                                    this.f10311G += j15;
                                    this.f10309E = false;
                                    m4955a(j10);
                                    aVar = this.f10346n;
                                    if (aVar != null) {
                                        C3169Q.this.f10395t1 = true;
                                    }
                                }
                            }
                            if (d.m4978a(this.f10348p)) {
                                this.f10358z += (long) byteBuffer.remaining();
                            } else {
                                this.f10305A = (((long) this.f10308D) * ((long) i10)) + this.f10305A;
                            }
                            this.f10313I = byteBuffer;
                            this.f10314J = i10;
                            m4969p(j10);
                            if (!this.f10313I.hasRemaining()) {
                                this.f10313I = null;
                                this.f10314J = 0;
                                return true;
                            }
                            if (this.f10352t.mo5029c()) {
                                C0550x.m1062g("Resetting stalled audio output");
                                m4960f();
                                return true;
                            }
                        }
                    }
                    return true;
                }
                m4969p(j10);
                if (!this.f10313I.hasRemaining()) {
                    this.f10313I = null;
                    this.f10314J = 0;
                    return true;
                }
                if (this.f10352t.mo5029c()) {
                    C0550x.m1062g("Resetting stalled audio output");
                    m4960f();
                    return true;
                }
            } else {
                try {
                    if (m4966m()) {
                        gVar.f10382a = null;
                        gVar.f10383b = C16311C.TIME_UNSET;
                        gVar.f10384c = C16311C.TIME_UNSET;
                        if (this.f10310F) {
                            this.f10311G = Math.max(0L, j10);
                            this.f10309E = false;
                            this.f10310F = false;
                            if (m4973t() && m4967n()) {
                                this.f10352t.mo5028b(this.f10356x);
                                this.f10356x = this.f10352t.getPlaybackParameters();
                            }
                            m4955a(j10);
                            if (this.f10319O) {
                                m4968o();
                            }
                        }
                        if (this.f10313I != null) {
                            if (byteBuffer.order() == ByteOrder.LITTLE_ENDIAN) {
                                z10 = true;
                            } else {
                                z10 = false;
                            }
                            C1255m.m2200n(z10);
                            if (byteBuffer.hasRemaining()) {
                                if (!d.m4978a(this.f10348p) && this.f10308D == 0) {
                                    int iM4954i2 = m4954i(this.f10348p.f10373e.f10494a, byteBuffer);
                                    this.f10308D = iM4954i2;
                                }
                                if (this.f10354v == null) {
                                    long j16 = this.f10311G;
                                    dVar = this.f10348p;
                                    if (d.m4978a(dVar)) {
                                        j11 = this.f10358z / ((long) this.f10348p.f10371c);
                                    } else {
                                        j11 = this.f10305A;
                                    }
                                    jM975T = C0519d0.m975T(dVar.f10369a.f88817H, j11 - this.f10336d.f10430o) + j16;
                                    if (!this.f10309E && Math.abs(jM975T - j10) > 200000) {
                                        aVar2 = this.f10346n;
                                        if (aVar2 != null) {
                                            StringBuilder sbM3021g3 = C1787a.m3021g(jM975T, "Unexpected audio track timestamp discontinuity: expected ", ", got ");
                                            sbM3021g3.append(j10);
                                            aVar2.m5008a(new C3195t(sbM3021g3.toString()));
                                        }
                                        this.f10309E = true;
                                    }
                                    if (this.f10309E) {
                                        if (m4959e()) {
                                            long j17 = j10 - jM975T;
                                            this.f10311G += j17;
                                            this.f10309E = false;
                                            m4955a(j10);
                                            aVar = this.f10346n;
                                            if (aVar != null && j17 != 0) {
                                                C3169Q.this.f10395t1 = true;
                                            }
                                        }
                                    }
                                    if (d.m4978a(this.f10348p)) {
                                        this.f10358z += (long) byteBuffer.remaining();
                                    } else {
                                        this.f10305A = (((long) this.f10308D) * ((long) i10)) + this.f10305A;
                                    }
                                    this.f10313I = byteBuffer;
                                    this.f10314J = i10;
                                    m4969p(j10);
                                    if (!this.f10313I.hasRemaining()) {
                                        this.f10313I = null;
                                        this.f10314J = 0;
                                        return true;
                                    }
                                    if (this.f10352t.mo5029c()) {
                                        C0550x.m1062g("Resetting stalled audio output");
                                        m4960f();
                                        return true;
                                    }
                                } else if (m4959e()) {
                                    m4955a(j10);
                                    this.f10354v = null;
                                    long j18 = this.f10311G;
                                    dVar = this.f10348p;
                                    if (d.m4978a(dVar)) {
                                        j11 = this.f10358z / ((long) this.f10348p.f10371c);
                                    } else {
                                        j11 = this.f10305A;
                                    }
                                    jM975T = C0519d0.m975T(dVar.f10369a.f88817H, j11 - this.f10336d.f10430o) + j18;
                                    if (!this.f10309E) {
                                        aVar2 = this.f10346n;
                                        if (aVar2 != null) {
                                            StringBuilder sbM3021g4 = C1787a.m3021g(jM975T, "Unexpected audio track timestamp discontinuity: expected ", ", got ");
                                            sbM3021g4.append(j10);
                                            aVar2.m5008a(new C3195t(sbM3021g4.toString()));
                                        }
                                        this.f10309E = true;
                                    }
                                    if (this.f10309E) {
                                        if (m4959e()) {
                                            long j19 = j10 - jM975T;
                                            this.f10311G += j19;
                                            this.f10309E = false;
                                            m4955a(j10);
                                            aVar = this.f10346n;
                                            if (aVar != null) {
                                                C3169Q.this.f10395t1 = true;
                                            }
                                        }
                                    }
                                    if (d.m4978a(this.f10348p)) {
                                        this.f10358z += (long) byteBuffer.remaining();
                                    } else {
                                        this.f10305A = (((long) this.f10308D) * ((long) i10)) + this.f10305A;
                                    }
                                    this.f10313I = byteBuffer;
                                    this.f10314J = i10;
                                    m4969p(j10);
                                    if (!this.f10313I.hasRemaining()) {
                                        this.f10313I = null;
                                        this.f10314J = 0;
                                        return true;
                                    }
                                    if (this.f10352t.mo5029c()) {
                                        C0550x.m1062g("Resetting stalled audio output");
                                        m4960f();
                                        return true;
                                    }
                                }
                            }
                            return true;
                        }
                        m4969p(j10);
                        if (!this.f10313I.hasRemaining()) {
                            this.f10313I = null;
                            this.f10314J = 0;
                            return true;
                        }
                        if (this.f10352t.mo5029c()) {
                            C0550x.m1062g("Resetting stalled audio output");
                            m4960f();
                            return true;
                        }
                    }
                } catch (C3194s e10) {
                    if (e10.f10540a) {
                        throw e10;
                    }
                    gVar.m4979a(e10);
                    return false;
                }
            }
        } else if (m4959e()) {
            if (this.f10352t != null) {
                InterfaceC3184i.f fVar = this.f10348p.f10373e;
                m4961g(this.f10347o.f10370b);
                if (this.f10347o.f10373e.equals(fVar)) {
                    this.f10348p = this.f10347o;
                    this.f10347o = null;
                    interfaceC3183h = this.f10352t;
                    if (interfaceC3183h != null && interfaceC3183h.mo5033g() && this.f10348p.f10373e.f10504k) {
                        this.f10352t.mo5030d();
                        InterfaceC3183h interfaceC3183h2 = this.f10352t;
                        C25739r c25739r = this.f10348p.f10369a;
                        interfaceC3183h2.mo5032f(c25739r.f88819J, c25739r.f88820K);
                        this.f10329Y = true;
                    }
                } else {
                    if (!this.f10317M) {
                        this.f10317M = true;
                        if (this.f10352t.mo5033g()) {
                            this.f10318N = false;
                        }
                        this.f10352t.stop();
                    }
                    if (!m4965l()) {
                        m4960f();
                    }
                }
                m4955a(j10);
                zM4967n = m4967n();
                gVar = this.f10343k;
                if (zM4967n) {
                    gVar.f10382a = null;
                    gVar.f10383b = C16311C.TIME_UNSET;
                    gVar.f10384c = C16311C.TIME_UNSET;
                    if (this.f10310F) {
                        this.f10311G = Math.max(0L, j10);
                        this.f10309E = false;
                        this.f10310F = false;
                        if (m4973t()) {
                            this.f10352t.mo5028b(this.f10356x);
                            this.f10356x = this.f10352t.getPlaybackParameters();
                        }
                        m4955a(j10);
                        if (this.f10319O) {
                            m4968o();
                        }
                    }
                    if (this.f10313I != null) {
                        if (byteBuffer.order() == ByteOrder.LITTLE_ENDIAN) {
                            z10 = true;
                        } else {
                            z10 = false;
                        }
                        C1255m.m2200n(z10);
                        if (byteBuffer.hasRemaining()) {
                            if (!d.m4978a(this.f10348p)) {
                                int iM4954i3 = m4954i(this.f10348p.f10373e.f10494a, byteBuffer);
                                this.f10308D = iM4954i3;
                            }
                            if (this.f10354v == null) {
                                long j110 = this.f10311G;
                                dVar = this.f10348p;
                                if (d.m4978a(dVar)) {
                                    j11 = this.f10358z / ((long) this.f10348p.f10371c);
                                } else {
                                    j11 = this.f10305A;
                                }
                                jM975T = C0519d0.m975T(dVar.f10369a.f88817H, j11 - this.f10336d.f10430o) + j110;
                                if (!this.f10309E) {
                                    aVar2 = this.f10346n;
                                    if (aVar2 != null) {
                                        StringBuilder sbM3021g5 = C1787a.m3021g(jM975T, "Unexpected audio track timestamp discontinuity: expected ", ", got ");
                                        sbM3021g5.append(j10);
                                        aVar2.m5008a(new C3195t(sbM3021g5.toString()));
                                    }
                                    this.f10309E = true;
                                }
                                if (this.f10309E) {
                                    if (m4959e()) {
                                        long j111 = j10 - jM975T;
                                        this.f10311G += j111;
                                        this.f10309E = false;
                                        m4955a(j10);
                                        aVar = this.f10346n;
                                        if (aVar != null) {
                                            C3169Q.this.f10395t1 = true;
                                        }
                                    }
                                }
                                if (d.m4978a(this.f10348p)) {
                                    this.f10358z += (long) byteBuffer.remaining();
                                } else {
                                    this.f10305A = (((long) this.f10308D) * ((long) i10)) + this.f10305A;
                                }
                                this.f10313I = byteBuffer;
                                this.f10314J = i10;
                                m4969p(j10);
                                if (!this.f10313I.hasRemaining()) {
                                    this.f10313I = null;
                                    this.f10314J = 0;
                                    return true;
                                }
                                if (this.f10352t.mo5029c()) {
                                    C0550x.m1062g("Resetting stalled audio output");
                                    m4960f();
                                    return true;
                                }
                            } else if (m4959e()) {
                                m4955a(j10);
                                this.f10354v = null;
                                long j112 = this.f10311G;
                                dVar = this.f10348p;
                                if (d.m4978a(dVar)) {
                                    j11 = this.f10358z / ((long) this.f10348p.f10371c);
                                } else {
                                    j11 = this.f10305A;
                                }
                                jM975T = C0519d0.m975T(dVar.f10369a.f88817H, j11 - this.f10336d.f10430o) + j112;
                                if (!this.f10309E) {
                                    aVar2 = this.f10346n;
                                    if (aVar2 != null) {
                                        StringBuilder sbM3021g6 = C1787a.m3021g(jM975T, "Unexpected audio track timestamp discontinuity: expected ", ", got ");
                                        sbM3021g6.append(j10);
                                        aVar2.m5008a(new C3195t(sbM3021g6.toString()));
                                    }
                                    this.f10309E = true;
                                }
                                if (this.f10309E) {
                                    if (m4959e()) {
                                        long j113 = j10 - jM975T;
                                        this.f10311G += j113;
                                        this.f10309E = false;
                                        m4955a(j10);
                                        aVar = this.f10346n;
                                        if (aVar != null) {
                                            C3169Q.this.f10395t1 = true;
                                        }
                                    }
                                }
                                if (d.m4978a(this.f10348p)) {
                                    this.f10358z += (long) byteBuffer.remaining();
                                } else {
                                    this.f10305A = (((long) this.f10308D) * ((long) i10)) + this.f10305A;
                                }
                                this.f10313I = byteBuffer;
                                this.f10314J = i10;
                                m4969p(j10);
                                if (!this.f10313I.hasRemaining()) {
                                    this.f10313I = null;
                                    this.f10314J = 0;
                                    return true;
                                }
                                if (this.f10352t.mo5029c()) {
                                    C0550x.m1062g("Resetting stalled audio output");
                                    m4960f();
                                    return true;
                                }
                            }
                        }
                        return true;
                    }
                    m4969p(j10);
                    if (!this.f10313I.hasRemaining()) {
                        this.f10313I = null;
                        this.f10314J = 0;
                        return true;
                    }
                    if (this.f10352t.mo5029c()) {
                        C0550x.m1062g("Resetting stalled audio output");
                        m4960f();
                        return true;
                    }
                } else if (m4966m()) {
                    gVar.f10382a = null;
                    gVar.f10383b = C16311C.TIME_UNSET;
                    gVar.f10384c = C16311C.TIME_UNSET;
                    if (this.f10310F) {
                        this.f10311G = Math.max(0L, j10);
                        this.f10309E = false;
                        this.f10310F = false;
                        if (m4973t()) {
                            this.f10352t.mo5028b(this.f10356x);
                            this.f10356x = this.f10352t.getPlaybackParameters();
                        }
                        m4955a(j10);
                        if (this.f10319O) {
                            m4968o();
                        }
                    }
                    if (this.f10313I != null) {
                        if (byteBuffer.order() == ByteOrder.LITTLE_ENDIAN) {
                            z10 = true;
                        } else {
                            z10 = false;
                        }
                        C1255m.m2200n(z10);
                        if (byteBuffer.hasRemaining()) {
                            if (!d.m4978a(this.f10348p)) {
                                int iM4954i4 = m4954i(this.f10348p.f10373e.f10494a, byteBuffer);
                                this.f10308D = iM4954i4;
                            }
                            if (this.f10354v == null) {
                                long j114 = this.f10311G;
                                dVar = this.f10348p;
                                if (d.m4978a(dVar)) {
                                    j11 = this.f10358z / ((long) this.f10348p.f10371c);
                                } else {
                                    j11 = this.f10305A;
                                }
                                jM975T = C0519d0.m975T(dVar.f10369a.f88817H, j11 - this.f10336d.f10430o) + j114;
                                if (!this.f10309E) {
                                    aVar2 = this.f10346n;
                                    if (aVar2 != null) {
                                        StringBuilder sbM3021g7 = C1787a.m3021g(jM975T, "Unexpected audio track timestamp discontinuity: expected ", ", got ");
                                        sbM3021g7.append(j10);
                                        aVar2.m5008a(new C3195t(sbM3021g7.toString()));
                                    }
                                    this.f10309E = true;
                                }
                                if (this.f10309E) {
                                    if (m4959e()) {
                                        long j115 = j10 - jM975T;
                                        this.f10311G += j115;
                                        this.f10309E = false;
                                        m4955a(j10);
                                        aVar = this.f10346n;
                                        if (aVar != null) {
                                            C3169Q.this.f10395t1 = true;
                                        }
                                    }
                                }
                                if (d.m4978a(this.f10348p)) {
                                    this.f10358z += (long) byteBuffer.remaining();
                                } else {
                                    this.f10305A = (((long) this.f10308D) * ((long) i10)) + this.f10305A;
                                }
                                this.f10313I = byteBuffer;
                                this.f10314J = i10;
                                m4969p(j10);
                                if (!this.f10313I.hasRemaining()) {
                                    this.f10313I = null;
                                    this.f10314J = 0;
                                    return true;
                                }
                                if (this.f10352t.mo5029c()) {
                                    C0550x.m1062g("Resetting stalled audio output");
                                    m4960f();
                                    return true;
                                }
                            } else if (m4959e()) {
                                m4955a(j10);
                                this.f10354v = null;
                                long j116 = this.f10311G;
                                dVar = this.f10348p;
                                if (d.m4978a(dVar)) {
                                    j11 = this.f10358z / ((long) this.f10348p.f10371c);
                                } else {
                                    j11 = this.f10305A;
                                }
                                jM975T = C0519d0.m975T(dVar.f10369a.f88817H, j11 - this.f10336d.f10430o) + j116;
                                if (!this.f10309E) {
                                    aVar2 = this.f10346n;
                                    if (aVar2 != null) {
                                        StringBuilder sbM3021g8 = C1787a.m3021g(jM975T, "Unexpected audio track timestamp discontinuity: expected ", ", got ");
                                        sbM3021g8.append(j10);
                                        aVar2.m5008a(new C3195t(sbM3021g8.toString()));
                                    }
                                    this.f10309E = true;
                                }
                                if (this.f10309E) {
                                    if (m4959e()) {
                                        long j117 = j10 - jM975T;
                                        this.f10311G += j117;
                                        this.f10309E = false;
                                        m4955a(j10);
                                        aVar = this.f10346n;
                                        if (aVar != null) {
                                            C3169Q.this.f10395t1 = true;
                                        }
                                    }
                                }
                                if (d.m4978a(this.f10348p)) {
                                    this.f10358z += (long) byteBuffer.remaining();
                                } else {
                                    this.f10305A = (((long) this.f10308D) * ((long) i10)) + this.f10305A;
                                }
                                this.f10313I = byteBuffer;
                                this.f10314J = i10;
                                m4969p(j10);
                                if (!this.f10313I.hasRemaining()) {
                                    this.f10313I = null;
                                    this.f10314J = 0;
                                    return true;
                                }
                                if (this.f10352t.mo5029c()) {
                                    C0550x.m1062g("Resetting stalled audio output");
                                    m4960f();
                                    return true;
                                }
                            }
                        }
                        return true;
                    }
                    m4969p(j10);
                    if (!this.f10313I.hasRemaining()) {
                        this.f10313I = null;
                        this.f10314J = 0;
                        return true;
                    }
                    if (this.f10352t.mo5029c()) {
                        C0550x.m1062g("Resetting stalled audio output");
                        m4960f();
                        return true;
                    }
                }
            } else {
                this.f10348p = this.f10347o;
                this.f10347o = null;
                interfaceC3183h = this.f10352t;
                if (interfaceC3183h != null) {
                    this.f10352t.mo5030d();
                    InterfaceC3183h interfaceC3183h3 = this.f10352t;
                    C25739r c25739r2 = this.f10348p.f10369a;
                    interfaceC3183h3.mo5032f(c25739r2.f88819J, c25739r2.f88820K);
                    this.f10329Y = true;
                }
                m4955a(j10);
                zM4967n = m4967n();
                gVar = this.f10343k;
                if (zM4967n) {
                    gVar.f10382a = null;
                    gVar.f10383b = C16311C.TIME_UNSET;
                    gVar.f10384c = C16311C.TIME_UNSET;
                    if (this.f10310F) {
                        this.f10311G = Math.max(0L, j10);
                        this.f10309E = false;
                        this.f10310F = false;
                        if (m4973t()) {
                            this.f10352t.mo5028b(this.f10356x);
                            this.f10356x = this.f10352t.getPlaybackParameters();
                        }
                        m4955a(j10);
                        if (this.f10319O) {
                            m4968o();
                        }
                    }
                    if (this.f10313I != null) {
                        if (byteBuffer.order() == ByteOrder.LITTLE_ENDIAN) {
                            z10 = true;
                        } else {
                            z10 = false;
                        }
                        C1255m.m2200n(z10);
                        if (byteBuffer.hasRemaining()) {
                            if (!d.m4978a(this.f10348p)) {
                                int iM4954i5 = m4954i(this.f10348p.f10373e.f10494a, byteBuffer);
                                this.f10308D = iM4954i5;
                            }
                            if (this.f10354v == null) {
                                long j118 = this.f10311G;
                                dVar = this.f10348p;
                                if (d.m4978a(dVar)) {
                                    j11 = this.f10358z / ((long) this.f10348p.f10371c);
                                } else {
                                    j11 = this.f10305A;
                                }
                                jM975T = C0519d0.m975T(dVar.f10369a.f88817H, j11 - this.f10336d.f10430o) + j118;
                                if (!this.f10309E) {
                                    aVar2 = this.f10346n;
                                    if (aVar2 != null) {
                                        StringBuilder sbM3021g9 = C1787a.m3021g(jM975T, "Unexpected audio track timestamp discontinuity: expected ", ", got ");
                                        sbM3021g9.append(j10);
                                        aVar2.m5008a(new C3195t(sbM3021g9.toString()));
                                    }
                                    this.f10309E = true;
                                }
                                if (this.f10309E) {
                                    if (m4959e()) {
                                        long j119 = j10 - jM975T;
                                        this.f10311G += j119;
                                        this.f10309E = false;
                                        m4955a(j10);
                                        aVar = this.f10346n;
                                        if (aVar != null) {
                                            C3169Q.this.f10395t1 = true;
                                        }
                                    }
                                }
                                if (d.m4978a(this.f10348p)) {
                                    this.f10358z += (long) byteBuffer.remaining();
                                } else {
                                    this.f10305A = (((long) this.f10308D) * ((long) i10)) + this.f10305A;
                                }
                                this.f10313I = byteBuffer;
                                this.f10314J = i10;
                                m4969p(j10);
                                if (!this.f10313I.hasRemaining()) {
                                    this.f10313I = null;
                                    this.f10314J = 0;
                                    return true;
                                }
                                if (this.f10352t.mo5029c()) {
                                    C0550x.m1062g("Resetting stalled audio output");
                                    m4960f();
                                    return true;
                                }
                            } else if (m4959e()) {
                                m4955a(j10);
                                this.f10354v = null;
                                long j1110 = this.f10311G;
                                dVar = this.f10348p;
                                if (d.m4978a(dVar)) {
                                    j11 = this.f10358z / ((long) this.f10348p.f10371c);
                                } else {
                                    j11 = this.f10305A;
                                }
                                jM975T = C0519d0.m975T(dVar.f10369a.f88817H, j11 - this.f10336d.f10430o) + j1110;
                                if (!this.f10309E) {
                                    aVar2 = this.f10346n;
                                    if (aVar2 != null) {
                                        StringBuilder sbM3021g10 = C1787a.m3021g(jM975T, "Unexpected audio track timestamp discontinuity: expected ", ", got ");
                                        sbM3021g10.append(j10);
                                        aVar2.m5008a(new C3195t(sbM3021g10.toString()));
                                    }
                                    this.f10309E = true;
                                }
                                if (this.f10309E) {
                                    if (m4959e()) {
                                        long j1111 = j10 - jM975T;
                                        this.f10311G += j1111;
                                        this.f10309E = false;
                                        m4955a(j10);
                                        aVar = this.f10346n;
                                        if (aVar != null) {
                                            C3169Q.this.f10395t1 = true;
                                        }
                                    }
                                }
                                if (d.m4978a(this.f10348p)) {
                                    this.f10358z += (long) byteBuffer.remaining();
                                } else {
                                    this.f10305A = (((long) this.f10308D) * ((long) i10)) + this.f10305A;
                                }
                                this.f10313I = byteBuffer;
                                this.f10314J = i10;
                                m4969p(j10);
                                if (!this.f10313I.hasRemaining()) {
                                    this.f10313I = null;
                                    this.f10314J = 0;
                                    return true;
                                }
                                if (this.f10352t.mo5029c()) {
                                    C0550x.m1062g("Resetting stalled audio output");
                                    m4960f();
                                    return true;
                                }
                            }
                        }
                        return true;
                    }
                    m4969p(j10);
                    if (!this.f10313I.hasRemaining()) {
                        this.f10313I = null;
                        this.f10314J = 0;
                        return true;
                    }
                    if (this.f10352t.mo5029c()) {
                        C0550x.m1062g("Resetting stalled audio output");
                        m4960f();
                        return true;
                    }
                } else if (m4966m()) {
                    gVar.f10382a = null;
                    gVar.f10383b = C16311C.TIME_UNSET;
                    gVar.f10384c = C16311C.TIME_UNSET;
                    if (this.f10310F) {
                        this.f10311G = Math.max(0L, j10);
                        this.f10309E = false;
                        this.f10310F = false;
                        if (m4973t()) {
                            this.f10352t.mo5028b(this.f10356x);
                            this.f10356x = this.f10352t.getPlaybackParameters();
                        }
                        m4955a(j10);
                        if (this.f10319O) {
                            m4968o();
                        }
                    }
                    if (this.f10313I != null) {
                        if (byteBuffer.order() == ByteOrder.LITTLE_ENDIAN) {
                            z10 = true;
                        } else {
                            z10 = false;
                        }
                        C1255m.m2200n(z10);
                        if (byteBuffer.hasRemaining()) {
                            if (!d.m4978a(this.f10348p)) {
                                int iM4954i6 = m4954i(this.f10348p.f10373e.f10494a, byteBuffer);
                                this.f10308D = iM4954i6;
                            }
                            if (this.f10354v == null) {
                                long j1112 = this.f10311G;
                                dVar = this.f10348p;
                                if (d.m4978a(dVar)) {
                                    j11 = this.f10358z / ((long) this.f10348p.f10371c);
                                } else {
                                    j11 = this.f10305A;
                                }
                                jM975T = C0519d0.m975T(dVar.f10369a.f88817H, j11 - this.f10336d.f10430o) + j1112;
                                if (!this.f10309E) {
                                    aVar2 = this.f10346n;
                                    if (aVar2 != null) {
                                        StringBuilder sbM3021g11 = C1787a.m3021g(jM975T, "Unexpected audio track timestamp discontinuity: expected ", ", got ");
                                        sbM3021g11.append(j10);
                                        aVar2.m5008a(new C3195t(sbM3021g11.toString()));
                                    }
                                    this.f10309E = true;
                                }
                                if (this.f10309E) {
                                    if (m4959e()) {
                                        long j1113 = j10 - jM975T;
                                        this.f10311G += j1113;
                                        this.f10309E = false;
                                        m4955a(j10);
                                        aVar = this.f10346n;
                                        if (aVar != null) {
                                            C3169Q.this.f10395t1 = true;
                                        }
                                    }
                                }
                                if (d.m4978a(this.f10348p)) {
                                    this.f10358z += (long) byteBuffer.remaining();
                                } else {
                                    this.f10305A = (((long) this.f10308D) * ((long) i10)) + this.f10305A;
                                }
                                this.f10313I = byteBuffer;
                                this.f10314J = i10;
                                m4969p(j10);
                                if (!this.f10313I.hasRemaining()) {
                                    this.f10313I = null;
                                    this.f10314J = 0;
                                    return true;
                                }
                                if (this.f10352t.mo5029c()) {
                                    C0550x.m1062g("Resetting stalled audio output");
                                    m4960f();
                                    return true;
                                }
                            } else if (m4959e()) {
                                m4955a(j10);
                                this.f10354v = null;
                                long j1114 = this.f10311G;
                                dVar = this.f10348p;
                                if (d.m4978a(dVar)) {
                                    j11 = this.f10358z / ((long) this.f10348p.f10371c);
                                } else {
                                    j11 = this.f10305A;
                                }
                                jM975T = C0519d0.m975T(dVar.f10369a.f88817H, j11 - this.f10336d.f10430o) + j1114;
                                if (!this.f10309E) {
                                    aVar2 = this.f10346n;
                                    if (aVar2 != null) {
                                        StringBuilder sbM3021g12 = C1787a.m3021g(jM975T, "Unexpected audio track timestamp discontinuity: expected ", ", got ");
                                        sbM3021g12.append(j10);
                                        aVar2.m5008a(new C3195t(sbM3021g12.toString()));
                                    }
                                    this.f10309E = true;
                                }
                                if (this.f10309E) {
                                    if (m4959e()) {
                                        long j1115 = j10 - jM975T;
                                        this.f10311G += j1115;
                                        this.f10309E = false;
                                        m4955a(j10);
                                        aVar = this.f10346n;
                                        if (aVar != null) {
                                            C3169Q.this.f10395t1 = true;
                                        }
                                    }
                                }
                                if (d.m4978a(this.f10348p)) {
                                    this.f10358z += (long) byteBuffer.remaining();
                                } else {
                                    this.f10305A = (((long) this.f10308D) * ((long) i10)) + this.f10305A;
                                }
                                this.f10313I = byteBuffer;
                                this.f10314J = i10;
                                m4969p(j10);
                                if (!this.f10313I.hasRemaining()) {
                                    this.f10313I = null;
                                    this.f10314J = 0;
                                    return true;
                                }
                                if (this.f10352t.mo5029c()) {
                                    C0550x.m1062g("Resetting stalled audio output");
                                    m4960f();
                                    return true;
                                }
                            }
                        }
                        return true;
                    }
                    m4969p(j10);
                    if (!this.f10313I.hasRemaining()) {
                        this.f10313I = null;
                        this.f10314J = 0;
                        return true;
                    }
                    if (this.f10352t.mo5029c()) {
                        C0550x.m1062g("Resetting stalled audio output");
                        m4960f();
                        return true;
                    }
                }
            }
        }
        return false;
    }

    /* JADX INFO: renamed from: l */
    public final boolean m4965l() {
        if (!m4967n()) {
            return false;
        }
        if (this.f10352t.mo5033g() && this.f10318N) {
            return false;
        }
        long jM4963j = m4963j();
        long positionUs = this.f10352t.getPositionUs();
        InterfaceC3183h interfaceC3183h = this.f10352t;
        interfaceC3183h.getClass();
        return jM4963j > C0519d0.m977V(positionUs, (long) interfaceC3183h.getSampleRate(), 1000000L, RoundingMode.UP);
    }

    /* JADX INFO: renamed from: m */
    public final boolean m4966m() throws C3194s {
        InterfaceC3183h interfaceC3183hM4956b;
        C4331n c4331n;
        g<C3194s> gVar = this.f10343k;
        if (gVar.f10382a != 0 && (f10304c0.get() > 0 || SystemClock.elapsedRealtime() < gVar.f10384c)) {
            return false;
        }
        try {
            interfaceC3183hM4956b = m4956b(this.f10348p.f10373e);
        } catch (C3194s e10) {
            int i10 = this.f10348p.f10373e.f10499f;
            while (true) {
                if (i10 <= 1000000) {
                    if (!this.f10348p.f10373e.f10498e) {
                        throw e10;
                    }
                    this.f10328X = true;
                    throw e10;
                }
                int i11 = i10 / 2;
                d dVar = this.f10348p;
                int i12 = dVar.f10372d;
                if (i12 == -1) {
                    i12 = 1;
                }
                int i13 = i11 % i12;
                int i14 = i13 != 0 ? (i12 - i13) + i11 : i11;
                InterfaceC3184i.f.a aVarM5037a = dVar.f10373e.m5037a();
                aVarM5037a.f10510f = i14;
                InterfaceC3184i.f fVar = new InterfaceC3184i.f(aVarM5037a);
                try {
                    interfaceC3183hM4956b = m4956b(fVar);
                    d dVar2 = this.f10348p;
                    this.f10348p = new d(dVar2.f10369a, dVar2.f10370b, dVar2.f10371c, dVar2.f10372d, fVar, dVar2.f10374f);
                    break;
                } catch (C3194s e11) {
                    e10.addSuppressed(e11);
                    i10 = i14;
                }
            }
        }
        this.f10352t = interfaceC3183hM4956b;
        a aVar = new a(this.f10348p.f10373e);
        this.f10342j = aVar;
        ((C3199x) interfaceC3183hM4956b).f10573j.m1050a(aVar);
        if (this.f10352t.mo5033g()) {
            d dVar3 = this.f10348p;
            if (dVar3.f10373e.f10504k) {
                InterfaceC3183h interfaceC3183h = this.f10352t;
                C25739r c25739r = dVar3.f10369a;
                interfaceC3183h.mo5032f(c25739r.f88819J, c25739r.f88820K);
            }
        }
        C2478R0 c2478r0 = this.f10345m;
        if (c2478r0 != null) {
            this.f10352t.mo5031e(c2478r0);
        }
        if (m4967n()) {
            this.f10352t.setVolume(this.f10312H);
        }
        this.f10323S.getClass();
        AudioDeviceInfo audioDeviceInfo = this.f10324T;
        if (audioDeviceInfo != null) {
            this.f10352t.mo5027a(audioDeviceInfo);
        }
        this.f10310F = true;
        int audioSessionId = this.f10352t.getAudioSessionId();
        boolean z10 = audioSessionId != this.f10321Q;
        this.f10321Q = audioSessionId;
        C3169Q.a aVar2 = this.f10346n;
        if (aVar2 != null) {
            int i15 = this.f10348p.f10373e.f10494a;
            C0558f c0558f = new C0558f(1);
            C3192q c3192q = C3169Q.this.f10387l1;
            Handler handler = c3192q.f10537a;
            if (handler != null) {
                handler.post(new RunnableC0527h0(c3192q, 1, c0558f));
            }
            if (z10) {
                this.f10322R = true;
                d dVar4 = this.f10348p;
                InterfaceC3184i.f.a aVarM5037a2 = dVar4.f10373e.m5037a();
                aVarM5037a2.f10512h = this.f10321Q;
                this.f10348p = new d(dVar4.f10369a, dVar4.f10370b, dVar4.f10371c, dVar4.f10372d, new InterfaceC3184i.f(aVarM5037a2), dVar4.f10374f);
                d dVar5 = this.f10347o;
                if (dVar5 != null) {
                    InterfaceC3184i.f.a aVarM5037a3 = dVar5.f10373e.m5037a();
                    aVarM5037a3.f10512h = this.f10321Q;
                    this.f10347o = new d(dVar5.f10369a, dVar5.f10370b, dVar5.f10371c, dVar5.f10372d, new InterfaceC3184i.f(aVarM5037a3), dVar5.f10374f);
                }
                C3169Q.a aVar3 = this.f10346n;
                int i16 = this.f10321Q;
                int i17 = Build.VERSION.SDK_INT;
                C3169Q c3169q = C3169Q.this;
                if (i17 >= 35 && (c4331n = c3169q.f10389n1) != null) {
                    c4331n.m6597b(i16);
                }
                C3192q c3192q2 = c3169q.f10387l1;
                Handler handler2 = c3192q2.f10537a;
                if (handler2 != null) {
                    handler2.post(new RunnableC2639U0(i16, 1, c3192q2));
                }
            }
        }
        return true;
    }

    /* JADX INFO: renamed from: n */
    public final boolean m4967n() {
        return this.f10352t != null;
    }

    /* JADX INFO: renamed from: o */
    public final void m4968o() {
        this.f10319O = true;
        if (m4967n()) {
            this.f10352t.play();
        }
    }

    /* JADX INFO: renamed from: p */
    public final void m4969p(long j10) throws Exception {
        ByteBuffer byteBuffer;
        m4958d(j10);
        if (this.f10315K != null) {
            return;
        }
        if (!this.f10349q.m146e()) {
            ByteBuffer byteBuffer2 = this.f10313I;
            if (byteBuffer2 != null) {
                m4972s(byteBuffer2);
                m4958d(j10);
                return;
            }
            return;
        }
        while (!this.f10349q.m145d()) {
            do {
                C0056k c0056k = this.f10349q;
                if (c0056k.m146e()) {
                    ByteBuffer byteBuffer3 = c0056k.f160c[c0056k.m144c()];
                    if (byteBuffer3.hasRemaining()) {
                        byteBuffer = byteBuffer3;
                    } else {
                        c0056k.m147f(InterfaceC0057l.f162a);
                        byteBuffer = c0056k.f160c[c0056k.m144c()];
                    }
                } else {
                    byteBuffer = InterfaceC0057l.f162a;
                }
                if (byteBuffer.hasRemaining()) {
                    m4972s(byteBuffer);
                    m4958d(j10);
                } else {
                    ByteBuffer byteBuffer4 = this.f10313I;
                    if (byteBuffer4 == null || !byteBuffer4.hasRemaining()) {
                        return;
                    }
                    C0056k c0056k2 = this.f10349q;
                    ByteBuffer byteBuffer5 = this.f10313I;
                    if (c0056k2.m146e() && !c0056k2.f161d) {
                        c0056k2.m147f(byteBuffer5);
                    }
                }
            } while (this.f10315K == null);
            return;
        }
    }

    /* JADX INFO: renamed from: q */
    public final void m4970q() {
        if (this.f10348p != null) {
            d dVar = this.f10347o;
            if (dVar != null) {
                this.f10348p = dVar;
                this.f10347o = null;
            }
            try {
                InterfaceC3184i.f fVarMo4940d = this.f10350r.mo4940d(m4961g(this.f10348p.f10370b));
                d dVar2 = this.f10348p;
                this.f10348p = new d(dVar2.f10369a, dVar2.f10370b, dVar2.f10371c, dVar2.f10372d, fVarMo4940d, dVar2.f10374f);
            } catch (InterfaceC3184i.a e10) {
                throw new IllegalStateException(new C3193r(e10, this.f10348p.f10369a));
            }
        }
        m4960f();
    }

    /* JADX INFO: renamed from: r */
    public final void m4971r() {
        m4960f();
        AbstractC6765E.b bVarListIterator = this.f10339g.listIterator(0);
        while (bVarListIterator.hasNext()) {
            ((InterfaceC0057l) bVarListIterator.next()).reset();
        }
        this.f10337e.reset();
        this.f10338f.reset();
        C0056k c0056k = this.f10349q;
        if (c0056k != null) {
            int i10 = 0;
            while (true) {
                C6809l0 c6809l0 = c0056k.f158a;
                if (i10 >= c6809l0.f23114d) {
                    break;
                }
                InterfaceC0057l interfaceC0057l = (InterfaceC0057l) c6809l0.get(i10);
                interfaceC0057l.mo150c(InterfaceC0057l.b.f168b);
                interfaceC0057l.reset();
                i10++;
            }
            c0056k.f159b.clear();
            c0056k.f160c = new ByteBuffer[0];
            InterfaceC0057l.a aVar = InterfaceC0057l.a.f163e;
            c0056k.f161d = false;
        }
        this.f10319O = false;
        this.f10328X = false;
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
    /* JADX INFO: renamed from: s */
    public final void m4972s(ByteBuffer byteBuffer) {
        ByteBuffer byteBufferOrder;
        int i10;
        byte b10;
        int i11;
        int i12;
        int i13;
        C1255m.m2211y(this.f10315K == null);
        if (byteBuffer.hasRemaining()) {
            if (d.m4978a(this.f10348p)) {
                int iM977V = (int) C0519d0.m977V(C0519d0.m969N(20L), this.f10348p.f10373e.f10495b, 1000000L, RoundingMode.UP);
                long jM4963j = m4963j();
                long j10 = iM977V;
                if (jM4963j >= j10) {
                    byteBufferOrder = byteBuffer;
                } else {
                    d dVar = this.f10348p;
                    int i14 = dVar.f10373e.f10494a;
                    int i15 = (int) jM4963j;
                    byteBufferOrder = ByteBuffer.allocateDirect(byteBuffer.remaining()).order(ByteOrder.nativeOrder());
                    int iPosition = byteBuffer.position();
                    while (byteBuffer.hasRemaining() && i15 < iM977V) {
                        if (i14 != 2) {
                            if (i14 == 3) {
                                i12 = (byteBuffer.get() & 255) << 24;
                            } else if (i14 == 4) {
                                float fM995i = C0519d0.m995i(byteBuffer.getFloat(), -1.0f, 1.0f);
                                i12 = (int) (fM995i < 0.0f ? (-fM995i) * (-2.1474836E9f) : fM995i * 2.1474836E9f);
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
                            i13 = (int) ((((long) i12) * ((long) i15)) / j10);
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
                            if (byteBuffer.position() == dVar.f10372d + iPosition) {
                                i15++;
                                iPosition = byteBuffer.position();
                            }
                        } else {
                            i10 = (byteBuffer.get() & 255) << 16;
                            b10 = byteBuffer.get();
                        }
                        i11 = (b10 & 255) << 24;
                        i12 = i10 | i11;
                        i13 = (int) ((((long) i12) * ((long) i15)) / j10);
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
                        if (byteBuffer.position() == dVar.f10372d + iPosition) {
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
            this.f10315K = byteBufferOrder;
        }
    }

    /* JADX INFO: renamed from: t */
    public final boolean m4973t() {
        d dVar = this.f10348p;
        return dVar != null && dVar.f10373e.f10503j;
    }
}
