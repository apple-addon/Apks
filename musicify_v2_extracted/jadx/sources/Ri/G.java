package Ri;

import Ei.a0;
import Vi.C2611h;
import Vi.Z;
import java.util.ArrayList;
import java.util.Collection;
import java.util.LinkedHashMap;
import java.util.LinkedHashSet;
import java.util.List;
import kotlin.Unit;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public final class G implements p308oi.l {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f18329a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final Object f18330b;

    public /* synthetic */ G(Object obj, int i10) {
        this.f18329a = i10;
        this.f18330b = obj;
    }

    @Override // p308oi.l
    public final Object invoke(Object obj) {
        switch (this.f18329a) {
            case 0:
                p087dj.f name = (p087dj.f) obj;
                kotlin.jvm.internal.l.g(name, "name");
                L l = (L) this.f18330b;
                LinkedHashSet linkedHashSet = new LinkedHashSet((Collection) ((tj.c.k) l.f18341f).invoke(name));
                LinkedHashMap linkedHashMap = new LinkedHashMap();
                for (Object obj2 : linkedHashSet) {
                    String strA = Wi.y.a((a0) obj2, 2);
                    Object arrayList = linkedHashMap.get(strA);
                    if (arrayList == null) {
                        arrayList = new ArrayList();
                        linkedHashMap.put(strA, arrayList);
                    }
                    ((List) arrayList).add(obj2);
                }
                for (List list : linkedHashMap.values()) {
                    if (list.size() != 1) {
                        List list2 = list;
                        Collection collectionA = p151gj.p.a(list2, K.f18335a);
                        linkedHashSet.removeAll(list2);
                        linkedHashSet.addAll(collectionA);
                    }
                }
                l.m(linkedHashSet, name);
                Qi.i iVar = l.f18337b;
                return p042bi.v.M0(iVar.f15907a.f15890r.c(iVar, linkedHashSet));
            default:
                Z.a.C0253a function = (Z.a.C0253a) obj;
                kotlin.jvm.internal.l.g(function, "$this$function");
                C2611h c2611h = Vi.Q.f24269b;
                function.b((String) this.f18330b, c2611h, c2611h);
                return Unit.f62964a;
        }
    }
}
