package G8;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
public final class b implements Wc.c {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final java.lang.Object f5086a;

    public b() {
            r1 = this;
            r1.<init>()
            java.lang.String r0 = "download_queue.sqlitedb"
            r1.f5086a = r0
            return
    }

    public b(android.content.res.Resources r1) {
            r0 = this;
            r0.<init>()
            r0.f5086a = r1
            return
    }

    @Override // Wc.c
    public Kc.v b(Kc.v r1, Ic.i r2) {
            r0 = this;
            if (r1 != 0) goto L4
            r0 = 0
            return r0
        L4:
            Rc.v r2 = new Rc.v
            java.lang.Object r0 = r0.f5086a
            android.content.res.Resources r0 = (android.content.res.Resources) r0
            r2.<init>(r0, r1)
            return r2
    }
}
