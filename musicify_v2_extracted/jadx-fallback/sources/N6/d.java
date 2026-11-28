package N6;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final class d {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public com.apple.android.medialibrary.javanative.medialibrary.query.params.ContentRestrictionsNative f13147a;

    public d() {
            r1 = this;
            r1.<init>()
            com.apple.android.medialibrary.javanative.medialibrary.query.params.ContentRestrictionsNative r0 = new com.apple.android.medialibrary.javanative.medialibrary.query.params.ContentRestrictionsNative
            r0.<init>()
            r1.f13147a = r0
            return
    }

    public final void finalize() throws java.lang.Throwable {
            r1 = this;
            com.apple.android.medialibrary.javanative.medialibrary.query.params.ContentRestrictionsNative r0 = r1.f13147a
            if (r0 == 0) goto La
            r0.deallocate()
            r0 = 0
            r1.f13147a = r0
        La:
            return
    }
}
