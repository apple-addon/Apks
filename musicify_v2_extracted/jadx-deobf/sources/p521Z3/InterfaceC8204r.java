package p521Z3;

import android.net.Uri;
import java.util.List;
import java.util.Map;

/* JADX INFO: renamed from: Z3.r */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public interface InterfaceC8204r {
    /* JADX INFO: renamed from: a */
    default InterfaceC8200n[] mo10732a(Uri uri, Map<String, List<String>> map) {
        return createExtractors();
    }

    InterfaceC8200n[] createExtractors();
}
