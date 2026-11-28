package p130fj;

import Ei.InterfaceC1072e;
import Ei.InterfaceC1075h;
import Ei.InterfaceC1078k;
import Ei.g0;
import java.util.ArrayList;
import kotlin.jvm.internal.l;
import p042bi.I;
import p087dj.d;
import p087dj.f;
import p151gj.h;

/* JADX INFO: renamed from: fj.b, reason: case insensitive filesystem */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public interface InterfaceC4953b {

    /* JADX INFO: renamed from: fj.b$a */
    /* JADX INFO: compiled from: MusicApp */
    public static final class a implements InterfaceC4953b {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public static final a f58175a = new a();

        @Override // p130fj.InterfaceC4953b
        public final String a(InterfaceC1075h interfaceC1075h, q qVar) {
            if (interfaceC1075h instanceof g0) {
                f name = ((g0) interfaceC1075h).getName();
                l.f(name, "getName(...)");
                return qVar.P(name, false);
            }
            d dVarG = h.g(interfaceC1075h);
            l.f(dVarG, "getFqName(...)");
            return qVar.H(dVarG);
        }
    }

    /* JADX INFO: renamed from: fj.b$b, reason: collision with other inner class name */
    /* JADX INFO: compiled from: MusicApp */
    public static final class C0686b implements InterfaceC4953b {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public static final C0686b f58176a = new C0686b();

        /* JADX WARN: Multi-variable type inference failed */
        /* JADX WARN: Type inference failed for: r1v0, types: [Ei.h] */
        /* JADX WARN: Type inference failed for: r1v1, types: [Ei.k] */
        /* JADX WARN: Type inference failed for: r1v2, types: [Ei.k] */
        @Override // p130fj.InterfaceC4953b
        public final String a(InterfaceC1075h interfaceC1075h, q qVar) {
            if (interfaceC1075h instanceof g0) {
                f name = ((g0) interfaceC1075h).getName();
                l.f(name, "getName(...)");
                return qVar.P(name, false);
            }
            ArrayList arrayList = new ArrayList();
            do {
                arrayList.add(interfaceC1075h.getName());
                interfaceC1075h = interfaceC1075h.d();
            } while (interfaceC1075h instanceof InterfaceC1072e);
            return Bj.a.l(new I(arrayList));
        }
    }

    /* JADX INFO: renamed from: fj.b$c */
    /* JADX INFO: compiled from: MusicApp */
    public static final class c implements InterfaceC4953b {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public static final c f58177a = new c();

        public static String b(InterfaceC1075h interfaceC1075h) {
            String strL;
            f name = interfaceC1075h.getName();
            l.f(name, "getName(...)");
            String strK = Bj.a.k(name);
            if (!(interfaceC1075h instanceof g0)) {
                InterfaceC1078k interfaceC1078kD = interfaceC1075h.d();
                l.f(interfaceC1078kD, "getContainingDeclaration(...)");
                if (interfaceC1078kD instanceof InterfaceC1072e) {
                    strL = b((InterfaceC1075h) interfaceC1078kD);
                } else if (interfaceC1078kD instanceof Ei.I) {
                    d dVar = ((Ei.I) interfaceC1078kD).c().f56897a;
                    l.g(dVar, "<this>");
                    strL = Bj.a.l(d.e(dVar));
                } else {
                    strL = null;
                }
                if (strL != null && !strL.equals("")) {
                    return strL + '.' + strK;
                }
            }
            return strK;
        }

        @Override // p130fj.InterfaceC4953b
        public final String a(InterfaceC1075h interfaceC1075h, q qVar) {
            return b(interfaceC1075h);
        }
    }

    String a(InterfaceC1075h interfaceC1075h, q qVar);
}
