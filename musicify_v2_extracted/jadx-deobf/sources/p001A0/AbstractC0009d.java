package p001A0;

import ai.C8531h;
import com.apple.android.music.browse.C10645i;
import com.google.android.exoplayer2.C16311C;
import java.util.ArrayList;
import java.util.List;
import java.util.Set;
import kotlin.Unit;
import kotlin.jvm.internal.C19965G;
import kotlin.jvm.internal.C19981l;
import la.C20236f0;
import p022B0.C0212c;
import p108F.C1184K;
import p108F.C1195W;
import p151H0.C1854j;
import p151H0.C1855k;
import p151H0.C1859o;
import p731k8.C19754V;
import p803oi.InterfaceC21222a;
import p803oi.InterfaceC21233l;
import p803oi.InterfaceC21237p;
import p984z0.AbstractC25634x;
import p984z0.C25550S0;
import p984z0.C25565a;
import p984z0.C25576d1;
import p984z0.C25600l1;
import p984z0.C25606n1;
import p984z0.C25608o0;
import p984z0.C25609o1;
import p984z0.C25611p0;
import p984z0.C25622t;
import p984z0.C25628v;
import p984z0.C25635x0;
import p984z0.InterfaceC25536L;
import p984z0.InterfaceC25552T0;
import p984z0.InterfaceC25571c;
import p984z0.InterfaceC25573c1;
import p984z0.InterfaceC25631w;

/* JADX INFO: renamed from: A0.d */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public abstract class AbstractC0009d {

    /* JADX INFO: renamed from: a */
    public final int f23a;

    /* JADX INFO: renamed from: b */
    public final int f24b;

    /* JADX INFO: renamed from: A0.d$A */
    /* JADX INFO: compiled from: MusicApp */
    public static final class A extends AbstractC0009d {

        /* JADX INFO: renamed from: c */
        public static final A f25c;

        static {
            int i10 = 1;
            f25c = new A(0, i10, i10);
        }

        @Override // p001A0.AbstractC0009d
        /* JADX INFO: renamed from: a */
        public final void mo42a(C0013h.a aVar, InterfaceC25571c interfaceC25571c, C25609o1 c25609o1, C1859o c1859o, InterfaceC0010e interfaceC0010e) {
            c1859o.f6005g.m403e((InterfaceC21222a) aVar.m52b(0));
        }
    }

    /* JADX INFO: renamed from: A0.d$B */
    /* JADX INFO: compiled from: MusicApp */
    public static final class B extends AbstractC0009d {

        /* JADX INFO: renamed from: c */
        public static final B f26c;

        static {
            int i10 = 0;
            f26c = new B(i10, i10, 3);
        }

        @Override // p001A0.AbstractC0009d
        /* JADX INFO: renamed from: a */
        public final void mo42a(C0013h.a aVar, InterfaceC25571c interfaceC25571c, C25609o1 c25609o1, C1859o c1859o, InterfaceC0010e interfaceC0010e) {
            c25609o1.m31861O();
        }
    }

    /* JADX INFO: renamed from: A0.d$C */
    /* JADX INFO: compiled from: MusicApp */
    public static final class C extends AbstractC0009d {

        /* JADX INFO: renamed from: c */
        public static final C f27c;

        static {
            int i10 = 1;
            f27c = new C(0, i10, i10);
        }

        @Override // p001A0.AbstractC0009d
        /* JADX INFO: renamed from: a */
        public final void mo42a(C0013h.a aVar, InterfaceC25571c interfaceC25571c, C25609o1 c25609o1, C1859o c1859o, InterfaceC0010e interfaceC0010e) {
            C25550S0 c25550s0 = (C25550S0) aVar.m52b(0);
            C1184K<C25550S0, C1855k> c1184k = c1859o.f6007i;
            C1855k c1855kM2072d = c1184k != null ? c1184k.m2072d(c25550s0) : null;
            if (c1855kM2072d != null) {
                ArrayList<C0212c<C25576d1>> arrayList = c1859o.f6008j;
                if (arrayList == null) {
                    arrayList = new ArrayList<>();
                    c1859o.f6008j = arrayList;
                }
                arrayList.add(c1859o.f6003e);
                c1859o.f6003e = c1855kM2072d.f5994b;
            }
        }
    }

    /* JADX INFO: renamed from: A0.d$D */
    /* JADX INFO: compiled from: MusicApp */
    public static final class D extends AbstractC0009d {

        /* JADX INFO: renamed from: c */
        public static final D f28c = new D(1, 0, 2);

        @Override // p001A0.AbstractC0009d
        /* JADX INFO: renamed from: a */
        public final void mo42a(C0013h.a aVar, InterfaceC25571c interfaceC25571c, C25609o1 c25609o1, C1859o c1859o, InterfaceC0010e interfaceC0010e) {
            int iM51a = aVar.m51a(0);
            int i10 = c25609o1.f88019v;
            int iM31862P = c25609o1.m31862P(c25609o1.m31887r(i10), c25609o1.f87999b);
            int iM31877g = c25609o1.m31877g(c25609o1.m31887r(i10 + 1), c25609o1.f87999b);
            for (int iMax = Math.max(iM31862P, iM31877g - iM51a); iMax < iM31877g; iMax++) {
                Object obj = c25609o1.f88000c[c25609o1.m31878h(iMax)];
                if (obj instanceof C25576d1) {
                    c1859o.m3084e((C25576d1) obj);
                } else if (obj instanceof C25550S0) {
                    ((C25550S0) obj).m31708d();
                }
            }
            if (!(iM51a > 0)) {
                C25628v.m31960a("Check failed");
            }
            int i11 = c25609o1.f88019v;
            int iM31862P2 = c25609o1.m31862P(c25609o1.m31887r(i11), c25609o1.f87999b);
            int iM31877g2 = c25609o1.m31877g(c25609o1.m31887r(i11 + 1), c25609o1.f87999b) - iM51a;
            if (iM31877g2 < iM31862P2) {
                C25628v.m31960a("Check failed");
            }
            c25609o1.m31858L(iM31877g2, iM51a, i11);
            int i12 = c25609o1.f88006i;
            if (i12 >= iM31862P2) {
                c25609o1.f88006i = i12 - iM51a;
            }
        }
    }

    /* JADX INFO: renamed from: A0.d$E */
    /* JADX INFO: compiled from: MusicApp */
    public static final class E extends AbstractC0009d {

        /* JADX INFO: renamed from: c */
        public static final E f29c = new E(1, 2);

        @Override // p001A0.AbstractC0009d
        /* JADX INFO: renamed from: a */
        public final void mo42a(C0013h.a aVar, InterfaceC25571c interfaceC25571c, C25609o1 c25609o1, C1859o c1859o, InterfaceC0010e interfaceC0010e) {
            Object objM52b = aVar.m52b(0);
            C25565a c25565a = (C25565a) aVar.m52b(1);
            int iM51a = aVar.m51a(0);
            if (objM52b instanceof C25576d1) {
                c1859o.m3086h((C25576d1) objM52b);
            }
            Object objM31859M = c25609o1.m31859M(c25609o1.m31873c(c25565a), iM51a, objM52b);
            if (objM31859M instanceof C25576d1) {
                c1859o.m3084e((C25576d1) objM31859M);
            } else if (objM31859M instanceof C25550S0) {
                ((C25550S0) objM31859M).m31708d();
            }
        }
    }

    /* JADX INFO: renamed from: A0.d$F */
    /* JADX INFO: compiled from: MusicApp */
    public static final class F extends AbstractC0009d {

        /* JADX INFO: renamed from: c */
        public static final F f30c;

        static {
            int i10 = 1;
            f30c = new F(0, i10, i10);
        }

        @Override // p001A0.AbstractC0009d
        /* JADX INFO: renamed from: a */
        public final void mo42a(C0013h.a aVar, InterfaceC25571c interfaceC25571c, C25609o1 c25609o1, C1859o c1859o, InterfaceC0010e interfaceC0010e) {
            c25609o1.m31868V(aVar.m52b(0));
        }
    }

    /* JADX INFO: renamed from: A0.d$G */
    /* JADX INFO: compiled from: MusicApp */
    public static final class G extends AbstractC0009d {

        /* JADX INFO: renamed from: c */
        public static final G f31c = new G(0, 2, 1);

        @Override // p001A0.AbstractC0009d
        /* JADX INFO: renamed from: a */
        public final void mo42a(C0013h.a aVar, InterfaceC25571c interfaceC25571c, C25609o1 c25609o1, C1859o c1859o, InterfaceC0010e interfaceC0010e) {
            interfaceC25571c.mo31759a(aVar.m52b(0), (InterfaceC21237p) aVar.m52b(1));
        }
    }

    /* JADX INFO: renamed from: A0.d$H */
    /* JADX INFO: compiled from: MusicApp */
    public static final class H extends AbstractC0009d {

        /* JADX INFO: renamed from: c */
        public static final H f32c = new H(1, 1);

        @Override // p001A0.AbstractC0009d
        /* JADX INFO: renamed from: a */
        public final void mo42a(C0013h.a aVar, InterfaceC25571c interfaceC25571c, C25609o1 c25609o1, C1859o c1859o, InterfaceC0010e interfaceC0010e) {
            Object objM52b = aVar.m52b(0);
            int iM51a = aVar.m51a(0);
            if (objM52b instanceof C25576d1) {
                c1859o.m3086h((C25576d1) objM52b);
            }
            Object objM31859M = c25609o1.m31859M(c25609o1.f88017t, iM51a, objM52b);
            if (objM31859M instanceof C25576d1) {
                c1859o.m3084e((C25576d1) objM31859M);
            } else if (objM31859M instanceof C25550S0) {
                ((C25550S0) objM31859M).m31708d();
            }
        }
    }

    /* JADX INFO: renamed from: A0.d$I */
    /* JADX INFO: compiled from: MusicApp */
    public static final class I extends AbstractC0009d {

        /* JADX INFO: renamed from: c */
        public static final I f33c = new I(1, 0, 2);

        @Override // p001A0.AbstractC0009d
        /* JADX INFO: renamed from: a */
        public final void mo42a(C0013h.a aVar, InterfaceC25571c interfaceC25571c, C25609o1 c25609o1, C1859o c1859o, InterfaceC0010e interfaceC0010e) {
            int iM51a = aVar.m51a(0);
            for (int i10 = 0; i10 < iM51a; i10++) {
                interfaceC25571c.mo28050l();
            }
        }
    }

    /* JADX INFO: renamed from: A0.d$J */
    /* JADX INFO: compiled from: MusicApp */
    public static final class J extends AbstractC0009d {

        /* JADX INFO: renamed from: c */
        public static final J f34c;

        static {
            int i10 = 0;
            f34c = new J(i10, i10, 3);
        }

        @Override // p001A0.AbstractC0009d
        /* JADX INFO: renamed from: a */
        public final void mo42a(C0013h.a aVar, InterfaceC25571c interfaceC25571c, C25609o1 c25609o1, C1859o c1859o, InterfaceC0010e interfaceC0010e) {
            interfaceC25571c.mo27648k();
        }
    }

    /* JADX INFO: renamed from: A0.d$a, reason: case insensitive filesystem */
    /* JADX INFO: compiled from: MusicApp */
    public static final class C26313a extends AbstractC0009d {

        /* JADX INFO: renamed from: c */
        public static final C26313a f35c = new C26313a(1, 0, 2);

        @Override // p001A0.AbstractC0009d
        /* JADX INFO: renamed from: a */
        public final void mo42a(C0013h.a aVar, InterfaceC25571c interfaceC25571c, C25609o1 c25609o1, C1859o c1859o, InterfaceC0010e interfaceC0010e) {
            c25609o1.m31871a(aVar.m51a(0));
        }
    }

    /* JADX INFO: renamed from: A0.d$b, reason: case insensitive filesystem */
    /* JADX INFO: compiled from: MusicApp */
    public static final class C26314b extends AbstractC0009d {

        /* JADX INFO: renamed from: c */
        public static final C26314b f36c = new C26314b(0, 2, 1);

        @Override // p001A0.AbstractC0009d
        /* JADX INFO: renamed from: a */
        public final void mo42a(C0013h.a aVar, InterfaceC25571c interfaceC25571c, C25609o1 c25609o1, C1859o c1859o, InterfaceC0010e interfaceC0010e) {
            C25565a c25565a = (C25565a) aVar.m52b(0);
            Object objM52b = aVar.m52b(1);
            if (objM52b instanceof C25576d1) {
                c1859o.m3086h((C25576d1) objM52b);
            }
            if (c25609o1.f88011n != 0) {
                C25628v.m31960a("Can only append a slot if not current inserting");
            }
            int i10 = c25609o1.f88006i;
            int i11 = c25609o1.f88007j;
            int iM31873c = c25609o1.m31873c(c25565a);
            int iM31877g = c25609o1.m31877g(c25609o1.m31887r(iM31873c + 1), c25609o1.f87999b);
            c25609o1.f88006i = iM31877g;
            c25609o1.f88007j = iM31877g;
            c25609o1.m31893x(1, iM31873c);
            if (i10 >= iM31877g) {
                i10++;
                i11++;
            }
            c25609o1.f88000c[iM31877g] = objM52b;
            c25609o1.f88006i = i10;
            c25609o1.f88007j = i11;
        }
    }

    /* JADX INFO: renamed from: A0.d$c, reason: case insensitive filesystem */
    /* JADX INFO: compiled from: MusicApp */
    public static final class C26315c extends AbstractC0009d {

        /* JADX INFO: renamed from: c */
        public static final C26315c f37c = new C26315c(0, 2, 1);

        @Override // p001A0.AbstractC0009d
        /* JADX INFO: renamed from: a */
        public final void mo42a(C0013h.a aVar, InterfaceC25571c interfaceC25571c, C25609o1 c25609o1, C1859o c1859o, InterfaceC0010e interfaceC0010e) {
            C1854j c1854j = (C1854j) aVar.m52b(1);
            int i10 = c1854j != null ? c1854j.f5992a : 0;
            C0006a c0006a = (C0006a) aVar.m52b(0);
            if (i10 > 0) {
                interfaceC25571c = new C25635x0(interfaceC25571c, i10);
            }
            c0006a.m34h1(interfaceC25571c, c25609o1, c1859o, interfaceC0010e != null ? new C0012g(interfaceC0010e, c25609o1) : null);
        }
    }

    /* JADX INFO: renamed from: A0.d$d, reason: case insensitive filesystem */
    /* JADX INFO: compiled from: MusicApp */
    public static final class C26316d extends AbstractC0009d {

        /* JADX INFO: renamed from: c */
        public static final C26316d f38c = new C26316d(0, 2, 1);

        @Override // p001A0.AbstractC0009d
        /* JADX INFO: renamed from: a */
        public final void mo42a(C0013h.a aVar, InterfaceC25571c interfaceC25571c, C25609o1 c25609o1, C1859o c1859o, InterfaceC0010e interfaceC0010e) {
            int i10 = ((C1854j) aVar.m52b(0)).f5992a;
            List list = (List) aVar.m52b(1);
            int size = list.size();
            for (int i11 = 0; i11 < size; i11++) {
                Object obj = list.get(i11);
                int i12 = i10 + i11;
                interfaceC25571c.mo10099i(i12, obj);
                interfaceC25571c.mo10098e(i12, obj);
            }
        }
    }

    /* JADX INFO: renamed from: A0.d$e, reason: case insensitive filesystem */
    /* JADX INFO: compiled from: MusicApp */
    public static final class C26317e extends AbstractC0009d {

        /* JADX INFO: renamed from: c */
        public static final C26317e f39c = new C26317e(0, 4, 1);

        @Override // p001A0.AbstractC0009d
        /* JADX INFO: renamed from: a */
        public final void mo42a(C0013h.a aVar, InterfaceC25571c interfaceC25571c, C25609o1 c25609o1, C1859o c1859o, InterfaceC0010e interfaceC0010e) {
            C25611p0 c25611p0 = (C25611p0) aVar.m52b(2);
            C25611p0 c25611p1 = (C25611p0) aVar.m52b(3);
            AbstractC25634x abstractC25634x = (AbstractC25634x) aVar.m52b(1);
            C25608o0 c25608o0Mo31740o = (C25608o0) aVar.m52b(0);
            if (c25608o0Mo31740o == null && (c25608o0Mo31740o = abstractC25634x.mo31740o(c25611p0)) == null) {
                C25628v.m31961b("Could not resolve state for movable content");
                throw new C8531h();
            }
            if (c25609o1.f88011n > 0 || c25609o1.m31890u(c25609o1.f88017t + 1) != 1) {
                C25628v.m31960a("Check failed");
            }
            int i10 = c25609o1.f88017t;
            int i11 = c25609o1.f88006i;
            int i12 = c25609o1.f88007j;
            c25609o1.m31871a(1);
            c25609o1.m31864R();
            c25609o1.m31874d();
            C25609o1 c25609o1M31790g = c25608o0Mo31740o.f87997a.m31790g();
            try {
                List listM31895a = C25609o1.a.m31895a(c25609o1M31790g, 2, c25609o1, false, true, true);
                c25609o1M31790g.m31875e(true);
                c25609o1.m31880k();
                c25609o1.m31879j();
                c25609o1.f88017t = i10;
                c25609o1.f88006i = i11;
                c25609o1.f88007j = i12;
                InterfaceC25536L interfaceC25536L = c25611p1.f88026c;
                C19981l.m26523e(interfaceC25536L, "null cannot be cast to non-null type androidx.compose.runtime.RecomposeScopeOwner");
                C25550S0.a.m31710a(c25609o1, listM31895a, (InterfaceC25552T0) interfaceC25536L);
            } catch (Throwable th2) {
                c25609o1M31790g.m31875e(false);
                throw th2;
            }
        }
    }

    /* JADX INFO: renamed from: A0.d$f, reason: case insensitive filesystem */
    /* JADX INFO: compiled from: MusicApp */
    public static final class C26318f extends AbstractC0009d {

        /* JADX INFO: renamed from: c */
        public static final C26318f f40c;

        static {
            int i10 = 0;
            f40c = new C26318f(i10, i10, 3);
        }

        @Override // p001A0.AbstractC0009d
        /* JADX INFO: renamed from: a */
        public final void mo42a(C0013h.a aVar, InterfaceC25571c interfaceC25571c, C25609o1 c25609o1, C1859o c1859o, InterfaceC0010e interfaceC0010e) {
            c25609o1.m31883n(c25609o1.f88017t, new C25622t(c1859o, c25609o1));
        }
    }

    /* JADX INFO: renamed from: A0.d$g, reason: case insensitive filesystem */
    /* JADX INFO: compiled from: MusicApp */
    public static final class C26319g extends AbstractC0009d {

        /* JADX INFO: renamed from: c */
        public static final C26319g f41c = new C26319g(0, 2, 1);

        @Override // p001A0.AbstractC0009d
        /* JADX INFO: renamed from: a */
        public final void mo42a(C0013h.a aVar, InterfaceC25571c interfaceC25571c, C25609o1 c25609o1, C1859o c1859o, InterfaceC0010e interfaceC0010e) {
            int i10;
            C1854j c1854j = (C1854j) aVar.m52b(0);
            int iM31873c = c25609o1.m31873c((C25565a) aVar.m52b(1));
            if (!(c25609o1.f88017t < iM31873c)) {
                C25628v.m31960a("Check failed");
            }
            C19754V.m26290c(c25609o1, interfaceC25571c, iM31873c);
            int i11 = c25609o1.f88017t;
            int iM31853G = c25609o1.f88019v;
            while (iM31853G >= 0 && !c25609o1.m31894y(iM31853G)) {
                iM31853G = c25609o1.m31853G(iM31853G, c25609o1.f87999b);
            }
            int iM31890u = iM31853G + 1;
            int iM31860N = 0;
            while (iM31890u < i11) {
                if (c25609o1.m31891v(i11, iM31890u)) {
                    if (c25609o1.m31894y(iM31890u)) {
                        iM31860N = 0;
                    }
                    iM31890u++;
                } else {
                    iM31860N += c25609o1.m31894y(iM31890u) ? 1 : c25609o1.m31852F(iM31890u);
                    iM31890u += c25609o1.m31890u(iM31890u);
                }
            }
            while (true) {
                i10 = c25609o1.f88017t;
                if (i10 >= iM31873c) {
                    break;
                }
                if (c25609o1.m31891v(iM31873c, i10)) {
                    int i12 = c25609o1.f88017t;
                    if (i12 < c25609o1.f88018u && (c25609o1.f87999b[(c25609o1.m31887r(i12) * 5) + 1] & C16311C.BUFFER_FLAG_ENCRYPTED) != 0) {
                        interfaceC25571c.mo28049j(c25609o1.m31851E(c25609o1.f88017t));
                        iM31860N = 0;
                    }
                    c25609o1.m31864R();
                } else {
                    iM31860N += c25609o1.m31860N();
                }
            }
            if (i10 != iM31873c) {
                C25628v.m31960a("Check failed");
            }
            c1854j.f5992a = iM31860N;
        }
    }

    /* JADX INFO: renamed from: A0.d$h, reason: case insensitive filesystem */
    /* JADX INFO: compiled from: MusicApp */
    public static final class C26320h extends AbstractC0009d {

        /* JADX INFO: renamed from: c */
        public static final C26320h f42c;

        static {
            int i10 = 1;
            f42c = new C26320h(0, i10, i10);
        }

        @Override // p001A0.AbstractC0009d
        /* JADX INFO: renamed from: a */
        public final void mo42a(C0013h.a aVar, InterfaceC25571c interfaceC25571c, C25609o1 c25609o1, C1859o c1859o, InterfaceC0010e interfaceC0010e) {
            for (Object obj : (Object[]) aVar.m52b(0)) {
                interfaceC25571c.mo28049j(obj);
            }
        }
    }

    /* JADX INFO: renamed from: A0.d$i, reason: case insensitive filesystem */
    /* JADX INFO: compiled from: MusicApp */
    public static final class C26321i extends AbstractC0009d {

        /* JADX INFO: renamed from: c */
        public static final C26321i f43c = new C26321i(0, 2, 1);

        @Override // p001A0.AbstractC0009d
        /* JADX INFO: renamed from: a */
        public final void mo42a(C0013h.a aVar, InterfaceC25571c interfaceC25571c, C25609o1 c25609o1, C1859o c1859o, InterfaceC0010e interfaceC0010e) {
            ((InterfaceC21233l) aVar.m52b(0)).invoke((InterfaceC25631w) aVar.m52b(1));
        }
    }

    /* JADX INFO: renamed from: A0.d$j, reason: case insensitive filesystem */
    /* JADX INFO: compiled from: MusicApp */
    public static final class C26322j extends AbstractC0009d {

        /* JADX INFO: renamed from: c */
        public static final C26322j f44c;

        static {
            int i10 = 0;
            f44c = new C26322j(i10, i10, 3);
        }

        @Override // p001A0.AbstractC0009d
        /* JADX INFO: renamed from: a */
        public final void mo42a(C0013h.a aVar, InterfaceC25571c interfaceC25571c, C25609o1 c25609o1, C1859o c1859o, InterfaceC0010e interfaceC0010e) {
            c25609o1.m31879j();
        }
    }

    /* JADX INFO: renamed from: A0.d$k */
    /* JADX INFO: compiled from: MusicApp */
    public static final class k extends AbstractC0009d {

        /* JADX INFO: renamed from: c */
        public static final k f45c;

        static {
            int i10 = 0;
            f45c = new k(i10, i10, 3);
        }

        @Override // p001A0.AbstractC0009d
        /* JADX INFO: renamed from: a */
        public final void mo42a(C0013h.a aVar, InterfaceC25571c interfaceC25571c, C25609o1 c25609o1, C1859o c1859o, InterfaceC0010e interfaceC0010e) {
            C19754V.m26290c(c25609o1, interfaceC25571c, 0);
            c25609o1.m31879j();
        }
    }

    /* JADX INFO: renamed from: A0.d$l */
    /* JADX INFO: compiled from: MusicApp */
    public static final class l extends AbstractC0009d {

        /* JADX INFO: renamed from: c */
        public static final l f46c;

        static {
            int i10 = 1;
            f46c = new l(0, i10, i10);
        }

        @Override // p001A0.AbstractC0009d
        /* JADX INFO: renamed from: a */
        public final void mo42a(C0013h.a aVar, InterfaceC25571c interfaceC25571c, C25609o1 c25609o1, C1859o c1859o, InterfaceC0010e interfaceC0010e) {
            C0212c<C25576d1> c0212cRemove;
            C25550S0 c25550s0 = (C25550S0) aVar.m52b(0);
            C1184K<C25550S0, C1855k> c1184k = c1859o.f6007i;
            if (c1184k == null || c1184k.m2072d(c25550s0) == null) {
                return;
            }
            ArrayList<C0212c<C25576d1>> arrayList = c1859o.f6008j;
            if (arrayList != null && (c0212cRemove = arrayList.remove(arrayList.size() - 1)) != null) {
                c1859o.f6003e = c0212cRemove;
            }
            c1184k.m2044k(c25550s0);
        }
    }

    /* JADX INFO: renamed from: A0.d$m */
    /* JADX INFO: compiled from: MusicApp */
    public static final class m extends AbstractC0009d {

        /* JADX INFO: renamed from: c */
        public static final m f47c;

        static {
            int i10 = 1;
            f47c = new m(0, i10, i10);
        }

        @Override // p001A0.AbstractC0009d
        /* JADX INFO: renamed from: a */
        public final void mo42a(C0013h.a aVar, InterfaceC25571c interfaceC25571c, C25609o1 c25609o1, C1859o c1859o, InterfaceC0010e interfaceC0010e) {
            C25565a c25565a = (C25565a) aVar.m52b(0);
            c25565a.getClass();
            c25609o1.m31881l(c25609o1.m31873c(c25565a));
        }
    }

    /* JADX INFO: renamed from: A0.d$n */
    /* JADX INFO: compiled from: MusicApp */
    public static final class n extends AbstractC0009d {

        /* JADX INFO: renamed from: c */
        public static final n f48c;

        static {
            int i10 = 0;
            f48c = new n(i10, i10, 3);
        }

        @Override // p001A0.AbstractC0009d
        /* JADX INFO: renamed from: a */
        public final void mo42a(C0013h.a aVar, InterfaceC25571c interfaceC25571c, C25609o1 c25609o1, C1859o c1859o, InterfaceC0010e interfaceC0010e) {
            c25609o1.m31881l(0);
        }
    }

    /* JADX INFO: renamed from: A0.d$o */
    /* JADX INFO: compiled from: MusicApp */
    public static final class o extends AbstractC0009d {

        /* JADX INFO: renamed from: c */
        public static final o f49c = new o(1, 2);

        @Override // p001A0.AbstractC0009d
        /* JADX INFO: renamed from: a */
        public final void mo42a(C0013h.a aVar, InterfaceC25571c interfaceC25571c, C25609o1 c25609o1, C1859o c1859o, InterfaceC0010e interfaceC0010e) {
            Object objInvoke = ((InterfaceC21222a) aVar.m52b(0)).invoke();
            C25565a c25565a = (C25565a) aVar.m52b(1);
            int iM51a = aVar.m51a(0);
            c25565a.getClass();
            c25609o1.m31870X(c25609o1.m31873c(c25565a), objInvoke);
            interfaceC25571c.mo10098e(iM51a, objInvoke);
            interfaceC25571c.mo28049j(objInvoke);
        }

        @Override // p001A0.AbstractC0009d
        /* JADX INFO: renamed from: b */
        public final C25565a mo43b(C0013h.a aVar) {
            return (C25565a) aVar.m52b(1);
        }
    }

    /* JADX INFO: renamed from: A0.d$p */
    /* JADX INFO: compiled from: MusicApp */
    public static final class p extends AbstractC0009d {

        /* JADX INFO: renamed from: c */
        public static final p f50c = new p(0, 2, 1);

        @Override // p001A0.AbstractC0009d
        /* JADX INFO: renamed from: a */
        public final void mo42a(C0013h.a aVar, InterfaceC25571c interfaceC25571c, C25609o1 c25609o1, C1859o c1859o, InterfaceC0010e interfaceC0010e) {
            C25600l1 c25600l1 = (C25600l1) aVar.m52b(1);
            C25565a c25565a = (C25565a) aVar.m52b(0);
            c25609o1.m31874d();
            c25565a.getClass();
            c25609o1.m31847A(c25600l1, c25600l1.m31787d(c25565a));
            c25609o1.m31880k();
        }
    }

    /* JADX INFO: renamed from: A0.d$q */
    /* JADX INFO: compiled from: MusicApp */
    public static final class q extends AbstractC0009d {

        /* JADX INFO: renamed from: c */
        public static final q f51c = new q(0, 3, 1);

        @Override // p001A0.AbstractC0009d
        /* JADX INFO: renamed from: a */
        public final void mo42a(C0013h.a aVar, InterfaceC25571c interfaceC25571c, C25609o1 c25609o1, C1859o c1859o, InterfaceC0010e interfaceC0010e) {
            C0012g c0012g;
            C25600l1 c25600l1 = (C25600l1) aVar.m52b(1);
            C25565a c25565a = (C25565a) aVar.m52b(0);
            C0008c c0008c = (C0008c) aVar.m52b(2);
            C25609o1 c25609o1M31790g = c25600l1.m31790g();
            if (interfaceC0010e != null) {
                try {
                    c0012g = new C0012g(interfaceC0010e, c25609o1);
                } catch (Throwable th2) {
                    c25609o1M31790g.m31875e(false);
                    throw th2;
                }
            } else {
                c0012g = null;
            }
            if (!c0008c.f22c.m48j1()) {
                C25628v.m31960a("FixupList has pending fixup operations that were not realized. Were there mismatched insertNode() and endNodeInsert() calls?");
            }
            c0008c.f21b.m47i1(interfaceC25571c, c25609o1M31790g, c1859o, c0012g);
            Unit unit = Unit.f64582a;
            c25609o1M31790g.m31875e(true);
            c25609o1.m31874d();
            c25565a.getClass();
            c25609o1.m31847A(c25600l1, c25600l1.m31787d(c25565a));
            c25609o1.m31880k();
        }
    }

    /* JADX INFO: renamed from: A0.d$r */
    /* JADX INFO: compiled from: MusicApp */
    public static final class r extends AbstractC0009d {

        /* JADX INFO: renamed from: c */
        public static final r f52c = new r(1, 0, 2);

        @Override // p001A0.AbstractC0009d
        /* JADX INFO: renamed from: a */
        public final void mo42a(C0013h.a aVar, InterfaceC25571c interfaceC25571c, C25609o1 c25609o1, C1859o c1859o, InterfaceC0010e interfaceC0010e) {
            C25565a c25565a;
            int iM31873c;
            int iM51a = aVar.m51a(0);
            if (c25609o1.f88011n != 0) {
                C25628v.m31960a("Cannot move a group while inserting");
            }
            boolean z10 = true;
            if (!(iM51a >= 0)) {
                C25628v.m31960a("Parameter offset is out of bounds");
            }
            if (iM51a == 0) {
                return;
            }
            int i10 = c25609o1.f88017t;
            int i11 = c25609o1.f88019v;
            int i12 = c25609o1.f88018u;
            int i13 = i10;
            while (iM51a > 0) {
                i13 += c25609o1.f87999b[(c25609o1.m31887r(i13) * 5) + 3];
                if (i13 > i12) {
                    C25628v.m31960a("Parameter offset is out of bounds");
                }
                iM51a--;
            }
            int i14 = c25609o1.f87999b[(c25609o1.m31887r(i13) * 5) + 3];
            int iM31877g = c25609o1.m31877g(c25609o1.m31887r(c25609o1.f88017t), c25609o1.f87999b);
            int iM31877g2 = c25609o1.m31877g(c25609o1.m31887r(i13), c25609o1.f87999b);
            int i15 = i13 + i14;
            int iM31877g3 = c25609o1.m31877g(c25609o1.m31887r(i15), c25609o1.f87999b);
            int i16 = iM31877g3 - iM31877g2;
            c25609o1.m31893x(i16, Math.max(c25609o1.f88017t - 1, 0));
            c25609o1.m31892w(i14);
            int[] iArr = c25609o1.f87999b;
            int iM31887r = c25609o1.m31887r(i15) * 5;
            C20236f0.m26724f(c25609o1.m31887r(i10) * 5, iM31887r, (i14 * 5) + iM31887r, iArr, iArr);
            if (i16 > 0) {
                Object[] objArr = c25609o1.f88000c;
                int iM31878h = c25609o1.m31878h(iM31877g2 + i16);
                System.arraycopy(objArr, iM31878h, objArr, iM31877g, c25609o1.m31878h(iM31877g3 + i16) - iM31878h);
            }
            int i17 = iM31877g2 + i16;
            int i18 = i17 - iM31877g;
            int i19 = c25609o1.f88008k;
            int i20 = c25609o1.f88009l;
            int length = c25609o1.f88000c.length;
            int i21 = c25609o1.f88010m;
            int i22 = i10 + i14;
            int i23 = i10;
            while (i23 < i22) {
                boolean z11 = z10;
                int iM31887r2 = c25609o1.m31887r(i23);
                int i24 = i23;
                iArr[(iM31887r2 * 5) + 4] = C25609o1.m31845i(C25609o1.m31845i(c25609o1.m31877g(iM31887r2, iArr) - i18, i21 < iM31887r2 ? 0 : i19, i20, length), c25609o1.f88008k, c25609o1.f88009l, c25609o1.f88000c.length);
                i23 = i24 + 1;
                z10 = z11;
                i18 = i18;
                i19 = i19;
            }
            int i25 = i15 + i14;
            int iM31885p = c25609o1.m31885p();
            int iM31838b = C25606n1.m31838b(c25609o1.f88001d, i15, iM31885p);
            ArrayList arrayList = new ArrayList();
            if (iM31838b >= 0) {
                while (iM31838b < c25609o1.f88001d.size() && (iM31873c = c25609o1.m31873c((c25565a = c25609o1.f88001d.get(iM31838b)))) >= i15 && iM31873c < i25) {
                    arrayList.add(c25565a);
                    c25609o1.f88001d.remove(iM31838b);
                }
            }
            int i26 = i10 - i15;
            int size = arrayList.size();
            for (int i27 = 0; i27 < size; i27++) {
                C25565a c25565a2 = (C25565a) arrayList.get(i27);
                int iM31873c2 = c25609o1.m31873c(c25565a2) + i26;
                if (iM31873c2 >= c25609o1.f88004g) {
                    c25565a2.f87904a = -(iM31885p - iM31873c2);
                } else {
                    c25565a2.f87904a = iM31873c2;
                }
                c25609o1.f88001d.add(C25606n1.m31838b(c25609o1.f88001d, iM31873c2, iM31885p), c25565a2);
            }
            if (c25609o1.m31857K(i15, i14)) {
                C25628v.m31960a("Unexpectedly removed anchors");
            }
            c25609o1.m31882m(i11, c25609o1.f88018u, i10);
            if (i16 > 0) {
                c25609o1.m31858L(i17, i16, i15 - 1);
            }
        }
    }

    /* JADX INFO: renamed from: A0.d$s */
    /* JADX INFO: compiled from: MusicApp */
    public static final class s extends AbstractC0009d {

        /* JADX INFO: renamed from: c */
        public static final s f53c = new s(3, 0, 2);

        @Override // p001A0.AbstractC0009d
        /* JADX INFO: renamed from: a */
        public final void mo42a(C0013h.a aVar, InterfaceC25571c interfaceC25571c, C25609o1 c25609o1, C1859o c1859o, InterfaceC0010e interfaceC0010e) {
            interfaceC25571c.mo10096c(aVar.m51a(0), aVar.m51a(1), aVar.m51a(2));
        }
    }

    /* JADX INFO: renamed from: A0.d$t */
    /* JADX INFO: compiled from: MusicApp */
    public static final class t extends AbstractC0009d {

        /* JADX INFO: renamed from: c */
        public static final t f54c = new t(1, 1);

        @Override // p001A0.AbstractC0009d
        /* JADX INFO: renamed from: a */
        public final void mo42a(C0013h.a aVar, InterfaceC25571c interfaceC25571c, C25609o1 c25609o1, C1859o c1859o, InterfaceC0010e interfaceC0010e) {
            C25565a c25565a = (C25565a) aVar.m52b(0);
            int iM51a = aVar.m51a(0);
            interfaceC25571c.mo28050l();
            c25565a.getClass();
            interfaceC25571c.mo10099i(iM51a, c25609o1.m31851E(c25609o1.m31873c(c25565a)));
        }

        @Override // p001A0.AbstractC0009d
        /* JADX INFO: renamed from: b */
        public final C25565a mo43b(C0013h.a aVar) {
            return (C25565a) aVar.m52b(0);
        }
    }

    /* JADX INFO: renamed from: A0.d$u */
    /* JADX INFO: compiled from: MusicApp */
    public static final class u extends AbstractC0009d {

        /* JADX INFO: renamed from: c */
        public static final u f55c = new u(0, 3, 1);

        @Override // p001A0.AbstractC0009d
        /* JADX INFO: renamed from: a */
        public final void mo42a(C0013h.a aVar, InterfaceC25571c interfaceC25571c, C25609o1 c25609o1, C1859o c1859o, InterfaceC0010e interfaceC0010e) {
            InterfaceC25536L interfaceC25536L = (InterfaceC25536L) aVar.m52b(0);
            C25611p0 c25611p0 = (C25611p0) aVar.m52b(2);
            ((AbstractC25634x) aVar.m52b(1)).mo31739n(c25611p0, C25628v.m31962c(interfaceC25536L, c25611p0, c25609o1, null), interfaceC25571c);
        }
    }

    /* JADX INFO: renamed from: A0.d$v */
    /* JADX INFO: compiled from: MusicApp */
    public static final class v extends AbstractC0009d {

        /* JADX INFO: renamed from: c */
        public static final v f56c;

        static {
            int i10 = 1;
            f56c = new v(0, i10, i10);
        }

        @Override // p001A0.AbstractC0009d
        /* JADX INFO: renamed from: a */
        public final void mo42a(C0013h.a aVar, InterfaceC25571c interfaceC25571c, C25609o1 c25609o1, C1859o c1859o, InterfaceC0010e interfaceC0010e) {
            c1859o.m3086h((C25576d1) aVar.m52b(0));
        }
    }

    /* JADX INFO: renamed from: A0.d$w */
    /* JADX INFO: compiled from: MusicApp */
    public static final class w extends AbstractC0009d {

        /* JADX INFO: renamed from: c */
        public static final w f57c;

        static {
            int i10 = 1;
            f57c = new w(0, i10, i10);
        }

        @Override // p001A0.AbstractC0009d
        /* JADX INFO: renamed from: a */
        public final void mo42a(C0013h.a aVar, InterfaceC25571c interfaceC25571c, C25609o1 c25609o1, C1859o c1859o, InterfaceC0010e interfaceC0010e) {
            C25550S0 c25550s0 = (C25550S0) aVar.m52b(0);
            Set<InterfaceC25573c1> set = c1859o.f5999a;
            if (set == null) {
                return;
            }
            C1855k c1855k = new C1855k(set);
            C1184K<C25550S0, C1855k> c1184kM2076b = c1859o.f6007i;
            if (c1184kM2076b == null) {
                c1184kM2076b = C1195W.m2076b();
                c1859o.f6007i = c1184kM2076b;
            }
            c1184kM2076b.m2046m(c25550s0, c1855k);
            c1859o.f6003e.m403e(new C25576d1(c1855k, -1));
        }
    }

    /* JADX INFO: renamed from: A0.d$x */
    /* JADX INFO: compiled from: MusicApp */
    public static final class x extends AbstractC0009d {

        /* JADX INFO: renamed from: c */
        public static final x f58c;

        static {
            int i10 = 0;
            f58c = new x(i10, i10, 3);
        }

        @Override // p001A0.AbstractC0009d
        /* JADX INFO: renamed from: a */
        public final void mo42a(C0013h.a aVar, InterfaceC25571c interfaceC25571c, C25609o1 c25609o1, C1859o c1859o, InterfaceC0010e interfaceC0010e) {
            c25609o1.m31883n(c25609o1.f88017t, new C10645i(c1859o, 3));
            c25609o1.m31856J();
        }
    }

    /* JADX INFO: renamed from: A0.d$y */
    /* JADX INFO: compiled from: MusicApp */
    public static final class y extends AbstractC0009d {

        /* JADX INFO: renamed from: c */
        public static final y f59c;

        static {
            int i10 = 2;
            f59c = new y(i10, 0, i10);
        }

        @Override // p001A0.AbstractC0009d
        /* JADX INFO: renamed from: a */
        public final void mo42a(C0013h.a aVar, InterfaceC25571c interfaceC25571c, C25609o1 c25609o1, C1859o c1859o, InterfaceC0010e interfaceC0010e) {
            interfaceC25571c.mo10097d(aVar.m51a(0), aVar.m51a(1));
        }
    }

    /* JADX INFO: renamed from: A0.d$z */
    /* JADX INFO: compiled from: MusicApp */
    public static final class z extends AbstractC0009d {

        /* JADX INFO: renamed from: c */
        public static final z f60c;

        static {
            int i10 = 0;
            f60c = new z(i10, i10, 3);
        }

        @Override // p001A0.AbstractC0009d
        /* JADX INFO: renamed from: a */
        public final void mo42a(C0013h.a aVar, InterfaceC25571c interfaceC25571c, C25609o1 c25609o1, C1859o c1859o, InterfaceC0010e interfaceC0010e) {
            if (c25609o1.f88011n != 0) {
                C25628v.m31960a("Cannot reset when inserting");
            }
            c25609o1.m31855I();
            c25609o1.f88017t = 0;
            c25609o1.f88018u = c25609o1.m31884o() - c25609o1.f88005h;
            c25609o1.f88006i = 0;
            c25609o1.f88007j = 0;
            c25609o1.f88012o = 0;
        }
    }

    public AbstractC0009d(int i10, int i11) {
        this.f23a = i10;
        this.f24b = i11;
    }

    /* JADX INFO: renamed from: a */
    public abstract void mo42a(C0013h.a aVar, InterfaceC25571c interfaceC25571c, C25609o1 c25609o1, C1859o c1859o, InterfaceC0010e interfaceC0010e);

    /* JADX INFO: renamed from: b */
    public C25565a mo43b(C0013h.a aVar) {
        return null;
    }

    public final String toString() {
        String strMo26515i = C19965G.f64588a.mo26494b(getClass()).mo26515i();
        return strMo26515i == null ? "" : strMo26515i;
    }

    public /* synthetic */ AbstractC0009d(int i10, int i11, int i12) {
        this((i12 & 1) != 0 ? 0 : i10, (i12 & 2) != 0 ? 0 : i11);
    }
}
