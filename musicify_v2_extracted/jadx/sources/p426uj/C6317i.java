package p426uj;

import Aj.B;
import Aj.q;
import Fi.g;
import java.util.concurrent.ConcurrentHashMap;
import kotlin.jvm.internal.G;
import kotlin.jvm.internal.H;
import kotlin.jvm.internal.x;
import p445vi.d;
import p445vi.l;

/* JADX INFO: renamed from: uj.i, reason: case insensitive filesystem */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public final class C6317i {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final /* synthetic */ l<Object>[] f77055a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public static final q f77056b;

    static {
        x xVar = new x(C6317i.class, "annotationsAttribute", "getAnnotationsAttribute(Lorg/jetbrains/kotlin/types/TypeAttributes;)Lorg/jetbrains/kotlin/types/AnnotationsTypeAttribute;", 1);
        H h3 = G.f62970a;
        f77055a = new l[]{h3.g(xVar)};
        W.a aVar = W.f77019b;
        d dVarB = h3.b(C6316h.class);
        aVar.getClass();
        String strH = dVarB.h();
        kotlin.jvm.internal.l.d(strH);
        f77056b = new q(aVar.k((ConcurrentHashMap) aVar.f499a, strH, new B(aVar, 0)));
    }

    public static final g a(W w) {
        g gVar;
        kotlin.jvm.internal.l.g(w, "<this>");
        l<Object> property = f77055a[0];
        q qVar = f77056b;
        qVar.getClass();
        kotlin.jvm.internal.l.g(property, "property");
        C6316h c6316h = (C6316h) w.d().get(qVar.f506a);
        return (c6316h == null || (gVar = c6316h.f77053a) == null) ? g.a.f4448a : gVar;
    }
}
