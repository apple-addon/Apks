package Fi;

import Ei.InterfaceC1069b;
import Ei.InterfaceC1072e;
import Ei.InterfaceC1078k;
import Ei.Q;
import Ei.X;
import java.lang.reflect.Type;
import java.util.Arrays;
import java.util.Collection;
import java.util.List;
import p042bi.v;
import p503yi.AbstractC6943p;
import p503yi.V;
import p503yi.h0;
import p503yi.p0;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public final class j implements p308oi.a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f4451a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final Object f4452b;

    public /* synthetic */ j(Object obj, int i10) {
        this.f4451a = i10;
        this.f4452b = obj;
    }

    @Override // p308oi.a
    public final Object invoke() {
        V.a aVar;
        List listC0;
        switch (this.f4451a) {
            case 0:
                k kVar = (k) this.f4452b;
                return kVar.f4453a.j(kVar.f4454b).m();
            case 1:
                ((p190ij.q) this.f4452b).getClass();
                throw null;
            default:
                V v9 = (V) this.f4452b;
                Q qG = v9.g();
                boolean z10 = qG instanceof X;
                AbstractC6943p<?> abstractC6943p = v9.f85686a;
                if (z10 && kotlin.jvm.internal.l.c(p0.g(abstractC6943p.r()), qG) && abstractC6943p.r().getKind() == InterfaceC1069b.a.FAKE_OVERRIDE) {
                    InterfaceC1078k interfaceC1078kD = abstractC6943p.r().d();
                    kotlin.jvm.internal.l.e(interfaceC1078kD, "null cannot be cast to non-null type org.jetbrains.kotlin.descriptors.ClassDescriptor");
                    Class<?> clsK = p0.k((InterfaceC1072e) interfaceC1078kD);
                    if (clsK != null) {
                        return clsK;
                    }
                    throw new h0("Cannot determine receiver Java type of inherited declaration: " + qG);
                }
                p523zi.h<?> hVarN = abstractC6943p.n();
                boolean z11 = hVarN instanceof p523zi.l;
                int i10 = v9.f85687b;
                if (z11) {
                    if (abstractC6943p.u()) {
                        p523zi.l lVar = (p523zi.l) hVarN;
                        p425ui.f fVarD = lVar.d(i10 + 1);
                        int i11 = lVar.d(0).f76977b + 1;
                        listC0 = v.C0(lVar.f87568b.b(), new p425ui.f(fVarD.f76976a - i11, fVarD.f76977b - i11, 1));
                    } else {
                        p523zi.l lVar2 = (p523zi.l) hVarN;
                        listC0 = v.C0(lVar2.f87568b.b(), lVar2.d(i10));
                    }
                    Type[] typeArr = (Type[]) listC0.toArray(new Type[0]);
                    Type[] typeArr2 = (Type[]) Arrays.copyOf(typeArr, typeArr.length);
                    int length = typeArr2.length;
                    if (length == 0) {
                        throw new p287ni.c("Expected at least 1 type for compound type");
                    }
                    if (length == 1) {
                        return (Type) p042bi.n.f0(typeArr2);
                    }
                    aVar = new V.a(typeArr2);
                } else {
                    if (!(hVarN instanceof zi.l.b)) {
                        return hVarN.b().get(i10);
                    }
                    Class[] clsArr = (Class[]) ((Collection) ((zi.l.b) hVarN).f87579d.get(i10)).toArray(new Class[0]);
                    Type[] typeArr3 = (Type[]) Arrays.copyOf(clsArr, clsArr.length);
                    int length2 = typeArr3.length;
                    if (length2 == 0) {
                        throw new p287ni.c("Expected at least 1 type for compound type");
                    }
                    if (length2 == 1) {
                        return (Type) p042bi.n.f0(typeArr3);
                    }
                    aVar = new V.a(typeArr3);
                }
                return aVar;
        }
    }
}
