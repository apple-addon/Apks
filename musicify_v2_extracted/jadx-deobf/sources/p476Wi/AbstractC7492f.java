package p476Wi;

import bi.C10077p;
import bi.C10085x;
import bj.C10088a;
import com.google.android.gms.internal.measurement.C17167h0;
import dj.C18163b;
import dj.C18164c;
import dj.C18167f;
import java.util.ArrayList;
import java.util.LinkedHashSet;
import java.util.List;
import kotlin.jvm.internal.C19960B;
import kotlin.jvm.internal.C19981l;
import p018Ai.C0140a;
import p018Ai.C0141b;
import p106Ei.InterfaceC1133b0;
import p149Gj.C1708A;
import p149Gj.C1732w;
import p195J3.C2446B;
import p210Ji.C2930b;
import p210Ji.C2934f;
import p210Ji.C2935g;
import p476Wi.AbstractC7492f.a;
import p515Yi.C7996a;
import p515Yi.C7997b;
import p515Yi.C7998c;
import p515Yi.C8001f;
import p515Yi.C8003h;
import p515Yi.C8008m;
import p515Yi.C8011p;
import p515Yi.C8013r;
import p515Yi.C8015t;
import p552aj.C8551b;
import p552aj.C8554e;
import p552aj.C8556g;
import p552aj.InterfaceC8552c;
import p583cj.AbstractC10370d;
import p583cj.C10368b;
import p583cj.C10371e;
import p583cj.C10374h;
import p626ej.AbstractC18320h;
import p626ej.C18318f;
import p679hi.InterfaceC18961a;
import p754lj.C20408b;
import p838qj.AbstractC22837H;
import p838qj.EnumC22847c;
import p838qj.InterfaceC22851g;
import tj.C23360c;

/* JADX INFO: renamed from: Wi.f */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public abstract class AbstractC7492f<A, S extends a<? extends A>> implements InterfaceC22851g<A> {

    /* JADX INFO: renamed from: a */
    public final C2935g f25430a;

    /* JADX INFO: renamed from: Wi.f$a */
    /* JADX INFO: compiled from: MusicApp */
    public static abstract class a<A> {
    }

    /* JADX INFO: renamed from: Wi.f$b */
    /* JADX INFO: compiled from: MusicApp */
    public static final class b {
        /* JADX WARN: Code duplicated, block: B:50:0x00c7  */
        /* JADX WARN: Code duplicated, block: B:52:0x00cb  */
        /* JADX WARN: Code duplicated, block: B:56:0x00da  */
        /* JADX WARN: Code duplicated, block: B:59:? A[RETURN, SYNTHETIC] */
        /* JADX INFO: renamed from: a */
        public static InterfaceC7507u m9931a(AbstractC22837H container, boolean z10, boolean z11, Boolean bool, boolean z12, C2935g c2935g, C10371e jvmMetadataVersion) {
            C7502p c7502p;
            InterfaceC7507u interfaceC7507u;
            AbstractC22837H.a aVar;
            C19981l.m26525g(container, "container");
            C19981l.m26525g(jvmMetadataVersion, "jvmMetadataVersion");
            InterfaceC1133b0 interfaceC1133b0 = container.f76108c;
            if (z10) {
                if (bool == null) {
                    throw new IllegalStateException(("isConst should not be null for property (container=" + container + ')').toString());
                }
                if (container instanceof AbstractC22837H.a) {
                    AbstractC22837H.a aVar2 = (AbstractC22837H.a) container;
                    if (aVar2.f76112g == C7997b.c.INTERFACE) {
                        return C7506t.m9957a(c2935g, aVar2.f76111f.m24162d(C18167f.m24182o("DefaultImpls")), jvmMetadataVersion);
                    }
                }
                if (bool.booleanValue() && (container instanceof AbstractC22837H.b)) {
                    C7502p c7502p2 = interfaceC1133b0 instanceof C7502p ? (C7502p) interfaceC1133b0 : null;
                    C20408b c20408b = c7502p2 != null ? c7502p2.f25471c : null;
                    if (c20408b != null) {
                        String strM26900d = c20408b.m26900d();
                        C19981l.m26524f(strM26900d, "getInternalName(...)");
                        C18164c c18164c = new C18164c(C1732w.m2971C(strM26900d, '/', '.'));
                        return C7506t.m9957a(c2935g, new C18163b(c18164c.m24169b(), c18164c.f58406a.m24177f()), jvmMetadataVersion);
                    }
                }
            }
            if (z11 && (container instanceof AbstractC22837H.a)) {
                AbstractC22837H.a aVar3 = (AbstractC22837H.a) container;
                if (aVar3.f76112g == C7997b.c.COMPANION_OBJECT && (aVar = aVar3.f76110e) != null) {
                    C7997b.c cVar = C7997b.c.CLASS;
                    C7997b.c cVar2 = aVar.f76112g;
                    if (cVar2 == cVar || cVar2 == C7997b.c.ENUM_CLASS || (z12 && (cVar2 == C7997b.c.INTERFACE || cVar2 == C7997b.c.ANNOTATION_CLASS))) {
                        InterfaceC1133b0 interfaceC1133b1 = aVar.f76108c;
                        C7509w c7509w = interfaceC1133b1 instanceof C7509w ? (C7509w) interfaceC1133b1 : null;
                        if (c7509w != null) {
                            return c7509w.f25488b;
                        }
                    } else if (container instanceof AbstractC22837H.b) {
                        C19981l.m26523e(interfaceC1133b0, "null cannot be cast to non-null type org.jetbrains.kotlin.load.kotlin.JvmPackagePartSource");
                        c7502p = (C7502p) interfaceC1133b0;
                        interfaceC7507u = c7502p.f25472d;
                        if (interfaceC7507u == null) {
                            return C7506t.m9957a(c2935g, c7502p.m9954b(), jvmMetadataVersion);
                        }
                        return interfaceC7507u;
                    }
                } else if (container instanceof AbstractC22837H.b) {
                    C19981l.m26523e(interfaceC1133b0, "null cannot be cast to non-null type org.jetbrains.kotlin.load.kotlin.JvmPackagePartSource");
                    c7502p = (C7502p) interfaceC1133b0;
                    interfaceC7507u = c7502p.f25472d;
                    if (interfaceC7507u == null) {
                        return C7506t.m9957a(c2935g, c7502p.m9954b(), jvmMetadataVersion);
                    }
                    return interfaceC7507u;
                }
            } else if ((container instanceof AbstractC22837H.b) && (interfaceC1133b0 instanceof C7502p)) {
                C19981l.m26523e(interfaceC1133b0, "null cannot be cast to non-null type org.jetbrains.kotlin.load.kotlin.JvmPackagePartSource");
                c7502p = (C7502p) interfaceC1133b0;
                interfaceC7507u = c7502p.f25472d;
                if (interfaceC7507u == null) {
                    return C7506t.m9957a(c2935g, c7502p.m9954b(), jvmMetadataVersion);
                }
                return interfaceC7507u;
            }
            return null;
        }
    }

    /* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
    /* JADX WARN: Unknown enum class pattern. Please report as an issue! */
    /* JADX INFO: renamed from: Wi.f$c */
    /* JADX INFO: compiled from: MusicApp */
    public static final class c {
        private static final /* synthetic */ InterfaceC18961a $ENTRIES;
        private static final /* synthetic */ c[] $VALUES;
        public static final c BACKING_FIELD;
        public static final c DELEGATE_FIELD;
        public static final c PROPERTY;

        static {
            c cVar = new c("PROPERTY", 0);
            PROPERTY = cVar;
            c cVar2 = new c("BACKING_FIELD", 1);
            BACKING_FIELD = cVar2;
            c cVar3 = new c("DELEGATE_FIELD", 2);
            DELEGATE_FIELD = cVar3;
            c[] cVarArr = {cVar, cVar2, cVar3};
            $VALUES = cVarArr;
            $ENTRIES = C17167h0.m21477e(cVarArr);
        }

        public c() {
            throw null;
        }

        public static c valueOf(String str) {
            return (c) Enum.valueOf(c.class, str);
        }

        public static c[] values() {
            return (c[]) $VALUES.clone();
        }
    }

    /* JADX INFO: renamed from: Wi.f$d */
    /* JADX INFO: compiled from: MusicApp */
    public /* synthetic */ class d {

        /* JADX INFO: renamed from: a */
        public static final /* synthetic */ int[] f25431a;

        static {
            int[] iArr = new int[EnumC22847c.values().length];
            try {
                iArr[EnumC22847c.PROPERTY_GETTER.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                iArr[EnumC22847c.PROPERTY_SETTER.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                iArr[EnumC22847c.PROPERTY.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            f25431a = iArr;
        }
    }

    public AbstractC7492f(C2935g c2935g) {
        this.f25430a = c2935g;
    }

    /* JADX INFO: renamed from: m */
    public static /* synthetic */ List m9915m(AbstractC7492f abstractC7492f, AbstractC22837H abstractC22837H, C7510x c7510x, Boolean bool, boolean z10, int i10) {
        boolean z11 = (i10 & 4) == 0;
        if ((i10 & 16) != 0) {
            bool = null;
        }
        return abstractC7492f.m9926l(abstractC22837H, c7510x, z11, false, bool, (i10 & 32) != 0 ? false : z10);
    }

    /* JADX INFO: renamed from: n */
    public static C7510x m9916n(AbstractC18320h.d proto, InterfaceC8552c nameResolver, C8556g c8556g, EnumC22847c kind, boolean z10) {
        C19981l.m26525g(proto, "proto");
        C19981l.m26525g(nameResolver, "nameResolver");
        C19981l.m26525g(kind, "kind");
        if (proto instanceof C7998c) {
            C18318f c18318f = C10374h.f37944a;
            AbstractC10370d.b bVarM14861a = C10374h.m14861a((C7998c) proto, nameResolver, c8556g);
            if (bVarM14861a != null) {
                return C7510x.a.m9960a(bVarM14861a);
            }
        } else if (proto instanceof C8003h) {
            C18318f c18318f2 = C10374h.f37944a;
            AbstractC10370d.b bVarM14863c = C10374h.m14863c((C8003h) proto, nameResolver, c8556g);
            if (bVarM14863c != null) {
                return C7510x.a.m9960a(bVarM14863c);
            }
        } else if (proto instanceof C8008m) {
            AbstractC18320h.f<C8008m, C10088a.c> propertySignature = C10088a.f36825d;
            C19981l.m26524f(propertySignature, "propertySignature");
            C10088a.c cVar = (C10088a.c) C8554e.m11045a(proto, propertySignature);
            if (cVar != null) {
                int i10 = d.f25431a[kind.ordinal()];
                if (i10 != 1) {
                    if (i10 == 2) {
                        if ((cVar.f36861b & 8) != 8) {
                            return null;
                        }
                        C10088a.b bVar = cVar.f36865f;
                        C19981l.m26524f(bVar, "getSetter(...)");
                        return new C7510x(nameResolver.mo11043c(bVar.f36851c).concat(nameResolver.mo11043c(bVar.f36852d)));
                    }
                    if (i10 == 3) {
                        return C7494h.m9932a((C8008m) proto, nameResolver, c8556g, true, true, z10);
                    }
                } else if ((cVar.f36861b & 4) == 4) {
                    C10088a.b bVar2 = cVar.f36864e;
                    C19981l.m26524f(bVar2, "getGetter(...)");
                    return new C7510x(nameResolver.mo11043c(bVar2.f36851c).concat(nameResolver.mo11043c(bVar2.f36852d)));
                }
            }
        }
        return null;
    }

    @Override // p838qj.InterfaceC22851g
    /* JADX INFO: renamed from: a */
    public final ArrayList mo9917a(AbstractC22837H.a container) {
        C19981l.m26525g(container, "container");
        InterfaceC1133b0 interfaceC1133b0 = container.f76108c;
        C7509w c7509w = interfaceC1133b0 instanceof C7509w ? (C7509w) interfaceC1133b0 : null;
        InterfaceC7507u interfaceC7507u = c7509w != null ? c7509w.f25488b : null;
        if (interfaceC7507u != null) {
            ArrayList arrayList = new ArrayList(1);
            interfaceC7507u.mo4765a(new C7493g(this, arrayList));
            return arrayList;
        }
        throw new IllegalStateException(("Class for loading annotations is not found: " + container.f76111f.m24160a()).toString());
    }

    @Override // p838qj.InterfaceC22851g
    /* JADX INFO: renamed from: b */
    public final List<A> mo9918b(AbstractC22837H abstractC22837H, C8008m proto) {
        C19981l.m26525g(proto, "proto");
        return m9930r(abstractC22837H, proto, c.BACKING_FIELD);
    }

    @Override // p838qj.InterfaceC22851g
    /* JADX INFO: renamed from: c */
    public final List<A> mo9919c(AbstractC22837H abstractC22837H, C8008m proto) {
        C19981l.m26525g(proto, "proto");
        return m9930r(abstractC22837H, proto, c.DELEGATE_FIELD);
    }

    @Override // p838qj.InterfaceC22851g
    /* JADX INFO: renamed from: d */
    public final List mo9920d(AbstractC22837H abstractC22837H, AbstractC18320h.d proto, EnumC22847c kind) {
        C19981l.m26525g(proto, "proto");
        C19981l.m26525g(kind, "kind");
        if (kind == EnumC22847c.PROPERTY) {
            return m9930r(abstractC22837H, (C8008m) proto, c.PROPERTY);
        }
        C7510x c7510xM9916n = m9916n(proto, abstractC22837H.f76106a, abstractC22837H.f76107b, kind, false);
        return c7510xM9916n == null ? C10085x.f36819a : m9915m(this, abstractC22837H, c7510xM9916n, null, false, 60);
    }

    @Override // p838qj.InterfaceC22851g
    /* JADX INFO: renamed from: f */
    public final ArrayList mo9921f(C8011p proto, InterfaceC8552c nameResolver) {
        C19981l.m26525g(proto, "proto");
        C19981l.m26525g(nameResolver, "nameResolver");
        Object objM24422f = proto.m24422f(C10088a.f36827f);
        C19981l.m26524f(objM24422f, "getExtension(...)");
        Iterable<C7996a> iterable = (Iterable) objM24422f;
        ArrayList arrayList = new ArrayList(C10077p.m14397A(iterable, 10));
        for (C7996a c7996a : iterable) {
            C19981l.m26522d(c7996a);
            arrayList.add(((C7496j) this).f25439e.m29158a(c7996a, nameResolver));
        }
        return arrayList;
    }

    @Override // p838qj.InterfaceC22851g
    /* JADX INFO: renamed from: h */
    public final List mo9922h(AbstractC22837H abstractC22837H, AbstractC18320h.d proto, EnumC22847c kind) {
        C19981l.m26525g(proto, "proto");
        C19981l.m26525g(kind, "kind");
        C7510x c7510xM9916n = m9916n(proto, abstractC22837H.f76106a, abstractC22837H.f76107b, kind, false);
        return c7510xM9916n != null ? m9915m(this, abstractC22837H, new C7510x(C2446B.m3847a(new StringBuilder(), c7510xM9916n.f25489a, "@0")), null, false, 60) : C10085x.f36819a;
    }

    @Override // p838qj.InterfaceC22851g
    /* JADX INFO: renamed from: i */
    public final List<A> mo9923i(AbstractC22837H container, C8001f c8001f) {
        C19981l.m26525g(container, "container");
        String strMo11043c = container.f76106a.mo11043c(c8001f.f27506d);
        String desc = C10368b.m14858b(((AbstractC22837H.a) container).f76111f.m24161b());
        C19981l.m26525g(desc, "desc");
        return m9915m(this, container, new C7510x(strMo11043c + '#' + desc), null, false, 60);
    }

    /* JADX WARN: Code duplicated, block: B:11:0x002a  */
    @Override // p838qj.InterfaceC22851g
    /* JADX INFO: renamed from: j */
    public final List mo9924j(AbstractC22837H abstractC22837H, AbstractC18320h.d callableProto, EnumC22847c kind, int i10, C8015t c8015t) {
        C19981l.m26525g(callableProto, "callableProto");
        C19981l.m26525g(kind, "kind");
        int i11 = 0;
        C7510x c7510xM9916n = m9916n(callableProto, abstractC22837H.f76106a, abstractC22837H.f76107b, kind, false);
        if (c7510xM9916n == null) {
            return C10085x.f36819a;
        }
        if (callableProto instanceof C8003h) {
            int i12 = ((C8003h) callableProto).f27542c;
            if ((i12 & 32) == 32 || (i12 & 64) == 64) {
                i11 = 1;
            }
        } else if (callableProto instanceof C8008m) {
            int i13 = ((C8008m) callableProto).f27610c;
            if ((i13 & 32) == 32 || (i13 & 64) == 64) {
                i11 = 1;
            }
        } else {
            if (!(callableProto instanceof C7998c)) {
                throw new UnsupportedOperationException("Unsupported message: " + callableProto.getClass());
            }
            AbstractC22837H.a aVar = (AbstractC22837H.a) abstractC22837H;
            if (aVar.f76112g == C7997b.c.ENUM_CLASS) {
                i11 = 2;
            } else if (aVar.f76113h) {
                i11 = 1;
            }
        }
        return m9915m(this, abstractC22837H, new C7510x(c7510xM9916n.f25489a + '@' + (i10 + i11)), null, false, 60);
    }

    @Override // p838qj.InterfaceC22851g
    /* JADX INFO: renamed from: k */
    public final ArrayList mo9925k(C8013r proto, InterfaceC8552c nameResolver) {
        C19981l.m26525g(proto, "proto");
        C19981l.m26525g(nameResolver, "nameResolver");
        Object objM24422f = proto.m24422f(C10088a.f36829h);
        C19981l.m26524f(objM24422f, "getExtension(...)");
        Iterable<C7996a> iterable = (Iterable) objM24422f;
        ArrayList arrayList = new ArrayList(C10077p.m14397A(iterable, 10));
        for (C7996a c7996a : iterable) {
            C19981l.m26522d(c7996a);
            arrayList.add(((C7496j) this).f25439e.m29158a(c7996a, nameResolver));
        }
        return arrayList;
    }

    /* JADX WARN: Code duplicated, block: B:12:0x0029  */
    /* JADX INFO: renamed from: l */
    public final List<A> m9926l(AbstractC22837H abstractC22837H, C7510x c7510x, boolean z10, boolean z11, Boolean bool, boolean z12) {
        List<A> list;
        InterfaceC7507u interfaceC7507uM9931a = b.m9931a(abstractC22837H, z10, z11, bool, z12, this.f25430a, ((C7496j) this).f25440f);
        if (interfaceC7507uM9931a == null) {
            if (abstractC22837H instanceof AbstractC22837H.a) {
                InterfaceC1133b0 interfaceC1133b0 = ((AbstractC22837H.a) abstractC22837H).f76108c;
                C7509w c7509w = interfaceC1133b0 instanceof C7509w ? (C7509w) interfaceC1133b0 : null;
                if (c7509w != null) {
                    interfaceC7507uM9931a = c7509w.f25488b;
                } else {
                    interfaceC7507uM9931a = null;
                }
            } else {
                interfaceC7507uM9931a = null;
            }
        }
        return (interfaceC7507uM9931a == null || (list = (List) ((C7495i) ((C23360c.k) ((AbstractC7491e) this).f25429b).invoke(interfaceC7507uM9931a)).f25434a.get(c7510x)) == null) ? C10085x.f36819a : list;
    }

    /* JADX INFO: renamed from: o */
    public final boolean m9927o(C18163b c18163b) {
        if (c18163b.m24163e() == null || !C19981l.m26521c(c18163b.m24164f().m24185e(), "Container")) {
            return false;
        }
        InterfaceC7507u interfaceC7507uM9957a = C7506t.m9957a(this.f25430a, c18163b, ((C7496j) this).f25440f);
        if (interfaceC7507uM9957a == null) {
            return false;
        }
        LinkedHashSet linkedHashSet = C0141b.f466a;
        C19960B c19960b = new C19960B();
        ((C2934f) interfaceC7507uM9957a).mo4765a(new C0140a(c19960b));
        return c19960b.f64583a;
    }

    /* JADX INFO: renamed from: p */
    public abstract C7497k mo9928p(C18163b c18163b, InterfaceC1133b0 interfaceC1133b0, List list);

    /* JADX INFO: renamed from: q */
    public final C7497k m9929q(C18163b c18163b, C2930b c2930b, List result) {
        C19981l.m26525g(result, "result");
        if (C0141b.f466a.contains(c18163b)) {
            return null;
        }
        return mo9928p(c18163b, c2930b, result);
    }

    /* JADX INFO: renamed from: r */
    public final List<A> m9930r(AbstractC22837H abstractC22837H, C8008m c8008m, c cVar) {
        Boolean boolM11037c = C8551b.f29551B.m11037c(c8008m.f27611d);
        boolean zM14864d = C10374h.m14864d(c8008m);
        c cVar2 = c.PROPERTY;
        C10085x c10085x = C10085x.f36819a;
        C8556g c8556g = abstractC22837H.f76107b;
        InterfaceC8552c interfaceC8552c = abstractC22837H.f76106a;
        if (cVar == cVar2) {
            C7510x c7510xM9932a = C7494h.m9932a(c8008m, interfaceC8552c, c8556g, (40 & 8) == 0, (40 & 16) == 0, true);
            if (c7510xM9932a != null) {
                return m9915m(this, abstractC22837H, c7510xM9932a, boolM11037c, zM14864d, 8);
            }
        } else {
            C7510x c7510xM9932a2 = C7494h.m9932a(c8008m, interfaceC8552c, c8556g, (40 & 8) == 0, (40 & 16) == 0, true);
            if (c7510xM9932a2 != null) {
                if (C1708A.m2849F(c7510xM9932a2.f25489a, "$delegate", false) == (cVar == c.DELEGATE_FIELD)) {
                    return m9926l(abstractC22837H, c7510xM9932a2, true, true, boolM11037c, zM14864d);
                }
            }
        }
        return c10085x;
    }
}
