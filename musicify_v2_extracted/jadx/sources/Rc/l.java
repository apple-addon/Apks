package Rc;

import android.util.Log;
import com.bumptech.glide.load.ImageHeaderParser;
import java.io.IOException;
import java.io.InputStream;
import java.nio.ByteBuffer;
import java.nio.ByteOrder;
import java.nio.charset.Charset;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final class l implements ImageHeaderParser {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final byte[] f17114a = "Exif\u0000\u0000".getBytes(Charset.forName(com.google.android.exoplayer2.C.UTF8_NAME));

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public static final int[] f17115b = {0, 1, 1, 2, 4, 8, 1, 1, 2, 4, 8, 4, 8};

    /* JADX INFO: compiled from: MusicApp */
    public static final class a implements b {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final ByteBuffer f17116a;

        public a(ByteBuffer byteBuffer) {
            this.f17116a = byteBuffer;
            byteBuffer.order(ByteOrder.BIG_ENDIAN);
        }

        @Override // Rc.l.b
        public final int a() throws b.a {
            return d() | (d() << 8);
        }

        @Override // Rc.l.b
        public final int b(int i10, byte[] bArr) {
            ByteBuffer byteBuffer = this.f17116a;
            int iMin = Math.min(i10, byteBuffer.remaining());
            if (iMin == 0) {
                return -1;
            }
            byteBuffer.get(bArr, 0, iMin);
            return iMin;
        }

        @Override // Rc.l.b
        public final long c(long j10) {
            ByteBuffer byteBuffer = this.f17116a;
            int iMin = (int) Math.min(byteBuffer.remaining(), j10);
            byteBuffer.position(byteBuffer.position() + iMin);
            return iMin;
        }

        @Override // Rc.l.b
        public final short d() throws b.a {
            ByteBuffer byteBuffer = this.f17116a;
            if (byteBuffer.remaining() >= 1) {
                return (short) (byteBuffer.get() & 255);
            }
            throw new b.a();
        }
    }

    /* JADX INFO: compiled from: MusicApp */
    public interface b {

        /* JADX INFO: compiled from: MusicApp */
        public static final class a extends IOException {
            private static final long serialVersionUID = 1;

            public a() {
                super("Unexpectedly reached end of a file");
            }
        }

        int a() throws IOException;

        int b(int i10, byte[] bArr) throws IOException;

        long c(long j10) throws IOException;

        short d() throws IOException;
    }

    /* JADX INFO: compiled from: MusicApp */
    public static final class c implements b {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final InputStream f17117a;

        public c(InputStream inputStream) {
            this.f17117a = inputStream;
        }

        @Override // Rc.l.b
        public final int a() throws IOException {
            return d() | (d() << 8);
        }

        @Override // Rc.l.b
        public final int b(int i10, byte[] bArr) throws IOException {
            int i11 = 0;
            int i12 = 0;
            while (i11 < i10 && (i12 = this.f17117a.read(bArr, i11, i10 - i11)) != -1) {
                i11 += i12;
            }
            if (i11 == 0 && i12 == -1) {
                throw new b.a();
            }
            return i11;
        }

        @Override // Rc.l.b
        public final long c(long j10) throws IOException {
            if (j10 < 0) {
                return 0L;
            }
            long j11 = j10;
            while (j11 > 0) {
                InputStream inputStream = this.f17117a;
                long jSkip = inputStream.skip(j11);
                if (jSkip > 0) {
                    j11 -= jSkip;
                } else {
                    if (inputStream.read() == -1) {
                        break;
                    }
                    j11--;
                }
            }
            return j10 - j11;
        }

        @Override // Rc.l.b
        public final short d() throws IOException {
            int i10 = this.f17117a.read();
            if (i10 != -1) {
                return (short) i10;
            }
            throw new b.a();
        }
    }

    public static int e(b bVar, Lc.g gVar) throws IOException {
        int iA;
        try {
            int iA2 = bVar.a();
            if (!((iA2 & 65496) == 65496 || iA2 == 19789 || iA2 == 18761)) {
                Log.isLoggable("DfltImageHeaderParser", 3);
                return -1;
            }
            while (true) {
                if (bVar.d() != 255) {
                    Log.isLoggable("DfltImageHeaderParser", 3);
                } else {
                    short sD = bVar.d();
                    if (sD != 218) {
                        if (sD != 217) {
                            iA = bVar.a() - 2;
                            if (sD == 225) {
                                break;
                            }
                            long j10 = iA;
                            if (bVar.c(j10) != j10) {
                                Log.isLoggable("DfltImageHeaderParser", 3);
                            }
                        } else {
                            Log.isLoggable("DfltImageHeaderParser", 3);
                        }
                    }
                }
                iA = -1;
                break;
            }
            if (iA == -1) {
                Log.isLoggable("DfltImageHeaderParser", 3);
                return -1;
            }
            byte[] bArr = (byte[]) gVar.d(iA, byte[].class);
            try {
                return g(bVar, bArr, iA);
            } finally {
                gVar.h(bArr);
            }
        } catch (b.a unused) {
            return -1;
        }
    }

    public static ImageHeaderParser.ImageType f(b bVar) throws IOException {
        try {
            int iA = bVar.a();
            if (iA == 65496) {
                return ImageHeaderParser.ImageType.JPEG;
            }
            int iD = (iA << 8) | bVar.d();
            if (iD == 4671814) {
                return ImageHeaderParser.ImageType.GIF;
            }
            int iD2 = (iD << 8) | bVar.d();
            if (iD2 == -1991225785) {
                bVar.c(21L);
                try {
                    return bVar.d() >= 3 ? ImageHeaderParser.ImageType.PNG_A : ImageHeaderParser.ImageType.PNG;
                } catch (b.a unused) {
                    return ImageHeaderParser.ImageType.PNG;
                }
            }
            if (iD2 == 1380533830) {
                bVar.c(4L);
                if (((bVar.a() << 16) | bVar.a()) != 1464156752) {
                    return ImageHeaderParser.ImageType.UNKNOWN;
                }
                int iA2 = (bVar.a() << 16) | bVar.a();
                if ((iA2 & (-256)) != 1448097792) {
                    return ImageHeaderParser.ImageType.UNKNOWN;
                }
                int i10 = iA2 & 255;
                if (i10 != 88) {
                    if (i10 != 76) {
                        return ImageHeaderParser.ImageType.WEBP;
                    }
                    bVar.c(4L);
                    return (bVar.d() & 8) != 0 ? ImageHeaderParser.ImageType.WEBP_A : ImageHeaderParser.ImageType.WEBP;
                }
                bVar.c(4L);
                short sD = bVar.d();
                if ((sD & 2) != 0) {
                    return ImageHeaderParser.ImageType.ANIMATED_WEBP;
                }
                return (sD & 16) != 0 ? ImageHeaderParser.ImageType.WEBP_A : ImageHeaderParser.ImageType.WEBP;
            }
            if (((bVar.a() << 16) | bVar.a()) != 1718909296) {
                return ImageHeaderParser.ImageType.UNKNOWN;
            }
            int iA3 = (bVar.a() << 16) | bVar.a();
            if (iA3 == 1635150195) {
                return ImageHeaderParser.ImageType.ANIMATED_AVIF;
            }
            int i11 = 0;
            boolean z10 = iA3 == 1635150182;
            bVar.c(4L);
            int i12 = iD2 - 16;
            if (i12 % 4 == 0) {
                while (i11 < 5 && i12 > 0) {
                    int iA4 = (bVar.a() << 16) | bVar.a();
                    if (iA4 == 1635150195) {
                        return ImageHeaderParser.ImageType.ANIMATED_AVIF;
                    }
                    if (iA4 == 1635150182) {
                        z10 = true;
                    }
                    i11++;
                    i12 -= 4;
                }
            }
            return z10 ? ImageHeaderParser.ImageType.AVIF : ImageHeaderParser.ImageType.UNKNOWN;
        } catch (b.a unused2) {
            return ImageHeaderParser.ImageType.UNKNOWN;
        }
    }

    public static int g(b bVar, byte[] bArr, int i10) throws IOException {
        ByteOrder byteOrder;
        if (bVar.b(i10, bArr) != i10) {
            Log.isLoggable("DfltImageHeaderParser", 3);
            return -1;
        }
        byte[] bArr2 = f17114a;
        boolean z10 = bArr != null && i10 > bArr2.length;
        if (z10) {
            for (int i11 = 0; i11 < bArr2.length; i11++) {
                if (bArr[i11] != bArr2[i11]) {
                    z10 = false;
                    break;
                }
            }
        }
        if (!z10) {
            Log.isLoggable("DfltImageHeaderParser", 3);
            return -1;
        }
        ByteBuffer byteBuffer = (ByteBuffer) ByteBuffer.wrap(bArr).order(ByteOrder.BIG_ENDIAN).limit(i10);
        short s10 = byteBuffer.remaining() - 6 >= 2 ? byteBuffer.getShort(6) : (short) -1;
        if (s10 == 18761) {
            byteOrder = ByteOrder.LITTLE_ENDIAN;
        } else if (s10 != 19789) {
            Log.isLoggable("DfltImageHeaderParser", 3);
            byteOrder = ByteOrder.BIG_ENDIAN;
        } else {
            byteOrder = ByteOrder.BIG_ENDIAN;
        }
        byteBuffer.order(byteOrder);
        int i12 = byteBuffer.remaining() - 10 >= 4 ? byteBuffer.getInt(10) : -1;
        int i13 = i12 + 6;
        short s11 = byteBuffer.remaining() - i13 >= 2 ? byteBuffer.getShort(i13) : (short) -1;
        for (int i14 = 0; i14 < s11; i14++) {
            int i15 = (i14 * 12) + i12 + 8;
            if ((byteBuffer.remaining() - i15 >= 2 ? byteBuffer.getShort(i15) : (short) -1) == 274) {
                int i16 = i15 + 2;
                short s12 = byteBuffer.remaining() - i16 >= 2 ? byteBuffer.getShort(i16) : (short) -1;
                if (s12 < 1 || s12 > 12) {
                    Log.isLoggable("DfltImageHeaderParser", 3);
                } else {
                    int i17 = i15 + 4;
                    int i18 = byteBuffer.remaining() - i17 >= 4 ? byteBuffer.getInt(i17) : -1;
                    if (i18 < 0) {
                        Log.isLoggable("DfltImageHeaderParser", 3);
                    } else {
                        Log.isLoggable("DfltImageHeaderParser", 3);
                        int i19 = i18 + f17115b[s12];
                        if (i19 > 4) {
                            Log.isLoggable("DfltImageHeaderParser", 3);
                        } else {
                            int i20 = i15 + 8;
                            if (i20 < 0 || i20 > byteBuffer.remaining()) {
                                Log.isLoggable("DfltImageHeaderParser", 3);
                            } else {
                                if (i19 >= 0 && i19 + i20 <= byteBuffer.remaining()) {
                                    if (byteBuffer.remaining() - i20 >= 2) {
                                        return byteBuffer.getShort(i20);
                                    }
                                    return -1;
                                }
                                Log.isLoggable("DfltImageHeaderParser", 3);
                            }
                        }
                    }
                }
            }
        }
        return -1;
    }

    @Override // com.bumptech.glide.load.ImageHeaderParser
    public final int a(ByteBuffer byteBuffer, Lc.g gVar) throws IOException {
        P0.o.h(byteBuffer, "Argument must not be null");
        a aVar = new a(byteBuffer);
        P0.o.h(gVar, "Argument must not be null");
        return e(aVar, gVar);
    }

    @Override // com.bumptech.glide.load.ImageHeaderParser
    public final ImageHeaderParser.ImageType b(ByteBuffer byteBuffer) throws IOException {
        P0.o.h(byteBuffer, "Argument must not be null");
        return f(new a(byteBuffer));
    }

    @Override // com.bumptech.glide.load.ImageHeaderParser
    public final ImageHeaderParser.ImageType c(InputStream inputStream) throws IOException {
        P0.o.h(inputStream, "Argument must not be null");
        return f(new c(inputStream));
    }

    @Override // com.bumptech.glide.load.ImageHeaderParser
    public final int d(InputStream inputStream, Lc.g gVar) throws IOException {
        P0.o.h(inputStream, "Argument must not be null");
        c cVar = new c(inputStream);
        P0.o.h(gVar, "Argument must not be null");
        return e(cVar, gVar);
    }
}
