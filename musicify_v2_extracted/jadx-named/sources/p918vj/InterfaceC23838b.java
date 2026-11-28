package p918vj;

import bi.C10077p;
import bi.C10083v;
import dj.C18164c;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Iterator;
import java.util.List;
import kotlin.Pair;
import kotlin.jvm.internal.C19965G;
import kotlin.jvm.internal.C19981l;
import p040Bi.AbstractC0422m;
import p040Bi.C0428s;
import p067D1.C0748c;
import p106Ei.C1169w;
import p106Ei.EnumC1106B;
import p106Ei.EnumC1140f;
import p106Ei.InterfaceC1138e;
import p106Ei.InterfaceC1143g0;
import p106Ei.InterfaceC1144h;
import p195J3.C2491c;
import p649g1.C18623c;
import p680hj.InterfaceC18965b;
import p699ij.C19237q;
import p903uj.AbstractC23547H;
import p903uj.AbstractC23566a0;
import p903uj.AbstractC23571d;
import p903uj.AbstractC23594o0;
import p903uj.AbstractC23601t;
import p903uj.AbstractC23607z;
import p903uj.C23542C;
import p903uj.C23550K;
import p903uj.C23551L;
import p903uj.C23556Q;
import p903uj.C23561W;
import p903uj.C23576f0;
import p903uj.C23586k0;
import p903uj.C23590m0;
import p903uj.C23591n;
import p903uj.C23599r;
import p903uj.C23606y;
import p903uj.EnumC23596p0;
import p903uj.InterfaceC23563Y;
import p903uj.InterfaceC23572d0;
import p960xj.C25203n;
import p960xj.EnumC25191b;
import p960xj.EnumC25206q;
import p960xj.InterfaceC25192c;
import p960xj.InterfaceC25193d;
import p960xj.InterfaceC25195f;
import p960xj.InterfaceC25196g;
import p960xj.InterfaceC25197h;
import p960xj.InterfaceC25198i;
import p960xj.InterfaceC25199j;
import p960xj.InterfaceC25200k;
import p960xj.InterfaceC25201l;
import p960xj.InterfaceC25202m;
import p960xj.InterfaceC25205p;

/* JADX INFO: renamed from: vj.b */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public interface InterfaceC23838b extends InterfaceC25202m {

    /* JADX INFO: renamed from: vj.b$a */
    /* JADX INFO: compiled from: MusicApp */
    public static final class a {
        /* JADX INFO: renamed from: A */
        public static boolean m30185A(InterfaceC25195f receiver) {
            C19981l.m26525g(receiver, "$receiver");
            if (receiver instanceof AbstractC23607z) {
                return C18623c.m24757l((AbstractC23607z) receiver);
            }
            StringBuilder sb2 = new StringBuilder("ClassicTypeSystemContext couldn't handle: ");
            sb2.append(receiver);
            sb2.append(", ");
            throw new IllegalArgumentException(C2491c.m3974c(C19965G.f64588a, receiver.getClass(), sb2).toString());
        }

        /* JADX INFO: renamed from: B */
        public static boolean m30186B(InterfaceC25200k receiver) {
            C19981l.m26525g(receiver, "$receiver");
            if (receiver instanceof InterfaceC23563Y) {
                InterfaceC1144h interfaceC1144hMo1235d = ((InterfaceC23563Y) receiver).mo1235d();
                InterfaceC1138e interfaceC1138e = interfaceC1144hMo1235d instanceof InterfaceC1138e ? (InterfaceC1138e) interfaceC1144hMo1235d : null;
                return (interfaceC1138e != null ? interfaceC1138e.mo1219T() : null) instanceof C1169w;
            }
            StringBuilder sb2 = new StringBuilder("ClassicTypeSystemContext couldn't handle: ");
            sb2.append(receiver);
            sb2.append(", ");
            throw new IllegalArgumentException(C2491c.m3974c(C19965G.f64588a, receiver.getClass(), sb2).toString());
        }

        /* JADX INFO: renamed from: C */
        public static boolean m30187C(InterfaceC25200k receiver) {
            C19981l.m26525g(receiver, "$receiver");
            if (receiver instanceof InterfaceC23563Y) {
                return receiver instanceof C19237q;
            }
            StringBuilder sb2 = new StringBuilder("ClassicTypeSystemContext couldn't handle: ");
            sb2.append(receiver);
            sb2.append(", ");
            throw new IllegalArgumentException(C2491c.m3974c(C19965G.f64588a, receiver.getClass(), sb2).toString());
        }

        /* JADX INFO: renamed from: D */
        public static boolean m30188D(InterfaceC25200k receiver) {
            C19981l.m26525g(receiver, "$receiver");
            if (receiver instanceof InterfaceC23563Y) {
                return receiver instanceof C23606y;
            }
            StringBuilder sb2 = new StringBuilder("ClassicTypeSystemContext couldn't handle: ");
            sb2.append(receiver);
            sb2.append(", ");
            throw new IllegalArgumentException(C2491c.m3974c(C19965G.f64588a, receiver.getClass(), sb2).toString());
        }

        /* JADX INFO: renamed from: E */
        public static boolean m30189E(InterfaceC25195f receiver) {
            C19981l.m26525g(receiver, "$receiver");
            return (receiver instanceof AbstractC23547H) && ((AbstractC23547H) receiver).mo9719I0();
        }

        /* JADX INFO: renamed from: F */
        public static boolean m30190F(InterfaceC25200k receiver) {
            C19981l.m26525g(receiver, "$receiver");
            if (receiver instanceof InterfaceC23563Y) {
                return AbstractC0422m.m763J((InterfaceC23563Y) receiver, C0428s.a.f1510b);
            }
            StringBuilder sb2 = new StringBuilder("ClassicTypeSystemContext couldn't handle: ");
            sb2.append(receiver);
            sb2.append(", ");
            throw new IllegalArgumentException(C2491c.m3974c(C19965G.f64588a, receiver.getClass(), sb2).toString());
        }

        /* JADX INFO: renamed from: G */
        public static boolean m30191G(InterfaceC25195f receiver) {
            C19981l.m26525g(receiver, "$receiver");
            if (receiver instanceof AbstractC23607z) {
                return C23590m0.m29947e((AbstractC23607z) receiver);
            }
            StringBuilder sb2 = new StringBuilder("ClassicTypeSystemContext couldn't handle: ");
            sb2.append(receiver);
            sb2.append(", ");
            throw new IllegalArgumentException(C2491c.m3974c(C19965G.f64588a, receiver.getClass(), sb2).toString());
        }

        /* JADX WARN: Multi-variable type inference failed */
        /* JADX INFO: renamed from: H */
        public static boolean m30192H(InterfaceC25197h receiver) {
            C19981l.m26525g(receiver, "$receiver");
            if (receiver instanceof AbstractC23607z) {
                return AbstractC0422m.m761H((AbstractC23607z) receiver);
            }
            StringBuilder sb2 = new StringBuilder("ClassicTypeSystemContext couldn't handle: ");
            sb2.append(receiver);
            sb2.append(", ");
            throw new IllegalArgumentException(C2491c.m3974c(C19965G.f64588a, receiver.getClass(), sb2).toString());
        }

        /* JADX INFO: renamed from: I */
        public static boolean m30193I(InterfaceC25192c interfaceC25192c) {
            if (interfaceC25192c instanceof C23845i) {
                return ((C23845i) interfaceC25192c).f79677g;
            }
            StringBuilder sb2 = new StringBuilder("ClassicTypeSystemContext couldn't handle: ");
            sb2.append(interfaceC25192c);
            sb2.append(", ");
            throw new IllegalArgumentException(C2491c.m3974c(C19965G.f64588a, interfaceC25192c.getClass(), sb2).toString());
        }

        /* JADX INFO: renamed from: J */
        public static boolean m30194J(InterfaceC25199j receiver) {
            C19981l.m26525g(receiver, "$receiver");
            if (receiver instanceof InterfaceC23572d0) {
                return ((InterfaceC23572d0) receiver).mo29882b();
            }
            StringBuilder sb2 = new StringBuilder("ClassicTypeSystemContext couldn't handle: ");
            sb2.append(receiver);
            sb2.append(", ");
            throw new IllegalArgumentException(C2491c.m3974c(C19965G.f64588a, receiver.getClass(), sb2).toString());
        }

        /* JADX WARN: Multi-variable type inference failed */
        /* JADX INFO: renamed from: K */
        public static boolean m30195K(InterfaceC25196g receiver) {
            C19981l.m26525g(receiver, "$receiver");
            if (receiver instanceof AbstractC23547H) {
                AbstractC23607z abstractC23607z = (AbstractC23607z) receiver;
                if (abstractC23607z instanceof AbstractC23571d) {
                    return true;
                }
                return (abstractC23607z instanceof C23591n) && (((C23591n) abstractC23607z).f78826b instanceof AbstractC23571d);
            }
            StringBuilder sb2 = new StringBuilder("ClassicTypeSystemContext couldn't handle: ");
            sb2.append(receiver);
            sb2.append(", ");
            throw new IllegalArgumentException(C2491c.m3974c(C19965G.f64588a, receiver.getClass(), sb2).toString());
        }

        /* JADX WARN: Multi-variable type inference failed */
        /* JADX INFO: renamed from: L */
        public static boolean m30196L(InterfaceC25196g receiver) {
            C19981l.m26525g(receiver, "$receiver");
            if (receiver instanceof AbstractC23547H) {
                AbstractC23607z abstractC23607z = (AbstractC23607z) receiver;
                if (abstractC23607z instanceof C23556Q) {
                    return true;
                }
                return (abstractC23607z instanceof C23591n) && (((C23591n) abstractC23607z).f78826b instanceof C23556Q);
            }
            StringBuilder sb2 = new StringBuilder("ClassicTypeSystemContext couldn't handle: ");
            sb2.append(receiver);
            sb2.append(", ");
            throw new IllegalArgumentException(C2491c.m3974c(C19965G.f64588a, receiver.getClass(), sb2).toString());
        }

        /* JADX INFO: renamed from: M */
        public static AbstractC23547H m30197M(InterfaceC25193d interfaceC25193d) {
            if (interfaceC25193d instanceof AbstractC23601t) {
                return ((AbstractC23601t) interfaceC25193d).f78833b;
            }
            StringBuilder sb2 = new StringBuilder("ClassicTypeSystemContext couldn't handle: ");
            sb2.append(interfaceC25193d);
            sb2.append(", ");
            throw new IllegalArgumentException(C2491c.m3974c(C19965G.f64588a, interfaceC25193d.getClass(), sb2).toString());
        }

        /* JADX INFO: renamed from: N */
        public static AbstractC23594o0 m30198N(InterfaceC25192c interfaceC25192c) {
            if (interfaceC25192c instanceof C23845i) {
                return ((C23845i) interfaceC25192c).f79674d;
            }
            StringBuilder sb2 = new StringBuilder("ClassicTypeSystemContext couldn't handle: ");
            sb2.append(interfaceC25192c);
            sb2.append(", ");
            throw new IllegalArgumentException(C2491c.m3974c(C19965G.f64588a, interfaceC25192c.getClass(), sb2).toString());
        }

        /* JADX INFO: renamed from: O */
        public static AbstractC23594o0 m30199O(InterfaceC25195f interfaceC25195f) {
            if (interfaceC25195f instanceof AbstractC23594o0) {
                return C23551L.m29878a((AbstractC23594o0) interfaceC25195f, false);
            }
            StringBuilder sb2 = new StringBuilder("ClassicTypeSystemContext couldn't handle: ");
            sb2.append(interfaceC25195f);
            sb2.append(", ");
            throw new IllegalArgumentException(C2491c.m3974c(C19965G.f64588a, interfaceC25195f.getClass(), sb2).toString());
        }

        /* JADX INFO: renamed from: P */
        public static int m30200P(InterfaceC25200k receiver) {
            C19981l.m26525g(receiver, "$receiver");
            if (receiver instanceof InterfaceC23563Y) {
                return ((InterfaceC23563Y) receiver).getParameters().size();
            }
            StringBuilder sb2 = new StringBuilder("ClassicTypeSystemContext couldn't handle: ");
            sb2.append(receiver);
            sb2.append(", ");
            throw new IllegalArgumentException(C2491c.m3974c(C19965G.f64588a, receiver.getClass(), sb2).toString());
        }

        /* JADX INFO: renamed from: Q */
        public static Collection<InterfaceC25195f> m30201Q(InterfaceC23838b interfaceC23838b, InterfaceC25196g interfaceC25196g) {
            InterfaceC23563Y interfaceC23563YMo25045z = interfaceC23838b.mo25045z(interfaceC25196g);
            if (interfaceC23563YMo25045z instanceof C19237q) {
                return ((C19237q) interfaceC23563YMo25045z).f61480a;
            }
            StringBuilder sb2 = new StringBuilder("ClassicTypeSystemContext couldn't handle: ");
            sb2.append(interfaceC25196g);
            sb2.append(", ");
            throw new IllegalArgumentException(C2491c.m3974c(C19965G.f64588a, interfaceC25196g.getClass(), sb2).toString());
        }

        /* JADX INFO: renamed from: R */
        public static InterfaceC23572d0 m30202R(InterfaceC18965b receiver) {
            C19981l.m26525g(receiver, "$receiver");
            if (receiver instanceof C23849m) {
                return ((C23849m) receiver).f79682a;
            }
            StringBuilder sb2 = new StringBuilder("ClassicTypeSystemContext couldn't handle: ");
            sb2.append(receiver);
            sb2.append(", ");
            throw new IllegalArgumentException(C2491c.m3974c(C19965G.f64588a, receiver.getClass(), sb2).toString());
        }

        /* JADX WARN: Multi-variable type inference failed */
        /* JADX INFO: renamed from: S */
        public static C23839c m30203S(InterfaceC23838b interfaceC23838b, InterfaceC25196g interfaceC25196g) {
            if (interfaceC25196g instanceof AbstractC23547H) {
                AbstractC23607z abstractC23607z = (AbstractC23607z) interfaceC25196g;
                return new C23839c(interfaceC23838b, C23586k0.m29936e(AbstractC23566a0.f78791b.m29905a(abstractC23607z.mo25157n0(), abstractC23607z.mo25158y())));
            }
            StringBuilder sb2 = new StringBuilder("ClassicTypeSystemContext couldn't handle: ");
            sb2.append(interfaceC25196g);
            sb2.append(", ");
            throw new IllegalArgumentException(C2491c.m3974c(C19965G.f64588a, interfaceC25196g.getClass(), sb2).toString());
        }

        /* JADX INFO: renamed from: T */
        public static Collection m30204T(InterfaceC25200k receiver) {
            C19981l.m26525g(receiver, "$receiver");
            if (receiver instanceof InterfaceC23563Y) {
                Collection<AbstractC23607z> collectionMo3337b = ((InterfaceC23563Y) receiver).mo3337b();
                C19981l.m26524f(collectionMo3337b, "getSupertypes(...)");
                return collectionMo3337b;
            }
            StringBuilder sb2 = new StringBuilder("ClassicTypeSystemContext couldn't handle: ");
            sb2.append(receiver);
            sb2.append(", ");
            throw new IllegalArgumentException(C2491c.m3974c(C19965G.f64588a, receiver.getClass(), sb2).toString());
        }

        /* JADX INFO: renamed from: U */
        public static InterfaceC23563Y m30205U(InterfaceC25196g receiver) {
            C19981l.m26525g(receiver, "$receiver");
            if (receiver instanceof AbstractC23547H) {
                return ((AbstractC23547H) receiver).mo25157n0();
            }
            StringBuilder sb2 = new StringBuilder("ClassicTypeSystemContext couldn't handle: ");
            sb2.append(receiver);
            sb2.append(", ");
            throw new IllegalArgumentException(C2491c.m3974c(C19965G.f64588a, receiver.getClass(), sb2).toString());
        }

        /* JADX INFO: renamed from: V */
        public static C23849m m30206V(InterfaceC25192c receiver) {
            C19981l.m26525g(receiver, "$receiver");
            if (receiver instanceof C23845i) {
                return ((C23845i) receiver).f79673c;
            }
            StringBuilder sb2 = new StringBuilder("ClassicTypeSystemContext couldn't handle: ");
            sb2.append(receiver);
            sb2.append(", ");
            throw new IllegalArgumentException(C2491c.m3974c(C19965G.f64588a, receiver.getClass(), sb2).toString());
        }

        /* JADX INFO: renamed from: W */
        public static AbstractC23547H m30207W(InterfaceC25193d interfaceC25193d) {
            if (interfaceC25193d instanceof AbstractC23601t) {
                return ((AbstractC23601t) interfaceC25193d).f78834c;
            }
            StringBuilder sb2 = new StringBuilder("ClassicTypeSystemContext couldn't handle: ");
            sb2.append(interfaceC25193d);
            sb2.append(", ");
            throw new IllegalArgumentException(C2491c.m3974c(C19965G.f64588a, interfaceC25193d.getClass(), sb2).toString());
        }

        /* JADX INFO: renamed from: X */
        public static AbstractC23547H m30208X(InterfaceC25196g receiver, boolean z10) {
            C19981l.m26525g(receiver, "$receiver");
            if (receiver instanceof AbstractC23547H) {
                return ((AbstractC23547H) receiver).mo8493L0(z10);
            }
            StringBuilder sb2 = new StringBuilder("ClassicTypeSystemContext couldn't handle: ");
            sb2.append(receiver);
            sb2.append(", ");
            throw new IllegalArgumentException(C2491c.m3974c(C19965G.f64588a, receiver.getClass(), sb2).toString());
        }

        /* JADX INFO: renamed from: Y */
        public static InterfaceC25195f m30209Y(InterfaceC23838b interfaceC23838b, InterfaceC25195f interfaceC25195f) {
            if (interfaceC25195f instanceof InterfaceC25196g) {
                return interfaceC23838b.mo25033o0((InterfaceC25196g) interfaceC25195f);
            }
            if (!(interfaceC25195f instanceof InterfaceC25193d)) {
                throw new IllegalStateException("sealed");
            }
            InterfaceC25193d interfaceC25193d = (InterfaceC25193d) interfaceC25195f;
            return interfaceC23838b.mo25008c(interfaceC23838b.mo25033o0(interfaceC23838b.mo24989L(interfaceC25193d)), interfaceC23838b.mo25033o0(interfaceC23838b.mo24988K(interfaceC25193d)));
        }

        /* JADX INFO: renamed from: a */
        public static boolean m30210a(InterfaceC25200k c10, InterfaceC25200k c11) {
            C19981l.m26525g(c10, "c1");
            C19981l.m26525g(c11, "c2");
            if (!(c10 instanceof InterfaceC23563Y)) {
                StringBuilder sb2 = new StringBuilder("ClassicTypeSystemContext couldn't handle: ");
                sb2.append(c10);
                sb2.append(", ");
                throw new IllegalArgumentException(C2491c.m3974c(C19965G.f64588a, c10.getClass(), sb2).toString());
            }
            if (c11 instanceof InterfaceC23563Y) {
                return c10.equals(c11);
            }
            StringBuilder sb3 = new StringBuilder("ClassicTypeSystemContext couldn't handle: ");
            sb3.append(c11);
            sb3.append(", ");
            throw new IllegalArgumentException(C2491c.m3974c(C19965G.f64588a, c11.getClass(), sb3).toString());
        }

        /* JADX INFO: renamed from: b */
        public static int m30211b(InterfaceC25195f receiver) {
            C19981l.m26525g(receiver, "$receiver");
            if (receiver instanceof AbstractC23607z) {
                return ((AbstractC23607z) receiver).mo25158y().size();
            }
            StringBuilder sb2 = new StringBuilder("ClassicTypeSystemContext couldn't handle: ");
            sb2.append(receiver);
            sb2.append(", ");
            throw new IllegalArgumentException(C2491c.m3974c(C19965G.f64588a, receiver.getClass(), sb2).toString());
        }

        /* JADX INFO: renamed from: c */
        public static InterfaceC25198i m30212c(InterfaceC25196g receiver) {
            C19981l.m26525g(receiver, "$receiver");
            if (receiver instanceof AbstractC23547H) {
                return (InterfaceC25198i) receiver;
            }
            StringBuilder sb2 = new StringBuilder("ClassicTypeSystemContext couldn't handle: ");
            sb2.append(receiver);
            sb2.append(", ");
            throw new IllegalArgumentException(C2491c.m3974c(C19965G.f64588a, receiver.getClass(), sb2).toString());
        }

        /* JADX INFO: renamed from: d */
        public static InterfaceC25192c m30213d(InterfaceC23838b interfaceC23838b, InterfaceC25197h receiver) {
            C19981l.m26525g(receiver, "$receiver");
            if (receiver instanceof AbstractC23547H) {
                if (receiver instanceof C23550K) {
                    return interfaceC23838b.mo24997T(((C23550K) receiver).f78764b);
                }
                if (receiver instanceof C23845i) {
                    return (C23845i) receiver;
                }
                return null;
            }
            StringBuilder sb2 = new StringBuilder("ClassicTypeSystemContext couldn't handle: ");
            sb2.append(receiver);
            sb2.append(", ");
            throw new IllegalArgumentException(C2491c.m3974c(C19965G.f64588a, receiver.getClass(), sb2).toString());
        }

        /* JADX INFO: renamed from: e */
        public static C23591n m30214e(InterfaceC25196g receiver) {
            C19981l.m26525g(receiver, "$receiver");
            if (receiver instanceof AbstractC23547H) {
                if (receiver instanceof C23591n) {
                    return (C23591n) receiver;
                }
                return null;
            }
            StringBuilder sb2 = new StringBuilder("ClassicTypeSystemContext couldn't handle: ");
            sb2.append(receiver);
            sb2.append(", ");
            throw new IllegalArgumentException(C2491c.m3974c(C19965G.f64588a, receiver.getClass(), sb2).toString());
        }

        /* JADX INFO: renamed from: f */
        public static C23599r m30215f(AbstractC23601t abstractC23601t) {
            if (abstractC23601t instanceof C23599r) {
                return (C23599r) abstractC23601t;
            }
            return null;
        }

        /* JADX INFO: renamed from: g */
        public static AbstractC23601t m30216g(InterfaceC25195f receiver) {
            C19981l.m26525g(receiver, "$receiver");
            if (receiver instanceof AbstractC23607z) {
                AbstractC23594o0 abstractC23594o0Mo29958K0 = ((AbstractC23607z) receiver).mo29958K0();
                if (abstractC23594o0Mo29958K0 instanceof AbstractC23601t) {
                    return (AbstractC23601t) abstractC23594o0Mo29958K0;
                }
                return null;
            }
            StringBuilder sb2 = new StringBuilder("ClassicTypeSystemContext couldn't handle: ");
            sb2.append(receiver);
            sb2.append(", ");
            throw new IllegalArgumentException(C2491c.m3974c(C19965G.f64588a, receiver.getClass(), sb2).toString());
        }

        /* JADX INFO: renamed from: h */
        public static AbstractC23547H m30217h(InterfaceC25195f receiver) {
            C19981l.m26525g(receiver, "$receiver");
            if (receiver instanceof AbstractC23607z) {
                AbstractC23594o0 abstractC23594o0Mo29958K0 = ((AbstractC23607z) receiver).mo29958K0();
                if (abstractC23594o0Mo29958K0 instanceof AbstractC23547H) {
                    return (AbstractC23547H) abstractC23594o0Mo29958K0;
                }
                return null;
            }
            StringBuilder sb2 = new StringBuilder("ClassicTypeSystemContext couldn't handle: ");
            sb2.append(receiver);
            sb2.append(", ");
            throw new IllegalArgumentException(C2491c.m3974c(C19965G.f64588a, receiver.getClass(), sb2).toString());
        }

        /* JADX INFO: renamed from: i */
        public static C23576f0 m30218i(InterfaceC25195f receiver) {
            C19981l.m26525g(receiver, "$receiver");
            if (receiver instanceof AbstractC23607z) {
                return C0748c.m1363d((AbstractC23607z) receiver);
            }
            StringBuilder sb2 = new StringBuilder("ClassicTypeSystemContext couldn't handle: ");
            sb2.append(receiver);
            sb2.append(", ");
            throw new IllegalArgumentException(C2491c.m3974c(C19965G.f64588a, receiver.getClass(), sb2).toString());
        }

        /* JADX WARN: Code duplicated, block: B:6:0x0022  */
        /* JADX INFO: renamed from: j */
        public static AbstractC23547H m30219j(InterfaceC25196g interfaceC25196g, EnumC25191b status) {
            ArrayList arrayList;
            EnumC25191b enumC25191b;
            C19981l.m26525g(status, "status");
            if (!(interfaceC25196g instanceof AbstractC23547H)) {
                StringBuilder sb2 = new StringBuilder("ClassicTypeSystemContext couldn't handle: ");
                sb2.append(interfaceC25196g);
                sb2.append(", ");
                throw new IllegalArgumentException(C2491c.m3974c(C19965G.f64588a, interfaceC25196g.getClass(), sb2).toString());
            }
            AbstractC23547H abstractC23547H = (AbstractC23547H) interfaceC25196g;
            C23847k c23847k = null;
            if (abstractC23547H.mo25158y().size() != abstractC23547H.mo25157n0().getParameters().size()) {
                arrayList = null;
            } else {
                List<InterfaceC23572d0> listMo25158y = abstractC23547H.mo25158y();
                List<InterfaceC23572d0> list = listMo25158y;
                if ((list instanceof Collection) && list.isEmpty()) {
                    arrayList = null;
                } else {
                    Iterator<T> it = list.iterator();
                    while (it.hasNext()) {
                        if (((InterfaceC23572d0) it.next()).mo29883c() != EnumC23596p0.INVARIANT) {
                            List<InterfaceC1143g0> parameters = abstractC23547H.mo25157n0().getParameters();
                            C19981l.m26524f(parameters, "getParameters(...)");
                            ArrayList<Pair> arrayListM14439U0 = C10083v.m14439U0(list, parameters);
                            arrayList = new ArrayList(C10077p.m14397A(arrayListM14439U0, 10));
                            for (Pair pair : arrayListM14439U0) {
                                InterfaceC23572d0 interfaceC23572d0M1363d = (InterfaceC23572d0) pair.component1();
                                InterfaceC1143g0 interfaceC1143g0 = (InterfaceC1143g0) pair.component2();
                                if (interfaceC23572d0M1363d.mo29883c() == EnumC23596p0.INVARIANT) {
                                    enumC25191b = status;
                                } else {
                                    AbstractC23594o0 abstractC23594o0Mo29958K0 = (interfaceC23572d0M1363d.mo29882b() || interfaceC23572d0M1363d.mo29883c() != EnumC23596p0.IN_VARIANCE) ? null : interfaceC23572d0M1363d.getType().mo29958K0();
                                    C19981l.m26522d(interfaceC1143g0);
                                    enumC25191b = status;
                                    interfaceC23572d0M1363d = C0748c.m1363d(new C23845i(enumC25191b, new C23849m(interfaceC23572d0M1363d, c23847k, interfaceC1143g0, 6), abstractC23594o0Mo29958K0, (C23561W) null, false, 56));
                                }
                                arrayList.add(interfaceC23572d0M1363d);
                                status = enumC25191b;
                            }
                            C23586k0 c23586k0M29936e = C23586k0.m29936e(AbstractC23566a0.f78791b.m29905a(abstractC23547H.mo25157n0(), arrayList));
                            int size = listMo25158y.size();
                            for (int i10 = 0; i10 < size; i10++) {
                                InterfaceC23572d0 interfaceC23572d0 = listMo25158y.get(i10);
                                InterfaceC23572d0 interfaceC23572d1 = (InterfaceC23572d0) arrayList.get(i10);
                                if (interfaceC23572d0.mo29883c() != EnumC23596p0.INVARIANT) {
                                    List<AbstractC23607z> upperBounds = abstractC23547H.mo25157n0().getParameters().get(i10).getUpperBounds();
                                    C19981l.m26524f(upperBounds, "getUpperBounds(...)");
                                    ArrayList arrayList2 = new ArrayList();
                                    Iterator<T> it2 = upperBounds.iterator();
                                    while (it2.hasNext()) {
                                        arrayList2.add(AbstractC23841e.a.f79669b.m30237h1(c23586k0M29936e.m29940h((AbstractC23607z) it2.next(), EnumC23596p0.INVARIANT).mo29958K0()));
                                    }
                                    if (!interfaceC23572d0.mo29882b() && interfaceC23572d0.mo29883c() == EnumC23596p0.OUT_VARIANCE) {
                                        arrayList2.add(AbstractC23841e.a.f79669b.m30237h1(interfaceC23572d0.getType().mo29958K0()));
                                    }
                                    AbstractC23607z type = interfaceC23572d1.getType();
                                    C19981l.m26523e(type, "null cannot be cast to non-null type org.jetbrains.kotlin.types.checker.NewCapturedType");
                                    C23849m c23849m = ((C23845i) type).f79673c;
                                    c23849m.getClass();
                                    c23849m.f79683b = new C23848l(arrayList2);
                                }
                            }
                        }
                    }
                    arrayList = null;
                }
            }
            if (arrayList != null) {
                return C23542C.m29870c(abstractC23547H.mo25156U(), abstractC23547H.mo25157n0(), arrayList, abstractC23547H.mo9719I0(), null);
            }
            return null;
        }

        /* JADX INFO: renamed from: k */
        public static EnumC25191b m30220k(InterfaceC25192c receiver) {
            C19981l.m26525g(receiver, "$receiver");
            if (receiver instanceof C23845i) {
                return ((C23845i) receiver).f79672b;
            }
            StringBuilder sb2 = new StringBuilder("ClassicTypeSystemContext couldn't handle: ");
            sb2.append(receiver);
            sb2.append(", ");
            throw new IllegalArgumentException(C2491c.m3974c(C19965G.f64588a, receiver.getClass(), sb2).toString());
        }

        /* JADX INFO: renamed from: l */
        public static AbstractC23594o0 m30221l(InterfaceC23838b interfaceC23838b, InterfaceC25197h lowerBound, InterfaceC25197h upperBound) {
            C19981l.m26525g(lowerBound, "lowerBound");
            C19981l.m26525g(upperBound, "upperBound");
            if (!(lowerBound instanceof AbstractC23547H)) {
                StringBuilder sb2 = new StringBuilder("ClassicTypeSystemContext couldn't handle: ");
                sb2.append(interfaceC23838b);
                sb2.append(", ");
                throw new IllegalArgumentException(C2491c.m3974c(C19965G.f64588a, interfaceC23838b.getClass(), sb2).toString());
            }
            if (upperBound instanceof AbstractC23547H) {
                return C23542C.m29868a((AbstractC23547H) lowerBound, (AbstractC23547H) upperBound);
            }
            StringBuilder sb3 = new StringBuilder("ClassicTypeSystemContext couldn't handle: ");
            sb3.append(interfaceC23838b);
            sb3.append(", ");
            throw new IllegalArgumentException(C2491c.m3974c(C19965G.f64588a, interfaceC23838b.getClass(), sb3).toString());
        }

        /* JADX INFO: renamed from: m */
        public static InterfaceC25199j m30222m(InterfaceC25195f receiver, int i10) {
            C19981l.m26525g(receiver, "$receiver");
            if (receiver instanceof AbstractC23607z) {
                return ((AbstractC23607z) receiver).mo25158y().get(i10);
            }
            StringBuilder sb2 = new StringBuilder("ClassicTypeSystemContext couldn't handle: ");
            sb2.append(receiver);
            sb2.append(", ");
            throw new IllegalArgumentException(C2491c.m3974c(C19965G.f64588a, receiver.getClass(), sb2).toString());
        }

        /* JADX INFO: renamed from: n */
        public static InterfaceC25201l m30223n(InterfaceC25200k receiver, int i10) {
            C19981l.m26525g(receiver, "$receiver");
            if (receiver instanceof InterfaceC23563Y) {
                InterfaceC1143g0 interfaceC1143g0 = ((InterfaceC23563Y) receiver).getParameters().get(i10);
                C19981l.m26524f(interfaceC1143g0, "get(...)");
                return interfaceC1143g0;
            }
            StringBuilder sb2 = new StringBuilder("ClassicTypeSystemContext couldn't handle: ");
            sb2.append(receiver);
            sb2.append(", ");
            throw new IllegalArgumentException(C2491c.m3974c(C19965G.f64588a, receiver.getClass(), sb2).toString());
        }

        /* JADX INFO: renamed from: o */
        public static AbstractC23594o0 m30224o(InterfaceC23838b interfaceC23838b, InterfaceC25199j receiver) {
            C19981l.m26525g(receiver, "$receiver");
            if (interfaceC23838b.mo25034p(receiver)) {
                return null;
            }
            if (receiver instanceof InterfaceC23572d0) {
                return ((InterfaceC23572d0) receiver).getType().mo29958K0();
            }
            StringBuilder sb2 = new StringBuilder("ClassicTypeSystemContext couldn't handle: ");
            sb2.append(receiver);
            sb2.append(", ");
            throw new IllegalArgumentException(C2491c.m3974c(C19965G.f64588a, receiver.getClass(), sb2).toString());
        }

        /* JADX INFO: renamed from: p */
        public static InterfaceC1143g0 m30225p(InterfaceC25205p interfaceC25205p) {
            if (interfaceC25205p instanceof InterfaceC23852p) {
                return ((InterfaceC23852p) interfaceC25205p).m30248a();
            }
            StringBuilder sb2 = new StringBuilder("ClassicTypeSystemContext couldn't handle: ");
            sb2.append(interfaceC25205p);
            sb2.append(", ");
            throw new IllegalArgumentException(C2491c.m3974c(C19965G.f64588a, interfaceC25205p.getClass(), sb2).toString());
        }

        /* JADX INFO: renamed from: q */
        public static InterfaceC1143g0 m30226q(InterfaceC25200k receiver) {
            C19981l.m26525g(receiver, "$receiver");
            if (receiver instanceof InterfaceC23563Y) {
                InterfaceC1144h interfaceC1144hMo1235d = ((InterfaceC23563Y) receiver).mo1235d();
                if (interfaceC1144hMo1235d instanceof InterfaceC1143g0) {
                    return (InterfaceC1143g0) interfaceC1144hMo1235d;
                }
                return null;
            }
            StringBuilder sb2 = new StringBuilder("ClassicTypeSystemContext couldn't handle: ");
            sb2.append(receiver);
            sb2.append(", ");
            throw new IllegalArgumentException(C2491c.m3974c(C19965G.f64588a, receiver.getClass(), sb2).toString());
        }

        /* JADX INFO: renamed from: r */
        public static EnumC25206q m30227r(InterfaceC25199j receiver) {
            C19981l.m26525g(receiver, "$receiver");
            if (receiver instanceof InterfaceC23572d0) {
                EnumC23596p0 enumC23596p0Mo29883c = ((InterfaceC23572d0) receiver).mo29883c();
                C19981l.m26524f(enumC23596p0Mo29883c, "getProjectionKind(...)");
                return C25203n.m31311a(enumC23596p0Mo29883c);
            }
            StringBuilder sb2 = new StringBuilder("ClassicTypeSystemContext couldn't handle: ");
            sb2.append(receiver);
            sb2.append(", ");
            throw new IllegalArgumentException(C2491c.m3974c(C19965G.f64588a, receiver.getClass(), sb2).toString());
        }

        /* JADX INFO: renamed from: s */
        public static EnumC25206q m30228s(InterfaceC25201l receiver) {
            C19981l.m26525g(receiver, "$receiver");
            if (receiver instanceof InterfaceC1143g0) {
                EnumC23596p0 enumC23596p0Mo1861B = ((InterfaceC1143g0) receiver).mo1861B();
                C19981l.m26524f(enumC23596p0Mo1861B, "getVariance(...)");
                return C25203n.m31311a(enumC23596p0Mo1861B);
            }
            StringBuilder sb2 = new StringBuilder("ClassicTypeSystemContext couldn't handle: ");
            sb2.append(receiver);
            sb2.append(", ");
            throw new IllegalArgumentException(C2491c.m3974c(C19965G.f64588a, receiver.getClass(), sb2).toString());
        }

        /* JADX INFO: renamed from: t */
        public static boolean m30229t(AbstractC23607z receiver, C18164c fqName) {
            C19981l.m26525g(receiver, "$receiver");
            C19981l.m26525g(fqName, "fqName");
            return receiver.getAnnotations().mo2478c0(fqName);
        }

        /* JADX INFO: renamed from: u */
        public static boolean m30230u(InterfaceC25201l interfaceC25201l, InterfaceC25200k interfaceC25200k) {
            if (!(interfaceC25201l instanceof InterfaceC1143g0)) {
                StringBuilder sb2 = new StringBuilder("ClassicTypeSystemContext couldn't handle: ");
                sb2.append(interfaceC25201l);
                sb2.append(", ");
                throw new IllegalArgumentException(C2491c.m3974c(C19965G.f64588a, interfaceC25201l.getClass(), sb2).toString());
            }
            InterfaceC1143g0 interfaceC1143g0 = (InterfaceC1143g0) interfaceC25201l;
            if (interfaceC25200k == null ? true : interfaceC25200k instanceof InterfaceC23563Y) {
                return C0748c.m1376q(interfaceC1143g0, (InterfaceC23563Y) interfaceC25200k, 4);
            }
            StringBuilder sb3 = new StringBuilder("ClassicTypeSystemContext couldn't handle: ");
            sb3.append(interfaceC1143g0);
            sb3.append(", ");
            throw new IllegalArgumentException(C2491c.m3974c(C19965G.f64588a, interfaceC1143g0.getClass(), sb3).toString());
        }

        /* JADX INFO: renamed from: v */
        public static boolean m30231v(InterfaceC25196g a10, InterfaceC25196g b10) {
            C19981l.m26525g(a10, "a");
            C19981l.m26525g(b10, "b");
            if (!(a10 instanceof AbstractC23547H)) {
                StringBuilder sb2 = new StringBuilder("ClassicTypeSystemContext couldn't handle: ");
                sb2.append(a10);
                sb2.append(", ");
                throw new IllegalArgumentException(C2491c.m3974c(C19965G.f64588a, a10.getClass(), sb2).toString());
            }
            if (b10 instanceof AbstractC23547H) {
                return ((AbstractC23547H) a10).mo25158y() == ((AbstractC23547H) b10).mo25158y();
            }
            StringBuilder sb3 = new StringBuilder("ClassicTypeSystemContext couldn't handle: ");
            sb3.append(b10);
            sb3.append(", ");
            throw new IllegalArgumentException(C2491c.m3974c(C19965G.f64588a, b10.getClass(), sb3).toString());
        }

        /* JADX INFO: renamed from: w */
        public static boolean m30232w(InterfaceC25200k receiver) {
            C19981l.m26525g(receiver, "$receiver");
            if (receiver instanceof InterfaceC23563Y) {
                return AbstractC0422m.m763J((InterfaceC23563Y) receiver, C0428s.a.f1508a);
            }
            StringBuilder sb2 = new StringBuilder("ClassicTypeSystemContext couldn't handle: ");
            sb2.append(receiver);
            sb2.append(", ");
            throw new IllegalArgumentException(C2491c.m3974c(C19965G.f64588a, receiver.getClass(), sb2).toString());
        }

        /* JADX INFO: renamed from: x */
        public static boolean m30233x(InterfaceC25200k receiver) {
            C19981l.m26525g(receiver, "$receiver");
            if (receiver instanceof InterfaceC23563Y) {
                return ((InterfaceC23563Y) receiver).mo1235d() instanceof InterfaceC1138e;
            }
            StringBuilder sb2 = new StringBuilder("ClassicTypeSystemContext couldn't handle: ");
            sb2.append(receiver);
            sb2.append(", ");
            throw new IllegalArgumentException(C2491c.m3974c(C19965G.f64588a, receiver.getClass(), sb2).toString());
        }

        /* JADX INFO: renamed from: y */
        public static boolean m30234y(InterfaceC25200k interfaceC25200k) {
            if (interfaceC25200k instanceof InterfaceC23563Y) {
                InterfaceC1144h interfaceC1144hMo1235d = ((InterfaceC23563Y) interfaceC25200k).mo1235d();
                InterfaceC1138e interfaceC1138e = interfaceC1144hMo1235d instanceof InterfaceC1138e ? (InterfaceC1138e) interfaceC1144hMo1235d : null;
                return (interfaceC1138e == null || interfaceC1138e.mo1231p() != EnumC1106B.FINAL || interfaceC1138e.getKind() == EnumC1140f.ENUM_CLASS || interfaceC1138e.getKind() == EnumC1140f.ENUM_ENTRY || interfaceC1138e.getKind() == EnumC1140f.ANNOTATION_CLASS) ? false : true;
            }
            StringBuilder sb2 = new StringBuilder("ClassicTypeSystemContext couldn't handle: ");
            sb2.append(interfaceC25200k);
            sb2.append(", ");
            throw new IllegalArgumentException(C2491c.m3974c(C19965G.f64588a, interfaceC25200k.getClass(), sb2).toString());
        }

        /* JADX INFO: renamed from: z */
        public static boolean m30235z(InterfaceC25200k receiver) {
            C19981l.m26525g(receiver, "$receiver");
            if (receiver instanceof InterfaceC23563Y) {
                return ((InterfaceC23563Y) receiver).mo1236e();
            }
            StringBuilder sb2 = new StringBuilder("ClassicTypeSystemContext couldn't handle: ");
            sb2.append(receiver);
            sb2.append(", ");
            throw new IllegalArgumentException(C2491c.m3974c(C19965G.f64588a, receiver.getClass(), sb2).toString());
        }
    }

    /* JADX INFO: renamed from: K */
    AbstractC23547H mo24988K(InterfaceC25193d interfaceC25193d);

    /* JADX INFO: renamed from: L */
    AbstractC23547H mo24989L(InterfaceC25193d interfaceC25193d);

    /* JADX INFO: renamed from: b */
    AbstractC23547H mo25006b(AbstractC23607z abstractC23607z);

    /* JADX INFO: renamed from: c */
    AbstractC23594o0 mo25008c(InterfaceC25197h interfaceC25197h, InterfaceC25197h interfaceC25197h2);

    /* JADX INFO: renamed from: o0 */
    AbstractC23547H mo25033o0(InterfaceC25196g interfaceC25196g);
}
