package p020Ak;

import java.io.IOException;
import java.lang.reflect.Method;
import java.util.Map;
import java.util.Objects;
import p118F9.C1364j;
import p721jk.AbstractC19574C;
import p721jk.C19599t;
import p721jk.C19603x;
import p939wk.C24742f;

/* JADX INFO: renamed from: Ak.z */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public abstract class AbstractC0208z<T> {

    /* JADX INFO: renamed from: Ak.z$a */
    /* JADX INFO: compiled from: MusicApp */
    public static final class a<T> extends AbstractC0208z<T> {

        /* JADX INFO: renamed from: a */
        public final Method f688a;

        /* JADX INFO: renamed from: b */
        public final int f689b;

        /* JADX INFO: renamed from: c */
        public final InterfaceC0190h<T, AbstractC19574C> f690c;

        public a(Method method, int i10, InterfaceC0190h<T, AbstractC19574C> interfaceC0190h) {
            this.f688a = method;
            this.f689b = i10;
            this.f690c = interfaceC0190h;
        }

        @Override // p020Ak.AbstractC0208z
        /* JADX INFO: renamed from: a */
        public final void mo396a(C0174C c0174c, T t9) {
            Method method = this.f688a;
            int i10 = this.f689b;
            if (t9 == null) {
                throw C0182K.m367k(method, i10, "Body parameter value must not be null.", new Object[0]);
            }
            try {
                c0174c.f560k = this.f690c.convert(t9);
            } catch (IOException e10) {
                throw C0182K.m368l(method, e10, i10, "Unable to convert " + t9 + " to RequestBody", new Object[0]);
            }
        }
    }

    /* JADX INFO: renamed from: Ak.z$b */
    /* JADX INFO: compiled from: MusicApp */
    public static final class b<T> extends AbstractC0208z<T> {

        /* JADX INFO: renamed from: a */
        public final String f691a;

        /* JADX INFO: renamed from: b */
        public final C0184b.d f692b;

        /* JADX INFO: renamed from: c */
        public final boolean f693c;

        public b(String str, boolean z10) {
            C0184b.d dVar = C0184b.d.f622a;
            Objects.requireNonNull(str, "name == null");
            this.f691a = str;
            this.f692b = dVar;
            this.f693c = z10;
        }

        @Override // p020Ak.AbstractC0208z
        /* JADX INFO: renamed from: a */
        public final void mo396a(C0174C c0174c, T t9) throws IOException {
            if (t9 == null) {
                return;
            }
            this.f692b.getClass();
            String string = t9.toString();
            if (string == null) {
                return;
            }
            c0174c.m341a(this.f691a, string, this.f693c);
        }
    }

    /* JADX INFO: renamed from: Ak.z$c */
    /* JADX INFO: compiled from: MusicApp */
    public static final class c<T> extends AbstractC0208z<Map<String, T>> {

        /* JADX INFO: renamed from: a */
        public final Method f694a;

        /* JADX INFO: renamed from: b */
        public final int f695b;

        /* JADX INFO: renamed from: c */
        public final boolean f696c;

        public c(int i10, Method method, boolean z10) {
            this.f694a = method;
            this.f695b = i10;
            this.f696c = z10;
        }

        @Override // p020Ak.AbstractC0208z
        /* JADX INFO: renamed from: a */
        public final void mo396a(C0174C c0174c, Object obj) throws IOException {
            Map map = (Map) obj;
            Method method = this.f694a;
            int i10 = this.f695b;
            if (map == null) {
                throw C0182K.m367k(method, i10, "Field map was null.", new Object[0]);
            }
            for (Map.Entry entry : map.entrySet()) {
                String str = (String) entry.getKey();
                if (str == null) {
                    throw C0182K.m367k(method, i10, "Field map contained null key.", new Object[0]);
                }
                Object value = entry.getValue();
                if (value == null) {
                    throw C0182K.m367k(method, i10, C1364j.m2297c("Field map contained null value for key '", str, "'."), new Object[0]);
                }
                String string = value.toString();
                if (string == null) {
                    throw C0182K.m367k(method, i10, "Field map value '" + value + "' converted to null by " + C0184b.d.class.getName() + " for key '" + str + "'.", new Object[0]);
                }
                c0174c.m341a(str, string, this.f696c);
            }
        }
    }

    /* JADX INFO: renamed from: Ak.z$d */
    /* JADX INFO: compiled from: MusicApp */
    public static final class d<T> extends AbstractC0208z<T> {

        /* JADX INFO: renamed from: a */
        public final String f697a;

        /* JADX INFO: renamed from: b */
        public final C0184b.d f698b;

        /* JADX INFO: renamed from: c */
        public final boolean f699c;

        public d(String str, boolean z10) {
            C0184b.d dVar = C0184b.d.f622a;
            Objects.requireNonNull(str, "name == null");
            this.f697a = str;
            this.f698b = dVar;
            this.f699c = z10;
        }

        @Override // p020Ak.AbstractC0208z
        /* JADX INFO: renamed from: a */
        public final void mo396a(C0174C c0174c, T t9) throws IOException {
            if (t9 == null) {
                return;
            }
            this.f698b.getClass();
            String string = t9.toString();
            if (string == null) {
                return;
            }
            c0174c.m342b(this.f697a, string, this.f699c);
        }
    }

    /* JADX INFO: renamed from: Ak.z$e */
    /* JADX INFO: compiled from: MusicApp */
    public static final class e<T> extends AbstractC0208z<Map<String, T>> {

        /* JADX INFO: renamed from: a */
        public final Method f700a;

        /* JADX INFO: renamed from: b */
        public final int f701b;

        /* JADX INFO: renamed from: c */
        public final boolean f702c;

        public e(int i10, Method method, boolean z10) {
            this.f700a = method;
            this.f701b = i10;
            this.f702c = z10;
        }

        @Override // p020Ak.AbstractC0208z
        /* JADX INFO: renamed from: a */
        public final void mo396a(C0174C c0174c, Object obj) throws IOException {
            Map map = (Map) obj;
            Method method = this.f700a;
            int i10 = this.f701b;
            if (map == null) {
                throw C0182K.m367k(method, i10, "Header map was null.", new Object[0]);
            }
            for (Map.Entry entry : map.entrySet()) {
                String str = (String) entry.getKey();
                if (str == null) {
                    throw C0182K.m367k(method, i10, "Header map contained null key.", new Object[0]);
                }
                Object value = entry.getValue();
                if (value == null) {
                    throw C0182K.m367k(method, i10, C1364j.m2297c("Header map contained null value for key '", str, "'."), new Object[0]);
                }
                c0174c.m342b(str, value.toString(), this.f702c);
            }
        }
    }

    /* JADX INFO: renamed from: Ak.z$f */
    /* JADX INFO: compiled from: MusicApp */
    public static final class f extends AbstractC0208z<C19599t> {

        /* JADX INFO: renamed from: a */
        public final Method f703a;

        /* JADX INFO: renamed from: b */
        public final int f704b;

        public f(Method method, int i10) {
            this.f703a = method;
            this.f704b = i10;
        }

        @Override // p020Ak.AbstractC0208z
        /* JADX INFO: renamed from: a */
        public final void mo396a(C0174C c0174c, C19599t c19599t) throws IOException {
            C19599t c19599t2 = c19599t;
            if (c19599t2 == null) {
                throw C0182K.m367k(this.f703a, this.f704b, "Headers parameter must not be null.", new Object[0]);
            }
            C19599t.a aVar = c0174c.f555f;
            aVar.getClass();
            int size = c19599t2.size();
            for (int i10 = 0; i10 < size; i10++) {
                aVar.m26030c(c19599t2.m26023e(i10), c19599t2.m26026q(i10));
            }
        }
    }

    /* JADX INFO: renamed from: Ak.z$g */
    /* JADX INFO: compiled from: MusicApp */
    public static final class g<T> extends AbstractC0208z<T> {

        /* JADX INFO: renamed from: a */
        public final Method f705a;

        /* JADX INFO: renamed from: b */
        public final int f706b;

        /* JADX INFO: renamed from: c */
        public final C19599t f707c;

        /* JADX INFO: renamed from: d */
        public final InterfaceC0190h<T, AbstractC19574C> f708d;

        public g(Method method, int i10, C19599t c19599t, InterfaceC0190h<T, AbstractC19574C> interfaceC0190h) {
            this.f705a = method;
            this.f706b = i10;
            this.f707c = c19599t;
            this.f708d = interfaceC0190h;
        }

        @Override // p020Ak.AbstractC0208z
        /* JADX INFO: renamed from: a */
        public final void mo396a(C0174C c0174c, T t9) {
            if (t9 == null) {
                return;
            }
            try {
                c0174c.m343c(this.f707c, this.f708d.convert(t9));
            } catch (IOException e10) {
                throw C0182K.m367k(this.f705a, this.f706b, "Unable to convert " + t9 + " to RequestBody", e10);
            }
        }
    }

    /* JADX INFO: renamed from: Ak.z$h */
    /* JADX INFO: compiled from: MusicApp */
    public static final class h<T> extends AbstractC0208z<Map<String, T>> {

        /* JADX INFO: renamed from: a */
        public final Method f709a;

        /* JADX INFO: renamed from: b */
        public final int f710b;

        /* JADX INFO: renamed from: c */
        public final InterfaceC0190h<T, AbstractC19574C> f711c;

        /* JADX INFO: renamed from: d */
        public final String f712d;

        public h(Method method, int i10, InterfaceC0190h<T, AbstractC19574C> interfaceC0190h, String str) {
            this.f709a = method;
            this.f710b = i10;
            this.f711c = interfaceC0190h;
            this.f712d = str;
        }

        @Override // p020Ak.AbstractC0208z
        /* JADX INFO: renamed from: a */
        public final void mo396a(C0174C c0174c, Object obj) throws IOException {
            Map map = (Map) obj;
            Method method = this.f709a;
            int i10 = this.f710b;
            if (map == null) {
                throw C0182K.m367k(method, i10, "Part map was null.", new Object[0]);
            }
            for (Map.Entry entry : map.entrySet()) {
                String str = (String) entry.getKey();
                if (str == null) {
                    throw C0182K.m367k(method, i10, "Part map contained null key.", new Object[0]);
                }
                Object value = entry.getValue();
                if (value == null) {
                    throw C0182K.m367k(method, i10, C1364j.m2297c("Part map contained null value for key '", str, "'."), new Object[0]);
                }
                c0174c.m343c(C19599t.b.m26037c("Content-Disposition", C1364j.m2297c("form-data; name=\"", str, "\""), "Content-Transfer-Encoding", this.f712d), this.f711c.convert((T) value));
            }
        }
    }

    /* JADX INFO: renamed from: Ak.z$i */
    /* JADX INFO: compiled from: MusicApp */
    public static final class i<T> extends AbstractC0208z<T> {

        /* JADX INFO: renamed from: a */
        public final Method f713a;

        /* JADX INFO: renamed from: b */
        public final int f714b;

        /* JADX INFO: renamed from: c */
        public final String f715c;

        /* JADX INFO: renamed from: d */
        public final C0184b.d f716d;

        /* JADX INFO: renamed from: e */
        public final boolean f717e;

        public i(Method method, int i10, String str, boolean z10) {
            C0184b.d dVar = C0184b.d.f622a;
            this.f713a = method;
            this.f714b = i10;
            Objects.requireNonNull(str, "name == null");
            this.f715c = str;
            this.f716d = dVar;
            this.f717e = z10;
        }

        @Override // p020Ak.AbstractC0208z
        /* JADX INFO: renamed from: a */
        public final void mo396a(C0174C c0174c, T t9) throws IOException {
            String strM30812z;
            String str = this.f715c;
            if (t9 == null) {
                throw C0182K.m367k(this.f713a, this.f714b, C1364j.m2297c("Path parameter \"", str, "\" value must not be null."), new Object[0]);
            }
            this.f716d.getClass();
            String string = t9.toString();
            if (c0174c.f552c == null) {
                throw new AssertionError();
            }
            int length = string.length();
            int iCharCount = 0;
            while (true) {
                if (iCharCount >= length) {
                    strM30812z = string;
                    break;
                }
                int iCodePointAt = string.codePointAt(iCharCount);
                boolean z10 = this.f717e;
                int i10 = 47;
                if (iCodePointAt < 32 || iCodePointAt >= 127 || " \"<>^`{}|\\?#".indexOf(iCodePointAt) != -1 || (!z10 && (iCodePointAt == 47 || iCodePointAt == 37))) {
                    C24742f c24742f = new C24742f();
                    c24742f.m30786L0(0, iCharCount, string);
                    C24742f c24742f2 = null;
                    while (iCharCount < length) {
                        int iCodePointAt2 = string.codePointAt(iCharCount);
                        if (!z10 || (iCodePointAt2 != 9 && iCodePointAt2 != 10 && iCodePointAt2 != 12 && iCodePointAt2 != 13)) {
                            if (iCodePointAt2 < 32 || iCodePointAt2 >= 127 || " \"<>^`{}|\\?#".indexOf(iCodePointAt2) != -1 || (!z10 && (iCodePointAt2 == i10 || iCodePointAt2 == 37))) {
                                if (c24742f2 == null) {
                                    c24742f2 = new C24742f();
                                }
                                c24742f2.m30788N0(iCodePointAt2);
                                while (!c24742f2.m30796h()) {
                                    byte bM30801m = c24742f2.m30801m();
                                    c24742f.m30804o0(37);
                                    char[] cArr = C0174C.f548l;
                                    c24742f.m30804o0(cArr[((bM30801m & 255) >> 4) & 15]);
                                    c24742f.m30804o0(cArr[bM30801m & 15]);
                                }
                            } else {
                                c24742f.m30788N0(iCodePointAt2);
                            }
                        }
                        iCharCount += Character.charCount(iCodePointAt2);
                        i10 = 47;
                    }
                    strM30812z = c24742f.m30812z();
                    break;
                }
                iCharCount += Character.charCount(iCodePointAt);
            }
            String strReplace = c0174c.f552c.replace("{" + str + "}", strM30812z);
            if (C0174C.f549m.matcher(strReplace).matches()) {
                throw new IllegalArgumentException("@Path parameters shouldn't perform path traversal ('.' or '..'): ".concat(string));
            }
            c0174c.f552c = strReplace;
        }
    }

    /* JADX INFO: renamed from: Ak.z$j */
    /* JADX INFO: compiled from: MusicApp */
    public static final class j<T> extends AbstractC0208z<T> {

        /* JADX INFO: renamed from: a */
        public final String f718a;

        /* JADX INFO: renamed from: b */
        public final C0184b.d f719b;

        /* JADX INFO: renamed from: c */
        public final boolean f720c;

        public j(String str, boolean z10) {
            C0184b.d dVar = C0184b.d.f622a;
            Objects.requireNonNull(str, "name == null");
            this.f718a = str;
            this.f719b = dVar;
            this.f720c = z10;
        }

        @Override // p020Ak.AbstractC0208z
        /* JADX INFO: renamed from: a */
        public final void mo396a(C0174C c0174c, T t9) throws IOException {
            if (t9 == null) {
                return;
            }
            this.f719b.getClass();
            String string = t9.toString();
            if (string == null) {
                return;
            }
            c0174c.m344d(this.f718a, string, this.f720c);
        }
    }

    /* JADX INFO: renamed from: Ak.z$k */
    /* JADX INFO: compiled from: MusicApp */
    public static final class k<T> extends AbstractC0208z<Map<String, T>> {

        /* JADX INFO: renamed from: a */
        public final Method f721a;

        /* JADX INFO: renamed from: b */
        public final int f722b;

        /* JADX INFO: renamed from: c */
        public final boolean f723c;

        public k(int i10, Method method, boolean z10) {
            this.f721a = method;
            this.f722b = i10;
            this.f723c = z10;
        }

        @Override // p020Ak.AbstractC0208z
        /* JADX INFO: renamed from: a */
        public final void mo396a(C0174C c0174c, Object obj) throws IOException {
            Map map = (Map) obj;
            Method method = this.f721a;
            int i10 = this.f722b;
            if (map == null) {
                throw C0182K.m367k(method, i10, "Query map was null", new Object[0]);
            }
            for (Map.Entry entry : map.entrySet()) {
                String str = (String) entry.getKey();
                if (str == null) {
                    throw C0182K.m367k(method, i10, "Query map contained null key.", new Object[0]);
                }
                Object value = entry.getValue();
                if (value == null) {
                    throw C0182K.m367k(method, i10, C1364j.m2297c("Query map contained null value for key '", str, "'."), new Object[0]);
                }
                String string = value.toString();
                if (string == null) {
                    throw C0182K.m367k(method, i10, "Query map value '" + value + "' converted to null by " + C0184b.d.class.getName() + " for key '" + str + "'.", new Object[0]);
                }
                c0174c.m344d(str, string, this.f723c);
            }
        }
    }

    /* JADX INFO: renamed from: Ak.z$l */
    /* JADX INFO: compiled from: MusicApp */
    public static final class l<T> extends AbstractC0208z<T> {

        /* JADX INFO: renamed from: a */
        public final boolean f724a;

        public l(boolean z10) {
            this.f724a = z10;
        }

        @Override // p020Ak.AbstractC0208z
        /* JADX INFO: renamed from: a */
        public final void mo396a(C0174C c0174c, T t9) throws IOException {
            if (t9 == null) {
                return;
            }
            c0174c.m344d(t9.toString(), null, this.f724a);
        }
    }

    /* JADX INFO: renamed from: Ak.z$m */
    /* JADX INFO: compiled from: MusicApp */
    public static final class m extends AbstractC0208z<C19603x.b> {

        /* JADX INFO: renamed from: a */
        public static final m f725a = new m();

        @Override // p020Ak.AbstractC0208z
        /* JADX INFO: renamed from: a */
        public final void mo396a(C0174C c0174c, C19603x.b bVar) throws IOException {
            C19603x.b bVar2 = bVar;
            if (bVar2 != null) {
                C19603x.a aVar = c0174c.f558i;
                aVar.getClass();
                aVar.f63082c.add(bVar2);
            }
        }
    }

    /* JADX INFO: renamed from: Ak.z$n */
    /* JADX INFO: compiled from: MusicApp */
    public static final class n extends AbstractC0208z<Object> {

        /* JADX INFO: renamed from: a */
        public final Method f726a;

        /* JADX INFO: renamed from: b */
        public final int f727b;

        public n(Method method, int i10) {
            this.f726a = method;
            this.f727b = i10;
        }

        @Override // p020Ak.AbstractC0208z
        /* JADX INFO: renamed from: a */
        public final void mo396a(C0174C c0174c, Object obj) {
            if (obj != null) {
                c0174c.f552c = obj.toString();
            } else {
                throw C0182K.m367k(this.f726a, this.f727b, "@Url parameter is null.", new Object[0]);
            }
        }
    }

    /* JADX INFO: renamed from: Ak.z$o */
    /* JADX INFO: compiled from: MusicApp */
    public static final class o<T> extends AbstractC0208z<T> {

        /* JADX INFO: renamed from: a */
        public final Class<T> f728a;

        public o(Class<T> cls) {
            this.f728a = cls;
        }

        @Override // p020Ak.AbstractC0208z
        /* JADX INFO: renamed from: a */
        public final void mo396a(C0174C c0174c, T t9) {
            c0174c.f554e.m25969g(this.f728a, t9);
        }
    }

    /* JADX INFO: renamed from: a */
    public abstract void mo396a(C0174C c0174c, T t9) throws IOException;
}
