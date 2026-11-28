package p186ie;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public final /* synthetic */ class B implements Ve.j {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final /* synthetic */ p186ie.B f59785a = null;

    static {
            ie.B r0 = new ie.B
            r0.<init>()
            p186ie.B.f59785a = r0
            return
    }

    @Override // Ve.j
    public final Ve.k a(java.lang.Object r1) {
            r0 = this;
            android.os.Bundle r1 = (android.os.Bundle) r1
            int r0 = p186ie.C5065c.f59790h
            if (r1 == 0) goto L14
            java.lang.String r0 = "google.messenger"
            boolean r0 = r1.containsKey(r0)
            if (r0 == 0) goto L14
            r0 = 0
            Ve.F r0 = Ve.n.e(r0)
            return r0
        L14:
            Ve.F r0 = Ve.n.e(r1)
            return r0
    }
}
