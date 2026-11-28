package p127Fi;

import bi.C10075n;
import bi.C10083v;
import java.lang.reflect.Type;
import java.util.Arrays;
import java.util.Collection;
import java.util.List;
import kotlin.jvm.internal.C19981l;
import ni.C20885c;
import p1001zi.C25943l;
import p1001zi.InterfaceC25939h;
import p106Ei.InterfaceC1121Q;
import p106Ei.InterfaceC1127X;
import p106Ei.InterfaceC1132b;
import p106Ei.InterfaceC1138e;
import p106Ei.InterfaceC1150k;
import p699ij.C19237q;
import p803oi.InterfaceC21222a;
import p902ui.C23535f;
import p980yi.AbstractC25488p;
import p980yi.C25453V;
import p980yi.C25473h0;
import p980yi.C25489p0;

/* JADX INFO: renamed from: Fi.j */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public final class C1444j implements InterfaceC21222a {

    /* JADX INFO: renamed from: a */
    public final /* synthetic */ int f4471a;

    /* JADX INFO: renamed from: b */
    public final Object f4472b;

    public /* synthetic */ C1444j(Object obj, int i10) {
        this.f4471a = i10;
        this.f4472b = obj;
    }

    @Override // p803oi.InterfaceC21222a
    public final Object invoke() {
        C25453V.a aVar;
        List listM14416C0;
        switch (this.f4471a) {
            case 0:
                C1445k c1445k = (C1445k) this.f4472b;
                return c1445k.f4473a.m778j(c1445k.f4474b).mo1865m();
            case 1:
                ((C19237q) this.f4472b).getClass();
                throw null;
            default:
                C25453V c25453v = (C25453V) this.f4472b;
                InterfaceC1121Q interfaceC1121QM31594g = c25453v.m31594g();
                boolean z10 = interfaceC1121QM31594g instanceof InterfaceC1127X;
                AbstractC25488p<?> abstractC25488p = c25453v.f87588a;
                if (z10 && C19981l.m26521c(C25489p0.m31628g(abstractC25488p.mo31588r()), interfaceC1121QM31594g) && abstractC25488p.mo31588r().getKind() == InterfaceC1132b.a.FAKE_OVERRIDE) {
                    InterfaceC1150k interfaceC1150kMo1223d = abstractC25488p.mo31588r().mo1223d();
                    C19981l.m26523e(interfaceC1150kMo1223d, "null cannot be cast to non-null type org.jetbrains.kotlin.descriptors.ClassDescriptor");
                    Class<?> clsM31632k = C25489p0.m31632k((InterfaceC1138e) interfaceC1150kMo1223d);
                    if (clsM31632k != null) {
                        return clsM31632k;
                    }
                    throw new C25473h0("Cannot determine receiver Java type of inherited declaration: " + interfaceC1121QM31594g);
                }
                InterfaceC25939h<?> interfaceC25939hMo31585n = abstractC25488p.mo31585n();
                boolean z11 = interfaceC25939hMo31585n instanceof C25943l;
                int i10 = c25453v.f87589b;
                if (z11) {
                    if (abstractC25488p.mo31589u()) {
                        C25943l c25943l = (C25943l) interfaceC25939hMo31585n;
                        C23535f c23535fM32305d = c25943l.m32305d(i10 + 1);
                        int i11 = c25943l.m32305d(0).f78733b + 1;
                        listM14416C0 = C10083v.m14416C0(c25943l.f89519b.mo32298b(), new C23535f(c23535fM32305d.f78732a - i11, c23535fM32305d.f78733b - i11, 1));
                    } else {
                        C25943l c25943l2 = (C25943l) interfaceC25939hMo31585n;
                        listM14416C0 = C10083v.m14416C0(c25943l2.f89519b.mo32298b(), c25943l2.m32305d(i10));
                    }
                    Type[] typeArr = (Type[]) listM14416C0.toArray(new Type[0]);
                    Type[] typeArr2 = (Type[]) Arrays.copyOf(typeArr, typeArr.length);
                    int length = typeArr2.length;
                    if (length == 0) {
                        throw new C20885c("Expected at least 1 type for compound type");
                    }
                    if (length == 1) {
                        return (Type) C10075n.m14372f0(typeArr2);
                    }
                    aVar = new C25453V.a(typeArr2);
                } else {
                    if (!(interfaceC25939hMo31585n instanceof C25943l.b)) {
                        return interfaceC25939hMo31585n.mo32298b().get(i10);
                    }
                    Class[] clsArr = (Class[]) ((Collection) ((C25943l.b) interfaceC25939hMo31585n).f89530d.get(i10)).toArray(new Class[0]);
                    Type[] typeArr3 = (Type[]) Arrays.copyOf(clsArr, clsArr.length);
                    int length2 = typeArr3.length;
                    if (length2 == 0) {
                        throw new C20885c("Expected at least 1 type for compound type");
                    }
                    if (length2 == 1) {
                        return (Type) C10075n.m14372f0(typeArr3);
                    }
                    aVar = new C25453V.a(typeArr3);
                }
                return aVar;
        }
    }
}
