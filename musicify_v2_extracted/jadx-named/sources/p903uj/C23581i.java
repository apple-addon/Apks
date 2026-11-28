package p903uj;

import java.util.concurrent.ConcurrentHashMap;
import kotlin.jvm.internal.C19965G;
import kotlin.jvm.internal.C19966H;
import kotlin.jvm.internal.C19981l;
import kotlin.jvm.internal.C19993x;
import p019Aj.C0143B;
import p019Aj.C0162q;
import p127Fi.InterfaceC1441g;
import vi.InterfaceC23815d;
import vi.InterfaceC23823l;

/* JADX INFO: renamed from: uj.i */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public final class C23581i {

    /* JADX INFO: renamed from: a */
    public static final /* synthetic */ InterfaceC23823l<Object>[] f78811a;

    /* JADX INFO: renamed from: b */
    public static final C0162q f78812b;

    static {
        C19993x c19993x = new C19993x(C23581i.class, "annotationsAttribute", "getAnnotationsAttribute(Lorg/jetbrains/kotlin/types/TypeAttributes;)Lorg/jetbrains/kotlin/types/AnnotationsTypeAttribute;", 1);
        C19966H c19966h = C19965G.f64588a;
        f78811a = new InterfaceC23823l[]{c19966h.mo26499g(c19993x)};
        C23561W.a aVar = C23561W.f78775b;
        InterfaceC23815d interfaceC23815dMo26494b = c19966h.mo26494b(C23579h.class);
        aVar.getClass();
        String strMo26514h = interfaceC23815dMo26494b.mo26514h();
        C19981l.m26522d(strMo26514h);
        f78812b = new C0162q(aVar.m29898k((ConcurrentHashMap) aVar.f471a, strMo26514h, new C0143B(aVar, 0)));
    }

    /* JADX INFO: renamed from: a */
    public static final InterfaceC1441g m29926a(C23561W c23561w) {
        InterfaceC1441g interfaceC1441g;
        C19981l.m26525g(c23561w, "<this>");
        InterfaceC23823l<Object> property = f78811a[0];
        C0162q c0162q = f78812b;
        c0162q.getClass();
        C19981l.m26525g(property, "property");
        C23579h c23579h = (C23579h) c23561w.mo331d().get(c0162q.f478a);
        return (c23579h == null || (interfaceC1441g = c23579h.f78809a) == null) ? InterfaceC1441g.a.f4468a : interfaceC1441g;
    }
}
