package Oc;

import android.content.res.AssetFileDescriptor;
import android.content.res.Resources;
import android.net.Uri;
import android.util.Log;
import java.io.InputStream;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final class w<Data> implements r<Integer, Data> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final r<Uri, Data> f14998a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final Resources f14999b;

    /* JADX INFO: compiled from: MusicApp */
    public static final class a implements s<Integer, AssetFileDescriptor> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final Resources f15000a;

        public a(Resources resources) {
            this.f15000a = resources;
        }

        @Override // Oc.s
        public final r<Integer, AssetFileDescriptor> c(v vVar) {
            return new w(this.f15000a, vVar.b(Uri.class, AssetFileDescriptor.class));
        }
    }

    /* JADX INFO: compiled from: MusicApp */
    public static class b implements s<Integer, InputStream> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final Resources f15001a;

        public b(Resources resources) {
            this.f15001a = resources;
        }

        @Override // Oc.s
        public final r<Integer, InputStream> c(v vVar) {
            return new w(this.f15001a, vVar.b(Uri.class, InputStream.class));
        }
    }

    /* JADX INFO: compiled from: MusicApp */
    public static class c implements s<Integer, Uri> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final Resources f15002a;

        public c(Resources resources) {
            this.f15002a = resources;
        }

        @Override // Oc.s
        public final r<Integer, Uri> c(v vVar) {
            return new w(this.f15002a, z.f15008a);
        }
    }

    public w(Resources resources, r<Uri, Data> rVar) {
        this.f14999b = resources;
        this.f14998a = rVar;
    }

    @Override // Oc.r
    public final /* bridge */ /* synthetic */ boolean a(Integer num) {
        return true;
    }

    @Override // Oc.r
    public final r.a b(Integer num, int i10, int i11, Ic.i iVar) {
        Uri uri;
        Integer num2 = num;
        Resources resources = this.f14999b;
        try {
            uri = Uri.parse("android.resource://" + resources.getResourcePackageName(num2.intValue()) + '/' + resources.getResourceTypeName(num2.intValue()) + '/' + resources.getResourceEntryName(num2.intValue()));
        } catch (Resources.NotFoundException unused) {
            Log.isLoggable("ResourceLoader", 5);
            uri = null;
        }
        if (uri == null) {
            return null;
        }
        return this.f14998a.b(uri, i10, i11, iVar);
    }
}
