package G7;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
public final class b {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final com.apple.android.music.commerce.billing.network.ITunesAuthApiImpl f5075a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final java.lang.String f5076b;

    /* JADX INFO: compiled from: MusicApp */
    public interface a {
        <T> T responseFromException(java.lang.Class<T> r1, J7.a r2);

        java.lang.Object shouldRetryApiCall(int r1, kotlin.coroutines.Continuation<? super java.lang.Boolean> r2);
    }

    public b(android.content.Context r1, com.apple.android.music.commerce.billing.network.ITunesAuthApiImpl r2) {
            r0 = this;
            r0.<init>()
            r0.f5075a = r2
            java.lang.Class<G7.b> r1 = G7.b.class
            java.lang.String r1 = r1.getSimpleName()
            r0.f5076b = r1
            return
    }
}
