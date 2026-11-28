package Vi;

import java.io.IOException;
import java.io.InputStream;
import kotlin.Unit;
import p348qj.AbstractC6239b;
import p348qj.C6249l;

/* JADX INFO: renamed from: Vi.p, reason: case insensitive filesystem */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public final class C2619p implements p308oi.l {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f24327a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final Object f24328b;

    public /* synthetic */ C2619p(Object obj, int i10) {
        this.f24327a = i10;
        this.f24328b = obj;
    }

    @Override // p308oi.l
    public final Object invoke(Object obj) throws IOException {
        InputStream inputStreamA;
        switch (this.f24327a) {
            case 0:
                Z.a.C0253a function = (Z.a.C0253a) obj;
                kotlin.jvm.internal.l.g(function, "$this$function");
                function.b((String) this.f24328b, Q.f24269b);
                return Unit.f62964a;
            default:
                p087dj.c fqName = (p087dj.c) obj;
                kotlin.jvm.internal.l.g(fqName, "fqName");
                AbstractC6239b abstractC6239b = (AbstractC6239b) this.f24328b;
                Di.x xVar = (Di.x) abstractC6239b;
                xVar.getClass();
                Ji.g gVar = xVar.f74423b;
                if (fqName.c(Bi.s.f1487k)) {
                    p369rj.a.f75149m.getClass();
                    String strA = p369rj.a.a(fqName);
                    gVar.f9415b.getClass();
                    inputStreamA = p369rj.d.a(strA);
                } else {
                    inputStreamA = null;
                }
                p369rj.c cVarA = inputStreamA != null ? rj.c.a.a(fqName, xVar.f74422a, xVar.f74424c, inputStreamA) : null;
                if (cVarA == null) {
                    return null;
                }
                C6249l c6249l = abstractC6239b.f74425d;
                if (c6249l != null) {
                    cVarA.N0(c6249l);
                    return cVarA;
                }
                kotlin.jvm.internal.l.m("components");
                throw null;
        }
    }
}
