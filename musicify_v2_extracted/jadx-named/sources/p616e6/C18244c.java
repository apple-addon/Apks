package p616e6;

import android.content.res.Configuration;
import android.graphics.Bitmap;
import android.net.Uri;
import kotlin.jvm.internal.C19981l;
import p688i6.C19106k;
import p775n6.C20758g;

/* JADX INFO: renamed from: e6.c */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final class C18244c implements InterfaceC18243b<Uri> {
    @Override // p616e6.InterfaceC18243b
    /* JADX INFO: renamed from: a */
    public final String mo24255a(Uri uri, C19106k c19106k) {
        Uri uri2 = uri;
        if (!C19981l.m26521c(uri2.getScheme(), "android.resource")) {
            return uri2.toString();
        }
        StringBuilder sb2 = new StringBuilder();
        sb2.append(uri2);
        sb2.append('-');
        Configuration configuration = c19106k.f61203a.getResources().getConfiguration();
        Bitmap.Config[] configArr = C20758g.f67397a;
        sb2.append(configuration.uiMode & 48);
        return sb2.toString();
    }
}
