package p020Ak;

import java.lang.annotation.Annotation;
import java.lang.reflect.Method;
import java.lang.reflect.Type;
import java.util.LinkedHashSet;
import java.util.regex.Matcher;
import java.util.regex.Pattern;
import p721jk.C19599t;
import p721jk.C19600u;
import p721jk.C19602w;

/* JADX INFO: renamed from: Ak.D */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public final class C0175D {

    /* JADX INFO: renamed from: a */
    public final Method f563a;

    /* JADX INFO: renamed from: b */
    public final C19600u f564b;

    /* JADX INFO: renamed from: c */
    public final String f565c;

    /* JADX INFO: renamed from: d */
    public final String f566d;

    /* JADX INFO: renamed from: e */
    public final C19599t f567e;

    /* JADX INFO: renamed from: f */
    public final C19602w f568f;

    /* JADX INFO: renamed from: g */
    public final boolean f569g;

    /* JADX INFO: renamed from: h */
    public final boolean f570h;

    /* JADX INFO: renamed from: i */
    public final boolean f571i;

    /* JADX INFO: renamed from: j */
    public final AbstractC0208z<?>[] f572j;

    /* JADX INFO: renamed from: k */
    public final boolean f573k;

    /* JADX INFO: renamed from: Ak.D$a */
    /* JADX INFO: compiled from: MusicApp */
    public static final class a {

        /* JADX INFO: renamed from: x */
        public static final Pattern f574x = Pattern.compile("\\{([a-zA-Z][a-zA-Z0-9_-]*)\\}");

        /* JADX INFO: renamed from: y */
        public static final Pattern f575y = Pattern.compile("[a-zA-Z][a-zA-Z0-9_-]*");

        /* JADX INFO: renamed from: a */
        public final C0178G f576a;

        /* JADX INFO: renamed from: b */
        public final Method f577b;

        /* JADX INFO: renamed from: c */
        public final Annotation[] f578c;

        /* JADX INFO: renamed from: d */
        public final Annotation[][] f579d;

        /* JADX INFO: renamed from: e */
        public final Type[] f580e;

        /* JADX INFO: renamed from: f */
        public boolean f581f;

        /* JADX INFO: renamed from: g */
        public boolean f582g;

        /* JADX INFO: renamed from: h */
        public boolean f583h;

        /* JADX INFO: renamed from: i */
        public boolean f584i;

        /* JADX INFO: renamed from: j */
        public boolean f585j;

        /* JADX INFO: renamed from: k */
        public boolean f586k;

        /* JADX INFO: renamed from: l */
        public boolean f587l;

        /* JADX INFO: renamed from: m */
        public boolean f588m;

        /* JADX INFO: renamed from: n */
        public String f589n;

        /* JADX INFO: renamed from: o */
        public boolean f590o;

        /* JADX INFO: renamed from: p */
        public boolean f591p;

        /* JADX INFO: renamed from: q */
        public boolean f592q;

        /* JADX INFO: renamed from: r */
        public String f593r;

        /* JADX INFO: renamed from: s */
        public C19599t f594s;

        /* JADX INFO: renamed from: t */
        public C19602w f595t;

        /* JADX INFO: renamed from: u */
        public LinkedHashSet f596u;

        /* JADX INFO: renamed from: v */
        public AbstractC0208z<?>[] f597v;

        /* JADX INFO: renamed from: w */
        public boolean f598w;

        public a(C0178G c0178g, Method method) {
            this.f576a = c0178g;
            this.f577b = method;
            this.f578c = method.getAnnotations();
            this.f580e = method.getGenericParameterTypes();
            this.f579d = method.getParameterAnnotations();
        }

        /* JADX INFO: renamed from: a */
        public static Class<?> m348a(Class<?> cls) {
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

        /* JADX INFO: renamed from: b */
        public final void m349b(String str, String str2, boolean z10) {
            String str3 = this.f589n;
            Method method = this.f577b;
            if (str3 != null) {
                throw C0182K.m366j(method, null, "Only one HTTP method is allowed. Found: %s and %s.", str3, str);
            }
            this.f589n = str;
            this.f590o = z10;
            if (str2.isEmpty()) {
                return;
            }
            int iIndexOf = str2.indexOf(63);
            Pattern pattern = f574x;
            if (iIndexOf != -1 && iIndexOf < str2.length() - 1) {
                String strSubstring = str2.substring(iIndexOf + 1);
                if (pattern.matcher(strSubstring).find()) {
                    throw C0182K.m366j(method, null, "URL query string \"%s\" must not have replace block. For dynamic query parameters use @Query.", strSubstring);
                }
            }
            this.f593r = str2;
            Matcher matcher = pattern.matcher(str2);
            LinkedHashSet linkedHashSet = new LinkedHashSet();
            while (matcher.find()) {
                linkedHashSet.add(matcher.group(1));
            }
            this.f596u = linkedHashSet;
        }

        /* JADX INFO: renamed from: c */
        public final void m350c(int i10, Type type) {
            if (C0182K.m363g(type)) {
                throw C0182K.m367k(this.f577b, i10, "Parameter type must not include a type variable or wildcard: %s", type);
            }
        }
    }

    public C0175D(a aVar) {
        this.f563a = aVar.f577b;
        this.f564b = aVar.f576a.f605c;
        this.f565c = aVar.f589n;
        this.f566d = aVar.f593r;
        this.f567e = aVar.f594s;
        this.f568f = aVar.f595t;
        this.f569g = aVar.f590o;
        this.f570h = aVar.f591p;
        this.f571i = aVar.f592q;
        this.f572j = aVar.f597v;
        this.f573k = aVar.f598w;
    }
}
