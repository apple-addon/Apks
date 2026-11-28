package androidx.media3.exoplayer.image;

import android.graphics.Bitmap;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public interface ImageOutput {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final a f32061a = new a();

    void onImageAvailable(long j10, Bitmap bitmap);

    /* JADX INFO: compiled from: MusicApp */
    public class a implements ImageOutput {
        @Override // androidx.media3.exoplayer.image.ImageOutput
        public final void onImageAvailable(long j10, Bitmap bitmap) {
        }
    }
}
