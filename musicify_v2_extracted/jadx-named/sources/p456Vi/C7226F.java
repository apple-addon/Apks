package p456Vi;

import bi.C10077p;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.LinkedHashSet;
import kotlin.Unit;
import kotlin.jvm.internal.C19981l;
import p803oi.InterfaceC21233l;
import p903uj.AbstractC23607z;
import p903uj.C23606y;
import p918vj.AbstractC23843g;

/* JADX INFO: renamed from: Vi.F */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public final class C7226F implements InterfaceC21233l {

    /* JADX INFO: renamed from: a */
    public final /* synthetic */ int f24570a;

    /* JADX INFO: renamed from: b */
    public final Object f24571b;

    public /* synthetic */ C7226F(Object obj, int i10) {
        this.f24570a = i10;
        this.f24571b = obj;
    }

    @Override // p803oi.InterfaceC21233l
    public final Object invoke(Object obj) {
        switch (this.f24570a) {
            case 0:
                C7245Z.a.C26052a function = (C7245Z.a.C26052a) obj;
                C19981l.m26525g(function, "$this$function");
                function.m9707a((String) this.f24571b, C7237Q.f24588b, C7237Q.f24589c);
                return Unit.f64582a;
            default:
                AbstractC23843g kotlinTypeRefiner = (AbstractC23843g) obj;
                C19981l.m26525g(kotlinTypeRefiner, "kotlinTypeRefiner");
                C23606y c23606y = (C23606y) this.f24571b;
                c23606y.getClass();
                C19981l.m26525g(kotlinTypeRefiner, "kotlinTypeRefiner");
                LinkedHashSet<AbstractC23607z> linkedHashSet = c23606y.f78842b;
                ArrayList arrayList = new ArrayList(C10077p.m14397A(linkedHashSet, 10));
                Iterator<T> it = linkedHashSet.iterator();
                boolean z10 = false;
                while (it.hasNext()) {
                    arrayList.add(((AbstractC23607z) it.next()).mo29875R0(kotlinTypeRefiner));
                    z10 = true;
                }
                C23606y c23606y2 = null;
                if (z10) {
                    AbstractC23607z abstractC23607z = c23606y.f78841a;
                    AbstractC23607z abstractC23607zMo29875R0 = abstractC23607z != null ? abstractC23607z.mo29875R0(kotlinTypeRefiner) : null;
                    C23606y c23606y3 = new C23606y(new C23606y(arrayList).f78842b);
                    c23606y3.f78841a = abstractC23607zMo29875R0;
                    c23606y2 = c23606y3;
                }
                if (c23606y2 != null) {
                    c23606y = c23606y2;
                }
                return c23606y.m29962f();
        }
    }
}
