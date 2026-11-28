package com.bumptech.glide.load;

import java.io.IOException;
import java.io.InputStream;
import java.nio.ByteBuffer;
import p245Lc.C3498g;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public interface ImageHeaderParser {

    /* JADX INFO: compiled from: MusicApp */
    public enum ImageType {
        GIF(true),
        JPEG(false),
        RAW(false),
        PNG_A(true),
        PNG(false),
        WEBP_A(true),
        WEBP(false),
        ANIMATED_WEBP(true),
        AVIF(true),
        ANIMATED_AVIF(true),
        UNKNOWN(false);

        private final boolean hasAlpha;

        ImageType(boolean z10) {
            this.hasAlpha = z10;
        }

        public boolean hasAlpha() {
            return this.hasAlpha;
        }

        public boolean isWebp() {
            int i10 = C16279a.f53840a[ordinal()];
            return i10 == 1 || i10 == 2 || i10 == 3;
        }
    }

    /* JADX INFO: renamed from: com.bumptech.glide.load.ImageHeaderParser$a */
    /* JADX INFO: compiled from: MusicApp */
    public static /* synthetic */ class C16279a {

        /* JADX INFO: renamed from: a */
        public static final /* synthetic */ int[] f53840a;

        static {
            int[] iArr = new int[ImageType.values().length];
            f53840a = iArr;
            try {
                iArr[ImageType.WEBP.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                f53840a[ImageType.WEBP_A.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                f53840a[ImageType.ANIMATED_WEBP.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
        }
    }

    /* JADX INFO: renamed from: a */
    int mo7383a(ByteBuffer byteBuffer, C3498g c3498g) throws IOException;

    /* JADX INFO: renamed from: b */
    ImageType mo7384b(ByteBuffer byteBuffer) throws IOException;

    /* JADX INFO: renamed from: c */
    ImageType mo7385c(InputStream inputStream) throws IOException;

    /* JADX INFO: renamed from: d */
    int mo7386d(InputStream inputStream, C3498g c3498g) throws IOException;
}
