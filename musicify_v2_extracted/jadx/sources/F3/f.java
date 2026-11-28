package F3;

import android.net.Uri;
import java.io.IOException;
import java.util.Collections;
import java.util.List;
import java.util.Map;
import p509z3.InterfaceC7050m;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public interface f extends InterfaceC7050m {

    /* JADX INFO: compiled from: MusicApp */
    public interface a {
        f createDataSource();
    }

    void a(C c10);

    long b(n nVar) throws IOException;

    void close() throws IOException;

    default Map<String, List<String>> getResponseHeaders() {
        return Collections.EMPTY_MAP;
    }

    Uri getUri();
}
