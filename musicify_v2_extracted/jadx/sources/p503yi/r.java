package p503yi;

import Ei.C1087u;
import Ei.InterfaceC1072e;
import Ji.f;
import Ji.j;
import java.lang.reflect.InvocationTargetException;
import kotlin.Metadata;
import p020ai.n;
import p087dj.b;
import p308oi.a;
import p348qj.C6249l;
import p445vi.l;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public final class r implements a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final C6951y f85786a;

    public r(C6951y c6951y) {
        this.f85786a = c6951y;
    }

    /* JADX WARN: Type inference failed for: r1v0, types: [ai.k, java.lang.Object] */
    @Override // p308oi.a
    public final Object invoke() throws InvocationTargetException {
        Xi.a aVar;
        int i10 = C6951y.f85798d;
        C6951y c6951y = this.f85786a;
        b bVarA = c6951y.A();
        C6951y.a aVar2 = (C6951y.a) c6951y.f85800c.getValue();
        aVar2.getClass();
        l<Object> lVar = E.a.f85648b[0];
        Object objInvoke = aVar2.f85649a.invoke();
        kotlin.jvm.internal.l.f(objInvoke, "getValue(...)");
        j jVar = (j) objInvoke;
        C6249l c6249l = jVar.f9418a;
        boolean z10 = bVarA.f56895c;
        Class<T> cls = c6951y.f85799b;
        InterfaceC1072e interfaceC1072eB = (z10 && cls.isAnnotationPresent(Metadata.class)) ? c6249l.b(bVarA) : C1087u.a(c6249l.f74442b, bVarA);
        if (interfaceC1072eB != null) {
            return interfaceC1072eB;
        }
        if (cls.isSynthetic()) {
            return C6951y.z(bVarA, jVar);
        }
        f fVarA = f.a.a(cls);
        Xi.a.EnumC0281a enumC0281a = (fVarA == null || (aVar = fVarA.f9413b) == null) ? null : aVar.f26433a;
        switch (enumC0281a == null ? -1 : C6951y.b.f85812a[enumC0281a.ordinal()]) {
            case -1:
            case 6:
                throw new h0("Unresolved class: " + cls + " (kind = " + enumC0281a + ')');
            case 0:
            default:
                throw new n();
            case 1:
            case 2:
            case 3:
            case 4:
                return C6951y.z(bVarA, jVar);
            case 5:
                throw new h0("Unknown class: " + cls + " (kind = " + enumC0281a + ')');
        }
    }
}
