package p303od;

import Bd.g;
import java.io.Serializable;
import java.lang.annotation.Annotation;
import p205jd.e;
import p282nd.f;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final class r implements Serializable {

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public static final r f67398d = new r("", null);

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public static final r f67399e = new r(new String(""), null);
    private static final long serialVersionUID = 1;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final String f67400a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final String f67401b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public e f67402c;

    public r(String str, String str2) {
        Annotation[] annotationArr = g.f1245a;
        this.f67400a = str == null ? "" : str;
        this.f67401b = str2;
    }

    public static r a(String str) {
        return (str == null || str.length() == 0) ? f67398d : new r(f.f65882b.a(str), null);
    }

    public static r b(String str, String str2) {
        if (str == null) {
            str = "";
        }
        return (str2 == null && str.length() == 0) ? f67398d : new r(f.f65882b.a(str), str2);
    }

    public final boolean c() {
        return this.f67401b == null && this.f67400a.isEmpty();
    }

    public final boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (obj == null || obj.getClass() != r.class) {
            return false;
        }
        r rVar = (r) obj;
        String str = rVar.f67400a;
        String str2 = this.f67400a;
        if (str2 == null) {
            if (str != null) {
                return false;
            }
        } else if (!str2.equals(str)) {
            return false;
        }
        String str3 = rVar.f67401b;
        String str4 = this.f67401b;
        if (str4 == null) {
            return str3 == null;
        }
        return str4.equals(str3);
    }

    public final int hashCode() {
        String str = this.f67400a;
        String str2 = this.f67401b;
        return str2 == null ? str.hashCode() : str2.hashCode() ^ str.hashCode();
    }

    public Object readResolve() {
        if (this.f67401b != null) {
            return this;
        }
        String str = this.f67400a;
        return (str == null || "".equals(str)) ? f67398d : this;
    }

    public final String toString() {
        String str = this.f67400a;
        String str2 = this.f67401b;
        if (str2 == null) {
            return str;
        }
        return "{" + str2 + "}" + str;
    }
}
