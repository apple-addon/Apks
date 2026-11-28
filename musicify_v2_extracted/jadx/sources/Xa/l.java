package Xa;

import J3.B;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import p426uj.o0;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes3.dex */
public final class l implements p308oi.a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f26147a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final Object f26148b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final Object f26149c;

    public /* synthetic */ l(Object obj, int i10, Object obj2) {
        this.f26147a = i10;
        this.f26148b = obj;
        this.f26149c = obj2;
    }

    /* JADX WARN: Type inference failed for: r0v4, types: [ai.k, java.lang.Object] */
    @Override // p308oi.a
    public final Object invoke() {
        switch (this.f26147a) {
            case 0:
                StringBuilder sb2 = new StringBuilder();
                sb2.append((String) this.f26148b);
                sb2.append(" failed for profileId=");
                return B.a(sb2, (String) this.f26149c, ": no response");
            default:
                Iterable iterable = (List) ((vj.m) this.f26148b).f77921e.getValue();
                if (iterable == null) {
                    iterable = p042bi.x.f36258a;
                }
                Iterable iterable2 = iterable;
                ArrayList arrayList = new ArrayList(p042bi.p.A(iterable2, 10));
                Iterator it = iterable2.iterator();
                while (it.hasNext()) {
                    arrayList.add(((o0) it.next()).R0((vj.g) this.f26149c));
                }
                return arrayList;
        }
    }
}
