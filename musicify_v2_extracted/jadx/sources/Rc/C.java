package Rc;

import android.graphics.Bitmap;
import java.io.IOException;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final class C implements Ic.k<Bitmap, Bitmap> {
    @Override // Ic.k
    public final /* bridge */ /* synthetic */ boolean a(Bitmap bitmap, Ic.i iVar) throws IOException {
        return true;
    }

    @Override // Ic.k
    public final Kc.v<Bitmap> b(Bitmap bitmap, int i10, int i11, Ic.i iVar) throws IOException {
        return new a(bitmap);
    }

    /* JADX INFO: compiled from: MusicApp */
    public static final class a implements Kc.v<Bitmap> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final Bitmap f17088a;

        public a(Bitmap bitmap) {
            this.f17088a = bitmap;
        }

        @Override // Kc.v
        public final Class<Bitmap> c() {
            return Bitmap.class;
        }

        @Override // Kc.v
        public final Bitmap get() {
            return this.f17088a;
        }

        @Override // Kc.v
        public final int getSize() {
            return p103ed.l.c(this.f17088a);
        }

        @Override // Kc.v
        public final void b() {
        }
    }
}
