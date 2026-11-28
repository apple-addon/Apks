package W;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final class T implements p506z0.Q {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ W.C2640f0 f24443a;

    public T(W.C2640f0 r1) {
            r0 = this;
            r0.<init>()
            r0.f24443a = r1
            return
    }

    @Override // p506z0.Q
    public final void dispose() {
            r2 = this;
            W.f0 r2 = r2.f24443a
            W.D0 r0 = r2.f24496d
            if (r0 == 0) goto L9
            r1 = 0
            r0.f24372d = r1
        L9:
            r0 = 0
            r2.f24496d = r0
            return
    }
}
