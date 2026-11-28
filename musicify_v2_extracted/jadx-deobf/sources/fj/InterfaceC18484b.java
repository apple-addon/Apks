package fj;

import bi.C10057I;
import dj.C18165d;
import dj.C18167f;
import java.util.ArrayList;
import kotlin.jvm.internal.C19981l;
import p041Bj.C0433a;
import p106Ei.InterfaceC1113I;
import p106Ei.InterfaceC1138e;
import p106Ei.InterfaceC1143g0;
import p106Ei.InterfaceC1144h;
import p106Ei.InterfaceC1150k;
import p659gj.C18789h;

/* JADX INFO: renamed from: fj.b */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public interface InterfaceC18484b {

    /* JADX INFO: renamed from: fj.b$a */
    /* JADX INFO: compiled from: MusicApp */
    public static final class a implements InterfaceC18484b {

        /* JADX INFO: renamed from: a */
        public static final a f59723a = new a();

        @Override // fj.InterfaceC18484b
        /* JADX INFO: renamed from: a */
        public final String mo24630a(InterfaceC1144h interfaceC1144h, C18499q c18499q) {
            if (interfaceC1144h instanceof InterfaceC1143g0) {
                C18167f name = ((InterfaceC1143g0) interfaceC1144h).getName();
                C19981l.m26524f(name, "getName(...)");
                return c18499q.m24657P(name, false);
            }
            C18165d c18165dM24931g = C18789h.m24931g(interfaceC1144h);
            C19981l.m26524f(c18165dM24931g, "getFqName(...)");
            return c18499q.m24649H(c18165dM24931g);
        }
    }

    /* JADX INFO: renamed from: fj.b$b */
    /* JADX INFO: compiled from: MusicApp */
    public static final class b implements InterfaceC18484b {

        /* JADX INFO: renamed from: a */
        public static final b f59724a = new b();

        /* JADX WARN: Multi-variable type inference failed */
        /* JADX WARN: Type inference failed for: r1v0, types: [Ei.h] */
        /* JADX WARN: Type inference failed for: r1v1, types: [Ei.k] */
        /* JADX WARN: Type inference failed for: r1v2, types: [Ei.k] */
        @Override // fj.InterfaceC18484b
        /* JADX INFO: renamed from: a */
        public final String mo24630a(InterfaceC1144h interfaceC1144h, C18499q c18499q) {
            if (interfaceC1144h instanceof InterfaceC1143g0) {
                C18167f name = ((InterfaceC1143g0) interfaceC1144h).getName();
                C19981l.m26524f(name, "getName(...)");
                return c18499q.m24657P(name, false);
            }
            ArrayList arrayList = new ArrayList();
            do {
                arrayList.add(interfaceC1144h.getName());
                interfaceC1144h = interfaceC1144h.mo1223d();
            } while (interfaceC1144h instanceof InterfaceC1138e);
            return C0433a.m816l(new C10057I(arrayList));
        }
    }

    /* JADX INFO: renamed from: fj.b$c */
    /* JADX INFO: compiled from: MusicApp */
    public static final class c implements InterfaceC18484b {

        /* JADX INFO: renamed from: a */
        public static final c f59725a = new c();

        /* JADX INFO: renamed from: b */
        public static String m24631b(InterfaceC1144h interfaceC1144h) {
            String strM816l;
            C18167f name = interfaceC1144h.getName();
            C19981l.m26524f(name, "getName(...)");
            String strM815k = C0433a.m815k(name);
            if (!(interfaceC1144h instanceof InterfaceC1143g0)) {
                InterfaceC1150k interfaceC1150kMo1223d = interfaceC1144h.mo1223d();
                C19981l.m26524f(interfaceC1150kMo1223d, "getContainingDeclaration(...)");
                if (interfaceC1150kMo1223d instanceof InterfaceC1138e) {
                    strM816l = m24631b((InterfaceC1144h) interfaceC1150kMo1223d);
                } else if (interfaceC1150kMo1223d instanceof InterfaceC1113I) {
                    C18165d c18165d = ((InterfaceC1113I) interfaceC1150kMo1223d).mo1823c().f58406a;
                    C19981l.m26525g(c18165d, "<this>");
                    strM816l = C0433a.m816l(C18165d.m24172e(c18165d));
                } else {
                    strM816l = null;
                }
                if (strM816l != null && !strM816l.equals("")) {
                    return strM816l + '.' + strM815k;
                }
            }
            return strM815k;
        }

        @Override // fj.InterfaceC18484b
        /* JADX INFO: renamed from: a */
        public final String mo24630a(InterfaceC1144h interfaceC1144h, C18499q c18499q) {
            return m24631b(interfaceC1144h);
        }
    }

    /* JADX INFO: renamed from: a */
    String mo24630a(InterfaceC1144h interfaceC1144h, C18499q c18499q);
}
