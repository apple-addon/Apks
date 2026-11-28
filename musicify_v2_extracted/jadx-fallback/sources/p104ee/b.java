package p104ee;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public final class b {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final android.content.Context f57246a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final p082de.C4923b f57247b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public android.net.Uri f57248c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public p104ee.d f57249d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public p104ee.a f57250e;

    public b(android.content.Context r4) {
            r3 = this;
            de.b r0 = new de.b
            r1 = -1
            r2 = 0
            r0.<init>(r1, r2, r2)
            r3.<init>(r4, r0)
            return
    }

    public b(android.content.Context r1, p082de.C4923b r2) {
            r0 = this;
            r0.<init>()
            r0.f57246a = r1
            r0.f57247b = r2
            r0.b()
            return
    }

    public final void a(android.net.Uri r4) {
            r3 = this;
            if (r4 != 0) goto L6
            r3.b()
            return
        L6:
            android.net.Uri r0 = r3.f57248c
            boolean r0 = r4.equals(r0)
            if (r0 != 0) goto L43
            r3.b()
            r3.f57248c = r4
            de.b r4 = r3.f57247b
            int r0 = r4.f56777b
            android.content.Context r1 = r3.f57246a
            if (r0 == 0) goto L28
            int r4 = r4.f56778c
            if (r4 != 0) goto L20
            goto L28
        L20:
            ee.d r2 = new ee.d
            r2.<init>(r1, r0, r4, r3)
            r3.f57249d = r2
            goto L30
        L28:
            ee.d r4 = new ee.d
            r0 = 0
            r4.<init>(r1, r0, r0, r3)
            r3.f57249d = r4
        L30:
            ee.d r4 = r3.f57249d
            p283ne.C5538m.h(r4)
            android.net.Uri r3 = r3.f57248c
            p283ne.C5538m.h(r3)
            java.util.concurrent.Executor r0 = android.os.AsyncTask.THREAD_POOL_EXECUTOR
            android.net.Uri[] r3 = new android.net.Uri[]{r3}
            r4.executeOnExecutor(r0, r3)
        L43:
            return
    }

    public final void b() {
            r3 = this;
            ee.d r0 = r3.f57249d
            r1 = 0
            if (r0 == 0) goto Lb
            r2 = 1
            r0.cancel(r2)
            r3.f57249d = r1
        Lb:
            r3.f57248c = r1
            return
    }
}
