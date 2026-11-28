package p330q;

/* JADX INFO: renamed from: q.w, reason: case insensitive filesystem */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final class C5743w extends p330q.I {

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public final /* synthetic */ p330q.C5744x.e f68879k;
    public final /* synthetic */ p330q.C5744x l;

    public C5743w(p330q.C5744x r1, p330q.C5744x r2, p330q.C5744x.e r3) {
            r0 = this;
            r0.l = r1
            r0.f68879k = r3
            r0.<init>(r2)
            return
    }

    @Override // p330q.I
    public final p310p.f b() {
            r0 = this;
            q.x$e r0 = r0.f68879k
            return r0
    }

    @Override // p330q.I
    public final boolean c() {
            r2 = this;
            q.x r2 = r2.l
            q.x$g r0 = r2.getInternalPopup()
            boolean r0 = r0.b()
            if (r0 != 0) goto L19
            int r0 = r2.getTextDirection()
            int r1 = r2.getTextAlignment()
            q.x$g r2 = r2.f68886f
            r2.k(r0, r1)
        L19:
            r2 = 1
            return r2
    }
}
