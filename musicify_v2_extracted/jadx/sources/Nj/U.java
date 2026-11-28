package Nj;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public final class U extends Exception {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final Throwable f13588a;

    public U(Throwable th2, C c10, p108ei.e eVar) {
        super("Coroutine dispatcher " + c10 + " threw an exception, context = " + eVar, th2);
        this.f13588a = th2;
    }

    @Override // java.lang.Throwable
    public final Throwable getCause() {
        return this.f13588a;
    }
}
