package androidx.media3.exoplayer.image;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public interface ImageOutput {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final androidx.media3.exoplayer.image.ImageOutput.a f32061a = null;

    /* JADX INFO: compiled from: MusicApp */
    public class a implements androidx.media3.exoplayer.image.ImageOutput {
        @Override // androidx.media3.exoplayer.image.ImageOutput
        public final void onImageAvailable(long r1, android.graphics.Bitmap r3) {
                r0 = this;
                return
        }
    }

    static {
            androidx.media3.exoplayer.image.ImageOutput$a r0 = new androidx.media3.exoplayer.image.ImageOutput$a
            r0.<init>()
            androidx.media3.exoplayer.image.ImageOutput.f32061a = r0
            return
    }

    void onImageAvailable(long r1, android.graphics.Bitmap r3);
}
