package p498Y0;

import android.graphics.Bitmap;
import android.graphics.Canvas;
import android.graphics.Picture;
import kotlin.coroutines.Continuation;
import p438V0.C6984c;

/* JADX INFO: renamed from: Y0.k */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final class C7886k implements InterfaceC7884i {

    /* JADX INFO: renamed from: a */
    public static final C7886k f26948a = new C7886k();

    @Override // p498Y0.InterfaceC7884i
    /* JADX INFO: renamed from: a */
    public final Object mo10340a(C7880e c7880e, Continuation<? super Bitmap> continuation) {
        return Bitmap.createBitmap(new a(c7880e));
    }

    /* JADX INFO: renamed from: Y0.k$a */
    /* JADX INFO: compiled from: MusicApp */
    public static final class a extends Picture {

        /* JADX INFO: renamed from: a */
        public final C7880e f26949a;

        public a(C7880e c7880e) {
            this.f26949a = c7880e;
        }

        @Override // android.graphics.Picture
        public final Canvas beginRecording(int i10, int i11) {
            return new Canvas();
        }

        @Override // android.graphics.Picture
        public final void draw(Canvas canvas) {
            this.f26949a.m10322c(C6984c.m9426a(canvas), null);
        }

        @Override // android.graphics.Picture
        public final int getHeight() {
            return (int) (this.f26949a.f26916u & 4294967295L);
        }

        @Override // android.graphics.Picture
        public final int getWidth() {
            return (int) (this.f26949a.f26916u >> 32);
        }

        @Override // android.graphics.Picture
        public final boolean requiresHardwareAcceleration() {
            return true;
        }

        @Override // android.graphics.Picture
        public final void endRecording() {
        }
    }
}
