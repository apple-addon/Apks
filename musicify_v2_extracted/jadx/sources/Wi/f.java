package Wi;

import Ei.b0;
import Wi.f.a;
import com.google.android.gms.internal.measurement.C4609h0;
import java.util.ArrayList;
import java.util.LinkedHashSet;
import java.util.List;
import p348qj.EnumC6240c;
import p348qj.H;
import p348qj.InterfaceC6244g;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public abstract class f<A, S extends a<? extends A>> implements InterfaceC6244g<A> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final Ji.g f25093a;

    /* JADX INFO: compiled from: MusicApp */
    public static abstract class a<A> {
    }

    /* JADX INFO: compiled from: MusicApp */
    public static final class b {
        /* JADX WARN: Code duplicated, block: B:50:0x00c7  */
        /* JADX WARN: Code duplicated, block: B:52:0x00cb  */
        /* JADX WARN: Code duplicated, block: B:56:0x00da  */
        /* JADX WARN: Code duplicated, block: B:59:? A[RETURN, SYNTHETIC] */
        public static u a(H container, boolean z10, boolean z11, Boolean bool, boolean z12, Ji.g gVar, p065cj.e jvmMetadataVersion) {
            p pVar;
            u uVar;
            H.a aVar;
            kotlin.jvm.internal.l.g(container, "container");
            kotlin.jvm.internal.l.g(jvmMetadataVersion, "jvmMetadataVersion");
            b0 b0Var = container.f74394c;
            if (z10) {
                if (bool == null) {
                    throw new IllegalStateException(("isConst should not be null for property (container=" + container + ')').toString());
                }
                if (container instanceof H.a) {
                    H.a aVar2 = (H.a) container;
                    if (aVar2.f74398g == Yi.b.c.INTERFACE) {
                        return t.a(gVar, aVar2.f74397f.d(p087dj.f.o("DefaultImpls")), jvmMetadataVersion);
                    }
                }
                if (bool.booleanValue() && (container instanceof H.b)) {
                    p pVar2 = b0Var instanceof p ? (p) b0Var : null;
                    p249lj.b bVar = pVar2 != null ? pVar2.f25134c : null;
                    if (bVar != null) {
                        String strD = bVar.d();
                        kotlin.jvm.internal.l.f(strD, "getInternalName(...)");
                        p087dj.c cVar = new p087dj.c(Gj.w.C(strD, '/', '.'));
                        return t.a(gVar, new p087dj.b(cVar.b(), cVar.f56897a.f()), jvmMetadataVersion);
                    }
                }
            }
            if (z11 && (container instanceof H.a)) {
                H.a aVar3 = (H.a) container;
                if (aVar3.f74398g == Yi.b.c.COMPANION_OBJECT && (aVar = aVar3.f74396e) != null) {
                    Yi.b.c cVar2 = Yi.b.c.CLASS;
                    Yi.b.c cVar3 = aVar.f74398g;
                    if (cVar3 == cVar2 || cVar3 == Yi.b.c.ENUM_CLASS || (z12 && (cVar3 == Yi.b.c.INTERFACE || cVar3 == Yi.b.c.ANNOTATION_CLASS))) {
                        b0 b0Var2 = aVar.f74394c;
                        w wVar = b0Var2 instanceof w ? (w) b0Var2 : null;
                        if (wVar != null) {
                            return wVar.f25151b;
                        }
                    } else if (container instanceof H.b) {
                        kotlin.jvm.internal.l.e(b0Var, "null cannot be cast to non-null type org.jetbrains.kotlin.load.kotlin.JvmPackagePartSource");
                        pVar = (p) b0Var;
                        uVar = pVar.f25135d;
                        if (uVar == null) {
                            return t.a(gVar, pVar.b(), jvmMetadataVersion);
                        }
                        return uVar;
                    }
                } else if (container instanceof H.b) {
                    kotlin.jvm.internal.l.e(b0Var, "null cannot be cast to non-null type org.jetbrains.kotlin.load.kotlin.JvmPackagePartSource");
                    pVar = (p) b0Var;
                    uVar = pVar.f25135d;
                    if (uVar == null) {
                        return t.a(gVar, pVar.b(), jvmMetadataVersion);
                    }
                    return uVar;
                }
            } else if ((container instanceof H.b) && (b0Var instanceof p)) {
                kotlin.jvm.internal.l.e(b0Var, "null cannot be cast to non-null type org.jetbrains.kotlin.load.kotlin.JvmPackagePartSource");
                pVar = (p) b0Var;
                uVar = pVar.f25135d;
                if (uVar == null) {
                    return t.a(gVar, pVar.b(), jvmMetadataVersion);
                }
                return uVar;
            }
            return null;
        }
    }

    /* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
    /* JADX WARN: Unknown enum class pattern. Please report as an issue! */
    /* JADX INFO: compiled from: MusicApp */
    public static final class c {
        private static final /* synthetic */ p169hi.a $ENTRIES;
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
            $ENTRIES = C4609h0.e(cVarArr);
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

    /* JADX INFO: compiled from: MusicApp */
    public /* synthetic */ class d {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public static final /* synthetic */ int[] f25094a;

        static {
            int[] iArr = new int[EnumC6240c.values().length];
            try {
                iArr[EnumC6240c.PROPERTY_GETTER.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                iArr[EnumC6240c.PROPERTY_SETTER.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                iArr[EnumC6240c.PROPERTY.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            f25094a = iArr;
        }
    }

    public f(Ji.g gVar) {
        this.f25093a = gVar;
    }

    public static /* synthetic */ List m(f fVar, H h3, x xVar, Boolean bool, boolean z10, int i10) {
        boolean z11 = (i10 & 4) == 0;
        if ((i10 & 16) != 0) {
            bool = null;
        }
        return fVar.l(h3, xVar, z11, false, bool, (i10 & 32) != 0 ? false : z10);
    }

    public static x n(ej.h.d proto, p021aj.c nameResolver, p021aj.g gVar, EnumC6240c kind, boolean z10) {
        kotlin.jvm.internal.l.g(proto, "proto");
        kotlin.jvm.internal.l.g(nameResolver, "nameResolver");
        kotlin.jvm.internal.l.g(kind, "kind");
        if (proto instanceof Yi.c) {
            p109ej.f fVar = p065cj.h.f37361a;
            cj.d.b bVarA = p065cj.h.a((Yi.c) proto, nameResolver, gVar);
            if (bVarA != null) {
                return x.a.a(bVarA);
            }
        } else if (proto instanceof Yi.h) {
            p109ej.f fVar2 = p065cj.h.f37361a;
            cj.d.b bVarC = p065cj.h.c((Yi.h) proto, nameResolver, gVar);
            if (bVarC != null) {
                return x.a.a(bVarC);
            }
        } else if (proto instanceof Yi.m) {
            ej.h.f<Yi.m, bj.a.c> propertySignature = p043bj.a.f36264d;
            kotlin.jvm.internal.l.f(propertySignature, "propertySignature");
            bj.a.c cVar = (bj.a.c) p021aj.e.a(proto, propertySignature);
            if (cVar != null) {
                int i10 = d.f25094a[kind.ordinal()];
                if (i10 != 1) {
                    if (i10 == 2) {
                        if ((cVar.f36298b & 8) != 8) {
                            return null;
                        }
                        bj.a.b bVar = cVar.f36302f;
                        kotlin.jvm.internal.l.f(bVar, "getSetter(...)");
                        return new x(nameResolver.c(bVar.f36289c).concat(nameResolver.c(bVar.f36290d)));
                    }
                    if (i10 == 3) {
                        return h.a((Yi.m) proto, nameResolver, gVar, true, true, z10);
                    }
                } else if ((cVar.f36298b & 4) == 4) {
                    bj.a.b bVar2 = cVar.f36301e;
                    kotlin.jvm.internal.l.f(bVar2, "getGetter(...)");
                    return new x(nameResolver.c(bVar2.f36289c).concat(nameResolver.c(bVar2.f36290d)));
                }
            }
        }
        return null;
    }

    @Override // p348qj.InterfaceC6244g
    public final ArrayList a(H.a container) {
        kotlin.jvm.internal.l.g(container, "container");
        b0 b0Var = container.f74394c;
        w wVar = b0Var instanceof w ? (w) b0Var : null;
        u uVar = wVar != null ? wVar.f25151b : null;
        if (uVar != null) {
            ArrayList arrayList = new ArrayList(1);
            uVar.a(new g(this, arrayList));
            return arrayList;
        }
        throw new IllegalStateException(("Class for loading annotations is not found: " + container.f74397f.a()).toString());
    }

    @Override // p348qj.InterfaceC6244g
    public final List<A> b(H h3, Yi.m proto) {
        kotlin.jvm.internal.l.g(proto, "proto");
        return r(h3, proto, c.BACKING_FIELD);
    }

    @Override // p348qj.InterfaceC6244g
    public final List<A> c(H h3, Yi.m proto) {
        kotlin.jvm.internal.l.g(proto, "proto");
        return r(h3, proto, c.DELEGATE_FIELD);
    }

    @Override // p348qj.InterfaceC6244g
    public final List d(H h3, ej.h.d proto, EnumC6240c kind) {
        kotlin.jvm.internal.l.g(proto, "proto");
        kotlin.jvm.internal.l.g(kind, "kind");
        if (kind == EnumC6240c.PROPERTY) {
            return r(h3, (Yi.m) proto, c.PROPERTY);
        }
        x xVarN = n(proto, h3.f74392a, h3.f74393b, kind, false);
        return xVarN == null ? p042bi.x.f36258a : m(this, h3, xVarN, null, false, 60);
    }

    @Override // p348qj.InterfaceC6244g
    public final ArrayList f(Yi.p proto, p021aj.c nameResolver) {
        kotlin.jvm.internal.l.g(proto, "proto");
        kotlin.jvm.internal.l.g(nameResolver, "nameResolver");
        Object objF = proto.f(p043bj.a.f36266f);
        kotlin.jvm.internal.l.f(objF, "getExtension(...)");
        Iterable<Yi.a> iterable = (Iterable) objF;
        ArrayList arrayList = new ArrayList(p042bi.p.A(iterable, 10));
        for (Yi.a aVar : iterable) {
            kotlin.jvm.internal.l.d(aVar);
            arrayList.add(((j) this).f25102e.a(aVar, nameResolver));
        }
        return arrayList;
    }

    @Override // p348qj.InterfaceC6244g
    public final List h(H h3, ej.h.d proto, EnumC6240c kind) {
        kotlin.jvm.internal.l.g(proto, "proto");
        kotlin.jvm.internal.l.g(kind, "kind");
        x xVarN = n(proto, h3.f74392a, h3.f74393b, kind, false);
        return xVarN != null ? m(this, h3, new x(J3.B.a(new StringBuilder(), xVarN.f25152a, "@0")), null, false, 60) : p042bi.x.f36258a;
    }

    @Override // p348qj.InterfaceC6244g
    public final List<A> i(H container, Yi.f fVar) {
        kotlin.jvm.internal.l.g(container, "container");
        String strC = container.f74392a.c(fVar.f27135d);
        String desc = p065cj.b.b(((H.a) container).f74397f.b());
        kotlin.jvm.internal.l.g(desc, "desc");
        return m(this, container, new x(strC + '#' + desc), null, false, 60);
    }

    /* JADX WARN: Code duplicated, block: B:11:0x002a  */
    @Override // p348qj.InterfaceC6244g
    public final List j(H h3, ej.h.d callableProto, EnumC6240c kind, int i10, Yi.t tVar) {
        kotlin.jvm.internal.l.g(callableProto, "callableProto");
        kotlin.jvm.internal.l.g(kind, "kind");
        int i11 = 0;
        x xVarN = n(callableProto, h3.f74392a, h3.f74393b, kind, false);
        if (xVarN == null) {
            return p042bi.x.f36258a;
        }
        if (callableProto instanceof Yi.h) {
            int i12 = ((Yi.h) callableProto).f27170c;
            if ((i12 & 32) == 32 || (i12 & 64) == 64) {
                i11 = 1;
            }
        } else if (callableProto instanceof Yi.m) {
            int i13 = ((Yi.m) callableProto).f27234c;
            if ((i13 & 32) == 32 || (i13 & 64) == 64) {
                i11 = 1;
            }
        } else {
            if (!(callableProto instanceof Yi.c)) {
                throw new UnsupportedOperationException("Unsupported message: " + callableProto.getClass());
            }
            H.a aVar = (H.a) h3;
            if (aVar.f74398g == Yi.b.c.ENUM_CLASS) {
                i11 = 2;
            } else if (aVar.f74399h) {
                i11 = 1;
            }
        }
        return m(this, h3, new x(xVarN.f25152a + '@' + (i10 + i11)), null, false, 60);
    }

    @Override // p348qj.InterfaceC6244g
    public final ArrayList k(Yi.r proto, p021aj.c nameResolver) {
        kotlin.jvm.internal.l.g(proto, "proto");
        kotlin.jvm.internal.l.g(nameResolver, "nameResolver");
        Object objF = proto.f(p043bj.a.f36268h);
        kotlin.jvm.internal.l.f(objF, "getExtension(...)");
        Iterable<Yi.a> iterable = (Iterable) objF;
        ArrayList arrayList = new ArrayList(p042bi.p.A(iterable, 10));
        for (Yi.a aVar : iterable) {
            kotlin.jvm.internal.l.d(aVar);
            arrayList.add(((j) this).f25102e.a(aVar, nameResolver));
        }
        return arrayList;
    }

    /* JADX WARN: Code duplicated, block: B:12:0x0029  */
    public final List<A> l(H h3, x xVar, boolean z10, boolean z11, Boolean bool, boolean z12) {
        List<A> list;
        u uVarA = b.a(h3, z10, z11, bool, z12, this.f25093a, ((j) this).f25103f);
        if (uVarA == null) {
            if (h3 instanceof H.a) {
                b0 b0Var = ((H.a) h3).f74394c;
                w wVar = b0Var instanceof w ? (w) b0Var : null;
                if (wVar != null) {
                    uVarA = wVar.f25151b;
                } else {
                    uVarA = null;
                }
            } else {
                uVarA = null;
            }
        }
        return (uVarA == null || (list = (List) ((i) ((tj.c.k) ((e) this).f25092b).invoke(uVarA)).f25097a.get(xVar)) == null) ? p042bi.x.f36258a : list;
    }

    public final boolean o(p087dj.b bVar) {
        if (bVar.e() == null || !kotlin.jvm.internal.l.c(bVar.f().e(), "Container")) {
            return false;
        }
        u uVarA = t.a(this.f25093a, bVar, ((j) this).f25103f);
        if (uVarA == null) {
            return false;
        }
        LinkedHashSet linkedHashSet = Ai.b.f494a;
        kotlin.jvm.internal.B b10 = new kotlin.jvm.internal.B();
        ((Ji.f) uVarA).a(new Ai.a(b10));
        return b10.f62965a;
    }

    public abstract k p(p087dj.b bVar, b0 b0Var, List list);

    public final k q(p087dj.b bVar, Ji.b bVar2, List result) {
        kotlin.jvm.internal.l.g(result, "result");
        if (Ai.b.f494a.contains(bVar)) {
            return null;
        }
        return p(bVar, bVar2, result);
    }

    public final List<A> r(H h3, Yi.m mVar, c cVar) {
        Boolean boolC = p021aj.b.f29137B.c(mVar.f27235d);
        boolean zD = p065cj.h.d(mVar);
        c cVar2 = c.PROPERTY;
        p042bi.x xVar = p042bi.x.f36258a;
        p021aj.g gVar = h3.f74393b;
        p021aj.c cVar3 = h3.f74392a;
        if (cVar == cVar2) {
            x xVarA = h.a(mVar, cVar3, gVar, (40 & 8) == 0, (40 & 16) == 0, true);
            if (xVarA != null) {
                return m(this, h3, xVarA, boolC, zD, 8);
            }
        } else {
            x xVarA2 = h.a(mVar, cVar3, gVar, (40 & 8) == 0, (40 & 16) == 0, true);
            if (xVarA2 != null) {
                if (Gj.A.F(xVarA2.f25152a, "$delegate", false) == (cVar == c.DELEGATE_FIELD)) {
                    return l(h3, xVarA2, true, true, boolC, zD);
                }
            }
        }
        return xVar;
    }
}
