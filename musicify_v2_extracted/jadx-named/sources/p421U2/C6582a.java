package p421U2;

import android.content.res.AssetManager;
import android.media.MediaDataSource;
import android.media.MediaMetadataRetriever;
import android.system.OsConstants;
import android.util.Log;
import com.apple.android.mediaservices.javanative.common.CFTypes;
import com.apple.android.music.playback.C13449BR;
import com.google.android.exoplayer2.C16311C;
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
import p118F9.C1357c;
import p138G8.C1592m;
import p195J3.C2519q;

/* JADX INFO: renamed from: U2.a */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final class C6582a {

    /* JADX INFO: renamed from: D */
    public static final String[] f22116D;

    /* JADX INFO: renamed from: E */
    public static final int[] f22117E;

    /* JADX INFO: renamed from: F */
    public static final byte[] f22118F;

    /* JADX INFO: renamed from: G */
    public static final d f22119G;

    /* JADX INFO: renamed from: H */
    public static final d[][] f22120H;

    /* JADX INFO: renamed from: I */
    public static final d[] f22121I;

    /* JADX INFO: renamed from: J */
    public static final HashMap<Integer, d>[] f22122J;

    /* JADX INFO: renamed from: K */
    public static final HashMap<String, d>[] f22123K;

    /* JADX INFO: renamed from: L */
    public static final HashSet<String> f22124L;

    /* JADX INFO: renamed from: M */
    public static final HashMap<Integer, Integer> f22125M;

    /* JADX INFO: renamed from: N */
    public static final Charset f22126N;

    /* JADX INFO: renamed from: O */
    public static final byte[] f22127O;

    /* JADX INFO: renamed from: P */
    public static final byte[] f22128P;

    /* JADX INFO: renamed from: a */
    public final FileDescriptor f22144a;

    /* JADX INFO: renamed from: b */
    public final AssetManager.AssetInputStream f22145b;

    /* JADX INFO: renamed from: c */
    public int f22146c;

    /* JADX INFO: renamed from: d */
    public final HashMap<String, c>[] f22147d;

    /* JADX INFO: renamed from: e */
    public final HashSet f22148e;

    /* JADX INFO: renamed from: f */
    public ByteOrder f22149f;

    /* JADX INFO: renamed from: g */
    public boolean f22150g;

    /* JADX INFO: renamed from: h */
    public int f22151h;

    /* JADX INFO: renamed from: i */
    public int f22152i;

    /* JADX INFO: renamed from: j */
    public int f22153j;

    /* JADX INFO: renamed from: k */
    public int f22154k;

    /* JADX INFO: renamed from: l */
    public static final boolean f22129l = Log.isLoggable("ExifInterface", 3);

    /* JADX INFO: renamed from: m */
    public static final List<Integer> f22130m = Arrays.asList(1, 6, 3, 8);

    /* JADX INFO: renamed from: n */
    public static final List<Integer> f22131n = Arrays.asList(2, 7, 4, 5);

    /* JADX INFO: renamed from: o */
    public static final int[] f22132o = {8, 8, 8};

    /* JADX INFO: renamed from: p */
    public static final int[] f22133p = {8};

    /* JADX INFO: renamed from: q */
    public static final byte[] f22134q = {-1, -40, -1};

    /* JADX INFO: renamed from: r */
    public static final byte[] f22135r = {102, 116, 121, 112};

    /* JADX INFO: renamed from: s */
    public static final byte[] f22136s = {109, 105, 102, 49};

    /* JADX INFO: renamed from: t */
    public static final byte[] f22137t = {104, 101, 105, 99};

    /* JADX INFO: renamed from: u */
    public static final byte[] f22138u = {79, 76, 89, 77, 80, 0};

    /* JADX INFO: renamed from: v */
    public static final byte[] f22139v = {79, 76, 89, 77, 80, 85, 83, 0, 73, 73};

    /* JADX INFO: renamed from: w */
    public static final byte[] f22140w = {-119, 80, 78, 71, 13, 10, 26, 10};

    /* JADX INFO: renamed from: x */
    public static final byte[] f22141x = {101, 88, 73, 102};

    /* JADX INFO: renamed from: y */
    public static final byte[] f22142y = {73, 72, 68, 82};

    /* JADX INFO: renamed from: z */
    public static final byte[] f22143z = {73, 69, 78, 68};

    /* JADX INFO: renamed from: A */
    public static final byte[] f22113A = {82, 73, 70, 70};

    /* JADX INFO: renamed from: B */
    public static final byte[] f22114B = {87, 69, 66, 80};

    /* JADX INFO: renamed from: C */
    public static final byte[] f22115C = {69, 88, 73, 70};

    /* JADX INFO: renamed from: U2.a$c */
    /* JADX INFO: compiled from: MusicApp */
    public static class c {

        /* JADX INFO: renamed from: a */
        public final int f22162a;

        /* JADX INFO: renamed from: b */
        public final int f22163b;

        /* JADX INFO: renamed from: c */
        public final long f22164c;

        /* JADX INFO: renamed from: d */
        public final byte[] f22165d;

        public c(byte[] bArr, int i10, int i11) {
            this(-1L, bArr, i10, i11);
        }

        /* JADX INFO: renamed from: a */
        public static c m8904a(long j10, ByteOrder byteOrder) {
            long[] jArr = {j10};
            ByteBuffer byteBufferWrap = ByteBuffer.wrap(new byte[C6582a.f22117E[4]]);
            byteBufferWrap.order(byteOrder);
            byteBufferWrap.putInt((int) jArr[0]);
            return new c(byteBufferWrap.array(), 4, 1);
        }

        /* JADX INFO: renamed from: b */
        public static c m8905b(e eVar, ByteOrder byteOrder) {
            ByteBuffer byteBufferWrap = ByteBuffer.wrap(new byte[C6582a.f22117E[5]]);
            byteBufferWrap.order(byteOrder);
            e eVar2 = new e[]{eVar}[0];
            byteBufferWrap.putInt((int) eVar2.f22170a);
            byteBufferWrap.putInt((int) eVar2.f22171b);
            return new c(byteBufferWrap.array(), 5, 1);
        }

        /* JADX INFO: renamed from: c */
        public static c m8906c(int i10, ByteOrder byteOrder) {
            ByteBuffer byteBufferWrap = ByteBuffer.wrap(new byte[C6582a.f22117E[3]]);
            byteBufferWrap.order(byteOrder);
            byteBufferWrap.putShort((short) new int[]{i10}[0]);
            return new c(byteBufferWrap.array(), 3, 1);
        }

        /* JADX INFO: renamed from: d */
        public final double m8907d(ByteOrder byteOrder) throws Throwable {
            Object objM8910g = m8910g(byteOrder);
            if (objM8910g == null) {
                throw new NumberFormatException("NULL can't be converted to a double value");
            }
            if (objM8910g instanceof String) {
                return Double.parseDouble((String) objM8910g);
            }
            if (objM8910g instanceof long[]) {
                long[] jArr = (long[]) objM8910g;
                if (jArr.length == 1) {
                    return jArr[0];
                }
                throw new NumberFormatException("There are more than one component");
            }
            if (objM8910g instanceof int[]) {
                int[] iArr = (int[]) objM8910g;
                if (iArr.length == 1) {
                    return iArr[0];
                }
                throw new NumberFormatException("There are more than one component");
            }
            if (objM8910g instanceof double[]) {
                double[] dArr = (double[]) objM8910g;
                if (dArr.length == 1) {
                    return dArr[0];
                }
                throw new NumberFormatException("There are more than one component");
            }
            if (!(objM8910g instanceof e[])) {
                throw new NumberFormatException("Couldn't find a double value");
            }
            e[] eVarArr = (e[]) objM8910g;
            if (eVarArr.length != 1) {
                throw new NumberFormatException("There are more than one component");
            }
            e eVar = eVarArr[0];
            return eVar.f22170a / eVar.f22171b;
        }

        /* JADX INFO: renamed from: e */
        public final int m8908e(ByteOrder byteOrder) throws Throwable {
            Object objM8910g = m8910g(byteOrder);
            if (objM8910g == null) {
                throw new NumberFormatException("NULL can't be converted to a integer value");
            }
            if (objM8910g instanceof String) {
                return Integer.parseInt((String) objM8910g);
            }
            if (objM8910g instanceof long[]) {
                long[] jArr = (long[]) objM8910g;
                if (jArr.length == 1) {
                    return (int) jArr[0];
                }
                throw new NumberFormatException("There are more than one component");
            }
            if (!(objM8910g instanceof int[])) {
                throw new NumberFormatException("Couldn't find a integer value");
            }
            int[] iArr = (int[]) objM8910g;
            if (iArr.length == 1) {
                return iArr[0];
            }
            throw new NumberFormatException("There are more than one component");
        }

        /* JADX INFO: renamed from: f */
        public final String m8909f(ByteOrder byteOrder) throws Throwable {
            Object objM8910g = m8910g(byteOrder);
            if (objM8910g == null) {
                return null;
            }
            if (objM8910g instanceof String) {
                return (String) objM8910g;
            }
            StringBuilder sb2 = new StringBuilder();
            int i10 = 0;
            if (objM8910g instanceof long[]) {
                long[] jArr = (long[]) objM8910g;
                while (i10 < jArr.length) {
                    sb2.append(jArr[i10]);
                    i10++;
                    if (i10 != jArr.length) {
                        sb2.append(",");
                    }
                }
                return sb2.toString();
            }
            if (objM8910g instanceof int[]) {
                int[] iArr = (int[]) objM8910g;
                while (i10 < iArr.length) {
                    sb2.append(iArr[i10]);
                    i10++;
                    if (i10 != iArr.length) {
                        sb2.append(",");
                    }
                }
                return sb2.toString();
            }
            if (objM8910g instanceof double[]) {
                double[] dArr = (double[]) objM8910g;
                while (i10 < dArr.length) {
                    sb2.append(dArr[i10]);
                    i10++;
                    if (i10 != dArr.length) {
                        sb2.append(",");
                    }
                }
                return sb2.toString();
            }
            if (!(objM8910g instanceof e[])) {
                return null;
            }
            e[] eVarArr = (e[]) objM8910g;
            while (i10 < eVarArr.length) {
                sb2.append(eVarArr[i10].f22170a);
                sb2.append('/');
                sb2.append(eVarArr[i10].f22171b);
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
        /* JADX INFO: renamed from: g */
        public final Serializable m8910g(ByteOrder byteOrder) throws Throwable {
            b bVar;
            byte b10;
            int length = 0;
            byte[] bArr = this.f22165d;
            b bVar2 = null;
            try {
                try {
                    bVar = new b(bArr);
                    try {
                        bVar.f22159c = byteOrder;
                        int i10 = this.f22162a;
                        int i11 = this.f22163b;
                        switch (i10) {
                            case 1:
                            case 6:
                                if (bArr.length != 1 || (b10 = bArr[0]) < 0 || b10 > 1) {
                                    String str = new String(bArr, C6582a.f22126N);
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
                                if (i11 >= C6582a.f22118F.length) {
                                    int i12 = 0;
                                    while (true) {
                                        byte[] bArr2 = C6582a.f22118F;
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
            sb2.append(C6582a.f22116D[this.f22162a]);
            sb2.append(", data length:");
            return C1592m.m2677b(this.f22165d.length, ")", sb2);
        }

        public c(long j10, byte[] bArr, int i10, int i11) {
            this.f22162a = i10;
            this.f22163b = i11;
            this.f22164c = j10;
            this.f22165d = bArr;
        }
    }

    /* JADX INFO: renamed from: U2.a$e */
    /* JADX INFO: compiled from: MusicApp */
    public static class e {

        /* JADX INFO: renamed from: a */
        public final long f22170a;

        /* JADX INFO: renamed from: b */
        public final long f22171b;

        public e(long j10, long j11) {
            if (j11 == 0) {
                this.f22170a = 0L;
                this.f22171b = 1L;
            } else {
                this.f22170a = j10;
                this.f22171b = j11;
            }
        }

        public final String toString() {
            return this.f22170a + "/" + this.f22171b;
        }
    }

    static {
        "VP8X".getBytes(Charset.defaultCharset());
        "VP8L".getBytes(Charset.defaultCharset());
        "VP8 ".getBytes(Charset.defaultCharset());
        "ANIM".getBytes(Charset.defaultCharset());
        "ANMF".getBytes(Charset.defaultCharset());
        f22116D = new String[]{"", "BYTE", "STRING", "USHORT", "ULONG", "URATIONAL", "SBYTE", "UNDEFINED", "SSHORT", "SLONG", "SRATIONAL", "SINGLE", "DOUBLE", "IFD"};
        f22117E = new int[]{0, 1, 1, 2, 4, 8, 1, 1, 2, 4, 8, 4, 8, 1};
        f22118F = new byte[]{65, 83, 67, 73, 73, 0, 0, 0};
        d[] dVarArr = {new d("NewSubfileType", C13449BR.isShowOffYourPlaylistMode, 4), new d("SubfileType", 255, 4), new d(256, 3, "ImageWidth", 4), new d(C13449BR.isSwipingActionSupported, 3, "ImageLength", 4), new d("BitsPerSample", C13449BR.isTableTopPosture, 3), new d("Compression", C13449BR.isTabletPortrait, 3), new d("PhotometricInterpretation", C13449BR.isTrackActionVisible, 3), new d("ImageDescription", C13449BR.likeEnabled, 2), new d("Make", C13449BR.likeState, 2), new d("Model", C13449BR.lineSpacing, 2), new d(C13449BR.lineText, 3, "StripOffsets", 4), new d("Orientation", C13449BR.lines, 3), new d("SamplesPerPixel", C13449BR.loading, 3), new d(C13449BR.lyrics, 3, "RowsPerStrip", 4), new d(C13449BR.lyricsButtonOnClickListener, 3, "StripByteCounts", 4), new d("XResolution", C13449BR.maskCornerRadiusBottom, 5), new d("YResolution", C13449BR.maskCornerRadiusTop, 5), new d("PlanarConfiguration", C13449BR.maskResource, 3), new d("ResolutionUnit", C13449BR.monthTextColor, 3), new d("TransferFunction", C13449BR.networkBadgeUrl, 3), new d("Software", C13449BR.notes, 2), new d("DateTime", C13449BR.nrPlayShareParticipants, 2), new d("Artist", 315, 2), new d("WhitePoint", 318, 5), new d("PrimaryChromaticities", 319, 5), new d("SubIFDPointer", 330, 4), new d("JPEGInterchangeFormat", CFTypes.kCFStringEncodingISOLatin1, 4), new d("JPEGInterchangeFormatLength", 514, 4), new d("YCbCrCoefficients", 529, 5), new d("YCbCrSubSampling", 530, 3), new d("YCbCrPositioning", 531, 3), new d("ReferenceBlackWhite", 532, 5), new d("Copyright", 33432, 2), new d("ExifIFDPointer", 34665, 4), new d("GPSInfoIFDPointer", 34853, 4), new d("SensorTopBorder", 4, 4), new d("SensorLeftBorder", 5, 4), new d("SensorBottomBorder", 6, 4), new d("SensorRightBorder", 7, 4), new d("ISO", 23, 3), new d("JpgFromRaw", 46, 7), new d("Xmp", 700, 1)};
        d[] dVarArr2 = {new d("ExposureTime", 33434, 5), new d("FNumber", 33437, 5), new d("ExposureProgram", 34850, 3), new d("SpectralSensitivity", 34852, 2), new d("PhotographicSensitivity", 34855, 3), new d("OECF", 34856, 7), new d("SensitivityType", 34864, 3), new d("StandardOutputSensitivity", 34865, 4), new d("RecommendedExposureIndex", 34866, 4), new d("ISOSpeed", 34867, 4), new d("ISOSpeedLatitudeyyy", 34868, 4), new d("ISOSpeedLatitudezzz", 34869, 4), new d("ExifVersion", 36864, 2), new d("DateTimeOriginal", 36867, 2), new d("DateTimeDigitized", 36868, 2), new d("OffsetTime", 36880, 2), new d("OffsetTimeOriginal", 36881, 2), new d("OffsetTimeDigitized", 36882, 2), new d("ComponentsConfiguration", 37121, 7), new d("CompressedBitsPerPixel", 37122, 5), new d("ShutterSpeedValue", 37377, 10), new d("ApertureValue", 37378, 5), new d("BrightnessValue", 37379, 10), new d("ExposureBiasValue", 37380, 10), new d("MaxApertureValue", 37381, 5), new d("SubjectDistance", 37382, 5), new d("MeteringMode", 37383, 3), new d("LightSource", 37384, 3), new d("Flash", 37385, 3), new d("FocalLength", 37386, 5), new d("SubjectArea", 37396, 3), new d("MakerNote", 37500, 7), new d("UserComment", 37510, 7), new d("SubSecTime", 37520, 2), new d("SubSecTimeOriginal", 37521, 2), new d("SubSecTimeDigitized", 37522, 2), new d("FlashpixVersion", 40960, 7), new d("ColorSpace", 40961, 3), new d(40962, 3, "PixelXDimension", 4), new d(40963, 3, "PixelYDimension", 4), new d("RelatedSoundFile", 40964, 2), new d("InteroperabilityIFDPointer", 40965, 4), new d("FlashEnergy", 41483, 5), new d("SpatialFrequencyResponse", 41484, 7), new d("FocalPlaneXResolution", 41486, 5), new d("FocalPlaneYResolution", 41487, 5), new d("FocalPlaneResolutionUnit", 41488, 3), new d("SubjectLocation", 41492, 3), new d("ExposureIndex", 41493, 5), new d("SensingMethod", 41495, 3), new d("FileSource", 41728, 7), new d("SceneType", 41729, 7), new d("CFAPattern", 41730, 7), new d("CustomRendered", 41985, 3), new d("ExposureMode", 41986, 3), new d("WhiteBalance", 41987, 3), new d("DigitalZoomRatio", 41988, 5), new d("FocalLengthIn35mmFilm", 41989, 3), new d("SceneCaptureType", 41990, 3), new d("GainControl", 41991, 3), new d("Contrast", 41992, 3), new d("Saturation", 41993, 3), new d("Sharpness", 41994, 3), new d("DeviceSettingDescription", 41995, 7), new d("SubjectDistanceRange", 41996, 3), new d("ImageUniqueID", 42016, 2), new d("CameraOwnerName", 42032, 2), new d("BodySerialNumber", 42033, 2), new d("LensSpecification", 42034, 5), new d("LensMake", 42035, 2), new d("LensModel", 42036, 2), new d("Gamma", 42240, 5), new d("DNGVersion", 50706, 1), new d(50720, 3, "DefaultCropSize", 4)};
        d[] dVarArr3 = {new d("GPSVersionID", 0, 1), new d("GPSLatitudeRef", 1, 2), new d(2, 5, "GPSLatitude", 10), new d("GPSLongitudeRef", 3, 2), new d(4, 5, "GPSLongitude", 10), new d("GPSAltitudeRef", 5, 1), new d("GPSAltitude", 6, 5), new d("GPSTimeStamp", 7, 5), new d("GPSSatellites", 8, 2), new d("GPSStatus", 9, 2), new d("GPSMeasureMode", 10, 2), new d("GPSDOP", 11, 5), new d("GPSSpeedRef", 12, 2), new d("GPSSpeed", 13, 5), new d("GPSTrackRef", 14, 2), new d("GPSTrack", 15, 5), new d("GPSImgDirectionRef", 16, 2), new d("GPSImgDirection", 17, 5), new d("GPSMapDatum", 18, 2), new d("GPSDestLatitudeRef", 19, 2), new d("GPSDestLatitude", 20, 5), new d("GPSDestLongitudeRef", 21, 2), new d("GPSDestLongitude", 22, 5), new d("GPSDestBearingRef", 23, 2), new d("GPSDestBearing", 24, 5), new d("GPSDestDistanceRef", 25, 2), new d("GPSDestDistance", 26, 5), new d("GPSProcessingMethod", 27, 7), new d("GPSAreaInformation", 28, 7), new d("GPSDateStamp", 29, 2), new d("GPSDifferential", 30, 3), new d("GPSHPositioningError", 31, 5)};
        d[] dVarArr4 = {new d("InteroperabilityIndex", 1, 2)};
        d[] dVarArr5 = {new d("NewSubfileType", C13449BR.isShowOffYourPlaylistMode, 4), new d("SubfileType", 255, 4), new d(256, 3, "ThumbnailImageWidth", 4), new d(C13449BR.isSwipingActionSupported, 3, "ThumbnailImageLength", 4), new d("BitsPerSample", C13449BR.isTableTopPosture, 3), new d("Compression", C13449BR.isTabletPortrait, 3), new d("PhotometricInterpretation", C13449BR.isTrackActionVisible, 3), new d("ImageDescription", C13449BR.likeEnabled, 2), new d("Make", C13449BR.likeState, 2), new d("Model", C13449BR.lineSpacing, 2), new d(C13449BR.lineText, 3, "StripOffsets", 4), new d("ThumbnailOrientation", C13449BR.lines, 3), new d("SamplesPerPixel", C13449BR.loading, 3), new d(C13449BR.lyrics, 3, "RowsPerStrip", 4), new d(C13449BR.lyricsButtonOnClickListener, 3, "StripByteCounts", 4), new d("XResolution", C13449BR.maskCornerRadiusBottom, 5), new d("YResolution", C13449BR.maskCornerRadiusTop, 5), new d("PlanarConfiguration", C13449BR.maskResource, 3), new d("ResolutionUnit", C13449BR.monthTextColor, 3), new d("TransferFunction", C13449BR.networkBadgeUrl, 3), new d("Software", C13449BR.notes, 2), new d("DateTime", C13449BR.nrPlayShareParticipants, 2), new d("Artist", 315, 2), new d("WhitePoint", 318, 5), new d("PrimaryChromaticities", 319, 5), new d("SubIFDPointer", 330, 4), new d("JPEGInterchangeFormat", CFTypes.kCFStringEncodingISOLatin1, 4), new d("JPEGInterchangeFormatLength", 514, 4), new d("YCbCrCoefficients", 529, 5), new d("YCbCrSubSampling", 530, 3), new d("YCbCrPositioning", 531, 3), new d("ReferenceBlackWhite", 532, 5), new d("Copyright", 33432, 2), new d("ExifIFDPointer", 34665, 4), new d("GPSInfoIFDPointer", 34853, 4), new d("DNGVersion", 50706, 1), new d(50720, 3, "DefaultCropSize", 4)};
        f22119G = new d("StripOffsets", C13449BR.lineText, 3);
        f22120H = new d[][]{dVarArr, dVarArr2, dVarArr3, dVarArr4, dVarArr5, dVarArr, new d[]{new d("ThumbnailImage", 256, 7), new d("CameraSettingsIFDPointer", 8224, 4), new d("ImageProcessingIFDPointer", 8256, 4)}, new d[]{new d("PreviewImageStart", C13449BR.isSwipingActionSupported, 4), new d("PreviewImageLength", C13449BR.isTableTopPosture, 4)}, new d[]{new d("AspectFrame", 4371, 3)}, new d[]{new d("ColorSpace", 55, 3)}};
        f22121I = new d[]{new d("SubIFDPointer", 330, 4), new d("ExifIFDPointer", 34665, 4), new d("GPSInfoIFDPointer", 34853, 4), new d("InteroperabilityIFDPointer", 40965, 4), new d("CameraSettingsIFDPointer", 8224, 1), new d("ImageProcessingIFDPointer", 8256, 1)};
        f22122J = new HashMap[10];
        f22123K = new HashMap[10];
        f22124L = new HashSet<>(Arrays.asList("FNumber", "DigitalZoomRatio", "ExposureTime", "SubjectDistance", "GPSTimeStamp"));
        f22125M = new HashMap<>();
        Charset charsetForName = Charset.forName(C16311C.ASCII_NAME);
        f22126N = charsetForName;
        f22127O = "Exif\u0000\u0000".getBytes(charsetForName);
        f22128P = "http://ns.adobe.com/xap/1.0/\u0000".getBytes(charsetForName);
        Locale locale = Locale.US;
        new SimpleDateFormat("yyyy:MM:dd HH:mm:ss", locale).setTimeZone(TimeZone.getTimeZone("UTC"));
        new SimpleDateFormat("yyyy-MM-dd HH:mm:ss", locale).setTimeZone(TimeZone.getTimeZone("UTC"));
        int i10 = 0;
        while (true) {
            d[][] dVarArr6 = f22120H;
            if (i10 >= dVarArr6.length) {
                HashMap<Integer, Integer> map = f22125M;
                d[] dVarArr7 = f22121I;
                map.put(Integer.valueOf(dVarArr7[0].f22166a), 5);
                map.put(Integer.valueOf(dVarArr7[1].f22166a), 1);
                map.put(Integer.valueOf(dVarArr7[2].f22166a), 2);
                map.put(Integer.valueOf(dVarArr7[3].f22166a), 3);
                map.put(Integer.valueOf(dVarArr7[4].f22166a), 7);
                map.put(Integer.valueOf(dVarArr7[5].f22166a), 8);
                Pattern.compile(".*[1-9].*");
                Pattern.compile("^(\\d{2}):(\\d{2}):(\\d{2})$");
                Pattern.compile("^(\\d{4}):(\\d{2}):(\\d{2})\\s(\\d{2}):(\\d{2}):(\\d{2})$");
                Pattern.compile("^(\\d{4})-(\\d{2})-(\\d{2})\\s(\\d{2}):(\\d{2}):(\\d{2})$");
                return;
            }
            f22122J[i10] = new HashMap<>();
            f22123K[i10] = new HashMap<>();
            for (d dVar : dVarArr6[i10]) {
                f22122J[i10].put(Integer.valueOf(dVar.f22166a), dVar);
                f22123K[i10].put(dVar.f22167b, dVar);
            }
            i10++;
        }
    }

    public C6582a(InputStream inputStream) throws Throwable {
        d[][] dVarArr = f22120H;
        this.f22147d = new HashMap[dVarArr.length];
        this.f22148e = new HashSet(dVarArr.length);
        this.f22149f = ByteOrder.BIG_ENDIAN;
        if (inputStream == null) {
            throw new NullPointerException("inputStream cannot be null");
        }
        if (inputStream instanceof AssetManager.AssetInputStream) {
            this.f22145b = (AssetManager.AssetInputStream) inputStream;
            this.f22144a = null;
        } else if (inputStream instanceof FileInputStream) {
            FileInputStream fileInputStream = (FileInputStream) inputStream;
            try {
                C6583b.a.m8915c(fileInputStream.getFD(), 0L, OsConstants.SEEK_CUR);
                this.f22145b = null;
                this.f22144a = fileInputStream.getFD();
            } catch (Exception unused) {
                this.f22145b = null;
                this.f22144a = null;
            }
        } else {
            this.f22145b = null;
            this.f22144a = null;
        }
        boolean z10 = f22129l;
        for (int i10 = 0; i10 < dVarArr.length; i10++) {
            try {
                this.f22147d[i10] = new HashMap<>();
            } catch (IOException | UnsupportedOperationException unused2) {
                m8879a();
                if (!z10) {
                    return;
                }
            } catch (Throwable th2) {
                m8879a();
                if (z10) {
                    m8895q();
                }
                throw th2;
            }
        }
        BufferedInputStream bufferedInputStream = new BufferedInputStream(inputStream, 5000);
        int iM8885g = m8885g(bufferedInputStream);
        this.f22146c = iM8885g;
        if (iM8885g == 4 || iM8885g == 9 || iM8885g == 13 || iM8885g == 14) {
            b bVar = new b(bufferedInputStream);
            int i11 = this.f22146c;
            if (i11 == 4) {
                m8884f(bVar, 0, 0);
            } else if (i11 == 13) {
                m8887i(bVar);
            } else if (i11 == 9) {
                m8888j(bVar);
            } else if (i11 == 14) {
                m8891m(bVar);
            }
        } else {
            f fVar = new f(bufferedInputStream);
            int i12 = this.f22146c;
            if (i12 == 12) {
                m8883e(fVar);
            } else if (i12 == 7) {
                m8886h(fVar);
            } else if (i12 == 10) {
                m8890l(fVar);
            } else {
                m8889k(fVar);
            }
            fVar.m8911b(this.f22151h);
            m8899v(fVar);
        }
        m8879a();
        if (!z10) {
            return;
        }
        m8895q();
    }

    /* JADX INFO: renamed from: r */
    public static ByteOrder m8878r(b bVar) throws IOException {
        short s10 = bVar.readShort();
        if (s10 == 18761) {
            return ByteOrder.LITTLE_ENDIAN;
        }
        if (s10 == 19789) {
            return ByteOrder.BIG_ENDIAN;
        }
        throw new IOException("Invalid byte order: " + Integer.toHexString(s10));
    }

    /* JADX INFO: renamed from: a */
    public final void m8879a() {
        String strM8880b = m8880b("DateTimeOriginal");
        HashMap<String, c>[] mapArr = this.f22147d;
        if (strM8880b != null && m8880b("DateTime") == null) {
            HashMap<String, c> map = mapArr[0];
            byte[] bytes = strM8880b.concat("\u0000").getBytes(f22126N);
            map.put("DateTime", new c(bytes, 2, bytes.length));
        }
        if (m8880b("ImageWidth") == null) {
            mapArr[0].put("ImageWidth", c.m8904a(0L, this.f22149f));
        }
        if (m8880b("ImageLength") == null) {
            mapArr[0].put("ImageLength", c.m8904a(0L, this.f22149f));
        }
        if (m8880b("Orientation") == null) {
            mapArr[0].put("Orientation", c.m8904a(0L, this.f22149f));
        }
        if (m8880b("LightSource") == null) {
            mapArr[1].put("LightSource", c.m8904a(0L, this.f22149f));
        }
    }

    /* JADX INFO: renamed from: b */
    public final String m8880b(String str) {
        c cVarM8882d = m8882d(str);
        if (cVarM8882d != null) {
            if (!f22124L.contains(str)) {
                return cVarM8882d.m8909f(this.f22149f);
            }
            if (str.equals("GPSTimeStamp")) {
                int i10 = cVarM8882d.f22162a;
                if (i10 == 5 || i10 == 10) {
                    e[] eVarArr = (e[]) cVarM8882d.m8910g(this.f22149f);
                    if (eVarArr == null || eVarArr.length != 3) {
                        Arrays.toString(eVarArr);
                        return null;
                    }
                    e eVar = eVarArr[0];
                    Integer numValueOf = Integer.valueOf((int) (eVar.f22170a / eVar.f22171b));
                    e eVar2 = eVarArr[1];
                    Integer numValueOf2 = Integer.valueOf((int) (eVar2.f22170a / eVar2.f22171b));
                    e eVar3 = eVarArr[2];
                    return String.format("%02d:%02d:%02d", numValueOf, numValueOf2, Integer.valueOf((int) (eVar3.f22170a / eVar3.f22171b)));
                }
            } else {
                try {
                    return Double.toString(cVarM8882d.m8907d(this.f22149f));
                } catch (NumberFormatException unused) {
                }
            }
        }
        return null;
    }

    /* JADX INFO: renamed from: c */
    public final int m8881c() {
        c cVarM8882d = m8882d("Orientation");
        if (cVarM8882d == null) {
            return 1;
        }
        try {
            return cVarM8882d.m8908e(this.f22149f);
        } catch (NumberFormatException unused) {
            return 1;
        }
    }

    /* JADX INFO: renamed from: d */
    public final c m8882d(String str) {
        if ("ISOSpeedRatings".equals(str)) {
            str = "PhotographicSensitivity";
        }
        for (int i10 = 0; i10 < f22120H.length; i10++) {
            c cVar = this.f22147d[i10].get(str);
            if (cVar != null) {
                return cVar;
            }
        }
        return null;
    }

    /* JADX INFO: renamed from: e */
    public final void m8883e(f fVar) throws IOException {
        String strExtractMetadata;
        String strExtractMetadata2;
        String strExtractMetadata3;
        int i10;
        MediaMetadataRetriever mediaMetadataRetriever = new MediaMetadataRetriever();
        try {
            try {
                C6583b.b.m8916a(mediaMetadataRetriever, new a(fVar));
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
                HashMap<String, c>[] mapArr = this.f22147d;
                if (strExtractMetadata != null) {
                    mapArr[0].put("ImageWidth", c.m8906c(Integer.parseInt(strExtractMetadata), this.f22149f));
                }
                if (strExtractMetadata2 != null) {
                    mapArr[0].put("ImageLength", c.m8906c(Integer.parseInt(strExtractMetadata2), this.f22149f));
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
                    mapArr[0].put("Orientation", c.m8906c(i10, this.f22149f));
                }
                if (strExtractMetadata4 != null && strExtractMetadata5 != null) {
                    int i12 = Integer.parseInt(strExtractMetadata4);
                    int i13 = Integer.parseInt(strExtractMetadata5);
                    if (i13 <= 6) {
                        throw new IOException("Invalid exif length");
                    }
                    fVar.m8911b(i12);
                    byte[] bArr = new byte[6];
                    fVar.readFully(bArr);
                    int i14 = i12 + 6;
                    int i15 = i13 - 6;
                    if (!Arrays.equals(bArr, f22127O)) {
                        throw new IOException("Invalid identifier");
                    }
                    byte[] bArr2 = new byte[i15];
                    fVar.readFully(bArr2);
                    this.f22151h = i14;
                    m8896s(0, bArr2);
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
    /* JADX INFO: renamed from: f */
    public final void m8884f(p421U2.C6582a.b r23, int r24, int r25) throws java.lang.Throwable {
        /*
            Method dump skipped, instruction units count: 462
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: p421U2.C6582a.m8884f(U2.a$b, int, int):void");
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
    /* JADX INFO: renamed from: g */
    public final int m8885g(BufferedInputStream bufferedInputStream) throws Throwable {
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
            byte[] bArr5 = f22134q;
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
                                            if (Arrays.equals(bArr6, f22135r)) {
                                                if (j11 == 1) {
                                                    j11 = bVar.readLong();
                                                    j10 = 16;
                                                    if (j11 < 16) {
                                                    }
                                                    bVar2 = new b(bArr4);
                                                    ByteOrder byteOrderM8878r = m8878r(bVar2);
                                                    this.f22149f = byteOrderM8878r;
                                                    bVar2.f22159c = byteOrderM8878r;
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
                                                            ByteOrder byteOrderM8878r2 = m8878r(bVar3);
                                                            this.f22149f = byteOrderM8878r2;
                                                            bVar3.f22159c = byteOrderM8878r2;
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
                                                        bArr = f22140w;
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
                                                        bArr2 = f22113A;
                                                        if (i15 < bArr2.length) {
                                                            i16 = i10;
                                                            while (true) {
                                                                bArr3 = f22114B;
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
                                                                    if (Arrays.equals(bArr7, f22136s)) {
                                                                        z10 = true;
                                                                    } else if (Arrays.equals(bArr7, f22137t)) {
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
                                                        ByteOrder byteOrderM8878r3 = m8878r(bVar2);
                                                        this.f22149f = byteOrderM8878r3;
                                                        bVar2.f22159c = byteOrderM8878r3;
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
                                                        ByteOrder byteOrderM8878r4 = m8878r(bVar3);
                                                        this.f22149f = byteOrderM8878r4;
                                                        bVar3.f22159c = byteOrderM8878r4;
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
                                                            bArr = f22140w;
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
                                                            bArr2 = f22113A;
                                                            if (i15 < bArr2.length) {
                                                                i16 = i10;
                                                                while (true) {
                                                                    bArr3 = f22114B;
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
                                                ByteOrder byteOrderM8878r5 = m8878r(bVar2);
                                                this.f22149f = byteOrderM8878r5;
                                                bVar2.f22159c = byteOrderM8878r5;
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
                                                ByteOrder byteOrderM8878r6 = m8878r(bVar3);
                                                this.f22149f = byteOrderM8878r6;
                                                bVar3.f22159c = byteOrderM8878r6;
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
                                                    bArr = f22140w;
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
                                                    bArr2 = f22113A;
                                                    if (i15 < bArr2.length) {
                                                        i16 = i10;
                                                        while (true) {
                                                            bArr3 = f22114B;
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
                                ByteOrder byteOrderM8878r7 = m8878r(bVar2);
                                this.f22149f = byteOrderM8878r7;
                                bVar2.f22159c = byteOrderM8878r7;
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
                        ByteOrder byteOrderM8878r8 = m8878r(bVar3);
                        this.f22149f = byteOrderM8878r8;
                        bVar3.f22159c = byteOrderM8878r8;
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
                            bArr = f22140w;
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
                            bArr2 = f22113A;
                            if (i15 < bArr2.length) {
                                i16 = i10;
                                while (true) {
                                    bArr3 = f22114B;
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

    /* JADX INFO: renamed from: h */
    public final void m8886h(f fVar) throws Throwable {
        int i10;
        int i11;
        m8889k(fVar);
        HashMap<String, c>[] mapArr = this.f22147d;
        c cVar = mapArr[1].get("MakerNote");
        if (cVar != null) {
            f fVar2 = new f(cVar.f22165d);
            fVar2.f22159c = this.f22149f;
            byte[] bArr = f22138u;
            byte[] bArr2 = new byte[bArr.length];
            fVar2.readFully(bArr2);
            fVar2.m8911b(0L);
            byte[] bArr3 = f22139v;
            byte[] bArr4 = new byte[bArr3.length];
            fVar2.readFully(bArr4);
            if (Arrays.equals(bArr2, bArr)) {
                fVar2.m8911b(8L);
            } else if (Arrays.equals(bArr4, bArr3)) {
                fVar2.m8911b(12L);
            }
            m8897t(fVar2, 6);
            c cVar2 = mapArr[7].get("PreviewImageStart");
            c cVar3 = mapArr[7].get("PreviewImageLength");
            if (cVar2 != null && cVar3 != null) {
                mapArr[5].put("JPEGInterchangeFormat", cVar2);
                mapArr[5].put("JPEGInterchangeFormatLength", cVar3);
            }
            c cVar4 = mapArr[8].get("AspectFrame");
            if (cVar4 != null) {
                int[] iArr = (int[]) cVar4.m8910g(this.f22149f);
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
                c cVarM8906c = c.m8906c(i14, this.f22149f);
                c cVarM8906c2 = c.m8906c(i15, this.f22149f);
                mapArr[0].put("ImageWidth", cVarM8906c);
                mapArr[0].put("ImageLength", cVarM8906c2);
            }
        }
    }

    /* JADX INFO: renamed from: i */
    public final void m8887i(b bVar) throws Throwable {
        if (f22129l) {
            Objects.toString(bVar);
        }
        bVar.f22159c = ByteOrder.BIG_ENDIAN;
        byte[] bArr = f22140w;
        bVar.m8903a(bArr.length);
        int length = bArr.length;
        while (true) {
            try {
                int i10 = bVar.readInt();
                byte[] bArr2 = new byte[4];
                bVar.readFully(bArr2);
                int i11 = length + 8;
                if (i11 == 16 && !Arrays.equals(bArr2, f22142y)) {
                    throw new IOException("Encountered invalid PNG file--IHDR chunk should appearas the first chunk");
                }
                if (Arrays.equals(bArr2, f22143z)) {
                    return;
                }
                if (Arrays.equals(bArr2, f22141x)) {
                    byte[] bArr3 = new byte[i10];
                    bVar.readFully(bArr3);
                    int i12 = bVar.readInt();
                    CRC32 crc32 = new CRC32();
                    crc32.update(bArr2);
                    crc32.update(bArr3);
                    if (((int) crc32.getValue()) == i12) {
                        this.f22151h = i11;
                        m8896s(0, bArr3);
                        m8902y();
                        m8899v(new b(bArr3));
                        return;
                    }
                    throw new IOException("Encountered invalid CRC value for PNG-EXIF chunk.\n recorded CRC value: " + i12 + ", calculated CRC value: " + crc32.getValue());
                }
                int i13 = i10 + 4;
                bVar.m8903a(i13);
                length = i11 + i13;
            } catch (EOFException unused) {
                throw new IOException("Encountered corrupt PNG file.");
            }
        }
    }

    /* JADX INFO: renamed from: j */
    public final void m8888j(b bVar) throws Throwable {
        if (f22129l) {
            Objects.toString(bVar);
        }
        bVar.m8903a(84);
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
        bVar.m8903a(i10 - bVar.f22158b);
        bVar.readFully(bArr4);
        m8884f(new b(bArr4), i10, 5);
        bVar.m8903a(i12 - bVar.f22158b);
        bVar.f22159c = ByteOrder.BIG_ENDIAN;
        int i13 = bVar.readInt();
        for (int i14 = 0; i14 < i13; i14++) {
            int unsignedShort = bVar.readUnsignedShort();
            int unsignedShort2 = bVar.readUnsignedShort();
            if (unsignedShort == f22119G.f22166a) {
                short s10 = bVar.readShort();
                short s11 = bVar.readShort();
                c cVarM8906c = c.m8906c(s10, this.f22149f);
                c cVarM8906c2 = c.m8906c(s11, this.f22149f);
                HashMap<String, c>[] mapArr = this.f22147d;
                mapArr[0].put("ImageLength", cVarM8906c);
                mapArr[0].put("ImageWidth", cVarM8906c2);
                return;
            }
            bVar.m8903a(unsignedShort2);
        }
    }

    /* JADX INFO: renamed from: k */
    public final void m8889k(f fVar) throws Throwable {
        m8894p(fVar);
        m8897t(fVar, 0);
        m8901x(fVar, 0);
        m8901x(fVar, 5);
        m8901x(fVar, 4);
        m8902y();
        if (this.f22146c == 8) {
            HashMap<String, c>[] mapArr = this.f22147d;
            c cVar = mapArr[1].get("MakerNote");
            if (cVar != null) {
                f fVar2 = new f(cVar.f22165d);
                fVar2.f22159c = this.f22149f;
                fVar2.m8903a(6);
                m8897t(fVar2, 9);
                c cVar2 = mapArr[9].get("ColorSpace");
                if (cVar2 != null) {
                    mapArr[1].put("ColorSpace", cVar2);
                }
            }
        }
    }

    /* JADX INFO: renamed from: l */
    public final void m8890l(f fVar) throws Throwable {
        if (f22129l) {
            Objects.toString(fVar);
        }
        m8889k(fVar);
        HashMap<String, c>[] mapArr = this.f22147d;
        c cVar = mapArr[0].get("JpgFromRaw");
        if (cVar != null) {
            m8884f(new b(cVar.f22165d), (int) cVar.f22164c, 5);
        }
        c cVar2 = mapArr[0].get("ISO");
        c cVar3 = mapArr[1].get("PhotographicSensitivity");
        if (cVar2 == null || cVar3 != null) {
            return;
        }
        mapArr[1].put("PhotographicSensitivity", cVar2);
    }

    /* JADX INFO: renamed from: m */
    public final void m8891m(b bVar) throws Throwable {
        if (f22129l) {
            Objects.toString(bVar);
        }
        bVar.f22159c = ByteOrder.LITTLE_ENDIAN;
        bVar.m8903a(f22113A.length);
        int i10 = bVar.readInt() + 8;
        byte[] bArr = f22114B;
        bVar.m8903a(bArr.length);
        int length = bArr.length + 8;
        while (true) {
            try {
                byte[] bArr2 = new byte[4];
                bVar.readFully(bArr2);
                int i11 = bVar.readInt();
                int i12 = length + 8;
                if (Arrays.equals(f22115C, bArr2)) {
                    byte[] bArr3 = new byte[i11];
                    bVar.readFully(bArr3);
                    this.f22151h = i12;
                    m8896s(0, bArr3);
                    m8899v(new b(bArr3));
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
                bVar.m8903a(i11);
            } catch (EOFException unused) {
                throw new IOException("Encountered corrupt WebP file.");
            }
        }
    }

    /* JADX INFO: renamed from: n */
    public final void m8892n(b bVar, HashMap map) throws Throwable {
        c cVar = (c) map.get("JPEGInterchangeFormat");
        c cVar2 = (c) map.get("JPEGInterchangeFormatLength");
        if (cVar == null || cVar2 == null) {
            return;
        }
        int iM8908e = cVar.m8908e(this.f22149f);
        int iM8908e2 = cVar2.m8908e(this.f22149f);
        if (this.f22146c == 7) {
            iM8908e += this.f22152i;
        }
        if (iM8908e <= 0 || iM8908e2 <= 0 || this.f22145b != null || this.f22144a != null) {
            return;
        }
        bVar.m8903a(iM8908e);
        bVar.readFully(new byte[iM8908e2]);
    }

    /* JADX INFO: renamed from: o */
    public final boolean m8893o(HashMap map) throws IOException {
        c cVar = (c) map.get("ImageLength");
        c cVar2 = (c) map.get("ImageWidth");
        if (cVar == null || cVar2 == null) {
            return false;
        }
        return cVar.m8908e(this.f22149f) <= 512 && cVar2.m8908e(this.f22149f) <= 512;
    }

    /* JADX INFO: renamed from: p */
    public final void m8894p(f fVar) throws IOException {
        ByteOrder byteOrderM8878r = m8878r(fVar);
        this.f22149f = byteOrderM8878r;
        fVar.f22159c = byteOrderM8878r;
        int unsignedShort = fVar.readUnsignedShort();
        int i10 = this.f22146c;
        if (i10 != 7 && i10 != 10 && unsignedShort != 42) {
            throw new IOException("Invalid start code: " + Integer.toHexString(unsignedShort));
        }
        int i11 = fVar.readInt();
        if (i11 < 8) {
            throw new IOException(C1357c.m2282a(i11, "Invalid first Ifd offset: "));
        }
        int i12 = i11 - 8;
        if (i12 > 0) {
            fVar.m8903a(i12);
        }
    }

    /* JADX INFO: renamed from: q */
    public final void m8895q() throws Throwable {
        int i10 = 0;
        while (true) {
            HashMap<String, c>[] mapArr = this.f22147d;
            if (i10 >= mapArr.length) {
                return;
            }
            mapArr[i10].size();
            for (Map.Entry<String, c> entry : mapArr[i10].entrySet()) {
                c value = entry.getValue();
                entry.getKey();
                value.toString();
                value.m8909f(this.f22149f);
            }
            i10++;
        }
    }

    /* JADX INFO: renamed from: s */
    public final void m8896s(int i10, byte[] bArr) throws IOException {
        f fVar = new f(bArr);
        m8894p(fVar);
        m8897t(fVar, i10);
    }

    /* JADX WARN: Code duplicated, block: B:106:0x01aa  */
    /* JADX WARN: Code duplicated, block: B:19:0x0077  */
    /* JADX WARN: Code duplicated, block: B:98:0x018c  */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX INFO: renamed from: t */
    public final void m8897t(f fVar, int i10) throws IOException {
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
        Integer numValueOf = Integer.valueOf(fVar.f22158b);
        HashSet hashSet3 = this.f22148e;
        hashSet3.add(numValueOf);
        short s10 = fVar.readShort();
        if (s10 <= 0) {
            return;
        }
        short s11 = 0;
        while (true) {
            mapArr = this.f22147d;
            z10 = f22129l;
            if (s11 >= s10) {
                break;
            }
            int unsignedShort2 = fVar.readUnsignedShort();
            int unsignedShort3 = fVar.readUnsignedShort();
            int i13 = fVar.readInt();
            short s12 = s11;
            long j12 = ((long) fVar.f22158b) + 4;
            d dVar = f22122J[i10].get(Integer.valueOf(unsignedShort2));
            if (z10) {
                String.format("ifdType: %d, tagNumber: %d, tagName: %s, dataFormat: %d, numberOfComponents: %d", Integer.valueOf(i10), Integer.valueOf(unsignedShort2), dVar != null ? dVar.f22167b : null, Integer.valueOf(unsignedShort3), Integer.valueOf(i13));
            }
            if (dVar != null && unsignedShort3 > 0) {
                int[] iArr = f22117E;
                if (unsignedShort3 < iArr.length) {
                    int i14 = dVar.f22168c;
                    if (i14 == 7 || unsignedShort3 == 7 || i14 == unsignedShort3 || (i11 = dVar.f22169d) == unsignedShort3 || (((i14 == 4 || i11 == 4) && unsignedShort3 == 3) || (((i14 == 9 || i11 == 9) && unsignedShort3 == 8) || ((i14 == 12 || i11 == 12) && unsignedShort3 == 11)))) {
                        if (unsignedShort3 == 7) {
                            unsignedShort3 = i14;
                        }
                        hashSet = hashSet3;
                        j10 = ((long) i13) * ((long) iArr[unsignedShort3]);
                        z11 = j10 >= 0 && j10 <= 2147483647L;
                    } else {
                        if (z10) {
                            String str = f22116D[unsignedShort3];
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
                    if (this.f22146c == 7) {
                        if ("MakerNote".equals(dVar.f22167b)) {
                            this.f22152i = i15;
                        } else if (i10 == 6 && "ThumbnailImage".equals(dVar.f22167b)) {
                            this.f22153j = i15;
                            this.f22154k = i13;
                            c cVarM8906c = c.m8906c(6, this.f22149f);
                            c cVarM8904a = c.m8904a(this.f22153j, this.f22149f);
                            c cVarM8904a2 = c.m8904a(this.f22154k, this.f22149f);
                            mapArr[4].put("Compression", cVarM8906c);
                            mapArr[4].put("JPEGInterchangeFormat", cVarM8904a);
                            mapArr[4].put("JPEGInterchangeFormatLength", cVarM8904a2);
                        }
                    }
                    fVar.m8911b(i15);
                } else {
                    z10 = z10;
                    i13 = i13;
                }
                Integer num = f22125M.get(Integer.valueOf(unsignedShort2));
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
                            String.format("Offset: %d, tagName: %s", Long.valueOf(j11), dVar.f22167b);
                        }
                        if (j11 > 0 || ((i12 = fVar.f22161e) != -1 && j11 >= i12)) {
                            hashSet2 = hashSet;
                        } else {
                            hashSet2 = hashSet;
                            if (!hashSet2.contains(Integer.valueOf((int) j11))) {
                                fVar.m8911b(j11);
                                m8897t(fVar, num.intValue());
                            }
                        }
                        fVar.m8911b(j12);
                    } else {
                        unsignedShort = fVar.readUnsignedShort();
                    }
                    j11 = unsignedShort;
                    if (z10) {
                        String.format("Offset: %d, tagName: %s", Long.valueOf(j11), dVar.f22167b);
                    }
                    if (j11 > 0) {
                        hashSet2 = hashSet;
                    } else {
                        hashSet2 = hashSet;
                    }
                    fVar.m8911b(j12);
                } else {
                    hashSet2 = hashSet;
                    int i16 = fVar.f22158b + this.f22151h;
                    byte[] bArr = new byte[(int) j10];
                    fVar.readFully(bArr);
                    c cVar = new c(i16, bArr, unsignedShort3, i13);
                    mapArr[i10].put(dVar.f22167b, cVar);
                    String str2 = dVar.f22167b;
                    if ("DNGVersion".equals(str2)) {
                        this.f22146c = 3;
                    }
                    if ((("Make".equals(str2) || "Model".equals(str2)) && cVar.m8909f(this.f22149f).contains("PENTAX")) || ("Compression".equals(str2) && cVar.m8908e(this.f22149f) == 65535)) {
                        this.f22146c = 8;
                    }
                    if (fVar.f22158b != j12) {
                        fVar.m8911b(j12);
                    }
                }
            } else {
                fVar.m8911b(j12);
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
        fVar.m8911b(j13);
        if (mapArr[4].isEmpty()) {
            m8897t(fVar, 4);
        } else if (mapArr[5].isEmpty()) {
            m8897t(fVar, 5);
        }
    }

    /* JADX INFO: renamed from: u */
    public final void m8898u(int i10, String str, String str2) {
        HashMap<String, c>[] mapArr = this.f22147d;
        if (mapArr[i10].isEmpty() || mapArr[i10].get(str) == null) {
            return;
        }
        HashMap<String, c> map = mapArr[i10];
        map.put(str2, map.get(str));
        mapArr[i10].remove(str);
    }

    /* JADX INFO: renamed from: v */
    public final void m8899v(b bVar) throws Throwable {
        c cVar;
        HashMap<String, c> map = this.f22147d[4];
        c cVar2 = map.get("Compression");
        if (cVar2 == null) {
            m8892n(bVar, map);
            return;
        }
        int iM8908e = cVar2.m8908e(this.f22149f);
        if (iM8908e != 1) {
            if (iM8908e == 6) {
                m8892n(bVar, map);
                return;
            } else if (iM8908e != 7) {
                return;
            }
        }
        c cVar3 = map.get("BitsPerSample");
        if (cVar3 != null) {
            int[] iArr = (int[]) cVar3.m8910g(this.f22149f);
            int[] iArr2 = f22132o;
            if (!Arrays.equals(iArr2, iArr)) {
                if (this.f22146c != 3 || (cVar = map.get("PhotometricInterpretation")) == null) {
                    return;
                }
                int iM8908e2 = cVar.m8908e(this.f22149f);
                if ((iM8908e2 != 1 || !Arrays.equals(iArr, f22133p)) && (iM8908e2 != 6 || !Arrays.equals(iArr, iArr2))) {
                    return;
                }
            }
            c cVar4 = map.get("StripOffsets");
            c cVar5 = map.get("StripByteCounts");
            if (cVar4 == null || cVar5 == null) {
                return;
            }
            long[] jArrM8912a = C6583b.m8912a(cVar4.m8910g(this.f22149f));
            long[] jArrM8912a2 = C6583b.m8912a(cVar5.m8910g(this.f22149f));
            if (jArrM8912a == null || jArrM8912a.length == 0 || jArrM8912a2 == null || jArrM8912a2.length == 0 || jArrM8912a.length != jArrM8912a2.length) {
                return;
            }
            long j10 = 0;
            for (long j11 : jArrM8912a2) {
                j10 += j11;
            }
            byte[] bArr = new byte[(int) j10];
            this.f22150g = true;
            int i10 = 0;
            int i11 = 0;
            for (int i12 = 0; i12 < jArrM8912a.length; i12++) {
                int i13 = (int) jArrM8912a[i12];
                int i14 = (int) jArrM8912a2[i12];
                if (i12 < jArrM8912a.length - 1 && i13 + i14 != jArrM8912a[i12 + 1]) {
                    this.f22150g = false;
                }
                int i15 = i13 - i10;
                if (i15 < 0) {
                    return;
                }
                try {
                    bVar.m8903a(i15);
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
            if (this.f22150g) {
                long j12 = jArrM8912a[0];
            }
        }
    }

    /* JADX INFO: renamed from: w */
    public final void m8900w(int i10, int i11) throws Throwable {
        HashMap<String, c>[] mapArr = this.f22147d;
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
        int iM8908e = cVar.m8908e(this.f22149f);
        int iM8908e2 = cVar2.m8908e(this.f22149f);
        int iM8908e3 = cVar3.m8908e(this.f22149f);
        int iM8908e4 = cVar4.m8908e(this.f22149f);
        if (iM8908e >= iM8908e3 || iM8908e2 >= iM8908e4) {
            return;
        }
        HashMap<String, c> map = mapArr[i10];
        mapArr[i10] = mapArr[i11];
        mapArr[i11] = map;
    }

    /* JADX INFO: renamed from: x */
    public final void m8901x(f fVar, int i10) throws Throwable {
        c cVarM8906c;
        c cVarM8906c2;
        HashMap<String, c>[] mapArr = this.f22147d;
        c cVar = mapArr[i10].get("DefaultCropSize");
        c cVar2 = mapArr[i10].get("SensorTopBorder");
        c cVar3 = mapArr[i10].get("SensorLeftBorder");
        c cVar4 = mapArr[i10].get("SensorBottomBorder");
        c cVar5 = mapArr[i10].get("SensorRightBorder");
        if (cVar != null) {
            if (cVar.f22162a == 5) {
                e[] eVarArr = (e[]) cVar.m8910g(this.f22149f);
                if (eVarArr == null || eVarArr.length != 2) {
                    Arrays.toString(eVarArr);
                    return;
                } else {
                    cVarM8906c = c.m8905b(eVarArr[0], this.f22149f);
                    cVarM8906c2 = c.m8905b(eVarArr[1], this.f22149f);
                }
            } else {
                int[] iArr = (int[]) cVar.m8910g(this.f22149f);
                if (iArr == null || iArr.length != 2) {
                    Arrays.toString(iArr);
                    return;
                } else {
                    cVarM8906c = c.m8906c(iArr[0], this.f22149f);
                    cVarM8906c2 = c.m8906c(iArr[1], this.f22149f);
                }
            }
            mapArr[i10].put("ImageWidth", cVarM8906c);
            mapArr[i10].put("ImageLength", cVarM8906c2);
            return;
        }
        if (cVar2 != null && cVar3 != null && cVar4 != null && cVar5 != null) {
            int iM8908e = cVar2.m8908e(this.f22149f);
            int iM8908e2 = cVar4.m8908e(this.f22149f);
            int iM8908e3 = cVar5.m8908e(this.f22149f);
            int iM8908e4 = cVar3.m8908e(this.f22149f);
            if (iM8908e2 <= iM8908e || iM8908e3 <= iM8908e4) {
                return;
            }
            c cVarM8906c3 = c.m8906c(iM8908e2 - iM8908e, this.f22149f);
            c cVarM8906c4 = c.m8906c(iM8908e3 - iM8908e4, this.f22149f);
            mapArr[i10].put("ImageLength", cVarM8906c3);
            mapArr[i10].put("ImageWidth", cVarM8906c4);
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
            int iM8908e5 = cVar8.m8908e(this.f22149f);
            int iM8908e6 = cVar8.m8908e(this.f22149f);
            fVar.m8911b(iM8908e5);
            byte[] bArr = new byte[iM8908e6];
            fVar.readFully(bArr);
            m8884f(new b(bArr), iM8908e5, i10);
        }
    }

    /* JADX INFO: renamed from: y */
    public final void m8902y() throws Throwable {
        m8900w(0, 5);
        m8900w(0, 4);
        m8900w(5, 4);
        HashMap<String, c>[] mapArr = this.f22147d;
        c cVar = mapArr[1].get("PixelXDimension");
        c cVar2 = mapArr[1].get("PixelYDimension");
        if (cVar != null && cVar2 != null) {
            mapArr[0].put("ImageWidth", cVar);
            mapArr[0].put("ImageLength", cVar2);
        }
        if (mapArr[4].isEmpty() && m8893o(mapArr[5])) {
            mapArr[4] = mapArr[5];
            mapArr[5] = new HashMap<>();
        }
        m8893o(mapArr[4]);
        m8898u(0, "ThumbnailOrientation", "Orientation");
        m8898u(0, "ThumbnailImageLength", "ImageLength");
        m8898u(0, "ThumbnailImageWidth", "ImageWidth");
        m8898u(5, "ThumbnailOrientation", "Orientation");
        m8898u(5, "ThumbnailImageLength", "ImageLength");
        m8898u(5, "ThumbnailImageWidth", "ImageWidth");
        m8898u(4, "Orientation", "ThumbnailOrientation");
        m8898u(4, "ImageLength", "ThumbnailImageLength");
        m8898u(4, "ImageWidth", "ThumbnailImageWidth");
    }

    /* JADX INFO: renamed from: U2.a$b */
    /* JADX INFO: compiled from: MusicApp */
    public static class b extends InputStream implements DataInput {

        /* JADX INFO: renamed from: a */
        public final DataInputStream f22157a;

        /* JADX INFO: renamed from: b */
        public int f22158b;

        /* JADX INFO: renamed from: c */
        public ByteOrder f22159c;

        /* JADX INFO: renamed from: d */
        public byte[] f22160d;

        /* JADX INFO: renamed from: e */
        public final int f22161e;

        public b(byte[] bArr) throws IOException {
            ByteArrayInputStream byteArrayInputStream = new ByteArrayInputStream(bArr);
            ByteOrder byteOrder = ByteOrder.BIG_ENDIAN;
            this(0, byteArrayInputStream);
            this.f22161e = bArr.length;
        }

        /* JADX INFO: renamed from: a */
        public final void m8903a(int i10) throws IOException {
            int i11 = 0;
            while (i11 < i10) {
                DataInputStream dataInputStream = this.f22157a;
                int i12 = i10 - i11;
                int iSkip = (int) dataInputStream.skip(i12);
                if (iSkip <= 0) {
                    if (this.f22160d == null) {
                        this.f22160d = new byte[C16311C.ROLE_FLAG_EASY_TO_READ];
                    }
                    iSkip = dataInputStream.read(this.f22160d, 0, Math.min(C16311C.ROLE_FLAG_EASY_TO_READ, i12));
                    if (iSkip == -1) {
                        throw new EOFException(C2519q.m4021d(i10, "Reached EOF while skipping ", " bytes."));
                    }
                }
                i11 += iSkip;
            }
            this.f22158b += i11;
        }

        @Override // java.io.InputStream
        public final int available() throws IOException {
            return this.f22157a.available();
        }

        @Override // java.io.InputStream
        public final void mark(int i10) {
            throw new UnsupportedOperationException("Mark is currently unsupported");
        }

        @Override // java.io.InputStream
        public final int read() throws IOException {
            this.f22158b++;
            return this.f22157a.read();
        }

        @Override // java.io.DataInput
        public final boolean readBoolean() throws IOException {
            this.f22158b++;
            return this.f22157a.readBoolean();
        }

        @Override // java.io.DataInput
        public final byte readByte() throws IOException {
            this.f22158b++;
            int i10 = this.f22157a.read();
            if (i10 >= 0) {
                return (byte) i10;
            }
            throw new EOFException();
        }

        @Override // java.io.DataInput
        public final char readChar() throws IOException {
            this.f22158b += 2;
            return this.f22157a.readChar();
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
            this.f22158b += i11;
            this.f22157a.readFully(bArr, i10, i11);
        }

        @Override // java.io.DataInput
        public final int readInt() throws IOException {
            this.f22158b += 4;
            DataInputStream dataInputStream = this.f22157a;
            int i10 = dataInputStream.read();
            int i11 = dataInputStream.read();
            int i12 = dataInputStream.read();
            int i13 = dataInputStream.read();
            if ((i10 | i11 | i12 | i13) < 0) {
                throw new EOFException();
            }
            ByteOrder byteOrder = this.f22159c;
            if (byteOrder == ByteOrder.LITTLE_ENDIAN) {
                return (i13 << 24) + (i12 << 16) + (i11 << 8) + i10;
            }
            if (byteOrder == ByteOrder.BIG_ENDIAN) {
                return (i10 << 24) + (i11 << 16) + (i12 << 8) + i13;
            }
            throw new IOException("Invalid byte order: " + this.f22159c);
        }

        @Override // java.io.DataInput
        public final String readLine() throws IOException {
            return null;
        }

        @Override // java.io.DataInput
        public final long readLong() throws IOException {
            this.f22158b += 8;
            DataInputStream dataInputStream = this.f22157a;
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
            ByteOrder byteOrder = this.f22159c;
            if (byteOrder == ByteOrder.LITTLE_ENDIAN) {
                return (((long) i17) << 56) + (((long) i16) << 48) + (((long) i15) << 40) + (((long) i14) << 32) + (((long) i13) << 24) + (((long) i12) << 16) + (((long) i11) << 8) + ((long) i10);
            }
            if (byteOrder == ByteOrder.BIG_ENDIAN) {
                return (((long) i10) << 56) + (((long) i11) << 48) + (((long) i12) << 40) + (((long) i13) << 32) + (((long) i14) << 24) + (((long) i15) << 16) + (((long) i16) << 8) + ((long) i17);
            }
            throw new IOException("Invalid byte order: " + this.f22159c);
        }

        @Override // java.io.DataInput
        public final short readShort() throws IOException {
            int i10;
            this.f22158b += 2;
            DataInputStream dataInputStream = this.f22157a;
            int i11 = dataInputStream.read();
            int i12 = dataInputStream.read();
            if ((i11 | i12) < 0) {
                throw new EOFException();
            }
            ByteOrder byteOrder = this.f22159c;
            if (byteOrder == ByteOrder.LITTLE_ENDIAN) {
                i10 = (i12 << 8) + i11;
            } else {
                if (byteOrder != ByteOrder.BIG_ENDIAN) {
                    throw new IOException("Invalid byte order: " + this.f22159c);
                }
                i10 = (i11 << 8) + i12;
            }
            return (short) i10;
        }

        @Override // java.io.DataInput
        public final String readUTF() throws IOException {
            this.f22158b += 2;
            return this.f22157a.readUTF();
        }

        @Override // java.io.DataInput
        public final int readUnsignedByte() throws IOException {
            this.f22158b++;
            return this.f22157a.readUnsignedByte();
        }

        @Override // java.io.DataInput
        public final int readUnsignedShort() throws IOException {
            this.f22158b += 2;
            DataInputStream dataInputStream = this.f22157a;
            int i10 = dataInputStream.read();
            int i11 = dataInputStream.read();
            if ((i10 | i11) < 0) {
                throw new EOFException();
            }
            ByteOrder byteOrder = this.f22159c;
            if (byteOrder == ByteOrder.LITTLE_ENDIAN) {
                return (i11 << 8) + i10;
            }
            if (byteOrder == ByteOrder.BIG_ENDIAN) {
                return (i10 << 8) + i11;
            }
            throw new IOException("Invalid byte order: " + this.f22159c);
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
            int i12 = this.f22157a.read(bArr, i10, i11);
            this.f22158b += i12;
            return i12;
        }

        @Override // java.io.DataInput
        public final void readFully(byte[] bArr) throws IOException {
            this.f22158b += bArr.length;
            this.f22157a.readFully(bArr);
        }

        public b(int i10, InputStream inputStream) throws IOException {
            ByteOrder byteOrder = ByteOrder.BIG_ENDIAN;
            DataInputStream dataInputStream = new DataInputStream(inputStream);
            this.f22157a = dataInputStream;
            dataInputStream.mark(0);
            this.f22158b = 0;
            this.f22159c = byteOrder;
            this.f22161e = inputStream instanceof b ? ((b) inputStream).f22161e : -1;
        }
    }

    /* JADX INFO: renamed from: U2.a$f */
    /* JADX INFO: compiled from: MusicApp */
    public static class f extends b {
        public f(byte[] bArr) throws IOException {
            super(bArr);
            this.f22157a.mark(com.google.android.exoplayer2.util.Log.LOG_LEVEL_OFF);
        }

        /* JADX INFO: renamed from: b */
        public final void m8911b(long j10) throws IOException {
            int i10 = this.f22158b;
            if (i10 > j10) {
                this.f22158b = 0;
                this.f22157a.reset();
            } else {
                j10 -= (long) i10;
            }
            m8903a((int) j10);
        }

        public f(InputStream inputStream) throws IOException {
            super(inputStream);
            if (inputStream.markSupported()) {
                this.f22157a.mark(com.google.android.exoplayer2.util.Log.LOG_LEVEL_OFF);
                return;
            }
            throw new IllegalArgumentException("Cannot create SeekableByteOrderedDataInputStream with stream that does not support mark/reset");
        }
    }

    /* JADX INFO: renamed from: U2.a$d */
    /* JADX INFO: compiled from: MusicApp */
    public static class d {

        /* JADX INFO: renamed from: a */
        public final int f22166a;

        /* JADX INFO: renamed from: b */
        public final String f22167b;

        /* JADX INFO: renamed from: c */
        public final int f22168c;

        /* JADX INFO: renamed from: d */
        public final int f22169d;

        public d(String str, int i10, int i11) {
            this.f22167b = str;
            this.f22166a = i10;
            this.f22168c = i11;
            this.f22169d = -1;
        }

        public d(int i10, int i11, String str, int i12) {
            this.f22167b = str;
            this.f22166a = i10;
            this.f22168c = i11;
            this.f22169d = i12;
        }
    }

    /* JADX INFO: renamed from: U2.a$a */
    /* JADX INFO: compiled from: MusicApp */
    public class a extends MediaDataSource {

        /* JADX INFO: renamed from: a */
        public long f22155a;

        /* JADX INFO: renamed from: b */
        public final /* synthetic */ f f22156b;

        public a(f fVar) {
            this.f22156b = fVar;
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
                long j11 = this.f22155a;
                f fVar = this.f22156b;
                if (j11 != j10) {
                    if (j11 >= 0 && j10 >= j11 + ((long) fVar.f22157a.available())) {
                        return -1;
                    }
                    fVar.m8911b(j10);
                    this.f22155a = j10;
                }
                if (i11 > fVar.f22157a.available()) {
                    i11 = fVar.f22157a.available();
                }
                int i12 = fVar.read(bArr, i10, i11);
                if (i12 >= 0) {
                    this.f22155a += (long) i12;
                    return i12;
                }
            } catch (IOException unused) {
            }
            this.f22155a = -1L;
            return -1;
        }

        @Override // java.io.Closeable, java.lang.AutoCloseable
        public final void close() throws IOException {
        }
    }
}
