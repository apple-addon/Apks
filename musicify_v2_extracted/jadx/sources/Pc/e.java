package Pc;

import Ic.i;
import Oc.r;
import Oc.s;
import Oc.v;
import android.content.Context;
import android.database.Cursor;
import android.net.Uri;
import android.os.Environment;
import android.os.ParcelFileDescriptor;
import android.provider.MediaStore;
import android.text.TextUtils;
import com.bumptech.glide.g;
import java.io.File;
import java.io.FileNotFoundException;
import java.io.InputStream;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final class e<DataT> implements r<Uri, DataT> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final Context f15378a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final r<File, DataT> f15379b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final r<Uri, DataT> f15380c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final Class<DataT> f15381d;

    /* JADX INFO: compiled from: MusicApp */
    public static abstract class a<DataT> implements s<Uri, DataT> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final Context f15382a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public final Class<DataT> f15383b;

        public a(Context context, Class<DataT> cls) {
            this.f15382a = context;
            this.f15383b = cls;
        }

        @Override // Oc.s
        public final r<Uri, DataT> c(v vVar) {
            Class<DataT> cls = this.f15383b;
            return new e(this.f15382a, vVar.b(File.class, cls), vVar.b(Uri.class, cls), cls);
        }
    }

    /* JADX INFO: compiled from: MusicApp */
    public static final class b extends a<ParcelFileDescriptor> {
    }

    /* JADX INFO: compiled from: MusicApp */
    public static final class c extends a<InputStream> {
    }

    /* JADX INFO: compiled from: MusicApp */
    public static final class d<DataT> implements com.bumptech.glide.load.data.d<DataT> {
        public static final String[] l = {"_data"};

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final Context f15384a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public final r<File, DataT> f15385b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public final r<Uri, DataT> f15386c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        public final Uri f15387d;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        public final int f15388e;

        /* JADX INFO: renamed from: f, reason: collision with root package name */
        public final int f15389f;

        /* JADX INFO: renamed from: g, reason: collision with root package name */
        public final i f15390g;

        /* JADX INFO: renamed from: h, reason: collision with root package name */
        public final Class<DataT> f15391h;

        /* JADX INFO: renamed from: j, reason: collision with root package name */
        public volatile boolean f15392j;

        /* JADX INFO: renamed from: k, reason: collision with root package name */
        public volatile com.bumptech.glide.load.data.d<DataT> f15393k;

        public d(Context context, r<File, DataT> rVar, r<Uri, DataT> rVar2, Uri uri, int i10, int i11, i iVar, Class<DataT> cls) {
            this.f15384a = context.getApplicationContext();
            this.f15385b = rVar;
            this.f15386c = rVar2;
            this.f15387d = uri;
            this.f15388e = i10;
            this.f15389f = i11;
            this.f15390g = iVar;
            this.f15391h = cls;
        }

        @Override // com.bumptech.glide.load.data.d
        public final Class<DataT> a() {
            return this.f15391h;
        }

        @Override // com.bumptech.glide.load.data.d
        public final void b() {
            com.bumptech.glide.load.data.d<DataT> dVar = this.f15393k;
            if (dVar != null) {
                dVar.b();
            }
        }

        public final com.bumptech.glide.load.data.d<DataT> c() throws Throwable {
            r.a<DataT> aVarB;
            Throwable th2;
            boolean zIsExternalStorageLegacy = Environment.isExternalStorageLegacy();
            Cursor cursor = null;
            Context context = this.f15384a;
            i iVar = this.f15390g;
            int i10 = this.f15389f;
            int i11 = this.f15388e;
            if (zIsExternalStorageLegacy) {
                Uri uri = this.f15387d;
                try {
                    Cursor cursorQuery = context.getContentResolver().query(uri, l, null, null, null);
                    if (cursorQuery != null) {
                        try {
                            if (cursorQuery.moveToFirst()) {
                                String string = cursorQuery.getString(cursorQuery.getColumnIndexOrThrow("_data"));
                                if (TextUtils.isEmpty(string)) {
                                    throw new FileNotFoundException("File path was empty in media store for: " + uri);
                                }
                                File file = new File(string);
                                cursorQuery.close();
                                aVarB = this.f15385b.b(file, i11, i10, iVar);
                            }
                        } catch (Throwable th3) {
                            th2 = th3;
                            cursor = cursorQuery;
                            if (cursor == null) {
                                throw th2;
                            }
                            cursor.close();
                            throw th2;
                        }
                    }
                    throw new FileNotFoundException("Failed to media store entry for: " + uri);
                } catch (Throwable th4) {
                    th2 = th4;
                }
            } else {
                Uri requireOriginal = this.f15387d;
                boolean zG = D1.v.g(requireOriginal);
                r<Uri, DataT> rVar = this.f15386c;
                if (zG && requireOriginal.getPathSegments().contains("picker")) {
                    aVarB = rVar.b(requireOriginal, i11, i10, iVar);
                } else {
                    if (context.checkSelfPermission("android.permission.ACCESS_MEDIA_LOCATION") == 0) {
                        requireOriginal = MediaStore.setRequireOriginal(requireOriginal);
                    }
                    aVarB = rVar.b(requireOriginal, i11, i10, iVar);
                }
            }
            if (aVarB != null) {
                return aVarB.f14975c;
            }
            return null;
        }

        @Override // com.bumptech.glide.load.data.d
        public final void cancel() {
            this.f15392j = true;
            com.bumptech.glide.load.data.d<DataT> dVar = this.f15393k;
            if (dVar != null) {
                dVar.cancel();
            }
        }

        @Override // com.bumptech.glide.load.data.d
        public final Ic.a d() {
            return Ic.a.LOCAL;
        }

        @Override // com.bumptech.glide.load.data.d
        public final void e(g gVar, com.bumptech.glide.load.data.d.a<? super DataT> aVar) throws Throwable {
            try {
                com.bumptech.glide.load.data.d<DataT> dVarC = c();
                if (dVarC == null) {
                    aVar.c(new IllegalArgumentException("Failed to build fetcher for: " + this.f15387d));
                } else {
                    this.f15393k = dVarC;
                    if (this.f15392j) {
                        cancel();
                    } else {
                        dVarC.e(gVar, aVar);
                    }
                }
            } catch (FileNotFoundException e10) {
                aVar.c(e10);
            }
        }
    }

    public e(Context context, r<File, DataT> rVar, r<Uri, DataT> rVar2, Class<DataT> cls) {
        this.f15378a = context.getApplicationContext();
        this.f15379b = rVar;
        this.f15380c = rVar2;
        this.f15381d = cls;
    }

    @Override // Oc.r
    public final boolean a(Uri uri) {
        return D1.v.g(uri);
    }

    @Override // Oc.r
    public final r.a b(Uri uri, int i10, int i11, i iVar) {
        Uri uri2 = uri;
        return new r.a(new p081dd.d(uri2), new d(this.f15378a, this.f15379b, this.f15380c, uri2, i10, i11, iVar, this.f15381d));
    }
}
