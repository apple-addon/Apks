package p798od;

import java.io.Serializable;
import java.lang.annotation.Annotation;
import p035Bd.C0358g;
import p715jd.C19501e;
import p780nd.C20802f;

/* JADX INFO: renamed from: od.r */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final class C21200r implements Serializable {

    /* JADX INFO: renamed from: d */
    public static final C21200r f69075d = new C21200r("", null);

    /* JADX INFO: renamed from: e */
    public static final C21200r f69076e = new C21200r(new String(""), null);
    private static final long serialVersionUID = 1;

    /* JADX INFO: renamed from: a */
    public final String f69077a;

    /* JADX INFO: renamed from: b */
    public final String f69078b;

    /* JADX INFO: renamed from: c */
    public C19501e f69079c;

    public C21200r(String str, String str2) {
        Annotation[] annotationArr = C0358g.f1227a;
        this.f69077a = str == null ? "" : str;
        this.f69078b = str2;
    }

    /* JADX INFO: renamed from: a */
    public static C21200r m27953a(String str) {
        return (str == null || str.length() == 0) ? f69075d : new C21200r(C20802f.f67538b.m27383a(str), null);
    }

    /* JADX INFO: renamed from: b */
    public static C21200r m27954b(String str, String str2) {
        if (str == null) {
            str = "";
        }
        return (str2 == null && str.length() == 0) ? f69075d : new C21200r(C20802f.f67538b.m27383a(str), str2);
    }

    /* JADX INFO: renamed from: c */
    public final boolean m27955c() {
        return this.f69078b == null && this.f69077a.isEmpty();
    }

    public final boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (obj == null || obj.getClass() != C21200r.class) {
            return false;
        }
        C21200r c21200r = (C21200r) obj;
        String str = c21200r.f69077a;
        String str2 = this.f69077a;
        if (str2 == null) {
            if (str != null) {
                return false;
            }
        } else if (!str2.equals(str)) {
            return false;
        }
        String str3 = c21200r.f69078b;
        String str4 = this.f69078b;
        if (str4 == null) {
            return str3 == null;
        }
        return str4.equals(str3);
    }

    public final int hashCode() {
        String str = this.f69077a;
        String str2 = this.f69078b;
        return str2 == null ? str.hashCode() : str2.hashCode() ^ str.hashCode();
    }

    public Object readResolve() {
        if (this.f69078b != null) {
            return this;
        }
        String str = this.f69077a;
        return (str == null || "".equals(str)) ? f69075d : this;
    }

    public final String toString() {
        String str = this.f69077a;
        String str2 = this.f69078b;
        if (str2 == null) {
            return str;
        }
        return "{" + str2 + "}" + str;
    }
}
