package Jc;

import android.content.ContentResolver;
import android.content.Context;
import android.database.Cursor;
import android.net.Uri;
import android.provider.MediaStore;
import android.text.TextUtils;
import android.util.Log;
import com.bumptech.glide.g;
import java.io.File;
import java.io.FileNotFoundException;
import java.io.IOException;
import java.io.InputStream;
import java.util.Objects;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final class b implements com.bumptech.glide.load.data.d<InputStream> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final Uri f9305a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final d f9306b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public InputStream f9307c;

    /* JADX INFO: compiled from: MusicApp */
    public static class a implements c {

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public static final String[] f9308b = {"_data"};

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final ContentResolver f9309a;

        public a(ContentResolver contentResolver) {
            this.f9309a = contentResolver;
        }

        @Override // Jc.c
        public final Cursor a(Uri uri) {
            String lastPathSegment = uri.getLastPathSegment();
            return this.f9309a.query(MediaStore.Images.Thumbnails.EXTERNAL_CONTENT_URI, f9308b, "kind = 1 AND image_id = ?", new String[]{lastPathSegment}, null);
        }
    }

    /* JADX INFO: renamed from: Jc.b$b, reason: collision with other inner class name */
    /* JADX INFO: compiled from: MusicApp */
    public static class C0079b implements c {

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public static final String[] f9310b = {"_data"};

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final ContentResolver f9311a;

        public C0079b(ContentResolver contentResolver) {
            this.f9311a = contentResolver;
        }

        @Override // Jc.c
        public final Cursor a(Uri uri) {
            String lastPathSegment = uri.getLastPathSegment();
            return this.f9311a.query(MediaStore.Video.Thumbnails.EXTERNAL_CONTENT_URI, f9310b, "kind = 1 AND video_id = ?", new String[]{lastPathSegment}, null);
        }
    }

    public b(Uri uri, d dVar) {
        this.f9305a = uri;
        this.f9306b = dVar;
    }

    public static b c(Context context, Uri uri, c cVar) {
        return new b(uri, new d(com.bumptech.glide.c.a(context).f52346c.a().e(), cVar, com.bumptech.glide.c.a(context).f52347d, context.getContentResolver()));
    }

    @Override // com.bumptech.glide.load.data.d
    public final Class<InputStream> a() {
        return InputStream.class;
    }

    @Override // com.bumptech.glide.load.data.d
    public final void b() {
        InputStream inputStream = this.f9307c;
        if (inputStream != null) {
            try {
                inputStream.close();
            } catch (IOException unused) {
            }
        }
    }

    @Override // com.bumptech.glide.load.data.d
    public final Ic.a d() {
        return Ic.a.LOCAL;
    }

    @Override // com.bumptech.glide.load.data.d
    public final void e(g gVar, com.bumptech.glide.load.data.d.a<? super InputStream> aVar) throws Throwable {
        try {
            InputStream inputStreamF = f();
            this.f9307c = inputStreamF;
            aVar.f(inputStreamF);
        } catch (FileNotFoundException e10) {
            Log.isLoggable("MediaStoreThumbFetcher", 3);
            aVar.c(e10);
        }
    }

    /* JADX WARN: Code duplicated, block: B:24:0x0042  */
    /* JADX WARN: Code duplicated, block: B:25:0x0044  */
    /* JADX WARN: Code duplicated, block: B:27:0x0054  */
    /* JADX WARN: Code duplicated, block: B:52:0x00b6  */
    /* JADX WARN: Code duplicated, block: B:54:0x00b9  */
    /* JADX WARN: Code duplicated, block: B:57:0x00c2  */
    /* JADX WARN: Code duplicated, block: B:63:0x009b A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:69:0x008d A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:79:? A[RETURN, SYNTHETIC] */
    public final InputStream f() throws Throwable {
        Cursor cursorA;
        String string;
        boolean zIsEmpty;
        ContentResolver contentResolver;
        File file;
        InputStream inputStreamOpenInputStream;
        int iA;
        Uri uri = this.f9305a;
        d dVar = this.f9306b;
        Cursor cursor = null;
        inputStreamOpenInputStream = null;
        InputStream inputStreamOpenInputStream2 = null;
        try {
            cursorA = dVar.f9314b.a(uri);
            if (cursorA != null) {
                try {
                    try {
                        if (cursorA.moveToFirst()) {
                            string = cursorA.getString(0);
                            cursorA.close();
                        }
                    } catch (SecurityException unused) {
                        if (Log.isLoggable("ThumbStreamOpener", 3)) {
                            Objects.toString(uri);
                        }
                        if (cursorA != null) {
                        }
                        string = null;
                        zIsEmpty = TextUtils.isEmpty(string);
                        contentResolver = dVar.f9316d;
                        if (zIsEmpty) {
                            inputStreamOpenInputStream = null;
                        } else {
                            dVar.f9313a.getClass();
                            file = new File(string);
                            if (file.exists()) {
                                inputStreamOpenInputStream = null;
                            } else {
                                inputStreamOpenInputStream = null;
                            }
                        }
                        if (inputStreamOpenInputStream != null) {
                            try {
                                try {
                                    inputStreamOpenInputStream2 = contentResolver.openInputStream(uri);
                                    iA = com.bumptech.glide.load.a.a(dVar.f9317e, inputStreamOpenInputStream2, dVar.f9315c);
                                    if (inputStreamOpenInputStream2 != null) {
                                        try {
                                            inputStreamOpenInputStream2.close();
                                        } catch (IOException unused2) {
                                        }
                                    }
                                } catch (IOException | NullPointerException unused3) {
                                    if (Log.isLoggable("ThumbStreamOpener", 3)) {
                                        Objects.toString(uri);
                                    }
                                    if (inputStreamOpenInputStream2 != null) {
                                        try {
                                            inputStreamOpenInputStream2.close();
                                        } catch (IOException unused4) {
                                        }
                                    }
                                    iA = -1;
                                    if (iA != -1) {
                                        return new com.bumptech.glide.load.data.g(iA, inputStreamOpenInputStream);
                                    }
                                    return inputStreamOpenInputStream;
                                }
                            } catch (Throwable th2) {
                                if (inputStreamOpenInputStream2 != null) {
                                    try {
                                        inputStreamOpenInputStream2.close();
                                    } catch (IOException unused5) {
                                    }
                                }
                                throw th2;
                            }
                        } else {
                            iA = -1;
                        }
                        if (iA != -1) {
                            return new com.bumptech.glide.load.data.g(iA, inputStreamOpenInputStream);
                        }
                        return inputStreamOpenInputStream;
                    }
                    zIsEmpty = TextUtils.isEmpty(string);
                    contentResolver = dVar.f9316d;
                    if (zIsEmpty) {
                        inputStreamOpenInputStream = null;
                    } else {
                        dVar.f9313a.getClass();
                        file = new File(string);
                        if (file.exists() || 0 >= file.length()) {
                            inputStreamOpenInputStream = null;
                        } else {
                            Uri uriFromFile = Uri.fromFile(file);
                            try {
                                inputStreamOpenInputStream = contentResolver.openInputStream(uriFromFile);
                            } catch (NullPointerException e10) {
                                throw ((FileNotFoundException) new FileNotFoundException("NPE opening uri: " + uri + " -> " + uriFromFile).initCause(e10));
                            }
                        }
                    }
                    if (inputStreamOpenInputStream != null) {
                        inputStreamOpenInputStream2 = contentResolver.openInputStream(uri);
                        iA = com.bumptech.glide.load.a.a(dVar.f9317e, inputStreamOpenInputStream2, dVar.f9315c);
                        if (inputStreamOpenInputStream2 != null) {
                            inputStreamOpenInputStream2.close();
                        }
                    } else {
                        iA = -1;
                    }
                    if (iA != -1) {
                        return new com.bumptech.glide.load.data.g(iA, inputStreamOpenInputStream);
                    }
                    return inputStreamOpenInputStream;
                } catch (Throwable th3) {
                    th = th3;
                    cursor = cursorA;
                    if (cursor != null) {
                        cursor.close();
                    }
                    throw th;
                }
            }
            if (cursorA != null) {
                cursorA.close();
            }
        } catch (SecurityException unused6) {
            cursorA = null;
        } catch (Throwable th4) {
            th = th4;
            if (cursor != null) {
                cursor.close();
            }
            throw th;
        }
        string = null;
        zIsEmpty = TextUtils.isEmpty(string);
        contentResolver = dVar.f9316d;
        if (zIsEmpty) {
            inputStreamOpenInputStream = null;
        } else {
            dVar.f9313a.getClass();
            file = new File(string);
            if (file.exists()) {
                inputStreamOpenInputStream = null;
            } else {
                inputStreamOpenInputStream = null;
            }
        }
        if (inputStreamOpenInputStream != null) {
            inputStreamOpenInputStream2 = contentResolver.openInputStream(uri);
            iA = com.bumptech.glide.load.a.a(dVar.f9317e, inputStreamOpenInputStream2, dVar.f9315c);
            if (inputStreamOpenInputStream2 != null) {
                inputStreamOpenInputStream2.close();
            }
        } else {
            iA = -1;
        }
        if (iA != -1) {
            return new com.bumptech.glide.load.data.g(iA, inputStreamOpenInputStream);
        }
        return inputStreamOpenInputStream;
    }

    @Override // com.bumptech.glide.load.data.d
    public final void cancel() {
    }
}
