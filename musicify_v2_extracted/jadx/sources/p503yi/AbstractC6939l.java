package p503yi;

import D0.n;
import Ei.C1084q;
import Ei.I;
import Ei.InterfaceC1078k;
import Ei.U;
import Ki.C1633f;
import Ni.A;
import Wi.p;
import Yi.m;
import java.lang.reflect.Field;
import java.lang.reflect.Method;
import kotlin.jvm.internal.l;
import p021aj.e;
import p021aj.g;
import p065cj.h;
import p087dj.f;
import p388sj.j;
import p388sj.u;

/* JADX INFO: renamed from: yi.l, reason: case insensitive filesystem */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public abstract class AbstractC6939l {

    /* JADX INFO: renamed from: yi.l$a */
    /* JADX INFO: compiled from: MusicApp */
    public static final class a extends AbstractC6939l {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final Field f85755a;

        public a(Field field) {
            l.g(field, "field");
            this.f85755a = field;
        }

        @Override // p503yi.AbstractC6939l
        public final String a() {
            StringBuilder sb2 = new StringBuilder();
            Field field = this.f85755a;
            String name = field.getName();
            l.f(name, "getName(...)");
            sb2.append(A.a(name));
            sb2.append("()");
            Class<?> type = field.getType();
            l.f(type, "getType(...)");
            sb2.append(C1633f.b(type));
            return sb2.toString();
        }
    }

    /* JADX INFO: renamed from: yi.l$b */
    /* JADX INFO: compiled from: MusicApp */
    public static final class b extends AbstractC6939l {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final Method f85756a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public final Method f85757b;

        public b(Method getterMethod, Method method) {
            l.g(getterMethod, "getterMethod");
            this.f85756a = getterMethod;
            this.f85757b = method;
        }

        @Override // p503yi.AbstractC6939l
        public final String a() {
            return n.b(this.f85756a);
        }
    }

    /* JADX INFO: renamed from: yi.l$c */
    /* JADX INFO: compiled from: MusicApp */
    public static final class c extends AbstractC6939l {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final U f85758a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public final m f85759b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public final bj.a.c f85760c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        public final p021aj.c f85761d;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        public final g f85762e;

        /* JADX INFO: renamed from: f, reason: collision with root package name */
        public final String f85763f;

        public c(U u9, m proto, bj.a.c cVar, p021aj.c nameResolver, g typeTable) {
            String string;
            p pVar;
            String string2;
            l.g(proto, "proto");
            l.g(nameResolver, "nameResolver");
            l.g(typeTable, "typeTable");
            this.f85758a = u9;
            this.f85759b = proto;
            this.f85760c = cVar;
            this.f85761d = nameResolver;
            this.f85762e = typeTable;
            if ((cVar.f36298b & 4) == 4) {
                string2 = nameResolver.c(cVar.f36301e.f36289c).concat(nameResolver.c(cVar.f36301e.f36290d));
            } else {
                cj.d.a aVarB = h.b(proto, nameResolver, typeTable, true);
                if (aVarB == null) {
                    throw new h0("No field signature for property: " + u9);
                }
                StringBuilder sb2 = new StringBuilder();
                sb2.append(A.a(aVarB.f37349a));
                InterfaceC1078k interfaceC1078kD = u9.d();
                l.f(interfaceC1078kD, "getContainingDeclaration(...)");
                if (l.c(u9.getVisibility(), C1084q.f3455d) && (interfaceC1078kD instanceof j)) {
                    ej.h.f<Yi.b, Integer> classModuleName = p043bj.a.f36269i;
                    l.f(classModuleName, "classModuleName");
                    Integer num = (Integer) e.a(((j) interfaceC1078kD).f75733e, classModuleName);
                    string = "$".concat(p087dj.g.f56907a.f(num != null ? nameResolver.c(num.intValue()) : "main", "_"));
                } else if (!l.c(u9.getVisibility(), C1084q.f3452a) || !(interfaceC1078kD instanceof I) || (pVar = ((u) u9).f75784g0) == null || pVar.f25134c == null) {
                    string = "";
                } else {
                    StringBuilder sb3 = new StringBuilder("$");
                    String strD = pVar.f25133b.d();
                    l.f(strD, "getInternalName(...)");
                    sb3.append(f.o(Gj.A.f0('/', strD, strD)).e());
                    string = sb3.toString();
                }
                sb2.append(string);
                sb2.append("()");
                sb2.append(aVarB.f37350b);
                string2 = sb2.toString();
            }
            this.f85763f = string2;
        }

        @Override // p503yi.AbstractC6939l
        public final String a() {
            return this.f85763f;
        }
    }

    /* JADX INFO: renamed from: yi.l$d */
    /* JADX INFO: compiled from: MusicApp */
    public static final class d extends AbstractC6939l {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final AbstractC6937j.e f85764a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public final AbstractC6937j.e f85765b;

        public d(AbstractC6937j.e eVar, AbstractC6937j.e eVar2) {
            this.f85764a = eVar;
            this.f85765b = eVar2;
        }

        @Override // p503yi.AbstractC6939l
        public final String a() {
            return this.f85764a.f85748b;
        }
    }

    public abstract String a();
}
