package U2;

import G8.m;
import J3.C1358q;
import android.content.res.AssetManager;
import android.media.MediaDataSource;
import android.media.MediaMetadataRetriever;
import android.system.OsConstants;
import android.util.Log;
import com.apple.android.mediaservices.javanative.common.CFTypes;
import com.apple.android.music.playback.BR;
import com.google.android.exoplayer2.C;
import java.io.BufferedInputStream;
import java.io.ByteArrayInputStream;
import java.io.DataInput;
import java.io.DataInputStream;
import java.io.EOFException;
import java.io.FileDescriptor;
import java.io.FileInputStream;
import java.io.IOException;
import java.io.InputStream;
import java.io.Serializable;
import java.nio.ByteBuffer;
import java.nio.ByteOrder;
import java.nio.charset.Charset;
import java.text.SimpleDateFormat;
import java.util.Arrays;
import java.util.HashMap;
import java.util.HashSet;
import java.util.List;
import java.util.Locale;
import java.util.Map;
import java.util.Objects;
import java.util.TimeZone;
import java.util.regex.Pattern;
import java.util.zip.CRC32;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final class a {

    /* JADX INFO: renamed from: D, reason: collision with root package name */
    public static final String[] f21839D;

    /* JADX INFO: renamed from: E, reason: collision with root package name */
    public static final int[] f21840E;

    /* JADX INFO: renamed from: F, reason: collision with root package name */
    public static final byte[] f21841F;

    /* JADX INFO: renamed from: G, reason: collision with root package name */
    public static final d f21842G;

    /* JADX INFO: renamed from: H, reason: collision with root package name */
    public static final d[][] f21843H;

    /* JADX INFO: renamed from: I, reason: collision with root package name */
    public static final d[] f21844I;

    /* JADX INFO: renamed from: J, reason: collision with root package name */
    public static final HashMap<Integer, d>[] f21845J;

    /* JADX INFO: renamed from: K, reason: collision with root package name */
    public static final HashMap<String, d>[] f21846K;

    /* JADX INFO: renamed from: L, reason: collision with root package name */
    public static final HashSet<String> f21847L;

    /* JADX INFO: renamed from: M, reason: collision with root package name */
    public static final HashMap<Integer, Integer> f21848M;

    /* JADX INFO: renamed from: N, reason: collision with root package name */
    public static final Charset f21849N;

    /* JADX INFO: renamed from: O, reason: collision with root package name */
    public static final byte[] f21850O;

    /* JADX INFO: renamed from: P, reason: collision with root package name */
    public static final byte[] f21851P;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final FileDescriptor f21865a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final AssetManager.AssetInputStream f21866b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public int f21867c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final HashMap<String, c>[] f21868d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final HashSet f21869e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public ByteOrder f21870f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public boolean f21871g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public int f21872h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public int f21873i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public int f21874j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public int f21875k;
    public static final boolean l = Log.isLoggable("ExifInterface", 3);

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    public static final List<Integer> f21852m = Arrays.asList(1, 6, 3, 8);

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    public static final List<Integer> f21853n = Arrays.asList(2, 7, 4, 5);

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    public static final int[] f21854o = {8, 8, 8};

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    public static final int[] f21855p = {8};

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    public static final byte[] f21856q = {-1, -40, -1};

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    public static final byte[] f21857r = {102, 116, 121, 112};

    /* JADX INFO: renamed from: s, reason: collision with root package name */
    public static final byte[] f21858s = {109, 105, 102, 49};

    /* JADX INFO: renamed from: t, reason: collision with root package name */
    public static final byte[] f21859t = {104, 101, 105, 99};

    /* JADX INFO: renamed from: u, reason: collision with root package name */
    public static final byte[] f21860u = {79, 76, 89, 77, 80, 0};

    /* JADX INFO: renamed from: v, reason: collision with root package name */
    public static final byte[] f21861v = {79, 76, 89, 77, 80, 85, 83, 0, 73, 73};
    public static final byte[] w = {-119, 80, 78, 71, 13, 10, 26, 10};

    /* JADX INFO: renamed from: x, reason: collision with root package name */
    public static final byte[] f21862x = {101, 88, 73, 102};

    /* JADX INFO: renamed from: y, reason: collision with root package name */
    public static final byte[] f21863y = {73, 72, 68, 82};

    /* JADX INFO: renamed from: z, reason: collision with root package name */
    public static final byte[] f21864z = {73, 69, 78, 68};

    /* JADX INFO: renamed from: A, reason: collision with root package name */
    public static final byte[] f21836A = {82, 73, 70, 70};

    /* JADX INFO: renamed from: B, reason: collision with root package name */
    public static final byte[] f21837B = {87, 69, 66, 80};

    /* JADX INFO: renamed from: C, reason: collision with root package name */
    public static final byte[] f21838C = {69, 88, 73, 70};

    /* JADX INFO: compiled from: MusicApp */
    public static class c {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final int f21883a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public final int f21884b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public final long f21885c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        public final byte[] f21886d;

        public c(byte[] bArr, int i10, int i11) {
            this(-1L, bArr, i10, i11);
        }

        public static c a(long j10, ByteOrder byteOrder) {
            long[] jArr = {j10};
            ByteBuffer byteBufferWrap = ByteBuffer.wrap(new byte[a.f21840E[4]]);
            byteBufferWrap.order(byteOrder);
            byteBufferWrap.putInt((int) jArr[0]);
            return new c(byteBufferWrap.array(), 4, 1);
        }

        public static c b(e eVar, ByteOrder byteOrder) {
            ByteBuffer byteBufferWrap = ByteBuffer.wrap(new byte[a.f21840E[5]]);
            byteBufferWrap.order(byteOrder);
            e eVar2 = new e[]{eVar}[0];
            byteBufferWrap.putInt((int) eVar2.f21891a);
            byteBufferWrap.putInt((int) eVar2.f21892b);
            return new c(byteBufferWrap.array(), 5, 1);
        }

        public static c c(int i10, ByteOrder byteOrder) {
            ByteBuffer byteBufferWrap = ByteBuffer.wrap(new byte[a.f21840E[3]]);
            byteBufferWrap.order(byteOrder);
            byteBufferWrap.putShort((short) new int[]{i10}[0]);
            return new c(byteBufferWrap.array(), 3, 1);
        }

        public final double d(ByteOrder byteOrder) throws Throwable {
            Object objG = g(byteOrder);
            if (objG == null) {
                throw new NumberFormatException("NULL can't be converted to a double value");
            }
            if (objG instanceof String) {
                return Double.parseDouble((String) objG);
            }
            if (objG instanceof long[]) {
                long[] jArr = (long[]) objG;
                if (jArr.length == 1) {
                    return jArr[0];
                }
                throw new NumberFormatException("There are more than one component");
            }
            if (objG instanceof int[]) {
                int[] iArr = (int[]) objG;
                if (iArr.length == 1) {
                    return iArr[0];
                }
                throw new NumberFormatException("There are more than one component");
            }
            if (objG instanceof double[]) {
                double[] dArr = (double[]) objG;
                if (dArr.length == 1) {
                    return dArr[0];
                }
                throw new NumberFormatException("There are more than one component");
            }
            if (!(objG instanceof e[])) {
                throw new NumberFormatException("Couldn't find a double value");
            }
            e[] eVarArr = (e[]) objG;
            if (eVarArr.length != 1) {
                throw new NumberFormatException("There are more than one component");
            }
            e eVar = eVarArr[0];
            return eVar.f21891a / eVar.f21892b;
        }

        public final int e(ByteOrder byteOrder) throws Throwable {
            Object objG = g(byteOrder);
            if (objG == null) {
                throw new NumberFormatException("NULL can't be converted to a integer value");
            }
            if (objG instanceof String) {
                return Integer.parseInt((String) objG);
            }
            if (objG instanceof long[]) {
                long[] jArr = (long[]) objG;
                if (jArr.length == 1) {
                    return (int) jArr[0];
                }
                throw new NumberFormatException("There are more than one component");
            }
            if (!(objG instanceof int[])) {
                throw new NumberFormatException("Couldn't find a integer value");
            }
            int[] iArr = (int[]) objG;
            if (iArr.length == 1) {
                return iArr[0];
            }
            throw new NumberFormatException("There are more than one component");
        }

        public final String f(ByteOrder byteOrder) throws Throwable {
            Object objG = g(byteOrder);
            if (objG == null) {
                return null;
            }
            if (objG instanceof String) {
                return (String) objG;
            }
            StringBuilder sb2 = new StringBuilder();
            int i10 = 0;
            if (objG instanceof long[]) {
                long[] jArr = (long[]) objG;
                while (i10 < jArr.length) {
                    sb2.append(jArr[i10]);
                    i10++;
                    if (i10 != jArr.length) {
                        sb2.append(",");
                    }
                }
                return sb2.toString();
            }
            if (objG instanceof int[]) {
                int[] iArr = (int[]) objG;
                while (i10 < iArr.length) {
                    sb2.append(iArr[i10]);
                    i10++;
                    if (i10 != iArr.length) {
                        sb2.append(",");
                    }
                }
                return sb2.toString();
            }
            if (objG instanceof double[]) {
                double[] dArr = (double[]) objG;
                while (i10 < dArr.length) {
                    sb2.append(dArr[i10]);
                    i10++;
                    if (i10 != dArr.length) {
                        sb2.append(",");
                    }
                }
                return sb2.toString();
            }
            if (!(objG instanceof e[])) {
                return null;
            }
            e[] eVarArr = (e[]) objG;
            while (i10 < eVarArr.length) {
                sb2.append(eVarArr[i10].f21891a);
                sb2.append('/');
                sb2.append(eVarArr[i10].f21892b);
                i10++;
                if (i10 != eVarArr.length) {
                    sb2.append(",");
                }
            }
            return sb2.toString();
        }

        /* JADX WARN: Type inference failed for: r12v10, types: [int[], java.io.Serializable] */
        /* JADX WARN: Type inference failed for: r12v11, types: [java.io.Serializable, long[]] */
        /* JADX WARN: Type inference failed for: r12v12, types: [U2.a$e[], java.io.Serializable] */
        /* JADX WARN: Type inference failed for: r12v13, types: [int[], java.io.Serializable] */
        /* JADX WARN: Type inference failed for: r12v14, types: [int[], java.io.Serializable] */
        /* JADX WARN: Type inference failed for: r12v15, types: [U2.a$e[], java.io.Serializable] */
        /* JADX WARN: Type inference failed for: r12v16, types: [double[], java.io.Serializable] */
        /* JADX WARN: Type inference failed for: r12v17, types: [double[], java.io.Serializable] */
        public final Serializable g(ByteOrder byteOrder) throws Throwable {
            b bVar;
            byte b10;
            int length = 0;
            byte[] bArr = this.f21886d;
            b bVar2 = null;
            try {
                try {
                    bVar = new b(bArr);
                    try {
                        bVar.f21880c = byteOrder;
                        int i10 = this.f21883a;
                        int i11 = this.f21884b;
                        switch (i10) {
                            case 1:
                            case 6:
                                if (bArr.length != 1 || (b10 = bArr[0]) < 0 || b10 > 1) {
                                    String str = new String(bArr, a.f21849N);
                                    try {
                                        bVar.close();
                                        break;
                                    } catch (IOException unused) {
                                    }
                                    return str;
                                }
                                String str2 = new String(new char[]{(char) (b10 + 48)});
                                try {
                                    bVar.close();
                                    break;
                                } catch (IOException unused2) {
                                }
                                return str2;
                            case 2:
                            case 7:
                                if (i11 >= a.f21841F.length) {
                                    int i12 = 0;
                                    while (true) {
                                        byte[] bArr2 = a.f21841F;
                                        if (i12 >= bArr2.length) {
                                            length = bArr2.length;
                                        } else if (bArr[i12] == bArr2[i12]) {
                                            i12++;
                                        }
                                    }
                                }
                                StringBuilder sb2 = new StringBuilder();
                                try {
                                    while (length < i11) {
                                        byte b11 = bArr[length];
                                        if (b11 == 0) {
                                            String string = sb2.toString();
                                            bVar.close();
                                            return string;
                                        }
                                        if (b11 >= 32) {
                                            sb2.append((char) b11);
                                        } else {
                                            sb2.append('?');
                                        }
                                        length++;
                                    }
                                    bVar.close();
                                    break;
                                } catch (IOException unused3) {
                                }
                                String string2 = sb2.toString();
                                return string2;
                            case 3:
                                ?? r12 = new int[i11];
                                while (length < i11) {
                                    r12[length] = bVar.readUnsignedShort();
                                    length++;
                                }
                                try {
                                    bVar.close();
                                    break;
                                } catch (IOException unused4) {
                                }
                                return r12;
                            case 4:
                                ?? r13 = new long[i11];
                                while (length < i11) {
                                    r13[length] = ((long) bVar.readInt()) & 4294967295L;
                                    length++;
                                }
                                try {
                                    bVar.close();
                                    break;
                                } catch (IOException unused5) {
                                }
                                return r13;
                            case 5:
                                ?? r14 = new e[i11];
                                while (length < i11) {
                                    r14[length] = new e(((long) bVar.readInt()) & 4294967295L, ((long) bVar.readInt()) & 4294967295L);
                                    length++;
                                }
                                try {
                                    bVar.close();
                                    break;
                                } catch (IOException unused6) {
                                }
                                return r14;
                            case 8:
                                ?? r15 = new int[i11];
                                while (length < i11) {
                                    r15[length] = bVar.readShort();
                                    length++;
                                }
                                try {
                                    bVar.close();
                                    break;
                                } catch (IOException unused7) {
                                }
                                return r15;
                            case 9:
                                ?? r16 = new int[i11];
                                while (length < i11) {
                                    r16[length] = bVar.readInt();
                                    length++;
                                }
                                try {
                                    bVar.close();
                                    break;
                                } catch (IOException unused8) {
                                }
                                return r16;
                            case 10:
                                ?? r17 = new e[i11];
                                while (length < i11) {
                                    r17[length] = new e(bVar.readInt(), bVar.readInt());
                                    length++;
                                }
                                try {
                                    bVar.close();
                                    break;
                                } catch (IOException unused9) {
                                }
                                return r17;
                            case 11:
                                ?? r18 = new double[i11];
                                while (length < i11) {
                                    r18[length] = bVar.readFloat();
                                    length++;
                                }
                                try {
                                    bVar.close();
                                    break;
                                } catch (IOException unused10) {
                                }
                                return r18;
                            case 12:
                                ?? r19 = new double[i11];
                                while (length < i11) {
                                    r19[length] = bVar.readDouble();
                                    length++;
                                }
                                try {
                                    bVar.close();
                                    break;
                                } catch (IOException unused11) {
                                }
                                return r19;
                            default:
                                bVar.close();
                                return null;
                        }
                    } catch (IOException unused12) {
                        if (bVar != null) {
                            bVar.close();
                        }
                        return null;
                    } catch (Throwable th2) {
                        th = th2;
                        bVar2 = bVar;
                        if (bVar2 != null) {
                            try {
                                bVar2.close();
                            } catch (IOException unused13) {
                            }
                        }
                        throw th;
                    }
                } catch (IOException unused14) {
                    return null;
                }
            } catch (IOException unused15) {
                bVar = null;
            } catch (Throwable th3) {
                th = th3;
            }
        }

        public final String toString() {
            StringBuilder sb2 = new StringBuilder("(");
            sb2.append(a.f21839D[this.f21883a]);
            sb2.append(", data length:");
            return m.b(this.f21886d.length, ")", sb2);
        }

        public c(long j10, byte[] bArr, int i10, int i11) {
            this.f21883a = i10;
            this.f21884b = i11;
            this.f21885c = j10;
            this.f21886d = bArr;
        }
    }

    /* JADX INFO: compiled from: MusicApp */
    public static class e {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final long f21891a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public final long f21892b;

        public e(long j10, long j11) {
            if (j11 == 0) {
                this.f21891a = 0L;
                this.f21892b = 1L;
            } else {
                this.f21891a = j10;
                this.f21892b = j11;
            }
        }

        public final String toString() {
            return this.f21891a + "/" + this.f21892b;
        }
    }

    static {
        "VP8X".getBytes(Charset.defaultCharset());
        "VP8L".getBytes(Charset.defaultCharset());
        "VP8 ".getBytes(Charset.defaultCharset());
        "ANIM".getBytes(Charset.defaultCharset());
        "ANMF".getBytes(Charset.defaultCharset());
        f21839D = new String[]{"", "BYTE", "STRING", "USHORT", "ULONG", "URATIONAL", "SBYTE", "UNDEFINED", "SSHORT", "SLONG", "SRATIONAL", "SINGLE", "DOUBLE", "IFD"};
        f21840E = new int[]{0, 1, 1, 2, 4, 8, 1, 1, 2, 4, 8, 4, 8, 1};
        f21841F = new byte[]{65, 83, 67, 73, 73, 0, 0, 0};
        d[] dVarArr = {new d("NewSubfileType", BR.isShowOffYourPlaylistMode, 4), new d("SubfileType", 255, 4), new d(256, 3, "ImageWidth", 4), new d(BR.isSwipingActionSupported, 3, "ImageLength", 4), new d("BitsPerSample", BR.isTableTopPosture, 3), new d("Compression", BR.isTabletPortrait, 3), new d("PhotometricInterpretation", BR.isTrackActionVisible, 3), new d("ImageDescription", BR.likeEnabled, 2), new d("Make", BR.likeState, 2), new d("Model", BR.lineSpacing, 2), new d(BR.lineText, 3, "StripOffsets", 4), new d("Orientation", BR.lines, 3), new d("SamplesPerPixel", BR.loading, 3), new d(BR.lyrics, 3, "RowsPerStrip", 4), new d(BR.lyricsButtonOnClickListener, 3, "StripByteCounts", 4), new d("XResolution", BR.maskCornerRadiusBottom, 5), new d("YResolution", BR.maskCornerRadiusTop, 5), new d("PlanarConfiguration", BR.maskResource, 3), new d("ResolutionUnit", BR.monthTextColor, 3), new d("TransferFunction", BR.networkBadgeUrl, 3), new d("Software", BR.notes, 2), new d("DateTime", BR.nrPlayShareParticipants, 2), new d("Artist", 315, 2), new d("WhitePoint", 318, 5), new d("PrimaryChromaticities", 319, 5), new d("SubIFDPointer", 330, 4), new d("JPEGInterchangeFormat", CFTypes.kCFStringEncodingISOLatin1, 4), new d("JPEGInterchangeFormatLength", 514, 4), new d("YCbCrCoefficients", 529, 5), new d("YCbCrSubSampling", 530, 3), new d("YCbCrPositioning", 531, 3), new d("ReferenceBlackWhite", 532, 5), new d("Copyright", 33432, 2), new d("ExifIFDPointer", 34665, 4), new d("GPSInfoIFDPointer", 34853, 4), new d("SensorTopBorder", 4, 4), new d("SensorLeftBorder", 5, 4), new d("SensorBottomBorder", 6, 4), new d("SensorRightBorder", 7, 4), new d("ISO", 23, 3), new d("JpgFromRaw", 46, 7), new d("Xmp", 700, 1)};
        d[] dVarArr2 = {new d("ExposureTime", 33434, 5), new d("FNumber", 33437, 5), new d("ExposureProgram", 34850, 3), new d("SpectralSensitivity", 34852, 2), new d("PhotographicSensitivity", 34855, 3), new d("OECF", 34856, 7), new d("SensitivityType", 34864, 3), new d("StandardOutputSensitivity", 34865, 4), new d("RecommendedExposureIndex", 34866, 4), new d("ISOSpeed", 34867, 4), new d("ISOSpeedLatitudeyyy", 34868, 4), new d("ISOSpeedLatitudezzz", 34869, 4), new d("ExifVersion", 36864, 2), new d("DateTimeOriginal", 36867, 2), new d("DateTimeDigitized", 36868, 2), new d("OffsetTime", 36880, 2), new d("OffsetTimeOriginal", 36881, 2), new d("OffsetTimeDigitized", 36882, 2), new d("ComponentsConfiguration", 37121, 7), new d("CompressedBitsPerPixel", 37122, 5), new d("ShutterSpeedValue", 37377, 10), new d("ApertureValue", 37378, 5), new d("BrightnessValue", 37379, 10), new d("ExposureBiasValue", 37380, 10), new d("MaxApertureValue", 37381, 5), new d("SubjectDistance", 37382, 5), new d("MeteringMode", 37383, 3), new d("LightSource", 37384, 3), new d("Flash", 37385, 3), new d("FocalLength", 37386, 5), new d("SubjectArea", 37396, 3), new d("MakerNote", 37500, 7), new d("UserComment", 37510, 7), new d("SubSecTime", 37520, 2), new d("SubSecTimeOriginal", 37521, 2), new d("SubSecTimeDigitized", 37522, 2), new d("FlashpixVersion", 40960, 7), new d("ColorSpace", 40961, 3), new d(40962, 3, "PixelXDimension", 4), new d(40963, 3, "PixelYDimension", 4), new d("RelatedSoundFile", 40964, 2), new d("InteroperabilityIFDPointer", 40965, 4), new d("FlashEnergy", 41483, 5), new d("SpatialFrequencyResponse", 41484, 7), new d("FocalPlaneXResolution", 41486, 5), new d("FocalPlaneYResolution", 41487, 5), new d("FocalPlaneResolutionUnit", 41488, 3), new d("SubjectLocation", 41492, 3), new d("ExposureIndex", 41493, 5), new d("SensingMethod", 41495, 3), new d("FileSource", 41728, 7), new d("SceneType", 41729, 7), new d("CFAPattern", 41730, 7), new d("CustomRendered", 41985, 3), new d("ExposureMode", 41986, 3), new d("WhiteBalance", 41987, 3), new d("DigitalZoomRatio", 41988, 5), new d("FocalLengthIn35mmFilm", 41989, 3), new d("SceneCaptureType", 41990, 3), new d("GainControl", 41991, 3), new d("Contrast", 41992, 3), new d("Saturation", 41993, 3), new d("Sharpness", 41994, 3), new d("DeviceSettingDescription", 41995, 7), new d("SubjectDistanceRange", 41996, 3), new d("ImageUniqueID", 42016, 2), new d("CameraOwnerName", 42032, 2), new d("BodySerialNumber", 42033, 2), new d("LensSpecification", 42034, 5), new d("LensMake", 42035, 2), new d("LensModel", 42036, 2), new d("Gamma", 42240, 5), new d("DNGVersion", 50706, 1), new d(50720, 3, "DefaultCropSize", 4)};
        d[] dVarArr3 = {new d("GPSVersionID", 0, 1), new d("GPSLatitudeRef", 1, 2), new d(2, 5, "GPSLatitude", 10), new d("GPSLongitudeRef", 3, 2), new d(4, 5, "GPSLongitude", 10), new d("GPSAltitudeRef", 5, 1), new d("GPSAltitude", 6, 5), new d("GPSTimeStamp", 7, 5), new d("GPSSatellites", 8, 2), new d("GPSStatus", 9, 2), new d("GPSMeasureMode", 10, 2), new d("GPSDOP", 11, 5), new d("GPSSpeedRef", 12, 2), new d("GPSSpeed", 13, 5), new d("GPSTrackRef", 14, 2), new d("GPSTrack", 15, 5), new d("GPSImgDirectionRef", 16, 2), new d("GPSImgDirection", 17, 5), new d("GPSMapDatum", 18, 2), new d("GPSDestLatitudeRef", 19, 2), new d("GPSDestLatitude", 20, 5), new d("GPSDestLongitudeRef", 21, 2), new d("GPSDestLongitude", 22, 5), new d("GPSDestBearingRef", 23, 2), new d("GPSDestBearing", 24, 5), new d("GPSDestDistanceRef", 25, 2), new d("GPSDestDistance", 26, 5), new d("GPSProcessingMethod", 27, 7), new d("GPSAreaInformation", 28, 7), new d("GPSDateStamp", 29, 2), new d("GPSDifferential", 30, 3), new d("GPSHPositioningError", 31, 5)};
        d[] dVarArr4 = {new d("InteroperabilityIndex", 1, 2)};
        d[] dVarArr5 = {new d("NewSubfileType", BR.isShowOffYourPlaylistMode, 4), new d("SubfileType", 255, 4), new d(256, 3, "ThumbnailImageWidth", 4), new d(BR.isSwipingActionSupported, 3, "ThumbnailImageLength", 4), new d("BitsPerSample", BR.isTableTopPosture, 3), new d("Compression", BR.isTabletPortrait, 3), new d("PhotometricInterpretation", BR.isTrackActionVisible, 3), new d("ImageDescription", BR.likeEnabled, 2), new d("Make", BR.likeState, 2), new d("Model", BR.lineSpacing, 2), new d(BR.lineText, 3, "StripOffsets", 4), new d("ThumbnailOrientation", BR.lines, 3), new d("SamplesPerPixel", BR.loading, 3), new d(BR.lyrics, 3, "RowsPerStrip", 4), new d(BR.lyricsButtonOnClickListener, 3, "StripByteCounts", 4), new d("XResolution", BR.maskCornerRadiusBottom, 5), new d("YResolution", BR.maskCornerRadiusTop, 5), new d("PlanarConfiguration", BR.maskResource, 3), new d("ResolutionUnit", BR.monthTextColor, 3), new d("TransferFunction", BR.networkBadgeUrl, 3), new d("Software", BR.notes, 2), new d("DateTime", BR.nrPlayShareParticipants, 2), new d("Artist", 315, 2), new d("WhitePoint", 318, 5), new d("PrimaryChromaticities", 319, 5), new d("SubIFDPointer", 330, 4), new d("JPEGInterchangeFormat", CFTypes.kCFStringEncodingISOLatin1, 4), new d("JPEGInterchangeFormatLength", 514, 4), new d("YCbCrCoefficients", 529, 5), new d("YCbCrSubSampling", 530, 3), new d("YCbCrPositioning", 531, 3), new d("ReferenceBlackWhite", 532, 5), new d("Copyright", 33432, 2), new d("ExifIFDPointer", 34665, 4), new d("GPSInfoIFDPointer", 34853, 4), new d("DNGVersion", 50706, 1), new d(50720, 3, "DefaultCropSize", 4)};
        f21842G = new d("StripOffsets", BR.lineText, 3);
        f21843H = new d[][]{dVarArr, dVarArr2, dVarArr3, dVarArr4, dVarArr5, dVarArr, new d[]{new d("ThumbnailImage", 256, 7), new d("CameraSettingsIFDPointer", 8224, 4), new d("ImageProcessingIFDPointer", 8256, 4)}, new d[]{new d("PreviewImageStart", BR.isSwipingActionSupported, 4), new d("PreviewImageLength", BR.isTableTopPosture, 4)}, new d[]{new d("AspectFrame", 4371, 3)}, new d[]{new d("ColorSpace", 55, 3)}};
        f21844I = new d[]{new d("SubIFDPointer", 330, 4), new d("ExifIFDPointer", 34665, 4), new d("GPSInfoIFDPointer", 34853, 4), new d("InteroperabilityIFDPointer", 40965, 4), new d("CameraSettingsIFDPointer", 8224, 1), new d("ImageProcessingIFDPointer", 8256, 1)};
        f21845J = new HashMap[10];
        f21846K = new HashMap[10];
        f21847L = new HashSet<>(Arrays.asList("FNumber", "DigitalZoomRatio", "ExposureTime", "SubjectDistance", "GPSTimeStamp"));
        f21848M = new HashMap<>();
        Charset charsetForName = Charset.forName(C.ASCII_NAME);
        f21849N = charsetForName;
        f21850O = "Exif\u0000\u0000".getBytes(charsetForName);
        f21851P = "http://ns.adobe.com/xap/1.0/\u0000".getBytes(charsetForName);
        Locale locale = Locale.US;
        new SimpleDateFormat("yyyy:MM:dd HH:mm:ss", locale).setTimeZone(TimeZone.getTimeZone("UTC"));
        new SimpleDateFormat("yyyy-MM-dd HH:mm:ss", locale).setTimeZone(TimeZone.getTimeZone("UTC"));
        int i10 = 0;
        while (true) {
            d[][] dVarArr6 = f21843H;
            if (i10 >= dVarArr6.length) {
                HashMap<Integer, Integer> map = f21848M;
                d[] dVarArr7 = f21844I;
                map.put(Integer.valueOf(dVarArr7[0].f21887a), 5);
                map.put(Integer.valueOf(dVarArr7[1].f21887a), 1);
                map.put(Integer.valueOf(dVarArr7[2].f21887a), 2);
                map.put(Integer.valueOf(dVarArr7[3].f21887a), 3);
                map.put(Integer.valueOf(dVarArr7[4].f21887a), 7);
                map.put(Integer.valueOf(dVarArr7[5].f21887a), 8);
                Pattern.compile(".*[1-9].*");
                Pattern.compile("^(\\d{2}):(\\d{2}):(\\d{2})$");
                Pattern.compile("^(\\d{4}):(\\d{2}):(\\d{2})\\s(\\d{2}):(\\d{2}):(\\d{2})$");
                Pattern.compile("^(\\d{4})-(\\d{2})-(\\d{2})\\s(\\d{2}):(\\d{2}):(\\d{2})$");
                return;
            }
            f21845J[i10] = new HashMap<>();
            f21846K[i10] = new HashMap<>();
            for (d dVar : dVarArr6[i10]) {
                f21845J[i10].put(Integer.valueOf(dVar.f21887a), dVar);
                f21846K[i10].put(dVar.f21888b, dVar);
            }
            i10++;
        }
    }

    public a(InputStream inputStream) throws Throwable {
        d[][] dVarArr = f21843H;
        this.f21868d = new HashMap[dVarArr.length];
        this.f21869e = new HashSet(dVarArr.length);
        this.f21870f = ByteOrder.BIG_ENDIAN;
        if (inputStream == null) {
            throw new NullPointerException("inputStream cannot be null");
        }
        if (inputStream instanceof AssetManager.AssetInputStream) {
            this.f21866b = (AssetManager.AssetInputStream) inputStream;
            this.f21865a = null;
        } else if (inputStream instanceof FileInputStream) {
            FileInputStream fileInputStream = (FileInputStream) inputStream;
            try {
                U2.b.a.c(fileInputStream.getFD(), 0L, OsConstants.SEEK_CUR);
                this.f21866b = null;
                this.f21865a = fileInputStream.getFD();
            } catch (Exception unused) {
                this.f21866b = null;
                this.f21865a = null;
            }
        } else {
            this.f21866b = null;
            this.f21865a = null;
        }
        boolean z10 = l;
        for (int i10 = 0; i10 < dVarArr.length; i10++) {
            try {
                this.f21868d[i10] = new HashMap<>();
            } catch (IOException | UnsupportedOperationException unused2) {
                a();
                if (!z10) {
                    return;
                }
            } catch (Throwable th2) {
                a();
                if (z10) {
                    q();
                }
                throw th2;
            }
        }
        BufferedInputStream bufferedInputStream = new BufferedInputStream(inputStream, 5000);
        int iG = g(bufferedInputStream);
        this.f21867c = iG;
        if (iG == 4 || iG == 9 || iG == 13 || iG == 14) {
            b bVar = new b(bufferedInputStream);
            int i11 = this.f21867c;
            if (i11 == 4) {
                f(bVar, 0, 0);
            } else if (i11 == 13) {
                i(bVar);
            } else if (i11 == 9) {
                j(bVar);
            } else if (i11 == 14) {
                m(bVar);
            }
        } else {
            f fVar = new f(bufferedInputStream);
            int i12 = this.f21867c;
            if (i12 == 12) {
                e(fVar);
            } else if (i12 == 7) {
                h(fVar);
            } else if (i12 == 10) {
                l(fVar);
            } else {
                k(fVar);
            }
            fVar.b(this.f21872h);
            v(fVar);
        }
        a();
        if (!z10) {
            return;
        }
        q();
    }

    public static ByteOrder r(b bVar) throws IOException {
        short s10 = bVar.readShort();
        if (s10 == 18761) {
            return ByteOrder.LITTLE_ENDIAN;
        }
        if (s10 == 19789) {
            return ByteOrder.BIG_ENDIAN;
        }
        throw new IOException("Invalid byte order: " + Integer.toHexString(s10));
    }

    public final void a() {
        String strB = b("DateTimeOriginal");
        HashMap<String, c>[] mapArr = this.f21868d;
        if (strB != null && b("DateTime") == null) {
            HashMap<String, c> map = mapArr[0];
            byte[] bytes = strB.concat("\u0000").getBytes(f21849N);
            map.put("DateTime", new c(bytes, 2, bytes.length));
        }
        if (b("ImageWidth") == null) {
            mapArr[0].put("ImageWidth", c.a(0L, this.f21870f));
        }
        if (b("ImageLength") == null) {
            mapArr[0].put("ImageLength", c.a(0L, this.f21870f));
        }
        if (b("Orientation") == null) {
            mapArr[0].put("Orientation", c.a(0L, this.f21870f));
        }
        if (b("LightSource") == null) {
            mapArr[1].put("LightSource", c.a(0L, this.f21870f));
        }
    }

    public final String b(String str) {
        c cVarD = d(str);
        if (cVarD != null) {
            if (!f21847L.contains(str)) {
                return cVarD.f(this.f21870f);
            }
            if (str.equals("GPSTimeStamp")) {
                int i10 = cVarD.f21883a;
                if (i10 == 5 || i10 == 10) {
                    e[] eVarArr = (e[]) cVarD.g(this.f21870f);
                    if (eVarArr == null || eVarArr.length != 3) {
                        Arrays.toString(eVarArr);
                        return null;
                    }
                    e eVar = eVarArr[0];
                    Integer numValueOf = Integer.valueOf((int) (eVar.f21891a / eVar.f21892b));
                    e eVar2 = eVarArr[1];
                    Integer numValueOf2 = Integer.valueOf((int) (eVar2.f21891a / eVar2.f21892b));
                    e eVar3 = eVarArr[2];
                    return String.format("%02d:%02d:%02d", numValueOf, numValueOf2, Integer.valueOf((int) (eVar3.f21891a / eVar3.f21892b)));
                }
            } else {
                try {
                    return Double.toString(cVarD.d(this.f21870f));
                } catch (NumberFormatException unused) {
                }
            }
        }
        return null;
    }

    public final int c() {
        c cVarD = d("Orientation");
        if (cVarD == null) {
            return 1;
        }
        try {
            return cVarD.e(this.f21870f);
        } catch (NumberFormatException unused) {
            return 1;
        }
    }

    public final c d(String str) {
        if ("ISOSpeedRatings".equals(str)) {
            str = "PhotographicSensitivity";
        }
        for (int i10 = 0; i10 < f21843H.length; i10++) {
            c cVar = this.f21868d[i10].get(str);
            if (cVar != null) {
                return cVar;
            }
        }
        return null;
    }

    public final void e(f fVar) throws IOException {
        String strExtractMetadata;
        String strExtractMetadata2;
        String strExtractMetadata3;
        int i10;
        MediaMetadataRetriever mediaMetadataRetriever = new MediaMetadataRetriever();
        try {
            try {
                U2.b.C0229b.a(mediaMetadataRetriever, new C0228a(fVar));
                String strExtractMetadata4 = mediaMetadataRetriever.extractMetadata(33);
                String strExtractMetadata5 = mediaMetadataRetriever.extractMetadata(34);
                String strExtractMetadata6 = mediaMetadataRetriever.extractMetadata(26);
                String strExtractMetadata7 = mediaMetadataRetriever.extractMetadata(17);
                if ("yes".equals(strExtractMetadata6)) {
                    strExtractMetadata = mediaMetadataRetriever.extractMetadata(29);
                    strExtractMetadata2 = mediaMetadataRetriever.extractMetadata(30);
                    strExtractMetadata3 = mediaMetadataRetriever.extractMetadata(31);
                } else if ("yes".equals(strExtractMetadata7)) {
                    strExtractMetadata = mediaMetadataRetriever.extractMetadata(18);
                    strExtractMetadata2 = mediaMetadataRetriever.extractMetadata(19);
                    strExtractMetadata3 = mediaMetadataRetriever.extractMetadata(24);
                } else {
                    strExtractMetadata = null;
                    strExtractMetadata2 = null;
                    strExtractMetadata3 = null;
                }
                HashMap<String, c>[] mapArr = this.f21868d;
                if (strExtractMetadata != null) {
                    mapArr[0].put("ImageWidth", c.c(Integer.parseInt(strExtractMetadata), this.f21870f));
                }
                if (strExtractMetadata2 != null) {
                    mapArr[0].put("ImageLength", c.c(Integer.parseInt(strExtractMetadata2), this.f21870f));
                }
                if (strExtractMetadata3 != null) {
                    int i11 = Integer.parseInt(strExtractMetadata3);
                    if (i11 == 90) {
                        i10 = 6;
                    } else if (i11 != 180) {
                        i10 = i11 != 270 ? 1 : 8;
                    } else {
                        i10 = 3;
                    }
                    mapArr[0].put("Orientation", c.c(i10, this.f21870f));
                }
                if (strExtractMetadata4 != null && strExtractMetadata5 != null) {
                    int i12 = Integer.parseInt(strExtractMetadata4);
                    int i13 = Integer.parseInt(strExtractMetadata5);
                    if (i13 <= 6) {
                        throw new IOException("Invalid exif length");
                    }
                    fVar.b(i12);
                    byte[] bArr = new byte[6];
                    fVar.readFully(bArr);
                    int i14 = i12 + 6;
                    int i15 = i13 - 6;
                    if (!Arrays.equals(bArr, f21850O)) {
                        throw new IOException("Invalid identifier");
                    }
                    byte[] bArr2 = new byte[i15];
                    fVar.readFully(bArr2);
                    this.f21872h = i14;
                    s(0, bArr2);
                }
                mediaMetadataRetriever.release();
            } catch (RuntimeException unused) {
                throw new UnsupportedOperationException("Failed to read EXIF from HEIF file. Given stream is either malformed or unsupported.");
            }
        } catch (Throwable th2) {
            mediaMetadataRetriever.release();
            throw th2;
        }
    }

    /* JADX WARN: Code duplicated, block: B:34:0x006b A[FALL_THROUGH] */
    /* JADX WARN: Code duplicated, block: B:36:0x0072  */
    /* JADX WARN: Code duplicated, block: B:37:0x0075  */
    /* JADX WARN: Code duplicated, block: B:40:0x0089  */
    /* JADX WARN: Code duplicated, block: B:41:0x008c  */
    /* JADX WARN: Code duplicated, block: B:67:0x00f3  */
    /* JADX WARN: Code duplicated, block: B:70:0x00fa A[LOOP:2: B:65:0x00f0->B:70:0x00fa, LOOP_END] */
    /* JADX WARN: Code duplicated, block: B:73:0x010c  */
    /* JADX WARN: Code duplicated, block: B:78:0x0141 A[LOOP:0: B:10:0x0024->B:78:0x0141, LOOP_END] */
    /* JADX WARN: Code duplicated, block: B:95:0x0148 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:98:0x00fd A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:99:0x013d A[SYNTHETIC] */
    /* JADX WARN: Failed to find 'out' block for switch in B:29:0x005d. Please report as an issue. */
    /* JADX WARN: Failed to find 'out' block for switch in B:30:0x0060. Please report as an issue. */
    /* JADX WARN: Failed to find 'out' block for switch in B:31:0x0063. Please report as an issue. */
    /*  JADX ERROR: UnsupportedOperationException in pass: RegionMakerVisitor
        java.lang.UnsupportedOperationException
        	at java.base/java.util.Collections$UnmodifiableCollection.add(Collections.java:1092)
        	at jadx.core.dex.visitors.regions.maker.SwitchRegionMaker$1.leaveRegion(SwitchRegionMaker.java:419)
        	at jadx.core.dex.visitors.regions.DepthRegionTraversal.traverseInternal(DepthRegionTraversal.java:91)
        	at jadx.core.dex.visitors.regions.DepthRegionTraversal.traverse(DepthRegionTraversal.java:31)
        	at jadx.core.dex.visitors.regions.maker.SwitchRegionMaker.insertBreaksForCase(SwitchRegionMaker.java:399)
        	at jadx.core.dex.visitors.regions.maker.SwitchRegionMaker.insertBreaks(SwitchRegionMaker.java:89)
        	at jadx.core.dex.visitors.regions.PostProcessRegions.leaveRegion(PostProcessRegions.java:31)
        	at jadx.core.dex.visitors.regions.DepthRegionTraversal.traverseInternal(DepthRegionTraversal.java:91)
        	at jadx.core.dex.visitors.regions.DepthRegionTraversal.traverse(DepthRegionTraversal.java:27)
        	at jadx.core.dex.visitors.regions.PostProcessRegions.process(PostProcessRegions.java:21)
        	at jadx.core.dex.visitors.regions.RegionMakerVisitor.visit(RegionMakerVisitor.java:31)
        */
    public final void f(U2.a.b r23, int r24, int r25) throws java.lang.Throwable {
        /*
            Method dump skipped, instruction units count: 462
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: U2.a.f(U2.a$b, int, int):void");
    }

    /* JADX WARN: Code duplicated, block: B:103:0x0130 A[RETURN] */
    /* JADX WARN: Code duplicated, block: B:105:0x0133  */
    /* JADX WARN: Code duplicated, block: B:108:0x013a  */
    /* JADX WARN: Code duplicated, block: B:111:0x0143 A[LOOP:2: B:106:0x0135->B:111:0x0143, LOOP_END] */
    /* JADX WARN: Code duplicated, block: B:114:0x0149 A[RETURN] */
    /* JADX WARN: Code duplicated, block: B:116:0x014c  */
    /* JADX WARN: Code duplicated, block: B:119:0x0153  */
    /* JADX WARN: Code duplicated, block: B:122:0x015c A[LOOP:3: B:117:0x014e->B:122:0x015c, LOOP_END] */
    /* JADX WARN: Code duplicated, block: B:126:0x0166  */
    /* JADX WARN: Code duplicated, block: B:129:0x0170 A[LOOP:4: B:124:0x0161->B:129:0x0170, LOOP_END] */
    /* JADX WARN: Code duplicated, block: B:131:0x0175 A[RETURN] */
    /* JADX WARN: Code duplicated, block: B:133:0x0178 A[RETURN] */
    /* JADX WARN: Code duplicated, block: B:150:0x00fe A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:164:0x0146 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:165:0x0140 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:166:0x015f A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:167:0x0159 A[EDGE_INSN: B:167:0x0159->B:121:0x0159 BREAK  A[LOOP:3: B:117:0x014e->B:122:0x015c], SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:168:0x0173 A[EDGE_INSN: B:168:0x0173->B:130:0x0173 BREAK  A[LOOP:4: B:124:0x0161->B:129:0x0170], SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:169:0x0159 A[EDGE_INSN: B:169:0x0159->B:121:0x0159 BREAK  A[LOOP:3: B:117:0x014e->B:122:0x015c], SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:65:0x00d9  */
    /* JADX WARN: Code duplicated, block: B:69:0x00e1  */
    /* JADX WARN: Code duplicated, block: B:83:0x00fc A[RETURN] */
    /* JADX WARN: Code duplicated, block: B:89:0x0113  */
    /* JADX WARN: Code duplicated, block: B:90:0x0115  */
    public final int g(BufferedInputStream bufferedInputStream) throws Throwable {
        int i10;
        b bVar;
        b bVar2;
        int i11;
        int i12;
        int i13;
        byte[] bArr;
        int i14;
        int i15;
        byte[] bArr2;
        int i16;
        byte[] bArr3;
        b bVar3;
        short s10;
        long j10;
        bufferedInputStream.mark(5000);
        byte[] bArr4 = new byte[5000];
        bufferedInputStream.read(bArr4);
        bufferedInputStream.reset();
        int i17 = 0;
        while (true) {
            byte[] bArr5 = f21856q;
            if (i17 >= bArr5.length) {
                return 4;
            }
            if (bArr4[i17] != bArr5[i17]) {
                byte[] bytes = "FUJIFILMCCD-RAW".getBytes(Charset.defaultCharset());
                for (int i18 = 0; i18 < bytes.length; i18++) {
                    if (bArr4[i18] != bytes[i18]) {
                        int i19 = 1;
                        b bVar4 = null;
                        try {
                            try {
                                try {
                                    bVar = new b(bArr4);
                                    try {
                                        try {
                                            long j11 = bVar.readInt();
                                            byte[] bArr6 = new byte[4];
                                            bVar.readFully(bArr6);
                                            if (Arrays.equals(bArr6, f21857r)) {
                                                if (j11 == 1) {
                                                    j11 = bVar.readLong();
                                                    j10 = 16;
                                                    if (j11 < 16) {
                                                    }
                                                    bVar2 = new b(bArr4);
                                                    ByteOrder byteOrderR = r(bVar2);
                                                    this.f21870f = byteOrderR;
                                                    bVar2.f21880c = byteOrderR;
                                                    s10 = bVar2.readShort();
                                                    if (s10 != 20306 || s10 == 21330) {
                                                        i11 = 1;
                                                    } else {
                                                        i11 = i10;
                                                    }
                                                    bVar2.close();
                                                    if (i11 != 0) {
                                                        return 7;
                                                    }
                                                    try {
                                                        bVar3 = new b(bArr4);
                                                        try {
                                                            ByteOrder byteOrderR2 = r(bVar3);
                                                            this.f21870f = byteOrderR2;
                                                            bVar3.f21880c = byteOrderR2;
                                                            if (bVar3.readShort() == 85) {
                                                                i12 = 1;
                                                            } else {
                                                                i12 = i10;
                                                            }
                                                            bVar3.close();
                                                        } catch (Exception unused) {
                                                            bVar4 = bVar3;
                                                            if (bVar4 != null) {
                                                                bVar4.close();
                                                            }
                                                            i12 = i10;
                                                        } catch (Throwable th2) {
                                                            th = th2;
                                                            bVar4 = bVar3;
                                                            if (bVar4 != null) {
                                                                bVar4.close();
                                                            }
                                                            throw th;
                                                        }
                                                    } catch (Exception unused2) {
                                                    } catch (Throwable th3) {
                                                        th = th3;
                                                    }
                                                    if (i12 != 0) {
                                                        return 10;
                                                    }
                                                    i13 = i10;
                                                    while (true) {
                                                        bArr = w;
                                                        if (i13 < bArr.length) {
                                                            i14 = 1;
                                                            break;
                                                        }
                                                        if (bArr4[i13] != bArr[i13]) {
                                                            i14 = i10;
                                                            break;
                                                        }
                                                        i13++;
                                                    }
                                                    if (i14 != 0) {
                                                        return 13;
                                                    }
                                                    i15 = i10;
                                                    while (true) {
                                                        bArr2 = f21836A;
                                                        if (i15 < bArr2.length) {
                                                            i16 = i10;
                                                            while (true) {
                                                                bArr3 = f21837B;
                                                                if (i16 >= bArr3.length) {
                                                                    break;
                                                                }
                                                                if (bArr4[bArr2.length + i16 + 4] != bArr3[i16]) {
                                                                    break;
                                                                }
                                                                i16++;
                                                            }
                                                            if (i19 != 0) {
                                                                return 14;
                                                            }
                                                            return i10;
                                                        }
                                                        if (bArr4[i15] != bArr2[i15]) {
                                                            break;
                                                        }
                                                        i15++;
                                                    }
                                                    i19 = i10;
                                                    if (i19 != 0) {
                                                        return 14;
                                                    }
                                                    return i10;
                                                }
                                                j10 = 8;
                                                i10 = 0;
                                                long j12 = 5000;
                                                if (j11 > j12) {
                                                    j11 = j12;
                                                }
                                                long j13 = j11 - j10;
                                                if (j13 >= 8) {
                                                    try {
                                                        byte[] bArr7 = new byte[4];
                                                        boolean z10 = false;
                                                        boolean z11 = false;
                                                        for (long j14 = 0; j14 < j13 / 4; j14++) {
                                                            try {
                                                                bVar.readFully(bArr7);
                                                                if (j14 != 1) {
                                                                    if (Arrays.equals(bArr7, f21858s)) {
                                                                        z10 = true;
                                                                    } else if (Arrays.equals(bArr7, f21859t)) {
                                                                        z11 = true;
                                                                    }
                                                                    if (z10 && z11) {
                                                                        bVar.close();
                                                                        return 12;
                                                                    }
                                                                }
                                                            } catch (EOFException unused3) {
                                                            }
                                                        }
                                                    } catch (Exception unused4) {
                                                        if (bVar != null) {
                                                        }
                                                        bVar2 = new b(bArr4);
                                                        ByteOrder byteOrderR3 = r(bVar2);
                                                        this.f21870f = byteOrderR3;
                                                        bVar2.f21880c = byteOrderR3;
                                                        s10 = bVar2.readShort();
                                                        if (s10 != 20306) {
                                                            i11 = 1;
                                                        } else {
                                                            i11 = 1;
                                                        }
                                                        bVar2.close();
                                                        if (i11 != 0) {
                                                            return 7;
                                                        }
                                                        bVar3 = new b(bArr4);
                                                        ByteOrder byteOrderR4 = r(bVar3);
                                                        this.f21870f = byteOrderR4;
                                                        bVar3.f21880c = byteOrderR4;
                                                        if (bVar3.readShort() == 85) {
                                                            i12 = 1;
                                                        } else {
                                                            i12 = i10;
                                                        }
                                                        bVar3.close();
                                                        if (i12 != 0) {
                                                            return 10;
                                                        }
                                                        i13 = i10;
                                                        while (true) {
                                                            bArr = w;
                                                            if (i13 < bArr.length) {
                                                                i14 = 1;
                                                                break;
                                                            }
                                                            if (bArr4[i13] != bArr[i13]) {
                                                                i14 = i10;
                                                                break;
                                                            }
                                                            i13++;
                                                        }
                                                        if (i14 != 0) {
                                                            return 13;
                                                        }
                                                        i15 = i10;
                                                        while (true) {
                                                            bArr2 = f21836A;
                                                            if (i15 < bArr2.length) {
                                                                i16 = i10;
                                                                while (true) {
                                                                    bArr3 = f21837B;
                                                                    if (i16 >= bArr3.length) {
                                                                        break;
                                                                        break;
                                                                    }
                                                                    if (bArr4[bArr2.length + i16 + 4] != bArr3[i16]) {
                                                                        break;
                                                                        break;
                                                                    }
                                                                    i16++;
                                                                }
                                                                if (i19 != 0) {
                                                                    return 14;
                                                                }
                                                                return i10;
                                                            }
                                                            if (bArr4[i15] != bArr2[i15]) {
                                                                break;
                                                                break;
                                                            }
                                                            i15++;
                                                        }
                                                        i19 = i10;
                                                        if (i19 != 0) {
                                                            return 14;
                                                        }
                                                        return i10;
                                                    }
                                                }
                                                bVar.close();
                                                bVar2 = new b(bArr4);
                                                ByteOrder byteOrderR5 = r(bVar2);
                                                this.f21870f = byteOrderR5;
                                                bVar2.f21880c = byteOrderR5;
                                                s10 = bVar2.readShort();
                                                if (s10 != 20306) {
                                                    i11 = 1;
                                                } else {
                                                    i11 = 1;
                                                }
                                                bVar2.close();
                                                if (i11 != 0) {
                                                    return 7;
                                                }
                                                bVar3 = new b(bArr4);
                                                ByteOrder byteOrderR6 = r(bVar3);
                                                this.f21870f = byteOrderR6;
                                                bVar3.f21880c = byteOrderR6;
                                                if (bVar3.readShort() == 85) {
                                                    i12 = 1;
                                                } else {
                                                    i12 = i10;
                                                }
                                                bVar3.close();
                                                if (i12 != 0) {
                                                    return 10;
                                                }
                                                i13 = i10;
                                                while (true) {
                                                    bArr = w;
                                                    if (i13 < bArr.length) {
                                                        i14 = 1;
                                                        break;
                                                    }
                                                    if (bArr4[i13] != bArr[i13]) {
                                                        i14 = i10;
                                                        break;
                                                    }
                                                    i13++;
                                                }
                                                if (i14 != 0) {
                                                    return 13;
                                                }
                                                i15 = i10;
                                                while (true) {
                                                    bArr2 = f21836A;
                                                    if (i15 < bArr2.length) {
                                                        i16 = i10;
                                                        while (true) {
                                                            bArr3 = f21837B;
                                                            if (i16 >= bArr3.length) {
                                                                break;
                                                                break;
                                                            }
                                                            if (bArr4[bArr2.length + i16 + 4] != bArr3[i16]) {
                                                                break;
                                                                break;
                                                            }
                                                            i16++;
                                                        }
                                                        if (i19 != 0) {
                                                            return 14;
                                                        }
                                                        return i10;
                                                    }
                                                    if (bArr4[i15] != bArr2[i15]) {
                                                        break;
                                                        break;
                                                    }
                                                    i15++;
                                                }
                                                i19 = i10;
                                                if (i19 != 0) {
                                                    return 14;
                                                }
                                                return i10;
                                            }
                                            bVar.close();
                                            i10 = 0;
                                        } catch (Exception unused5) {
                                            i10 = 0;
                                        }
                                    } catch (Throwable th4) {
                                        th = th4;
                                        bVar4 = bVar;
                                        if (bVar4 != null) {
                                            bVar4.close();
                                        }
                                        throw th;
                                    }
                                } catch (Exception unused6) {
                                    i10 = 0;
                                    bVar = null;
                                } catch (Throwable th5) {
                                    th = th5;
                                }
                                ByteOrder byteOrderR7 = r(bVar2);
                                this.f21870f = byteOrderR7;
                                bVar2.f21880c = byteOrderR7;
                                s10 = bVar2.readShort();
                                if (s10 != 20306) {
                                    i11 = 1;
                                } else {
                                    i11 = 1;
                                }
                                bVar2.close();
                            } catch (Exception unused7) {
                                if (bVar2 != null) {
                                    bVar2.close();
                                }
                                i11 = i10;
                            } catch (Throwable th6) {
                                th = th6;
                                bVar4 = bVar2;
                                if (bVar4 != null) {
                                    bVar4.close();
                                }
                                throw th;
                            }
                            bVar2 = new b(bArr4);
                        } catch (Exception unused8) {
                            bVar2 = null;
                        } catch (Throwable th7) {
                            th = th7;
                        }
                        if (i11 != 0) {
                            return 7;
                        }
                        bVar3 = new b(bArr4);
                        ByteOrder byteOrderR8 = r(bVar3);
                        this.f21870f = byteOrderR8;
                        bVar3.f21880c = byteOrderR8;
                        if (bVar3.readShort() == 85) {
                            i12 = 1;
                        } else {
                            i12 = i10;
                        }
                        bVar3.close();
                        if (i12 != 0) {
                            return 10;
                        }
                        i13 = i10;
                        while (true) {
                            bArr = w;
                            if (i13 < bArr.length) {
                                i14 = 1;
                                break;
                            }
                            if (bArr4[i13] != bArr[i13]) {
                                i14 = i10;
                                break;
                            }
                            i13++;
                        }
                        if (i14 != 0) {
                            return 13;
                        }
                        i15 = i10;
                        while (true) {
                            bArr2 = f21836A;
                            if (i15 < bArr2.length) {
                                i16 = i10;
                                while (true) {
                                    bArr3 = f21837B;
                                    if (i16 >= bArr3.length) {
                                        break;
                                        break;
                                    }
                                    if (bArr4[bArr2.length + i16 + 4] != bArr3[i16]) {
                                        break;
                                        break;
                                    }
                                    i16++;
                                }
                                if (i19 != 0) {
                                    return 14;
                                }
                                return i10;
                            }
                            if (bArr4[i15] != bArr2[i15]) {
                                break;
                                break;
                            }
                            i15++;
                        }
                        i19 = i10;
                        if (i19 != 0) {
                            return 14;
                        }
                        return i10;
                    }
                }
                return 9;
            }
            i17++;
        }
    }

    public final void h(f fVar) throws Throwable {
        int i10;
        int i11;
        k(fVar);
        HashMap<String, c>[] mapArr = this.f21868d;
        c cVar = mapArr[1].get("MakerNote");
        if (cVar != null) {
            f fVar2 = new f(cVar.f21886d);
            fVar2.f21880c = this.f21870f;
            byte[] bArr = f21860u;
            byte[] bArr2 = new byte[bArr.length];
            fVar2.readFully(bArr2);
            fVar2.b(0L);
            byte[] bArr3 = f21861v;
            byte[] bArr4 = new byte[bArr3.length];
            fVar2.readFully(bArr4);
            if (Arrays.equals(bArr2, bArr)) {
                fVar2.b(8L);
            } else if (Arrays.equals(bArr4, bArr3)) {
                fVar2.b(12L);
            }
            t(fVar2, 6);
            c cVar2 = mapArr[7].get("PreviewImageStart");
            c cVar3 = mapArr[7].get("PreviewImageLength");
            if (cVar2 != null && cVar3 != null) {
                mapArr[5].put("JPEGInterchangeFormat", cVar2);
                mapArr[5].put("JPEGInterchangeFormatLength", cVar3);
            }
            c cVar4 = mapArr[8].get("AspectFrame");
            if (cVar4 != null) {
                int[] iArr = (int[]) cVar4.g(this.f21870f);
                if (iArr == null || iArr.length != 4) {
                    Arrays.toString(iArr);
                    return;
                }
                int i12 = iArr[2];
                int i13 = iArr[0];
                if (i12 <= i13 || (i10 = iArr[3]) <= (i11 = iArr[1])) {
                    return;
                }
                int i14 = (i12 - i13) + 1;
                int i15 = (i10 - i11) + 1;
                if (i14 < i15) {
                    int i16 = i14 + i15;
                    i15 = i16 - i15;
                    i14 = i16 - i15;
                }
                c cVarC = c.c(i14, this.f21870f);
                c cVarC2 = c.c(i15, this.f21870f);
                mapArr[0].put("ImageWidth", cVarC);
                mapArr[0].put("ImageLength", cVarC2);
            }
        }
    }

    public final void i(b bVar) throws Throwable {
        if (l) {
            Objects.toString(bVar);
        }
        bVar.f21880c = ByteOrder.BIG_ENDIAN;
        byte[] bArr = w;
        bVar.a(bArr.length);
        int length = bArr.length;
        while (true) {
            try {
                int i10 = bVar.readInt();
                byte[] bArr2 = new byte[4];
                bVar.readFully(bArr2);
                int i11 = length + 8;
                if (i11 == 16 && !Arrays.equals(bArr2, f21863y)) {
                    throw new IOException("Encountered invalid PNG file--IHDR chunk should appearas the first chunk");
                }
                if (Arrays.equals(bArr2, f21864z)) {
                    return;
                }
                if (Arrays.equals(bArr2, f21862x)) {
                    byte[] bArr3 = new byte[i10];
                    bVar.readFully(bArr3);
                    int i12 = bVar.readInt();
                    CRC32 crc32 = new CRC32();
                    crc32.update(bArr2);
                    crc32.update(bArr3);
                    if (((int) crc32.getValue()) == i12) {
                        this.f21872h = i11;
                        s(0, bArr3);
                        y();
                        v(new b(bArr3));
                        return;
                    }
                    throw new IOException("Encountered invalid CRC value for PNG-EXIF chunk.\n recorded CRC value: " + i12 + ", calculated CRC value: " + crc32.getValue());
                }
                int i13 = i10 + 4;
                bVar.a(i13);
                length = i11 + i13;
            } catch (EOFException unused) {
                throw new IOException("Encountered corrupt PNG file.");
            }
        }
    }

    public final void j(b bVar) throws Throwable {
        if (l) {
            Objects.toString(bVar);
        }
        bVar.a(84);
        byte[] bArr = new byte[4];
        byte[] bArr2 = new byte[4];
        byte[] bArr3 = new byte[4];
        bVar.readFully(bArr);
        bVar.readFully(bArr2);
        bVar.readFully(bArr3);
        int i10 = ByteBuffer.wrap(bArr).getInt();
        int i11 = ByteBuffer.wrap(bArr2).getInt();
        int i12 = ByteBuffer.wrap(bArr3).getInt();
        byte[] bArr4 = new byte[i11];
        bVar.a(i10 - bVar.f21879b);
        bVar.readFully(bArr4);
        f(new b(bArr4), i10, 5);
        bVar.a(i12 - bVar.f21879b);
        bVar.f21880c = ByteOrder.BIG_ENDIAN;
        int i13 = bVar.readInt();
        for (int i14 = 0; i14 < i13; i14++) {
            int unsignedShort = bVar.readUnsignedShort();
            int unsignedShort2 = bVar.readUnsignedShort();
            if (unsignedShort == f21842G.f21887a) {
                short s10 = bVar.readShort();
                short s11 = bVar.readShort();
                c cVarC = c.c(s10, this.f21870f);
                c cVarC2 = c.c(s11, this.f21870f);
                HashMap<String, c>[] mapArr = this.f21868d;
                mapArr[0].put("ImageLength", cVarC);
                mapArr[0].put("ImageWidth", cVarC2);
                return;
            }
            bVar.a(unsignedShort2);
        }
    }

    public final void k(f fVar) throws Throwable {
        p(fVar);
        t(fVar, 0);
        x(fVar, 0);
        x(fVar, 5);
        x(fVar, 4);
        y();
        if (this.f21867c == 8) {
            HashMap<String, c>[] mapArr = this.f21868d;
            c cVar = mapArr[1].get("MakerNote");
            if (cVar != null) {
                f fVar2 = new f(cVar.f21886d);
                fVar2.f21880c = this.f21870f;
                fVar2.a(6);
                t(fVar2, 9);
                c cVar2 = mapArr[9].get("ColorSpace");
                if (cVar2 != null) {
                    mapArr[1].put("ColorSpace", cVar2);
                }
            }
        }
    }

    public final void l(f fVar) throws Throwable {
        if (l) {
            Objects.toString(fVar);
        }
        k(fVar);
        HashMap<String, c>[] mapArr = this.f21868d;
        c cVar = mapArr[0].get("JpgFromRaw");
        if (cVar != null) {
            f(new b(cVar.f21886d), (int) cVar.f21885c, 5);
        }
        c cVar2 = mapArr[0].get("ISO");
        c cVar3 = mapArr[1].get("PhotographicSensitivity");
        if (cVar2 == null || cVar3 != null) {
            return;
        }
        mapArr[1].put("PhotographicSensitivity", cVar2);
    }

    public final void m(b bVar) throws Throwable {
        if (l) {
            Objects.toString(bVar);
        }
        bVar.f21880c = ByteOrder.LITTLE_ENDIAN;
        bVar.a(f21836A.length);
        int i10 = bVar.readInt() + 8;
        byte[] bArr = f21837B;
        bVar.a(bArr.length);
        int length = bArr.length + 8;
        while (true) {
            try {
                byte[] bArr2 = new byte[4];
                bVar.readFully(bArr2);
                int i11 = bVar.readInt();
                int i12 = length + 8;
                if (Arrays.equals(f21838C, bArr2)) {
                    byte[] bArr3 = new byte[i11];
                    bVar.readFully(bArr3);
                    this.f21872h = i12;
                    s(0, bArr3);
                    v(new b(bArr3));
                    return;
                }
                if (i11 % 2 == 1) {
                    i11++;
                }
                length = i12 + i11;
                if (length == i10) {
                    return;
                }
                if (length > i10) {
                    throw new IOException("Encountered WebP file with invalid chunk size");
                }
                bVar.a(i11);
            } catch (EOFException unused) {
                throw new IOException("Encountered corrupt WebP file.");
            }
        }
    }

    public final void n(b bVar, HashMap map) throws Throwable {
        c cVar = (c) map.get("JPEGInterchangeFormat");
        c cVar2 = (c) map.get("JPEGInterchangeFormatLength");
        if (cVar == null || cVar2 == null) {
            return;
        }
        int iE = cVar.e(this.f21870f);
        int iE2 = cVar2.e(this.f21870f);
        if (this.f21867c == 7) {
            iE += this.f21873i;
        }
        if (iE <= 0 || iE2 <= 0 || this.f21866b != null || this.f21865a != null) {
            return;
        }
        bVar.a(iE);
        bVar.readFully(new byte[iE2]);
    }

    public final boolean o(HashMap map) throws IOException {
        c cVar = (c) map.get("ImageLength");
        c cVar2 = (c) map.get("ImageWidth");
        if (cVar == null || cVar2 == null) {
            return false;
        }
        return cVar.e(this.f21870f) <= 512 && cVar2.e(this.f21870f) <= 512;
    }

    public final void p(f fVar) throws IOException {
        ByteOrder byteOrderR = r(fVar);
        this.f21870f = byteOrderR;
        fVar.f21880c = byteOrderR;
        int unsignedShort = fVar.readUnsignedShort();
        int i10 = this.f21867c;
        if (i10 != 7 && i10 != 10 && unsignedShort != 42) {
            throw new IOException("Invalid start code: " + Integer.toHexString(unsignedShort));
        }
        int i11 = fVar.readInt();
        if (i11 < 8) {
            throw new IOException(F9.c.a(i11, "Invalid first Ifd offset: "));
        }
        int i12 = i11 - 8;
        if (i12 > 0) {
            fVar.a(i12);
        }
    }

    public final void q() throws Throwable {
        int i10 = 0;
        while (true) {
            HashMap<String, c>[] mapArr = this.f21868d;
            if (i10 >= mapArr.length) {
                return;
            }
            mapArr[i10].size();
            for (Map.Entry<String, c> entry : mapArr[i10].entrySet()) {
                c value = entry.getValue();
                entry.getKey();
                value.toString();
                value.f(this.f21870f);
            }
            i10++;
        }
    }

    public final void s(int i10, byte[] bArr) throws IOException {
        f fVar = new f(bArr);
        p(fVar);
        t(fVar, i10);
    }

    /* JADX WARN: Code duplicated, block: B:106:0x01aa  */
    /* JADX WARN: Code duplicated, block: B:19:0x0077  */
    /* JADX WARN: Code duplicated, block: B:98:0x018c  */
    /* JADX WARN: Multi-variable type inference failed */
    public final void t(f fVar, int i10) throws IOException {
        HashMap<String, c>[] mapArr;
        boolean z10;
        HashSet hashSet;
        long j10;
        int i11;
        boolean z11;
        HashSet hashSet2;
        int unsignedShort;
        long j11;
        int i12;
        Integer numValueOf = Integer.valueOf(fVar.f21879b);
        HashSet hashSet3 = this.f21869e;
        hashSet3.add(numValueOf);
        short s10 = fVar.readShort();
        if (s10 <= 0) {
            return;
        }
        short s11 = 0;
        while (true) {
            mapArr = this.f21868d;
            z10 = l;
            if (s11 >= s10) {
                break;
            }
            int unsignedShort2 = fVar.readUnsignedShort();
            int unsignedShort3 = fVar.readUnsignedShort();
            int i13 = fVar.readInt();
            short s12 = s11;
            long j12 = ((long) fVar.f21879b) + 4;
            d dVar = f21845J[i10].get(Integer.valueOf(unsignedShort2));
            if (z10) {
                String.format("ifdType: %d, tagNumber: %d, tagName: %s, dataFormat: %d, numberOfComponents: %d", Integer.valueOf(i10), Integer.valueOf(unsignedShort2), dVar != null ? dVar.f21888b : null, Integer.valueOf(unsignedShort3), Integer.valueOf(i13));
            }
            if (dVar != null && unsignedShort3 > 0) {
                int[] iArr = f21840E;
                if (unsignedShort3 < iArr.length) {
                    int i14 = dVar.f21889c;
                    if (i14 == 7 || unsignedShort3 == 7 || i14 == unsignedShort3 || (i11 = dVar.f21890d) == unsignedShort3 || (((i14 == 4 || i11 == 4) && unsignedShort3 == 3) || (((i14 == 9 || i11 == 9) && unsignedShort3 == 8) || ((i14 == 12 || i11 == 12) && unsignedShort3 == 11)))) {
                        if (unsignedShort3 == 7) {
                            unsignedShort3 = i14;
                        }
                        hashSet = hashSet3;
                        j10 = ((long) i13) * ((long) iArr[unsignedShort3]);
                        z11 = j10 >= 0 && j10 <= 2147483647L;
                    } else {
                        if (z10) {
                            String str = f21839D[unsignedShort3];
                        }
                        hashSet = hashSet3;
                        j10 = 0;
                    }
                } else {
                    hashSet = hashSet3;
                    j10 = 0;
                }
            } else {
                hashSet = hashSet3;
                j10 = 0;
            }
            if (z11) {
                if (j10 > 4) {
                    int i15 = fVar.readInt();
                    if (this.f21867c == 7) {
                        if ("MakerNote".equals(dVar.f21888b)) {
                            this.f21873i = i15;
                        } else if (i10 == 6 && "ThumbnailImage".equals(dVar.f21888b)) {
                            this.f21874j = i15;
                            this.f21875k = i13;
                            c cVarC = c.c(6, this.f21870f);
                            c cVarA = c.a(this.f21874j, this.f21870f);
                            c cVarA2 = c.a(this.f21875k, this.f21870f);
                            mapArr[4].put("Compression", cVarC);
                            mapArr[4].put("JPEGInterchangeFormat", cVarA);
                            mapArr[4].put("JPEGInterchangeFormatLength", cVarA2);
                        }
                    }
                    fVar.b(i15);
                } else {
                    z10 = z10;
                    i13 = i13;
                }
                Integer num = f21848M.get(Integer.valueOf(unsignedShort2));
                if (num != null) {
                    if (unsignedShort3 != 3) {
                        if (unsignedShort3 == 4) {
                            j11 = ((long) fVar.readInt()) & 4294967295L;
                        } else if (unsignedShort3 == 8) {
                            unsignedShort = fVar.readShort();
                        } else if (unsignedShort3 == 9 || unsignedShort3 == 13) {
                            unsignedShort = fVar.readInt();
                        } else {
                            j11 = -1;
                        }
                        if (z10) {
                            String.format("Offset: %d, tagName: %s", Long.valueOf(j11), dVar.f21888b);
                        }
                        if (j11 > 0 || ((i12 = fVar.f21882e) != -1 && j11 >= i12)) {
                            hashSet2 = hashSet;
                        } else {
                            hashSet2 = hashSet;
                            if (!hashSet2.contains(Integer.valueOf((int) j11))) {
                                fVar.b(j11);
                                t(fVar, num.intValue());
                            }
                        }
                        fVar.b(j12);
                    } else {
                        unsignedShort = fVar.readUnsignedShort();
                    }
                    j11 = unsignedShort;
                    if (z10) {
                        String.format("Offset: %d, tagName: %s", Long.valueOf(j11), dVar.f21888b);
                    }
                    if (j11 > 0) {
                        hashSet2 = hashSet;
                    } else {
                        hashSet2 = hashSet;
                    }
                    fVar.b(j12);
                } else {
                    hashSet2 = hashSet;
                    int i16 = fVar.f21879b + this.f21872h;
                    byte[] bArr = new byte[(int) j10];
                    fVar.readFully(bArr);
                    c cVar = new c(i16, bArr, unsignedShort3, i13);
                    mapArr[i10].put(dVar.f21888b, cVar);
                    String str2 = dVar.f21888b;
                    if ("DNGVersion".equals(str2)) {
                        this.f21867c = 3;
                    }
                    if ((("Make".equals(str2) || "Model".equals(str2)) && cVar.f(this.f21870f).contains("PENTAX")) || ("Compression".equals(str2) && cVar.e(this.f21870f) == 65535)) {
                        this.f21867c = 8;
                    }
                    if (fVar.f21879b != j12) {
                        fVar.b(j12);
                    }
                }
            } else {
                fVar.b(j12);
                hashSet2 = hashSet;
            }
            s11 = (short) (s12 + 1);
            hashSet3 = hashSet2;
            s10 = s10;
        }
        HashSet hashSet4 = hashSet3;
        int i17 = fVar.readInt();
        if (z10) {
            String.format("nextIfdOffset: %d", Integer.valueOf(i17));
        }
        long j13 = i17;
        if (j13 <= 0 || hashSet4.contains(Integer.valueOf(i17))) {
            return;
        }
        fVar.b(j13);
        if (mapArr[4].isEmpty()) {
            t(fVar, 4);
        } else if (mapArr[5].isEmpty()) {
            t(fVar, 5);
        }
    }

    public final void u(int i10, String str, String str2) {
        HashMap<String, c>[] mapArr = this.f21868d;
        if (mapArr[i10].isEmpty() || mapArr[i10].get(str) == null) {
            return;
        }
        HashMap<String, c> map = mapArr[i10];
        map.put(str2, map.get(str));
        mapArr[i10].remove(str);
    }

    public final void v(b bVar) throws Throwable {
        c cVar;
        HashMap<String, c> map = this.f21868d[4];
        c cVar2 = map.get("Compression");
        if (cVar2 == null) {
            n(bVar, map);
            return;
        }
        int iE = cVar2.e(this.f21870f);
        if (iE != 1) {
            if (iE == 6) {
                n(bVar, map);
                return;
            } else if (iE != 7) {
                return;
            }
        }
        c cVar3 = map.get("BitsPerSample");
        if (cVar3 != null) {
            int[] iArr = (int[]) cVar3.g(this.f21870f);
            int[] iArr2 = f21854o;
            if (!Arrays.equals(iArr2, iArr)) {
                if (this.f21867c != 3 || (cVar = map.get("PhotometricInterpretation")) == null) {
                    return;
                }
                int iE2 = cVar.e(this.f21870f);
                if ((iE2 != 1 || !Arrays.equals(iArr, f21855p)) && (iE2 != 6 || !Arrays.equals(iArr, iArr2))) {
                    return;
                }
            }
            c cVar4 = map.get("StripOffsets");
            c cVar5 = map.get("StripByteCounts");
            if (cVar4 == null || cVar5 == null) {
                return;
            }
            long[] jArrA = U2.b.a(cVar4.g(this.f21870f));
            long[] jArrA2 = U2.b.a(cVar5.g(this.f21870f));
            if (jArrA == null || jArrA.length == 0 || jArrA2 == null || jArrA2.length == 0 || jArrA.length != jArrA2.length) {
                return;
            }
            long j10 = 0;
            for (long j11 : jArrA2) {
                j10 += j11;
            }
            byte[] bArr = new byte[(int) j10];
            this.f21871g = true;
            int i10 = 0;
            int i11 = 0;
            for (int i12 = 0; i12 < jArrA.length; i12++) {
                int i13 = (int) jArrA[i12];
                int i14 = (int) jArrA2[i12];
                if (i12 < jArrA.length - 1 && i13 + i14 != jArrA[i12 + 1]) {
                    this.f21871g = false;
                }
                int i15 = i13 - i10;
                if (i15 < 0) {
                    return;
                }
                try {
                    bVar.a(i15);
                    int i16 = i10 + i15;
                    byte[] bArr2 = new byte[i14];
                    bVar.readFully(bArr2);
                    i10 = i16 + i14;
                    System.arraycopy(bArr2, 0, bArr, i11, i14);
                    i11 += i14;
                } catch (EOFException unused) {
                    return;
                }
            }
            if (this.f21871g) {
                long j12 = jArrA[0];
            }
        }
    }

    public final void w(int i10, int i11) throws Throwable {
        HashMap<String, c>[] mapArr = this.f21868d;
        if (mapArr[i10].isEmpty() || mapArr[i11].isEmpty()) {
            return;
        }
        c cVar = mapArr[i10].get("ImageLength");
        c cVar2 = mapArr[i10].get("ImageWidth");
        c cVar3 = mapArr[i11].get("ImageLength");
        c cVar4 = mapArr[i11].get("ImageWidth");
        if (cVar == null || cVar2 == null || cVar3 == null || cVar4 == null) {
            return;
        }
        int iE = cVar.e(this.f21870f);
        int iE2 = cVar2.e(this.f21870f);
        int iE3 = cVar3.e(this.f21870f);
        int iE4 = cVar4.e(this.f21870f);
        if (iE >= iE3 || iE2 >= iE4) {
            return;
        }
        HashMap<String, c> map = mapArr[i10];
        mapArr[i10] = mapArr[i11];
        mapArr[i11] = map;
    }

    public final void x(f fVar, int i10) throws Throwable {
        c cVarC;
        c cVarC2;
        HashMap<String, c>[] mapArr = this.f21868d;
        c cVar = mapArr[i10].get("DefaultCropSize");
        c cVar2 = mapArr[i10].get("SensorTopBorder");
        c cVar3 = mapArr[i10].get("SensorLeftBorder");
        c cVar4 = mapArr[i10].get("SensorBottomBorder");
        c cVar5 = mapArr[i10].get("SensorRightBorder");
        if (cVar != null) {
            if (cVar.f21883a == 5) {
                e[] eVarArr = (e[]) cVar.g(this.f21870f);
                if (eVarArr == null || eVarArr.length != 2) {
                    Arrays.toString(eVarArr);
                    return;
                } else {
                    cVarC = c.b(eVarArr[0], this.f21870f);
                    cVarC2 = c.b(eVarArr[1], this.f21870f);
                }
            } else {
                int[] iArr = (int[]) cVar.g(this.f21870f);
                if (iArr == null || iArr.length != 2) {
                    Arrays.toString(iArr);
                    return;
                } else {
                    cVarC = c.c(iArr[0], this.f21870f);
                    cVarC2 = c.c(iArr[1], this.f21870f);
                }
            }
            mapArr[i10].put("ImageWidth", cVarC);
            mapArr[i10].put("ImageLength", cVarC2);
            return;
        }
        if (cVar2 != null && cVar3 != null && cVar4 != null && cVar5 != null) {
            int iE = cVar2.e(this.f21870f);
            int iE2 = cVar4.e(this.f21870f);
            int iE3 = cVar5.e(this.f21870f);
            int iE4 = cVar3.e(this.f21870f);
            if (iE2 <= iE || iE3 <= iE4) {
                return;
            }
            c cVarC3 = c.c(iE2 - iE, this.f21870f);
            c cVarC4 = c.c(iE3 - iE4, this.f21870f);
            mapArr[i10].put("ImageLength", cVarC3);
            mapArr[i10].put("ImageWidth", cVarC4);
            return;
        }
        c cVar6 = mapArr[i10].get("ImageLength");
        c cVar7 = mapArr[i10].get("ImageWidth");
        if (cVar6 == null || cVar7 == null) {
            c cVar8 = mapArr[i10].get("JPEGInterchangeFormat");
            c cVar9 = mapArr[i10].get("JPEGInterchangeFormatLength");
            if (cVar8 == null || cVar9 == null) {
                return;
            }
            int iE5 = cVar8.e(this.f21870f);
            int iE6 = cVar8.e(this.f21870f);
            fVar.b(iE5);
            byte[] bArr = new byte[iE6];
            fVar.readFully(bArr);
            f(new b(bArr), iE5, i10);
        }
    }

    public final void y() throws Throwable {
        w(0, 5);
        w(0, 4);
        w(5, 4);
        HashMap<String, c>[] mapArr = this.f21868d;
        c cVar = mapArr[1].get("PixelXDimension");
        c cVar2 = mapArr[1].get("PixelYDimension");
        if (cVar != null && cVar2 != null) {
            mapArr[0].put("ImageWidth", cVar);
            mapArr[0].put("ImageLength", cVar2);
        }
        if (mapArr[4].isEmpty() && o(mapArr[5])) {
            mapArr[4] = mapArr[5];
            mapArr[5] = new HashMap<>();
        }
        o(mapArr[4]);
        u(0, "ThumbnailOrientation", "Orientation");
        u(0, "ThumbnailImageLength", "ImageLength");
        u(0, "ThumbnailImageWidth", "ImageWidth");
        u(5, "ThumbnailOrientation", "Orientation");
        u(5, "ThumbnailImageLength", "ImageLength");
        u(5, "ThumbnailImageWidth", "ImageWidth");
        u(4, "Orientation", "ThumbnailOrientation");
        u(4, "ImageLength", "ThumbnailImageLength");
        u(4, "ImageWidth", "ThumbnailImageWidth");
    }

    /* JADX INFO: compiled from: MusicApp */
    public static class b extends InputStream implements DataInput {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final DataInputStream f21878a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public int f21879b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public ByteOrder f21880c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        public byte[] f21881d;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        public final int f21882e;

        public b(byte[] bArr) throws IOException {
            ByteArrayInputStream byteArrayInputStream = new ByteArrayInputStream(bArr);
            ByteOrder byteOrder = ByteOrder.BIG_ENDIAN;
            this(0, byteArrayInputStream);
            this.f21882e = bArr.length;
        }

        public final void a(int i10) throws IOException {
            int i11 = 0;
            while (i11 < i10) {
                DataInputStream dataInputStream = this.f21878a;
                int i12 = i10 - i11;
                int iSkip = (int) dataInputStream.skip(i12);
                if (iSkip <= 0) {
                    if (this.f21881d == null) {
                        this.f21881d = new byte[C.ROLE_FLAG_EASY_TO_READ];
                    }
                    iSkip = dataInputStream.read(this.f21881d, 0, Math.min(C.ROLE_FLAG_EASY_TO_READ, i12));
                    if (iSkip == -1) {
                        throw new EOFException(C1358q.d(i10, "Reached EOF while skipping ", " bytes."));
                    }
                }
                i11 += iSkip;
            }
            this.f21879b += i11;
        }

        @Override // java.io.InputStream
        public final int available() throws IOException {
            return this.f21878a.available();
        }

        @Override // java.io.InputStream
        public final void mark(int i10) {
            throw new UnsupportedOperationException("Mark is currently unsupported");
        }

        @Override // java.io.InputStream
        public final int read() throws IOException {
            this.f21879b++;
            return this.f21878a.read();
        }

        @Override // java.io.DataInput
        public final boolean readBoolean() throws IOException {
            this.f21879b++;
            return this.f21878a.readBoolean();
        }

        @Override // java.io.DataInput
        public final byte readByte() throws IOException {
            this.f21879b++;
            int i10 = this.f21878a.read();
            if (i10 >= 0) {
                return (byte) i10;
            }
            throw new EOFException();
        }

        @Override // java.io.DataInput
        public final char readChar() throws IOException {
            this.f21879b += 2;
            return this.f21878a.readChar();
        }

        @Override // java.io.DataInput
        public final double readDouble() throws IOException {
            return Double.longBitsToDouble(readLong());
        }

        @Override // java.io.DataInput
        public final float readFloat() throws IOException {
            return Float.intBitsToFloat(readInt());
        }

        @Override // java.io.DataInput
        public final void readFully(byte[] bArr, int i10, int i11) throws IOException {
            this.f21879b += i11;
            this.f21878a.readFully(bArr, i10, i11);
        }

        @Override // java.io.DataInput
        public final int readInt() throws IOException {
            this.f21879b += 4;
            DataInputStream dataInputStream = this.f21878a;
            int i10 = dataInputStream.read();
            int i11 = dataInputStream.read();
            int i12 = dataInputStream.read();
            int i13 = dataInputStream.read();
            if ((i10 | i11 | i12 | i13) < 0) {
                throw new EOFException();
            }
            ByteOrder byteOrder = this.f21880c;
            if (byteOrder == ByteOrder.LITTLE_ENDIAN) {
                return (i13 << 24) + (i12 << 16) + (i11 << 8) + i10;
            }
            if (byteOrder == ByteOrder.BIG_ENDIAN) {
                return (i10 << 24) + (i11 << 16) + (i12 << 8) + i13;
            }
            throw new IOException("Invalid byte order: " + this.f21880c);
        }

        @Override // java.io.DataInput
        public final String readLine() throws IOException {
            return null;
        }

        @Override // java.io.DataInput
        public final long readLong() throws IOException {
            this.f21879b += 8;
            DataInputStream dataInputStream = this.f21878a;
            int i10 = dataInputStream.read();
            int i11 = dataInputStream.read();
            int i12 = dataInputStream.read();
            int i13 = dataInputStream.read();
            int i14 = dataInputStream.read();
            int i15 = dataInputStream.read();
            int i16 = dataInputStream.read();
            int i17 = dataInputStream.read();
            if ((i10 | i11 | i12 | i13 | i14 | i15 | i16 | i17) < 0) {
                throw new EOFException();
            }
            ByteOrder byteOrder = this.f21880c;
            if (byteOrder == ByteOrder.LITTLE_ENDIAN) {
                return (((long) i17) << 56) + (((long) i16) << 48) + (((long) i15) << 40) + (((long) i14) << 32) + (((long) i13) << 24) + (((long) i12) << 16) + (((long) i11) << 8) + ((long) i10);
            }
            if (byteOrder == ByteOrder.BIG_ENDIAN) {
                return (((long) i10) << 56) + (((long) i11) << 48) + (((long) i12) << 40) + (((long) i13) << 32) + (((long) i14) << 24) + (((long) i15) << 16) + (((long) i16) << 8) + ((long) i17);
            }
            throw new IOException("Invalid byte order: " + this.f21880c);
        }

        @Override // java.io.DataInput
        public final short readShort() throws IOException {
            int i10;
            this.f21879b += 2;
            DataInputStream dataInputStream = this.f21878a;
            int i11 = dataInputStream.read();
            int i12 = dataInputStream.read();
            if ((i11 | i12) < 0) {
                throw new EOFException();
            }
            ByteOrder byteOrder = this.f21880c;
            if (byteOrder == ByteOrder.LITTLE_ENDIAN) {
                i10 = (i12 << 8) + i11;
            } else {
                if (byteOrder != ByteOrder.BIG_ENDIAN) {
                    throw new IOException("Invalid byte order: " + this.f21880c);
                }
                i10 = (i11 << 8) + i12;
            }
            return (short) i10;
        }

        @Override // java.io.DataInput
        public final String readUTF() throws IOException {
            this.f21879b += 2;
            return this.f21878a.readUTF();
        }

        @Override // java.io.DataInput
        public final int readUnsignedByte() throws IOException {
            this.f21879b++;
            return this.f21878a.readUnsignedByte();
        }

        @Override // java.io.DataInput
        public final int readUnsignedShort() throws IOException {
            this.f21879b += 2;
            DataInputStream dataInputStream = this.f21878a;
            int i10 = dataInputStream.read();
            int i11 = dataInputStream.read();
            if ((i10 | i11) < 0) {
                throw new EOFException();
            }
            ByteOrder byteOrder = this.f21880c;
            if (byteOrder == ByteOrder.LITTLE_ENDIAN) {
                return (i11 << 8) + i10;
            }
            if (byteOrder == ByteOrder.BIG_ENDIAN) {
                return (i10 << 8) + i11;
            }
            throw new IOException("Invalid byte order: " + this.f21880c);
        }

        @Override // java.io.InputStream
        public final void reset() {
            throw new UnsupportedOperationException("Reset is currently unsupported");
        }

        @Override // java.io.DataInput
        public final int skipBytes(int i10) throws IOException {
            throw new UnsupportedOperationException("skipBytes is currently unsupported");
        }

        /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
        public b(InputStream inputStream) throws IOException {
            this(0, inputStream);
            ByteOrder byteOrder = ByteOrder.BIG_ENDIAN;
        }

        @Override // java.io.InputStream
        public final int read(byte[] bArr, int i10, int i11) throws IOException {
            int i12 = this.f21878a.read(bArr, i10, i11);
            this.f21879b += i12;
            return i12;
        }

        @Override // java.io.DataInput
        public final void readFully(byte[] bArr) throws IOException {
            this.f21879b += bArr.length;
            this.f21878a.readFully(bArr);
        }

        public b(int i10, InputStream inputStream) throws IOException {
            ByteOrder byteOrder = ByteOrder.BIG_ENDIAN;
            DataInputStream dataInputStream = new DataInputStream(inputStream);
            this.f21878a = dataInputStream;
            dataInputStream.mark(0);
            this.f21879b = 0;
            this.f21880c = byteOrder;
            this.f21882e = inputStream instanceof b ? ((b) inputStream).f21882e : -1;
        }
    }

    /* JADX INFO: compiled from: MusicApp */
    public static class f extends b {
        public f(byte[] bArr) throws IOException {
            super(bArr);
            this.f21878a.mark(com.google.android.exoplayer2.util.Log.LOG_LEVEL_OFF);
        }

        public final void b(long j10) throws IOException {
            int i10 = this.f21879b;
            if (i10 > j10) {
                this.f21879b = 0;
                this.f21878a.reset();
            } else {
                j10 -= (long) i10;
            }
            a((int) j10);
        }

        public f(InputStream inputStream) throws IOException {
            super(inputStream);
            if (inputStream.markSupported()) {
                this.f21878a.mark(com.google.android.exoplayer2.util.Log.LOG_LEVEL_OFF);
                return;
            }
            throw new IllegalArgumentException("Cannot create SeekableByteOrderedDataInputStream with stream that does not support mark/reset");
        }
    }

    /* JADX INFO: compiled from: MusicApp */
    public static class d {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final int f21887a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public final String f21888b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public final int f21889c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        public final int f21890d;

        public d(String str, int i10, int i11) {
            this.f21888b = str;
            this.f21887a = i10;
            this.f21889c = i11;
            this.f21890d = -1;
        }

        public d(int i10, int i11, String str, int i12) {
            this.f21888b = str;
            this.f21887a = i10;
            this.f21889c = i11;
            this.f21890d = i12;
        }
    }

    /* JADX INFO: renamed from: U2.a$a, reason: collision with other inner class name */
    /* JADX INFO: compiled from: MusicApp */
    public class C0228a extends MediaDataSource {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public long f21876a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public final /* synthetic */ f f21877b;

        public C0228a(f fVar) {
            this.f21877b = fVar;
        }

        @Override // android.media.MediaDataSource
        public final long getSize() throws IOException {
            return -1L;
        }

        @Override // android.media.MediaDataSource
        public final int readAt(long j10, byte[] bArr, int i10, int i11) throws IOException {
            if (i11 == 0) {
                return 0;
            }
            if (j10 < 0) {
                return -1;
            }
            try {
                long j11 = this.f21876a;
                f fVar = this.f21877b;
                if (j11 != j10) {
                    if (j11 >= 0 && j10 >= j11 + ((long) fVar.f21878a.available())) {
                        return -1;
                    }
                    fVar.b(j10);
                    this.f21876a = j10;
                }
                if (i11 > fVar.f21878a.available()) {
                    i11 = fVar.f21878a.available();
                }
                int i12 = fVar.read(bArr, i10, i11);
                if (i12 >= 0) {
                    this.f21876a += (long) i12;
                    return i12;
                }
            } catch (IOException unused) {
            }
            this.f21876a = -1L;
            return -1;
        }

        @Override // java.io.Closeable, java.lang.AutoCloseable
        public final void close() throws IOException {
        }
    }
}
