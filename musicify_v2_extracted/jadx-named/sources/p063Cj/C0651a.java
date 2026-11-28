package p063Cj;

import java.util.ArrayList;
import java.util.Collection;
import java.util.LinkedHashSet;
import kotlin.jvm.internal.C19981l;
import p085Dj.C0907d;
import p782nj.InterfaceC20897l;

/* JADX INFO: renamed from: Cj.a */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public final class C0651a {
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX INFO: renamed from: a */
    public static final <T> Collection<T> m1247a(Collection<? extends T> collection, Collection<? extends T> collection2) {
        C19981l.m26525g(collection2, "collection");
        if (collection2.isEmpty()) {
            return collection;
        }
        if (collection == 0) {
            return collection2;
        }
        if (collection instanceof LinkedHashSet) {
            ((LinkedHashSet) collection).addAll(collection2);
            return collection;
        }
        LinkedHashSet linkedHashSet = new LinkedHashSet(collection);
        linkedHashSet.addAll(collection2);
        return linkedHashSet;
    }

    /* JADX INFO: renamed from: b */
    public static final C0907d m1248b(ArrayList arrayList) {
        C0907d c0907d = new C0907d();
        for (Object obj : arrayList) {
            InterfaceC20897l interfaceC20897l = (InterfaceC20897l) obj;
            if (interfaceC20897l != null && interfaceC20897l != InterfaceC20897l.b.f67795b) {
                c0907d.add(obj);
            }
        }
        return c0907d;
    }
}
