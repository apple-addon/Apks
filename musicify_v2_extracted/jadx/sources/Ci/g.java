package Ci;

import Gj.w;
import J3.C1366x;
import java.util.ArrayList;
import java.util.LinkedHashMap;
import java.util.List;
import kotlin.jvm.internal.l;
import p042bi.o;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public final class g {

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public static final g f2190c = new g(o.t(f.a.f2186c, f.d.f2189c, f.b.f2187c, f.c.f2188c));

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final List<f> f2191a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final LinkedHashMap f2192b;

    /* JADX INFO: compiled from: MusicApp */
    public static final class a {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final f f2193a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public final int f2194b;

        public a(f fVar, int i10) {
            this.f2193a = fVar;
            this.f2194b = i10;
        }

        public final boolean equals(Object obj) {
            if (this == obj) {
                return true;
            }
            if (!(obj instanceof a)) {
                return false;
            }
            a aVar = (a) obj;
            return l.c(this.f2193a, aVar.f2193a) && this.f2194b == aVar.f2194b;
        }

        public final int hashCode() {
            return Integer.hashCode(this.f2194b) + (this.f2193a.hashCode() * 31);
        }

        public final String toString() {
            StringBuilder sb2 = new StringBuilder("KindWithArity(kind=");
            sb2.append(this.f2193a);
            sb2.append(", arity=");
            return C1366x.d(sb2, this.f2194b, ')');
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    public g(List<? extends f> list) {
        this.f2191a = list;
        LinkedHashMap linkedHashMap = new LinkedHashMap();
        for (Object obj : list) {
            p087dj.c cVar = ((f) obj).f2184a;
            Object arrayList = linkedHashMap.get(cVar);
            if (arrayList == null) {
                arrayList = new ArrayList();
                linkedHashMap.put(cVar, arrayList);
            }
            ((List) arrayList).add(obj);
        }
        this.f2192b = linkedHashMap;
    }

    public final a a(p087dj.c packageFqName, String className) {
        Integer numValueOf;
        l.g(packageFqName, "packageFqName");
        l.g(className, "className");
        List<f> list = (List) this.f2192b.get(packageFqName);
        if (list == null) {
            return null;
        }
        for (f fVar : list) {
            int i10 = 0;
            if (w.E(className, fVar.f2185b, false)) {
                String strSubstring = className.substring(fVar.f2185b.length());
                l.f(strSubstring, "substring(...)");
                if (strSubstring.length() == 0) {
                    numValueOf = null;
                    break;
                }
                int length = strSubstring.length();
                int i11 = 0;
                while (true) {
                    if (i10 >= length) {
                        numValueOf = Integer.valueOf(i11);
                        break;
                    }
                    int iCharAt = strSubstring.charAt(i10) - '0';
                    if (iCharAt < 0 || iCharAt >= 10) {
                        numValueOf = null;
                        break;
                    }
                    i11 = (i11 * 10) + iCharAt;
                    i10++;
                }
                if (numValueOf != null) {
                    return new a(fVar, numValueOf.intValue());
                }
            }
        }
        return null;
    }
}
