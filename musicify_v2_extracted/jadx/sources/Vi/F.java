package Vi;

import java.util.ArrayList;
import java.util.Iterator;
import java.util.LinkedHashSet;
import kotlin.Unit;
import p426uj.AbstractC6333z;
import p426uj.C6332y;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public final class F implements p308oi.l {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f24251a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final Object f24252b;

    public /* synthetic */ F(Object obj, int i10) {
        this.f24251a = i10;
        this.f24252b = obj;
    }

    @Override // p308oi.l
    public final Object invoke(Object obj) {
        switch (this.f24251a) {
            case 0:
                Z.a.C0253a function = (Z.a.C0253a) obj;
                kotlin.jvm.internal.l.g(function, "$this$function");
                function.a((String) this.f24252b, Q.f24269b, Q.f24270c);
                return Unit.f62964a;
            default:
                vj.g kotlinTypeRefiner = (vj.g) obj;
                kotlin.jvm.internal.l.g(kotlinTypeRefiner, "kotlinTypeRefiner");
                C6332y c6332y = (C6332y) this.f24252b;
                c6332y.getClass();
                kotlin.jvm.internal.l.g(kotlinTypeRefiner, "kotlinTypeRefiner");
                LinkedHashSet<AbstractC6333z> linkedHashSet = c6332y.f77086b;
                ArrayList arrayList = new ArrayList(p042bi.p.A(linkedHashSet, 10));
                Iterator<T> it = linkedHashSet.iterator();
                boolean z10 = false;
                while (it.hasNext()) {
                    arrayList.add(((AbstractC6333z) it.next()).R0(kotlinTypeRefiner));
                    z10 = true;
                }
                C6332y c6332y2 = null;
                if (z10) {
                    AbstractC6333z abstractC6333z = c6332y.f77085a;
                    AbstractC6333z abstractC6333zR0 = abstractC6333z != null ? abstractC6333z.R0(kotlinTypeRefiner) : null;
                    C6332y c6332y3 = new C6332y(new C6332y(arrayList).f77086b);
                    c6332y3.f77085a = abstractC6333zR0;
                    c6332y2 = c6332y3;
                }
                if (c6332y2 != null) {
                    c6332y = c6332y2;
                }
                return c6332y.f();
        }
    }
}
