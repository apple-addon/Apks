package p087dj;

import Gj.A;
import java.util.ArrayList;
import java.util.List;
import java.util.regex.Pattern;
import kotlin.jvm.internal.l;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public final class d {

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public static final f f56899e = f.q("<root>");

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final String f56900a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public transient c f56901b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public transient d f56902c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public transient f f56903d;

    static {
        l.f(Pattern.compile("\\."), "compile(...)");
    }

    public d(c safe, String fqName) {
        l.g(fqName, "fqName");
        l.g(safe, "safe");
        this.f56900a = fqName;
        this.f56901b = safe;
    }

    public static final List<f> e(d dVar) {
        if (dVar.c()) {
            return new ArrayList();
        }
        d dVar2 = dVar.f56902c;
        if (dVar2 == null) {
            if (dVar.c()) {
                throw new IllegalStateException("root");
            }
            dVar.b();
            dVar2 = dVar.f56902c;
            l.d(dVar2);
        }
        List<f> listE = e(dVar2);
        listE.add(dVar.f());
        return listE;
    }

    public final d a(f name) {
        String strE;
        l.g(name, "name");
        if (c()) {
            strE = name.e();
        } else {
            strE = this.f56900a + '.' + name.e();
        }
        l.d(strE);
        return new d(strE, this, name);
    }

    public final void b() {
        String str = this.f56900a;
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
            this.f56903d = f.n(str);
            this.f56902c = c.f56896c.f56897a;
            return;
        }
        String strSubstring = str.substring(length + 1);
        l.f(strSubstring, "substring(...)");
        this.f56903d = f.n(strSubstring);
        String strSubstring2 = str.substring(0, length);
        l.f(strSubstring2, "substring(...)");
        this.f56902c = new d(strSubstring2);
    }

    public final boolean c() {
        return this.f56900a.length() == 0;
    }

    public final boolean d() {
        return this.f56901b != null || A.N(this.f56900a, '<', 0, 6) < 0;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof d) {
            return l.c(this.f56900a, ((d) obj).f56900a);
        }
        return false;
    }

    public final f f() {
        f fVar = this.f56903d;
        if (fVar != null) {
            return fVar;
        }
        if (c()) {
            throw new IllegalStateException("root");
        }
        b();
        f fVar2 = this.f56903d;
        l.d(fVar2);
        return fVar2;
    }

    public final c g() {
        c cVar = this.f56901b;
        if (cVar != null) {
            return cVar;
        }
        c cVar2 = new c(this);
        this.f56901b = cVar2;
        return cVar2;
    }

    public final int hashCode() {
        return this.f56900a.hashCode();
    }

    public final String toString() {
        if (!c()) {
            return this.f56900a;
        }
        String strE = f56899e.e();
        l.f(strE, "asString(...)");
        return strE;
    }

    public d(String str) {
        this.f56900a = str;
    }

    public d(String str, d dVar, f fVar) {
        this.f56900a = str;
        this.f56902c = dVar;
        this.f56903d = fVar;
    }
}
