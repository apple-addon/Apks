package Ri;

import Ei.InterfaceC1072e;
import Ki.C1633f;
import Vi.Z;
import kotlin.Unit;
import p348qj.C6245h;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public final class B implements p308oi.l {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f18309a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final Object f18310b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final Object f18311c;

    public /* synthetic */ B(Object obj, int i10, Object obj2) {
        this.f18309a = i10;
        this.f18310b = obj;
        this.f18311c = obj2;
    }

    @Override // p308oi.l
    public final Object invoke(Object obj) {
        Wi.s.a.b bVarA;
        C.b aVar;
        InterfaceC1072e interfaceC1072eA;
        switch (this.f18309a) {
            case 0:
                C.a request = (C.a) obj;
                kotlin.jvm.internal.l.g(request, "request");
                C c10 = (C) this.f18310b;
                p087dj.b bVar = new p087dj.b(c10.f18313o.f6418e, request.f18316a);
                Qi.i iVar = (Qi.i) this.f18311c;
                Qi.c cVar = iVar.f15907a;
                Ui.g javaClass = request.f18317b;
                if (javaClass != null) {
                    bVarA = cVar.f15876c.b(javaClass, c10.w());
                } else {
                    bVarA = cVar.f15876c.a(bVar, c10.w());
                }
                Ji.f fVar = bVarA != null ? bVarA.f25148a : null;
                p087dj.b bVarA2 = fVar != null ? C1633f.a(fVar.f9412a) : null;
                if (bVarA2 != null && (bVarA2.g() || bVarA2.f56895c)) {
                    return null;
                }
                if (fVar == null) {
                    aVar = C.b.C0188b.f18319a;
                } else if (fVar.f9413b.f26433a == Xi.a.EnumC0281a.CLASS) {
                    Wi.m mVar = c10.f18337b.f15907a.f15877d;
                    mVar.getClass();
                    C6245h c6245hF = mVar.f(fVar);
                    if (c6245hF == null) {
                        interfaceC1072eA = null;
                    } else {
                        interfaceC1072eA = mVar.c().f74459t.a(C1633f.a(fVar.f9412a), c6245hF);
                    }
                    aVar = interfaceC1072eA != null ? new C.b.a(interfaceC1072eA) : C.b.C0188b.f18319a;
                } else {
                    aVar = C.b.c.f18320a;
                }
                if (aVar instanceof C.b.a) {
                    return ((C.b.a) aVar).f18318a;
                }
                if (aVar instanceof C.b.c) {
                    return null;
                }
                if (!(aVar instanceof C.b.C0188b)) {
                    throw new p020ai.n();
                }
                if (javaClass == null) {
                    Ji.d dVar = cVar.f15875b;
                    dVar.getClass();
                    String strC = Gj.w.C(bVar.f56894b.f56897a.f56900a, '.', '$');
                    p087dj.c cVar2 = bVar.f56893a;
                    if (!cVar2.f56897a.c()) {
                        strC = cVar2.f56897a.f56900a + '.' + strC;
                    }
                    Class clsI = Ji.e.i((ClassLoader) dVar.f9410a, strC);
                    javaClass = clsI != null ? new Ki.t(clsI) : null;
                }
                if (Ui.B.BINARY != null) {
                    p087dj.c cVarC = javaClass != null ? javaClass.c() : null;
                    if (cVarC == null || cVarC.f56897a.c()) {
                        return null;
                    }
                    p087dj.c cVarB = cVarC.b();
                    z zVar = c10.f18313o;
                    if (!cVarB.equals(zVar.f6418e)) {
                        return null;
                    }
                    C2035n c2035n = new C2035n(iVar, zVar, javaClass, null);
                    cVar.f15891s.getClass();
                    return c2035n;
                }
                StringBuilder sb2 = new StringBuilder("Couldn't find kotlin binary class for light class created by kotlin binary file\nJavaClass: ");
                sb2.append(javaClass);
                sb2.append("\nClassId: ");
                sb2.append(bVar);
                sb2.append("\nfindKotlinClass(JavaClass) = ");
                p065cj.e jvmMetadataVersion = c10.w();
                Ji.g gVar = cVar.f15876c;
                kotlin.jvm.internal.l.g(gVar, "<this>");
                kotlin.jvm.internal.l.g(javaClass, "javaClass");
                kotlin.jvm.internal.l.g(jvmMetadataVersion, "jvmMetadataVersion");
                Wi.s.a.b bVarB = gVar.b(javaClass, jvmMetadataVersion);
                sb2.append(bVarB != null ? bVarB.f25148a : null);
                sb2.append("\nfindKotlinClass(ClassId) = ");
                sb2.append(Wi.t.a(cVar.f15876c, bVar, c10.w()));
                sb2.append('\n');
                throw new IllegalStateException(sb2.toString());
            default:
                Z.a.C0253a function = (Z.a.C0253a) obj;
                kotlin.jvm.internal.l.g(function, "$this$function");
                function.a((String) this.f18310b, Vi.Q.f24268a);
                function.b((String) this.f18311c, Vi.Q.f24269b, Vi.Q.f24270c);
                return Unit.f62964a;
        }
    }
}
