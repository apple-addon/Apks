package p112F3;

import android.net.Uri;
import java.io.IOException;
import java.util.Collections;
import java.util.List;
import java.util.Map;
import p987z3.InterfaceC25734m;

/* JADX INFO: renamed from: F3.f */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public interface InterfaceC1248f extends InterfaceC25734m {

    /* JADX INFO: renamed from: F3.f$a */
    /* JADX INFO: compiled from: MusicApp */
    public interface a {
        InterfaceC1248f createDataSource();
    }

    /* JADX INFO: renamed from: a */
    void mo2165a(InterfaceC1241C interfaceC1241C);

    /* JADX INFO: renamed from: b */
    long mo2166b(C1256n c1256n) throws IOException;

    void close() throws IOException;

    default Map<String, List<String>> getResponseHeaders() {
        return Collections.EMPTY_MAP;
    }

    Uri getUri();
}
