package p481xg;

import java.util.HashMap;
import java.util.Map;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public final class e {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final HashMap f83861a = new HashMap();

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final int f83862b = 64;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final int f83863c;

    public e(int i10) {
        this.f83863c = i10;
    }

    public static String a(int i10, String str) {
        if (str != null) {
            str = str.trim();
            if (str.length() > i10) {
                return str.substring(0, i10);
            }
        }
        return str;
    }

    public final synchronized boolean b(String str, String str2) {
        boolean zEquals;
        try {
            if (str == null) {
                throw new IllegalArgumentException("Custom attribute key must not be null.");
            }
            String strA = a(this.f83863c, str);
            if (this.f83861a.size() >= this.f83862b && !this.f83861a.containsKey(strA)) {
                return false;
            }
            String strA2 = a(this.f83863c, str2);
            String str3 = (String) this.f83861a.get(strA);
            if (str3 == null) {
                zEquals = strA2 == null;
            } else {
                zEquals = str3.equals(strA2);
            }
            if (zEquals) {
                return false;
            }
            HashMap map = this.f83861a;
            if (str2 == null) {
                strA2 = "";
            }
            map.put(strA, strA2);
            return true;
        } catch (Throwable th2) {
            throw th2;
        }
    }

    public final synchronized void c(Map<String, String> map) {
        try {
            for (Map.Entry<String, String> entry : map.entrySet()) {
                String key = entry.getKey();
                if (key == null) {
                    throw new IllegalArgumentException("Custom attribute key must not be null.");
                }
                String strA = a(this.f83863c, key);
                if (this.f83861a.size() < this.f83862b || this.f83861a.containsKey(strA)) {
                    String value = entry.getValue();
                    this.f83861a.put(strA, value == null ? "" : a(this.f83863c, value));
                }
            }
        } catch (Throwable th2) {
            throw th2;
        }
    }
}
