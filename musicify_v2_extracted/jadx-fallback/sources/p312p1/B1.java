package p312p1;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final class B1 extends android.database.ContentObserver {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ Pj.c f67777a;

    public B1(Pj.c r1, android.os.Handler r2) {
            r0 = this;
            r0.f67777a = r1
            r0.<init>(r2)
            return
    }

    @Override // android.database.ContentObserver
    public final void onChange(boolean r1, android.net.Uri r2) {
            r0 = this;
            Pj.c r0 = r0.f67777a
            kotlin.Unit r1 = kotlin.Unit.f62964a
            r0.e(r1)
            return
    }
}
