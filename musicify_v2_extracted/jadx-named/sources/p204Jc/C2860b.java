package p204Jc;

import android.content.ContentResolver;
import android.content.Context;
import android.database.Cursor;
import android.net.Uri;
import android.provider.MediaStore;
import android.text.TextUtils;
import android.util.Log;
import com.bumptech.glide.ComponentCallbacks2C16267c;
import com.bumptech.glide.EnumC16271g;
import com.bumptech.glide.load.C16280a;
import com.bumptech.glide.load.data.C16288g;
import com.bumptech.glide.load.data.InterfaceC16285d;
import java.io.File;
import java.io.FileNotFoundException;
import java.io.IOException;
import java.io.InputStream;
import java.util.Objects;
import p183Ic.EnumC2356a;

/* JADX INFO: renamed from: Jc.b */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final class C2860b implements InterfaceC16285d<InputStream> {

    /* JADX INFO: renamed from: a */
    public final Uri f9417a;

    /* JADX INFO: renamed from: b */
    public final C2862d f9418b;

    /* JADX INFO: renamed from: c */
    public InputStream f9419c;

    /* JADX INFO: renamed from: Jc.b$a */
    /* JADX INFO: compiled from: MusicApp */
    public static class a implements InterfaceC2861c {

        /* JADX INFO: renamed from: b */
        public static final String[] f9420b = {"_data"};

        /* JADX INFO: renamed from: a */
        public final ContentResolver f9421a;

        public a(ContentResolver contentResolver) {
            this.f9421a = contentResolver;
        }

        @Override // p204Jc.InterfaceC2861c
        /* JADX INFO: renamed from: a */
        public final Cursor mo4710a(Uri uri) {
            String lastPathSegment = uri.getLastPathSegment();
            return this.f9421a.query(MediaStore.Images.Thumbnails.EXTERNAL_CONTENT_URI, f9420b, "kind = 1 AND image_id = ?", new String[]{lastPathSegment}, null);
        }
    }

    /* JADX INFO: renamed from: Jc.b$b */
    /* JADX INFO: compiled from: MusicApp */
    public static class b implements InterfaceC2861c {

        /* JADX INFO: renamed from: b */
        public static final String[] f9422b = {"_data"};

        /* JADX INFO: renamed from: a */
        public final ContentResolver f9423a;

        public b(ContentResolver contentResolver) {
            this.f9423a = contentResolver;
        }

        @Override // p204Jc.InterfaceC2861c
        /* JADX INFO: renamed from: a */
        public final Cursor mo4710a(Uri uri) {
            String lastPathSegment = uri.getLastPathSegment();
            return this.f9423a.query(MediaStore.Video.Thumbnails.EXTERNAL_CONTENT_URI, f9422b, "kind = 1 AND video_id = ?", new String[]{lastPathSegment}, null);
        }
    }

    public C2860b(Uri uri, C2862d c2862d) {
        this.f9417a = uri;
        this.f9418b = c2862d;
    }

    /* JADX INFO: renamed from: c */
    public static C2860b m4708c(Context context, Uri uri, InterfaceC2861c interfaceC2861c) {
        return new C2860b(uri, new C2862d(ComponentCallbacks2C16267c.m20091a(context).f53760c.m20096a().m20101e(), interfaceC2861c, ComponentCallbacks2C16267c.m20091a(context).f53761d, context.getContentResolver()));
    }

    @Override // com.bumptech.glide.load.data.InterfaceC16285d
    /* JADX INFO: renamed from: a */
    public final Class<InputStream> mo3227a() {
        return InputStream.class;
    }

    @Override // com.bumptech.glide.load.data.InterfaceC16285d
    /* JADX INFO: renamed from: b */
    public final void mo3228b() {
        InputStream inputStream = this.f9419c;
        if (inputStream != null) {
            try {
                inputStream.close();
            } catch (IOException unused) {
            }
        }
    }

    @Override // com.bumptech.glide.load.data.InterfaceC16285d
    /* JADX INFO: renamed from: d */
    public final EnumC2356a mo3229d() {
        return EnumC2356a.LOCAL;
    }

    @Override // com.bumptech.glide.load.data.InterfaceC16285d
    /* JADX INFO: renamed from: e */
    public final void mo3230e(EnumC16271g enumC16271g, InterfaceC16285d.a<? super InputStream> aVar) throws Throwable {
        try {
            InputStream inputStreamM4709f = m4709f();
            this.f9419c = inputStreamM4709f;
            aVar.mo5121f(inputStreamM4709f);
        } catch (FileNotFoundException e10) {
            Log.isLoggable("MediaStoreThumbFetcher", 3);
            aVar.mo5120c(e10);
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
    /* JADX INFO: renamed from: f */
    public final InputStream m4709f() throws Throwable {
        Cursor cursorMo4710a;
        String string;
        boolean zIsEmpty;
        ContentResolver contentResolver;
        File file;
        InputStream inputStreamOpenInputStream;
        int iM20117a;
        Uri uri = this.f9417a;
        C2862d c2862d = this.f9418b;
        Cursor cursor = null;
        inputStreamOpenInputStream = null;
        InputStream inputStreamOpenInputStream2 = null;
        try {
            cursorMo4710a = c2862d.f9426b.mo4710a(uri);
            if (cursorMo4710a != null) {
                try {
                    try {
                        if (cursorMo4710a.moveToFirst()) {
                            string = cursorMo4710a.getString(0);
                            cursorMo4710a.close();
                        }
                    } catch (SecurityException unused) {
                        if (Log.isLoggable("ThumbStreamOpener", 3)) {
                            Objects.toString(uri);
                        }
                        if (cursorMo4710a != null) {
                        }
                        string = null;
                        zIsEmpty = TextUtils.isEmpty(string);
                        contentResolver = c2862d.f9428d;
                        if (zIsEmpty) {
                            inputStreamOpenInputStream = null;
                        } else {
                            c2862d.f9425a.getClass();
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
                                    iM20117a = C16280a.m20117a(c2862d.f9429e, inputStreamOpenInputStream2, c2862d.f9427c);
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
                                    iM20117a = -1;
                                    if (iM20117a != -1) {
                                        return new C16288g(iM20117a, inputStreamOpenInputStream);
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
                            iM20117a = -1;
                        }
                        if (iM20117a != -1) {
                            return new C16288g(iM20117a, inputStreamOpenInputStream);
                        }
                        return inputStreamOpenInputStream;
                    }
                    zIsEmpty = TextUtils.isEmpty(string);
                    contentResolver = c2862d.f9428d;
                    if (zIsEmpty) {
                        inputStreamOpenInputStream = null;
                    } else {
                        c2862d.f9425a.getClass();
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
                        iM20117a = C16280a.m20117a(c2862d.f9429e, inputStreamOpenInputStream2, c2862d.f9427c);
                        if (inputStreamOpenInputStream2 != null) {
                            inputStreamOpenInputStream2.close();
                        }
                    } else {
                        iM20117a = -1;
                    }
                    if (iM20117a != -1) {
                        return new C16288g(iM20117a, inputStreamOpenInputStream);
                    }
                    return inputStreamOpenInputStream;
                } catch (Throwable th3) {
                    th = th3;
                    cursor = cursorMo4710a;
                    if (cursor != null) {
                        cursor.close();
                    }
                    throw th;
                }
            }
            if (cursorMo4710a != null) {
                cursorMo4710a.close();
            }
        } catch (SecurityException unused6) {
            cursorMo4710a = null;
        } catch (Throwable th4) {
            th = th4;
            if (cursor != null) {
                cursor.close();
            }
            throw th;
        }
        string = null;
        zIsEmpty = TextUtils.isEmpty(string);
        contentResolver = c2862d.f9428d;
        if (zIsEmpty) {
            inputStreamOpenInputStream = null;
        } else {
            c2862d.f9425a.getClass();
            file = new File(string);
            if (file.exists()) {
                inputStreamOpenInputStream = null;
            } else {
                inputStreamOpenInputStream = null;
            }
        }
        if (inputStreamOpenInputStream != null) {
            inputStreamOpenInputStream2 = contentResolver.openInputStream(uri);
            iM20117a = C16280a.m20117a(c2862d.f9429e, inputStreamOpenInputStream2, c2862d.f9427c);
            if (inputStreamOpenInputStream2 != null) {
                inputStreamOpenInputStream2.close();
            }
        } else {
            iM20117a = -1;
        }
        if (iM20117a != -1) {
            return new C16288g(iM20117a, inputStreamOpenInputStream);
        }
        return inputStreamOpenInputStream;
    }

    @Override // com.bumptech.glide.load.data.InterfaceC16285d
    public final void cancel() {
    }
}
