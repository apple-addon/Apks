package Y0;

import V0.C2537c;
import android.graphics.Bitmap;
import android.graphics.Canvas;
import android.graphics.Picture;
import kotlin.coroutines.Continuation;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final class k implements i {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final k f26590a = new k();

    @Override // Y0.i
    public final Object a(e eVar, Continuation<? super Bitmap> continuation) {
        return Bitmap.createBitmap(new a(eVar));
    }

    /* JADX INFO: compiled from: MusicApp */
    public static final class a extends Picture {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final e f26591a;

        public a(e eVar) {
            this.f26591a = eVar;
        }

        @Override // android.graphics.Picture
        public final Canvas beginRecording(int i10, int i11) {
            return new Canvas();
        }

        @Override // android.graphics.Picture
        public final void draw(Canvas canvas) {
            this.f26591a.c(C2537c.a(canvas), null);
        }

        @Override // android.graphics.Picture
        public final int getHeight() {
            return (int) (this.f26591a.f26561u & 4294967295L);
        }

        @Override // android.graphics.Picture
        public final int getWidth() {
            return (int) (this.f26591a.f26561u >> 32);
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
