package p306Oc;

import android.content.ContentResolver;
import android.content.res.AssetFileDescriptor;
import android.net.Uri;
import android.os.ParcelFileDescriptor;
import com.apple.android.music.playback.model.GetTracksResponseConstants;
import com.bumptech.glide.load.data.C16282a;
import com.bumptech.glide.load.data.C16290i;
import com.bumptech.glide.load.data.C16295n;
import com.bumptech.glide.load.data.InterfaceC16285d;
import java.io.InputStream;
import java.util.Arrays;
import java.util.Collections;
import java.util.HashSet;
import java.util.Set;
import p183Ic.C2364i;
import p604dd.C18096d;

/* JADX INFO: renamed from: Oc.A */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final class C4442A<Data> implements InterfaceC4461r<Uri, Data> {

    /* JADX INFO: renamed from: b */
    public static final Set<String> f15103b = Collections.unmodifiableSet(new HashSet(Arrays.asList("file", GetTracksResponseConstants.RESPONSE_KEY_CONTENT, "android.resource")));

    /* JADX INFO: renamed from: a */
    public final Object f15104a;

    /* JADX INFO: renamed from: Oc.A$a */
    /* JADX INFO: compiled from: MusicApp */
    public static final class a implements InterfaceC4462s<Uri, AssetFileDescriptor>, c<AssetFileDescriptor> {

        /* JADX INFO: renamed from: a */
        public final ContentResolver f15105a;

        public a(ContentResolver contentResolver) {
            this.f15105a = contentResolver;
        }

        @Override // p306Oc.C4442A.c
        /* JADX INFO: renamed from: a */
        public final InterfaceC16285d<AssetFileDescriptor> mo6761a(Uri uri) {
            return new C16282a(this.f15105a, uri);
        }

        @Override // p306Oc.InterfaceC4462s
        /* JADX INFO: renamed from: c */
        public final InterfaceC4461r<Uri, AssetFileDescriptor> mo6762c(C4465v c4465v) {
            return new C4442A(this);
        }
    }

    /* JADX INFO: renamed from: Oc.A$b */
    /* JADX INFO: compiled from: MusicApp */
    public static class b implements InterfaceC4462s<Uri, ParcelFileDescriptor>, c<ParcelFileDescriptor> {

        /* JADX INFO: renamed from: a */
        public final ContentResolver f15106a;

        public b(ContentResolver contentResolver) {
            this.f15106a = contentResolver;
        }

        @Override // p306Oc.C4442A.c
        /* JADX INFO: renamed from: a */
        public final InterfaceC16285d<ParcelFileDescriptor> mo6761a(Uri uri) {
            return new C16290i(this.f15106a, uri);
        }

        @Override // p306Oc.InterfaceC4462s
        /* JADX INFO: renamed from: c */
        public final InterfaceC4461r<Uri, ParcelFileDescriptor> mo6762c(C4465v c4465v) {
            return new C4442A(this);
        }
    }

    /* JADX INFO: renamed from: Oc.A$c */
    /* JADX INFO: compiled from: MusicApp */
    public interface c<Data> {
        /* JADX INFO: renamed from: a */
        InterfaceC16285d<Data> mo6761a(Uri uri);
    }

    /* JADX INFO: renamed from: Oc.A$d */
    /* JADX INFO: compiled from: MusicApp */
    public static class d implements InterfaceC4462s<Uri, InputStream>, c<InputStream> {

        /* JADX INFO: renamed from: a */
        public final ContentResolver f15107a;

        public d(ContentResolver contentResolver) {
            this.f15107a = contentResolver;
        }

        @Override // p306Oc.C4442A.c
        /* JADX INFO: renamed from: a */
        public final InterfaceC16285d<InputStream> mo6761a(Uri uri) {
            return new C16295n(this.f15107a, uri);
        }

        @Override // p306Oc.InterfaceC4462s
        /* JADX INFO: renamed from: c */
        public final InterfaceC4461r<Uri, InputStream> mo6762c(C4465v c4465v) {
            return new C4442A(this);
        }
    }

    public C4442A(c<Data> cVar) {
        this.f15104a = cVar;
    }

    @Override // p306Oc.InterfaceC4461r
    /* JADX INFO: renamed from: a */
    public final boolean mo6759a(Uri uri) {
        return f15103b.contains(uri.getScheme());
    }

    /* JADX WARN: Type inference failed for: r0v1, types: [Oc.A$c, java.lang.Object] */
    @Override // p306Oc.InterfaceC4461r
    /* JADX INFO: renamed from: b */
    public final InterfaceC4461r.a mo6760b(Uri uri, int i10, int i11, C2364i c2364i) {
        Uri uri2 = uri;
        return new InterfaceC4461r.a(new C18096d(uri2), this.f15104a.mo6761a(uri2));
    }
}
