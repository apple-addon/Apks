package A5;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final class d implements Runnable {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ b f321a;

    public d(b bVar) {
        this.f321a = bVar;
    }

    @Override // java.lang.Runnable
    public final void run() {
        b bVar = this.f321a;
        bVar.f308j = false;
        bVar.z();
    }
}
