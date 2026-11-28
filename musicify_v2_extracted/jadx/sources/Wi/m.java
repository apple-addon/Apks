package Wi;

import Ei.I;
import java.util.Set;
import kotlin.Pair;
import p348qj.C6245h;
import p348qj.C6249l;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public final class m {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public static final Set<Xi.a.EnumC0281a> f25125b = G.b.m(Xi.a.EnumC0281a.CLASS);

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public static final Set<Xi.a.EnumC0281a> f25126c = p042bi.n.q0(new Xi.a.EnumC0281a[]{Xi.a.EnumC0281a.FILE_FACADE, Xi.a.EnumC0281a.MULTIFILE_CLASS_PART});

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public static final p065cj.e f25127d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public static final p065cj.e f25128e;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public C6249l f25129a;

    static {
        new p065cj.e(new int[]{1, 1, 2}, false);
        f25127d = new p065cj.e(new int[]{1, 1, 11}, false);
        f25128e = new p065cj.e(new int[]{1, 1, 13}, false);
    }

    /* JADX WARN: Code duplicated, block: B:10:0x0024  */
    public final p388sj.t a(I descriptor, u kotlinClass) {
        Pair<p065cj.f, Yi.k> pairH;
        kotlin.jvm.internal.l.g(descriptor, "descriptor");
        kotlin.jvm.internal.l.g(kotlinClass, "kotlinClass");
        Xi.a aVarB = kotlinClass.b();
        String[] strArr = aVarB.f26435c;
        if (strArr == null) {
            strArr = aVarB.f26436d;
        }
        if (strArr != null) {
            if (!f25126c.contains(aVarB.f26433a)) {
                strArr = null;
            }
        } else {
            strArr = null;
        }
        if (strArr != null) {
            String[] strArr2 = kotlinClass.b().f26437e;
            try {
                if (strArr2 != null) {
                    try {
                        pairH = p065cj.h.h(strArr, strArr2);
                        if (pairH != null) {
                            p065cj.f fVarComponent1 = pairH.component1();
                            Yi.k kVarComponent2 = pairH.component2();
                            d(kotlinClass);
                            e(kotlinClass);
                            p pVar = new p(kotlinClass, kVarComponent2, fVarComponent1, b(kotlinClass));
                            return new p388sj.t(descriptor, kVarComponent2, fVarComponent1, kotlinClass.b().f26434b, pVar, c(), "scope for " + pVar + " in " + descriptor, l.f25124a);
                        }
                    } catch (p109ej.j e10) {
                        throw new IllegalStateException("Could not read data from " + kotlinClass.getLocation(), e10);
                    }
                }
            } catch (Throwable th2) {
                c().f74443c.getClass();
                if (kotlinClass.b().f26434b.b(Bf.d.d(c().f74443c))) {
                    throw th2;
                }
                pairH = null;
            }
        }
        return null;
    }

    public final p388sj.n b(u uVar) {
        c().f74443c.getClass();
        int i10 = uVar.b().f26439g;
        return ((i10 & 16) == 0 || (i10 & 32) != 0) ? p388sj.n.STABLE : p388sj.n.UNSTABLE;
    }

    public final C6249l c() {
        C6249l c6249l = this.f25129a;
        if (c6249l != null) {
            return c6249l;
        }
        kotlin.jvm.internal.l.m("components");
        throw null;
    }

    public final p348qj.t<p065cj.e> d(u uVar) {
        c().f74443c.getClass();
        if (uVar.b().f26434b.b(Bf.d.d(c().f74443c))) {
            return null;
        }
        p065cj.e eVar = uVar.b().f26434b;
        p065cj.e eVar2 = p065cj.e.f37353g;
        p065cj.e eVarD = Bf.d.d(c().f74443c);
        p065cj.e eVarD2 = Bf.d.d(c().f74443c);
        p065cj.e eVar3 = uVar.b().f26434b;
        eVarD2.getClass();
        p065cj.e eVar4 = eVar3.f37355f ? eVar2 : p065cj.e.f37354h;
        eVar4.getClass();
        int i10 = eVarD2.f29132b;
        int i11 = eVar4.f29132b;
        if (i11 <= i10 && (i11 < i10 || eVar4.f29133c <= eVarD2.f29133c)) {
            eVar4 = eVarD2;
        }
        return new p348qj.t<>(eVar, eVar2, eVarD, eVar4, uVar.getLocation(), uVar.e());
    }

    public final boolean e(u uVar) {
        c().f74443c.getClass();
        c().f74443c.getClass();
        return (uVar.b().f26439g & 2) != 0 && uVar.b().f26434b.equals(f25127d);
    }

    /* JADX WARN: Code duplicated, block: B:10:0x001a  */
    public final C6245h f(u uVar) {
        Pair<p065cj.f, Yi.b> pairF;
        Xi.a aVarB = uVar.b();
        String[] strArr = aVarB.f26435c;
        if (strArr == null) {
            strArr = aVarB.f26436d;
        }
        if (strArr != null) {
            if (!f25125b.contains(aVarB.f26433a)) {
                strArr = null;
            }
        } else {
            strArr = null;
        }
        if (strArr != null) {
            String[] strArr2 = uVar.b().f26437e;
            try {
                if (strArr2 != null) {
                    try {
                        pairF = p065cj.h.f(strArr, strArr2);
                        if (pairF != null) {
                            p065cj.f fVarComponent1 = pairF.component1();
                            Yi.b bVarComponent2 = pairF.component2();
                            d(uVar);
                            e(uVar);
                            return new C6245h(fVarComponent1, bVarComponent2, uVar.b().f26434b, new w(uVar, b(uVar)));
                        }
                    } catch (p109ej.j e10) {
                        throw new IllegalStateException("Could not read data from " + uVar.getLocation(), e10);
                    }
                }
            } catch (Throwable th2) {
                c().f74443c.getClass();
                if (uVar.b().f26434b.b(Bf.d.d(c().f74443c))) {
                    throw th2;
                }
                pairF = null;
            }
        }
        return null;
    }
}
