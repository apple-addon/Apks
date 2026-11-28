package p306Oc;

import android.content.res.AssetFileDescriptor;
import android.net.Uri;
import android.os.ParcelFileDescriptor;
import android.text.TextUtils;
import java.io.File;
import java.io.InputStream;
import p183Ic.C2364i;

/* JADX INFO: renamed from: Oc.y */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final class C4468y<Data> implements InterfaceC4461r<String, Data> {

    /* JADX INFO: renamed from: a */
    public final InterfaceC4461r<Uri, Data> f15196a;

    /* JADX INFO: renamed from: Oc.y$a */
    /* JADX INFO: compiled from: MusicApp */
    public static final class a implements InterfaceC4462s<String, AssetFileDescriptor> {
        @Override // p306Oc.InterfaceC4462s
        /* JADX INFO: renamed from: c */
        public final InterfaceC4461r<String, AssetFileDescriptor> mo6762c(C4465v c4465v) {
            return new C4468y(c4465v.m6792b(Uri.class, AssetFileDescriptor.class));
        }
    }

    /* JADX INFO: renamed from: Oc.y$b */
    /* JADX INFO: compiled from: MusicApp */
    public static class b implements InterfaceC4462s<String, ParcelFileDescriptor> {
        @Override // p306Oc.InterfaceC4462s
        /* JADX INFO: renamed from: c */
        public final InterfaceC4461r<String, ParcelFileDescriptor> mo6762c(C4465v c4465v) {
            return new C4468y(c4465v.m6792b(Uri.class, ParcelFileDescriptor.class));
        }
    }

    /* JADX INFO: renamed from: Oc.y$c */
    /* JADX INFO: compiled from: MusicApp */
    public static class c implements InterfaceC4462s<String, InputStream> {
        @Override // p306Oc.InterfaceC4462s
        /* JADX INFO: renamed from: c */
        public final InterfaceC4461r<String, InputStream> mo6762c(C4465v c4465v) {
            return new C4468y(c4465v.m6792b(Uri.class, InputStream.class));
        }
    }

    public C4468y(InterfaceC4461r<Uri, Data> interfaceC4461r) {
        this.f15196a = interfaceC4461r;
    }

    @Override // p306Oc.InterfaceC4461r
    /* JADX INFO: renamed from: a */
    public final /* bridge */ /* synthetic */ boolean mo6759a(String str) {
        return true;
    }

    @Override // p306Oc.InterfaceC4461r
    /* JADX INFO: renamed from: b */
    public final InterfaceC4461r.a mo6760b(String str, int i10, int i11, C2364i c2364i) {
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
            InterfaceC4461r<Uri, Data> interfaceC4461r = this.f15196a;
            if (interfaceC4461r.mo6759a(uriFromFile)) {
                return interfaceC4461r.mo6760b(uriFromFile, i10, i11, c2364i);
            }
        }
        return null;
    }
}
