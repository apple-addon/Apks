package p291Ni;

import bi.C10080s;
import bi.C10085x;
import dj.C18164c;
import dj.C18167f;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import kotlin.jvm.internal.C19981l;
import p035Bd.C0354c;
import p106Ei.InterfaceC1138e;
import p127Fi.InterfaceC1436b;
import p127Fi.InterfaceC1441g;
import p699ij.AbstractC19227g;
import p699ij.C19222b;
import p699ij.C19230j;
import p738kj.C19955d;

/* JADX INFO: renamed from: Ni.c */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public final class C4016c extends AbstractC4014a<InterfaceC1436b> {
    /* JADX INFO: renamed from: k */
    public static List m6104k(AbstractC19227g abstractC19227g) {
        if (!(abstractC19227g instanceof C19222b)) {
            return abstractC19227g instanceof C19230j ? C0354c.m568l(((C19230j) abstractC19227g).f61476c.m24186g()) : C10085x.f36819a;
        }
        Iterable iterable = (Iterable) ((C19222b) abstractC19227g).f61473a;
        ArrayList arrayList = new ArrayList();
        Iterator it = iterable.iterator();
        while (it.hasNext()) {
            C10080s.m14400D(m6104k((AbstractC19227g) it.next()), arrayList);
        }
        return arrayList;
    }

    @Override // p291Ni.AbstractC4014a
    /* JADX INFO: renamed from: a */
    public final ArrayList mo6093a(Object obj, boolean z10) {
        InterfaceC1436b interfaceC1436b = (InterfaceC1436b) obj;
        C19981l.m26525g(interfaceC1436b, "<this>");
        Map<C18167f, AbstractC19227g<?>> mapMo2472a = interfaceC1436b.mo2472a();
        ArrayList arrayList = new ArrayList();
        for (Map.Entry<C18167f, AbstractC19227g<?>> entry : mapMo2472a.entrySet()) {
            C10080s.m14400D((!z10 || C19981l.m26521c(entry.getKey(), C4003B.f13624b)) ? m6104k(entry.getValue()) : C10085x.f36819a, arrayList);
        }
        return arrayList;
    }

    @Override // p291Ni.AbstractC4014a
    /* JADX INFO: renamed from: d */
    public final C18164c mo6096d(InterfaceC1436b interfaceC1436b) {
        InterfaceC1436b interfaceC1436b2 = interfaceC1436b;
        C19981l.m26525g(interfaceC1436b2, "<this>");
        return interfaceC1436b2.mo2473c();
    }

    @Override // p291Ni.AbstractC4014a
    /* JADX INFO: renamed from: e */
    public final InterfaceC1138e mo6097e(Object obj) {
        InterfaceC1436b interfaceC1436b = (InterfaceC1436b) obj;
        C19981l.m26525g(interfaceC1436b, "<this>");
        InterfaceC1138e interfaceC1138eM26450d = C19955d.m26450d(interfaceC1436b);
        C19981l.m26522d(interfaceC1138eM26450d);
        return interfaceC1138eM26450d;
    }

    @Override // p291Ni.AbstractC4014a
    /* JADX INFO: renamed from: f */
    public final Iterable<InterfaceC1436b> mo6098f(InterfaceC1436b interfaceC1436b) {
        InterfaceC1441g annotations;
        InterfaceC1436b interfaceC1436b2 = interfaceC1436b;
        C19981l.m26525g(interfaceC1436b2, "<this>");
        InterfaceC1138e interfaceC1138eM26450d = C19955d.m26450d(interfaceC1436b2);
        return (interfaceC1138eM26450d == null || (annotations = interfaceC1138eM26450d.getAnnotations()) == null) ? C10085x.f36819a : annotations;
    }
}
