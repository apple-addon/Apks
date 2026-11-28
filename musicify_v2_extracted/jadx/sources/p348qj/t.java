package p348qj;

import J3.C;
import kotlin.jvm.internal.l;
import p065cj.e;
import p087dj.b;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public final class t<T> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final e f74477a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final e f74478b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final e f74479c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final e f74480d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final String f74481e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final b f74482f;

    public t(e eVar, e eVar2, e eVar3, e eVar4, String filePath, b classId) {
        l.g(filePath, "filePath");
        l.g(classId, "classId");
        this.f74477a = eVar;
        this.f74478b = eVar2;
        this.f74479c = eVar3;
        this.f74480d = eVar4;
        this.f74481e = filePath;
        this.f74482f = classId;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof t)) {
            return false;
        }
        t tVar = (t) obj;
        return this.f74477a.equals(tVar.f74477a) && l.c(this.f74478b, tVar.f74478b) && l.c(this.f74479c, tVar.f74479c) && this.f74480d.equals(tVar.f74480d) && l.c(this.f74481e, tVar.f74481e) && l.c(this.f74482f, tVar.f74482f);
    }

    public final int hashCode() {
        int iHashCode = this.f74477a.hashCode() * 31;
        e eVar = this.f74478b;
        int iHashCode2 = (iHashCode + (eVar == null ? 0 : eVar.hashCode())) * 31;
        e eVar2 = this.f74479c;
        return this.f74482f.hashCode() + C.a((this.f74480d.hashCode() + ((iHashCode2 + (eVar2 != null ? eVar2.hashCode() : 0)) * 31)) * 31, 31, this.f74481e);
    }

    public final String toString() {
        return "IncompatibleVersionErrorData(actualVersion=" + this.f74477a + ", compilerVersion=" + this.f74478b + ", languageVersion=" + this.f74479c + ", expectedVersion=" + this.f74480d + ", filePath=" + this.f74481e + ", classId=" + this.f74482f + ')';
    }
}
