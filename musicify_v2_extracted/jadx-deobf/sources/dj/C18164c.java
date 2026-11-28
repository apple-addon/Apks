package dj;

import kotlin.jvm.internal.C19981l;
import p149Gj.C1708A;
import p149Gj.C1732w;

/* JADX INFO: renamed from: dj.c */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public final class C18164c {

    /* JADX INFO: renamed from: c */
    public static final C18164c f58405c = new C18164c("");

    /* JADX INFO: renamed from: a */
    public final C18165d f58406a;

    /* JADX INFO: renamed from: b */
    public transient C18164c f58407b;

    /* JADX INFO: renamed from: dj.c$a */
    /* JADX INFO: compiled from: MusicApp */
    public static final class a {
        /* JADX INFO: renamed from: a */
        public static C18164c m24171a(C18167f shortName) {
            C19981l.m26525g(shortName, "shortName");
            String strM24185e = shortName.m24185e();
            C19981l.m26524f(strM24185e, "asString(...)");
            return new C18164c(new C18165d(strM24185e, C18164c.f58405c.f58406a, shortName));
        }
    }

    public C18164c(String fqName) {
        C19981l.m26525g(fqName, "fqName");
        this.f58406a = new C18165d(this, fqName);
    }

    /* JADX INFO: renamed from: a */
    public final C18164c m24168a(C18167f name) {
        C19981l.m26525g(name, "name");
        return new C18164c(this.f58406a.m24173a(name), this);
    }

    /* JADX INFO: renamed from: b */
    public final C18164c m24169b() {
        C18164c c18164c = this.f58407b;
        if (c18164c != null) {
            return c18164c;
        }
        C18165d c18165d = this.f58406a;
        if (c18165d.m24175c()) {
            throw new IllegalStateException("root");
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
        C18164c c18164c2 = new C18164c(c18165d2);
        this.f58407b = c18164c2;
        return c18164c2;
    }

    /* JADX INFO: renamed from: c */
    public final boolean m24170c(C18167f segment) {
        C19981l.m26525g(segment, "segment");
        C18165d c18165d = this.f58406a;
        c18165d.getClass();
        if (!c18165d.m24175c()) {
            String str = c18165d.f58409a;
            int iM2857N = C1708A.m2857N(str, '.', 0, 6);
            if (iM2857N == -1) {
                iM2857N = str.length();
            }
            int i10 = iM2857N;
            String strM24185e = segment.m24185e();
            C19981l.m26524f(strM24185e, "asString(...)");
            if (i10 == strM24185e.length() && C1732w.m2981z(0, 0, i10, c18165d.f58409a, strM24185e, false)) {
                return true;
            }
        }
        return false;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof C18164c) {
            return C19981l.m26521c(this.f58406a, ((C18164c) obj).f58406a);
        }
        return false;
    }

    public final int hashCode() {
        return this.f58406a.f58409a.hashCode();
    }

    public final String toString() {
        return this.f58406a.toString();
    }

    public C18164c(C18165d fqName) {
        C19981l.m26525g(fqName, "fqName");
        this.f58406a = fqName;
    }

    public C18164c(C18165d c18165d, C18164c c18164c) {
        this.f58406a = c18165d;
        this.f58407b = c18164c;
    }
}
