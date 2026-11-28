package H3;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public abstract class a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public int f6053a;

    public final void a(int r2) {
            r1 = this;
            int r0 = r1.f6053a
            r2 = r2 | r0
            r1.f6053a = r2
            return
    }

    public final boolean e(int r1) {
            r0 = this;
            int r0 = r0.f6053a
            r0 = r0 & r1
            if (r0 != r1) goto L7
            r0 = 1
            return r0
        L7:
            r0 = 0
            return r0
    }
}
