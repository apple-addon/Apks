package Oc;

import android.content.ContentResolver;
import android.content.res.AssetFileDescriptor;
import android.net.Uri;
import android.os.ParcelFileDescriptor;
import com.apple.android.music.playback.model.GetTracksResponseConstants;
import java.io.InputStream;
import java.util.Arrays;
import java.util.Collections;
import java.util.HashSet;
import java.util.Set;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final class A<Data> implements r<Uri, Data> {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public static final Set<String> f14914b = Collections.unmodifiableSet(new HashSet(Arrays.asList("file", GetTracksResponseConstants.RESPONSE_KEY_CONTENT, "android.resource")));

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final Object f14915a;

    /* JADX INFO: compiled from: MusicApp */
    public static final class a implements s<Uri, AssetFileDescriptor>, c<AssetFileDescriptor> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final ContentResolver f14916a;

        public a(ContentResolver contentResolver) {
            this.f14916a = contentResolver;
        }

        @Override // Oc.A.c
        public final com.bumptech.glide.load.data.d<AssetFileDescriptor> a(Uri uri) {
            return new com.bumptech.glide.load.data.a(this.f14916a, uri);
        }

        @Override // Oc.s
        public final r<Uri, AssetFileDescriptor> c(v vVar) {
            return new A(this);
        }
    }

    /* JADX INFO: compiled from: MusicApp */
    public static class b implements s<Uri, ParcelFileDescriptor>, c<ParcelFileDescriptor> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final ContentResolver f14917a;

        public b(ContentResolver contentResolver) {
            this.f14917a = contentResolver;
        }

        @Override // Oc.A.c
        public final com.bumptech.glide.load.data.d<ParcelFileDescriptor> a(Uri uri) {
            return new com.bumptech.glide.load.data.i(this.f14917a, uri);
        }

        @Override // Oc.s
        public final r<Uri, ParcelFileDescriptor> c(v vVar) {
            return new A(this);
        }
    }

    /* JADX INFO: compiled from: MusicApp */
    public interface c<Data> {
        com.bumptech.glide.load.data.d<Data> a(Uri uri);
    }

    /* JADX INFO: compiled from: MusicApp */
    public static class d implements s<Uri, InputStream>, c<InputStream> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final ContentResolver f14918a;

        public d(ContentResolver contentResolver) {
            this.f14918a = contentResolver;
        }

        @Override // Oc.A.c
        public final com.bumptech.glide.load.data.d<InputStream> a(Uri uri) {
            return new com.bumptech.glide.load.data.n(this.f14918a, uri);
        }

        @Override // Oc.s
        public final r<Uri, InputStream> c(v vVar) {
            return new A(this);
        }
    }

    public A(c<Data> cVar) {
        this.f14915a = cVar;
    }

    @Override // Oc.r
    public final boolean a(Uri uri) {
        return f14914b.contains(uri.getScheme());
    }

    /* JADX WARN: Type inference failed for: r0v1, types: [Oc.A$c, java.lang.Object] */
    @Override // Oc.r
    public final r.a b(Uri uri, int i10, int i11, Ic.i iVar) {
        Uri uri2 = uri;
        return new r.a(new p081dd.d(uri2), this.f14915a.a(uri2));
    }
}
