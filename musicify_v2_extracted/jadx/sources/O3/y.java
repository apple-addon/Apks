package O3;

import C3.C0994l;
import C3.C1005x;
import C3.d0;
import I.W;
import J3.C;
import J3.C1361s;
import Uf.E;
import Uf.l0;
import android.annotation.SuppressLint;
import android.media.MediaCodecInfo;
import android.media.MediaCodecList;
import android.media.UnsupportedSchemeException;
import android.os.Build;
import android.text.TextUtils;
import android.util.Pair;
import com.google.android.exoplayer2.util.MimeTypes;
import java.util.ArrayList;
import java.util.Collections;
import java.util.HashMap;
import java.util.List;
import p509z3.C7048k;
import p509z3.C7049l;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
@SuppressLint({"InlinedApi"})
public final class y {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final HashMap<a, List<r>> f14585a = new HashMap<>();

    /* JADX INFO: compiled from: MusicApp */
    public static final class a {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final String f14586a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public final boolean f14587b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public final boolean f14588c;

        public a(String str, boolean z10, boolean z11) {
            this.f14586a = str;
            this.f14587b = z10;
            this.f14588c = z11;
        }

        public final boolean equals(Object obj) {
            if (this == obj) {
                return true;
            }
            if (obj != null && obj.getClass() == a.class) {
                a aVar = (a) obj;
                if (TextUtils.equals(this.f14586a, aVar.f14586a) && this.f14587b == aVar.f14587b && this.f14588c == aVar.f14588c) {
                    return true;
                }
            }
            return false;
        }

        public final int hashCode() {
            return ((C.a(31, 31, this.f14586a) + (this.f14587b ? 1231 : 1237)) * 31) + (this.f14588c ? 1231 : 1237);
        }
    }

    /* JADX INFO: compiled from: MusicApp */
    public static class b extends Exception {
    }

    /* JADX INFO: compiled from: MusicApp */
    public static final class c {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final int f14589a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public MediaCodecInfo[] f14590b;

        public c(boolean z10, boolean z11, boolean z12) {
            this.f14589a = (z10 || z11 || z12) ? 1 : 0;
        }
    }

    /* JADX INFO: compiled from: MusicApp */
    public interface d<T> {
        int getScore(T t9);
    }

    public static void a(String str, ArrayList arrayList) {
        if (MimeTypes.AUDIO_RAW.equals(str)) {
            Collections.sort(arrayList, new x(new C1361s()));
        }
        if (Build.VERSION.SDK_INT >= 32 || arrayList.size() <= 1 || !"OMX.qti.audio.decoder.flac".equals(((r) arrayList.get(0)).f14487a)) {
            return;
        }
        arrayList.add((r) arrayList.remove(0));
    }

    public static MediaCodecInfo.CodecProfileLevel b(int i10, int i11) {
        MediaCodecInfo.CodecProfileLevel codecProfileLevel = new MediaCodecInfo.CodecProfileLevel();
        codecProfileLevel.profile = i10;
        codecProfileLevel.level = i11;
        return codecProfileLevel;
    }

    public static String c(p509z3.r rVar) {
        Pair<Integer, Integer> pairB;
        if (MimeTypes.AUDIO_E_AC3_JOC.equals(rVar.f86915o)) {
            return MimeTypes.AUDIO_E_AC3;
        }
        String str = rVar.f86915o;
        if (MimeTypes.VIDEO_DOLBY_VISION.equals(str) && (pairB = C0994l.b(rVar)) != null) {
            int iIntValue = ((Integer) pairB.first).intValue();
            if (iIntValue == 16 || iIntValue == 256) {
                return MimeTypes.VIDEO_H265;
            }
            if (iIntValue == 512) {
                return MimeTypes.VIDEO_H264;
            }
            if (iIntValue == 1024) {
                C7049l c7049l = rVar.f86883E;
                if (c7049l != null && c7049l.f86779c == 6 && c7049l.f86778b == 1) {
                    return null;
                }
                return MimeTypes.VIDEO_AV1;
            }
        }
        if ("video/mv-hevc".equals(str)) {
            return MimeTypes.VIDEO_H265;
        }
        return null;
    }

    public static String d(MediaCodecInfo mediaCodecInfo, String str, String str2) {
        for (String str3 : mediaCodecInfo.getSupportedTypes()) {
            if (str3.equalsIgnoreCase(str2)) {
                return str3;
            }
        }
        if (str2.equals(MimeTypes.VIDEO_DOLBY_VISION)) {
            if ("OMX.MS.HEVCDV.Decoder".equals(str)) {
                return "video/hevcdv";
            }
            if ("OMX.RTK.video.decoder".equals(str) || "OMX.realtek.video.decoder.tunneled".equals(str)) {
                return "video/dv_hevc";
            }
            return null;
        }
        if (str2.equals("video/mv-hevc")) {
            if ("c2.qti.mvhevc.decoder".equals(str) || "c2.qti.mvhevc.decoder.secure".equals(str)) {
                return "video/x-mvhevc";
            }
            return null;
        }
        if (str2.equals(MimeTypes.AUDIO_ALAC) && "OMX.lge.alac.decoder".equals(str)) {
            return "audio/x-lg-alac";
        }
        if (str2.equals(MimeTypes.AUDIO_FLAC) && "OMX.lge.flac.decoder".equals(str)) {
            return "audio/x-lg-flac";
        }
        if (str2.equals(MimeTypes.AUDIO_AC3) && "OMX.lge.ac3.decoder".equals(str)) {
            return "audio/lg-ac3";
        }
        return null;
    }

    public static synchronized List<r> e(String str, boolean z10, boolean z11) throws b {
        try {
            a aVar = new a(str, z10, z11);
            HashMap<a, List<r>> map = f14585a;
            List<r> list = map.get(aVar);
            if (list != null) {
                return list;
            }
            ArrayList arrayListF = f(aVar, new c(z10, z11, str.equals("video/mv-hevc")));
            if (z10) {
                arrayListF.isEmpty();
            }
            a(str, arrayListF);
            E eY = E.y(arrayListF);
            map.put(aVar, eY);
            return eY;
        } catch (Throwable th2) {
            throw th2;
        }
    }

    public static ArrayList f(a aVar, c cVar) throws b {
        String strD;
        String str;
        try {
            ArrayList arrayList = new ArrayList();
            String str2 = aVar.f14586a;
            MediaCodecInfo[] mediaCodecInfoArr = cVar.f14590b;
            int i10 = cVar.f14589a;
            if (mediaCodecInfoArr == null) {
                cVar.f14590b = new MediaCodecList(i10).getCodecInfos();
            }
            int length = cVar.f14590b.length;
            for (int i11 = 0; i11 < length; i11++) {
                if (cVar.f14590b == null) {
                    cVar.f14590b = new MediaCodecList(i10).getCodecInfos();
                }
                MediaCodecInfo mediaCodecInfo = cVar.f14590b[i11];
                if (!mediaCodecInfo.isAlias()) {
                    String name = mediaCodecInfo.getName();
                    if (h(mediaCodecInfo, name, true, str2) && (strD = d(mediaCodecInfo, name, str2)) != null) {
                        try {
                            MediaCodecInfo.CodecCapabilities capabilitiesForType = mediaCodecInfo.getCapabilitiesForType(strD);
                            boolean zIsFeatureSupported = capabilitiesForType.isFeatureSupported("tunneled-playback");
                            boolean zIsFeatureRequired = capabilitiesForType.isFeatureRequired("tunneled-playback");
                            boolean z10 = aVar.f14588c;
                            if ((z10 || !zIsFeatureRequired) && (!z10 || zIsFeatureSupported)) {
                                boolean zIsFeatureSupported2 = capabilitiesForType.isFeatureSupported("secure-playback");
                                boolean zIsFeatureRequired2 = capabilitiesForType.isFeatureRequired("secure-playback");
                                boolean z11 = aVar.f14587b;
                                if ((z11 || !zIsFeatureRequired2) && (!z11 || zIsFeatureSupported2)) {
                                    str = name;
                                    try {
                                        boolean zIsHardwareAccelerated = mediaCodecInfo.isHardwareAccelerated();
                                        boolean zIsSoftwareOnly = mediaCodecInfo.isSoftwareOnly();
                                        boolean zIsVendor = mediaCodecInfo.isVendor();
                                        if (z11 == zIsFeatureSupported2) {
                                            arrayList.add(r.i(str, str2, strD, capabilitiesForType, zIsHardwareAccelerated, zIsSoftwareOnly, zIsVendor, false));
                                        }
                                    } catch (Exception e10) {
                                        e = e10;
                                        C1005x.d("Failed to query codec " + str + " (" + strD + ")");
                                        throw e;
                                    }
                                }
                            }
                        } catch (Exception e11) {
                            e = e11;
                            str = name;
                        }
                    }
                }
            }
            return arrayList;
        } catch (Exception e12) {
            throw new b("Failed to query underlying media codecs", e12);
        }
    }

    public static l0 g(W w, p509z3.r rVar, boolean z10, boolean z11) throws b {
        String str = rVar.f86915o;
        w.getClass();
        List<r> listE = e(str, z10, z11);
        String strC = c(rVar);
        Iterable iterableE = strC == null ? l0.f22820e : e(strC, z10, z11);
        E.a aVar = new E.a();
        aVar.e(listE);
        aVar.e(iterableE);
        return aVar.g();
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r4v4, types: [boolean, java.lang.Object] */
    public static boolean h(MediaCodecInfo mediaCodecInfo, String str, boolean z10, String str2) {
        ?? Equals;
        androidx.media3.exoplayer.drm.p nVar;
        if (!mediaCodecInfo.isEncoder() && (z10 || !str.endsWith(".secure"))) {
            String str3 = d0.f1723d;
            if (!str3.equals("OPD2203") || !d0.f1722c.equals("OnePlus") || !Build.HARDWARE.equals("mt8798") || !MimeTypes.VIDEO_DOLBY_VISION.equals(str2) || d0.f1720a > 34) {
                String str4 = d0.f1721b;
                boolean z11 = str4.equals("rosemary") && d0.f1722c.equals("Xiaomi") && str3.equals("2207117BPG");
                if (((str4.equals("maltose") && d0.f1722c.equals("Xiaomi") && str3.equals("M2101K7BL")) || z11) && (Equals = str.equals("c2.mtk.hevc.decoder")) != 0) {
                    try {
                        try {
                            try {
                                nVar = new androidx.media3.exoplayer.drm.t(C7048k.f86768e);
                                String propertyString = nVar.getPropertyString("oemCryptoApiVersion");
                                String propertyString2 = nVar.getPropertyString("version");
                                if (propertyString.equals("16") || propertyString2.startsWith("16.1.")) {
                                }
                            } catch (UnsupportedSchemeException e10) {
                                throw new androidx.media3.exoplayer.drm.z(e10);
                            } catch (Exception e11) {
                                throw new androidx.media3.exoplayer.drm.z(e11);
                            }
                        } catch (androidx.media3.exoplayer.drm.z unused) {
                            C1005x.d("Failed to instantiate a FrameworkMediaDrm for uuid: " + ((Object) Equals) + ".");
                            nVar = new androidx.media3.exoplayer.drm.n();
                        }
                    } catch (Exception e12) {
                        C1005x.d("hasUsableDrmInfo(), message: " + e12.getMessage());
                    }
                }
                return true;
            }
        }
        return false;
    }
}
