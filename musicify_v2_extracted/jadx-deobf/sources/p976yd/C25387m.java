package p976yd;

import java.util.HashMap;
import java.util.Map;
import p035Bd.C0372u;
import p798od.AbstractC21189g;
import p798od.AbstractC21194l;

/* JADX INFO: renamed from: yd.m */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final class C25387m {

    /* JADX INFO: renamed from: a */
    public final a[] f87137a;

    /* JADX INFO: renamed from: b */
    public final int f87138b;

    /* JADX INFO: renamed from: yd.m$a */
    /* JADX INFO: compiled from: MusicApp */
    public static final class a {

        /* JADX INFO: renamed from: a */
        public final AbstractC21194l<Object> f87139a;

        /* JADX INFO: renamed from: b */
        public final a f87140b;

        /* JADX INFO: renamed from: c */
        public final Class<?> f87141c;

        /* JADX INFO: renamed from: d */
        public final AbstractC21189g f87142d;

        /* JADX INFO: renamed from: e */
        public final boolean f87143e;

        public a(a aVar, C0372u c0372u, AbstractC21194l<Object> abstractC21194l) {
            this.f87140b = aVar;
            this.f87139a = abstractC21194l;
            this.f87143e = c0372u.f1270d;
            this.f87141c = c0372u.f1268b;
            this.f87142d = c0372u.f1269c;
        }
    }

    public C25387m(HashMap map) {
        int size = map.size();
        int i10 = 8;
        while (i10 < (size <= 64 ? size + size : size + (size >> 2))) {
            i10 += i10;
        }
        this.f87138b = i10 - 1;
        a[] aVarArr = new a[i10];
        for (Map.Entry entry : map.entrySet()) {
            C0372u c0372u = (C0372u) entry.getKey();
            int i11 = c0372u.f1267a & this.f87138b;
            aVarArr[i11] = new a(aVarArr[i11], c0372u, (AbstractC21194l) entry.getValue());
        }
        this.f87137a = aVarArr;
    }

    /* JADX INFO: renamed from: a */
    public final AbstractC21194l<Object> m31404a(Class<?> cls) {
        a aVar = this.f87137a[cls.getName().hashCode() & this.f87138b];
        if (aVar == null) {
            return null;
        }
        if (aVar.f87141c == cls && !aVar.f87143e) {
            return aVar.f87139a;
        }
        while (true) {
            aVar = aVar.f87140b;
            if (aVar == null) {
                return null;
            }
            if (aVar.f87141c == cls && !aVar.f87143e) {
                return aVar.f87139a;
            }
        }
    }

    /* JADX INFO: renamed from: b */
    public final AbstractC21194l<Object> m31405b(AbstractC21189g abstractC21189g) {
        a aVar = this.f87137a[(abstractC21189g.f69048c - 1) & this.f87138b];
        if (aVar == null) {
            return null;
        }
        if (!aVar.f87143e && abstractC21189g.equals(aVar.f87142d)) {
            return aVar.f87139a;
        }
        while (true) {
            aVar = aVar.f87140b;
            if (aVar == null) {
                return null;
            }
            if (!aVar.f87143e && abstractC21189g.equals(aVar.f87142d)) {
                return aVar.f87139a;
            }
        }
    }
}
