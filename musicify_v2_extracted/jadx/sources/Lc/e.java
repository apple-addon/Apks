package Lc;

import Lc.i;
import java.util.ArrayList;
import java.util.HashMap;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final class e<K extends i, V> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final a<K, V> f11660a = new a<>();

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final HashMap f11661b = new HashMap();

    /* JADX INFO: compiled from: MusicApp */
    public static class a<K, V> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final i f11662a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public ArrayList f11663b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public a<K, V> f11664c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        public a<K, V> f11665d;

        public a() {
            this(null);
        }

        public a(i iVar) {
            this.f11665d = this;
            this.f11664c = this;
            this.f11662a = iVar;
        }
    }

    public final V a(K k10) {
        a aVar;
        HashMap map = this.f11661b;
        a aVar2 = (a) map.get(k10);
        if (aVar2 == null) {
            a aVar3 = new a(k10);
            map.put(k10, aVar3);
            aVar = aVar3;
        } else {
            k10.a();
            aVar = aVar2;
        }
        a<K, V> aVar4 = aVar.f11665d;
        aVar4.f11664c = aVar.f11664c;
        aVar.f11664c.f11665d = aVar4;
        a<K, V> aVar5 = this.f11660a;
        aVar.f11665d = aVar5;
        a<K, V> aVar6 = aVar5.f11664c;
        aVar.f11664c = aVar6;
        aVar6.f11665d = aVar;
        aVar.f11665d.f11664c = aVar;
        ArrayList arrayList = aVar.f11663b;
        int size = arrayList != null ? arrayList.size() : 0;
        if (size > 0) {
            return (V) aVar.f11663b.remove(size - 1);
        }
        return null;
    }

    public final void b(K k10, V v9) {
        HashMap map = this.f11661b;
        a aVar = (a) map.get(k10);
        if (aVar == null) {
            aVar = new a(k10);
            aVar.f11664c = aVar;
            aVar.f11665d = aVar;
            a<K, V> aVar2 = this.f11660a;
            aVar.f11665d = aVar2.f11665d;
            aVar.f11664c = aVar2;
            aVar2.f11665d = aVar;
            aVar.f11665d.f11664c = aVar;
            map.put(k10, aVar);
        } else {
            k10.a();
        }
        if (aVar.f11663b == null) {
            aVar.f11663b = new ArrayList();
        }
        aVar.f11663b.add(v9);
    }

    public final V c() {
        a<K, V> aVar = this.f11660a;
        a aVar2 = aVar.f11665d;
        while (true) {
            V v9 = null;
            if (aVar2.equals(aVar)) {
                return null;
            }
            ArrayList arrayList = aVar2.f11663b;
            int size = arrayList != null ? arrayList.size() : 0;
            if (size > 0) {
                v9 = (V) aVar2.f11663b.remove(size - 1);
            }
            if (v9 != null) {
                return v9;
            }
            a<K, V> aVar3 = aVar2.f11665d;
            aVar3.f11664c = aVar2.f11664c;
            aVar2.f11664c.f11665d = aVar3;
            HashMap map = this.f11661b;
            i iVar = aVar2.f11662a;
            map.remove(iVar);
            iVar.a();
            aVar2 = aVar2.f11665d;
        }
    }

    public final String toString() {
        StringBuilder sb2 = new StringBuilder("GroupedLinkedMap( ");
        a<K, V> aVar = this.f11660a;
        a aVar2 = aVar.f11664c;
        boolean z10 = false;
        while (!aVar2.equals(aVar)) {
            sb2.append('{');
            sb2.append(aVar2.f11662a);
            sb2.append(':');
            ArrayList arrayList = aVar2.f11663b;
            sb2.append(arrayList != null ? arrayList.size() : 0);
            sb2.append("}, ");
            aVar2 = aVar2.f11664c;
            z10 = true;
        }
        if (z10) {
            sb2.delete(sb2.length() - 2, sb2.length());
        }
        sb2.append(" )");
        return sb2.toString();
    }
}
