package Oc;

import android.content.res.AssetFileDescriptor;
import android.net.Uri;
import android.os.ParcelFileDescriptor;
import android.text.TextUtils;
import java.io.File;
import java.io.InputStream;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final class y<Data> implements r<String, Data> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final r<Uri, Data> f15007a;

    /* JADX INFO: compiled from: MusicApp */
    public static final class a implements s<String, AssetFileDescriptor> {
        @Override // Oc.s
        public final r<String, AssetFileDescriptor> c(v vVar) {
            return new y(vVar.b(Uri.class, AssetFileDescriptor.class));
        }
    }

    /* JADX INFO: compiled from: MusicApp */
    public static class b implements s<String, ParcelFileDescriptor> {
        @Override // Oc.s
        public final r<String, ParcelFileDescriptor> c(v vVar) {
            return new y(vVar.b(Uri.class, ParcelFileDescriptor.class));
        }
    }

    /* JADX INFO: compiled from: MusicApp */
    public static class c implements s<String, InputStream> {
        @Override // Oc.s
        public final r<String, InputStream> c(v vVar) {
            return new y(vVar.b(Uri.class, InputStream.class));
        }
    }

    public y(r<Uri, Data> rVar) {
        this.f15007a = rVar;
    }

    @Override // Oc.r
    public final /* bridge */ /* synthetic */ boolean a(String str) {
        return true;
    }

    @Override // Oc.r
    public final r.a b(String str, int i10, int i11, Ic.i iVar) {
        Uri uriFromFile;
        String str2 = str;
        if (TextUtils.isEmpty(str2)) {
            uriFromFile = null;
        } else if (str2.charAt(0) == '/') {
            uriFromFile = Uri.fromFile(new File(str2));
        } else {
            Uri uri = Uri.parse(str2);
            uriFromFile = uri.getScheme() == null ? Uri.fromFile(new File(str2)) : uri;
        }
        if (uriFromFile != null) {
            r<Uri, Data> rVar = this.f15007a;
            if (rVar.a(uriFromFile)) {
                return rVar.b(uriFromFile, i10, i11, iVar);
            }
        }
        return null;
    }
}
