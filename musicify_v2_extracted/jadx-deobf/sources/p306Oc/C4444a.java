package p306Oc;

import android.content.res.AssetFileDescriptor;
import android.content.res.AssetManager;
import android.net.Uri;
import com.bumptech.glide.load.data.C16289h;
import com.bumptech.glide.load.data.C16294m;
import com.bumptech.glide.load.data.InterfaceC16285d;
import java.io.InputStream;
import p183Ic.C2364i;
import p604dd.C18096d;

/* JADX INFO: renamed from: Oc.a */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final class C4444a<Data> implements InterfaceC4461r<Uri, Data> {

    /* JADX INFO: renamed from: a */
    public final AssetManager f15110a;

    /* JADX INFO: renamed from: b */
    public final Object f15111b;

    /* JADX INFO: renamed from: Oc.a$a */
    /* JADX INFO: compiled from: MusicApp */
    public interface a<Data> {
        /* JADX INFO: renamed from: a */
        InterfaceC16285d<Data> mo6763a(AssetManager assetManager, String str);
    }

    /* JADX INFO: renamed from: Oc.a$b */
    /* JADX INFO: compiled from: MusicApp */
    public static class b implements InterfaceC4462s<Uri, AssetFileDescriptor>, a<AssetFileDescriptor> {

        /* JADX INFO: renamed from: a */
        public final AssetManager f15112a;

        public b(AssetManager assetManager) {
            this.f15112a = assetManager;
        }

        @Override // p306Oc.C4444a.a
        /* JADX INFO: renamed from: a */
        public final InterfaceC16285d<AssetFileDescriptor> mo6763a(AssetManager assetManager, String str) {
            return new C16289h(assetManager, str);
        }

        @Override // p306Oc.InterfaceC4462s
        /* JADX INFO: renamed from: c */
        public final InterfaceC4461r<Uri, AssetFileDescriptor> mo6762c(C4465v c4465v) {
            return new C4444a(this.f15112a, this);
        }
    }

    /* JADX INFO: renamed from: Oc.a$c */
    /* JADX INFO: compiled from: MusicApp */
    public static class c implements InterfaceC4462s<Uri, InputStream>, a<InputStream> {

        /* JADX INFO: renamed from: a */
        public final AssetManager f15113a;

        public c(AssetManager assetManager) {
            this.f15113a = assetManager;
        }

        @Override // p306Oc.C4444a.a
        /* JADX INFO: renamed from: a */
        public final InterfaceC16285d<InputStream> mo6763a(AssetManager assetManager, String str) {
            return new C16294m(assetManager, str);
        }

        @Override // p306Oc.InterfaceC4462s
        /* JADX INFO: renamed from: c */
        public final InterfaceC4461r<Uri, InputStream> mo6762c(C4465v c4465v) {
            return new C4444a(this.f15113a, this);
        }
    }

    public C4444a(AssetManager assetManager, a<Data> aVar) {
        this.f15110a = assetManager;
        this.f15111b = aVar;
    }

    @Override // p306Oc.InterfaceC4461r
    /* JADX INFO: renamed from: a */
    public final boolean mo6759a(Uri uri) {
        Uri uri2 = uri;
        return "file".equals(uri2.getScheme()) && !uri2.getPathSegments().isEmpty() && "android_asset".equals(uri2.getPathSegments().get(0));
    }

    /* JADX WARN: Type inference failed for: r1v2, types: [Oc.a$a, java.lang.Object] */
    @Override // p306Oc.InterfaceC4461r
    /* JADX INFO: renamed from: b */
    public final InterfaceC4461r.a mo6760b(Uri uri, int i10, int i11, C2364i c2364i) {
        Uri uri2 = uri;
        return new InterfaceC4461r.a(new C18096d(uri2), this.f15111b.mo6763a(this.f15110a, uri2.toString().substring(22)));
    }
}
