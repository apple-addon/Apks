package p920w0;

import ai.C8541r;
import bi.C10075n;
import com.apple.android.music.library3.librarypin.C13017o;
import com.apple.android.music.playback.C13449BR;
import com.google.android.exoplayer2.C16311C;
import fi.EnumC18475a;
import gi.AbstractC18781i;
import gi.InterfaceC18777e;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.jvm.internal.C19981l;
import p089E1.C0953M;
import p106Ei.C1118N;
import p112F3.C1255m;
import p152H1.C1878n;
import p177I6.C2282P;
import p212K.C3047s0;
import p212K.C3058w;
import p234L0.C3408a;
import p253M0.C3584q;
import p292Nj.InterfaceC4052G;
import p293O.EnumC4150D0;
import p294O0.InterfaceC4280i;
import p295O1.C4292f;
import p295O1.C4294h;
import p295O1.C4303q;
import p295O1.EnumC4300n;
import p335Q.C4699a;
import p335Q.C4700b;
import p335Q.C4701c;
import p335Q.InterfaceC4708j;
import p335Q.InterfaceC4709k;
import p335Q.InterfaceC4711m;
import p355Qj.C4881o0;
import p355Qj.InterfaceC4866h;
import p377S.C5589f1;
import p418U.C6500C;
import p419U0.C6543c;
import p419U0.C6545e;
import p438V0.C7000k;
import p438V0.C7004m;
import p438V0.C7017y;
import p438V0.InterfaceC6977X;
import p478X0.InterfaceC7568e;
import p757m1.C20486O;
import p803oi.InterfaceC21233l;
import p803oi.InterfaceC21237p;
import p803oi.InterfaceC21238q;
import p963y0.C25234M;
import p963y0.EnumC25257m;
import p984z0.C25550S0;
import p984z0.C25555V;
import p984z0.C25613q;
import p984z0.InterfaceC25604n;

/* JADX INFO: renamed from: w0.y4 */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final class C24233y4 {

    /* JADX INFO: renamed from: a */
    public static final C24233y4 f81821a = new C24233y4();

    /* JADX INFO: renamed from: b */
    public static final float f81822b;

    /* JADX INFO: renamed from: c */
    public static final float f81823c;

    /* JADX INFO: renamed from: d */
    public static final C7000k f81824d;

    /* JADX INFO: renamed from: w0.y4$a */
    /* JADX INFO: compiled from: MusicApp */
    @InterfaceC18777e(m24903c = "androidx.compose.material3.SliderDefaults$Thumb$1$1", m24904f = "Slider.kt", m24905l = {1216}, m24906m = "invokeSuspend")
    public static final class a extends AbstractC18781i implements InterfaceC21237p<InterfaceC4052G, Continuation<? super Unit>, Object> {

        /* JADX INFO: renamed from: a */
        public int f81825a;

        /* JADX INFO: renamed from: b */
        public final /* synthetic */ InterfaceC4709k f81826b;

        /* JADX INFO: renamed from: c */
        public final /* synthetic */ C3584q<InterfaceC4708j> f81827c;

        /* JADX INFO: renamed from: w0.y4$a$a, reason: collision with other inner class name */
        /* JADX INFO: compiled from: MusicApp */
        public static final class C26278a<T> implements InterfaceC4866h {

            /* JADX INFO: renamed from: a */
            public final /* synthetic */ C3584q<InterfaceC4708j> f81828a;

            public C26278a(C3584q<InterfaceC4708j> c3584q) {
                this.f81828a = c3584q;
            }

            @Override // p355Qj.InterfaceC4866h
            public final Object emit(Object obj, Continuation continuation) {
                InterfaceC4708j interfaceC4708j = (InterfaceC4708j) obj;
                boolean z10 = interfaceC4708j instanceof InterfaceC4711m.b;
                C3584q<InterfaceC4708j> c3584q = this.f81828a;
                if (z10) {
                    c3584q.add(interfaceC4708j);
                } else if (interfaceC4708j instanceof InterfaceC4711m.c) {
                    c3584q.remove(((InterfaceC4711m.c) interfaceC4708j).f15772a);
                } else if (interfaceC4708j instanceof InterfaceC4711m.a) {
                    c3584q.remove(((InterfaceC4711m.a) interfaceC4708j).f15770a);
                } else if (interfaceC4708j instanceof C4700b) {
                    c3584q.add(interfaceC4708j);
                } else if (interfaceC4708j instanceof C4701c) {
                    c3584q.remove(((C4701c) interfaceC4708j).f15756a);
                } else if (interfaceC4708j instanceof C4699a) {
                    c3584q.remove(((C4699a) interfaceC4708j).f15755a);
                }
                return Unit.f64582a;
            }
        }

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public a(InterfaceC4709k interfaceC4709k, C3584q<InterfaceC4708j> c3584q, Continuation<? super a> continuation) {
            super(2, continuation);
            this.f81826b = interfaceC4709k;
            this.f81827c = c3584q;
        }

        @Override // gi.AbstractC18773a
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return new a(this.f81826b, this.f81827c, continuation);
        }

        @Override // p803oi.InterfaceC21237p
        public final Object invoke(InterfaceC4052G interfaceC4052G, Continuation<? super Unit> continuation) {
            return ((a) create(interfaceC4052G, continuation)).invokeSuspend(Unit.f64582a);
        }

        @Override // gi.AbstractC18773a
        public final Object invokeSuspend(Object obj) {
            EnumC18475a enumC18475a = EnumC18475a.COROUTINE_SUSPENDED;
            int i10 = this.f81825a;
            if (i10 == 0) {
                C8541r.m11034b(obj);
                C4881o0 c4881o0Mo6987c = this.f81826b.mo6987c();
                C26278a c26278a = new C26278a(this.f81827c);
                this.f81825a = 1;
                c4881o0Mo6987c.getClass();
                if (C4881o0.m7109l(c4881o0Mo6987c, c26278a, this) == enumC18475a) {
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

    /* JADX INFO: renamed from: w0.y4$b */
    /* JADX INFO: compiled from: MusicApp */
    public static final class b implements InterfaceC21238q<InterfaceC7568e, C6543c, C7017y, Unit> {

        /* JADX INFO: renamed from: a */
        public static final b f81829a = new b();

        @Override // p803oi.InterfaceC21238q
        public final Unit invoke(InterfaceC7568e interfaceC7568e, C6543c c6543c, C7017y c7017y) {
            InterfaceC7568e interfaceC7568e2 = interfaceC7568e;
            long j10 = c6543c.f22019a;
            long j11 = c7017y.f23614a;
            C24233y4 c24233y4 = C24233y4.f81821a;
            InterfaceC7568e.m10045k1(interfaceC7568e2, j11, interfaceC7568e2.mo6312A1(C24233y4.f81823c) / 2.0f, j10, null, null, 0, 120);
            return Unit.f64582a;
        }
    }

    static {
        float f10 = C25234M.f86173o;
        f81822b = f10;
        f81823c = f10;
        f81824d = C7004m.m9449a();
    }

    /* JADX INFO: renamed from: d */
    public static C24184r4 m30448d(InterfaceC25604n interfaceC25604n) {
        return m30451g((C24158o0) interfaceC25604n.mo31835y(C24173q0.f81449a));
    }

    /* JADX INFO: renamed from: e */
    public static C24184r4 m30449e(long j10, long j11, long j12, long j13, long j14, long j15, long j16, long j17, long j18, long j19, InterfaceC25604n interfaceC25604n, int i10) {
        long j20 = (i10 & 4) != 0 ? C7017y.f23612i : j12;
        long j21 = (i10 & 16) != 0 ? C7017y.f23612i : j14;
        long j22 = (i10 & 128) != 0 ? C7017y.f23612i : j17;
        long j23 = (i10 & 512) != 0 ? C7017y.f23612i : j19;
        C24184r4 c24184r4M30451g = m30451g((C24158o0) interfaceC25604n.mo31835y(C24173q0.f81449a));
        long j24 = j10 != 16 ? j10 : c24184r4M30451g.f81497a;
        long j25 = j11 != 16 ? j11 : c24184r4M30451g.f81498b;
        if (j20 == 16) {
            j20 = c24184r4M30451g.f81499c;
        }
        long j26 = j13 != 16 ? j13 : c24184r4M30451g.f81500d;
        if (j21 == r9) {
            j21 = c24184r4M30451g.f81501e;
        }
        long j27 = j15 != r9 ? j15 : c24184r4M30451g.f81502f;
        long j28 = j16 != r9 ? j16 : c24184r4M30451g.f81503g;
        if (j22 == r9) {
            j22 = c24184r4M30451g.f81504h;
        }
        long j29 = j18 != r9 ? j18 : c24184r4M30451g.f81505i;
        if (j23 == 16) {
            j23 = c24184r4M30451g.f81506j;
        }
        return new C24184r4(j24, j25, j20, j26, j21, j27, j28, j22, j29, j23);
    }

    /* JADX INFO: renamed from: f */
    public static void m30450f(InterfaceC7568e interfaceC7568e, EnumC4150D0 enumC4150D0, long j10, long j11, long j12, float f10, float f11) {
        C6545e c6545eM1828a;
        long jFloatToRawIntBits = (((long) Float.floatToRawIntBits(f10)) << 32) | (((long) Float.floatToRawIntBits(f10)) & 4294967295L);
        long jFloatToRawIntBits2 = (((long) Float.floatToRawIntBits(f11)) << 32) | (((long) Float.floatToRawIntBits(f11)) & 4294967295L);
        if (enumC4150D0 == EnumC4150D0.Vertical) {
            float fIntBitsToFloat = Float.intBitsToFloat((int) (j11 >> 32));
            c6545eM1828a = C1118N.m1828a(C3408a.m5300e(j10, (((long) Float.floatToRawIntBits(Float.intBitsToFloat((int) (j11 & 4294967295L)))) & 4294967295L) | (Float.floatToRawIntBits(fIntBitsToFloat) << 32)), jFloatToRawIntBits, jFloatToRawIntBits, jFloatToRawIntBits2, jFloatToRawIntBits2);
        } else {
            float fIntBitsToFloat2 = Float.intBitsToFloat((int) (j11 >> 32));
            c6545eM1828a = C1118N.m1828a(C3408a.m5300e(j10, (((long) Float.floatToRawIntBits(Float.intBitsToFloat((int) (j11 & 4294967295L)))) & 4294967295L) | (Float.floatToRawIntBits(fIntBitsToFloat2) << 32)), jFloatToRawIntBits, jFloatToRawIntBits2, jFloatToRawIntBits2, jFloatToRawIntBits);
        }
        C7000k c7000k = f81824d;
        c7000k.mo9386A(c6545eM1828a, InterfaceC6977X.a.CounterClockwise);
        InterfaceC7568e.m10044g0(interfaceC7568e, c7000k, j12, 0.0f, null, 60);
        c7000k.mo9396t();
    }

    /* JADX INFO: renamed from: g */
    public static C24184r4 m30451g(C24158o0 c24158o0) {
        C24184r4 c24184r4 = c24158o0.f81335i0;
        if (c24184r4 != null) {
            return c24184r4;
        }
        long jM30425d = C24173q0.m30425d(c24158o0, C25234M.f86167i);
        EnumC25257m enumC25257m = C25234M.f86160b;
        long jM30425d2 = C24173q0.m30425d(c24158o0, enumC25257m);
        EnumC25257m enumC25257m2 = C25234M.f86171m;
        long jM30425d3 = C24173q0.m30425d(c24158o0, enumC25257m2);
        long jM30425d4 = C24173q0.m30425d(c24158o0, enumC25257m2);
        long jM30425d5 = C24173q0.m30425d(c24158o0, enumC25257m);
        long jM2176A = C1255m.m2176A(C7017y.m9469b(C24173q0.m30425d(c24158o0, C25234M.f86163e), C25234M.f86164f), c24158o0.f81345p);
        EnumC25257m enumC25257m3 = C25234M.f86161c;
        long jM30425d6 = C24173q0.m30425d(c24158o0, enumC25257m3);
        float f10 = C25234M.f86162d;
        long jM9469b = C7017y.m9469b(jM30425d6, f10);
        EnumC25257m enumC25257m4 = C25234M.f86165g;
        long jM30425d7 = C24173q0.m30425d(c24158o0, enumC25257m4);
        float f11 = C25234M.f86166h;
        C24184r4 c24184r5 = new C24184r4(jM30425d, jM30425d2, jM30425d3, jM30425d4, jM30425d5, jM2176A, jM9469b, C7017y.m9469b(jM30425d7, f11), C7017y.m9469b(C24173q0.m30425d(c24158o0, enumC25257m4), f11), C7017y.m9469b(C24173q0.m30425d(c24158o0, enumC25257m3), f10));
        c24158o0.f81335i0 = c24184r5;
        return c24184r5;
    }

    /* JADX WARN: Code duplicated, block: B:23:0x003e  */
    /* JADX WARN: Code duplicated, block: B:25:0x0046  */
    /* JADX WARN: Code duplicated, block: B:26:0x0049  */
    /* JADX WARN: Code duplicated, block: B:30:0x0052  */
    /* JADX WARN: Code duplicated, block: B:31:0x0057  */
    /* JADX WARN: Code duplicated, block: B:33:0x005f  */
    /* JADX WARN: Code duplicated, block: B:34:0x0062  */
    /* JADX WARN: Code duplicated, block: B:38:0x0069  */
    /* JADX WARN: Code duplicated, block: B:40:0x006e  */
    /* JADX WARN: Code duplicated, block: B:42:0x0072  */
    /* JADX WARN: Code duplicated, block: B:44:0x007a  */
    /* JADX WARN: Code duplicated, block: B:45:0x007d  */
    /* JADX WARN: Code duplicated, block: B:49:0x008b  */
    /* JADX WARN: Code duplicated, block: B:50:0x008d  */
    /* JADX WARN: Code duplicated, block: B:53:0x0097  */
    /* JADX WARN: Code duplicated, block: B:55:0x009e  */
    /* JADX WARN: Code duplicated, block: B:61:0x00af A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:62:0x00b1  */
    /* JADX WARN: Code duplicated, block: B:65:0x00b8  */
    /* JADX WARN: Code duplicated, block: B:67:0x00c1  */
    /* JADX WARN: Code duplicated, block: B:69:0x00c4  */
    /* JADX WARN: Code duplicated, block: B:72:0x00d2  */
    /* JADX WARN: Code duplicated, block: B:75:0x00e0  */
    /* JADX WARN: Code duplicated, block: B:76:0x00e2  */
    /* JADX WARN: Code duplicated, block: B:79:0x00ea A[ADDED_TO_REGION] */
    /* JADX WARN: Code duplicated, block: B:80:0x00ec  */
    /* JADX WARN: Code duplicated, block: B:83:0x0100  */
    /* JADX WARN: Code duplicated, block: B:84:0x010c  */
    /* JADX WARN: Code duplicated, block: B:87:0x0117  */
    /* JADX WARN: Code duplicated, block: B:88:0x011a  */
    /* JADX WARN: Code duplicated, block: B:91:0x012e  */
    /* JADX WARN: Code duplicated, block: B:94:0x0138  */
    /* JADX WARN: Code duplicated, block: B:96:? A[RETURN, SYNTHETIC] */
    /* JADX INFO: renamed from: a */
    public final void m30452a(final InterfaceC4709k interfaceC4709k, InterfaceC4280i interfaceC4280i, C24184r4 c24184r4, boolean z10, long j10, InterfaceC25604n interfaceC25604n, final int i10, final int i11) {
        int i12;
        InterfaceC4280i interfaceC4280i2;
        C24184r4 c24184r4M30448d;
        int i13;
        int i14;
        boolean z11;
        int i15;
        int i16;
        int i17;
        long j11;
        int i18;
        boolean z12;
        final InterfaceC4280i interfaceC4280i3;
        final C24184r4 c24184r5;
        final boolean z13;
        final long j12;
        C25550S0 c25550s0M31919a0;
        Object objMo31795A;
        InterfaceC25604n.a.C26305a c26305a;
        C3584q c3584q;
        boolean z14;
        Object objMo31795A2;
        long jM6475a;
        long j13;
        C25613q c25613qMo31819i = interfaceC25604n.mo31819i(-290277409);
        if ((i10 & 6) == 0) {
            i12 = (c25613qMo31819i.mo31809O(interfaceC4709k) ? 4 : 2) | i10;
        } else {
            i12 = i10;
        }
        int i19 = i11 & 2;
        if (i19 == 0) {
            if ((i10 & 48) == 0) {
                interfaceC4280i2 = interfaceC4280i;
                i12 |= c25613qMo31819i.mo31809O(interfaceC4280i2) ? 32 : 16;
            }
            if ((i11 & 4) == 0) {
                c24184r4M30448d = c24184r4;
                int i20 = c25613qMo31819i.mo31809O(c24184r4M30448d) ? 256 : 128;
                i13 = i12 | i20;
                i14 = i11 & 8;
                if (i14 != 0) {
                    i16 = i13 | 3072;
                    z11 = z10;
                } else {
                    z11 = z10;
                    if (c25613qMo31819i.mo31813c(z11)) {
                        i15 = C16311C.ROLE_FLAG_ENHANCED_DIALOG_INTELLIGIBILITY;
                    } else {
                        i15 = 1024;
                    }
                    i16 = i13 | i15;
                }
                i17 = i11 & 16;
                if (i17 != 0) {
                    if ((i10 & 24576) == 0) {
                        j11 = j10;
                        if (c25613qMo31819i.mo31816f(j11)) {
                            i18 = C16311C.ROLE_FLAG_HAS_CHAPTER_TRACK;
                        } else {
                            i18 = C16311C.ROLE_FLAG_EASY_TO_READ;
                        }
                        i16 |= i18;
                    }
                    if ((74899 & i16) != 74898) {
                        z12 = true;
                    } else {
                        z12 = false;
                    }
                    if (c25613qMo31819i.mo31829s(i16 & 1, z12)) {
                        c25613qMo31819i.m31941z0();
                        if ((i10 & 1) != 0 || c25613qMo31819i.m31925g0()) {
                            if (i19 != 0) {
                                interfaceC4280i2 = InterfaceC4280i.a.f14547a;
                            }
                            if ((i11 & 4) != 0) {
                                i16 &= -897;
                                c24184r4M30448d = m30448d(c25613qMo31819i);
                            }
                            if (i14 != 0) {
                                z11 = true;
                            }
                            if (i17 != 0) {
                                j11 = C23890D4.f79826c;
                            }
                        } else {
                            c25613qMo31819i.mo31803I();
                            if ((i11 & 4) != 0) {
                                i16 &= -897;
                            }
                        }
                        c25613qMo31819i.m31918Z();
                        objMo31795A = c25613qMo31819i.mo31795A();
                        c26305a = InterfaceC25604n.a.f87992a;
                        if (objMo31795A == c26305a) {
                            objMo31795A = new C3584q();
                            c25613qMo31819i.mo31830t(objMo31795A);
                        }
                        c3584q = (C3584q) objMo31795A;
                        if ((i16 & 14) == 4) {
                            z14 = true;
                        } else {
                            z14 = false;
                        }
                        objMo31795A2 = c25613qMo31819i.mo31795A();
                        if (z14 || objMo31795A2 == c26305a) {
                            objMo31795A2 = new a(interfaceC4709k, c3584q, null);
                            c25613qMo31819i.mo31830t(objMo31795A2);
                        }
                        C25555V.m31754g(interfaceC4709k, (InterfaceC21237p) objMo31795A2, c25613qMo31819i);
                        if (c3584q.isEmpty()) {
                            jM6475a = j11;
                        } else {
                            jM6475a = C4294h.m6475a(C4294h.m6477c(j11) / 2, 0.0f, 2, j11);
                        }
                        InterfaceC4280i interfaceC4280iM4872a = C3047s0.m4872a(C5589f1.m8204o(jM6475a, interfaceC4280i2), interfaceC4709k);
                        if (z11) {
                            j13 = c24184r4M30448d.f81497a;
                        } else {
                            j13 = c24184r4M30448d.f81502f;
                        }
                        C0953M.m1662c(C3058w.m4886b(interfaceC4280iM4872a, j13, C24074d4.m30368b(C25234M.f86169k, c25613qMo31819i)), c25613qMo31819i);
                    } else {
                        c25613qMo31819i.mo31803I();
                    }
                    interfaceC4280i3 = interfaceC4280i2;
                    c24184r5 = c24184r4M30448d;
                    z13 = z11;
                    j12 = j11;
                    c25550s0M31919a0 = c25613qMo31819i.m31919a0();
                    if (c25550s0M31919a0 != null) {
                        c25550s0M31919a0.f87827d = new InterfaceC21237p() { // from class: w0.v4
                            @Override // p803oi.InterfaceC21237p
                            public final Object invoke(Object obj, Object obj2) {
                                ((Integer) obj2).getClass();
                                int iM16738m = C13017o.m16738m(i10 | 1);
                                long j14 = j12;
                                this.f81695a.m30452a(interfaceC4709k, interfaceC4280i3, c24184r5, z13, j14, (InterfaceC25604n) obj, iM16738m, i11);
                                return Unit.f64582a;
                            }
                        };
                    }
                }
                i16 |= 24576;
                j11 = j10;
                if ((74899 & i16) != 74898) {
                    z12 = true;
                } else {
                    z12 = false;
                }
                if (c25613qMo31819i.mo31829s(i16 & 1, z12)) {
                    c25613qMo31819i.m31941z0();
                    if ((i10 & 1) != 0) {
                        if (i19 != 0) {
                            interfaceC4280i2 = InterfaceC4280i.a.f14547a;
                        }
                        if ((i11 & 4) != 0) {
                            i16 &= -897;
                            c24184r4M30448d = m30448d(c25613qMo31819i);
                        }
                        if (i14 != 0) {
                            z11 = true;
                        }
                        if (i17 != 0) {
                            j11 = C23890D4.f79826c;
                        }
                    } else {
                        if (i19 != 0) {
                            interfaceC4280i2 = InterfaceC4280i.a.f14547a;
                        }
                        if ((i11 & 4) != 0) {
                            i16 &= -897;
                            c24184r4M30448d = m30448d(c25613qMo31819i);
                        }
                        if (i14 != 0) {
                            z11 = true;
                        }
                        if (i17 != 0) {
                            j11 = C23890D4.f79826c;
                        }
                    }
                    c25613qMo31819i.m31918Z();
                    objMo31795A = c25613qMo31819i.mo31795A();
                    c26305a = InterfaceC25604n.a.f87992a;
                    if (objMo31795A == c26305a) {
                        objMo31795A = new C3584q();
                        c25613qMo31819i.mo31830t(objMo31795A);
                    }
                    c3584q = (C3584q) objMo31795A;
                    if ((i16 & 14) == 4) {
                        z14 = true;
                    } else {
                        z14 = false;
                    }
                    objMo31795A2 = c25613qMo31819i.mo31795A();
                    if (z14) {
                        objMo31795A2 = new a(interfaceC4709k, c3584q, null);
                        c25613qMo31819i.mo31830t(objMo31795A2);
                    } else {
                        objMo31795A2 = new a(interfaceC4709k, c3584q, null);
                        c25613qMo31819i.mo31830t(objMo31795A2);
                    }
                    C25555V.m31754g(interfaceC4709k, (InterfaceC21237p) objMo31795A2, c25613qMo31819i);
                    if (c3584q.isEmpty()) {
                        jM6475a = C4294h.m6475a(C4294h.m6477c(j11) / 2, 0.0f, 2, j11);
                    } else {
                        jM6475a = j11;
                    }
                    InterfaceC4280i interfaceC4280iM4872a2 = C3047s0.m4872a(C5589f1.m8204o(jM6475a, interfaceC4280i2), interfaceC4709k);
                    if (z11) {
                        j13 = c24184r4M30448d.f81497a;
                    } else {
                        j13 = c24184r4M30448d.f81502f;
                    }
                    C0953M.m1662c(C3058w.m4886b(interfaceC4280iM4872a2, j13, C24074d4.m30368b(C25234M.f86169k, c25613qMo31819i)), c25613qMo31819i);
                } else {
                    c25613qMo31819i.mo31803I();
                }
                interfaceC4280i3 = interfaceC4280i2;
                c24184r5 = c24184r4M30448d;
                z13 = z11;
                j12 = j11;
                c25550s0M31919a0 = c25613qMo31819i.m31919a0();
                if (c25550s0M31919a0 != null) {
                    c25550s0M31919a0.f87827d = new InterfaceC21237p() { // from class: w0.v4
                        @Override // p803oi.InterfaceC21237p
                        public final Object invoke(Object obj, Object obj2) {
                            ((Integer) obj2).getClass();
                            int iM16738m = C13017o.m16738m(i10 | 1);
                            long j14 = j12;
                            this.f81695a.m30452a(interfaceC4709k, interfaceC4280i3, c24184r5, z13, j14, (InterfaceC25604n) obj, iM16738m, i11);
                            return Unit.f64582a;
                        }
                    };
                }
            }
            c24184r4M30448d = c24184r4;
            i13 = i12 | i20;
            i14 = i11 & 8;
            if (i14 != 0) {
                i16 = i13 | 3072;
                z11 = z10;
            } else {
                z11 = z10;
                if (c25613qMo31819i.mo31813c(z11)) {
                    i15 = C16311C.ROLE_FLAG_ENHANCED_DIALOG_INTELLIGIBILITY;
                } else {
                    i15 = 1024;
                }
                i16 = i13 | i15;
            }
            i17 = i11 & 16;
            if (i17 != 0) {
                if ((i10 & 24576) == 0) {
                    j11 = j10;
                    if (c25613qMo31819i.mo31816f(j11)) {
                        i18 = C16311C.ROLE_FLAG_HAS_CHAPTER_TRACK;
                    } else {
                        i18 = C16311C.ROLE_FLAG_EASY_TO_READ;
                    }
                    i16 |= i18;
                }
                if ((74899 & i16) != 74898) {
                    z12 = true;
                } else {
                    z12 = false;
                }
                if (c25613qMo31819i.mo31829s(i16 & 1, z12)) {
                    c25613qMo31819i.m31941z0();
                    if ((i10 & 1) != 0) {
                        if (i19 != 0) {
                            interfaceC4280i2 = InterfaceC4280i.a.f14547a;
                        }
                        if ((i11 & 4) != 0) {
                            i16 &= -897;
                            c24184r4M30448d = m30448d(c25613qMo31819i);
                        }
                        if (i14 != 0) {
                            z11 = true;
                        }
                        if (i17 != 0) {
                            j11 = C23890D4.f79826c;
                        }
                    } else {
                        if (i19 != 0) {
                            interfaceC4280i2 = InterfaceC4280i.a.f14547a;
                        }
                        if ((i11 & 4) != 0) {
                            i16 &= -897;
                            c24184r4M30448d = m30448d(c25613qMo31819i);
                        }
                        if (i14 != 0) {
                            z11 = true;
                        }
                        if (i17 != 0) {
                            j11 = C23890D4.f79826c;
                        }
                    }
                    c25613qMo31819i.m31918Z();
                    objMo31795A = c25613qMo31819i.mo31795A();
                    c26305a = InterfaceC25604n.a.f87992a;
                    if (objMo31795A == c26305a) {
                        objMo31795A = new C3584q();
                        c25613qMo31819i.mo31830t(objMo31795A);
                    }
                    c3584q = (C3584q) objMo31795A;
                    if ((i16 & 14) == 4) {
                        z14 = true;
                    } else {
                        z14 = false;
                    }
                    objMo31795A2 = c25613qMo31819i.mo31795A();
                    if (z14) {
                        objMo31795A2 = new a(interfaceC4709k, c3584q, null);
                        c25613qMo31819i.mo31830t(objMo31795A2);
                    } else {
                        objMo31795A2 = new a(interfaceC4709k, c3584q, null);
                        c25613qMo31819i.mo31830t(objMo31795A2);
                    }
                    C25555V.m31754g(interfaceC4709k, (InterfaceC21237p) objMo31795A2, c25613qMo31819i);
                    if (c3584q.isEmpty()) {
                        jM6475a = C4294h.m6475a(C4294h.m6477c(j11) / 2, 0.0f, 2, j11);
                    } else {
                        jM6475a = j11;
                    }
                    InterfaceC4280i interfaceC4280iM4872a3 = C3047s0.m4872a(C5589f1.m8204o(jM6475a, interfaceC4280i2), interfaceC4709k);
                    if (z11) {
                        j13 = c24184r4M30448d.f81497a;
                    } else {
                        j13 = c24184r4M30448d.f81502f;
                    }
                    C0953M.m1662c(C3058w.m4886b(interfaceC4280iM4872a3, j13, C24074d4.m30368b(C25234M.f86169k, c25613qMo31819i)), c25613qMo31819i);
                } else {
                    c25613qMo31819i.mo31803I();
                }
                interfaceC4280i3 = interfaceC4280i2;
                c24184r5 = c24184r4M30448d;
                z13 = z11;
                j12 = j11;
                c25550s0M31919a0 = c25613qMo31819i.m31919a0();
                if (c25550s0M31919a0 != null) {
                    c25550s0M31919a0.f87827d = new InterfaceC21237p() { // from class: w0.v4
                        @Override // p803oi.InterfaceC21237p
                        public final Object invoke(Object obj, Object obj2) {
                            ((Integer) obj2).getClass();
                            int iM16738m = C13017o.m16738m(i10 | 1);
                            long j14 = j12;
                            this.f81695a.m30452a(interfaceC4709k, interfaceC4280i3, c24184r5, z13, j14, (InterfaceC25604n) obj, iM16738m, i11);
                            return Unit.f64582a;
                        }
                    };
                }
            }
            i16 |= 24576;
            j11 = j10;
            if ((74899 & i16) != 74898) {
                z12 = true;
            } else {
                z12 = false;
            }
            if (c25613qMo31819i.mo31829s(i16 & 1, z12)) {
                c25613qMo31819i.m31941z0();
                if ((i10 & 1) != 0) {
                    if (i19 != 0) {
                        interfaceC4280i2 = InterfaceC4280i.a.f14547a;
                    }
                    if ((i11 & 4) != 0) {
                        i16 &= -897;
                        c24184r4M30448d = m30448d(c25613qMo31819i);
                    }
                    if (i14 != 0) {
                        z11 = true;
                    }
                    if (i17 != 0) {
                        j11 = C23890D4.f79826c;
                    }
                } else {
                    if (i19 != 0) {
                        interfaceC4280i2 = InterfaceC4280i.a.f14547a;
                    }
                    if ((i11 & 4) != 0) {
                        i16 &= -897;
                        c24184r4M30448d = m30448d(c25613qMo31819i);
                    }
                    if (i14 != 0) {
                        z11 = true;
                    }
                    if (i17 != 0) {
                        j11 = C23890D4.f79826c;
                    }
                }
                c25613qMo31819i.m31918Z();
                objMo31795A = c25613qMo31819i.mo31795A();
                c26305a = InterfaceC25604n.a.f87992a;
                if (objMo31795A == c26305a) {
                    objMo31795A = new C3584q();
                    c25613qMo31819i.mo31830t(objMo31795A);
                }
                c3584q = (C3584q) objMo31795A;
                if ((i16 & 14) == 4) {
                    z14 = true;
                } else {
                    z14 = false;
                }
                objMo31795A2 = c25613qMo31819i.mo31795A();
                if (z14) {
                    objMo31795A2 = new a(interfaceC4709k, c3584q, null);
                    c25613qMo31819i.mo31830t(objMo31795A2);
                } else {
                    objMo31795A2 = new a(interfaceC4709k, c3584q, null);
                    c25613qMo31819i.mo31830t(objMo31795A2);
                }
                C25555V.m31754g(interfaceC4709k, (InterfaceC21237p) objMo31795A2, c25613qMo31819i);
                if (c3584q.isEmpty()) {
                    jM6475a = C4294h.m6475a(C4294h.m6477c(j11) / 2, 0.0f, 2, j11);
                } else {
                    jM6475a = j11;
                }
                InterfaceC4280i interfaceC4280iM4872a4 = C3047s0.m4872a(C5589f1.m8204o(jM6475a, interfaceC4280i2), interfaceC4709k);
                if (z11) {
                    j13 = c24184r4M30448d.f81497a;
                } else {
                    j13 = c24184r4M30448d.f81502f;
                }
                C0953M.m1662c(C3058w.m4886b(interfaceC4280iM4872a4, j13, C24074d4.m30368b(C25234M.f86169k, c25613qMo31819i)), c25613qMo31819i);
            } else {
                c25613qMo31819i.mo31803I();
            }
            interfaceC4280i3 = interfaceC4280i2;
            c24184r5 = c24184r4M30448d;
            z13 = z11;
            j12 = j11;
            c25550s0M31919a0 = c25613qMo31819i.m31919a0();
            if (c25550s0M31919a0 != null) {
                c25550s0M31919a0.f87827d = new InterfaceC21237p() { // from class: w0.v4
                    @Override // p803oi.InterfaceC21237p
                    public final Object invoke(Object obj, Object obj2) {
                        ((Integer) obj2).getClass();
                        int iM16738m = C13017o.m16738m(i10 | 1);
                        long j14 = j12;
                        this.f81695a.m30452a(interfaceC4709k, interfaceC4280i3, c24184r5, z13, j14, (InterfaceC25604n) obj, iM16738m, i11);
                        return Unit.f64582a;
                    }
                };
            }
        }
        i12 |= 48;
        interfaceC4280i2 = interfaceC4280i;
        if ((i11 & 4) == 0) {
            c24184r4M30448d = c24184r4;
            if (c25613qMo31819i.mo31809O(c24184r4M30448d)) {
            }
            i13 = i12 | i20;
            i14 = i11 & 8;
            if (i14 != 0) {
                i16 = i13 | 3072;
                z11 = z10;
            } else {
                z11 = z10;
                if (c25613qMo31819i.mo31813c(z11)) {
                    i15 = C16311C.ROLE_FLAG_ENHANCED_DIALOG_INTELLIGIBILITY;
                } else {
                    i15 = 1024;
                }
                i16 = i13 | i15;
            }
            i17 = i11 & 16;
            if (i17 != 0) {
                if ((i10 & 24576) == 0) {
                    j11 = j10;
                    if (c25613qMo31819i.mo31816f(j11)) {
                        i18 = C16311C.ROLE_FLAG_HAS_CHAPTER_TRACK;
                    } else {
                        i18 = C16311C.ROLE_FLAG_EASY_TO_READ;
                    }
                    i16 |= i18;
                }
                if ((74899 & i16) != 74898) {
                    z12 = true;
                } else {
                    z12 = false;
                }
                if (c25613qMo31819i.mo31829s(i16 & 1, z12)) {
                    c25613qMo31819i.m31941z0();
                    if ((i10 & 1) != 0) {
                        if (i19 != 0) {
                            interfaceC4280i2 = InterfaceC4280i.a.f14547a;
                        }
                        if ((i11 & 4) != 0) {
                            i16 &= -897;
                            c24184r4M30448d = m30448d(c25613qMo31819i);
                        }
                        if (i14 != 0) {
                            z11 = true;
                        }
                        if (i17 != 0) {
                            j11 = C23890D4.f79826c;
                        }
                    } else {
                        if (i19 != 0) {
                            interfaceC4280i2 = InterfaceC4280i.a.f14547a;
                        }
                        if ((i11 & 4) != 0) {
                            i16 &= -897;
                            c24184r4M30448d = m30448d(c25613qMo31819i);
                        }
                        if (i14 != 0) {
                            z11 = true;
                        }
                        if (i17 != 0) {
                            j11 = C23890D4.f79826c;
                        }
                    }
                    c25613qMo31819i.m31918Z();
                    objMo31795A = c25613qMo31819i.mo31795A();
                    c26305a = InterfaceC25604n.a.f87992a;
                    if (objMo31795A == c26305a) {
                        objMo31795A = new C3584q();
                        c25613qMo31819i.mo31830t(objMo31795A);
                    }
                    c3584q = (C3584q) objMo31795A;
                    if ((i16 & 14) == 4) {
                        z14 = true;
                    } else {
                        z14 = false;
                    }
                    objMo31795A2 = c25613qMo31819i.mo31795A();
                    if (z14) {
                        objMo31795A2 = new a(interfaceC4709k, c3584q, null);
                        c25613qMo31819i.mo31830t(objMo31795A2);
                    } else {
                        objMo31795A2 = new a(interfaceC4709k, c3584q, null);
                        c25613qMo31819i.mo31830t(objMo31795A2);
                    }
                    C25555V.m31754g(interfaceC4709k, (InterfaceC21237p) objMo31795A2, c25613qMo31819i);
                    if (c3584q.isEmpty()) {
                        jM6475a = C4294h.m6475a(C4294h.m6477c(j11) / 2, 0.0f, 2, j11);
                    } else {
                        jM6475a = j11;
                    }
                    InterfaceC4280i interfaceC4280iM4872a5 = C3047s0.m4872a(C5589f1.m8204o(jM6475a, interfaceC4280i2), interfaceC4709k);
                    if (z11) {
                        j13 = c24184r4M30448d.f81497a;
                    } else {
                        j13 = c24184r4M30448d.f81502f;
                    }
                    C0953M.m1662c(C3058w.m4886b(interfaceC4280iM4872a5, j13, C24074d4.m30368b(C25234M.f86169k, c25613qMo31819i)), c25613qMo31819i);
                } else {
                    c25613qMo31819i.mo31803I();
                }
                interfaceC4280i3 = interfaceC4280i2;
                c24184r5 = c24184r4M30448d;
                z13 = z11;
                j12 = j11;
                c25550s0M31919a0 = c25613qMo31819i.m31919a0();
                if (c25550s0M31919a0 != null) {
                    c25550s0M31919a0.f87827d = new InterfaceC21237p() { // from class: w0.v4
                        @Override // p803oi.InterfaceC21237p
                        public final Object invoke(Object obj, Object obj2) {
                            ((Integer) obj2).getClass();
                            int iM16738m = C13017o.m16738m(i10 | 1);
                            long j14 = j12;
                            this.f81695a.m30452a(interfaceC4709k, interfaceC4280i3, c24184r5, z13, j14, (InterfaceC25604n) obj, iM16738m, i11);
                            return Unit.f64582a;
                        }
                    };
                }
            }
            i16 |= 24576;
            j11 = j10;
            if ((74899 & i16) != 74898) {
                z12 = true;
            } else {
                z12 = false;
            }
            if (c25613qMo31819i.mo31829s(i16 & 1, z12)) {
                c25613qMo31819i.m31941z0();
                if ((i10 & 1) != 0) {
                    if (i19 != 0) {
                        interfaceC4280i2 = InterfaceC4280i.a.f14547a;
                    }
                    if ((i11 & 4) != 0) {
                        i16 &= -897;
                        c24184r4M30448d = m30448d(c25613qMo31819i);
                    }
                    if (i14 != 0) {
                        z11 = true;
                    }
                    if (i17 != 0) {
                        j11 = C23890D4.f79826c;
                    }
                } else {
                    if (i19 != 0) {
                        interfaceC4280i2 = InterfaceC4280i.a.f14547a;
                    }
                    if ((i11 & 4) != 0) {
                        i16 &= -897;
                        c24184r4M30448d = m30448d(c25613qMo31819i);
                    }
                    if (i14 != 0) {
                        z11 = true;
                    }
                    if (i17 != 0) {
                        j11 = C23890D4.f79826c;
                    }
                }
                c25613qMo31819i.m31918Z();
                objMo31795A = c25613qMo31819i.mo31795A();
                c26305a = InterfaceC25604n.a.f87992a;
                if (objMo31795A == c26305a) {
                    objMo31795A = new C3584q();
                    c25613qMo31819i.mo31830t(objMo31795A);
                }
                c3584q = (C3584q) objMo31795A;
                if ((i16 & 14) == 4) {
                    z14 = true;
                } else {
                    z14 = false;
                }
                objMo31795A2 = c25613qMo31819i.mo31795A();
                if (z14) {
                    objMo31795A2 = new a(interfaceC4709k, c3584q, null);
                    c25613qMo31819i.mo31830t(objMo31795A2);
                } else {
                    objMo31795A2 = new a(interfaceC4709k, c3584q, null);
                    c25613qMo31819i.mo31830t(objMo31795A2);
                }
                C25555V.m31754g(interfaceC4709k, (InterfaceC21237p) objMo31795A2, c25613qMo31819i);
                if (c3584q.isEmpty()) {
                    jM6475a = C4294h.m6475a(C4294h.m6477c(j11) / 2, 0.0f, 2, j11);
                } else {
                    jM6475a = j11;
                }
                InterfaceC4280i interfaceC4280iM4872a6 = C3047s0.m4872a(C5589f1.m8204o(jM6475a, interfaceC4280i2), interfaceC4709k);
                if (z11) {
                    j13 = c24184r4M30448d.f81497a;
                } else {
                    j13 = c24184r4M30448d.f81502f;
                }
                C0953M.m1662c(C3058w.m4886b(interfaceC4280iM4872a6, j13, C24074d4.m30368b(C25234M.f86169k, c25613qMo31819i)), c25613qMo31819i);
            } else {
                c25613qMo31819i.mo31803I();
            }
            interfaceC4280i3 = interfaceC4280i2;
            c24184r5 = c24184r4M30448d;
            z13 = z11;
            j12 = j11;
            c25550s0M31919a0 = c25613qMo31819i.m31919a0();
            if (c25550s0M31919a0 != null) {
                c25550s0M31919a0.f87827d = new InterfaceC21237p() { // from class: w0.v4
                    @Override // p803oi.InterfaceC21237p
                    public final Object invoke(Object obj, Object obj2) {
                        ((Integer) obj2).getClass();
                        int iM16738m = C13017o.m16738m(i10 | 1);
                        long j14 = j12;
                        this.f81695a.m30452a(interfaceC4709k, interfaceC4280i3, c24184r5, z13, j14, (InterfaceC25604n) obj, iM16738m, i11);
                        return Unit.f64582a;
                    }
                };
            }
        }
        c24184r4M30448d = c24184r4;
        i13 = i12 | i20;
        i14 = i11 & 8;
        if (i14 != 0) {
            i16 = i13 | 3072;
            z11 = z10;
        } else {
            z11 = z10;
            if (c25613qMo31819i.mo31813c(z11)) {
                i15 = C16311C.ROLE_FLAG_ENHANCED_DIALOG_INTELLIGIBILITY;
            } else {
                i15 = 1024;
            }
            i16 = i13 | i15;
        }
        i17 = i11 & 16;
        if (i17 != 0) {
            if ((i10 & 24576) == 0) {
                j11 = j10;
                if (c25613qMo31819i.mo31816f(j11)) {
                    i18 = C16311C.ROLE_FLAG_HAS_CHAPTER_TRACK;
                } else {
                    i18 = C16311C.ROLE_FLAG_EASY_TO_READ;
                }
                i16 |= i18;
            }
            if ((74899 & i16) != 74898) {
                z12 = true;
            } else {
                z12 = false;
            }
            if (c25613qMo31819i.mo31829s(i16 & 1, z12)) {
                c25613qMo31819i.m31941z0();
                if ((i10 & 1) != 0) {
                    if (i19 != 0) {
                        interfaceC4280i2 = InterfaceC4280i.a.f14547a;
                    }
                    if ((i11 & 4) != 0) {
                        i16 &= -897;
                        c24184r4M30448d = m30448d(c25613qMo31819i);
                    }
                    if (i14 != 0) {
                        z11 = true;
                    }
                    if (i17 != 0) {
                        j11 = C23890D4.f79826c;
                    }
                } else {
                    if (i19 != 0) {
                        interfaceC4280i2 = InterfaceC4280i.a.f14547a;
                    }
                    if ((i11 & 4) != 0) {
                        i16 &= -897;
                        c24184r4M30448d = m30448d(c25613qMo31819i);
                    }
                    if (i14 != 0) {
                        z11 = true;
                    }
                    if (i17 != 0) {
                        j11 = C23890D4.f79826c;
                    }
                }
                c25613qMo31819i.m31918Z();
                objMo31795A = c25613qMo31819i.mo31795A();
                c26305a = InterfaceC25604n.a.f87992a;
                if (objMo31795A == c26305a) {
                    objMo31795A = new C3584q();
                    c25613qMo31819i.mo31830t(objMo31795A);
                }
                c3584q = (C3584q) objMo31795A;
                if ((i16 & 14) == 4) {
                    z14 = true;
                } else {
                    z14 = false;
                }
                objMo31795A2 = c25613qMo31819i.mo31795A();
                if (z14) {
                    objMo31795A2 = new a(interfaceC4709k, c3584q, null);
                    c25613qMo31819i.mo31830t(objMo31795A2);
                } else {
                    objMo31795A2 = new a(interfaceC4709k, c3584q, null);
                    c25613qMo31819i.mo31830t(objMo31795A2);
                }
                C25555V.m31754g(interfaceC4709k, (InterfaceC21237p) objMo31795A2, c25613qMo31819i);
                if (c3584q.isEmpty()) {
                    jM6475a = C4294h.m6475a(C4294h.m6477c(j11) / 2, 0.0f, 2, j11);
                } else {
                    jM6475a = j11;
                }
                InterfaceC4280i interfaceC4280iM4872a7 = C3047s0.m4872a(C5589f1.m8204o(jM6475a, interfaceC4280i2), interfaceC4709k);
                if (z11) {
                    j13 = c24184r4M30448d.f81497a;
                } else {
                    j13 = c24184r4M30448d.f81502f;
                }
                C0953M.m1662c(C3058w.m4886b(interfaceC4280iM4872a7, j13, C24074d4.m30368b(C25234M.f86169k, c25613qMo31819i)), c25613qMo31819i);
            } else {
                c25613qMo31819i.mo31803I();
            }
            interfaceC4280i3 = interfaceC4280i2;
            c24184r5 = c24184r4M30448d;
            z13 = z11;
            j12 = j11;
            c25550s0M31919a0 = c25613qMo31819i.m31919a0();
            if (c25550s0M31919a0 != null) {
                c25550s0M31919a0.f87827d = new InterfaceC21237p() { // from class: w0.v4
                    @Override // p803oi.InterfaceC21237p
                    public final Object invoke(Object obj, Object obj2) {
                        ((Integer) obj2).getClass();
                        int iM16738m = C13017o.m16738m(i10 | 1);
                        long j14 = j12;
                        this.f81695a.m30452a(interfaceC4709k, interfaceC4280i3, c24184r5, z13, j14, (InterfaceC25604n) obj, iM16738m, i11);
                        return Unit.f64582a;
                    }
                };
            }
        }
        i16 |= 24576;
        j11 = j10;
        if ((74899 & i16) != 74898) {
            z12 = true;
        } else {
            z12 = false;
        }
        if (c25613qMo31819i.mo31829s(i16 & 1, z12)) {
            c25613qMo31819i.m31941z0();
            if ((i10 & 1) != 0) {
                if (i19 != 0) {
                    interfaceC4280i2 = InterfaceC4280i.a.f14547a;
                }
                if ((i11 & 4) != 0) {
                    i16 &= -897;
                    c24184r4M30448d = m30448d(c25613qMo31819i);
                }
                if (i14 != 0) {
                    z11 = true;
                }
                if (i17 != 0) {
                    j11 = C23890D4.f79826c;
                }
            } else {
                if (i19 != 0) {
                    interfaceC4280i2 = InterfaceC4280i.a.f14547a;
                }
                if ((i11 & 4) != 0) {
                    i16 &= -897;
                    c24184r4M30448d = m30448d(c25613qMo31819i);
                }
                if (i14 != 0) {
                    z11 = true;
                }
                if (i17 != 0) {
                    j11 = C23890D4.f79826c;
                }
            }
            c25613qMo31819i.m31918Z();
            objMo31795A = c25613qMo31819i.mo31795A();
            c26305a = InterfaceC25604n.a.f87992a;
            if (objMo31795A == c26305a) {
                objMo31795A = new C3584q();
                c25613qMo31819i.mo31830t(objMo31795A);
            }
            c3584q = (C3584q) objMo31795A;
            if ((i16 & 14) == 4) {
                z14 = true;
            } else {
                z14 = false;
            }
            objMo31795A2 = c25613qMo31819i.mo31795A();
            if (z14) {
                objMo31795A2 = new a(interfaceC4709k, c3584q, null);
                c25613qMo31819i.mo31830t(objMo31795A2);
            } else {
                objMo31795A2 = new a(interfaceC4709k, c3584q, null);
                c25613qMo31819i.mo31830t(objMo31795A2);
            }
            C25555V.m31754g(interfaceC4709k, (InterfaceC21237p) objMo31795A2, c25613qMo31819i);
            if (c3584q.isEmpty()) {
                jM6475a = C4294h.m6475a(C4294h.m6477c(j11) / 2, 0.0f, 2, j11);
            } else {
                jM6475a = j11;
            }
            InterfaceC4280i interfaceC4280iM4872a8 = C3047s0.m4872a(C5589f1.m8204o(jM6475a, interfaceC4280i2), interfaceC4709k);
            if (z11) {
                j13 = c24184r4M30448d.f81497a;
            } else {
                j13 = c24184r4M30448d.f81502f;
            }
            C0953M.m1662c(C3058w.m4886b(interfaceC4280iM4872a8, j13, C24074d4.m30368b(C25234M.f86169k, c25613qMo31819i)), c25613qMo31819i);
        } else {
            c25613qMo31819i.mo31803I();
        }
        interfaceC4280i3 = interfaceC4280i2;
        c24184r5 = c24184r4M30448d;
        z13 = z11;
        j12 = j11;
        c25550s0M31919a0 = c25613qMo31819i.m31919a0();
        if (c25550s0M31919a0 != null) {
            c25550s0M31919a0.f87827d = new InterfaceC21237p() { // from class: w0.v4
                @Override // p803oi.InterfaceC21237p
                public final Object invoke(Object obj, Object obj2) {
                    ((Integer) obj2).getClass();
                    int iM16738m = C13017o.m16738m(i10 | 1);
                    long j14 = j12;
                    this.f81695a.m30452a(interfaceC4709k, interfaceC4280i3, c24184r5, z13, j14, (InterfaceC25604n) obj, iM16738m, i11);
                    return Unit.f64582a;
                }
            };
        }
    }

    /* JADX WARN: Code duplicated, block: B:103:0x012d  */
    /* JADX WARN: Code duplicated, block: B:106:0x0136  */
    /* JADX WARN: Code duplicated, block: B:109:0x0179  */
    /* JADX WARN: Code duplicated, block: B:112:0x0188  */
    /* JADX WARN: Code duplicated, block: B:114:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:23:0x0042  */
    /* JADX WARN: Code duplicated, block: B:25:0x0048  */
    /* JADX WARN: Code duplicated, block: B:26:0x004a  */
    /* JADX WARN: Code duplicated, block: B:30:0x0053  */
    /* JADX WARN: Code duplicated, block: B:32:0x0059  */
    /* JADX WARN: Code duplicated, block: B:33:0x005b  */
    /* JADX WARN: Code duplicated, block: B:37:0x0062  */
    /* JADX WARN: Code duplicated, block: B:39:0x0066  */
    /* JADX WARN: Code duplicated, block: B:41:0x006e  */
    /* JADX WARN: Code duplicated, block: B:42:0x0071  */
    /* JADX WARN: Code duplicated, block: B:45:0x0077  */
    /* JADX WARN: Code duplicated, block: B:48:0x0080  */
    /* JADX WARN: Code duplicated, block: B:50:0x0086  */
    /* JADX WARN: Code duplicated, block: B:52:0x008b  */
    /* JADX WARN: Code duplicated, block: B:54:0x0093  */
    /* JADX WARN: Code duplicated, block: B:55:0x0096  */
    /* JADX WARN: Code duplicated, block: B:59:0x00a1  */
    /* JADX WARN: Code duplicated, block: B:61:0x00a9  */
    /* JADX WARN: Code duplicated, block: B:62:0x00ac  */
    /* JADX WARN: Code duplicated, block: B:64:0x00b0  */
    /* JADX WARN: Code duplicated, block: B:67:0x00bd  */
    /* JADX WARN: Code duplicated, block: B:68:0x00bf  */
    /* JADX WARN: Code duplicated, block: B:71:0x00c9  */
    /* JADX WARN: Code duplicated, block: B:73:0x00d3  */
    /* JADX WARN: Code duplicated, block: B:80:0x00ea A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:81:0x00ec  */
    /* JADX WARN: Code duplicated, block: B:82:0x00ef  */
    /* JADX WARN: Code duplicated, block: B:85:0x00f6  */
    /* JADX WARN: Code duplicated, block: B:87:0x00fc  */
    /* JADX WARN: Code duplicated, block: B:89:0x0102  */
    /* JADX WARN: Code duplicated, block: B:95:0x010e  */
    /* JADX WARN: Code duplicated, block: B:98:0x0118 A[ADDED_TO_REGION] */
    /* JADX WARN: Code duplicated, block: B:99:0x011a  */
    /* JADX INFO: renamed from: b */
    public final void m30453b(final C23953M4 c23953m4, InterfaceC4280i interfaceC4280i, final boolean z10, final C24184r4 c24184r4, InterfaceC21237p<? super InterfaceC7568e, ? super C6543c, Unit> interfaceC21237p, InterfaceC21238q<? super InterfaceC7568e, ? super C6543c, ? super C7017y, Unit> interfaceC21238q, float f10, float f11, InterfaceC25604n interfaceC25604n, final int i10, final int i11) {
        int i12;
        final InterfaceC4280i interfaceC4280i2;
        final InterfaceC21237p<? super InterfaceC7568e, ? super C6543c, Unit> interfaceC21237p2;
        int i13;
        int i14;
        float f12;
        int i15;
        int i16;
        C24233y4 c24233y4;
        boolean z11;
        final InterfaceC21238q<? super InterfaceC7568e, ? super C6543c, ? super C7017y, Unit> interfaceC21238q2;
        final float f13;
        final float f14;
        C25550S0 c25550s0M31919a0;
        InterfaceC4280i interfaceC4280i3;
        int i17;
        InterfaceC25604n.a.C26305a c26305a;
        Object objMo31795A;
        InterfaceC21237p<? super InterfaceC7568e, ? super C6543c, Unit> interfaceC21237p3;
        float f15;
        float f16;
        InterfaceC21238q<? super InterfaceC7568e, ? super C6543c, ? super C7017y, Unit> interfaceC21238q3;
        boolean z12;
        Object objMo31795A2;
        int i18;
        int i19;
        int i20;
        int i21;
        C25613q c25613qMo31819i = interfaceC25604n.mo31819i(49984771);
        if ((i10 & 6) == 0) {
            i12 = (c25613qMo31819i.mo31797C(c23953m4) ? 4 : 2) | i10;
        } else {
            i12 = i10;
        }
        int i22 = i11 & 2;
        if (i22 == 0) {
            if ((i10 & 48) == 0) {
                interfaceC4280i2 = interfaceC4280i;
                i12 |= c25613qMo31819i.mo31809O(interfaceC4280i2) ? 32 : 16;
            }
            if ((i10 & C13449BR.showDescription) == 0) {
                if (c25613qMo31819i.mo31813c(z10)) {
                    i21 = 256;
                } else {
                    i21 = 128;
                }
                i12 |= i21;
            }
            if ((i10 & 3072) == 0) {
                if (c25613qMo31819i.mo31809O(c24184r4)) {
                    i20 = 2048;
                } else {
                    i20 = 1024;
                }
                i12 |= i20;
            }
            if ((i10 & 24576) == 0) {
                if ((i11 & 16) == 0) {
                    interfaceC21237p2 = interfaceC21237p;
                    if (c25613qMo31819i.mo31797C(interfaceC21237p2)) {
                        i19 = C16311C.ROLE_FLAG_HAS_CHAPTER_TRACK;
                    }
                    i12 |= i19;
                } else {
                    interfaceC21237p2 = interfaceC21237p;
                }
                i19 = C16311C.ROLE_FLAG_EASY_TO_READ;
                i12 |= i19;
            } else {
                interfaceC21237p2 = interfaceC21237p;
            }
            i13 = 196608 | i12;
            i14 = i11 & 64;
            if (i14 != 0) {
                if ((1572864 & i10) == 0) {
                    f12 = f10;
                    if (c25613qMo31819i.mo31814d(f12)) {
                        i15 = 1048576;
                    } else {
                        i15 = 524288;
                    }
                    i13 |= i15;
                }
                i16 = i13 | 12582912;
                if ((100663296 & i10) == 0) {
                    c24233y4 = this;
                    if (c25613qMo31819i.mo31809O(c24233y4)) {
                        i18 = 67108864;
                    } else {
                        i18 = 33554432;
                    }
                    i16 |= i18;
                } else {
                    c24233y4 = this;
                }
                if ((38347923 & i16) != 38347922) {
                    z11 = true;
                } else {
                    z11 = false;
                }
                if (c25613qMo31819i.mo31829s(i16 & 1, z11)) {
                    c25613qMo31819i.m31941z0();
                    if ((i10 & 1) != 0 || c25613qMo31819i.m31925g0()) {
                        if (i22 != 0) {
                            interfaceC4280i3 = InterfaceC4280i.a.f14547a;
                        } else {
                            interfaceC4280i3 = interfaceC4280i2;
                        }
                        i17 = i11 & 16;
                        c26305a = InterfaceC25604n.a.f87992a;
                        if (i17 != 0) {
                            z12 = ((((i16 & 7168) ^ 3072) <= 2048 && c25613qMo31819i.mo31809O(c24184r4)) || (i16 & 3072) == 2048) | ((i16 & 896) == 256);
                            objMo31795A2 = c25613qMo31819i.mo31795A();
                            if (z12 || objMo31795A2 == c26305a) {
                                objMo31795A2 = new InterfaceC21237p() { // from class: w0.t4
                                    @Override // p803oi.InterfaceC21237p
                                    public final Object invoke(Object obj, Object obj2) {
                                        InterfaceC7568e interfaceC7568e = (InterfaceC7568e) obj;
                                        C24233y4 c24233y5 = C24233y4.f81821a;
                                        InterfaceC7568e.m10045k1(interfaceC7568e, c24184r4.m30431a(z10, true), interfaceC7568e.mo6312A1(C24233y4.f81822b) / 2.0f, ((C6543c) obj2).f22019a, null, null, 0, 120);
                                        return Unit.f64582a;
                                    }
                                };
                                c25613qMo31819i.mo31830t(objMo31795A2);
                            }
                            i16 &= -57345;
                            interfaceC21237p2 = (InterfaceC21237p) objMo31795A2;
                        }
                        objMo31795A = c25613qMo31819i.mo31795A();
                        if (objMo31795A == c26305a) {
                            objMo31795A = b.f81829a;
                            c25613qMo31819i.mo31830t(objMo31795A);
                        }
                        InterfaceC21238q<? super InterfaceC7568e, ? super C6543c, ? super C7017y, Unit> interfaceC21238q4 = (InterfaceC21238q) objMo31795A;
                        if (i14 != 0) {
                            f12 = C23890D4.f79827d;
                        }
                        interfaceC21237p3 = interfaceC21237p2;
                        f15 = C23890D4.f79828e;
                        f16 = f12;
                        interfaceC21238q3 = interfaceC21238q4;
                    } else {
                        c25613qMo31819i.mo31803I();
                        if ((i11 & 16) != 0) {
                            i16 &= -57345;
                        }
                        f15 = f11;
                        f16 = f12;
                        interfaceC4280i3 = interfaceC4280i2;
                        interfaceC21237p3 = interfaceC21237p2;
                        interfaceC21238q3 = interfaceC21238q;
                    }
                    c25613qMo31819i.m31918Z();
                    int i23 = i16 << 3;
                    c24233y4.m30454c(c23953m4, interfaceC4280i3, z10, c24184r4, interfaceC21237p3, interfaceC21238q3, f16, f15, c25613qMo31819i, (i16 & 14) | 805306416 | (i23 & 896) | (i23 & 7168) | (57344 & i23) | (458752 & i23) | (3670016 & i23) | (29360128 & i23) | (i23 & 234881024), ((i16 >> 21) & 112) | 6);
                    interfaceC4280i2 = interfaceC4280i3;
                    f14 = f15;
                    f13 = f16;
                    interfaceC21238q2 = interfaceC21238q3;
                    interfaceC21237p2 = interfaceC21237p3;
                } else {
                    c25613qMo31819i.mo31803I();
                    interfaceC21238q2 = interfaceC21238q;
                    f13 = f12;
                    f14 = f11;
                }
                c25550s0M31919a0 = c25613qMo31819i.m31919a0();
                if (c25550s0M31919a0 != null) {
                    c25550s0M31919a0.f87827d = new InterfaceC21237p() { // from class: w0.u4
                        @Override // p803oi.InterfaceC21237p
                        public final Object invoke(Object obj, Object obj2) {
                            ((Integer) obj2).getClass();
                            int iM16738m = C13017o.m16738m(i10 | 1);
                            float f17 = f14;
                            this.f81624a.m30453b(c23953m4, interfaceC4280i2, z10, c24184r4, interfaceC21237p2, interfaceC21238q2, f13, f17, (InterfaceC25604n) obj, iM16738m, i11);
                            return Unit.f64582a;
                        }
                    };
                }
            }
            i13 = 1769472 | i12;
            f12 = f10;
            i16 = i13 | 12582912;
            if ((100663296 & i10) == 0) {
                c24233y4 = this;
                if (c25613qMo31819i.mo31809O(c24233y4)) {
                    i18 = 67108864;
                } else {
                    i18 = 33554432;
                }
                i16 |= i18;
            } else {
                c24233y4 = this;
            }
            if ((38347923 & i16) != 38347922) {
                z11 = true;
            } else {
                z11 = false;
            }
            if (c25613qMo31819i.mo31829s(i16 & 1, z11)) {
                c25613qMo31819i.m31941z0();
                if ((i10 & 1) != 0) {
                    if (i22 != 0) {
                        interfaceC4280i3 = InterfaceC4280i.a.f14547a;
                    } else {
                        interfaceC4280i3 = interfaceC4280i2;
                    }
                    i17 = i11 & 16;
                    c26305a = InterfaceC25604n.a.f87992a;
                    if (i17 != 0) {
                        z12 = ((((i16 & 7168) ^ 3072) <= 2048 && c25613qMo31819i.mo31809O(c24184r4)) || (i16 & 3072) == 2048) | ((i16 & 896) == 256);
                        objMo31795A2 = c25613qMo31819i.mo31795A();
                        if (z12) {
                            objMo31795A2 = new InterfaceC21237p() { // from class: w0.t4
                                @Override // p803oi.InterfaceC21237p
                                public final Object invoke(Object obj, Object obj2) {
                                    InterfaceC7568e interfaceC7568e = (InterfaceC7568e) obj;
                                    C24233y4 c24233y5 = C24233y4.f81821a;
                                    InterfaceC7568e.m10045k1(interfaceC7568e, c24184r4.m30431a(z10, true), interfaceC7568e.mo6312A1(C24233y4.f81822b) / 2.0f, ((C6543c) obj2).f22019a, null, null, 0, 120);
                                    return Unit.f64582a;
                                }
                            };
                            c25613qMo31819i.mo31830t(objMo31795A2);
                        } else {
                            objMo31795A2 = new InterfaceC21237p() { // from class: w0.t4
                                @Override // p803oi.InterfaceC21237p
                                public final Object invoke(Object obj, Object obj2) {
                                    InterfaceC7568e interfaceC7568e = (InterfaceC7568e) obj;
                                    C24233y4 c24233y5 = C24233y4.f81821a;
                                    InterfaceC7568e.m10045k1(interfaceC7568e, c24184r4.m30431a(z10, true), interfaceC7568e.mo6312A1(C24233y4.f81822b) / 2.0f, ((C6543c) obj2).f22019a, null, null, 0, 120);
                                    return Unit.f64582a;
                                }
                            };
                            c25613qMo31819i.mo31830t(objMo31795A2);
                        }
                        i16 &= -57345;
                        interfaceC21237p2 = (InterfaceC21237p) objMo31795A2;
                    }
                    objMo31795A = c25613qMo31819i.mo31795A();
                    if (objMo31795A == c26305a) {
                        objMo31795A = b.f81829a;
                        c25613qMo31819i.mo31830t(objMo31795A);
                    }
                    InterfaceC21238q<? super InterfaceC7568e, ? super C6543c, ? super C7017y, Unit> interfaceC21238q5 = (InterfaceC21238q) objMo31795A;
                    if (i14 != 0) {
                        f12 = C23890D4.f79827d;
                    }
                    interfaceC21237p3 = interfaceC21237p2;
                    f15 = C23890D4.f79828e;
                    f16 = f12;
                    interfaceC21238q3 = interfaceC21238q5;
                } else {
                    if (i22 != 0) {
                        interfaceC4280i3 = InterfaceC4280i.a.f14547a;
                    } else {
                        interfaceC4280i3 = interfaceC4280i2;
                    }
                    i17 = i11 & 16;
                    c26305a = InterfaceC25604n.a.f87992a;
                    if (i17 != 0) {
                        z12 = ((((i16 & 7168) ^ 3072) <= 2048 && c25613qMo31819i.mo31809O(c24184r4)) || (i16 & 3072) == 2048) | ((i16 & 896) == 256);
                        objMo31795A2 = c25613qMo31819i.mo31795A();
                        if (z12) {
                            objMo31795A2 = new InterfaceC21237p() { // from class: w0.t4
                                @Override // p803oi.InterfaceC21237p
                                public final Object invoke(Object obj, Object obj2) {
                                    InterfaceC7568e interfaceC7568e = (InterfaceC7568e) obj;
                                    C24233y4 c24233y5 = C24233y4.f81821a;
                                    InterfaceC7568e.m10045k1(interfaceC7568e, c24184r4.m30431a(z10, true), interfaceC7568e.mo6312A1(C24233y4.f81822b) / 2.0f, ((C6543c) obj2).f22019a, null, null, 0, 120);
                                    return Unit.f64582a;
                                }
                            };
                            c25613qMo31819i.mo31830t(objMo31795A2);
                        } else {
                            objMo31795A2 = new InterfaceC21237p() { // from class: w0.t4
                                @Override // p803oi.InterfaceC21237p
                                public final Object invoke(Object obj, Object obj2) {
                                    InterfaceC7568e interfaceC7568e = (InterfaceC7568e) obj;
                                    C24233y4 c24233y5 = C24233y4.f81821a;
                                    InterfaceC7568e.m10045k1(interfaceC7568e, c24184r4.m30431a(z10, true), interfaceC7568e.mo6312A1(C24233y4.f81822b) / 2.0f, ((C6543c) obj2).f22019a, null, null, 0, 120);
                                    return Unit.f64582a;
                                }
                            };
                            c25613qMo31819i.mo31830t(objMo31795A2);
                        }
                        i16 &= -57345;
                        interfaceC21237p2 = (InterfaceC21237p) objMo31795A2;
                    }
                    objMo31795A = c25613qMo31819i.mo31795A();
                    if (objMo31795A == c26305a) {
                        objMo31795A = b.f81829a;
                        c25613qMo31819i.mo31830t(objMo31795A);
                    }
                    InterfaceC21238q<? super InterfaceC7568e, ? super C6543c, ? super C7017y, Unit> interfaceC21238q6 = (InterfaceC21238q) objMo31795A;
                    if (i14 != 0) {
                        f12 = C23890D4.f79827d;
                    }
                    interfaceC21237p3 = interfaceC21237p2;
                    f15 = C23890D4.f79828e;
                    f16 = f12;
                    interfaceC21238q3 = interfaceC21238q6;
                }
                c25613qMo31819i.m31918Z();
                int i24 = i16 << 3;
                c24233y4.m30454c(c23953m4, interfaceC4280i3, z10, c24184r4, interfaceC21237p3, interfaceC21238q3, f16, f15, c25613qMo31819i, (i16 & 14) | 805306416 | (i24 & 896) | (i24 & 7168) | (57344 & i24) | (458752 & i24) | (3670016 & i24) | (29360128 & i24) | (i24 & 234881024), ((i16 >> 21) & 112) | 6);
                interfaceC4280i2 = interfaceC4280i3;
                f14 = f15;
                f13 = f16;
                interfaceC21238q2 = interfaceC21238q3;
                interfaceC21237p2 = interfaceC21237p3;
            } else {
                c25613qMo31819i.mo31803I();
                interfaceC21238q2 = interfaceC21238q;
                f13 = f12;
                f14 = f11;
            }
            c25550s0M31919a0 = c25613qMo31819i.m31919a0();
            if (c25550s0M31919a0 != null) {
                c25550s0M31919a0.f87827d = new InterfaceC21237p() { // from class: w0.u4
                    @Override // p803oi.InterfaceC21237p
                    public final Object invoke(Object obj, Object obj2) {
                        ((Integer) obj2).getClass();
                        int iM16738m = C13017o.m16738m(i10 | 1);
                        float f17 = f14;
                        this.f81624a.m30453b(c23953m4, interfaceC4280i2, z10, c24184r4, interfaceC21237p2, interfaceC21238q2, f13, f17, (InterfaceC25604n) obj, iM16738m, i11);
                        return Unit.f64582a;
                    }
                };
            }
        }
        i12 |= 48;
        interfaceC4280i2 = interfaceC4280i;
        if ((i10 & C13449BR.showDescription) == 0) {
            if (c25613qMo31819i.mo31813c(z10)) {
                i21 = 256;
            } else {
                i21 = 128;
            }
            i12 |= i21;
        }
        if ((i10 & 3072) == 0) {
            if (c25613qMo31819i.mo31809O(c24184r4)) {
                i20 = 2048;
            } else {
                i20 = 1024;
            }
            i12 |= i20;
        }
        if ((i10 & 24576) == 0) {
            if ((i11 & 16) == 0) {
                interfaceC21237p2 = interfaceC21237p;
                if (c25613qMo31819i.mo31797C(interfaceC21237p2)) {
                    i19 = C16311C.ROLE_FLAG_HAS_CHAPTER_TRACK;
                }
                i12 |= i19;
            } else {
                interfaceC21237p2 = interfaceC21237p;
            }
            i19 = C16311C.ROLE_FLAG_EASY_TO_READ;
            i12 |= i19;
        } else {
            interfaceC21237p2 = interfaceC21237p;
        }
        i13 = 196608 | i12;
        i14 = i11 & 64;
        if (i14 != 0) {
            if ((1572864 & i10) == 0) {
                f12 = f10;
                if (c25613qMo31819i.mo31814d(f12)) {
                    i15 = 1048576;
                } else {
                    i15 = 524288;
                }
                i13 |= i15;
            }
            i16 = i13 | 12582912;
            if ((100663296 & i10) == 0) {
                c24233y4 = this;
                if (c25613qMo31819i.mo31809O(c24233y4)) {
                    i18 = 67108864;
                } else {
                    i18 = 33554432;
                }
                i16 |= i18;
            } else {
                c24233y4 = this;
            }
            if ((38347923 & i16) != 38347922) {
                z11 = true;
            } else {
                z11 = false;
            }
            if (c25613qMo31819i.mo31829s(i16 & 1, z11)) {
                c25613qMo31819i.m31941z0();
                if ((i10 & 1) != 0) {
                    if (i22 != 0) {
                        interfaceC4280i3 = InterfaceC4280i.a.f14547a;
                    } else {
                        interfaceC4280i3 = interfaceC4280i2;
                    }
                    i17 = i11 & 16;
                    c26305a = InterfaceC25604n.a.f87992a;
                    if (i17 != 0) {
                        z12 = ((((i16 & 7168) ^ 3072) <= 2048 && c25613qMo31819i.mo31809O(c24184r4)) || (i16 & 3072) == 2048) | ((i16 & 896) == 256);
                        objMo31795A2 = c25613qMo31819i.mo31795A();
                        if (z12) {
                            objMo31795A2 = new InterfaceC21237p() { // from class: w0.t4
                                @Override // p803oi.InterfaceC21237p
                                public final Object invoke(Object obj, Object obj2) {
                                    InterfaceC7568e interfaceC7568e = (InterfaceC7568e) obj;
                                    C24233y4 c24233y5 = C24233y4.f81821a;
                                    InterfaceC7568e.m10045k1(interfaceC7568e, c24184r4.m30431a(z10, true), interfaceC7568e.mo6312A1(C24233y4.f81822b) / 2.0f, ((C6543c) obj2).f22019a, null, null, 0, 120);
                                    return Unit.f64582a;
                                }
                            };
                            c25613qMo31819i.mo31830t(objMo31795A2);
                        } else {
                            objMo31795A2 = new InterfaceC21237p() { // from class: w0.t4
                                @Override // p803oi.InterfaceC21237p
                                public final Object invoke(Object obj, Object obj2) {
                                    InterfaceC7568e interfaceC7568e = (InterfaceC7568e) obj;
                                    C24233y4 c24233y5 = C24233y4.f81821a;
                                    InterfaceC7568e.m10045k1(interfaceC7568e, c24184r4.m30431a(z10, true), interfaceC7568e.mo6312A1(C24233y4.f81822b) / 2.0f, ((C6543c) obj2).f22019a, null, null, 0, 120);
                                    return Unit.f64582a;
                                }
                            };
                            c25613qMo31819i.mo31830t(objMo31795A2);
                        }
                        i16 &= -57345;
                        interfaceC21237p2 = (InterfaceC21237p) objMo31795A2;
                    }
                    objMo31795A = c25613qMo31819i.mo31795A();
                    if (objMo31795A == c26305a) {
                        objMo31795A = b.f81829a;
                        c25613qMo31819i.mo31830t(objMo31795A);
                    }
                    InterfaceC21238q<? super InterfaceC7568e, ? super C6543c, ? super C7017y, Unit> interfaceC21238q7 = (InterfaceC21238q) objMo31795A;
                    if (i14 != 0) {
                        f12 = C23890D4.f79827d;
                    }
                    interfaceC21237p3 = interfaceC21237p2;
                    f15 = C23890D4.f79828e;
                    f16 = f12;
                    interfaceC21238q3 = interfaceC21238q7;
                } else {
                    if (i22 != 0) {
                        interfaceC4280i3 = InterfaceC4280i.a.f14547a;
                    } else {
                        interfaceC4280i3 = interfaceC4280i2;
                    }
                    i17 = i11 & 16;
                    c26305a = InterfaceC25604n.a.f87992a;
                    if (i17 != 0) {
                        z12 = ((((i16 & 7168) ^ 3072) <= 2048 && c25613qMo31819i.mo31809O(c24184r4)) || (i16 & 3072) == 2048) | ((i16 & 896) == 256);
                        objMo31795A2 = c25613qMo31819i.mo31795A();
                        if (z12) {
                            objMo31795A2 = new InterfaceC21237p() { // from class: w0.t4
                                @Override // p803oi.InterfaceC21237p
                                public final Object invoke(Object obj, Object obj2) {
                                    InterfaceC7568e interfaceC7568e = (InterfaceC7568e) obj;
                                    C24233y4 c24233y5 = C24233y4.f81821a;
                                    InterfaceC7568e.m10045k1(interfaceC7568e, c24184r4.m30431a(z10, true), interfaceC7568e.mo6312A1(C24233y4.f81822b) / 2.0f, ((C6543c) obj2).f22019a, null, null, 0, 120);
                                    return Unit.f64582a;
                                }
                            };
                            c25613qMo31819i.mo31830t(objMo31795A2);
                        } else {
                            objMo31795A2 = new InterfaceC21237p() { // from class: w0.t4
                                @Override // p803oi.InterfaceC21237p
                                public final Object invoke(Object obj, Object obj2) {
                                    InterfaceC7568e interfaceC7568e = (InterfaceC7568e) obj;
                                    C24233y4 c24233y5 = C24233y4.f81821a;
                                    InterfaceC7568e.m10045k1(interfaceC7568e, c24184r4.m30431a(z10, true), interfaceC7568e.mo6312A1(C24233y4.f81822b) / 2.0f, ((C6543c) obj2).f22019a, null, null, 0, 120);
                                    return Unit.f64582a;
                                }
                            };
                            c25613qMo31819i.mo31830t(objMo31795A2);
                        }
                        i16 &= -57345;
                        interfaceC21237p2 = (InterfaceC21237p) objMo31795A2;
                    }
                    objMo31795A = c25613qMo31819i.mo31795A();
                    if (objMo31795A == c26305a) {
                        objMo31795A = b.f81829a;
                        c25613qMo31819i.mo31830t(objMo31795A);
                    }
                    InterfaceC21238q<? super InterfaceC7568e, ? super C6543c, ? super C7017y, Unit> interfaceC21238q8 = (InterfaceC21238q) objMo31795A;
                    if (i14 != 0) {
                        f12 = C23890D4.f79827d;
                    }
                    interfaceC21237p3 = interfaceC21237p2;
                    f15 = C23890D4.f79828e;
                    f16 = f12;
                    interfaceC21238q3 = interfaceC21238q8;
                }
                c25613qMo31819i.m31918Z();
                int i25 = i16 << 3;
                c24233y4.m30454c(c23953m4, interfaceC4280i3, z10, c24184r4, interfaceC21237p3, interfaceC21238q3, f16, f15, c25613qMo31819i, (i16 & 14) | 805306416 | (i25 & 896) | (i25 & 7168) | (57344 & i25) | (458752 & i25) | (3670016 & i25) | (29360128 & i25) | (i25 & 234881024), ((i16 >> 21) & 112) | 6);
                interfaceC4280i2 = interfaceC4280i3;
                f14 = f15;
                f13 = f16;
                interfaceC21238q2 = interfaceC21238q3;
                interfaceC21237p2 = interfaceC21237p3;
            } else {
                c25613qMo31819i.mo31803I();
                interfaceC21238q2 = interfaceC21238q;
                f13 = f12;
                f14 = f11;
            }
            c25550s0M31919a0 = c25613qMo31819i.m31919a0();
            if (c25550s0M31919a0 != null) {
                c25550s0M31919a0.f87827d = new InterfaceC21237p() { // from class: w0.u4
                    @Override // p803oi.InterfaceC21237p
                    public final Object invoke(Object obj, Object obj2) {
                        ((Integer) obj2).getClass();
                        int iM16738m = C13017o.m16738m(i10 | 1);
                        float f17 = f14;
                        this.f81624a.m30453b(c23953m4, interfaceC4280i2, z10, c24184r4, interfaceC21237p2, interfaceC21238q2, f13, f17, (InterfaceC25604n) obj, iM16738m, i11);
                        return Unit.f64582a;
                    }
                };
            }
        }
        i13 = 1769472 | i12;
        f12 = f10;
        i16 = i13 | 12582912;
        if ((100663296 & i10) == 0) {
            c24233y4 = this;
            if (c25613qMo31819i.mo31809O(c24233y4)) {
                i18 = 67108864;
            } else {
                i18 = 33554432;
            }
            i16 |= i18;
        } else {
            c24233y4 = this;
        }
        if ((38347923 & i16) != 38347922) {
            z11 = true;
        } else {
            z11 = false;
        }
        if (c25613qMo31819i.mo31829s(i16 & 1, z11)) {
            c25613qMo31819i.m31941z0();
            if ((i10 & 1) != 0) {
                if (i22 != 0) {
                    interfaceC4280i3 = InterfaceC4280i.a.f14547a;
                } else {
                    interfaceC4280i3 = interfaceC4280i2;
                }
                i17 = i11 & 16;
                c26305a = InterfaceC25604n.a.f87992a;
                if (i17 != 0) {
                    z12 = ((((i16 & 7168) ^ 3072) <= 2048 && c25613qMo31819i.mo31809O(c24184r4)) || (i16 & 3072) == 2048) | ((i16 & 896) == 256);
                    objMo31795A2 = c25613qMo31819i.mo31795A();
                    if (z12) {
                        objMo31795A2 = new InterfaceC21237p() { // from class: w0.t4
                            @Override // p803oi.InterfaceC21237p
                            public final Object invoke(Object obj, Object obj2) {
                                InterfaceC7568e interfaceC7568e = (InterfaceC7568e) obj;
                                C24233y4 c24233y5 = C24233y4.f81821a;
                                InterfaceC7568e.m10045k1(interfaceC7568e, c24184r4.m30431a(z10, true), interfaceC7568e.mo6312A1(C24233y4.f81822b) / 2.0f, ((C6543c) obj2).f22019a, null, null, 0, 120);
                                return Unit.f64582a;
                            }
                        };
                        c25613qMo31819i.mo31830t(objMo31795A2);
                    } else {
                        objMo31795A2 = new InterfaceC21237p() { // from class: w0.t4
                            @Override // p803oi.InterfaceC21237p
                            public final Object invoke(Object obj, Object obj2) {
                                InterfaceC7568e interfaceC7568e = (InterfaceC7568e) obj;
                                C24233y4 c24233y5 = C24233y4.f81821a;
                                InterfaceC7568e.m10045k1(interfaceC7568e, c24184r4.m30431a(z10, true), interfaceC7568e.mo6312A1(C24233y4.f81822b) / 2.0f, ((C6543c) obj2).f22019a, null, null, 0, 120);
                                return Unit.f64582a;
                            }
                        };
                        c25613qMo31819i.mo31830t(objMo31795A2);
                    }
                    i16 &= -57345;
                    interfaceC21237p2 = (InterfaceC21237p) objMo31795A2;
                }
                objMo31795A = c25613qMo31819i.mo31795A();
                if (objMo31795A == c26305a) {
                    objMo31795A = b.f81829a;
                    c25613qMo31819i.mo31830t(objMo31795A);
                }
                InterfaceC21238q<? super InterfaceC7568e, ? super C6543c, ? super C7017y, Unit> interfaceC21238q9 = (InterfaceC21238q) objMo31795A;
                if (i14 != 0) {
                    f12 = C23890D4.f79827d;
                }
                interfaceC21237p3 = interfaceC21237p2;
                f15 = C23890D4.f79828e;
                f16 = f12;
                interfaceC21238q3 = interfaceC21238q9;
            } else {
                if (i22 != 0) {
                    interfaceC4280i3 = InterfaceC4280i.a.f14547a;
                } else {
                    interfaceC4280i3 = interfaceC4280i2;
                }
                i17 = i11 & 16;
                c26305a = InterfaceC25604n.a.f87992a;
                if (i17 != 0) {
                    z12 = ((((i16 & 7168) ^ 3072) <= 2048 && c25613qMo31819i.mo31809O(c24184r4)) || (i16 & 3072) == 2048) | ((i16 & 896) == 256);
                    objMo31795A2 = c25613qMo31819i.mo31795A();
                    if (z12) {
                        objMo31795A2 = new InterfaceC21237p() { // from class: w0.t4
                            @Override // p803oi.InterfaceC21237p
                            public final Object invoke(Object obj, Object obj2) {
                                InterfaceC7568e interfaceC7568e = (InterfaceC7568e) obj;
                                C24233y4 c24233y5 = C24233y4.f81821a;
                                InterfaceC7568e.m10045k1(interfaceC7568e, c24184r4.m30431a(z10, true), interfaceC7568e.mo6312A1(C24233y4.f81822b) / 2.0f, ((C6543c) obj2).f22019a, null, null, 0, 120);
                                return Unit.f64582a;
                            }
                        };
                        c25613qMo31819i.mo31830t(objMo31795A2);
                    } else {
                        objMo31795A2 = new InterfaceC21237p() { // from class: w0.t4
                            @Override // p803oi.InterfaceC21237p
                            public final Object invoke(Object obj, Object obj2) {
                                InterfaceC7568e interfaceC7568e = (InterfaceC7568e) obj;
                                C24233y4 c24233y5 = C24233y4.f81821a;
                                InterfaceC7568e.m10045k1(interfaceC7568e, c24184r4.m30431a(z10, true), interfaceC7568e.mo6312A1(C24233y4.f81822b) / 2.0f, ((C6543c) obj2).f22019a, null, null, 0, 120);
                                return Unit.f64582a;
                            }
                        };
                        c25613qMo31819i.mo31830t(objMo31795A2);
                    }
                    i16 &= -57345;
                    interfaceC21237p2 = (InterfaceC21237p) objMo31795A2;
                }
                objMo31795A = c25613qMo31819i.mo31795A();
                if (objMo31795A == c26305a) {
                    objMo31795A = b.f81829a;
                    c25613qMo31819i.mo31830t(objMo31795A);
                }
                InterfaceC21238q<? super InterfaceC7568e, ? super C6543c, ? super C7017y, Unit> interfaceC21238q10 = (InterfaceC21238q) objMo31795A;
                if (i14 != 0) {
                    f12 = C23890D4.f79827d;
                }
                interfaceC21237p3 = interfaceC21237p2;
                f15 = C23890D4.f79828e;
                f16 = f12;
                interfaceC21238q3 = interfaceC21238q10;
            }
            c25613qMo31819i.m31918Z();
            int i26 = i16 << 3;
            c24233y4.m30454c(c23953m4, interfaceC4280i3, z10, c24184r4, interfaceC21237p3, interfaceC21238q3, f16, f15, c25613qMo31819i, (i16 & 14) | 805306416 | (i26 & 896) | (i26 & 7168) | (57344 & i26) | (458752 & i26) | (3670016 & i26) | (29360128 & i26) | (i26 & 234881024), ((i16 >> 21) & 112) | 6);
            interfaceC4280i2 = interfaceC4280i3;
            f14 = f15;
            f13 = f16;
            interfaceC21238q2 = interfaceC21238q3;
            interfaceC21237p2 = interfaceC21237p3;
        } else {
            c25613qMo31819i.mo31803I();
            interfaceC21238q2 = interfaceC21238q;
            f13 = f12;
            f14 = f11;
        }
        c25550s0M31919a0 = c25613qMo31819i.m31919a0();
        if (c25550s0M31919a0 != null) {
            c25550s0M31919a0.f87827d = new InterfaceC21237p() { // from class: w0.u4
                @Override // p803oi.InterfaceC21237p
                public final Object invoke(Object obj, Object obj2) {
                    ((Integer) obj2).getClass();
                    int iM16738m = C13017o.m16738m(i10 | 1);
                    float f17 = f14;
                    this.f81624a.m30453b(c23953m4, interfaceC4280i2, z10, c24184r4, interfaceC21237p2, interfaceC21238q2, f13, f17, (InterfaceC25604n) obj, iM16738m, i11);
                    return Unit.f64582a;
                }
            };
        }
    }

    /* JADX INFO: renamed from: c */
    public final void m30454c(final C23953M4 c23953m4, final InterfaceC4280i interfaceC4280i, final boolean z10, final C24184r4 c24184r4, final InterfaceC21237p interfaceC21237p, final InterfaceC21238q interfaceC21238q, final float f10, final float f11, InterfaceC25604n interfaceC25604n, final int i10, final int i11) {
        int i12;
        int i13;
        C25613q c25613q;
        int i14;
        C25613q c25613qMo31819i = interfaceC25604n.mo31819i(133396521);
        if ((i10 & 6) == 0) {
            i12 = (c25613qMo31819i.mo31797C(c23953m4) ? 4 : 2) | i10;
        } else {
            i12 = i10;
        }
        if ((i10 & 48) == 0) {
            i12 |= c25613qMo31819i.mo31814d(Float.NaN) ? 32 : 16;
        }
        if ((i10 & C13449BR.showDescription) == 0) {
            i12 |= c25613qMo31819i.mo31809O(interfaceC4280i) ? 256 : 128;
        }
        if ((i10 & 3072) == 0) {
            i12 |= c25613qMo31819i.mo31813c(z10) ? C16311C.ROLE_FLAG_ENHANCED_DIALOG_INTELLIGIBILITY : 1024;
        }
        if ((i10 & 24576) == 0) {
            i12 |= c25613qMo31819i.mo31809O(c24184r4) ? C16311C.ROLE_FLAG_HAS_CHAPTER_TRACK : C16311C.ROLE_FLAG_EASY_TO_READ;
        }
        if ((196608 & i10) == 0) {
            i12 |= c25613qMo31819i.mo31797C(interfaceC21237p) ? 131072 : C16311C.DEFAULT_BUFFER_SEGMENT_SIZE;
        }
        if ((1572864 & i10) == 0) {
            i12 |= c25613qMo31819i.mo31797C(interfaceC21238q) ? 1048576 : 524288;
        }
        if ((12582912 & i10) == 0) {
            i12 |= c25613qMo31819i.mo31814d(f10) ? 8388608 : 4194304;
        }
        if ((i10 & 100663296) == 0) {
            i12 |= c25613qMo31819i.mo31814d(f11) ? 67108864 : 33554432;
        }
        if ((i10 & C16311C.ENCODING_PCM_32BIT) == 0) {
            i12 |= c25613qMo31819i.mo31813c(false) ? 536870912 : 268435456;
        }
        if ((i11 & 6) == 0) {
            i13 = i11 | (c25613qMo31819i.mo31813c(false) ? 4 : 2);
        } else {
            i13 = i11;
        }
        if (c25613qMo31819i.mo31829s(i12 & 1, ((i12 & 306783379) == 306783378 && (i13 & 3) == 2) ? false : true)) {
            final long jM30431a = c24184r4.m30431a(z10, false);
            final long jM30431a2 = c24184r4.m30431a(z10, true);
            long j10 = z10 ? c24184r4.f81501e : c24184r4.f81506j;
            long j11 = z10 ? c24184r4.f81499c : c24184r4.f81504h;
            InterfaceC4280i interfaceC4280iM8192c = c23953m4.f80173m == EnumC4150D0.Vertical ? C5589f1.m8192c(C5589f1.m8208s(interfaceC4280i, C23890D4.f79824a), 1.0f) : C5589f1.m8195f(C5589f1.m8194e(interfaceC4280i, 1.0f), C23890D4.f79824a);
            InterfaceC4280i.a aVar = InterfaceC4280i.a.f14547a;
            int i15 = i12;
            int i16 = i15 & 112;
            boolean zMo31797C = (i16 == 32) | c25613qMo31819i.mo31797C(c23953m4);
            Object objMo31795A = c25613qMo31819i.mo31795A();
            InterfaceC25604n.a.C26305a c26305a = InterfaceC25604n.a.f87992a;
            if (zMo31797C || objMo31795A == c26305a) {
                objMo31795A = new C6500C(c23953m4, 1);
                c25613qMo31819i.mo31830t(objMo31795A);
            }
            InterfaceC4280i interfaceC4280iMo6436d1 = interfaceC4280iM8192c.mo6436d1(C20486O.m27037a(aVar, (InterfaceC21238q) objMo31795A));
            boolean zMo31797C2 = (i16 == 32) | c25613qMo31819i.mo31797C(c23953m4) | c25613qMo31819i.mo31816f(jM30431a) | c25613qMo31819i.mo31816f(jM30431a2) | c25613qMo31819i.mo31816f(j10) | c25613qMo31819i.mo31816f(j11) | ((i15 & 29360128) == 8388608) | ((i15 & 234881024) == 67108864) | ((i15 & 458752) == 131072) | ((i15 & 3670016) == 1048576) | ((i15 & 1879048192) == 536870912) | ((i13 & 14) == 4);
            Object objMo31795A2 = c25613qMo31819i.mo31795A();
            if (zMo31797C2 || objMo31795A2 == c26305a) {
                final long j12 = j11;
                c25613q = c25613qMo31819i;
                final long j13 = j10;
                i14 = 0;
                InterfaceC21233l interfaceC21233l = new InterfaceC21233l() { // from class: w0.w4
                    /* JADX WARN: Code duplicated, block: B:128:0x0339  */
                    /* JADX WARN: Code duplicated, block: B:87:0x020f  */
                    /* JADX WARN: Code duplicated, block: B:89:0x022c A[DONT_INVERT] */
                    /* JADX WARN: Code duplicated, block: B:90:0x022e  */
                    /* JADX WARN: Code duplicated, block: B:92:0x0248  */
                    /* JADX WARN: Code duplicated, block: B:94:0x0261  */
                    @Override // p803oi.InterfaceC21233l
                    public final Object invoke(Object obj) {
                        float fMo6312A1;
                        float f12;
                        int i17;
                        EnumC4150D0 enumC4150D0;
                        InterfaceC21237p interfaceC21237p2;
                        float f13;
                        float f14;
                        float f15;
                        float f16;
                        float f17;
                        long jFloatToRawIntBits;
                        int iFloatToRawIntBits;
                        long jFloatToRawIntBits2;
                        int iFloatToRawIntBits2;
                        long jFloatToRawIntBits3;
                        long j14;
                        long jFloatToRawIntBits4;
                        int iFloatToRawIntBits3;
                        long jFloatToRawIntBits5;
                        int iFloatToRawIntBits4;
                        long jFloatToRawIntBits6;
                        long jFloatToRawIntBits7;
                        long j15;
                        long jFloatToRawIntBits8;
                        long jFloatToRawIntBits9;
                        int iFloatToRawIntBits5;
                        long jFloatToRawIntBits10;
                        long jFloatToRawIntBits11;
                        long j16;
                        float fMo6312A2;
                        float fMo6312A3;
                        InterfaceC7568e interfaceC7568e = (InterfaceC7568e) obj;
                        boolean zM6472e = C4292f.m6472e(Float.NaN, Float.NaN);
                        C23953M4 c23953m5 = c23953m4;
                        if (zM6472e) {
                            fMo6312A1 = (c23953m5.f80173m == EnumC4150D0.Vertical ? Float.intBitsToFloat((int) (interfaceC7568e.mo10050c() >> 32)) : Float.intBitsToFloat((int) (interfaceC7568e.mo10050c() & 4294967295L))) / 2;
                        } else {
                            fMo6312A1 = interfaceC7568e.mo6312A1(Float.NaN);
                        }
                        C24233y4 c24233y4 = C24233y4.f81821a;
                        float[] fArr = c23953m5.f80167g;
                        float fM30297c = c23953m5.m30297c();
                        float fMo6322q1 = interfaceC7568e.mo6322q1(0);
                        float fMo6322q2 = interfaceC7568e.mo6322q1(0);
                        float fMo6322q3 = interfaceC7568e.mo6322q1(c23953m5.f80171k.mo31950p());
                        float fMo6322q4 = interfaceC7568e.mo6322q1(c23953m5.f80172l.mo31950p());
                        float fMo6323r1 = interfaceC7568e.mo6323r1(fMo6312A1);
                        EnumC4150D0 enumC4150D1 = EnumC4150D0.Vertical;
                        EnumC4150D0 enumC4150D2 = c23953m5.f80173m;
                        boolean z11 = enumC4150D2 == enumC4150D1;
                        boolean z12 = interfaceC7568e.getLayoutDirection() == EnumC4300n.Rtl;
                        boolean z13 = z12 && !z11;
                        float fMo6312A4 = interfaceC7568e.mo6312A1(fMo6323r1);
                        float fIntBitsToFloat = Float.intBitsToFloat((int) (z11 ? interfaceC7568e.mo10050c() & 4294967295L : interfaceC7568e.mo10050c() >> 32));
                        if (C19981l.m26519a(0.0f, C10075n.m14358R(fArr)) || C19981l.m26519a(0.0f, C10075n.m14370d0(fArr))) {
                        }
                        float fM3637a = (fArr.length == 0 || (C19981l.m26519a(fM30297c, C10075n.m14358R(fArr)) || C19981l.m26519a(fM30297c, C10075n.m14370d0(fArr)))) ? C2282P.m3637a(fIntBitsToFloat, 0.0f, fM30297c, 0.0f) : (((fIntBitsToFloat - 0.0f) - (2 * fMo6312A4)) * fM30297c) + 0.0f + fMo6312A4;
                        int length = fArr.length;
                        float fMo6312A5 = interfaceC7568e.mo6312A1(f11);
                        float f18 = f10;
                        if (C4292f.m6471a(f18, 0) > 0) {
                            if (z11) {
                                interfaceC7568e.mo6312A1(fMo6322q2);
                                interfaceC7568e.mo6312A1(f18);
                                fMo6312A2 = interfaceC7568e.mo6312A1(fMo6322q4) / 2;
                                fMo6312A3 = interfaceC7568e.mo6312A1(f18);
                            } else {
                                interfaceC7568e.mo6312A1(fMo6322q1);
                                interfaceC7568e.mo6312A1(f18);
                                fMo6312A2 = interfaceC7568e.mo6312A1(fMo6322q3) / 2;
                                fMo6312A3 = interfaceC7568e.mo6312A1(f18);
                            }
                            f12 = fMo6312A3 + fMo6312A2;
                        } else {
                            f12 = 0.0f;
                        }
                        long jMo10052t = interfaceC7568e.mo10052t();
                        Float.intBitsToFloat((int) (z11 != 0 ? jMo10052t & 4294967295L : jMo10052t >> 32));
                        float f19 = (fIntBitsToFloat - f12) - fMo6312A4;
                        InterfaceC21237p interfaceC21237p3 = interfaceC21237p;
                        if (fM3637a < f19) {
                            float f20 = z13 ? fMo6312A4 : fMo6312A5;
                            float f21 = z13 ? fMo6312A5 : fMo6312A4;
                            float f22 = fM3637a + f12;
                            float f23 = fIntBitsToFloat - f22;
                            if (z11 != 0) {
                                jFloatToRawIntBits6 = (((long) Float.floatToRawIntBits(f22)) & 4294967295L) | (((long) Float.floatToRawIntBits(0.0f)) << 32);
                            } else {
                                if (z12) {
                                    jFloatToRawIntBits5 = Float.floatToRawIntBits(0.0f);
                                    iFloatToRawIntBits4 = Float.floatToRawIntBits(0.0f);
                                } else {
                                    jFloatToRawIntBits5 = Float.floatToRawIntBits(f22);
                                    iFloatToRawIntBits4 = Float.floatToRawIntBits(0.0f);
                                }
                                jFloatToRawIntBits6 = (jFloatToRawIntBits5 << 32) | (((long) iFloatToRawIntBits4) & 4294967295L);
                            }
                            long j17 = jFloatToRawIntBits6;
                            if (z11 != 0) {
                                long jFloatToRawIntBits12 = Float.floatToRawIntBits(Float.intBitsToFloat((int) (interfaceC7568e.mo10050c() >> 32)));
                                jFloatToRawIntBits7 = Float.floatToRawIntBits(f23);
                                j15 = jFloatToRawIntBits12 << 32;
                            } else {
                                if (z12) {
                                    jFloatToRawIntBits8 = (((long) Float.floatToRawIntBits(Float.intBitsToFloat((int) (interfaceC7568e.mo10050c() & 4294967295L)))) & 4294967295L) | (((long) Float.floatToRawIntBits(Float.intBitsToFloat((int) (interfaceC7568e.mo10050c() >> 32)) - f22)) << 32);
                                } else {
                                    float fIntBitsToFloat2 = Float.intBitsToFloat((int) (interfaceC7568e.mo10050c() & 4294967295L));
                                    long jFloatToRawIntBits13 = Float.floatToRawIntBits(f23);
                                    jFloatToRawIntBits7 = Float.floatToRawIntBits(fIntBitsToFloat2);
                                    j15 = jFloatToRawIntBits13 << 32;
                                }
                                enumC4150D0 = enumC4150D2;
                                f13 = fIntBitsToFloat;
                                i17 = 0;
                                long j18 = jFloatToRawIntBits8;
                                interfaceC21237p2 = interfaceC21237p3;
                                interfaceC7568e = interfaceC7568e;
                                C24233y4.m30450f(interfaceC7568e, enumC4150D0, j17, j18, jM30431a, f20, f21);
                                if (z11 != 0) {
                                    jFloatToRawIntBits10 = ((long) Float.floatToRawIntBits(Float.intBitsToFloat((int) (interfaceC7568e.mo10052t() >> 32)))) << 32;
                                    jFloatToRawIntBits11 = ((long) Float.floatToRawIntBits(f13 - fMo6312A4)) & 4294967295L;
                                } else {
                                    if (z12) {
                                        float fIntBitsToFloat3 = Float.intBitsToFloat((int) (interfaceC7568e.mo10052t() & 4294967295L));
                                        jFloatToRawIntBits9 = Float.floatToRawIntBits(fMo6312A4);
                                        iFloatToRawIntBits5 = Float.floatToRawIntBits(fIntBitsToFloat3);
                                    } else {
                                        float fIntBitsToFloat4 = Float.intBitsToFloat((int) (interfaceC7568e.mo10052t() & 4294967295L));
                                        jFloatToRawIntBits9 = Float.floatToRawIntBits(f13 - fMo6312A4);
                                        iFloatToRawIntBits5 = Float.floatToRawIntBits(fIntBitsToFloat4);
                                    }
                                    long j19 = iFloatToRawIntBits5;
                                    jFloatToRawIntBits10 = jFloatToRawIntBits9 << 32;
                                    jFloatToRawIntBits11 = j19 & 4294967295L;
                                }
                                j16 = jFloatToRawIntBits10 | jFloatToRawIntBits11;
                                if (interfaceC21237p2 != null) {
                                    interfaceC21237p2.invoke(interfaceC7568e, new C6543c(j16));
                                    Unit unit = Unit.f64582a;
                                }
                            }
                            jFloatToRawIntBits8 = j15 | (jFloatToRawIntBits7 & 4294967295L);
                            enumC4150D0 = enumC4150D2;
                            f13 = fIntBitsToFloat;
                            i17 = 0;
                            long j110 = jFloatToRawIntBits8;
                            interfaceC21237p2 = interfaceC21237p3;
                            interfaceC7568e = interfaceC7568e;
                            C24233y4.m30450f(interfaceC7568e, enumC4150D0, j17, j110, jM30431a, f20, f21);
                            if (z11 != 0) {
                                jFloatToRawIntBits10 = ((long) Float.floatToRawIntBits(Float.intBitsToFloat((int) (interfaceC7568e.mo10052t() >> 32)))) << 32;
                                jFloatToRawIntBits11 = ((long) Float.floatToRawIntBits(f13 - fMo6312A4)) & 4294967295L;
                            } else {
                                if (z12) {
                                    float fIntBitsToFloat5 = Float.intBitsToFloat((int) (interfaceC7568e.mo10052t() & 4294967295L));
                                    jFloatToRawIntBits9 = Float.floatToRawIntBits(fMo6312A4);
                                    iFloatToRawIntBits5 = Float.floatToRawIntBits(fIntBitsToFloat5);
                                } else {
                                    float fIntBitsToFloat6 = Float.intBitsToFloat((int) (interfaceC7568e.mo10052t() & 4294967295L));
                                    jFloatToRawIntBits9 = Float.floatToRawIntBits(f13 - fMo6312A4);
                                    iFloatToRawIntBits5 = Float.floatToRawIntBits(fIntBitsToFloat6);
                                }
                                long j111 = iFloatToRawIntBits5;
                                jFloatToRawIntBits10 = jFloatToRawIntBits9 << 32;
                                jFloatToRawIntBits11 = j111 & 4294967295L;
                            }
                            j16 = jFloatToRawIntBits10 | jFloatToRawIntBits11;
                            if (interfaceC21237p2 != null) {
                                interfaceC21237p2.invoke(interfaceC7568e, new C6543c(j16));
                                Unit unit2 = Unit.f64582a;
                            }
                        } else {
                            fM3637a = fM3637a;
                            i17 = 0;
                            enumC4150D0 = enumC4150D2;
                            interfaceC21237p2 = interfaceC21237p3;
                            f13 = fIntBitsToFloat;
                        }
                        float f24 = fM3637a - f12;
                        float f25 = !z13 ? fMo6312A4 : fMo6312A5;
                        float f26 = z13 ? fMo6312A4 : fMo6312A5;
                        if (z13) {
                            f15 = f24;
                            f14 = 0.0f;
                        } else {
                            f14 = 0.0f;
                            f15 = f24 - 0.0f;
                        }
                        if (f15 > f25) {
                            if (z11 != 0) {
                                jFloatToRawIntBits2 = Float.floatToRawIntBits(f14);
                                iFloatToRawIntBits2 = Float.floatToRawIntBits(f14);
                            } else if (z12) {
                                jFloatToRawIntBits2 = Float.floatToRawIntBits(Float.intBitsToFloat((int) (interfaceC7568e.mo10050c() >> 32)) - f24);
                                iFloatToRawIntBits2 = Float.floatToRawIntBits(0.0f);
                            } else {
                                jFloatToRawIntBits2 = Float.floatToRawIntBits(0.0f);
                                iFloatToRawIntBits2 = Float.floatToRawIntBits(0.0f);
                            }
                            long j20 = (jFloatToRawIntBits2 << 32) | (((long) iFloatToRawIntBits2) & 4294967295L);
                            if (z11 != 0) {
                                jFloatToRawIntBits4 = Float.floatToRawIntBits(Float.intBitsToFloat((int) (interfaceC7568e.mo10050c() >> 32)));
                                iFloatToRawIntBits3 = Float.floatToRawIntBits(f15);
                            } else {
                                if (z12) {
                                    float fIntBitsToFloat7 = Float.intBitsToFloat((int) (interfaceC7568e.mo10050c() & 4294967295L));
                                    jFloatToRawIntBits4 = Float.floatToRawIntBits(f24);
                                    iFloatToRawIntBits3 = Float.floatToRawIntBits(fIntBitsToFloat7);
                                } else {
                                    float fIntBitsToFloat8 = Float.intBitsToFloat((int) (interfaceC7568e.mo10050c() & 4294967295L));
                                    long jFloatToRawIntBits14 = Float.floatToRawIntBits(f15);
                                    jFloatToRawIntBits3 = Float.floatToRawIntBits(fIntBitsToFloat8);
                                    j14 = jFloatToRawIntBits14 << 32;
                                }
                                C24233y4.m30450f(interfaceC7568e, enumC4150D0, j20, j14 | (jFloatToRawIntBits3 & 4294967295L), jM30431a2, f25, f26);
                            }
                            jFloatToRawIntBits3 = iFloatToRawIntBits3;
                            j14 = jFloatToRawIntBits4 << 32;
                            C24233y4.m30450f(interfaceC7568e, enumC4150D0, j20, j14 | (jFloatToRawIntBits3 & 4294967295L), jM30431a2, f25, f26);
                        }
                        float f27 = 0.0f + fMo6312A4;
                        float f28 = f13 - fMo6312A4;
                        float f29 = fM3637a - f12;
                        float f30 = fM3637a + f12;
                        int length2 = fArr.length;
                        int i18 = i17;
                        int i19 = i18;
                        while (i18 < length2) {
                            float f31 = fArr[i18];
                            int i20 = i19 + 1;
                            if (interfaceC21237p2 == null || i19 != fArr.length - 1) {
                                float fM6514m = C4303q.m6514m(f27, f28, f31);
                                if (fM6514m < f29 || fM6514m > f30) {
                                    if (z11 != 0) {
                                        f16 = f29;
                                        f17 = f30;
                                        jFloatToRawIntBits = Float.floatToRawIntBits(Float.intBitsToFloat((int) (interfaceC7568e.mo10052t() >> 32)));
                                        iFloatToRawIntBits = Float.floatToRawIntBits(fM6514m);
                                    } else {
                                        f16 = f29;
                                        f17 = f30;
                                        if (z12) {
                                            float fIntBitsToFloat9 = Float.intBitsToFloat((int) (interfaceC7568e.mo10050c() >> 32)) - fM6514m;
                                            float fIntBitsToFloat10 = Float.intBitsToFloat((int) (interfaceC7568e.mo10052t() & 4294967295L));
                                            jFloatToRawIntBits = Float.floatToRawIntBits(fIntBitsToFloat9);
                                            iFloatToRawIntBits = Float.floatToRawIntBits(fIntBitsToFloat10);
                                        } else {
                                            float fIntBitsToFloat11 = Float.intBitsToFloat((int) (interfaceC7568e.mo10052t() & 4294967295L));
                                            jFloatToRawIntBits = Float.floatToRawIntBits(fM6514m);
                                            iFloatToRawIntBits = Float.floatToRawIntBits(fIntBitsToFloat11);
                                        }
                                    }
                                    interfaceC21238q.invoke(interfaceC7568e, new C6543c((jFloatToRawIntBits << 32) | (((long) iFloatToRawIntBits) & 4294967295L)), new C7017y((fM6514m < 0.0f || fM6514m > f24) ? j13 : j12));
                                } else {
                                    f16 = f29;
                                    f17 = f30;
                                }
                            } else {
                                f16 = f29;
                                f17 = f30;
                            }
                            i18++;
                            f29 = f16;
                            f30 = f17;
                            i19 = i20;
                        }
                        return Unit.f64582a;
                    }
                };
                c25613q.mo31830t(interfaceC21233l);
                objMo31795A2 = interfaceC21233l;
            } else {
                c25613q = c25613qMo31819i;
                i14 = 0;
            }
            C1878n.m3120c(interfaceC4280iMo6436d1, (InterfaceC21233l) objMo31795A2, c25613q, i14);
        } else {
            c25613q = c25613qMo31819i;
            c25613q.mo31803I();
        }
        C25550S0 c25550s0M31919a0 = c25613q.m31919a0();
        if (c25550s0M31919a0 != null) {
            c25550s0M31919a0.f87827d = new InterfaceC21237p() { // from class: w0.x4
                @Override // p803oi.InterfaceC21237p
                public final Object invoke(Object obj, Object obj2) {
                    ((Integer) obj2).getClass();
                    int iM16738m = C13017o.m16738m(i10 | 1);
                    int iM16738m2 = C13017o.m16738m(i11);
                    float f12 = f10;
                    float f13 = f11;
                    this.f81788a.m30454c(c23953m4, interfaceC4280i, z10, c24184r4, interfaceC21237p, interfaceC21238q, f12, f13, (InterfaceC25604n) obj, iM16738m, iM16738m2);
                    return Unit.f64582a;
                }
            };
        }
    }
}
