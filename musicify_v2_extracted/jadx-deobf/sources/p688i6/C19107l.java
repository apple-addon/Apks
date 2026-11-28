package p688i6;

import bi.C10056H;
import bi.C10086y;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.Map;
import kotlin.Pair;
import kotlin.jvm.internal.C19981l;
import p150H.C1787a;
import p819pi.InterfaceC21665a;

/* JADX INFO: renamed from: i6.l */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final class C19107l implements Iterable<Pair<? extends String, ? extends b>>, InterfaceC21665a {

    /* JADX INFO: renamed from: b */
    public static final C19107l f61218b = new C19107l();

    /* JADX INFO: renamed from: a */
    public final Map<String, b> f61219a;

    /* JADX INFO: renamed from: i6.l$b */
    /* JADX INFO: compiled from: MusicApp */
    public static final class b {

        /* JADX INFO: renamed from: a */
        public final Object f61221a;

        /* JADX INFO: renamed from: b */
        public final String f61222b;

        public b(Object obj, String str) {
            this.f61221a = obj;
            this.f61222b = str;
        }

        public final boolean equals(Object obj) {
            if (this == obj) {
                return true;
            }
            if (!(obj instanceof b)) {
                return false;
            }
            b bVar = (b) obj;
            return C19981l.m26521c(this.f61221a, bVar.f61221a) && C19981l.m26521c(this.f61222b, bVar.f61222b);
        }

        public final int hashCode() {
            Object obj = this.f61221a;
            int iHashCode = (obj != null ? obj.hashCode() : 0) * 31;
            String str = this.f61222b;
            return iHashCode + (str != null ? str.hashCode() : 0);
        }

        public final String toString() {
            StringBuilder sb2 = new StringBuilder("Entry(value=");
            sb2.append(this.f61221a);
            sb2.append(", memoryCacheKey=");
            return C1787a.m3020f(sb2, this.f61222b, ')');
        }
    }

    public C19107l(Map<String, b> map) {
        this.f61219a = map;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof C19107l) {
            return C19981l.m26521c(this.f61219a, ((C19107l) obj).f61219a);
        }
        return false;
    }

    public final int hashCode() {
        return this.f61219a.hashCode();
    }

    @Override // java.lang.Iterable
    public final Iterator<Pair<? extends String, ? extends b>> iterator() {
        Map<String, b> map = this.f61219a;
        ArrayList arrayList = new ArrayList(map.size());
        for (Map.Entry<String, b> entry : map.entrySet()) {
            arrayList.add(new Pair(entry.getKey(), entry.getValue()));
        }
        return arrayList.iterator();
    }

    public final String toString() {
        return "Parameters(entries=" + this.f61219a + ')';
    }

    /* JADX INFO: renamed from: i6.l$a */
    /* JADX INFO: compiled from: MusicApp */
    public static final class a {

        /* JADX INFO: renamed from: a */
        public final LinkedHashMap f61220a;

        public a() {
            this.f61220a = new LinkedHashMap();
        }

        public a(C19107l c19107l) {
            this.f61220a = C10056H.m14321B(c19107l.f61219a);
        }
    }

    public C19107l() {
        this(C10086y.f36820a);
    }
}
