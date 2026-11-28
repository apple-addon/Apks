package p306Oc;

import android.text.TextUtils;
import com.apple.android.music.storeapi.modelprivate.AppleHeaderName;
import java.util.Collections;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import p195J3.C2446B;

/* JADX INFO: renamed from: Oc.m */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final class C4456m implements InterfaceC4454k {

    /* JADX INFO: renamed from: b */
    public final Map<String, List<InterfaceC4455l>> f15148b;

    /* JADX INFO: renamed from: c */
    public volatile Map<String, String> f15149c;

    /* JADX INFO: renamed from: Oc.m$a */
    /* JADX INFO: compiled from: MusicApp */
    public static final class a {

        /* JADX INFO: renamed from: a */
        public static final Map<String, List<InterfaceC4455l>> f15150a;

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
            f15150a = Collections.unmodifiableMap(map);
        }
    }

    /* JADX INFO: renamed from: Oc.m$b */
    /* JADX INFO: compiled from: MusicApp */
    public static final class b implements InterfaceC4455l {

        /* JADX INFO: renamed from: a */
        public final String f15151a;

        public b(String str) {
            this.f15151a = str;
        }

        @Override // p306Oc.InterfaceC4455l
        /* JADX INFO: renamed from: a */
        public final String mo6785a() {
            return this.f15151a;
        }

        public final boolean equals(Object obj) {
            if (obj instanceof b) {
                return this.f15151a.equals(((b) obj).f15151a);
            }
            return false;
        }

        public final int hashCode() {
            return this.f15151a.hashCode();
        }

        public final String toString() {
            return C2446B.m3847a(new StringBuilder("StringHeaderFactory{value='"), this.f15151a, "'}");
        }
    }

    public C4456m(Map<String, List<InterfaceC4455l>> map) {
        this.f15148b = Collections.unmodifiableMap(map);
    }

    /* JADX INFO: renamed from: a */
    public final HashMap m6786a() {
        HashMap map = new HashMap();
        for (Map.Entry<String, List<InterfaceC4455l>> entry : this.f15148b.entrySet()) {
            List<InterfaceC4455l> value = entry.getValue();
            StringBuilder sb2 = new StringBuilder();
            int size = value.size();
            for (int i10 = 0; i10 < size; i10++) {
                String strMo6785a = value.get(i10).mo6785a();
                if (!TextUtils.isEmpty(strMo6785a)) {
                    sb2.append(strMo6785a);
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

    /* JADX INFO: renamed from: b */
    public final Map<String, String> m6787b() {
        if (this.f15149c == null) {
            synchronized (this) {
                try {
                    if (this.f15149c == null) {
                        this.f15149c = Collections.unmodifiableMap(m6786a());
                    }
                } catch (Throwable th2) {
                    throw th2;
                }
            }
        }
        return this.f15149c;
    }

    public final boolean equals(Object obj) {
        if (obj instanceof C4456m) {
            return this.f15148b.equals(((C4456m) obj).f15148b);
        }
        return false;
    }

    public final int hashCode() {
        return this.f15148b.hashCode();
    }

    public final String toString() {
        return "LazyHeaders{headers=" + this.f15148b + '}';
    }
}
