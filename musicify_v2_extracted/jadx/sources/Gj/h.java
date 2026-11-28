package Gj;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public final class h {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final String f5553a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final p425ui.f f5554b;

    public h(String str, p425ui.f fVar) {
        this.f5553a = str;
        this.f5554b = fVar;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof h)) {
            return false;
        }
        h hVar = (h) obj;
        return kotlin.jvm.internal.l.c(this.f5553a, hVar.f5553a) && kotlin.jvm.internal.l.c(this.f5554b, hVar.f5554b);
    }

    public final int hashCode() {
        return this.f5554b.hashCode() + (this.f5553a.hashCode() * 31);
    }

    public final String toString() {
        return "MatchGroup(value=" + this.f5553a + ", range=" + this.f5554b + ')';
    }
}
