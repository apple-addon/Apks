package dj;

import kotlin.jvm.internal.C19981l;
import p149Gj.C1732w;

/* JADX INFO: renamed from: dj.a */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public final class C18162a {

    /* JADX INFO: renamed from: a */
    public final C18164c f58400a;

    /* JADX INFO: renamed from: b */
    public final C18167f f58401b;

    static {
        C18167f c18167f = C18169h.f58423f;
        C18164c c18164c = C18164c.f58405c;
        C18164c.a.m24171a(c18167f);
    }

    public C18162a(C18164c packageName, C18167f c18167f) {
        C19981l.m26525g(packageName, "packageName");
        this.f58400a = packageName;
        this.f58401b = c18167f;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C18162a)) {
            return false;
        }
        C18162a c18162a = (C18162a) obj;
        return C19981l.m26521c(this.f58400a, c18162a.f58400a) && this.f58401b.equals(c18162a.f58401b);
    }

    public final int hashCode() {
        return this.f58401b.hashCode() + ((this.f58400a.hashCode() + 527) * 961);
    }

    public final String toString() {
        return C1732w.m2971C(this.f58400a.f58406a.f58409a, '.', '/') + "/" + this.f58401b;
    }
}
