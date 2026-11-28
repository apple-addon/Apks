package Oc;

import android.content.res.AssetFileDescriptor;
import android.content.res.AssetManager;
import android.net.Uri;
import java.io.InputStream;

/* JADX INFO: renamed from: Oc.a, reason: case insensitive filesystem */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final class C1815a<Data> implements r<Uri, Data> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final AssetManager f14921a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final Object f14922b;

    /* JADX INFO: renamed from: Oc.a$a, reason: collision with other inner class name */
    /* JADX INFO: compiled from: MusicApp */
    public interface InterfaceC0153a<Data> {
        com.bumptech.glide.load.data.d<Data> a(AssetManager assetManager, String str);
    }

    /* JADX INFO: renamed from: Oc.a$b */
    /* JADX INFO: compiled from: MusicApp */
    public static class b implements s<Uri, AssetFileDescriptor>, InterfaceC0153a<AssetFileDescriptor> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final AssetManager f14923a;

        public b(AssetManager assetManager) {
            this.f14923a = assetManager;
        }

        @Override // Oc.C1815a.InterfaceC0153a
        public final com.bumptech.glide.load.data.d<AssetFileDescriptor> a(AssetManager assetManager, String str) {
            return new com.bumptech.glide.load.data.h(assetManager, str);
        }

        @Override // Oc.s
        public final r<Uri, AssetFileDescriptor> c(v vVar) {
            return new C1815a(this.f14923a, this);
        }
    }

    /* JADX INFO: renamed from: Oc.a$c */
    /* JADX INFO: compiled from: MusicApp */
    public static class c implements s<Uri, InputStream>, InterfaceC0153a<InputStream> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final AssetManager f14924a;

        public c(AssetManager assetManager) {
            this.f14924a = assetManager;
        }

        @Override // Oc.C1815a.InterfaceC0153a
        public final com.bumptech.glide.load.data.d<InputStream> a(AssetManager assetManager, String str) {
            return new com.bumptech.glide.load.data.m(assetManager, str);
        }

        @Override // Oc.s
        public final r<Uri, InputStream> c(v vVar) {
            return new C1815a(this.f14924a, this);
        }
    }

    public C1815a(AssetManager assetManager, InterfaceC0153a<Data> interfaceC0153a) {
        this.f14921a = assetManager;
        this.f14922b = interfaceC0153a;
    }

    @Override // Oc.r
    public final boolean a(Uri uri) {
        Uri uri2 = uri;
        return "file".equals(uri2.getScheme()) && !uri2.getPathSegments().isEmpty() && "android_asset".equals(uri2.getPathSegments().get(0));
    }

    /* JADX WARN: Type inference failed for: r1v2, types: [Oc.a$a, java.lang.Object] */
    @Override // Oc.r
    public final r.a b(Uri uri, int i10, int i11, Ic.i iVar) {
        Uri uri2 = uri;
        return new r.a(new p081dd.d(uri2), this.f14922b.a(this.f14921a, uri2.toString().substring(22)));
    }
}
