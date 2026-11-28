package p980yi;

import bj.C10088a;
import dj.C18167f;
import dj.C18168g;
import java.lang.reflect.Field;
import java.lang.reflect.Method;
import kotlin.jvm.internal.C19981l;
import p066D0.C0744n;
import p106Ei.C1162q;
import p106Ei.InterfaceC1113I;
import p106Ei.InterfaceC1124U;
import p106Ei.InterfaceC1150k;
import p149Gj.C1708A;
import p231Ki.C3361f;
import p291Ni.C4002A;
import p476Wi.C7502p;
import p515Yi.C7997b;
import p515Yi.C8008m;
import p552aj.C8554e;
import p552aj.C8556g;
import p552aj.InterfaceC8552c;
import p583cj.AbstractC10370d;
import p583cj.C10374h;
import p626ej.AbstractC18320h;
import sj.C23219j;
import sj.C23230u;

/* JADX INFO: renamed from: yi.l */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public abstract class AbstractC25480l {

    /* JADX INFO: renamed from: yi.l$a */
    /* JADX INFO: compiled from: MusicApp */
    public static final class a extends AbstractC25480l {

        /* JADX INFO: renamed from: a */
        public final Field f87658a;

        public a(Field field) {
            C19981l.m26525g(field, "field");
            this.f87658a = field;
        }

        @Override // p980yi.AbstractC25480l
        /* JADX INFO: renamed from: a */
        public final String mo31611a() {
            StringBuilder sb2 = new StringBuilder();
            Field field = this.f87658a;
            String name = field.getName();
            C19981l.m26524f(name, "getName(...)");
            sb2.append(C4002A.m6084a(name));
            sb2.append("()");
            Class<?> type = field.getType();
            C19981l.m26524f(type, "getType(...)");
            sb2.append(C3361f.m5236b(type));
            return sb2.toString();
        }
    }

    /* JADX INFO: renamed from: yi.l$b */
    /* JADX INFO: compiled from: MusicApp */
    public static final class b extends AbstractC25480l {

        /* JADX INFO: renamed from: a */
        public final Method f87659a;

        /* JADX INFO: renamed from: b */
        public final Method f87660b;

        public b(Method getterMethod, Method method) {
            C19981l.m26525g(getterMethod, "getterMethod");
            this.f87659a = getterMethod;
            this.f87660b = method;
        }

        @Override // p980yi.AbstractC25480l
        /* JADX INFO: renamed from: a */
        public final String mo31611a() {
            return C0744n.m1351b(this.f87659a);
        }
    }

    /* JADX INFO: renamed from: yi.l$c */
    /* JADX INFO: compiled from: MusicApp */
    public static final class c extends AbstractC25480l {

        /* JADX INFO: renamed from: a */
        public final InterfaceC1124U f87661a;

        /* JADX INFO: renamed from: b */
        public final C8008m f87662b;

        /* JADX INFO: renamed from: c */
        public final C10088a.c f87663c;

        /* JADX INFO: renamed from: d */
        public final InterfaceC8552c f87664d;

        /* JADX INFO: renamed from: e */
        public final C8556g f87665e;

        /* JADX INFO: renamed from: f */
        public final String f87666f;

        public c(InterfaceC1124U interfaceC1124U, C8008m proto, C10088a.c cVar, InterfaceC8552c nameResolver, C8556g typeTable) {
            String string;
            C7502p c7502p;
            String string2;
            C19981l.m26525g(proto, "proto");
            C19981l.m26525g(nameResolver, "nameResolver");
            C19981l.m26525g(typeTable, "typeTable");
            this.f87661a = interfaceC1124U;
            this.f87662b = proto;
            this.f87663c = cVar;
            this.f87664d = nameResolver;
            this.f87665e = typeTable;
            if ((cVar.f36861b & 4) == 4) {
                string2 = nameResolver.mo11043c(cVar.f36864e.f36851c).concat(nameResolver.mo11043c(cVar.f36864e.f36852d));
            } else {
                AbstractC10370d.a aVarM14862b = C10374h.m14862b(proto, nameResolver, typeTable, true);
                if (aVarM14862b == null) {
                    throw new C25473h0("No field signature for property: " + interfaceC1124U);
                }
                StringBuilder sb2 = new StringBuilder();
                sb2.append(C4002A.m6084a(aVarM14862b.f37932a));
                InterfaceC1150k interfaceC1150kMo1223d = interfaceC1124U.mo1223d();
                C19981l.m26524f(interfaceC1150kMo1223d, "getContainingDeclaration(...)");
                if (C19981l.m26521c(interfaceC1124U.getVisibility(), C1162q.f3463d) && (interfaceC1150kMo1223d instanceof C23219j)) {
                    AbstractC18320h.f<C7997b, Integer> classModuleName = C10088a.f36830i;
                    C19981l.m26524f(classModuleName, "classModuleName");
                    Integer num = (Integer) C8554e.m11045a(((C23219j) interfaceC1150kMo1223d).f77467e, classModuleName);
                    string = "$".concat(C18168g.f58416a.m2939f(num != null ? nameResolver.mo11043c(num.intValue()) : "main", "_"));
                } else if (!C19981l.m26521c(interfaceC1124U.getVisibility(), C1162q.f3460a) || !(interfaceC1150kMo1223d instanceof InterfaceC1113I) || (c7502p = ((C23230u) interfaceC1124U).f77519g0) == null || c7502p.f25471c == null) {
                    string = "";
                } else {
                    StringBuilder sb3 = new StringBuilder("$");
                    String strM26900d = c7502p.f25470b.m26900d();
                    C19981l.m26524f(strM26900d, "getInternalName(...)");
                    sb3.append(C18167f.m24182o(C1708A.m2875f0('/', strM26900d, strM26900d)).m24185e());
                    string = sb3.toString();
                }
                sb2.append(string);
                sb2.append("()");
                sb2.append(aVarM14862b.f37933b);
                string2 = sb2.toString();
            }
            this.f87666f = string2;
        }

        @Override // p980yi.AbstractC25480l
        /* JADX INFO: renamed from: a */
        public final String mo31611a() {
            return this.f87666f;
        }
    }

    /* JADX INFO: renamed from: yi.l$d */
    /* JADX INFO: compiled from: MusicApp */
    public static final class d extends AbstractC25480l {

        /* JADX INFO: renamed from: a */
        public final AbstractC25476j.e f87667a;

        /* JADX INFO: renamed from: b */
        public final AbstractC25476j.e f87668b;

        public d(AbstractC25476j.e eVar, AbstractC25476j.e eVar2) {
            this.f87667a = eVar;
            this.f87668b = eVar2;
        }

        @Override // p980yi.AbstractC25480l
        /* JADX INFO: renamed from: a */
        public final String mo31611a() {
            return this.f87667a.f87651b;
        }
    }

    /* JADX INFO: renamed from: a */
    public abstract String mo31611a();
}
