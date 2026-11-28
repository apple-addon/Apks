package H3;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public abstract class a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public int f6053a;

    public final void a(int i10) {
        this.f6053a = i10 | this.f6053a;
    }

    public final boolean e(int i10) {
        return (this.f6053a & i10) == i10;
    }
}
