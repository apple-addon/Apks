package Gj;

import Ei.EnumC1073f;
import Ei.InterfaceC1072e;
import Ei.InterfaceC1075h;
import I.C1253n;
import I.C1255o;
import I.i1;
import Nj.L0;
import Re.Q;
import com.google.android.gms.internal.measurement.I4;
import com.google.android.gms.internal.measurement.L4;
import com.google.android.gms.internal.measurement.L5;
import com.google.android.gms.internal.measurement.P5;
import com.google.android.gms.internal.measurement.Z3;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.concurrent.ConcurrentHashMap;
import java.util.regex.Matcher;
import kotlin.jvm.internal.G;
import p426uj.C6316h;
import p426uj.C6317i;
import p426uj.U;
import p426uj.W;
import p503yi.e0;
import p503yi.h0;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public class p implements Q, Z3 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f5570a;

    public /* synthetic */ p(int i10) {
        this.f5570a = i10;
    }

    public static C1253n b(float f10, float f11, int i10) {
        if ((i10 & 2) != 0) {
            f11 = 0.0f;
        }
        return new C1253n(i1.f6768a, Float.valueOf(f10), new C1255o(f11), Long.MIN_VALUE, Long.MIN_VALUE, false);
    }

    public static L0 c() {
        return new L0(null);
    }

    public static final k d(Matcher matcher, int i10, CharSequence charSequence) {
        if (matcher.find(i10)) {
            return new k(matcher, charSequence);
        }
        return null;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static C1253n e(C1253n c1253n, float f10, float f11, int i10) {
        if ((i10 & 1) != 0) {
            f10 = ((Number) c1253n.f6803b.getValue()).floatValue();
        }
        if ((i10 & 2) != 0) {
            f11 = ((C1255o) c1253n.f6804c).f6810a;
        }
        return new C1253n(c1253n.f6802a, Float.valueOf(f10), new C1255o(f11), c1253n.f6805d, c1253n.f6806e, c1253n.f6807f);
    }

    public static final p445vi.d f(p445vi.e eVar) {
        Object obj;
        if (eVar instanceof p445vi.d) {
            return (p445vi.d) eVar;
        }
        if (!(eVar instanceof p445vi.q)) {
            throw new h0("Cannot calculate JVM erasure for type: " + eVar);
        }
        List<p445vi.p> upperBounds = ((p445vi.q) eVar).getUpperBounds();
        Iterator<T> it = upperBounds.iterator();
        while (true) {
            obj = null;
            if (!it.hasNext()) {
                break;
            }
            Object next = it.next();
            p445vi.p pVar = (p445vi.p) next;
            kotlin.jvm.internal.l.e(pVar, "null cannot be cast to non-null type kotlin.reflect.jvm.internal.KTypeImpl");
            InterfaceC1075h interfaceC1075hD = ((e0) pVar).f85726a.n0().d();
            InterfaceC1072e interfaceC1072e = interfaceC1075hD instanceof InterfaceC1072e ? (InterfaceC1072e) interfaceC1075hD : null;
            if (interfaceC1072e != null && interfaceC1072e.getKind() != EnumC1073f.INTERFACE && interfaceC1072e.getKind() != EnumC1073f.ANNOTATION_CLASS) {
                obj = next;
                break;
            }
        }
        p445vi.p pVar2 = (p445vi.p) obj;
        if (pVar2 == null) {
            pVar2 = (p445vi.p) p042bi.v.d0(upperBounds);
        }
        return pVar2 != null ? g(pVar2) : G.f62970a.b(Object.class);
    }

    public static final p445vi.d g(p445vi.p pVar) {
        kotlin.jvm.internal.l.g(pVar, "<this>");
        p445vi.e eVarA = pVar.a();
        if (eVarA != null) {
            return f(eVarA);
        }
        throw new h0("Cannot calculate JVM erasure for type: " + pVar);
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
    public static final W h(W w, Fi.g gVar) {
        W wJ;
        kotlin.jvm.internal.l.g(w, "<this>");
        if (C6317i.a(w) == gVar) {
            return w;
        }
        p445vi.l<Object> property = C6317i.f77055a[0];
        Aj.q qVar = C6317i.f77056b;
        qVar.getClass();
        kotlin.jvm.internal.l.g(property, "property");
        C6316h c6316h = (C6316h) w.d().get(qVar.f506a);
        if (c6316h != null) {
            if (w.isEmpty()) {
                wJ = w;
            } else {
                Iterable iterable = w.f511a;
                ArrayList arrayList = new ArrayList();
                for (Object obj : iterable) {
                    if (!kotlin.jvm.internal.l.c((U) obj, c6316h)) {
                        arrayList.add(obj);
                    }
                }
                if (arrayList.size() == w.f511a.d()) {
                    wJ = w;
                } else {
                    W.f77019b.getClass();
                    wJ = W.a.j(arrayList);
                }
            }
            if (wJ != null) {
                w = wJ;
            }
        }
        if (gVar.iterator().hasNext() || !gVar.isEmpty()) {
            C6316h c6316h2 = new C6316h(gVar);
            p445vi.d<? extends C6316h> dVarB = c6316h2.b();
            W.a aVar = W.f77019b;
            aVar.getClass();
            String strH = dVarB.h();
            kotlin.jvm.internal.l.d(strH);
            if (w.f511a.get(aVar.k((ConcurrentHashMap) aVar.f499a, strH, new Aj.B(aVar, 0))) == null) {
                return w.isEmpty() ? new W(Bd.c.l(c6316h2)) : W.a.j(p042bi.v.v0(c6316h2, p042bi.v.M0(w)));
            }
        }
        return w;
    }

    public static final W i(Fi.g gVar) {
        kotlin.jvm.internal.l.g(gVar, "<this>");
        if (gVar.isEmpty()) {
            W.f77019b.getClass();
            return W.f77020c;
        }
        W.a aVar = W.f77019b;
        List listL = Bd.c.l(new C6316h(gVar));
        aVar.getClass();
        return W.a.j(listL);
    }

    public static String j(byte[] bArr) {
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

    @Override // Re.Q
    public Object a() {
        switch (this.f5570a) {
            case 3:
                return Boolean.valueOf(((P5) L5.f53551b.get()).g());
            default:
                return Long.valueOf(((L4) I4.f53457b.get()).o());
        }
    }
}
