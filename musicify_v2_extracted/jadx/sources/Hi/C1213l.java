package Hi;

import java.util.Collection;
import p503yi.C6951y;

/* JADX INFO: renamed from: Hi.l, reason: case insensitive filesystem */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public final class C1213l implements p308oi.a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f6512a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final Object f6513b;

    public /* synthetic */ C1213l(Object obj, int i10) {
        this.f6512a = i10;
        this.f6513b = obj;
    }

    @Override // p308oi.a
    public final Object invoke() {
        switch (this.f6512a) {
            case 0:
                StringBuilder sb2 = new StringBuilder("Scope for type parameter ");
                C1214m c1214m = (C1214m) this.f6513b;
                sb2.append(c1214m.f6514a.e());
                return nj.w.a.a(sb2.toString(), c1214m.f6515b.getUpperBounds());
            default:
                C6951y.a aVar = (C6951y.a) this.f6513b;
                aVar.getClass();
                p445vi.l<Object>[] lVarArr = C6951y.a.f85801n;
                p445vi.l<Object> lVar = lVarArr[13];
                Object objInvoke = aVar.l.invoke();
                kotlin.jvm.internal.l.f(objInvoke, "getValue(...)");
                p445vi.l<Object> lVar2 = lVarArr[14];
                Object objInvoke2 = aVar.f85811m.invoke();
                kotlin.jvm.internal.l.f(objInvoke2, "getValue(...)");
                return p042bi.v.u0((Collection) objInvoke2, (Collection) objInvoke);
        }
    }
}
