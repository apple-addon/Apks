package p297O3;

import android.annotation.SuppressLint;
import android.media.MediaCodecInfo;
import android.media.MediaCodecList;
import android.media.UnsupportedSchemeException;
import android.os.Build;
import android.text.TextUtils;
import android.util.Pair;
import androidx.media3.exoplayer.drm.C9215n;
import androidx.media3.exoplayer.drm.C9221t;
import androidx.media3.exoplayer.drm.C9227z;
import androidx.media3.exoplayer.drm.InterfaceC9217p;
import com.google.android.exoplayer2.util.MimeTypes;
import java.util.ArrayList;
import java.util.Collections;
import java.util.HashMap;
import java.util.List;
import p047C3.C0519d0;
import p047C3.C0534l;
import p047C3.C0550x;
import p170I.C2084W;
import p195J3.C2448C;
import p195J3.C2523s;
import p434Uf.AbstractC6765E;
import p434Uf.C6809l0;
import p987z3.C25732k;
import p987z3.C25733l;
import p987z3.C25739r;

/* JADX INFO: renamed from: O3.y */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
@SuppressLint({"InlinedApi"})
public final class C4342y {

    /* JADX INFO: renamed from: a */
    public static final HashMap<a, List<C4335r>> f14771a = new HashMap<>();

    /* JADX INFO: renamed from: O3.y$a */
    /* JADX INFO: compiled from: MusicApp */
    public static final class a {

        /* JADX INFO: renamed from: a */
        public final String f14772a;

        /* JADX INFO: renamed from: b */
        public final boolean f14773b;

        /* JADX INFO: renamed from: c */
        public final boolean f14774c;

        public a(String str, boolean z10, boolean z11) {
            this.f14772a = str;
            this.f14773b = z10;
            this.f14774c = z11;
        }

        public final boolean equals(Object obj) {
            if (this == obj) {
                return true;
            }
            if (obj != null && obj.getClass() == a.class) {
                a aVar = (a) obj;
                if (TextUtils.equals(this.f14772a, aVar.f14772a) && this.f14773b == aVar.f14773b && this.f14774c == aVar.f14774c) {
                    return true;
                }
            }
            return false;
        }

        public final int hashCode() {
            return ((C2448C.m3853a(31, 31, this.f14772a) + (this.f14773b ? 1231 : 1237)) * 31) + (this.f14774c ? 1231 : 1237);
        }
    }

    /* JADX INFO: renamed from: O3.y$b */
    /* JADX INFO: compiled from: MusicApp */
    public static class b extends Exception {
    }

    /* JADX INFO: renamed from: O3.y$c */
    /* JADX INFO: compiled from: MusicApp */
    public static final class c {

        /* JADX INFO: renamed from: a */
        public final int f14775a;

        /* JADX INFO: renamed from: b */
        public MediaCodecInfo[] f14776b;

        public c(boolean z10, boolean z11, boolean z12) {
            this.f14775a = (z10 || z11 || z12) ? 1 : 0;
        }
    }

    /* JADX INFO: renamed from: O3.y$d */
    /* JADX INFO: compiled from: MusicApp */
    public interface d<T> {
        int getScore(T t9);
    }

    /* JADX INFO: renamed from: a */
    public static void m6645a(String str, ArrayList arrayList) {
        if (MimeTypes.AUDIO_RAW.equals(str)) {
            Collections.sort(arrayList, new C4341x(new C2523s()));
        }
        if (Build.VERSION.SDK_INT >= 32 || arrayList.size() <= 1 || !"OMX.qti.audio.decoder.flac".equals(((C4335r) arrayList.get(0)).f14672a)) {
            return;
        }
        arrayList.add((C4335r) arrayList.remove(0));
    }

    /* JADX INFO: renamed from: b */
    public static MediaCodecInfo.CodecProfileLevel m6646b(int i10, int i11) {
        MediaCodecInfo.CodecProfileLevel codecProfileLevel = new MediaCodecInfo.CodecProfileLevel();
        codecProfileLevel.profile = i10;
        codecProfileLevel.level = i11;
        return codecProfileLevel;
    }

    /* JADX INFO: renamed from: c */
    public static String m6647c(C25739r c25739r) {
        Pair<Integer, Integer> pairM1032b;
        if (MimeTypes.AUDIO_E_AC3_JOC.equals(c25739r.f88847o)) {
            return MimeTypes.AUDIO_E_AC3;
        }
        String str = c25739r.f88847o;
        if (MimeTypes.VIDEO_DOLBY_VISION.equals(str) && (pairM1032b = C0534l.m1032b(c25739r)) != null) {
            int iIntValue = ((Integer) pairM1032b.first).intValue();
            if (iIntValue == 16 || iIntValue == 256) {
                return MimeTypes.VIDEO_H265;
            }
            if (iIntValue == 512) {
                return MimeTypes.VIDEO_H264;
            }
            if (iIntValue == 1024) {
                C25733l c25733l = c25739r.f88814E;
                if (c25733l != null && c25733l.f88709c == 6 && c25733l.f88708b == 1) {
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

    /* JADX INFO: renamed from: d */
    public static String m6648d(MediaCodecInfo mediaCodecInfo, String str, String str2) {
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

    /* JADX INFO: renamed from: e */
    public static synchronized List<C4335r> m6649e(String str, boolean z10, boolean z11) throws b {
        try {
            a aVar = new a(str, z10, z11);
            HashMap<a, List<C4335r>> map = f14771a;
            List<C4335r> list = map.get(aVar);
            if (list != null) {
                return list;
            }
            ArrayList arrayListM6650f = m6650f(aVar, new c(z10, z11, str.equals("video/mv-hevc")));
            if (z10) {
                arrayListM6650f.isEmpty();
            }
            m6645a(str, arrayListM6650f);
            AbstractC6765E abstractC6765EM9125y = AbstractC6765E.m9125y(arrayListM6650f);
            map.put(aVar, abstractC6765EM9125y);
            return abstractC6765EM9125y;
        } catch (Throwable th2) {
            throw th2;
        }
    }

    /* JADX INFO: renamed from: f */
    public static ArrayList m6650f(a aVar, c cVar) throws b {
        String strM6648d;
        String str;
        try {
            ArrayList arrayList = new ArrayList();
            String str2 = aVar.f14772a;
            MediaCodecInfo[] mediaCodecInfoArr = cVar.f14776b;
            int i10 = cVar.f14775a;
            if (mediaCodecInfoArr == null) {
                cVar.f14776b = new MediaCodecList(i10).getCodecInfos();
            }
            int length = cVar.f14776b.length;
            for (int i11 = 0; i11 < length; i11++) {
                if (cVar.f14776b == null) {
                    cVar.f14776b = new MediaCodecList(i10).getCodecInfos();
                }
                MediaCodecInfo mediaCodecInfo = cVar.f14776b[i11];
                if (!mediaCodecInfo.isAlias()) {
                    String name = mediaCodecInfo.getName();
                    if (m6652h(mediaCodecInfo, name, true, str2) && (strM6648d = m6648d(mediaCodecInfo, name, str2)) != null) {
                        try {
                            MediaCodecInfo.CodecCapabilities capabilitiesForType = mediaCodecInfo.getCapabilitiesForType(strM6648d);
                            boolean zIsFeatureSupported = capabilitiesForType.isFeatureSupported("tunneled-playback");
                            boolean zIsFeatureRequired = capabilitiesForType.isFeatureRequired("tunneled-playback");
                            boolean z10 = aVar.f14774c;
                            if ((z10 || !zIsFeatureRequired) && (!z10 || zIsFeatureSupported)) {
                                boolean zIsFeatureSupported2 = capabilitiesForType.isFeatureSupported("secure-playback");
                                boolean zIsFeatureRequired2 = capabilitiesForType.isFeatureRequired("secure-playback");
                                boolean z11 = aVar.f14773b;
                                if ((z11 || !zIsFeatureRequired2) && (!z11 || zIsFeatureSupported2)) {
                                    str = name;
                                    try {
                                        boolean zIsHardwareAccelerated = mediaCodecInfo.isHardwareAccelerated();
                                        boolean zIsSoftwareOnly = mediaCodecInfo.isSoftwareOnly();
                                        boolean zIsVendor = mediaCodecInfo.isVendor();
                                        if (z11 == zIsFeatureSupported2) {
                                            arrayList.add(C4335r.m6599i(str, str2, strM6648d, capabilitiesForType, zIsHardwareAccelerated, zIsSoftwareOnly, zIsVendor, false));
                                        }
                                    } catch (Exception e10) {
                                        e = e10;
                                        C0550x.m1059d("Failed to query codec " + str + " (" + strM6648d + ")");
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

    /* JADX INFO: renamed from: g */
    public static C6809l0 m6651g(C2084W c2084w, C25739r c25739r, boolean z10, boolean z11) throws b {
        String str = c25739r.f88847o;
        c2084w.getClass();
        List<C4335r> listM6649e = m6649e(str, z10, z11);
        String strM6647c = m6647c(c25739r);
        Iterable iterableM6649e = strM6647c == null ? C6809l0.f23112e : m6649e(strM6647c, z10, z11);
        AbstractC6765E.a aVar = new AbstractC6765E.a();
        aVar.m9113e(listM6649e);
        aVar.m9113e(iterableM6649e);
        return aVar.m9128g();
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r4v4, types: [boolean, java.lang.Object] */
    /* JADX INFO: renamed from: h */
    public static boolean m6652h(MediaCodecInfo mediaCodecInfo, String str, boolean z10, String str2) {
        ?? Equals;
        InterfaceC9217p c9215n;
        if (!mediaCodecInfo.isEncoder() && (z10 || !str.endsWith(".secure"))) {
            String str3 = C0519d0.f1716d;
            if (!str3.equals("OPD2203") || !C0519d0.f1715c.equals("OnePlus") || !Build.HARDWARE.equals("mt8798") || !MimeTypes.VIDEO_DOLBY_VISION.equals(str2) || C0519d0.f1713a > 34) {
                String str4 = C0519d0.f1714b;
                boolean z11 = str4.equals("rosemary") && C0519d0.f1715c.equals("Xiaomi") && str3.equals("2207117BPG");
                if (((str4.equals("maltose") && C0519d0.f1715c.equals("Xiaomi") && str3.equals("M2101K7BL")) || z11) && (Equals = str.equals("c2.mtk.hevc.decoder")) != 0) {
                    try {
                        try {
                            try {
                                c9215n = new C9221t(C25732k.f88697e);
                                String propertyString = c9215n.getPropertyString("oemCryptoApiVersion");
                                String propertyString2 = c9215n.getPropertyString("version");
                                if (propertyString.equals("16") || propertyString2.startsWith("16.1.")) {
                                }
                            } catch (UnsupportedSchemeException e10) {
                                throw new C9227z(e10);
                            } catch (Exception e11) {
                                throw new C9227z(e11);
                            }
                        } catch (C9227z unused) {
                            C0550x.m1059d("Failed to instantiate a FrameworkMediaDrm for uuid: " + ((Object) Equals) + ".");
                            c9215n = new C9215n();
                        }
                    } catch (Exception e12) {
                        C0550x.m1059d("hasUsableDrmInfo(), message: " + e12.getMessage());
                    }
                }
                return true;
            }
        }
        return false;
    }
}
