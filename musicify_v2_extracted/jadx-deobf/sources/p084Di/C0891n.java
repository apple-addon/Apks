package p084Di;

import java.util.List;
import kotlin.Pair;
import kotlin.jvm.internal.C19981l;
import p000A.C0002c;
import p035Bd.C0354c;
import p127Fi.C1440f;
import p127Fi.C1442h;
import p127Fi.InterfaceC1441g;
import p195J3.C2505j;
import p803oi.InterfaceC21233l;

/* JADX INFO: renamed from: Di.n */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public final class C0891n implements InterfaceC21233l {

    /* JADX INFO: renamed from: a */
    public final C0897t f2946a;

    public C0891n(C0897t c0897t) {
        this.f2946a = c0897t;
    }

    @Override // p803oi.InterfaceC21233l
    public final Object invoke(Object obj) {
        Pair pair = (Pair) obj;
        C19981l.m26525g(pair, "<destruct>");
        String str = (String) pair.component1();
        String str2 = (String) pair.component2();
        List listM568l = C0354c.m568l(C1440f.m2477a(this.f2946a.f2957a.f6462d, C2505j.m3999e("'", str, "()' member of List is redundant in Kotlin and might be removed soon. Please use '", str2, "()' stdlib extension instead"), C0002c.m10d(str2, "()"), "HIDDEN"));
        return listM568l.isEmpty() ? InterfaceC1441g.a.f4468a : new C1442h(listM568l);
    }
}
