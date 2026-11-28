package Oc;

import android.util.Log;
import java.io.File;
import java.io.IOException;
import java.nio.ByteBuffer;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final class d implements r<File, ByteBuffer> {

    /* JADX INFO: compiled from: MusicApp */
    public static class b implements s<File, ByteBuffer> {
        @Override // Oc.s
        public final r<File, ByteBuffer> c(v vVar) {
            return new d();
        }
    }

    @Override // Oc.r
    public final /* bridge */ /* synthetic */ boolean a(File file) {
        return true;
    }

    @Override // Oc.r
    public final r.a<ByteBuffer> b(File file, int i10, int i11, Ic.i iVar) {
        File file2 = file;
        return new r.a<>(new p081dd.d(file2), new a(file2));
    }

    /* JADX INFO: compiled from: MusicApp */
    public static final class a implements com.bumptech.glide.load.data.d<ByteBuffer> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final File f14930a;

        public a(File file) {
            this.f14930a = file;
        }

        @Override // com.bumptech.glide.load.data.d
        public final Class<ByteBuffer> a() {
            return ByteBuffer.class;
        }

        @Override // com.bumptech.glide.load.data.d
        public final Ic.a d() {
            return Ic.a.LOCAL;
        }

        @Override // com.bumptech.glide.load.data.d
        public final void e(com.bumptech.glide.g gVar, com.bumptech.glide.load.data.d.a<? super ByteBuffer> aVar) {
            try {
                aVar.f(p103ed.a.a(this.f14930a));
            } catch (IOException e10) {
                Log.isLoggable("ByteBufferFileLoader", 3);
                aVar.c(e10);
            }
        }

        @Override // com.bumptech.glide.load.data.d
        public final void b() {
        }

        @Override // com.bumptech.glide.load.data.d
        public final void cancel() {
        }
    }
}
