package F3;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public interface f extends p509z3.InterfaceC7050m {

    /* JADX INFO: compiled from: MusicApp */
    public interface a {
        F3.f createDataSource();
    }

    void a(F3.C r1);

    long b(F3.n r1) throws java.io.IOException;

    void close() throws java.io.IOException;

    default java.util.Map<java.lang.String, java.util.List<java.lang.String>> getResponseHeaders() {
            r0 = this;
            java.util.Map r0 = java.util.Collections.EMPTY_MAP
            return r0
    }

    android.net.Uri getUri();
}
