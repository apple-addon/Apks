package p957xg;

import java.util.HashMap;
import java.util.Map;

/* JADX INFO: renamed from: xg.e */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public final class C25124e {

    /* JADX INFO: renamed from: a */
    public final HashMap f85718a = new HashMap();

    /* JADX INFO: renamed from: b */
    public final int f85719b = 64;

    /* JADX INFO: renamed from: c */
    public final int f85720c;

    public C25124e(int i10) {
        this.f85720c = i10;
    }

    /* JADX INFO: renamed from: a */
    public static String m31255a(int i10, String str) {
        if (str != null) {
            str = str.trim();
            if (str.length() > i10) {
                return str.substring(0, i10);
            }
        }
        return str;
    }

    /* JADX INFO: renamed from: b */
    public final synchronized boolean m31256b(String str, String str2) {
        boolean zEquals;
        try {
            if (str == null) {
                throw new IllegalArgumentException("Custom attribute key must not be null.");
            }
            String strM31255a = m31255a(this.f85720c, str);
            if (this.f85718a.size() >= this.f85719b && !this.f85718a.containsKey(strM31255a)) {
                return false;
            }
            String strM31255a2 = m31255a(this.f85720c, str2);
            String str3 = (String) this.f85718a.get(strM31255a);
            if (str3 == null) {
                zEquals = strM31255a2 == null;
            } else {
                zEquals = str3.equals(strM31255a2);
            }
            if (zEquals) {
                return false;
            }
            HashMap map = this.f85718a;
            if (str2 == null) {
                strM31255a2 = "";
            }
            map.put(strM31255a, strM31255a2);
            return true;
        } catch (Throwable th2) {
            throw th2;
        }
    }

    /* JADX INFO: renamed from: c */
    public final synchronized void m31257c(Map<String, String> map) {
        try {
            for (Map.Entry<String, String> entry : map.entrySet()) {
                String key = entry.getKey();
                if (key == null) {
                    throw new IllegalArgumentException("Custom attribute key must not be null.");
                }
                String strM31255a = m31255a(this.f85720c, key);
                if (this.f85718a.size() < this.f85719b || this.f85718a.containsKey(strM31255a)) {
                    String value = entry.getValue();
                    this.f85718a.put(strM31255a, value == null ? "" : m31255a(this.f85720c, value));
                }
            }
        } catch (Throwable th2) {
            throw th2;
        }
    }
}
