package dj;

import java.util.ArrayList;
import java.util.List;
import java.util.regex.Pattern;
import kotlin.jvm.internal.C19981l;
import p149Gj.C1708A;

/* JADX INFO: renamed from: dj.d */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public final class C18165d {

    /* JADX INFO: renamed from: e */
    public static final C18167f f58408e = C18167f.m24184q("<root>");

    /* JADX INFO: renamed from: a */
    public final String f58409a;

    /* JADX INFO: renamed from: b */
    public transient C18164c f58410b;

    /* JADX INFO: renamed from: c */
    public transient C18165d f58411c;

    /* JADX INFO: renamed from: d */
    public transient C18167f f58412d;

    static {
        C19981l.m26524f(Pattern.compile("\\."), "compile(...)");
    }

    public C18165d(C18164c safe, String fqName) {
        C19981l.m26525g(fqName, "fqName");
        C19981l.m26525g(safe, "safe");
        this.f58409a = fqName;
        this.f58410b = safe;
    }

    /* JADX INFO: renamed from: e */
    public static final List<C18167f> m24172e(C18165d c18165d) {
        if (c18165d.m24175c()) {
            return new ArrayList();
        }
        C18165d c18165d2 = c18165d.f58411c;
        if (c18165d2 == null) {
            if (c18165d.m24175c()) {
                throw new IllegalStateException("root");
            }
            c18165d.m24174b();
            c18165d2 = c18165d.f58411c;
            C19981l.m26522d(c18165d2);
        }
        List<C18167f> listM24172e = m24172e(c18165d2);
        listM24172e.add(c18165d.m24177f());
        return listM24172e;
    }

    /* JADX INFO: renamed from: a */
    public final C18165d m24173a(C18167f name) {
        String strM24185e;
        C19981l.m26525g(name, "name");
        if (m24175c()) {
            strM24185e = name.m24185e();
        } else {
            strM24185e = this.f58409a + '.' + name.m24185e();
        }
        C19981l.m26522d(strM24185e);
        return new C18165d(strM24185e, this, name);
    }

    /* JADX INFO: renamed from: b */
    public final void m24174b() {
        String str = this.f58409a;
        int length = str.length() - 1;
        boolean z10 = false;
        while (true) {
            if (length < 0) {
                length = -1;
                break;
            }
            char cCharAt = str.charAt(length);
            if (cCharAt == '.' && !z10) {
                break;
            }
            if (cCharAt == '`') {
                z10 = !z10;
            } else if (cCharAt == '\\') {
                length--;
            }
            length--;
        }
        if (length < 0) {
            this.f58412d = C18167f.m24181n(str);
            this.f58411c = C18164c.f58405c.f58406a;
            return;
        }
        String strSubstring = str.substring(length + 1);
        C19981l.m26524f(strSubstring, "substring(...)");
        this.f58412d = C18167f.m24181n(strSubstring);
        String strSubstring2 = str.substring(0, length);
        C19981l.m26524f(strSubstring2, "substring(...)");
        this.f58411c = new C18165d(strSubstring2);
    }

    /* JADX INFO: renamed from: c */
    public final boolean m24175c() {
        return this.f58409a.length() == 0;
    }

    /* JADX INFO: renamed from: d */
    public final boolean m24176d() {
        return this.f58410b != null || C1708A.m2857N(this.f58409a, '<', 0, 6) < 0;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof C18165d) {
            return C19981l.m26521c(this.f58409a, ((C18165d) obj).f58409a);
        }
        return false;
    }

    /* JADX INFO: renamed from: f */
    public final C18167f m24177f() {
        C18167f c18167f = this.f58412d;
        if (c18167f != null) {
            return c18167f;
        }
        if (m24175c()) {
            throw new IllegalStateException("root");
        }
        m24174b();
        C18167f c18167f2 = this.f58412d;
        C19981l.m26522d(c18167f2);
        return c18167f2;
    }

    /* JADX INFO: renamed from: g */
    public final C18164c m24178g() {
        C18164c c18164c = this.f58410b;
        if (c18164c != null) {
            return c18164c;
        }
        C18164c c18164c2 = new C18164c(this);
        this.f58410b = c18164c2;
        return c18164c2;
    }

    public final int hashCode() {
        return this.f58409a.hashCode();
    }

    public final String toString() {
        if (!m24175c()) {
            return this.f58409a;
        }
        String strM24185e = f58408e.m24185e();
        C19981l.m26524f(strM24185e, "asString(...)");
        return strM24185e;
    }

    public C18165d(String str) {
        this.f58409a = str;
    }

    public C18165d(String str, C18165d c18165d, C18167f c18167f) {
        this.f58409a = str;
        this.f58411c = c18165d;
        this.f58412d = c18167f;
    }
}
