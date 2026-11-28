package Di;

import J3.C1344j;
import java.util.List;
import kotlin.Pair;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public final class n implements p308oi.l {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final t f2943a;

    public n(t tVar) {
        this.f2943a = tVar;
    }

    @Override // p308oi.l
    public final Object invoke(Object obj) {
        Pair pair = (Pair) obj;
        kotlin.jvm.internal.l.g(pair, "<destruct>");
        String str = (String) pair.component1();
        String str2 = (String) pair.component2();
        List listL = Bd.c.l(Fi.f.a(this.f2943a.f2954a.f6405d, C1344j.e("'", str, "()' member of List is redundant in Kotlin and might be removed soon. Please use '", str2, "()' stdlib extension instead"), A.c.d(str2, "()"), "HIDDEN"));
        return listL.isEmpty() ? Fi.g.a.f4448a : new Fi.h(listL);
    }
}
