package p327Pc;

import android.content.Context;
import android.database.Cursor;
import android.net.Uri;
import android.os.Environment;
import android.os.ParcelFileDescriptor;
import android.provider.MediaStore;
import android.text.TextUtils;
import com.bumptech.glide.EnumC16271g;
import com.bumptech.glide.load.data.InterfaceC16285d;
import java.io.File;
import java.io.FileNotFoundException;
import java.io.InputStream;
import p067D1.C0767v;
import p183Ic.C2364i;
import p183Ic.EnumC2356a;
import p306Oc.C4465v;
import p306Oc.InterfaceC4461r;
import p306Oc.InterfaceC4462s;
import p604dd.C18096d;

/* JADX INFO: renamed from: Pc.e */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final class C4609e<DataT> implements InterfaceC4461r<Uri, DataT> {

    /* JADX INFO: renamed from: a */
    public final Context f15568a;

    /* JADX INFO: renamed from: b */
    public final InterfaceC4461r<File, DataT> f15569b;

    /* JADX INFO: renamed from: c */
    public final InterfaceC4461r<Uri, DataT> f15570c;

    /* JADX INFO: renamed from: d */
    public final Class<DataT> f15571d;

    /* JADX INFO: renamed from: Pc.e$a */
    /* JADX INFO: compiled from: MusicApp */
    public static abstract class a<DataT> implements InterfaceC4462s<Uri, DataT> {

        /* JADX INFO: renamed from: a */
        public final Context f15572a;

        /* JADX INFO: renamed from: b */
        public final Class<DataT> f15573b;

        public a(Context context, Class<DataT> cls) {
            this.f15572a = context;
            this.f15573b = cls;
        }

        @Override // p306Oc.InterfaceC4462s
        /* JADX INFO: renamed from: c */
        public final InterfaceC4461r<Uri, DataT> mo6762c(C4465v c4465v) {
            Class<DataT> cls = this.f15573b;
            return new C4609e(this.f15572a, c4465v.m6792b(File.class, cls), c4465v.m6792b(Uri.class, cls), cls);
        }
    }

    /* JADX INFO: renamed from: Pc.e$b */
    /* JADX INFO: compiled from: MusicApp */
    public static final class b extends a<ParcelFileDescriptor> {
    }

    /* JADX INFO: renamed from: Pc.e$c */
    /* JADX INFO: compiled from: MusicApp */
    public static final class c extends a<InputStream> {
    }

    /* JADX INFO: renamed from: Pc.e$d */
    /* JADX INFO: compiled from: MusicApp */
    public static final class d<DataT> implements InterfaceC16285d<DataT> {

        /* JADX INFO: renamed from: l */
        public static final String[] f15574l = {"_data"};

        /* JADX INFO: renamed from: a */
        public final Context f15575a;

        /* JADX INFO: renamed from: b */
        public final InterfaceC4461r<File, DataT> f15576b;

        /* JADX INFO: renamed from: c */
        public final InterfaceC4461r<Uri, DataT> f15577c;

        /* JADX INFO: renamed from: d */
        public final Uri f15578d;

        /* JADX INFO: renamed from: e */
        public final int f15579e;

        /* JADX INFO: renamed from: f */
        public final int f15580f;

        /* JADX INFO: renamed from: g */
        public final C2364i f15581g;

        /* JADX INFO: renamed from: h */
        public final Class<DataT> f15582h;

        /* JADX INFO: renamed from: j */
        public volatile boolean f15583j;

        /* JADX INFO: renamed from: k */
        public volatile InterfaceC16285d<DataT> f15584k;

        public d(Context context, InterfaceC4461r<File, DataT> interfaceC4461r, InterfaceC4461r<Uri, DataT> interfaceC4461r2, Uri uri, int i10, int i11, C2364i c2364i, Class<DataT> cls) {
            this.f15575a = context.getApplicationContext();
            this.f15576b = interfaceC4461r;
            this.f15577c = interfaceC4461r2;
            this.f15578d = uri;
            this.f15579e = i10;
            this.f15580f = i11;
            this.f15581g = c2364i;
            this.f15582h = cls;
        }

        @Override // com.bumptech.glide.load.data.InterfaceC16285d
        /* JADX INFO: renamed from: a */
        public final Class<DataT> mo3227a() {
            return this.f15582h;
        }

        @Override // com.bumptech.glide.load.data.InterfaceC16285d
        /* JADX INFO: renamed from: b */
        public final void mo3228b() {
            InterfaceC16285d<DataT> interfaceC16285d = this.f15584k;
            if (interfaceC16285d != null) {
                interfaceC16285d.mo3228b();
            }
        }

        /* JADX INFO: renamed from: c */
        public final InterfaceC16285d<DataT> m6908c() throws Throwable {
            InterfaceC4461r.a<DataT> aVarMo6760b;
            Throwable th2;
            boolean zIsExternalStorageLegacy = Environment.isExternalStorageLegacy();
            Cursor cursor = null;
            Context context = this.f15575a;
            C2364i c2364i = this.f15581g;
            int i10 = this.f15580f;
            int i11 = this.f15579e;
            if (zIsExternalStorageLegacy) {
                Uri uri = this.f15578d;
                try {
                    Cursor cursorQuery = context.getContentResolver().query(uri, f15574l, null, null, null);
                    if (cursorQuery != null) {
                        try {
                            if (cursorQuery.moveToFirst()) {
                                String string = cursorQuery.getString(cursorQuery.getColumnIndexOrThrow("_data"));
                                if (TextUtils.isEmpty(string)) {
                                    throw new FileNotFoundException("File path was empty in media store for: " + uri);
                                }
                                File file = new File(string);
                                cursorQuery.close();
                                aVarMo6760b = this.f15576b.mo6760b(file, i11, i10, c2364i);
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
                Uri requireOriginal = this.f15578d;
                boolean zM1396g = C0767v.m1396g(requireOriginal);
                InterfaceC4461r<Uri, DataT> interfaceC4461r = this.f15577c;
                if (zM1396g && requireOriginal.getPathSegments().contains("picker")) {
                    aVarMo6760b = interfaceC4461r.mo6760b(requireOriginal, i11, i10, c2364i);
                } else {
                    if (context.checkSelfPermission("android.permission.ACCESS_MEDIA_LOCATION") == 0) {
                        requireOriginal = MediaStore.setRequireOriginal(requireOriginal);
                    }
                    aVarMo6760b = interfaceC4461r.mo6760b(requireOriginal, i11, i10, c2364i);
                }
            }
            if (aVarMo6760b != null) {
                return aVarMo6760b.f15164c;
            }
            return null;
        }

        @Override // com.bumptech.glide.load.data.InterfaceC16285d
        public final void cancel() {
            this.f15583j = true;
            InterfaceC16285d<DataT> interfaceC16285d = this.f15584k;
            if (interfaceC16285d != null) {
                interfaceC16285d.cancel();
            }
        }

        @Override // com.bumptech.glide.load.data.InterfaceC16285d
        /* JADX INFO: renamed from: d */
        public final EnumC2356a mo3229d() {
            return EnumC2356a.LOCAL;
        }

        @Override // com.bumptech.glide.load.data.InterfaceC16285d
        /* JADX INFO: renamed from: e */
        public final void mo3230e(EnumC16271g enumC16271g, InterfaceC16285d.a<? super DataT> aVar) throws Throwable {
            try {
                InterfaceC16285d<DataT> interfaceC16285dM6908c = m6908c();
                if (interfaceC16285dM6908c == null) {
                    aVar.mo5120c(new IllegalArgumentException("Failed to build fetcher for: " + this.f15578d));
                } else {
                    this.f15584k = interfaceC16285dM6908c;
                    if (this.f15583j) {
                        cancel();
                    } else {
                        interfaceC16285dM6908c.mo3230e(enumC16271g, aVar);
                    }
                }
            } catch (FileNotFoundException e10) {
                aVar.mo5120c(e10);
            }
        }
    }

    public C4609e(Context context, InterfaceC4461r<File, DataT> interfaceC4461r, InterfaceC4461r<Uri, DataT> interfaceC4461r2, Class<DataT> cls) {
        this.f15568a = context.getApplicationContext();
        this.f15569b = interfaceC4461r;
        this.f15570c = interfaceC4461r2;
        this.f15571d = cls;
    }

    @Override // p306Oc.InterfaceC4461r
    /* JADX INFO: renamed from: a */
    public final boolean mo6759a(Uri uri) {
        return C0767v.m1396g(uri);
    }

    @Override // p306Oc.InterfaceC4461r
    /* JADX INFO: renamed from: b */
    public final InterfaceC4461r.a mo6760b(Uri uri, int i10, int i11, C2364i c2364i) {
        Uri uri2 = uri;
        return new InterfaceC4461r.a(new C18096d(uri2), new d(this.f15568a, this.f15569b, this.f15570c, uri2, i10, i11, c2364i, this.f15571d));
    }
}
