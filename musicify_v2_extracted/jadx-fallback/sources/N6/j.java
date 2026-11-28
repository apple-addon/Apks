package N6;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final class j {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final int f13201a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public com.apple.android.medialibrary.javanative.medialibrary.query.params.SVQueryRange f13202b;

    public j(int r3) {
            r2 = this;
            r2.<init>()
            r2.f13201a = r3
            com.apple.android.medialibrary.javanative.medialibrary.query.params.SVQueryRange r0 = new com.apple.android.medialibrary.javanative.medialibrary.query.params.SVQueryRange
            r1 = 0
            r0.<init>(r1, r3)
            r2.f13202b = r0
            return
    }

    public final void finalize() throws java.lang.Throwable {
            r1 = this;
            com.apple.android.medialibrary.javanative.medialibrary.query.params.SVQueryRange r0 = r1.f13202b
            if (r0 == 0) goto La
            r0.deallocate()
            r0 = 0
            r1.f13202b = r0
        La:
            return
    }
}
