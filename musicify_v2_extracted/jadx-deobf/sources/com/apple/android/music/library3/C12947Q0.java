package com.apple.android.music.library3;

import ai.C8541r;
import bi.C10076o;
import bi.C10083v;
import com.apple.android.music.playback.C13449BR;
import com.google.android.gms.internal.measurement.C16991I4;
import com.google.android.gms.internal.measurement.InterfaceC17012L4;
import fi.EnumC18475a;
import gi.AbstractC18775c;
import java.io.Serializable;
import java.util.ArrayList;
import java.util.Collection;
import java.util.HashSet;
import java.util.List;
import java.util.NoSuchElementException;
import java.util.concurrent.CancellationException;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.jvm.internal.C19964F;
import kotlin.jvm.internal.C19965G;
import kotlin.jvm.internal.C19981l;
import la.C20236f0;
import na.InterfaceC20772b;
import p067D1.C0748c;
import p106Ei.InterfaceC1143g0;
import p110F1.C1235a;
import p118F9.C1357c;
import p170I.C2081U0;
import p195J3.C2491c;
import p195J3.C2495e;
import p195J3.C2519q;
import p195J3.C2535y;
import p234L0.C3408a;
import p292Nj.C4059J0;
import p292Nj.C4101g;
import p292Nj.C4130u0;
import p292Nj.EnumC4056I;
import p292Nj.InterfaceC4052G;
import p292Nj.InterfaceC4124r0;
import p334Pj.C4677c;
import p334Pj.EnumC4675a;
import p334Pj.InterfaceC4696v;
import p337Q1.C4719a;
import p355Qj.C4822A;
import p355Qj.C4824B;
import p355Qj.C4828D;
import p355Qj.C4831E0;
import p355Qj.C4835I;
import p355Qj.C4840N;
import p355Qj.C4841O;
import p355Qj.C4842P;
import p355Qj.C4843Q;
import p355Qj.C4844S;
import p355Qj.C4845T;
import p355Qj.C4846U;
import p355Qj.C4847V;
import p355Qj.C4848W;
import p355Qj.C4849X;
import p355Qj.C4850Y;
import p355Qj.C4851Z;
import p355Qj.C4853a0;
import p355Qj.C4854b;
import p355Qj.C4856c;
import p355Qj.C4873k0;
import p355Qj.C4874l;
import p355Qj.C4875l0;
import p355Qj.C4876m;
import p355Qj.C4878n;
import p355Qj.C4881o0;
import p355Qj.C4890t;
import p355Qj.C4891t0;
import p355Qj.C4901y0;
import p355Qj.C4903z0;
import p355Qj.InterfaceC4864g;
import p355Qj.InterfaceC4866h;
import p355Qj.InterfaceC4871j0;
import p355Qj.InterfaceC4893u0;
import p355Qj.InterfaceC4899x0;
import p371Re.InterfaceC5193Q;
import p371Re.InterfaceC5308l;
import p376Rj.C5486a;
import p376Rj.C5495j;
import p376Rj.C5496k;
import p376Rj.C5505t;
import p376Rj.C5506u;
import p376Rj.InterfaceC5503r;
import p625ei.C18311f;
import p625ei.InterfaceC18310e;
import p659gj.C18791j;
import p803oi.InterfaceC21233l;
import p803oi.InterfaceC21237p;
import p803oi.InterfaceC21238q;
import p903uj.AbstractC23547H;
import p903uj.AbstractC23607z;
import p903uj.InterfaceC23563Y;
import p918vj.C23854r;
import p918vj.InterfaceC23838b;
import p960xj.InterfaceC25195f;
import p960xj.InterfaceC25197h;
import p985z1.C25664W;
import p985z1.C25690u;

/* JADX INFO: renamed from: com.apple.android.music.library3.Q0 */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
public final class C12947Q0 implements InterfaceC5308l, InterfaceC5193Q, InterfaceC20772b {
    /* JADX INFO: renamed from: A */
    public static final int m16663A(int i10, int i11) {
        return (i10 >> i11) & 31;
    }

    /* JADX INFO: renamed from: B */
    public static final C4059J0 m16664B(InterfaceC4864g interfaceC4864g, InterfaceC4052G interfaceC4052G) {
        return C4101g.m6221c(interfaceC4052G, null, null, new C4874l(interfaceC4864g, null), 3);
    }

    /* JADX INFO: renamed from: C */
    public static final C5496k m16665C(InterfaceC4864g interfaceC4864g, InterfaceC21237p interfaceC21237p) {
        int i10 = C4841O.f16209a;
        return m16670H(interfaceC4864g, new C4840N(interfaceC21237p, null));
    }

    /* JADX INFO: renamed from: D */
    public static final C4856c m16666D(InterfaceC4696v interfaceC4696v) {
        return new C4856c(interfaceC4696v, false);
    }

    /* JADX INFO: renamed from: E */
    public static final C4875l0 m16667E(InterfaceC4864g interfaceC4864g, InterfaceC4052G interfaceC4052G, InterfaceC4893u0 interfaceC4893u0, Object obj) {
        C4891t0 c4891t0M7098a = C4851Z.m7098a(interfaceC4864g, 1);
        C4901y0 c4901y0M7132a = C4903z0.m7132a(obj);
        return new C4875l0(c4901y0M7132a, C4101g.m6220b(interfaceC4052G, c4891t0M7098a.f16414d, interfaceC4893u0.equals(InterfaceC4893u0.a.f16418a) ? EnumC4056I.DEFAULT : EnumC4056I.UNDISPATCHED, new C4850Y(interfaceC4893u0, c4891t0M7098a.f16411a, c4901y0M7132a, obj, null)));
    }

    /* JADX INFO: renamed from: F */
    public static final C4835I m16668F(InterfaceC4864g interfaceC4864g, int i10) {
        if (i10 > 0) {
            return new C4835I(interfaceC4864g, i10);
        }
        throw new IllegalArgumentException(C2519q.m4021d(i10, "Requested element count ", " should be positive").toString());
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    /* JADX INFO: renamed from: G */
    public static final Object m16669G(C4853a0 c4853a0, Collection collection, AbstractC18775c abstractC18775c) {
        C4876m c4876m;
        if (abstractC18775c instanceof C4876m) {
            c4876m = (C4876m) abstractC18775c;
            int i10 = c4876m.f16337c;
            if ((i10 & Integer.MIN_VALUE) != 0) {
                c4876m.f16337c = i10 - Integer.MIN_VALUE;
            } else {
                c4876m = new C4876m(abstractC18775c);
            }
        } else {
            c4876m = new C4876m(abstractC18775c);
        }
        Object obj = c4876m.f16336b;
        Object obj2 = EnumC18475a.COROUTINE_SUSPENDED;
        int i11 = c4876m.f16337c;
        if (i11 != 0) {
            if (i11 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            Collection collection2 = c4876m.f16335a;
            C8541r.m11034b(obj);
            return collection2;
        }
        C8541r.m11034b(obj);
        InterfaceC4866h<? super Object> c4878n = new C4878n<>(collection);
        c4876m.f16335a = collection;
        c4876m.f16337c = 1;
        return c4853a0.collect(c4878n, c4876m) == obj2 ? obj2 : collection;
    }

    /* JADX INFO: renamed from: H */
    public static final C5496k m16670H(InterfaceC4864g interfaceC4864g, InterfaceC21238q interfaceC21238q) {
        int i10 = C4841O.f16209a;
        return new C5496k(interfaceC21238q, interfaceC4864g, C18311f.f58862a, -2, EnumC4675a.SUSPEND);
    }

    /* JADX INFO: renamed from: I */
    public static final long m16671I(long j10, long j11) {
        int iM31989e;
        int iM31991g = C25664W.m31991g(j10);
        int iM31990f = C25664W.m31990f(j10);
        if ((C25664W.m31991g(j11) < C25664W.m31990f(j10)) && (C25664W.m31991g(j10) < C25664W.m31990f(j11))) {
            if (C25664W.m31985a(j11, j10)) {
                iM31991g = C25664W.m31991g(j11);
                iM31990f = iM31991g;
            } else {
                if (C25664W.m31985a(j10, j11)) {
                    iM31989e = C25664W.m31989e(j11);
                } else {
                    int iM31991g2 = C25664W.m31991g(j11);
                    if (iM31991g >= C25664W.m31990f(j11) || iM31991g2 > iM31991g) {
                        iM31990f = C25664W.m31991g(j11);
                    } else {
                        iM31991g = C25664W.m31991g(j11);
                        iM31989e = C25664W.m31989e(j11);
                    }
                }
                iM31990f -= iM31989e;
            }
        } else if (iM31990f > C25664W.m31991g(j11)) {
            iM31991g -= C25664W.m31989e(j11);
            iM31989e = C25664W.m31989e(j11);
            iM31990f -= iM31989e;
        }
        return C4130u0.m6260d(iM31991g, iM31990f);
    }

    /* JADX INFO: renamed from: J */
    public static boolean m16672J(Object obj, Object obj2) {
        if (obj != obj2) {
            return obj != null && obj.equals(obj2);
        }
        return true;
    }

    /* JADX INFO: renamed from: b */
    public static final Object[] m16673b(Object[] objArr, int i10, Object obj, Object obj2) {
        Object[] objArr2 = new Object[objArr.length + 2];
        C20236f0.m26730l(0, i10, 6, objArr, objArr2);
        C20236f0.m26725g(i10 + 2, i10, objArr.length, objArr, objArr2);
        objArr2[i10] = obj;
        objArr2[i10 + 1] = obj2;
        return objArr2;
    }

    /* JADX INFO: renamed from: d */
    public static final Object[] m16674d(int i10, Object[] objArr) {
        Object[] objArr2 = new Object[objArr.length - 2];
        C20236f0.m26730l(0, i10, 6, objArr, objArr2);
        C20236f0.m26725g(i10, i10 + 2, objArr.length, objArr, objArr2);
        return objArr2;
    }

    /* JADX INFO: renamed from: e */
    public static final C4873k0 m16675e(C4881o0 c4881o0) {
        return new C4873k0(c4881o0, null);
    }

    /* JADX INFO: renamed from: f */
    public static final C4875l0 m16676f(InterfaceC4871j0 interfaceC4871j0) {
        return new C4875l0(interfaceC4871j0, null);
    }

    /* JADX INFO: renamed from: g */
    public static InterfaceC4864g m16677g(InterfaceC4864g interfaceC4864g, int i10) {
        EnumC4675a enumC4675a = EnumC4675a.SUSPEND;
        if (i10 < 0 && i10 != -2 && i10 != -1) {
            throw new IllegalArgumentException(C1357c.m2282a(i10, "Buffer size should be non-negative, BUFFERED, or CONFLATED, but was ").toString());
        }
        if (i10 == -1) {
            enumC4675a = EnumC4675a.DROP_OLDEST;
            i10 = 0;
        }
        int i11 = i10;
        EnumC4675a enumC4675a2 = enumC4675a;
        return interfaceC4864g instanceof InterfaceC5503r ? InterfaceC5503r.a.m8119a((InterfaceC5503r) interfaceC4864g, null, i11, enumC4675a2, 1) : new C5495j(interfaceC4864g, null, i11, enumC4675a2, 2);
    }

    /* JADX INFO: renamed from: h */
    public static final C4854b m16678h(InterfaceC21237p interfaceC21237p) {
        return new C4854b(interfaceC21237p, C18311f.f58862a, -2, EnumC4675a.SUSPEND);
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX INFO: renamed from: i */
    public static final Serializable m16679i(InterfaceC4864g interfaceC4864g, InterfaceC4866h interfaceC4866h, AbstractC18775c abstractC18775c) throws Throwable {
        C4822A c4822a;
        C19964F c19964f;
        InterfaceC4124r0 interfaceC4124r0;
        CancellationException cancellationExceptionMo6134i;
        if (abstractC18775c instanceof C4822A) {
            c4822a = (C4822A) abstractC18775c;
            int i10 = c4822a.f16118c;
            if ((i10 & Integer.MIN_VALUE) != 0) {
                c4822a.f16118c = i10 - Integer.MIN_VALUE;
            } else {
                c4822a = new C4822A(abstractC18775c);
            }
        } else {
            c4822a = new C4822A(abstractC18775c);
        }
        Object obj = c4822a.f16117b;
        EnumC18475a enumC18475a = EnumC18475a.COROUTINE_SUSPENDED;
        int i11 = c4822a.f16118c;
        if (i11 == 0) {
            C19964F c19964fM4050a = C2535y.m4050a(obj);
            try {
                C4824B c4824b = new C4824B(interfaceC4866h, c19964fM4050a);
                c4822a.f16116a = c19964fM4050a;
                c4822a.f16118c = 1;
                if (interfaceC4864g.collect(c4824b, c4822a) == enumC18475a) {
                    return enumC18475a;
                }
                return null;
            } catch (Throwable th2) {
                th = th2;
                c19964f = c19964fM4050a;
            }
        } else {
            if (i11 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            c19964f = c4822a.f16116a;
            try {
                C8541r.m11034b(obj);
                return null;
            } catch (Throwable th3) {
                th = th3;
            }
        }
        Throwable th4 = (Throwable) c19964f.f64587a;
        if ((th4 != null && th4.equals(th)) || ((interfaceC4124r0 = (InterfaceC4124r0) c4822a.getContext().get(InterfaceC4124r0.a.f13827a)) != null && interfaceC4124r0.mo6133e0() && (cancellationExceptionMo6134i = interfaceC4124r0.mo6134i()) != null && cancellationExceptionMo6134i.equals(th))) {
            throw th;
        }
        if (th4 == null) {
            return th;
        }
        if (th instanceof CancellationException) {
            C3408a.m5302g(th4, th);
            throw th4;
        }
        C3408a.m5302g(th, th4);
        throw th;
    }

    /* JADX INFO: renamed from: j */
    public static final Object m16680j(InterfaceC4864g interfaceC4864g, Continuation continuation) {
        Object objCollect = interfaceC4864g.collect(C5505t.f18772a, continuation);
        return objCollect == EnumC18475a.COROUTINE_SUSPENDED ? objCollect : Unit.f64582a;
    }

    /* JADX INFO: renamed from: k */
    public static final Object m16681k(InterfaceC4864g interfaceC4864g, InterfaceC21237p interfaceC21237p, Continuation continuation) {
        Object objM16680j = m16680j(m16677g(m16665C(interfaceC4864g, interfaceC21237p), 0), continuation);
        return objM16680j == EnumC18475a.COROUTINE_SUSPENDED ? objM16680j : Unit.f64582a;
    }

    /* JADX INFO: renamed from: l */
    public static final InterfaceC25195f m16682l(InterfaceC25195f receiver, HashSet hashSet) {
        InterfaceC25195f interfaceC25195fM16682l;
        C23854r c23854r = C23854r.f79693a;
        InterfaceC23563Y interfaceC23563YMo25035p0 = c23854r.mo25035p0(receiver);
        if (!hashSet.add(interfaceC23563YMo25035p0)) {
            return null;
        }
        InterfaceC1143g0 interfaceC1143g0M30226q = InterfaceC23838b.a.m30226q(interfaceC23563YMo25035p0);
        if (interfaceC1143g0M30226q != null) {
            if (!(interfaceC1143g0M30226q instanceof InterfaceC1143g0)) {
                StringBuilder sb2 = new StringBuilder("ClassicTypeSystemContext couldn't handle: ");
                sb2.append(interfaceC1143g0M30226q);
                sb2.append(", ");
                throw new IllegalArgumentException(C2491c.m3974c(C19965G.f64588a, interfaceC1143g0M30226q.getClass(), sb2).toString());
            }
            InterfaceC25195f interfaceC25195fM1373n = C0748c.m1373n(interfaceC1143g0M30226q);
            InterfaceC25195f interfaceC25195fM16682l2 = m16682l(interfaceC25195fM1373n, hashSet);
            if (interfaceC25195fM16682l2 == null) {
                return null;
            }
            boolean z10 = InterfaceC23838b.a.m30186B(c23854r.mo25035p0(interfaceC25195fM1373n)) || ((interfaceC25195fM1373n instanceof InterfaceC25197h) && InterfaceC23838b.a.m30192H((InterfaceC25197h) interfaceC25195fM1373n));
            if ((interfaceC25195fM16682l2 instanceof InterfaceC25197h) && InterfaceC23838b.a.m30192H((InterfaceC25197h) interfaceC25195fM16682l2) && InterfaceC23838b.a.m30191G(receiver) && z10) {
                return c23854r.m30249q0(interfaceC25195fM1373n);
            }
            return (InterfaceC23838b.a.m30191G(interfaceC25195fM16682l2) || !InterfaceC23838b.a.m30189E(receiver)) ? interfaceC25195fM16682l2 : c23854r.m30249q0(interfaceC25195fM16682l2);
        }
        if (InterfaceC23838b.a.m30186B(interfaceC23563YMo25035p0)) {
            C19981l.m26525g(receiver, "$receiver");
            if (!(receiver instanceof AbstractC23607z)) {
                StringBuilder sb3 = new StringBuilder("ClassicTypeSystemContext couldn't handle: ");
                sb3.append(receiver);
                sb3.append(", ");
                throw new IllegalArgumentException(C2491c.m3974c(C19965G.f64588a, receiver.getClass(), sb3).toString());
            }
            AbstractC23547H abstractC23547HM24953i = C18791j.m24953i((AbstractC23607z) receiver);
            if (abstractC23547HM24953i == null || (interfaceC25195fM16682l = m16682l(abstractC23547HM24953i, hashSet)) == null) {
                return null;
            }
            if (!InterfaceC23838b.a.m30191G(receiver)) {
                return interfaceC25195fM16682l;
            }
            if (!InterfaceC23838b.a.m30191G(interfaceC25195fM16682l) && (!(interfaceC25195fM16682l instanceof InterfaceC25197h) || !InterfaceC23838b.a.m30192H((InterfaceC25197h) interfaceC25195fM16682l))) {
                return c23854r.m30249q0(interfaceC25195fM16682l);
            }
        }
        return receiver;
    }

    /* JADX INFO: renamed from: m */
    public static final C4856c m16683m(C4677c c4677c) {
        return new C4856c(c4677c, true);
    }

    /* JADX INFO: renamed from: n */
    public static byte[] m16684n(byte[] bArr) {
        if (bArr.length != 16) {
            throw new IllegalArgumentException("value must be a block.");
        }
        byte[] bArr2 = new byte[16];
        for (int i10 = 0; i10 < 16; i10++) {
            byte b10 = (byte) ((bArr[i10] << 1) & C13449BR.isShowOffYourPlaylistMode);
            bArr2[i10] = b10;
            if (i10 < 15) {
                bArr2[i10] = (byte) (((byte) ((bArr[i10 + 1] >> 7) & 1)) | b10);
            }
        }
        bArr2[15] = (byte) (((byte) ((bArr[0] >> 7) & 135)) ^ bArr2[15]);
        return bArr2;
    }

    /* JADX INFO: renamed from: o */
    public static final InterfaceC4864g m16685o(InterfaceC4864g interfaceC4864g) {
        return interfaceC4864g instanceof InterfaceC4899x0 ? interfaceC4864g : C4890t.m7128a(interfaceC4864g, C4890t.f16409a, C4890t.f16410b);
    }

    /* JADX INFO: renamed from: p */
    public static final C4828D m16686p(InterfaceC4864g interfaceC4864g, int i10) {
        if (i10 >= 0) {
            return new C4828D(interfaceC4864g, i10);
        }
        throw new IllegalArgumentException(C1357c.m2282a(i10, "Drop count should be non-negative, but had ").toString());
    }

    /* JADX INFO: renamed from: q */
    public static final Object m16687q(InterfaceC4866h interfaceC4866h, InterfaceC4864g interfaceC4864g, Continuation continuation) throws Throwable {
        if (interfaceC4866h instanceof C4831E0) {
            throw ((C4831E0) interfaceC4866h).f16155a;
        }
        Object objCollect = interfaceC4864g.collect(interfaceC4866h, continuation);
        return objCollect == EnumC18475a.COROUTINE_SUSPENDED ? objCollect : Unit.f64582a;
    }

    /* JADX INFO: renamed from: r */
    public static final int m16688r(int i10, List list) {
        int i11;
        byte b10;
        int i12 = ((C25690u) C10083v.m14456l0(list)).f88330c;
        if (i10 > ((C25690u) C10083v.m14456l0(list)).f88330c) {
            C1235a.m2146a("Index " + i10 + " should be less or equal than last line's end " + i12);
        }
        int size = list.size() - 1;
        int i13 = 0;
        while (true) {
            if (i13 > size) {
                i11 = -(i13 + 1);
                break;
            }
            i11 = (i13 + size) >>> 1;
            C25690u c25690u = (C25690u) list.get(i11);
            if (c25690u.f88329b > i10) {
                b10 = 1;
            } else {
                b10 = c25690u.f88330c <= i10 ? (byte) -1 : (byte) 0;
            }
            if (b10 >= 0) {
                if (b10 <= 0) {
                    break;
                }
                size = i11 - 1;
            } else {
                i13 = i11 + 1;
            }
        }
        if (i11 >= 0 && i11 < list.size()) {
            return i11;
        }
        StringBuilder sbM3981c = C2495e.m3981c(i11, "Found paragraph index ", " should be in range [0, ");
        sbM3981c.append(list.size());
        sbM3981c.append(").\nDebug info: index=");
        sbM3981c.append(i10);
        sbM3981c.append(", paragraphs=[");
        sbM3981c.append(C4719a.m7008b(list, null, new C2081U0(9), 31));
        sbM3981c.append(']');
        C1235a.m2146a(sbM3981c.toString());
        return i11;
    }

    /* JADX INFO: renamed from: s */
    public static final int m16689s(int i10, List list) {
        byte b10;
        int size = list.size() - 1;
        int i11 = 0;
        while (i11 <= size) {
            int i12 = (i11 + size) >>> 1;
            C25690u c25690u = (C25690u) list.get(i12);
            if (c25690u.f88331d > i10) {
                b10 = 1;
            } else {
                b10 = c25690u.f88332e <= i10 ? (byte) -1 : (byte) 0;
            }
            if (b10 < 0) {
                i11 = i12 + 1;
            } else {
                if (b10 <= 0) {
                    return i12;
                }
                size = i12 - 1;
            }
        }
        return -(i11 + 1);
    }

    /* JADX INFO: renamed from: t */
    public static final int m16690t(ArrayList arrayList, float f10) {
        byte b10;
        if (f10 <= 0.0f) {
            return 0;
        }
        if (f10 >= ((C25690u) C10083v.m14456l0(arrayList)).f88334g) {
            return C10076o.m14389s(arrayList);
        }
        int size = arrayList.size() - 1;
        int i10 = 0;
        while (i10 <= size) {
            int i11 = (i10 + size) >>> 1;
            C25690u c25690u = (C25690u) arrayList.get(i11);
            if (c25690u.f88333f > f10) {
                b10 = 1;
            } else {
                b10 = c25690u.f88334g <= f10 ? (byte) -1 : (byte) 0;
            }
            if (b10 < 0) {
                i10 = i11 + 1;
            } else {
                if (b10 <= 0) {
                    return i11;
                }
                size = i11 - 1;
            }
        }
        return -(i10 + 1);
    }

    /* JADX INFO: renamed from: u */
    public static final void m16691u(ArrayList arrayList, long j10, InterfaceC21233l interfaceC21233l) {
        int size = arrayList.size();
        for (int iM16688r = m16688r(C25664W.m31991g(j10), arrayList); iM16688r < size; iM16688r++) {
            C25690u c25690u = (C25690u) arrayList.get(iM16688r);
            if (c25690u.f88329b >= C25664W.m31990f(j10)) {
                return;
            }
            if (c25690u.f88329b != c25690u.f88330c) {
                interfaceC21233l.invoke(c25690u);
            }
        }
    }

    /* JADX WARN: Code duplicated, block: B:27:0x0059  */
    /* JADX WARN: Code duplicated, block: B:33:0x006d  */
    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    /* JADX WARN: Type inference failed for: r3v0, types: [T, Uj.y] */
    /* JADX INFO: renamed from: v */
    public static final Object m16692v(InterfaceC4864g interfaceC4864g, Continuation continuation) {
        C4844S c4844s;
        C19964F c19964f;
        C5486a e10;
        C4842P c4842p;
        if (continuation instanceof C4844S) {
            c4844s = (C4844S) continuation;
            int i10 = c4844s.f16221d;
            if ((i10 & Integer.MIN_VALUE) != 0) {
                c4844s.f16221d = i10 - Integer.MIN_VALUE;
            } else {
                c4844s = new C4844S(continuation);
            }
        } else {
            c4844s = new C4844S(continuation);
        }
        Object obj = c4844s.f16220c;
        Object obj2 = EnumC18475a.COROUTINE_SUSPENDED;
        int i11 = c4844s.f16221d;
        ?? r10 = C5506u.f18773a;
        if (i11 == 0) {
            C19964F c19964fM4050a = C2535y.m4050a(obj);
            c19964fM4050a.f64587a = r10;
            C4842P c4842p2 = new C4842P(c19964fM4050a);
            try {
                c4844s.f16218a = c19964fM4050a;
                c4844s.f16219b = c4842p2;
                c4844s.f16221d = 1;
                if (interfaceC4864g.collect(c4842p2, c4844s) == obj2) {
                    return obj2;
                }
                c19964f = c19964fM4050a;
            } catch (C5486a e11) {
                c19964f = c19964fM4050a;
                e10 = e11;
                c4842p = c4842p2;
                if (e10.f18702a == c4842p) {
                    throw e10;
                }
                C4130u0.m6265i(c4844s.getContext());
            }
        } else {
            if (i11 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            c4842p = c4844s.f16219b;
            c19964f = c4844s.f16218a;
            try {
                C8541r.m11034b(obj);
            } catch (C5486a e12) {
                e10 = e12;
                if (e10.f18702a == c4842p) {
                    throw e10;
                }
                C4130u0.m6265i(c4844s.getContext());
            }
        }
        T t9 = c19964f.f64587a;
        if (t9 != r10) {
            return t9;
        }
        throw new NoSuchElementException("Expected at least one element");
    }

    /* JADX WARN: Code duplicated, block: B:27:0x0059  */
    /* JADX WARN: Code duplicated, block: B:33:0x006d  */
    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    /* JADX WARN: Type inference failed for: r3v0, types: [T, Uj.y] */
    /* JADX INFO: renamed from: w */
    public static final Object m16693w(InterfaceC4864g interfaceC4864g, InterfaceC21237p interfaceC21237p, Continuation continuation) {
        C4845T c4845t;
        C19964F c19964f;
        C5486a e10;
        C4843Q c4843q;
        if (continuation instanceof C4845T) {
            c4845t = (C4845T) continuation;
            int i10 = c4845t.f16225d;
            if ((i10 & Integer.MIN_VALUE) != 0) {
                c4845t.f16225d = i10 - Integer.MIN_VALUE;
            } else {
                c4845t = new C4845T(continuation);
            }
        } else {
            c4845t = new C4845T(continuation);
        }
        Object obj = c4845t.f16224c;
        Object obj2 = EnumC18475a.COROUTINE_SUSPENDED;
        int i11 = c4845t.f16225d;
        ?? r10 = C5506u.f18773a;
        if (i11 == 0) {
            C19964F c19964fM4050a = C2535y.m4050a(obj);
            c19964fM4050a.f64587a = r10;
            C4843Q c4843q2 = new C4843Q(interfaceC21237p, c19964fM4050a);
            try {
                c4845t.f16222a = c19964fM4050a;
                c4845t.f16223b = c4843q2;
                c4845t.f16225d = 1;
                if (interfaceC4864g.collect(c4843q2, c4845t) == obj2) {
                    return obj2;
                }
                c19964f = c19964fM4050a;
            } catch (C5486a e11) {
                c19964f = c19964fM4050a;
                e10 = e11;
                c4843q = c4843q2;
                if (e10.f18702a == c4843q) {
                    throw e10;
                }
                C4130u0.m6265i(c4845t.getContext());
            }
        } else {
            if (i11 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            c4843q = c4845t.f16223b;
            c19964f = c4845t.f16222a;
            try {
                C8541r.m11034b(obj);
            } catch (C5486a e12) {
                e10 = e12;
                if (e10.f18702a == c4843q) {
                    throw e10;
                }
                C4130u0.m6265i(c4845t.getContext());
            }
        }
        T t9 = c19964f.f64587a;
        if (t9 != r10) {
            return t9;
        }
        throw new NoSuchElementException("Expected at least one element matching the predicate");
    }

    /* JADX WARN: Code duplicated, block: B:27:0x0055  */
    /* JADX WARN: Code duplicated, block: B:30:0x005f  */
    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    /* JADX INFO: renamed from: x */
    public static final Object m16694x(InterfaceC4864g interfaceC4864g, Continuation continuation) {
        C4848W c4848w;
        C19964F c19964f;
        C5486a e10;
        C4846U c4846u;
        if (continuation instanceof C4848W) {
            c4848w = (C4848W) continuation;
            int i10 = c4848w.f16237d;
            if ((i10 & Integer.MIN_VALUE) != 0) {
                c4848w.f16237d = i10 - Integer.MIN_VALUE;
            } else {
                c4848w = new C4848W(continuation);
            }
        } else {
            c4848w = new C4848W(continuation);
        }
        Object obj = c4848w.f16236c;
        Object obj2 = EnumC18475a.COROUTINE_SUSPENDED;
        int i11 = c4848w.f16237d;
        if (i11 == 0) {
            C19964F c19964fM4050a = C2535y.m4050a(obj);
            C4846U c4846u2 = new C4846U(c19964fM4050a);
            try {
                c4848w.f16234a = c19964fM4050a;
                c4848w.f16235b = c4846u2;
                c4848w.f16237d = 1;
                if (interfaceC4864g.collect(c4846u2, c4848w) == obj2) {
                    return obj2;
                }
                c19964f = c19964fM4050a;
            } catch (C5486a e11) {
                c19964f = c19964fM4050a;
                e10 = e11;
                c4846u = c4846u2;
                if (e10.f18702a == c4846u) {
                    throw e10;
                }
                C4130u0.m6265i(c4848w.getContext());
            }
        } else {
            if (i11 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            c4846u = c4848w.f16235b;
            c19964f = c4848w.f16234a;
            try {
                C8541r.m11034b(obj);
            } catch (C5486a e12) {
                e10 = e12;
                if (e10.f18702a == c4846u) {
                    throw e10;
                }
                C4130u0.m6265i(c4848w.getContext());
            }
        }
        return c19964f.f64587a;
    }

    /* JADX WARN: Code duplicated, block: B:27:0x0055  */
    /* JADX WARN: Code duplicated, block: B:30:0x005f  */
    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    /* JADX INFO: renamed from: y */
    public static final Object m16695y(InterfaceC4864g interfaceC4864g, InterfaceC21237p interfaceC21237p, AbstractC18775c abstractC18775c) {
        C4849X c4849x;
        C19964F c19964f;
        C5486a e10;
        C4847V c4847v;
        if (abstractC18775c instanceof C4849X) {
            c4849x = (C4849X) abstractC18775c;
            int i10 = c4849x.f16241d;
            if ((i10 & Integer.MIN_VALUE) != 0) {
                c4849x.f16241d = i10 - Integer.MIN_VALUE;
            } else {
                c4849x = new C4849X(abstractC18775c);
            }
        } else {
            c4849x = new C4849X(abstractC18775c);
        }
        Object obj = c4849x.f16240c;
        Object obj2 = EnumC18475a.COROUTINE_SUSPENDED;
        int i11 = c4849x.f16241d;
        if (i11 == 0) {
            C19964F c19964fM4050a = C2535y.m4050a(obj);
            C4847V c4847v2 = new C4847V(interfaceC21237p, c19964fM4050a);
            try {
                c4849x.f16238a = c19964fM4050a;
                c4849x.f16239b = c4847v2;
                c4849x.f16241d = 1;
                if (interfaceC4864g.collect(c4847v2, c4849x) == obj2) {
                    return obj2;
                }
                c19964f = c19964fM4050a;
            } catch (C5486a e11) {
                c19964f = c19964fM4050a;
                e10 = e11;
                c4847v = c4847v2;
                if (e10.f18702a == c4847v) {
                    throw e10;
                }
                C4130u0.m6265i(c4849x.getContext());
            }
        } else {
            if (i11 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            c4847v = c4849x.f16239b;
            c19964f = c4849x.f16238a;
            try {
                C8541r.m11034b(obj);
            } catch (C5486a e12) {
                e10 = e12;
                if (e10.f18702a == c4847v) {
                    throw e10;
                }
                C4130u0.m6265i(c4849x.getContext());
            }
        }
        return c19964f.f64587a;
    }

    /* JADX INFO: renamed from: z */
    public static final InterfaceC4864g m16696z(InterfaceC4864g interfaceC4864g, InterfaceC18310e interfaceC18310e) {
        if (interfaceC18310e.get(InterfaceC4124r0.a.f13827a) == null) {
            if (interfaceC18310e.equals(C18311f.f58862a)) {
                return interfaceC4864g;
            }
            return interfaceC4864g instanceof InterfaceC5503r ? InterfaceC5503r.a.m8119a((InterfaceC5503r) interfaceC4864g, interfaceC18310e, 0, null, 6) : new C5495j(interfaceC4864g, interfaceC18310e, 0, null, 12);
        }
        throw new IllegalArgumentException(("Flow context cannot contain job in it. Had " + interfaceC18310e).toString());
    }

    @Override // p371Re.InterfaceC5193Q
    /* JADX INFO: renamed from: a */
    public Object mo500a() {
        return Long.valueOf(((InterfaceC17012L4) C16991I4.f54898b.get()).mo20932j0());
    }

    @Override // p371Re.InterfaceC5308l
    /* JADX INFO: renamed from: c */
    public String mo7444c(String str, String str2) {
        return null;
    }
}
