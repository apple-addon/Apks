package p306Oc;

import android.content.res.AssetFileDescriptor;
import android.content.res.Resources;
import android.net.Uri;
import android.util.Log;
import java.io.InputStream;
import p183Ic.C2364i;

/* JADX INFO: renamed from: Oc.w */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final class C4466w<Data> implements InterfaceC4461r<Integer, Data> {

    /* JADX INFO: renamed from: a */
    public final InterfaceC4461r<Uri, Data> f15187a;

    /* JADX INFO: renamed from: b */
    public final Resources f15188b;

    /* JADX INFO: renamed from: Oc.w$a */
    /* JADX INFO: compiled from: MusicApp */
    public static final class a implements InterfaceC4462s<Integer, AssetFileDescriptor> {

        /* JADX INFO: renamed from: a */
        public final Resources f15189a;

        public a(Resources resources) {
            this.f15189a = resources;
        }

        @Override // p306Oc.InterfaceC4462s
        /* JADX INFO: renamed from: c */
        public final InterfaceC4461r<Integer, AssetFileDescriptor> mo6762c(C4465v c4465v) {
            return new C4466w(this.f15189a, c4465v.m6792b(Uri.class, AssetFileDescriptor.class));
        }
    }

    /* JADX INFO: renamed from: Oc.w$b */
    /* JADX INFO: compiled from: MusicApp */
    public static class b implements InterfaceC4462s<Integer, InputStream> {

        /* JADX INFO: renamed from: a */
        public final Resources f15190a;

        public b(Resources resources) {
            this.f15190a = resources;
        }

        @Override // p306Oc.InterfaceC4462s
        /* JADX INFO: renamed from: c */
        public final InterfaceC4461r<Integer, InputStream> mo6762c(C4465v c4465v) {
            return new C4466w(this.f15190a, c4465v.m6792b(Uri.class, InputStream.class));
        }
    }

    /* JADX INFO: renamed from: Oc.w$c */
    /* JADX INFO: compiled from: MusicApp */
    public static class c implements InterfaceC4462s<Integer, Uri> {

        /* JADX INFO: renamed from: a */
        public final Resources f15191a;

        public c(Resources resources) {
            this.f15191a = resources;
        }

        @Override // p306Oc.InterfaceC4462s
        /* JADX INFO: renamed from: c */
        public final InterfaceC4461r<Integer, Uri> mo6762c(C4465v c4465v) {
            return new C4466w(this.f15191a, C4469z.f15197a);
        }
    }

    public C4466w(Resources resources, InterfaceC4461r<Uri, Data> interfaceC4461r) {
        this.f15188b = resources;
        this.f15187a = interfaceC4461r;
    }

    @Override // p306Oc.InterfaceC4461r
    /* JADX INFO: renamed from: a */
    public final /* bridge */ /* synthetic */ boolean mo6759a(Integer num) {
        return true;
    }

    @Override // p306Oc.InterfaceC4461r
    /* JADX INFO: renamed from: b */
    public final InterfaceC4461r.a mo6760b(Integer num, int i10, int i11, C2364i c2364i) {
        Uri uri;
        Integer num2 = num;
        Resources resources = this.f15188b;
        try {
            uri = Uri.parse("android.resource://" + resources.getResourcePackageName(num2.intValue()) + '/' + resources.getResourceTypeName(num2.intValue()) + '/' + resources.getResourceEntryName(num2.intValue()));
        } catch (Resources.NotFoundException unused) {
            Log.isLoggable("ResourceLoader", 5);
            uri = null;
        }
        if (uri == null) {
            return null;
        }
        return this.f15187a.mo6760b(uri, i10, i11, c2364i);
    }
}
