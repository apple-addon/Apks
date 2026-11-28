package p306Oc;

import android.content.Context;
import android.database.Cursor;
import android.net.Uri;
import android.text.TextUtils;
import com.bumptech.glide.EnumC16271g;
import com.bumptech.glide.load.data.InterfaceC16285d;
import java.io.File;
import java.io.FileNotFoundException;
import p067D1.C0767v;
import p183Ic.C2364i;
import p183Ic.EnumC2356a;
import p604dd.C18096d;

/* JADX INFO: renamed from: Oc.n */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final class C4457n implements InterfaceC4461r<Uri, File> {

    /* JADX INFO: renamed from: a */
    public final Context f15152a;

    /* JADX INFO: renamed from: Oc.n$a */
    /* JADX INFO: compiled from: MusicApp */
    public static final class a implements InterfaceC4462s<Uri, File> {

        /* JADX INFO: renamed from: a */
        public final Context f15153a;

        public a(Context context) {
            this.f15153a = context;
        }

        @Override // p306Oc.InterfaceC4462s
        /* JADX INFO: renamed from: c */
        public final InterfaceC4461r<Uri, File> mo6762c(C4465v c4465v) {
            return new C4457n(this.f15153a);
        }
    }

    public C4457n(Context context) {
        this.f15152a = context;
    }

    @Override // p306Oc.InterfaceC4461r
    /* JADX INFO: renamed from: a */
    public final boolean mo6759a(Uri uri) {
        return C0767v.m1396g(uri);
    }

    @Override // p306Oc.InterfaceC4461r
    /* JADX INFO: renamed from: b */
    public final InterfaceC4461r.a<File> mo6760b(Uri uri, int i10, int i11, C2364i c2364i) {
        Uri uri2 = uri;
        return new InterfaceC4461r.a<>(new C18096d(uri2), new b(this.f15152a, uri2));
    }

    /* JADX INFO: renamed from: Oc.n$b */
    /* JADX INFO: compiled from: MusicApp */
    public static class b implements InterfaceC16285d<File> {

        /* JADX INFO: renamed from: c */
        public static final String[] f15154c = {"_data"};

        /* JADX INFO: renamed from: a */
        public final Context f15155a;

        /* JADX INFO: renamed from: b */
        public final Uri f15156b;

        public b(Context context, Uri uri) {
            this.f15155a = context;
            this.f15156b = uri;
        }

        @Override // com.bumptech.glide.load.data.InterfaceC16285d
        /* JADX INFO: renamed from: a */
        public final Class<File> mo3227a() {
            return File.class;
        }

        @Override // com.bumptech.glide.load.data.InterfaceC16285d
        /* JADX INFO: renamed from: d */
        public final EnumC2356a mo3229d() {
            return EnumC2356a.LOCAL;
        }

        @Override // com.bumptech.glide.load.data.InterfaceC16285d
        /* JADX INFO: renamed from: e */
        public final void mo3230e(EnumC16271g enumC16271g, InterfaceC16285d.a<? super File> aVar) {
            Cursor cursorQuery = this.f15155a.getContentResolver().query(this.f15156b, f15154c, null, null, null);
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
                aVar.mo5121f(new File(string));
                return;
            }
            aVar.mo5120c(new FileNotFoundException("Failed to find file path for: " + this.f15156b));
        }

        @Override // com.bumptech.glide.load.data.InterfaceC16285d
        /* JADX INFO: renamed from: b */
        public final void mo3228b() {
        }

        @Override // com.bumptech.glide.load.data.InterfaceC16285d
        public final void cancel() {
        }
    }
}
