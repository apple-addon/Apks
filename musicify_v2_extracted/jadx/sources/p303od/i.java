package p303od;

import Bd.g;
import com.fasterxml.jackson.core.f;
import com.fasterxml.jackson.core.h;
import java.io.Closeable;
import java.io.Serializable;
import java.util.Iterator;
import java.util.LinkedList;
import p164hd.m;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public class i extends com.fasterxml.jackson.core.i {

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public static final /* synthetic */ int f67375d = 0;
    private static final long serialVersionUID = 1;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public LinkedList<a> f67376b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final transient Closeable f67377c;

    public i(f fVar, String str) {
        super(str);
        this.f67377c = fVar;
    }

    public static i e(Throwable th2, a aVar) {
        i iVar;
        Object objB;
        if (th2 instanceof i) {
            iVar = (i) th2;
        } else {
            String strF = g.f(th2);
            if (strF == null || strF.length() == 0) {
                strF = "(was " + th2.getClass().getName() + ")";
            }
            iVar = new i((!(th2 instanceof com.fasterxml.jackson.core.i) || (objB = ((com.fasterxml.jackson.core.i) th2).b()) == null) ? null : (Closeable) objB, strF, th2);
        }
        iVar.d(aVar);
        return iVar;
    }

    @Override // com.fasterxml.jackson.core.i
    @m
    public final Object b() {
        return this.f67377c;
    }

    public final String c() {
        String message = super.getMessage();
        if (this.f67376b == null) {
            return message;
        }
        StringBuilder sb2 = message == null ? new StringBuilder() : new StringBuilder(message);
        sb2.append(" (through reference chain: ");
        LinkedList<a> linkedList = this.f67376b;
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

    public final void d(a aVar) {
        if (this.f67376b == null) {
            this.f67376b = new LinkedList<>();
        }
        if (this.f67376b.size() < 1000) {
            this.f67376b.addFirst(aVar);
        }
    }

    @Override // java.lang.Throwable
    public final String getLocalizedMessage() {
        return c();
    }

    @Override // com.fasterxml.jackson.core.i, java.lang.Throwable
    public final String getMessage() {
        return c();
    }

    @Override // com.fasterxml.jackson.core.i, java.lang.Throwable
    public final String toString() {
        return getClass().getName() + ": " + c();
    }

    /* JADX INFO: compiled from: MusicApp */
    public static class a implements Serializable {
        private static final long serialVersionUID = 2;

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public transient Object f67378a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public final String f67379b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public int f67380c = -1;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        public String f67381d;

        public a() {
        }

        public final String getDescription() {
            if (this.f67381d == null) {
                StringBuilder sb2 = new StringBuilder();
                Object obj = this.f67378a;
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
                String str = this.f67379b;
                if (str != null) {
                    sb2.append('\"');
                    sb2.append(str);
                    sb2.append('\"');
                } else {
                    int i11 = this.f67380c;
                    if (i11 >= 0) {
                        sb2.append(i11);
                    } else {
                        sb2.append('?');
                    }
                }
                sb2.append(']');
                this.f67381d = sb2.toString();
            }
            return this.f67381d;
        }

        public final String toString() {
            return getDescription();
        }

        public Object writeReplace() {
            getDescription();
            return this;
        }

        public a(Object obj, String str) {
            this.f67378a = obj;
            if (str != null) {
                this.f67379b = str;
                return;
            }
            throw new NullPointerException("Cannot pass null fieldName");
        }
    }

    public i(Closeable closeable, String str, Throwable th2) {
        super(str, th2);
        this.f67377c = closeable;
        if (closeable instanceof h) {
            ((h) closeable).getClass();
            this.f52474a = com.fasterxml.jackson.core.g.f52473a;
        }
    }
}
