package wk;

import java.io.File;
import java.nio.file.Path;
import java.nio.file.Paths;
import java.util.ArrayList;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public final class z implements Comparable<z> {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public static final String f82455b;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final C6719i f82456a;

    /* JADX INFO: compiled from: MusicApp */
    public static final class a {
        public static z a(String str) {
            kotlin.jvm.internal.l.g(str, "<this>");
            C6719i c6719i = xk.c.f84141a;
            C6716f c6716f = new C6716f();
            c6716f.M0(str);
            return xk.c.d(c6716f, false);
        }

        public static z b(File file) {
            String str = z.f82455b;
            String string = file.toString();
            kotlin.jvm.internal.l.f(string, "toString(...)");
            return a(string);
        }
    }

    static {
        String separator = File.separator;
        kotlin.jvm.internal.l.f(separator, "separator");
        f82455b = separator;
    }

    public z(C6719i bytes) {
        kotlin.jvm.internal.l.g(bytes, "bytes");
        this.f82456a = bytes;
    }

    public final ArrayList a() {
        ArrayList arrayList = new ArrayList();
        int iA = xk.c.a(this);
        C6719i c6719i = this.f82456a;
        if (iA == -1) {
            iA = 0;
        } else if (iA < c6719i.n() && c6719i.s(iA) == 92) {
            iA++;
        }
        int iN = c6719i.n();
        int i10 = iA;
        while (iA < iN) {
            if (c6719i.s(iA) == 47 || c6719i.s(iA) == 92) {
                arrayList.add(c6719i.x(i10, iA));
                i10 = iA + 1;
            }
            iA++;
        }
        if (i10 < c6719i.n()) {
            arrayList.add(c6719i.x(i10, c6719i.n()));
        }
        return arrayList;
    }

    @Override // java.lang.Comparable
    public final int compareTo(z zVar) {
        z other = zVar;
        kotlin.jvm.internal.l.g(other, "other");
        return this.f82456a.compareTo(other.f82456a);
    }

    public final z e() {
        C6719i c6719i = xk.c.f84144d;
        C6719i c6719i2 = this.f82456a;
        if (kotlin.jvm.internal.l.c(c6719i2, c6719i)) {
            return null;
        }
        C6719i c6719i3 = xk.c.f84141a;
        if (kotlin.jvm.internal.l.c(c6719i2, c6719i3)) {
            return null;
        }
        C6719i prefix = xk.c.f84142b;
        if (kotlin.jvm.internal.l.c(c6719i2, prefix)) {
            return null;
        }
        C6719i suffix = xk.c.f84145e;
        c6719i2.getClass();
        kotlin.jvm.internal.l.g(suffix, "suffix");
        int iN = c6719i2.n();
        byte[] bArr = suffix.f82417a;
        if (c6719i2.w(iN - bArr.length, suffix, bArr.length) && (c6719i2.n() == 2 || c6719i2.w(c6719i2.n() - 3, c6719i3, 1) || c6719i2.w(c6719i2.n() - 3, prefix, 1))) {
            return null;
        }
        int iU = C6719i.u(c6719i2, c6719i3);
        if (iU == -1) {
            iU = C6719i.u(c6719i2, prefix);
        }
        if (iU == 2 && q() != null) {
            if (c6719i2.n() == 3) {
                return null;
            }
            return new z(C6719i.y(c6719i2, 0, 3, 1));
        }
        if (iU == 1) {
            kotlin.jvm.internal.l.g(prefix, "prefix");
            if (c6719i2.w(0, prefix, prefix.n())) {
                return null;
            }
        }
        if (iU != -1 || q() == null) {
            if (iU == -1) {
                return new z(c6719i);
            }
            return iU == 0 ? new z(C6719i.y(c6719i2, 0, 1, 1)) : new z(C6719i.y(c6719i2, 0, iU, 1));
        }
        if (c6719i2.n() == 2) {
            return null;
        }
        return new z(C6719i.y(c6719i2, 0, 2, 1));
    }

    public final boolean equals(Object obj) {
        return (obj instanceof z) && kotlin.jvm.internal.l.c(((z) obj).f82456a, this.f82456a);
    }

    public final z g(z other) {
        kotlin.jvm.internal.l.g(other, "other");
        int iA = xk.c.a(this);
        C6719i c6719i = this.f82456a;
        z zVar = iA == -1 ? null : new z(c6719i.x(0, iA));
        int iA2 = xk.c.a(other);
        C6719i c6719i2 = other.f82456a;
        if (!kotlin.jvm.internal.l.c(zVar, iA2 != -1 ? new z(c6719i2.x(0, iA2)) : null)) {
            throw new IllegalArgumentException(("Paths of different roots cannot be relative to each other: " + this + " and " + other).toString());
        }
        ArrayList arrayListA = a();
        ArrayList arrayListA2 = other.a();
        int iMin = Math.min(arrayListA.size(), arrayListA2.size());
        int i10 = 0;
        while (i10 < iMin && kotlin.jvm.internal.l.c(arrayListA.get(i10), arrayListA2.get(i10))) {
            i10++;
        }
        if (i10 == iMin && c6719i.n() == c6719i2.n()) {
            return a.a(".");
        }
        if (arrayListA2.subList(i10, arrayListA2.size()).indexOf(xk.c.f84145e) != -1) {
            throw new IllegalArgumentException(("Impossible relative path to resolve: " + this + " and " + other).toString());
        }
        C6716f c6716f = new C6716f();
        C6719i c6719iC = xk.c.c(other);
        if (c6719iC == null && (c6719iC = xk.c.c(this)) == null) {
            c6719iC = xk.c.f(f82455b);
        }
        int size = arrayListA2.size();
        for (int i11 = i10; i11 < size; i11++) {
            c6716f.e0(xk.c.f84145e);
            c6716f.e0(c6719iC);
        }
        int size2 = arrayListA.size();
        while (i10 < size2) {
            c6716f.e0((C6719i) arrayListA.get(i10));
            c6716f.e0(c6719iC);
            i10++;
        }
        return xk.c.d(c6716f, false);
    }

    public final int hashCode() {
        return this.f82456a.hashCode();
    }

    public final z n(String child) {
        kotlin.jvm.internal.l.g(child, "child");
        C6716f c6716f = new C6716f();
        c6716f.M0(child);
        return xk.c.b(this, xk.c.d(c6716f, false), false);
    }

    public final File o() {
        return new File(this.f82456a.A());
    }

    public final Path p() {
        Path path = Paths.get(this.f82456a.A(), new String[0]);
        kotlin.jvm.internal.l.f(path, "get(...)");
        return path;
    }

    public final Character q() {
        C6719i c6719i = xk.c.f84141a;
        C6719i c6719i2 = this.f82456a;
        if (C6719i.q(c6719i2, c6719i) != -1 || c6719i2.n() < 2 || c6719i2.s(1) != 58) {
            return null;
        }
        char cS = (char) c6719i2.s(0);
        if (('a' > cS || cS >= '{') && ('A' > cS || cS >= '[')) {
            return null;
        }
        return Character.valueOf(cS);
    }

    public final String toString() {
        return this.f82456a.A();
    }
}
