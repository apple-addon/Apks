package p371Re;

import android.os.Bundle;
import java.util.EnumMap;
import java.util.Iterator;

/* JADX INFO: renamed from: Re.y1 */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public final class C5387y1 {

    /* JADX INFO: renamed from: c */
    public static final C5387y1 f18464c = new C5387y1(100);

    /* JADX INFO: renamed from: a */
    public final EnumMap<a, EnumC5115A1> f18465a;

    /* JADX INFO: renamed from: b */
    public final int f18466b;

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

    public C5387y1(EnumMap<a, EnumC5115A1> enumMap, int i10) {
        EnumMap<a, EnumC5115A1> enumMap2 = new EnumMap<>(a.class);
        this.f18465a = enumMap2;
        enumMap2.putAll(enumMap);
        this.f18466b = i10;
    }

    /* JADX INFO: renamed from: a */
    public static char m8001a(EnumC5115A1 enumC5115A1) {
        if (enumC5115A1 == null) {
            return '-';
        }
        int iOrdinal = enumC5115A1.ordinal();
        if (iOrdinal == 1) {
            return '+';
        }
        if (iOrdinal != 2) {
            return iOrdinal != 3 ? '-' : '1';
        }
        return '0';
    }

    /* JADX INFO: renamed from: b */
    public static C5387y1 m8002b(int i10, Bundle bundle) {
        if (bundle == null) {
            return new C5387y1(i10);
        }
        EnumMap enumMap = new EnumMap(a.class);
        for (a aVar : EnumC5392z1.STORAGE.zzd) {
            enumMap.put(aVar, m8005f(bundle.getString(aVar.zze)));
        }
        return new C5387y1(enumMap, i10);
    }

    /* JADX INFO: renamed from: c */
    public static C5387y1 m8003c(int i10, String str) {
        EnumMap enumMap = new EnumMap(a.class);
        if (str == null) {
            str = "";
        }
        a[] aVarArrM8021a = EnumC5392z1.STORAGE.m8021a();
        for (int i11 = 0; i11 < aVarArrM8021a.length; i11++) {
            a aVar = aVarArrM8021a[i11];
            int i12 = i11 + 2;
            if (i12 < str.length()) {
                enumMap.put(aVar, m8004e(str.charAt(i12)));
            } else {
                enumMap.put(aVar, EnumC5115A1.UNINITIALIZED);
            }
        }
        return new C5387y1(enumMap, i10);
    }

    /* JADX INFO: renamed from: e */
    public static EnumC5115A1 m8004e(char c10) {
        if (c10 == '+') {
            return EnumC5115A1.POLICY;
        }
        if (c10 != '0') {
            return c10 != '1' ? EnumC5115A1.UNINITIALIZED : EnumC5115A1.GRANTED;
        }
        return EnumC5115A1.DENIED;
    }

    /* JADX INFO: renamed from: f */
    public static EnumC5115A1 m8005f(String str) {
        if (str == null) {
            return EnumC5115A1.UNINITIALIZED;
        }
        if (str.equals("granted")) {
            return EnumC5115A1.GRANTED;
        }
        return str.equals("denied") ? EnumC5115A1.DENIED : EnumC5115A1.UNINITIALIZED;
    }

    /* JADX INFO: renamed from: g */
    public static String m8006g(int i10) {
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

    /* JADX INFO: renamed from: h */
    public static boolean m8007h(int i10, int i11) {
        if (i10 == -20 && i11 == -30) {
            return true;
        }
        return (i10 == -30 && i11 == -20) || i10 == i11 || i10 < i11;
    }

    /* JADX WARN: Code duplicated, block: B:16:0x0035  */
    /* JADX INFO: renamed from: d */
    public final C5387y1 m8008d(C5387y1 c5387y1) {
        EnumMap enumMap = new EnumMap(a.class);
        for (a aVar : EnumC5392z1.STORAGE.zzd) {
            EnumC5115A1 enumC5115A1 = this.f18465a.get(aVar);
            EnumC5115A1 enumC5115A2 = c5387y1.f18465a.get(aVar);
            if (enumC5115A1 == null) {
                enumC5115A1 = enumC5115A2;
            } else if (enumC5115A2 != null) {
                EnumC5115A1 enumC5115A3 = EnumC5115A1.UNINITIALIZED;
                if (enumC5115A1 == enumC5115A3) {
                    enumC5115A1 = enumC5115A2;
                } else if (enumC5115A2 != enumC5115A3) {
                    EnumC5115A1 enumC5115A4 = EnumC5115A1.POLICY;
                    if (enumC5115A1 == enumC5115A4) {
                        enumC5115A1 = enumC5115A2;
                    } else if (enumC5115A2 != enumC5115A4) {
                        EnumC5115A1 enumC5115A5 = EnumC5115A1.DENIED;
                        enumC5115A1 = (enumC5115A1 == enumC5115A5 || enumC5115A2 == enumC5115A5) ? enumC5115A5 : EnumC5115A1.GRANTED;
                    }
                }
            }
            if (enumC5115A1 != null) {
                enumMap.put(aVar, enumC5115A1);
            }
        }
        return new C5387y1(enumMap, 100);
    }

    public final boolean equals(Object obj) {
        if (!(obj instanceof C5387y1)) {
            return false;
        }
        C5387y1 c5387y1 = (C5387y1) obj;
        for (a aVar : EnumC5392z1.STORAGE.zzd) {
            if (this.f18465a.get(aVar) != c5387y1.f18465a.get(aVar)) {
                return false;
            }
        }
        return this.f18466b == c5387y1.f18466b;
    }

    public final int hashCode() {
        int iHashCode = this.f18466b * 17;
        Iterator<EnumC5115A1> it = this.f18465a.values().iterator();
        while (it.hasNext()) {
            iHashCode = (iHashCode * 31) + it.next().hashCode();
        }
        return iHashCode;
    }

    /* JADX INFO: renamed from: i */
    public final boolean m8009i(a aVar) {
        return this.f18465a.get(aVar) != EnumC5115A1.DENIED;
    }

    /* JADX INFO: renamed from: j */
    public final C5387y1 m8010j(C5387y1 c5387y1) {
        EnumMap enumMap = new EnumMap(a.class);
        for (a aVar : EnumC5392z1.STORAGE.zzd) {
            EnumC5115A1 enumC5115A1 = this.f18465a.get(aVar);
            if (enumC5115A1 == EnumC5115A1.UNINITIALIZED) {
                enumC5115A1 = c5387y1.f18465a.get(aVar);
            }
            if (enumC5115A1 != null) {
                enumMap.put(aVar, enumC5115A1);
            }
        }
        return new C5387y1(enumMap, this.f18466b);
    }

    /* JADX WARN: Code duplicated, block: B:16:0x0032  */
    /* JADX INFO: renamed from: k */
    public final String m8011k() {
        int iOrdinal;
        StringBuilder sb2 = new StringBuilder("G1");
        for (a aVar : EnumC5392z1.STORAGE.m8021a()) {
            EnumC5115A1 enumC5115A1 = this.f18465a.get(aVar);
            char c10 = '-';
            if (enumC5115A1 != null && (iOrdinal = enumC5115A1.ordinal()) != 0) {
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

    /* JADX INFO: renamed from: l */
    public final String m8012l() {
        StringBuilder sb2 = new StringBuilder("G1");
        for (a aVar : EnumC5392z1.STORAGE.m8021a()) {
            sb2.append(m8001a(this.f18465a.get(aVar)));
        }
        return sb2.toString();
    }

    /* JADX INFO: renamed from: m */
    public final boolean m8013m() {
        return m8009i(a.ANALYTICS_STORAGE);
    }

    public final String toString() {
        StringBuilder sb2 = new StringBuilder("source=");
        sb2.append(m8006g(this.f18466b));
        for (a aVar : EnumC5392z1.STORAGE.zzd) {
            sb2.append(",");
            sb2.append(aVar.zze);
            sb2.append("=");
            EnumC5115A1 enumC5115A1 = this.f18465a.get(aVar);
            if (enumC5115A1 == null) {
                enumC5115A1 = EnumC5115A1.UNINITIALIZED;
            }
            sb2.append(enumC5115A1);
        }
        return sb2.toString();
    }

    public C5387y1(int i10) {
        EnumMap<a, EnumC5115A1> enumMap = new EnumMap<>(a.class);
        this.f18465a = enumMap;
        a aVar = a.AD_STORAGE;
        EnumC5115A1 enumC5115A1 = EnumC5115A1.UNINITIALIZED;
        enumMap.put(aVar, enumC5115A1);
        enumMap.put(a.ANALYTICS_STORAGE, enumC5115A1);
        this.f18466b = i10;
    }
}
