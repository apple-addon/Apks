package p206je;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public class H {

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public static final H f61134c = new H(true, null, null);

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final boolean f61135a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final Exception f61136b;

    public H(boolean z10, String str, Exception exc) {
        this.f61135a = z10;
        this.f61136b = exc;
    }

    public static H b(String str) {
        return new H(false, str, null);
    }

    public static H c(String str, Exception exc) {
        return new H(false, str, exc);
    }

    public void a() {
    }
}
