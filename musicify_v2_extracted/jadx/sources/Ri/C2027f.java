package Ri;

import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import p426uj.AbstractC6333z;
import p503yi.e0;
import p503yi.f0;

/* JADX INFO: renamed from: Ri.f, reason: case insensitive filesystem */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public final class C2027f implements p308oi.a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f18381a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final Object f18382b;

    public /* synthetic */ C2027f(Object obj, int i10) {
        this.f18381a = i10;
        this.f18382b = obj;
    }

    @Override // p308oi.a
    public final Object invoke() {
        switch (this.f18381a) {
            case 0:
                return ((C2030i) this.f18382b).f18389b.e().a();
            default:
                List<AbstractC6333z> upperBounds = ((f0) this.f18382b).f85733a.getUpperBounds();
                kotlin.jvm.internal.l.f(upperBounds, "getUpperBounds(...)");
                List<AbstractC6333z> list = upperBounds;
                ArrayList arrayList = new ArrayList(p042bi.p.A(list, 10));
                Iterator<T> it = list.iterator();
                while (it.hasNext()) {
                    arrayList.add(new e0((AbstractC6333z) it.next(), null));
                }
                return arrayList;
        }
    }
}
