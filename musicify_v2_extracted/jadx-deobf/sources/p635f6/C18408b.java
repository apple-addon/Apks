package p635f6;

import android.net.Uri;
import bi.C10083v;
import java.io.File;
import kotlin.jvm.internal.C19981l;
import p149Gj.C1708A;
import p688i6.C19106k;
import p775n6.C20758g;

/* JADX INFO: renamed from: f6.b */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final class C18408b implements InterfaceC18410d<Uri, File> {
    @Override // p635f6.InterfaceC18410d
    /* JADX INFO: renamed from: a */
    public final File mo24569a(Uri uri, C19106k c19106k) {
        Uri uri2 = uri;
        if (C20758g.m27352d(uri2)) {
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
        if (!C1708A.m2872c0(path, '/') || ((String) C10083v.m14448d0(uri2.getPathSegments())) == null) {
            return null;
        }
        if (!C19981l.m26521c(uri2.getScheme(), "file")) {
            return new File(uri2.toString());
        }
        String path2 = uri2.getPath();
        if (path2 != null) {
            return new File(path2);
        }
        return null;
    }
}
