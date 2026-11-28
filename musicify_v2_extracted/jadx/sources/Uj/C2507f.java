package Uj;

/* JADX INFO: renamed from: Uj.f, reason: case insensitive filesystem */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public final class C2507f extends RuntimeException {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final transient p108ei.e f22925a;

    public C2507f(p108ei.e eVar) {
        this.f22925a = eVar;
    }

    @Override // java.lang.Throwable
    public final Throwable fillInStackTrace() {
        setStackTrace(new StackTraceElement[0]);
        return this;
    }

    @Override // java.lang.Throwable
    public final String getLocalizedMessage() {
        return String.valueOf(this.f22925a);
    }
}
