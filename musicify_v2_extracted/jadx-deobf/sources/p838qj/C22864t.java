package p838qj;

import dj.C18163b;
import kotlin.jvm.internal.C19981l;
import p195J3.C2448C;
import p583cj.C10371e;

/* JADX INFO: renamed from: qj.t */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public final class C22864t<T> {

    /* JADX INFO: renamed from: a */
    public final C10371e f76193a;

    /* JADX INFO: renamed from: b */
    public final C10371e f76194b;

    /* JADX INFO: renamed from: c */
    public final C10371e f76195c;

    /* JADX INFO: renamed from: d */
    public final C10371e f76196d;

    /* JADX INFO: renamed from: e */
    public final String f76197e;

    /* JADX INFO: renamed from: f */
    public final C18163b f76198f;

    public C22864t(C10371e c10371e, C10371e c10371e2, C10371e c10371e3, C10371e c10371e4, String filePath, C18163b classId) {
        C19981l.m26525g(filePath, "filePath");
        C19981l.m26525g(classId, "classId");
        this.f76193a = c10371e;
        this.f76194b = c10371e2;
        this.f76195c = c10371e3;
        this.f76196d = c10371e4;
        this.f76197e = filePath;
        this.f76198f = classId;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C22864t)) {
            return false;
        }
        C22864t c22864t = (C22864t) obj;
        return this.f76193a.equals(c22864t.f76193a) && C19981l.m26521c(this.f76194b, c22864t.f76194b) && C19981l.m26521c(this.f76195c, c22864t.f76195c) && this.f76196d.equals(c22864t.f76196d) && C19981l.m26521c(this.f76197e, c22864t.f76197e) && C19981l.m26521c(this.f76198f, c22864t.f76198f);
    }

    public final int hashCode() {
        int iHashCode = this.f76193a.hashCode() * 31;
        C10371e c10371e = this.f76194b;
        int iHashCode2 = (iHashCode + (c10371e == null ? 0 : c10371e.hashCode())) * 31;
        C10371e c10371e2 = this.f76195c;
        return this.f76198f.hashCode() + C2448C.m3853a((this.f76196d.hashCode() + ((iHashCode2 + (c10371e2 != null ? c10371e2.hashCode() : 0)) * 31)) * 31, 31, this.f76197e);
    }

    public final String toString() {
        return "IncompatibleVersionErrorData(actualVersion=" + this.f76193a + ", compilerVersion=" + this.f76194b + ", languageVersion=" + this.f76195c + ", expectedVersion=" + this.f76196d + ", filePath=" + this.f76197e + ", classId=" + this.f76198f + ')';
    }
}
