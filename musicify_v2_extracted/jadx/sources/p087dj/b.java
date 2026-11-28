package p087dj;

import Gj.A;
import Gj.w;
import J3.J;
import kotlin.jvm.internal.l;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public final class b {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final c f56893a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final c f56894b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final boolean f56895c;

    /* JADX INFO: compiled from: MusicApp */
    public static final class a {
        public static b a(String string, boolean z10) {
            String strB;
            l.g(string, "string");
            int iN = A.N(string, '`', 0, 6);
            if (iN == -1) {
                iN = string.length();
            }
            int iS = A.S(string, "/", iN, 4);
            String str = "";
            if (iS == -1) {
                strB = w.B(string, "`", "");
            } else {
                String strSubstring = string.substring(0, iS);
                l.f(strSubstring, "substring(...)");
                String strC = w.C(strSubstring, '/', '.');
                String strSubstring2 = string.substring(iS + 1);
                l.f(strSubstring2, "substring(...)");
                strB = w.B(strSubstring2, "`", "");
                str = strC;
            }
            return new b(new c(str), new c(strB), z10);
        }

        public static b b(c topLevelFqName) {
            l.g(topLevelFqName, "topLevelFqName");
            return new b(topLevelFqName.b(), topLevelFqName.f56897a.f());
        }
    }

    public b(c packageFqName, c relativeClassName, boolean z10) {
        l.g(packageFqName, "packageFqName");
        l.g(relativeClassName, "relativeClassName");
        this.f56893a = packageFqName;
        this.f56894b = relativeClassName;
        this.f56895c = z10;
        relativeClassName.f56897a.c();
    }

    public static final String c(c cVar) {
        String str = cVar.f56897a.f56900a;
        return A.G(str, '/') ? J.c('`', "`", str) : str;
    }

    public final c a() {
        c cVar = this.f56893a;
        boolean zC = cVar.f56897a.c();
        c cVar2 = this.f56894b;
        if (zC) {
            return cVar2;
        }
        return new c(cVar.f56897a.f56900a + '.' + cVar2.f56897a.f56900a);
    }

    public final String b() {
        c cVar = this.f56893a;
        boolean zC = cVar.f56897a.c();
        c cVar2 = this.f56894b;
        if (zC) {
            return c(cVar2);
        }
        return w.C(cVar.f56897a.f56900a, '.', '/') + "/" + c(cVar2);
    }

    public final b d(f name) {
        l.g(name, "name");
        return new b(this.f56893a, this.f56894b.a(name), this.f56895c);
    }

    public final b e() {
        c cVarB = this.f56894b.b();
        if (cVarB.f56897a.c()) {
            return null;
        }
        return new b(this.f56893a, cVarB, this.f56895c);
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof b)) {
            return false;
        }
        b bVar = (b) obj;
        return l.c(this.f56893a, bVar.f56893a) && l.c(this.f56894b, bVar.f56894b) && this.f56895c == bVar.f56895c;
    }

    public final f f() {
        return this.f56894b.f56897a.f();
    }

    public final boolean g() {
        return !this.f56894b.b().f56897a.c();
    }

    public final int hashCode() {
        return Boolean.hashCode(this.f56895c) + ((this.f56894b.hashCode() + (this.f56893a.hashCode() * 31)) * 31);
    }

    public final String toString() {
        if (!this.f56893a.f56897a.c()) {
            return b();
        }
        return "/" + b();
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public b(c packageFqName, f topLevelName) {
        this(packageFqName, c.a.a(topLevelName), false);
        l.g(packageFqName, "packageFqName");
        l.g(topLevelName, "topLevelName");
        c cVar = c.f56896c;
    }
}
