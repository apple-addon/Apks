package E9;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
public class b {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final String f3287a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final long f3288b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public int f3289c;

    public b(String str) {
        this.f3287a = str;
    }

    public void a(int i10) {
        this.f3289c = i10;
    }

    public b(String str, long j10) {
        this.f3287a = str;
        this.f3288b = j10;
    }

    public b(int i10, long j10, String str) {
        this(str, j10);
        this.f3287a = str;
        this.f3288b = j10;
        a(i10);
    }
}
