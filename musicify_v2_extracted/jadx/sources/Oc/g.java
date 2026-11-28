package Oc;

import android.os.ParcelFileDescriptor;
import android.util.Log;
import java.io.File;
import java.io.FileNotFoundException;
import java.io.IOException;
import java.io.InputStream;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final class g<Data> implements r<File, Data> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final d<Data> f14946a;

    /* JADX INFO: compiled from: MusicApp */
    public static class a<Data> implements s<File, Data> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final d<Data> f14947a;

        public a(d<Data> dVar) {
            this.f14947a = dVar;
        }

        @Override // Oc.s
        public final r<File, Data> c(v vVar) {
            return new g(this.f14947a);
        }
    }

    /* JADX INFO: compiled from: MusicApp */
    public static class b extends a<ParcelFileDescriptor> {
    }

    /* JADX INFO: compiled from: MusicApp */
    public interface d<Data> {
        Class<Data> a();

        void b(Data data) throws IOException;

        Data c(File file) throws FileNotFoundException;
    }

    /* JADX INFO: compiled from: MusicApp */
    public static class e extends a<InputStream> {
    }

    public g(d<Data> dVar) {
        this.f14946a = dVar;
    }

    @Override // Oc.r
    public final /* bridge */ /* synthetic */ boolean a(File file) {
        return true;
    }

    @Override // Oc.r
    public final r.a b(File file, int i10, int i11, Ic.i iVar) {
        File file2 = file;
        return new r.a(new p081dd.d(file2), new c(file2, this.f14946a));
    }

    /* JADX INFO: compiled from: MusicApp */
    public static final class c<Data> implements com.bumptech.glide.load.data.d<Data> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final File f14948a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public final d<Data> f14949b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public Data f14950c;

        public c(File file, d<Data> dVar) {
            this.f14948a = file;
            this.f14949b = dVar;
        }

        @Override // com.bumptech.glide.load.data.d
        public final Class<Data> a() {
            return this.f14949b.a();
        }

        @Override // com.bumptech.glide.load.data.d
        public final void b() {
            Data data = this.f14950c;
            if (data != null) {
                try {
                    this.f14949b.b(data);
                } catch (IOException unused) {
                }
            }
        }

        @Override // com.bumptech.glide.load.data.d
        public final Ic.a d() {
            return Ic.a.LOCAL;
        }

        /* JADX WARN: Type inference failed for: r2v3, types: [Data, java.lang.Object] */
        @Override // com.bumptech.glide.load.data.d
        public final void e(com.bumptech.glide.g gVar, com.bumptech.glide.load.data.d.a<? super Data> aVar) {
            try {
                Data dataC = this.f14949b.c(this.f14948a);
                this.f14950c = dataC;
                aVar.f(dataC);
            } catch (FileNotFoundException e10) {
                Log.isLoggable("FileLoader", 3);
                aVar.c(e10);
            }
        }

        @Override // com.bumptech.glide.load.data.d
        public final void cancel() {
        }
    }
}
