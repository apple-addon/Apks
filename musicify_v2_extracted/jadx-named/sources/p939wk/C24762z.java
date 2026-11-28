package p939wk;

import java.io.File;
import java.nio.file.Path;
import java.nio.file.Paths;
import java.util.ArrayList;
import kotlin.jvm.internal.C19981l;
import p961xk.C25209c;

/* JADX INFO: renamed from: wk.z */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public final class C24762z implements Comparable<C24762z> {

    /* JADX INFO: renamed from: b */
    public static final String f84300b;

    /* JADX INFO: renamed from: a */
    public final C24745i f84301a;

    /* JADX INFO: renamed from: wk.z$a */
    /* JADX INFO: compiled from: MusicApp */
    public static final class a {
        /* JADX INFO: renamed from: a */
        public static C24762z m30848a(String str) {
            C19981l.m26525g(str, "<this>");
            C24745i c24745i = C25209c.f86003a;
            C24742f c24742f = new C24742f();
            c24742f.m30787M0(str);
            return C25209c.m31318d(c24742f, false);
        }

        /* JADX INFO: renamed from: b */
        public static C24762z m30849b(File file) {
            String str = C24762z.f84300b;
            String string = file.toString();
            C19981l.m26524f(string, "toString(...)");
            return m30848a(string);
        }
    }

    static {
        String separator = File.separator;
        C19981l.m26524f(separator, "separator");
        f84300b = separator;
    }

    public C24762z(C24745i bytes) {
        C19981l.m26525g(bytes, "bytes");
        this.f84301a = bytes;
    }

    /* JADX INFO: renamed from: a */
    public final ArrayList m30841a() {
        ArrayList arrayList = new ArrayList();
        int iM31315a = C25209c.m31315a(this);
        C24745i c24745i = this.f84301a;
        if (iM31315a == -1) {
            iM31315a = 0;
        } else if (iM31315a < c24745i.mo30760n() && c24745i.mo30764s(iM31315a) == 92) {
            iM31315a++;
        }
        int iMo30760n = c24745i.mo30760n();
        int i10 = iM31315a;
        while (iM31315a < iMo30760n) {
            if (c24745i.mo30764s(iM31315a) == 47 || c24745i.mo30764s(iM31315a) == 92) {
                arrayList.add(c24745i.mo30768x(i10, iM31315a));
                i10 = iM31315a + 1;
            }
            iM31315a++;
        }
        if (i10 < c24745i.mo30760n()) {
            arrayList.add(c24745i.mo30768x(i10, c24745i.mo30760n()));
        }
        return arrayList;
    }

    @Override // java.lang.Comparable
    public final int compareTo(C24762z c24762z) {
        C24762z other = c24762z;
        C19981l.m26525g(other, "other");
        return this.f84301a.compareTo(other.f84301a);
    }

    /* JADX INFO: renamed from: e */
    public final C24762z m30842e() {
        C24745i c24745i = C25209c.f86006d;
        C24745i c24745i2 = this.f84301a;
        if (C19981l.m26521c(c24745i2, c24745i)) {
            return null;
        }
        C24745i c24745i3 = C25209c.f86003a;
        if (C19981l.m26521c(c24745i2, c24745i3)) {
            return null;
        }
        C24745i prefix = C25209c.f86004b;
        if (C19981l.m26521c(c24745i2, prefix)) {
            return null;
        }
        C24745i suffix = C25209c.f86007e;
        c24745i2.getClass();
        C19981l.m26525g(suffix, "suffix");
        int iMo30760n = c24745i2.mo30760n();
        byte[] bArr = suffix.f84262a;
        if (c24745i2.mo30767w(iMo30760n - bArr.length, suffix, bArr.length) && (c24745i2.mo30760n() == 2 || c24745i2.mo30767w(c24745i2.mo30760n() - 3, c24745i3, 1) || c24745i2.mo30767w(c24745i2.mo30760n() - 3, prefix, 1))) {
            return null;
        }
        int iM30814u = C24745i.m30814u(c24745i2, c24745i3);
        if (iM30814u == -1) {
            iM30814u = C24745i.m30814u(c24745i2, prefix);
        }
        if (iM30814u == 2 && m30847q() != null) {
            if (c24745i2.mo30760n() == 3) {
                return null;
            }
            return new C24762z(C24745i.m30815y(c24745i2, 0, 3, 1));
        }
        if (iM30814u == 1) {
            C19981l.m26525g(prefix, "prefix");
            if (c24745i2.mo30767w(0, prefix, prefix.mo30760n())) {
                return null;
            }
        }
        if (iM30814u != -1 || m30847q() == null) {
            if (iM30814u == -1) {
                return new C24762z(c24745i);
            }
            return iM30814u == 0 ? new C24762z(C24745i.m30815y(c24745i2, 0, 1, 1)) : new C24762z(C24745i.m30815y(c24745i2, 0, iM30814u, 1));
        }
        if (c24745i2.mo30760n() == 2) {
            return null;
        }
        return new C24762z(C24745i.m30815y(c24745i2, 0, 2, 1));
    }

    public final boolean equals(Object obj) {
        return (obj instanceof C24762z) && C19981l.m26521c(((C24762z) obj).f84301a, this.f84301a);
    }

    /* JADX INFO: renamed from: g */
    public final C24762z m30843g(C24762z other) {
        C19981l.m26525g(other, "other");
        int iM31315a = C25209c.m31315a(this);
        C24745i c24745i = this.f84301a;
        C24762z c24762z = iM31315a == -1 ? null : new C24762z(c24745i.mo30768x(0, iM31315a));
        int iM31315a2 = C25209c.m31315a(other);
        C24745i c24745i2 = other.f84301a;
        if (!C19981l.m26521c(c24762z, iM31315a2 != -1 ? new C24762z(c24745i2.mo30768x(0, iM31315a2)) : null)) {
            throw new IllegalArgumentException(("Paths of different roots cannot be relative to each other: " + this + " and " + other).toString());
        }
        ArrayList arrayListM30841a = m30841a();
        ArrayList arrayListM30841a2 = other.m30841a();
        int iMin = Math.min(arrayListM30841a.size(), arrayListM30841a2.size());
        int i10 = 0;
        while (i10 < iMin && C19981l.m26521c(arrayListM30841a.get(i10), arrayListM30841a2.get(i10))) {
            i10++;
        }
        if (i10 == iMin && c24745i.mo30760n() == c24745i2.mo30760n()) {
            return a.m30848a(".");
        }
        if (arrayListM30841a2.subList(i10, arrayListM30841a2.size()).indexOf(C25209c.f86007e) != -1) {
            throw new IllegalArgumentException(("Impossible relative path to resolve: " + this + " and " + other).toString());
        }
        C24742f c24742f = new C24742f();
        C24745i c24745iM31317c = C25209c.m31317c(other);
        if (c24745iM31317c == null && (c24745iM31317c = C25209c.m31317c(this)) == null) {
            c24745iM31317c = C25209c.m31320f(f84300b);
        }
        int size = arrayListM30841a2.size();
        for (int i11 = i10; i11 < size; i11++) {
            c24742f.m30794e0(C25209c.f86007e);
            c24742f.m30794e0(c24745iM31317c);
        }
        int size2 = arrayListM30841a.size();
        while (i10 < size2) {
            c24742f.m30794e0((C24745i) arrayListM30841a.get(i10));
            c24742f.m30794e0(c24745iM31317c);
            i10++;
        }
        return C25209c.m31318d(c24742f, false);
    }

    public final int hashCode() {
        return this.f84301a.hashCode();
    }

    /* JADX INFO: renamed from: n */
    public final C24762z m30844n(String child) {
        C19981l.m26525g(child, "child");
        C24742f c24742f = new C24742f();
        c24742f.m30787M0(child);
        return C25209c.m31316b(this, C25209c.m31318d(c24742f, false), false);
    }

    /* JADX INFO: renamed from: o */
    public final File m30845o() {
        return new File(this.f84301a.m30816A());
    }

    /* JADX INFO: renamed from: p */
    public final Path m30846p() {
        Path path = Paths.get(this.f84301a.m30816A(), new String[0]);
        C19981l.m26524f(path, "get(...)");
        return path;
    }

    /* JADX INFO: renamed from: q */
    public final Character m30847q() {
        C24745i c24745i = C25209c.f86003a;
        C24745i c24745i2 = this.f84301a;
        if (C24745i.m30813q(c24745i2, c24745i) != -1 || c24745i2.mo30760n() < 2 || c24745i2.mo30764s(1) != 58) {
            return null;
        }
        char cMo30764s = (char) c24745i2.mo30764s(0);
        if (('a' > cMo30764s || cMo30764s >= '{') && ('A' > cMo30764s || cMo30764s >= '[')) {
            return null;
        }
        return Character.valueOf(cMo30764s);
    }

    public final String toString() {
        return this.f84301a.m30816A();
    }
}
