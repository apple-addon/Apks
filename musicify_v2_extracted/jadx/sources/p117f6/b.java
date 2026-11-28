package p117f6;

import Gj.A;
import android.net.Uri;
import java.io.File;
import kotlin.jvm.internal.l;
import p042bi.v;
import p178i6.k;
import p276n6.g;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final class b implements d<Uri, File> {
    @Override // p117f6.d
    public final File a(Uri uri, k kVar) {
        Uri uri2 = uri;
        if (g.d(uri2)) {
            return null;
        }
        String scheme = uri2.getScheme();
        if (scheme != null && !scheme.equals("file")) {
            return null;
        }
        String path = uri2.getPath();
        if (path == null) {
            path = "";
        }
        if (!A.c0(path, '/') || ((String) v.d0(uri2.getPathSegments())) == null) {
            return null;
        }
        if (!l.c(uri2.getScheme(), "file")) {
            return new File(uri2.toString());
        }
        String path2 = uri2.getPath();
        if (path2 != null) {
            return new File(path2);
        }
        return null;
    }
}
