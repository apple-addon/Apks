package p096e6;

import android.content.res.Configuration;
import android.graphics.Bitmap;
import android.net.Uri;
import kotlin.jvm.internal.l;
import p178i6.k;
import p276n6.g;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final class c implements b<Uri> {
    @Override // p096e6.b
    public final String a(Uri uri, k kVar) {
        Uri uri2 = uri;
        if (!l.c(uri2.getScheme(), "android.resource")) {
            return uri2.toString();
        }
        StringBuilder sb2 = new StringBuilder();
        sb2.append(uri2);
        sb2.append('-');
        Configuration configuration = kVar.f59636a.getResources().getConfiguration();
        Bitmap.Config[] configArr = g.f65741a;
        sb2.append(configuration.uiMode & 48);
        return sb2.toString();
    }
}
