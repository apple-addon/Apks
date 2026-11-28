package p132g0;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final class g implements p506z0.Q {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ p132g0.C4984b f58418a;

    public g(p132g0.C4984b r1) {
            r0 = this;
            r0.<init>()
            r0.f58418a = r1
            return
    }

    @Override // p506z0.Q
    public final void dispose() {
            r2 = this;
            g0.b r2 = r2.f58418a
            M0.t r0 = r2.f58396e
            J4.o3 r1 = r0.f11931h
            if (r1 == 0) goto Lb
            r1.dispose()
        Lb:
            r0.a()
            android.view.ActionMode r0 = r2.f58399h
            if (r0 == 0) goto L15
            r0.finish()
        L15:
            r0 = 0
            r2.f58399h = r0
            return
    }
}
