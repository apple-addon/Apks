package V8;

import J3.B;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
public final class e {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public String f23519a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public String f23520b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public p199j7.a f23521c;

    public final boolean equals(Object obj) {
        p199j7.a aVar;
        if (!(obj instanceof e)) {
            return false;
        }
        e eVar = (e) obj;
        p199j7.a aVar2 = eVar.f23521c;
        return eVar.f23520b.equals(this.f23520b) && ((aVar2 == null || (aVar = this.f23521c) == null) ? true : aVar2.equals(aVar));
    }

    public final int hashCode() {
        return this.f23520b.hashCode();
    }

    public final String toString() {
        return B.a(new StringBuilder("ThumbnailModel{requestedURL="), this.f23519a, "}");
    }
}
