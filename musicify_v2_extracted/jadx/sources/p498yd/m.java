package p498yd;

import Bd.u;
import java.util.HashMap;
import java.util.Map;
import p303od.g;
import p303od.l;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final class m {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final a[] f85243a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final int f85244b;

    /* JADX INFO: compiled from: MusicApp */
    public static final class a {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final l<Object> f85245a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public final a f85246b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public final Class<?> f85247c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        public final g f85248d;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        public final boolean f85249e;

        public a(a aVar, u uVar, l<Object> lVar) {
            this.f85246b = aVar;
            this.f85245a = lVar;
            this.f85249e = uVar.f1287d;
            this.f85247c = uVar.f1285b;
            this.f85248d = uVar.f1286c;
        }
    }

    public m(HashMap map) {
        int size = map.size();
        int i10 = 8;
        while (i10 < (size <= 64 ? size + size : size + (size >> 2))) {
            i10 += i10;
        }
        this.f85244b = i10 - 1;
        a[] aVarArr = new a[i10];
        for (Map.Entry entry : map.entrySet()) {
            u uVar = (u) entry.getKey();
            int i11 = uVar.f1284a & this.f85244b;
            aVarArr[i11] = new a(aVarArr[i11], uVar, (l) entry.getValue());
        }
        this.f85243a = aVarArr;
    }

    public final l<Object> a(Class<?> cls) {
        a aVar = this.f85243a[cls.getName().hashCode() & this.f85244b];
        if (aVar == null) {
            return null;
        }
        if (aVar.f85247c == cls && !aVar.f85249e) {
            return aVar.f85245a;
        }
        while (true) {
            aVar = aVar.f85246b;
            if (aVar == null) {
                return null;
            }
            if (aVar.f85247c == cls && !aVar.f85249e) {
                return aVar.f85245a;
            }
        }
    }

    public final l<Object> b(g gVar) {
        a aVar = this.f85243a[(gVar.f67371c - 1) & this.f85244b];
        if (aVar == null) {
            return null;
        }
        if (!aVar.f85249e && gVar.equals(aVar.f85248d)) {
            return aVar.f85245a;
        }
        while (true) {
            aVar = aVar.f85246b;
            if (aVar == null) {
                return null;
            }
            if (!aVar.f85249e && gVar.equals(aVar.f85248d)) {
                return aVar.f85245a;
            }
        }
    }
}
