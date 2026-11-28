package Di;

import java.util.List;
import p426uj.g0;
import p426uj.k0;
import p503yi.Z;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public final class m implements p308oi.a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f2941a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final Object f2942b;

    public /* synthetic */ m(Object obj, int i10) {
        this.f2941a = i10;
        this.f2942b = obj;
    }

    @Override // p308oi.a
    public final Object invoke() {
        switch (this.f2941a) {
            case 0:
                List listL = Bd.c.l(Fi.f.a(((t) this.f2942b).f2954a.f6405d, "This member is not fully supported by Kotlin compiler, so it may be absent or have different signature in next major version", "", "WARNING"));
                return listL.isEmpty() ? Fi.g.a.f4448a : new Fi.h(listL);
            case 1:
                g0 g0VarG = ((k0) this.f2942b).g();
                g0VarG.getClass();
                return k0.e(g0VarG);
            default:
                return ((Z) this.f2942b).v();
        }
    }
}
