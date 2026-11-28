package p212K;

import ai.C8537n;
import android.graphics.Bitmap;
import android.os.Bundle;
import com.apple.android.music.common.views.VocalAttenuationControl;
import com.apple.android.music.library.model.LibrarySections;
import com.apple.android.music.library3.librarypin.C13017o;
import com.apple.android.music.mediaapi.models.MediaEntity;
import com.apple.android.music.playback.C13449BR;
import com.apple.android.music.playback.model.MediaPlayerTrackInfo;
import com.apple.android.music.player.fragment.C13761V;
import com.apple.android.music.profiles2.ArtistFragment;
import java.util.List;
import java.util.Objects;
import kotlin.Unit;
import kotlin.jvm.internal.C19964F;
import kotlin.jvm.internal.C19981l;
import la.C20236f0;
import p106Ei.C1118N;
import p150H.C1787a;
import p253M0.C3586s;
import p295O1.C4292f;
import p295O1.C4299m;
import p295O1.EnumC4300n;
import p295O1.InterfaceC4289c;
import p378S0.C5656f;
import p419U0.C6544d;
import p419U0.C6545e;
import p419U0.C6546f;
import p438V0.AbstractC6974U;
import p438V0.C6970P;
import p438V0.C6982b;
import p438V0.C6992g;
import p438V0.C6997i0;
import p438V0.C7000k;
import p438V0.C7004m;
import p438V0.C7010r;
import p438V0.C7017y;
import p438V0.InterfaceC6969O;
import p438V0.InterfaceC6977X;
import p438V0.InterfaceC7016x;
import p478X0.AbstractC7569f;
import p478X0.C7564a;
import p478X0.C7565b;
import p478X0.C7572i;
import p478X0.C7573j;
import p478X0.InterfaceC7566c;
import p478X0.InterfaceC7568e;
import p498Y0.C7880e;
import p498Y0.C7882g;
import p591d0.C18029a;
import p660gk.AbstractC18817l;
import p712ja.C19412Y;
import p803oi.InterfaceC21233l;

/* JADX INFO: renamed from: K.F */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class C2951F implements InterfaceC21233l {

    /* JADX INFO: renamed from: a */
    public final /* synthetic */ int f9551a;

    /* JADX INFO: renamed from: b */
    public final /* synthetic */ Object f9552b;

    public /* synthetic */ C2951F(Object obj, int i10) {
        this.f9551a = i10;
        this.f9552b = obj;
    }

    /* JADX WARN: Code duplicated, block: B:71:0x0248  */
    /* JADX WARN: Code duplicated, block: B:84:0x0299  */
    /* JADX WARN: Type inference failed for: r0v39, types: [T, gk.l, java.lang.Object] */
    /* JADX WARN: Type inference failed for: r46v3, types: [T, V0.g] */
    @Override // p803oi.InterfaceC21233l
    public final Object invoke(Object obj) {
        float fCeil;
        int i10;
        int i11;
        C7010r c7010r;
        boolean z10;
        long j10;
        C7564a c7564a;
        float f10;
        float f11;
        C7564a.b bVar;
        long jM10022d;
        int i12 = 0;
        Object obj2 = this.f9552b;
        switch (this.f9551a) {
            case 0:
                C5656f c5656f = (C5656f) obj;
                C2961K c2961k = (C2961K) obj2;
                if (c5656f.getDensity() * c2961k.f9585T < 0.0f || C6546f.m8834c(c5656f.f19163a.mo8250c()) <= 0.0f) {
                    return c5656f.m8254d(new C2947D(0));
                }
                if (C4292f.m6472e(c2961k.f9585T, 0.0f)) {
                    fCeil = 1.0f;
                } else {
                    fCeil = (float) Math.ceil(c5656f.getDensity() * c2961k.f9585T);
                }
                float f12 = 2;
                final float fMin = Math.min(fCeil, (float) Math.ceil(C6546f.m8834c(c5656f.f19163a.mo8250c()) / f12));
                final float f13 = fMin / f12;
                final long jFloatToRawIntBits = (((long) Float.floatToRawIntBits(f13)) << 32) | (((long) Float.floatToRawIntBits(f13)) & 4294967295L);
                final long jFloatToRawIntBits2 = (((long) Float.floatToRawIntBits(Float.intBitsToFloat((int) (c5656f.f19163a.mo8250c() >> 32)) - fMin)) << 32) | (((long) Float.floatToRawIntBits(Float.intBitsToFloat((int) (c5656f.f19163a.mo8250c() & 4294967295L)) - fMin)) & 4294967295L);
                float f14 = fMin * f12;
                boolean z11 = f14 > C6546f.m8834c(c5656f.f19163a.mo8250c());
                AbstractC6974U abstractC6974UMo4869a = c2961k.f9587V.mo4869a(c5656f.f19163a.mo8250c(), c5656f.f19163a.getLayoutDirection(), c5656f);
                if (!(abstractC6974UMo4869a instanceof AbstractC6974U.a)) {
                    if (!(abstractC6974UMo4869a instanceof AbstractC6974U.c)) {
                        boolean z12 = z11;
                        if (!(abstractC6974UMo4869a instanceof AbstractC6974U.b)) {
                            throw new C8537n();
                        }
                        final C6997i0 c6997i0 = c2961k.f9586U;
                        final long j11 = z12 ? 0L : jFloatToRawIntBits;
                        final long jMo8250c = z12 ? c5656f.f19163a.mo8250c() : jFloatToRawIntBits2;
                        final AbstractC7569f c7573j = z12 ? C7572i.f25725a : new C7573j(0, 0, fMin, 0.0f, 30);
                        return c5656f.m8254d(new InterfaceC21233l() { // from class: K.C
                            @Override // p803oi.InterfaceC21233l
                            public final Object invoke(Object obj3) {
                                InterfaceC7566c interfaceC7566c = (InterfaceC7566c) obj3;
                                interfaceC7566c.mo10035Z1();
                                InterfaceC7568e.m10037J1(interfaceC7566c, c6997i0, j11, jMo8250c, 0.0f, c7573j, null, 0, 104);
                                return Unit.f64582a;
                            }
                        });
                    }
                    final C6997i0 c6997i1 = c2961k.f9586U;
                    AbstractC6974U.c cVar = (AbstractC6974U.c) abstractC6974UMo4869a;
                    boolean zM1833f = C1118N.m1833f(cVar.f23507a);
                    C6545e c6545e = cVar.f23507a;
                    if (zM1833f) {
                        final long j12 = c6545e.f22029e;
                        final C7573j c7573j2 = new C7573j(0, 0, fMin, 0.0f, 30);
                        final boolean z13 = z11;
                        return c5656f.m8254d(new InterfaceC21233l() { // from class: K.G
                            @Override // p803oi.InterfaceC21233l
                            public final Object invoke(Object obj3) throws Throwable {
                                long j13;
                                InterfaceC7566c interfaceC7566c = (InterfaceC7566c) obj3;
                                interfaceC7566c.mo10035Z1();
                                boolean z14 = z13;
                                C6997i0 c6997i2 = c6997i1;
                                long j14 = j12;
                                if (z14) {
                                    InterfaceC7568e.m10039O1(interfaceC7566c, c6997i2, 0L, 0L, j14, 0.0f, null, null, 0, C13449BR.isPointerOnTop);
                                } else {
                                    float fIntBitsToFloat = Float.intBitsToFloat((int) (j14 >> 32));
                                    float f15 = f13;
                                    if (fIntBitsToFloat < f15) {
                                        float fIntBitsToFloat2 = Float.intBitsToFloat((int) (interfaceC7566c.mo10050c() >> 32));
                                        float f16 = fMin;
                                        float f17 = fIntBitsToFloat2 - f16;
                                        float fIntBitsToFloat3 = Float.intBitsToFloat((int) (interfaceC7566c.mo10050c() & 4294967295L)) - f16;
                                        C7564a.b bVarMo10004E1 = interfaceC7566c.mo10004E1();
                                        long jM10022d2 = bVarMo10004E1.m10022d();
                                        bVarMo10004E1.m10019a().save();
                                        try {
                                            bVarMo10004E1.f25717a.m10032g(f16, f16, f17, fIntBitsToFloat3, 0);
                                            try {
                                                InterfaceC7568e.m10039O1(interfaceC7566c, c6997i2, 0L, 0L, j14, 0.0f, null, null, 0, C13449BR.isPointerOnTop);
                                                C1787a.m3023i(bVarMo10004E1, jM10022d2);
                                            } catch (Throwable th2) {
                                                th = th2;
                                                j13 = jM10022d2;
                                                C1787a.m3023i(bVarMo10004E1, j13);
                                                throw th;
                                            }
                                        } catch (Throwable th3) {
                                            th = th3;
                                            j13 = jM10022d2;
                                        }
                                    } else {
                                        InterfaceC7568e.m10039O1(interfaceC7566c, c6997i2, jFloatToRawIntBits, jFloatToRawIntBits2, C2949E.m4783b(j14, f15), 0.0f, c7573j2, null, 0, C13449BR.isButtonEnabled);
                                    }
                                }
                                return Unit.f64582a;
                            }
                        });
                    }
                    boolean z14 = z11;
                    if (c2961k.f9584Q == null) {
                        c2961k.f9584Q = new C2943B(0);
                    }
                    C2943B c2943b = c2961k.f9584Q;
                    C19981l.m26522d(c2943b);
                    C7000k c7000k = c2943b.f9541d;
                    C7000k c7000k2 = c7000k;
                    if (c7000k == null) {
                        C7000k c7000kM9449a = C7004m.m9449a();
                        c2943b.f9541d = c7000kM9449a;
                        c7000k2 = c7000kM9449a;
                    }
                    c7000k2.reset();
                    c7000k2.mo9386A(c6545e, InterfaceC6977X.a.CounterClockwise);
                    if (z14) {
                        i10 = 0;
                    } else {
                        InterfaceC6977X interfaceC6977XM9449a = C7004m.m9449a();
                        interfaceC6977XM9449a.mo9386A(new C6545e(fMin, fMin, c6545e.m8831b() - fMin, c6545e.m8830a() - fMin, C2949E.m4783b(c6545e.f22029e, fMin), C2949E.m4783b(c6545e.f22030f, fMin), C2949E.m4783b(c6545e.f22031g, fMin), C2949E.m4783b(c6545e.f22032h, fMin)), InterfaceC6977X.a.CounterClockwise);
                        i10 = 0;
                        c7000k2.m9443b(c7000k2, interfaceC6977XM9449a, 0);
                    }
                    return c5656f.m8254d(new C2955H(c7000k2, i10, c6997i1));
                }
                C6997i0 c6997i2 = c2961k.f9586U;
                AbstractC6974U.a aVar = (AbstractC6974U.a) abstractC6974UMo4869a;
                if (z11) {
                    return c5656f.m8254d(new C2957I(aVar, i12, c6997i2));
                }
                if (c6997i2 != null) {
                    c7010r = new C7010r(C7017y.m9469b(c6997i2.f23578a, 1.0f), 5);
                    i11 = 1;
                } else {
                    i11 = 0;
                    c7010r = null;
                }
                final C6544d c6544dM9442a = aVar.f23505a.m9442a();
                if (c2961k.f9584Q == null) {
                    c2961k.f9584Q = new C2943B(0);
                }
                C2943B c2943b2 = c2961k.f9584Q;
                C19981l.m26522d(c2943b2);
                C7000k c7000k3 = c2943b2.f9541d;
                C7000k c7000k4 = c7000k3;
                if (c7000k3 == null) {
                    C7000k c7000kM9449a2 = C7004m.m9449a();
                    c2943b2.f9541d = c7000kM9449a2;
                    c7000k4 = c7000kM9449a2;
                }
                c7000k4.reset();
                c7000k4.mo9389E(c6544dM9442a, InterfaceC6977X.a.CounterClockwise);
                c7000k4.m9443b(c7000k4, aVar.f23505a, 0);
                final C19964F c19964f = new C19964F();
                float f15 = c6544dM9442a.f22023c;
                float f16 = c6544dM9442a.f22021a;
                int iCeil = (int) Math.ceil(f15 - f16);
                float f17 = c6544dM9442a.f22024d;
                float f18 = c6544dM9442a.f22022b;
                long jCeil = (((long) ((int) Math.ceil(f17 - f18))) & 4294967295L) | (((long) iCeil) << 32);
                C2943B c2943b3 = c2961k.f9584Q;
                C19981l.m26522d(c2943b3);
                C6992g c6992gM16727b = c2943b3.f9538a;
                C6982b c6982bM26720b = c2943b3.f9539b;
                C6970P c6970p = c6992gM16727b != null ? new C6970P(c6992gM16727b.m9430a()) : null;
                if (c6970p != null && c6970p.f23498a == 0) {
                    z10 = true;
                } else {
                    C6970P c6970p2 = c6992gM16727b != null ? new C6970P(c6992gM16727b.m9430a()) : null;
                    if (c6970p2 != null && i11 == c6970p2.f23498a) {
                        z10 = true;
                    } else {
                        z10 = false;
                    }
                }
                try {
                    try {
                        if (c6992gM16727b != null && c6982bM26720b != null) {
                            j10 = jCeil;
                            float fIntBitsToFloat = Float.intBitsToFloat((int) (c5656f.f19163a.mo8250c() >> 32));
                            Bitmap bitmap = c6992gM16727b.f23555a;
                            if (fIntBitsToFloat > bitmap.getWidth() || Float.intBitsToFloat((int) (c5656f.f19163a.mo8250c() & 4294967295L)) > bitmap.getHeight() || !z10) {
                            }
                            c7564a = c2943b3.f9540c;
                            if (c7564a == null) {
                                c7564a = new C7564a();
                                c2943b3.f9540c = c7564a;
                            }
                            long jM6495c = C4299m.m6495c(j10);
                            EnumC4300n layoutDirection = c5656f.f19163a.getLayoutDirection();
                            C7564a.a aVar2 = c7564a.f25709a;
                            InterfaceC4289c interfaceC4289c = aVar2.f25713a;
                            C7564a c7564a2 = c7564a;
                            EnumC4300n enumC4300n = aVar2.f25714b;
                            final C7010r c7010r2 = c7010r;
                            InterfaceC7016x interfaceC7016x = aVar2.f25715c;
                            long j13 = aVar2.f25716d;
                            aVar2.f25713a = c5656f;
                            aVar2.f25714b = layoutDirection;
                            aVar2.f25715c = c6982bM26720b;
                            aVar2.f25716d = jM6495c;
                            c6982bM26720b.save();
                            InterfaceC7568e.m10047u1(c7564a2, C7017y.f23605b, 0L, jM6495c, 0.0f, 0, 58);
                            f10 = -f16;
                            f11 = -f18;
                            bVar = c7564a2.f25710b;
                            bVar.f25717a.mo10027a(f10, f11);
                            InterfaceC7568e.m10036A(c7564a2, aVar.f23505a, c6997i2, 0.0f, new C7573j(0, 0, f14, 0.0f, 30), null, 0, 52);
                            C6982b c6982b = c6982bM26720b;
                            float f19 = 1;
                            float fIntBitsToFloat2 = (Float.intBitsToFloat((int) (c7564a2.mo10050c() >> 32)) + f19) / Float.intBitsToFloat((int) (c7564a2.mo10050c() >> 32));
                            float fIntBitsToFloat3 = (Float.intBitsToFloat((int) (c7564a2.mo10050c() & 4294967295L)) + f19) / Float.intBitsToFloat((int) (c7564a2.mo10050c() & 4294967295L));
                            C7000k c7000k5 = c7000k4;
                            ?? r46 = c6992gM16727b;
                            long jMo10052t = c7564a2.mo10052t();
                            jM10022d = bVar.m10022d();
                            bVar.m10019a().save();
                            bVar.f25717a.mo10028b(fIntBitsToFloat2, fIntBitsToFloat3, jMo10052t);
                            InterfaceC7568e.m10036A(c7564a2, c7000k5, c6997i2, 0.0f, null, null, 0, 28);
                            bVar.m10019a().mo9412g();
                            bVar.m10026h(jM10022d);
                            bVar.f25717a.mo10027a(-f10, -f11);
                            c6982b.mo9412g();
                            aVar2.f25713a = interfaceC4289c;
                            aVar2.f25714b = enumC4300n;
                            aVar2.f25715c = interfaceC7016x;
                            aVar2.f25716d = j13;
                            r46.m9431b();
                            c19964f.f64587a = r46;
                            final long j14 = j10;
                            return c5656f.m8254d(new InterfaceC21233l() { // from class: K.J
                                @Override // p803oi.InterfaceC21233l
                                public final Object invoke(Object obj3) throws Throwable {
                                    float f20;
                                    float f21;
                                    C19964F c19964f2 = c19964f;
                                    long j15 = j14;
                                    C7010r c7010r3 = c7010r2;
                                    InterfaceC7566c interfaceC7566c = (InterfaceC7566c) obj3;
                                    interfaceC7566c.mo10035Z1();
                                    C6544d c6544d = c6544dM9442a;
                                    C7565b c7565b = interfaceC7566c.mo10004E1().f25717a;
                                    float f22 = c6544d.f22021a;
                                    float f23 = c6544d.f22022b;
                                    c7565b.mo10027a(f22, f23);
                                    try {
                                        InterfaceC6969O interfaceC6969O = (InterfaceC6969O) c19964f2.f64587a;
                                        f20 = f22;
                                        try {
                                            InterfaceC7568e.m10042b1(interfaceC7566c, interfaceC6969O, 0L, j15, 0L, 0L, 0.0f, null, c7010r3, 0, 0, 890);
                                            interfaceC7566c.mo10004E1().f25717a.mo10027a(-f20, -f23);
                                            return Unit.f64582a;
                                        } catch (Throwable th2) {
                                            th = th2;
                                            f21 = f23;
                                            interfaceC7566c.mo10004E1().f25717a.mo10027a(-f20, -f21);
                                            throw th;
                                        }
                                    } catch (Throwable th3) {
                                        th = th3;
                                        f20 = f22;
                                        f21 = f23;
                                    }
                                }
                            });
                        }
                        j10 = jCeil;
                        bVar.f25717a.mo10028b(fIntBitsToFloat2, fIntBitsToFloat3, jMo10052t);
                        InterfaceC7568e.m10036A(c7564a2, c7000k5, c6997i2, 0.0f, null, null, 0, 28);
                        bVar.m10019a().mo9412g();
                        bVar.m10026h(jM10022d);
                        bVar.f25717a.mo10027a(-f10, -f11);
                        c6982b.mo9412g();
                        aVar2.f25713a = interfaceC4289c;
                        aVar2.f25714b = enumC4300n;
                        aVar2.f25715c = interfaceC7016x;
                        aVar2.f25716d = j13;
                        r46.m9431b();
                        c19964f.f64587a = r46;
                        final long j15 = j10;
                        return c5656f.m8254d(new InterfaceC21233l() { // from class: K.J
                            @Override // p803oi.InterfaceC21233l
                            public final Object invoke(Object obj3) throws Throwable {
                                float f20;
                                float f21;
                                C19964F c19964f2 = c19964f;
                                long j16 = j15;
                                C7010r c7010r3 = c7010r2;
                                InterfaceC7566c interfaceC7566c = (InterfaceC7566c) obj3;
                                interfaceC7566c.mo10035Z1();
                                C6544d c6544d = c6544dM9442a;
                                C7565b c7565b = interfaceC7566c.mo10004E1().f25717a;
                                float f22 = c6544d.f22021a;
                                float f23 = c6544d.f22022b;
                                c7565b.mo10027a(f22, f23);
                                try {
                                    InterfaceC6969O interfaceC6969O = (InterfaceC6969O) c19964f2.f64587a;
                                    f20 = f22;
                                    try {
                                        InterfaceC7568e.m10042b1(interfaceC7566c, interfaceC6969O, 0L, j16, 0L, 0L, 0.0f, null, c7010r3, 0, 0, 890);
                                        interfaceC7566c.mo10004E1().f25717a.mo10027a(-f20, -f23);
                                        return Unit.f64582a;
                                    } catch (Throwable th2) {
                                        th = th2;
                                        f21 = f23;
                                        interfaceC7566c.mo10004E1().f25717a.mo10027a(-f20, -f21);
                                        throw th;
                                    }
                                } catch (Throwable th3) {
                                    th = th3;
                                    f20 = f22;
                                    f21 = f23;
                                }
                            }
                        });
                    } catch (Throwable th2) {
                        bVar.m10019a().mo9412g();
                        bVar.m10026h(jM10022d);
                        throw th2;
                    }
                    InterfaceC7568e.m10036A(c7564a2, aVar.f23505a, c6997i2, 0.0f, new C7573j(0, 0, f14, 0.0f, 30), null, 0, 52);
                    C6982b c6982b2 = c6982bM26720b;
                    float f110 = 1;
                    float fIntBitsToFloat4 = (Float.intBitsToFloat((int) (c7564a2.mo10050c() >> 32)) + f110) / Float.intBitsToFloat((int) (c7564a2.mo10050c() >> 32));
                    float fIntBitsToFloat5 = (Float.intBitsToFloat((int) (c7564a2.mo10050c() & 4294967295L)) + f110) / Float.intBitsToFloat((int) (c7564a2.mo10050c() & 4294967295L));
                    C7000k c7000k6 = c7000k4;
                    ?? r47 = c6992gM16727b;
                    long jMo10052t2 = c7564a2.mo10052t();
                    jM10022d = bVar.m10022d();
                    bVar.m10019a().save();
                } catch (Throwable th3) {
                    bVar.f25717a.mo10027a(-f10, -f11);
                    throw th3;
                }
                c6992gM16727b = C13017o.m16727b((int) (j10 >> 32), (int) (j10 & 4294967295L), i11);
                c2943b3.f9538a = c6992gM16727b;
                c6982bM26720b = C20236f0.m26720b(c6992gM16727b);
                c2943b3.f9539b = c6982bM26720b;
                c7564a = c2943b3.f9540c;
                if (c7564a == null) {
                    c7564a = new C7564a();
                    c2943b3.f9540c = c7564a;
                }
                long jM6495c2 = C4299m.m6495c(j10);
                EnumC4300n layoutDirection2 = c5656f.f19163a.getLayoutDirection();
                C7564a.a aVar3 = c7564a.f25709a;
                InterfaceC4289c interfaceC4289c2 = aVar3.f25713a;
                C7564a c7564a3 = c7564a;
                EnumC4300n enumC4300n2 = aVar3.f25714b;
                final C7010r c7010r3 = c7010r;
                InterfaceC7016x interfaceC7016x2 = aVar3.f25715c;
                long j16 = aVar3.f25716d;
                aVar3.f25713a = c5656f;
                aVar3.f25714b = layoutDirection2;
                aVar3.f25715c = c6982bM26720b;
                aVar3.f25716d = jM6495c2;
                c6982bM26720b.save();
                InterfaceC7568e.m10047u1(c7564a3, C7017y.f23605b, 0L, jM6495c2, 0.0f, 0, 58);
                f10 = -f16;
                f11 = -f18;
                bVar = c7564a3.f25710b;
                bVar.f25717a.mo10027a(f10, f11);
                break;
            case 1:
                Boolean bool = (Boolean) obj;
                bool.booleanValue();
                ((InterfaceC21233l) obj2).invoke(bool);
                return Unit.f64582a;
            case 2:
                int i13 = VocalAttenuationControl.f43685T;
                Objects.toString((Throwable) obj);
                VocalAttenuationControl vocalAttenuationControl = (VocalAttenuationControl) obj2;
                vocalAttenuationControl.f43708e.f73981a0.setActivated(true);
                vocalAttenuationControl.f43708e.f73980Z.setActivated(true);
                VocalAttenuationControl.InterfaceC12107b interfaceC12107b = vocalAttenuationControl.onStateTransitionListener;
                if (interfaceC12107b != null) {
                    ((C13761V) interfaceC12107b).m17430a(VocalAttenuationControl.EnumC12109d.OFF);
                }
                return Unit.f64582a;
            case 3:
                return Integer.valueOf(((MediaPlayerTrackInfo) ((List) obj2).get(((Integer) obj).intValue())).getId());
            case 4:
                return Unit.f64582a;
            case 5:
                ((InterfaceC21233l) obj).invoke((C18029a) obj2);
                return Unit.f64582a;
            case 6:
                ?? it = (AbstractC18817l) obj;
                C19981l.m26525g(it, "it");
                ((C19964F) obj2).f64587a = it;
                return Unit.f64582a;
            case 7:
                C19981l.m26525g((LibrarySections) obj, "it");
                C19412Y.f62180a.getClass();
                return (Boolean) C19412Y.m25741j().m25679d(C19412Y.m25736c((LibrarySections) obj2), Boolean.FALSE);
            case 8:
                MediaEntity entity = (MediaEntity) obj;
                int i14 = ArtistFragment.f49161f;
                C19981l.m26525g(entity, "entity");
                ArtistFragment artistFragment = (ArtistFragment) obj2;
                if (artistFragment.isFragmentFinishing()) {
                    return Unit.f64582a;
                }
                artistFragment.m17637x1().mo15847t(artistFragment.m17636v1(), entity.toCollectionItemView(new Bundle()));
                return Unit.f64582a;
            default:
                InterfaceC7566c drawWithContent = (InterfaceC7566c) obj;
                C19981l.m26525g(drawWithContent, "$this$drawWithContent");
                C7880e c7880e = (C7880e) obj2;
                drawWithContent.mo10051h1(C4299m.m6494b(drawWithContent.mo10050c()), c7880e, new C3586s(drawWithContent, 12));
                C7882g.m10332a(drawWithContent, c7880e);
                return Unit.f64582a;
        }
    }
}
