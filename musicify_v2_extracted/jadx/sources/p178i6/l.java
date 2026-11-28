package p178i6;

import H.C1151a;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.Map;
import kotlin.Pair;
import p042bi.H;
import p042bi.y;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final class l implements Iterable<Pair<? extends String, ? extends b>>, p328pi.a {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public static final l f59650b = new l();

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final Map<String, b> f59651a;

    /* JADX INFO: compiled from: MusicApp */
    public static final class b {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final Object f59653a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public final String f59654b;

        public b(Object obj, String str) {
            this.f59653a = obj;
            this.f59654b = str;
        }

        public final boolean equals(Object obj) {
            if (this == obj) {
                return true;
            }
            if (!(obj instanceof b)) {
                return false;
            }
            b bVar = (b) obj;
            return kotlin.jvm.internal.l.c(this.f59653a, bVar.f59653a) && kotlin.jvm.internal.l.c(this.f59654b, bVar.f59654b);
        }

        public final int hashCode() {
            Object obj = this.f59653a;
            int iHashCode = (obj != null ? obj.hashCode() : 0) * 31;
            String str = this.f59654b;
            return iHashCode + (str != null ? str.hashCode() : 0);
        }

        public final String toString() {
            StringBuilder sb2 = new StringBuilder("Entry(value=");
            sb2.append(this.f59653a);
            sb2.append(", memoryCacheKey=");
            return C1151a.f(sb2, this.f59654b, ')');
        }
    }

    public l(Map<String, b> map) {
        this.f59651a = map;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof l) {
            return kotlin.jvm.internal.l.c(this.f59651a, ((l) obj).f59651a);
        }
        return false;
    }

    public final int hashCode() {
        return this.f59651a.hashCode();
    }

    @Override // java.lang.Iterable
    public final Iterator<Pair<? extends String, ? extends b>> iterator() {
        Map<String, b> map = this.f59651a;
        ArrayList arrayList = new ArrayList(map.size());
        for (Map.Entry<String, b> entry : map.entrySet()) {
            arrayList.add(new Pair(entry.getKey(), entry.getValue()));
        }
        return arrayList.iterator();
    }

    public final String toString() {
        return "Parameters(entries=" + this.f59651a + ')';
    }

    /* JADX INFO: compiled from: MusicApp */
    public static final class a {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final LinkedHashMap f59652a;

        public a() {
            this.f59652a = new LinkedHashMap();
        }

        public a(l lVar) {
            this.f59652a = H.B(lVar.f59651a);
        }
    }

    public l() {
        this(y.f36259a);
    }
}
