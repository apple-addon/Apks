package P6;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final class a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public com.apple.android.medialibrary.results.l f15311a;

    public final void finalize() throws java.lang.Throwable {
            r1 = this;
            com.apple.android.medialibrary.results.l r0 = r1.f15311a
            if (r0 == 0) goto La
            r0.release()
            r0 = 0
            r1.f15311a = r0
        La:
            super.finalize()
            return
    }
}
