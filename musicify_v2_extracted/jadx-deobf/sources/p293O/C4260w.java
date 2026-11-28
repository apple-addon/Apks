package p293O;

import ai.C8537n;
import ai.C8541r;
import com.apple.android.music.playback.C13449BR;
import fi.EnumC18475a;
import gi.AbstractC18781i;
import gi.InterfaceC18777e;
import java.util.concurrent.CancellationException;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.jvm.internal.C19981l;
import p022B0.C0212c;
import p116F7.C1330m;
import p118F9.C1364j;
import p149Gj.C1710a;
import p212K.EnumC2970O0;
import p292Nj.C4050F;
import p292Nj.C4101g;
import p292Nj.C4111l;
import p292Nj.C4130u0;
import p292Nj.EnumC4056I;
import p292Nj.InterfaceC4052G;
import p292Nj.InterfaceC4124r0;
import p294O0.InterfaceC4280i;
import p295O1.C4298l;
import p295O1.C4299m;
import p356R.C4907d;
import p419U0.C6544d;
import p477X.C7553p;
import p497Y.C7874h;
import p786o1.C21004i;
import p786o1.InterfaceC20948A;
import p786o1.InterfaceC21002h;
import p803oi.InterfaceC21237p;

/* JADX INFO: renamed from: O.w */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final class C4260w extends InterfaceC4280i.c implements InterfaceC21002h, InterfaceC20948A {

    /* JADX INFO: renamed from: L */
    public EnumC4150D0 f14457L;

    /* JADX INFO: renamed from: M */
    public final C4232m1 f14458M;

    /* JADX INFO: renamed from: Q */
    public boolean f14459Q;

    /* JADX INFO: renamed from: T */
    public C7553p f14460T;

    /* JADX INFO: renamed from: U */
    public final C1330m f14461U;

    /* JADX INFO: renamed from: W */
    public boolean f14463W;

    /* JADX INFO: renamed from: Y */
    public boolean f14465Y;

    /* JADX INFO: renamed from: V */
    public final C4248s f14462V = new C4248s();

    /* JADX INFO: renamed from: X */
    public long f14464X = 0;

    /* JADX INFO: renamed from: O.w$a */
    /* JADX INFO: compiled from: MusicApp */
    public static final class a {

        /* JADX INFO: renamed from: a */
        public final C7874h.a.C26066a f14466a;

        /* JADX INFO: renamed from: b */
        public final C4111l f14467b;

        public a(C7874h.a.C26066a c26066a, C4111l c4111l) {
            this.f14466a = c26066a;
            this.f14467b = c4111l;
        }

        public final String toString() {
            String strM2297c;
            C4111l c4111l = this.f14467b;
            C4050F c4050f = (C4050F) c4111l.f13815e.get(C4050F.f13737b);
            String str = c4050f != null ? c4050f.f13738a : null;
            StringBuilder sb2 = new StringBuilder("Request@");
            int iHashCode = hashCode();
            C1710a.m2894h(16);
            String string = Integer.toString(iHashCode, 16);
            C19981l.m26524f(string, "toString(...)");
            sb2.append(string);
            if (str == null || (strM2297c = C1364j.m2297c("[", str, "](")) == null) {
                strM2297c = "(";
            }
            sb2.append(strM2297c);
            sb2.append("currentBounds()=");
            sb2.append(this.f14466a.invoke());
            sb2.append(", continuation=");
            sb2.append(c4111l);
            sb2.append(')');
            return sb2.toString();
        }
    }

    /* JADX INFO: renamed from: O.w$b */
    /* JADX INFO: compiled from: MusicApp */
    public static final /* synthetic */ class b {

        /* JADX INFO: renamed from: a */
        public static final /* synthetic */ int[] f14468a;

        static {
            int[] iArr = new int[EnumC4150D0.values().length];
            try {
                iArr[EnumC4150D0.Vertical.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                iArr[EnumC4150D0.Horizontal.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            f14468a = iArr;
        }
    }

    /* JADX INFO: renamed from: O.w$c */
    /* JADX INFO: compiled from: MusicApp */
    @InterfaceC18777e(m24903c = "androidx.compose.foundation.gestures.ContentInViewNode$launchAnimation$2", m24904f = "ContentInViewNode.kt", m24905l = {C13449BR.maskCornerRadiusBottom}, m24906m = "invokeSuspend", m24907v = 1)
    public static final class c extends AbstractC18781i implements InterfaceC21237p<InterfaceC4052G, Continuation<? super Unit>, Object> {

        /* JADX INFO: renamed from: a */
        public int f14469a;

        /* JADX INFO: renamed from: b */
        public /* synthetic */ Object f14470b;

        /* JADX INFO: renamed from: d */
        public final /* synthetic */ C4146B1 f14472d;

        /* JADX INFO: renamed from: e */
        public final /* synthetic */ InterfaceC4251t f14473e;

        /* JADX INFO: renamed from: f */
        public final /* synthetic */ long f14474f;

        /* JADX INFO: renamed from: O.w$c$a */
        /* JADX INFO: compiled from: MusicApp */
        @InterfaceC18777e(m24903c = "androidx.compose.foundation.gestures.ContentInViewNode$launchAnimation$2$1", m24904f = "ContentInViewNode.kt", m24905l = {C13449BR.menuIcon}, m24906m = "invokeSuspend", m24907v = 1)
        public static final class a extends AbstractC18781i implements InterfaceC21237p<InterfaceC4145B0, Continuation<? super Unit>, Object> {

            /* JADX INFO: renamed from: a */
            public int f14475a;

            /* JADX INFO: renamed from: b */
            public /* synthetic */ Object f14476b;

            /* JADX INFO: renamed from: c */
            public final /* synthetic */ C4146B1 f14477c;

            /* JADX INFO: renamed from: d */
            public final /* synthetic */ C4260w f14478d;

            /* JADX INFO: renamed from: e */
            public final /* synthetic */ InterfaceC4251t f14479e;

            /* JADX INFO: renamed from: f */
            public final /* synthetic */ long f14480f;

            /* JADX INFO: renamed from: g */
            public final /* synthetic */ InterfaceC4124r0 f14481g;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public a(C4146B1 c4146b1, C4260w c4260w, InterfaceC4251t interfaceC4251t, long j10, InterfaceC4124r0 interfaceC4124r0, Continuation<? super a> continuation) {
                super(2, continuation);
                this.f14477c = c4146b1;
                this.f14478d = c4260w;
                this.f14479e = interfaceC4251t;
                this.f14480f = j10;
                this.f14481g = interfaceC4124r0;
            }

            @Override // gi.AbstractC18773a
            public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
                a aVar = new a(this.f14477c, this.f14478d, this.f14479e, this.f14480f, this.f14481g, continuation);
                aVar.f14476b = obj;
                return aVar;
            }

            @Override // p803oi.InterfaceC21237p
            public final Object invoke(InterfaceC4145B0 interfaceC4145B0, Continuation<? super Unit> continuation) {
                return ((a) create(interfaceC4145B0, continuation)).invokeSuspend(Unit.f64582a);
            }

            @Override // gi.AbstractC18773a
            public final Object invokeSuspend(Object obj) {
                EnumC18475a enumC18475a = EnumC18475a.COROUTINE_SUSPENDED;
                int i10 = this.f14475a;
                if (i10 == 0) {
                    C8541r.m11034b(obj);
                    InterfaceC4145B0 interfaceC4145B0 = (InterfaceC4145B0) this.f14476b;
                    C4260w c4260w = this.f14478d;
                    InterfaceC4251t interfaceC4251t = this.f14479e;
                    float fM6421r2 = C4260w.m6421r2(c4260w, interfaceC4251t, this.f14480f);
                    C4146B1 c4146b1 = this.f14477c;
                    c4146b1.f13885e = fM6421r2;
                    C4263x c4263x = new C4263x(c4260w, c4146b1, this.f14481g, interfaceC4145B0);
                    C4266y c4266y = new C4266y(c4260w, c4146b1, interfaceC4251t, 0);
                    this.f14475a = 1;
                    if (c4146b1.m6308a(c4263x, c4266y, this) == enumC18475a) {
                        return enumC18475a;
                    }
                } else {
                    if (i10 != 1) {
                        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                    }
                    C8541r.m11034b(obj);
                }
                return Unit.f64582a;
            }
        }

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public c(C4146B1 c4146b1, InterfaceC4251t interfaceC4251t, long j10, Continuation<? super c> continuation) {
            super(2, continuation);
            this.f14472d = c4146b1;
            this.f14473e = interfaceC4251t;
            this.f14474f = j10;
        }

        @Override // gi.AbstractC18773a
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            c cVar = C4260w.this.new c(this.f14472d, this.f14473e, this.f14474f, continuation);
            cVar.f14470b = obj;
            return cVar;
        }

        @Override // p803oi.InterfaceC21237p
        public final Object invoke(InterfaceC4052G interfaceC4052G, Continuation<? super Unit> continuation) {
            return ((c) create(interfaceC4052G, continuation)).invokeSuspend(Unit.f64582a);
        }

        @Override // gi.AbstractC18773a
        public final Object invokeSuspend(Object obj) {
            EnumC18475a enumC18475a = EnumC18475a.COROUTINE_SUSPENDED;
            int i10 = this.f14469a;
            C4260w c4260w = C4260w.this;
            try {
                try {
                    if (i10 == 0) {
                        C8541r.m11034b(obj);
                        InterfaceC4124r0 interfaceC4124r0M6267k = C4130u0.m6267k(((InterfaceC4052G) this.f14470b).getCoroutineContext());
                        c4260w.f14465Y = true;
                        C4232m1 c4232m1 = c4260w.f14458M;
                        EnumC2970O0 enumC2970O0 = EnumC2970O0.Default;
                        a aVar = new a(this.f14472d, c4260w, this.f14473e, this.f14474f, interfaceC4124r0M6267k, null);
                        this.f14469a = 1;
                        if (c4232m1.m6391f(enumC2970O0, aVar, this) == enumC18475a) {
                            return enumC18475a;
                        }
                    } else {
                        if (i10 != 1) {
                            throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                        }
                        C8541r.m11034b(obj);
                    }
                    c4260w.f14462V.m6418b();
                    c4260w.f14465Y = false;
                    c4260w.f14462V.m6417a(null);
                    c4260w.f14463W = false;
                    return Unit.f64582a;
                } catch (CancellationException e10) {
                    throw e10;
                }
            } catch (Throwable th2) {
                c4260w.f14465Y = false;
                c4260w.f14462V.m6417a(null);
                c4260w.f14463W = false;
                throw th2;
            }
        }
    }

    public C4260w(EnumC4150D0 enumC4150D0, C4232m1 c4232m1, boolean z10, C7553p c7553p, C1330m c1330m) {
        this.f14457L = enumC4150D0;
        this.f14458M = c4232m1;
        this.f14459Q = z10;
        this.f14460T = c7553p;
        this.f14461U = c1330m;
    }

    /* JADX INFO: renamed from: r2 */
    public static final float m6421r2(C4260w c4260w, InterfaceC4251t interfaceC4251t, long j10) {
        C6544d c6544d;
        int iCompare;
        if (C4298l.m6491b(c4260w.f14464X, 0L)) {
            return 0.0f;
        }
        C0212c<a> c0212c = c4260w.f14462V.f14411a;
        int i10 = c0212c.f734c - 1;
        a[] aVarArr = c0212c.f732a;
        if (i10 < aVarArr.length) {
            c6544d = null;
            while (i10 >= 0) {
                C6544d c6544d2 = (C6544d) aVarArr[i10].f14466a.invoke();
                if (c6544d2 != null) {
                    long jM8823e = c6544d2.m8823e();
                    long jM6495c = C4299m.m6495c(c4260w.f14464X);
                    int i11 = b.f14468a[c4260w.f14457L.ordinal()];
                    if (i11 == 1) {
                        iCompare = Float.compare(Float.intBitsToFloat((int) (jM8823e & 4294967295L)), Float.intBitsToFloat((int) (jM6495c & 4294967295L)));
                    } else {
                        if (i11 != 2) {
                            throw new C8537n();
                        }
                        iCompare = Float.compare(Float.intBitsToFloat((int) (jM8823e >> 32)), Float.intBitsToFloat((int) (jM6495c >> 32)));
                    }
                    if (iCompare > 0) {
                        if (c6544d != null) {
                            break;
                        }
                        c6544d = c6544d2;
                        break;
                    }
                    c6544d = c6544d2;
                }
                i10--;
            }
        } else {
            c6544d = null;
        }
        if (c6544d == null) {
            C6544d c6544d3 = c4260w.f14463W ? (C6544d) c4260w.f14461U.invoke() : null;
            if (c6544d3 == null) {
                return 0.0f;
            }
            c6544d = c6544d3;
        }
        long jM6495c2 = C4299m.m6495c(c4260w.f14464X);
        int i12 = b.f14468a[c4260w.f14457L.ordinal()];
        if (i12 == 1) {
            float f10 = c6544d.f22022b;
            return interfaceC4251t.mo6419a(f10 - ((int) (j10 & 4294967295L)), c6544d.f22024d - f10, Float.intBitsToFloat((int) (jM6495c2 & 4294967295L)));
        }
        if (i12 != 2) {
            throw new C8537n();
        }
        float f11 = c6544d.f22021a;
        return interfaceC4251t.mo6419a(f11 - ((int) (j10 >> 32)), c6544d.f22023c - f11, Float.intBitsToFloat((int) (jM6495c2 >> 32)));
    }

    /* JADX INFO: renamed from: s2 */
    public static boolean m6422s2(C4260w c4260w, C6544d c6544d, long j10, long j11, int i10) {
        if ((i10 & 1) != 0) {
            j10 = c4260w.f14464X;
        }
        long j12 = j10;
        if ((i10 & 2) != 0) {
            j11 = 0;
        }
        long jM6425u2 = c4260w.m6425u2(c6544d, j12, j11);
        return Math.abs(Float.intBitsToFloat((int) (jM6425u2 >> 32))) <= 0.5f && Math.abs(Float.intBitsToFloat((int) (jM6425u2 & 4294967295L))) <= 0.5f;
    }

    @Override // p786o1.InterfaceC20948A
    /* JADX INFO: renamed from: f */
    public final void mo6423f(long j10) {
        int iM26526h;
        long j11;
        long j12;
        long j13;
        long j14 = this.f14464X;
        this.f14464X = j10;
        int i10 = b.f14468a[this.f14457L.ordinal()];
        if (i10 == 1) {
            iM26526h = C19981l.m26526h((int) (j10 & 4294967295L), (int) (j14 & 4294967295L));
        } else {
            if (i10 != 2) {
                throw new C8537n();
            }
            iM26526h = C19981l.m26526h((int) (j10 >> 32), (int) (j14 >> 32));
        }
        if (iM26526h >= 0) {
            return;
        }
        if (this.f14459Q) {
            j11 = 0;
        } else {
            if (this.f14457L == EnumC4150D0.Vertical) {
                j12 = ((long) 0) << 32;
                j13 = ((int) (j14 & 4294967295L)) - ((int) (j10 & 4294967295L));
            } else {
                j12 = ((long) (((int) (j14 >> 32)) - ((int) (j10 >> 32)))) << 32;
                j13 = 0;
            }
            j11 = j12 | (j13 & 4294967295L);
        }
        long j15 = j11;
        C6544d c6544d = (C6544d) this.f14461U.invoke();
        if (c6544d == null || this.f14465Y || this.f14463W || !m6422s2(this, c6544d, j14, 0L, 2) || m6422s2(this, c6544d, 0L, j15, 1)) {
            return;
        }
        this.f14463W = true;
        m6424t2(j15);
    }

    @Override // p294O0.InterfaceC4280i.c
    /* JADX INFO: renamed from: g2 */
    public final boolean mo4788g2() {
        return false;
    }

    /* JADX INFO: renamed from: t2 */
    public final void m6424t2(long j10) {
        InterfaceC4251t interfaceC4251t = this.f14460T;
        if (interfaceC4251t == null) {
            interfaceC4251t = (InterfaceC4251t) C21004i.m27763a(this, C4257v.f14453a);
        }
        InterfaceC4251t interfaceC4251t2 = interfaceC4251t;
        if (this.f14465Y) {
            C4907d.m7141c("launchAnimation called when previous animation was running");
        }
        Object obj = this.f14460T;
        if (obj == null) {
            obj = (InterfaceC4251t) C21004i.m27763a(this, C4257v.f14453a);
        }
        obj.getClass();
        InterfaceC4251t.f14421a.getClass();
        C4101g.m6221c(m6437f2(), null, EnumC4056I.UNDISPATCHED, new c(new C4146B1(InterfaceC4251t.a.f14423b), interfaceC4251t2, j10, null), 1);
    }

    /* JADX INFO: renamed from: u2 */
    public final long m6425u2(C6544d c6544d, long j10, long j11) {
        long jFloatToRawIntBits;
        long jFloatToRawIntBits2;
        long jM6495c = C4299m.m6495c(j10);
        int i10 = b.f14468a[this.f14457L.ordinal()];
        if (i10 == 1) {
            InterfaceC4251t interfaceC4251t = this.f14460T;
            if (interfaceC4251t == null) {
                interfaceC4251t = (InterfaceC4251t) C21004i.m27763a(this, C4257v.f14453a);
            }
            float f10 = (int) (j11 & 4294967295L);
            float f11 = c6544d.f22022b;
            float fMo6419a = interfaceC4251t.mo6419a(f11 - f10, c6544d.f22024d - f11, Float.intBitsToFloat((int) (jM6495c & 4294967295L)));
            long jFloatToRawIntBits3 = Float.floatToRawIntBits(0.0f);
            long jFloatToRawIntBits4 = Float.floatToRawIntBits(fMo6419a);
            jFloatToRawIntBits = jFloatToRawIntBits3 << 32;
            jFloatToRawIntBits2 = jFloatToRawIntBits4 & 4294967295L;
        } else {
            if (i10 != 2) {
                throw new C8537n();
            }
            InterfaceC4251t interfaceC4251t2 = this.f14460T;
            if (interfaceC4251t2 == null) {
                interfaceC4251t2 = (InterfaceC4251t) C21004i.m27763a(this, C4257v.f14453a);
            }
            float f12 = (int) (j11 >> 32);
            float f13 = c6544d.f22021a;
            jFloatToRawIntBits = ((long) Float.floatToRawIntBits(interfaceC4251t2.mo6419a(f13 - f12, c6544d.f22023c - f13, Float.intBitsToFloat((int) (jM6495c >> 32))))) << 32;
            jFloatToRawIntBits2 = ((long) Float.floatToRawIntBits(0.0f)) & 4294967295L;
        }
        return jFloatToRawIntBits | jFloatToRawIntBits2;
    }
}
