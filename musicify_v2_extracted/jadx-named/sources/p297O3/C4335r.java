package p297O3;

import android.content.Context;
import android.graphics.Point;
import android.media.MediaCodecInfo;
import android.os.Build;
import android.util.Pair;
import android.util.Range;
import com.apple.android.mediaservices.javanative.common.CFTypes;
import com.apple.android.music.playback.C13449BR;
import com.google.android.exoplayer2.C16311C;
import com.google.android.exoplayer2.util.MimeTypes;
import java.util.HashMap;
import java.util.List;
import java.util.Objects;
import p000A.C0004e;
import p006A6.C0087m;
import p047C3.C0519d0;
import p047C3.C0534l;
import p047C3.C0550x;
import p069D3.C0779g;
import p069D3.C0781i;
import p150H.C1787a;
import p174I3.C2216f;
import p195J3.C2446B;
import p195J3.C2456G;
import p434Uf.AbstractC6765E;
import p434Uf.C6809l0;
import p987z3.C25700A;
import p987z3.C25733l;
import p987z3.C25739r;

/* JADX INFO: renamed from: O3.r */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final class C4335r {

    /* JADX INFO: renamed from: a */
    public final String f14672a;

    /* JADX INFO: renamed from: b */
    public final String f14673b;

    /* JADX INFO: renamed from: c */
    public final String f14674c;

    /* JADX INFO: renamed from: d */
    public final MediaCodecInfo.CodecCapabilities f14675d;

    /* JADX INFO: renamed from: e */
    public final boolean f14676e;

    /* JADX INFO: renamed from: f */
    public final boolean f14677f;

    /* JADX INFO: renamed from: g */
    public final boolean f14678g;

    /* JADX INFO: renamed from: h */
    public final boolean f14679h;

    /* JADX INFO: renamed from: i */
    public final boolean f14680i;

    /* JADX INFO: renamed from: j */
    public int f14681j;

    /* JADX INFO: renamed from: k */
    public int f14682k;

    /* JADX INFO: renamed from: l */
    public float f14683l;

    public C4335r(String str, String str2, String str3, MediaCodecInfo.CodecCapabilities codecCapabilities, boolean z10, boolean z11, boolean z12, boolean z13, boolean z14, boolean z15) {
        str.getClass();
        this.f14672a = str;
        this.f14673b = str2;
        this.f14674c = str3;
        this.f14675d = codecCapabilities;
        this.f14678g = z10;
        this.f14676e = z13;
        this.f14677f = z14;
        this.f14679h = z15;
        this.f14680i = C25700A.m32068m(str2);
        this.f14683l = -3.4028235E38f;
        this.f14681j = -1;
        this.f14682k = -1;
    }

    /* JADX INFO: renamed from: a */
    public static boolean m6598a(MediaCodecInfo.VideoCapabilities videoCapabilities, int i10, int i11, double d10) {
        int widthAlignment = videoCapabilities.getWidthAlignment();
        int heightAlignment = videoCapabilities.getHeightAlignment();
        Point point = new Point(C0519d0.m993g(i10, widthAlignment) * widthAlignment, C0519d0.m993g(i11, heightAlignment) * heightAlignment);
        int i12 = point.x;
        int i13 = point.y;
        if (d10 == -1.0d || d10 < 1.0d) {
            return videoCapabilities.isSizeSupported(i12, i13);
        }
        double dFloor = Math.floor(d10);
        if (!videoCapabilities.areSizeAndRateSupported(i12, i13, dFloor)) {
            return false;
        }
        Range<Double> achievableFrameRatesFor = videoCapabilities.getAchievableFrameRatesFor(i12, i13);
        return achievableFrameRatesFor == null || dFloor <= ((Double) achievableFrameRatesFor.getUpper()).doubleValue();
    }

    /* JADX WARN: Code duplicated, block: B:34:0x006f  */
    /* JADX INFO: renamed from: i */
    public static C4335r m6599i(String str, String str2, String str3, MediaCodecInfo.CodecCapabilities codecCapabilities, boolean z10, boolean z11, boolean z12, boolean z13) {
        boolean z14;
        boolean z15 = codecCapabilities != null && codecCapabilities.isFeatureSupported("adaptive-playback");
        if (codecCapabilities != null) {
            codecCapabilities.isFeatureSupported("tunneled-playback");
        }
        boolean z16 = z13 || (codecCapabilities != null && codecCapabilities.isFeatureSupported("secure-playback"));
        if (Build.VERSION.SDK_INT < 35 || codecCapabilities == null || !codecCapabilities.isFeatureSupported("detached-surface")) {
            z14 = false;
        } else {
            String str4 = Build.MANUFACTURER;
            if (str4.equals("Xiaomi") || str4.equals("OPPO") || str4.equals("realme") || str4.equals("motorola") || str4.equals("LENOVO")) {
                z14 = false;
            } else {
                z14 = true;
            }
        }
        return new C4335r(str, str2, str3, codecCapabilities, z10, z11, z12, z15, z16, z14);
    }

    /* JADX INFO: renamed from: b */
    public final C2216f m6600b(C25739r c25739r, C25739r c25739r2) {
        C25739r c25739r3;
        C25739r c25739r4;
        int i10;
        int i11 = !Objects.equals(c25739r.f88847o, c25739r2.f88847o) ? 8 : 0;
        if (this.f14680i) {
            if (c25739r.f88810A != c25739r2.f88810A) {
                i11 |= 1024;
            }
            int i12 = c25739r.f88855w;
            int i13 = c25739r.f88854v;
            int i14 = c25739r2.f88855w;
            int i15 = c25739r2.f88854v;
            boolean z10 = (i13 == i15 && i12 == i14) ? false : true;
            if (!this.f14676e && z10) {
                i11 |= 512;
            }
            C25733l c25733l = c25739r.f88814E;
            C25733l c25733l2 = c25739r2.f88814E;
            if (!Objects.equals(c25733l, c25733l2) && (!C25733l.m32141e(c25733l) || !C25733l.m32141e(c25733l2))) {
                i11 |= C16311C.ROLE_FLAG_ENHANCED_DIALOG_INTELLIGIBILITY;
            }
            if (Build.MODEL.startsWith("SM-T230") && "OMX.MARVELL.VIDEO.HW.CODA7542DECODER".equals(this.f14672a) && !c25739r.m32156b(c25739r2)) {
                i11 |= 2;
            }
            int i16 = c25739r.f88856x;
            if (i16 != -1 && (i10 = c25739r.f88857y) != -1 && i16 == c25739r2.f88856x && i10 == c25739r2.f88857y && z10) {
                i11 |= 2;
            }
            String str = c25739r2.f88847o;
            if (i11 == 0 && Objects.equals(str, MimeTypes.VIDEO_DOLBY_VISION)) {
                Pair<Integer, Integer> pairM1032b = C0534l.m1032b(c25739r);
                Pair<Integer, Integer> pairM1032b2 = C0534l.m1032b(c25739r2);
                if (pairM1032b == null || pairM1032b2 == null || !((Integer) pairM1032b.first).equals(pairM1032b2.first)) {
                    i11 |= 2;
                }
            }
            if (this.f14677f && Objects.equals(str, MimeTypes.VIDEO_H264) && i13 == i15 && i12 == i14) {
                Pair<Integer, Integer> pairM1032b3 = C0534l.m1032b(c25739r);
                Pair<Integer, Integer> pairM1032b4 = C0534l.m1032b(c25739r2);
                if (pairM1032b3 != null && pairM1032b4 != null && ((Integer) pairM1032b4.second).intValue() > ((Integer) pairM1032b3.second).intValue()) {
                    i11 |= 2;
                }
            }
            if (i11 == 0) {
                return new C2216f(this.f14672a, c25739r, c25739r2, c25739r.m32156b(c25739r2) ? 3 : 2, 0);
            }
            c25739r3 = c25739r;
            c25739r4 = c25739r2;
        } else {
            c25739r3 = c25739r;
            c25739r4 = c25739r2;
            if (c25739r3.f88816G != c25739r4.f88816G) {
                i11 |= 4096;
            }
            if (c25739r3.f88817H != c25739r4.f88817H) {
                i11 |= C16311C.ROLE_FLAG_EASY_TO_READ;
            }
            if (c25739r3.f88818I != c25739r4.f88818I) {
                i11 |= C16311C.ROLE_FLAG_HAS_CHAPTER_TRACK;
            }
            String str2 = this.f14673b;
            if (i11 == 0 && (str2.equals(MimeTypes.AUDIO_AAC) || str2.equals(MimeTypes.AUDIO_AC4))) {
                Pair<Integer, Integer> pairM1032b5 = C0534l.m1032b(c25739r3);
                Pair<Integer, Integer> pairM1032b6 = C0534l.m1032b(c25739r4);
                if (pairM1032b5 != null && pairM1032b6 != null) {
                    int iIntValue = ((Integer) pairM1032b5.first).intValue();
                    int iIntValue2 = ((Integer) pairM1032b6.first).intValue();
                    if (iIntValue == 42 && iIntValue2 == 42) {
                        return new C2216f(this.f14672a, c25739r3, c25739r4, 3, 0);
                    }
                    if (str2.equals(MimeTypes.AUDIO_AC4) && pairM1032b5.equals(pairM1032b6)) {
                        return new C2216f(this.f14672a, c25739r3, c25739r4, 3, 0);
                    }
                }
            }
            if (i11 == 0 && (str2.equals(MimeTypes.AUDIO_E_AC3_JOC) || str2.equals(MimeTypes.AUDIO_E_AC3))) {
                return new C2216f(this.f14672a, c25739r3, c25739r4, 3, 0);
            }
            if (!c25739r3.m32156b(c25739r4)) {
                i11 |= 32;
            }
            if (MimeTypes.AUDIO_OPUS.equals(str2)) {
                i11 |= 2;
            }
            if (i11 == 0) {
                return new C2216f(this.f14672a, c25739r3, c25739r4, 1, 0);
            }
        }
        return new C2216f(this.f14672a, c25739r3, c25739r4, 0, i11);
    }

    /* JADX WARN: Code duplicated, block: B:114:0x01e5  */
    /* JADX WARN: Code duplicated, block: B:40:0x00eb  */
    /* JADX INFO: renamed from: c */
    public final boolean m6601c(Context context, C25739r c25739r, boolean z10) {
        MediaCodecInfo.CodecProfileLevel[] codecProfileLevelArr;
        boolean z11;
        MediaCodecInfo.AudioCapabilities audioCapabilities;
        Pair<Integer, Integer> pair;
        String strM1031a;
        Pair<Integer, Integer> pairM1033c;
        Pair<Integer, Integer> pairM1032b = C0534l.m1032b(c25739r);
        String str = this.f14674c;
        String str2 = c25739r.f88847o;
        if (str2 != null && str2.equals("video/mv-hevc")) {
            String strM32069n = C25700A.m32069n(str);
            if (strM32069n.equals("video/mv-hevc")) {
                return true;
            }
            if (strM32069n.equals(MimeTypes.VIDEO_H265)) {
                HashMap<C4342y.a, List<C4335r>> map = C4342y.f14771a;
                List<byte[]> list = c25739r.f88850r;
                int i10 = 0;
                loop0: while (true) {
                    if (i10 >= list.size()) {
                        pair = null;
                        strM1031a = null;
                        break;
                    }
                    byte[] bArr = list.get(i10);
                    int length = bArr.length;
                    if (length > 3) {
                        boolean[] zArr = new boolean[3];
                        AbstractC6765E.b bVar = AbstractC6765E.f22962b;
                        AbstractC6765E.a aVar = new AbstractC6765E.a();
                        int i11 = 0;
                        while (i11 < bArr.length) {
                            int iM1411b = C0779g.m1411b(bArr, i11, bArr.length, zArr);
                            if (iM1411b != bArr.length) {
                                aVar.m9111c(Integer.valueOf(iM1411b));
                            }
                            i11 = iM1411b + 3;
                        }
                        C6809l0 c6809l0M9128g = aVar.m9128g();
                        for (int i12 = 0; i12 < c6809l0M9128g.f23114d; i12++) {
                            if (((Integer) c6809l0M9128g.get(i12)).intValue() + 3 < length) {
                                C0781i c0781i = new C0781i(bArr, ((Integer) c6809l0M9128g.get(i12)).intValue() + 3, length);
                                C0779g.b bVarM1415f = C0779g.m1415f(c0781i);
                                if (bVarM1415f.f2562a == 33 && bVarM1415f.f2563b == 0) {
                                    c0781i.m1433j(4);
                                    int iM1428e = c0781i.m1428e(3);
                                    c0781i.m1432i();
                                    pair = null;
                                    C0779g.c cVarM1416g = C0779g.m1416g(c0781i, true, iM1428e, null);
                                    strM1031a = C0534l.m1031a(cVarM1416g.f2565a, cVarM1416g.f2566b, cVarM1416g.f2567c, cVarM1416g.f2568d, cVarM1416g.f2569e, cVarM1416g.f2570f);
                                    break loop0;
                                }
                            }
                        }
                    }
                    i10++;
                }
                if (strM1031a == null) {
                    pairM1033c = pair;
                } else {
                    String strTrim = strM1031a.trim();
                    int i13 = C0519d0.f1713a;
                    pairM1033c = C0534l.m1033c(strM1031a, strTrim.split("\\.", -1), c25739r.f88814E);
                }
                pairM1032b = pairM1033c;
            }
        }
        if (pairM1032b == null) {
            return true;
        }
        int iIntValue = ((Integer) pairM1032b.first).intValue();
        int iIntValue2 = ((Integer) pairM1032b.second).intValue();
        boolean zEquals = MimeTypes.VIDEO_DOLBY_VISION.equals(str2);
        String str3 = this.f14673b;
        if (zEquals) {
            str3.getClass();
            switch (str3) {
                case "video/av01":
                case "video/hevc":
                    iIntValue = 2;
                    break;
                case "video/avc":
                    iIntValue = 8;
                    break;
            }
            iIntValue2 = 0;
        }
        if (!this.f14680i && !str3.equals(MimeTypes.AUDIO_AC4) && iIntValue != 42) {
            return true;
        }
        MediaCodecInfo.CodecCapabilities codecCapabilities = this.f14675d;
        if (codecCapabilities == null || (codecProfileLevelArr = codecCapabilities.profileLevels) == null) {
            codecProfileLevelArr = new MediaCodecInfo.CodecProfileLevel[0];
        }
        if (str3.equals(MimeTypes.AUDIO_AC4) && codecProfileLevelArr.length == 0) {
            int i14 = ((codecCapabilities == null || (audioCapabilities = codecCapabilities.getAudioCapabilities()) == null) ? 2 : audioCapabilities.getMaxInputChannelCount()) > 18 ? 16 : 8;
            codecProfileLevelArr = context.getPackageManager().hasSystemFeature("android.hardware.type.automotive") ? new MediaCodecInfo.CodecProfileLevel[]{C4342y.m6646b(1026, i14)} : new MediaCodecInfo.CodecProfileLevel[]{C4342y.m6646b(C13449BR.isSwipingActionSupported, i14), C4342y.m6646b(CFTypes.kCFStringEncodingISOLatin1, i14), C4342y.m6646b(514, i14), C4342y.m6646b(1026, i14), C4342y.m6646b(1028, i14)};
        }
        for (MediaCodecInfo.CodecProfileLevel codecProfileLevel : codecProfileLevelArr) {
            if (codecProfileLevel.profile == iIntValue && (codecProfileLevel.level >= iIntValue2 || !z10)) {
                if (MimeTypes.VIDEO_H265.equals(str3) && 2 == iIntValue) {
                    String str4 = Build.DEVICE;
                    if ("sailfish".equals(str4) || "marlin".equals(str4)) {
                        z11 = true;
                    } else {
                        z11 = false;
                    }
                } else {
                    z11 = false;
                }
                if (!z11) {
                    return true;
                }
            }
        }
        m6606h("codec.profileLevel, " + c25739r.f88843k + ", " + str);
        return false;
    }

    /* JADX INFO: renamed from: d */
    public final boolean m6602d(C25739r c25739r) {
        return (Objects.equals(c25739r.f88847o, MimeTypes.AUDIO_FLAC) && c25739r.f88818I == 22 && Build.VERSION.SDK_INT < 34 && this.f14672a.equals("c2.android.flac.decoder")) ? false : true;
    }

    /* JADX INFO: renamed from: e */
    public final boolean m6603e(Context context, C25739r c25739r) {
        int i10;
        int i11;
        String str = c25739r.f88847o;
        String str2 = this.f14673b;
        if (!(str2.equals(str) || str2.equals(C4342y.m6647c(c25739r))) || !m6601c(context, c25739r, true) || !m6602d(c25739r)) {
            return false;
        }
        if (this.f14680i) {
            int i12 = c25739r.f88854v;
            if (i12 > 0 && (i11 = c25739r.f88855w) > 0) {
                return m6605g(i12, i11, c25739r.f88858z);
            }
        } else {
            MediaCodecInfo.CodecCapabilities codecCapabilities = this.f14675d;
            int i13 = c25739r.f88817H;
            if (i13 != -1) {
                if (codecCapabilities == null) {
                    m6606h("sampleRate.caps");
                    return false;
                }
                MediaCodecInfo.AudioCapabilities audioCapabilities = codecCapabilities.getAudioCapabilities();
                if (audioCapabilities == null) {
                    m6606h("sampleRate.aCaps");
                    return false;
                }
                if (!audioCapabilities.isSampleRateSupported(i13)) {
                    m6606h("sampleRate.support, " + i13);
                    return false;
                }
            }
            int i14 = c25739r.f88816G;
            if (i14 != -1) {
                if (codecCapabilities == null) {
                    m6606h("channelCount.caps");
                    return false;
                }
                MediaCodecInfo.AudioCapabilities audioCapabilities2 = codecCapabilities.getAudioCapabilities();
                if (audioCapabilities2 == null) {
                    m6606h("channelCount.aCaps");
                    return false;
                }
                int maxInputChannelCount = audioCapabilities2.getMaxInputChannelCount();
                if (maxInputChannelCount <= 1 && maxInputChannelCount <= 0 && !MimeTypes.AUDIO_MPEG.equals(str2) && !MimeTypes.AUDIO_AMR_NB.equals(str2) && !MimeTypes.AUDIO_AMR_WB.equals(str2) && !MimeTypes.AUDIO_AAC.equals(str2) && !MimeTypes.AUDIO_VORBIS.equals(str2) && !MimeTypes.AUDIO_OPUS.equals(str2) && !MimeTypes.AUDIO_RAW.equals(str2) && !MimeTypes.AUDIO_FLAC.equals(str2) && !MimeTypes.AUDIO_ALAW.equals(str2) && !MimeTypes.AUDIO_MLAW.equals(str2) && !MimeTypes.AUDIO_MSGSM.equals(str2)) {
                    if (MimeTypes.AUDIO_AC3.equals(str2)) {
                        i10 = 6;
                    } else {
                        i10 = MimeTypes.AUDIO_E_AC3.equals(str2) ? 16 : 30;
                    }
                    StringBuilder sb2 = new StringBuilder("AssumedMaxChannelAdjustment: ");
                    C2446B.m3850e(sb2, this.f14672a, ", [", maxInputChannelCount, " to ");
                    sb2.append(i10);
                    sb2.append("]");
                    C0550x.m1062g(sb2.toString());
                    maxInputChannelCount = i10;
                }
                if (maxInputChannelCount < i14) {
                    m6606h("channelCount.support, " + i14);
                    return false;
                }
            }
        }
        return true;
    }

    /* JADX INFO: renamed from: f */
    public final boolean m6604f(C25739r c25739r) {
        if (this.f14680i) {
            return this.f14676e;
        }
        Pair<Integer, Integer> pairM1032b = C0534l.m1032b(c25739r);
        return pairM1032b != null && ((Integer) pairM1032b.first).intValue() == 42;
    }

    /* JADX WARN: Code duplicated, block: B:41:0x00a0  */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX INFO: renamed from: g */
    public final boolean m6605g(int i10, int i11, double d10) {
        boolean z10;
        boolean z11;
        boolean z12 = 0;
        MediaCodecInfo.CodecCapabilities codecCapabilities = this.f14675d;
        if (codecCapabilities == null) {
            m6606h("sizeAndRate.caps");
            return false;
        }
        String str = this.f14672a;
        if (("c2.mtk.avc.decoder.secure".equalsIgnoreCase(str) || "OMX.sprd.h264.decoder.secure".equalsIgnoreCase(str)) && d10 > 30.0d) {
            StringBuilder sbM3869c = C2456G.m3869c("sizeAndRate.workaround, ", i10, str, " ", "x");
            sbM3869c.append(i11);
            sbM3869c.append("@");
            sbM3869c.append(d10);
            m6606h(sbM3869c.toString());
            return false;
        }
        MediaCodecInfo.VideoCapabilities videoCapabilities = codecCapabilities.getVideoCapabilities();
        if (videoCapabilities == null) {
            m6606h("sizeAndRate.vCaps");
            return false;
        }
        int i12 = Build.VERSION.SDK_INT;
        Boolean bool = C4336s.f14684a;
        if (bool == null || !bool.booleanValue()) {
            List<MediaCodecInfo.VideoCapabilities.PerformancePoint> supportedPerformancePoints = videoCapabilities.getSupportedPerformancePoints();
            if (supportedPerformancePoints == null || supportedPerformancePoints.isEmpty()) {
                z10 = false;
            } else {
                MediaCodecInfo.VideoCapabilities.PerformancePoint performancePoint = new MediaCodecInfo.VideoCapabilities.PerformancePoint(i10, i11, (int) d10);
                int i13 = 0;
                z10 = false;
                while (true) {
                    if (i13 >= supportedPerformancePoints.size()) {
                        z12 = 1;
                        break;
                    }
                    if (supportedPerformancePoints.get(i13).covers(performancePoint)) {
                        z12 = 2;
                        break;
                    }
                    i13++;
                }
                if (z12 == 1 && C4336s.f14684a == null) {
                    if (i12 >= 37) {
                        z11 = false;
                    } else {
                        int iM6607a = C4336s.a.m6607a(true);
                        if (i12 < 35 ? C4336s.a.m6607a(false) != 2 || iM6607a == 1 : iM6607a == 1) {
                            z11 = true;
                        } else {
                            z11 = false;
                        }
                    }
                    C4336s.f14684a = Boolean.valueOf(z11);
                    if (z11) {
                    }
                }
            }
            z12 = z10;
        } else {
            z10 = false;
        }
        if (z12 != 2) {
            if (z12 == 1) {
                StringBuilder sbM31d = C0004e.m31d("sizeAndRate.cover, ", i10, "x", i11, "@");
                sbM31d.append(d10);
                m6606h(sbM31d.toString());
                return z10;
            }
            if (!m6598a(videoCapabilities, i10, i11, d10)) {
                if (i10 >= i11 || (("OMX.MTK.VIDEO.DECODER.HEVC".equals(str) && "mcv5a".equals(Build.DEVICE)) || !m6598a(videoCapabilities, i11, i10, d10))) {
                    StringBuilder sbM31d2 = C0004e.m31d("sizeAndRate.support, ", i10, "x", i11, "@");
                    sbM31d2.append(d10);
                    m6606h(sbM31d2.toString());
                    return z10;
                }
                StringBuilder sbM31d3 = C0004e.m31d("sizeAndRate.rotated, ", i10, "x", i11, "@");
                sbM31d3.append(d10);
                StringBuilder sbM226b = C0087m.m226b("AssumedSupport [", sbM31d3.toString(), "] [", str, ", ");
                sbM226b.append(this.f14673b);
                sbM226b.append("] [");
                sbM226b.append(C0519d0.f1717e);
                sbM226b.append("]");
                C0550x.m1057b(sbM226b.toString());
                return true;
            }
        }
        return true;
    }

    /* JADX INFO: renamed from: h */
    public final void m6606h(String str) {
        StringBuilder sbM3022h = C1787a.m3022h("NoSupport [", str, "] [");
        sbM3022h.append(this.f14672a);
        sbM3022h.append(", ");
        sbM3022h.append(this.f14673b);
        sbM3022h.append("] [");
        sbM3022h.append(C0519d0.f1717e);
        sbM3022h.append("]");
        C0550x.m1057b(sbM3022h.toString());
    }

    public final String toString() {
        return this.f14672a;
    }
}
