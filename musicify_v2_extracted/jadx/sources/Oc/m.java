package Oc;

import android.text.TextUtils;
import com.apple.android.music.storeapi.modelprivate.AppleHeaderName;
import java.util.Collections;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final class m implements k {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final Map<String, List<l>> f14959b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public volatile Map<String, String> f14960c;

    /* JADX INFO: compiled from: MusicApp */
    public static final class a {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public static final Map<String, List<l>> f14961a;

        static {
            String property = System.getProperty("http.agent");
            if (!TextUtils.isEmpty(property)) {
                int length = property.length();
                StringBuilder sb2 = new StringBuilder(property.length());
                for (int i10 = 0; i10 < length; i10++) {
                    char cCharAt = property.charAt(i10);
                    if ((cCharAt > 31 || cCharAt == '\t') && cCharAt < 127) {
                        sb2.append(cCharAt);
                    } else {
                        sb2.append('?');
                    }
                }
                property = sb2.toString();
            }
            HashMap map = new HashMap(2);
            if (!TextUtils.isEmpty(property)) {
                map.put(AppleHeaderName.UserAgent, Collections.singletonList(new b(property)));
            }
            f14961a = Collections.unmodifiableMap(map);
        }
    }

    /* JADX INFO: compiled from: MusicApp */
    public static final class b implements l {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final String f14962a;

        public b(String str) {
            this.f14962a = str;
        }

        @Override // Oc.l
        public final String a() {
            return this.f14962a;
        }

        public final boolean equals(Object obj) {
            if (obj instanceof b) {
                return this.f14962a.equals(((b) obj).f14962a);
            }
            return false;
        }

        public final int hashCode() {
            return this.f14962a.hashCode();
        }

        public final String toString() {
            return J3.B.a(new StringBuilder("StringHeaderFactory{value='"), this.f14962a, "'}");
        }
    }

    public m(Map<String, List<l>> map) {
        this.f14959b = Collections.unmodifiableMap(map);
    }

    public final HashMap a() {
        HashMap map = new HashMap();
        for (Map.Entry<String, List<l>> entry : this.f14959b.entrySet()) {
            List<l> value = entry.getValue();
            StringBuilder sb2 = new StringBuilder();
            int size = value.size();
            for (int i10 = 0; i10 < size; i10++) {
                String strA = value.get(i10).a();
                if (!TextUtils.isEmpty(strA)) {
                    sb2.append(strA);
                    if (i10 != value.size() - 1) {
                        sb2.append(',');
                    }
                }
            }
            String string = sb2.toString();
            if (!TextUtils.isEmpty(string)) {
                map.put(entry.getKey(), string);
            }
        }
        return map;
    }

    public final Map<String, String> b() {
        if (this.f14960c == null) {
            synchronized (this) {
                try {
                    if (this.f14960c == null) {
                        this.f14960c = Collections.unmodifiableMap(a());
                    }
                } catch (Throwable th2) {
                    throw th2;
                }
            }
        }
        return this.f14960c;
    }

    public final boolean equals(Object obj) {
        if (obj instanceof m) {
            return this.f14959b.equals(((m) obj).f14959b);
        }
        return false;
    }

    public final int hashCode() {
        return this.f14959b.hashCode();
    }

    public final String toString() {
        return "LazyHeaders{headers=" + this.f14959b + '}';
    }
}
