package O4;

import android.os.Bundle;
import java.util.List;
import kotlin.Metadata;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
@S.b("navigation")
@Metadata(d1 = {"\u0000\u000e\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\b\u0017\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001¨\u0006\u0003"}, d2 = {"LO4/I;", "LO4/S;", "LO4/H;", "navigation-common_release"}, k = 1, mv = {2, 0, 0}, xi = 48)
public class I extends S<H> {

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final T f14645c;

    public I(T navigatorProvider) {
        kotlin.jvm.internal.l.g(navigatorProvider, "navigatorProvider");
        this.f14645c = navigatorProvider;
    }

    @Override // O4.S
    public final G a() {
        return new H(this);
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r0v4, types: [T, android.os.Bundle] */
    @Override // O4.S
    public final void d(List<C1808s> list, L l, S.a aVar) {
        for (C1808s c1808s : list) {
            G g10 = c1808s.f14721b;
            kotlin.jvm.internal.l.e(g10, "null cannot be cast to non-null type androidx.navigation.NavGraph");
            H h3 = (H) g10;
            kotlin.jvm.internal.F f10 = new kotlin.jvm.internal.F();
            f10.f62969a = c1808s.f14727h.a();
            R4.q qVar = h3.f14644g;
            int i10 = qVar.f16926c;
            if (i10 == 0) {
                R4.o oVar = h3.f14633b;
                String superName = oVar.f16916b;
                if (superName == null) {
                    superName = String.valueOf(oVar.f16919e);
                }
                kotlin.jvm.internal.l.g(superName, "superName");
                if (qVar.f16924a.f14633b.f16919e == 0) {
                    superName = "the root navigation";
                }
                throw new IllegalStateException("no start destination defined via app:startDestination for ".concat(superName).toString());
            }
            G gE = qVar.f16925b.e(i10);
            if (gE == null) {
                if (qVar.f16927d == null) {
                    qVar.f16927d = String.valueOf(qVar.f16926c);
                }
                String str = qVar.f16927d;
                kotlin.jvm.internal.l.d(str);
                throw new IllegalArgumentException(F9.j.c("navigation destination ", str, " is not a direct child of this NavGraph"));
            }
            this.f14645c.b(gE.f14632a).d(Bd.c.l(b().a(gE, gE.d((Bundle) f10.f62969a))), l, aVar);
        }
    }
}
