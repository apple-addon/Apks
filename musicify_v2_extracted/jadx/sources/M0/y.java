package M0;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public abstract class y {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public long f11955a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public y f11956b;

    public y(long j10) {
        this.f11955a = j10;
    }

    public abstract void a(y yVar);

    public abstract y b();

    public y c(long j10) {
        y yVarB = b();
        yVarB.f11955a = j10;
        return yVarB;
    }

    public y() {
        this(n.j().g());
    }
}
