package fj;

import ai.C8535l;
import ai.C8537n;
import ai.C8543t;
import bi.C10076o;
import bi.C10077p;
import bi.C10083v;
import bi.C10085x;
import dj.C18164c;
import dj.C18165d;
import dj.C18167f;
import dj.C18169h;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Iterator;
import java.util.LinkedHashSet;
import java.util.List;
import java.util.Map;
import java.util.Set;
import kotlin.Unit;
import kotlin.jvm.internal.C19981l;
import p000A.C0002c;
import p035Bd.C0354c;
import p040Bi.AbstractC0422m;
import p040Bi.C0418i;
import p040Bi.C0421l;
import p040Bi.C0428s;
import p041Bj.C0433a;
import p106Ei.AbstractC1160p;
import p106Ei.AbstractC1164r;
import p106Ei.C1112H;
import p106Ei.C1122S;
import p106Ei.C1151k0;
import p106Ei.C1162q;
import p106Ei.EnumC1106B;
import p106Ei.EnumC1140f;
import p106Ei.InterfaceC1105A;
import p106Ei.InterfaceC1108D;
import p106Ei.InterfaceC1113I;
import p106Ei.InterfaceC1120P;
import p106Ei.InterfaceC1123T;
import p106Ei.InterfaceC1124U;
import p106Ei.InterfaceC1126W;
import p106Ei.InterfaceC1127X;
import p106Ei.InterfaceC1130a;
import p106Ei.InterfaceC1132b;
import p106Ei.InterfaceC1136d;
import p106Ei.InterfaceC1138e;
import p106Ei.InterfaceC1141f0;
import p106Ei.InterfaceC1143g0;
import p106Ei.InterfaceC1144h;
import p106Ei.InterfaceC1146i;
import p106Ei.InterfaceC1150k;
import p106Ei.InterfaceC1154m;
import p106Ei.InterfaceC1156n;
import p106Ei.InterfaceC1157n0;
import p106Ei.InterfaceC1159o0;
import p106Ei.InterfaceC1168v;
import p118F9.C1364j;
import p127Fi.EnumC1438d;
import p127Fi.InterfaceC1435a;
import p127Fi.InterfaceC1436b;
import p149Gj.C1708A;
import p149Gj.C1709B;
import p149Gj.C1710a;
import p149Gj.C1732w;
import p168Hi.AbstractC1986J;
import p168Hi.AbstractC1992P;
import p168Hi.AbstractC2012f;
import p168Hi.AbstractC2018j;
import p168Hi.AbstractC2022n;
import p168Hi.C1977A;
import p168Hi.C1984H;
import p168Hi.C1990N;
import p168Hi.C1995T;
import p168Hi.C1996U;
import p168Hi.C1997V;
import p168Hi.C2011e0;
import p168Hi.C2023o;
import p195J3.C2462J;
import p375Ri.C5469l;
import p456Vi.C7270u;
import p649g1.C18623c;
import p659gj.C18789h;
import p699ij.AbstractC19227g;
import p699ij.C19221a;
import p699ij.C19222b;
import p699ij.C19240t;
import p738kj.C19955d;
import p803oi.InterfaceC21233l;
import p903uj.AbstractC23547H;
import p903uj.AbstractC23594o0;
import p903uj.AbstractC23598q0;
import p903uj.AbstractC23601t;
import p903uj.AbstractC23607z;
import p903uj.C23556Q;
import p903uj.C23565a;
import p903uj.C23590m0;
import p903uj.C23591n;
import p903uj.C23606y;
import p903uj.InterfaceC23563Y;
import p903uj.InterfaceC23572d0;
import p938wj.C24721i;
import p938wj.C24722j;
import p938wj.C24724l;
import p938wj.EnumC24723k;
import sj.C23232w;
import vi.InterfaceC23823l;

/* JADX INFO: renamed from: fj.q */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public final class C18499q extends AbstractC18496n implements InterfaceC18501s {

    /* JADX INFO: renamed from: f */
    public static final /* synthetic */ int f59744f = 0;

    /* JADX INFO: renamed from: d */
    public final C18505w f59745d;

    /* JADX INFO: renamed from: e */
    public final C8543t f59746e = C8535l.m11031b(new C5469l(this, 1));

    /* JADX INFO: renamed from: fj.q$a */
    /* JADX INFO: compiled from: MusicApp */
    public final class a implements InterfaceC1154m<Unit, StringBuilder> {

        /* JADX INFO: renamed from: fj.q$a$a, reason: collision with other inner class name */
        /* JADX INFO: compiled from: MusicApp */
        public /* synthetic */ class C26219a {

            /* JADX INFO: renamed from: a */
            public static final /* synthetic */ int[] f59748a;

            static {
                int[] iArr = new int[EnumC18481B.values().length];
                try {
                    iArr[EnumC18481B.PRETTY.ordinal()] = 1;
                } catch (NoSuchFieldError unused) {
                }
                try {
                    iArr[EnumC18481B.DEBUG.ordinal()] = 2;
                } catch (NoSuchFieldError unused2) {
                }
                try {
                    iArr[EnumC18481B.NONE.ordinal()] = 3;
                } catch (NoSuchFieldError unused3) {
                }
                f59748a = iArr;
            }
        }

        public a() {
        }

        /* JADX WARN: Code duplicated, block: B:24:0x00b6  */
        /* JADX WARN: Code duplicated, block: B:56:0x01ac  */
        /* JADX WARN: Code duplicated, block: B:58:0x01b3  */
        /* JADX WARN: Code duplicated, block: B:59:0x01b6  */
        /* JADX INFO: renamed from: a */
        public final void m24700a(InterfaceC1168v interfaceC1168v, StringBuilder builder) {
            String strM24665Y;
            boolean z10;
            C19981l.m26525g(builder, "builder");
            C18499q c18499q = C18499q.this;
            boolean zM24693r = c18499q.m24693r();
            C18505w c18505w = c18499q.f59745d;
            if (!zM24693r) {
                C18504v c18504v = c18505w.f59785g;
                InterfaceC23823l<?>[] interfaceC23823lArr = C18505w.f59754Y;
                if (!((Boolean) c18504v.m29329c(c18505w, interfaceC23823lArr[5])).booleanValue()) {
                    List<InterfaceC1127X> listMo1858w0 = interfaceC1168v.mo1858w0();
                    C19981l.m26524f(listMo1858w0, "getContextReceiverParameters(...)");
                    c18499q.m24644C(builder, listMo1858w0);
                    c18499q.m24699y(builder, interfaceC1168v, null);
                    AbstractC1164r visibility = interfaceC1168v.getVisibility();
                    C19981l.m26524f(visibility, "getVisibility(...)");
                    c18499q.m24684i0(visibility, builder);
                    c18499q.m24655N(interfaceC1168v, builder);
                    if (((Boolean) c18505w.f59774T.m29329c(c18505w, interfaceC23823lArr[44])).booleanValue()) {
                        c18499q.m24653L(interfaceC1168v, builder);
                    }
                    c18499q.m24661T(interfaceC1168v, builder);
                    if (((Boolean) c18505w.f59774T.m29329c(c18505w, interfaceC23823lArr[44])).booleanValue()) {
                        boolean z11 = false;
                        if (interfaceC1168v.isOperator()) {
                            Collection<? extends InterfaceC1132b> collectionMo1857k = interfaceC1168v.mo1857k();
                            C19981l.m26524f(collectionMo1857k, "getOverriddenDescriptors(...)");
                            Collection<? extends InterfaceC1132b> collection = collectionMo1857k;
                            if (!collection.isEmpty()) {
                                Iterator<T> it = collection.iterator();
                                while (true) {
                                    if (it.hasNext()) {
                                        if (((InterfaceC1168v) it.next()).isOperator()) {
                                            if (!((Boolean) c18505w.f59769O.m29329c(c18505w, C18505w.f59754Y[39])).booleanValue()) {
                                                z10 = false;
                                            }
                                        }
                                    }
                                }
                            }
                            z10 = true;
                        } else {
                            z10 = false;
                        }
                        if (interfaceC1168v.isInfix()) {
                            Collection<? extends InterfaceC1132b> collectionMo1857k2 = interfaceC1168v.mo1857k();
                            C19981l.m26524f(collectionMo1857k2, "getOverriddenDescriptors(...)");
                            Collection<? extends InterfaceC1132b> collection2 = collectionMo1857k2;
                            if (!collection2.isEmpty()) {
                                Iterator<T> it2 = collection2.iterator();
                                while (true) {
                                    if (it2.hasNext()) {
                                        if (((InterfaceC1168v) it2.next()).isInfix()) {
                                            if (!((Boolean) c18505w.f59769O.m29329c(c18505w, C18505w.f59754Y[39])).booleanValue()) {
                                                break;
                                            } else {
                                                break;
                                            }
                                        }
                                    }
                                    z11 = true;
                                    break;
                                }
                            }
                            z11 = true;
                            break;
                        }
                        c18499q.m24656O(builder, interfaceC1168v.mo1241D(), "tailrec");
                        c18499q.m24656O(builder, interfaceC1168v.isSuspend(), "suspend");
                        c18499q.m24656O(builder, interfaceC1168v.isInline(), "inline");
                        c18499q.m24656O(builder, z11, "infix");
                        c18499q.m24656O(builder, z10, "operator");
                    } else {
                        c18499q.m24656O(builder, interfaceC1168v.isSuspend(), "suspend");
                    }
                    c18499q.m24652K(interfaceC1168v, builder);
                    if (c18499q.m24696u()) {
                        if (interfaceC1168v.mo1967B0()) {
                            builder.append("/*isHiddenToOvercomeSignatureClash*/ ");
                        }
                        if (interfaceC1168v.mo1968E0()) {
                            builder.append("/*isHiddenForResolutionEverywhereBesideSupercalls*/ ");
                        }
                    }
                }
                builder.append(c18499q.m24651J("fun"));
                builder.append(" ");
                List<InterfaceC1143g0> typeParameters = interfaceC1168v.getTypeParameters();
                C19981l.m26524f(typeParameters, "getTypeParameters(...)");
                c18499q.m24674d0(typeParameters, builder, true);
                c18499q.m24663V(interfaceC1168v, builder);
            }
            c18499q.m24658Q(interfaceC1168v, builder, true);
            List<InterfaceC1157n0> listMo1855g = interfaceC1168v.mo1855g();
            C19981l.m26524f(listMo1855g, "getValueParameters(...)");
            c18499q.m24682h0(listMo1855g, interfaceC1168v.mo1854e0(), builder);
            c18499q.m24664W(interfaceC1168v, builder);
            AbstractC23607z returnType = interfaceC1168v.getReturnType();
            C18504v c18504v2 = c18505w.f59790l;
            InterfaceC23823l<?>[] interfaceC23823lArr2 = C18505w.f59754Y;
            if (!((Boolean) c18504v2.m29329c(c18505w, interfaceC23823lArr2[10])).booleanValue()) {
                if (((Boolean) c18505w.f59789k.m29329c(c18505w, interfaceC23823lArr2[9])).booleanValue() || returnType == null) {
                    builder.append(": ");
                    if (returnType == null) {
                        strM24665Y = "[NULL]";
                    } else {
                        strM24665Y = c18499q.m24665Y(returnType);
                    }
                    builder.append(strM24665Y);
                } else {
                    C18167f c18167f = AbstractC0422m.f1448e;
                    if (!AbstractC0422m.m758E(returnType, C0428s.a.f1514d)) {
                        builder.append(": ");
                        if (returnType == null) {
                            strM24665Y = "[NULL]";
                        } else {
                            strM24665Y = c18499q.m24665Y(returnType);
                        }
                        builder.append(strM24665Y);
                    }
                }
            }
            List<InterfaceC1143g0> typeParameters2 = interfaceC1168v.getTypeParameters();
            C19981l.m26524f(typeParameters2, "getTypeParameters(...)");
            c18499q.m24686j0(builder, typeParameters2);
        }

        @Override // p106Ei.InterfaceC1154m
        /* JADX INFO: renamed from: b */
        public final Object mo1891b(AbstractC1986J abstractC1986J, Object obj) {
            InterfaceC1136d interfaceC1136dMo1217F;
            String str;
            StringBuilder builder = (StringBuilder) obj;
            C19981l.m26525g(builder, "builder");
            C18499q c18499q = C18499q.this;
            c18499q.getClass();
            boolean z10 = abstractC1986J.getKind() == EnumC1140f.ENUM_ENTRY;
            if (!c18499q.m24693r()) {
                List<InterfaceC1127X> listMo1871Y = abstractC1986J.mo1871Y();
                C19981l.m26524f(listMo1871Y, "getContextReceivers(...)");
                c18499q.m24644C(builder, listMo1871Y);
                c18499q.m24699y(builder, abstractC1986J, null);
                if (!z10) {
                    AbstractC1164r visibility = abstractC1986J.getVisibility();
                    C19981l.m26524f(visibility, "getVisibility(...)");
                    c18499q.m24684i0(visibility, builder);
                }
                if ((abstractC1986J.getKind() != EnumC1140f.INTERFACE || abstractC1986J.mo1231p() != EnumC1106B.ABSTRACT) && (!abstractC1986J.getKind().m1873a() || abstractC1986J.mo1231p() != EnumC1106B.FINAL)) {
                    EnumC1106B enumC1106BMo1231p = abstractC1986J.mo1231p();
                    C19981l.m26524f(enumC1106BMo1231p, "getModality(...)");
                    c18499q.m24654M(enumC1106BMo1231p, builder, C18499q.m24640v(abstractC1986J));
                }
                c18499q.m24653L(abstractC1986J, builder);
                c18499q.m24656O(builder, c18499q.m24692q().contains(EnumC18500r.INNER) && abstractC1986J.mo1216A(), "inner");
                c18499q.m24656O(builder, c18499q.m24692q().contains(EnumC18500r.DATA) && abstractC1986J.mo1218G0(), "data");
                c18499q.m24656O(builder, c18499q.m24692q().contains(EnumC18500r.INLINE) && abstractC1986J.isInline(), "inline");
                c18499q.m24656O(builder, c18499q.m24692q().contains(EnumC18500r.VALUE) && abstractC1986J.mo1232q(), "value");
                c18499q.m24656O(builder, c18499q.m24692q().contains(EnumC18500r.FUN) && abstractC1986J.mo1222c0(), "fun");
                if (abstractC1986J instanceof InterfaceC1141f0) {
                    str = "typealias";
                } else if (abstractC1986J.mo1221Z()) {
                    str = "companion object";
                } else {
                    switch (AbstractC18496n.a.C26218a.f59740a[abstractC1986J.getKind().ordinal()]) {
                        case 1:
                            str = "class";
                            break;
                        case 2:
                            str = "interface";
                            break;
                        case 3:
                            str = "enum class";
                            break;
                        case 4:
                            str = "object";
                            break;
                        case 5:
                            str = "annotation class";
                            break;
                        case 6:
                            str = "enum entry";
                            break;
                        default:
                            throw new C8537n();
                    }
                }
                builder.append(c18499q.m24651J(str));
            }
            boolean zM24936l = C18789h.m24936l(abstractC1986J);
            C18505w c18505w = c18499q.f59745d;
            if (zM24936l) {
                if (((Boolean) c18505w.f59761G.m29329c(c18505w, C18505w.f59754Y[31])).booleanValue()) {
                    if (c18499q.m24693r()) {
                        builder.append("companion object");
                    }
                    C18499q.m24637X(builder);
                    InterfaceC1150k interfaceC1150kMo1223d = abstractC1986J.mo1223d();
                    if (interfaceC1150kMo1223d != null) {
                        builder.append("of ");
                        C18167f name = interfaceC1150kMo1223d.getName();
                        C19981l.m26524f(name, "getName(...)");
                        builder.append(c18499q.m24657P(name, false));
                    }
                }
                if (c18499q.m24696u() || !C19981l.m26521c(abstractC1986J.getName(), C18169h.f58419b)) {
                    if (!c18499q.m24693r()) {
                        C18499q.m24637X(builder);
                    }
                    C18167f name2 = abstractC1986J.getName();
                    C19981l.m26524f(name2, "getName(...)");
                    builder.append(c18499q.m24657P(name2, true));
                }
            } else {
                if (!c18499q.m24693r()) {
                    C18499q.m24637X(builder);
                }
                c18499q.m24658Q(abstractC1986J, builder, true);
            }
            if (!z10) {
                List<InterfaceC1143g0> listMo1230n = abstractC1986J.mo1230n();
                C19981l.m26524f(listMo1230n, "getDeclaredTypeParameters(...)");
                c18499q.m24674d0(listMo1230n, builder, false);
                c18499q.m24642A(abstractC1986J, builder);
                if (!abstractC1986J.getKind().m1873a() && ((Boolean) c18505w.f59787i.m29329c(c18505w, C18505w.f59754Y[7])).booleanValue() && (interfaceC1136dMo1217F = abstractC1986J.mo1217F()) != null) {
                    builder.append(" ");
                    c18499q.m24699y(builder, interfaceC1136dMo1217F, null);
                    AbstractC1164r visibility2 = interfaceC1136dMo1217F.getVisibility();
                    C19981l.m26524f(visibility2, "getVisibility(...)");
                    c18499q.m24684i0(visibility2, builder);
                    builder.append(c18499q.m24651J("constructor"));
                    List<InterfaceC1157n0> listMo1855g = interfaceC1136dMo1217F.mo1855g();
                    C19981l.m26524f(listMo1855g, "getValueParameters(...)");
                    c18499q.m24682h0(listMo1855g, interfaceC1136dMo1217F.mo1854e0(), builder);
                }
                if (!((Boolean) c18505w.f59802x.m29329c(c18505w, C18505w.f59754Y[22])).booleanValue() && !AbstractC0422m.m759F(abstractC1986J.mo1865m())) {
                    Collection<AbstractC23607z> collectionMo3337b = abstractC1986J.mo1227i().mo3337b();
                    C19981l.m26524f(collectionMo3337b, "getSupertypes(...)");
                    if (!collectionMo3337b.isEmpty() && (collectionMo3337b.size() != 1 || !AbstractC0422m.m769y(collectionMo3337b.iterator().next()))) {
                        C18499q.m24637X(builder);
                        builder.append(": ");
                        C10083v.m14452h0(collectionMo3337b, builder, ", ", null, null, new C0421l(c18499q, 2), 60);
                    }
                }
                c18499q.m24686j0(builder, listMo1230n);
            }
            return Unit.f64582a;
        }

        @Override // p106Ei.InterfaceC1154m
        /* JADX INFO: renamed from: c */
        public final Object mo1892c(C1990N c1990n, Object obj) {
            StringBuilder builder = (StringBuilder) obj;
            C19981l.m26525g(builder, "builder");
            C18499q.this.m24658Q(c1990n, builder, true);
            return Unit.f64582a;
        }

        @Override // p106Ei.InterfaceC1154m
        /* JADX INFO: renamed from: d */
        public final Object mo1893d(AbstractC1992P abstractC1992P, Object obj) {
            StringBuilder builder = (StringBuilder) obj;
            C19981l.m26525g(builder, "builder");
            C18499q c18499q = C18499q.this;
            c18499q.getClass();
            builder.append(c18499q.m24651J("package-fragment"));
            String strM24649H = c18499q.m24649H(abstractC1992P.f6477e.f58406a);
            if (strM24649H.length() > 0) {
                builder.append(" ");
                builder.append(strM24649H);
            }
            if (c18499q.f59745d.m24703n()) {
                builder.append(" in ");
                c18499q.m24658Q(abstractC1992P.mo1223d(), builder, false);
            }
            return Unit.f64582a;
        }

        /* JADX INFO: renamed from: e */
        public final void m24701e(InterfaceC1123T interfaceC1123T, StringBuilder sb2, String str) {
            C18499q c18499q = C18499q.this;
            C18505w c18505w = c18499q.f59745d;
            int i10 = C26219a.f59748a[((EnumC18481B) c18505w.f59762H.m29329c(c18505w, C18505w.f59754Y[32])).ordinal()];
            if (i10 != 1) {
                if (i10 == 2) {
                    m24700a(interfaceC1123T, sb2);
                    return;
                } else {
                    if (i10 != 3) {
                        throw new C8537n();
                    }
                    return;
                }
            }
            c18499q.m24653L(interfaceC1123T, sb2);
            sb2.append(str.concat(" for "));
            InterfaceC1124U interfaceC1124UMo1843V = interfaceC1123T.mo1843V();
            C19981l.m26524f(interfaceC1124UMo1843V, "getCorrespondingProperty(...)");
            C18499q.m24639n(c18499q, interfaceC1124UMo1843V, sb2);
        }

        @Override // p106Ei.InterfaceC1154m
        /* JADX INFO: renamed from: f */
        public final Object mo1894f(C1984H c1984h, Object obj) {
            StringBuilder builder = (StringBuilder) obj;
            C19981l.m26525g(builder, "builder");
            C18499q c18499q = C18499q.this;
            c18499q.getClass();
            builder.append(c18499q.m24651J("package"));
            String strM24649H = c18499q.m24649H(c1984h.f6446d.f58406a);
            if (strM24649H.length() > 0) {
                builder.append(" ");
                builder.append(strM24649H);
            }
            if (c18499q.f59745d.m24703n()) {
                builder.append(" in context of ");
                c18499q.m24658Q(c1984h.f6445c, builder, false);
            }
            return Unit.f64582a;
        }

        @Override // p106Ei.InterfaceC1154m
        /* JADX INFO: renamed from: g */
        public final Object mo1895g(AbstractC2022n abstractC2022n, Object obj) {
            StringBuilder builder = (StringBuilder) obj;
            C19981l.m26525g(builder, "builder");
            C18499q.this.m24670b0(abstractC2022n, builder, true);
            return Unit.f64582a;
        }

        @Override // p106Ei.InterfaceC1154m
        /* JADX INFO: renamed from: h */
        public final Object mo1896h(AbstractC2012f abstractC2012f, Object obj) {
            StringBuilder builder = (StringBuilder) obj;
            C19981l.m26525g(builder, "builder");
            builder.append(abstractC2012f.getName());
            return Unit.f64582a;
        }

        @Override // p106Ei.InterfaceC1154m
        /* JADX INFO: renamed from: i */
        public final Object mo1897i(C1995T descriptor, Object obj) {
            StringBuilder builder = (StringBuilder) obj;
            C19981l.m26525g(descriptor, "descriptor");
            C19981l.m26525g(builder, "builder");
            C18499q.m24639n(C18499q.this, descriptor, builder);
            return Unit.f64582a;
        }

        @Override // p106Ei.InterfaceC1154m
        /* JADX INFO: renamed from: j */
        public final Object mo1898j(C1996U c1996u, Object obj) {
            StringBuilder builder = (StringBuilder) obj;
            C19981l.m26525g(builder, "builder");
            m24701e(c1996u, builder, "getter");
            return Unit.f64582a;
        }

        @Override // p106Ei.InterfaceC1154m
        /* JADX INFO: renamed from: k */
        public final /* bridge */ /* synthetic */ Unit mo1899k(InterfaceC1168v interfaceC1168v, StringBuilder sb2) {
            m24700a(interfaceC1168v, sb2);
            return Unit.f64582a;
        }

        @Override // p106Ei.InterfaceC1154m
        /* JADX INFO: renamed from: l */
        public final Object mo1900l(AbstractC2018j abstractC2018j, Object obj) {
            StringBuilder builder = (StringBuilder) obj;
            C19981l.m26525g(builder, "builder");
            C18499q c18499q = C18499q.this;
            c18499q.getClass();
            c18499q.m24699y(builder, abstractC2018j, null);
            AbstractC1160p abstractC1160p = abstractC2018j.f6569f;
            C19981l.m26524f(abstractC1160p, "getVisibility(...)");
            c18499q.m24684i0(abstractC1160p, builder);
            c18499q.m24653L(abstractC2018j, builder);
            builder.append(c18499q.m24651J("typealias"));
            builder.append(" ");
            c18499q.m24658Q(abstractC2018j, builder, true);
            c18499q.m24674d0(abstractC2018j.mo1230n(), builder, false);
            c18499q.m24642A(abstractC2018j, builder);
            builder.append(" = ");
            builder.append(c18499q.m24665Y(((C23232w) abstractC2018j).mo1876s0()));
            return Unit.f64582a;
        }

        @Override // p106Ei.InterfaceC1154m
        /* JADX INFO: renamed from: m */
        public final Object mo1901m(C2011e0 c2011e0, Object obj) {
            StringBuilder builder = (StringBuilder) obj;
            C19981l.m26525g(builder, "builder");
            C18499q.this.m24680g0(c2011e0, true, builder, true);
            return Unit.f64582a;
        }

        /* JADX WARN: Code duplicated, block: B:9:0x0048  */
        @Override // p106Ei.InterfaceC1154m
        /* JADX INFO: renamed from: n */
        public final Object mo1902n(C2023o c2023o, Object obj) {
            boolean z10;
            InterfaceC1136d interfaceC1136dMo1217F;
            StringBuilder builder = (StringBuilder) obj;
            C19981l.m26525g(builder, "builder");
            C18499q c18499q = C18499q.this;
            c18499q.getClass();
            c18499q.m24699y(builder, c2023o, null);
            C18505w c18505w = c18499q.f59745d;
            c18505w.getClass();
            InterfaceC23823l<?>[] interfaceC23823lArr = C18505w.f59754Y;
            if (((Boolean) c18505w.f59793o.m29329c(c18505w, interfaceC23823lArr[13])).booleanValue() || c2023o.mo1878b0().mo1231p() != EnumC1106B.SEALED) {
                AbstractC1164r visibility = c2023o.getVisibility();
                C19981l.m26524f(visibility, "getVisibility(...)");
                if (c18499q.m24684i0(visibility, builder)) {
                    z10 = true;
                } else {
                    z10 = false;
                }
            } else {
                z10 = false;
            }
            c18499q.m24652K(c2023o, builder);
            boolean zBooleanValue = ((Boolean) c18505w.f59770P.m29329c(c18505w, interfaceC23823lArr[40])).booleanValue();
            boolean z11 = c2023o.f6587g0;
            boolean z12 = zBooleanValue || !z11 || z10;
            if (z12) {
                builder.append(c18499q.m24651J("constructor"));
            }
            InterfaceC1138e interfaceC1138eM3349X0 = c2023o.mo1223d();
            C19981l.m26524f(interfaceC1138eM3349X0, "getContainingDeclaration(...)");
            if (((Boolean) c18505w.f59755A.m29329c(c18505w, interfaceC23823lArr[25])).booleanValue()) {
                if (z12) {
                    builder.append(" ");
                }
                c18499q.m24658Q(interfaceC1138eM3349X0, builder, true);
                c18499q.m24674d0(c2023o.getTypeParameters(), builder, false);
            }
            List<InterfaceC1157n0> listMo1855g = c2023o.mo1855g();
            C19981l.m26524f(listMo1855g, "getValueParameters(...)");
            c18499q.m24682h0(listMo1855g, c2023o.mo1854e0(), builder);
            if (((Boolean) c18505w.f59795q.m29329c(c18505w, interfaceC23823lArr[15])).booleanValue() && !z11 && (interfaceC1136dMo1217F = interfaceC1138eM3349X0.mo1217F()) != null) {
                List<InterfaceC1157n0> listMo1855g2 = interfaceC1136dMo1217F.mo1855g();
                C19981l.m26524f(listMo1855g2, "getValueParameters(...)");
                ArrayList arrayList = new ArrayList();
                for (Object obj2 : listMo1855g2) {
                    InterfaceC1157n0 interfaceC1157n0 = (InterfaceC1157n0) obj2;
                    if (!interfaceC1157n0.mo1908z0() && interfaceC1157n0.mo1907t0() == null) {
                        arrayList.add(obj2);
                    }
                }
                if (!arrayList.isEmpty()) {
                    builder.append(" : ");
                    builder.append(c18499q.m24651J("this"));
                    builder.append(C10083v.m14454j0(arrayList, ", ", "(", ")", C18498p.f59743a, 24));
                }
            }
            if (((Boolean) c18505w.f59755A.m29329c(c18505w, C18505w.f59754Y[25])).booleanValue()) {
                c18499q.m24686j0(builder, c2023o.getTypeParameters());
            }
            return Unit.f64582a;
        }

        @Override // p106Ei.InterfaceC1154m
        /* JADX INFO: renamed from: o */
        public final Object mo1903o(C1997V c1997v, Object obj) {
            StringBuilder builder = (StringBuilder) obj;
            C19981l.m26525g(builder, "builder");
            m24701e(c1997v, builder, "setter");
            return Unit.f64582a;
        }
    }

    /* JADX INFO: renamed from: fj.q$b */
    /* JADX INFO: compiled from: MusicApp */
    public /* synthetic */ class b {

        /* JADX INFO: renamed from: a */
        public static final /* synthetic */ int[] f59749a;

        /* JADX INFO: renamed from: b */
        public static final /* synthetic */ int[] f59750b;

        static {
            int[] iArr = new int[EnumC18482C.values().length];
            try {
                iArr[EnumC18482C.PLAIN.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                iArr[EnumC18482C.HTML.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            f59749a = iArr;
            int[] iArr2 = new int[EnumC18480A.values().length];
            try {
                iArr2[EnumC18480A.ALL.ordinal()] = 1;
            } catch (NoSuchFieldError unused3) {
            }
            try {
                iArr2[EnumC18480A.ONLY_NON_SYNTHESIZED.ordinal()] = 2;
            } catch (NoSuchFieldError unused4) {
            }
            try {
                iArr2[EnumC18480A.NONE.ordinal()] = 3;
            } catch (NoSuchFieldError unused5) {
            }
            f59750b = iArr2;
        }
    }

    public C18499q(C18505w c18505w) {
        this.f59745d = c18505w;
    }

    /* JADX INFO: renamed from: X */
    public static void m24637X(StringBuilder sb2) {
        int length = sb2.length();
        if (length == 0 || sb2.charAt(length - 1) != ' ') {
            sb2.append(' ');
        }
    }

    /* JADX INFO: renamed from: k0 */
    public static boolean m24638k0(AbstractC23607z abstractC23607z) {
        if (!C0418i.m752h(abstractC23607z)) {
            return false;
        }
        List<InterfaceC23572d0> listMo25158y = abstractC23607z.mo25158y();
        if ((listMo25158y instanceof Collection) && listMo25158y.isEmpty()) {
            return true;
        }
        Iterator<T> it = listMo25158y.iterator();
        while (it.hasNext()) {
            if (((InterfaceC23572d0) it.next()).mo29882b()) {
                return false;
            }
        }
        return true;
    }

    /* JADX INFO: renamed from: n */
    public static final void m24639n(C18499q c18499q, InterfaceC1124U interfaceC1124U, StringBuilder sb2) {
        if (!c18499q.m24693r()) {
            C18505w c18505w = c18499q.f59745d;
            C18504v c18504v = c18505w.f59785g;
            InterfaceC23823l<?>[] interfaceC23823lArr = C18505w.f59754Y;
            if (!((Boolean) c18504v.m29329c(c18505w, interfaceC23823lArr[5])).booleanValue()) {
                List<InterfaceC1127X> listMo1858w0 = interfaceC1124U.mo1858w0();
                C19981l.m26524f(listMo1858w0, "getContextReceiverParameters(...)");
                c18499q.m24644C(sb2, listMo1858w0);
                if (c18499q.m24692q().contains(EnumC18500r.ANNOTATIONS)) {
                    c18499q.m24699y(sb2, interfaceC1124U, null);
                    C1977A c1977aMo1850v0 = interfaceC1124U.mo1850v0();
                    if (c1977aMo1850v0 != null) {
                        c18499q.m24699y(sb2, c1977aMo1850v0, EnumC1438d.FIELD);
                    }
                    C1977A c1977aMo1845P = interfaceC1124U.mo1845P();
                    if (c1977aMo1845P != null) {
                        c18499q.m24699y(sb2, c1977aMo1845P, EnumC1438d.PROPERTY_DELEGATE_FIELD);
                    }
                    if (((EnumC18481B) c18505w.f59762H.m29329c(c18505w, interfaceC23823lArr[32])) == EnumC18481B.NONE) {
                        C1996U getter = interfaceC1124U.getGetter();
                        if (getter != null) {
                            c18499q.m24699y(sb2, getter, EnumC1438d.PROPERTY_GETTER);
                        }
                        InterfaceC1126W interfaceC1126WMo1848e = interfaceC1124U.mo1848e();
                        if (interfaceC1126WMo1848e != null) {
                            c18499q.m24699y(sb2, interfaceC1126WMo1848e, EnumC1438d.PROPERTY_SETTER);
                            List<InterfaceC1157n0> listMo1855g = interfaceC1126WMo1848e.mo1855g();
                            C19981l.m26524f(listMo1855g, "getValueParameters(...)");
                            InterfaceC1157n0 interfaceC1157n0 = (InterfaceC1157n0) C10083v.m14470z0(listMo1855g);
                            C19981l.m26522d(interfaceC1157n0);
                            c18499q.m24699y(sb2, interfaceC1157n0, EnumC1438d.SETTER_PARAMETER);
                        }
                    }
                }
                AbstractC1164r visibility = interfaceC1124U.getVisibility();
                C19981l.m26524f(visibility, "getVisibility(...)");
                c18499q.m24684i0(visibility, sb2);
                c18499q.m24656O(sb2, c18499q.m24692q().contains(EnumC18500r.CONST) && interfaceC1124U.isConst(), "const");
                c18499q.m24653L(interfaceC1124U, sb2);
                c18499q.m24655N(interfaceC1124U, sb2);
                c18499q.m24661T(interfaceC1124U, sb2);
                c18499q.m24656O(sb2, c18499q.m24692q().contains(EnumC18500r.LATEINIT) && interfaceC1124U.mo1911x0(), "lateinit");
                c18499q.m24652K(interfaceC1124U, sb2);
            }
            c18499q.m24678f0(interfaceC1124U, sb2, false);
            List<InterfaceC1143g0> typeParameters = interfaceC1124U.getTypeParameters();
            C19981l.m26524f(typeParameters, "getTypeParameters(...)");
            c18499q.m24674d0(typeParameters, sb2, true);
            c18499q.m24663V(interfaceC1124U, sb2);
        }
        c18499q.m24658Q(interfaceC1124U, sb2, true);
        sb2.append(": ");
        AbstractC23607z type = interfaceC1124U.getType();
        C19981l.m26524f(type, "getType(...)");
        sb2.append(c18499q.m24665Y(type));
        c18499q.m24664W(interfaceC1124U, sb2);
        c18499q.m24650I(interfaceC1124U, sb2);
        List<InterfaceC1143g0> typeParameters2 = interfaceC1124U.getTypeParameters();
        C19981l.m26524f(typeParameters2, "getTypeParameters(...)");
        c18499q.m24686j0(sb2, typeParameters2);
    }

    /* JADX INFO: renamed from: v */
    public static EnumC1106B m24640v(InterfaceC1105A interfaceC1105A) {
        if (interfaceC1105A instanceof InterfaceC1138e) {
            return ((InterfaceC1138e) interfaceC1105A).getKind() == EnumC1140f.INTERFACE ? EnumC1106B.ABSTRACT : EnumC1106B.FINAL;
        }
        InterfaceC1150k interfaceC1150kMo1223d = interfaceC1105A.mo1223d();
        InterfaceC1138e interfaceC1138e = interfaceC1150kMo1223d instanceof InterfaceC1138e ? (InterfaceC1138e) interfaceC1150kMo1223d : null;
        if (interfaceC1138e == null) {
            return EnumC1106B.FINAL;
        }
        if (!(interfaceC1105A instanceof InterfaceC1132b)) {
            return EnumC1106B.FINAL;
        }
        InterfaceC1132b interfaceC1132b = (InterfaceC1132b) interfaceC1105A;
        Collection<? extends InterfaceC1132b> collectionMo1857k = interfaceC1132b.mo1857k();
        C19981l.m26524f(collectionMo1857k, "getOverriddenDescriptors(...)");
        if (!collectionMo1857k.isEmpty() && interfaceC1138e.mo1231p() != EnumC1106B.FINAL) {
            return EnumC1106B.OPEN;
        }
        if (interfaceC1138e.getKind() != EnumC1140f.INTERFACE || C19981l.m26521c(interfaceC1132b.getVisibility(), C1162q.f3460a)) {
            return EnumC1106B.FINAL;
        }
        EnumC1106B enumC1106BMo1231p = interfaceC1132b.mo1231p();
        EnumC1106B enumC1106B = EnumC1106B.ABSTRACT;
        return enumC1106BMo1231p == enumC1106B ? enumC1106B : EnumC1106B.OPEN;
    }

    /* JADX INFO: renamed from: A */
    public final void m24642A(InterfaceC1146i interfaceC1146i, StringBuilder sb2) {
        List<InterfaceC1143g0> listMo1230n = interfaceC1146i.mo1230n();
        C19981l.m26524f(listMo1230n, "getDeclaredTypeParameters(...)");
        List<InterfaceC1143g0> parameters = interfaceC1146i.mo1227i().getParameters();
        C19981l.m26524f(parameters, "getParameters(...)");
        if (m24696u() && interfaceC1146i.mo1216A() && parameters.size() > listMo1230n.size()) {
            sb2.append(" /*captured type parameters: ");
            m24672c0(sb2, parameters.subList(listMo1230n.size(), parameters.size()));
            sb2.append("*/");
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX INFO: renamed from: B */
    public final String m24643B(AbstractC19227g<?> abstractC19227g) {
        C18505w c18505w = this.f59745d;
        InterfaceC21233l interfaceC21233l = (InterfaceC21233l) c18505w.f59800v.m29329c(c18505w, C18505w.f59754Y[20]);
        if (interfaceC21233l != null) {
            return (String) interfaceC21233l.invoke(abstractC19227g);
        }
        if (abstractC19227g instanceof C19222b) {
            Iterable iterable = (Iterable) ((C19222b) abstractC19227g).f61473a;
            ArrayList arrayList = new ArrayList();
            Iterator it = iterable.iterator();
            while (it.hasNext()) {
                String strM24643B = m24643B((AbstractC19227g) it.next());
                if (strM24643B != null) {
                    arrayList.add(strM24643B);
                }
            }
            return C10083v.m14454j0(arrayList, ", ", "{", "}", null, 56);
        }
        if (abstractC19227g instanceof C19221a) {
            return C1708A.m2865V(m24698x((InterfaceC1436b) ((C19221a) abstractC19227g).f61473a, null), "@");
        }
        if (!(abstractC19227g instanceof C19240t)) {
            return abstractC19227g.toString();
        }
        C19240t.a aVar = (C19240t.a) ((C19240t) abstractC19227g).f61473a;
        if (aVar instanceof C19240t.a.C26224a) {
            return ((C19240t.a.C26224a) aVar).f61482a + "::class";
        }
        if (!(aVar instanceof C19240t.a.b)) {
            throw new C8537n();
        }
        C19240t.a.b bVar = (C19240t.a.b) aVar;
        String strM3878c = bVar.f61483a.f61471a.m24160a().f58406a.f58409a;
        int i10 = bVar.f61483a.f61472b;
        for (int i11 = 0; i11 < i10; i11++) {
            strM3878c = C2462J.m3878c('>', "kotlin.Array<", strM3878c);
        }
        return C0002c.m10d(strM3878c, "::class");
    }

    /* JADX INFO: renamed from: C */
    public final void m24644C(StringBuilder sb2, List list) {
        if (list.isEmpty()) {
            return;
        }
        sb2.append("context(");
        Iterator it = list.iterator();
        int i10 = 0;
        while (it.hasNext()) {
            int i11 = i10 + 1;
            InterfaceC1127X interfaceC1127X = (InterfaceC1127X) it.next();
            m24699y(sb2, interfaceC1127X, EnumC1438d.RECEIVER);
            AbstractC23607z type = interfaceC1127X.getType();
            C19981l.m26524f(type, "getType(...)");
            sb2.append(m24648G(type));
            if (i10 == C10076o.m14389s(list)) {
                sb2.append(") ");
            } else {
                sb2.append(", ");
            }
            i10 = i11;
        }
    }

    /* JADX INFO: renamed from: D */
    public final void m24645D(StringBuilder sb2, AbstractC23547H abstractC23547H) {
        m24699y(sb2, abstractC23547H, null);
        C23591n c23591n = abstractC23547H instanceof C23591n ? (C23591n) abstractC23547H : null;
        AbstractC23547H abstractC23547H2 = c23591n != null ? c23591n.f78826b : null;
        if (C18623c.m24757l(abstractC23547H)) {
            boolean z10 = abstractC23547H instanceof C24721i;
            boolean z11 = z10 && ((C24721i) abstractC23547H).f84197d.m30713e();
            C18505w c18505w = this.f59745d;
            if (z11 && ((Boolean) c18505w.f59776V.m29329c(c18505w, C18505w.f59754Y[47])).booleanValue()) {
                C24724l c24724l = C24724l.f84205a;
                if (z10) {
                    ((C24721i) abstractC23547H).f84197d.m30713e();
                }
                InterfaceC23563Y interfaceC23563YMo25157n0 = abstractC23547H.mo25157n0();
                C19981l.m26523e(interfaceC23563YMo25157n0, "null cannot be cast to non-null type org.jetbrains.kotlin.types.error.ErrorTypeConstructor");
                sb2.append(m24646E(((C24722j) interfaceC23563YMo25157n0).f84203b[0]));
            } else {
                if (!z10 || ((Boolean) c18505w.f59778X.m29329c(c18505w, C18505w.f59754Y[49])).booleanValue()) {
                    sb2.append(abstractC23547H.mo25157n0().toString());
                } else {
                    sb2.append(((C24721i) abstractC23547H).f84201h);
                }
                sb2.append(m24666Z(abstractC23547H.mo25158y()));
            }
        } else {
            if (abstractC23547H instanceof C23556Q) {
                throw null;
            }
            if (abstractC23547H2 instanceof C23556Q) {
                ((C23556Q) abstractC23547H2).getClass();
                throw null;
            }
            InterfaceC23563Y interfaceC23563YMo25157n1 = abstractC23547H.mo25157n0();
            InterfaceC1144h interfaceC1144hMo1235d = abstractC23547H.mo25157n0().mo1235d();
            C1122S c1122sM1883f = C1151k0.m1883f(abstractC23547H, interfaceC1144hMo1235d instanceof InterfaceC1146i ? (InterfaceC1146i) interfaceC1144hMo1235d : null, 0);
            if (c1122sM1883f == null) {
                sb2.append(m24668a0(interfaceC23563YMo25157n1));
                sb2.append(m24666Z(abstractC23547H.mo25158y()));
            } else {
                m24662U(sb2, c1122sM1883f);
            }
            Unit unit = Unit.f64582a;
        }
        if (abstractC23547H.mo9719I0()) {
            sb2.append("?");
        }
        if (abstractC23547H instanceof C23591n) {
            sb2.append(" & Any");
        }
    }

    /* JADX INFO: renamed from: E */
    public final String m24646E(String str) {
        int i10 = b.f59749a[m24694s().ordinal()];
        if (i10 == 1) {
            return str;
        }
        if (i10 == 2) {
            return C1364j.m2297c("<font color=red><b>", str, "</b></font>");
        }
        throw new C8537n();
    }

    /* JADX INFO: renamed from: F */
    public final String m24647F(String lowerRendered, String upperRendered, AbstractC0422m abstractC0422m) {
        C19981l.m26525g(lowerRendered, "lowerRendered");
        C19981l.m26525g(upperRendered, "upperRendered");
        if (C0433a.m820p(lowerRendered, upperRendered)) {
            return C1732w.m2973E(upperRendered, "(", false) ? C1364j.m2297c("(", lowerRendered, ")!") : lowerRendered.concat("!");
        }
        String strM2878i0 = C1708A.m2878i0(m24691p().mo24630a(abstractC0422m.m778j(C0428s.a.f1484C), this), "Collection");
        String strM817m = C0433a.m817m(lowerRendered, strM2878i0.concat("Mutable"), upperRendered, strM2878i0, strM2878i0.concat("(Mutable)"));
        if (strM817m != null) {
            return strM817m;
        }
        String strM817m2 = C0433a.m817m(lowerRendered, strM2878i0.concat("MutableMap.MutableEntry"), upperRendered, strM2878i0.concat("Map.Entry"), strM2878i0.concat("(Mutable)Map.(Mutable)Entry"));
        if (strM817m2 != null) {
            return strM817m2;
        }
        String strM2878i1 = C1708A.m2878i0(m24691p().mo24630a(abstractC0422m.m779k("Array"), this), "Array");
        String strM817m3 = C0433a.m817m(lowerRendered, strM2878i1.concat(m24690o("Array<")), upperRendered, strM2878i1.concat(m24690o("Array<out ")), strM2878i1.concat(m24690o("Array<(out) ")));
        if (strM817m3 != null) {
            return strM817m3;
        }
        return "(" + lowerRendered + ".." + upperRendered + ')';
    }

    /* JADX INFO: renamed from: G */
    public final String m24648G(AbstractC23607z abstractC23607z) {
        String strM24665Y = m24665Y(abstractC23607z);
        return ((!m24638k0(abstractC23607z) || C23590m0.m29947e(abstractC23607z)) && !(abstractC23607z instanceof C23591n)) ? strM24665Y : C2462J.m3878c(')', "(", strM24665Y);
    }

    /* JADX INFO: renamed from: H */
    public final String m24649H(C18165d fqName) {
        C19981l.m26525g(fqName, "fqName");
        return m24690o(C0433a.m816l(C18165d.m24172e(fqName)));
    }

    /* JADX INFO: renamed from: I */
    public final void m24650I(InterfaceC1159o0 interfaceC1159o0, StringBuilder sb2) {
        AbstractC19227g<?> abstractC19227gMo1910l0;
        String strM24643B;
        C18505w c18505w = this.f59745d;
        if (!((Boolean) c18505w.f59799u.m29329c(c18505w, C18505w.f59754Y[19])).booleanValue() || (abstractC19227gMo1910l0 = interfaceC1159o0.mo1910l0()) == null || (strM24643B = m24643B(abstractC19227gMo1910l0)) == null) {
            return;
        }
        sb2.append(" = ");
        sb2.append(m24690o(strM24643B));
    }

    /* JADX INFO: renamed from: J */
    public final String m24651J(String str) {
        int i10 = b.f59749a[m24694s().ordinal()];
        if (i10 != 1) {
            if (i10 != 2) {
                throw new C8537n();
            }
            C18505w c18505w = this.f59745d;
            if (!((Boolean) c18505w.f59777W.m29329c(c18505w, C18505w.f59754Y[48])).booleanValue()) {
                return C1364j.m2297c("<b>", str, "</b>");
            }
        }
        return str;
    }

    /* JADX INFO: renamed from: K */
    public final void m24652K(InterfaceC1132b interfaceC1132b, StringBuilder sb2) {
        if (m24692q().contains(EnumC18500r.MEMBER_KIND) && m24696u() && interfaceC1132b.getKind() != InterfaceC1132b.a.DECLARATION) {
            sb2.append("/*");
            sb2.append(C0433a.m819o(interfaceC1132b.getKind().name()));
            sb2.append("*/ ");
        }
    }

    /* JADX INFO: renamed from: L */
    public final void m24653L(InterfaceC1105A interfaceC1105A, StringBuilder sb2) {
        m24656O(sb2, interfaceC1105A.isExternal(), "external");
        boolean z10 = false;
        m24656O(sb2, m24692q().contains(EnumC18500r.EXPECT) && interfaceC1105A.mo1226h0(), "expect");
        if (m24692q().contains(EnumC18500r.ACTUAL) && interfaceC1105A.mo1220X()) {
            z10 = true;
        }
        m24656O(sb2, z10, "actual");
    }

    /* JADX INFO: renamed from: M */
    public final void m24654M(EnumC1106B enumC1106B, StringBuilder sb2, EnumC1106B enumC1106B2) {
        C18505w c18505w = this.f59745d;
        if (((Boolean) c18505w.f59794p.m29329c(c18505w, C18505w.f59754Y[14])).booleanValue() || enumC1106B != enumC1106B2) {
            m24656O(sb2, m24692q().contains(EnumC18500r.MODALITY), C0433a.m819o(enumC1106B.name()));
        }
    }

    /* JADX INFO: renamed from: N */
    public final void m24655N(InterfaceC1132b interfaceC1132b, StringBuilder sb2) {
        if (C18789h.m24943s(interfaceC1132b) && interfaceC1132b.mo1231p() == EnumC1106B.FINAL) {
            return;
        }
        C18505w c18505w = this.f59745d;
        if (((EnumC18508z) c18505w.f59756B.m29329c(c18505w, C18505w.f59754Y[26])) == EnumC18508z.RENDER_OVERRIDE && interfaceC1132b.mo1231p() == EnumC1106B.OPEN && !interfaceC1132b.mo1857k().isEmpty()) {
            return;
        }
        EnumC1106B enumC1106BMo1231p = interfaceC1132b.mo1231p();
        C19981l.m26524f(enumC1106BMo1231p, "getModality(...)");
        m24654M(enumC1106BMo1231p, sb2, m24640v(interfaceC1132b));
    }

    /* JADX INFO: renamed from: O */
    public final void m24656O(StringBuilder sb2, boolean z10, String str) {
        if (z10) {
            sb2.append(m24651J(str));
            sb2.append(" ");
        }
    }

    /* JADX INFO: renamed from: P */
    public final String m24657P(C18167f c18167f, boolean z10) {
        String strM24690o = m24690o(C0433a.m815k(c18167f));
        C18505w c18505w = this.f59745d;
        return (((Boolean) c18505w.f59777W.m29329c(c18505w, C18505w.f59754Y[48])).booleanValue() && m24694s() == EnumC18482C.HTML && z10) ? C1364j.m2297c("<b>", strM24690o, "</b>") : strM24690o;
    }

    /* JADX INFO: renamed from: Q */
    public final void m24658Q(InterfaceC1150k interfaceC1150k, StringBuilder sb2, boolean z10) {
        C18167f name = interfaceC1150k.getName();
        C19981l.m26524f(name, "getName(...)");
        sb2.append(m24657P(name, z10));
    }

    /* JADX INFO: renamed from: R */
    public final void m24659R(StringBuilder sb2, AbstractC23607z abstractC23607z) {
        AbstractC23594o0 abstractC23594o0Mo29958K0 = abstractC23607z.mo29958K0();
        C23565a c23565a = abstractC23594o0Mo29958K0 instanceof C23565a ? (C23565a) abstractC23594o0Mo29958K0 : null;
        if (c23565a == null) {
            m24660S(sb2, abstractC23607z);
            return;
        }
        C18505w c18505w = this.f59745d;
        C18504v c18504v = c18505w.f59772R;
        InterfaceC23823l<?>[] interfaceC23823lArr = C18505w.f59754Y;
        boolean zBooleanValue = ((Boolean) c18504v.m29329c(c18505w, interfaceC23823lArr[42])).booleanValue();
        AbstractC23547H abstractC23547H = c23565a.f78790c;
        AbstractC23547H abstractC23547H2 = c23565a.f78789b;
        if (zBooleanValue) {
            m24660S(sb2, abstractC23547H2);
            if (((Boolean) c18505w.f59773S.m29329c(c18505w, interfaceC23823lArr[43])).booleanValue()) {
                EnumC18482C enumC18482CM24694s = m24694s();
                EnumC18482C enumC18482C = EnumC18482C.HTML;
                if (enumC18482CM24694s == enumC18482C) {
                    sb2.append("<font color=\"808080\"><i>");
                }
                sb2.append(" /* ");
                sb2.append("from: ");
                m24660S(sb2, abstractC23547H);
                sb2.append(" */");
                if (m24694s() == enumC18482C) {
                    sb2.append("</i></font>");
                    return;
                }
                return;
            }
            return;
        }
        m24660S(sb2, abstractC23547H);
        if (((Boolean) c18505w.f59771Q.m29329c(c18505w, interfaceC23823lArr[41])).booleanValue()) {
            EnumC18482C enumC18482CM24694s2 = m24694s();
            EnumC18482C enumC18482C2 = EnumC18482C.HTML;
            if (enumC18482CM24694s2 == enumC18482C2) {
                sb2.append("<font color=\"808080\"><i>");
            }
            sb2.append(" /* ");
            sb2.append("= ");
            m24660S(sb2, abstractC23547H2);
            sb2.append(" */");
            if (m24694s() == enumC18482C2) {
                sb2.append("</i></font>");
            }
        }
    }

    /* JADX INFO: renamed from: S */
    public final void m24660S(StringBuilder sb2, AbstractC23607z abstractC23607z) {
        C18167f c18167fM747c;
        String strM24690o;
        boolean z10 = abstractC23607z instanceof AbstractC23598q0;
        C18505w c18505w = this.f59745d;
        if (z10 && c18505w.m24703n() && !((AbstractC23598q0) abstractC23607z).mo29874M0()) {
            sb2.append("<Not computed yet>");
            return;
        }
        AbstractC23594o0 abstractC23594o0Mo29958K0 = abstractC23607z.mo29958K0();
        if (abstractC23594o0Mo29958K0 instanceof AbstractC23601t) {
            sb2.append(((AbstractC23601t) abstractC23594o0Mo29958K0).mo8497P0(this, this));
            return;
        }
        if (!(abstractC23594o0Mo29958K0 instanceof AbstractC23547H)) {
            throw new C8537n();
        }
        AbstractC23547H abstractC23547H = (AbstractC23547H) abstractC23594o0Mo29958K0;
        if (abstractC23547H.equals(C23590m0.f78822b) || abstractC23547H.mo25157n0() == C23590m0.f78821a.f84195b) {
            sb2.append("???");
            return;
        }
        InterfaceC23563Y interfaceC23563YMo25157n0 = abstractC23547H.mo25157n0();
        if ((interfaceC23563YMo25157n0 instanceof C24722j) && ((C24722j) interfaceC23563YMo25157n0).f84202a == EnumC24723k.UNINFERRED_TYPE_VARIABLE) {
            if (!((Boolean) c18505w.f59798t.m29329c(c18505w, C18505w.f59754Y[18])).booleanValue()) {
                sb2.append("???");
                return;
            }
            InterfaceC23563Y interfaceC23563YMo25157n1 = abstractC23547H.mo25157n0();
            C19981l.m26523e(interfaceC23563YMo25157n1, "null cannot be cast to non-null type org.jetbrains.kotlin.types.error.ErrorTypeConstructor");
            sb2.append(m24646E(((C24722j) interfaceC23563YMo25157n1).f84203b[0]));
            return;
        }
        if (C18623c.m24757l(abstractC23547H)) {
            m24645D(sb2, abstractC23547H);
            return;
        }
        if (!m24638k0(abstractC23547H)) {
            m24645D(sb2, abstractC23547H);
            return;
        }
        int length = sb2.length();
        ((C18499q) this.f59746e.getValue()).m24699y(sb2, abstractC23547H, null);
        boolean z11 = sb2.length() != length;
        AbstractC23607z abstractC23607zM750f = C0418i.m750f(abstractC23547H);
        List<AbstractC23607z> listM748d = C0418i.m748d(abstractC23547H);
        boolean zM753i = C0418i.m753i(abstractC23547H);
        boolean zMo9719I0 = abstractC23547H.mo9719I0();
        boolean z12 = zMo9719I0 || (z11 && abstractC23607zM750f != null);
        if (z12) {
            if (zM753i) {
                sb2.insert(length, '(');
            } else {
                if (z11) {
                    C1710a.m2903q(C1709B.m2885p0(sb2));
                    if (sb2.charAt(C1708A.m2854K(sb2) - 1) != ')') {
                        sb2.insert(C1708A.m2854K(sb2), "()");
                    }
                }
                sb2.append("(");
            }
        }
        if (!listM748d.isEmpty()) {
            sb2.append("context(");
            Iterator<AbstractC23607z> it = listM748d.subList(0, C10076o.m14389s(listM748d)).iterator();
            while (it.hasNext()) {
                m24659R(sb2, it.next());
                sb2.append(", ");
            }
            m24659R(sb2, (AbstractC23607z) C10083v.m14456l0(listM748d));
            sb2.append(") ");
        }
        m24656O(sb2, zM753i, "suspend");
        if (abstractC23607zM750f != null) {
            boolean z13 = (m24638k0(abstractC23607zM750f) && !abstractC23607zM750f.mo9719I0()) || C0418i.m753i(abstractC23607zM750f) || !abstractC23607zM750f.getAnnotations().isEmpty() || (abstractC23607zM750f instanceof C23591n);
            if (z13) {
                sb2.append("(");
            }
            m24659R(sb2, abstractC23607zM750f);
            if (z13) {
                sb2.append(")");
            }
            sb2.append(".");
        }
        sb2.append("(");
        if (!C0418i.m752h(abstractC23547H) || abstractC23547H.getAnnotations().mo2479x(C0428s.a.f1527p) == null || abstractC23547H.mo25158y().size() > 1) {
            int i10 = 0;
            for (InterfaceC23572d0 interfaceC23572d0 : C0418i.m751g(abstractC23547H)) {
                int i11 = i10 + 1;
                if (i10 > 0) {
                    sb2.append(", ");
                }
                if (((Boolean) c18505w.f59775U.m29329c(c18505w, C18505w.f59754Y[45])).booleanValue()) {
                    AbstractC23607z type = interfaceC23572d0.getType();
                    C19981l.m26524f(type, "getType(...)");
                    c18167fM747c = C0418i.m747c(type);
                } else {
                    c18167fM747c = null;
                }
                if (c18167fM747c != null) {
                    sb2.append(m24657P(c18167fM747c, false));
                    sb2.append(": ");
                }
                sb2.append(m24676e0(interfaceC23572d0));
                i10 = i11;
            }
        } else {
            sb2.append("???");
        }
        sb2.append(") ");
        int i12 = b.f59749a[m24694s().ordinal()];
        if (i12 == 1) {
            strM24690o = m24690o("->");
        } else {
            if (i12 != 2) {
                throw new C8537n();
            }
            strM24690o = "&rarr;";
        }
        sb2.append(strM24690o);
        sb2.append(" ");
        C0418i.m752h(abstractC23547H);
        AbstractC23607z type2 = ((InterfaceC23572d0) C10083v.m14456l0(abstractC23547H.mo25158y())).getType();
        C19981l.m26524f(type2, "getType(...)");
        m24659R(sb2, type2);
        if (z12) {
            sb2.append(")");
        }
        if (zMo9719I0) {
            sb2.append("?");
        }
    }

    /* JADX INFO: renamed from: T */
    public final void m24661T(InterfaceC1132b interfaceC1132b, StringBuilder sb2) {
        if (m24692q().contains(EnumC18500r.OVERRIDE) && !interfaceC1132b.mo1857k().isEmpty()) {
            C18505w c18505w = this.f59745d;
            if (((EnumC18508z) c18505w.f59756B.m29329c(c18505w, C18505w.f59754Y[26])) != EnumC18508z.RENDER_OPEN) {
                m24656O(sb2, true, "override");
                if (m24696u()) {
                    sb2.append("/*");
                    sb2.append(interfaceC1132b.mo1857k().size());
                    sb2.append("*/ ");
                }
            }
        }
    }

    /* JADX INFO: renamed from: U */
    public final void m24662U(StringBuilder sb2, C1122S c1122s) {
        C1122S c1122s2 = (C1122S) c1122s.f3430d;
        InterfaceC1146i interfaceC1146i = (InterfaceC1146i) c1122s.f3428b;
        if (c1122s2 != null) {
            m24662U(sb2, c1122s2);
            sb2.append('.');
            C18167f name = interfaceC1146i.getName();
            C19981l.m26524f(name, "getName(...)");
            sb2.append(m24657P(name, false));
        } else {
            InterfaceC23563Y interfaceC23563YMo1227i = interfaceC1146i.mo1227i();
            C19981l.m26524f(interfaceC23563YMo1227i, "getTypeConstructor(...)");
            sb2.append(m24668a0(interfaceC23563YMo1227i));
        }
        sb2.append(m24666Z((List) c1122s.f3429c));
    }

    /* JADX INFO: renamed from: V */
    public final void m24663V(InterfaceC1132b interfaceC1132b, StringBuilder sb2) {
        InterfaceC1127X interfaceC1127XMo1853O = interfaceC1132b.mo1853O();
        if (interfaceC1127XMo1853O != null) {
            m24699y(sb2, interfaceC1127XMo1853O, EnumC1438d.RECEIVER);
            AbstractC23607z type = interfaceC1127XMo1853O.getType();
            C19981l.m26524f(type, "getType(...)");
            sb2.append(m24648G(type));
            sb2.append(".");
        }
    }

    /* JADX INFO: renamed from: W */
    public final void m24664W(InterfaceC1132b interfaceC1132b, StringBuilder sb2) {
        InterfaceC1127X interfaceC1127XMo1853O;
        C18505w c18505w = this.f59745d;
        if (((Boolean) c18505w.f59760F.m29329c(c18505w, C18505w.f59754Y[30])).booleanValue() && (interfaceC1127XMo1853O = interfaceC1132b.mo1853O()) != null) {
            sb2.append(" on ");
            AbstractC23607z type = interfaceC1127XMo1853O.getType();
            C19981l.m26524f(type, "getType(...)");
            sb2.append(m24665Y(type));
        }
    }

    /* JADX INFO: renamed from: Y */
    public final String m24665Y(AbstractC23607z type) {
        C19981l.m26525g(type, "type");
        StringBuilder sb2 = new StringBuilder();
        C18505w c18505w = this.f59745d;
        m24659R(sb2, (AbstractC23607z) ((InterfaceC21233l) c18505w.f59803y.m29329c(c18505w, C18505w.f59754Y[23])).invoke(type));
        return sb2.toString();
    }

    /* JADX INFO: renamed from: Z */
    public final String m24666Z(List<? extends InterfaceC23572d0> typeArguments) {
        C19981l.m26525g(typeArguments, "typeArguments");
        if (typeArguments.isEmpty()) {
            return "";
        }
        StringBuilder sb2 = new StringBuilder();
        sb2.append(m24690o("<"));
        C10083v.m14452h0(typeArguments, sb2, ", ", null, null, new C7270u(this, 1), 60);
        sb2.append(m24690o(">"));
        return sb2.toString();
    }

    @Override // fj.InterfaceC18501s
    /* JADX INFO: renamed from: a */
    public final void mo24667a() {
        this.f59745d.mo24667a();
    }

    /* JADX INFO: renamed from: a0 */
    public final String m24668a0(InterfaceC23563Y typeConstructor) {
        C19981l.m26525g(typeConstructor, "typeConstructor");
        InterfaceC1144h klass = typeConstructor.mo1235d();
        if ((klass instanceof InterfaceC1143g0) || (klass instanceof InterfaceC1138e) || (klass instanceof InterfaceC1141f0)) {
            C19981l.m26525g(klass, "klass");
            return C24724l.m30719f(klass) ? klass.mo1227i().toString() : m24691p().mo24630a(klass, this);
        }
        if (klass == null) {
            return typeConstructor instanceof C23606y ? ((C23606y) typeConstructor).m29963g(C18497o.f59742a) : typeConstructor.toString();
        }
        throw new IllegalStateException(("Unexpected classifier: " + klass.getClass()).toString());
    }

    @Override // fj.InterfaceC18501s
    /* JADX INFO: renamed from: b */
    public final void mo24669b() {
        this.f59745d.mo24669b();
    }

    /* JADX INFO: renamed from: b0 */
    public final void m24670b0(InterfaceC1143g0 interfaceC1143g0, StringBuilder sb2, boolean z10) {
        if (z10) {
            sb2.append(m24690o("<"));
        }
        if (m24696u()) {
            sb2.append("/*");
            sb2.append(interfaceC1143g0.getIndex());
            sb2.append("*/ ");
        }
        m24656O(sb2, interfaceC1143g0.mo1866x(), "reified");
        String label = interfaceC1143g0.mo1861B().getLabel();
        boolean z11 = true;
        m24656O(sb2, label.length() > 0, label);
        m24699y(sb2, interfaceC1143g0, null);
        m24658Q(interfaceC1143g0, sb2, z10);
        int size = interfaceC1143g0.getUpperBounds().size();
        if ((size > 1 && !z10) || size == 1) {
            AbstractC23607z next = interfaceC1143g0.getUpperBounds().iterator().next();
            if (next == null) {
                AbstractC0422m.m765a(141);
                throw null;
            }
            if (!AbstractC0422m.m769y(next) || !next.mo9719I0()) {
                sb2.append(" : ");
                sb2.append(m24665Y(next));
            }
        } else if (z10) {
            for (AbstractC23607z abstractC23607z : interfaceC1143g0.getUpperBounds()) {
                if (abstractC23607z == null) {
                    AbstractC0422m.m765a(141);
                    throw null;
                }
                if (!AbstractC0422m.m769y(abstractC23607z) || !abstractC23607z.mo9719I0()) {
                    if (z11) {
                        sb2.append(" : ");
                    } else {
                        sb2.append(" & ");
                    }
                    sb2.append(m24665Y(abstractC23607z));
                    z11 = false;
                }
            }
        }
        if (z10) {
            sb2.append(m24690o(">"));
        }
    }

    @Override // fj.InterfaceC18501s
    /* JADX INFO: renamed from: c */
    public final void mo24671c() {
        this.f59745d.mo24671c();
    }

    /* JADX INFO: renamed from: c0 */
    public final void m24672c0(StringBuilder sb2, List<? extends InterfaceC1143g0> list) {
        Iterator<? extends InterfaceC1143g0> it = list.iterator();
        while (it.hasNext()) {
            m24670b0(it.next(), sb2, false);
            if (it.hasNext()) {
                sb2.append(", ");
            }
        }
    }

    @Override // fj.InterfaceC18501s
    /* JADX INFO: renamed from: d */
    public final void mo24673d(EnumC18482C enumC18482C) {
        C19981l.m26525g(enumC18482C, "<set-?>");
        this.f59745d.mo24673d(enumC18482C);
    }

    /* JADX INFO: renamed from: d0 */
    public final void m24674d0(List<? extends InterfaceC1143g0> list, StringBuilder sb2, boolean z10) {
        C18505w c18505w = this.f59745d;
        if (((Boolean) c18505w.f59801w.m29329c(c18505w, C18505w.f59754Y[21])).booleanValue() || list.isEmpty()) {
            return;
        }
        sb2.append(m24690o("<"));
        m24672c0(sb2, list);
        sb2.append(m24690o(">"));
        if (z10) {
            sb2.append(" ");
        }
    }

    @Override // fj.InterfaceC18501s
    /* JADX INFO: renamed from: e */
    public final void mo24675e(InterfaceC18484b interfaceC18484b) {
        this.f59745d.mo24675e(interfaceC18484b);
    }

    /* JADX INFO: renamed from: e0 */
    public final String m24676e0(InterfaceC23572d0 typeProjection) {
        C19981l.m26525g(typeProjection, "typeProjection");
        StringBuilder sb2 = new StringBuilder();
        C10083v.m14452h0(C0354c.m568l(typeProjection), sb2, ", ", null, null, new C7270u(this, 1), 60);
        return sb2.toString();
    }

    @Override // fj.InterfaceC18501s
    /* JADX INFO: renamed from: f */
    public final void mo24677f() {
        this.f59745d.mo24677f();
    }

    /* JADX INFO: renamed from: f0 */
    public final void m24678f0(InterfaceC1159o0 interfaceC1159o0, StringBuilder sb2, boolean z10) {
        if (z10 || !(interfaceC1159o0 instanceof InterfaceC1157n0)) {
            sb2.append(m24651J(interfaceC1159o0.mo1909N() ? "var" : "val"));
            sb2.append(" ");
        }
    }

    @Override // fj.InterfaceC18501s
    /* JADX INFO: renamed from: g */
    public final void mo24679g(EnumC18480A enumC18480A) {
        C19981l.m26525g(enumC18480A, "<set-?>");
        this.f59745d.mo24679g(enumC18480A);
    }

    /* JADX WARN: Code duplicated, block: B:16:0x006a  */
    /* JADX INFO: renamed from: g0 */
    public final void m24680g0(InterfaceC1157n0 interfaceC1157n0, boolean z10, StringBuilder sb2, boolean z11) {
        boolean z12;
        if (z11) {
            sb2.append(m24651J("value-parameter"));
            sb2.append(" ");
        }
        if (m24696u()) {
            sb2.append("/*");
            sb2.append(interfaceC1157n0.getIndex());
            sb2.append("*/ ");
        }
        m24699y(sb2, interfaceC1157n0, null);
        m24656O(sb2, interfaceC1157n0.mo1905p0(), "crossinline");
        m24656O(sb2, interfaceC1157n0.mo1904m0(), "noinline");
        C18505w c18505w = this.f59745d;
        C18504v c18504v = c18505w.f59796r;
        InterfaceC23823l<?>[] interfaceC23823lArr = C18505w.f59754Y;
        boolean z13 = false;
        if (((Boolean) c18504v.m29329c(c18505w, interfaceC23823lArr[16])).booleanValue()) {
            InterfaceC1130a interfaceC1130aMo1223d = interfaceC1157n0.mo1223d();
            InterfaceC1136d interfaceC1136d = interfaceC1130aMo1223d instanceof InterfaceC1136d ? (InterfaceC1136d) interfaceC1130aMo1223d : null;
            if (interfaceC1136d == null || !interfaceC1136d.mo1877a0()) {
                z12 = false;
            } else {
                z12 = true;
            }
        } else {
            z12 = false;
        }
        if (z12) {
            m24656O(sb2, ((Boolean) c18505w.f59797s.m29329c(c18505w, interfaceC23823lArr[17])).booleanValue(), "actual");
        }
        AbstractC23607z type = interfaceC1157n0.getType();
        C19981l.m26524f(type, "getType(...)");
        AbstractC23607z abstractC23607zMo1907t0 = interfaceC1157n0.mo1907t0();
        AbstractC23607z abstractC23607z = abstractC23607zMo1907t0 == null ? type : abstractC23607zMo1907t0;
        m24656O(sb2, abstractC23607zMo1907t0 != null, "vararg");
        if (z12 || (z11 && !m24693r())) {
            m24678f0(interfaceC1157n0, sb2, z12);
        }
        if (z10) {
            m24658Q(interfaceC1157n0, sb2, z11);
            sb2.append(": ");
        }
        sb2.append(m24665Y(abstractC23607z));
        m24650I(interfaceC1157n0, sb2);
        if (m24696u() && abstractC23607zMo1907t0 != null) {
            sb2.append(" /*");
            sb2.append(m24665Y(type));
            sb2.append("*/");
        }
        if (((InterfaceC21233l) c18505w.f59804z.m29329c(c18505w, interfaceC23823lArr[24])) != null) {
            if (c18505w.m24703n() ? interfaceC1157n0.mo1908z0() : C19955d.m26447a(interfaceC1157n0)) {
                z13 = true;
            }
        }
        if (z13) {
            StringBuilder sb3 = new StringBuilder(" = ");
            InterfaceC21233l interfaceC21233l = (InterfaceC21233l) c18505w.f59804z.m29329c(c18505w, interfaceC23823lArr[24]);
            C19981l.m26522d(interfaceC21233l);
            sb3.append((String) interfaceC21233l.invoke(interfaceC1157n0));
            sb2.append(sb3.toString());
        }
    }

    @Override // fj.InterfaceC18501s
    /* JADX INFO: renamed from: h */
    public final Set<C18164c> mo24681h() {
        return this.f59745d.mo24681h();
    }

    /* JADX INFO: renamed from: h0 */
    public final void m24682h0(Collection<? extends InterfaceC1157n0> collection, boolean z10, StringBuilder sb2) {
        C18505w c18505w = this.f59745d;
        int i10 = b.f59750b[((EnumC18480A) c18505w.f59759E.m29329c(c18505w, C18505w.f59754Y[29])).ordinal()];
        boolean z11 = true;
        if (i10 != 1) {
            if (i10 != 2) {
                if (i10 != 3) {
                    throw new C8537n();
                }
            } else if (z10) {
            }
            z11 = false;
        }
        int size = collection.size();
        m24695t().mo24633a(sb2);
        int i11 = 0;
        for (InterfaceC1157n0 interfaceC1157n0 : collection) {
            m24695t().mo24635c(interfaceC1157n0, sb2);
            m24680g0(interfaceC1157n0, z11, sb2, false);
            m24695t().mo24634b(interfaceC1157n0, i11, size, sb2);
            i11++;
        }
        m24695t().mo24636d(sb2);
    }

    @Override // fj.InterfaceC18501s
    /* JADX INFO: renamed from: i */
    public final void mo24683i() {
        this.f59745d.mo24683i();
    }

    /* JADX INFO: renamed from: i0 */
    public final boolean m24684i0(AbstractC1164r abstractC1164r, StringBuilder sb2) {
        if (!m24692q().contains(EnumC18500r.VISIBILITY)) {
            return false;
        }
        C18505w c18505w = this.f59745d;
        C18504v c18504v = c18505w.f59792n;
        InterfaceC23823l<?>[] interfaceC23823lArr = C18505w.f59754Y;
        if (((Boolean) c18504v.m29329c(c18505w, interfaceC23823lArr[12])).booleanValue()) {
            abstractC1164r = abstractC1164r.mo1914d();
        }
        if (!((Boolean) c18505w.f59793o.m29329c(c18505w, interfaceC23823lArr[13])).booleanValue() && abstractC1164r.equals(C1162q.f3471l)) {
            return false;
        }
        sb2.append(m24651J(abstractC1164r.mo1913b()));
        sb2.append(" ");
        return true;
    }

    @Override // fj.InterfaceC18501s
    /* JADX INFO: renamed from: j */
    public final void mo24685j() {
        this.f59745d.mo24685j();
    }

    /* JADX INFO: renamed from: j0 */
    public final void m24686j0(StringBuilder sb2, List list) {
        C18505w c18505w = this.f59745d;
        if (((Boolean) c18505w.f59801w.m29329c(c18505w, C18505w.f59754Y[21])).booleanValue()) {
            return;
        }
        ArrayList arrayList = new ArrayList(0);
        Iterator it = list.iterator();
        while (it.hasNext()) {
            InterfaceC1143g0 interfaceC1143g0 = (InterfaceC1143g0) it.next();
            List<AbstractC23607z> upperBounds = interfaceC1143g0.getUpperBounds();
            C19981l.m26524f(upperBounds, "getUpperBounds(...)");
            for (AbstractC23607z abstractC23607z : C10083v.m14440V(upperBounds, 1)) {
                StringBuilder sb3 = new StringBuilder();
                C18167f name = interfaceC1143g0.getName();
                C19981l.m26524f(name, "getName(...)");
                sb3.append(m24657P(name, false));
                sb3.append(" : ");
                C19981l.m26522d(abstractC23607z);
                sb3.append(m24665Y(abstractC23607z));
                arrayList.add(sb3.toString());
            }
        }
        if (arrayList.isEmpty()) {
            return;
        }
        sb2.append(" ");
        sb2.append(m24651J("where"));
        sb2.append(" ");
        C10083v.m14452h0(arrayList, sb2, ", ", null, null, null, 124);
    }

    @Override // fj.InterfaceC18501s
    /* JADX INFO: renamed from: k */
    public final void mo24687k(Set<? extends EnumC18500r> set) {
        C19981l.m26525g(set, "<set-?>");
        this.f59745d.mo24687k(set);
    }

    @Override // fj.InterfaceC18501s
    /* JADX INFO: renamed from: l */
    public final void mo24688l(LinkedHashSet linkedHashSet) {
        this.f59745d.mo24688l(linkedHashSet);
    }

    @Override // fj.InterfaceC18501s
    /* JADX INFO: renamed from: m */
    public final void mo24689m() {
        this.f59745d.mo24689m();
    }

    /* JADX INFO: renamed from: o */
    public final String m24690o(String str) {
        return m24694s().mo24627a(str);
    }

    /* JADX INFO: renamed from: p */
    public final InterfaceC18484b m24691p() {
        C18505w c18505w = this.f59745d;
        return (InterfaceC18484b) c18505w.f59780b.m29329c(c18505w, C18505w.f59754Y[0]);
    }

    /* JADX INFO: renamed from: q */
    public final Set<EnumC18500r> m24692q() {
        C18505w c18505w = this.f59745d;
        return (Set) c18505w.f59783e.m29329c(c18505w, C18505w.f59754Y[3]);
    }

    /* JADX INFO: renamed from: r */
    public final boolean m24693r() {
        C18505w c18505w = this.f59745d;
        return ((Boolean) c18505w.f59784f.m29329c(c18505w, C18505w.f59754Y[4])).booleanValue();
    }

    /* JADX INFO: renamed from: s */
    public final EnumC18482C m24694s() {
        C18505w c18505w = this.f59745d;
        return (EnumC18482C) c18505w.f59758D.m29329c(c18505w, C18505w.f59754Y[28]);
    }

    /* JADX INFO: renamed from: t */
    public final AbstractC18496n.b m24695t() {
        C18505w c18505w = this.f59745d;
        return (AbstractC18496n.b) c18505w.f59757C.m29329c(c18505w, C18505w.f59754Y[27]);
    }

    /* JADX INFO: renamed from: u */
    public final boolean m24696u() {
        C18505w c18505w = this.f59745d;
        return ((Boolean) c18505w.f59788j.m29329c(c18505w, C18505w.f59754Y[8])).booleanValue();
    }

    /* JADX INFO: renamed from: w */
    public final String m24697w(InterfaceC1150k declarationDescriptor) {
        InterfaceC1150k interfaceC1150kMo1223d;
        String str;
        C19981l.m26525g(declarationDescriptor, "declarationDescriptor");
        StringBuilder sb2 = new StringBuilder();
        declarationDescriptor.mo1862D0(new a(), sb2);
        C18505w c18505w = this.f59745d;
        C18504v c18504v = c18505w.f59781c;
        InterfaceC23823l<?>[] interfaceC23823lArr = C18505w.f59754Y;
        if (((Boolean) c18504v.m29329c(c18505w, interfaceC23823lArr[1])).booleanValue() && !(declarationDescriptor instanceof InterfaceC1113I) && !(declarationDescriptor instanceof InterfaceC1120P) && (interfaceC1150kMo1223d = declarationDescriptor.mo1223d()) != null && !(interfaceC1150kMo1223d instanceof InterfaceC1108D)) {
            sb2.append(" ");
            int i10 = b.f59749a[m24694s().ordinal()];
            if (i10 == 1) {
                str = "defined in";
            } else {
                if (i10 != 2) {
                    throw new C8537n();
                }
                str = "<i>defined in</i>";
            }
            sb2.append(str);
            sb2.append(" ");
            C18165d c18165dM24931g = C18789h.m24931g(interfaceC1150kMo1223d);
            C19981l.m26524f(c18165dM24931g, "getFqName(...)");
            sb2.append(c18165dM24931g.m24175c() ? "root package" : m24649H(c18165dM24931g));
            if (((Boolean) c18505w.f59782d.m29329c(c18505w, interfaceC23823lArr[2])).booleanValue() && (interfaceC1150kMo1223d instanceof InterfaceC1113I) && (declarationDescriptor instanceof InterfaceC1156n)) {
                ((InterfaceC1156n) declarationDescriptor).mo1225h().getClass();
            }
        }
        return sb2.toString();
    }

    /* JADX INFO: renamed from: x */
    public final String m24698x(InterfaceC1436b annotation, EnumC1438d enumC1438d) {
        InterfaceC1136d interfaceC1136dMo1217F;
        List<InterfaceC1157n0> listMo1855g;
        C19981l.m26525g(annotation, "annotation");
        StringBuilder sb2 = new StringBuilder();
        sb2.append('@');
        if (enumC1438d != null) {
            sb2.append(enumC1438d.m2476a() + ':');
        }
        AbstractC23607z type = annotation.getType();
        sb2.append(m24665Y(type));
        C18505w c18505w = this.f59745d;
        c18505w.getClass();
        InterfaceC23823l<?>[] interfaceC23823lArr = C18505w.f59754Y;
        InterfaceC23823l<?> interfaceC23823l = interfaceC23823lArr[38];
        C18504v c18504v = c18505w.f59768N;
        if (((EnumC18483a) c18504v.m29329c(c18505w, interfaceC23823l)).m24628a()) {
            Map<C18167f, AbstractC19227g<?>> mapMo2472a = annotation.mo2472a();
            List list = null;
            InterfaceC1138e interfaceC1138eM26450d = ((Boolean) c18505w.f59763I.m29329c(c18505w, interfaceC23823lArr[33])).booleanValue() ? C19955d.m26450d(annotation) : null;
            if (interfaceC1138eM26450d != null && (interfaceC1136dMo1217F = interfaceC1138eM26450d.mo1217F()) != null && (listMo1855g = interfaceC1136dMo1217F.mo1855g()) != null) {
                ArrayList arrayList = new ArrayList();
                for (Object obj : listMo1855g) {
                    if (((InterfaceC1157n0) obj).mo1908z0()) {
                        arrayList.add(obj);
                    }
                }
                ArrayList arrayList2 = new ArrayList(C10077p.m14397A(arrayList, 10));
                Iterator it = arrayList.iterator();
                while (it.hasNext()) {
                    arrayList2.add(((InterfaceC1157n0) it.next()).getName());
                }
                list = arrayList2;
            }
            if (list == null) {
                list = C10085x.f36819a;
            }
            ArrayList arrayList3 = new ArrayList();
            for (Object obj2 : list) {
                if (!mapMo2472a.containsKey((C18167f) obj2)) {
                    arrayList3.add(obj2);
                }
            }
            ArrayList arrayList4 = new ArrayList(C10077p.m14397A(arrayList3, 10));
            Iterator it2 = arrayList3.iterator();
            while (it2.hasNext()) {
                arrayList4.add(((C18167f) it2.next()).m24185e() + " = ...");
            }
            Set<Map.Entry<C18167f, AbstractC19227g<?>>> setEntrySet = mapMo2472a.entrySet();
            ArrayList arrayList5 = new ArrayList(C10077p.m14397A(setEntrySet, 10));
            Iterator<T> it3 = setEntrySet.iterator();
            while (it3.hasNext()) {
                Map.Entry entry = (Map.Entry) it3.next();
                C18167f c18167f = (C18167f) entry.getKey();
                AbstractC19227g<?> abstractC19227g = (AbstractC19227g) entry.getValue();
                StringBuilder sb3 = new StringBuilder();
                sb3.append(c18167f.m24185e());
                sb3.append(" = ");
                sb3.append(!list.contains(c18167f) ? m24643B(abstractC19227g) : "...");
                arrayList5.add(sb3.toString());
            }
            List listM14417D0 = C10083v.m14417D0(C10083v.m14465u0(arrayList5, arrayList4));
            if (((EnumC18483a) c18504v.m29329c(c18505w, C18505w.f59754Y[38])).m24629e() || !listM14417D0.isEmpty()) {
                C10083v.m14452h0(listM14417D0, sb2, ", ", "(", ")", null, 112);
            }
        }
        if (m24696u() && (C18623c.m24757l(type) || (type.mo25157n0().mo1235d() instanceof C1112H.b))) {
            sb2.append(" /* annotation class not found */");
        }
        return sb2.toString();
    }

    /* JADX INFO: renamed from: y */
    public final void m24699y(StringBuilder sb2, InterfaceC1435a interfaceC1435a, EnumC1438d enumC1438d) {
        if (m24692q().contains(EnumC18500r.ANNOTATIONS)) {
            boolean z10 = interfaceC1435a instanceof AbstractC23607z;
            C18505w c18505w = this.f59745d;
            Set<C18164c> setMo24681h = z10 ? c18505w.mo24681h() : (Set) c18505w.f59765K.m29329c(c18505w, C18505w.f59754Y[35]);
            InterfaceC21233l interfaceC21233l = (InterfaceC21233l) c18505w.f59767M.m29329c(c18505w, C18505w.f59754Y[37]);
            for (InterfaceC1436b interfaceC1436b : interfaceC1435a.getAnnotations()) {
                if (!C10083v.m14436T(setMo24681h, interfaceC1436b.mo2473c()) && !C19981l.m26521c(interfaceC1436b.mo2473c(), C0428s.a.f1529r) && (interfaceC21233l == null || ((Boolean) interfaceC21233l.invoke(interfaceC1436b)).booleanValue())) {
                    sb2.append(m24698x(interfaceC1436b, enumC1438d));
                    if (((Boolean) c18505w.f59764J.m29329c(c18505w, C18505w.f59754Y[34])).booleanValue()) {
                        sb2.append('\n');
                    } else {
                        sb2.append(" ");
                    }
                }
            }
        }
    }
}
