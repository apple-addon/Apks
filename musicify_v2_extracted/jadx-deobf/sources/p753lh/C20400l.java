package p753lh;

/* JADX INFO: renamed from: lh.l */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public final class C20400l {

    /* JADX INFO: renamed from: a */
    public final Object f66169a;

    /* JADX INFO: renamed from: b */
    public final C20398j f66170b;

    /* JADX INFO: renamed from: c */
    public final int f66171c;

    /* JADX INFO: renamed from: d */
    public volatile boolean f66172d = true;

    public C20400l(Object obj, C20398j c20398j, int i10) {
        this.f66169a = obj;
        this.f66170b = c20398j;
        this.f66171c = i10;
    }

    public final boolean equals(Object obj) {
        if (obj instanceof C20400l) {
            C20400l c20400l = (C20400l) obj;
            if (this.f66169a == c20400l.f66169a && this.f66170b.equals(c20400l.f66170b)) {
                return true;
            }
        }
        return false;
    }

    public final int hashCode() {
        return this.f66170b.f66166d.hashCode() + this.f66169a.hashCode();
    }
}
