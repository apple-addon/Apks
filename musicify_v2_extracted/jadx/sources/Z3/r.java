package Z3;

import android.net.Uri;
import java.util.List;
import java.util.Map;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public interface r {
    default InterfaceC2806n[] a(Uri uri, Map<String, List<String>> map) {
        return createExtractors();
    }

    InterfaceC2806n[] createExtractors();
}
