package Ak;

import java.lang.annotation.Annotation;
import java.lang.reflect.Method;
import java.lang.reflect.Type;
import java.util.LinkedHashSet;
import java.util.regex.Matcher;
import java.util.regex.Pattern;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public final class D {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final Method f588a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final jk.u f589b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final String f590c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final String f591d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final jk.t f592e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final jk.w f593f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final boolean f594g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final boolean f595h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public final boolean f596i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public final z<?>[] f597j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public final boolean f598k;

    /* JADX INFO: compiled from: MusicApp */
    public static final class a {

        /* JADX INFO: renamed from: x, reason: collision with root package name */
        public static final Pattern f599x = Pattern.compile("\\{([a-zA-Z][a-zA-Z0-9_-]*)\\}");

        /* JADX INFO: renamed from: y, reason: collision with root package name */
        public static final Pattern f600y = Pattern.compile("[a-zA-Z][a-zA-Z0-9_-]*");

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final G f601a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public final Method f602b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public final Annotation[] f603c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        public final Annotation[][] f604d;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        public final Type[] f605e;

        /* JADX INFO: renamed from: f, reason: collision with root package name */
        public boolean f606f;

        /* JADX INFO: renamed from: g, reason: collision with root package name */
        public boolean f607g;

        /* JADX INFO: renamed from: h, reason: collision with root package name */
        public boolean f608h;

        /* JADX INFO: renamed from: i, reason: collision with root package name */
        public boolean f609i;

        /* JADX INFO: renamed from: j, reason: collision with root package name */
        public boolean f610j;

        /* JADX INFO: renamed from: k, reason: collision with root package name */
        public boolean f611k;
        public boolean l;

        /* JADX INFO: renamed from: m, reason: collision with root package name */
        public boolean f612m;

        /* JADX INFO: renamed from: n, reason: collision with root package name */
        public String f613n;

        /* JADX INFO: renamed from: o, reason: collision with root package name */
        public boolean f614o;

        /* JADX INFO: renamed from: p, reason: collision with root package name */
        public boolean f615p;

        /* JADX INFO: renamed from: q, reason: collision with root package name */
        public boolean f616q;

        /* JADX INFO: renamed from: r, reason: collision with root package name */
        public String f617r;

        /* JADX INFO: renamed from: s, reason: collision with root package name */
        public jk.t f618s;

        /* JADX INFO: renamed from: t, reason: collision with root package name */
        public jk.w f619t;

        /* JADX INFO: renamed from: u, reason: collision with root package name */
        public LinkedHashSet f620u;

        /* JADX INFO: renamed from: v, reason: collision with root package name */
        public z<?>[] f621v;
        public boolean w;

        public a(G g10, Method method) {
            this.f601a = g10;
            this.f602b = method;
            this.f603c = method.getAnnotations();
            this.f605e = method.getGenericParameterTypes();
            this.f604d = method.getParameterAnnotations();
        }

        public static Class<?> a(Class<?> cls) {
            if (Boolean.TYPE == cls) {
                return Boolean.class;
            }
            if (Byte.TYPE == cls) {
                return Byte.class;
            }
            if (Character.TYPE == cls) {
                return Character.class;
            }
            if (Double.TYPE == cls) {
                return Double.class;
            }
            if (Float.TYPE == cls) {
                return Float.class;
            }
            if (Integer.TYPE == cls) {
                return Integer.class;
            }
            if (Long.TYPE == cls) {
                return Long.class;
            }
            return Short.TYPE == cls ? Short.class : cls;
        }

        public final void b(String str, String str2, boolean z10) {
            String str3 = this.f613n;
            Method method = this.f602b;
            if (str3 != null) {
                throw K.j(method, null, "Only one HTTP method is allowed. Found: %s and %s.", str3, str);
            }
            this.f613n = str;
            this.f614o = z10;
            if (str2.isEmpty()) {
                return;
            }
            int iIndexOf = str2.indexOf(63);
            Pattern pattern = f599x;
            if (iIndexOf != -1 && iIndexOf < str2.length() - 1) {
                String strSubstring = str2.substring(iIndexOf + 1);
                if (pattern.matcher(strSubstring).find()) {
                    throw K.j(method, null, "URL query string \"%s\" must not have replace block. For dynamic query parameters use @Query.", strSubstring);
                }
            }
            this.f617r = str2;
            Matcher matcher = pattern.matcher(str2);
            LinkedHashSet linkedHashSet = new LinkedHashSet();
            while (matcher.find()) {
                linkedHashSet.add(matcher.group(1));
            }
            this.f620u = linkedHashSet;
        }

        public final void c(int i10, Type type) {
            if (K.g(type)) {
                throw K.k(this.f602b, i10, "Parameter type must not include a type variable or wildcard: %s", type);
            }
        }
    }

    public D(a aVar) {
        this.f588a = aVar.f602b;
        this.f589b = aVar.f601a.f628c;
        this.f590c = aVar.f613n;
        this.f591d = aVar.f617r;
        this.f592e = aVar.f618s;
        this.f593f = aVar.f619t;
        this.f594g = aVar.f614o;
        this.f595h = aVar.f615p;
        this.f596i = aVar.f616q;
        this.f597j = aVar.f621v;
        this.f598k = aVar.w;
    }
}
