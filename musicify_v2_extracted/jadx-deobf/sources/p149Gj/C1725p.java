package p149Gj;

import bi.C10083v;
import com.google.android.gms.internal.measurement.C16991I4;
import com.google.android.gms.internal.measurement.C17013L5;
import com.google.android.gms.internal.measurement.InterfaceC17012L4;
import com.google.android.gms.internal.measurement.InterfaceC17041P5;
import com.google.android.gms.internal.measurement.InterfaceC17108Z3;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.concurrent.ConcurrentHashMap;
import java.util.regex.Matcher;
import kotlin.jvm.internal.C19965G;
import kotlin.jvm.internal.C19981l;
import p019Aj.C0143B;
import p019Aj.C0162q;
import p035Bd.C0354c;
import p106Ei.EnumC1140f;
import p106Ei.InterfaceC1138e;
import p106Ei.InterfaceC1144h;
import p127Fi.InterfaceC1441g;
import p170I.C2118i1;
import p170I.C2131n;
import p170I.C2134o;
import p292Nj.C4063L0;
import p371Re.InterfaceC5193Q;
import p903uj.AbstractC23559U;
import p903uj.C23561W;
import p903uj.C23579h;
import p903uj.C23581i;
import p980yi.C25467e0;
import p980yi.C25473h0;
import vi.InterfaceC23815d;
import vi.InterfaceC23816e;
import vi.InterfaceC23823l;
import vi.InterfaceC23827p;
import vi.InterfaceC23828q;

/* JADX INFO: renamed from: Gj.p */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public class C1725p implements InterfaceC5193Q, InterfaceC17108Z3 {

    /* JADX INFO: renamed from: a */
    public final /* synthetic */ int f5616a;

    public /* synthetic */ C1725p(int i10) {
        this.f5616a = i10;
    }

    /* JADX INFO: renamed from: b */
    public static C2131n m2942b(float f10, float f11, int i10) {
        if ((i10 & 2) != 0) {
            f11 = 0.0f;
        }
        return new C2131n(C2118i1.f6833a, Float.valueOf(f10), new C2134o(f11), Long.MIN_VALUE, Long.MIN_VALUE, false);
    }

    /* JADX INFO: renamed from: c */
    public static C4063L0 m2943c() {
        return new C4063L0(null);
    }

    /* JADX INFO: renamed from: d */
    public static final C1720k m2944d(Matcher matcher, int i10, CharSequence charSequence) {
        if (matcher.find(i10)) {
            return new C1720k(matcher, charSequence);
        }
        return null;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX INFO: renamed from: e */
    public static C2131n m2945e(C2131n c2131n, float f10, float f11, int i10) {
        if ((i10 & 1) != 0) {
            f10 = ((Number) c2131n.f6868b.getValue()).floatValue();
        }
        if ((i10 & 2) != 0) {
            f11 = ((C2134o) c2131n.f6869c).f6875a;
        }
        return new C2131n(c2131n.f6867a, Float.valueOf(f10), new C2134o(f11), c2131n.f6870d, c2131n.f6871e, c2131n.f6872f);
    }

    /* JADX INFO: renamed from: f */
    public static final InterfaceC23815d m2946f(InterfaceC23816e interfaceC23816e) {
        Object obj;
        if (interfaceC23816e instanceof InterfaceC23815d) {
            return (InterfaceC23815d) interfaceC23816e;
        }
        if (!(interfaceC23816e instanceof InterfaceC23828q)) {
            throw new C25473h0("Cannot calculate JVM erasure for type: " + interfaceC23816e);
        }
        List<InterfaceC23827p> upperBounds = ((InterfaceC23828q) interfaceC23816e).getUpperBounds();
        Iterator<T> it = upperBounds.iterator();
        while (true) {
            obj = null;
            if (!it.hasNext()) {
                break;
            }
            Object next = it.next();
            InterfaceC23827p interfaceC23827p = (InterfaceC23827p) next;
            C19981l.m26523e(interfaceC23827p, "null cannot be cast to non-null type kotlin.reflect.jvm.internal.KTypeImpl");
            InterfaceC1144h interfaceC1144hMo1235d = ((C25467e0) interfaceC23827p).f87629a.mo25157n0().mo1235d();
            InterfaceC1138e interfaceC1138e = interfaceC1144hMo1235d instanceof InterfaceC1138e ? (InterfaceC1138e) interfaceC1144hMo1235d : null;
            if (interfaceC1138e != null && interfaceC1138e.getKind() != EnumC1140f.INTERFACE && interfaceC1138e.getKind() != EnumC1140f.ANNOTATION_CLASS) {
                obj = next;
                break;
            }
        }
        InterfaceC23827p interfaceC23827p2 = (InterfaceC23827p) obj;
        if (interfaceC23827p2 == null) {
            interfaceC23827p2 = (InterfaceC23827p) C10083v.m14448d0(upperBounds);
        }
        return interfaceC23827p2 != null ? m2947g(interfaceC23827p2) : C19965G.f64588a.mo26494b(Object.class);
    }

    /* JADX INFO: renamed from: g */
    public static final InterfaceC23815d m2947g(InterfaceC23827p interfaceC23827p) {
        C19981l.m26525g(interfaceC23827p, "<this>");
        InterfaceC23816e interfaceC23816eMo30179a = interfaceC23827p.mo30179a();
        if (interfaceC23816eMo30179a != null) {
            return m2946f(interfaceC23816eMo30179a);
        }
        throw new C25473h0("Cannot calculate JVM erasure for type: " + interfaceC23827p);
    }

    /* JADX WARN: Code duplicated, block: B:18:0x005e  */
    /* JADX WARN: Type inference fix 'apply assigned field type' failed
    java.lang.UnsupportedOperationException: ArgType.getObject(), call class: class jadx.core.dex.instructions.args.ArgType$PrimitiveArg
    	at jadx.core.dex.instructions.args.ArgType.getObject(ArgType.java:596)
    	at jadx.core.dex.attributes.nodes.ClassTypeVarsAttr.getTypeVarsMapFor(ClassTypeVarsAttr.java:35)
    	at jadx.core.dex.nodes.utils.TypeUtils.replaceClassGenerics(TypeUtils.java:177)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.insertExplicitUseCast(FixTypesVisitor.java:397)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.tryFieldTypeWithNewCasts(FixTypesVisitor.java:359)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.applyFieldType(FixTypesVisitor.java:309)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.visit(FixTypesVisitor.java:94)
     */
    /* JADX INFO: renamed from: h */
    public static final C23561W m2948h(C23561W c23561w, InterfaceC1441g interfaceC1441g) {
        C23561W c23561wM29897j;
        C19981l.m26525g(c23561w, "<this>");
        if (C23581i.m29926a(c23561w) == interfaceC1441g) {
            return c23561w;
        }
        InterfaceC23823l<Object> property = C23581i.f78811a[0];
        C0162q c0162q = C23581i.f78812b;
        c0162q.getClass();
        C19981l.m26525g(property, "property");
        C23579h c23579h = (C23579h) c23561w.mo331d().get(c0162q.f478a);
        if (c23579h != null) {
            if (c23561w.isEmpty()) {
                c23561wM29897j = c23561w;
            } else {
                Iterable iterable = c23561w.f483a;
                ArrayList arrayList = new ArrayList();
                for (Object obj : iterable) {
                    if (!C19981l.m26521c((AbstractC23559U) obj, c23579h)) {
                        arrayList.add(obj);
                    }
                }
                if (arrayList.size() == c23561w.f483a.mo332d()) {
                    c23561wM29897j = c23561w;
                } else {
                    C23561W.f78775b.getClass();
                    c23561wM29897j = C23561W.a.m29897j(arrayList);
                }
            }
            if (c23561wM29897j != null) {
                c23561w = c23561wM29897j;
            }
        }
        if (interfaceC1441g.iterator().hasNext() || !interfaceC1441g.isEmpty()) {
            C23579h c23579h2 = new C23579h(interfaceC1441g);
            InterfaceC23815d<? extends C23579h> interfaceC23815dMo29894b = c23579h2.mo29894b();
            C23561W.a aVar = C23561W.f78775b;
            aVar.getClass();
            String strMo26514h = interfaceC23815dMo29894b.mo26514h();
            C19981l.m26522d(strMo26514h);
            if (c23561w.f483a.get(aVar.m29898k((ConcurrentHashMap) aVar.f471a, strMo26514h, new C0143B(aVar, 0))) == null) {
                return c23561w.isEmpty() ? new C23561W(C0354c.m568l(c23579h2)) : C23561W.a.m29897j(C10083v.m14466v0(c23579h2, C10083v.m14426M0(c23561w)));
            }
        }
        return c23561w;
    }

    /* JADX INFO: renamed from: i */
    public static final C23561W m2949i(InterfaceC1441g interfaceC1441g) {
        C19981l.m26525g(interfaceC1441g, "<this>");
        if (interfaceC1441g.isEmpty()) {
            C23561W.f78775b.getClass();
            return C23561W.f78776c;
        }
        C23561W.a aVar = C23561W.f78775b;
        List listM568l = C0354c.m568l(new C23579h(interfaceC1441g));
        aVar.getClass();
        return C23561W.a.m29897j(listM568l);
    }

    /* JADX INFO: renamed from: j */
    public static String m2950j(byte[] bArr) {
        StringBuilder sb2 = new StringBuilder(bArr.length);
        for (byte b10 : bArr) {
            if (b10 == 34) {
                sb2.append("\\\"");
            } else if (b10 == 39) {
                sb2.append("\\'");
            } else if (b10 != 92) {
                switch (b10) {
                    case 7:
                        sb2.append("\\a");
                        break;
                    case 8:
                        sb2.append("\\b");
                        break;
                    case 9:
                        sb2.append("\\t");
                        break;
                    case 10:
                        sb2.append("\\n");
                        break;
                    case 11:
                        sb2.append("\\v");
                        break;
                    case 12:
                        sb2.append("\\f");
                        break;
                    case 13:
                        sb2.append("\\r");
                        break;
                    default:
                        if (b10 < 32 || b10 > 126) {
                            sb2.append('\\');
                            sb2.append((char) (((b10 >>> 6) & 3) + 48));
                            sb2.append((char) (((b10 >>> 3) & 7) + 48));
                            sb2.append((char) ((b10 & 7) + 48));
                        } else {
                            sb2.append((char) b10);
                        }
                        break;
                }
            } else {
                sb2.append("\\\\");
            }
        }
        return sb2.toString();
    }

    @Override // p371Re.InterfaceC5193Q
    /* JADX INFO: renamed from: a */
    public Object mo500a() {
        switch (this.f5616a) {
            case 3:
                return Boolean.valueOf(((InterfaceC17041P5) C17013L5.f54994b.get()).mo21019g());
            default:
                return Long.valueOf(((InterfaceC17012L4) C16991I4.f54898b.get()).mo20941o());
        }
    }
}
