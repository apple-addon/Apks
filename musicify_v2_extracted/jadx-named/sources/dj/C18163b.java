package dj;

import kotlin.jvm.internal.C19981l;
import p149Gj.C1708A;
import p149Gj.C1732w;
import p195J3.C2462J;

/* JADX INFO: renamed from: dj.b */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public final class C18163b {

    /* JADX INFO: renamed from: a */
    public final C18164c f58402a;

    /* JADX INFO: renamed from: b */
    public final C18164c f58403b;

    /* JADX INFO: renamed from: c */
    public final boolean f58404c;

    /* JADX INFO: renamed from: dj.b$a */
    /* JADX INFO: compiled from: MusicApp */
    public static final class a {
        /* JADX INFO: renamed from: a */
        public static C18163b m24166a(String string, boolean z10) {
            String strM2970B;
            C19981l.m26525g(string, "string");
            int iM2857N = C1708A.m2857N(string, '`', 0, 6);
            if (iM2857N == -1) {
                iM2857N = string.length();
            }
            int iM2862S = C1708A.m2862S(string, "/", iM2857N, 4);
            String str = "";
            if (iM2862S == -1) {
                strM2970B = C1732w.m2970B(string, "`", "");
            } else {
                String strSubstring = string.substring(0, iM2862S);
                C19981l.m26524f(strSubstring, "substring(...)");
                String strM2971C = C1732w.m2971C(strSubstring, '/', '.');
                String strSubstring2 = string.substring(iM2862S + 1);
                C19981l.m26524f(strSubstring2, "substring(...)");
                strM2970B = C1732w.m2970B(strSubstring2, "`", "");
                str = strM2971C;
            }
            return new C18163b(new C18164c(str), new C18164c(strM2970B), z10);
        }

        /* JADX INFO: renamed from: b */
        public static C18163b m24167b(C18164c topLevelFqName) {
            C19981l.m26525g(topLevelFqName, "topLevelFqName");
            return new C18163b(topLevelFqName.m24169b(), topLevelFqName.f58406a.m24177f());
        }
    }

    public C18163b(C18164c packageFqName, C18164c relativeClassName, boolean z10) {
        C19981l.m26525g(packageFqName, "packageFqName");
        C19981l.m26525g(relativeClassName, "relativeClassName");
        this.f58402a = packageFqName;
        this.f58403b = relativeClassName;
        this.f58404c = z10;
        relativeClassName.f58406a.m24175c();
    }

    /* JADX INFO: renamed from: c */
    public static final String m24159c(C18164c c18164c) {
        String str = c18164c.f58406a.f58409a;
        return C1708A.m2850G(str, '/') ? C2462J.m3878c('`', "`", str) : str;
    }

    /* JADX INFO: renamed from: a */
    public final C18164c m24160a() {
        C18164c c18164c = this.f58402a;
        boolean zM24175c = c18164c.f58406a.m24175c();
        C18164c c18164c2 = this.f58403b;
        if (zM24175c) {
            return c18164c2;
        }
        return new C18164c(c18164c.f58406a.f58409a + '.' + c18164c2.f58406a.f58409a);
    }

    /* JADX INFO: renamed from: b */
    public final String m24161b() {
        C18164c c18164c = this.f58402a;
        boolean zM24175c = c18164c.f58406a.m24175c();
        C18164c c18164c2 = this.f58403b;
        if (zM24175c) {
            return m24159c(c18164c2);
        }
        return C1732w.m2971C(c18164c.f58406a.f58409a, '.', '/') + "/" + m24159c(c18164c2);
    }

    /* JADX INFO: renamed from: d */
    public final C18163b m24162d(C18167f name) {
        C19981l.m26525g(name, "name");
        return new C18163b(this.f58402a, this.f58403b.m24168a(name), this.f58404c);
    }

    /* JADX INFO: renamed from: e */
    public final C18163b m24163e() {
        C18164c c18164cM24169b = this.f58403b.m24169b();
        if (c18164cM24169b.f58406a.m24175c()) {
            return null;
        }
        return new C18163b(this.f58402a, c18164cM24169b, this.f58404c);
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C18163b)) {
            return false;
        }
        C18163b c18163b = (C18163b) obj;
        return C19981l.m26521c(this.f58402a, c18163b.f58402a) && C19981l.m26521c(this.f58403b, c18163b.f58403b) && this.f58404c == c18163b.f58404c;
    }

    /* JADX INFO: renamed from: f */
    public final C18167f m24164f() {
        return this.f58403b.f58406a.m24177f();
    }

    /* JADX INFO: renamed from: g */
    public final boolean m24165g() {
        return !this.f58403b.m24169b().f58406a.m24175c();
    }

    public final int hashCode() {
        return Boolean.hashCode(this.f58404c) + ((this.f58403b.hashCode() + (this.f58402a.hashCode() * 31)) * 31);
    }

    public final String toString() {
        if (!this.f58402a.f58406a.m24175c()) {
            return m24161b();
        }
        return "/" + m24161b();
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public C18163b(C18164c packageFqName, C18167f topLevelName) {
        this(packageFqName, C18164c.a.m24171a(topLevelName), false);
        C19981l.m26525g(packageFqName, "packageFqName");
        C19981l.m26525g(topLevelName, "topLevelName");
        C18164c c18164c = C18164c.f58405c;
    }
}
