package O3;

import C3.C0994l;
import C3.C1005x;
import C3.d0;
import H.C1151a;
import I3.C1285f;
import J3.G;
import Uf.E;
import Uf.l0;
import android.content.Context;
import android.graphics.Point;
import android.media.MediaCodecInfo;
import android.os.Build;
import android.util.Pair;
import android.util.Range;
import com.apple.android.mediaservices.javanative.common.CFTypes;
import com.apple.android.music.playback.BR;
import com.google.android.exoplayer2.C;
import com.google.android.exoplayer2.util.MimeTypes;
import java.util.HashMap;
import java.util.List;
import java.util.Objects;
import p509z3.C7049l;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final class r {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final String f14487a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final String f14488b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final String f14489c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final MediaCodecInfo.CodecCapabilities f14490d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final boolean f14491e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final boolean f14492f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final boolean f14493g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final boolean f14494h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public final boolean f14495i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public int f14496j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public int f14497k;
    public float l;

    public r(String str, String str2, String str3, MediaCodecInfo.CodecCapabilities codecCapabilities, boolean z10, boolean z11, boolean z12, boolean z13, boolean z14, boolean z15) {
        str.getClass();
        this.f14487a = str;
        this.f14488b = str2;
        this.f14489c = str3;
        this.f14490d = codecCapabilities;
        this.f14493g = z10;
        this.f14491e = z13;
        this.f14492f = z14;
        this.f14494h = z15;
        this.f14495i = p509z3.A.m(str2);
        this.l = -3.4028235E38f;
        this.f14496j = -1;
        this.f14497k = -1;
    }

    public static boolean a(MediaCodecInfo.VideoCapabilities videoCapabilities, int i10, int i11, double d10) {
        int widthAlignment = videoCapabilities.getWidthAlignment();
        int heightAlignment = videoCapabilities.getHeightAlignment();
        Point point = new Point(d0.g(i10, widthAlignment) * widthAlignment, d0.g(i11, heightAlignment) * heightAlignment);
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
    public static r i(String str, String str2, String str3, MediaCodecInfo.CodecCapabilities codecCapabilities, boolean z10, boolean z11, boolean z12, boolean z13) {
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
        return new r(str, str2, str3, codecCapabilities, z10, z11, z12, z15, z16, z14);
    }

    public final C1285f b(p509z3.r rVar, p509z3.r rVar2) {
        p509z3.r rVar3;
        p509z3.r rVar4;
        int i10;
        int i11 = !Objects.equals(rVar.f86915o, rVar2.f86915o) ? 8 : 0;
        if (this.f14495i) {
            if (rVar.f86879A != rVar2.f86879A) {
                i11 |= 1024;
            }
            int i12 = rVar.w;
            int i13 = rVar.f86922v;
            int i14 = rVar2.w;
            int i15 = rVar2.f86922v;
            boolean z10 = (i13 == i15 && i12 == i14) ? false : true;
            if (!this.f14491e && z10) {
                i11 |= 512;
            }
            C7049l c7049l = rVar.f86883E;
            C7049l c7049l2 = rVar2.f86883E;
            if (!Objects.equals(c7049l, c7049l2) && (!C7049l.e(c7049l) || !C7049l.e(c7049l2))) {
                i11 |= C.ROLE_FLAG_ENHANCED_DIALOG_INTELLIGIBILITY;
            }
            if (Build.MODEL.startsWith("SM-T230") && "OMX.MARVELL.VIDEO.HW.CODA7542DECODER".equals(this.f14487a) && !rVar.b(rVar2)) {
                i11 |= 2;
            }
            int i16 = rVar.f86923x;
            if (i16 != -1 && (i10 = rVar.f86924y) != -1 && i16 == rVar2.f86923x && i10 == rVar2.f86924y && z10) {
                i11 |= 2;
            }
            String str = rVar2.f86915o;
            if (i11 == 0 && Objects.equals(str, MimeTypes.VIDEO_DOLBY_VISION)) {
                Pair<Integer, Integer> pairB = C0994l.b(rVar);
                Pair<Integer, Integer> pairB2 = C0994l.b(rVar2);
                if (pairB == null || pairB2 == null || !((Integer) pairB.first).equals(pairB2.first)) {
                    i11 |= 2;
                }
            }
            if (this.f14492f && Objects.equals(str, MimeTypes.VIDEO_H264) && i13 == i15 && i12 == i14) {
                Pair<Integer, Integer> pairB3 = C0994l.b(rVar);
                Pair<Integer, Integer> pairB4 = C0994l.b(rVar2);
                if (pairB3 != null && pairB4 != null && ((Integer) pairB4.second).intValue() > ((Integer) pairB3.second).intValue()) {
                    i11 |= 2;
                }
            }
            if (i11 == 0) {
                return new C1285f(this.f14487a, rVar, rVar2, rVar.b(rVar2) ? 3 : 2, 0);
            }
            rVar3 = rVar;
            rVar4 = rVar2;
        } else {
            rVar3 = rVar;
            rVar4 = rVar2;
            if (rVar3.f86885G != rVar4.f86885G) {
                i11 |= 4096;
            }
            if (rVar3.f86886H != rVar4.f86886H) {
                i11 |= C.ROLE_FLAG_EASY_TO_READ;
            }
            if (rVar3.f86887I != rVar4.f86887I) {
                i11 |= C.ROLE_FLAG_HAS_CHAPTER_TRACK;
            }
            String str2 = this.f14488b;
            if (i11 == 0 && (str2.equals(MimeTypes.AUDIO_AAC) || str2.equals(MimeTypes.AUDIO_AC4))) {
                Pair<Integer, Integer> pairB5 = C0994l.b(rVar3);
                Pair<Integer, Integer> pairB6 = C0994l.b(rVar4);
                if (pairB5 != null && pairB6 != null) {
                    int iIntValue = ((Integer) pairB5.first).intValue();
                    int iIntValue2 = ((Integer) pairB6.first).intValue();
                    if (iIntValue == 42 && iIntValue2 == 42) {
                        return new C1285f(this.f14487a, rVar3, rVar4, 3, 0);
                    }
                    if (str2.equals(MimeTypes.AUDIO_AC4) && pairB5.equals(pairB6)) {
                        return new C1285f(this.f14487a, rVar3, rVar4, 3, 0);
                    }
                }
            }
            if (i11 == 0 && (str2.equals(MimeTypes.AUDIO_E_AC3_JOC) || str2.equals(MimeTypes.AUDIO_E_AC3))) {
                return new C1285f(this.f14487a, rVar3, rVar4, 3, 0);
            }
            if (!rVar3.b(rVar4)) {
                i11 |= 32;
            }
            if (MimeTypes.AUDIO_OPUS.equals(str2)) {
                i11 |= 2;
            }
            if (i11 == 0) {
                return new C1285f(this.f14487a, rVar3, rVar4, 1, 0);
            }
        }
        return new C1285f(this.f14487a, rVar3, rVar4, 0, i11);
    }

    /* JADX WARN: Code duplicated, block: B:114:0x01e5  */
    /* JADX WARN: Code duplicated, block: B:40:0x00eb  */
    public final boolean c(Context context, p509z3.r rVar, boolean z10) {
        MediaCodecInfo.CodecProfileLevel[] codecProfileLevelArr;
        boolean z11;
        MediaCodecInfo.AudioCapabilities audioCapabilities;
        Pair<Integer, Integer> pair;
        String strA;
        Pair<Integer, Integer> pairC;
        Pair<Integer, Integer> pairB = C0994l.b(rVar);
        String str = this.f14489c;
        String str2 = rVar.f86915o;
        if (str2 != null && str2.equals("video/mv-hevc")) {
            String strN = p509z3.A.n(str);
            if (strN.equals("video/mv-hevc")) {
                return true;
            }
            if (strN.equals(MimeTypes.VIDEO_H265)) {
                HashMap<y.a, List<r>> map = y.f14585a;
                List<byte[]> list = rVar.f86918r;
                int i10 = 0;
                loop0: while (true) {
                    if (i10 >= list.size()) {
                        pair = null;
                        strA = null;
                        break;
                    }
                    byte[] bArr = list.get(i10);
                    int length = bArr.length;
                    if (length > 3) {
                        boolean[] zArr = new boolean[3];
                        E.b bVar = E.f22670b;
                        E.a aVar = new E.a();
                        int i11 = 0;
                        while (i11 < bArr.length) {
                            int iB = D3.g.b(bArr, i11, bArr.length, zArr);
                            if (iB != bArr.length) {
                                aVar.c(Integer.valueOf(iB));
                            }
                            i11 = iB + 3;
                        }
                        l0 l0VarG = aVar.g();
                        for (int i12 = 0; i12 < l0VarG.f22822d; i12++) {
                            if (((Integer) l0VarG.get(i12)).intValue() + 3 < length) {
                                D3.i iVar = new D3.i(bArr, ((Integer) l0VarG.get(i12)).intValue() + 3, length);
                                D3.g.b bVarF = D3.g.f(iVar);
                                if (bVarF.f2563a == 33 && bVarF.f2564b == 0) {
                                    iVar.j(4);
                                    int iE = iVar.e(3);
                                    iVar.i();
                                    pair = null;
                                    D3.g.c cVarG = D3.g.g(iVar, true, iE, null);
                                    strA = C0994l.a(cVarG.f2566a, cVarG.f2567b, cVarG.f2568c, cVarG.f2569d, cVarG.f2570e, cVarG.f2571f);
                                    break loop0;
                                }
                            }
                        }
                    }
                    i10++;
                }
                if (strA == null) {
                    pairC = pair;
                } else {
                    String strTrim = strA.trim();
                    int i13 = d0.f1720a;
                    pairC = C0994l.c(strA, strTrim.split("\\.", -1), rVar.f86883E);
                }
                pairB = pairC;
            }
        }
        if (pairB == null) {
            return true;
        }
        int iIntValue = ((Integer) pairB.first).intValue();
        int iIntValue2 = ((Integer) pairB.second).intValue();
        boolean zEquals = MimeTypes.VIDEO_DOLBY_VISION.equals(str2);
        String str3 = this.f14488b;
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
        if (!this.f14495i && !str3.equals(MimeTypes.AUDIO_AC4) && iIntValue != 42) {
            return true;
        }
        MediaCodecInfo.CodecCapabilities codecCapabilities = this.f14490d;
        if (codecCapabilities == null || (codecProfileLevelArr = codecCapabilities.profileLevels) == null) {
            codecProfileLevelArr = new MediaCodecInfo.CodecProfileLevel[0];
        }
        if (str3.equals(MimeTypes.AUDIO_AC4) && codecProfileLevelArr.length == 0) {
            int i14 = ((codecCapabilities == null || (audioCapabilities = codecCapabilities.getAudioCapabilities()) == null) ? 2 : audioCapabilities.getMaxInputChannelCount()) > 18 ? 16 : 8;
            codecProfileLevelArr = context.getPackageManager().hasSystemFeature("android.hardware.type.automotive") ? new MediaCodecInfo.CodecProfileLevel[]{y.b(1026, i14)} : new MediaCodecInfo.CodecProfileLevel[]{y.b(BR.isSwipingActionSupported, i14), y.b(CFTypes.kCFStringEncodingISOLatin1, i14), y.b(514, i14), y.b(1026, i14), y.b(1028, i14)};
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
        h("codec.profileLevel, " + rVar.f86912k + ", " + str);
        return false;
    }

    public final boolean d(p509z3.r rVar) {
        return (Objects.equals(rVar.f86915o, MimeTypes.AUDIO_FLAC) && rVar.f86887I == 22 && Build.VERSION.SDK_INT < 34 && this.f14487a.equals("c2.android.flac.decoder")) ? false : true;
    }

    public final boolean e(Context context, p509z3.r rVar) {
        int i10;
        int i11;
        String str = rVar.f86915o;
        String str2 = this.f14488b;
        if (!(str2.equals(str) || str2.equals(y.c(rVar))) || !c(context, rVar, true) || !d(rVar)) {
            return false;
        }
        if (this.f14495i) {
            int i12 = rVar.f86922v;
            if (i12 > 0 && (i11 = rVar.w) > 0) {
                return g(i12, i11, rVar.f86925z);
            }
        } else {
            MediaCodecInfo.CodecCapabilities codecCapabilities = this.f14490d;
            int i13 = rVar.f86886H;
            if (i13 != -1) {
                if (codecCapabilities == null) {
                    h("sampleRate.caps");
                    return false;
                }
                MediaCodecInfo.AudioCapabilities audioCapabilities = codecCapabilities.getAudioCapabilities();
                if (audioCapabilities == null) {
                    h("sampleRate.aCaps");
                    return false;
                }
                if (!audioCapabilities.isSampleRateSupported(i13)) {
                    h("sampleRate.support, " + i13);
                    return false;
                }
            }
            int i14 = rVar.f86885G;
            if (i14 != -1) {
                if (codecCapabilities == null) {
                    h("channelCount.caps");
                    return false;
                }
                MediaCodecInfo.AudioCapabilities audioCapabilities2 = codecCapabilities.getAudioCapabilities();
                if (audioCapabilities2 == null) {
                    h("channelCount.aCaps");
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
                    J3.B.e(sb2, this.f14487a, ", [", maxInputChannelCount, " to ");
                    sb2.append(i10);
                    sb2.append("]");
                    C1005x.g(sb2.toString());
                    maxInputChannelCount = i10;
                }
                if (maxInputChannelCount < i14) {
                    h("channelCount.support, " + i14);
                    return false;
                }
            }
        }
        return true;
    }

    public final boolean f(p509z3.r rVar) {
        if (this.f14495i) {
            return this.f14491e;
        }
        Pair<Integer, Integer> pairB = C0994l.b(rVar);
        return pairB != null && ((Integer) pairB.first).intValue() == 42;
    }

    /* JADX WARN: Code duplicated, block: B:41:0x00a0  */
    /* JADX WARN: Multi-variable type inference failed */
    public final boolean g(int i10, int i11, double d10) {
        boolean z10;
        boolean z11;
        boolean z12 = 0;
        MediaCodecInfo.CodecCapabilities codecCapabilities = this.f14490d;
        if (codecCapabilities == null) {
            h("sizeAndRate.caps");
            return false;
        }
        String str = this.f14487a;
        if (("c2.mtk.avc.decoder.secure".equalsIgnoreCase(str) || "OMX.sprd.h264.decoder.secure".equalsIgnoreCase(str)) && d10 > 30.0d) {
            StringBuilder sbC = G.c("sizeAndRate.workaround, ", i10, str, " ", "x");
            sbC.append(i11);
            sbC.append("@");
            sbC.append(d10);
            h(sbC.toString());
            return false;
        }
        MediaCodecInfo.VideoCapabilities videoCapabilities = codecCapabilities.getVideoCapabilities();
        if (videoCapabilities == null) {
            h("sizeAndRate.vCaps");
            return false;
        }
        int i12 = Build.VERSION.SDK_INT;
        Boolean bool = s.f14498a;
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
                if (z12 == 1 && s.f14498a == null) {
                    if (i12 >= 37) {
                        z11 = false;
                    } else {
                        int iA = s.a.a(true);
                        if (i12 < 35 ? s.a.a(false) != 2 || iA == 1 : iA == 1) {
                            z11 = true;
                        } else {
                            z11 = false;
                        }
                    }
                    s.f14498a = Boolean.valueOf(z11);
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
                StringBuilder sbD = A.e.d("sizeAndRate.cover, ", i10, "x", i11, "@");
                sbD.append(d10);
                h(sbD.toString());
                return z10;
            }
            if (!a(videoCapabilities, i10, i11, d10)) {
                if (i10 >= i11 || (("OMX.MTK.VIDEO.DECODER.HEVC".equals(str) && "mcv5a".equals(Build.DEVICE)) || !a(videoCapabilities, i11, i10, d10))) {
                    StringBuilder sbD2 = A.e.d("sizeAndRate.support, ", i10, "x", i11, "@");
                    sbD2.append(d10);
                    h(sbD2.toString());
                    return z10;
                }
                StringBuilder sbD3 = A.e.d("sizeAndRate.rotated, ", i10, "x", i11, "@");
                sbD3.append(d10);
                StringBuilder sbB = A6.m.b("AssumedSupport [", sbD3.toString(), "] [", str, ", ");
                sbB.append(this.f14488b);
                sbB.append("] [");
                sbB.append(d0.f1724e);
                sbB.append("]");
                C1005x.b(sbB.toString());
                return true;
            }
        }
        return true;
    }

    public final void h(String str) {
        StringBuilder sbH = C1151a.h("NoSupport [", str, "] [");
        sbH.append(this.f14487a);
        sbH.append(", ");
        sbH.append(this.f14488b);
        sbH.append("] [");
        sbH.append(d0.f1724e);
        sbH.append("]");
        C1005x.b(sbH.toString());
    }

    public final String toString() {
        return this.f14487a;
    }
}
