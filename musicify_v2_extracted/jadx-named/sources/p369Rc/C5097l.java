package p369Rc;

import android.util.Log;
import com.bumptech.glide.load.ImageHeaderParser;
import com.google.android.exoplayer2.C16311C;
import java.io.IOException;
import java.io.InputStream;
import java.nio.ByteBuffer;
import java.nio.ByteOrder;
import java.nio.charset.Charset;
import p245Lc.C3498g;
import p315P0.C4569o;

/* JADX INFO: renamed from: Rc.l */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final class C5097l implements ImageHeaderParser {

    /* JADX INFO: renamed from: a */
    public static final byte[] f17332a = "Exif\u0000\u0000".getBytes(Charset.forName(C16311C.UTF8_NAME));

    /* JADX INFO: renamed from: b */
    public static final int[] f17333b = {0, 1, 1, 2, 4, 8, 1, 1, 2, 4, 8, 4, 8};

    /* JADX INFO: renamed from: Rc.l$a */
    /* JADX INFO: compiled from: MusicApp */
    public static final class a implements b {

        /* JADX INFO: renamed from: a */
        public final ByteBuffer f17334a;

        public a(ByteBuffer byteBuffer) {
            this.f17334a = byteBuffer;
            byteBuffer.order(ByteOrder.BIG_ENDIAN);
        }

        @Override // p369Rc.C5097l.b
        /* JADX INFO: renamed from: a */
        public final int mo7387a() throws b.a {
            return mo7390d() | (mo7390d() << 8);
        }

        @Override // p369Rc.C5097l.b
        /* JADX INFO: renamed from: b */
        public final int mo7388b(int i10, byte[] bArr) {
            ByteBuffer byteBuffer = this.f17334a;
            int iMin = Math.min(i10, byteBuffer.remaining());
            if (iMin == 0) {
                return -1;
            }
            byteBuffer.get(bArr, 0, iMin);
            return iMin;
        }

        @Override // p369Rc.C5097l.b
        /* JADX INFO: renamed from: c */
        public final long mo7389c(long j10) {
            ByteBuffer byteBuffer = this.f17334a;
            int iMin = (int) Math.min(byteBuffer.remaining(), j10);
            byteBuffer.position(byteBuffer.position() + iMin);
            return iMin;
        }

        @Override // p369Rc.C5097l.b
        /* JADX INFO: renamed from: d */
        public final short mo7390d() throws b.a {
            ByteBuffer byteBuffer = this.f17334a;
            if (byteBuffer.remaining() >= 1) {
                return (short) (byteBuffer.get() & 255);
            }
            throw new b.a();
        }
    }

    /* JADX INFO: renamed from: Rc.l$b */
    /* JADX INFO: compiled from: MusicApp */
    public interface b {

        /* JADX INFO: renamed from: Rc.l$b$a */
        /* JADX INFO: compiled from: MusicApp */
        public static final class a extends IOException {
            private static final long serialVersionUID = 1;

            public a() {
                super("Unexpectedly reached end of a file");
            }
        }

        /* JADX INFO: renamed from: a */
        int mo7387a() throws IOException;

        /* JADX INFO: renamed from: b */
        int mo7388b(int i10, byte[] bArr) throws IOException;

        /* JADX INFO: renamed from: c */
        long mo7389c(long j10) throws IOException;

        /* JADX INFO: renamed from: d */
        short mo7390d() throws IOException;
    }

    /* JADX INFO: renamed from: Rc.l$c */
    /* JADX INFO: compiled from: MusicApp */
    public static final class c implements b {

        /* JADX INFO: renamed from: a */
        public final InputStream f17335a;

        public c(InputStream inputStream) {
            this.f17335a = inputStream;
        }

        @Override // p369Rc.C5097l.b
        /* JADX INFO: renamed from: a */
        public final int mo7387a() throws IOException {
            return mo7390d() | (mo7390d() << 8);
        }

        @Override // p369Rc.C5097l.b
        /* JADX INFO: renamed from: b */
        public final int mo7388b(int i10, byte[] bArr) throws IOException {
            int i11 = 0;
            int i12 = 0;
            while (i11 < i10 && (i12 = this.f17335a.read(bArr, i11, i10 - i11)) != -1) {
                i11 += i12;
            }
            if (i11 == 0 && i12 == -1) {
                throw new b.a();
            }
            return i11;
        }

        @Override // p369Rc.C5097l.b
        /* JADX INFO: renamed from: c */
        public final long mo7389c(long j10) throws IOException {
            if (j10 < 0) {
                return 0L;
            }
            long j11 = j10;
            while (j11 > 0) {
                InputStream inputStream = this.f17335a;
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

        @Override // p369Rc.C5097l.b
        /* JADX INFO: renamed from: d */
        public final short mo7390d() throws IOException {
            int i10 = this.f17335a.read();
            if (i10 != -1) {
                return (short) i10;
            }
            throw new b.a();
        }
    }

    /* JADX INFO: renamed from: e */
    public static int m7380e(b bVar, C3498g c3498g) throws IOException {
        int iMo7387a;
        try {
            int iMo7387a2 = bVar.mo7387a();
            if (!((iMo7387a2 & 65496) == 65496 || iMo7387a2 == 19789 || iMo7387a2 == 18761)) {
                Log.isLoggable("DfltImageHeaderParser", 3);
                return -1;
            }
            while (true) {
                if (bVar.mo7390d() != 255) {
                    Log.isLoggable("DfltImageHeaderParser", 3);
                } else {
                    short sMo7390d = bVar.mo7390d();
                    if (sMo7390d != 218) {
                        if (sMo7390d != 217) {
                            iMo7387a = bVar.mo7387a() - 2;
                            if (sMo7390d == 225) {
                                break;
                            }
                            long j10 = iMo7387a;
                            if (bVar.mo7389c(j10) != j10) {
                                Log.isLoggable("DfltImageHeaderParser", 3);
                            }
                        } else {
                            Log.isLoggable("DfltImageHeaderParser", 3);
                        }
                    }
                }
                iMo7387a = -1;
                break;
            }
            if (iMo7387a == -1) {
                Log.isLoggable("DfltImageHeaderParser", 3);
                return -1;
            }
            byte[] bArr = (byte[]) c3498g.m5425d(iMo7387a, byte[].class);
            try {
                return m7382g(bVar, bArr, iMo7387a);
            } finally {
                c3498g.m5429h(bArr);
            }
        } catch (b.a unused) {
            return -1;
        }
    }

    /* JADX INFO: renamed from: f */
    public static ImageHeaderParser.ImageType m7381f(b bVar) throws IOException {
        try {
            int iMo7387a = bVar.mo7387a();
            if (iMo7387a == 65496) {
                return ImageHeaderParser.ImageType.JPEG;
            }
            int iMo7390d = (iMo7387a << 8) | bVar.mo7390d();
            if (iMo7390d == 4671814) {
                return ImageHeaderParser.ImageType.GIF;
            }
            int iMo7390d2 = (iMo7390d << 8) | bVar.mo7390d();
            if (iMo7390d2 == -1991225785) {
                bVar.mo7389c(21L);
                try {
                    return bVar.mo7390d() >= 3 ? ImageHeaderParser.ImageType.PNG_A : ImageHeaderParser.ImageType.PNG;
                } catch (b.a unused) {
                    return ImageHeaderParser.ImageType.PNG;
                }
            }
            if (iMo7390d2 == 1380533830) {
                bVar.mo7389c(4L);
                if (((bVar.mo7387a() << 16) | bVar.mo7387a()) != 1464156752) {
                    return ImageHeaderParser.ImageType.UNKNOWN;
                }
                int iMo7387a2 = (bVar.mo7387a() << 16) | bVar.mo7387a();
                if ((iMo7387a2 & (-256)) != 1448097792) {
                    return ImageHeaderParser.ImageType.UNKNOWN;
                }
                int i10 = iMo7387a2 & 255;
                if (i10 != 88) {
                    if (i10 != 76) {
                        return ImageHeaderParser.ImageType.WEBP;
                    }
                    bVar.mo7389c(4L);
                    return (bVar.mo7390d() & 8) != 0 ? ImageHeaderParser.ImageType.WEBP_A : ImageHeaderParser.ImageType.WEBP;
                }
                bVar.mo7389c(4L);
                short sMo7390d = bVar.mo7390d();
                if ((sMo7390d & 2) != 0) {
                    return ImageHeaderParser.ImageType.ANIMATED_WEBP;
                }
                return (sMo7390d & 16) != 0 ? ImageHeaderParser.ImageType.WEBP_A : ImageHeaderParser.ImageType.WEBP;
            }
            if (((bVar.mo7387a() << 16) | bVar.mo7387a()) != 1718909296) {
                return ImageHeaderParser.ImageType.UNKNOWN;
            }
            int iMo7387a3 = (bVar.mo7387a() << 16) | bVar.mo7387a();
            if (iMo7387a3 == 1635150195) {
                return ImageHeaderParser.ImageType.ANIMATED_AVIF;
            }
            int i11 = 0;
            boolean z10 = iMo7387a3 == 1635150182;
            bVar.mo7389c(4L);
            int i12 = iMo7390d2 - 16;
            if (i12 % 4 == 0) {
                while (i11 < 5 && i12 > 0) {
                    int iMo7387a4 = (bVar.mo7387a() << 16) | bVar.mo7387a();
                    if (iMo7387a4 == 1635150195) {
                        return ImageHeaderParser.ImageType.ANIMATED_AVIF;
                    }
                    if (iMo7387a4 == 1635150182) {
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

    /* JADX INFO: renamed from: g */
    public static int m7382g(b bVar, byte[] bArr, int i10) throws IOException {
        ByteOrder byteOrder;
        if (bVar.mo7388b(i10, bArr) != i10) {
            Log.isLoggable("DfltImageHeaderParser", 3);
            return -1;
        }
        byte[] bArr2 = f17332a;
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
                        int i19 = i18 + f17333b[s12];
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
    /* JADX INFO: renamed from: a */
    public final int mo7383a(ByteBuffer byteBuffer, C3498g c3498g) throws IOException {
        C4569o.m6867h(byteBuffer, "Argument must not be null");
        a aVar = new a(byteBuffer);
        C4569o.m6867h(c3498g, "Argument must not be null");
        return m7380e(aVar, c3498g);
    }

    @Override // com.bumptech.glide.load.ImageHeaderParser
    /* JADX INFO: renamed from: b */
    public final ImageHeaderParser.ImageType mo7384b(ByteBuffer byteBuffer) throws IOException {
        C4569o.m6867h(byteBuffer, "Argument must not be null");
        return m7381f(new a(byteBuffer));
    }

    @Override // com.bumptech.glide.load.ImageHeaderParser
    /* JADX INFO: renamed from: c */
    public final ImageHeaderParser.ImageType mo7385c(InputStream inputStream) throws IOException {
        C4569o.m6867h(inputStream, "Argument must not be null");
        return m7381f(new c(inputStream));
    }

    @Override // com.bumptech.glide.load.ImageHeaderParser
    /* JADX INFO: renamed from: d */
    public final int mo7386d(InputStream inputStream, C3498g c3498g) throws IOException {
        C4569o.m6867h(inputStream, "Argument must not be null");
        c cVar = new c(inputStream);
        C4569o.m6867h(c3498g, "Argument must not be null");
        return m7380e(cVar, c3498g);
    }
}
