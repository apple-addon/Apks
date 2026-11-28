package Oc;

import android.content.Context;
import android.database.Cursor;
import android.net.Uri;
import android.text.TextUtils;
import java.io.File;
import java.io.FileNotFoundException;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final class n implements r<Uri, File> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final Context f14963a;

    /* JADX INFO: compiled from: MusicApp */
    public static final class a implements s<Uri, File> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final Context f14964a;

        public a(Context context) {
            this.f14964a = context;
        }

        @Override // Oc.s
        public final r<Uri, File> c(v vVar) {
            return new n(this.f14964a);
        }
    }

    public n(Context context) {
        this.f14963a = context;
    }

    @Override // Oc.r
    public final boolean a(Uri uri) {
        return D1.v.g(uri);
    }

    @Override // Oc.r
    public final r.a<File> b(Uri uri, int i10, int i11, Ic.i iVar) {
        Uri uri2 = uri;
        return new r.a<>(new p081dd.d(uri2), new b(this.f14963a, uri2));
    }

    /* JADX INFO: compiled from: MusicApp */
    public static class b implements com.bumptech.glide.load.data.d<File> {

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public static final String[] f14965c = {"_data"};

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final Context f14966a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public final Uri f14967b;

        public b(Context context, Uri uri) {
            this.f14966a = context;
            this.f14967b = uri;
        }

        @Override // com.bumptech.glide.load.data.d
        public final Class<File> a() {
            return File.class;
        }

        @Override // com.bumptech.glide.load.data.d
        public final Ic.a d() {
            return Ic.a.LOCAL;
        }

        @Override // com.bumptech.glide.load.data.d
        public final void e(com.bumptech.glide.g gVar, com.bumptech.glide.load.data.d.a<? super File> aVar) {
            Cursor cursorQuery = this.f14966a.getContentResolver().query(this.f14967b, f14965c, null, null, null);
            String string = null;
            if (cursorQuery != null) {
                try {
                    string = cursorQuery.moveToFirst() ? cursorQuery.getString(cursorQuery.getColumnIndexOrThrow("_data")) : null;
                    cursorQuery.close();
                } catch (Throwable th2) {
                    cursorQuery.close();
                    throw th2;
                }
            }
            if (!TextUtils.isEmpty(string)) {
                aVar.f(new File(string));
                return;
            }
            aVar.c(new FileNotFoundException("Failed to find file path for: " + this.f14967b));
        }

        @Override // com.bumptech.glide.load.data.d
        public final void b() {
        }

        @Override // com.bumptech.glide.load.data.d
        public final void cancel() {
        }
    }
}
