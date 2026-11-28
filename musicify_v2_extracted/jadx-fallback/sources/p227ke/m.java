package p227ke;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public final class m extends java.lang.UnsupportedOperationException {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final p206je.C5157d f62882a;

    public m(p206je.C5157d r1) {
            r0 = this;
            r0.<init>()
            r0.f62882a = r1
            return
    }

    @Override // java.lang.Throwable
    public final java.lang.String getMessage() {
            r1 = this;
            je.d r1 = r1.f62882a
            java.lang.String r1 = java.lang.String.valueOf(r1)
            java.lang.String r0 = "Missing "
            java.lang.String r1 = r0.concat(r1)
            return r1
    }
}
