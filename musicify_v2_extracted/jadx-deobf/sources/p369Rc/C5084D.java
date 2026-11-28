package p369Rc;

import android.content.res.AssetFileDescriptor;
import android.graphics.Bitmap;
import android.graphics.Matrix;
import android.media.MediaExtractor;
import android.media.MediaMetadataRetriever;
import android.os.Build;
import android.os.ParcelFileDescriptor;
import android.util.Log;
import com.google.android.exoplayer2.util.MimeTypes;
import java.io.IOException;
import java.nio.ByteBuffer;
import java.security.MessageDigest;
import java.util.Arrays;
import java.util.Collections;
import java.util.Iterator;
import java.util.List;
import p047C3.C0496J;
import p183Ic.C2363h;
import p183Ic.C2364i;
import p183Ic.InterfaceC2366k;
import p225Kc.InterfaceC3281v;
import p245Lc.InterfaceC3493b;

/* JADX INFO: renamed from: Rc.D */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final class C5084D<T> implements InterfaceC2366k<T, Bitmap> {

    /* JADX INFO: renamed from: d */
    public static final C2363h<Long> f17307d = new C2363h<>("com.bumptech.glide.load.resource.bitmap.VideoBitmapDecode.TargetFrame", -1L, new a());

    /* JADX INFO: renamed from: e */
    public static final C2363h<Integer> f17308e = new C2363h<>("com.bumptech.glide.load.resource.bitmap.VideoBitmapDecode.FrameOption", 2, new b());

    /* JADX INFO: renamed from: f */
    public static final f f17309f = new f();

    /* JADX INFO: renamed from: g */
    public static final List<String> f17310g = Collections.unmodifiableList(Arrays.asList("TP1A", "TD1A.220804.031"));

    /* JADX INFO: renamed from: a */
    public final e<T> f17311a;

    /* JADX INFO: renamed from: b */
    public final InterfaceC3493b f17312b;

    /* JADX INFO: renamed from: c */
    public final f f17313c = f17309f;

    /* JADX INFO: renamed from: Rc.D$a */
    /* JADX INFO: compiled from: MusicApp */
    public class a implements C2363h.b<Long> {

        /* JADX INFO: renamed from: a */
        public final ByteBuffer f17314a = ByteBuffer.allocate(8);

        @Override // p183Ic.C2363h.b
        /* JADX INFO: renamed from: a */
        public final void mo3732a(byte[] bArr, Long l, MessageDigest messageDigest) {
            Long l10 = l;
            messageDigest.update(bArr);
            synchronized (this.f17314a) {
                this.f17314a.position(0);
                messageDigest.update(this.f17314a.putLong(l10.longValue()).array());
            }
        }
    }

    /* JADX INFO: renamed from: Rc.D$b */
    /* JADX INFO: compiled from: MusicApp */
    public class b implements C2363h.b<Integer> {

        /* JADX INFO: renamed from: a */
        public final ByteBuffer f17315a = ByteBuffer.allocate(4);

        @Override // p183Ic.C2363h.b
        /* JADX INFO: renamed from: a */
        public final void mo3732a(byte[] bArr, Integer num, MessageDigest messageDigest) {
            Integer num2 = num;
            if (num2 == null) {
                return;
            }
            messageDigest.update(bArr);
            synchronized (this.f17315a) {
                this.f17315a.position(0);
                messageDigest.update(this.f17315a.putInt(num2.intValue()).array());
            }
        }
    }

    /* JADX INFO: renamed from: Rc.D$c */
    /* JADX INFO: compiled from: MusicApp */
    public static final class c implements e<AssetFileDescriptor> {
        @Override // p369Rc.C5084D.e
        /* JADX INFO: renamed from: a */
        public final void mo7375a(MediaExtractor mediaExtractor, AssetFileDescriptor assetFileDescriptor) throws IOException {
            AssetFileDescriptor assetFileDescriptor2 = assetFileDescriptor;
            mediaExtractor.setDataSource(assetFileDescriptor2.getFileDescriptor(), assetFileDescriptor2.getStartOffset(), assetFileDescriptor2.getLength());
        }

        @Override // p369Rc.C5084D.e
        /* JADX INFO: renamed from: b */
        public final void mo7376b(MediaMetadataRetriever mediaMetadataRetriever, AssetFileDescriptor assetFileDescriptor) {
            AssetFileDescriptor assetFileDescriptor2 = assetFileDescriptor;
            mediaMetadataRetriever.setDataSource(assetFileDescriptor2.getFileDescriptor(), assetFileDescriptor2.getStartOffset(), assetFileDescriptor2.getLength());
        }
    }

    /* JADX INFO: renamed from: Rc.D$d */
    /* JADX INFO: compiled from: MusicApp */
    public static final class d implements e<ByteBuffer> {
        @Override // p369Rc.C5084D.e
        /* JADX INFO: renamed from: a */
        public final void mo7375a(MediaExtractor mediaExtractor, ByteBuffer byteBuffer) throws IOException {
            mediaExtractor.setDataSource(new C5085E(byteBuffer));
        }

        @Override // p369Rc.C5084D.e
        /* JADX INFO: renamed from: b */
        public final void mo7376b(MediaMetadataRetriever mediaMetadataRetriever, ByteBuffer byteBuffer) {
            mediaMetadataRetriever.setDataSource(new C5085E(byteBuffer));
        }
    }

    /* JADX INFO: renamed from: Rc.D$e */
    /* JADX INFO: compiled from: MusicApp */
    public interface e<T> {
        /* JADX INFO: renamed from: a */
        void mo7375a(MediaExtractor mediaExtractor, T t9) throws IOException;

        /* JADX INFO: renamed from: b */
        void mo7376b(MediaMetadataRetriever mediaMetadataRetriever, T t9);
    }

    /* JADX INFO: renamed from: Rc.D$f */
    /* JADX INFO: compiled from: MusicApp */
    public static class f {
    }

    /* JADX INFO: renamed from: Rc.D$g */
    /* JADX INFO: compiled from: MusicApp */
    public static final class g implements e<ParcelFileDescriptor> {
        @Override // p369Rc.C5084D.e
        /* JADX INFO: renamed from: a */
        public final void mo7375a(MediaExtractor mediaExtractor, ParcelFileDescriptor parcelFileDescriptor) throws IOException {
            mediaExtractor.setDataSource(parcelFileDescriptor.getFileDescriptor());
        }

        @Override // p369Rc.C5084D.e
        /* JADX INFO: renamed from: b */
        public final void mo7376b(MediaMetadataRetriever mediaMetadataRetriever, ParcelFileDescriptor parcelFileDescriptor) {
            mediaMetadataRetriever.setDataSource(parcelFileDescriptor.getFileDescriptor());
        }
    }

    /* JADX INFO: renamed from: Rc.D$h */
    /* JADX INFO: compiled from: MusicApp */
    public static final class h extends RuntimeException {
        private static final long serialVersionUID = -2556382523004027815L;
    }

    public C5084D(InterfaceC3493b interfaceC3493b, e<T> eVar) {
        this.f17312b = interfaceC3493b;
        this.f17311a = eVar;
    }

    @Override // p183Ic.InterfaceC2366k
    /* JADX INFO: renamed from: a */
    public final boolean mo3734a(T t9, C2364i c2364i) {
        return true;
    }

    @Override // p183Ic.InterfaceC2366k
    /* JADX INFO: renamed from: b */
    public final InterfaceC3281v<Bitmap> mo3735b(T t9, int i10, int i11, C2364i c2364i) throws IOException {
        long jLongValue = ((Long) c2364i.m3733c(f17307d)).longValue();
        if (jLongValue < 0 && jLongValue != -1) {
            throw new IllegalArgumentException(C0496J.m865b(jLongValue, "Requested frame must be non-negative, or DEFAULT_FRAME, given: "));
        }
        Integer num = (Integer) c2364i.m3733c(f17308e);
        if (num == null) {
            num = 2;
        }
        AbstractC5098m abstractC5098m = (AbstractC5098m) c2364i.m3733c(AbstractC5098m.f17341f);
        if (abstractC5098m == null) {
            abstractC5098m = AbstractC5098m.f17340e;
        }
        AbstractC5098m abstractC5098m2 = abstractC5098m;
        this.f17313c.getClass();
        MediaMetadataRetriever mediaMetadataRetriever = new MediaMetadataRetriever();
        try {
            this.f17311a.mo7376b(mediaMetadataRetriever, t9);
            return C5090e.m7378d(this.f17312b, m7374c(t9, mediaMetadataRetriever, jLongValue, num.intValue(), i10, i11, abstractC5098m2));
        } finally {
            mediaMetadataRetriever.close();
        }
    }

    /* JADX WARN: Code duplicated, block: B:37:0x0098  */
    /* JADX WARN: Code duplicated, block: B:42:0x00ba  */
    /* JADX WARN: Code duplicated, block: B:53:0x00e9  */
    /* JADX WARN: Code duplicated, block: B:55:0x00ed  */
    /* JADX WARN: Code duplicated, block: B:58:0x0105 A[ADDED_TO_REGION] */
    /* JADX WARN: Code duplicated, block: B:59:0x0107 A[ADDED_TO_REGION] */
    /* JADX WARN: Code duplicated, block: B:66:0x0154 A[RETURN] */
    /* JADX WARN: Code duplicated, block: B:67:0x0155  */
    /* JADX INFO: renamed from: c */
    public final Bitmap m7374c(T t9, MediaMetadataRetriever mediaMetadataRetriever, long j10, int i10, int i11, int i12, AbstractC5098m abstractC5098m) {
        int i13;
        int i14;
        int i15;
        int i16;
        MediaExtractor mediaExtractor;
        String str = Build.DEVICE;
        Bitmap bitmapCreateBitmap = null;
        if (str != null && str.matches(".+_cheets|cheets_.+")) {
            try {
                if (MimeTypes.VIDEO_WEBM.equals(mediaMetadataRetriever.extractMetadata(12))) {
                    mediaExtractor = new MediaExtractor();
                    try {
                        this.f17311a.mo7375a(mediaExtractor, t9);
                        int trackCount = mediaExtractor.getTrackCount();
                        for (int i17 = 0; i17 < trackCount; i17++) {
                            if (MimeTypes.VIDEO_VP8.equals(mediaExtractor.getTrackFormat(i17).getString("mime"))) {
                                mediaExtractor.release();
                                throw new IllegalStateException("Cannot decode VP8 video on CrOS.");
                            }
                        }
                    } catch (Throwable unused) {
                        try {
                            Log.isLoggable("VideoDecoder", 3);
                            if (mediaExtractor != null) {
                            }
                            if (i11 != Integer.MIN_VALUE) {
                                try {
                                    i14 = Integer.parseInt(mediaMetadataRetriever.extractMetadata(18));
                                    i15 = Integer.parseInt(mediaMetadataRetriever.extractMetadata(19));
                                    i16 = Integer.parseInt(mediaMetadataRetriever.extractMetadata(24));
                                    if (i16 != 90) {
                                        i15 = i14;
                                        i14 = i15;
                                    } else {
                                        i15 = i14;
                                        i14 = i15;
                                    }
                                    float fMo7392b = abstractC5098m.mo7392b(i14, i15, i11, i12);
                                    bitmapCreateBitmap = mediaMetadataRetriever.getScaledFrameAtTime(j10, i10, Math.round(i14 * fMo7392b), Math.round(fMo7392b * i15));
                                } catch (Throwable unused2) {
                                    Log.isLoggable("VideoDecoder", 3);
                                }
                            }
                            if (bitmapCreateBitmap == null) {
                                bitmapCreateBitmap = mediaMetadataRetriever.getFrameAtTime(j10, i10);
                            }
                            if (!Build.MODEL.startsWith("Pixel")) {
                                if (Build.VERSION.SDK_INT < 33) {
                                    try {
                                        String strExtractMetadata = mediaMetadataRetriever.extractMetadata(36);
                                        String strExtractMetadata2 = mediaMetadataRetriever.extractMetadata(35);
                                        i13 = Integer.parseInt(strExtractMetadata);
                                        int i18 = Integer.parseInt(strExtractMetadata2);
                                        if (i13 != 7) {
                                            Log.isLoggable("VideoDecoder", 3);
                                            Matrix matrix = new Matrix();
                                            matrix.postRotate(180.0f, bitmapCreateBitmap.getWidth() / 2.0f, bitmapCreateBitmap.getHeight() / 2.0f);
                                            bitmapCreateBitmap = Bitmap.createBitmap(bitmapCreateBitmap, 0, 0, bitmapCreateBitmap.getWidth(), bitmapCreateBitmap.getHeight(), matrix, true);
                                        } else {
                                            Log.isLoggable("VideoDecoder", 3);
                                            Matrix matrix2 = new Matrix();
                                            matrix2.postRotate(180.0f, bitmapCreateBitmap.getWidth() / 2.0f, bitmapCreateBitmap.getHeight() / 2.0f);
                                            bitmapCreateBitmap = Bitmap.createBitmap(bitmapCreateBitmap, 0, 0, bitmapCreateBitmap.getWidth(), bitmapCreateBitmap.getHeight(), matrix2, true);
                                        }
                                    } catch (NumberFormatException unused3) {
                                        Log.isLoggable("VideoDecoder", 3);
                                    }
                                }
                            } else if (Build.VERSION.SDK_INT < 33) {
                                String strExtractMetadata3 = mediaMetadataRetriever.extractMetadata(36);
                                String strExtractMetadata4 = mediaMetadataRetriever.extractMetadata(35);
                                i13 = Integer.parseInt(strExtractMetadata3);
                                int i19 = Integer.parseInt(strExtractMetadata4);
                                if (i13 != 7) {
                                    Log.isLoggable("VideoDecoder", 3);
                                    Matrix matrix3 = new Matrix();
                                    matrix3.postRotate(180.0f, bitmapCreateBitmap.getWidth() / 2.0f, bitmapCreateBitmap.getHeight() / 2.0f);
                                    bitmapCreateBitmap = Bitmap.createBitmap(bitmapCreateBitmap, 0, 0, bitmapCreateBitmap.getWidth(), bitmapCreateBitmap.getHeight(), matrix3, true);
                                } else {
                                    Log.isLoggable("VideoDecoder", 3);
                                    Matrix matrix4 = new Matrix();
                                    matrix4.postRotate(180.0f, bitmapCreateBitmap.getWidth() / 2.0f, bitmapCreateBitmap.getHeight() / 2.0f);
                                    bitmapCreateBitmap = Bitmap.createBitmap(bitmapCreateBitmap, 0, 0, bitmapCreateBitmap.getWidth(), bitmapCreateBitmap.getHeight(), matrix4, true);
                                }
                            }
                            if (bitmapCreateBitmap != null) {
                                return bitmapCreateBitmap;
                            }
                            throw new h("MediaMetadataRetriever failed to retrieve a frame without throwing, check the adb logs for .*MetadataRetriever.* prior to this exception for details");
                        } catch (Throwable th2) {
                            if (mediaExtractor != null) {
                                mediaExtractor.release();
                            }
                            throw th2;
                        }
                    }
                    mediaExtractor.release();
                }
            } catch (Throwable unused4) {
                mediaExtractor = null;
            }
        }
        if (i11 != Integer.MIN_VALUE && i12 != Integer.MIN_VALUE && abstractC5098m != AbstractC5098m.f17339d) {
            i14 = Integer.parseInt(mediaMetadataRetriever.extractMetadata(18));
            i15 = Integer.parseInt(mediaMetadataRetriever.extractMetadata(19));
            i16 = Integer.parseInt(mediaMetadataRetriever.extractMetadata(24));
            if (i16 != 90 || i16 == 270) {
                i15 = i14;
                i14 = i15;
            }
            float fMo7392b2 = abstractC5098m.mo7392b(i14, i15, i11, i12);
            bitmapCreateBitmap = mediaMetadataRetriever.getScaledFrameAtTime(j10, i10, Math.round(i14 * fMo7392b2), Math.round(fMo7392b2 * i15));
        }
        if (bitmapCreateBitmap == null) {
            bitmapCreateBitmap = mediaMetadataRetriever.getFrameAtTime(j10, i10);
        }
        if (!Build.MODEL.startsWith("Pixel") && Build.VERSION.SDK_INT == 33) {
            Iterator<String> it = f17310g.iterator();
            do {
                if (it.hasNext()) {
                }
            } while (!Build.ID.startsWith(it.next()));
            String strExtractMetadata5 = mediaMetadataRetriever.extractMetadata(36);
            String strExtractMetadata6 = mediaMetadataRetriever.extractMetadata(35);
            i13 = Integer.parseInt(strExtractMetadata5);
            int i110 = Integer.parseInt(strExtractMetadata6);
            if (i13 != 7) {
                Log.isLoggable("VideoDecoder", 3);
                Matrix matrix5 = new Matrix();
                matrix5.postRotate(180.0f, bitmapCreateBitmap.getWidth() / 2.0f, bitmapCreateBitmap.getHeight() / 2.0f);
                bitmapCreateBitmap = Bitmap.createBitmap(bitmapCreateBitmap, 0, 0, bitmapCreateBitmap.getWidth(), bitmapCreateBitmap.getHeight(), matrix5, true);
            } else {
                Log.isLoggable("VideoDecoder", 3);
                Matrix matrix6 = new Matrix();
                matrix6.postRotate(180.0f, bitmapCreateBitmap.getWidth() / 2.0f, bitmapCreateBitmap.getHeight() / 2.0f);
                bitmapCreateBitmap = Bitmap.createBitmap(bitmapCreateBitmap, 0, 0, bitmapCreateBitmap.getWidth(), bitmapCreateBitmap.getHeight(), matrix6, true);
            }
        } else if (Build.VERSION.SDK_INT < 33) {
            String strExtractMetadata7 = mediaMetadataRetriever.extractMetadata(36);
            String strExtractMetadata8 = mediaMetadataRetriever.extractMetadata(35);
            i13 = Integer.parseInt(strExtractMetadata7);
            int i111 = Integer.parseInt(strExtractMetadata8);
            if ((i13 != 7 || i13 == 6) && i111 == 6 && Math.abs(Integer.parseInt(mediaMetadataRetriever.extractMetadata(24))) == 180) {
                Log.isLoggable("VideoDecoder", 3);
                Matrix matrix7 = new Matrix();
                matrix7.postRotate(180.0f, bitmapCreateBitmap.getWidth() / 2.0f, bitmapCreateBitmap.getHeight() / 2.0f);
                bitmapCreateBitmap = Bitmap.createBitmap(bitmapCreateBitmap, 0, 0, bitmapCreateBitmap.getWidth(), bitmapCreateBitmap.getHeight(), matrix7, true);
            }
        }
        if (bitmapCreateBitmap != null) {
            return bitmapCreateBitmap;
        }
        throw new h("MediaMetadataRetriever failed to retrieve a frame without throwing, check the adb logs for .*MetadataRetriever.* prior to this exception for details");
    }
}
