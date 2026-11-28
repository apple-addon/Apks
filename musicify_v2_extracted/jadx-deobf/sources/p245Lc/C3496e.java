package p245Lc;

import java.util.ArrayList;
import java.util.HashMap;
import p245Lc.InterfaceC3500i;

/* JADX INFO: renamed from: Lc.e */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final class C3496e<K extends InterfaceC3500i, V> {

    /* JADX INFO: renamed from: a */
    public final a<K, V> f11795a = new a<>();

    /* JADX INFO: renamed from: b */
    public final HashMap f11796b = new HashMap();

    /* JADX INFO: renamed from: Lc.e$a */
    /* JADX INFO: compiled from: MusicApp */
    public static class a<K, V> {

        /* JADX INFO: renamed from: a */
        public final InterfaceC3500i f11797a;

        /* JADX INFO: renamed from: b */
        public ArrayList f11798b;

        /* JADX INFO: renamed from: c */
        public a<K, V> f11799c;

        /* JADX INFO: renamed from: d */
        public a<K, V> f11800d;

        public a() {
            this(null);
        }

        public a(InterfaceC3500i interfaceC3500i) {
            this.f11800d = this;
            this.f11799c = this;
            this.f11797a = interfaceC3500i;
        }
    }

    /* JADX INFO: renamed from: a */
    public final V m5419a(K k10) {
        a aVar;
        HashMap map = this.f11796b;
        a aVar2 = (a) map.get(k10);
        if (aVar2 == null) {
            a aVar3 = new a(k10);
            map.put(k10, aVar3);
            aVar = aVar3;
        } else {
            k10.mo5430a();
            aVar = aVar2;
        }
        a<K, V> aVar4 = aVar.f11800d;
        aVar4.f11799c = aVar.f11799c;
        aVar.f11799c.f11800d = aVar4;
        a<K, V> aVar5 = this.f11795a;
        aVar.f11800d = aVar5;
        a<K, V> aVar6 = aVar5.f11799c;
        aVar.f11799c = aVar6;
        aVar6.f11800d = aVar;
        aVar.f11800d.f11799c = aVar;
        ArrayList arrayList = aVar.f11798b;
        int size = arrayList != null ? arrayList.size() : 0;
        if (size > 0) {
            return (V) aVar.f11798b.remove(size - 1);
        }
        return null;
    }

    /* JADX INFO: renamed from: b */
    public final void m5420b(K k10, V v9) {
        HashMap map = this.f11796b;
        a aVar = (a) map.get(k10);
        if (aVar == null) {
            aVar = new a(k10);
            aVar.f11799c = aVar;
            aVar.f11800d = aVar;
            a<K, V> aVar2 = this.f11795a;
            aVar.f11800d = aVar2.f11800d;
            aVar.f11799c = aVar2;
            aVar2.f11800d = aVar;
            aVar.f11800d.f11799c = aVar;
            map.put(k10, aVar);
        } else {
            k10.mo5430a();
        }
        if (aVar.f11798b == null) {
            aVar.f11798b = new ArrayList();
        }
        aVar.f11798b.add(v9);
    }

    /* JADX INFO: renamed from: c */
    public final V m5421c() {
        a<K, V> aVar = this.f11795a;
        a aVar2 = aVar.f11800d;
        while (true) {
            V v9 = null;
            if (aVar2.equals(aVar)) {
                return null;
            }
            ArrayList arrayList = aVar2.f11798b;
            int size = arrayList != null ? arrayList.size() : 0;
            if (size > 0) {
                v9 = (V) aVar2.f11798b.remove(size - 1);
            }
            if (v9 != null) {
                return v9;
            }
            a<K, V> aVar3 = aVar2.f11800d;
            aVar3.f11799c = aVar2.f11799c;
            aVar2.f11799c.f11800d = aVar3;
            HashMap map = this.f11796b;
            InterfaceC3500i interfaceC3500i = aVar2.f11797a;
            map.remove(interfaceC3500i);
            interfaceC3500i.mo5430a();
            aVar2 = aVar2.f11800d;
        }
    }

    public final String toString() {
        StringBuilder sb2 = new StringBuilder("GroupedLinkedMap( ");
        a<K, V> aVar = this.f11795a;
        a aVar2 = aVar.f11799c;
        boolean z10 = false;
        while (!aVar2.equals(aVar)) {
            sb2.append('{');
            sb2.append(aVar2.f11797a);
            sb2.append(':');
            ArrayList arrayList = aVar2.f11798b;
            sb2.append(arrayList != null ? arrayList.size() : 0);
            sb2.append("}, ");
            aVar2 = aVar2.f11799c;
            z10 = true;
        }
        if (z10) {
            sb2.delete(sb2.length() - 2, sb2.length());
        }
        sb2.append(" )");
        return sb2.toString();
    }
}
