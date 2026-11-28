package p798od;

import com.fasterxml.jackson.core.AbstractC16302f;
import com.fasterxml.jackson.core.AbstractC16304h;
import com.fasterxml.jackson.core.C16303g;
import com.fasterxml.jackson.core.C16305i;
import java.io.Closeable;
import java.io.Serializable;
import java.util.Iterator;
import java.util.LinkedList;
import p035Bd.C0358g;
import p674hd.InterfaceC18943m;

/* JADX INFO: renamed from: od.i */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public class C21191i extends C16305i {

    /* JADX INFO: renamed from: d */
    public static final /* synthetic */ int f69052d = 0;
    private static final long serialVersionUID = 1;

    /* JADX INFO: renamed from: b */
    public LinkedList<a> f69053b;

    /* JADX INFO: renamed from: c */
    public final transient Closeable f69054c;

    public C21191i(AbstractC16302f abstractC16302f, String str) {
        super(str);
        this.f69054c = abstractC16302f;
    }

    /* JADX INFO: renamed from: e */
    public static C21191i m27941e(Throwable th2, a aVar) {
        C21191i c21191i;
        Object objMo20135b;
        if (th2 instanceof C21191i) {
            c21191i = (C21191i) th2;
        } else {
            String strM582f = C0358g.m582f(th2);
            if (strM582f == null || strM582f.length() == 0) {
                strM582f = "(was " + th2.getClass().getName() + ")";
            }
            c21191i = new C21191i((!(th2 instanceof C16305i) || (objMo20135b = ((C16305i) th2).mo20135b()) == null) ? null : (Closeable) objMo20135b, strM582f, th2);
        }
        c21191i.m27943d(aVar);
        return c21191i;
    }

    @Override // com.fasterxml.jackson.core.C16305i
    @InterfaceC18943m
    /* JADX INFO: renamed from: b */
    public final Object mo20135b() {
        return this.f69054c;
    }

    /* JADX INFO: renamed from: c */
    public final String m27942c() {
        String message = super.getMessage();
        if (this.f69053b == null) {
            return message;
        }
        StringBuilder sb2 = message == null ? new StringBuilder() : new StringBuilder(message);
        sb2.append(" (through reference chain: ");
        LinkedList<a> linkedList = this.f69053b;
        if (linkedList != null) {
            Iterator<a> it = linkedList.iterator();
            while (it.hasNext()) {
                sb2.append(it.next().getDescription());
                if (it.hasNext()) {
                    sb2.append("->");
                }
            }
        }
        sb2.append(')');
        return sb2.toString();
    }

    /* JADX INFO: renamed from: d */
    public final void m27943d(a aVar) {
        if (this.f69053b == null) {
            this.f69053b = new LinkedList<>();
        }
        if (this.f69053b.size() < 1000) {
            this.f69053b.addFirst(aVar);
        }
    }

    @Override // java.lang.Throwable
    public final String getLocalizedMessage() {
        return m27942c();
    }

    @Override // com.fasterxml.jackson.core.C16305i, java.lang.Throwable
    public final String getMessage() {
        return m27942c();
    }

    @Override // com.fasterxml.jackson.core.C16305i, java.lang.Throwable
    public final String toString() {
        return getClass().getName() + ": " + m27942c();
    }

    /* JADX INFO: renamed from: od.i$a */
    /* JADX INFO: compiled from: MusicApp */
    public static class a implements Serializable {
        private static final long serialVersionUID = 2;

        /* JADX INFO: renamed from: a */
        public transient Object f69055a;

        /* JADX INFO: renamed from: b */
        public final String f69056b;

        /* JADX INFO: renamed from: c */
        public int f69057c = -1;

        /* JADX INFO: renamed from: d */
        public String f69058d;

        public a() {
        }

        public final String getDescription() {
            if (this.f69058d == null) {
                StringBuilder sb2 = new StringBuilder();
                Object obj = this.f69055a;
                if (obj != null) {
                    Class<?> componentType = obj instanceof Class ? (Class) obj : obj.getClass();
                    int i10 = 0;
                    while (componentType.isArray()) {
                        componentType = componentType.getComponentType();
                        i10++;
                    }
                    sb2.append(componentType.getName());
                    while (true) {
                        i10--;
                        if (i10 < 0) {
                            break;
                        }
                        sb2.append("[]");
                    }
                } else {
                    sb2.append("UNKNOWN");
                }
                sb2.append('[');
                String str = this.f69056b;
                if (str != null) {
                    sb2.append('\"');
                    sb2.append(str);
                    sb2.append('\"');
                } else {
                    int i11 = this.f69057c;
                    if (i11 >= 0) {
                        sb2.append(i11);
                    } else {
                        sb2.append('?');
                    }
                }
                sb2.append(']');
                this.f69058d = sb2.toString();
            }
            return this.f69058d;
        }

        public final String toString() {
            return getDescription();
        }

        public Object writeReplace() {
            getDescription();
            return this;
        }

        public a(Object obj, String str) {
            this.f69055a = obj;
            if (str != null) {
                this.f69056b = str;
                return;
            }
            throw new NullPointerException("Cannot pass null fieldName");
        }
    }

    public C21191i(Closeable closeable, String str, Throwable th2) {
        super(str, th2);
        this.f69054c = closeable;
        if (closeable instanceof AbstractC16304h) {
            ((AbstractC16304h) closeable).getClass();
            this.f53890a = C16303g.f53889a;
        }
    }
}
