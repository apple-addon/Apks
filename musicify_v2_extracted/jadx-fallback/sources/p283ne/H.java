package p283ne;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public abstract class H extends p283ne.S {

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final int f65910d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final android.os.Bundle f65911e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final /* synthetic */ p283ne.AbstractC5527b f65912f;

    public H(p283ne.AbstractC5527b r1, int r2, android.os.Bundle r3) {
            r0 = this;
            java.util.Objects.requireNonNull(r1)
            r0.f65912f = r1
            r0.<init>(r1)
            r0.f65910d = r2
            r0.f65911e = r3
            return
    }

    @Override // p283ne.S
    public final void a(java.lang.Boolean r4) {
            r3 = this;
            r4 = 1
            ne.b r0 = r3.f65912f
            r1 = 0
            int r2 = r3.f65910d
            if (r2 != 0) goto L1c
            boolean r2 = r3.b()
            if (r2 != 0) goto L1b
            r0.H(r4, r1)
            je.b r4 = new je.b
            r0 = 8
            r4.<init>(r0, r1, r1)
            r3.c(r4)
        L1b:
            return
        L1c:
            r0.H(r4, r1)
            android.os.Bundle r4 = r3.f65911e
            if (r4 == 0) goto L2c
            java.lang.String r0 = "pendingIntent"
            android.os.Parcelable r4 = r4.getParcelable(r0)
            android.app.PendingIntent r4 = (android.app.PendingIntent) r4
            goto L2d
        L2c:
            r4 = r1
        L2d:
            je.b r0 = new je.b
            r0.<init>(r2, r4, r1)
            r3.c(r0)
            return
    }

    public abstract boolean b();

    public abstract void c(p206je.C5155b r1);
}
