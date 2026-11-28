package Ak;

import java.io.IOException;
import java.lang.reflect.Method;
import java.util.Map;
import java.util.Objects;
import wk.C6716f;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public abstract class z<T> {

    /* JADX INFO: compiled from: MusicApp */
    public static final class a<T> extends z<T> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final Method f711a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public final int f712b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public final InterfaceC0954h<T, jk.C> f713c;

        public a(Method method, int i10, InterfaceC0954h<T, jk.C> interfaceC0954h) {
            this.f711a = method;
            this.f712b = i10;
            this.f713c = interfaceC0954h;
        }

        @Override // Ak.z
        public final void a(C c10, T t9) {
            Method method = this.f711a;
            int i10 = this.f712b;
            if (t9 == null) {
                throw K.k(method, i10, "Body parameter value must not be null.", new Object[0]);
            }
            try {
                c10.f585k = this.f713c.convert(t9);
            } catch (IOException e10) {
                throw K.l(method, e10, i10, "Unable to convert " + t9 + " to RequestBody", new Object[0]);
            }
        }
    }

    /* JADX INFO: compiled from: MusicApp */
    public static final class b<T> extends z<T> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final String f714a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public final C0948b.d f715b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public final boolean f716c;

        public b(String str, boolean z10) {
            C0948b.d dVar = C0948b.d.f645a;
            Objects.requireNonNull(str, "name == null");
            this.f714a = str;
            this.f715b = dVar;
            this.f716c = z10;
        }

        @Override // Ak.z
        public final void a(C c10, T t9) throws IOException {
            if (t9 == null) {
                return;
            }
            this.f715b.getClass();
            String string = t9.toString();
            if (string == null) {
                return;
            }
            c10.a(this.f714a, string, this.f716c);
        }
    }

    /* JADX INFO: compiled from: MusicApp */
    public static final class c<T> extends z<Map<String, T>> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final Method f717a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public final int f718b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public final boolean f719c;

        public c(int i10, Method method, boolean z10) {
            this.f717a = method;
            this.f718b = i10;
            this.f719c = z10;
        }

        @Override // Ak.z
        public final void a(C c10, Object obj) throws IOException {
            Map map = (Map) obj;
            Method method = this.f717a;
            int i10 = this.f718b;
            if (map == null) {
                throw K.k(method, i10, "Field map was null.", new Object[0]);
            }
            for (Map.Entry entry : map.entrySet()) {
                String str = (String) entry.getKey();
                if (str == null) {
                    throw K.k(method, i10, "Field map contained null key.", new Object[0]);
                }
                Object value = entry.getValue();
                if (value == null) {
                    throw K.k(method, i10, F9.j.c("Field map contained null value for key '", str, "'."), new Object[0]);
                }
                String string = value.toString();
                if (string == null) {
                    throw K.k(method, i10, "Field map value '" + value + "' converted to null by " + C0948b.d.class.getName() + " for key '" + str + "'.", new Object[0]);
                }
                c10.a(str, string, this.f719c);
            }
        }
    }

    /* JADX INFO: compiled from: MusicApp */
    public static final class d<T> extends z<T> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final String f720a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public final C0948b.d f721b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public final boolean f722c;

        public d(String str, boolean z10) {
            C0948b.d dVar = C0948b.d.f645a;
            Objects.requireNonNull(str, "name == null");
            this.f720a = str;
            this.f721b = dVar;
            this.f722c = z10;
        }

        @Override // Ak.z
        public final void a(C c10, T t9) throws IOException {
            if (t9 == null) {
                return;
            }
            this.f721b.getClass();
            String string = t9.toString();
            if (string == null) {
                return;
            }
            c10.b(this.f720a, string, this.f722c);
        }
    }

    /* JADX INFO: compiled from: MusicApp */
    public static final class e<T> extends z<Map<String, T>> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final Method f723a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public final int f724b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public final boolean f725c;

        public e(int i10, Method method, boolean z10) {
            this.f723a = method;
            this.f724b = i10;
            this.f725c = z10;
        }

        @Override // Ak.z
        public final void a(C c10, Object obj) throws IOException {
            Map map = (Map) obj;
            Method method = this.f723a;
            int i10 = this.f724b;
            if (map == null) {
                throw K.k(method, i10, "Header map was null.", new Object[0]);
            }
            for (Map.Entry entry : map.entrySet()) {
                String str = (String) entry.getKey();
                if (str == null) {
                    throw K.k(method, i10, "Header map contained null key.", new Object[0]);
                }
                Object value = entry.getValue();
                if (value == null) {
                    throw K.k(method, i10, F9.j.c("Header map contained null value for key '", str, "'."), new Object[0]);
                }
                c10.b(str, value.toString(), this.f725c);
            }
        }
    }

    /* JADX INFO: compiled from: MusicApp */
    public static final class f extends z<jk.t> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final Method f726a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public final int f727b;

        public f(Method method, int i10) {
            this.f726a = method;
            this.f727b = i10;
        }

        @Override // Ak.z
        public final void a(C c10, jk.t tVar) throws IOException {
            jk.t tVar2 = tVar;
            if (tVar2 == null) {
                throw K.k(this.f726a, this.f727b, "Headers parameter must not be null.", new Object[0]);
            }
            jk.t.a aVar = c10.f580f;
            aVar.getClass();
            int size = tVar2.size();
            for (int i10 = 0; i10 < size; i10++) {
                aVar.c(tVar2.e(i10), tVar2.q(i10));
            }
        }
    }

    /* JADX INFO: compiled from: MusicApp */
    public static final class g<T> extends z<T> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final Method f728a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public final int f729b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public final jk.t f730c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        public final InterfaceC0954h<T, jk.C> f731d;

        public g(Method method, int i10, jk.t tVar, InterfaceC0954h<T, jk.C> interfaceC0954h) {
            this.f728a = method;
            this.f729b = i10;
            this.f730c = tVar;
            this.f731d = interfaceC0954h;
        }

        @Override // Ak.z
        public final void a(C c10, T t9) {
            if (t9 == null) {
                return;
            }
            try {
                c10.c(this.f730c, this.f731d.convert(t9));
            } catch (IOException e10) {
                throw K.k(this.f728a, this.f729b, "Unable to convert " + t9 + " to RequestBody", e10);
            }
        }
    }

    /* JADX INFO: compiled from: MusicApp */
    public static final class h<T> extends z<Map<String, T>> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final Method f732a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public final int f733b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public final InterfaceC0954h<T, jk.C> f734c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        public final String f735d;

        public h(Method method, int i10, InterfaceC0954h<T, jk.C> interfaceC0954h, String str) {
            this.f732a = method;
            this.f733b = i10;
            this.f734c = interfaceC0954h;
            this.f735d = str;
        }

        @Override // Ak.z
        public final void a(C c10, Object obj) throws IOException {
            Map map = (Map) obj;
            Method method = this.f732a;
            int i10 = this.f733b;
            if (map == null) {
                throw K.k(method, i10, "Part map was null.", new Object[0]);
            }
            for (Map.Entry entry : map.entrySet()) {
                String str = (String) entry.getKey();
                if (str == null) {
                    throw K.k(method, i10, "Part map contained null key.", new Object[0]);
                }
                Object value = entry.getValue();
                if (value == null) {
                    throw K.k(method, i10, F9.j.c("Part map contained null value for key '", str, "'."), new Object[0]);
                }
                c10.c(jk.t.b.c("Content-Disposition", F9.j.c("form-data; name=\"", str, "\""), "Content-Transfer-Encoding", this.f735d), this.f734c.convert((T) value));
            }
        }
    }

    /* JADX INFO: compiled from: MusicApp */
    public static final class i<T> extends z<T> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final Method f736a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public final int f737b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public final String f738c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        public final C0948b.d f739d;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        public final boolean f740e;

        public i(Method method, int i10, String str, boolean z10) {
            C0948b.d dVar = C0948b.d.f645a;
            this.f736a = method;
            this.f737b = i10;
            Objects.requireNonNull(str, "name == null");
            this.f738c = str;
            this.f739d = dVar;
            this.f740e = z10;
        }

        @Override // Ak.z
        public final void a(C c10, T t9) throws IOException {
            String strZ;
            String str = this.f738c;
            if (t9 == null) {
                throw K.k(this.f736a, this.f737b, F9.j.c("Path parameter \"", str, "\" value must not be null."), new Object[0]);
            }
            this.f739d.getClass();
            String string = t9.toString();
            if (c10.f577c == null) {
                throw new AssertionError();
            }
            int length = string.length();
            int iCharCount = 0;
            while (true) {
                if (iCharCount >= length) {
                    strZ = string;
                    break;
                }
                int iCodePointAt = string.codePointAt(iCharCount);
                boolean z10 = this.f740e;
                int i10 = 47;
                if (iCodePointAt < 32 || iCodePointAt >= 127 || " \"<>^`{}|\\?#".indexOf(iCodePointAt) != -1 || (!z10 && (iCodePointAt == 47 || iCodePointAt == 37))) {
                    C6716f c6716f = new C6716f();
                    c6716f.L0(0, iCharCount, string);
                    C6716f c6716f2 = null;
                    while (iCharCount < length) {
                        int iCodePointAt2 = string.codePointAt(iCharCount);
                        if (!z10 || (iCodePointAt2 != 9 && iCodePointAt2 != 10 && iCodePointAt2 != 12 && iCodePointAt2 != 13)) {
                            if (iCodePointAt2 < 32 || iCodePointAt2 >= 127 || " \"<>^`{}|\\?#".indexOf(iCodePointAt2) != -1 || (!z10 && (iCodePointAt2 == i10 || iCodePointAt2 == 37))) {
                                if (c6716f2 == null) {
                                    c6716f2 = new C6716f();
                                }
                                c6716f2.N0(iCodePointAt2);
                                while (!c6716f2.h()) {
                                    byte bM = c6716f2.m();
                                    c6716f.o0(37);
                                    char[] cArr = C.l;
                                    c6716f.o0(cArr[((bM & 255) >> 4) & 15]);
                                    c6716f.o0(cArr[bM & 15]);
                                }
                            } else {
                                c6716f.N0(iCodePointAt2);
                            }
                        }
                        iCharCount += Character.charCount(iCodePointAt2);
                        i10 = 47;
                    }
                    strZ = c6716f.z();
                    break;
                }
                iCharCount += Character.charCount(iCodePointAt);
            }
            String strReplace = c10.f577c.replace("{" + str + "}", strZ);
            if (C.f574m.matcher(strReplace).matches()) {
                throw new IllegalArgumentException("@Path parameters shouldn't perform path traversal ('.' or '..'): ".concat(string));
            }
            c10.f577c = strReplace;
        }
    }

    /* JADX INFO: compiled from: MusicApp */
    public static final class j<T> extends z<T> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final String f741a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public final C0948b.d f742b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public final boolean f743c;

        public j(String str, boolean z10) {
            C0948b.d dVar = C0948b.d.f645a;
            Objects.requireNonNull(str, "name == null");
            this.f741a = str;
            this.f742b = dVar;
            this.f743c = z10;
        }

        @Override // Ak.z
        public final void a(C c10, T t9) throws IOException {
            if (t9 == null) {
                return;
            }
            this.f742b.getClass();
            String string = t9.toString();
            if (string == null) {
                return;
            }
            c10.d(this.f741a, string, this.f743c);
        }
    }

    /* JADX INFO: compiled from: MusicApp */
    public static final class k<T> extends z<Map<String, T>> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final Method f744a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public final int f745b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public final boolean f746c;

        public k(int i10, Method method, boolean z10) {
            this.f744a = method;
            this.f745b = i10;
            this.f746c = z10;
        }

        @Override // Ak.z
        public final void a(C c10, Object obj) throws IOException {
            Map map = (Map) obj;
            Method method = this.f744a;
            int i10 = this.f745b;
            if (map == null) {
                throw K.k(method, i10, "Query map was null", new Object[0]);
            }
            for (Map.Entry entry : map.entrySet()) {
                String str = (String) entry.getKey();
                if (str == null) {
                    throw K.k(method, i10, "Query map contained null key.", new Object[0]);
                }
                Object value = entry.getValue();
                if (value == null) {
                    throw K.k(method, i10, F9.j.c("Query map contained null value for key '", str, "'."), new Object[0]);
                }
                String string = value.toString();
                if (string == null) {
                    throw K.k(method, i10, "Query map value '" + value + "' converted to null by " + C0948b.d.class.getName() + " for key '" + str + "'.", new Object[0]);
                }
                c10.d(str, string, this.f746c);
            }
        }
    }

    /* JADX INFO: compiled from: MusicApp */
    public static final class l<T> extends z<T> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final boolean f747a;

        public l(boolean z10) {
            this.f747a = z10;
        }

        @Override // Ak.z
        public final void a(C c10, T t9) throws IOException {
            if (t9 == null) {
                return;
            }
            c10.d(t9.toString(), null, this.f747a);
        }
    }

    /* JADX INFO: compiled from: MusicApp */
    public static final class m extends z<jk.x.b> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public static final m f748a = new m();

        @Override // Ak.z
        public final void a(C c10, jk.x.b bVar) throws IOException {
            jk.x.b bVar2 = bVar;
            if (bVar2 != null) {
                jk.x.a aVar = c10.f583i;
                aVar.getClass();
                aVar.f61487c.add(bVar2);
            }
        }
    }

    /* JADX INFO: compiled from: MusicApp */
    public static final class n extends z<Object> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final Method f749a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public final int f750b;

        public n(Method method, int i10) {
            this.f749a = method;
            this.f750b = i10;
        }

        @Override // Ak.z
        public final void a(C c10, Object obj) {
            if (obj != null) {
                c10.f577c = obj.toString();
            } else {
                throw K.k(this.f749a, this.f750b, "@Url parameter is null.", new Object[0]);
            }
        }
    }

    /* JADX INFO: compiled from: MusicApp */
    public static final class o<T> extends z<T> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final Class<T> f751a;

        public o(Class<T> cls) {
            this.f751a = cls;
        }

        @Override // Ak.z
        public final void a(C c10, T t9) {
            c10.f579e.g(this.f751a, t9);
        }
    }

    public abstract void a(C c10, T t9) throws IOException;
}
