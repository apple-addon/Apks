package p062Ci;

import bi.C10076o;
import dj.C18164c;
import java.util.ArrayList;
import java.util.LinkedHashMap;
import java.util.List;
import kotlin.jvm.internal.C19981l;
import p149Gj.C1732w;
import p195J3.C2533x;

/* JADX INFO: renamed from: Ci.g */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public final class C0650g {

    /* JADX INFO: renamed from: c */
    public static final C0650g f2188c = new C0650g(C10076o.m14390t(AbstractC0649f.a.f2184c, AbstractC0649f.d.f2187c, AbstractC0649f.b.f2185c, AbstractC0649f.c.f2186c));

    /* JADX INFO: renamed from: a */
    public final List<AbstractC0649f> f2189a;

    /* JADX INFO: renamed from: b */
    public final LinkedHashMap f2190b;

    /* JADX INFO: renamed from: Ci.g$a */
    /* JADX INFO: compiled from: MusicApp */
    public static final class a {

        /* JADX INFO: renamed from: a */
        public final AbstractC0649f f2191a;

        /* JADX INFO: renamed from: b */
        public final int f2192b;

        public a(AbstractC0649f abstractC0649f, int i10) {
            this.f2191a = abstractC0649f;
            this.f2192b = i10;
        }

        public final boolean equals(Object obj) {
            if (this == obj) {
                return true;
            }
            if (!(obj instanceof a)) {
                return false;
            }
            a aVar = (a) obj;
            return C19981l.m26521c(this.f2191a, aVar.f2191a) && this.f2192b == aVar.f2192b;
        }

        public final int hashCode() {
            return Integer.hashCode(this.f2192b) + (this.f2191a.hashCode() * 31);
        }

        public final String toString() {
            StringBuilder sb2 = new StringBuilder("KindWithArity(kind=");
            sb2.append(this.f2191a);
            sb2.append(", arity=");
            return C2533x.m4043d(sb2, this.f2192b, ')');
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    public C0650g(List<? extends AbstractC0649f> list) {
        this.f2189a = list;
        LinkedHashMap linkedHashMap = new LinkedHashMap();
        for (Object obj : list) {
            C18164c c18164c = ((AbstractC0649f) obj).f2182a;
            Object arrayList = linkedHashMap.get(c18164c);
            if (arrayList == null) {
                arrayList = new ArrayList();
                linkedHashMap.put(c18164c, arrayList);
            }
            ((List) arrayList).add(obj);
        }
        this.f2190b = linkedHashMap;
    }

    /* JADX INFO: renamed from: a */
    public final a m1246a(C18164c packageFqName, String className) {
        Integer numValueOf;
        C19981l.m26525g(packageFqName, "packageFqName");
        C19981l.m26525g(className, "className");
        List<AbstractC0649f> list = (List) this.f2190b.get(packageFqName);
        if (list == null) {
            return null;
        }
        for (AbstractC0649f abstractC0649f : list) {
            int i10 = 0;
            if (C1732w.m2973E(className, abstractC0649f.f2183b, false)) {
                String strSubstring = className.substring(abstractC0649f.f2183b.length());
                C19981l.m26524f(strSubstring, "substring(...)");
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
                    return new a(abstractC0649f, numValueOf.intValue());
                }
            }
        }
        return null;
    }
}
