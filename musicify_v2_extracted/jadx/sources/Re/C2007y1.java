package Re;

import android.os.Bundle;
import java.util.EnumMap;
import java.util.Iterator;

/* JADX INFO: renamed from: Re.y1, reason: case insensitive filesystem */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public final class C2007y1 {

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public static final C2007y1 f18228c = new C2007y1(100);

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final EnumMap<a, A1> f18229a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final int f18230b;

    /* JADX INFO: renamed from: Re.y1$a */
    /* JADX INFO: compiled from: MusicApp */
    public enum a {
        AD_STORAGE("ad_storage"),
        ANALYTICS_STORAGE("analytics_storage"),
        AD_USER_DATA("ad_user_data"),
        AD_PERSONALIZATION("ad_personalization");

        public final String zze;

        a(String str) {
            this.zze = str;
        }
    }

    public C2007y1(EnumMap<a, A1> enumMap, int i10) {
        EnumMap<a, A1> enumMap2 = new EnumMap<>(a.class);
        this.f18229a = enumMap2;
        enumMap2.putAll(enumMap);
        this.f18230b = i10;
    }

    public static char a(A1 a10) {
        if (a10 == null) {
            return '-';
        }
        int iOrdinal = a10.ordinal();
        if (iOrdinal == 1) {
            return '+';
        }
        if (iOrdinal != 2) {
            return iOrdinal != 3 ? '-' : '1';
        }
        return '0';
    }

    public static C2007y1 b(int i10, Bundle bundle) {
        if (bundle == null) {
            return new C2007y1(i10);
        }
        EnumMap enumMap = new EnumMap(a.class);
        for (a aVar : EnumC2012z1.STORAGE.zzd) {
            enumMap.put(aVar, f(bundle.getString(aVar.zze)));
        }
        return new C2007y1(enumMap, i10);
    }

    public static C2007y1 c(int i10, String str) {
        EnumMap enumMap = new EnumMap(a.class);
        if (str == null) {
            str = "";
        }
        a[] aVarArrA = EnumC2012z1.STORAGE.a();
        for (int i11 = 0; i11 < aVarArrA.length; i11++) {
            a aVar = aVarArrA[i11];
            int i12 = i11 + 2;
            if (i12 < str.length()) {
                enumMap.put(aVar, e(str.charAt(i12)));
            } else {
                enumMap.put(aVar, A1.UNINITIALIZED);
            }
        }
        return new C2007y1(enumMap, i10);
    }

    public static A1 e(char c10) {
        if (c10 == '+') {
            return A1.POLICY;
        }
        if (c10 != '0') {
            return c10 != '1' ? A1.UNINITIALIZED : A1.GRANTED;
        }
        return A1.DENIED;
    }

    public static A1 f(String str) {
        if (str == null) {
            return A1.UNINITIALIZED;
        }
        if (str.equals("granted")) {
            return A1.GRANTED;
        }
        return str.equals("denied") ? A1.DENIED : A1.UNINITIALIZED;
    }

    public static String g(int i10) {
        if (i10 == -30) {
            return "TCF";
        }
        if (i10 == -20) {
            return "API";
        }
        if (i10 == -10) {
            return "MANIFEST";
        }
        if (i10 == 0) {
            return "1P_API";
        }
        if (i10 == 30) {
            return "1P_INIT";
        }
        if (i10 != 90) {
            return i10 != 100 ? "OTHER" : "UNKNOWN";
        }
        return "REMOTE_CONFIG";
    }

    public static boolean h(int i10, int i11) {
        if (i10 == -20 && i11 == -30) {
            return true;
        }
        return (i10 == -30 && i11 == -20) || i10 == i11 || i10 < i11;
    }

    /* JADX WARN: Code duplicated, block: B:16:0x0035  */
    public final C2007y1 d(C2007y1 c2007y1) {
        EnumMap enumMap = new EnumMap(a.class);
        for (a aVar : EnumC2012z1.STORAGE.zzd) {
            A1 a10 = this.f18229a.get(aVar);
            A1 a11 = c2007y1.f18229a.get(aVar);
            if (a10 == null) {
                a10 = a11;
            } else if (a11 != null) {
                A1 a12 = A1.UNINITIALIZED;
                if (a10 == a12) {
                    a10 = a11;
                } else if (a11 != a12) {
                    A1 a13 = A1.POLICY;
                    if (a10 == a13) {
                        a10 = a11;
                    } else if (a11 != a13) {
                        A1 a14 = A1.DENIED;
                        a10 = (a10 == a14 || a11 == a14) ? a14 : A1.GRANTED;
                    }
                }
            }
            if (a10 != null) {
                enumMap.put(aVar, a10);
            }
        }
        return new C2007y1(enumMap, 100);
    }

    public final boolean equals(Object obj) {
        if (!(obj instanceof C2007y1)) {
            return false;
        }
        C2007y1 c2007y1 = (C2007y1) obj;
        for (a aVar : EnumC2012z1.STORAGE.zzd) {
            if (this.f18229a.get(aVar) != c2007y1.f18229a.get(aVar)) {
                return false;
            }
        }
        return this.f18230b == c2007y1.f18230b;
    }

    public final int hashCode() {
        int iHashCode = this.f18230b * 17;
        Iterator<A1> it = this.f18229a.values().iterator();
        while (it.hasNext()) {
            iHashCode = (iHashCode * 31) + it.next().hashCode();
        }
        return iHashCode;
    }

    public final boolean i(a aVar) {
        return this.f18229a.get(aVar) != A1.DENIED;
    }

    public final C2007y1 j(C2007y1 c2007y1) {
        EnumMap enumMap = new EnumMap(a.class);
        for (a aVar : EnumC2012z1.STORAGE.zzd) {
            A1 a10 = this.f18229a.get(aVar);
            if (a10 == A1.UNINITIALIZED) {
                a10 = c2007y1.f18229a.get(aVar);
            }
            if (a10 != null) {
                enumMap.put(aVar, a10);
            }
        }
        return new C2007y1(enumMap, this.f18230b);
    }

    /* JADX WARN: Code duplicated, block: B:16:0x0032  */
    public final String k() {
        int iOrdinal;
        StringBuilder sb2 = new StringBuilder("G1");
        for (a aVar : EnumC2012z1.STORAGE.a()) {
            A1 a10 = this.f18229a.get(aVar);
            char c10 = '-';
            if (a10 != null && (iOrdinal = a10.ordinal()) != 0) {
                if (iOrdinal == 1) {
                    c10 = '1';
                } else if (iOrdinal == 2) {
                    c10 = '0';
                } else if (iOrdinal == 3) {
                    c10 = '1';
                }
            }
            sb2.append(c10);
        }
        return sb2.toString();
    }

    public final String l() {
        StringBuilder sb2 = new StringBuilder("G1");
        for (a aVar : EnumC2012z1.STORAGE.a()) {
            sb2.append(a(this.f18229a.get(aVar)));
        }
        return sb2.toString();
    }

    public final boolean m() {
        return i(a.ANALYTICS_STORAGE);
    }

    public final String toString() {
        StringBuilder sb2 = new StringBuilder("source=");
        sb2.append(g(this.f18230b));
        for (a aVar : EnumC2012z1.STORAGE.zzd) {
            sb2.append(",");
            sb2.append(aVar.zze);
            sb2.append("=");
            A1 a10 = this.f18229a.get(aVar);
            if (a10 == null) {
                a10 = A1.UNINITIALIZED;
            }
            sb2.append(a10);
        }
        return sb2.toString();
    }

    public C2007y1(int i10) {
        EnumMap<a, A1> enumMap = new EnumMap<>(a.class);
        this.f18229a = enumMap;
        a aVar = a.AD_STORAGE;
        A1 a10 = A1.UNINITIALIZED;
        enumMap.put(aVar, a10);
        enumMap.put(a.ANALYTICS_STORAGE, a10);
        this.f18230b = i10;
    }
}
