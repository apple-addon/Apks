package p371Re;

/* JADX INFO: renamed from: Re.Q0 */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public final class C5194Q0 implements Thread.UncaughtExceptionHandler {

    /* JADX INFO: renamed from: a */
    public final String f17790a;

    /* JADX INFO: renamed from: b */
    public final /* synthetic */ C5184O0 f17791b;

    public C5194Q0(C5184O0 c5184o0, String str) {
        this.f17791b = c5184o0;
        this.f17790a = str;
    }

    @Override // java.lang.Thread.UncaughtExceptionHandler
    public final synchronized void uncaughtException(Thread thread, Throwable th2) {
        this.f17791b.mo7589j().f18224f.m7867a(th2, this.f17790a);
    }
}
